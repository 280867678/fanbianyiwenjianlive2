package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.alipay.sdk.p113a.C1635b;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.extractor.p185b.DefaultOggSeeker;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.C3140g;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C3460ax;
import com.google.android.gms.internal.measurement.C3477bn;
import com.google.android.gms.internal.measurement.C3670if;
import com.google.android.gms.internal.measurement.C3714jw;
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
public final class C4132o {

    /* renamed from: J */
    public static C3945dp<Long> f23428J;

    /* renamed from: O */
    public static C3945dp<Double> f23433O;

    /* renamed from: a */
    static C4125kf f23445a;

    /* renamed from: aU */
    private static volatile C3985fb f23466aU;
    @VisibleForTesting

    /* renamed from: aV */
    private static Boolean f23467aV;

    /* renamed from: e */
    public static C3945dp<Long> f23499e;

    /* renamed from: n */
    public static C3945dp<Integer> f23508n;

    /* renamed from: p */
    public static C3945dp<Integer> f23510p;

    /* renamed from: q */
    public static C3945dp<Integer> f23511q;

    /* renamed from: s */
    public static C3945dp<Integer> f23513s;

    /* renamed from: x */
    public static C3945dp<Long> f23518x;

    /* renamed from: aS */
    private static List<C3945dp<?>> f23464aS = Collections.synchronizedList(new ArrayList());

    /* renamed from: aT */
    private static Set<C3945dp<?>> f23465aT = Collections.synchronizedSet(new HashSet());

    /* renamed from: b */
    public static C3945dp<Boolean> f23496b = m18351a("measurement.log_androidId_enabled", false, false, C4135r.f23522a);

    /* renamed from: c */
    public static C3945dp<Boolean> f23497c = m18351a("measurement.upload_dsid_enabled", false, false, C4134q.f23521a);

    /* renamed from: d */
    public static C3945dp<String> f23498d = m18351a("measurement.log_tag", "FA", "FA-SVC", C3853ae.f22677a);

