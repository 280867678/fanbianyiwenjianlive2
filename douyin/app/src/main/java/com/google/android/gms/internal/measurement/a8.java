package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class a8 implements z1<d8> {
    private static a8 p0 = new a8();
    private final z1<d8> o0;

    private a8(z1<d8> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((d8) p0.zza()).zza();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ d8 zza() {
        return this.o0.zza();
    }

    public a8() {
        this(d2.a(new c8()));
    }
}
