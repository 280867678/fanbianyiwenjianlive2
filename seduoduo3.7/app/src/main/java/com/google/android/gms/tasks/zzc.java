package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzc<TResult, TContinuationResult> implements zzq<TResult> {

    /* renamed from: a */
    public final Executor f22063a;

    /* renamed from: b */
    public final Continuation<TResult, TContinuationResult> f22064b;

    /* renamed from: c */
    public final zzu<TContinuationResult> f22065c;

    public zzc(@NonNull Executor executor, @NonNull Continuation<TResult, TContinuationResult> continuation, @NonNull zzu<TContinuationResult> zzuVar) {
        this.f22063a = executor;
        this.f22064b = continuation;
        this.f22065c = zzuVar;
    }

    @Override // com.google.android.gms.tasks.zzq
    /* renamed from: a */
    public final void mo21857a(@NonNull Task<TResult> task) {
        this.f22063a.execute(new zzd(this, task));
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void cancel() {
        throw new UnsupportedOperationException();
    }
}
