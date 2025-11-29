package com.hex.wanshiwu.v2.repository;

import android.net.Uri;
import com.fanchen.imovie.AbstractMovieApplication;
import com.google.gson.Gson;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.v2.util.SharedPreferencesUtil;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.hex.wanshiwu.v2.repository.SPRepo */
/* loaded from: classes2.dex */
public class SPRepo {

    /* renamed from: a */
    public static SPRepo f32269a;

    /* renamed from: b */
    public static SharedPreferencesUtil f32270b;

    /* renamed from: c */
    public static Gson f32271c = new Gson();

    public SPRepo() {
        f32270b = SharedPreferencesUtil.m8905a(AbstractMovieApplication.getApp());
    }

    /* renamed from: S */
    public static SPRepo m9034S() {
        if (f32269a == null) {
            synchronized (SharedPreferencesUtil.class) {
                if (f32269a == null) {
                    f32269a = new SPRepo();
                }
            }
        }
        return f32269a;
    }

    /* renamed from: A */
    public String m9067A() {
        return f32270b.m8902a("sp_key_ni_dong_de_content", "");
    }

    /* renamed from: B */
    public void m9064B(String str) {
        f32270b.m8898b("sp_key_splash_href", str).m8906a();
    }

    /* renamed from: C */
    public void m9062C(String str) {
        f32270b.m8898b("sp_key_splash_img", str).m8906a();
    }

    /* renamed from: D */
    public void m9060D(String str) {
        f32270b.m8898b("sp_temp_pw", str).m8906a();
    }

    /* renamed from: E */
    public String m9059E() {
        return f32270b.m8902a("sp_key_splash_href", "");
    }

    /* renamed from: F */
    public String m9057F() {
        return f32270b.m8902a("sp_key_splash_img", "");
    }

    /* renamed from: G */
    public String m9055G() {
        return f32270b.m8902a("sp_temp_pw", "");
    }

    /* renamed from: H */
    public String m9053H() {
        return f32270b.m8902a("sp_tom_device_id", "");
    }

    /* renamed from: I */
    public String m9051I() {
        return f32270b.m8902a("sp_key_tui_jian_ad_url", "");
    }

    /* renamed from: J */
    public void m9048J(String str) {
        f32270b.m8898b("sp_xiong_mao_unionid", str).m8906a();
    }

    /* renamed from: K */
    public void m9046K(String str) {
        f32270b.m8898b("sp_xiong_mao_unionid_1", str).m8906a();
    }

    /* renamed from: L */
    public void m9044L(String str) {
        f32270b.m8898b("sp_yt_device_id", str).m8906a();
    }

    /* renamed from: M */
    public void m9042M(String str) {
        f32270b.m8898b("sp_yt_device_token", str).m8906a();
    }

    /* renamed from: N */
    public void m9040N(String str) {
        f32270b.m8898b("sp_you_shou_device_id", str).m8906a();
    }

    /* renamed from: O */
    public void m9038O(String str) {
        f32270b.m8898b("sp_zyd_device_id", str).m8906a();
    }

    /* renamed from: P */
    public String m9037P() {
        return f32270b.m8902a("sp_yt_device_token", "");
    }

    /* renamed from: Q */
    public String m9036Q() {
        return f32270b.m8902a("sp_you_shou_device_id", "");
    }

    /* renamed from: R */
    public String m9035R() {
        return f32270b.m8902a("sp_zyd_device_id", "");
    }

    /* renamed from: T */
    public boolean m9033T() {
        return f32270b.m8903a("sp_is_showed_hei_ke_ji_share_tip_dialog", (Boolean) false).booleanValue();
    }

    /* renamed from: U */
    public boolean m9032U() {
        return f32270b.m8903a("sp_key_version_32", (Boolean) true).booleanValue();
    }

    /* renamed from: V */
    public boolean m9031V() {
        return f32270b.m8903a("sp_key_version_38", (Boolean) true).booleanValue();
    }

    /* renamed from: W */
    public boolean m9030W() {
        return !m9051I().isEmpty();
    }

    /* renamed from: X */
    public boolean m9029X() {
        return f32270b.m8903a("sp_key_is_show_splash_ad", (Boolean) true).booleanValue();
    }

    /* renamed from: Y */
    public void m9028Y() {
        f32270b.m8899b("sp_key_version_32", (Boolean) false).m8901b();
    }

    /* renamed from: Z */
    public void m9027Z() {
        f32270b.m8899b("sp_key_version_38", (Boolean) false).m8901b();
    }

    /* renamed from: a */
    public void m9024a(Integer num) {
        f32270b.m8900b("sp_key_count_down_time", num.intValue()).m8906a();
    }

    /* renamed from: aa */
    public void m9020aa() {
        f32270b.m8899b("sp_is_showed_hei_ke_ji_share_tip_dialog", (Boolean) true).m8906a();
    }

