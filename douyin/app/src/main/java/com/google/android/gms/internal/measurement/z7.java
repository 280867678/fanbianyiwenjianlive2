package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class z7 implements z1<y7> {
    private static z7 p0 = new z7();
    private final z1<y7> o0;

    private z7(z1<y7> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((y7) p0.zza()).zza();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ y7 zza() {
        return this.o0.zza();
    }

    public z7() {
        this(d2.a(new b8()));
    }
}
