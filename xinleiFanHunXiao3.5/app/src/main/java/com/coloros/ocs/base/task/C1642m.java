package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.task.m */
/* loaded from: classes7.dex */
public final class C1642m<TResult, TContinuationResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TContinuationResult>, AbstractC1631b<TResult> {

    /* renamed from: a */
    SuccessContinuation<TResult, TContinuationResult> f1046a;

    /* renamed from: b */
    private Executor f1047b;

    /* renamed from: c */
    private TaskImpl<TContinuationResult> f1048c;

    public C1642m(@NonNull Executor executor, @NonNull SuccessContinuation<TResult, TContinuationResult> successContinuation, @NonNull TaskImpl<TContinuationResult> taskImpl) {
        this.f1047b = executor;
        this.f1046a = successContinuation;
        this.f1048c = taskImpl;
    }

    @Override // com.coloros.ocs.base.task.AbstractC1631b
    /* renamed from: a */
    public final void mo1677a(@NonNull Task<TResult> task) {
        this.f1047b.execute(new RunnableC1643n(this, task));
    }

    @Override // com.coloros.ocs.base.task.OnSuccessListener
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f1048c.setResult(tcontinuationresult);
    }

    @Override // com.coloros.ocs.base.task.OnFailureListener
    public final void onFailure(@NonNull Exception exc) {
        this.f1048c.setException(exc);
    }

    @Override // com.coloros.ocs.base.task.OnCanceledListener
    public final void onCanceled() {
        this.f1048c.tryCancel();
    }
}
