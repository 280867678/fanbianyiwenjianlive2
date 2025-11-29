package com.google.android.gms.measurement.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzco;
import com.google.android.gms.internal.measurement.zzdd;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.server.accounts.VAccountManagerService;
import com.tencent.smtt.sdk.TbsListener;
import de.robv.android.xposed.callbacks.XCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzat {

    /* renamed from: I */
    public static zzem<Integer> f21134I;

    /* renamed from: P */
    public static zzem<Double> f21148P;

    /* renamed from: l */
    public static zzem<Integer> f21189l;

    /* renamed from: n */
    public static zzem<Integer> f21193n;

    /* renamed from: o */
    public static zzem<Integer> f21195o;

    /* renamed from: q */
    public static zzem<Integer> f21199q;

    /* renamed from: s */
    public static zzem<Long> f21203s;

    /* renamed from: a */
    public static List<zzem<?>> f21167a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    public static Set<zzem<?>> f21169b = Collections.synchronizedSet(new HashSet());

    /* renamed from: c */
    public static zzem<Long> f21171c = m22686a("measurement.ad_id_cache_time", 10000L, 10000L, zzas.f21117a);

    /* renamed from: d */
    public static zzem<Long> f21173d = m22686a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, zzav.f21220a);

    /* renamed from: e */
    public static zzem<Long> f21175e = m22686a("measurement.config.cache_time", 86400000L, 3600000L, zzbe.f21232a);

    /* renamed from: f */
    public static zzem<String> f21177f = m22686a("measurement.config.url_scheme", "https", "https", zzbr.f21245a);

    /* renamed from: g */
    public static zzem<String> f21179g = m22686a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", zzca.f21257a);

    /* renamed from: h */
    public static zzem<Integer> f21181h = m22686a("measurement.upload.max_bundles", 100, 100, zzcn.f21270a);

    /* renamed from: i */
    public static zzem<Integer> f21183i = m22686a("measurement.upload.max_batch_size", 65536, 65536, zzcw.f21279a);

    /* renamed from: j */
    public static zzem<Integer> f21185j = m22686a("measurement.upload.max_bundle_size", 65536, 65536, zzdj.f21292a);

    /* renamed from: k */
    public static zzem<Integer> f21187k = m22686a("measurement.upload.max_events_per_bundle", 1000, 1000, zzds.f21301a);

    /* renamed from: m */
    public static zzem<Integer> f21191m = m22686a("measurement.upload.max_error_events_per_day", 1000, 1000, zzau.f21219a);

    /* renamed from: p */
    public static zzem<Integer> f21197p = m22686a("measurement.upload.max_realtime_events_per_day", 10, 10, zzaz.f21224a);

    /* renamed from: r */
    public static zzem<String> f21201r = m22686a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", zzbb.f21229a);

    /* renamed from: t */
    public static zzem<Long> f21205t = m22686a("measurement.upload.window_interval", 3600000L, 3600000L, zzbd.f21231a);

    /* renamed from: u */
    public static zzem<Long> f21207u = m22686a("measurement.upload.interval", 3600000L, 3600000L, zzbc.f21230a);

    /* renamed from: v */
    public static zzem<Long> f21209v = m22686a("measurement.upload.realtime_upload_interval", 10000L, 10000L, zzbf.f21233a);

    /* renamed from: w */
    public static zzem<Long> f21211w = m22686a("measurement.upload.debug_upload_interval", 1000L, 1000L, zzbh.f21235a);

    /* renamed from: x */
    public static zzem<Long> f21213x = m22686a("measurement.upload.minimum_delay", 500L, 500L, zzbg.f21234a);

    /* renamed from: y */
    public static zzem<Long> f21215y = m22686a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, zzbj.f21237a);

    /* renamed from: z */
    public static zzem<Long> f21217z = m22686a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, zzbi.f21236a);

    /* renamed from: A */
    public static zzem<Long> f21118A = m22686a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, zzbl.f21239a);

    /* renamed from: B */
    public static zzem<Long> f21120B = m22686a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, zzbk.f21238a);

    /* renamed from: C */
    public static zzem<Long> f21122C = m22686a("measurement.upload.retry_time", 1800000L, 1800000L, zzbn.f21241a);

    /* renamed from: D */
    public static zzem<Integer> f21124D = m22686a("measurement.upload.retry_count", 6, 6, zzbm.f21240a);

    /* renamed from: E */
    public static zzem<Long> f21126E = m22686a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, zzbp.f21243a);

    /* renamed from: F */
    public static zzem<Integer> f21128F = m22686a("measurement.lifetimevalue.max_currency_tracked", 4, 4, zzbo.f21242a);

    /* renamed from: G */
    public static zzem<Integer> f21130G = m22686a("measurement.audience.filter_result_max_count", 200, 200, zzbq.f21244a);

    /* renamed from: H */
    public static zzem<Integer> f21132H = m22686a("measurement.upload.max_public_user_properties", 25, 25, null);

    /* renamed from: J */
    public static zzem<Integer> f21136J = m22686a("measurement.upload.max_public_event_params", 25, 25, null);

    /* renamed from: K */
    public static zzem<Long> f21138K = m22686a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, zzbt.f21247a);

    /* renamed from: L */
    public static zzem<Boolean> f21140L = m22686a("measurement.test.boolean_flag", false, false, zzbs.f21246a);

    /* renamed from: M */
    public static zzem<String> f21142M = m22686a("measurement.test.string_flag", "---", "---", zzbv.f21249a);

    /* renamed from: N */
    public static zzem<Long> f21144N = m22686a("measurement.test.long_flag", -1L, -1L, zzbu.f21248a);

    /* renamed from: O */
    public static zzem<Integer> f21146O = m22686a("measurement.test.int_flag", -2, -2, zzbx.f21251a);

    /* renamed from: Q */
    public static zzem<Integer> f21150Q = m22686a("measurement.experiment.max_ids", 50, 50, zzbz.f21253a);

    /* renamed from: R */
    public static zzem<Integer> f21152R = m22686a("measurement.max_bundles_per_iteration", 100, 100, zzby.f21252a);

    /* renamed from: S */
    public static zzem<Boolean> f21154S = m22686a("measurement.validation.internal_limits_internal_event_params", false, false, zzcb.f21258a);

    /* renamed from: T */
    public static zzem<Boolean> f21156T = m22686a("measurement.referrer.enable_logging_install_referrer_cmp_from_apk", true, true, zzcd.f21260a);

    /* renamed from: U */
    public static zzem<Boolean> f21158U = m22686a("measurement.collection.firebase_global_collection_flag_enabled", true, true, zzcc.f21259a);

    /* renamed from: V */
    public static zzem<Boolean> f21160V = m22686a("measurement.collection.efficient_engagement_reporting_enabled_2", true, true, zzcf.f21262a);

    /* renamed from: W */
    public static zzem<Boolean> f21162W = m22686a("measurement.collection.redundant_engagement_removal_enabled", false, false, zzce.f21261a);

    /* renamed from: X */
    public static zzem<Boolean> f21164X = m22686a("measurement.client.freeride_engagement_fix", true, true, zzch.f21264a);

    /* renamed from: Y */
    public static zzem<Boolean> f21165Y = m22686a("measurement.collection.log_event_and_bundle_v2", true, true, zzcg.f21263a);

    /* renamed from: Z */
    public static zzem<Boolean> f21166Z = m22686a("measurement.quality.checksum", false, false, null);

    /* renamed from: aa */
    public static zzem<Boolean> f21168aa = m22686a("measurement.sdk.dynamite.allow_remote_dynamite2", false, false, zzcj.f21266a);

    /* renamed from: ba */
    public static zzem<Boolean> f21170ba = m22686a("measurement.sdk.collection.validate_param_names_alphabetical", true, true, zzci.f21265a);

    /* renamed from: ca */
    public static zzem<Boolean> f21172ca = m22686a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false, false, zzcl.f21268a);

    /* renamed from: da */
    public static zzem<Boolean> f21174da = m22686a("measurement.audience.refresh_event_count_filters_timestamp", false, false, zzck.f21267a);

    /* renamed from: ea */
    public static zzem<Boolean> f21176ea = m22686a("measurement.audience.use_bundle_timestamp_for_event_count_filters", false, false, zzcm.f21269a);

    /* renamed from: fa */
    public static zzem<Boolean> f21178fa = m22686a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", true, true, zzcp.f21272a);

    /* renamed from: ga */
    public static zzem<Boolean> f21180ga = m22686a("measurement.sdk.collection.last_deep_link_referrer2", true, true, zzco.f21271a);

    /* renamed from: ha */
    public static zzem<Boolean> f21182ha = m22686a("measurement.sdk.collection.last_deep_link_referrer_campaign2", false, false, zzcr.f21274a);

    /* renamed from: ia */
    public static zzem<Boolean> f21184ia = m22686a("measurement.sdk.collection.last_gclid_from_referrer2", false, false, zzcq.f21273a);

    /* renamed from: ja */
    public static zzem<Boolean> f21186ja = m22686a("measurement.sdk.collection.enable_extend_user_property_size", true, true, zzct.f21276a);

    /* renamed from: ka */
    public static zzem<Boolean> f21188ka = m22686a("measurement.upload.file_lock_state_check", false, false, zzcs.f21275a);

    /* renamed from: la */
    public static zzem<Boolean> f21190la = m22686a("measurement.ga.ga_app_id", false, false, zzcv.f21278a);

    /* renamed from: ma */
    public static zzem<Boolean> f21192ma = m22686a("measurement.lifecycle.app_backgrounded_tracking", true, true, zzcu.f21277a);

    /* renamed from: na */
    public static zzem<Boolean> f21194na = m22686a("measurement.lifecycle.app_in_background_parameter", false, false, zzcx.f21280a);

    /* renamed from: oa */
    public static zzem<Boolean> f21196oa = m22686a("measurement.integration.disable_firebase_instance_id", false, false, zzcz.f21282a);

    /* renamed from: pa */
    public static zzem<Boolean> f21198pa = m22686a("measurement.lifecycle.app_backgrounded_engagement", false, false, zzcy.f21281a);

    /* renamed from: qa */
    public static zzem<Boolean> f21200qa = m22686a("measurement.collection.service.update_with_analytics_fix", false, false, zzdb.f21284a);

    /* renamed from: ra */
    public static zzem<Boolean> f21202ra = m22686a("measurement.service.use_appinfo_modified", false, false, zzda.f21283a);

    /* renamed from: sa */
    public static zzem<Boolean> f21204sa = m22686a("measurement.client.firebase_feature_rollout.v1.enable", true, true, zzdd.f21286a);

    /* renamed from: ta */
    public static zzem<Boolean> f21206ta = m22686a("measurement.client.sessions.check_on_reset_and_enable2", true, true, zzdc.f21285a);

    /* renamed from: ua */
    public static zzem<Boolean> f21208ua = m22686a("measurement.scheduler.task_thread.cleanup_on_exit", false, false, zzdf.f21288a);

    /* renamed from: va */
    public static zzem<Boolean> f21210va = m22686a("measurement.upload.file_truncate_fix", false, false, zzde.f21287a);

    /* renamed from: wa */
    public static zzem<Boolean> f21212wa = m22686a("measurement.sdk.referrer.delayed_install_referrer_api", false, false, zzdh.f21290a);

    /* renamed from: xa */
    public static zzem<Boolean> f21214xa = m22686a("measurement.sdk.screen.disabling_automatic_reporting", true, true, zzdg.f21289a);

    /* renamed from: ya */
    public static zzem<Boolean> f21216ya = m22686a("measurement.sdk.screen.manual_screen_view_logging", true, true, zzdi.f21291a);

    /* renamed from: za */
    public static zzem<Boolean> f21218za = m22686a("measurement.gold.enhanced_ecommerce.format_logs", true, true, zzdl.f21294a);

    /* renamed from: Aa */
    public static zzem<Boolean> f21119Aa = m22686a("measurement.gold.enhanced_ecommerce.nested_param_daily_event_count", true, true, zzdk.f21293a);

    /* renamed from: Ba */
    public static zzem<Boolean> f21121Ba = m22686a("measurement.gold.enhanced_ecommerce.upload_nested_complex_events", true, true, zzdn.f21296a);

    /* renamed from: Ca */
    public static zzem<Boolean> f21123Ca = m22686a("measurement.gold.enhanced_ecommerce.log_nested_complex_events", true, true, zzdm.f21295a);

    /* renamed from: Da */
    public static zzem<Boolean> f21125Da = m22686a("measurement.gold.enhanced_ecommerce.updated_schema.client", true, true, zzdp.f21298a);

    /* renamed from: Ea */
    public static zzem<Boolean> f21127Ea = m22686a("measurement.gold.enhanced_ecommerce.updated_schema.service", true, true, zzdo.f21297a);

    /* renamed from: Fa */
    public static zzem<Boolean> f21129Fa = m22686a("measurement.collection.synthetic_data_mitigation", false, false, zzdr.f21300a);

    /* renamed from: Ga */
    public static zzem<Boolean> f21131Ga = m22686a("measurement.service.configurable_service_limits", true, true, zzdq.f21299a);

    /* renamed from: Ha */
    public static zzem<Boolean> f21133Ha = m22686a("measurement.client.configurable_service_limits", true, true, zzdt.f21302a);

    /* renamed from: Ia */
    public static zzem<Boolean> f21135Ia = m22686a("measurement.androidId.delete_feature", true, true, zzdv.f21304a);

    /* renamed from: Ja */
    public static zzem<Boolean> f21137Ja = m22686a("measurement.client.global_params", true, true, zzdu.f21303a);

    /* renamed from: Ka */
    public static zzem<Boolean> f21139Ka = m22686a("measurement.service.global_params", true, true, zzdx.f21306a);

    /* renamed from: La */
    public static zzem<Boolean> f21141La = m22686a("measurement.service.global_params_in_payload", true, true, zzdw.f21305a);

    /* renamed from: Ma */
    public static zzem<Boolean> f21143Ma = m22686a("measurement.client.string_reader", true, true, zzdz.f21308a);

    /* renamed from: Na */
    public static zzem<Boolean> f21145Na = m22686a("measurement.sdk.attribution.cache", true, true, zzdy.f21307a);

    /* renamed from: Oa */
    public static zzem<Long> f21147Oa = m22686a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, zzeb.f21312a);

    /* renamed from: Pa */
    public static zzem<Boolean> f21149Pa = m22686a("measurement.service.database_return_empty_collection", true, true, zzea.f21311a);

    /* renamed from: Qa */
    public static zzem<Boolean> f21151Qa = m22686a("measurement.service.ssaid_removal", true, true, zzed.f21314a);

    /* renamed from: Ra */
    public static zzem<Boolean> f21153Ra = m22686a("measurement.client.consent_state_v1", false, false, zzec.f21313a);

    /* renamed from: Sa */
    public static zzem<Boolean> f21155Sa = m22686a("measurement.service.consent_state_v1_W33", false, false, zzee.f21315a);

    /* renamed from: Ta */
    public static zzem<Integer> f21157Ta = m22686a("measurement.service.storage_consent_support_version", 203290, 203290, zzeh.f21318a);

    /* renamed from: Ua */
    public static zzem<Boolean> f21159Ua = m22686a("measurement.client.ad_impression.dev", false, false, zzeg.f21317a);

    /* renamed from: Va */
    public static zzem<Boolean> f21161Va = m22686a("measurement.service.ad_impression", false, false, zzej.f21320a);

    /* renamed from: Wa */
    public static zzem<Boolean> f21163Wa = m22686a("measurement.service.separate_public_internal_event_blacklisting", false, false, zzei.f21319a);

    static {
        Integer valueOf = Integer.valueOf((int) VUserHandle.PER_USER_RANGE);
        f21189l = m22686a("measurement.upload.max_events_per_day", valueOf, valueOf, zzef.f21316a);
        Integer valueOf2 = Integer.valueOf((int) VUserHandle.FIRST_SHARED_APPLICATION_GID);
        f21193n = m22686a("measurement.upload.max_public_events_per_day", valueOf2, valueOf2, zzax.f21222a);
        Integer valueOf3 = Integer.valueOf((int) XCallback.PRIORITY_HIGHEST);
        f21195o = m22686a("measurement.upload.max_conversions_per_day", valueOf3, valueOf3, zzaw.f21221a);
        Integer valueOf4 = Integer.valueOf((int) VUserHandle.PER_USER_RANGE);
        f21199q = m22686a("measurement.store.max_stored_events_per_app", valueOf4, valueOf4, zzay.f21223a);
        Long valueOf5 = Long.valueOf((long) VAccountManagerService.CHECK_IN_TIME);
        f21203s = m22686a("measurement.upload.backoff_period", valueOf5, valueOf5, zzba.f21228a);
        Integer valueOf6 = Integer.valueOf((int) TbsListener.ErrorCode.INFO_CODE_MINIQB);
        f21134I = m22686a("measurement.upload.max_event_name_cardinality", valueOf6, valueOf6, null);
        Double valueOf7 = Double.valueOf(-3.0d);
        f21148P = m22686a("measurement.test.double_flag", valueOf7, valueOf7, zzbw.f21250a);
    }

    /* renamed from: a */
    public static Map<String, String> m22687a(Context context) {
        zzco a = zzco.m23950a(context.getContentResolver(), zzdd.m23917a("com.google.android.gms.measurement"));
        return a == null ? Collections.emptyMap() : a.m23951a();
    }

    @VisibleForTesting
    /* renamed from: a */
    public static <V> zzem<V> m22686a(@Nullable String str, @Nullable V v, @Nullable V v2, @Nullable zzek<V> zzekVar) {
        zzem<V> zzemVar = new zzem<>(str, v, v2, zzekVar);
        f21167a.add(zzemVar);
        return zzemVar;
    }
}
