package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class fb implements gb {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6207a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Boolean> f6208b;

    /* renamed from: c  reason: collision with root package name */
    private static final m1<Boolean> f6209c;

    /* renamed from: d  reason: collision with root package name */
    private static final m1<Boolean> f6210d;
    private static final m1<Boolean> e;
    private static final m1<Boolean> f;
    private static final m1<Long> g;
    private static final m1<Boolean> h;
    private static final m1<Boolean> i;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6207a = s1Var.a("measurement.service.audience.scoped_filters_v27", false);
        f6208b = s1Var.a("measurement.service.audience.session_scoped_user_engagement", false);
        f6209c = s1Var.a("measurement.client.audience.scoped_engagement_removal_when_session_expired", true);
        f6210d = s1Var.a("measurement.service.audience.scoped_engagement_removal_when_session_expired", true);
        e = s1Var.a("measurement.service.audience.session_scoped_event_aggregates", false);
        f = s1Var.a("measurement.service.audience.use_bundle_timestamp_for_property_filters", false);
        g = s1Var.a("measurement.id.scoped_audience_filters", 0L);
        h = s1Var.a("measurement.service.audience.not_prepend_timestamps_for_sequence_session_scoped_filters", false);
        i = s1Var.a("measurement.service.audience.remove_disabled_session_scoped_user_engagement", false);
    }

    @Override // com.google.android.gms.internal.measurement.gb
    public final boolean c() {
        return f6208b.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.gb
    public final boolean d() {
        return f6209c.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.gb
    public final boolean e() {
        return f6210d.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.gb
    public final boolean m() {
        return h.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.gb
    public final boolean n() {
        return i.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.gb
    public final boolean o() {
        return e.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.gb
    public final boolean p() {
        return f.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.gb
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.gb
    public final boolean zzb() {
        return f6207a.b().booleanValue();
    }
}
