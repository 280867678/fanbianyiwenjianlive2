package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class b8 extends g {
    private final /* synthetic */ r7 e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(r7 r7Var, z5 z5Var) {
        super(z5Var);
        this.e = r7Var;
    }

    @Override // com.google.android.gms.measurement.internal.g
    public final void a() {
        this.e.b().x().a("Tasks have been queued for a long time");
    }
}
