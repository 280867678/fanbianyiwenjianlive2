package com.coloros.ocs.base.p129b;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.coloros.ocs.base.b.ac */
/* loaded from: classes2.dex */
public final class ExecutorC4026ac implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        runnable.run();
    }
}
