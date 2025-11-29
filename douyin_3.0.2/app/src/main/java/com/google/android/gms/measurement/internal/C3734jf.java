package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jf */
/* loaded from: classes.dex */
public final class C3734jf extends AbstractC3647g {

    /* renamed from: a */
    private final /* synthetic */ C3740jl f21283a;

    /* renamed from: b */
    private final /* synthetic */ C3735jg f21284b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3734jf(C3735jg jgVar, AbstractC3646fz fzVar, C3740jl jlVar) {
        super(fzVar);
        this.f21284b = jgVar;
        this.f21283a = jlVar;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3647g
    /* renamed from: a */
    public final void mo16029a() {
        this.f21284b.m16027b();
        this.f21284b.mo15690D_().m16431x().m16429a("Starting upload from DelayedRunnable");
        this.f21283a.m15970n();
    }
}
