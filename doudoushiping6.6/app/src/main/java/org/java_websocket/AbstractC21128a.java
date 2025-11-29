package org.java_websocket;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: org.java_websocket.a */
/* loaded from: classes.dex */
public abstract class AbstractC21128a extends AbstractC21160f {
    private Timer connectionLostTimer;
    private TimerTask connectionLostTimerTask;
    private boolean reuseAddr;
    private boolean tcpNoDelay;
    private int connectionLostTimeout = 60;
    private boolean websocketRunning = false;

    protected abstract Collection<WebSocket> getConnections();

    public int getConnectionLostTimeout() {
        return this.connectionLostTimeout;
    }

    public void setConnectionLostTimeout(int i) {
        this.connectionLostTimeout = i;
        if (this.connectionLostTimeout <= 0) {
            if (C21177h.f65765d) {
                System.out.println("Connection lost timer stopped");
            }
            cancelConnectionLostTimer();
        } else if (this.websocketRunning) {
            if (C21177h.f65765d) {
                System.out.println("Connection lost timer restarted");
            }
            try {
                Iterator it2 = new ArrayList(getConnections()).iterator();
                while (it2.hasNext()) {
                    WebSocket webSocket = (WebSocket) it2.next();
                    if (webSocket instanceof C21177h) {
                        ((C21177h) webSocket).m2585d();
                    }
                }
            } catch (Exception e) {
                if (C21177h.f65765d) {
                    PrintStream printStream = System.out;
                    printStream.println("Exception during connection lost restart: " + e.getMessage());
                }
            }
            restartConnectionLostTimer();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void stopConnectionLostTimer() {
        if (this.connectionLostTimer != null || this.connectionLostTimerTask != null) {
            this.websocketRunning = false;
            if (C21177h.f65765d) {
                System.out.println("Connection lost timer stopped");
            }
            cancelConnectionLostTimer();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void startConnectionLostTimer() {
        if (this.connectionLostTimeout > 0) {
            if (C21177h.f65765d) {
                System.out.println("Connection lost timer started");
            }
            this.websocketRunning = true;
            restartConnectionLostTimer();
        } else if (C21177h.f65765d) {
            System.out.println("Connection lost timer deactivated");
        }
    }

    private void restartConnectionLostTimer() {
        cancelConnectionLostTimer();
        this.connectionLostTimer = new Timer("WebSocketTimer");
        this.connectionLostTimerTask = new TimerTask() { // from class: org.java_websocket.a.1

            /* renamed from: b */
            private ArrayList<WebSocket> f65622b = new ArrayList<>();

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                this.f65622b.clear();
                try {
                    this.f65622b.addAll(AbstractC21128a.this.getConnections());
                    long currentTimeMillis = System.currentTimeMillis() - (AbstractC21128a.this.connectionLostTimeout * 1500);
                    Iterator<WebSocket> it2 = this.f65622b.iterator();
                    while (it2.hasNext()) {
                        WebSocket next = it2.next();
                        if (next instanceof C21177h) {
                            C21177h hVar = (C21177h) next;
                            if (hVar.m2588c() < currentTimeMillis) {
                                if (C21177h.f65765d) {
                                    PrintStream printStream = System.out;
                                    printStream.println("Closing connection due to no pong received: " + next.toString());
                                }
                                hVar.closeConnection(1006, "The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection");
                            } else if (hVar.isOpen()) {
                                hVar.sendPing();
                            } else if (C21177h.f65765d) {
                                PrintStream printStream2 = System.out;
                                printStream2.println("Trying to ping a non open connection: " + next.toString());
                            }
                        }
                    }
                } catch (Exception e) {
                    if (C21177h.f65765d) {
                        PrintStream printStream3 = System.out;
                        printStream3.println("Exception during connection lost ping: " + e.getMessage());
                    }
                }
                this.f65622b.clear();
            }
        };
        Timer timer = this.connectionLostTimer;
        TimerTask timerTask = this.connectionLostTimerTask;
        int i = this.connectionLostTimeout;
        timer.scheduleAtFixedRate(timerTask, i * 1000, i * 1000);
    }

    private void cancelConnectionLostTimer() {
        Timer timer = this.connectionLostTimer;
        if (timer != null) {
            timer.cancel();
            this.connectionLostTimer = null;
        }
        TimerTask timerTask = this.connectionLostTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.connectionLostTimerTask = null;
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
