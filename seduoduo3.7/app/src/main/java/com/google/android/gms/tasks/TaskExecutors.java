package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class TaskExecutors {

    /* renamed from: a */
    public static final Executor f22049a = new zza();

    /* renamed from: b */
    public static final Executor f22050b = new zzt();

    /* loaded from: classes.dex */
    private static final class zza implements Executor {

        /* renamed from: a */
        public final Handler f22051a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            this.f22051a.post(runnable);
        }
    }
}
