package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class ub implements z1<tb> {
    private static ub p0 = new ub();
    private final z1<tb> o0;

    private ub(z1<tb> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((tb) p0.zza()).zza();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ tb zza() {
        return this.o0.zza();
    }

    public ub() {
        this(d2.a(new wb()));
    }
}
