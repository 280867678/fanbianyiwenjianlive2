package tencent.p465o7;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.bb */
/* loaded from: classes.dex */
public final class C3693bb implements AbstractC3678ab {

    /* renamed from: A */
    public static final AbstractC3688b6 f15533A;

    /* renamed from: B */
    public static final AbstractC3688b6 f15534B;

    /* renamed from: C */
    public static final AbstractC3688b6 f15535C;

    /* renamed from: D */
    public static final AbstractC3688b6 f15536D;

    /* renamed from: E */
    public static final AbstractC3688b6 f15537E;

    /* renamed from: F */
    public static final AbstractC3688b6 f15538F;

    /* renamed from: G */
    public static final AbstractC3688b6 f15539G;

    /* renamed from: H */
    public static final AbstractC3688b6 f15540H;

    /* renamed from: I */
    public static final AbstractC3688b6 f15541I;

    /* renamed from: J */
    public static final AbstractC3688b6 f15542J;

    /* renamed from: a */
    public static final AbstractC3688b6 f15543a;

    /* renamed from: b */
    public static final AbstractC3688b6 f15544b;

    /* renamed from: c */
    public static final AbstractC3688b6 f15545c;

    /* renamed from: d */
    public static final AbstractC3688b6 f15546d;

    /* renamed from: e */
    public static final AbstractC3688b6 f15547e;

    /* renamed from: f */
    public static final AbstractC3688b6 f15548f;

    /* renamed from: g */
    public static final AbstractC3688b6 f15549g;

    /* renamed from: h */
    public static final AbstractC3688b6 f15550h;

    /* renamed from: i */
    public static final AbstractC3688b6 f15551i;

    /* renamed from: j */
    public static final AbstractC3688b6 f15552j;

    /* renamed from: k */
    public static final AbstractC3688b6 f15553k;

    /* renamed from: l */
    public static final AbstractC3688b6 f15554l;

    /* renamed from: m */
    public static final AbstractC3688b6 f15555m;

    /* renamed from: n */
    public static final AbstractC3688b6 f15556n;

    /* renamed from: o */
    public static final AbstractC3688b6 f15557o;

    /* renamed from: p */
    public static final AbstractC3688b6 f15558p;

    /* renamed from: q */
    public static final AbstractC3688b6 f15559q;

    /* renamed from: r */
    public static final AbstractC3688b6 f15560r;

    /* renamed from: s */
    public static final AbstractC3688b6 f15561s;

    /* renamed from: t */
    public static final AbstractC3688b6 f15562t;

    /* renamed from: u */
    public static final AbstractC3688b6 f15563u;

    /* renamed from: v */
    public static final AbstractC3688b6 f15564v;

    /* renamed from: w */
    public static final AbstractC3688b6 f15565w;

    /* renamed from: x */
    public static final AbstractC3688b6 f15566x;

    /* renamed from: y */
    public static final AbstractC3688b6 f15567y;

    /* renamed from: z */
    public static final AbstractC3688b6 f15568z;

