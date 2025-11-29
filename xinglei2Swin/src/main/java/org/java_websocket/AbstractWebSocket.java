package org.java_websocket;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.java_websocket.util.NamedThreadFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractWebSocket extends WebSocketAdapter {
    private ScheduledFuture connectionLostCheckerFuture;
    private ScheduledExecutorService connectionLostCheckerService;
    private long connectionLostTimeout = TimeUnit.SECONDS.toNanos(60);
    private final Logger log = LoggerFactory.getLogger(AbstractWebSocket.class);
    private boolean reuseAddr;
    private final Object syncConnectionLost = new Object();
    private boolean tcpNoDelay;
    private boolean websocketRunning = false;

    protected abstract Collection<WebSocket> getConnections();

    public int getConnectionLostTimeout() {
        int toSeconds;
        synchronized (this.syncConnectionLost) {
            toSeconds = (int) TimeUnit.NANOSECONDS.toSeconds(this.connectionLostTimeout);
        }
        return toSeconds;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setConnectionLostTimeout(int r6) {
        /*
        r5 = this;
        r0 = r5.syncConnectionLost;
        monitor-enter(r0);
        r1 = java.util.concurrent.TimeUnit.SECONDS;	 Catch:{ all -> 0x005b }
        r2 = (long) r6;	 Catch:{ all -> 0x005b }
        r1 = r1.toNanos(r2);	 Catch:{ all -> 0x005b }
        r5.connectionLostTimeout = r1;	 Catch:{ all -> 0x005b }
        r1 = r5.connectionLostTimeout;	 Catch:{ all -> 0x005b }
        r3 = 0;
        r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
        if (r6 > 0) goto L_0x0020;
    L_0x0014:
        r6 = r5.log;	 Catch:{ all -> 0x005b }
        r1 = "Connection lost timer stopped";
        r6.trace(r1);	 Catch:{ all -> 0x005b }
        r5.cancelConnectionLostTimer();	 Catch:{ all -> 0x005b }
        monitor-exit(r0);	 Catch:{ all -> 0x005b }
        return;
    L_0x0020:
        r6 = r5.websocketRunning;	 Catch:{ all -> 0x005b }
        if (r6 == 0) goto L_0x0059;
    L_0x0024:
        r6 = r5.log;	 Catch:{ all -> 0x005b }
        r1 = "Connection lost timer restarted";
        r6.trace(r1);	 Catch:{ all -> 0x005b }
        r6 = new java.util.ArrayList;	 Catch:{ Exception -> 0x004e }
        r1 = r5.getConnections();	 Catch:{ Exception -> 0x004e }
        r6.<init>(r1);	 Catch:{ Exception -> 0x004e }
        r6 = r6.iterator();	 Catch:{ Exception -> 0x004e }
    L_0x0038:
        r1 = r6.hasNext();	 Catch:{ Exception -> 0x004e }
        if (r1 == 0) goto L_0x0056;
    L_0x003e:
        r1 = r6.next();	 Catch:{ Exception -> 0x004e }
        r1 = (org.java_websocket.WebSocket) r1;	 Catch:{ Exception -> 0x004e }
        r2 = r1 instanceof org.java_websocket.WebSocketImpl;	 Catch:{ Exception -> 0x004e }
        if (r2 == 0) goto L_0x0038;
    L_0x0048:
        r1 = (org.java_websocket.WebSocketImpl) r1;	 Catch:{ Exception -> 0x004e }
        r1.updateLastPong();	 Catch:{ Exception -> 0x004e }
        goto L_0x0038;
    L_0x004e:
        r6 = move-exception;
        r1 = r5.log;	 Catch:{ all -> 0x005b }
        r2 = "Exception during connection lost restart";
        r1.error(r2, r6);	 Catch:{ all -> 0x005b }
    L_0x0056:
        r5.restartConnectionLostTimer();	 Catch:{ all -> 0x005b }
    L_0x0059:
        monitor-exit(r0);	 Catch:{ all -> 0x005b }
        return;
    L_0x005b:
        r6 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x005b }
        goto L_0x005f;
    L_0x005e:
        throw r6;
    L_0x005f:
        goto L_0x005e;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.AbstractWebSocket.setConnectionLostTimeout(int):void");
    }

    protected void stopConnectionLostTimer() {
        synchronized (this.syncConnectionLost) {
            if (!(this.connectionLostCheckerService == null && this.connectionLostCheckerFuture == null)) {
                this.websocketRunning = false;
                this.log.trace("Connection lost timer stopped");
                cancelConnectionLostTimer();
            }
        }
    }

    protected void startConnectionLostTimer() {
        synchronized (this.syncConnectionLost) {
            if (this.connectionLostTimeout <= 0) {
                this.log.trace("Connection lost timer deactivated");
                return;
            }
            this.log.trace("Connection lost timer started");
            this.websocketRunning = true;
            restartConnectionLostTimer();
        }
    }

    private void restartConnectionLostTimer() {
        cancelConnectionLostTimer();
        this.connectionLostCheckerService = Executors.newSingleThreadScheduledExecutor(new NamedThreadFactory("connectionLostChecker"));
        Runnable anonymousClass1 = new Runnable() {
            private ArrayList<WebSocket> connections = new ArrayList();

            public void run() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                /*
                r6 = this;
                r0 = r6.connections;
                r0.clear();
                r0 = r6.connections;	 Catch:{ Exception -> 0x0040 }
                r1 = org.java_websocket.AbstractWebSocket.this;	 Catch:{ Exception -> 0x0040 }
                r1 = r1.getConnections();	 Catch:{ Exception -> 0x0040 }
                r0.addAll(r1);	 Catch:{ Exception -> 0x0040 }
                r0 = java.lang.System.nanoTime();	 Catch:{ Exception -> 0x0040 }
                r0 = (double) r0;	 Catch:{ Exception -> 0x0040 }
                r2 = org.java_websocket.AbstractWebSocket.this;	 Catch:{ Exception -> 0x0040 }
                r2 = r2.connectionLostTimeout;	 Catch:{ Exception -> 0x0040 }
                r2 = (double) r2;
                r4 = 4609434218613702656; // 0x3ff8000000000000 float:0.0 double:1.5;
                java.lang.Double.isNaN(r2);
                r2 = r2 * r4;
                java.lang.Double.isNaN(r0);
                r0 = r0 - r2;
                r0 = (long) r0;
                r2 = r6.connections;	 Catch:{ Exception -> 0x0040 }
                r2 = r2.iterator();	 Catch:{ Exception -> 0x0040 }
            L_0x002e:
                r3 = r2.hasNext();	 Catch:{ Exception -> 0x0040 }
                if (r3 == 0) goto L_0x0040;	 Catch:{ Exception -> 0x0040 }
            L_0x0034:
                r3 = r2.next();	 Catch:{ Exception -> 0x0040 }
                r3 = (org.java_websocket.WebSocket) r3;	 Catch:{ Exception -> 0x0040 }
                r4 = org.java_websocket.AbstractWebSocket.this;	 Catch:{ Exception -> 0x0040 }
                r4.executeConnectionLostDetection(r3, r0);	 Catch:{ Exception -> 0x0040 }
                goto L_0x002e;
            L_0x0040:
                r0 = r6.connections;
                r0.clear();
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.AbstractWebSocket.1.run():void");
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.connectionLostCheckerService;
        long j = this.connectionLostTimeout;
        this.connectionLostCheckerFuture = scheduledExecutorService.scheduleAtFixedRate(anonymousClass1, j, j, TimeUnit.NANOSECONDS);
    }

    private void executeConnectionLostDetection(WebSocket webSocket, long j) {
        if (webSocket instanceof WebSocketImpl) {
            WebSocketImpl webSocketImpl = (WebSocketImpl) webSocket;
            if (webSocketImpl.getLastPong() < j) {
                this.log.trace("Closing connection due to no pong received: {}", webSocketImpl);
                webSocketImpl.closeConnection((int) 1006, "The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection");
            } else if (webSocketImpl.isOpen() != null) {
                webSocketImpl.sendPing();
            } else {
                this.log.trace("Trying to ping a non open connection: {}", webSocketImpl);
            }
        }
    }

    private void cancelConnectionLostTimer() {
        ScheduledExecutorService scheduledExecutorService = this.connectionLostCheckerService;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.connectionLostCheckerService = null;
        }
        ScheduledFuture scheduledFuture = this.connectionLostCheckerFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.connectionLostCheckerFuture = null;
        }
    }

    public boolean isTcpNoDelay() {
        return this.tcpNoDelay;
    }

    public void setTcpNoDelay(boolean z) {
        this.tcpNoDelay = z;
    }

    public boolean isReuseAddr() {
        return this.reuseAddr;
    }

    public void setReuseAddr(boolean z) {
        this.reuseAddr = z;
    }
}
