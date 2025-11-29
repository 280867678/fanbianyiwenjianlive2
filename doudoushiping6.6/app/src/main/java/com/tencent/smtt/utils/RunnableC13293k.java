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
/* loaded from: classes2.dex */
public class RunnableC13293k implements Runnable {

    /* renamed from: a */
    public static String f46559a = "TBSFileLock";

    /* renamed from: f */
    private static Object f46560f = new Object();

    /* renamed from: g */
    private static Object f46561g = new Object();

    /* renamed from: h */
    private static HashMap<RunnableC13293k, Object> f46562h = null;

    /* renamed from: i */
    private static Handler f46563i = null;

    /* renamed from: b */
    File f46564b;

    /* renamed from: c */
    RandomAccessFile f46565c = null;

    /* renamed from: d */
    FileLock f46566d = null;

    /* renamed from: e */
    long f46567e = 0;

    public RunnableC13293k(File file, String str) {
        this.f46564b = null;
        this.f46564b = new File(file, "." + str + ".lock");
    }

    /* renamed from: a */
    Handler m26487a() {
        if (f46563i == null) {
            synchronized (RunnableC13293k.class) {
                if (f46563i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    f46563i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return f46563i;
    }

    /* renamed from: a */
    public synchronized void m26486a(boolean z) {
        String str = f46559a;
        Log.d(str, ">>> release lock: " + this.f46564b.getName());
        if (this.f46566d != null) {
            try {
                this.f46566d.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f46566d = null;
        }
        if (this.f46565c != null) {
            try {
                this.f46565c.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f46565c = null;
        }
        if (f46563i != null && this.f46567e > 0) {
            f46563i.removeCallbacks(this);
        }
        if (z) {
            m26483d();
        }
    }

    /* renamed from: b */
    public synchronized void m26485b() {
        FileChannel channel;
        try {
            this.f46565c = new RandomAccessFile(this.f46564b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!(this.f46565c == null || (channel = this.f46565c.getChannel()) == null)) {
            if (this.f46567e > 0) {
                m26487a().postDelayed(this, this.f46567e);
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
                    Log.d(f46559a, ">>> lock failed, sleep...");
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                if (Math.abs(System.currentTimeMillis() - currentTimeMillis) >= 1000) {
                    Log.d(f46559a, ">>> lock timeout, quit...");
                    break;
                }
            }
            this.f46566d = fileLock;
            String str = f46559a;
            Log.d(str, ">>> lock [" + this.f46564b.getName() + "] cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (this.f46566d != null) {
            m26484c();
        }
    }

    /* renamed from: c */
    void m26484c() {
        synchronized (f46561g) {
            if (f46562h == null) {
                f46562h = new HashMap<>();
            }
            f46562h.put(this, f46560f);
        }
    }

    /* renamed from: d */
    void m26483d() {
        synchronized (f46561g) {
            if (f46562h != null) {
                f46562h.remove(this);
            }
        }
    }

    /* renamed from: e */
    public void m26482e() {
        m26486a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(f46559a, ">>> releaseLock on TimeOut");
        m26482e();
    }
}
