package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class t8 implements q8 {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6324a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Long> f6325b;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6324a = s1Var.a("measurement.upload_dsid_enabled", false);
        f6325b = s1Var.a("measurement.id.upload_dsid_enabled", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.q8
    public final boolean zza() {
        return f6324a.b().booleanValue();
    }
}
