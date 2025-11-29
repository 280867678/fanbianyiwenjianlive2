package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class s<TResult, TContinuationResult> implements d, f, g<TContinuationResult>, e0<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6743a;

    /* renamed from: b  reason: collision with root package name */
    private final c<TResult, k<TContinuationResult>> f6744b;

    /* renamed from: c  reason: collision with root package name */
    private final i0<TContinuationResult> f6745c;

    public s(@NonNull Executor executor, @NonNull c<TResult, k<TContinuationResult>> cVar, @NonNull i0<TContinuationResult> i0Var) {
        this.f6743a = executor;
        this.f6744b = cVar;
        this.f6745c = i0Var;
    }

    @Override // com.google.android.gms.tasks.e0
    public final void a(@NonNull k<TResult> kVar) {
        this.f6743a.execute(new t(this, kVar));
    }

    @Override // com.google.android.gms.tasks.e0
    public final void cancel() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.g
    public final void a(TContinuationResult tcontinuationresult) {
        this.f6745c.a((i0<TContinuationResult>) tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.f
    public final void a(@NonNull Exception exc) {
        this.f6745c.a(exc);
    }

    @Override // com.google.android.gms.tasks.d
    public final void a() {
        this.f6745c.f();
    }
}
