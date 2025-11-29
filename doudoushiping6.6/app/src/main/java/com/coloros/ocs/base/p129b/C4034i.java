package com.coloros.ocs.base.p129b;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.coloros.ocs.base.b.i */
/* loaded from: classes2.dex */
public class C4034i {

    /* renamed from: a */
    public static final Executor f11742a = new ExecutorC4035a();

    /* renamed from: b */
    public static final Executor f11743b = new ExecutorC4026ac();

    private C4034i() {
    }

    /* renamed from: com.coloros.ocs.base.b.i$a */
    /* loaded from: classes2.dex */
    static class ExecutorC4035a implements Executor {

        /* renamed from: a */
        private Handler f11744a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f11744a.post(runnable);
        }
    }
}
