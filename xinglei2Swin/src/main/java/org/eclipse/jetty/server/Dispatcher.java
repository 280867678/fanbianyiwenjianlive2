package org.eclipse.jetty.server;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Map.Entry;
import javax.servlet.DispatcherType;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.util.Attributes;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.UrlEncoded;

public class Dispatcher implements RequestDispatcher {
    public static final String __FORWARD_PREFIX = "javax.servlet.forward.";
    public static final String __INCLUDE_PREFIX = "javax.servlet.include.";
    public static final String __JSP_FILE = "org.apache.catalina.jsp_file";
    private final ContextHandler _contextHandler;
    private final String _dQuery;
    private final String _named;
    private final String _path;
    private final String _uri;

    private class ForwardAttributes implements Attributes {
        final Attributes _attr;
        String _contextPath;
        String _pathInfo;
        String _query;
        String _requestURI;
        String _servletPath;

        ForwardAttributes(Attributes attributes) {
            this._attr = attributes;
        }

        public Object getAttribute(String str) {
            if (Dispatcher.this._named == null) {
                if (str.equals(RequestDispatcher.FORWARD_PATH_INFO)) {
                    return this._pathInfo;
                }
                if (str.equals(RequestDispatcher.FORWARD_REQUEST_URI)) {
                    return this._requestURI;
                }
                if (str.equals(RequestDispatcher.FORWARD_SERVLET_PATH)) {
                    return this._servletPath;
                }
                if (str.equals(RequestDispatcher.FORWARD_CONTEXT_PATH)) {
                    return this._contextPath;
                }
                if (str.equals(RequestDispatcher.FORWARD_QUERY_STRING)) {
                    return this._query;
                }
            }
            if (str.startsWith(Dispatcher.__INCLUDE_PREFIX)) {
                return null;
            }
            return this._attr.getAttribute(str);
        }

        public Enumeration getAttributeNames() {
            Collection hashSet = new HashSet();
            Enumeration attributeNames = this._attr.getAttributeNames();
            while (attributeNames.hasMoreElements()) {
                String str = (String) attributeNames.nextElement();
                if (!(str.startsWith(Dispatcher.__INCLUDE_PREFIX) || str.startsWith(Dispatcher.__FORWARD_PREFIX))) {
                    hashSet.add(str);
                }
            }
            if (Dispatcher.this._named == null) {
                String str2 = this._pathInfo;
                str = RequestDispatcher.FORWARD_PATH_INFO;
                if (str2 != null) {
                    hashSet.add(str);
                } else {
                    hashSet.remove(str);
                }
                hashSet.add(RequestDispatcher.FORWARD_REQUEST_URI);
                hashSet.add(RequestDispatcher.FORWARD_SERVLET_PATH);
                hashSet.add(RequestDispatcher.FORWARD_CONTEXT_PATH);
                str2 = this._query;
                str = RequestDispatcher.FORWARD_QUERY_STRING;
                if (str2 != null) {
                    hashSet.add(str);
                } else {
                    hashSet.remove(str);
                }
            }
            return Collections.enumeration(hashSet);
        }

        public void setAttribute(String str, Object obj) {
            if (Dispatcher.this._named == null && str.startsWith("javax.servlet.")) {
                if (str.equals(RequestDispatcher.FORWARD_PATH_INFO)) {
                    this._pathInfo = (String) obj;
                } else if (str.equals(RequestDispatcher.FORWARD_REQUEST_URI)) {
                    this._requestURI = (String) obj;
                } else if (str.equals(RequestDispatcher.FORWARD_SERVLET_PATH)) {
                    this._servletPath = (String) obj;
                } else if (str.equals(RequestDispatcher.FORWARD_CONTEXT_PATH)) {
                    this._contextPath = (String) obj;
                } else if (str.equals(RequestDispatcher.FORWARD_QUERY_STRING)) {
                    this._query = (String) obj;
                } else if (obj == null) {
                    this._attr.removeAttribute(str);
                } else {
                    this._attr.setAttribute(str, obj);
                }
            } else if (obj == null) {
                this._attr.removeAttribute(str);
            } else {
                this._attr.setAttribute(str, obj);
            }
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("FORWARD+");
            stringBuilder.append(this._attr.toString());
            return stringBuilder.toString();
        }