    /* renamed from: f */
    public static C3945dp<Long> f23500f = m18351a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, C3877bb.f22702a);

    /* renamed from: g */
    public static C3945dp<Long> f23501g = m18351a("measurement.config.cache_time", 86400000L, 3600000L, C3886bk.f22711a);

    /* renamed from: h */
    public static C3945dp<String> f23502h = m18351a("measurement.config.url_scheme", C1635b.f11118a, C1635b.f11118a, C3899bx.f22724a);

    /* renamed from: i */
    public static C3945dp<String> f23503i = m18351a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", C3910ch.f22741a);

    /* renamed from: j */
    public static C3945dp<Integer> f23504j = m18351a("measurement.upload.max_bundles", 100, 100, C3923cu.f22754a);

    /* renamed from: k */
    public static C3945dp<Integer> f23505k = m18351a("measurement.upload.max_batch_size", 65536, 65536, C3934de.f22774a);

    /* renamed from: l */
    public static C3945dp<Integer> f23506l = m18351a("measurement.upload.max_bundle_size", 65536, 65536, C4137t.f23524a);

    /* renamed from: m */
    public static C3945dp<Integer> f23507m = m18351a("measurement.upload.max_events_per_bundle", 1000, 1000, C4136s.f23523a);

    /* renamed from: o */
    public static C3945dp<Integer> f23509o = m18351a("measurement.upload.max_error_events_per_day", 1000, 1000, C4138u.f23525a);

    /* renamed from: r */
    public static C3945dp<Integer> f23512r = m18351a("measurement.upload.max_realtime_events_per_day", 10, 10, C3849aa.f22673a);

    /* renamed from: t */
    public static C3945dp<String> f23514t = m18351a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", C3851ac.f22675a);

    /* renamed from: u */
    public static C3945dp<Long> f23515u = m18351a("measurement.upload.backoff_period", 43200000L, 43200000L, C3850ab.f22674a);

    /* renamed from: v */
    public static C3945dp<Long> f23516v = m18351a("measurement.upload.window_interval", 3600000L, 3600000L, C3852ad.f22676a);

    /* renamed from: w */
    public static C3945dp<Long> f23517w = m18351a("measurement.upload.interval", 3600000L, 3600000L, C3855ag.f22679a);

    /* renamed from: y */
    public static C3945dp<Long> f23519y = m18351a("measurement.upload.debug_upload_interval", 1000L, 1000L, C3857ai.f22681a);

    /* renamed from: z */
    public static C3945dp<Long> f23520z = m18351a("measurement.upload.minimum_delay", 500L, 500L, C3856ah.f22680a);

    /* renamed from: A */
    public static C3945dp<Long> f23419A = m18351a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, C3859ak.f22683a);

    /* renamed from: B */
    public static C3945dp<Long> f23420B = m18351a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, C3858aj.f22682a);

    /* renamed from: C */
    public static C3945dp<Long> f23421C = m18351a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, C3861am.f22685a);

    /* renamed from: D */
    public static C3945dp<Long> f23422D = m18351a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, C3860al.f22684a);

    /* renamed from: E */
    public static C3945dp<Long> f23423E = m18351a("measurement.upload.retry_time", 1800000L, 1800000L, C3863ao.f22687a);

    /* renamed from: F */
    public static C3945dp<Integer> f23424F = m18351a("measurement.upload.retry_count", 6, 6, C3865aq.f22689a);

    /* renamed from: G */
    public static C3945dp<Long> f23425G = m18351a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, C3864ap.f22688a);

    /* renamed from: H */
    public static C3945dp<Integer> f23426H = m18351a("measurement.lifetimevalue.max_currency_tracked", 4, 4, C3867as.f22691a);

    /* renamed from: I */
    public static C3945dp<Integer> f23427I = m18351a("measurement.audience.filter_result_max_count", 200, 200, C3866ar.f22690a);

    /* renamed from: K */
    public static C3945dp<Boolean> f23429K = m18351a("measurement.test.boolean_flag", false, false, C3868at.f22692a);

    /* renamed from: L */
    public static C3945dp<String> f23430L = m18351a("measurement.test.string_flag", "---", "---", C3871aw.f22695a);

    /* renamed from: M */
    public static C3945dp<Long> f23431M = m18351a("measurement.test.long_flag", -1L, -1L, C3870av.f22694a);

    /* renamed from: N */
    public static C3945dp<Integer> f23432N = m18351a("measurement.test.int_flag", -2, -2, C3873ay.f22697a);

    /* renamed from: P */
    public static C3945dp<Integer> f23434P = m18351a("measurement.experiment.max_ids", 50, 50, C3874az.f22698a);

    /* renamed from: Q */
    public static C3945dp<Boolean> f23435Q = m18351a("measurement.validation.internal_limits_internal_event_params", false, false, C3879bd.f22704a);

    /* renamed from: R */
    public static C3945dp<Boolean> f23436R = m18351a("measurement.reset_analytics.persist_time", true, true, C3878bc.f22703a);

    /* renamed from: S */
    public static C3945dp<Boolean> f23437S = m18351a("measurement.sampling.time_zone_offset_enabled", false, false, C3881bf.f22706a);

    /* renamed from: T */
    public static C3945dp<Boolean> f23438T = m18351a("measurement.referrer.enable_logging_install_referrer_cmp_from_apk", false, false, C3880be.f22705a);

    /* renamed from: U */
    public static C3945dp<Boolean> f23439U = m18351a("measurement.client.sessions.session_id_enabled", true, true, C3883bh.f22708a);

    /* renamed from: V */
    public static C3945dp<Boolean> f23440V = m18351a("measurement.service.sessions.session_number_enabled", true, true, C3882bg.f22707a);

    /* renamed from: W */
    public static C3945dp<Boolean> f23441W = m18351a("measurement.client.sessions.immediate_start_enabled_foreground", true, true, C3885bj.f22710a);

    /* renamed from: X */
    public static C3945dp<Boolean> f23442X = m18351a("measurement.client.sessions.background_sessions_enabled", true, true, C3884bi.f22709a);

    /* renamed from: Y */
    public static C3945dp<Boolean> f23443Y = m18351a("measurement.client.sessions.remove_expired_session_properties_enabled", true, true, C3887bl.f22712a);

    /* renamed from: Z */
    public static C3945dp<Boolean> f23444Z = m18351a("measurement.service.sessions.session_number_backfill_enabled", true, true, C3889bn.f22714a);

    /* renamed from: aa */
    public static C3945dp<Boolean> f23470aa = m18351a("measurement.service.sessions.remove_disabled_session_number", true, true, C3888bm.f22713a);

    /* renamed from: ab */
    public static C3945dp<Boolean> f23471ab = m18351a("measurement.client.sessions.start_session_before_view_screen", true, true, C3891bp.f22716a);

    /* renamed from: ac */
    public static C3945dp<Boolean> f23472ac = m18351a("measurement.client.sessions.check_on_startup", true, true, C3890bo.f22715a);

    /* renamed from: ad */
    public static C3945dp<Boolean> f23473ad = m18351a("measurement.collection.firebase_global_collection_flag_enabled", true, true, C3893br.f22718a);

    /* renamed from: ae */
    public static C3945dp<Boolean> f23474ae = m18351a("measurement.collection.efficient_engagement_reporting_enabled", false, false, C3892bq.f22717a);

    /* renamed from: af */
    public static C3945dp<Boolean> f23475af = m18351a("measurement.collection.redundant_engagement_removal_enabled", false, false, C3895bt.f22720a);

    /* renamed from: ag */
    public static C3945dp<Boolean> f23476ag = m18351a("measurement.personalized_ads_signals_collection_enabled", true, true, C3894bs.f22719a);

    /* renamed from: ah */
    public static C3945dp<Boolean> f23477ah = m18351a("measurement.personalized_ads_property_translation_enabled", true, true, C3897bv.f22722a);

    /* renamed from: ai */
    public static C3945dp<Boolean> f23478ai = m18351a("measurement.collection.init_params_control_enabled", true, true, C3896bu.f22721a);

    /* renamed from: aj */
    public static C3945dp<Boolean> f23479aj = m18351a("measurement.upload.disable_is_uploader", true, true, C3898bw.f22723a);

    /* renamed from: ak */
    public static C3945dp<Boolean> f23480ak = m18351a("measurement.experiment.enable_experiment_reporting", true, true, C3901bz.f22726a);

    /* renamed from: al */
    public static C3945dp<Boolean> f23481al = m18351a("measurement.collection.log_event_and_bundle_v2", true, true, C3900by.f22725a);

    /* renamed from: am */
    public static C3945dp<Boolean> f23482am = m18351a("measurement.quality.checksum", false, false, null);

    /* renamed from: an */
    public static C3945dp<Boolean> f23483an = m18351a("measurement.module.collection.conditionally_omit_admob_app_id", true, true, C3905cc.f22736a);

    /* renamed from: ao */
    public static C3945dp<Boolean> f23484ao = m18351a("measurement.sdk.dynamite.use_dynamite2", false, false, C3903ca.f22732a);

    /* renamed from: ap */
    public static C3945dp<Boolean> f23485ap = m18351a("measurement.sdk.dynamite.allow_remote_dynamite", false, false, C3907ce.f22738a);

    /* renamed from: aq */
    public static C3945dp<Boolean> f23486aq = m18351a("measurement.sdk.collection.validate_param_names_alphabetical", false, false, C3906cd.f22737a);

    /* renamed from: ar */
    public static C3945dp<Boolean> f23487ar = m18351a("measurement.collection.event_safelist", true, true, C3909cg.f22740a);

    /* renamed from: as */
    public static C3945dp<Boolean> f23488as = m18351a("measurement.service.audience.scoped_filters_v27", false, false, C3908cf.f22739a);

    /* renamed from: at */
    public static C3945dp<Boolean> f23489at = m18351a("measurement.service.audience.session_scoped_event_aggregates", false, false, C3911ci.f22742a);

    /* renamed from: au */
    public static C3945dp<Boolean> f23490au = m18351a("measurement.service.audience.session_scoped_user_engagement", false, false, C3913ck.f22744a);

    /* renamed from: av */
    public static C3945dp<Boolean> f23491av = m18351a("measurement.service.audience.scoped_engagement_removal_when_session_expired", true, true, C3912cj.f22743a);

    /* renamed from: aw */
    public static C3945dp<Boolean> f23492aw = m18351a("measurement.client.audience.scoped_engagement_removal_when_session_expired", true, true, C3915cm.f22746a);

    /* renamed from: ax */
    public static C3945dp<Boolean> f23493ax = m18351a("measurement.service.audience.remove_disabled_session_scoped_user_engagement", false, false, C3914cl.f22745a);

    /* renamed from: ay */
    public static C3945dp<Boolean> f23494ay = m18351a("measurement.service.audience.use_bundle_timestamp_for_property_filters", false, false, C3917co.f22748a);

    /* renamed from: az */
    public static C3945dp<Boolean> f23495az = m18351a("measurement.service.audience.not_prepend_timestamps_for_sequence_session_scoped_filters", false, false, C3916cn.f22747a);

    /* renamed from: aW */
    private static C3945dp<Boolean> f23468aW = m18351a("measurement.service.audience.invalidate_config_cache_after_app_unisntall", false, false, C3919cq.f22750a);

    /* renamed from: aA */
    public static C3945dp<Boolean> f23446aA = m18351a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", true, true, C3918cp.f22749a);

    /* renamed from: aB */
    public static C3945dp<Boolean> f23447aB = m18351a("measurement.app_launch.event_ordering_fix", false, false, C3921cs.f22752a);

    /* renamed from: aC */
    public static C3945dp<Boolean> f23448aC = m18351a("measurement.sdk.collection.last_deep_link_referrer", false, false, C3920cr.f22751a);

    /* renamed from: aD */
    public static C3945dp<Boolean> f23449aD = m18351a("measurement.sdk.collection.last_deep_link_referrer_campaign", false, false, C3922ct.f22753a);

    /* renamed from: aE */
    public static C3945dp<Boolean> f23450aE = m18351a("measurement.sdk.collection.last_gclid_from_referrer", false, false, C3925cw.f22756a);

    /* renamed from: aF */
    public static C3945dp<Boolean> f23451aF = m18351a("measurement.sdk.collection.worker_thread_referrer", true, true, C3924cv.f22755a);

    /* renamed from: aG */
    public static C3945dp<Boolean> f23452aG = m18351a("measurement.upload.file_lock_state_check", false, false, C3927cy.f22758a);

    /* renamed from: aH */
    public static C3945dp<Boolean> f23453aH = m18351a("measurement.sampling.calculate_bundle_timestamp_before_sampling", true, true, C3926cx.f22757a);

    /* renamed from: aI */
    public static C3945dp<Boolean> f23454aI = m18351a("measurement.ga.ga_app_id", false, Boolean.valueOf(C3714jw.m19983b()), C3930da.f22770a);

    /* renamed from: aJ */
    public static C3945dp<Boolean> f23455aJ = m18351a("measurement.lifecycle.app_backgrounded_tracking", false, false, C3928cz.f22759a);

    /* renamed from: aK */
    public static C3945dp<Boolean> f23456aK = m18351a("measurement.lifecycle.app_in_background_parameter", false, false, C3933dd.f22773a);

    /* renamed from: aL */
    public static C3945dp<Boolean> f23457aL = m18351a("measurement.integration.disable_firebase_instance_id", false, false, C3931db.f22771a);

    /* renamed from: aM */
    public static C3945dp<Boolean> f23458aM = m18351a("measurement.lifecycle.app_backgrounded_engagement", false, false, C3935df.f22775a);

    /* renamed from: aN */
    public static C3945dp<Boolean> f23459aN = m18351a("measurement.service.fix_gmp_version", false, false, C3937dh.f22777a);

    /* renamed from: aO */
    public static C3945dp<Boolean> f23460aO = m18351a("measurement.collection.service.update_with_analytics_fix", false, false, C3936dg.f22776a);

    /* renamed from: aP */
    public static C3945dp<Boolean> f23461aP = m18351a("measurement.service.disable_install_state_reporting", false, false, C3939dj.f22779a);

    /* renamed from: aQ */
    public static C3945dp<Boolean> f23462aQ = m18351a("measurement.service.use_appinfo_modified", false, false, C3938di.f22778a);

    /* renamed from: aX */
    private static C3945dp<Boolean> f23469aX = m18351a("measurement.upload.dsid_reflection_failure_logging", true, true, C3941dl.f22781a);

    /* renamed from: aR */
    public static C3945dp<Boolean> f23463aR = m18351a("measurement.client.firebase_feature_rollout.v1.enable", true, true, C3940dk.f22780a);

    /* renamed from: a */
    public static Map<String, String> m18355a(Context context) {
        C3460ax a = C3460ax.m20761a(context.getContentResolver(), C3477bn.m20724a("com.google.android.gms.measurement"));
        return a == null ? Collections.emptyMap() : a.m20762a();
    }

    /* renamed from: a */
    public static void m18354a(C3985fb fbVar) {
        f23466aU = fbVar;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m18352a(Exception exc) {
        if (f23466aU != null) {
            Context G_ = f23466aU.mo18272G_();
            if (f23467aV == null) {
                f23467aV = Boolean.valueOf(C3135e.m21778b().mo21775b(G_, C3140g.f21362e) == 0);
            }
            if (f23467aV.booleanValue()) {
                f23466aU.mo18276C_().m19035I_().m19013a("Got Exception on PhenotypeFlag.get on Play device", exc);
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private static <V> C3945dp<V> m18351a(@Nullable String str, @Nullable V v, @Nullable V v2, @Nullable AbstractC3942dm<V> dmVar) {
        C3945dp<V> dpVar = new C3945dp<>(str, v, v2, dmVar);
        f23464aS.add(dpVar);
        return dpVar;
    }

    /* renamed from: a */
    public static void m18353a(C4125kf kfVar) {
        f23445a = kfVar;
    }

    /* renamed from: aT */
    private static boolean m18331aT() {
        if (f23445a != null) {
        }
        return false;
    }

    /* renamed from: aM */
    public static final /* synthetic */ Long m18338aM() {
        long j;
        if (m18331aT()) {
            j = C3670if.m20076q();
        } else {
            j = C3670if.m20090c();
        }
        return Long.valueOf(j);
    }

    /* renamed from: aP */
    public static final /* synthetic */ String m18335aP() {
        return m18331aT() ? C3670if.m20074s() : C3670if.m20089d();
    }

    /* renamed from: aS */
    public static /* synthetic */ List m18332aS() {
        return f23464aS;
    }

    static {
        Long valueOf = Long.valueOf((long) WorkRequest.f10064e);
        f23499e = m18351a("measurement.ad_id_cache_time", valueOf, valueOf, C3862an.f22686a);
        Integer valueOf2 = Integer.valueOf((int) DefaultOggSeeker.f15881b);
        f23508n = m18351a("measurement.upload.max_events_per_day", valueOf2, valueOf2, C4139v.f23526a);
        Integer valueOf3 = Integer.valueOf((int) DefaultLoadControl.f17182b);
        f23510p = m18351a("measurement.upload.max_public_events_per_day", valueOf3, valueOf3, C4141x.f23528a);
        Integer valueOf4 = Integer.valueOf((int) CropImageView.f35066b);
        f23511q = m18351a("measurement.upload.max_conversions_per_day", valueOf4, valueOf4, C4140w.f23527a);
        Integer valueOf5 = Integer.valueOf((int) DefaultOggSeeker.f15881b);
        f23513s = m18351a("measurement.store.max_stored_events_per_app", valueOf5, valueOf5, C4142y.f23529a);
        Long valueOf6 = Long.valueOf((long) WorkRequest.f10064e);
        f23518x = m18351a("measurement.upload.realtime_upload_interval", valueOf6, valueOf6, C3854af.f22678a);
        Long valueOf7 = Long.valueOf((long) DefaultRenderersFactory.f15193a);
        f23428J = m18351a("measurement.service_client.idle_disconnect_millis", valueOf7, valueOf7, C3869au.f22693a);
        Double valueOf8 = Double.valueOf(-3.0d);
        f23433O = m18351a("measurement.test.double_flag", valueOf8, valueOf8, C3872ax.f22696a);
    }
}
