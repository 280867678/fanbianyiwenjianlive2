package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class h9 implements i9 {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6234a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Long> f6235b;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6234a = s1Var.a("measurement.service.fix_gmp_version", false);
        f6235b = s1Var.a("measurement.id.service.fix_gmp_version", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.i9
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.i9
    public final boolean zzb() {
        return f6234a.b().booleanValue();
    }
}
