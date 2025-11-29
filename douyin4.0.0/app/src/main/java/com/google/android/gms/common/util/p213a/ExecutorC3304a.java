package com.google.android.gms.common.util.p213a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.p217b.HandlerC3397e;
import java.util.concurrent.Executor;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.a.a */
/* loaded from: classes.dex */
public class ExecutorC3304a implements Executor {

    /* renamed from: a */
    private final Handler f21769a;

    @KeepForSdk
    public ExecutorC3304a(Looper looper) {
        this.f21769a = new HandlerC3397e(looper);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f21769a.post(runnable);
    }
}
