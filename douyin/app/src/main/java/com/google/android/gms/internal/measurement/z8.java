package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class z8 implements z1<c9> {
    private static z8 p0 = new z8();
    private final z1<c9> o0;

    private z8(z1<c9> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((c9) p0.zza()).zza();
    }

    public static boolean b() {
        return ((c9) p0.zza()).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ c9 zza() {
        return this.o0.zza();
    }

    public z8() {
        this(d2.a(new b9()));
    }
}
