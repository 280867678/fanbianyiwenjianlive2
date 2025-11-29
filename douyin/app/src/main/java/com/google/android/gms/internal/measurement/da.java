package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class da implements z1<ca> {
    private static da p0 = new da();
    private final z1<ca> o0;

    private da(z1<ca> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((ca) p0.zza()).zza();
    }

    public static boolean b() {
        return ((ca) p0.zza()).zzb();
    }

    public static boolean c() {
        return ((ca) p0.zza()).c();
    }

    public static boolean d() {
        return ((ca) p0.zza()).d();
    }

    public static boolean e() {
        return ((ca) p0.zza()).e();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ ca zza() {
        return this.o0.zza();
    }

    public da() {
        this(d2.a(new fa()));
    }
}
