package com.bumptech.glide.p295t;

import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.t.e */
/* loaded from: classes.dex */
public final class C3948e {

    /* renamed from: a */
    private static final Executor f14962a = new ExecutorC3949a();

    /* renamed from: b */
    private static final Executor f14963b = new ExecutorC3950b();

    /* renamed from: com.bumptech.glide.t.e$a */
    /* loaded from: classes.dex */
    class ExecutorC3949a implements Executor {
        ExecutorC3949a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C3957k.m12939u(runnable);
        }
    }

    /* renamed from: com.bumptech.glide.t.e$b */
    /* loaded from: classes.dex */
    class ExecutorC3950b implements Executor {
        ExecutorC3950b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static Executor m12980a() {
        return f14963b;
    }

    /* renamed from: b */
    public static Executor m12979b() {
        return f14962a;
    }
}
