package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class ja implements z1<ia> {
    private static ja p0 = new ja();
    private final z1<ia> o0;

    private ja(z1<ia> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((ia) p0.zza()).zza();
    }

    public static boolean b() {
        return ((ia) p0.zza()).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ ia zza() {
        return this.o0.zza();
    }

    public ja() {
        this(d2.a(new la()));
    }
}
