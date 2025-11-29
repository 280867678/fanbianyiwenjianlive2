package org.eclipse.jetty.servlet;

import com.amazonaws.services.s3.internal.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.Servlet;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration.Dynamic;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletSecurityElement;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.http.PathMap.Entry;
import org.eclipse.jetty.security.IdentityService;
import org.eclipse.jetty.security.SecurityHandler;
import org.eclipse.jetty.server.AbstractHttpConnection;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.server.handler.ScopedHandler;
import org.eclipse.jetty.servlet.Holder.Source;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class ServletHandler extends ScopedHandler {
    private static final Logger LOG = Log.getLogger(ServletHandler.class);
    public static final String __DEFAULT_SERVLET = "default";
    protected final ConcurrentMap<String, FilterChain>[] _chainCache = new ConcurrentMap[31];
    protected final Queue<String>[] _chainLRU = new Queue[31];
    private ServletContextHandler _contextHandler;
    private boolean _filterChainsCached = true;
    private FilterMapping[] _filterMappings;
    private final Map<String, FilterHolder> _filterNameMap = new HashMap();
    private MultiMap<String> _filterNameMappings;
    private List<FilterMapping> _filterPathMappings;
    private FilterHolder[] _filters = new FilterHolder[0];
    private IdentityService _identityService;
    private int _matchAfterIndex = -1;
    private int _matchBeforeIndex = -1;
    private int _maxFilterChainsCacheSize = 512;
    private Context _servletContext;
    private ServletMapping[] _servletMappings;
    private final Map<String, ServletHolder> _servletNameMap = new HashMap();
    private PathMap _servletPathMap;
    private ServletHolder[] _servlets = new ServletHolder[0];
    private boolean _startWithUnavailable = false;

    private class CachedChain implements FilterChain {
        FilterHolder _filterHolder;
        CachedChain _next;
        ServletHolder _servletHolder;

        CachedChain(Object obj, ServletHolder servletHolder) {
            if (LazyList.size(obj) > 0) {
                this._filterHolder = (FilterHolder) LazyList.get(obj, 0);
                this._next = new CachedChain(LazyList.remove(obj, 0), servletHolder);
                return;
            }
            this._servletHolder = servletHolder;
        }

        public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse) throws IOException, ServletException {
            Request request = servletRequest instanceof Request ? (Request) servletRequest : AbstractHttpConnection.getCurrentConnection().getRequest();
            if (this._filterHolder != null) {
                if (ServletHandler.LOG.isDebugEnabled()) {
                    Logger access$000 = ServletHandler.LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("call filter ");
                    stringBuilder.append(this._filterHolder);
                    access$000.debug(stringBuilder.toString(), new Object[0]);
                }
                Filter filter = this._filterHolder.getFilter();
                if (this._filterHolder.isAsyncSupported()) {
                    filter.doFilter(servletRequest, servletResponse, this._next);
                } else if (request.isAsyncSupported()) {
                    try {
                        request.setAsyncSupported(false);
                        filter.doFilter(servletRequest, servletResponse, this._next);
                    } finally {
                        request.setAsyncSupported(true);
                    }
                } else {
                    filter.doFilter(servletRequest, servletResponse, this._next);
                }
                return;
            }
            HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
            if (this._servletHolder != null) {
                if (ServletHandler.LOG.isDebugEnabled()) {
                    access$000 = ServletHandler.LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("call servlet ");
                    stringBuilder.append(this._servletHolder);
                    access$000.debug(stringBuilder.toString(), new Object[0]);
                }
                this._servletHolder.handle(request, servletRequest, servletResponse);
            } else if (ServletHandler.this.getHandler() == null) {
                ServletHandler.this.notFound(httpServletRequest, (HttpServletResponse) servletResponse);
            } else {
                ServletHandler.this.nextHandle(URIUtil.addPaths(httpServletRequest.getServletPath(), httpServletRequest.getPathInfo()), request, httpServletRequest, (HttpServletResponse) servletResponse);
            }
        }

        public String toString() {
            if (this._filterHolder != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this._filterHolder);
                stringBuilder.append("->");
                stringBuilder.append(this._next.toString());
                return stringBuilder.toString();
            }
            Holder holder = this._servletHolder;
            return holder != null ? holder.toString() : Constants.NULL_VERSION_ID;
        }
    }

    private class Chain implements FilterChain {
        final Request _baseRequest;
        final Object _chain;
        int _filter = null;
        final ServletHolder _servletHolder;

        Chain(Request request, Object obj, ServletHolder servletHolder) {
            this._baseRequest = request;
            this._chain = obj;
            this._servletHolder = servletHolder;
        }

        public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse) throws IOException, ServletException {
            if (ServletHandler.LOG.isDebugEnabled()) {
                Logger access$000 = ServletHandler.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("doFilter ");
                stringBuilder.append(this._filter);
                access$000.debug(stringBuilder.toString(), new Object[0]);
            }
            if (this._filter < LazyList.size(this._chain)) {
                Object obj = this._chain;
                int i = this._filter;
                this._filter = i + 1;
                FilterHolder filterHolder = (FilterHolder) LazyList.get(obj, i);
                if (ServletHandler.LOG.isDebugEnabled()) {
                    Logger access$0002 = ServletHandler.LOG;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("call filter ");
                    stringBuilder2.append(filterHolder);
                    access$0002.debug(stringBuilder2.toString(), new Object[0]);
                }
                Filter filter = filterHolder.getFilter();
                if (!filterHolder.isAsyncSupported()) {
                    if (this._baseRequest.isAsyncSupported()) {
                        try {
                            this._baseRequest.setAsyncSupported(false);
                            filter.doFilter(servletRequest, servletResponse, this);
                            return;
                        } finally {
                            this._baseRequest.setAsyncSupported(true);
                        }
                    }
                }
                filter.doFilter(servletRequest, servletResponse, this);
                return;
            }
            HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
            if (this._servletHolder != null) {
                if (ServletHandler.LOG.isDebugEnabled()) {
                    access$000 = ServletHandler.LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("call servlet ");
                    stringBuilder.append(this._servletHolder);
                    access$000.debug(stringBuilder.toString(), new Object[0]);
                }
                this._servletHolder.handle(this._baseRequest, servletRequest, servletResponse);
            } else if (ServletHandler.this.getHandler() == null) {
                ServletHandler.this.notFound(httpServletRequest, (HttpServletResponse) servletResponse);
            } else {
                ServletHandler.this.nextHandle(URIUtil.addPaths(httpServletRequest.getServletPath(), httpServletRequest.getPathInfo()), servletRequest instanceof Request ? (Request) servletRequest : AbstractHttpConnection.getCurrentConnection().getRequest(), httpServletRequest, (HttpServletResponse) servletResponse);
            }
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < LazyList.size(this._chain); i++) {
                stringBuilder.append(LazyList.get(this._chain, i).toString());
                stringBuilder.append("->");
            }
            stringBuilder.append(this._servletHolder);
            return stringBuilder.toString();
        }
    }

    public void doHandle(java.lang.String r1, org.eclipse.jetty.server.Request r2, javax.servlet.http.HttpServletRequest r3, javax.servlet.http.HttpServletResponse r4) throws java.io.IOException, javax.servlet.ServletException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.eclipse.jetty.servlet.ServletHandler.doHandle(java.lang.String, org.eclipse.jetty.server.Request, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r12.getDispatcherType();
        r1 = r12.getUserIdentityScope();
        r1 = (org.eclipse.jetty.servlet.ServletHolder) r1;
        r2 = "/";
        r2 = r11.startsWith(r2);
        r3 = 0;
        if (r2 == 0) goto L_0x0021;
    L_0x0013:
        if (r1 == 0) goto L_0x002e;
    L_0x0015:
        r2 = r10._filterMappings;
        if (r2 == 0) goto L_0x002e;
    L_0x0019:
        r2 = r2.length;
        if (r2 <= 0) goto L_0x002e;
    L_0x001c:
        r3 = r10.getFilterChain(r12, r11, r1);
        goto L_0x002e;
    L_0x0021:
        if (r1 == 0) goto L_0x002e;
    L_0x0023:
        r2 = r10._filterMappings;
        if (r2 == 0) goto L_0x002e;
    L_0x0027:
        r2 = r2.length;
        if (r2 <= 0) goto L_0x002e;
    L_0x002a:
        r3 = r10.getFilterChain(r12, r3, r1);
    L_0x002e:
        r2 = LOG;
        r4 = 1;
        r5 = new java.lang.Object[r4];
        r6 = 0;
        r5[r6] = r3;
        r7 = "chain={}";
        r2.debug(r7, r5);
        r2 = 500; // 0x1f4 float:7.0E-43 double:2.47E-321;
        r5 = "javax.servlet.error.exception";
        r7 = "Response already committed for handling ";
        r8 = "javax.servlet.error.exception_type";
        if (r1 != 0) goto L_0x0053;
    L_0x0045:
        r3 = r10.getHandler();	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        if (r3 != 0) goto L_0x004f;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x004b:
        r10.notFound(r13, r14);	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        goto L_0x0076;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x004f:
        r10.nextHandle(r11, r12, r13, r14);	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        goto L_0x0076;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x0053:
        r11 = r13 instanceof org.eclipse.jetty.server.ServletRequestHttpWrapper;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        if (r11 == 0) goto L_0x005f;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x0057:
        r11 = r13;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        r11 = (org.eclipse.jetty.server.ServletRequestHttpWrapper) r11;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        r11 = r11.getRequest();	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        goto L_0x0060;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x005f:
        r11 = r13;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x0060:
        r9 = r14 instanceof org.eclipse.jetty.server.ServletResponseHttpWrapper;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        if (r9 == 0) goto L_0x006c;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x0064:
        r9 = r14;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        r9 = (org.eclipse.jetty.server.ServletResponseHttpWrapper) r9;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        r9 = r9.getResponse();	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        goto L_0x006d;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x006c:
        r9 = r14;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x006d:
        if (r3 == 0) goto L_0x0073;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x006f:
        r3.doFilter(r11, r9);	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
        goto L_0x0076;	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x0073:
        r1.handle(r12, r11, r9);	 Catch:{ EofException -> 0x01ba, RuntimeIOException -> 0x01b8, ContinuationThrowable -> 0x01b6, Exception -> 0x00dc, Error -> 0x0080 }
    L_0x0076:
        if (r1 == 0) goto L_0x01ac;
    L_0x0078:
        r12.setHandled(r4);
        goto L_0x01ac;
    L_0x007d:
        r11 = move-exception;
        goto L_0x01bc;
    L_0x0080:
        r11 = move-exception;
        r3 = javax.servlet.DispatcherType.REQUEST;	 Catch:{ all -> 0x007d }
        r3 = r3.equals(r0);	 Catch:{ all -> 0x007d }
        if (r3 != 0) goto L_0x0093;	 Catch:{ all -> 0x007d }
    L_0x0089:
        r3 = javax.servlet.DispatcherType.ASYNC;	 Catch:{ all -> 0x007d }
        r0 = r3.equals(r0);	 Catch:{ all -> 0x007d }
        if (r0 == 0) goto L_0x0092;	 Catch:{ all -> 0x007d }
    L_0x0091:
        goto L_0x0093;	 Catch:{ all -> 0x007d }
    L_0x0092:
        throw r11;	 Catch:{ all -> 0x007d }
    L_0x0093:
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x007d }
        r3.<init>();	 Catch:{ all -> 0x007d }
        r9 = "Error for ";	 Catch:{ all -> 0x007d }
        r3.append(r9);	 Catch:{ all -> 0x007d }
        r9 = r13.getRequestURI();	 Catch:{ all -> 0x007d }
        r3.append(r9);	 Catch:{ all -> 0x007d }
        r3 = r3.toString();	 Catch:{ all -> 0x007d }
        r0.warn(r3, r11);	 Catch:{ all -> 0x007d }
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r0 = r0.isDebugEnabled();	 Catch:{ all -> 0x007d }
        if (r0 == 0) goto L_0x00c0;	 Catch:{ all -> 0x007d }
    L_0x00b5:
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r3 = r13.toString();	 Catch:{ all -> 0x007d }
        r6 = new java.lang.Object[r6];	 Catch:{ all -> 0x007d }
        r0.debug(r3, r6);	 Catch:{ all -> 0x007d }
    L_0x00c0:
        r0 = r14.isCommitted();	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x00d4;	 Catch:{ all -> 0x007d }
    L_0x00c6:
        r0 = r11.getClass();	 Catch:{ all -> 0x007d }
        r13.setAttribute(r8, r0);	 Catch:{ all -> 0x007d }
        r13.setAttribute(r5, r11);	 Catch:{ all -> 0x007d }
        r14.sendError(r2);	 Catch:{ all -> 0x007d }
        goto L_0x00d9;	 Catch:{ all -> 0x007d }
    L_0x00d4:
        r13 = LOG;	 Catch:{ all -> 0x007d }
        r13.debug(r7, r11);	 Catch:{ all -> 0x007d }
    L_0x00d9:
        if (r1 == 0) goto L_0x01ac;	 Catch:{ all -> 0x007d }
    L_0x00db:
        goto L_0x0078;	 Catch:{ all -> 0x007d }
    L_0x00dc:
        r11 = move-exception;	 Catch:{ all -> 0x007d }
        r3 = javax.servlet.DispatcherType.REQUEST;	 Catch:{ all -> 0x007d }
        r3 = r3.equals(r0);	 Catch:{ all -> 0x007d }
        if (r3 != 0) goto L_0x0103;	 Catch:{ all -> 0x007d }
    L_0x00e5:
        r3 = javax.servlet.DispatcherType.ASYNC;	 Catch:{ all -> 0x007d }
        r0 = r3.equals(r0);	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x0103;	 Catch:{ all -> 0x007d }
    L_0x00ed:
        r0 = r11 instanceof java.io.IOException;	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x0100;	 Catch:{ all -> 0x007d }
    L_0x00f1:
        r0 = r11 instanceof java.lang.RuntimeException;	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x00fd;	 Catch:{ all -> 0x007d }
    L_0x00f5:
        r0 = r11 instanceof javax.servlet.ServletException;	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x00fa;	 Catch:{ all -> 0x007d }
    L_0x00f9:
        goto L_0x0103;	 Catch:{ all -> 0x007d }
    L_0x00fa:
        r11 = (javax.servlet.ServletException) r11;	 Catch:{ all -> 0x007d }
        throw r11;	 Catch:{ all -> 0x007d }
    L_0x00fd:
        r11 = (java.lang.RuntimeException) r11;	 Catch:{ all -> 0x007d }
        throw r11;	 Catch:{ all -> 0x007d }
    L_0x0100:
        r11 = (java.io.IOException) r11;	 Catch:{ all -> 0x007d }
        throw r11;	 Catch:{ all -> 0x007d }
    L_0x0103:
        r0 = r11 instanceof javax.servlet.UnavailableException;	 Catch:{ all -> 0x007d }
        if (r0 == 0) goto L_0x010d;	 Catch:{ all -> 0x007d }
    L_0x0107:
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r0.debug(r11);	 Catch:{ all -> 0x007d }
        goto L_0x0120;	 Catch:{ all -> 0x007d }
    L_0x010d:
        r0 = r11 instanceof javax.servlet.ServletException;	 Catch:{ all -> 0x007d }
        if (r0 == 0) goto L_0x0120;	 Catch:{ all -> 0x007d }
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r0.warn(r11);	 Catch:{ all -> 0x007d }
        r0 = r11;	 Catch:{ all -> 0x007d }
        r0 = (javax.servlet.ServletException) r0;	 Catch:{ all -> 0x007d }
        r0 = r0.getRootCause();	 Catch:{ all -> 0x007d }
        if (r0 == 0) goto L_0x0120;	 Catch:{ all -> 0x007d }
        r11 = r0;	 Catch:{ all -> 0x007d }
        r0 = r11 instanceof org.eclipse.jetty.http.HttpException;	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x01b3;	 Catch:{ all -> 0x007d }
        r0 = r11 instanceof org.eclipse.jetty.io.RuntimeIOException;	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x01b0;	 Catch:{ all -> 0x007d }
        r0 = r11 instanceof org.eclipse.jetty.io.EofException;	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x01ad;	 Catch:{ all -> 0x007d }
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r0 = r0.isDebugEnabled();	 Catch:{ all -> 0x007d }
        if (r0 == 0) goto L_0x014a;	 Catch:{ all -> 0x007d }
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r3 = r13.getRequestURI();	 Catch:{ all -> 0x007d }
        r0.warn(r3, r11);	 Catch:{ all -> 0x007d }
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r3 = r13.toString();	 Catch:{ all -> 0x007d }
        r9 = new java.lang.Object[r6];	 Catch:{ all -> 0x007d }
        r0.debug(r3, r9);	 Catch:{ all -> 0x007d }
        goto L_0x0166;	 Catch:{ all -> 0x007d }
        r0 = r11 instanceof java.io.IOException;	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x015d;	 Catch:{ all -> 0x007d }
        r0 = r11 instanceof javax.servlet.UnavailableException;	 Catch:{ all -> 0x007d }
        if (r0 == 0) goto L_0x0153;	 Catch:{ all -> 0x007d }
        goto L_0x015d;	 Catch:{ all -> 0x007d }
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r3 = r13.getRequestURI();	 Catch:{ all -> 0x007d }
        r0.warn(r3, r11);	 Catch:{ all -> 0x007d }
        goto L_0x0166;	 Catch:{ all -> 0x007d }
        r0 = LOG;	 Catch:{ all -> 0x007d }
        r3 = r13.getRequestURI();	 Catch:{ all -> 0x007d }
        r0.debug(r3, r11);	 Catch:{ all -> 0x007d }
        r0 = r14.isCommitted();	 Catch:{ all -> 0x007d }
        if (r0 != 0) goto L_0x0192;	 Catch:{ all -> 0x007d }
        r0 = r11.getClass();	 Catch:{ all -> 0x007d }
        r13.setAttribute(r8, r0);	 Catch:{ all -> 0x007d }
        r13.setAttribute(r5, r11);	 Catch:{ all -> 0x007d }
        r13 = r11 instanceof javax.servlet.UnavailableException;	 Catch:{ all -> 0x007d }
        if (r13 == 0) goto L_0x018e;	 Catch:{ all -> 0x007d }
        r11 = (javax.servlet.UnavailableException) r11;	 Catch:{ all -> 0x007d }
        r11 = r11.isPermanent();	 Catch:{ all -> 0x007d }
        if (r11 == 0) goto L_0x0188;	 Catch:{ all -> 0x007d }
        r11 = 404; // 0x194 float:5.66E-43 double:1.996E-321;	 Catch:{ all -> 0x007d }
        r14.sendError(r11);	 Catch:{ all -> 0x007d }
        goto L_0x01a8;	 Catch:{ all -> 0x007d }
        r11 = 503; // 0x1f7 float:7.05E-43 double:2.485E-321;	 Catch:{ all -> 0x007d }
        r14.sendError(r11);	 Catch:{ all -> 0x007d }
        goto L_0x01a8;	 Catch:{ all -> 0x007d }
        r14.sendError(r2);	 Catch:{ all -> 0x007d }
        goto L_0x01a8;	 Catch:{ all -> 0x007d }
        r13 = LOG;	 Catch:{ all -> 0x007d }
        r14 = new java.lang.StringBuilder;	 Catch:{ all -> 0x007d }
        r14.<init>();	 Catch:{ all -> 0x007d }
        r14.append(r7);	 Catch:{ all -> 0x007d }
        r14.append(r11);	 Catch:{ all -> 0x007d }
        r11 = r14.toString();	 Catch:{ all -> 0x007d }
        r14 = new java.lang.Object[r6];	 Catch:{ all -> 0x007d }
        r13.debug(r11, r14);	 Catch:{ all -> 0x007d }
        if (r1 == 0) goto L_0x01ac;	 Catch:{ all -> 0x007d }
        goto L_0x0078;	 Catch:{ all -> 0x007d }
    L_0x01ac:
        return;	 Catch:{ all -> 0x007d }
        r11 = (org.eclipse.jetty.io.EofException) r11;	 Catch:{ all -> 0x007d }
        throw r11;	 Catch:{ all -> 0x007d }
        r11 = (org.eclipse.jetty.io.RuntimeIOException) r11;	 Catch:{ all -> 0x007d }
        throw r11;	 Catch:{ all -> 0x007d }
        r11 = (org.eclipse.jetty.http.HttpException) r11;	 Catch:{ all -> 0x007d }
        throw r11;	 Catch:{ all -> 0x007d }
    L_0x01b6:
        r11 = move-exception;	 Catch:{ all -> 0x007d }
        throw r11;	 Catch:{ all -> 0x007d }
    L_0x01b8:
        r11 = move-exception;	 Catch:{ all -> 0x007d }
        throw r11;	 Catch:{ all -> 0x007d }
    L_0x01ba:
        r11 = move-exception;	 Catch:{ all -> 0x007d }
        throw r11;	 Catch:{ all -> 0x007d }
    L_0x01bc:
        if (r1 == 0) goto L_0x01c1;
        r12.setHandled(r4);
        goto L_0x01c3;
        throw r11;
        goto L_0x01c2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.ServletHandler.doHandle(java.lang.String, org.eclipse.jetty.server.Request, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void");
    }

    public void doScope(java.lang.String r10, org.eclipse.jetty.server.Request r11, javax.servlet.http.HttpServletRequest r12, javax.servlet.http.HttpServletResponse r13) throws java.io.IOException, javax.servlet.ServletException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x00c4 in list [B:32:0x00be]
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r9 = this;
        r0 = r11.getServletPath();
        r1 = r11.getPathInfo();
        r2 = r11.getDispatcherType();
        r3 = "/";
        r3 = r10.startsWith(r3);
        r4 = 0;
        if (r3 == 0) goto L_0x0056;
    L_0x0015:
        r3 = r9.getHolderEntry(r10);
        if (r3 == 0) goto L_0x0054;
    L_0x001b:
        r5 = r3.getValue();
        r5 = (org.eclipse.jetty.servlet.ServletHolder) r5;
        r6 = r3.getKey();
        r6 = (java.lang.String) r6;
        r7 = r3.getMapped();
        if (r7 == 0) goto L_0x0032;
    L_0x002d:
        r3 = r3.getMapped();
        goto L_0x0036;
    L_0x0032:
        r3 = org.eclipse.jetty.http.PathMap.pathMatch(r6, r10);
    L_0x0036:
        r6 = org.eclipse.jetty.http.PathMap.pathInfo(r6, r10);
        r7 = javax.servlet.DispatcherType.INCLUDE;
        r7 = r7.equals(r2);
        if (r7 == 0) goto L_0x004d;
    L_0x0042:
        r7 = "javax.servlet.include.servlet_path";
        r11.setAttribute(r7, r3);
        r3 = "javax.servlet.include.path_info";
        r11.setAttribute(r3, r6);
        goto L_0x005f;
    L_0x004d:
        r11.setServletPath(r3);
        r11.setPathInfo(r6);
        goto L_0x005f;
    L_0x0054:
        r5 = r4;
        goto L_0x005f;
    L_0x0056:
        r3 = r9._servletNameMap;
        r3 = r3.get(r10);
        r5 = r3;
        r5 = (org.eclipse.jetty.servlet.ServletHolder) r5;
    L_0x005f:
        r3 = LOG;
        r3 = r3.isDebugEnabled();
        if (r3 == 0) goto L_0x0089;
    L_0x0067:
        r3 = LOG;
        r6 = 4;
        r6 = new java.lang.Object[r6];
        r7 = 0;
        r8 = r11.getContextPath();
        r6[r7] = r8;
        r7 = 1;
        r8 = r11.getServletPath();
        r6[r7] = r8;
        r7 = 2;
        r8 = r11.getPathInfo();
        r6[r7] = r8;
        r7 = 3;
        r6[r7] = r5;
        r7 = "servlet {}|{}|{} -> {}";
        r3.debug(r7, r6);
    L_0x0089:
        r4 = r11.getUserIdentityScope();	 Catch:{ all -> 0x00c5 }
        r11.setUserIdentityScope(r5);	 Catch:{ all -> 0x00c5 }
        r3 = r9.never();	 Catch:{ all -> 0x00c5 }
        if (r3 == 0) goto L_0x009a;	 Catch:{ all -> 0x00c5 }
    L_0x0096:
        r9.nextScope(r10, r11, r12, r13);	 Catch:{ all -> 0x00c5 }
        goto L_0x00b1;	 Catch:{ all -> 0x00c5 }
    L_0x009a:
        r3 = r9._nextScope;	 Catch:{ all -> 0x00c5 }
        if (r3 == 0) goto L_0x00a4;	 Catch:{ all -> 0x00c5 }
    L_0x009e:
        r3 = r9._nextScope;	 Catch:{ all -> 0x00c5 }
        r3.doScope(r10, r11, r12, r13);	 Catch:{ all -> 0x00c5 }
        goto L_0x00b1;	 Catch:{ all -> 0x00c5 }
    L_0x00a4:
        r3 = r9._outerScope;	 Catch:{ all -> 0x00c5 }
        if (r3 == 0) goto L_0x00ae;	 Catch:{ all -> 0x00c5 }
    L_0x00a8:
        r3 = r9._outerScope;	 Catch:{ all -> 0x00c5 }
        r3.doHandle(r10, r11, r12, r13);	 Catch:{ all -> 0x00c5 }
        goto L_0x00b1;	 Catch:{ all -> 0x00c5 }
    L_0x00ae:
        r9.doHandle(r10, r11, r12, r13);	 Catch:{ all -> 0x00c5 }
    L_0x00b1:
        if (r4 == 0) goto L_0x00b6;
    L_0x00b3:
        r11.setUserIdentityScope(r4);
    L_0x00b6:
        r10 = javax.servlet.DispatcherType.INCLUDE;
        r10 = r10.equals(r2);
        if (r10 != 0) goto L_0x00c4;
    L_0x00be:
        r11.setServletPath(r0);
        r11.setPathInfo(r1);
    L_0x00c4:
        return;
    L_0x00c5:
        r10 = move-exception;
        if (r4 == 0) goto L_0x00cb;
    L_0x00c8:
        r11.setUserIdentityScope(r4);
    L_0x00cb:
        r12 = javax.servlet.DispatcherType.INCLUDE;
        r12 = r12.equals(r2);
        if (r12 != 0) goto L_0x00d9;
    L_0x00d3:
        r11.setServletPath(r0);
        r11.setPathInfo(r1);
    L_0x00d9:
        throw r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.ServletHandler.doScope(java.lang.String, org.eclipse.jetty.server.Request, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void");
    }

    public Object getContextLog() {
        return null;
    }

    public void setServer(Server server) {
        Server server2 = getServer();
        if (!(server2 == null || server2 == server)) {
            getServer().getContainer().update(this, this._filters, null, "filter", true);
            getServer().getContainer().update(this, this._filterMappings, null, "filterMapping", true);
            getServer().getContainer().update(this, this._servlets, null, "servlet", true);
            getServer().getContainer().update(this, this._servletMappings, null, "servletMapping", true);
        }
        super.setServer(server);
        if (server != null && server2 != server) {
            server.getContainer().update(this, null, this._filters, "filter", true);
            server.getContainer().update(this, null, this._filterMappings, "filterMapping", true);
            server.getContainer().update(this, null, this._servlets, "servlet", true);
            server.getContainer().update(this, null, this._servletMappings, "servletMapping", true);
        }
    }

    protected synchronized void doStart() throws Exception {
        this._servletContext = ContextHandler.getCurrentContext();
        this._contextHandler = (ServletContextHandler) (this._servletContext == null ? null : this._servletContext.getContextHandler());
        if (this._contextHandler != null) {
            SecurityHandler securityHandler = (SecurityHandler) this._contextHandler.getChildHandlerByClass(SecurityHandler.class);
            if (securityHandler != null) {
                this._identityService = securityHandler.getIdentityService();
            }
        }
        updateNameMappings();
        updateMappings();
        if (this._filterChainsCached) {
            this._chainCache[1] = new ConcurrentHashMap();
            this._chainCache[2] = new ConcurrentHashMap();
            this._chainCache[4] = new ConcurrentHashMap();
            this._chainCache[8] = new ConcurrentHashMap();
            this._chainCache[16] = new ConcurrentHashMap();
            this._chainLRU[1] = new ConcurrentLinkedQueue();
            this._chainLRU[2] = new ConcurrentLinkedQueue();
            this._chainLRU[4] = new ConcurrentLinkedQueue();
            this._chainLRU[8] = new ConcurrentLinkedQueue();
            this._chainLRU[16] = new ConcurrentLinkedQueue();
        }
        super.doStart();
        if (this._contextHandler == null || !(this._contextHandler instanceof ServletContextHandler)) {
            initialize();
        }
    }

    protected synchronized void doStop() throws Exception {
        int length;
        int i;
        ListIterator listIterator;
        int length2;
        super.doStop();
        List arrayList = new ArrayList();
        List array2List = LazyList.array2List(this._filterMappings);
        if (this._filters != null) {
            length = this._filters.length;
            while (true) {
                i = length - 1;
                if (length <= 0) {
                    break;
                }
                try {
                    this._filters[i].stop();
                } catch (Throwable e) {
                    LOG.warn(Log.EXCEPTION, e);
                }
                if (this._filters[i].getSource() != Source.EMBEDDED) {
                    this._filterNameMap.remove(this._filters[i].getName());
                    listIterator = array2List.listIterator();
                    while (listIterator.hasNext()) {
                        if (((FilterMapping) listIterator.next()).getFilterName().equals(this._filters[i].getName())) {
                            listIterator.remove();
                        }
                    }
                } else {
                    arrayList.add(this._filters[i]);
                }
                length = i;
            }
        }
        this._filters = (FilterHolder[]) LazyList.toArray(arrayList, FilterHolder.class);
        this._filterMappings = (FilterMapping[]) LazyList.toArray(array2List, FilterMapping.class);
        if (this._filterMappings != null) {
            if (this._filterMappings.length != 0) {
                length2 = this._filterMappings.length - 1;
                this._matchAfterIndex = length2;
                this._matchBeforeIndex = -1;
                arrayList = new ArrayList();
                array2List = LazyList.array2List(this._servletMappings);
                if (this._servlets != null) {
                    length = this._servlets.length;
                    while (true) {
                        i = length - 1;
                        if (length > 0) {
                            break;
                        }
                        try {
                            this._servlets[i].stop();
                        } catch (Throwable e2) {
                            LOG.warn(Log.EXCEPTION, e2);
                        }
                        if (this._servlets[i].getSource() == Source.EMBEDDED) {
                            this._servletNameMap.remove(this._servlets[i].getName());
                            listIterator = array2List.listIterator();
                            while (listIterator.hasNext()) {
                                if (((ServletMapping) listIterator.next()).getServletName().equals(this._servlets[i].getName())) {
                                    listIterator.remove();
                                }
                            }
                        } else {
                            arrayList.add(this._servlets[i]);
                        }
                        length = i;
                    }
                }
                this._servlets = (ServletHolder[]) LazyList.toArray(arrayList, ServletHolder.class);
                this._servletMappings = (ServletMapping[]) LazyList.toArray(array2List, ServletMapping.class);
                this._filterPathMappings = null;
                this._filterNameMappings = null;
                this._servletPathMap = null;
            }
        }
        length2 = -1;
        this._matchAfterIndex = length2;
        this._matchBeforeIndex = -1;
        arrayList = new ArrayList();
        array2List = LazyList.array2List(this._servletMappings);
        if (this._servlets != null) {
            length = this._servlets.length;
            while (true) {
                i = length - 1;
                if (length > 0) {
                    break;
                }
                this._servlets[i].stop();
                if (this._servlets[i].getSource() == Source.EMBEDDED) {
                    arrayList.add(this._servlets[i]);
                } else {
                    this._servletNameMap.remove(this._servlets[i].getName());
                    listIterator = array2List.listIterator();
                    while (listIterator.hasNext()) {
                        if (((ServletMapping) listIterator.next()).getServletName().equals(this._servlets[i].getName())) {
                            listIterator.remove();
                        }
                    }
                }
                length = i;
            }
        }
        this._servlets = (ServletHolder[]) LazyList.toArray(arrayList, ServletHolder.class);
        this._servletMappings = (ServletMapping[]) LazyList.toArray(array2List, ServletMapping.class);
        this._filterPathMappings = null;
        this._filterNameMappings = null;
        this._servletPathMap = null;
    }

    IdentityService getIdentityService() {
        return this._identityService;
    }

    public FilterMapping[] getFilterMappings() {
        return this._filterMappings;
    }

    public FilterHolder[] getFilters() {
        return this._filters;
    }

    public Entry getHolderEntry(String str) {
        PathMap pathMap = this._servletPathMap;
        if (pathMap == null) {
            return null;
        }
        return pathMap.getMatch(str);
    }

    public ServletContext getServletContext() {
        return this._servletContext;
    }

    public ServletMapping[] getServletMappings() {
        return this._servletMappings;
    }

    public ServletMapping getServletMapping(String str) {
        ServletMapping[] servletMappingArr = this._servletMappings;
        if (servletMappingArr == null) {
            return null;
        }
        ServletMapping servletMapping = null;
        for (ServletMapping servletMapping2 : servletMappingArr) {
            String[] pathSpecs = servletMapping2.getPathSpecs();
            if (pathSpecs != null) {
                ServletMapping servletMapping3 = servletMapping;
                for (Object equals : pathSpecs) {
                    if (str.equals(equals)) {
                        servletMapping3 = servletMapping2;
                    }
                }
                servletMapping = servletMapping3;
            }
        }
        return servletMapping;
    }

    public ServletHolder[] getServlets() {
        return this._servlets;
    }

    public ServletHolder getServlet(String str) {
        return (ServletHolder) this._servletNameMap.get(str);
    }

    private FilterChain getFilterChain(Request request, String str, ServletHolder servletHolder) {
        Object obj;
        int i;
        FilterMapping filterMapping;
        Object name = str == null ? servletHolder.getName() : str;
        int dispatch = FilterMapping.dispatch(request.getDispatcherType());
        if (this._filterChainsCached) {
            ConcurrentMap[] concurrentMapArr = this._chainCache;
            if (concurrentMapArr != null) {
                FilterChain filterChain = (FilterChain) concurrentMapArr[dispatch].get(name);
                if (filterChain != null) {
                    return filterChain;
                }
            }
        }
        FilterChain filterChain2 = null;
        if (str == null || this._filterPathMappings == null) {
            obj = null;
        } else {
            obj = null;
            for (i = 0; i < this._filterPathMappings.size(); i++) {
                filterMapping = (FilterMapping) this._filterPathMappings.get(i);
                if (filterMapping.appliesTo(str, dispatch)) {
                    obj = LazyList.add(obj, filterMapping.getFilterHolder());
                }
            }
        }
        if (servletHolder != null) {
            str = this._filterNameMappings;
            if (str != null && str.size() > null && this._filterNameMappings.size() > null) {
                str = this._filterNameMappings.get(servletHolder.getName());
                for (i = 0; i < LazyList.size(str); i++) {
                    filterMapping = (FilterMapping) LazyList.get(str, i);
                    if (filterMapping.appliesTo(dispatch)) {
                        obj = LazyList.add(obj, filterMapping.getFilterHolder());
                    }
                }
                str = this._filterNameMappings.get("*");
                for (int i2 = 0; i2 < LazyList.size(str); i2++) {
                    FilterMapping filterMapping2 = (FilterMapping) LazyList.get(str, i2);
                    if (filterMapping2.appliesTo(dispatch)) {
                        obj = LazyList.add(obj, filterMapping2.getFilterHolder());
                    }
                }
            }
        }
        if (obj == null) {
            return null;
        }
        if (this._filterChainsCached != null) {
            if (LazyList.size(obj) > null) {
                filterChain2 = new CachedChain(obj, servletHolder);
            }
            request = this._chainCache[dispatch];
            str = this._chainLRU[dispatch];
            while (this._maxFilterChainsCacheSize > null && request.size() >= this._maxFilterChainsCacheSize) {
                String str2 = (String) str.poll();
                if (str2 == null) {
                    request.clear();
                    break;
                }
                request.remove(str2);
            }
            request.put(name, filterChain2);
            str.add(name);
        } else if (LazyList.size(obj) > null) {
            filterChain2 = new Chain(request, obj, servletHolder);
        }
        return filterChain2;
    }

    private void invalidateChainsCache() {
        Queue[] queueArr = this._chainLRU;
        if (queueArr[1] != null) {
            queueArr[1].clear();
            this._chainLRU[2].clear();
            this._chainLRU[4].clear();
            this._chainLRU[8].clear();
            this._chainLRU[16].clear();
            this._chainCache[1].clear();
            this._chainCache[2].clear();
            this._chainCache[4].clear();
            this._chainCache[8].clear();
            this._chainCache[16].clear();
        }
    }

    public boolean isAvailable() {
        if (!isStarted()) {
            return false;
        }
        ServletHolder[] servlets = getServlets();
        for (ServletHolder servletHolder : servlets) {
            if (servletHolder != null && !servletHolder.isAvailable()) {
                return false;
            }
        }
        return true;
    }

    public void setStartWithUnavailable(boolean z) {
        this._startWithUnavailable = z;
    }

    public boolean isStartWithUnavailable() {
        return this._startWithUnavailable;
    }

    public void initialize() throws Exception {
        MultiException multiException = new MultiException();
        int i = 0;
        if (this._filters != null) {
            int i2 = 0;
            while (true) {
                FilterHolder[] filterHolderArr = this._filters;
                if (i2 >= filterHolderArr.length) {
                    break;
                }
                filterHolderArr[i2].start();
                i2++;
            }
        }
        Object obj = this._servlets;
        if (obj != null) {
            ServletHolder[] servletHolderArr = (ServletHolder[]) obj.clone();
            Arrays.sort(servletHolderArr);
            while (i < servletHolderArr.length) {
                try {
                    if (servletHolderArr[i].getClassName() == null && servletHolderArr[i].getForcedPath() != null) {
                        ServletHolder servletHolder = (ServletHolder) this._servletPathMap.match(servletHolderArr[i].getForcedPath());
                        if (servletHolder != null) {
                            if (servletHolder.getClassName() != null) {
                                servletHolderArr[i].setClassName(servletHolder.getClassName());
                            }
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("No forced path servlet for ");
                        stringBuilder.append(servletHolderArr[i].getForcedPath());
                        multiException.add(new IllegalStateException(stringBuilder.toString()));
                        i++;
                    }
                    servletHolderArr[i].start();
                } catch (Throwable th) {
                    LOG.debug(Log.EXCEPTION, th);
                    multiException.add(th);
                }
                i++;
            }
            multiException.ifExceptionThrow();
        }
    }

    public boolean isFilterChainsCached() {
        return this._filterChainsCached;
    }

    public ServletHolder newServletHolder(Source source) {
        return new ServletHolder(source);
    }

    public ServletHolder addServletWithMapping(String str, String str2) {
        ServletHolder newServletHolder = newServletHolder(Source.EMBEDDED);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(LazyList.size(this._servlets));
        newServletHolder.setName(stringBuilder.toString());
        newServletHolder.setClassName(str);
        addServletWithMapping(newServletHolder, str2);
        return newServletHolder;
    }

    public ServletHolder addServletWithMapping(Class<? extends Servlet> cls, String str) {
        ServletHolder newServletHolder = newServletHolder(Source.EMBEDDED);
        newServletHolder.setHeldClass(cls);
        addServletWithMapping(newServletHolder, str);
        return newServletHolder;
    }

    public void addServletWithMapping(ServletHolder servletHolder, String str) {
        ServletHolder[] servlets = getServlets();
        if (servlets != null) {
            servlets = (ServletHolder[]) servlets.clone();
        }
        try {
            setServlets((ServletHolder[]) LazyList.addToArray(servlets, servletHolder, ServletHolder.class));
            ServletMapping servletMapping = new ServletMapping();
            servletMapping.setServletName(servletHolder.getName());
            servletMapping.setPathSpec(str);
            setServletMappings((ServletMapping[]) LazyList.addToArray(getServletMappings(), servletMapping, ServletMapping.class));
        } catch (ServletHolder servletHolder2) {
            setServlets(servlets);
            if ((servletHolder2 instanceof RuntimeException) != null) {
                throw ((RuntimeException) servletHolder2);
            }
            throw new RuntimeException(servletHolder2);
        }
    }

    public void addServlet(ServletHolder servletHolder) {
        setServlets((ServletHolder[]) LazyList.addToArray(getServlets(), servletHolder, ServletHolder.class));
    }

    public void addServletMapping(ServletMapping servletMapping) {
        setServletMappings((ServletMapping[]) LazyList.addToArray(getServletMappings(), servletMapping, ServletMapping.class));
    }

    public Set<String> setServletSecurity(Dynamic dynamic, ServletSecurityElement servletSecurityElement) {
        ServletContextHandler servletContextHandler = this._contextHandler;
        if (servletContextHandler != null) {
            return servletContextHandler.setServletSecurity(dynamic, servletSecurityElement);
        }
        return Collections.emptySet();
    }

    public FilterHolder newFilterHolder(Source source) {
        return new FilterHolder(source);
    }

    public FilterHolder getFilter(String str) {
        return (FilterHolder) this._filterNameMap.get(str);
    }

    public FilterHolder addFilterWithMapping(Class<? extends Filter> cls, String str, EnumSet<DispatcherType> enumSet) {
        FilterHolder newFilterHolder = newFilterHolder(Source.EMBEDDED);
        newFilterHolder.setHeldClass(cls);
        addFilterWithMapping(newFilterHolder, str, (EnumSet) enumSet);
        return newFilterHolder;
    }

    public FilterHolder addFilterWithMapping(String str, String str2, EnumSet<DispatcherType> enumSet) {
        FilterHolder newFilterHolder = newFilterHolder(Source.EMBEDDED);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(this._filters.length);
        newFilterHolder.setName(stringBuilder.toString());
        newFilterHolder.setClassName(str);
        addFilterWithMapping(newFilterHolder, str2, (EnumSet) enumSet);
        return newFilterHolder;
    }

    public void addFilterWithMapping(FilterHolder filterHolder, String str, EnumSet<DispatcherType> enumSet) {
        FilterHolder[] filters = getFilters();
        if (filters != null) {
            filters = (FilterHolder[]) filters.clone();
        }
        try {
            setFilters((FilterHolder[]) LazyList.addToArray(filters, filterHolder, FilterHolder.class));
            FilterMapping filterMapping = new FilterMapping();
            filterMapping.setFilterName(filterHolder.getName());
            filterMapping.setPathSpec(str);
            filterMapping.setDispatcherTypes(enumSet);
            addFilterMapping(filterMapping);
        } catch (FilterHolder filterHolder2) {
            setFilters(filters);
            throw filterHolder2;
        } catch (FilterHolder filterHolder22) {
            setFilters(filters);
            throw filterHolder22;
        }
    }

    public FilterHolder addFilterWithMapping(Class<? extends Filter> cls, String str, int i) {
        FilterHolder newFilterHolder = newFilterHolder(Source.EMBEDDED);
        newFilterHolder.setHeldClass(cls);
        addFilterWithMapping(newFilterHolder, str, i);
        return newFilterHolder;
    }

    public FilterHolder addFilterWithMapping(String str, String str2, int i) {
        FilterHolder newFilterHolder = newFilterHolder(Source.EMBEDDED);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(this._filters.length);
        newFilterHolder.setName(stringBuilder.toString());
        newFilterHolder.setClassName(str);
        addFilterWithMapping(newFilterHolder, str2, i);
        return newFilterHolder;
    }

    public void addFilterWithMapping(FilterHolder filterHolder, String str, int i) {
        FilterHolder[] filters = getFilters();
        if (filters != null) {
            filters = (FilterHolder[]) filters.clone();
        }
        try {
            setFilters((FilterHolder[]) LazyList.addToArray(filters, filterHolder, FilterHolder.class));
            FilterMapping filterMapping = new FilterMapping();
            filterMapping.setFilterName(filterHolder.getName());
            filterMapping.setPathSpec(str);
            filterMapping.setDispatches(i);
            addFilterMapping(filterMapping);
        } catch (FilterHolder filterHolder2) {
            setFilters(filters);
            throw filterHolder2;
        } catch (FilterHolder filterHolder22) {
            setFilters(filters);
            throw filterHolder22;
        }
    }

    public FilterHolder addFilter(String str, String str2, EnumSet<DispatcherType> enumSet) {
        return addFilterWithMapping(str, str2, (EnumSet) enumSet);
    }

    public void addFilter(FilterHolder filterHolder, FilterMapping filterMapping) {
        if (filterHolder != null) {
            setFilters((FilterHolder[]) LazyList.addToArray(getFilters(), filterHolder, FilterHolder.class));
        }
        if (filterMapping != null) {
            addFilterMapping(filterMapping);
        }
    }

    public void addFilter(FilterHolder filterHolder) {
        if (filterHolder != null) {
            setFilters((FilterHolder[]) LazyList.addToArray(getFilters(), filterHolder, FilterHolder.class));
        }
    }

    public void addFilterMapping(FilterMapping filterMapping) {
        if (filterMapping != null) {
            Source source = filterMapping.getFilterHolder() == null ? null : filterMapping.getFilterHolder().getSource();
            FilterMapping[] filterMappings = getFilterMappings();
            if (filterMappings != null) {
                if (filterMappings.length != 0) {
                    if (source == null || Source.JAVAX_API != source) {
                        int i = this._matchAfterIndex;
                        if (i < 0) {
                            setFilterMappings(insertFilterMapping(filterMapping, filterMappings.length - 1, false));
                            return;
                        }
                        filterMapping = insertFilterMapping(filterMapping, i, true);
                        this._matchAfterIndex++;
                        setFilterMappings(filterMapping);
                        return;
                    }
                    setFilterMappings(insertFilterMapping(filterMapping, filterMappings.length - 1, false));
                    if (this._matchAfterIndex < null) {
                        this._matchAfterIndex = getFilterMappings().length - 1;
                        return;
                    }
                    return;
                }
            }
            setFilterMappings(insertFilterMapping(filterMapping, 0, false));
            if (source != null && source == Source.JAVAX_API) {
                this._matchAfterIndex = 0;
            }
        }
    }

    public void prependFilterMapping(FilterMapping filterMapping) {
        if (filterMapping != null) {
            Object source = filterMapping.getFilterHolder().getSource();
            FilterMapping[] filterMappings = getFilterMappings();
            if (filterMappings != null) {
                if (filterMappings.length != 0) {
                    if (source == null || Source.JAVAX_API != source) {
                        setFilterMappings(insertFilterMapping(filterMapping, 0, true));
                    } else {
                        int i = this._matchBeforeIndex;
                        if (i < 0) {
                            this._matchBeforeIndex = 0;
                            setFilterMappings(insertFilterMapping(filterMapping, 0, true));
                        } else {
                            filterMapping = insertFilterMapping(filterMapping, i, false);
                            this._matchBeforeIndex++;
                            setFilterMappings(filterMapping);
                        }
                    }
                    filterMapping = this._matchAfterIndex;
                    if (filterMapping >= null) {
                        this._matchAfterIndex = filterMapping + 1;
                        return;
                    }
                    return;
                }
            }
            setFilterMappings(insertFilterMapping(filterMapping, 0, false));
            if (source != null && Source.JAVAX_API == source) {
                this._matchBeforeIndex = 0;
            }
        }
    }

    protected FilterMapping[] insertFilterMapping(FilterMapping filterMapping, int i, boolean z) {
        if (i >= 0) {
            Object filterMappings = getFilterMappings();
            if (filterMappings != null) {
                if (filterMappings.length != 0) {
                    Object obj = new FilterMapping[(filterMappings.length + 1)];
                    if (z) {
                        System.arraycopy(filterMappings, 0, obj, 0, i);
                        obj[i] = filterMapping;
                        System.arraycopy(filterMappings, i, obj, i + 1, filterMappings.length - i);
                    } else {
                        z = i + 1;
                        System.arraycopy(filterMappings, 0, obj, 0, z);
                        obj[z] = filterMapping;
                        if (filterMappings.length > z) {
                            System.arraycopy(filterMappings, z, obj, i + 2, filterMappings.length - z);
                        }
                    }
                    return obj;
                }
            }
            return new FilterMapping[]{filterMapping};
        }
        throw new IllegalArgumentException("FilterMapping insertion pos < 0");
    }

    protected synchronized void updateNameMappings() {
        this._filterNameMap.clear();
        if (this._filters != null) {
            for (int i = 0; i < this._filters.length; i++) {
                this._filterNameMap.put(this._filters[i].getName(), this._filters[i]);
                this._filters[i].setServletHandler(this);
            }
        }
        this._servletNameMap.clear();
        if (this._servlets != null) {
            for (int i2 = 0; i2 < this._servlets.length; i2++) {
                this._servletNameMap.put(this._servlets[i2].getName(), this._servlets[i2]);
                this._servlets[i2].setServletHandler(this);
            }
        }
    }

    protected synchronized void updateMappings() {
        int i;
        int i2;
        if (this._filterMappings == null) {
            this._filterPathMappings = null;
            this._filterNameMappings = null;
        } else {
            this._filterPathMappings = new ArrayList();
            this._filterNameMappings = new MultiMap();
            i = 0;
            while (i < this._filterMappings.length) {
                FilterHolder filterHolder = (FilterHolder) this._filterNameMap.get(this._filterMappings[i].getFilterName());
                if (filterHolder != null) {
                    this._filterMappings[i].setFilterHolder(filterHolder);
                    if (this._filterMappings[i].getPathSpecs() != null) {
                        this._filterPathMappings.add(this._filterMappings[i]);
                    }
                    if (this._filterMappings[i].getServletNames() != null) {
                        String[] servletNames = this._filterMappings[i].getServletNames();
                        for (int i3 = 0; i3 < servletNames.length; i3++) {
                            if (servletNames[i3] != null) {
                                this._filterNameMappings.add(servletNames[i3], this._filterMappings[i]);
                            }
                        }
                    }
                    i++;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("No filter named ");
                    stringBuilder.append(this._filterMappings[i].getFilterName());
                    throw new IllegalStateException(stringBuilder.toString());
                }
            }
        }
        if (this._servletMappings != null) {
            if (this._servletNameMap != null) {
                PathMap pathMap = new PathMap();
                i2 = 0;
                while (i2 < this._servletMappings.length) {
                    ServletHolder servletHolder = (ServletHolder) this._servletNameMap.get(this._servletMappings[i2].getServletName());
                    if (servletHolder != null) {
                        if (servletHolder.isEnabled() && this._servletMappings[i2].getPathSpecs() != null) {
                            String[] pathSpecs = this._servletMappings[i2].getPathSpecs();
                            for (int i4 = 0; i4 < pathSpecs.length; i4++) {
                                if (pathSpecs[i4] != null) {
                                    pathMap.put(pathSpecs[i4], servletHolder);
                                }
                            }
                        }
                        i2++;
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("No such servlet: ");
                        stringBuilder.append(this._servletMappings[i2].getServletName());
                        throw new IllegalStateException(stringBuilder.toString());
                    }
                }
                this._servletPathMap = pathMap;
                if (this._chainCache != null) {
                    i = this._chainCache.length;
                    while (true) {
                        i2 = i - 1;
                        if (i > 0) {
                            break;
                        }
                        if (this._chainCache[i2] != null) {
                            this._chainCache[i2].clear();
                        }
                        i = i2;
                    }
                }
                if (LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("filterNameMap=");
                    stringBuilder2.append(this._filterNameMap);
                    logger.debug(stringBuilder2.toString(), new Object[0]);
                    logger = LOG;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("pathFilters=");
                    stringBuilder2.append(this._filterPathMappings);
                    logger.debug(stringBuilder2.toString(), new Object[0]);
                    logger = LOG;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("servletFilterMap=");
                    stringBuilder2.append(this._filterNameMappings);
                    logger.debug(stringBuilder2.toString(), new Object[0]);
                    logger = LOG;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("servletPathMap=");
                    stringBuilder2.append(this._servletPathMap);
                    logger.debug(stringBuilder2.toString(), new Object[0]);
                    logger = LOG;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("servletNameMap=");
                    stringBuilder2.append(this._servletNameMap);
                    logger.debug(stringBuilder2.toString(), new Object[0]);
                }
                if ((this._contextHandler != null && this._contextHandler.isStarted()) || (this._contextHandler == null && isStarted())) {
                    initialize();
                }
            }
        }
        this._servletPathMap = null;
        if (this._chainCache != null) {
            i = this._chainCache.length;
            while (true) {
                i2 = i - 1;
                if (i > 0) {
                    break;
                }
                if (this._chainCache[i2] != null) {
                    this._chainCache[i2].clear();
                }
                i = i2;
            }
        }
        if (LOG.isDebugEnabled()) {
            Logger logger2 = LOG;
            StringBuilder stringBuilder22 = new StringBuilder();
            stringBuilder22.append("filterNameMap=");
            stringBuilder22.append(this._filterNameMap);
            logger2.debug(stringBuilder22.toString(), new Object[0]);
            logger2 = LOG;
            stringBuilder22 = new StringBuilder();
            stringBuilder22.append("pathFilters=");
            stringBuilder22.append(this._filterPathMappings);
            logger2.debug(stringBuilder22.toString(), new Object[0]);
            logger2 = LOG;
            stringBuilder22 = new StringBuilder();
            stringBuilder22.append("servletFilterMap=");
            stringBuilder22.append(this._filterNameMappings);
            logger2.debug(stringBuilder22.toString(), new Object[0]);
            logger2 = LOG;
            stringBuilder22 = new StringBuilder();
            stringBuilder22.append("servletPathMap=");
            stringBuilder22.append(this._servletPathMap);
            logger2.debug(stringBuilder22.toString(), new Object[0]);
            logger2 = LOG;
            stringBuilder22 = new StringBuilder();
            stringBuilder22.append("servletNameMap=");
            stringBuilder22.append(this._servletNameMap);
            logger2.debug(stringBuilder22.toString(), new Object[0]);
        }
        try {
            initialize();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    protected void notFound(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        if (LOG.isDebugEnabled() != null) {
            httpServletResponse = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not Found ");
            stringBuilder.append(httpServletRequest.getRequestURI());
            httpServletResponse.debug(stringBuilder.toString(), new Object[0]);
        }
    }

    public void setFilterChainsCached(boolean z) {
        this._filterChainsCached = z;
    }

    public void setFilterMappings(FilterMapping[] filterMappingArr) {
        if (getServer() != null) {
            getServer().getContainer().update(this, this._filterMappings, filterMappingArr, "filterMapping", true);
        }
        this._filterMappings = filterMappingArr;
        updateMappings();
        invalidateChainsCache();
    }

    public synchronized void setFilters(FilterHolder[] filterHolderArr) {
        if (getServer() != null) {
            getServer().getContainer().update(this, this._filters, filterHolderArr, "filter", true);
        }
        this._filters = filterHolderArr;
        updateNameMappings();
        invalidateChainsCache();
    }

    public void setServletMappings(ServletMapping[] servletMappingArr) {
        if (getServer() != null) {
            getServer().getContainer().update(this, this._servletMappings, servletMappingArr, "servletMapping", true);
        }
        this._servletMappings = servletMappingArr;
        updateMappings();
        invalidateChainsCache();
    }

    public synchronized void setServlets(ServletHolder[] servletHolderArr) {
        if (getServer() != null) {
            getServer().getContainer().update(this, this._servlets, servletHolderArr, "servlet", true);
        }
        this._servlets = servletHolderArr;
        updateNameMappings();
        invalidateChainsCache();
    }

    public int getMaxFilterChainsCacheSize() {
        return this._maxFilterChainsCacheSize;
    }

    public void setMaxFilterChainsCacheSize(int i) {
        this._maxFilterChainsCacheSize = i;
    }

    void destroyServlet(Servlet servlet) {
        ServletContextHandler servletContextHandler = this._contextHandler;
        if (servletContextHandler != null) {
            servletContextHandler.destroyServlet(servlet);
        }
    }

    void destroyFilter(Filter filter) {
        ServletContextHandler servletContextHandler = this._contextHandler;
        if (servletContextHandler != null) {
            servletContextHandler.destroyFilter(filter);
        }
    }

    public void dump(Appendable appendable, String str) throws IOException {
        super.dumpThis(appendable);
        AggregateLifeCycle.dump(appendable, str, new Collection[]{TypeUtil.asList(getHandlers()), getBeans(), TypeUtil.asList(getFilterMappings()), TypeUtil.asList(getFilters()), TypeUtil.asList(getServletMappings()), TypeUtil.asList(getServlets())});
    }
}
