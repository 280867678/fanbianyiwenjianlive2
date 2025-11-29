package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class c<TResult, TContinuationResult> implements b<TResult> {
    Continuation<TResult, TContinuationResult> a;
    TaskImpl<TContinuationResult> b;
    private Executor c;

    public c(@NonNull Executor executor, @NonNull Continuation<TResult, TContinuationResult> continuation, @NonNull TaskImpl<TContinuationResult> taskImpl) {
        this.c = executor;
        this.a = continuation;
        this.b = taskImpl;
    }

    @Override // com.coloros.ocs.base.task.b
    public final void a(@NonNull Task<TResult> task) {
        this.c.execute(new l(this, task));
    }
}
