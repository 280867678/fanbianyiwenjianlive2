package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class jb implements z1<mb> {
    private static jb p0 = new jb();
    private final z1<mb> o0;

    private jb(z1<mb> z1Var) {
        this.o0 = d2.a((z1) z1Var);
    }

    public static boolean a() {
        return ((mb) p0.zza()).zza();
    }

    public static boolean b() {
        return ((mb) p0.zza()).zzb();
    }

    public static boolean c() {
        return ((mb) p0.zza()).c();
    }

    public static boolean d() {
        return ((mb) p0.zza()).d();
    }

    @Override // com.google.android.gms.internal.measurement.z1
    public final /* synthetic */ mb zza() {
        return this.o0.zza();
    }

    public jb() {
        this(d2.a(new lb()));
    }
}
