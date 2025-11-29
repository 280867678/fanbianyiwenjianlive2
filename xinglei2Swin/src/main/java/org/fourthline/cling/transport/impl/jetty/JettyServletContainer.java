package org.fourthline.cling.transport.impl.jetty;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.logging.Logger;
import javax.servlet.Servlet;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.server.Connector;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.bio.SocketConnector;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.eclipse.jetty.util.thread.ExecutorThreadPool;
import org.fourthline.cling.transport.spi.ServletContainerAdapter;

public class JettyServletContainer implements ServletContainerAdapter {
    public static final JettyServletContainer INSTANCE = new JettyServletContainer();
    private static final Logger log = Logger.getLogger(JettyServletContainer.class.getName());
    protected Server server;

    public static boolean isConnectionOpen(javax.servlet.http.HttpServletRequest r1, byte[] r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.fourthline.cling.transport.impl.jetty.JettyServletContainer.isConnectionOpen(javax.servlet.http.HttpServletRequest, byte[]):boolean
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
        r3 = (org.eclipse.jetty.server.Request) r3;
        r3 = r3.getConnection();
        r3 = r3.getEndPoint();
        r3 = r3.getTransport();
        r3 = (java.net.Socket) r3;
        r0 = log;
        r1 = java.util.logging.Level.FINE;
        r0 = r0.isLoggable(r1);
        if (r0 == 0) goto L_0x0034;
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Checking if client connection is still open: ";
        r1.append(r2);
        r2 = r3.getRemoteSocketAddress();
        r1.append(r2);
        r1 = r1.toString();
        r0.fine(r1);
        r0 = r3.getOutputStream();
        r0.write(r4);
        r4 = r3.getOutputStream();
        r4.flush();
        r3 = 1;
        return r3;
        r4 = log;
        r0 = java.util.logging.Level.FINE;
        r4 = r4.isLoggable(r0);
        if (r4 == 0) goto L_0x0069;
        r4 = log;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Client connection has been closed: ";
        r0.append(r1);
        r3 = r3.getRemoteSocketAddress();
        r0.append(r3);
        r3 = r0.toString();
        r4.fine(r3);
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.jetty.JettyServletContainer.isConnectionOpen(javax.servlet.http.HttpServletRequest, byte[]):boolean");
    }

    private JettyServletContainer() {
        resetServer();
    }

    public synchronized void setExecutorService(ExecutorService executorService) {
        if (INSTANCE.server.getThreadPool() == null) {
            INSTANCE.server.setThreadPool(new ExecutorThreadPool(executorService) {
                protected void doStop() throws Exception {
                }
            });
        }
    }

    public synchronized int addConnector(String str, int i) throws IOException {
        SocketConnector socketConnector;
        socketConnector = new SocketConnector();
        socketConnector.setHost(str);
        socketConnector.setPort(i);
        socketConnector.open();
        this.server.addConnector(socketConnector);
        if (this.server.isStarted() != null) {
            try {
                socketConnector.start();
            } catch (String str2) {
                i = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't start connector: ");
                stringBuilder.append(socketConnector);
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                stringBuilder.append(str2);
                i.severe(stringBuilder.toString());
                throw new RuntimeException(str2);
            }
        }
        return socketConnector.getLocalPort();
    }

    public synchronized void removeConnector(String str, int i) {
        Connector[] connectors = this.server.getConnectors();
        int length = connectors.length;
        int i2 = 0;
        while (i2 < length) {
            Object obj = connectors[i2];
            if (obj.getHost().equals(str) && obj.getLocalPort() == i) {
                if (!(obj.isStarted() == null && obj.isStarting() == null)) {
                    try {
                        obj.stop();
                    } catch (String str2) {
                        i = log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Couldn't stop connector: ");
                        stringBuilder.append(obj);
                        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                        stringBuilder.append(str2);
                        i.severe(stringBuilder.toString());
                        throw new RuntimeException(str2);
                    }
                }
                this.server.removeConnector(obj);
                if (connectors.length == 1) {
                    log.info("No more connectors, stopping Jetty server");
                    stopIfRunning();
                }
            } else {
                i2++;
            }
        }
    }

    public synchronized void registerServlet(String str, Servlet servlet) {
        if (this.server.getHandler() == null) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Registering UPnP servlet under context path: ");
            stringBuilder.append(str);
            logger.info(stringBuilder.toString());
            Handler servletContextHandler = new ServletContextHandler(0);
            if (str != null && str.length() > 0) {
                servletContextHandler.setContextPath(str);
            }
            servletContextHandler.addServlet(new ServletHolder(servlet), "/*");
            this.server.setHandler(servletContextHandler);
        }
    }

    public synchronized void startIfNotRunning() {
        if (!(this.server.isStarted() || this.server.isStarting())) {
            log.info("Starting Jetty server... ");
            try {
                this.server.start();
            } catch (Throwable e) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't start Jetty server: ");
                stringBuilder.append(e);
                logger.severe(stringBuilder.toString());
                throw new RuntimeException(e);
            }
        }
    }

    public synchronized void stopIfRunning() {
        if (!(this.server.isStopped() || this.server.isStopping())) {
            log.info("Stopping Jetty server...");
            try {
                this.server.stop();
                resetServer();
            } catch (Throwable e) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't stop Jetty server: ");
                stringBuilder.append(e);
                logger.severe(stringBuilder.toString());
                throw new RuntimeException(e);
            } catch (Throwable th) {
                resetServer();
            }
        }
    }

    protected void resetServer() {
        this.server = new Server();
        this.server.setGracefulShutdown(1000);
    }

    public static boolean isConnectionOpen(HttpServletRequest httpServletRequest) {
        return isConnectionOpen(httpServletRequest, ConstantUtils.PLACEHOLDER_STR_ONE.getBytes());
    }
}
