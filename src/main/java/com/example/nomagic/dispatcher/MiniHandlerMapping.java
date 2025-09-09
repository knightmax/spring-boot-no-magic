package com.example.nomagic.dispatcher;

import com.example.nomagic.annotation.MyGetMapping;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class MiniHandlerMapping {
    private final Map<String, HandlerMethod> getMappings = new HashMap<>();

    public MiniHandlerMapping(Object... controllers) {
        for (Object controller : controllers) {
            for (Method method : controller.getClass().getDeclaredMethods()) {
                MyGetMapping getMapping = method.getAnnotation(MyGetMapping.class);
                if (getMapping != null) {
                    getMappings.put(getMapping.value(), new HandlerMethod(controller, method));
                }
            }
        }
    }

    public HandlerMethod getHandler(String path) {
        return getMappings.get(path);
    }

    public static class HandlerMethod {
        public final Object controller;
        public final Method method;
        public HandlerMethod(Object controller, Method method) {
            this.controller = controller;
            this.method = method;
        }
    }
}
