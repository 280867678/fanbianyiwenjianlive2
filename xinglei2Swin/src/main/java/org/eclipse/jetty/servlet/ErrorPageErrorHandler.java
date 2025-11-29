package org.eclipse.jetty.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.HttpMethods;
import org.eclipse.jetty.server.AbstractHttpConnection;
import org.eclipse.jetty.server.Dispatcher;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.handler.ErrorHandler;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class ErrorPageErrorHandler extends ErrorHandler {
    public static final String ERROR_PAGE = "org.eclipse.jetty.server.error_page";
    public static final String GLOBAL_ERROR_PAGE = "org.eclipse.jetty.server.error_page.global";
    private static final Logger LOG = Log.getLogger(ErrorPageErrorHandler.class);
    private final List<ErrorCodeRange> _errorPageList = new ArrayList();
    private final Map<String, String> _errorPages = new HashMap();
    protected ServletContext _servletContext;

    private class ErrorCodeRange {
        private int _from;
        private int _to;
        private String _uri;

        ErrorCodeRange(int i, int i2, String str) throws IllegalArgumentException {
            if (i <= i2) {
                this._from = i;
                this._to = i2;
                this._uri = str;
                return;
            }
            throw new IllegalArgumentException("from>to");
        }

        boolean isInRange(int i) {
            return i >= this._from && i <= this._to;
        }

        String getUri() {
            return this._uri;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("from: ");
            stringBuilder.append(this._from);
            stringBuilder.append(",to: ");
            stringBuilder.append(this._to);
            stringBuilder.append(",uri: ");
            stringBuilder.append(this._uri);
            return stringBuilder.toString();
        }
    }

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        String method = httpServletRequest.getMethod();
        if (method.equals(HttpMethods.GET) || method.equals(HttpMethods.POST) || method.equals("HEAD")) {
            if (this._errorPages != null) {
                method = null;
                Class cls = (Class) httpServletRequest.getAttribute(RequestDispatcher.ERROR_EXCEPTION_TYPE);
                if (ServletException.class.equals(cls)) {
                    method = (String) this._errorPages.get(cls.getName());
                    if (method == null) {
                        Object obj = (Throwable) httpServletRequest.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
                        while (obj instanceof ServletException) {
                            obj = ((ServletException) obj).getRootCause();
                        }
                        if (obj != null) {
                            cls = obj.getClass();
                        }
                    }
                }
                while (method == null && cls != null) {
                    method = (String) this._errorPages.get(cls.getName());
                    cls = cls.getSuperclass();
                }
                if (method == null) {
                    Integer num = (Integer) httpServletRequest.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
                    if (num != null) {
                        method = (String) this._errorPages.get(Integer.toString(num.intValue()));
                        if (method == null && this._errorPageList != null) {
                            for (int i = 0; i < this._errorPageList.size(); i++) {
                                ErrorCodeRange errorCodeRange = (ErrorCodeRange) this._errorPageList.get(i);
                                if (errorCodeRange.isInRange(num.intValue())) {
                                    method = errorCodeRange.getUri();
                                    break;
                                }
                            }
                        }
                    }
                }
                if (method == null) {
                    method = (String) this._errorPages.get(GLOBAL_ERROR_PAGE);
                }
                if (method != null) {
                    String str2 = ERROR_PAGE;
                    String str3 = (String) httpServletRequest.getAttribute(str2);
                    if (str3 == null || !str3.equals(method)) {
                        httpServletRequest.setAttribute(str2, method);
                        Dispatcher dispatcher = (Dispatcher) this._servletContext.getRequestDispatcher(method);
                        if (dispatcher != null) {
                            try {
                                dispatcher.error(httpServletRequest, httpServletResponse);
                                return;
                            } catch (String str4) {
                                LOG.warn(Log.EXCEPTION, str4);
                                return;
                            }
                        }
                        Logger logger = LOG;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("No error page ");
                        stringBuilder.append(method);
                        logger.warn(stringBuilder.toString(), new Object[0]);
                    }
                }
            }
            super.handle(str4, request, httpServletRequest, httpServletResponse);
            return;
        }
        AbstractHttpConnection.getCurrentConnection().getRequest().setHandled(true);
    }

    public Map<String, String> getErrorPages() {
        return this._errorPages;
    }

    public void setErrorPages(Map<String, String> map) {
        this._errorPages.clear();
        if (map != null) {
            this._errorPages.putAll(map);
        }
    }

    public void addErrorPage(Class<? extends Throwable> cls, String str) {
        this._errorPages.put(cls.getName(), str);
    }

    public void addErrorPage(String str, String str2) {
        this._errorPages.put(str, str2);
    }

    public void addErrorPage(int i, String str) {
        this._errorPages.put(Integer.toString(i), str);
    }

    public void addErrorPage(int i, int i2, String str) {
        this._errorPageList.add(new ErrorCodeRange(i, i2, str));
    }

    protected void doStart() throws Exception {
        super.doStart();
        this._servletContext = ContextHandler.getCurrentContext();
    }

    protected void doStop() throws Exception {
        super.doStop();
    }
}
