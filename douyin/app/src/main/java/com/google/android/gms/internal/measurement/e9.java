package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class e9 implements z1<d9> {
    private static e9 p0 = new e9();
    private final z1<d9> o0;

    private e9(z1<d9> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((d9) p0.zza()).zza();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ d9 zza() {
        return this.o0.zza();
    }

    public e9() {
        this(d2.a(new g9()));
    }
}
