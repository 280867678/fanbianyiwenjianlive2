package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class ib implements z1<hb> {
    private static ib p0 = new ib();
    private final z1<hb> o0;

    private ib(z1<hb> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((hb) p0.zza()).zza();
    }

    public static boolean b() {
        return ((hb) p0.zza()).zzb();
    }

    public static boolean c() {
        return ((hb) p0.zza()).c();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ hb zza() {
        return this.o0.zza();
    }

    public ib() {
        this(d2.a(new kb()));
    }
}
