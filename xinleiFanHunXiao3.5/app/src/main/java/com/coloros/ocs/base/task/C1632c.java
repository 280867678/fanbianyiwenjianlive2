package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.task.c */
/* loaded from: classes7.dex */
public final class C1632c<TResult, TContinuationResult> implements AbstractC1631b<TResult> {

    /* renamed from: a */
    Continuation<TResult, TContinuationResult> f1022a;

    /* renamed from: b */
    TaskImpl<TContinuationResult> f1023b;

    /* renamed from: c */
    private Executor f1024c;

    public C1632c(@NonNull Executor executor, @NonNull Continuation<TResult, TContinuationResult> continuation, @NonNull TaskImpl<TContinuationResult> taskImpl) {
        this.f1024c = executor;
        this.f1022a = continuation;
        this.f1023b = taskImpl;
    }

    @Override // com.coloros.ocs.base.task.AbstractC1631b
    /* renamed from: a */
    public final void mo1677a(@NonNull Task<TResult> task) {
        this.f1024c.execute(new RunnableC1641l(this, task));
    }
}
