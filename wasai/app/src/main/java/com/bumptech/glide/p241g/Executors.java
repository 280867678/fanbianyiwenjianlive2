package com.bumptech.glide.p241g;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.g.e */
/* loaded from: classes.dex */
public final class Executors {

    /* renamed from: a */
    private static final Executor f13649a = new Executor() { // from class: com.bumptech.glide.g.e.1

        /* renamed from: a */
        private final Handler f13651a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f13651a.post(runnable);
        }
    };

    /* renamed from: b */
    private static final Executor f13650b = new Executor() { // from class: com.bumptech.glide.g.e.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* renamed from: a */
    public static Executor m11228a() {
        return f13649a;
    }

    /* renamed from: b */
    public static Executor m11227b() {
        return f13650b;
    }
}
