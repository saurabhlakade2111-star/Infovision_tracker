package com.example.INFO_Task_Tracker;

import jakarta.servlet.Servlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ConsoleConfig {

    @Bean
    public ServletRegistrationBean<Servlet> h2ConsoleServletRegistration() {
        try {
            // Dynamically load the H2 Web Servlet class from classpath
            Class<?> servletClass = Class.forName("org.h2.server.web.JakartaWebServlet");
            Servlet servletInstance = (Servlet) servletClass.getDeclaredConstructor().newInstance();

            ServletRegistrationBean<Servlet> registrationBean =
                    new ServletRegistrationBean<>(servletInstance, "/h2-console/*");
            registrationBean.addInitParameter("webAllowOthers", "true");
            return registrationBean;
        } catch (Exception e) {
            // Fallback for older H2 versions if JakartaWebServlet isn't present
            try {
                Class<?> fallbackClass = Class.forName("org.h2.server.web.WebServlet");
                Servlet fallbackInstance = (Servlet) fallbackClass.getDeclaredConstructor().newInstance();

                ServletRegistrationBean<Servlet> registrationBean =
                        new ServletRegistrationBean<>(fallbackInstance, "/h2-console/*");
                registrationBean.addInitParameter("webAllowOthers", "true");
                return registrationBean;
            } catch (Exception ex) {
                throw new RuntimeException("Could not load H2 Web Servlet", ex);
            }
        }
    }
}