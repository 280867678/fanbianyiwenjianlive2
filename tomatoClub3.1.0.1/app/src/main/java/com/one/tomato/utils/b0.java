package com.one.tomato.utils;

import android.os.Handler;

/* compiled from: TimerTaskUtil.java */
/* loaded from: classes2.dex */
public class b0 {
    private static b0 d;
    private int a = 0;
    private Handler b = null;
    private Runnable c = null;

    /* compiled from: TimerTaskUtil.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        final /* synthetic */ b a;

        a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.a == 0) {
                this.a.stop();
                b0.this.a();
                return;
            }
            this.a.a(b0.this.a);
            b0.b(b0.this);
            if (b0.this.b != null) {
                b0.this.b.postDelayed(this, 1000L);
            }
        }
    }

    /* compiled from: TimerTaskUtil.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(int i);

        void stop();
    }

    static /* synthetic */ int b(b0 b0Var) {
        int i = b0Var.a;
        b0Var.a = i - 1;
        return i;
    }

    public static b0 b() {
        if (d == null) {
            d = new b0();
        }
        return d;
    }

    public void a(int i, b bVar) {
        this.a = i;
        if (this.b == null) {
            this.b = new Handler();
        }
        if (this.c == null) {
            this.c = new a(bVar);
        }
        this.b.postDelayed(this.c, 1000L);
    }

    public void a() {
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.c);
            this.c = null;
            this.b = null;
        }
    }
}
