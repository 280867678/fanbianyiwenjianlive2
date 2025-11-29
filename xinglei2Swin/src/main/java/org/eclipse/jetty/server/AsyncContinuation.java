package org.eclipse.jetty.server;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.AsyncContext;
import javax.servlet.AsyncEvent;
import javax.servlet.AsyncListener;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.continuation.Continuation;
import org.eclipse.jetty.continuation.ContinuationListener;
import org.eclipse.jetty.continuation.ContinuationThrowable;
import org.eclipse.jetty.io.AsyncEndPoint;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.thread.Timeout.Task;

public class AsyncContinuation implements AsyncContext, Continuation {
    private static final long DEFAULT_TIMEOUT = 30000;
    private static final Logger LOG = Log.getLogger(AsyncContinuation.class);
    private static final int __ASYNCSTARTED = 2;
    private static final int __ASYNCWAIT = 4;
    private static final int __COMPLETED = 9;
    private static final int __COMPLETING = 7;
    private static final int __DISPATCHED = 1;
    private static final int __IDLE = 0;
    private static final int __REDISPATCH = 5;
    private static final int __REDISPATCHED = 6;
    private static final int __REDISPATCHING = 3;
    private static final int __UNCOMPLETED = 8;
    private static final ContinuationThrowable __exception = new ContinuationThrowable();
    private List<AsyncListener> _asyncListeners;
    protected AbstractHttpConnection _connection;
    private volatile boolean _continuation;
    private List<ContinuationListener> _continuationListeners;
    private AsyncEventState _event;
    private volatile long _expireAt;
    private boolean _expired;
    private boolean _initial = true;
    private List<AsyncListener> _lastAsyncListeners;
    private volatile boolean _responseWrapped;
    private boolean _resumed;
    private int _state = 0;
    private long _timeoutMs = 30000;

    public class AsyncEventState extends AsyncEvent {
        private ServletContext _dispatchContext;
        private String _pathInContext;
        private final ServletContext _suspendedContext;
        private Task _timeout = new AsyncTimeout();

        public AsyncEventState(ServletContext servletContext, ServletRequest servletRequest, ServletResponse servletResponse) {
            super(AsyncContinuation.this, servletRequest, servletResponse);
            this._suspendedContext = servletContext;
            AsyncContinuation request = AsyncContinuation.this._connection.getRequest();
            servletContext = AsyncContext.ASYNC_REQUEST_URI;
            if (request.getAttribute(servletContext) == null) {
                String str = (String) request.getAttribute(RequestDispatcher.FORWARD_REQUEST_URI);
                servletResponse = AsyncContext.ASYNC_QUERY_STRING;
                String str2 = AsyncContext.ASYNC_PATH_INFO;
                String str3 = AsyncContext.ASYNC_SERVLET_PATH;
                String str4 = AsyncContext.ASYNC_CONTEXT_PATH;
                if (str != null) {
                    request.setAttribute(servletContext, str);
                    request.setAttribute(str4, request.getAttribute(RequestDispatcher.FORWARD_CONTEXT_PATH));
                    request.setAttribute(str3, request.getAttribute(RequestDispatcher.FORWARD_SERVLET_PATH));
                    request.setAttribute(str2, request.getAttribute(RequestDispatcher.FORWARD_PATH_INFO));
                    request.setAttribute(servletResponse, request.getAttribute(RequestDispatcher.FORWARD_QUERY_STRING));
                    return;
                }
                request.setAttribute(servletContext, request.getRequestURI());
                request.setAttribute(str4, request.getContextPath());
                request.setAttribute(str3, request.getServletPath());
                request.setAttribute(str2, request.getPathInfo());
                request.setAttribute(servletResponse, request.getQueryString());
            }
        }

        public ServletContext getSuspendedContext() {
            return this._suspendedContext;
        }

        public ServletContext getDispatchContext() {
            return this._dispatchContext;
        }

        public ServletContext getServletContext() {
            ServletContext servletContext = this._dispatchContext;
            return servletContext == null ? this._suspendedContext : servletContext;
        }

        public String getPath() {
            return this._pathInContext;
        }
    }