        public void clearAttributes() {
            throw new IllegalStateException();
        }

        public void removeAttribute(String str) {
            setAttribute(str, null);
        }
    }

    private class IncludeAttributes implements Attributes {
        final Attributes _attr;
        String _contextPath;
        String _pathInfo;
        String _query;
        String _requestURI;
        String _servletPath;

        IncludeAttributes(Attributes attributes) {
            this._attr = attributes;
        }

        public Object getAttribute(String str) {
            if (Dispatcher.this._named == null) {
                if (str.equals(RequestDispatcher.INCLUDE_PATH_INFO)) {
                    return this._pathInfo;
                }
                if (str.equals(RequestDispatcher.INCLUDE_SERVLET_PATH)) {
                    return this._servletPath;
                }
                if (str.equals(RequestDispatcher.INCLUDE_CONTEXT_PATH)) {
                    return this._contextPath;
                }
                if (str.equals(RequestDispatcher.INCLUDE_QUERY_STRING)) {
                    return this._query;
                }
                if (str.equals(RequestDispatcher.INCLUDE_REQUEST_URI)) {
                    return this._requestURI;
                }
            } else if (str.startsWith(Dispatcher.__INCLUDE_PREFIX)) {
                return null;
            }
            return this._attr.getAttribute(str);
        }

        public Enumeration getAttributeNames() {
            Collection hashSet = new HashSet();
            Enumeration attributeNames = this._attr.getAttributeNames();
            while (attributeNames.hasMoreElements()) {
                String str = (String) attributeNames.nextElement();
                if (!str.startsWith(Dispatcher.__INCLUDE_PREFIX)) {
                    hashSet.add(str);
                }
            }
            if (Dispatcher.this._named == null) {
                String str2 = this._pathInfo;
                str = RequestDispatcher.INCLUDE_PATH_INFO;
                if (str2 != null) {
                    hashSet.add(str);
                } else {
                    hashSet.remove(str);
                }
                hashSet.add(RequestDispatcher.INCLUDE_REQUEST_URI);
                hashSet.add(RequestDispatcher.INCLUDE_SERVLET_PATH);
                hashSet.add(RequestDispatcher.INCLUDE_CONTEXT_PATH);
                str2 = this._query;
                str = RequestDispatcher.INCLUDE_QUERY_STRING;
                if (str2 != null) {
                    hashSet.add(str);
                } else {
                    hashSet.remove(str);
                }
            }
            return Collections.enumeration(hashSet);
        }

        public void setAttribute(String str, Object obj) {
            if (Dispatcher.this._named == null && str.startsWith("javax.servlet.")) {
                if (str.equals(RequestDispatcher.INCLUDE_PATH_INFO)) {
                    this._pathInfo = (String) obj;
                } else if (str.equals(RequestDispatcher.INCLUDE_REQUEST_URI)) {
                    this._requestURI = (String) obj;
                } else if (str.equals(RequestDispatcher.INCLUDE_SERVLET_PATH)) {
                    this._servletPath = (String) obj;
                } else if (str.equals(RequestDispatcher.INCLUDE_CONTEXT_PATH)) {
                    this._contextPath = (String) obj;
                } else if (str.equals(RequestDispatcher.INCLUDE_QUERY_STRING)) {
                    this._query = (String) obj;
                } else if (obj == null) {
                    this._attr.removeAttribute(str);
                } else {
                    this._attr.setAttribute(str, obj);
                }
            } else if (obj == null) {
                this._attr.removeAttribute(str);
            } else {
                this._attr.setAttribute(str, obj);
            }
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("INCLUDE+");
            stringBuilder.append(this._attr.toString());
            return stringBuilder.toString();
        }

        public void clearAttributes() {
            throw new IllegalStateException();
        }

