package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class Executors {

    /* renamed from: a */
    public static final Executor f12360a = new Executor() { // from class: com.bumptech.glide.util.Executors.1
        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            Util.m32066a(runnable);
        }
    };

    /* renamed from: b */
    public static final Executor f12361b = new Executor() { // from class: com.bumptech.glide.util.Executors.2
        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            runnable.run();
        }
    };

    /* renamed from: a */
    public static Executor m32098a() {
        return f12361b;
    }

    /* renamed from: b */
    public static Executor m32097b() {
        return f12360a;
    }
}
