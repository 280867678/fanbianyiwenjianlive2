package com;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: ۖۢۢۖۢۖۢۢۢۖۢۢۖۢۖۖۢۖۖۖۢۢۖۢۢۢۢۖۢۖ */
/* renamed from: com.pK */
/* loaded from: classes6.dex */
public class ExecutorC11214pK implements Executor {

    /* renamed from: a */
    public final Handler f38359a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f38359a.post(runnable);
    }
}
