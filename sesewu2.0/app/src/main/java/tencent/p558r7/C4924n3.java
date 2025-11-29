package tencent.p558r7;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import tencent.p465o7.C3837l5;
import tencent.p465o7.C3957t5;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.n3 */
/* loaded from: classes.dex */
public final class C4924n3 {

    /* renamed from: A0 */
    public static final C4912m3 f19121A0;

    /* renamed from: B0 */
    public static final C4912m3 f19123B0;

    /* renamed from: C0 */
    public static final C4912m3 f19125C0;

    /* renamed from: D0 */
    public static final C4912m3 f19127D0;

    /* renamed from: E0 */
    public static final C4912m3 f19129E0;

    /* renamed from: F0 */
    public static final C4912m3 f19131F0;

    /* renamed from: G0 */
    public static final C4912m3 f19133G0;

    /* renamed from: H0 */
    public static final C4912m3 f19135H0;

    /* renamed from: I0 */
    public static final C4912m3 f19137I0;

    /* renamed from: J0 */
    public static final C4912m3 f19139J0;

    /* renamed from: K */
    public static final C4912m3 f19140K;

    /* renamed from: K0 */
    public static final C4912m3 f19141K0;

    /* renamed from: L0 */
    public static final C4912m3 f19143L0;

    /* renamed from: O */
    public static final C4912m3 f19146O;

    /* renamed from: T */
    public static final C4912m3 f19151T;

    /* renamed from: U */
    public static final C4912m3 f19152U;

    /* renamed from: V */
    public static final C4912m3 f19153V;

    /* renamed from: W */
    public static final C4912m3 f19154W;

    /* renamed from: X */
    public static final C4912m3 f19155X;

    /* renamed from: Y */
    public static final C4912m3 f19156Y;

    /* renamed from: Z */
    public static final C4912m3 f19157Z;

    /* renamed from: a0 */
    public static final C4912m3 f19159a0;

    /* renamed from: b0 */
    public static final C4912m3 f19161b0;

    /* renamed from: c0 */
    public static final C4912m3 f19163c0;

    /* renamed from: d0 */
    public static final C4912m3 f19165d0;

    /* renamed from: e0 */
    public static final C4912m3 f19167e0;

    /* renamed from: f0 */
    public static final C4912m3 f19169f0;

    /* renamed from: g0 */
    public static final C4912m3 f19171g0;

    /* renamed from: h0 */
    public static final C4912m3 f19173h0;

    /* renamed from: j */
    public static final C4912m3 f19176j;

    /* renamed from: j0 */
    public static final C4912m3 f19177j0;

    /* renamed from: k0 */
    public static final C4912m3 f19179k0;

    /* renamed from: l */
    public static final C4912m3 f19180l;

    /* renamed from: l0 */
    public static final C4912m3 f19181l0;

    /* renamed from: m0 */
    public static final C4912m3 f19183m0;

    /* renamed from: n0 */
    public static final C4912m3 f19185n0;

    /* renamed from: o0 */
    public static final C4912m3 f19187o0;

    /* renamed from: p0 */
    public static final C4912m3 f19189p0;

    /* renamed from: q0 */
    public static final C4912m3 f19191q0;

    /* renamed from: r0 */
    public static final C4912m3 f19193r0;

    /* renamed from: s0 */
    public static final C4912m3 f19195s0;

    /* renamed from: t0 */
    public static final C4912m3 f19197t0;

    /* renamed from: u0 */
    public static final C4912m3 f19199u0;

    /* renamed from: v0 */
    public static final C4912m3 f19201v0;

    /* renamed from: w0 */
    public static final C4912m3 f19203w0;

    /* renamed from: x0 */
    public static final C4912m3 f19205x0;

    /* renamed from: y0 */
    public static final C4912m3 f19207y0;

    /* renamed from: z0 */
    public static final C4912m3 f19209z0;

    /* renamed from: a */
    public static final List f19158a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    public static final C4912m3 f19160b = m4053a("measurement.ad_id_cache_time", 10000L, 10000L, C5040x.f19523a);

