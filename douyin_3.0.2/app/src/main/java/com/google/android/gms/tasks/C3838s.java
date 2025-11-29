package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.s */
/* loaded from: classes.dex */
final class C3838s<TResult, TContinuationResult> implements AbstractC3808ae<TResult>, AbstractC3819d, AbstractC3821f, AbstractC3822g<TContinuationResult> {

    /* renamed from: a */
    private final Executor f21655a;

    /* renamed from: b */
    private final AbstractC3818c<TResult, AbstractC3826k<TContinuationResult>> f21656b;

    /* renamed from: c */
    private final C3812ai<TContinuationResult> f21657c;

    public C3838s(@NonNull Executor executor, @NonNull AbstractC3818c<TResult, AbstractC3826k<TContinuationResult>> cVar, @NonNull C3812ai<TContinuationResult> aiVar) {
        this.f21655a = executor;
        this.f21656b = cVar;
        this.f21657c = aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15528a(@NonNull AbstractC3826k<TResult> kVar) {
        this.f21655a.execute(new RunnableC3839t(this, kVar));
    }

    @Override // com.google.android.gms.tasks.AbstractC3822g
    /* renamed from: a */
    public final void mo15535a(TContinuationResult tcontinuationresult) {
        this.f21657c.m15606a((C3812ai<TContinuationResult>) tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.AbstractC3821f
    /* renamed from: a */
    public final void mo15536a(@NonNull Exception exc) {
        this.f21657c.m15607a(exc);
    }

    @Override // com.google.android.gms.tasks.AbstractC3819d
    /* renamed from: K_ */
    public final void mo15538K_() {
        this.f21657c.m15603f();
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15529a() {
        throw new UnsupportedOperationException();
    }
}
