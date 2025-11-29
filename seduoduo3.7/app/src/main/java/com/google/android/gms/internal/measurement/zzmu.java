package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzmu implements zzmr {

    /* renamed from: a */
    public static final zzdc<Boolean> f20938a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20939b;

    /* renamed from: c */
    public static final zzdc<Boolean> f20940c;

    /* renamed from: d */
    public static final zzdc<Boolean> f20941d;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20938a = zzdlVar.m23908a("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f20939b = zzdlVar.m23908a("measurement.audience.refresh_event_count_filters_timestamp", false);
        f20940c = zzdlVar.m23908a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f20941d = zzdlVar.m23908a("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.zzmr
    /* renamed from: b */
    public final boolean mo22971b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzmr
    /* renamed from: l */
    public final boolean mo22970l() {
        return f20939b.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmr
    /* renamed from: m */
    public final boolean mo22969m() {
        return f20940c.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmr
    /* renamed from: n */
    public final boolean mo22968n() {
        return f20941d.m23919c().booleanValue();
    }
}
