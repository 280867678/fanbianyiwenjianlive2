package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kf */
/* loaded from: classes.dex */
public final class C3361kf implements AbstractC3358kc {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20389a;

    /* renamed from: b */
    private static final AbstractC3113bm<Boolean> f20390b;

    /* renamed from: c */
    private static final AbstractC3113bm<Boolean> f20391c;

    /* renamed from: d */
    private static final AbstractC3113bm<Boolean> f20392d;

    @Override // com.google.android.gms.internal.measurement.AbstractC3358kc
    /* renamed from: a */
    public final boolean mo17384a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3358kc
    /* renamed from: b */
    public final boolean mo17383b() {
        return f20389a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3358kc
    /* renamed from: c */
    public final boolean mo17382c() {
        return f20390b.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3358kc
    /* renamed from: d */
    public final boolean mo17381d() {
        return f20391c.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3358kc
    /* renamed from: e */
    public final boolean mo17380e() {
        return f20392d.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20389a = bsVar.m18133a("measurement.sdk.collection.last_deep_link_referrer", false);
        f20390b = bsVar.m18133a("measurement.sdk.collection.last_deep_link_referrer_campaign", false);
        f20391c = bsVar.m18133a("measurement.sdk.collection.last_gclid_from_referrer", false);
        f20392d = bsVar.m18133a("measurement.sdk.collection.worker_thread_referrer", true);
    }
}
