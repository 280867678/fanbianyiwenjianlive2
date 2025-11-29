package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.ac */
/* loaded from: classes.dex */
final class C3806ac<TResult, TContinuationResult> implements AbstractC3808ae<TResult>, AbstractC3819d, AbstractC3821f, AbstractC3822g<TContinuationResult> {

    /* renamed from: a */
    private final Executor f21614a;

    /* renamed from: b */
    private final AbstractC3825j<TResult, TContinuationResult> f21615b;

    /* renamed from: c */
    private final C3812ai<TContinuationResult> f21616c;

    public C3806ac(@NonNull Executor executor, @NonNull AbstractC3825j<TResult, TContinuationResult> jVar, @NonNull C3812ai<TContinuationResult> aiVar) {
        this.f21614a = executor;
        this.f21615b = jVar;
        this.f21616c = aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15528a(@NonNull AbstractC3826k<TResult> kVar) {
        this.f21614a.execute(new RunnableC3807ad(this, kVar));
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15529a() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.AbstractC3822g
    /* renamed from: a */
    public final void mo15535a(TContinuationResult tcontinuationresult) {
        this.f21616c.m15606a((C3812ai<TContinuationResult>) tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.AbstractC3821f
    /* renamed from: a */
    public final void mo15536a(@NonNull Exception exc) {
        this.f21616c.m15607a(exc);
    }

    @Override // com.google.android.gms.tasks.AbstractC3819d
    /* renamed from: K_ */
    public final void mo15538K_() {
        this.f21616c.m15603f();
    }
}
