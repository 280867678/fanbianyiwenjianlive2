package com.tencent.smtt.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public static String f7367a = "TBSFileLock";

    /* renamed from: f  reason: collision with root package name */
    public static Object f7368f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public static Object f7369g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public static HashMap<k, Object> f7370h;

    /* renamed from: i  reason: collision with root package name */
    public static Handler f7371i;

    /* renamed from: b  reason: collision with root package name */
    public File f7372b;

    /* renamed from: c  reason: collision with root package name */
    public RandomAccessFile f7373c = null;

    /* renamed from: d  reason: collision with root package name */
    public FileLock f7374d = null;

    /* renamed from: e  reason: collision with root package name */
    public long f7375e = 0;

    public k(File file, String str) {
        this.f7372b = null;
        this.f7372b = new File(file, InstructionFileId.DOT + str + ".lock");
    }

    public Handler a() {
        if (f7371i == null) {
            synchronized (k.class) {
                if (f7371i == null) {
                    HandlerThread handlerThread = new HandlerThread("QBFileLock.Thread");
                    handlerThread.start();
                    f7371i = new Handler(handlerThread.getLooper());
                }
            }
        }
        return f7371i;
    }

    public synchronized void a(boolean z) {
        String str = f7367a;
        Log.d(str, ">>> release lock: " + this.f7372b.getName());
        if (this.f7374d != null) {
            try {
                this.f7374d.release();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f7374d = null;
        }
        if (this.f7373c != null) {
            try {
                this.f7373c.close();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            this.f7373c = null;
        }
        if (f7371i != null && this.f7375e > 0) {
            f7371i.removeCallbacks(this);
        }
        if (z) {
            d();
        }
    }

    public synchronized void b() {
        FileChannel channel;
        try {
            this.f7373c = new RandomAccessFile(this.f7372b, "rw");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!(this.f7373c == null || (channel = this.f7373c.getChannel()) == null)) {
            if (this.f7375e > 0) {
                a().postDelayed(this, this.f7375e);
            }
            FileLock fileLock = null;
            long currentTimeMillis = System.currentTimeMillis();
            while (true) {
                try {
                    fileLock = channel.lock();
                    if (fileLock != null) {
                        break;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    Log.d(f7367a, ">>> lock failed, sleep...");
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e4) {
                    e4.printStackTrace();
                }
                if (Math.abs(System.currentTimeMillis() - currentTimeMillis) >= 1000) {
                    Log.d(f7367a, ">>> lock timeout, quit...");
                    break;
                }
            }
            this.f7374d = fileLock;
            String str = f7367a;
            Log.d(str, ">>> lock [" + this.f7372b.getName() + "] cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (this.f7374d != null) {
            c();
        }
    }

    public void c() {
        synchronized (f7369g) {
            if (f7370h == null) {
                f7370h = new HashMap<>();
            }
            f7370h.put(this, f7368f);
        }
    }

    public void d() {
        synchronized (f7369g) {
            if (f7370h != null) {
                f7370h.remove(this);
            }
        }
    }

    public void e() {
        a(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d(f7367a, ">>> releaseLock on TimeOut");
        e();
    }
}
