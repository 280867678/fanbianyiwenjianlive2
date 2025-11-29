package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.coloros.ocs.base.task.c */
/* loaded from: classes6.dex */
final class C1633c<TResult, TContinuationResult> implements AbstractC1632b<TResult> {

    /* renamed from: a */
    Continuation<TResult, TContinuationResult> f1022a;

    /* renamed from: b */
    TaskImpl<TContinuationResult> f1023b;

    /* renamed from: c */
    private Executor f1024c;

    public C1633c(@NonNull Executor executor, @NonNull Continuation<TResult, TContinuationResult> continuation, @NonNull TaskImpl<TContinuationResult> taskImpl) {
        this.f1024c = executor;
        this.f1022a = continuation;
        this.f1023b = taskImpl;
    }

    @Override // com.coloros.ocs.base.task.AbstractC1632b
    /* renamed from: a */
    public final void mo1804a(@NonNull Task<TResult> task) {
        this.f1024c.execute(new RunnableC1642l(this, task));
    }
}
