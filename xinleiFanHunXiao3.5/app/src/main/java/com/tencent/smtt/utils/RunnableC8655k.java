package com.tencent.smtt.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* renamed from: com.tencent.smtt.utils.k */
/* loaded from: classes9.dex */
public class RunnableC8655k implements Runnable {

    /* renamed from: a */
    public static String f4102a = "TBSFileLock";

    /* renamed from: f */
    private static Object f4103f = new Object();

    /* renamed from: g */
    private static Object f4104g = new Object();

    /* renamed from: h */
    private static HashMap<RunnableC8655k, Object> f4105h;

    /* renamed from: i */
    private static Handler f4106i;

    /* renamed from: b */
    File f4107b;

    /* renamed from: c */
    RandomAccessFile f4108c = null;

    /* renamed from: d */
    FileLock f4109d = null;

    /* renamed from: e */
    long f4110e = 0;

    public RunnableC8655k(File file, String str) {
        this.f4107b = null;
        this.f4107b = new File(file, "." + str + ".lock");
    }

    /* renamed from: a */
    Handler m286a() {
        if (f4106i == null) {
            synchronized (RunnableC8655k.class) {
                if (f4106i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    f4106i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return f4106i;
    }

    /* renamed from: a */
    public synchronized void m285a(boolean z) {
        String str = f4102a;
        Log.d(str, ">>> release lock: " + this.f4107b.getName());
        if (this.f4109d != null) {
            try {
                this.f4109d.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f4109d = null;
        }
        if (this.f4108c != null) {
            try {
                this.f4108c.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f4108c = null;
        }
        if (f4106i != null && this.f4110e > 0) {
            f4106i.removeCallbacks(this);
        }
        if (z) {
            m282d();
        }
    }

    /* renamed from: b */
    public synchronized void m284b() {
        FileChannel channel;
        try {
            this.f4108c = new RandomAccessFile(this.f4107b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!(this.f4108c == null || (channel = this.f4108c.getChannel()) == null)) {
            if (this.f4110e > 0) {
                m286a().postDelayed(this, this.f4110e);
            }
            FileLock fileLock = null;
            long currentTimeMillis = System.currentTimeMillis();
            while (true) {
                try {
                    fileLock = channel.lock();
                    if (fileLock != null) {
                        break;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    Log.d(f4102a, ">>> lock failed, sleep...");
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                if (Math.abs(System.currentTimeMillis() - currentTimeMillis) >= 1000) {
                    Log.d(f4102a, ">>> lock timeout, quit...");
                    break;
                }
            }
            this.f4109d = fileLock;
            String str = f4102a;
            Log.d(str, ">>> lock [" + this.f4107b.getName() + "] cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (this.f4109d != null) {
            m283c();
        }
    }

    /* renamed from: c */
    void m283c() {
        synchronized (f4104g) {
            if (f4105h == null) {
                f4105h = new HashMap<>();
            }
            f4105h.put(this, f4103f);
        }
    }

    /* renamed from: d */
    void m282d() {
        synchronized (f4104g) {
            if (f4105h != null) {
                f4105h.remove(this);
            }
        }
    }

    /* renamed from: e */
    public void m281e() {
        m285a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(f4102a, ">>> releaseLock on TimeOut");
        m281e();
    }
}
