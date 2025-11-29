package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzo<TResult, TContinuationResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TContinuationResult>, zzq<TResult> {

    /* renamed from: a */
    public final Executor f22092a;

    /* renamed from: b */
    public final SuccessContinuation<TResult, TContinuationResult> f22093b;

    /* renamed from: c */
    public final zzu<TContinuationResult> f22094c;

    public zzo(@NonNull Executor executor, @NonNull SuccessContinuation<TResult, TContinuationResult> successContinuation, @NonNull zzu<TContinuationResult> zzuVar) {
        this.f22092a = executor;
        this.f22093b = successContinuation;
        this.f22094c = zzuVar;
    }

    @Override // com.google.android.gms.tasks.zzq
    /* renamed from: a */
    public final void mo21857a(@NonNull Task<TResult> task) {
        this.f22092a.execute(new zzp(this, task));
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    /* renamed from: c */
    public final void mo21858c(TContinuationResult tcontinuationresult) {
        this.f22094c.m21849a((zzu<TContinuationResult>) tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void cancel() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    /* renamed from: a */
    public final void mo21859a(@NonNull Exception exc) {
        this.f22094c.m21850a(exc);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    /* renamed from: a */
    public final void mo21861a() {
        this.f22094c.m21836f();
    }
}
