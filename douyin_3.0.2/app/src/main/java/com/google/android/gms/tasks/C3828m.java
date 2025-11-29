package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.m */
/* loaded from: classes.dex */
public final class C3828m {

    /* renamed from: a */
    public static final Executor f21636a = new ExecutorC3829a();

    /* renamed from: b */
    static final Executor f21637b = new ExecutorC3811ah();

    private C3828m() {
    }

    /* renamed from: com.google.android.gms.tasks.m$a */
    /* loaded from: classes.dex */
    private static final class ExecutorC3829a implements Executor {

        /* renamed from: a */
        private final Handler f21638a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            this.f21638a.post(runnable);
        }
    }
}
