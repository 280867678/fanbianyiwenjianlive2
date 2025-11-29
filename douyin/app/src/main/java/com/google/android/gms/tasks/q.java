package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class q<TResult, TContinuationResult> implements e0<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6740a;

    /* renamed from: b  reason: collision with root package name */
    private final c<TResult, TContinuationResult> f6741b;

    /* renamed from: c  reason: collision with root package name */
    private final i0<TContinuationResult> f6742c;

    public q(@NonNull Executor executor, @NonNull c<TResult, TContinuationResult> cVar, @NonNull i0<TContinuationResult> i0Var) {
        this.f6740a = executor;
        this.f6741b = cVar;
        this.f6742c = i0Var;
    }

    @Override // com.google.android.gms.tasks.e0
    public final void a(@NonNull k<TResult> kVar) {
        this.f6740a.execute(new r(this, kVar));
    }

    @Override // com.google.android.gms.tasks.e0
    public final void cancel() {
        throw new UnsupportedOperationException();
    }
}
