package com.tencent.liteav.basic.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: TXCThread.java */
/* loaded from: classes2.dex */
public class c {
    private Handler a;
    private Looper b;
    private boolean c = true;
    private Thread d;

    /* compiled from: TXCThread.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ boolean[] b;

        a(Runnable runnable, boolean[] zArr) {
            this.a = runnable;
            this.b = zArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
            this.b[0] = true;
            synchronized (c.this.a) {
                c.this.a.notifyAll();
            }
        }
    }

    public c(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        this.b = handlerThread.getLooper();
        this.a = new Handler(this.b);
        this.d = handlerThread;
    }

    public void b(Runnable runnable) {
        this.a.post(runnable);
    }

    protected void finalize() throws Throwable {
        if (this.c) {
            this.a.getLooper().quit();
        }
        super.finalize();
    }

    public Handler a() {
        return this.a;
    }

    public void a(Runnable runnable) {
        boolean[] zArr = new boolean[1];
        if (Thread.currentThread().equals(this.d)) {
            runnable.run();
            return;
        }
        synchronized (this.a) {
            zArr[0] = false;
            this.a.post(new a(runnable, zArr));
            while (!zArr[0]) {
                try {
                    this.a.wait();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void a(Runnable runnable, long j) {
        this.a.postDelayed(runnable, j);
    }
}
