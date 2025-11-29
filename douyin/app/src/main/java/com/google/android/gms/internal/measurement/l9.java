package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class l9 implements z1<o9> {
    private static l9 p0 = new l9();
    private final z1<o9> o0;

    private l9(z1<o9> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((o9) p0.zza()).zza();
    }

    public static boolean b() {
        return ((o9) p0.zza()).zzb();
    }

    public static boolean c() {
        return ((o9) p0.zza()).c();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ o9 zza() {
        return this.o0.zza();
    }

    public l9() {
        this(d2.a(new n9()));
    }
}
