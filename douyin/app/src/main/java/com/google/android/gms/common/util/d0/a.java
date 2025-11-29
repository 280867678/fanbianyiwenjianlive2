package com.google.android.gms.common.util.d0;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import c.c.a.a.d.b.e;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.Executor;

@KeepForSdk
/* loaded from: classes.dex */
public class a implements Executor {
    private final Handler o0;

    @KeepForSdk
    public a(Looper looper) {
        this.o0 = new e(looper);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.o0.post(runnable);
    }
}
