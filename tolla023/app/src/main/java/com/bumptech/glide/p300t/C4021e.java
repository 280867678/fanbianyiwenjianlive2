package com.bumptech.glide.p300t;

import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.t.e */
/* loaded from: classes.dex */
public final class C4021e {

    /* renamed from: a */
    private static final Executor f15135a = new ExecutorC4022a();

    /* renamed from: b */
    private static final Executor f15136b = new ExecutorC4023b();

    /* renamed from: com.bumptech.glide.t.e$a */
    /* loaded from: classes.dex */
    class ExecutorC4022a implements Executor {
        ExecutorC4022a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C4030k.m13850u(runnable);
        }
    }

    /* renamed from: com.bumptech.glide.t.e$b */
    /* loaded from: classes.dex */
    class ExecutorC4023b implements Executor {
        ExecutorC4023b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static Executor m13891a() {
        return f15136b;
    }

    /* renamed from: b */
    public static Executor m13890b() {
        return f15135a;
    }
}
