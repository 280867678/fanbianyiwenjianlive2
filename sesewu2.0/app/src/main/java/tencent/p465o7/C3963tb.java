package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.tb */
/* loaded from: classes.dex */
public final class C3963tb implements AbstractC3948sb {

    /* renamed from: a */
    public static final AbstractC3688b6 f16090a;

    /* renamed from: b */
    public static final AbstractC3688b6 f16091b;

    /* renamed from: c */
    public static final AbstractC3688b6 f16092c;

    static {
        C4045z5 z5Var = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), false, true);
        z5Var.m5482c("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f16090a = z5Var.m5482c("measurement.audience.refresh_event_count_filters_timestamp", false);
        f16091b = z5Var.m5482c("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f16092c = z5Var.m5482c("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // tencent.p465o7.AbstractC3948sb
    /* renamed from: c */
    public final boolean mo5683c() {
        return true;
    }

    @Override // tencent.p465o7.AbstractC3948sb
    /* renamed from: d */
    public final boolean mo5682d() {
        return ((Boolean) f16090a.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3948sb
    /* renamed from: e */
    public final boolean mo5681e() {
        return ((Boolean) f16091b.m6361b()).booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3948sb
    /* renamed from: f */
    public final boolean mo5680f() {
        return ((Boolean) f16092c.m6361b()).booleanValue();
    }
}
