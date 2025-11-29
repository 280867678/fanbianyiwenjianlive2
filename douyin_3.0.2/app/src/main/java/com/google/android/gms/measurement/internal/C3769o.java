package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.alipay.sdk.p106a.C1423b;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.extractor.p165b.DefaultOggSeeker;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.C2777g;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C3097ax;
import com.google.android.gms.internal.measurement.C3114bn;
import com.google.android.gms.internal.measurement.C3307if;
import com.google.android.gms.internal.measurement.C3351jw;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* renamed from: com.google.android.gms.measurement.internal.o */
/* loaded from: classes.dex */
public final class C3769o {

    /* renamed from: J */
    public static C3582dp<Long> f21402J;

    /* renamed from: O */
    public static C3582dp<Double> f21407O;

    /* renamed from: a */
    static C3762kf f21419a;

    /* renamed from: aU */
    private static volatile C3622fb f21440aU;
    @VisibleForTesting

    /* renamed from: aV */
    private static Boolean f21441aV;

    /* renamed from: e */
    public static C3582dp<Long> f21473e;

    /* renamed from: n */
    public static C3582dp<Integer> f21482n;

    /* renamed from: p */
    public static C3582dp<Integer> f21484p;

    /* renamed from: q */
    public static C3582dp<Integer> f21485q;

    /* renamed from: s */
    public static C3582dp<Integer> f21487s;

    /* renamed from: x */
    public static C3582dp<Long> f21492x;

    /* renamed from: aS */
    private static List<C3582dp<?>> f21438aS = Collections.synchronizedList(new ArrayList());

    /* renamed from: aT */
    private static Set<C3582dp<?>> f21439aT = Collections.synchronizedSet(new HashSet());

    /* renamed from: b */
    public static C3582dp<Boolean> f21470b = m15766a("measurement.log_androidId_enabled", false, false, C3772r.f21496a);

    /* renamed from: c */
    public static C3582dp<Boolean> f21471c = m15766a("measurement.upload_dsid_enabled", false, false, C3771q.f21495a);

    /* renamed from: d */
    public static C3582dp<String> f21472d = m15766a("measurement.log_tag", "FA", "FA-SVC", C3490ae.f20651a);

