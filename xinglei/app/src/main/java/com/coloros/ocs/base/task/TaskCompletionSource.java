package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class TaskCompletionSource<TResult> {
    private TaskImpl<TResult> a = new TaskImpl<>();

    public void setResult(TResult tresult) {
        this.a.setResult(tresult);
    }

    public boolean trySetResult(TResult tresult) {
        return this.a.trySetResult(tresult);
    }

    public void setException(@NonNull Exception exc) {
        this.a.setException(exc);
    }

    public boolean trySetException(@NonNull Exception exc) {
        return this.a.trySetException(exc);
    }

    @NonNull
    public Task<TResult> getTask() {
        return this.a;
    }
}
