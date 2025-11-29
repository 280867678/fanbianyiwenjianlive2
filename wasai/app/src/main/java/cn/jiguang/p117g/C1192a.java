package cn.jiguang.p117g;

import cn.jiguang.internal.JConstants;

/* renamed from: cn.jiguang.g.a */
/* loaded from: classes.dex */
public class C1192a<T> {

    /* renamed from: a */
    public static String f6134a = "cn.jiguang.sdk.share.profile";

    /* renamed from: b */
    public static String f6135b = "cn.jpush.preferences.v2";

    /* renamed from: c */
    String f6136c;

    /* renamed from: d */
    String f6137d;

    /* renamed from: e */
    T f6138e;

    /* renamed from: f */
    boolean f6139f;

    /* renamed from: g */
    boolean f6140g;

    public C1192a(String str, String str2, T t) {
        this.f6136c = str;
        this.f6137d = str2;
        if (t != null) {
            this.f6138e = t;
            return;
        }
        throw new IllegalArgumentException("default value can not be null");
    }

    /* renamed from: A */
    public static C1192a<Long> m19390A() {
        return new C1192a<>(f6135b, "first_init", 0L);
    }

    /* renamed from: B */
    public static C1192a<Long> m19389B() {
        return new C1192a<>(f6135b, "lbs_delay", 0L);
    }

    /* renamed from: C */
    public static C1192a<Boolean> m19388C() {
        return new C1192a<>(f6135b, "jcore_lbs_enable", true);
    }

    /* renamed from: D */
    public static C1192a<Boolean> m19387D() {
        return new C1192a<>("cn.jpush.android.user.profile", "is_tcp_close", false);
    }

    /* renamed from: E */
    public static C1192a<Integer> m19386E() {
        return new C1192a("cn.jpush.android.user.profile", "jpush_register_code", -1).m19368W();
    }

    /* renamed from: F */
    public static C1192a<String> m19385F() {
        return new C1192a<>(f6135b, "device_config_appkey", "");
    }

    /* renamed from: G */
    public static C1192a<String> m19384G() {
        return new C1192a<>(f6135b, "i_new", "");
    }

    /* renamed from: H */
    public static C1192a<String> m19383H() {
        return new C1192a<>(f6135b, "push_udid", "");
    }

    /* renamed from: I */
    public static C1192a<String> m19382I() {
        return new C1192a<>(f6135b, "last_connection_type", "");
    }

    /* renamed from: J */
    public static C1192a<String> m19381J() {
        return new C1192a(f6135b, "sis_report_history", "").m19367X();
    }

    /* renamed from: K */
    public static C1192a<Long> m19380K() {
        return new C1192a<>("cn.jpush.preferences.v2.rid", "next_rid", -1L);
    }

    /* renamed from: L */
    public static C1192a<Integer> m19379L() {
        return new C1192a<>("cn.jpush.preferences.v2.rid", "seq_id", -1);
    }

    /* renamed from: M */
    public static C1192a<String> m19378M() {
        return new C1192a("cn.jiguang.sdk.address", "ips_in_last_good_sis", "").m19367X();
    }

    /* renamed from: N */
    public static C1192a<String> m19377N() {
        return new C1192a("cn.jiguang.sdk.address", "ssl_ips_in_last_good_sis", "").m19367X();
    }

    /* renamed from: O */
    public static C1192a<Boolean> m19376O() {
        return new C1192a<>("cn.jiguang.sdk.address", "udp_data_report", false);
    }

    /* renamed from: P */
    public static C1192a<Long> m19375P() {
        return new C1192a<>("cn.jiguang.sdk.address", "sis_last_update", 0L);
    }

    /* renamed from: Q */
    public static C1192a<Long> m19374Q() {
        return new C1192a<>("cn.jiguang.sdk.address", "last_sis_report_time", 0L);
    }

    /* renamed from: R */
    public static C1192a<String> m19373R() {
        return new C1192a("cn.jiguang.sdk.address", "default_sis_ips", "").m19367X();
    }

