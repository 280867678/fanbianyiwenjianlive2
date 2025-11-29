package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class ea implements z1<ha> {
    private static ea p0 = new ea();
    private final z1<ha> o0;

    private ea(z1<ha> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((ha) p0.zza()).zza();
    }

    public static boolean b() {
        return ((ha) p0.zza()).zzb();
    }

    public static boolean c() {
        return ((ha) p0.zza()).c();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ ha zza() {
        return this.o0.zza();
    }

    public ea() {
        this(d2.a(new ga()));
    }
}
