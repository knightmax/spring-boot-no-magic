package com.example.nomagic.dispatcher;

import com.example.nomagic.controller.HelloController;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MiniDispatcherConfig {
    @Bean
    public ServletRegistrationBean<MiniDispatcherServlet> miniDispatcherServlet() {
        HelloController helloController = new HelloController();
        MiniHandlerMapping handlerMapping = new MiniHandlerMapping(helloController);
        MiniDispatcherServlet servlet = new MiniDispatcherServlet(handlerMapping);
        ServletRegistrationBean<MiniDispatcherServlet> srb = new ServletRegistrationBean<>(servlet, "/*");
        srb.setName("miniDispatcherServlet");
        return srb;
    }
}
