package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.C0183;
import java.util.Arrays;

/* renamed from: com.kuaishou.weapon.p0.ʽי  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0145 {

    /* renamed from: ʻʻ  reason: contains not printable characters */
    public static final String f218 = "plc002_soc_s";

    /* renamed from: ʻʼ  reason: contains not printable characters */
    public static final String f219 = "plc001_r_rcl_dv";

    /* renamed from: ʻʽ  reason: contains not printable characters */
    public static final String f220 = "plc001_r_rcl_rcd";

    /* renamed from: ʻʾ  reason: contains not printable characters */
    public static final String f221 = "plc001_r_rcl_li";

    /* renamed from: ʻʿ  reason: contains not printable characters */
    public static final String f222 = "plc001_r_rcl_da";

    /* renamed from: ʻˆ  reason: contains not printable characters */
    public static final String f223 = "plc001_r_rcl_em";

    /* renamed from: ʻˈ  reason: contains not printable characters */
    public static final String f224 = "plc001_r_rcl_vl";

    /* renamed from: ʻˉ  reason: contains not printable characters */
    public static final String f225 = "plc001_r_rcl_vp";

    /* renamed from: ʻˊ  reason: contains not printable characters */
    public static final String f226 = "plc001_r_rcl_sc";

    /* renamed from: ʻˋ  reason: contains not printable characters */
    public static final String f227 = "plc001_r_rcl_mc";

    /* renamed from: ʻˎ  reason: contains not printable characters */
    public static final String f228 = "plc001_r_rcl_ud";

    /* renamed from: ʻˏ  reason: contains not printable characters */
    public static final String f229 = "plc001_r_rcl_xp";

    /* renamed from: ʻˑ  reason: contains not printable characters */
    public static final String f230 = "plc001_c_v";

    /* renamed from: ʻי  reason: contains not printable characters */
    public static final String f231 = "plc001_c_s";

    /* renamed from: ʻـ  reason: contains not printable characters */
    public static final String f232 = "plc001_c_c";

    /* renamed from: ʻٴ  reason: contains not printable characters */
    public static final String f233 = "plc001_c_i";

    /* renamed from: ʻᐧ  reason: contains not printable characters */
    public static final String f234 = "plc001_c_b";

    /* renamed from: ʻᴵ  reason: contains not printable characters */
    public static final String f235 = "plc001_c_ccl_d";

    /* renamed from: ʻᵎ  reason: contains not printable characters */
    public static final String f236 = "plc001_c_ccl_ie";

    /* renamed from: ʻᵔ  reason: contains not printable characters */
    public static final String f237 = "plc001_c_ccl_is";

    /* renamed from: ʻᵢ  reason: contains not printable characters */
    public static final String f238 = "plc001_c_ccl_ic";

    /* renamed from: ʻⁱ  reason: contains not printable characters */
    public static final String f239 = "plc001_c_ccl_mc";

    /* renamed from: ʻﹳ  reason: contains not printable characters */
    public static final String f240 = "plc001_c_ccl_btm";

    /* renamed from: ʻﹶ  reason: contains not printable characters */
    public static final String f241 = "plc001_c_ccl_wi";

    /* renamed from: ʻﾞ  reason: contains not printable characters */
    public static final String f242 = "plc001_c_ccl_ll";

    /* renamed from: ʼʻ  reason: contains not printable characters */
    public static final String f243 = "plc001_b_v";

    /* renamed from: ʼʼ  reason: contains not printable characters */
    public static final String f244 = "plc002_soc_c";

    /* renamed from: ʼʽ  reason: contains not printable characters */
    public static final String f245 = "plc001_b_s";

    /* renamed from: ʼʾ  reason: contains not printable characters */
    public static final String f246 = "plc001_b_c";

    /* renamed from: ʼʿ  reason: contains not printable characters */
    public static final String f247 = "plc001_b_i";

    /* renamed from: ʼˆ  reason: contains not printable characters */
    public static final String f248 = "plc001_b_bcl_d";

    /* renamed from: ʼˈ  reason: contains not printable characters */
    public static final String f249 = "plc001_b_bcl_r";

    /* renamed from: ʼˉ  reason: contains not printable characters */
    public static final String f250 = "plc001_b_bcl_c";

    /* renamed from: ʼˊ  reason: contains not printable characters */
    public static final String f251 = "plc001_b_bcl_n";

    /* renamed from: ʼˋ  reason: contains not printable characters */
    public static final String f252 = "plc001_b_bcl_s";

    /* renamed from: ʼˎ  reason: contains not printable characters */
    public static final String f253 = "plc001_b_bcl_w";

    /* renamed from: ʼˏ  reason: contains not printable characters */
    public static final String f254 = "plc001_b_bcl_u";

    /* renamed from: ʼˑ  reason: contains not printable characters */
    public static final String f255 = "plc001_b_bcl_a";

    /* renamed from: ʼי  reason: contains not printable characters */
    public static final String f256 = "plc001_b_bcl_l";

    /* renamed from: ʼـ  reason: contains not printable characters */
    public static final String f257 = "plc001_b_bcl_ie";

    /* renamed from: ʼٴ  reason: contains not printable characters */
    public static final String f258 = "plc001_b_bcl_is";

    /* renamed from: ʼᐧ  reason: contains not printable characters */
    public static final String f259 = "plc001_b_bcl_ic";

    /* renamed from: ʼᴵ  reason: contains not printable characters */
    public static final String f260 = "plc001_b_bcl_btm";

    /* renamed from: ʼᵎ  reason: contains not printable characters */
    public static final String f261 = "plc001_b_bcl_mc";

    /* renamed from: ʼᵔ  reason: contains not printable characters */
    public static final String f262 = "plc001_b_bcl_rp";

    /* renamed from: ʼᵢ  reason: contains not printable characters */
    public static final String f263 = "plc001_b_bcl_tc";

    /* renamed from: ʼⁱ  reason: contains not printable characters */
    public static final String f264 = "plc001_b_bcl_il";

    /* renamed from: ʼﹳ  reason: contains not printable characters */
    public static final String f265 = "plc001_b_bcl_line";

    /* renamed from: ʼﹶ  reason: contains not printable characters */
    public static final String f266 = "plc001_lps_t_p0";

    /* renamed from: ʼﾞ  reason: contains not printable characters */
    public static final String f267 = "act_a1_1_upl_time";

    /* renamed from: ʽʻ  reason: contains not printable characters */
    public static final String f268 = "apl_a1_1_upl_time";

    /* renamed from: ʽʼ  reason: contains not printable characters */
    public static final String f269 = "es_a1_1_upl_time";

    /* renamed from: ʽʽ  reason: contains not printable characters */
    public static final String f270 = "plc002_soc_sna_s";

    /* renamed from: ʽʾ  reason: contains not printable characters */
    public static final String f271 = "a1_1_upl_time";

    /* renamed from: ʽʿ  reason: contains not printable characters */
    public static final String f272 = "fp_a1_1_upl_time";

    /* renamed from: ʽˆ  reason: contains not printable characters */
    public static final String f273 = "cpgc_a1_1_upl_time";

    /* renamed from: ʽˈ  reason: contains not printable characters */
    public static final String f274 = "soc_a1_1_upl_time";

    /* renamed from: ʽˉ  reason: contains not printable characters */
    public static final String f275 = "a1_1_f_upl";

    /* renamed from: ʽˊ  reason: contains not printable characters */
    public static final String f276 = "a1_l_p_i_t";

    /* renamed from: ʽˋ  reason: contains not printable characters */
    public static final String f277 = "a1_l_p_i_s";

    /* renamed from: ʽˎ  reason: contains not printable characters */
    public static final String f278 = "l_p_i_s";

    /* renamed from: ʽˏ  reason: contains not printable characters */
    public static final String f279 = "l_p_l_s";

    /* renamed from: ʽˑ  reason: contains not printable characters */
    public static final String f280 = "wp_ks_uuid";

    /* renamed from: ʽי  reason: contains not printable characters */
    public static final String f281 = "wp_ks_td";

    /* renamed from: ʽـ  reason: contains not printable characters */
    public static final String f282 = "wp_ks_con";

    /* renamed from: ʽٴ  reason: contains not printable characters */
    public static final String f283 = "plc001_ac_a";

    /* renamed from: ʽᐧ  reason: contains not printable characters */
    public static final String f284 = "plc001_ac_r";

    /* renamed from: ʽᴵ  reason: contains not printable characters */
    public static C0145 f285 = null;

    /* renamed from: ʾ  reason: contains not printable characters */
    public static final String f286 = "a1_p_s_p_s";

    /* renamed from: ʾʾ  reason: contains not printable characters */
    public static final String f287 = "plc002_pp_v";

    /* renamed from: ʿ  reason: contains not printable characters */
    public static final String f288 = "a1_p_s_p_s_c_b";

    /* renamed from: ʿʿ  reason: contains not printable characters */
    public static final String f289 = "plc002_soc_i";

    /* renamed from: ˆ  reason: contains not printable characters */
    public static final String f290 = "plc001_pd_ptii_pi";

    /* renamed from: ˆˆ  reason: contains not printable characters */
    public static final String f291 = "plc002_pp_c";

    /* renamed from: ˈ  reason: contains not printable characters */
    public static final String f292 = "plc001_t_d";

    /* renamed from: ˈˈ  reason: contains not printable characters */
    public static final String f293 = "plc002_pp_pcl_gc";

    /* renamed from: ˉ  reason: contains not printable characters */
    public static final String f294 = "re_po_rt";

    /* renamed from: ˉˉ  reason: contains not printable characters */
    public static final String f295 = "plc002_pp_i";

    /* renamed from: ˊ  reason: contains not printable characters */
    public static final String f296 = "plc001_lss_v_s";

    /* renamed from: ˊˊ  reason: contains not printable characters */
    public static final String f297 = "plc002_pp_pcl_pke";

    /* renamed from: ˋ  reason: contains not printable characters */
    public static final String f298 = "plc001_v";

    /* renamed from: ˋˋ  reason: contains not printable characters */
    public static final String f299 = "plc002_pp_pcl_cp";

    /* renamed from: ˎ  reason: contains not printable characters */
    public static final String f300 = "plc001_b_pti";

    /* renamed from: ˎˎ  reason: contains not printable characters */
    public static final String f301 = "plc002_pp_pcl_pam";

    /* renamed from: ˏ  reason: contains not printable characters */
    public static final String f302 = "plc001_p_i";

    /* renamed from: ˏˏ  reason: contains not printable characters */
    public static final String f303 = "plc002_pp_pcl_pds";

    /* renamed from: ˑ  reason: contains not printable characters */
    public static final String f304 = "plc001_scc";

    /* renamed from: ˑˑ  reason: contains not printable characters */
    public static final String f305 = "plc001_r_v";

    /* renamed from: י  reason: contains not printable characters */
    public static final String f306 = "plc001_scc_e";

    /* renamed from: יי  reason: contains not printable characters */
    public static final String f307 = "plc001_r_c";

    /* renamed from: ـ  reason: contains not printable characters */
    public static final String f308 = "plc001_al_v";

    /* renamed from: ــ  reason: contains not printable characters */
    public static final String f309 = "plc002_pp_s";

    /* renamed from: ٴ  reason: contains not printable characters */
    public static final String f310 = "plc001_al_s";

    /* renamed from: ٴٴ  reason: contains not printable characters */
    public static final String f311 = "plc001_r_rcl_fr";

    /* renamed from: ᐧ  reason: contains not printable characters */
    public static final String f312 = "plc001_al_i";

    /* renamed from: ᐧᐧ  reason: contains not printable characters */
    public static final String f313 = "plc001_act_i";

    /* renamed from: ᴵ  reason: contains not printable characters */
    public static final String f314 = "plc001_al_b";

    /* renamed from: ᴵᴵ  reason: contains not printable characters */
    public static final String f315 = "plc002_soc_v";

    /* renamed from: ᵎ  reason: contains not printable characters */
    public static final String f316 = "plc001_al_m";

    /* renamed from: ᵎᵎ  reason: contains not printable characters */
    public static final String f317 = "plc001_r_i";

    /* renamed from: ᵔ  reason: contains not printable characters */
    public static final String f318 = "plc001_a_aor";

    /* renamed from: ᵔᵔ  reason: contains not printable characters */
    public static final String f319 = "plc001_r_s";

    /* renamed from: ᵢ  reason: contains not printable characters */
    public static final String f320 = "plc001_f_dir";

    /* renamed from: ᵢᵢ  reason: contains not printable characters */
    public static final String f321 = "plc001_r_o";

    /* renamed from: ⁱ  reason: contains not printable characters */
    public static final String f322 = "plc001_f_is";

    /* renamed from: ⁱⁱ  reason: contains not printable characters */
    public static final String f323 = "plc001_r_b";

    /* renamed from: ﹳ  reason: contains not printable characters */
    public static final String f324 = "plc001_f_ii";

    /* renamed from: ﹳﹳ  reason: contains not printable characters */
    public static final String f325 = "plc001_r_rcl_re";

    /* renamed from: ﹶ  reason: contains not printable characters */
    public static final String f326 = "plc001_f_act";

    /* renamed from: ﹶﹶ  reason: contains not printable characters */
    public static final String f327 = "plc001_r_rcl_hk";

    /* renamed from: ﾞ  reason: contains not printable characters */
    public static final String f328 = "plc001_act_v";

    /* renamed from: ﾞﾞ  reason: contains not printable characters */
    public static final String f329 = "plc001_act_s";

    /* renamed from: ʻ  reason: contains not printable characters */
    public SharedPreferences f330;

    /* renamed from: ʼ  reason: contains not printable characters */
    public SharedPreferences.Editor f331;

    /* renamed from: ʽ  reason: contains not printable characters */
    public Context f332;

    public C0145(Context context) {
        try {
            this.f332 = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences(f294, 4);
            this.f330 = sharedPreferences;
            this.f331 = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static synchronized C0145 m1703(Context context) {
        C0145 c0145;
        synchronized (C0145.class) {
            if (f285 == null) {
                synchronized (C0145.class) {
                    if (f285 == null) {
                        f285 = new C0145(context);
                    }
                }
            }
            c0145 = f285;
        }
        return c0145;
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public static C0145 m1704() {
        return f285;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m1705(String str) {
        try {
            return this.f330.getInt(str, 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m1706(String str, int i) {
        try {
            return this.f330.getInt(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public long m1707(String str, long j) {
        return this.f330.getLong(str, j);
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1708() {
        return this.f330.getString(f282, "");
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1709(String str, String str2) {
        return this.f330.getString(str, str2);
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1710(String str, String str2, boolean z) {
        String m1709 = m1709(str, "");
        return !TextUtils.isEmpty(m1709) ? z ? C0217.m2290(m1709, 2) : m1709 : str2;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1711(long j) {
        this.f331.putLong(f276, j);
        this.f331.apply();
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1712(Context context) {
        this.f332 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1713(String str, int i, boolean z) {
        this.f331.putInt(str, i);
        if (z) {
            this.f331.apply();
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1714(String str, C0183 c0183) {
        if (c0183 != null) {
            try {
                String m1735 = m1735(f298);
                m1731(f300, c0183.m1944());
                m1731(f318, c0183.m1913());
                m1727(f320, c0183.m1942());
                m1731(f326, c0183.m1919());
                m1731(f304, c0183.m1958());
                try {
                    m1727(f322, c0183.m1952());
                    m1731(f324, c0183.m1951());
                    String m17352 = m1735(f322);
                    if (!TextUtils.isEmpty(m17352)) {
                        WeaponHI.isList = Arrays.asList(m17352.split("\\|"));
                        WeaponHI.ii = m1716(f324, 5);
                    }
                } catch (Exception unused) {
                }
                m1711(System.currentTimeMillis());
                String m1945 = c0183.m1945();
                if (TextUtils.isEmpty(m1735) || m1735.compareTo(m1945) < 0) {
                    m1728(f298, c0183.m1945(), false);
                    String m17353 = m1735(f308);
                    if (TextUtils.isEmpty(m17353) || m17353.compareTo(c0183.m1925()) < 0) {
                        m1728(f308, c0183.m1925(), false);
                        if (c0183.m1901() != null) {
                            m1713(f310, c0183.m1901().m1967(), false);
                            m1713(f312, c0183.m1901().m1963(), false);
                            m1713(f314, c0183.m1901().m1959(), false);
                            m1713(f316, c0183.m1901().m1965(), false);
                        }
                    }
                    String m17354 = m1735(f305);
                    if (TextUtils.isEmpty(m17354) || m17354.compareTo(c0183.m1957()) < 0) {
                        m1728(f305, c0183.m1957(), false);
                        if (c0183.m1956() != null) {
                            m1713(f319, c0183.m1956().m2086(), false);
                            m1713(f307, c0183.m1956().m2078(), false);
                            m1713(f317, c0183.m1956().m2082(), false);
                            m1713(f321, c0183.m1956().m2084(), false);
                            m1713(f323, c0183.m1956().m2075(), false);
                            C0183.C0193.C0194 m2080 = c0183.m1956().m2080();
                            if (m2080 != null) {
                                m1713(f220, m2080.m2101(), false);
                                m1713(f221, m2080.m2097(), false);
                                m1713(f222, m2080.m2087(), false);
                                m1713(f219, m2080.m2089(), false);
                                m1713(f223, m2080.m2091(), false);
                                m1713(f325, m2080.m2103(), false);
                                m1713(f311, m2080.m2093(), false);
                                m1713(f327, m2080.m2095(), false);
                                m1713(f224, m2080.m2109(), false);
                                m1725(f225, m2080.m2111());
                                m1725(f228, m2080.m2107());
                                m1725(f229, m2080.m2113());
                                m1725(f226, m2080.m2105());
                                m1725(f227, m2080.m2099());
                            }
                        }
                    }
                    String m17355 = m1735(f243);
                    if (TextUtils.isEmpty(m17355) || m17355.compareTo(c0183.m1934()) < 0) {
                        m1728(f243, c0183.m1934(), false);
                        if (c0183.m1928() != null) {
                            m1713(f245, c0183.m1928().m1982(), false);
                            m1713(f246, c0183.m1928().m1975(), false);
                            m1713(f247, c0183.m1928().m1980(), false);
                            C0183.C0186.C0187 m1978 = c0183.m1928().m1978();
                            if (m1978 != null) {
                                m1713(f248, m1978.m1989(), false);
                                m1713(f249, m1978.m2007(), false);
                                m1713(f250, m1978.m1987(), false);
                                m1713(f251, m1978.m2003(), false);
                                m1713(f253, m1978.m2017(), false);
                                m1713(f252, m1978.m2011(), false);
                                m1713(f254, m1978.m2015(), false);
                                m1713(f255, m1978.m1983(), false);
                                m1713(f256, m1978.m1999(), false);
                                m1713(f257, m1978.m1993(), false);
                                m1713(f258, m1978.m1997(), false);
                                m1713(f259, m1978.m1991(), false);
                                m1713(f260, m1978.m1985(), false);
                                m1713(f261, m1978.m2001(), false);
                                m1713(f262, m1978.m2009(), false);
                                m1713(f263, m1978.m2013(), false);
                                m1713(f264, m1978.m1995(), false);
                                m1713(f265, m1978.m2005(), false);
                            }
                        }
                    }
                    String m17356 = m1735(f230);
                    if (TextUtils.isEmpty(m17356) || m17356.compareTo(c0183.m1940()) < 0) {
                        m1728(f230, c0183.m1940(), false);
                        if (c0183.m1938() != null) {
                            m1713(f231, c0183.m1938().m2028(), false);
                            m1713(f232, c0183.m1938().m2022(), false);
                            m1713(f233, c0183.m1938().m2026(), false);
                            m1713(f234, c0183.m1938().m2019(), false);
                            C0183.C0188.C0189 m2024 = c0183.m1938().m2024();
                            if (m2024 != null) {
                                m1713(f235, m2024.m2031(), false);
                                m1713(f236, m2024.m2035(), false);
                                m1713(f237, m2024.m2037(), false);
                                m1713(f238, m2024.m2033(), false);
                                m1713(f239, m2024.m2039(), false);
                                m1713(f240, m2024.m2029(), false);
                                m1713(f241, m2024.m2043(), false);
                                m1713(f242, m2024.m2041(), false);
                            }
                        }
                    }
                    String m17357 = m1735(f287);
                    if (TextUtils.isEmpty(m17357) || m17357.compareTo(c0183.m1955()) < 0) {
                        m1728(f287, c0183.m1955(), false);
                        if (c0183.m1954() != null) {
                            C0183.C0191 m1954 = c0183.m1954();
                            m1713(f309, m1954.m2064(), false);
                            m1713(f291, m1954.m2057(), false);
                            m1713(f295, m1954.m2062(), false);
                            C0183.C0191.C0192 m2060 = m1954.m2060();
                            if (m2060 != null) {
                                m1713(f299, m2060.m2065(), false);
                                m1713(f293, m2060.m2067(), false);
                                m1713(f303, m2060.m2071(), false);
                                m1713(f297, m2060.m2073(), false);
                                m1713(f301, m2060.m2069(), false);
                            }
                        }
                    }
                    String m17358 = m1735(f315);
                    if (TextUtils.isEmpty(m17358) || m17358.compareTo(c0183.m1950()) < 0) {
                        m1728(f315, c0183.m1950(), false);
                        if (c0183.m1948() != null) {
                            m1713(f218, c0183.m1948().m2121(), false);
                            m1713(f244, c0183.m1948().m2117(), false);
                            m1713(f289, c0183.m1948().m2119(), false);
                            m1713(f270, c0183.m1948().m2115(), false);
                        }
                    }
                    String m17359 = m1735(f328);
                    if (TextUtils.isEmpty(m17359) || m17359.compareTo(c0183.m1922()) < 0) {
                        m1728(f328, c0183.m1922(), false);
                        if (c0183.m1916() != null) {
                            m1713(f329, c0183.m1916().m1973(), false);
                            m1713(f313, c0183.m1916().m1971(), false);
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        try {
            this.f331.apply();
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1715(String str, Boolean bool) {
        this.f331.putBoolean(str, bool.booleanValue());
        this.f331.apply();
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public int m1716(String str, int i) {
        try {
            return this.f330.getInt(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public Context m1717() {
        return this.f332;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1718(long j) {
        this.f331.putLong(f271, j);
        this.f331.apply();
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1719(String str, long j) {
        this.f331.putLong(str, j);
        this.f331.apply();
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1720(String str, String str2) {
        try {
            this.f331.putString(str, str2);
            this.f331.apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1721(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str2)) {
            if (z) {
                str2 = C0217.m2293(str2.getBytes(), 2);
            }
            this.f331.putString(str, str2);
            this.f331.apply();
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public boolean m1722(String str) {
        return this.f330.getBoolean(str, false);
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public int m1723(String str) {
        try {
            return this.f330.getInt(str, 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public long m1724() {
        return this.f330.getLong(f276, 0L);
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public void m1725(String str, int i) {
        this.f331.putInt(str, i);
        this.f331.apply();
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public void m1726(String str, long j) {
        this.f331.putLong(str, j);
        this.f331.apply();
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public void m1727(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            this.f331.putString(str, str2);
            this.f331.apply();
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public void m1728(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str2)) {
            this.f331.putString(str, str2);
            if (!z) {
                return;
            }
            this.f331.apply();
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public long m1729() {
        return this.f330.getLong(f271, 0L);
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public long m1730(String str) {
        return this.f330.getLong(str, 0L);
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public void m1731(String str, int i) {
        this.f331.putInt(str, i);
        this.f331.apply();
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public long m1732(String str) {
        return this.f330.getLong(str, 0L);
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public String m1733() {
        return this.f330.getString(f281, "");
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public String m1734() {
        return this.f330.getString(f280, "");
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public String m1735(String str) {
        return this.f330.getString(str, "");
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public void m1736(String str) {
        this.f331.putString(f282, str);
        this.f331.commit();
    }

    /* renamed from: ˉ  reason: contains not printable characters */
    public void m1737(String str) {
        this.f331.putString(f281, str);
        this.f331.apply();
    }

    /* renamed from: ˊ  reason: contains not printable characters */
    public void m1738(String str) {
        this.f331.putString(f280, str);
        this.f331.commit();
    }
}
