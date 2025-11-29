package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class pa implements z1<oa> {
    private static pa p0 = new pa();
    private final z1<oa> o0;

    private pa(z1<oa> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((oa) p0.zza()).zza();
    }

    public static double b() {
        return ((oa) p0.zza()).zzb();
    }

    public static long c() {
        return ((oa) p0.zza()).c();
    }

    public static long d() {
        return ((oa) p0.zza()).d();
    }

    public static String e() {
        return ((oa) p0.zza()).e();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ oa zza() {
        return this.o0.zza();
    }

    public pa() {
        this(d2.a(new ra()));
    }
}
