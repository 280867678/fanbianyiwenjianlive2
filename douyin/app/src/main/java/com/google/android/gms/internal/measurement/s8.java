package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class s8 implements z1<v8> {
    private static s8 p0 = new s8();
    private final z1<v8> o0;

    private s8(z1<v8> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((v8) p0.zza()).zza();
    }

    public static boolean b() {
        return ((v8) p0.zza()).zzb();
    }

    public static boolean c() {
        return ((v8) p0.zza()).c();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ v8 zza() {
        return this.o0.zza();
    }

    public s8() {
        this(d2.a(new u8()));
    }
}
