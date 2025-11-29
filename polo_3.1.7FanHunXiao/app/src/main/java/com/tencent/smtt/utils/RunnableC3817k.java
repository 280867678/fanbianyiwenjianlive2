package com.tencent.smtt.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* renamed from: com.tencent.smtt.utils.k */
/* loaded from: classes2.dex */
public class RunnableC3817k implements Runnable {

    /* renamed from: a */
    public static String f11507a = "TBSFileLock";

    /* renamed from: f */
    public static Object f11508f = new Object();

    /* renamed from: g */
    public static Object f11509g = new Object();

    /* renamed from: h */
    public static HashMap<RunnableC3817k, Object> f11510h;

    /* renamed from: i */
    public static Handler f11511i;

    /* renamed from: b */
    public File f11512b;

    /* renamed from: c */
    public RandomAccessFile f11513c = null;

    /* renamed from: d */
    public FileLock f11514d = null;

    /* renamed from: e */
    public long f11515e = 0;

    public RunnableC3817k(File file, String str) {
        this.f11512b = null;
        this.f11512b = new File(file, InstructionFileId.DOT + str + ".lock");
    }

    /* renamed from: a */
    public Handler m11226a() {
        if (f11511i == null) {
            synchronized (RunnableC3817k.class) {
                if (f11511i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    f11511i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return f11511i;
    }

    /* renamed from: a */
    public synchronized void m11225a(boolean z) {
        String str = f11507a;
        Log.d(str, ">>> release lock: " + this.f11512b.getName());
        if (this.f11514d != null) {
            try {
                this.f11514d.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f11514d = null;
        }
        if (this.f11513c != null) {
            try {
                this.f11513c.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f11513c = null;
        }
        if (f11511i != null && this.f11515e > 0) {
            f11511i.removeCallbacks(this);
        }
        if (z) {
            m11222d();
        }
    }

    /* renamed from: b */
    public synchronized void m11224b() {
        FileChannel channel;
        try {
            this.f11513c = new RandomAccessFile(this.f11512b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!(this.f11513c == null || (channel = this.f11513c.getChannel()) == null)) {
            if (this.f11515e > 0) {
                m11226a().postDelayed(this, this.f11515e);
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
                    Log.d(f11507a, ">>> lock failed, sleep...");
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                if (Math.abs(System.currentTimeMillis() - currentTimeMillis) >= 1000) {
                    Log.d(f11507a, ">>> lock timeout, quit...");
                    break;
                }
            }
            this.f11514d = fileLock;
            String str = f11507a;
            Log.d(str, ">>> lock [" + this.f11512b.getName() + "] cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (this.f11514d != null) {
            m11223c();
        }
    }

    /* renamed from: c */
    public void m11223c() {
        synchronized (f11509g) {
            if (f11510h == null) {
                f11510h = new HashMap<>();
            }
            f11510h.put(this, f11508f);
        }
    }

    /* renamed from: d */
    public void m11222d() {
        synchronized (f11509g) {
            if (f11510h != null) {
                f11510h.remove(this);
            }
        }
    }

    /* renamed from: e */
    public void m11221e() {
        m11225a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(f11507a, ">>> releaseLock on TimeOut");
        m11221e();
    }
}
