package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import com.kwad.sdk.c.b;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼˎ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0101 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f72;

    public C0101(Context context) {
        this.f72 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1559(String str) {
        JSONObject m1560;
        try {
            JSONObject m1567 = new C0104(str, C0102.f82).m1567(this.f72);
            if (m1567 == null || (m1560 = m1560()) == null) {
                return null;
            }
            m1567.put("module_section", m1560);
            return m1567.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1560() {
        String str;
        String str2;
        JSONObject m2319;
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            C0145 m1703 = C0145.m1703(this.f72);
            boolean m1722 = m1703.m1722("a1_p_s_p_s");
            boolean m17222 = m1703.m1722("a1_p_s_p_s_c_b");
            C0145 m17032 = C0145.m1703(this.f72);
            if (m17032.m1706(C0145.f309, 1) == 1) {
                long currentTimeMillis = System.currentTimeMillis();
                if (m17032.m1706(C0145.f299, 1) == 1 && Engine.loadSuccess) {
                    C0063 c0063 = new C0063(this.f72);
                    jSONObject.put("0", c0063.m1395("0"));
                    jSONObject.put("1", c0063.m1395("1"));
                    jSONObject.put("2", c0063.m1395("2"));
                    jSONObject.put("3", c0063.m1395("3"));
                    jSONObject.put("4", c0063.m1395("4"));
                    jSONObject.put("5", c0063.m1395("5"));
                    jSONObject.put("6", c0063.m1395("6"));
                    jSONObject.put("7", c0063.m1395("7"));
                    jSONObject.put("8", c0063.m1395("8"));
                    jSONObject.put("9", c0063.m1395("9"));
                    jSONObject.put("10", c0063.m1395("10"));
                    jSONObject.put("11", c0063.m1395("11"));
                    jSONObject.put("12", c0063.m1395("12"));
                    jSONObject.put("13", c0063.m1395("13"));
                    jSONObject.put("14", c0063.m1395("14"));
                    jSONObject.put("15", c0063.m1395("15"));
                    jSONObject.put("16", c0063.m1395("16"));
                    jSONObject.put("17", c0063.m1395("17"));
                    jSONObject.put("18", c0063.m1395("18"));
                    jSONObject.put("19", c0063.m1395("19"));
                    jSONObject.put("20", c0063.m1395("20"));
                    jSONObject.put("21", c0063.m1395("21"));
                    jSONObject.put("22", c0063.m1395("22"));
                    jSONObject.put("23", c0063.m1395("23"));
                    jSONObject.put("24", c0063.m1395("24"));
                    jSONObject.put("25", c0063.m1395("25"));
                    jSONObject.put("26", c0063.m1395("26"));
                    jSONObject.put("27", c0063.m1395("27"));
                    jSONObject.put("28", c0063.m1395("28"));
                    jSONObject.put("29", c0063.m1395("29"));
                    jSONObject.put("30", c0063.m1395("30"));
                    jSONObject.put("31", c0063.m1395("31"));
                    jSONObject.put("32", c0063.m1395("32"));
                    jSONObject.put("33", c0063.m1395("33"));
                    jSONObject.put("34", c0063.m1395("34"));
                    jSONObject.put("35", c0063.m1395("35"));
                    jSONObject.put("36", c0063.m1395("36"));
                    jSONObject.put("37", c0063.m1395("37"));
                    jSONObject.put("38", c0063.m1395("38"));
                    jSONObject.put("39", c0063.m1395("39"));
                    jSONObject.put("40", c0063.m1395("40"));
                    jSONObject.put("41", c0063.m1395("41"));
                    jSONObject.put("42", c0063.m1395("42"));
                    jSONObject.put("43", c0063.m1396("43"));
                    jSONObject.put("44", c0063.m1396("44"));
                    jSONObject.put("101", c0063.m1395("101"));
                    jSONObject.put("102", c0063.m1395("102"));
                    jSONObject.put("105", c0063.m1395("105"));
                    jSONObject.put("106", c0063.m1395("106"));
                    jSONObject.put("49", C0151.m1767(this.f72));
                    jSONObject.put("50", C0151.m1765(this.f72));
                }
                if (m17032.m1706(C0145.f293, 1) == 1 && Engine.loadSuccess) {
                    C0202 c0202 = new C0202(this.f72);
                    jSONObject.put("45", c0202.m2152("45"));
                    if (c0202.m2153()) {
                        i = 1;
                        jSONObject.put("93", 1);
                    } else {
                        i = 1;
                    }
                    if (c0202.m2151()) {
                        jSONObject.put("94", i);
                    }
                    jSONObject.put("46", c0202.m2152("46"));
                    jSONObject.put("48", c0202.m2155("48"));
                    jSONObject.put("51", c0202.m2150("51"));
                    jSONObject.put("52", c0202.m2149(this.f72, "52", 0));
                    jSONObject.put("55", c0202.m2154("55"));
                    jSONObject.put("66", c0202.m2155("66"));
                    jSONObject.put("67", C0148.m1752());
                    jSONObject.put("78", c0202.m2155("78"));
                    jSONObject.put("79", c0202.m2155("79"));
                    C0180 c0180 = new C0180(this.f72, 200);
                    jSONObject.put("70", c0180.m1898("70"));
                    jSONObject.put("71", c0180.m1898("71"));
                    jSONObject.put("72", c0180.m1898("72"));
                    jSONObject.put("73", c0180.m1898("73"));
                    jSONObject.put("74", c0180.m1898("74"));
                }
                if (m17032.m1706(C0145.f303, 1) == 1) {
                    C0176 c0176 = new C0176(this.f72);
                    jSONObject.put("53", c0176.m1865(this.f72, "53", 1));
                    jSONObject.put("56", c0176.m1863("56"));
                    jSONObject.put("57", c0176.m1863("57"));
                    if (m1722 || m17222) {
                        C0221 c0221 = new C0221();
                        jSONObject.put("47", c0221.m2313(this.f72));
                        jSONObject.put("59", c0221.m2314(this.f72));
                        jSONObject.put("60", c0221.m2312(this.f72));
                        jSONObject.put("61", c0221.m2306(this.f72));
                        jSONObject.put("62", c0221.m2315(this.f72));
                        jSONObject.put("65", c0221.m2316(this.f72));
                        jSONObject.put("69", c0221.m2311(this.f72));
                        jSONObject.put("75", c0221.m2305(this.f72));
                        jSONObject.put("80", C0221.m2297());
                        jSONObject.put("85", c0221.m2308(this.f72));
                        jSONObject.put("87", c0221.m2310(this.f72));
                        jSONObject.put("91", c0221.m2307(this.f72));
                        jSONObject.put("92", c0221.m2309(this.f72));
                    }
                    jSONObject.put("64", C0148.m1748());
                }
                if (m17032.m1706(C0145.f301, 1) == 1) {
                    C0112 c0112 = new C0112();
                    jSONObject.put("98", c0112.m1605());
                    jSONObject.put("107", c0112.m1606());
                    String m2335 = C0226.m2335();
                    if (!TextUtils.isEmpty(m2335)) {
                        jSONObject.put("77", m2335);
                    }
                    jSONObject.put("104", C0226.m2334());
                    jSONObject.put("109", C0151.m1768(this.f72));
                    C0216 c0216 = new C0216(this.f72);
                    jSONObject.put("82", c0216.m2277());
                    String m2275 = c0216.m2275();
                    if (!TextUtils.isEmpty(m2275)) {
                        jSONObject.put("83", m2275);
                    }
                    String m2276 = c0216.m2276();
                    if (!TextUtils.isEmpty(m2276)) {
                        jSONObject.put("84", m2276);
                    }
                    String m2280 = c0216.m2280();
                    if (!TextUtils.isEmpty(m2280)) {
                        jSONObject.put("86", m2280);
                    }
                }
                if (m17032.m1706(C0145.f297, 1) == 1) {
                    C0166 c0166 = new C0166(this.f72);
                    jSONObject.put("95", c0166.m1818("95"));
                    jSONObject.put("96", c0166.m1819() ? 1 : 0);
                    jSONObject.put("97", C0148.m1753());
                    try {
                        jSONObject.put("11301", C0204.m2181(b.t().q()));
                        jSONObject.put("11302", C0204.m2181(b.t().r()));
                        jSONObject.put("11303", C0204.m2181(b.t().s()));
                    } catch (Throwable unused) {
                    }
                }
                try {
                    if (C0145.m1703(this.f72).m1706(C0145.f252, 1) == 1) {
                        JSONObject m2127 = new C0196(this.f72, 100, Environment.getExternalStorageDirectory().getAbsolutePath(), C0196.m2123(this.f72)).m2127();
                        if (m2127 == null || m2127.length() <= 10) {
                            str = "16102";
                            str2 = new C0196(this.f72, 200, "", true).m2125(str);
                        } else {
                            str = "16002";
                            str2 = m2127;
                        }
                        jSONObject.put(str, str2);
                        if ((m1722 || m17222) && (m2319 = C0222.m2319(this.f72)) != null && m2319.length() > 0) {
                            jSONObject.put("16116", m2319);
                        }
                    }
                } catch (Throwable unused2) {
                }
                jSONObject.put("11006", m1722 ? 1 : 0);
                jSONObject.put("11029", m17222 ? 1 : 0);
                jSONObject.put("11002", Engine.soVersion);
                jSONObject.put("11007", System.currentTimeMillis() - currentTimeMillis);
                jSONObject.put("11017", jSONObject.toString().length());
                return jSONObject;
            }
        } catch (Throwable unused3) {
        }
        return null;
    }
}
