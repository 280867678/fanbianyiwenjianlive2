package com.ss.android.socialbase.downloader.h;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: ThreadWithHandler.java */
/* loaded from: classes6.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private Object f4702a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private Queue<b> f4703b = new ConcurrentLinkedQueue();
    private a c;
    private Handler d;

    public g(String str) {
        this.c = new a(str);
    }

    public void a() {
        this.c.start();
    }

    public void a(Runnable runnable) {
        a(runnable, 0L);
    }

    public void a(Runnable runnable, long j) {
        if (this.d == null) {
            synchronized (this.f4702a) {
                if (this.d == null) {
                    this.f4703b.add(new b(runnable, j));
                    return;
                }
            }
        }
        this.d.postDelayed(runnable, j);
    }

    public void b() {
        this.c.quit();
    }

    /* compiled from: ThreadWithHandler.java */
    /* loaded from: classes6.dex */
    private class a extends HandlerThread {
        a(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
            super.onLooperPrepared();
            Looper looper = getLooper();
            synchronized (g.this.f4702a) {
                g.this.d = new Handler(looper);
            }
            while (!g.this.f4703b.isEmpty()) {
                b bVar = (b) g.this.f4703b.poll();
                g.this.d.postDelayed(bVar.f4705a, bVar.f4706b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThreadWithHandler.java */
    /* loaded from: classes6.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public Runnable f4705a;

        /* renamed from: b  reason: collision with root package name */
        public long f4706b;

        public b(Runnable runnable, long j) {
            this.f4705a = runnable;
            this.f4706b = j;
        }
    }
}
