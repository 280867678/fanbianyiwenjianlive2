package org.fourthline.cling.transport.impl;

import java.io.IOException;
import java.net.InetAddress;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.AsyncContext;
import javax.servlet.AsyncEvent;
import javax.servlet.AsyncListener;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.fourthline.cling.model.message.Connection;
import org.fourthline.cling.transport.Router;
import org.fourthline.cling.transport.spi.InitializationException;
import org.fourthline.cling.transport.spi.StreamServer;

public class AsyncServletStreamServerImpl implements StreamServer<AsyncServletStreamServerConfigurationImpl> {
    private static final Logger log = Logger.getLogger(StreamServer.class.getName());
    protected final AsyncServletStreamServerConfigurationImpl configuration;
    protected String hostAddress;
    protected int localPort;
    private int mCounter = 0;

    protected class AsyncServletConnection implements Connection {
        protected HttpServletRequest request;

        public AsyncServletConnection(HttpServletRequest httpServletRequest) {
            this.request = httpServletRequest;
        }

        public HttpServletRequest getRequest() {
            return this.request;
        }

        public boolean isOpen() {
            return AsyncServletStreamServerImpl.this.isConnectionOpen(getRequest());
        }

        public InetAddress getRemoteAddress() {
            try {
                return InetAddress.getByName(getRequest().getRemoteAddr());
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }

        public InetAddress getLocalAddress() {
            try {
                return InetAddress.getByName(getRequest().getLocalAddr());
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    protected boolean isConnectionOpen(HttpServletRequest httpServletRequest) {
        return true;
    }

    public AsyncServletStreamServerImpl(AsyncServletStreamServerConfigurationImpl asyncServletStreamServerConfigurationImpl) {
        this.configuration = asyncServletStreamServerConfigurationImpl;
    }

    public AsyncServletStreamServerConfigurationImpl getConfiguration() {
        return this.configuration;
    }

    public synchronized void init(InetAddress inetAddress, Router router) throws InitializationException {
        try {
            if (log.isLoggable(Level.FINE)) {
                log.fine("Setting executor service on servlet container adapter");
            }
            getConfiguration().getServletContainerAdapter().setExecutorService(router.getConfiguration().getStreamServerExecutorService());
            if (log.isLoggable(Level.FINE)) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Adding connector: ");
                stringBuilder.append(inetAddress);
                stringBuilder.append(":");
                stringBuilder.append(getConfiguration().getListenPort());
                logger.fine(stringBuilder.toString());
            }
            this.hostAddress = inetAddress.getHostAddress();
            this.localPort = getConfiguration().getServletContainerAdapter().addConnector(this.hostAddress, getConfiguration().getListenPort());
            getConfiguration().getServletContainerAdapter().registerServlet(router.getConfiguration().getNamespace().getBasePath().getPath(), createServlet(router));
        } catch (InetAddress inetAddress2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Could not initialize ");
            stringBuilder2.append(getClass().getSimpleName());
            stringBuilder2.append(": ");
            stringBuilder2.append(inetAddress2.toString());
            throw new InitializationException(stringBuilder2.toString(), inetAddress2);
        }
    }

    public synchronized int getPort() {
        return this.localPort;
    }

    public synchronized void stop() {
        getConfiguration().getServletContainerAdapter().removeConnector(this.hostAddress, this.localPort);
    }

    public void run() {
        getConfiguration().getServletContainerAdapter().startIfNotRunning();
    }

    protected Servlet createServlet(final Router router) {
        return new HttpServlet() {
            protected void service(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
                final long currentTimeMillis = System.currentTimeMillis();
                httpServletResponse = AsyncServletStreamServerImpl.this.mCounter = AsyncServletStreamServerImpl.this.mCounter + 1;
                if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                    AsyncServletStreamServerImpl.log.fine(String.format("HttpServlet.service(): id: %3d, request URI: %s", new Object[]{Integer.valueOf(httpServletResponse), httpServletRequest.getRequestURI()}));
                }
                AsyncContext startAsync = httpServletRequest.startAsync();
                startAsync.setTimeout((long) (AsyncServletStreamServerImpl.this.getConfiguration().getAsyncTimeoutSeconds() * 1000));
                startAsync.addListener(new AsyncListener() {
                    public void onTimeout(AsyncEvent asyncEvent) throws IOException {
                        long currentTimeMillis = System.currentTimeMillis() - currentTimeMillis;
                        if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                            AsyncServletStreamServerImpl.log.fine(String.format("AsyncListener.onTimeout(): id: %3d, duration: %,4d, request: %s", new Object[]{Integer.valueOf(httpServletResponse), Long.valueOf(currentTimeMillis), asyncEvent.getSuppliedRequest()}));
                        }
                    }

                    public void onStartAsync(AsyncEvent asyncEvent) throws IOException {
                        if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                            AsyncServletStreamServerImpl.log.fine(String.format("AsyncListener.onStartAsync(): id: %3d, request: %s", new Object[]{Integer.valueOf(httpServletResponse), asyncEvent.getSuppliedRequest()}));
                        }
                    }

                    public void onError(AsyncEvent asyncEvent) throws IOException {
                        long currentTimeMillis = System.currentTimeMillis() - currentTimeMillis;
                        if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                            AsyncServletStreamServerImpl.log.fine(String.format("AsyncListener.onError(): id: %3d, duration: %,4d, response: %s", new Object[]{Integer.valueOf(httpServletResponse), Long.valueOf(currentTimeMillis), asyncEvent.getSuppliedResponse()}));
                        }
                    }

                    public void onComplete(AsyncEvent asyncEvent) throws IOException {
                        long currentTimeMillis = System.currentTimeMillis() - currentTimeMillis;
                        if (AsyncServletStreamServerImpl.log.isLoggable(Level.FINE)) {
                            AsyncServletStreamServerImpl.log.fine(String.format("AsyncListener.onComplete(): id: %3d, duration: %,4d, response: %s", new Object[]{Integer.valueOf(httpServletResponse), Long.valueOf(currentTimeMillis), asyncEvent.getSuppliedResponse()}));
                        }
                    }
                });
                router.received(new AsyncServletUpnpStream(router.getProtocolFactory(), startAsync, httpServletRequest) {
                    protected Connection createConnection() {
                        return new AsyncServletConnection(getRequest());
                    }
                });
            }
        };
    }
}
