package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public static final Executor f6731a = new a();

    /* renamed from: b  reason: collision with root package name */
    static final Executor f6732b = new h0();

    /* loaded from: classes.dex */
    private static final class a implements Executor {
        private final Handler o0 = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            this.o0.post(runnable);
        }
    }

    private m() {
    }
}
