package com.bumptech.glide.p296t;

import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.t.e */
/* loaded from: classes.dex */
public final class C3930e {

    /* renamed from: a */
    private static final Executor f14956a = new ExecutorC3931a();

    /* renamed from: b */
    private static final Executor f14957b = new ExecutorC3932b();

    /* renamed from: com.bumptech.glide.t.e$a */
    /* loaded from: classes.dex */
    class ExecutorC3931a implements Executor {
        ExecutorC3931a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C3939k.m17461u(runnable);
        }
    }

    /* renamed from: com.bumptech.glide.t.e$b */
    /* loaded from: classes.dex */
    class ExecutorC3932b implements Executor {
        ExecutorC3932b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static Executor m17420a() {
        return f14957b;
    }

    /* renamed from: b */
    public static Executor m17421b() {
        return f14956a;
    }
}
