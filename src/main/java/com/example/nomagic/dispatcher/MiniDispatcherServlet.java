package com.example.nomagic.dispatcher;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class MiniDispatcherServlet extends HttpServlet {

    private final MiniHandlerMapping handlerMapping;
    public MiniDispatcherServlet(MiniHandlerMapping handlerMapping) {
        this.handlerMapping = handlerMapping;
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String path = req.getRequestURI();
        MiniHandlerMapping.HandlerMethod handler = handlerMapping.getHandler(path);
        if (handler != null) {
            try {
                Object result = handler.method.invoke(handler.controller);
                resp.setContentType("text/plain");
                resp.getWriter().write(result == null ? "" : result.toString());
            } catch (Exception e) {
                resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
            }
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
