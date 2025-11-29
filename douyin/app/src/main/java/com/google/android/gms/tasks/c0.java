package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c0<TResult, TContinuationResult> implements d, f, g<TContinuationResult>, e0<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6717a;

    /* renamed from: b  reason: collision with root package name */
    private final j<TResult, TContinuationResult> f6718b;

    /* renamed from: c  reason: collision with root package name */
    private final i0<TContinuationResult> f6719c;

    public c0(@NonNull Executor executor, @NonNull j<TResult, TContinuationResult> jVar, @NonNull i0<TContinuationResult> i0Var) {
        this.f6717a = executor;
        this.f6718b = jVar;
        this.f6719c = i0Var;
    }

    @Override // com.google.android.gms.tasks.e0
    public final void a(@NonNull k<TResult> kVar) {
        this.f6717a.execute(new d0(this, kVar));
    }

    @Override // com.google.android.gms.tasks.e0
    public final void cancel() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.g
    public final void a(TContinuationResult tcontinuationresult) {
        this.f6719c.a((i0<TContinuationResult>) tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.f
    public final void a(@NonNull Exception exc) {
        this.f6719c.a(exc);
    }

    @Override // com.google.android.gms.tasks.d
    public final void a() {
        this.f6719c.f();
    }
}
