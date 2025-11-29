package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zze<TResult, TContinuationResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TContinuationResult>, zzq<TResult> {

    /* renamed from: a */
    public final Executor f22068a;

    /* renamed from: b */
    public final Continuation<TResult, Task<TContinuationResult>> f22069b;

    /* renamed from: c */
    public final zzu<TContinuationResult> f22070c;

    public zze(@NonNull Executor executor, @NonNull Continuation<TResult, Task<TContinuationResult>> continuation, @NonNull zzu<TContinuationResult> zzuVar) {
        this.f22068a = executor;
        this.f22069b = continuation;
        this.f22070c = zzuVar;
    }

    @Override // com.google.android.gms.tasks.zzq
    /* renamed from: a */
    public final void mo21857a(@NonNull Task<TResult> task) {
        this.f22068a.execute(new zzf(this, task));
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    /* renamed from: c */
    public final void mo21858c(TContinuationResult tcontinuationresult) {
        this.f22070c.m21849a((zzu<TContinuationResult>) tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void cancel() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    /* renamed from: a */
    public final void mo21859a(@NonNull Exception exc) {
        this.f22070c.m21850a(exc);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    /* renamed from: a */
    public final void mo21861a() {
        this.f22070c.m21836f();
    }
}
