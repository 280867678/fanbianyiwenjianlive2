package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.m */
/* loaded from: classes.dex */
public final class C4191m {

    /* renamed from: a */
    public static final Executor f23662a = new ExecutorC4192a();

    /* renamed from: b */
    static final Executor f23663b = new ExecutorC4174ah();

    private C4191m() {
    }

    /* renamed from: com.google.android.gms.tasks.m$a */
    /* loaded from: classes.dex */
    private static final class ExecutorC4192a implements Executor {

        /* renamed from: a */
        private final Handler f23664a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            this.f23664a.post(runnable);
        }
    }
}
