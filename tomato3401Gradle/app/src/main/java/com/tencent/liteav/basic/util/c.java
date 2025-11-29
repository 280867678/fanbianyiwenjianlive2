package com.tencent.liteav.basic.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: TXCThread.java */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private Handler f862a;

    /* renamed from: b  reason: collision with root package name */
    private Looper f863b;
    private boolean c = true;
    private Thread d;

    public c(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        this.f863b = handlerThread.getLooper();
        this.f862a = new Handler(this.f863b);
        this.d = handlerThread;
    }

    public Handler a() {
        return this.f862a;
    }

    protected void finalize() throws Throwable {
        if (this.c) {
            this.f862a.getLooper().quit();
        }
        super.finalize();
    }

    public void a(final Runnable runnable) {
        final boolean[] zArr = new boolean[1];
        if (Thread.currentThread().equals(this.d)) {
            runnable.run();
            return;
        }
        synchronized (this.f862a) {
            zArr[0] = false;
            this.f862a.post(new Runnable() { // from class: com.tencent.liteav.basic.util.c.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                    zArr[0] = true;
                    synchronized (c.this.f862a) {
                        c.this.f862a.notifyAll();
                    }
                }
            });
            while (!zArr[0]) {
                try {
                    this.f862a.wait();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void b(Runnable runnable) {
        this.f862a.post(runnable);
    }

    public void a(Runnable runnable, long j) {
        this.f862a.postDelayed(runnable, j);
    }
}
