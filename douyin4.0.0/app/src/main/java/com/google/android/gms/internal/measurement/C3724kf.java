package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kf */
/* loaded from: classes.dex */
public final class C3724kf implements AbstractC3721kc {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22415a;

    /* renamed from: b */
    private static final AbstractC3476bm<Boolean> f22416b;

    /* renamed from: c */
    private static final AbstractC3476bm<Boolean> f22417c;

    /* renamed from: d */
    private static final AbstractC3476bm<Boolean> f22418d;

    @Override // com.google.android.gms.internal.measurement.AbstractC3721kc
    /* renamed from: a */
    public final boolean mo19969a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3721kc
    /* renamed from: b */
    public final boolean mo19968b() {
        return f22415a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3721kc
    /* renamed from: c */
    public final boolean mo19967c() {
        return f22416b.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3721kc
    /* renamed from: d */
    public final boolean mo19966d() {
        return f22417c.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3721kc
    /* renamed from: e */
    public final boolean mo19965e() {
        return f22418d.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22415a = bsVar.m20718a("measurement.sdk.collection.last_deep_link_referrer", false);
        f22416b = bsVar.m20718a("measurement.sdk.collection.last_deep_link_referrer_campaign", false);
        f22417c = bsVar.m20718a("measurement.sdk.collection.last_gclid_from_referrer", false);
        f22418d = bsVar.m20718a("measurement.sdk.collection.worker_thread_referrer", true);
    }
}
