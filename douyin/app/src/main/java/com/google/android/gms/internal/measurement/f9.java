package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class f9 implements z1<i9> {
    private static f9 p0 = new f9();
    private final z1<i9> o0;

    private f9(z1<i9> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((i9) p0.zza()).zza();
    }

    public static boolean b() {
        return ((i9) p0.zza()).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ i9 zza() {
        return this.o0.zza();
    }

    public f9() {
        this(d2.a(new h9()));
    }
}
