package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class g8 implements z1<j8> {
    private static g8 p0 = new g8();
    private final z1<j8> o0;

    private g8(z1<j8> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((j8) p0.zza()).zza();
    }

    public static boolean b() {
        return ((j8) p0.zza()).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ j8 zza() {
        return this.o0.zza();
    }

    public g8() {
        this(d2.a(new i8()));
    }
}