    /* renamed from: b */
    public void m9019b() {
        f32270b.m8898b("sp_lsj_device_id", "").m8906a();
        f32270b.m8898b("sp_lsj_token", "").m8906a();
    }

    /* renamed from: c */
    public void m9016c(String str) {
        f32270b.m8898b("sp_key_available_domain", str).m8901b();
    }

    /* renamed from: d */
    public void m9014d(String str) {
        f32270b.m8898b("sp_key_domain_list", str).m8901b();
    }

    /* renamed from: e */
    public String m9013e() {
        return f32270b.m8902a("sp_key_available_domain", SpecificConfig.f28508a);
    }

    /* renamed from: f */
    public String m9011f() {
        return Uri.parse(m9013e()).getHost();
    }

    /* renamed from: g */
    public int m9009g() {
        return Math.max(f32270b.m8904a("sp_key_count_down_time", 3), 3);
    }

    /* renamed from: h */
    public String m9007h() {
        return f32270b.m8902a("sp_key_domain_list", "");
    }

    /* renamed from: i */
    public String m9005i() {
        return f32270b.m8902a("sp_key_expired_time", "");
    }

    /* renamed from: j */
    public void m9002j(@Nullable String str) {
        f32270b.m8898b("sp_key_hei_ke_ji_content", str).m8906a();
    }

    /* renamed from: k */
    public String m9001k() {
        return f32270b.m8902a("sp_key_guan_wang_domain_list", "");
    }

    /* renamed from: l */
    public String m8999l() {
        return f32270b.m8902a("sp_key_hei_ke_ji_banner_ad", "");
    }

    /* renamed from: m */
    public String m8997m() {
        return f32270b.m8902a("sp_key_hei_ke_ji_content", "");
    }

    /* renamed from: n */
    public String m8995n() {
        return f32270b.m8902a("sp_kh_device_id", "");
    }

    /* renamed from: o */
    public String m8993o() {
        return f32270b.m8902a("sp_kh_token", "");
    }

    /* renamed from: p */
    public void m8990p(String str) {
        f32270b.m8898b("sp_lt_token", str).m8906a();
    }

    /* renamed from: q */
    public String m8989q() {
        return f32270b.m8902a("sp_lsj_device_id", "");
    }

    /* renamed from: r */
    public String m8987r() {
        return f32270b.m8902a("sp_lsj_token", "");
    }

    /* renamed from: s */
    public String m8985s() {
        return f32270b.m8902a("sp_lt_token", "");
    }

    /* renamed from: t */
    public String m8983t() {
        return f32270b.m8902a("sp_lai_liao_device_id", "");
    }

    /* renamed from: u */
    public String m8981u() {
        return f32270b.m8902a("sp_md_device_id_v2", "");
    }

    /* renamed from: v */
    public void m8978v(String str) {
        f32270b.m8898b("sp_nana_token", str).m8906a();
    }

    /* renamed from: w */
    public void m8976w(String str) {
        f32270b.m8898b("sp_key_ni_dong_de_ad", str).m8901b();
    }

    /* renamed from: x */
    public void m8974x(@Nullable String str) {
        f32270b.m8898b("sp_key_ni_dong_de_banner_ad", str).m8906a();
    }

    /* renamed from: y */
    public void m8972y(@Nullable String str) {
        f32270b.m8898b("sp_key_ni_dong_de_content", str).m8906a();
    }

    /* renamed from: z */
    public String m8971z() {
        return f32270b.m8902a("sp_key_ni_dong_de_banner_ad", "");
    }

    /* renamed from: A */
    public void m9066A(String str) {
        f32270b.m8898b("sp_smt_device_id", str).m8906a();
    }

    /* renamed from: B */
    public String m9065B() {
        return f32270b.m8902a("sp_ningmeng_device_id", "");
    }

    /* renamed from: C */
    public int m9063C() {
        return f32270b.m8904a("sp_key_reward_time", 30);
    }

    /* renamed from: D */
    public String m9061D() {
        return f32270b.m8902a("sp_smt_device_id", "");
    }

    /* renamed from: E */
    public void m9058E(String str) {
        f32270b.m8898b("sp_tom_device_id", str).m8906a();
    }

    /* renamed from: F */
    public void m9056F(String str) {
        f32270b.m8898b("sp_key_tui_jian_ad_url", str).m8906a();
    }

    /* renamed from: G */
    public void m9054G(String str) {
        f32270b.m8898b("sp_xiang_yao_device_id", str).m8906a();
    }

    /* renamed from: H */
    public void m9052H(String str) {
        f32270b.m8898b("sp_xiong_mao_android_id", str).m8906a();
    }

    /* renamed from: I */
    public void m9050I(String str) {
        f32270b.m8898b("sp_xiong_mao_uuid", str).m8906a();
    }

    /* renamed from: J */
    public String m9049J() {
        return f32270b.m8902a("sp_xiang_yao_device_id", "");
    }

