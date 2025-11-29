package com.google.android.gms.internal.measurement;

import androidx.work.s;
import c.a.b.c.b;
import com.google.android.exoplayer2.DefaultRenderersFactory;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class h8 implements e8 {
    private static final m1<Long> A;
    private static final m1<Long> B;
    private static final m1<Long> C;
    private static final m1<Long> D;
    private static final m1<Long> E;
    private static final m1<Long> F;
    private static final m1<Long> G;
    private static final m1<Long> H;
    private static final m1<String> I;
    private static final m1<Long> J;

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Long> f6230a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Long> f6231b;

    /* renamed from: c  reason: collision with root package name */
    private static final m1<String> f6232c;

    /* renamed from: d  reason: collision with root package name */
    private static final m1<String> f6233d;
    private static final m1<String> e;
    private static final m1<Long> f;
    private static final m1<Long> g;
    private static final m1<Long> h;
    private static final m1<Long> i;
    private static final m1<Long> j;
    private static final m1<Long> k;
    private static final m1<Long> l;
    private static final m1<Long> m;
    private static final m1<Long> n;
    private static final m1<Long> o;
    private static final m1<Long> p;
    private static final m1<Long> q;
    private static final m1<String> r;
    private static final m1<Long> s;
    private static final m1<Long> t;
    private static final m1<Long> u;
    private static final m1<Long> v;
    private static final m1<Long> w;
    private static final m1<Long> x;
    private static final m1<Long> y;
    private static final m1<Long> z;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6230a = s1Var.a("measurement.ad_id_cache_time", s.f);
        f6231b = s1Var.a("measurement.config.cache_time", 86400000L);
        f6232c = s1Var.a("measurement.log_tag", "FA");
        f6233d = s1Var.a("measurement.config.url_authority", "app-measurement.com");
        e = s1Var.a("measurement.config.url_scheme", b.f2582a);
        f = s1Var.a("measurement.upload.debug_upload_interval", 1000L);
        g = s1Var.a("measurement.lifetimevalue.max_currency_tracked", 4L);
        h = s1Var.a("measurement.store.max_stored_events_per_app", 100000L);
        i = s1Var.a("measurement.experiment.max_ids", 50L);
        j = s1Var.a("measurement.audience.filter_result_max_count", 200L);
        k = s1Var.a("measurement.alarm_manager.minimum_interval", 60000L);
        l = s1Var.a("measurement.upload.minimum_delay", 500L);
        m = s1Var.a("measurement.monitoring.sample_period_millis", 86400000L);
        n = s1Var.a("measurement.upload.realtime_upload_interval", s.f);
        o = s1Var.a("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        p = s1Var.a("measurement.config.cache_time.service", 3600000L);
        q = s1Var.a("measurement.service_client.idle_disconnect_millis", DefaultRenderersFactory.e);
        r = s1Var.a("measurement.log_tag.service", "FA-SVC");
        s = s1Var.a("measurement.upload.stale_data_deletion_interval", 86400000L);
        t = s1Var.a("measurement.upload.backoff_period", 43200000L);
        u = s1Var.a("measurement.upload.initial_upload_delay_time", 15000L);
        v = s1Var.a("measurement.upload.interval", 3600000L);
        w = s1Var.a("measurement.upload.max_bundle_size", 65536L);
        x = s1Var.a("measurement.upload.max_bundles", 100L);
        y = s1Var.a("measurement.upload.max_conversions_per_day", 500L);
        z = s1Var.a("measurement.upload.max_error_events_per_day", 1000L);
        A = s1Var.a("measurement.upload.max_events_per_bundle", 1000L);
        B = s1Var.a("measurement.upload.max_events_per_day", 100000L);
        C = s1Var.a("measurement.upload.max_public_events_per_day", 50000L);
        D = s1Var.a("measurement.upload.max_queue_time", 2419200000L);
        E = s1Var.a("measurement.upload.max_realtime_events_per_day", 10L);
        F = s1Var.a("measurement.upload.max_batch_size", 65536L);
        G = s1Var.a("measurement.upload.retry_count", 6L);
        H = s1Var.a("measurement.upload.retry_time", 1800000L);
        I = s1Var.a("measurement.upload.url", "https://app-measurement.com/a");
        J = s1Var.a("measurement.upload.window_interval", 3600000L);
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long A() {
        return w.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long B() {
        return x.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long C() {
        return C.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long D() {
        return v.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long E() {
        return D.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long F() {
        return J.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long G() {
        return A.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long H() {
        return B.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long a() {
        return q.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final String b() {
        return r.b();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final String c() {
        return f6232c.b();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final String d() {
        return f6233d.b();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final String e() {
        return e.b();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long f() {
        return n.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long g() {
        return G.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long h() {
        return H.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long i() {
        return E.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long j() {
        return F.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final String k() {
        return I.b();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long l() {
        return m.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long m() {
        return h.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long n() {
        return i.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long o() {
        return f.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long p() {
        return g.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long q() {
        return u.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long r() {
        return p.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long s() {
        return o.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long t() {
        return s.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long u() {
        return t.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long v() {
        return l.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long w() {
        return j.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long x() {
        return k.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long y() {
        return y.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long z() {
        return z.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long zza() {
        return f6230a.b().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final long zzb() {
        return f6231b.b().longValue();
    }
}