    /* renamed from: c */
    public static final C4912m3 f19162c = m4053a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, C4873j0.f18986a);

    /* renamed from: d */
    public static final C4912m3 f19164d = m4053a("measurement.config.cache_time", 86400000L, 3600000L, C4777b0.f18682a);

    /* renamed from: e */
    public static final C4912m3 f19166e = m4053a("measurement.config.url_scheme", "https", "https", C4921n0.f19117a);

    /* renamed from: f */
    public static final C4912m3 f19168f = m4053a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", C5065z0.f19572a);

    /* renamed from: g */
    public static final C4912m3 f19170g = m4053a("measurement.upload.max_bundles", 100, 100, C4910m1.f19087a);

    /* renamed from: h */
    public static final C4912m3 f19172h = m4053a("measurement.upload.max_batch_size", 65536, 65536, C5054y1.f19546a);

    /* renamed from: i */
    public static final C4912m3 f19174i = m4053a("measurement.upload.max_bundle_size", 65536, 65536, C4899l2.f19049a);

    /* renamed from: k */
    public static final C4912m3 f19178k = m4053a("measurement.upload.max_events_per_day", 100000, 100000, C4864i3.f18935a);

    /* renamed from: m */
    public static final C4912m3 f19182m = m4053a("measurement.upload.max_public_events_per_day", 50000, 50000, C4838g1.f18853a);

    /* renamed from: n */
    public static final C4912m3 f19184n = m4053a("measurement.upload.max_conversions_per_day", 10000, 10000, C4970r1.f19340a);

    /* renamed from: o */
    public static final C4912m3 f19186o = m4053a("measurement.upload.max_realtime_events_per_day", 10, 10, C4803d2.f18776a);

    /* renamed from: p */
    public static final C4912m3 f19188p = m4053a("measurement.store.max_stored_events_per_app", 100000, 100000, C4935o2.f19253a);

    /* renamed from: q */
    public static final C4912m3 f19190q = m4053a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", C5067z2.f19574a);

    /* renamed from: r */
    public static final C4912m3 f19192r = m4053a("measurement.upload.backoff_period", 43200000L, 43200000L, C4876j3.f18989a);

    /* renamed from: s */
    public static final C4912m3 f19194s = m4053a("measurement.upload.window_interval", 3600000L, 3600000L, C4888k3.f19014a);

    /* renamed from: t */
    public static final C4912m3 f19196t = m4053a("measurement.upload.interval", 3600000L, 3600000L, C5052y.f19544a);

    /* renamed from: u */
    public static final C4912m3 f19198u = m4053a("measurement.upload.realtime_upload_interval", 10000L, 10000L, C5064z.f19571a);

    /* renamed from: v */
    public static final C4912m3 f19200v = m4053a("measurement.upload.debug_upload_interval", 1000L, 1000L, C4789c0.f18747a);

    /* renamed from: w */
    public static final C4912m3 f19202w = m4053a("measurement.upload.minimum_delay", 500L, 500L, C4801d0.f18774a);

    /* renamed from: x */
    public static final C4912m3 f19204x = m4053a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, C4813e0.f18798a);

    /* renamed from: y */
    public static final C4912m3 f19206y = m4053a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, C4825f0.f18825a);

    /* renamed from: z */
    public static final C4912m3 f19208z = m4053a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, C4837g0.f18852a);

    /* renamed from: A */
    public static final C4912m3 f19120A = m4053a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, C4849h0.f18878a);

    /* renamed from: B */
    public static final C4912m3 f19122B = m4053a("measurement.upload.retry_time", 1800000L, 1800000L, C4861i0.f18932a);

    /* renamed from: C */
    public static final C4912m3 f19124C = m4053a("measurement.upload.retry_count", 6, 6, C4885k0.f19011a);

    /* renamed from: D */
    public static final C4912m3 f19126D = m4053a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, C4897l0.f19047a);

    /* renamed from: E */
    public static final C4912m3 f19128E = m4053a("measurement.lifetimevalue.max_currency_tracked", 4, 4, C4909m0.f19086a);

    /* renamed from: F */
    public static final C4912m3 f19130F = m4053a("measurement.audience.filter_result_max_count", 200, 200, C4933o0.f19251a);

    /* renamed from: G */
    public static final C4912m3 f19132G = m4053a("measurement.upload.max_public_user_properties", 25, 25, null);

    /* renamed from: H */
    public static final C4912m3 f19134H = m4053a("measurement.upload.max_event_name_cardinality", 500, 500, null);

    /* renamed from: I */
    public static final C4912m3 f19136I = m4053a("measurement.upload.max_public_event_params", 25, 25, null);

    /* renamed from: J */
    public static final C4912m3 f19138J = m4053a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, C4945p0.f19286a);

    /* renamed from: L */
    public static final C4912m3 f19142L = m4053a("measurement.test.string_flag", "---", "---", C4969r0.f19339a);

    /* renamed from: M */
    public static final C4912m3 f19144M = m4053a("measurement.test.long_flag", -1L, -1L, C4981s0.f19378a);

    /* renamed from: N */
    public static final C4912m3 f19145N = m4053a("measurement.test.int_flag", -2, -2, C4993t0.f19428a);

    /* renamed from: P */
    public static final C4912m3 f19147P = m4053a("measurement.experiment.max_ids", 50, 50, C5029w0.f19498a);

    /* renamed from: Q */
    public static final C4912m3 f19148Q = m4053a("measurement.max_bundles_per_iteration", 100, 100, C5041x0.f19524a);

    /* renamed from: R */
    public static final C4912m3 f19149R = m4053a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, C5053y0.f19545a);

    /* renamed from: S */
    public static final C4912m3 f19150S = m4053a("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, C4765a1.f18637a);

    /* renamed from: i0 */
    public static final C4912m3 f19175i0 = m4053a("measurement.service.storage_consent_support_version", 203600, 203600, C5006u1.f19450a);

    static {
        Collections.synchronizedSet(new HashSet());
        Integer valueOf = Integer.valueOf((int) IjkMediaCodecInfo.RANK_MAX);
        f19176j = m4053a("measurement.upload.max_events_per_bundle", valueOf, valueOf, C5043x2.f19526a);
        f19180l = m4053a("measurement.upload.max_error_events_per_day", valueOf, valueOf, C5005u0.f19449a);
        Boolean bool = Boolean.FALSE;
        f19140K = m4053a("measurement.test.boolean_flag", bool, bool, C4957q0.f19309a);
        Double valueOf2 = Double.valueOf(-3.0d);
        f19146O = m4053a("measurement.test.double_flag", valueOf2, valueOf2, C5017v0.f19476a);
        Boolean bool2 = Boolean.TRUE;
        f19151T = m4053a("measurement.validation.internal_limits_internal_event_params", bool2, bool2, C4790c1.f18748a);
        f19152U = m4053a("measurement.collection.log_event_and_bundle_v2", bool2, bool2, C4802d1.f18775a);
        f19153V = m4053a("measurement.quality.checksum", bool, bool, null);
        f19154W = m4053a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, C4814e1.f18799a);
        f19155X = m4053a("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, C4826f1.f18826a);
        f19156Y = m4053a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, C4850h1.f18879a);
        f19157Z = m4053a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool2, bool2, C4862i1.f18933a);
        f19159a0 = m4053a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, C4874j1.f18987a);
        f19161b0 = m4053a("measurement.lifecycle.app_in_background_parameter", bool, bool, C4886k1.f19012a);
        f19163c0 = m4053a("measurement.integration.disable_firebase_instance_id", bool, bool, C4898l1.f19048a);
        f19165d0 = m4053a("measurement.collection.service.update_with_analytics_fix", bool, bool, C4922n1.f19118a);
        f19167e0 = m4053a("measurement.client.firebase_feature_rollout.v1.enable", bool2, bool2, C4934o1.f19252a);
        f19169f0 = m4053a("measurement.client.sessions.check_on_reset_and_enable2", bool2, bool2, C4946p1.f19287a);
        f19171g0 = m4053a("measurement.scheduler.task_thread.cleanup_on_exit", bool, bool, C4958q1.f19310a);
        m4053a("measurement.collection.synthetic_data_mitigation", bool, bool, C4982s1.f19379a);
        f19173h0 = m4053a("measurement.androidId.delete_feature", bool2, bool2, C4994t1.f19429a);
        m4053a("measurement.client.click_identifier_control.dev", bool, bool, C5018v1.f19477a);
        m4053a("measurement.service.click_identifier_control", bool, bool, C5030w1.f19499a);
        f19177j0 = m4053a("measurement.client.consent.gmpappid_worker_thread_fix", bool2, bool2, C5042x1.f19525a);
        f19179k0 = m4053a("measurement.module.pixie.fix_array", bool2, bool2, C5066z1.f19573a);
        f19181l0 = m4053a("measurement.adid_zero.service", bool2, bool2, C4766a2.f18638a);
        f19183m0 = m4053a("measurement.adid_zero.remove_lair_if_adidzero_false", bool2, bool2, C4779b2.f18685a);
        f19185n0 = m4053a("measurement.adid_zero.remove_lair_if_userid_cleared", bool2, bool2, C4815e2.f18800a);
        f19187o0 = m4053a("measurement.adid_zero.remove_lair_on_id_value_change_only", bool2, bool2, C4827f2.f18827a);
        f19189p0 = m4053a("measurement.adid_zero.adid_uid", bool2, bool2, C4839g2.f18854a);
        f19191q0 = m4053a("measurement.adid_zero.app_instance_id_fix", bool2, bool2, C4851h2.f18880a);
        f19193r0 = m4053a("measurement.service.refactor.package_side_screen", bool2, bool2, C4863i2.f18934a);
        f19195s0 = m4053a("measurement.enhanced_campaign.service", bool2, bool2, C4875j2.f18988a);
        f19197t0 = m4053a("measurement.enhanced_campaign.client", bool2, bool2, C4887k2.f19013a);
        f19199u0 = m4053a("measurement.enhanced_campaign.srsltid.client", bool, bool, C4911m2.f19088a);
        f19201v0 = m4053a("measurement.enhanced_campaign.srsltid.service", bool, bool, C4923n2.f19119a);
        f19203w0 = m4053a("measurement.service.store_null_safelist", bool2, bool2, C4947p2.f19288a);
        f19205x0 = m4053a("measurement.service.store_safelist", bool2, bool2, C4959q2.f19311a);
        f19207y0 = m4053a("measurement.redaction.no_aiid_in_config_request", bool2, bool2, C4971r2.f19341a);
        f19209z0 = m4053a("measurement.redaction.config_redacted_fields", bool2, bool2, C4983s2.f19380a);
        f19121A0 = m4053a("measurement.redaction.upload_redacted_fields", bool2, bool2, C4995t2.f19430a);
        f19123B0 = m4053a("measurement.redaction.upload_subdomain_override", bool2, bool2, C5007u2.f19451a);
        f19125C0 = m4053a("measurement.redaction.device_info", bool2, bool2, C5019v2.f19478a);
        f19127D0 = m4053a("measurement.redaction.user_id", bool2, bool2, C5031w2.f19500a);
        f19129E0 = m4053a("measurement.redaction.google_signals", bool2, bool2, C5055y2.f19547a);
        f19131F0 = m4053a("measurement.collection.enable_session_stitching_token.service", bool, bool, C4767a3.f18639a);
        f19133G0 = m4053a("measurement.collection.enable_session_stitching_token.client.dev", bool, bool, C4780b3.f18686a);
        f19135H0 = m4053a("measurement.redaction.app_instance_id", bool2, bool2, C4792c3.f18752a);
        f19137I0 = m4053a("measurement.redaction.populate_ephemeral_app_instance_id", bool2, bool2, C4816e3.f18801a);
        f19139J0 = m4053a("measurement.redaction.enhanced_uid", bool2, bool2, C4828f3.f18828a);
        f19141K0 = m4053a("measurement.redaction.e_tag", bool2, bool2, C4840g3.f18855a);
        f19143L0 = m4053a("measurement.redaction.client_ephemeral_aiid_generation", bool2, bool2, C4852h3.f18881a);
    }

    /* renamed from: a */
    public static C4912m3 m4053a(String str, Object obj, Object obj2, AbstractC4900l3 l3Var) {
        C4912m3 m3Var = new C4912m3(str, obj, obj2, l3Var);
        f19158a.add(m3Var);
        return m3Var;
    }

    /* renamed from: b */
    public static Map m4052b(Context context) {
        C3837l5 a = C3837l5.m5995a(context.getContentResolver(), C3957t5.m5687a("com.google.android.gms.measurement"));
        return a == null ? Collections.emptyMap() : a.m5994b();
    }
}
