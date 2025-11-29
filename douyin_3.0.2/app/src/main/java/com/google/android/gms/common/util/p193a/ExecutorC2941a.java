package com.google.android.gms.common.util.p193a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.p197b.HandlerC3034e;
import java.util.concurrent.Executor;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.a.a */
/* loaded from: classes.dex */
public class ExecutorC2941a implements Executor {

    /* renamed from: a */
    private final Handler f19743a;

    @KeepForSdk
    public ExecutorC2941a(Looper looper) {
        this.f19743a = new HandlerC3034e(looper);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f19743a.post(runnable);
    }
}