    /* renamed from: f */
    public static C3582dp<Long> f21474f = m15766a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, C3514bb.f20676a);

    /* renamed from: g */
    public static C3582dp<Long> f21475g = m15766a("measurement.config.cache_time", 86400000L, 3600000L, C3523bk.f20685a);

    /* renamed from: h */
    public static C3582dp<String> f21476h = m15766a("measurement.config.url_scheme", C1423b.f9588a, C1423b.f9588a, C3536bx.f20698a);

    /* renamed from: i */
    public static C3582dp<String> f21477i = m15766a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", C3547ch.f20715a);

    /* renamed from: j */
    public static C3582dp<Integer> f21478j = m15766a("measurement.upload.max_bundles", 100, 100, C3560cu.f20728a);

    /* renamed from: k */
    public static C3582dp<Integer> f21479k = m15766a("measurement.upload.max_batch_size", 65536, 65536, C3571de.f20748a);

    /* renamed from: l */
    public static C3582dp<Integer> f21480l = m15766a("measurement.upload.max_bundle_size", 65536, 65536, C3774t.f21498a);

    /* renamed from: m */
    public static C3582dp<Integer> f21481m = m15766a("measurement.upload.max_events_per_bundle", 1000, 1000, C3773s.f21497a);

    /* renamed from: o */
    public static C3582dp<Integer> f21483o = m15766a("measurement.upload.max_error_events_per_day", 1000, 1000, C3775u.f21499a);

    /* renamed from: r */
    public static C3582dp<Integer> f21486r = m15766a("measurement.upload.max_realtime_events_per_day", 10, 10, C3486aa.f20647a);

    /* renamed from: t */
    public static C3582dp<String> f21488t = m15766a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", C3488ac.f20649a);

    /* renamed from: u */
    public static C3582dp<Long> f21489u = m15766a("measurement.upload.backoff_period", 43200000L, 43200000L, C3487ab.f20648a);

    /* renamed from: v */
    public static C3582dp<Long> f21490v = m15766a("measurement.upload.window_interval", 3600000L, 3600000L, C3489ad.f20650a);

    /* renamed from: w */
    public static C3582dp<Long> f21491w = m15766a("measurement.upload.interval", 3600000L, 3600000L, C3492ag.f20653a);

    /* renamed from: y */
    public static C3582dp<Long> f21493y = m15766a("measurement.upload.debug_upload_interval", 1000L, 1000L, C3494ai.f20655a);

    /* renamed from: z */
    public static C3582dp<Long> f21494z = m15766a("measurement.upload.minimum_delay", 500L, 500L, C3493ah.f20654a);

    /* renamed from: A */
    public static C3582dp<Long> f21393A = m15766a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, C3496ak.f20657a);

    /* renamed from: B */
    public static C3582dp<Long> f21394B = m15766a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, C3495aj.f20656a);

    /* renamed from: C */
    public static C3582dp<Long> f21395C = m15766a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, C3498am.f20659a);

    /* renamed from: D */
    public static C3582dp<Long> f21396D = m15766a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, C3497al.f20658a);

    /* renamed from: E */
    public static C3582dp<Long> f21397E = m15766a("measurement.upload.retry_time", 1800000L, 1800000L, C3500ao.f20661a);

    /* renamed from: F */
    public static C3582dp<Integer> f21398F = m15766a("measurement.upload.retry_count", 6, 6, C3502aq.f20663a);

    /* renamed from: G */
    public static C3582dp<Long> f21399G = m15766a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, C3501ap.f20662a);

    /* renamed from: H */
    public static C3582dp<Integer> f21400H = m15766a("measurement.lifetimevalue.max_currency_tracked", 4, 4, C3504as.f20665a);

    /* renamed from: I */
    public static C3582dp<Integer> f21401I = m15766a("measurement.audience.filter_result_max_count", 200, 200, C3503ar.f20664a);

    /* renamed from: K */
    public static C3582dp<Boolean> f21403K = m15766a("measurement.test.boolean_flag", false, false, C3505at.f20666a);

    /* renamed from: L */
    public static C3582dp<String> f21404L = m15766a("measurement.test.string_flag", "---", "---", C3508aw.f20669a);

    /* renamed from: M */
    public static C3582dp<Long> f21405M = m15766a("measurement.test.long_flag", -1L, -1L, C3507av.f20668a);

    /* renamed from: N */
    public static C3582dp<Integer> f21406N = m15766a("measurement.test.int_flag", -2, -2, C3510ay.f20671a);

    /* renamed from: P */
    public static C3582dp<Integer> f21408P = m15766a("measurement.experiment.max_ids", 50, 50, C3511az.f20672a);

    /* renamed from: Q */
    public static C3582dp<Boolean> f21409Q = m15766a("measurement.validation.internal_limits_internal_event_params", false, false, C3516bd.f20678a);

    /* renamed from: R */
    public static C3582dp<Boolean> f21410R = m15766a("measurement.reset_analytics.persist_time", true, true, C3515bc.f20677a);

    /* renamed from: S */
    public static C3582dp<Boolean> f21411S = m15766a("measurement.sampling.time_zone_offset_enabled", false, false, C3518bf.f20680a);

    /* renamed from: T */
    public static C3582dp<Boolean> f21412T = m15766a("measurement.referrer.enable_logging_install_referrer_cmp_from_apk", false, false, C3517be.f20679a);

    /* renamed from: U */
    public static C3582dp<Boolean> f21413U = m15766a("measurement.client.sessions.session_id_enabled", true, true, C3520bh.f20682a);

    /* renamed from: V */
    public static C3582dp<Boolean> f21414V = m15766a("measurement.service.sessions.session_number_enabled", true, true, C3519bg.f20681a);

    /* renamed from: W */
    public static C3582dp<Boolean> f21415W = m15766a("measurement.client.sessions.immediate_start_enabled_foreground", true, true, C3522bj.f20684a);

    /* renamed from: X */
    public static C3582dp<Boolean> f21416X = m15766a("measurement.client.sessions.background_sessions_enabled", true, true, C3521bi.f20683a);

    /* renamed from: Y */
    public static C3582dp<Boolean> f21417Y = m15766a("measurement.client.sessions.remove_expired_session_properties_enabled", true, true, C3524bl.f20686a);

    /* renamed from: Z */
    public static C3582dp<Boolean> f21418Z = m15766a("measurement.service.sessions.session_number_backfill_enabled", true, true, C3526bn.f20688a);

    /* renamed from: aa */
    public static C3582dp<Boolean> f21444aa = m15766a("measurement.service.sessions.remove_disabled_session_number", true, true, C3525bm.f20687a);

    /* renamed from: ab */
    public static C3582dp<Boolean> f21445ab = m15766a("measurement.client.sessions.start_session_before_view_screen", true, true, C3528bp.f20690a);

    /* renamed from: ac */
    public static C3582dp<Boolean> f21446ac = m15766a("measurement.client.sessions.check_on_startup", true, true, C3527bo.f20689a);

    /* renamed from: ad */
    public static C3582dp<Boolean> f21447ad = m15766a("measurement.collection.firebase_global_collection_flag_enabled", true, true, C3530br.f20692a);

    /* renamed from: ae */
    public static C3582dp<Boolean> f21448ae = m15766a("measurement.collection.efficient_engagement_reporting_enabled", false, false, C3529bq.f20691a);

    /* renamed from: af */
    public static C3582dp<Boolean> f21449af = m15766a("measurement.collection.redundant_engagement_removal_enabled", false, false, C3532bt.f20694a);

    /* renamed from: ag */
    public static C3582dp<Boolean> f21450ag = m15766a("measurement.personalized_ads_signals_collection_enabled", true, true, C3531bs.f20693a);

    /* renamed from: ah */
    public static C3582dp<Boolean> f21451ah = m15766a("measurement.personalized_ads_property_translation_enabled", true, true, C3534bv.f20696a);

    /* renamed from: ai */
    public static C3582dp<Boolean> f21452ai = m15766a("measurement.collection.init_params_control_enabled", true, true, C3533bu.f20695a);

    /* renamed from: aj */
    public static C3582dp<Boolean> f21453aj = m15766a("measurement.upload.disable_is_uploader", true, true, C3535bw.f20697a);

    /* renamed from: ak */
    public static C3582dp<Boolean> f21454ak = m15766a("measurement.experiment.enable_experiment_reporting", true, true, C3538bz.f20700a);

    /* renamed from: al */
    public static C3582dp<Boolean> f21455al = m15766a("measurement.collection.log_event_and_bundle_v2", true, true, C3537by.f20699a);

    /* renamed from: am */
    public static C3582dp<Boolean> f21456am = m15766a("measurement.quality.checksum", false, false, null);

    /* renamed from: an */
    public static C3582dp<Boolean> f21457an = m15766a("measurement.module.collection.conditionally_omit_admob_app_id", true, true, C3542cc.f20710a);

    /* renamed from: ao */
    public static C3582dp<Boolean> f21458ao = m15766a("measurement.sdk.dynamite.use_dynamite2", false, false, C3540ca.f20706a);

    /* renamed from: ap */
    public static C3582dp<Boolean> f21459ap = m15766a("measurement.sdk.dynamite.allow_remote_dynamite", false, false, C3544ce.f20712a);

    /* renamed from: aq */
    public static C3582dp<Boolean> f21460aq = m15766a("measurement.sdk.collection.validate_param_names_alphabetical", false, false, C3543cd.f20711a);

    /* renamed from: ar */
    public static C3582dp<Boolean> f21461ar = m15766a("measurement.collection.event_safelist", true, true, C3546cg.f20714a);

    /* renamed from: as */
    public static C3582dp<Boolean> f21462as = m15766a("measurement.service.audience.scoped_filters_v27", false, false, C3545cf.f20713a);

    /* renamed from: at */
    public static C3582dp<Boolean> f21463at = m15766a("measurement.service.audience.session_scoped_event_aggregates", false, false, C3548ci.f20716a);

    /* renamed from: au */
    public static C3582dp<Boolean> f21464au = m15766a("measurement.service.audience.session_scoped_user_engagement", false, false, C3550ck.f20718a);

    /* renamed from: av */
    public static C3582dp<Boolean> f21465av = m15766a("measurement.service.audience.scoped_engagement_removal_when_session_expired", true, true, C3549cj.f20717a);

    /* renamed from: aw */
    public static C3582dp<Boolean> f21466aw = m15766a("measurement.client.audience.scoped_engagement_removal_when_session_expired", true, true, C3552cm.f20720a);

    /* renamed from: ax */
    public static C3582dp<Boolean> f21467ax = m15766a("measurement.service.audience.remove_disabled_session_scoped_user_engagement", false, false, C3551cl.f20719a);

    /* renamed from: ay */
    public static C3582dp<Boolean> f21468ay = m15766a("measurement.service.audience.use_bundle_timestamp_for_property_filters", false, false, C3554co.f20722a);

    /* renamed from: az */
    public static C3582dp<Boolean> f21469az = m15766a("measurement.service.audience.not_prepend_timestamps_for_sequence_session_scoped_filters", false, false, C3553cn.f20721a);

    /* renamed from: aW */
    private static C3582dp<Boolean> f21442aW = m15766a("measurement.service.audience.invalidate_config_cache_after_app_unisntall", false, false, C3556cq.f20724a);

    /* renamed from: aA */
    public static C3582dp<Boolean> f21420aA = m15766a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", true, true, C3555cp.f20723a);

    /* renamed from: aB */
    public static C3582dp<Boolean> f21421aB = m15766a("measurement.app_launch.event_ordering_fix", false, false, C3558cs.f20726a);

    /* renamed from: aC */
    public static C3582dp<Boolean> f21422aC = m15766a("measurement.sdk.collection.last_deep_link_referrer", false, false, C3557cr.f20725a);

    /* renamed from: aD */
    public static C3582dp<Boolean> f21423aD = m15766a("measurement.sdk.collection.last_deep_link_referrer_campaign", false, false, C3559ct.f20727a);

    /* renamed from: aE */
    public static C3582dp<Boolean> f21424aE = m15766a("measurement.sdk.collection.last_gclid_from_referrer", false, false, C3562cw.f20730a);

    /* renamed from: aF */
    public static C3582dp<Boolean> f21425aF = m15766a("measurement.sdk.collection.worker_thread_referrer", true, true, C3561cv.f20729a);

    /* renamed from: aG */
    public static C3582dp<Boolean> f21426aG = m15766a("measurement.upload.file_lock_state_check", false, false, C3564cy.f20732a);

    /* renamed from: aH */
    public static C3582dp<Boolean> f21427aH = m15766a("measurement.sampling.calculate_bundle_timestamp_before_sampling", true, true, C3563cx.f20731a);

    /* renamed from: aI */
    public static C3582dp<Boolean> f21428aI = m15766a("measurement.ga.ga_app_id", false, Boolean.valueOf(C3351jw.m17398b()), C3567da.f20744a);

    /* renamed from: aJ */
    public static C3582dp<Boolean> f21429aJ = m15766a("measurement.lifecycle.app_backgrounded_tracking", false, false, C3565cz.f20733a);

    /* renamed from: aK */
    public static C3582dp<Boolean> f21430aK = m15766a("measurement.lifecycle.app_in_background_parameter", false, false, C3570dd.f20747a);

    /* renamed from: aL */
    public static C3582dp<Boolean> f21431aL = m15766a("measurement.integration.disable_firebase_instance_id", false, false, C3568db.f20745a);

    /* renamed from: aM */
    public static C3582dp<Boolean> f21432aM = m15766a("measurement.lifecycle.app_backgrounded_engagement", false, false, C3572df.f20749a);

    /* renamed from: aN */
    public static C3582dp<Boolean> f21433aN = m15766a("measurement.service.fix_gmp_version", false, false, C3574dh.f20751a);

    /* renamed from: aO */
    public static C3582dp<Boolean> f21434aO = m15766a("measurement.collection.service.update_with_analytics_fix", false, false, C3573dg.f20750a);

    /* renamed from: aP */
    public static C3582dp<Boolean> f21435aP = m15766a("measurement.service.disable_install_state_reporting", false, false, C3576dj.f20753a);

    /* renamed from: aQ */
    public static C3582dp<Boolean> f21436aQ = m15766a("measurement.service.use_appinfo_modified", false, false, C3575di.f20752a);

    /* renamed from: aX */
    private static C3582dp<Boolean> f21443aX = m15766a("measurement.upload.dsid_reflection_failure_logging", true, true, C3578dl.f20755a);

    /* renamed from: aR */
    public static C3582dp<Boolean> f21437aR = m15766a("measurement.client.firebase_feature_rollout.v1.enable", true, true, C3577dk.f20754a);

    /* renamed from: a */
    public static Map<String, String> m15770a(Context context) {
        C3097ax a = C3097ax.m18176a(context.getContentResolver(), C3114bn.m18139a("com.google.android.gms.measurement"));
        return a == null ? Collections.emptyMap() : a.m18177a();
    }

    /* renamed from: a */
    public static void m15769a(C3622fb fbVar) {
        f21440aU = fbVar;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m15767a(Exception exc) {
        if (f21440aU != null) {
            Context H_ = f21440aU.mo15686H_();
            if (f21441aV == null) {
                f21441aV = Boolean.valueOf(C2772e.m19193b().mo19190b(H_, C2777g.f19336e) == 0);
            }
            if (f21441aV.booleanValue()) {
                f21440aU.mo15690D_().m16450J_().m16428a("Got Exception on PhenotypeFlag.get on Play device", exc);
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private static <V> C3582dp<V> m15766a(@Nullable String str, @Nullable V v, @Nullable V v2, @Nullable AbstractC3579dm<V> dmVar) {
        C3582dp<V> dpVar = new C3582dp<>(str, v, v2, dmVar);
        f21438aS.add(dpVar);
        return dpVar;
    }

    /* renamed from: a */
    public static void m15768a(C3762kf kfVar) {
        f21419a = kfVar;
    }

    /* renamed from: aT */
    private static boolean m15746aT() {
        if (f21419a != null) {
        }
        return false;
    }

    /* renamed from: aM */
    public static final /* synthetic */ Long m15753aM() {
        long j;
        if (m15746aT()) {
            j = C3307if.m17491q();
        } else {
            j = C3307if.m17505c();
        }
        return Long.valueOf(j);
    }

    /* renamed from: aP */
    public static final /* synthetic */ String m15750aP() {
        return m15746aT() ? C3307if.m17489s() : C3307if.m17504d();
    }

    /* renamed from: aS */
    public static /* synthetic */ List m15747aS() {
        return f21438aS;
    }

    static {
        Long valueOf = Long.valueOf((long) WorkRequest.f8541e);
        f21473e = m15766a("measurement.ad_id_cache_time", valueOf, valueOf, C3499an.f20660a);
        Integer valueOf2 = Integer.valueOf((int) DefaultOggSeeker.f13855b);
        f21482n = m15766a("measurement.upload.max_events_per_day", valueOf2, valueOf2, C3776v.f21500a);
        Integer valueOf3 = Integer.valueOf((int) DefaultLoadControl.f15156b);
        f21484p = m15766a("measurement.upload.max_public_events_per_day", valueOf3, valueOf3, C3778x.f21502a);
        Integer valueOf4 = Integer.valueOf((int) CropImageView.f31440b);
        f21485q = m15766a("measurement.upload.max_conversions_per_day", valueOf4, valueOf4, C3777w.f21501a);
        Integer valueOf5 = Integer.valueOf((int) DefaultOggSeeker.f13855b);
        f21487s = m15766a("measurement.store.max_stored_events_per_app", valueOf5, valueOf5, C3779y.f21503a);
        Long valueOf6 = Long.valueOf((long) WorkRequest.f8541e);
        f21492x = m15766a("measurement.upload.realtime_upload_interval", valueOf6, valueOf6, C3491af.f20652a);
        Long valueOf7 = Long.valueOf((long) DefaultRenderersFactory.f13167a);
        f21402J = m15766a("measurement.service_client.idle_disconnect_millis", valueOf7, valueOf7, C3506au.f20667a);
        Double valueOf8 = Double.valueOf(-3.0d);
        f21407O = m15766a("measurement.test.double_flag", valueOf8, valueOf8, C3509ax.f20670a);
    }
}
