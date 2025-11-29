package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class ob implements z1<nb> {
    private static ob p0 = new ob();
    private final z1<nb> o0;

    private ob(z1<nb> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((nb) p0.zza()).zza();
    }

    public static boolean b() {
        return ((nb) p0.zza()).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ nb zza() {
        return this.o0.zza();
    }

    public ob() {
        this(d2.a(new qb()));
    }
}
