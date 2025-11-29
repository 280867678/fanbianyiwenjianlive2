package org.eclipse.jetty.servlet;

import java.io.IOException;
import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p576e.AbstractC20925e;

/* loaded from: classes.dex */
public class JspPropertyGroupServlet extends GenericServlet {
    public static final String NAME = "__org.eclipse.jetty.servlet.JspPropertyGroupServlet__";
    private static final long serialVersionUID = 3681783214726776945L;
    private final C20751d _contextHandler;
    private C20840f _dftServlet;
    private C20840f _jspServlet;
    private final C20837e _servletHandler;
    private boolean _starJspMapped;

    public JspPropertyGroupServlet(C20751d dVar, C20837e eVar) {
        this._contextHandler = dVar;
        this._servletHandler = eVar;
    }

    @Override // javax.servlet.GenericServlet
    public void init() throws ServletException {
        String str;
        C20844g[] f;
        C20844g b = this._servletHandler.m3737b("*.jsp");
        if (b != null) {
            this._starJspMapped = true;
            C20844g gVar = b;
            for (C20844g gVar2 : this._servletHandler.m3725f()) {
                String[] a = gVar2.m3661a();
                if (a != null) {
                    C20844g gVar3 = gVar;
                    for (String str2 : a) {
                        if ("*.jsp".equals(str2) && !NAME.equals(gVar2.m3656b())) {
                            gVar3 = gVar2;
                        }
                    }
                    gVar = gVar3;
                }
            }
            str = gVar.m3656b();
        } else {
            str = "jsp";
        }
        this._jspServlet = this._servletHandler.m3730c(str);
        C20844g b2 = this._servletHandler.m3737b("/");
        this._dftServlet = this._servletHandler.m3730c(b2 != null ? b2.m3656b() : "default");
    }

    @Override // javax.servlet.GenericServlet, javax.servlet.Servlet
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        String str;
        String str2;
        if (servletRequest instanceof HttpServletRequest) {
            HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
            if (httpServletRequest.mo3907a(RequestDispatcher.f59331f) != null) {
                str2 = (String) httpServletRequest.mo3907a(RequestDispatcher.f59334i);
                str = (String) httpServletRequest.mo3907a(RequestDispatcher.f59333h);
                if (str2 == null) {
                    str2 = httpServletRequest.mo3908O();
                    str = httpServletRequest.mo3909F();
                }
            } else {
                str2 = httpServletRequest.mo3908O();
                str = httpServletRequest.mo3909F();
            }
            String a = C20977w.m2928a(str2, str);
            if (a.endsWith("/")) {
                this._dftServlet.m3683v().service(servletRequest, servletResponse);
            } else if (!this._starJspMapped || !a.toLowerCase().endsWith(".jsp")) {
                AbstractC20925e j = this._contextHandler.m4462j(a);
                if (j == null || !j.mo3326c()) {
                    this._jspServlet.m3683v().service(servletRequest, servletResponse);
                } else {
                    this._dftServlet.m3683v().service(servletRequest, servletResponse);
                }
            } else {
                this._jspServlet.m3683v().service(servletRequest, servletResponse);
            }
        } else {
            throw new ServletException("Request not HttpServletRequest");
        }
    }
}