    public class AsyncTimeout extends Task implements Runnable {
        public void expired() {
            AsyncContinuation.this.expired();
        }

        public void run() {
            AsyncContinuation.this.expired();
        }
    }

    protected AsyncContinuation() {
    }

    protected void setConnection(AbstractHttpConnection abstractHttpConnection) {
        synchronized (this) {
            this._connection = abstractHttpConnection;
        }
    }

    public void addListener(AsyncListener asyncListener) {
        synchronized (this) {
            if (this._asyncListeners == null) {
                this._asyncListeners = new ArrayList();
            }
            this._asyncListeners.add(asyncListener);
        }
    }

    public void addListener(AsyncListener asyncListener, ServletRequest servletRequest, ServletResponse servletResponse) {
        synchronized (this) {
            if (this._asyncListeners == null) {
                this._asyncListeners = new ArrayList();
            }
            this._asyncListeners.add(asyncListener);
        }
    }

    public void addContinuationListener(ContinuationListener continuationListener) {
        synchronized (this) {
            if (this._continuationListeners == null) {
                this._continuationListeners = new ArrayList();
            }
            this._continuationListeners.add(continuationListener);
        }
    }

    public void setTimeout(long j) {
        synchronized (this) {
            this._timeoutMs = j;
        }
    }

    public long getTimeout() {
        long j;
        synchronized (this) {
            j = this._timeoutMs;
        }
        return j;
    }

    public AsyncEventState getAsyncEventState() {
        AsyncEventState asyncEventState;
        synchronized (this) {
            asyncEventState = this._event;
        }
        return asyncEventState;
    }

    public boolean isResponseWrapped() {
        return this._responseWrapped;
    }

    public boolean isInitial() {
        boolean z;
        synchronized (this) {
            z = this._initial;
        }
        return z;
    }

    public boolean isContinuation() {
        return this._continuation;
    }

    public boolean isSuspended() {
        synchronized (this) {
            int i = this._state;
            if (i == 2 || i == 3 || i == 4 || i == 7) {
                return true;
            }
            return false;
        }
    }

    public boolean isSuspending() {
        synchronized (this) {
            int i = this._state;
            if (i == 2 || i == 4) {
                return true;
            }
            return false;
        }
    }

    public boolean isDispatchable() {
        synchronized (this) {
            int i = this._state;
            if (i == 3 || i == 5 || i == 6 || i == 7) {
                return true;
            }
            return false;
        }
    }

