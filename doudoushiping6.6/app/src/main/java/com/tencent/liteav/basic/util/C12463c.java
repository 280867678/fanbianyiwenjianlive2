package com.tencent.liteav.basic.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* renamed from: com.tencent.liteav.basic.util.c */
/* loaded from: classes5.dex */
public class C12463c {

    /* renamed from: a */
    private Handler f42740a;

    /* renamed from: b */
    private Looper f42741b;

    /* renamed from: c */
    private boolean f42742c = true;

    /* renamed from: d */
    private Thread f42743d;

    public C12463c(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        this.f42741b = handlerThread.getLooper();
        this.f42740a = new Handler(this.f42741b);
        this.f42743d = handlerThread;
    }

    /* renamed from: a */
    public Handler m29870a() {
        return this.f42740a;
    }

    protected void finalize() throws Throwable {
        if (this.f42742c) {
            this.f42740a.getLooper().quit();
        }
        super.finalize();
    }

    /* renamed from: a */
    public void m29868a(final Runnable runnable) {
        final boolean[] zArr = new boolean[1];
        if (Thread.currentThread().equals(this.f42743d)) {
            runnable.run();
            return;
        }
        synchronized (this.f42740a) {
            zArr[0] = false;
            this.f42740a.post(new Runnable() { // from class: com.tencent.liteav.basic.util.c.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                    zArr[0] = true;
                    synchronized (C12463c.this.f42740a) {
                        C12463c.this.f42740a.notifyAll();
                    }
                }
            });
            while (!zArr[0]) {
                try {
                    this.f42740a.wait();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: b */
    public void m29866b(Runnable runnable) {
        this.f42740a.post(runnable);
    }

    /* renamed from: a */
    public void m29867a(Runnable runnable, long j) {
        this.f42740a.postDelayed(runnable, j);
    }
}