    /* renamed from: S */
    public static C1192a<String> m19372S() {
        return new C1192a("cn.jiguang.sdk.address", "default_conn", "").m19367X();
    }

    /* renamed from: T */
    public static C1192a<String> m19371T() {
        return new C1192a("cn.jiguang.sdk.address", "default_conn_srv", "").m19367X();
    }

    /* renamed from: U */
    public static C1192a<String> m19370U() {
        return (C1192a<T>) new C1192a("cn.jiguang.sdk.address", "tcp_report", "").m19368W().m19367X();
    }

    /* renamed from: V */
    public static C1192a<String> m19369V() {
        return new C1192a<>("PrefsFile", "key", "");
    }

    /* renamed from: W */
    private C1192a<T> m19368W() {
        this.f6139f = true;
        return this;
    }

    /* renamed from: X */
    private C1192a<T> m19367X() {
        this.f6140g = true;
        return this;
    }

    /* renamed from: a */
    public static C1192a<String> m19366a() {
        return new C1192a("cn.jpush.android.user.profile", "devcie_id_generated", "").m19368W();
    }

    /* renamed from: a */
    public static C1192a<String> m19364a(String str) {
        return new C1192a<>("cn.jpush.android.user.profile", "sdk_version_" + str, "");
    }

    /* renamed from: a */
    public static C1192a<String> m19363a(boolean z) {
        return (C1192a<T>) new C1192a("cn.jiguang.sdk.address", z ? "default_https_report" : "default_http_report", "").m19368W().m19367X();
    }

    /* renamed from: b */
    public static C1192a<String> m19362b() {
        return new C1192a("cn.jpush.android.user.profile", "cb_desc", "").m19368W();
    }

    /* renamed from: b */
    public static C1192a<String> m19361b(String str) {
        return new C1192a("cn.jiguang.sdk.address", "dns_" + str, "").m19367X();
    }

    /* renamed from: b */
    public static C1192a<String> m19360b(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("last_good_sis_address");
        sb.append(z ? "_V4" : "_V6");
        return new C1192a("cn.jiguang.sdk.address", sb.toString(), "").m19367X();
    }

    /* renamed from: c */
    public static C1192a<String> m19359c() {
        return new C1192a("cn.jpush.android.user.profile", "dev_mid", "").m19368W();
    }

    /* renamed from: c */
    public static C1192a<Long> m19358c(String str) {
        return new C1192a<>("cn.jiguang.sdk.address", "dns_last_update_" + str, 0L);
    }

    /* renamed from: c */
    public static C1192a<String> m19357c(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("last_good_conn");
        sb.append(z ? "_V4" : "_V6");
        return new C1192a("cn.jiguang.sdk.address", sb.toString(), "").m19367X();
    }

    /* renamed from: d */
    public static C1192a<Long> m19356d() {
        return new C1192a("cn.jpush.android.user.profile", "dev_mid_t", 0L).m19368W();
    }

    /* renamed from: d */
    public static C1192a<String> m19355d(String str) {
        return new C1192a("cn.jiguang.sdk.address", "srv_" + str, "").m19367X();
    }

    /* renamed from: d */
    public static C1192a<String> m19354d(boolean z) {
        return (C1192a<T>) new C1192a("cn.jiguang.sdk.address", z ? "default_https_report" : "default_http_report", "").m19368W().m19367X();
    }

    /* renamed from: e */
    public static C1192a<Boolean> m19353e() {
        return new C1192a<>("cn.jpush.android.user.profile", "upload_crash", true);
    }

    /* renamed from: e */
    public static C1192a<Long> m19352e(String str) {
        return new C1192a<>("cn.jiguang.sdk.address", "srv_last_update_" + str, 0L);
    }

    /* renamed from: f */
    public static C1192a<Long> m19351f() {
        return new C1192a("cn.jiguang.sdk.user.profile", "key_uid", 0L).m19368W();
    }

    /* renamed from: f */
    public static C1192a<String> m19350f(String str) {
        return new C1192a("IpInfos", str, "").m19367X();
    }