        public void removeAttribute(String str) {
            setAttribute(str, null);
        }
    }

    public Dispatcher(ContextHandler contextHandler, String str, String str2, String str3) {
        this._contextHandler = contextHandler;
        this._uri = str;
        this._path = str2;
        this._dQuery = str3;
        this._named = null;
    }

    public Dispatcher(ContextHandler contextHandler, String str) throws IllegalStateException {
        this._contextHandler = contextHandler;
        this._named = str;
        this._uri = null;
        this._path = null;
        this._dQuery = null;
    }

    public void forward(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        forward(servletRequest, servletResponse, DispatcherType.FORWARD);
    }

    public void error(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        forward(servletRequest, servletResponse, DispatcherType.ERROR);
    }

    public void include(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        Request request = servletRequest instanceof Request ? (Request) servletRequest : AbstractHttpConnection.getCurrentConnection().getRequest();
        if (!(servletRequest instanceof HttpServletRequest)) {
            servletRequest = new ServletRequestHttpWrapper(servletRequest);
        }
        if (!(servletResponse instanceof HttpServletResponse)) {
            servletResponse = new ServletResponseHttpWrapper(servletResponse);
        }
        DispatcherType dispatcherType = request.getDispatcherType();
        Attributes attributes = request.getAttributes();
        MultiMap parameters = request.getParameters();
        try {
            request.setDispatcherType(DispatcherType.INCLUDE);
            request.getConnection().include();
            if (this._named != null) {
                this._contextHandler.handle(this._named, request, (HttpServletRequest) servletRequest, (HttpServletResponse) servletResponse);
            } else {
                String str = this._dQuery;
                if (str != null) {
                    if (parameters == null) {
                        request.extractParameters();
                        parameters = request.getParameters();
                    }
                    MultiMap multiMap = new MultiMap();
                    UrlEncoded.decodeTo(str, multiMap, request.getCharacterEncoding());
                    if (parameters != null && parameters.size() > 0) {
                        for (Entry entry : parameters.entrySet()) {
                            String str2 = (String) entry.getKey();
                            Object value = entry.getValue();
                            for (int i = 0; i < LazyList.size(value); i++) {
                                multiMap.add(str2, LazyList.get(value, i));
                            }
                        }
                    }
                    request.setParameters(multiMap);
                }
                Attributes includeAttributes = new IncludeAttributes(attributes);
                includeAttributes._requestURI = this._uri;
                includeAttributes._contextPath = this._contextHandler.getContextPath();
                includeAttributes._servletPath = null;
                includeAttributes._pathInfo = this._path;
                includeAttributes._query = str;
                request.setAttributes(includeAttributes);
                this._contextHandler.handle(this._path, request, (HttpServletRequest) servletRequest, (HttpServletResponse) servletResponse);
            }
            request.setAttributes(attributes);
            request.getConnection().included();
            request.setParameters(parameters);
            request.setDispatcherType(dispatcherType);
        } catch (Throwable th) {
            request.setAttributes(attributes);
            request.getConnection().included();
            request.setParameters(parameters);
            request.setDispatcherType(dispatcherType);
        }
    }

