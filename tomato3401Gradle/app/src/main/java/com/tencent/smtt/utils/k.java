package com.tencent.smtt.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public static String f1952a = "TBSFileLock";
    private static Object f = new Object();
    private static Object g = new Object();
    private static HashMap<k, Object> h;
    private static Handler i;

    /* renamed from: b  reason: collision with root package name */
    File f1953b;
    RandomAccessFile c = null;
    FileLock d = null;
    long e = 0;

    public k(File file, String str) {
        this.f1953b = null;
        this.f1953b = new File(file, "." + str + ".lock");
    }

    Handler a() {
        if (i == null) {
            synchronized (k.class) {
                if (i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return i;
    }

    public synchronized void a(boolean z) {
        String str = f1952a;
        Log.d(str, ">>> release lock: " + this.f1953b.getName());
        if (this.d != null) {
            try {
                this.d.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.d = null;
        }
        if (this.c != null) {
            try {
                this.c.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.c = null;
        }
        if (i != null && this.e > 0) {
            i.removeCallbacks(this);
        }
        if (z) {
            d();
        }
    }

    public synchronized void b() {
        FileChannel channel;
        try {
            this.c = new RandomAccessFile(this.f1953b, "rw");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!(this.c == null || (channel = this.c.getChannel()) == null)) {
            if (this.e > 0) {
                a().postDelayed(this, this.e);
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
                    Log.d(f1952a, ">>> lock failed, sleep...");
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                if (Math.abs(System.currentTimeMillis() - currentTimeMillis) >= 1000) {
                    Log.d(f1952a, ">>> lock timeout, quit...");
                    break;
                }
            }
            this.d = fileLock;
            String str = f1952a;
            Log.d(str, ">>> lock [" + this.f1953b.getName() + "] cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (this.d != null) {
            c();
        }
    }

    void c() {
        synchronized (g) {
            if (h == null) {
                h = new HashMap<>();
            }
            h.put(this, f);
        }
    }

    void d() {
        synchronized (g) {
            if (h != null) {
                h.remove(this);
            }
        }
    }

    public void e() {
        a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(f1952a, ">>> releaseLock on TimeOut");
        e();
    }
}
