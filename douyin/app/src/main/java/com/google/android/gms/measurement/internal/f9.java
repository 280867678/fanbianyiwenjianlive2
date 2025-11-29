package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class f9 extends g {
    private final /* synthetic */ l9 e;
    private final /* synthetic */ g9 f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(g9 g9Var, z5 z5Var, l9 l9Var) {
        super(z5Var);
        this.f = g9Var;
        this.e = l9Var;
    }

    @Override // com.google.android.gms.measurement.internal.g
    public final void a() {
        this.f.w();
        this.f.b().C().a("Starting upload from DelayedRunnable");
        this.e.p();
    }
}
