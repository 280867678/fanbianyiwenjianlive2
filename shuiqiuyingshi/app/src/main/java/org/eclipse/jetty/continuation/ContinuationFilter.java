package org.eclipse.jetty.continuation;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

/* loaded from: classes5.dex */
public class ContinuationFilter implements Filter {
    static boolean __debug;
    static boolean _initialized;
    ServletContext _context;
    private boolean _debug;
    private boolean _faux;
    private boolean _filtered;
    private boolean _jetty6;

    /* loaded from: classes5.dex */
    public interface FilteredContinuation extends Continuation {
        boolean enter(ServletResponse servletResponse);

        boolean exit();
    }

    @Override // javax.servlet.Filter
    public void destroy() {
    }

    @Override // javax.servlet.Filter
    public void init(FilterConfig filterConfig) throws ServletException {
        boolean equals = "org.eclipse.jetty.servlet".equals(filterConfig.getClass().getPackage().getName());
        this._context = filterConfig.getServletContext();
        String initParameter = filterConfig.getInitParameter("debug");
        boolean z = false;
        boolean z2 = initParameter != null && Boolean.parseBoolean(initParameter);
        this._debug = z2;
        if (z2) {
            __debug = true;
        }
        String initParameter2 = filterConfig.getInitParameter("jetty6");
        if (initParameter2 == null) {
            initParameter2 = filterConfig.getInitParameter("partial");
        }
        if (initParameter2 != null) {
            this._jetty6 = Boolean.parseBoolean(initParameter2);
        } else {
            this._jetty6 = ContinuationSupport.__jetty6 && !equals;
        }
        String initParameter3 = filterConfig.getInitParameter("faux");
        if (initParameter3 != null) {
            this._faux = Boolean.parseBoolean(initParameter3);
        } else {
            this._faux = !equals && !this._jetty6 && this._context.getMajorVersion() < 3;
        }
        if (this._faux || this._jetty6) {
            z = true;
        }
        this._filtered = z;
        if (this._debug) {
            ServletContext servletContext = this._context;
            servletContext.log("ContinuationFilter  jetty=" + equals + " jetty6=" + this._jetty6 + " faux=" + this._faux + " filtered=" + this._filtered + " servlet3=" + ContinuationSupport.__servlet3);
        }
        _initialized = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
        if (r1.enter(r8) != false) goto L19;
     */
    @Override // javax.servlet.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        Object obj;
        if (this._filtered) {
            Object obj2 = (Continuation) servletRequest.getAttribute(Continuation.ATTRIBUTE);
            if (this._faux && (obj2 == null || !(obj2 instanceof FauxContinuation))) {
                obj = new FauxContinuation(servletRequest);
                servletRequest.setAttribute(Continuation.ATTRIBUTE, obj);
            } else {
                obj = (FilteredContinuation) obj2;
            }
            while (true) {
                boolean z = false;
                while (!z) {
                    z = true;
                    if (obj != null) {
                        try {
                            try {
                            } catch (ContinuationThrowable e) {
                                debug("faux", e);
                                if (obj == null) {
                                    obj = (FilteredContinuation) servletRequest.getAttribute(Continuation.ATTRIBUTE);
                                }
                                if (obj == null) {
                                    continue;
                                } else if (obj.exit()) {
                                }
                            }
                        } catch (Throwable th) {
                            if (obj == null) {
                                obj = (FilteredContinuation) servletRequest.getAttribute(Continuation.ATTRIBUTE);
                            }
                            if (obj != null) {
                                obj.exit();
                            }
                            throw th;
                        }
                    }
                    filterChain.doFilter(servletRequest, servletResponse);
                    if (obj == null) {
                        obj = (FilteredContinuation) servletRequest.getAttribute(Continuation.ATTRIBUTE);
                    }
                    if (obj != null && !obj.exit()) {
                        break;
                    }
                }
                return;
            }
        }
        try {
            filterChain.doFilter(servletRequest, servletResponse);
        } catch (ContinuationThrowable e2) {
            debug("caught", e2);
        }
    }

    private void debug(String str) {
        if (this._debug) {
            this._context.log(str);
        }
    }

    private void debug(String str, Throwable th) {
        if (this._debug) {
            if (th instanceof ContinuationThrowable) {
                ServletContext servletContext = this._context;
                servletContext.log(str + ":" + th);
                return;
            }
            this._context.log(str, th);
        }
    }
}