    /* renamed from: K */
    public String m9047K() {
        return f32270b.m8902a("sp_xiong_mao_android_id", "");
    }

    /* renamed from: L */
    public String m9045L() {
        return f32270b.m8902a("sp_xiong_mao_uuid", "");
    }

    /* renamed from: M */
    public String m9043M() {
        return f32270b.m8902a("sp_xiong_mao_unionid", "");
    }

    /* renamed from: N */
    public String m9041N() {
        return f32270b.m8902a("sp_xiong_mao_unionid_1", "");
    }

    /* renamed from: O */
    public String m9039O() {
        return f32270b.m8902a("sp_yt_device_id", "");
    }

    /* renamed from: a */
    public void m9021a(boolean z) {
        f32270b.m8899b("sp_key_is_show_splash_ad", Boolean.valueOf(z)).m8906a();
    }

    /* renamed from: c */
    public String m9017c() {
        return f32270b.m8902a("sp_avf_device_id", "");
    }

    /* renamed from: d */
    public String m9015d() {
        return f32270b.m8902a("sp_avf_token", "");
    }

    /* renamed from: e */
    public void m9012e(String str) {
        f32270b.m8898b("sp_key_expired_time", str).m8901b();
    }

    /* renamed from: g */
    public void m9008g(String str) {
        f32270b.m8898b("sp_key_guan_wang_domain_list", str).m8901b();
    }

    /* renamed from: h */
    public void m9006h(String str) {
        f32270b.m8898b("sp_key_hei_ke_ji_ad", str).m8901b();
    }

    /* renamed from: i */
    public void m9004i(@Nullable String str) {
        f32270b.m8898b("sp_key_hei_ke_ji_banner_ad", str).m8906a();
    }

    /* renamed from: j */
    public String m9003j() {
        return f32270b.m8902a("sp_fg_device_id", "");
    }

    /* renamed from: k */
    public void m9000k(String str) {
        f32270b.m8898b("sp_kh_device_id", str).m8906a();
    }

    /* renamed from: l */
    public void m8998l(String str) {
        f32270b.m8898b("sp_kh_token", str).m8906a();
    }

    /* renamed from: m */
    public void m8996m(String str) {
        f32270b.m8898b("sp_ks_device_id", str).m8906a();
    }

    /* renamed from: n */
    public void m8994n(String str) {
        f32270b.m8898b("sp_lsj_device_id", str).m8906a();
    }

    /* renamed from: o */
    public void m8992o(String str) {
        f32270b.m8898b("sp_lsj_token", str).m8906a();
    }

    /* renamed from: p */
    public String m8991p() {
        return f32270b.m8902a("sp_ks_device_id", "");
    }

    /* renamed from: q */
    public void m8988q(String str) {
        f32270b.m8898b("sp_lai_liao_device_id", str).m8906a();
    }

    /* renamed from: r */
    public void m8986r(String str) {
        f32270b.m8898b("sp_md_device_id_v2", str).m8906a();
    }

    /* renamed from: s */
    public void m8984s(String str) {
        f32270b.m8898b("sp_man_man_lu_device_id", str).m8906a();
    }

    /* renamed from: t */
    public void m8982t(String str) {
        f32270b.m8898b("sp_man_man_lu_token", str).m8906a();
    }

    /* renamed from: u */
    public void m8980u(String str) {
        f32270b.m8898b("sp_mi_mei_device_id", str).m8906a();
    }

    /* renamed from: v */
    public String m8979v() {
        return f32270b.m8902a("sp_man_man_lu_device_id", "");
    }

    /* renamed from: w */
    public String m8977w() {
        return f32270b.m8902a("sp_man_man_lu_token", "");
    }

    /* renamed from: x */
    public String m8975x() {
        return f32270b.m8902a("sp_mi_mei_device_id", "");
    }

    /* renamed from: y */
    public String m8973y() {
        return f32270b.m8902a("sp_nana_token", "");
    }

    /* renamed from: z */
    public void m8970z(String str) {
        f32270b.m8898b("sp_ningmeng_device_id", str).m8906a();
    }

    /* renamed from: a */
    public void m9022a(String str, String str2) {
        f32270b.m8898b(str, str2).m8901b();
    }

    /* renamed from: b */
    public void m9018b(String str) {
        f32270b.m8898b("sp_avf_token", str).m8906a();
    }

    /* renamed from: f */
    public void m9010f(String str) {
        f32270b.m8898b("sp_fg_device_id", str).m8906a();
    }

    /* renamed from: a */
    public void m9025a(int i) {
        f32270b.m8900b("sp_key_reward_time", i).m8906a();
    }

    /* renamed from: a */
    public void m9023a(String str) {
        f32270b.m8898b("sp_avf_device_id", str).m8906a();
    }

    /* renamed from: a */
    public void m9026a() {
        f32270b.m8898b("sp_avf_device_id", "").m8906a();
        f32270b.m8898b("sp_avf_token", "").m8906a();
    }
}
