package org.eclipse.jetty.servlet;

import java.io.IOException;
import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.resource.Resource;

public class JspPropertyGroupServlet extends GenericServlet {
    public static final String NAME = "__org.eclipse.jetty.servlet.JspPropertyGroupServlet__";
    private static final long serialVersionUID = 3681783214726776945L;
    private final ContextHandler _contextHandler;
    private ServletHolder _dftServlet;
    private ServletHolder _jspServlet;
    private final ServletHandler _servletHandler;
    private boolean _starJspMapped;

    public JspPropertyGroupServlet(ContextHandler contextHandler, ServletHandler servletHandler) {
        this._contextHandler = contextHandler;
        this._servletHandler = servletHandler;
    }

    public void init() throws ServletException {
        String servletName;
        String str = "*.jsp";
        ServletMapping servletMapping = this._servletHandler.getServletMapping(str);
        if (servletMapping != null) {
            this._starJspMapped = true;
            ServletMapping servletMapping2 = servletMapping;
            for (ServletMapping servletMapping3 : this._servletHandler.getServletMappings()) {
                String[] pathSpecs = servletMapping3.getPathSpecs();
                if (pathSpecs != null) {
                    ServletMapping servletMapping4 = servletMapping2;
                    for (Object equals : pathSpecs) {
                        if (str.equals(equals)) {
                            if (!NAME.equals(servletMapping3.getServletName())) {
                                servletMapping4 = servletMapping3;
                            }
                        }
                    }
                    servletMapping2 = servletMapping4;
                }
            }
            servletName = servletMapping2.getServletName();
        } else {
            servletName = "jsp";
        }
        this._jspServlet = this._servletHandler.getServlet(servletName);
        servletMapping = this._servletHandler.getServletMapping("/");
        this._dftServlet = this._servletHandler.getServlet(servletMapping != null ? servletMapping.getServletName() : "default");
    }

    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        if (servletRequest instanceof HttpServletRequest) {
            String str;
            String str2;
            HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
            if (httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_REQUEST_URI) != null) {
                str = (String) httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_SERVLET_PATH);
                str2 = (String) httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_PATH_INFO);
                if (str == null) {
                    str = httpServletRequest.getServletPath();
                    str2 = httpServletRequest.getPathInfo();
                }
            } else {
                str = httpServletRequest.getServletPath();
                str2 = httpServletRequest.getPathInfo();
            }
            String addPaths = URIUtil.addPaths(str, str2);
            if (addPaths.endsWith("/")) {
                this._dftServlet.getServlet().service(servletRequest, servletResponse);
                return;
            } else if (this._starJspMapped && addPaths.toLowerCase().endsWith(".jsp")) {
                this._jspServlet.getServlet().service(servletRequest, servletResponse);
                return;
            } else {
                Resource resource = this._contextHandler.getResource(addPaths);
                if (resource == null || !resource.isDirectory()) {
                    this._jspServlet.getServlet().service(servletRequest, servletResponse);
                    return;
                } else {
                    this._dftServlet.getServlet().service(servletRequest, servletResponse);
                    return;
                }
            }
        }
        throw new ServletException("Request not HttpServletRequest");
    }
}