    /* renamed from: g */
    public static C1192a<String> m19349g() {
        return new C1192a("cn.jiguang.sdk.user.profile", "key_rid", "").m19368W();
    }

    /* renamed from: g */
    public static C1192a<Integer> m19348g(String str) {
        return new C1192a<>("netinfo", str, 0);
    }

    /* renamed from: h */
    public static C1192a<String> m19347h() {
        return new C1192a("cn.jiguang.sdk.user.profile", "key_pwd", "").m19368W();
    }

    /* renamed from: i */
    public static C1192a<Integer> m19345i() {
        return new C1192a("cn.jiguang.sdk.user.profile", "idc", -1).m19368W();
    }

    /* renamed from: j */
    public static C1192a<Long> m19343j() {
        return new C1192a<>("cn.jiguang.sdk.user.profile", "login_local_time", -1L);
    }

    /* renamed from: k */
    public static C1192a<Long> m19342k() {
        return new C1192a<>("cn.jiguang.sdk.user.profile", "login_server_time", -1L);
    }

    /* renamed from: l */
    public static C1192a<String> m19341l() {
        return new C1192a(f6134a, "key_share_process_uuid", "").m19368W();
    }

    /* renamed from: m */
    public static C1192a<Long> m19340m() {
        return new C1192a(f6134a, "key_share_process_uuid_creattime", -1L).m19368W();
    }

    /* renamed from: n */
    public static C1192a<Integer> m19339n() {
        return new C1192a(f6134a, "sp_state", -1).m19368W();
    }

    /* renamed from: o */
    public static C1192a<String> m19338o() {
        return new C1192a<>("cn.jiguang.sdk.user.set.profile", "option_channel", "");
    }

    /* renamed from: p */
    public static C1192a<String> m19337p() {
        return new C1192a<>("cn.jiguang.sdk.user.set.profile", "analytics_account_id", "");
    }

    /* renamed from: q */
    public static C1192a<Boolean> m19336q() {
        return new C1192a<>("cn.jiguang.sdk.user.set.profile", "is_ups_register", true);
    }

    /* renamed from: r */
    public static C1192a<Long> m19335r() {
        return new C1192a<>("Push_Page_Config", "css", 0L);
    }

    /* renamed from: s */
    public static C1192a<Long> m19334s() {
        return new C1192a<>("Push_Page_Config", "cse", 0L);
    }

    /* renamed from: t */
    public static C1192a<Long> m19333t() {
        return new C1192a<>("Push_Page_Config", "last_pause", -1L);
    }

    /* renamed from: u */
    public static C1192a<String> m19332u() {
        return new C1192a<>("Push_Page_Config", "session_id", "");
    }

    /* renamed from: v */
    public static C1192a<String> m19331v() {
        return new C1192a("cn.jiguang.sdk.report", "report_urls", "").m19367X();
    }

    /* renamed from: w */
    public static C1192a<String> m19330w() {
        return new C1192a("cn.jiguang.sdk.report", "report_sis_urls", "").m19367X();
    }

    /* renamed from: x */
    public static C1192a<Long> m19329x() {
        return new C1192a<>("cn.jiguang.sdk.report", "last_update_report_urls", 0L);
    }

    /* renamed from: y */
    public static C1192a<Long> m19328y() {
        return new C1192a<>("cn.jiguang.sdk.report", "report_urls_ttl_millis", Long.valueOf((long) JConstants.HOUR));
    }

    /* renamed from: z */
    public static C1192a<String> m19327z() {
        return new C1192a(f6135b, "sdk_version", "").m19368W();
    }

    /* renamed from: a */
    public C1192a<T> m19365a(T t) {
        this.f6138e = t;
        return this;
    }

    /* renamed from: h */
    public C1192a<T> m19346h(String str) {
        this.f6136c = str;
        return this;
    }

    /* renamed from: i */
    public C1192a<T> m19344i(String str) {
        this.f6137d = str;
        return this;
    }
}
