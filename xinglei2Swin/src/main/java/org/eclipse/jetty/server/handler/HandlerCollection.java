package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.component.LifeCycle;

public class HandlerCollection extends AbstractHandlerContainer {
    private volatile Handler[] _handlers;
    private final boolean _mutableWhenRunning;
    private boolean _parallelStart;

    public HandlerCollection() {
        this._parallelStart = false;
        this._mutableWhenRunning = false;
    }

    public HandlerCollection(boolean z) {
        this._parallelStart = false;
        this._mutableWhenRunning = z;
    }

    public Handler[] getHandlers() {
        return this._handlers;
    }

    public void setHandlers(Handler[] handlerArr) {
        if (!this._mutableWhenRunning) {
            if (isStarted()) {
                throw new IllegalStateException(AbstractLifeCycle.STARTED);
            }
        }
        Object[] objArr = this._handlers == null ? null : (Handler[]) this._handlers.clone();
        this._handlers = handlerArr;
        Server server = getServer();
        MultiException multiException = new MultiException();
        int i = 0;
        int i2 = 0;
        while (handlerArr != null && i2 < handlerArr.length) {
            if (handlerArr[i2].getServer() != server) {
                handlerArr[i2].setServer(server);
            }
            i2++;
        }
        if (getServer() != null) {
            getServer().getContainer().update(this, objArr, handlerArr, "handler");
        }
        while (objArr != null && i < objArr.length) {
            if (objArr[i] != null) {
                try {
                    if (objArr[i].isStarted() != null) {
                        objArr[i].stop();
                    }
                } catch (Handler[] handlerArr2) {
                    multiException.add(handlerArr2);
                }
            }
            i++;
        }
        multiException.ifExceptionThrowRuntime();
    }

    public boolean isParallelStart() {
        return this._parallelStart;
    }

    public void setParallelStart(boolean z) {
        this._parallelStart = z;
    }

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (this._handlers != null && isStarted()) {
            Throwable th = null;
            for (Handler handle : this._handlers) {
                try {
                    handle.handle(str, request, httpServletRequest, httpServletResponse);
                } catch (String str2) {
                    throw str2;
                } catch (String str22) {
                    throw str22;
                } catch (Throwable e) {
                    if (th == null) {
                        th = new MultiException();
                    }
                    th.add(e);
                }
            }
            if (th == null) {
                return;
            }
            if (th.size() == 1) {
                throw new ServletException(th.getThrowable(0));
            }
            throw new ServletException(th);
        }
    }

    protected void doStart() throws Exception {
        MultiException multiException = new MultiException();
        if (this._handlers != null) {
            if (this._parallelStart) {
                CountDownLatch countDownLatch = new CountDownLatch(this._handlers.length);
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                for (int i = 0; i < this._handlers.length; i++) {
                    final ClassLoader classLoader = contextClassLoader;
                    final int i2 = i;
                    final MultiException multiException2 = multiException;
                    final CountDownLatch countDownLatch2 = countDownLatch;
                    getServer().getThreadPool().dispatch(new Runnable() {
                        public void run() {
                            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                            try {
                                Thread.currentThread().setContextClassLoader(classLoader);
                                HandlerCollection.this._handlers[i2].start();
                            } catch (Throwable th) {
                                Thread.currentThread().setContextClassLoader(contextClassLoader);
                                countDownLatch2.countDown();
                            }
                            Thread.currentThread().setContextClassLoader(contextClassLoader);
                            countDownLatch2.countDown();
                        }
                    });
                }
                countDownLatch.await();
            } else {
                for (LifeCycle start : this._handlers) {
                    try {
                        start.start();
                    } catch (Throwable th) {
                        multiException.add(th);
                    }
                }
            }
        }
        super.doStart();
        multiException.ifExceptionThrow();
    }

    protected void doStop() throws Exception {
        MultiException multiException = new MultiException();
        try {
            super.doStop();
        } catch (Throwable th) {
            multiException.add(th);
        }
        if (this._handlers != null) {
            int length = this._handlers.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    break;
                }
                try {
                    this._handlers[i].stop();
                } catch (Throwable th2) {
                    multiException.add(th2);
                }
                length = i;
            }
        }
        multiException.ifExceptionThrow();
    }

    public void setServer(Server server) {
        if (isStarted()) {
            throw new IllegalStateException(AbstractLifeCycle.STARTED);
        }
        Server server2 = getServer();
        super.setServer(server);
        Handler[] handlers = getHandlers();
        int i = 0;
        while (handlers != null && i < handlers.length) {
            handlers[i].setServer(server);
            i++;
        }
        if (server != null && server != server2) {
            server.getContainer().update(this, null, this._handlers, "handler");
        }
    }

    public void addHandler(Handler handler) {
        setHandlers((Handler[]) LazyList.addToArray(getHandlers(), handler, Handler.class));
    }

    public void removeHandler(Handler handler) {
        Handler[] handlers = getHandlers();
        if (handlers != null && handlers.length > 0) {
            setHandlers((Handler[]) LazyList.removeFromArray(handlers, handler));
        }
    }

    protected Object expandChildren(Object obj, Class cls) {
        Handler[] handlers = getHandlers();
        int i = 0;
        while (handlers != null && i < handlers.length) {
            obj = expandHandler(handlers[i], obj, cls);
            i++;
        }
        return obj;
    }

    public void destroy() {
        if (isStopped()) {
            Handler[] childHandlers = getChildHandlers();
            setHandlers(null);
            for (Handler destroy : childHandlers) {
                destroy.destroy();
            }
            super.destroy();
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }
}
