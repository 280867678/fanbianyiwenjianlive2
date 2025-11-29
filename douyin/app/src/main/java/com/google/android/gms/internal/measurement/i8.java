package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class i8 implements j8 {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6238a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Long> f6239b;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6238a = s1Var.a("measurement.service.disable_install_state_reporting", false);
        f6239b = s1Var.a("measurement.id.service.disable_install_state_reporting", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.j8
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.j8
    public final boolean zzb() {
        return f6238a.b().booleanValue();
    }
}
