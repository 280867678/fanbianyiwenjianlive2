package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.coloros.ocs.base.task.r */
/* loaded from: classes6.dex */
public final class ExecutorC1648r implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        runnable.run();
    }
}
