package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class s9 implements p9 {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6318a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Boolean> f6319b;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6318a = s1Var.a("measurement.collection.efficient_engagement_reporting_enabled", false);
        f6319b = s1Var.a("measurement.collection.redundant_engagement_removal_enabled", false);
    }

    @Override // com.google.android.gms.internal.measurement.p9
    public final boolean zza() {
        return f6318a.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.p9
    public final boolean zzb() {
        return f6319b.b().booleanValue();
    }
}
