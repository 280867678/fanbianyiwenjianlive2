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
public class RunnableC4754k implements Runnable {

    /* renamed from: a */
    public static String f2852a = "TBSFileLock";

    /* renamed from: f */
    private static Object f2853f = new Object();

    /* renamed from: g */
    private static Object f2854g = new Object();

    /* renamed from: h */
    private static HashMap<RunnableC4754k, Object> f2855h;

    /* renamed from: i */
    private static Handler f2856i;

    /* renamed from: b */
    File f2857b = null;

    /* renamed from: c */
    RandomAccessFile f2858c = null;

    /* renamed from: d */
    FileLock f2859d = null;

    /* renamed from: e */
    long f2860e = 0;

    public RunnableC4754k(File file, String str) {
        this.f2857b = new File(file, "." + str + ".lock");
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public Handler mo52630a() {
        if (f2856i == null) {
            synchronized (RunnableC4754k.class) {
                if (f2856i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    f2856i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return f2856i;
    }

    /* renamed from: a */
    public synchronized void mo52631a(boolean z) {
        String str = f2852a;
        Log.d(str, ">>> release lock: " + this.f2857b.getName());
        if (this.f2859d != null) {
            try {
                this.f2859d.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f2859d = null;
        }
        if (this.f2858c != null) {
            try {
                this.f2858c.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f2858c = null;
        }
        if (f2856i != null && this.f2860e > 0) {
            f2856i.removeCallbacks(this);
        }
        if (z) {
            mo52634d();
        }
    }

    /* renamed from: b */
    public synchronized void mo52632b() {
        FileChannel channel;
        try {
            this.f2858c = new RandomAccessFile(this.f2857b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!(this.f2858c == null || (channel = this.f2858c.getChannel()) == null)) {
            if (this.f2860e > 0) {
                mo52630a().postDelayed(this, this.f2860e);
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
                    Log.d(f2852a, ">>> lock failed, sleep...");
                }
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                if (Math.abs(System.currentTimeMillis() - currentTimeMillis) >= 1000) {
                    Log.d(f2852a, ">>> lock timeout, quit...");
                    break;
                }
            }
            this.f2859d = fileLock;
            String str = f2852a;
            Log.d(str, ">>> lock [" + this.f2857b.getName() + "] cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (this.f2859d != null) {
            mo52633c();
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo52633c() {
        synchronized (f2854g) {
            if (f2855h == null) {
                f2855h = new HashMap<>();
            }
            f2855h.put(this, f2853f);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo52634d() {
        synchronized (f2854g) {
            if (f2855h != null) {
                f2855h.remove(this);
            }
        }
    }

    /* renamed from: e */
    public void mo52635e() {
        mo52631a(true);
    }

    public void run() {
        Log.d(f2852a, ">>> releaseLock on TimeOut");
        mo52635e();
    }
}
