package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.lf */
/* loaded from: classes.dex */
public final class C3751lf implements AbstractC3752lg {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22452a;

    /* renamed from: b */
    private static final AbstractC3476bm<Boolean> f22453b;

    /* renamed from: c */
    private static final AbstractC3476bm<Boolean> f22454c;

    /* renamed from: d */
    private static final AbstractC3476bm<Boolean> f22455d;

    /* renamed from: e */
    private static final AbstractC3476bm<Boolean> f22456e;

    /* renamed from: f */
    private static final AbstractC3476bm<Boolean> f22457f;

    /* renamed from: g */
    private static final AbstractC3476bm<Long> f22458g;

    /* renamed from: h */
    private static final AbstractC3476bm<Boolean> f22459h;

    /* renamed from: i */
    private static final AbstractC3476bm<Boolean> f22460i;

    @Override // com.google.android.gms.internal.measurement.AbstractC3752lg
    /* renamed from: a */
    public final boolean mo19928a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3752lg
    /* renamed from: b */
    public final boolean mo19927b() {
        return f22452a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3752lg
    /* renamed from: c */
    public final boolean mo19926c() {
        return f22453b.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3752lg
    /* renamed from: d */
    public final boolean mo19925d() {
        return f22454c.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3752lg
    /* renamed from: e */
    public final boolean mo19924e() {
        return f22455d.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3752lg
    /* renamed from: f */
    public final boolean mo19923f() {
        return f22456e.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3752lg
    /* renamed from: g */
    public final boolean mo19922g() {
        return f22457f.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3752lg
    /* renamed from: h */
    public final boolean mo19921h() {
        return f22459h.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3752lg
    /* renamed from: i */
    public final boolean mo19920i() {
        return f22460i.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22452a = bsVar.m20718a("measurement.service.audience.scoped_filters_v27", false);
        f22453b = bsVar.m20718a("measurement.service.audience.session_scoped_user_engagement", false);
        f22454c = bsVar.m20718a("measurement.client.audience.scoped_engagement_removal_when_session_expired", true);
        f22455d = bsVar.m20718a("measurement.service.audience.scoped_engagement_removal_when_session_expired", true);
        f22456e = bsVar.m20718a("measurement.service.audience.session_scoped_event_aggregates", false);
        f22457f = bsVar.m20718a("measurement.service.audience.use_bundle_timestamp_for_property_filters", false);
        f22458g = bsVar.m20720a("measurement.id.scoped_audience_filters", 0L);
        f22459h = bsVar.m20718a("measurement.service.audience.not_prepend_timestamps_for_sequence_session_scoped_filters", false);
        f22460i = bsVar.m20718a("measurement.service.audience.remove_disabled_session_scoped_user_engagement", false);
    }
}
