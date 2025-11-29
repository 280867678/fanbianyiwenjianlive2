package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.work.s;
import c.a.b.c.b;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.e;
import com.google.android.exoplayer2.e0.q.a;
import com.google.android.gms.common.g;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.f8;
import com.google.android.gms.internal.measurement.n1;
import com.google.android.gms.internal.measurement.w9;
import com.google.android.gms.internal.measurement.x0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class o {
    public static p3<Long> B;
    public static p3<Long> N;
    public static p3<Double> S;

    /* renamed from: a  reason: collision with root package name */
    static fa f6590a;

    /* renamed from: d  reason: collision with root package name */
    private static volatile b5 f6593d;
    @VisibleForTesting
    private static Boolean e;
    public static p3<Long> i;
    public static p3<Integer> r;
    public static p3<Integer> t;
    public static p3<Integer> u;
    public static p3<Integer> w;

    /* renamed from: b  reason: collision with root package name */
    private static List<p3<?>> f6591b = Collections.synchronizedList(new ArrayList());

    /* renamed from: c  reason: collision with root package name */
    private static Set<p3<?>> f6592c = Collections.synchronizedSet(new HashSet());
    public static p3<Boolean> f = a("measurement.log_androidId_enabled", false, false, r.f6617a);
    public static p3<Boolean> g = a("measurement.upload_dsid_enabled", false, false, q.f6610a);
    public static p3<String> h = a("measurement.log_tag", "FA", "FA-SVC", e0.f6463a);
    public static p3<Long> j = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, b1.f6430a);
    public static p3<Long> k = a("measurement.config.cache_time", 86400000L, 3600000L, k1.f6530a);
    public static p3<String> l = a("measurement.config.url_scheme", b.f2582a, b.f2582a, x1.f6671a);
    public static p3<String> m = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", h2.f6499a);
    public static p3<Integer> n = a("measurement.upload.max_bundles", 100, 100, u2.f6652a);
    public static p3<Integer> o = a("measurement.upload.max_batch_size", 65536, 65536, e3.f6466a);
    public static p3<Integer> p = a("measurement.upload.max_bundle_size", 65536, 65536, t.f6635a);
    public static p3<Integer> q = a("measurement.upload.max_events_per_bundle", 1000, 1000, s.f6627a);
    public static p3<Integer> s = a("measurement.upload.max_error_events_per_day", 1000, 1000, u.f6649a);
    public static p3<Integer> v = a("measurement.upload.max_realtime_events_per_day", 10, 10, a0.f6418a);
    public static p3<String> x = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", c0.f6445a);
    public static p3<Long> y = a("measurement.upload.backoff_period", 43200000L, 43200000L, b0.f6429a);
    public static p3<Long> z = a("measurement.upload.window_interval", 3600000L, 3600000L, d0.f6454a);
    public static p3<Long> A = a("measurement.upload.interval", 3600000L, 3600000L, g0.f6489a);
    public static p3<Long> C = a("measurement.upload.debug_upload_interval", 1000L, 1000L, i0.f6506a);
    public static p3<Long> D = a("measurement.upload.minimum_delay", 500L, 500L, h0.f6497a);
    public static p3<Long> E = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, k0.f6529a);
    public static p3<Long> F = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, j0.f6520a);
    public static p3<Long> G = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, m0.f6563a);
    public static p3<Long> H = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, l0.f6543a);
    public static p3<Long> I = a("measurement.upload.retry_time", 1800000L, 1800000L, o0.f6594a);
    public static p3<Integer> J = a("measurement.upload.retry_count", 6, 6, q0.f6611a);
    public static p3<Long> K = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, p0.f6603a);
    public static p3<Integer> L = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, s0.f6628a);
    public static p3<Integer> M = a("measurement.audience.filter_result_max_count", 200, 200, r0.f6618a);
    public static p3<Boolean> O = a("measurement.test.boolean_flag", false, false, t0.f6636a);
    public static p3<String> P = a("measurement.test.string_flag", "---", "---", w0.f6663a);
    public static p3<Long> Q = a("measurement.test.long_flag", -1L, -1L, v0.f6656a);
    public static p3<Integer> R = a("measurement.test.int_flag", -2, -2, y0.f6675a);
    public static p3<Integer> T = a("measurement.experiment.max_ids", 50, 50, z0.f6689a);
    public static p3<Boolean> U = a("measurement.validation.internal_limits_internal_event_params", false, false, d1.f6455a);
    public static p3<Boolean> V = a("measurement.reset_analytics.persist_time", true, true, c1.f6446a);
    public static p3<Boolean> W = a("measurement.sampling.time_zone_offset_enabled", false, false, f1.f6480a);
    public static p3<Boolean> X = a("measurement.referrer.enable_logging_install_referrer_cmp_from_apk", false, false, e1.f6464a);
    public static p3<Boolean> Y = a("measurement.client.sessions.session_id_enabled", true, true, h1.f6498a);
    public static p3<Boolean> Z = a("measurement.service.sessions.session_number_enabled", true, true, g1.f6490a);
    public static p3<Boolean> a0 = a("measurement.client.sessions.immediate_start_enabled_foreground", true, true, j1.f6521a);
    public static p3<Boolean> b0 = a("measurement.client.sessions.background_sessions_enabled", true, true, i1.f6507a);
    public static p3<Boolean> c0 = a("measurement.client.sessions.remove_expired_session_properties_enabled", true, true, l1.f6544a);
    public static p3<Boolean> d0 = a("measurement.service.sessions.session_number_backfill_enabled", true, true, n1.f6574a);
    public static p3<Boolean> e0 = a("measurement.service.sessions.remove_disabled_session_number", true, true, m1.f6564a);
    public static p3<Boolean> f0 = a("measurement.client.sessions.start_session_before_view_screen", true, true, p1.f6604a);
    public static p3<Boolean> g0 = a("measurement.client.sessions.check_on_startup", true, true, o1.f6595a);
    public static p3<Boolean> h0 = a("measurement.collection.firebase_global_collection_flag_enabled", true, true, r1.f6619a);
    public static p3<Boolean> i0 = a("measurement.collection.efficient_engagement_reporting_enabled", false, false, q1.f6612a);
    public static p3<Boolean> j0 = a("measurement.collection.redundant_engagement_removal_enabled", false, false, t1.f6637a);
    public static p3<Boolean> k0 = a("measurement.personalized_ads_signals_collection_enabled", true, true, s1.f6629a);
    public static p3<Boolean> l0 = a("measurement.personalized_ads_property_translation_enabled", true, true, v1.f6657a);
    public static p3<Boolean> m0 = a("measurement.collection.init_params_control_enabled", true, true, u1.f6651a);
    public static p3<Boolean> n0 = a("measurement.upload.disable_is_uploader", true, true, w1.f6664a);
    public static p3<Boolean> o0 = a("measurement.experiment.enable_experiment_reporting", true, true, z1.f6690a);
    public static p3<Boolean> p0 = a("measurement.collection.log_event_and_bundle_v2", true, true, y1.f6676a);
    public static p3<Boolean> q0 = a("measurement.quality.checksum", false, false, null);
    public static p3<Boolean> r0 = a("measurement.module.collection.conditionally_omit_admob_app_id", true, true, c2.f6447a);
    public static p3<Boolean> s0 = a("measurement.sdk.dynamite.use_dynamite2", false, false, a2.f6419a);
    public static p3<Boolean> t0 = a("measurement.sdk.dynamite.allow_remote_dynamite", false, false, e2.f6465a);
    public static p3<Boolean> u0 = a("measurement.sdk.collection.validate_param_names_alphabetical", false, false, d2.f6456a);
    public static p3<Boolean> v0 = a("measurement.collection.event_safelist", true, true, g2.f6491a);
    public static p3<Boolean> w0 = a("measurement.service.audience.scoped_filters_v27", false, false, f2.f6481a);
    public static p3<Boolean> x0 = a("measurement.service.audience.session_scoped_event_aggregates", false, false, i2.f6508a);
    public static p3<Boolean> y0 = a("measurement.service.audience.session_scoped_user_engagement", false, false, k2.f6531a);
    public static p3<Boolean> z0 = a("measurement.service.audience.scoped_engagement_removal_when_session_expired", true, true, j2.f6522a);
    public static p3<Boolean> A0 = a("measurement.client.audience.scoped_engagement_removal_when_session_expired", true, true, m2.f6565a);
    public static p3<Boolean> B0 = a("measurement.service.audience.remove_disabled_session_scoped_user_engagement", false, false, l2.f6545a);
    public static p3<Boolean> C0 = a("measurement.service.audience.use_bundle_timestamp_for_property_filters", false, false, o2.f6596a);
    public static p3<Boolean> D0 = a("measurement.service.audience.not_prepend_timestamps_for_sequence_session_scoped_filters", false, false, n2.f6575a);
    private static p3<Boolean> E0 = a("measurement.service.audience.invalidate_config_cache_after_app_unisntall", false, false, q2.f6613a);
    public static p3<Boolean> F0 = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", true, true, p2.f6605a);
    public static p3<Boolean> G0 = a("measurement.app_launch.event_ordering_fix", false, false, s2.f6630a);
    public static p3<Boolean> H0 = a("measurement.sdk.collection.last_deep_link_referrer", false, false, r2.f6620a);
    public static p3<Boolean> I0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign", false, false, t2.f6638a);
    public static p3<Boolean> J0 = a("measurement.sdk.collection.last_gclid_from_referrer", false, false, w2.f6665a);
    public static p3<Boolean> K0 = a("measurement.sdk.collection.worker_thread_referrer", true, true, v2.f6658a);
    public static p3<Boolean> L0 = a("measurement.upload.file_lock_state_check", false, false, y2.f6677a);
    public static p3<Boolean> M0 = a("measurement.sampling.calculate_bundle_timestamp_before_sampling", true, true, x2.f6672a);
    public static p3<Boolean> N0 = a("measurement.ga.ga_app_id", false, Boolean.valueOf(w9.a()), a3.f6420a);
    public static p3<Boolean> O0 = a("measurement.lifecycle.app_backgrounded_tracking", false, false, z2.f6691a);
    public static p3<Boolean> P0 = a("measurement.lifecycle.app_in_background_parameter", false, false, d3.f6457a);
    public static p3<Boolean> Q0 = a("measurement.integration.disable_firebase_instance_id", false, false, b3.f6431a);
    public static p3<Boolean> R0 = a("measurement.lifecycle.app_backgrounded_engagement", false, false, f3.f6482a);
    public static p3<Boolean> S0 = a("measurement.service.fix_gmp_version", false, false, h3.f6500a);
    public static p3<Boolean> T0 = a("measurement.collection.service.update_with_analytics_fix", false, false, g3.f6492a);
    public static p3<Boolean> U0 = a("measurement.service.disable_install_state_reporting", false, false, j3.f6523a);
    public static p3<Boolean> V0 = a("measurement.service.use_appinfo_modified", false, false, i3.f6509a);
    private static p3<Boolean> W0 = a("measurement.upload.dsid_reflection_failure_logging", true, true, l3.f6546a);
    public static p3<Boolean> X0 = a("measurement.client.firebase_feature_rollout.v1.enable", true, true, k3.f6532a);

    static {
        Long valueOf = Long.valueOf((long) s.f);
        i = a("measurement.ad_id_cache_time", valueOf, valueOf, n0.f6573a);
        Integer valueOf2 = Integer.valueOf((int) a.q);
        r = a("measurement.upload.max_events_per_day", valueOf2, valueOf2, v.f6655a);
        Integer valueOf3 = Integer.valueOf((int) e.l);
        t = a("measurement.upload.max_public_events_per_day", valueOf3, valueOf3, x.f6669a);
        Integer valueOf4 = Integer.valueOf((int) CropImageView.U0);
        u = a("measurement.upload.max_conversions_per_day", valueOf4, valueOf4, w.f6662a);
        Integer valueOf5 = Integer.valueOf((int) a.q);
        w = a("measurement.store.max_stored_events_per_app", valueOf5, valueOf5, y.f6674a);
        B = a("measurement.upload.realtime_upload_interval", valueOf, valueOf, f0.f6479a);
        Long valueOf6 = Long.valueOf((long) DefaultRenderersFactory.e);
        N = a("measurement.service_client.idle_disconnect_millis", valueOf6, valueOf6, u0.f6650a);
        Double valueOf7 = Double.valueOf(-3.0d);
        S = a("measurement.test.double_flag", valueOf7, valueOf7, x0.f6670a);
    }

    public static Map<String, String> a(Context context) {
        x0 a2 = x0.a(context.getContentResolver(), n1.a("com.google.android.gms.measurement"));
        return a2 == null ? Collections.emptyMap() : a2.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Long p0() {
        long j2;
        if (w0()) {
            j2 = f8.A();
        } else {
            j2 = f8.m();
        }
        return Long.valueOf(j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String s0() {
        return w0() ? f8.C() : f8.n();
    }

    private static boolean w0() {
        if (f6590a != null) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(b5 b5Var) {
        f6593d = b5Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public static void a(Exception exc) {
        if (f6593d != null) {
            Context f2 = f6593d.f();
            if (e == null) {
                e = Boolean.valueOf(com.google.android.gms.common.e.a().a(f2, g.f5948a) == 0);
            }
            if (e.booleanValue()) {
                f6593d.b().u().a("Got Exception on PhenotypeFlag.get on Play device", exc);
            }
        }
    }

    @VisibleForTesting
    private static <V> p3<V> a(@Nullable String str, @Nullable V v2, @Nullable V v3, @Nullable m3<V> m3Var) {
        p3<V> p3Var = new p3<>(str, v2, v3, m3Var);
        f6591b.add(p3Var);
        return p3Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(fa faVar) {
        f6590a = faVar;
    }
}
