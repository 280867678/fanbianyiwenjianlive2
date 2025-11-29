package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jf */
/* loaded from: classes.dex */
public final class C4097jf extends AbstractC4010g {

    /* renamed from: a */
    private final /* synthetic */ C4103jl f23309a;

    /* renamed from: b */
    private final /* synthetic */ C4098jg f23310b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4097jf(C4098jg jgVar, AbstractC4009fz fzVar, C4103jl jlVar) {
        super(fzVar);
        this.f23310b = jgVar;
        this.f23309a = jlVar;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4010g
    /* renamed from: a */
    public final void mo18614a() {
        this.f23310b.m18612b();
        this.f23310b.mo18276C_().m19016x().m19014a("Starting upload from DelayedRunnable");
        this.f23309a.m18555n();
    }
}
