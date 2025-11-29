package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class w9 implements z1<v9> {
    private static w9 p0 = new w9();
    private final z1<v9> o0;

    private w9(z1<v9> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((v9) p0.zza()).zza();
    }

    public static boolean b() {
        return ((v9) p0.zza()).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ v9 zza() {
        return this.o0.zza();
    }

    public w9() {
        this(d2.a(new z9()));
    }
}
