package com.amazonaws.http;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ClientConnectionManager;

public final class IdleConnectionReaper extends Thread {
    private static final ArrayList<ClientConnectionManager> CONNECTION_MANAGERS = new ArrayList();
    private static final int MINUTE_IN_SECONDS = 60;
    private static final int PERIOD_MILLISECONDS = 60000;
    private static IdleConnectionReaper instance;
    static final Log log = LogFactory.getLog(IdleConnectionReaper.class);
    private volatile boolean shuttingDown;

    private IdleConnectionReaper() {
        super("java-sdk-http-connection-reaper");
        setDaemon(true);
    }

    public static synchronized boolean registerConnectionManager(ClientConnectionManager clientConnectionManager) {
        synchronized (IdleConnectionReaper.class) {
            if (instance == null) {
                instance = new IdleConnectionReaper();
                instance.start();
            }
            clientConnectionManager = CONNECTION_MANAGERS.add(clientConnectionManager);
        }
        return clientConnectionManager;
    }

    public static synchronized boolean removeConnectionManager(ClientConnectionManager clientConnectionManager) {
        synchronized (IdleConnectionReaper.class) {
            clientConnectionManager = CONNECTION_MANAGERS.remove(clientConnectionManager);
            if (CONNECTION_MANAGERS.isEmpty()) {
                shutdown();
            }
        }
        return clientConnectionManager;
    }

    private void markShuttingDown() {
        this.shuttingDown = true;
    }

    public void run() {
        while (!this.shuttingDown) {
            try {
                Thread.sleep(60000);
                synchronized (IdleConnectionReaper.class) {
                    List<ClientConnectionManager> list = (List) CONNECTION_MANAGERS.clone();
                }
                for (ClientConnectionManager closeIdleConnections : list) {
                    closeIdleConnections.closeIdleConnections(60, TimeUnit.SECONDS);
                }
            } catch (Throwable e) {
                log.warn("Unable to close idle connections", e);
            } catch (Throwable th) {
                log.debug("Reaper thread: ", th);
            }
        }
        log.debug("Shutting down reaper thread.");
    }

    public static synchronized boolean shutdown() {
        synchronized (IdleConnectionReaper.class) {
            if (instance != null) {
                instance.markShuttingDown();
                instance.interrupt();
                CONNECTION_MANAGERS.clear();
                instance = null;
                return true;
            }
            return false;
        }
    }

    static synchronized int size() {
        int size;
        synchronized (IdleConnectionReaper.class) {
            size = CONNECTION_MANAGERS.size();
        }
        return size;
    }
}
