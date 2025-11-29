package com.google.android.gms.internal.measurement;

import com.lody.virtual.server.accounts.VAccountManagerService;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzlx implements zzly {

    /* renamed from: A */
    public static final zzdc<Long> f20868A;

    /* renamed from: B */
    public static final zzdc<Long> f20869B;

    /* renamed from: C */
    public static final zzdc<Long> f20870C;

    /* renamed from: D */
    public static final zzdc<Long> f20871D;

    /* renamed from: E */
    public static final zzdc<Long> f20872E;

    /* renamed from: F */
    public static final zzdc<Long> f20873F;

    /* renamed from: G */
    public static final zzdc<Long> f20874G;

    /* renamed from: H */
    public static final zzdc<Long> f20875H;

    /* renamed from: I */
    public static final zzdc<String> f20876I;

    /* renamed from: J */
    public static final zzdc<Long> f20877J;

    /* renamed from: a */
    public static final zzdc<Long> f20878a;

    /* renamed from: b */
    public static final zzdc<Long> f20879b;

    /* renamed from: c */
    public static final zzdc<String> f20880c;

    /* renamed from: d */
    public static final zzdc<String> f20881d;

    /* renamed from: e */
    public static final zzdc<String> f20882e;

    /* renamed from: f */
    public static final zzdc<Long> f20883f;

    /* renamed from: g */
    public static final zzdc<Long> f20884g;

    /* renamed from: h */
    public static final zzdc<Long> f20885h;

    /* renamed from: i */
    public static final zzdc<Long> f20886i;

    /* renamed from: j */
    public static final zzdc<Long> f20887j;

    /* renamed from: k */
    public static final zzdc<Long> f20888k;

    /* renamed from: l */
    public static final zzdc<Long> f20889l;

    /* renamed from: m */
    public static final zzdc<Long> f20890m;

    /* renamed from: n */
    public static final zzdc<Long> f20891n;

    /* renamed from: o */
    public static final zzdc<Long> f20892o;

    /* renamed from: p */
    public static final zzdc<Long> f20893p;

    /* renamed from: q */
    public static final zzdc<Long> f20894q;

    /* renamed from: r */
    public static final zzdc<String> f20895r;

    /* renamed from: s */
    public static final zzdc<Long> f20896s;

    /* renamed from: t */
    public static final zzdc<Long> f20897t;

    /* renamed from: u */
    public static final zzdc<Long> f20898u;

    /* renamed from: v */
    public static final zzdc<Long> f20899v;

    /* renamed from: w */
    public static final zzdc<Long> f20900w;

    /* renamed from: x */
    public static final zzdc<Long> f20901x;

    /* renamed from: y */
    public static final zzdc<Long> f20902y;

    /* renamed from: z */
    public static final zzdc<Long> f20903z;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20878a = zzdlVar.m23910a("measurement.ad_id_cache_time", 10000L);
        f20879b = zzdlVar.m23910a("measurement.config.cache_time", 86400000L);
        f20880c = zzdlVar.m23909a("measurement.log_tag", "FA");
        f20881d = zzdlVar.m23909a("measurement.config.url_authority", "app-measurement.com");
        f20882e = zzdlVar.m23909a("measurement.config.url_scheme", "https");
        f20883f = zzdlVar.m23910a("measurement.upload.debug_upload_interval", 1000L);
        f20884g = zzdlVar.m23910a("measurement.lifetimevalue.max_currency_tracked", 4L);
        f20885h = zzdlVar.m23910a("measurement.store.max_stored_events_per_app", 100000L);
        f20886i = zzdlVar.m23910a("measurement.experiment.max_ids", 50L);
        f20887j = zzdlVar.m23910a("measurement.audience.filter_result_max_count", 200L);
        f20888k = zzdlVar.m23910a("measurement.alarm_manager.minimum_interval", 60000L);
        f20889l = zzdlVar.m23910a("measurement.upload.minimum_delay", 500L);
        f20890m = zzdlVar.m23910a("measurement.monitoring.sample_period_millis", 86400000L);
        f20891n = zzdlVar.m23910a("measurement.upload.realtime_upload_interval", 10000L);
        f20892o = zzdlVar.m23910a("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        f20893p = zzdlVar.m23910a("measurement.config.cache_time.service", 3600000L);
        f20894q = zzdlVar.m23910a("measurement.service_client.idle_disconnect_millis", 5000L);
        f20895r = zzdlVar.m23909a("measurement.log_tag.service", "FA-SVC");
        f20896s = zzdlVar.m23910a("measurement.upload.stale_data_deletion_interval", 86400000L);
        f20897t = zzdlVar.m23910a("measurement.upload.backoff_period", VAccountManagerService.CHECK_IN_TIME);
        f20898u = zzdlVar.m23910a("measurement.upload.initial_upload_delay_time", 15000L);
        f20899v = zzdlVar.m23910a("measurement.upload.interval", 3600000L);
        f20900w = zzdlVar.m23910a("measurement.upload.max_bundle_size", 65536L);
        f20901x = zzdlVar.m23910a("measurement.upload.max_bundles", 100L);
        f20902y = zzdlVar.m23910a("measurement.upload.max_conversions_per_day", 500L);
        f20903z = zzdlVar.m23910a("measurement.upload.max_error_events_per_day", 1000L);
        f20868A = zzdlVar.m23910a("measurement.upload.max_events_per_bundle", 1000L);
        f20869B = zzdlVar.m23910a("measurement.upload.max_events_per_day", 100000L);
        f20870C = zzdlVar.m23910a("measurement.upload.max_public_events_per_day", 50000L);
        f20871D = zzdlVar.m23910a("measurement.upload.max_queue_time", 2419200000L);
        f20872E = zzdlVar.m23910a("measurement.upload.max_realtime_events_per_day", 10L);
        f20873F = zzdlVar.m23910a("measurement.upload.max_batch_size", 65536L);
        f20874G = zzdlVar.m23910a("measurement.upload.retry_count", 6L);
        f20875H = zzdlVar.m23910a("measurement.upload.retry_time", 1800000L);
        f20876I = zzdlVar.m23909a("measurement.upload.url", "https://app-measurement.com/a");
        f20877J = zzdlVar.m23910a("measurement.upload.window_interval", 3600000L);
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: A */
    public final long mo23047A() {
        return f20873F.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: B */
    public final long mo23046B() {
        return f20868A.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: C */
    public final long mo23045C() {
        return f20901x.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: D */
    public final long mo23044D() {
        return f20902y.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: E */
    public final long mo23043E() {
        return f20874G.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: F */
    public final long mo23042F() {
        return f20871D.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: G */
    public final long mo23041G() {
        return f20872E.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: a */
    public final long mo23040a() {
        return f20890m.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: b */
    public final long mo23039b() {
        return f20878a.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: c */
    public final long mo23038c() {
        return f20877J.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: d */
    public final long mo23037d() {
        return f20875H.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: e */
    public final String mo23036e() {
        return f20876I.m23919c();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: f */
    public final long mo23035f() {
        return f20891n.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: g */
    public final long mo23034g() {
        return f20896s.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: h */
    public final long mo23033h() {
        return f20897t.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: i */
    public final long mo23032i() {
        return f20900w.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: j */
    public final long mo23031j() {
        return f20884g.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: k */
    public final long mo23030k() {
        return f20885h.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: l */
    public final long mo23029l() {
        return f20879b.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: m */
    public final String mo23028m() {
        return f20881d.m23919c();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: n */
    public final String mo23027n() {
        return f20882e.m23919c();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: o */
    public final long mo23026o() {
        return f20883f.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: p */
    public final long mo23025p() {
        return f20886i.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: q */
    public final long mo23024q() {
        return f20887j.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: r */
    public final long mo23023r() {
        return f20888k.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: s */
    public final long mo23022s() {
        return f20889l.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: t */
    public final long mo23021t() {
        return f20898u.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: u */
    public final long mo23020u() {
        return f20892o.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: v */
    public final long mo23019v() {
        return f20894q.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: w */
    public final long mo23018w() {
        return f20899v.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: x */
    public final long mo23017x() {
        return f20870C.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: y */
    public final long mo23016y() {
        return f20903z.m23919c().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzly
    /* renamed from: z */
    public final long mo23015z() {
        return f20869B.m23919c().longValue();
    }
}