    protected void forward(ServletRequest servletRequest, ServletResponse servletResponse, DispatcherType dispatcherType) throws ServletException, IOException {
        String str = RequestDispatcher.FORWARD_REQUEST_URI;
        Request request = servletRequest instanceof Request ? (Request) servletRequest : AbstractHttpConnection.getCurrentConnection().getRequest();
        Response response = request.getResponse();
        servletResponse.resetBuffer();
        response.fwdReset();
        if (!(servletRequest instanceof HttpServletRequest)) {
            servletRequest = new ServletRequestHttpWrapper(servletRequest);
        }
        if (!(servletResponse instanceof HttpServletResponse)) {
            servletResponse = new ServletResponseHttpWrapper(servletResponse);
        }
        boolean isHandled = request.isHandled();
        String requestURI = request.getRequestURI();
        String contextPath = request.getContextPath();
        String servletPath = request.getServletPath();
        String pathInfo = request.getPathInfo();
        String queryString = request.getQueryString();
        Attributes attributes = request.getAttributes();
        DispatcherType dispatcherType2 = request.getDispatcherType();
        MultiMap parameters = request.getParameters();
        try {
            request.setHandled(false);
            request.setDispatcherType(dispatcherType);
            if (this._named != null) {
                this._contextHandler.handle(this._named, request, (HttpServletRequest) servletRequest, (HttpServletResponse) servletResponse);
            } else {
                dispatcherType = this._dQuery;
                if (dispatcherType != null) {
                    if (parameters == null) {
                        request.extractParameters();
                        parameters = request.getParameters();
                    }
                    request.mergeQueryString(dispatcherType);
                }
                dispatcherType = new ForwardAttributes(attributes);
                if (attributes.getAttribute(str) != null) {
                    dispatcherType._pathInfo = (String) attributes.getAttribute(RequestDispatcher.FORWARD_PATH_INFO);
                    dispatcherType._query = (String) attributes.getAttribute(RequestDispatcher.FORWARD_QUERY_STRING);
                    dispatcherType._requestURI = (String) attributes.getAttribute(str);
                    dispatcherType._contextPath = (String) attributes.getAttribute(RequestDispatcher.FORWARD_CONTEXT_PATH);
                    dispatcherType._servletPath = (String) attributes.getAttribute(RequestDispatcher.FORWARD_SERVLET_PATH);
                } else {
                    dispatcherType._pathInfo = pathInfo;
                    dispatcherType._query = queryString;
                    dispatcherType._requestURI = requestURI;
                    dispatcherType._contextPath = contextPath;
                    dispatcherType._servletPath = servletPath;
                }
                request.setRequestURI(this._uri);
                request.setContextPath(this._contextHandler.getContextPath());
                request.setServletPath(null);
                request.setPathInfo(this._uri);
                request.setAttributes(dispatcherType);
                this._contextHandler.handle(this._path, request, (HttpServletRequest) servletRequest, (HttpServletResponse) servletResponse);
                if (request.getAsyncContinuation().isAsyncStarted() == null) {
                    commitResponse(servletResponse, request);
                }
            }
            request.setHandled(isHandled);
            request.setRequestURI(requestURI);
            request.setContextPath(contextPath);
            request.setServletPath(servletPath);
            request.setPathInfo(pathInfo);
            request.setAttributes(attributes);
            request.setParameters(parameters);
            request.setQueryString(queryString);
            request.setDispatcherType(dispatcherType2);
        } catch (Throwable th) {
            request.setHandled(isHandled);
            request.setRequestURI(requestURI);
            request.setContextPath(contextPath);
            request.setServletPath(servletPath);
            request.setPathInfo(pathInfo);
            request.setAttributes(attributes);
            request.setParameters(parameters);
            request.setQueryString(queryString);
            request.setDispatcherType(dispatcherType2);
        }
    }

    private void commitResponse(javax.servlet.ServletResponse r1, org.eclipse.jetty.server.Request r2) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r2 = r2.getResponse();
        r2 = r2.isWriting();
        if (r2 == 0) goto L_0x001a;
    L_0x000a:
        r2 = r1.getWriter();	 Catch:{ IllegalStateException -> 0x0012 }
        r2.close();	 Catch:{ IllegalStateException -> 0x0012 }
        goto L_0x0029;
    L_0x0012:
        r1 = r1.getOutputStream();
        r1.close();
        goto L_0x0029;
    L_0x001a:
        r2 = r1.getOutputStream();	 Catch:{ IllegalStateException -> 0x0022 }
        r2.close();	 Catch:{ IllegalStateException -> 0x0022 }
        goto L_0x0029;
    L_0x0022:
        r1 = r1.getWriter();
        r1.close();
    L_0x0029:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.Dispatcher.commitResponse(javax.servlet.ServletResponse, org.eclipse.jetty.server.Request):void");
    }
}
