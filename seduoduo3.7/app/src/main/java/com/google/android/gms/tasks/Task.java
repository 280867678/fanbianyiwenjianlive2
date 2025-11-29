package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class Task<TResult> {
    @NonNull
    /* renamed from: a */
    public Task<TResult> mo21847a(@NonNull Executor executor, @NonNull OnCanceledListener onCanceledListener) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public abstract Task<TResult> mo21846a(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener);

    @NonNull
    /* renamed from: a */
    public abstract Task<TResult> mo21845a(@NonNull Executor executor, @NonNull OnSuccessListener<? super TResult> onSuccessListener);

    @Nullable
    /* renamed from: a */
    public abstract Exception mo21853a();

    @NonNull
    /* renamed from: b */
    public <TContinuationResult> Task<TContinuationResult> mo21840b(@NonNull Executor executor, @NonNull Continuation<TResult, Task<TContinuationResult>> continuation) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @Nullable
    /* renamed from: b */
    public abstract TResult mo21843b();

    /* renamed from: c */
    public abstract boolean mo21839c();

    /* renamed from: d */
    public abstract boolean mo21838d();

    /* renamed from: e */
    public abstract boolean mo21837e();

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> Task<TContinuationResult> mo21852a(@NonNull Continuation<TResult, TContinuationResult> continuation) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> Task<TContinuationResult> mo21848a(@NonNull Executor executor, @NonNull Continuation<TResult, TContinuationResult> continuation) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> Task<TContinuationResult> mo21851a(@NonNull SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> Task<TContinuationResult> mo21844a(@NonNull Executor executor, @NonNull SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
