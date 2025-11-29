package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class q9 implements z1<p9> {
    private static q9 p0 = new q9();
    private final z1<p9> o0;

    private q9(z1<p9> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((p9) p0.zza()).zza();
    }

    public static boolean b() {
        return ((p9) p0.zza()).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ p9 zza() {
        return this.o0.zza();
    }

    public q9() {
        this(d2.a(new s9()));
    }
}
