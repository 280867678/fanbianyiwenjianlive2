package com.amazonaws.http;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ClientConnectionManager;

/* loaded from: classes2.dex */
public final class IdleConnectionReaper extends Thread {

    /* renamed from: b */
    private static final int f6302b = 60000;

    /* renamed from: c */
    private static final int f6303c = 60;

    /* renamed from: f */
    private static IdleConnectionReaper f6305f;

    /* renamed from: e */
    private volatile boolean f6306e;

    /* renamed from: d */
    private static final ArrayList<ClientConnectionManager> f6304d = new ArrayList<>();

    /* renamed from: a */
    static final Log f6301a = LogFactory.m65837a(IdleConnectionReaper.class);

    private IdleConnectionReaper() {
        super("java-sdk-http-connection-reaper");
        setDaemon(true);
    }

    /* renamed from: a */
    public static synchronized boolean m65951a(ClientConnectionManager clientConnectionManager) {
        boolean add;
        synchronized (IdleConnectionReaper.class) {
            if (f6305f == null) {
                f6305f = new IdleConnectionReaper();
                f6305f.start();
            }
            add = f6304d.add(clientConnectionManager);
        }
        return add;
    }

    /* renamed from: b */
    public static synchronized boolean m65949b(ClientConnectionManager clientConnectionManager) {
        boolean remove;
        synchronized (IdleConnectionReaper.class) {
            remove = f6304d.remove(clientConnectionManager);
            if (f6304d.isEmpty()) {
                m65952a();
            }
        }
        return remove;
    }

    /* renamed from: c */
    private void m65948c() {
        this.f6306e = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        List<ClientConnectionManager> list;
        while (!this.f6306e) {
            try {
                Thread.sleep(60000L);
                synchronized (IdleConnectionReaper.class) {
                    list = (List) f6304d.clone();
                }
                for (ClientConnectionManager clientConnectionManager : list) {
                    try {
                        clientConnectionManager.closeIdleConnections(60L, TimeUnit.SECONDS);
                    } catch (Exception e) {
                        f6301a.mo65843d("Unable to close idle connections", e);
                    }
                }
            } catch (Throwable th) {
                f6301a.mo65849b("Reaper thread: ", th);
            }
        }
        f6301a.mo65850b("Shutting down reaper thread.");
    }

    /* renamed from: a */
    public static synchronized boolean m65952a() {
        synchronized (IdleConnectionReaper.class) {
            if (f6305f == null) {
                return false;
            }
            f6305f.m65948c();
            f6305f.interrupt();
            f6304d.clear();
            f6305f = null;
            return true;
        }
    }

    /* renamed from: b */
    static synchronized int m65950b() {
        int size;
        synchronized (IdleConnectionReaper.class) {
            size = f6304d.size();
        }
        return size;
    }
}
