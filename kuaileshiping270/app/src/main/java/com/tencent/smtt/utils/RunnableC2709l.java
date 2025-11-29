package com.tencent.smtt.utils;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* renamed from: com.tencent.smtt.utils.l */
/* loaded from: classes4.dex */
public class RunnableC2709l implements Runnable {

    /* renamed from: a */
    public static String f2100a = "TBSFileLock";

    /* renamed from: f */
    public static Object f2101f = new Object();

    /* renamed from: g */
    public static Object f2102g = new Object();

    /* renamed from: h */
    public static HashMap<RunnableC2709l, Object> f2103h;

    /* renamed from: i */
    public static Handler f2104i;

    /* renamed from: b */
    public File f2105b;

    /* renamed from: c */
    public RandomAccessFile f2106c = null;

    /* renamed from: d */
    public FileLock f2107d = null;

    /* renamed from: e */
    public long f2108e = 0;

    public RunnableC2709l(File file, String str) {
        this.f2105b = null;
        this.f2105b = new File(file, "." + str + ".lock");
    }

    /* renamed from: a */
    public Handler m91a() {
        if (f2104i == null) {
            synchronized (RunnableC2709l.class) {
                if (f2104i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    f2104i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return f2104i;
    }

    /* renamed from: a */
    public synchronized void m90a(boolean z) {
        String str = ">>> release lock: " + this.f2105b.getName();
        if (this.f2107d != null) {
            try {
                this.f2107d.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f2107d = null;
        }
        if (this.f2106c != null) {
            try {
                this.f2106c.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f2106c = null;
        }
        if (f2104i != null && this.f2108e > 0) {
            f2104i.removeCallbacks(this);
        }
        if (z) {
            m87d();
        }
    }

    /* renamed from: b */
    public synchronized void m89b() {
        FileChannel channel;
        try {
            this.f2106c = new RandomAccessFile(this.f2105b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!(this.f2106c == null || (channel = this.f2106c.getChannel()) == null)) {
            if (this.f2108e > 0) {
                m91a().postDelayed(this, this.f2108e);
            }
            FileLock fileLock = null;
            long currentTimeMillis = System.currentTimeMillis();
            do {
                try {
                    fileLock = channel.lock();
                    if (fileLock != null) {
                        break;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
            } while (Math.abs(System.currentTimeMillis() - currentTimeMillis) < 1000);
            this.f2107d = fileLock;
            String str = ">>> lock [" + this.f2105b.getName() + "] cost: " + (System.currentTimeMillis() - currentTimeMillis);
        }
        if (this.f2107d != null) {
            m88c();
        }
    }

    /* renamed from: c */
    public void m88c() {
        synchronized (f2102g) {
            if (f2103h == null) {
                f2103h = new HashMap<>();
            }
            f2103h.put(this, f2101f);
        }
    }

    /* renamed from: d */
    public void m87d() {
        synchronized (f2102g) {
            if (f2103h != null) {
                f2103h.remove(this);
            }
        }
    }

    /* renamed from: e */
    public void m86e() {
        m90a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        m86e();
    }
}
