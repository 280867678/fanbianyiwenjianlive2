package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;

/* loaded from: classes7.dex */
public class TaskCompletionSource<TResult> {

    /* renamed from: a */
    private TaskImpl<TResult> f1003a = new TaskImpl<>();

    public void setResult(TResult tresult) {
        this.f1003a.setResult(tresult);
    }

    public boolean trySetResult(TResult tresult) {
        return this.f1003a.trySetResult(tresult);
    }

    public void setException(@NonNull Exception exc) {
        this.f1003a.setException(exc);
    }

    public boolean trySetException(@NonNull Exception exc) {
        return this.f1003a.trySetException(exc);
    }

    @NonNull
    public Task<TResult> getTask() {
        return this.f1003a;
    }
}
