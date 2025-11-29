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
/* loaded from: classes12.dex */
public class RunnableC8649k implements Runnable {

    /* renamed from: a */
    public static String f4104a = "TBSFileLock";

    /* renamed from: f */
    private static Object f4105f = new Object();

    /* renamed from: g */
    private static Object f4106g = new Object();

    /* renamed from: h */
    private static HashMap<RunnableC8649k, Object> f4107h;

    /* renamed from: i */
    private static Handler f4108i;

    /* renamed from: b */
    File f4109b;

    /* renamed from: c */
    RandomAccessFile f4110c = null;

    /* renamed from: d */
    FileLock f4111d = null;

    /* renamed from: e */
    long f4112e = 0;

    public RunnableC8649k(File file, String str) {
        this.f4109b = null;
        this.f4109b = new File(file, "." + str + ".lock");
    }

    /* renamed from: a */
    Handler m413a() {
        if (f4108i == null) {
            synchronized (RunnableC8649k.class) {
                if (f4108i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    f4108i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return f4108i;
    }

    /* renamed from: a */
    public synchronized void m412a(boolean z) {
        String str = f4104a;
        Log.d(str, ">>> release lock: " + this.f4109b.getName());
        if (this.f4111d != null) {
            try {
                this.f4111d.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f4111d = null;
        }
        if (this.f4110c != null) {
            try {
                this.f4110c.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f4110c = null;
        }
        if (f4108i != null && this.f4112e > 0) {
            f4108i.removeCallbacks(this);
        }
        if (z) {
            m409d();
        }
    }

    /* renamed from: b */
    public synchronized void m411b() {
        FileChannel channel;
        try {
            this.f4110c = new RandomAccessFile(this.f4109b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!(this.f4110c == null || (channel = this.f4110c.getChannel()) == null)) {
            if (this.f4112e > 0) {
                m413a().postDelayed(this, this.f4112e);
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
                    Log.d(f4104a, ">>> lock failed, sleep...");
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                if (Math.abs(System.currentTimeMillis() - currentTimeMillis) >= 1000) {
                    Log.d(f4104a, ">>> lock timeout, quit...");
                    break;
                }
            }
            this.f4111d = fileLock;
            String str = f4104a;
            Log.d(str, ">>> lock [" + this.f4109b.getName() + "] cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (this.f4111d != null) {
            m410c();
        }
    }

    /* renamed from: c */
    void m410c() {
        synchronized (f4106g) {
            if (f4107h == null) {
                f4107h = new HashMap<>();
            }
            f4107h.put(this, f4105f);
        }
    }

    /* renamed from: d */
    void m409d() {
        synchronized (f4106g) {
            if (f4107h != null) {
                f4107h.remove(this);
            }
        }
    }

    /* renamed from: e */
    public void m408e() {
        m412a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(f4104a, ">>> releaseLock on TimeOut");
        m408e();
    }
}
