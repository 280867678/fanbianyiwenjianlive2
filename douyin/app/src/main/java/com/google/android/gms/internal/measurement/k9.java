package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class k9 implements z1<j9> {
    private static k9 p0 = new k9();
    private final z1<j9> o0;

    private k9(z1<j9> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((j9) p0.zza()).zza();
    }

    public static boolean b() {
        return ((j9) p0.zza()).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ j9 zza() {
        return this.o0.zza();
    }

    public k9() {
        this(d2.a(new m9()));
    }
}
