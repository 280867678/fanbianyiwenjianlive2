package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.lf */
/* loaded from: classes.dex */
public final class C3388lf implements AbstractC3389lg {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20426a;

    /* renamed from: b */
    private static final AbstractC3113bm<Boolean> f20427b;

    /* renamed from: c */
    private static final AbstractC3113bm<Boolean> f20428c;

    /* renamed from: d */
    private static final AbstractC3113bm<Boolean> f20429d;

    /* renamed from: e */
    private static final AbstractC3113bm<Boolean> f20430e;

    /* renamed from: f */
    private static final AbstractC3113bm<Boolean> f20431f;

    /* renamed from: g */
    private static final AbstractC3113bm<Long> f20432g;

    /* renamed from: h */
    private static final AbstractC3113bm<Boolean> f20433h;

    /* renamed from: i */
    private static final AbstractC3113bm<Boolean> f20434i;

    @Override // com.google.android.gms.internal.measurement.AbstractC3389lg
    /* renamed from: a */
    public final boolean mo17343a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3389lg
    /* renamed from: b */
    public final boolean mo17342b() {
        return f20426a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3389lg
    /* renamed from: c */
    public final boolean mo17341c() {
        return f20427b.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3389lg
    /* renamed from: d */
    public final boolean mo17340d() {
        return f20428c.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3389lg
    /* renamed from: e */
    public final boolean mo17339e() {
        return f20429d.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3389lg
    /* renamed from: f */
    public final boolean mo17338f() {
        return f20430e.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3389lg
    /* renamed from: g */
    public final boolean mo17337g() {
        return f20431f.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3389lg
    /* renamed from: h */
    public final boolean mo17336h() {
        return f20433h.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3389lg
    /* renamed from: i */
    public final boolean mo17335i() {
        return f20434i.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20426a = bsVar.m18133a("measurement.service.audience.scoped_filters_v27", false);
        f20427b = bsVar.m18133a("measurement.service.audience.session_scoped_user_engagement", false);
        f20428c = bsVar.m18133a("measurement.client.audience.scoped_engagement_removal_when_session_expired", true);
        f20429d = bsVar.m18133a("measurement.service.audience.scoped_engagement_removal_when_session_expired", true);
        f20430e = bsVar.m18133a("measurement.service.audience.session_scoped_event_aggregates", false);
        f20431f = bsVar.m18133a("measurement.service.audience.use_bundle_timestamp_for_property_filters", false);
        f20432g = bsVar.m18135a("measurement.id.scoped_audience_filters", 0L);
        f20433h = bsVar.m18133a("measurement.service.audience.not_prepend_timestamps_for_sequence_session_scoped_filters", false);
        f20434i = bsVar.m18133a("measurement.service.audience.remove_disabled_session_scoped_user_engagement", false);
    }
}
