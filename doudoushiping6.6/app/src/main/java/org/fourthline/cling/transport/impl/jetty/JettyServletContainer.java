package org.fourthline.cling.transport.impl.jetty;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.Servlet;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.server.AbstractC20741h;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.server.p563a.C20664a;
import org.eclipse.jetty.servlet.C20831d;
import org.eclipse.jetty.servlet.C20840f;
import org.eclipse.jetty.util.p579h.AbstractC20944d;
import org.eclipse.jetty.util.p579h.C20938a;
import org.fourthline.cling.transport.spi.ServletContainerAdapter;

/* loaded from: classes.dex */
public class JettyServletContainer implements ServletContainerAdapter {
    protected C20810w server;
    private static final Logger log = Logger.getLogger(JettyServletContainer.class.getName());
    public static final JettyServletContainer INSTANCE = new JettyServletContainer();

    private JettyServletContainer() {
        resetServer();
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized void setExecutorService(ExecutorService executorService) {
        if (INSTANCE.server.m4003g() == null) {
            INSTANCE.server.m4019a((AbstractC20944d) new C20938a(executorService) { // from class: org.fourthline.cling.transport.impl.jetty.JettyServletContainer.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // org.eclipse.jetty.util.p579h.C20938a, org.eclipse.jetty.util.p573b.AbstractC20884a
                public void doStop() throws Exception {
                }
            });
        }
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized int addConnector(String str, int i) throws IOException {
        C20664a aVar;
        aVar = new C20664a();
        aVar.mo4614a(str);
        aVar.mo4615a(i);
        aVar.mo4239Z_();
        this.server.m4022a((AbstractC20741h) aVar);
        if (this.server.isStarted()) {
            try {
                aVar.start();
            } catch (Exception e) {
                Logger logger = log;
                logger.severe("Couldn't start connector: " + aVar + ConstantUtils.PLACEHOLDER_STR_ONE + e);
                throw new RuntimeException(e);
            }
        }
        return aVar.mo4235ae();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (r3.isStarted() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        if (r3.isStarting() == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        r3.stop();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        r5.server.m4012b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        if (r0.length != 1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
        org.fourthline.cling.transport.impl.jetty.JettyServletContainer.log.info("No more connectors, stopping Jetty server");
        stopIfRunning();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        r7 = org.fourthline.cling.transport.impl.jetty.JettyServletContainer.log;
        r7.severe("Couldn't stop connector: " + r3 + com.tomatolive.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
        throw new java.lang.RuntimeException(r6);
     */
    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void removeConnector(java.lang.String r6, int r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            org.eclipse.jetty.server.w r0 = r5.server     // Catch: java.lang.Throwable -> L6a
            org.eclipse.jetty.server.h[] r0 = r0.m4005f()     // Catch: java.lang.Throwable -> L6a
            int r1 = r0.length     // Catch: java.lang.Throwable -> L6a
            r2 = 0
        L9:
            if (r2 >= r1) goto L68
            r3 = r0[r2]     // Catch: java.lang.Throwable -> L6a
            java.lang.String r4 = r3.mo4606c()     // Catch: java.lang.Throwable -> L6a
            boolean r4 = r4.equals(r6)     // Catch: java.lang.Throwable -> L6a
            if (r4 == 0) goto L65
            int r4 = r3.mo4235ae()     // Catch: java.lang.Throwable -> L6a
            if (r4 != r7) goto L65
            boolean r6 = r3.isStarted()     // Catch: java.lang.Throwable -> L6a
            if (r6 != 0) goto L29
            boolean r6 = r3.isStarting()     // Catch: java.lang.Throwable -> L6a
            if (r6 == 0) goto L2c
        L29:
            r3.stop()     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L6a
        L2c:
            org.eclipse.jetty.server.w r6 = r5.server     // Catch: java.lang.Throwable -> L6a
            r6.m4012b(r3)     // Catch: java.lang.Throwable -> L6a
            int r6 = r0.length     // Catch: java.lang.Throwable -> L6a
            r7 = 1
            if (r6 != r7) goto L68
            java.util.logging.Logger r6 = org.fourthline.cling.transport.impl.jetty.JettyServletContainer.log     // Catch: java.lang.Throwable -> L6a
            java.lang.String r7 = "No more connectors, stopping Jetty server"
            r6.info(r7)     // Catch: java.lang.Throwable -> L6a
            r5.stopIfRunning()     // Catch: java.lang.Throwable -> L6a
            goto L68
        L40:
            r6 = move-exception
            java.util.logging.Logger r7 = org.fourthline.cling.transport.impl.jetty.JettyServletContainer.log     // Catch: java.lang.Throwable -> L6a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6a
            r0.<init>()     // Catch: java.lang.Throwable -> L6a
            java.lang.String r1 = "Couldn't stop connector: "
            r0.append(r1)     // Catch: java.lang.Throwable -> L6a
            r0.append(r3)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r1 = " "
            r0.append(r1)     // Catch: java.lang.Throwable -> L6a
            r0.append(r6)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L6a
            r7.severe(r0)     // Catch: java.lang.Throwable -> L6a
            java.lang.RuntimeException r7 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L6a
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L6a
            throw r7     // Catch: java.lang.Throwable -> L6a
        L65:
            int r2 = r2 + 1
            goto L9
        L68:
            monitor-exit(r5)
            return
        L6a:
            r6 = move-exception
            monitor-exit(r5)
            goto L6e
        L6d:
            throw r6
        L6e:
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.impl.jetty.JettyServletContainer.removeConnector(java.lang.String, int):void");
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized void registerServlet(String str, Servlet servlet) {
        if (this.server.m4366J() == null) {
            Logger logger = log;
            logger.info("Registering UPnP servlet under context path: " + str);
            C20831d dVar = new C20831d(0);
            if (str != null && str.length() > 0) {
                dVar.m4478e(str);
            }
            dVar.m3841a(new C20840f(servlet), "/*");
            this.server.m4365a((AbstractC20789k) dVar);
        }
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized void startIfNotRunning() {
        if (!this.server.isStarted() && !this.server.isStarting()) {
            log.info("Starting Jetty server... ");
            try {
                this.server.start();
            } catch (Exception e) {
                Logger logger = log;
                logger.severe("Couldn't start Jetty server: " + e);
                throw new RuntimeException(e);
            }
        }
    }

    @Override // org.fourthline.cling.transport.spi.ServletContainerAdapter
    public synchronized void stopIfRunning() {
        if (!this.server.isStopped() && !this.server.isStopping()) {
            log.info("Stopping Jetty server...");
            try {
                this.server.stop();
                resetServer();
            } catch (Exception e) {
                Logger logger = log;
                logger.severe("Couldn't stop Jetty server: " + e);
                throw new RuntimeException(e);
            }
        }
    }

    protected void resetServer() {
        this.server = new C20810w();
        this.server.m4014b(1000);
    }

    public static boolean isConnectionOpen(HttpServletRequest httpServletRequest) {
        return isConnectionOpen(httpServletRequest, ConstantUtils.PLACEHOLDER_STR_ONE.getBytes());
    }

    public static boolean isConnectionOpen(HttpServletRequest httpServletRequest, byte[] bArr) {
        Socket socket = (Socket) ((C20801s) httpServletRequest).m4167aa().m5474q().mo5380u();
        if (log.isLoggable(Level.FINE)) {
            Logger logger = log;
            logger.fine("Checking if client connection is still open: " + socket.getRemoteSocketAddress());
        }
        try {
            socket.getOutputStream().write(bArr);
            socket.getOutputStream().flush();
            return true;
        } catch (IOException unused) {
            if (!log.isLoggable(Level.FINE)) {
                return false;
            }
            Logger logger2 = log;
            logger2.fine("Client connection has been closed: " + socket.getRemoteSocketAddress());
            return false;
        }
    }
}