    public String toString() {
        String stringBuilder;
        synchronized (this) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(super.toString());
            stringBuilder2.append("@");
            stringBuilder2.append(getStatusString());
            stringBuilder = stringBuilder2.toString();
        }
        return stringBuilder;
    }

    public String getStatusString() {
        String stringBuilder;
        synchronized (this) {
            String str;
            StringBuilder stringBuilder2 = new StringBuilder();
            if (this._state == 0) {
                str = "IDLE";
            } else if (this._state == 1) {
                str = "DISPATCHED";
            } else if (this._state == 2) {
                str = "ASYNCSTARTED";
            } else if (this._state == 4) {
                str = "ASYNCWAIT";
            } else if (this._state == 3) {
                str = "REDISPATCHING";
            } else if (this._state == 5) {
                str = "REDISPATCH";
            } else if (this._state == 6) {
                str = "REDISPATCHED";
            } else if (this._state == 7) {
                str = "COMPLETING";
            } else if (this._state == 8) {
                str = "UNCOMPLETED";
            } else if (this._state == 9) {
                str = "COMPLETE";
            } else {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("UNKNOWN?");
                stringBuilder3.append(this._state);
                str = stringBuilder3.toString();
            }
            stringBuilder2.append(str);
            stringBuilder2.append(this._initial ? ",initial" : "");
            stringBuilder2.append(this._resumed ? ",resumed" : "");
            stringBuilder2.append(this._expired ? ",expired" : "");
            stringBuilder = stringBuilder2.toString();
        }
        return stringBuilder;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected boolean handling() {
        /*
        r4 = this;
        monitor-enter(r4);
        r0 = 0;
        r4._continuation = r0;	 Catch:{ all -> 0x004b }
        r4._responseWrapped = r0;	 Catch:{ all -> 0x004b }
        r1 = r4._state;	 Catch:{ all -> 0x004b }
        r2 = 1;
        if (r1 == 0) goto L_0x002b;
    L_0x000b:
        r3 = 7;
        if (r1 == r3) goto L_0x0025;
    L_0x000e:
        r3 = 4;
        if (r1 == r3) goto L_0x0023;
    L_0x0011:
        r0 = 5;
        if (r1 != r0) goto L_0x0019;
    L_0x0014:
        r0 = 6;
        r4._state = r0;	 Catch:{ all -> 0x004b }
        monitor-exit(r4);	 Catch:{ all -> 0x004b }
        return r2;
    L_0x0019:
        r0 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x004b }
        r1 = r4.getStatusString();	 Catch:{ all -> 0x004b }
        r0.<init>(r1);	 Catch:{ all -> 0x004b }
        throw r0;	 Catch:{ all -> 0x004b }
    L_0x0023:
        monitor-exit(r4);	 Catch:{ all -> 0x004b }
        return r0;
    L_0x0025:
        r1 = 8;
        r4._state = r1;	 Catch:{ all -> 0x004b }
        monitor-exit(r4);	 Catch:{ all -> 0x004b }
        return r0;
    L_0x002b:
        r4._initial = r2;	 Catch:{ all -> 0x004b }
        r4._state = r2;	 Catch:{ all -> 0x004b }
        r0 = r4._lastAsyncListeners;	 Catch:{ all -> 0x004b }
        if (r0 == 0) goto L_0x0038;
    L_0x0033:
        r0 = r4._lastAsyncListeners;	 Catch:{ all -> 0x004b }
        r0.clear();	 Catch:{ all -> 0x004b }
    L_0x0038:
        r0 = r4._asyncListeners;	 Catch:{ all -> 0x004b }
        if (r0 == 0) goto L_0x0042;
    L_0x003c:
        r0 = r4._asyncListeners;	 Catch:{ all -> 0x004b }
        r0.clear();	 Catch:{ all -> 0x004b }
        goto L_0x0049;
    L_0x0042:
        r0 = r4._lastAsyncListeners;	 Catch:{ all -> 0x004b }
        r4._asyncListeners = r0;	 Catch:{ all -> 0x004b }
        r0 = 0;
        r4._lastAsyncListeners = r0;	 Catch:{ all -> 0x004b }
    L_0x0049:
        monitor-exit(r4);	 Catch:{ all -> 0x004b }
        return r2;
    L_0x004b:
        r0 = move-exception;
        monitor-exit(r4);	 Catch:{ all -> 0x004b }
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AsyncContinuation.handling():boolean");
    }

    private void doSuspend(ServletContext servletContext, ServletRequest servletRequest, ServletResponse servletResponse) {
        synchronized (this) {
            int i = this._state;
            if (i != 1) {
                if (i != 6) {
                    throw new IllegalStateException(getStatusString());
                }
            }
            this._resumed = false;
            this._expired = false;
            if (this._event != null && servletRequest == this._event.getSuppliedRequest() && servletResponse == this._event.getSuppliedResponse()) {
                if (servletContext == this._event.getServletContext()) {
                    this._event._dispatchContext = null;
                    this._event._pathInContext = null;
                    this._state = 2;
                    servletContext = this._lastAsyncListeners;
                    this._lastAsyncListeners = this._asyncListeners;
                    this._asyncListeners = servletContext;
                    if (this._asyncListeners != null) {
                        this._asyncListeners.clear();
                    }
                }
            }
            this._event = new AsyncEventState(servletContext, servletRequest, servletResponse);
            this._state = 2;
            servletContext = this._lastAsyncListeners;
            this._lastAsyncListeners = this._asyncListeners;
            this._asyncListeners = servletContext;
            if (this._asyncListeners != null) {
                this._asyncListeners.clear();
            }
        }
        ServletContext<AsyncListener> servletContext2 = this._lastAsyncListeners;
        if (servletContext2 != null) {
            for (AsyncListener onStartAsync : servletContext2) {
                try {
                    onStartAsync.onStartAsync(this._event);
                } catch (ServletRequest servletRequest2) {
                    LOG.warn(servletRequest2);
                }
            }
        }
    }

    protected boolean unhandle() {
        synchronized (this) {
            int i = this._state;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        this._initial = false;
                        this._state = 4;
                        scheduleTimeout();
                        if (this._state == 4) {
                            return true;
                        } else if (this._state == 7) {
                            this._state = 8;
                            return true;
                        } else {
                            this._initial = false;
                            this._state = 6;
                            return false;
                        }
                    } else if (i == 3) {
                        this._initial = false;
                        this._state = 6;
                        return false;
                    } else if (i != 6) {
                        if (i == 7) {
                            this._initial = false;
                            this._state = 8;
                            return true;
                        }
                        throw new IllegalStateException(getStatusString());
                    }
                }
                this._state = 8;
                return true;
            }
            throw new IllegalStateException(getStatusString());
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void dispatch() {
        /*
        r4 = this;
        monitor-enter(r4);
        r0 = r4._state;	 Catch:{ all -> 0x0035 }
        r1 = 2;
        r2 = 1;
        if (r0 == r1) goto L_0x002e;
    L_0x0007:
        r1 = 4;
        r3 = 5;
        if (r0 == r1) goto L_0x0019;
    L_0x000b:
        if (r0 != r3) goto L_0x000f;
    L_0x000d:
        monitor-exit(r4);	 Catch:{ all -> 0x0035 }
        return;
    L_0x000f:
        r0 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0035 }
        r1 = r4.getStatusString();	 Catch:{ all -> 0x0035 }
        r0.<init>(r1);	 Catch:{ all -> 0x0035 }
        throw r0;	 Catch:{ all -> 0x0035 }
    L_0x0019:
        r0 = r4._expired;	 Catch:{ all -> 0x0035 }
        if (r0 != 0) goto L_0x001f;
    L_0x001d:
        r0 = 1;
        goto L_0x0020;
    L_0x001f:
        r0 = 0;
    L_0x0020:
        r4._state = r3;	 Catch:{ all -> 0x0035 }
        r4._resumed = r2;	 Catch:{ all -> 0x0035 }
        monitor-exit(r4);	 Catch:{ all -> 0x0035 }
        if (r0 == 0) goto L_0x002d;
    L_0x0027:
        r4.cancelTimeout();
        r4.scheduleDispatch();
    L_0x002d:
        return;
    L_0x002e:
        r0 = 3;
        r4._state = r0;	 Catch:{ all -> 0x0035 }
        r4._resumed = r2;	 Catch:{ all -> 0x0035 }
        monitor-exit(r4);	 Catch:{ all -> 0x0035 }
        return;
    L_0x0035:
        r0 = move-exception;
        monitor-exit(r4);	 Catch:{ all -> 0x0035 }
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AsyncContinuation.dispatch():void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void expired() {
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = r6._state;	 Catch:{ all -> 0x0069 }
        r1 = 4;
        r2 = 2;
        if (r0 == r2) goto L_0x000b;
    L_0x0007:
        if (r0 == r1) goto L_0x000b;
    L_0x0009:
        monitor-exit(r6);	 Catch:{ all -> 0x0069 }
        return;
    L_0x000b:
        r0 = r6._continuationListeners;	 Catch:{ all -> 0x0069 }
        r3 = r6._asyncListeners;	 Catch:{ all -> 0x0069 }
        r4 = 1;
        r6._expired = r4;	 Catch:{ all -> 0x0069 }
        monitor-exit(r6);	 Catch:{ all -> 0x0069 }
        if (r3 == 0) goto L_0x0032;
    L_0x0015:
        r3 = r3.iterator();
    L_0x0019:
        r4 = r3.hasNext();
        if (r4 == 0) goto L_0x0032;
    L_0x001f:
        r4 = r3.next();
        r4 = (javax.servlet.AsyncListener) r4;
        r5 = r6._event;	 Catch:{ Exception -> 0x002b }
        r4.onTimeout(r5);	 Catch:{ Exception -> 0x002b }
        goto L_0x0019;
    L_0x002b:
        r4 = move-exception;
        r5 = LOG;
        r5.warn(r4);
        goto L_0x0019;
    L_0x0032:
        if (r0 == 0) goto L_0x004f;
    L_0x0034:
        r0 = r0.iterator();
    L_0x0038:
        r3 = r0.hasNext();
        if (r3 == 0) goto L_0x004f;
    L_0x003e:
        r3 = r0.next();
        r3 = (org.eclipse.jetty.continuation.ContinuationListener) r3;
        r3.onTimeout(r6);	 Catch:{ Exception -> 0x0048 }
        goto L_0x0038;
    L_0x0048:
        r3 = move-exception;
        r4 = LOG;
        r4.warn(r3);
        goto L_0x0038;
    L_0x004f:
        monitor-enter(r6);
        r0 = r6._state;	 Catch:{ all -> 0x0066 }
        if (r0 == r2) goto L_0x005e;
    L_0x0054:
        if (r0 == r1) goto L_0x005e;
    L_0x0056:
        r0 = r6._continuation;	 Catch:{ all -> 0x0066 }
        if (r0 != 0) goto L_0x0061;
    L_0x005a:
        r0 = 0;
        r6._expired = r0;	 Catch:{ all -> 0x0066 }
        goto L_0x0061;
    L_0x005e:
        r6.dispatch();	 Catch:{ all -> 0x0066 }
    L_0x0061:
        monitor-exit(r6);	 Catch:{ all -> 0x0066 }
        r6.scheduleDispatch();
        return;
    L_0x0066:
        r0 = move-exception;
        monitor-exit(r6);	 Catch:{ all -> 0x0066 }
        throw r0;
    L_0x0069:
        r0 = move-exception;
        monitor-exit(r6);	 Catch:{ all -> 0x0069 }
        goto L_0x006d;
    L_0x006c:
        throw r0;
    L_0x006d:
        goto L_0x006c;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AsyncContinuation.expired():void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void complete() {
        /*
        r4 = this;
        monitor-enter(r4);
        r0 = r4._state;	 Catch:{ all -> 0x0037 }
        r1 = 1;
        if (r0 == r1) goto L_0x002d;
    L_0x0006:
        r2 = 2;
        r3 = 7;
        if (r0 == r2) goto L_0x0029;
    L_0x000a:
        r2 = 4;
        if (r0 == r2) goto L_0x001a;
    L_0x000d:
        r1 = 6;
        if (r0 == r1) goto L_0x002d;
    L_0x0010:
        r0 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0037 }
        r1 = r4.getStatusString();	 Catch:{ all -> 0x0037 }
        r0.<init>(r1);	 Catch:{ all -> 0x0037 }
        throw r0;	 Catch:{ all -> 0x0037 }
    L_0x001a:
        r4._state = r3;	 Catch:{ all -> 0x0037 }
        r0 = r4._expired;	 Catch:{ all -> 0x0037 }
        r0 = r0 ^ r1;
        monitor-exit(r4);	 Catch:{ all -> 0x0037 }
        if (r0 == 0) goto L_0x0028;
    L_0x0022:
        r4.cancelTimeout();
        r4.scheduleDispatch();
    L_0x0028:
        return;
    L_0x0029:
        r4._state = r3;	 Catch:{ all -> 0x0037 }
        monitor-exit(r4);	 Catch:{ all -> 0x0037 }
        return;
    L_0x002d:
        r0 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0037 }
        r1 = r4.getStatusString();	 Catch:{ all -> 0x0037 }
        r0.<init>(r1);	 Catch:{ all -> 0x0037 }
        throw r0;	 Catch:{ all -> 0x0037 }
    L_0x0037:
        r0 = move-exception;
        monitor-exit(r4);	 Catch:{ all -> 0x0037 }
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AsyncContinuation.complete():void");
    }

    public <T extends AsyncListener> T createListener(Class<T> cls) throws ServletException {
        try {
            return (AsyncListener) cls.newInstance();
        } catch (Class<T> cls2) {
            throw new ServletException(cls2);
        }
    }

    protected void doComplete(Throwable th) {
        synchronized (this) {
            if (this._state == 8) {
                this._state = 9;
                List<ContinuationListener> list = this._continuationListeners;
                List<AsyncListener> list2 = this._asyncListeners;
            } else {
                throw new IllegalStateException(getStatusString());
            }
        }
        if (list2 != null) {
            for (AsyncListener asyncListener : list2) {
                if (th != null) {
                    try {
                        this._event.getSuppliedRequest().setAttribute(RequestDispatcher.ERROR_EXCEPTION, th);
                        this._event.getSuppliedRequest().setAttribute(RequestDispatcher.ERROR_MESSAGE, th.getMessage());
                        asyncListener.onError(this._event);
                    } catch (Throwable e) {
                        LOG.warn(e);
                    }
                } else {
                    asyncListener.onComplete(this._event);
                }
            }
        }
        if (list != null) {
            for (ContinuationListener onComplete : list) {
                try {
                    onComplete.onComplete(this);
                } catch (Throwable e2) {
                    LOG.warn(e2);
                }
            }
        }
    }

    protected void recycle() {
        synchronized (this) {
            int i = this._state;
            if (i == 1 || i == 6) {
                throw new IllegalStateException(getStatusString());
            }
            this._state = 0;
            this._initial = true;
            this._resumed = false;
            this._expired = false;
            this._responseWrapped = false;
            cancelTimeout();
            this._timeoutMs = 30000;
            this._continuationListeners = null;
        }
    }

    public void cancel() {
        synchronized (this) {
            cancelTimeout();
            this._continuationListeners = null;
        }
    }

    protected void scheduleDispatch() {
        EndPoint endPoint = this._connection.getEndPoint();
        if (!endPoint.isBlocking()) {
            ((AsyncEndPoint) endPoint).asyncDispatch();
        }
    }

    protected void scheduleTimeout() {
        EndPoint endPoint = this._connection.getEndPoint();
        if (this._timeoutMs <= 0) {
            return;
        }
        if (endPoint.isBlocking()) {
            synchronized (this) {
                this._expireAt = System.currentTimeMillis() + this._timeoutMs;
                long j = this._timeoutMs;
                while (this._expireAt > 0 && j > 0 && this._connection.getServer().isRunning()) {
                    try {
                        wait(j);
                    } catch (Throwable e) {
                        LOG.ignore(e);
                    }
                    j = this._expireAt - System.currentTimeMillis();
                }
                if (this._expireAt > 0 && j <= 0 && this._connection.getServer().isRunning()) {
                    expired();
                }
            }
            return;
        }
        ((AsyncEndPoint) endPoint).scheduleTimeout(this._event._timeout, this._timeoutMs);
    }

    protected void cancelTimeout() {
        EndPoint endPoint = this._connection.getEndPoint();
        if (endPoint.isBlocking()) {
            synchronized (this) {
                this._expireAt = 0;
                notifyAll();
            }
            return;
        }
        AsyncEventState asyncEventState = this._event;
        if (asyncEventState != null) {
            ((AsyncEndPoint) endPoint).cancelTimeout(asyncEventState._timeout);
        }
    }

    public boolean isCompleting() {
        boolean z;
        synchronized (this) {
            z = this._state == 7;
        }
        return z;
    }

    boolean isUncompleted() {
        boolean z;
        synchronized (this) {
            z = this._state == 8;
        }
        return z;
    }

    public boolean isComplete() {
        boolean z;
        synchronized (this) {
            z = this._state == 9;
        }
        return z;
    }

    public boolean isAsyncStarted() {
        synchronized (this) {
            int i = this._state;
            if (i == 2 || i == 3 || i == 4 || i == 5) {
                return true;
            }
            return false;
        }
    }

    public boolean isAsync() {
        synchronized (this) {
            int i = this._state;
            if (i == 0 || i == 1 || i == 8 || i == 9) {
                return false;
            }
            return true;
        }
    }

    public void dispatch(ServletContext servletContext, String str) {
        this._event._dispatchContext = servletContext;
        this._event._pathInContext = str;
        dispatch();
    }

    public void dispatch(String str) {
        this._event._pathInContext = str;
        dispatch();
    }

    public Request getBaseRequest() {
        return this._connection.getRequest();
    }

    public ServletRequest getRequest() {
        AsyncEvent asyncEvent = this._event;
        if (asyncEvent != null) {
            return asyncEvent.getSuppliedRequest();
        }
        return this._connection.getRequest();
    }

    public ServletResponse getResponse() {
        if (this._responseWrapped) {
            AsyncEvent asyncEvent = this._event;
            if (!(asyncEvent == null || asyncEvent.getSuppliedResponse() == null)) {
                return this._event.getSuppliedResponse();
            }
        }
        return this._connection.getResponse();
    }

    public void start(final Runnable runnable) {
        final AsyncEventState asyncEventState = this._event;
        if (asyncEventState != null) {
            this._connection.getServer().getThreadPool().dispatch(new Runnable() {
                public void run() {
                    ((Context) asyncEventState.getServletContext()).getContextHandler().handle(runnable);
                }
            });
        }
    }

    public boolean hasOriginalRequestAndResponse() {
        boolean z;
        synchronized (this) {
            z = this._event != null && this._event.getSuppliedRequest() == this._connection._request && this._event.getSuppliedResponse() == this._connection._response;
        }
        return z;
    }

    public ContextHandler getContextHandler() {
        AsyncEventState asyncEventState = this._event;
        return asyncEventState != null ? ((Context) asyncEventState.getServletContext()).getContextHandler() : null;
    }

    public boolean isResumed() {
        boolean z;
        synchronized (this) {
            z = this._resumed;
        }
        return z;
    }

    public boolean isExpired() {
        boolean z;
        synchronized (this) {
            z = this._expired;
        }
        return z;
    }

    public void resume() {
        dispatch();
    }

    protected void startAsync(ServletContext servletContext, ServletRequest servletRequest, ServletResponse servletResponse) {
        synchronized (this) {
            this._responseWrapped = !(servletResponse instanceof Response);
            doSuspend(servletContext, servletRequest, servletResponse);
            if ((servletRequest instanceof HttpServletRequest) != null) {
                this._event._pathInContext = URIUtil.addPaths(((HttpServletRequest) servletRequest).getServletPath(), ((HttpServletRequest) servletRequest).getPathInfo());
            }
        }
    }

    protected void startAsync() {
        this._responseWrapped = false;
        this._continuation = false;
        doSuspend(this._connection.getRequest().getServletContext(), this._connection.getRequest(), this._connection.getResponse());
    }

    public void suspend(ServletResponse servletResponse) {
        this._continuation = true;
        this._responseWrapped = true ^ (servletResponse instanceof Response);
        doSuspend(this._connection.getRequest().getServletContext(), this._connection.getRequest(), servletResponse);
    }

    public void suspend() {
        this._responseWrapped = false;
        this._continuation = true;
        doSuspend(this._connection.getRequest().getServletContext(), this._connection.getRequest(), this._connection.getResponse());
    }

    public ServletResponse getServletResponse() {
        if (this._responseWrapped) {
            AsyncEvent asyncEvent = this._event;
            if (!(asyncEvent == null || asyncEvent.getSuppliedResponse() == null)) {
                return this._event.getSuppliedResponse();
            }
        }
        return this._connection.getResponse();
    }

    public Object getAttribute(String str) {
        return this._connection.getRequest().getAttribute(str);
    }

    public void removeAttribute(String str) {
        this._connection.getRequest().removeAttribute(str);
    }

    public void setAttribute(String str, Object obj) {
        this._connection.getRequest().setAttribute(str, obj);
    }

    public void undispatch() {
        if (!isSuspended()) {
            throw new IllegalStateException("!suspended");
        } else if (LOG.isDebugEnabled()) {
            throw new ContinuationThrowable();
        } else {
            throw __exception;
        }
    }
}
