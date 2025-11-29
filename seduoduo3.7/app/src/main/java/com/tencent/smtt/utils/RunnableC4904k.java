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
public class RunnableC4904k implements Runnable {

    /* renamed from: a */
    public static String f33869a = "TBSFileLock";

    /* renamed from: f */
    public static Object f33870f = new Object();

    /* renamed from: g */
    public static Object f33871g = new Object();

    /* renamed from: h */
    public static HashMap<RunnableC4904k, Object> f33872h = null;

    /* renamed from: i */
    public static Handler f33873i = null;

    /* renamed from: b */
    public File f33874b;

    /* renamed from: c */
    public RandomAccessFile f33875c = null;

    /* renamed from: d */
    public FileLock f33876d = null;

    /* renamed from: e */
    public long f33877e = 0;

    public RunnableC4904k(File file, String str) {
        this.f33874b = null;
        this.f33874b = new File(file, "." + str + ".lock");
    }

    /* renamed from: a */
    public Handler m7507a() {
        if (f33873i == null) {
            synchronized (RunnableC4904k.class) {
                if (f33873i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    f33873i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return f33873i;
    }

    /* renamed from: a */
    public synchronized void m7506a(boolean z) {
        String str = f33869a;
        Log.d(str, ">>> release lock: " + this.f33874b.getName());
        if (this.f33876d != null) {
            try {
                this.f33876d.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f33876d = null;
        }
        if (this.f33875c != null) {
            try {
                this.f33875c.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f33875c = null;
        }
        if (f33873i != null && this.f33877e > 0) {
            f33873i.removeCallbacks(this);
        }
        if (z) {
            m7503d();
        }
    }

    /* renamed from: b */
    public synchronized void m7505b() {
        FileChannel channel;
        try {
            this.f33875c = new RandomAccessFile(this.f33874b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!(this.f33875c == null || (channel = this.f33875c.getChannel()) == null)) {
            if (this.f33877e > 0) {
                m7507a().postDelayed(this, this.f33877e);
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
                    Log.d(f33869a, ">>> lock failed, sleep...");
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                if (Math.abs(System.currentTimeMillis() - currentTimeMillis) >= 1000) {
                    Log.d(f33869a, ">>> lock timeout, quit...");
                    break;
                }
            }
            this.f33876d = fileLock;
            String str = f33869a;
            Log.d(str, ">>> lock [" + this.f33874b.getName() + "] cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (this.f33876d != null) {
            m7504c();
        }
    }

    /* renamed from: c */
    public void m7504c() {
        synchronized (f33871g) {
            if (f33872h == null) {
                f33872h = new HashMap<>();
            }
            f33872h.put(this, f33870f);
        }
    }

    /* renamed from: d */
    public void m7503d() {
        synchronized (f33871g) {
            if (f33872h != null) {
                f33872h.remove(this);
            }
        }
    }

    /* renamed from: e */
    public void m7502e() {
        m7506a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(f33869a, ">>> releaseLock on TimeOut");
        m7502e();
    }
}
