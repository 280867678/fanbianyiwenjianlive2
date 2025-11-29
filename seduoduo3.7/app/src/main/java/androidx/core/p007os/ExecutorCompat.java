package androidx.core.p007os;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.util.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: androidx.core.os.ExecutorCompat */
/* loaded from: classes.dex */
public final class ExecutorCompat {

    /* renamed from: androidx.core.os.ExecutorCompat$HandlerExecutor */
    /* loaded from: classes.dex */
    private static class HandlerExecutor implements Executor {

        /* renamed from: a */
        public final Handler f3374a;

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            Handler handler = this.f3374a;
            Preconditions.m39784a(runnable);
            if (!handler.post(runnable)) {
                throw new RejectedExecutionException(this.f3374a + " is shutting down");
            }
        }
    }
}
