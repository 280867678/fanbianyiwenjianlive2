package com.asha.vrlib.common;

import android.os.Looper;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.asha.vrlib.common.c */
/* loaded from: classes2.dex */
public class C3324c {

    /* renamed from: a */
    private boolean f9915a;

    /* renamed from: b */
    private Queue<Runnable> f9916b = new LinkedBlockingQueue();

    /* renamed from: c */
    private Queue<Runnable> f9917c = new LinkedBlockingQueue();

    /* renamed from: d */
    private final Object f9918d = new Object();

    /* renamed from: a */
    public void m60874a(Runnable runnable) {
        if (this.f9915a || runnable == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            synchronized (this.f9918d) {
                this.f9916b.remove(runnable);
                this.f9916b.offer(runnable);
            }
            return;
        }
        runnable.run();
    }

    /* renamed from: a */
    public void m60875a() {
        synchronized (this.f9918d) {
            this.f9917c.addAll(this.f9916b);
            this.f9916b.clear();
        }
        while (this.f9917c.size() > 0) {
            this.f9917c.poll().run();
        }
    }

    /* renamed from: b */
    public void m60873b() {
        this.f9915a = true;
    }
}