    static {
        C4045z5 z5Var = new C4045z5(null, C3957t5.m5687a("com.google.android.gms.measurement"), false, true);
        f15543a = z5Var.m5483b("measurement.ad_id_cache_time", 10000L);
        f15544b = z5Var.m5483b("measurement.max_bundles_per_iteration", 100L);
        f15545c = z5Var.m5483b("measurement.config.cache_time", 86400000L);
        new C4031y5(z5Var, "measurement.log_tag", "FA");
        f15546d = new C4031y5(z5Var, "measurement.config.url_authority", "app-measurement.com");
        f15547e = new C4031y5(z5Var, "measurement.config.url_scheme", "https");
        f15548f = z5Var.m5483b("measurement.upload.debug_upload_interval", 1000L);
        f15549g = z5Var.m5483b("measurement.lifetimevalue.max_currency_tracked", 4L);
        f15550h = z5Var.m5483b("measurement.store.max_stored_events_per_app", 100000L);
        f15551i = z5Var.m5483b("measurement.experiment.max_ids", 50L);
        f15552j = z5Var.m5483b("measurement.audience.filter_result_max_count", 200L);
        f15553k = z5Var.m5483b("measurement.alarm_manager.minimum_interval", 60000L);
        f15554l = z5Var.m5483b("measurement.upload.minimum_delay", 500L);
        f15555m = z5Var.m5483b("measurement.monitoring.sample_period_millis", 86400000L);
        f15556n = z5Var.m5483b("measurement.upload.realtime_upload_interval", 10000L);
        f15557o = z5Var.m5483b("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        z5Var.m5483b("measurement.config.cache_time.service", 3600000L);
        f15558p = z5Var.m5483b("measurement.service_client.idle_disconnect_millis", 5000L);
        new C4031y5(z5Var, "measurement.log_tag.service", "FA-SVC");
        f15559q = z5Var.m5483b("measurement.upload.stale_data_deletion_interval", 86400000L);
        f15560r = z5Var.m5483b("measurement.sdk.attribution.cache.ttl", 604800000L);
        f15561s = z5Var.m5483b("measurement.redaction.app_instance_id.ttl", 7200000L);
        f15562t = z5Var.m5483b("measurement.upload.backoff_period", 43200000L);
        f15563u = z5Var.m5483b("measurement.upload.initial_upload_delay_time", 15000L);
        f15564v = z5Var.m5483b("measurement.upload.interval", 3600000L);
        f15565w = z5Var.m5483b("measurement.upload.max_bundle_size", IjkMediaMeta.AV_CH_TOP_BACK_CENTER);
        f15566x = z5Var.m5483b("measurement.upload.max_bundles", 100L);
        f15567y = z5Var.m5483b("measurement.upload.max_conversions_per_day", 500L);
        f15568z = z5Var.m5483b("measurement.upload.max_error_events_per_day", 1000L);
        f15533A = z5Var.m5483b("measurement.upload.max_events_per_bundle", 1000L);
        f15534B = z5Var.m5483b("measurement.upload.max_events_per_day", 100000L);
        f15535C = z5Var.m5483b("measurement.upload.max_public_events_per_day", 50000L);
        f15536D = z5Var.m5483b("measurement.upload.max_queue_time", 2419200000L);
        f15537E = z5Var.m5483b("measurement.upload.max_realtime_events_per_day", 10L);
        f15538F = z5Var.m5483b("measurement.upload.max_batch_size", IjkMediaMeta.AV_CH_TOP_BACK_CENTER);
        f15539G = z5Var.m5483b("measurement.upload.retry_count", 6L);
        f15540H = z5Var.m5483b("measurement.upload.retry_time", 1800000L);
        f15541I = new C4031y5(z5Var, "measurement.upload.url", "https://app-measurement.com/a");
        f15542J = z5Var.m5483b("measurement.upload.window_interval", 3600000L);
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: A */
    public final long mo6359A() {
        return ((Long) f15567y.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: B */
    public final String mo6358B() {
        return (String) f15546d.m6361b();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: C */
    public final long mo6357C() {
        return ((Long) f15563u.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: D */
    public final long mo6356D() {
        return ((Long) f15538F.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: E */
    public final long mo6355E() {
        return ((Long) f15559q.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: F */
    public final String mo6354F() {
        return (String) f15547e.m6361b();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: G */
    public final long mo6353G() {
        return ((Long) f15539G.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: H */
    public final long mo6352H() {
        return ((Long) f15568z.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: I */
    public final long mo6351I() {
        return ((Long) f15535C.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: J */
    public final long mo6350J() {
        return ((Long) f15564v.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: a */
    public final long mo6349a() {
        return ((Long) f15549g.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: b */
    public final long mo6348b() {
        return ((Long) f15552j.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: c */
    public final long mo6347c() {
        return ((Long) f15543a.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: d */
    public final long mo6346d() {
        return ((Long) f15544b.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: e */
    public final long mo6345e() {
        return ((Long) f15545c.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: f */
    public final long mo6344f() {
        return ((Long) f15548f.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: g */
    public final long mo6343g() {
        return ((Long) f15551i.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: h */
    public final long mo6342h() {
        return ((Long) f15553k.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: i */
    public final long mo6341i() {
        return ((Long) f15556n.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: j */
    public final long mo6340j() {
        return ((Long) f15554l.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: k */
    public final long mo6339k() {
        return ((Long) f15550h.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: l */
    public final long mo6338l() {
        return ((Long) f15555m.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: m */
    public final long mo6337m() {
        return ((Long) f15557o.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: n */
    public final long mo6336n() {
        return ((Long) f15560r.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: o */
    public final String mo6335o() {
        return (String) f15541I.m6361b();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: p */
    public final long mo6334p() {
        return ((Long) f15540H.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: q */
    public final long mo6333q() {
        return ((Long) f15533A.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: r */
    public final long mo6332r() {
        return ((Long) f15536D.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: s */
    public final long mo6331s() {
        return ((Long) f15565w.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: t */
    public final long mo6330t() {
        return ((Long) f15561s.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: u */
    public final long mo6329u() {
        return ((Long) f15534B.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: v */
    public final long mo6328v() {
        return ((Long) f15566x.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: w */
    public final long mo6327w() {
        return ((Long) f15542J.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: x */
    public final long mo6326x() {
        return ((Long) f15562t.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: y */
    public final long mo6325y() {
        return ((Long) f15537E.m6361b()).longValue();
    }

    @Override // tencent.p465o7.AbstractC3678ab
    /* renamed from: z */
    public final long mo6324z() {
        return ((Long) f15558p.m6361b()).longValue();
    }
}
