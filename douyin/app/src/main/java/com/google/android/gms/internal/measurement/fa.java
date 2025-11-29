package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class fa implements ca {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6203a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Boolean> f6204b;

    /* renamed from: c  reason: collision with root package name */
    private static final m1<Boolean> f6205c;

    /* renamed from: d  reason: collision with root package name */
    private static final m1<Boolean> f6206d;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6203a = s1Var.a("measurement.sdk.collection.last_deep_link_referrer", false);
        f6204b = s1Var.a("measurement.sdk.collection.last_deep_link_referrer_campaign", false);
        f6205c = s1Var.a("measurement.sdk.collection.last_gclid_from_referrer", false);
        f6206d = s1Var.a("measurement.sdk.collection.worker_thread_referrer", true);
    }

    @Override // com.google.android.gms.internal.measurement.ca
    public final boolean c() {
        return f6204b.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ca
    public final boolean d() {
        return f6205c.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ca
    public final boolean e() {
        return f6206d.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ca
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.ca
    public final boolean zzb() {
        return f6203a.b().booleanValue();
    }
}
