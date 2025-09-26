package com.neogiciel.spring_mtls_simple;

import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Debug {

    static Logger LOGGER = LoggerFactory.getLogger(Debug.class);

    /*
     * Singleton
     */
    static {
    }

    /*
     * display
     */
    public static void display(HttpServletRequest request) {

        LOGGER.info("-------------------Header---------------------");
        if (request.getHeaderNames() != null) {
            Enumeration<String> headerNames = request.getHeaderNames();
            while (headerNames.hasMoreElements()) {
                String nameHeader = headerNames.nextElement();
                LOGGER.info("[Header] " + nameHeader + "=" + request.getHeader(nameHeader));
            }
        }

        LOGGER.info("-------------------Cookie---------------------");
        if (request.getCookies() != null) {
            Cookie[] listCookie = request.getCookies();

            for (int i = 0; i < listCookie.length; i++) {
                Cookie cookie = listCookie[i];
                LOGGER.info("[Cookie] " + cookie.getName() + "=" + cookie.getValue());
            }
        }
        LOGGER.info("-------------------QueryParam---------------------");
        if (request.getParameterNames() != null) {
            Enumeration<String> paramNames = request.getParameterNames();
            while (paramNames.hasMoreElements()) {
                String nameParam = paramNames.nextElement();
                LOGGER.info("[QueryParam] " + nameParam + "=" + request.getParameter(nameParam));
            }
        }
        LOGGER.info("----------------------------------------");

    }

}
