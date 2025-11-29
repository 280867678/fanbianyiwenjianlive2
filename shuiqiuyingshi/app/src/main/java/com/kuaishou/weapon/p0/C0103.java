package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.A;
import com.kuaishou.weapon.p0.jni.Engine;
import com.kwad.sdk.c.b;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.kuaishou.weapon.p0.ʼˑ */
/* loaded from: classes6.dex */
public class C0103 {

    /* renamed from: ʻ */
    public Context f100;

    /* renamed from: ʼ */
    public int f101;

    /* renamed from: ʽ */
    public int f102;

    public C0103(Context context, int i, int i2) {
        this.f100 = context;
        this.f101 = i;
        this.f102 = i2;
    }

    /* renamed from: ʻ */
    public String m1561(String str) {
        JSONObject m1562;
        try {
            JSONObject m1567 = new C0104(str, C0102.f82).m1567(this.f100);
            if (m1567 == null || (m1562 = m1562()) == null) {
                return null;
            }
            m1567.put("module_section", m1562);
            return m1567.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ */
    public JSONObject m1562() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            C0145 m1703 = C0145.m1703(this.f100);
            boolean m1722 = m1703.m1722("a1_p_s_p_s");
            boolean m17222 = m1703.m1722("a1_p_s_p_s_c_b");
            C0216 c0216 = new C0216(this.f100);
            jSONObject.put("0", c0216.m2283());
            jSONObject.put("1", c0216.m2273());
            jSONObject.put("2", c0216.m2279());
            jSONObject.put("3", c0216.m2281());
            jSONObject.put("24", c0216.m2282());
            jSONObject.put("35", C0201.m2144() ? 1 : 0);
            jSONObject.put("36", C0201.m2145(this.f100) ? 1 : 0);
            Object m2268 = C0214.m2268(this.f100);
            if (m2268 != null) {
                jSONObject.put("4", m2268);
            }
            C0197 c0197 = new C0197();
            JSONArray m2129 = c0197.m2129(this.f100);
            jSONObject.put("49", m2129);
            jSONObject.put("146", c0197.m2132());
            jSONObject.put("154", c0197.m2130());
            jSONObject.put("168", C0149.m1755(m2129));
            jSONObject.put("169", C0149.m1758(m2129));
            jSONObject.put("185", c0197.m2133());
            jSONObject.put("191", c0197.m2128());
            if (c0197.m2131() != null) {
                jSONObject.put("161", c0197.m2131());
            }
            jSONObject.put("22", C0201.m2146());
            C0203 c0203 = new C0203();
            jSONObject.put("7", c0203.m2158() ? 1 : 0);
            boolean m2161 = c0203.m2161(this.f100);
            jSONObject.put("8", m2161 ? 1 : 0);
            if (m2161) {
                jSONObject.put("61", c0203.m2160(this.f100));
            }
            jSONObject.put("181", c0203.m2162(this.f100) ? 1 : 0);
            jSONObject.put("9", c0203.m2157(this.f100));
            jSONObject.put("10", c0203.m2163(this.f100));
            jSONObject.put("11", c0203.m2159(this.f100));
            C0208 c0208 = new C0208();
            jSONObject.put("26", c0208.m2233("cpuinfo") ? 1 : 0);
            jSONObject.put("27", c0208.m2233("meminfo") ? 1 : 0);
            jSONObject.put("28", c0208.m2236(C0065.f16) ? 1 : 0);
            jSONObject.put("29", c0208.m2236("/proc/meminfo") ? 1 : 0);
            jSONObject.put("96", c0208.m2232());
            jSONObject.put("134", c0208.m2235());
            C0209 c0209 = new C0209();
            Set<String> m2249 = c0209.m2249();
            Set<String> m2250 = c0209.m2250();
            if (m2250 != null) {
                jSONObject.put("30", 1);
                jSONObject.put("32", new JSONArray((Collection) m2250));
            } else {
                jSONObject.put("30", 0);
            }
            if (m2249 != null) {
                jSONObject.put("31", 1);
                jSONObject.put("33", new JSONArray((Collection) m2249));
            } else {
                jSONObject.put("31", 0);
            }
            Object m2248 = c0209.m2248();
            if (m2248 != null) {
                jSONObject.put("34", m2248);
                if (m2249 != null || m2250 != null) {
                    HashSet hashSet = new HashSet();
                    if (m2249 != null) {
                        hashSet.add(m2249);
                    }
                    if (m2250 != null) {
                        hashSet.add(m2250);
                    }
                    jSONObject.put("13", c0209.m2240(this.f100, 13, hashSet));
                    jSONObject.put("14", c0209.m2240(this.f100, 14, hashSet));
                    jSONObject.put("15", c0209.m2240(this.f100, 15, hashSet));
                    jSONObject.put("16", c0209.m2240(this.f100, 16, hashSet));
                    jSONObject.put("17", c0209.m2240(this.f100, 17, hashSet));
                    jSONObject.put("18", c0209.m2240(this.f100, 18, hashSet));
                    jSONObject.put("19", c0209.m2240(this.f100, 19, hashSet));
                    jSONObject.put("20", c0209.m2240(this.f100, 20, hashSet));
                    jSONObject.put("21", c0209.m2240(this.f100, 21, hashSet));
                    jSONObject.put("130", c0209.m2242(hashSet));
                }
            }
            C0207 c0207 = new C0207();
            jSONObject.put("65", c0207.m2229() ? 1 : 0);
            boolean m2228 = c0207.m2228();
            jSONObject.put("66", m2228 ? 1 : 0);
            if (m2228) {
                jSONObject.put("67", c0207.m2230() ? 1 : 0);
            }
            jSONObject.put("68", c0207.m2226() ? 1 : 0);
            jSONObject.put("69", c0207.m2225());
            jSONObject.put("101", c0207.m2227() ? 1 : 0);
            jSONObject.put("102", c0207.m2224() ? 1 : 0);
            jSONObject.put("99", new C0210().m2251());
            jSONObject.put("103", new C0206().m2222() ? 1 : 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("03007", C0083.m1525(this.f100));
            jSONObject2.put("03014", C0204.m2189(this.f100));
            jSONObject2.put("03020", C0083.m1523(this.f100));
            jSONObject2.put("03030", C0222.m2318(this.f100));
            jSONObject.put("51", jSONObject2);
            C0209 c02092 = new C0209();
            jSONObject.put("107", c02092.m2245());
            jSONObject.put("155", c02092.m2246());
            jSONObject.put("170", c02092.m2247());
            jSONObject.put("190", c02092.m2241());
            C0212 c0212 = new C0212();
            jSONObject.put("131", c0212.m2260());
            jSONObject.put("145", c0212.m2261(this.f100));
            jSONObject.put("132", C0150.m1760());
            jSONObject.put("133", new C0216(this.f100).m2284());
            C0145 m17032 = C0145.m1703(this.f100);
            if (m17032.m1706(C0145.f229, 1) == 1) {
                jSONObject.put("139", C0151.m1770(this.f100));
                jSONObject.put("140", C0151.m1769(this.f100));
                jSONObject.put("143", C0069.m1467(this.f100));
                jSONObject.put("147", C0151.m1761());
                jSONObject.put("148", C0148.m1754());
                jSONObject.put("149", C0148.m1751());
                jSONObject.put("151", C0150.m1759());
            }
            if (m17032.m1706(C0145.f224, 0) == 1) {
                if (m1722 || m17222) {
                    jSONObject.put("25", C0225.m2329(this.f100) ? 1 : 0);
                }
                jSONObject.put("128", C0206.m2221() ? 1 : 0);
            }
            if (Engine.loadSuccess) {
                C0168 c0168 = new C0168(this.f100, 100);
                jSONObject.put("6", c0168.m1838("6"));
                JSONArray m1741 = c0168.m1741(c0168.m1836(), "41");
                if (m1741 != null && m1741.length() > 0) {
                    JSONArray m1742 = c0168.m1742(c0168.m1836(), "41");
                    JSONArray m1740 = c0168.m1740(c0168.m1836(), "41");
                    jSONObject.put("42", m1742);
                    jSONObject.put("43", m1740);
                    jSONObject.put("41", c0168.m1739(c0168.m1739(m1741, m1742), m1740));
                }
                jSONObject.put("47", c0168.m1838("47"));
                jSONObject.put("48", c0168.m1838("48"));
                jSONObject.put("23", c0168.m1838("23"));
                jSONObject.put("37", c0168.m1838("37"));
                jSONObject.put("38", c0168.m1838("38"));
                jSONObject.put("40", c0168.m1839("40"));
                jSONObject.put("45", c0168.m1839("45"));
                jSONObject.put("46", c0168.m1840("46"));
                jSONObject.put("91", c0168.m1838("91"));
                jSONObject.put("62", c0168.m1835("62"));
                jSONObject.put("63", c0168.m1835("63"));
                jSONObject.put("64", c0168.m1835("64"));
                jSONObject.put("85", c0168.m1837("85"));
                jSONObject.put("50", c0168.m1838("50"));
                jSONObject.put("70", c0168.m1835("70"));
                jSONObject.put("39", c0168.m1838("39"));
                jSONObject.put("52", c0168.m1838("52"));
                jSONObject.put("53", c0168.m1838("53"));
                jSONObject.put("54", c0168.m1838("54"));
                jSONObject.put("55", c0168.m1838("55"));
                jSONObject.put("73", c0168.m1838("73"));
                jSONObject.put("74", c0168.m1838("74"));
                jSONObject.put("104", c0168.m1838("104"));
                if (m17032.m1706(C0145.f219, 1) == 1 && Build.VERSION.SDK_INT < 23) {
                    C0091 c0091 = new C0091(this.f100);
                    String m1542 = c0091.m1542("57");
                    if (!TextUtils.isEmpty(m1542)) {
                        jSONObject.put("57", m1542);
                        jSONObject.put("56", c0091.m1542("56"));
                    }
                }
                jSONObject.put("77", c0168.m1838("77"));
                jSONObject.put("78", c0168.m1838("78"));
                jSONObject.put("79", c0168.m1838("79"));
                jSONObject.put("84", c0168.m1838("84"));
                jSONObject.put("80", c0168.m1838("80"));
                jSONObject.put("81", c0168.m1838("81"));
                jSONObject.put("82", c0168.m1838("82"));
                jSONObject.put("83", c0168.m1838("83"));
                jSONObject.put("87", c0168.m1838("87"));
                jSONObject.put("89", c0168.m1838("89"));
                jSONObject.put("90", c0168.m1837("90"));
                jSONObject.put("75", c0168.m1838("75"));
                jSONObject.put("88", c0168.m1838("88"));
                jSONObject.put("92", c0168.m1838("92"));
                jSONObject.put("93", c0168.m1838("93"));
                jSONObject.put("94", c0168.m1838("94"));
                jSONObject.put("95", c0168.m1838("95"));
                jSONObject.put("98", c0168.m1838("98"));
                jSONObject.put("100", c0168.m1838("100"));
                jSONObject.put("105", c0168.m1838("105"));
                if (m17032.m1706(C0145.f221, 1) == 1) {
                    C0125 c0125 = new C0125(this.f100, 0);
                    jSONObject.put("108", c0125.m1670("108"));
                    jSONObject.put("109", c0125.m1670("109"));
                    jSONObject.put("111", c0125.m1670("111"));
                }
                if (m17032.m1706(C0145.f223, 1) == 1) {
                    C0125 c01252 = new C0125(this.f100, 1);
                    jSONObject.put("112", c01252.m1669("112"));
                    jSONObject.put("113", c01252.m1670("113"));
                    jSONObject.put("114", c01252.m1670("114"));
                    jSONObject.put("115", c01252.m1670("115"));
                    jSONObject.put("116", c01252.m1670("116"));
                    jSONObject.put("117", c01252.m1670("117"));
                    jSONObject.put("120", c01252.m1670("120"));
                    C0125 c01253 = new C0125(this.f100, 4);
                    jSONObject.put("124", c01253.m1670("124"));
                    jSONObject.put("125", c01253.m1670("125"));
                    jSONObject.put("126", c01253.m1670("126"));
                    jSONObject.put("127", c01253.m1670("127"));
                }
                if (m17032.m1706(C0145.f225, 0) == 1) {
                    C0170 c0170 = new C0170(this.f100, 100);
                    jSONObject.put("97", c0170.m1841("97"));
                    jSONObject.put("118", c0170.m1841("118"));
                    jSONObject.put("119", c0170.m1841("119"));
                    jSONObject.put("135", c0170.m1841("135"));
                    jSONObject.put("174", c0170.m1841("174"));
                    C0170 c01702 = new C0170(this.f100, 200);
                    jSONObject.put("173", c01702.m1841("173"));
                    jSONObject.put("182", c01702.m1841("182"));
                }
                if (m17032.m1706(C0145.f220, 1) == 1) {
                    jSONObject.put("129", new C0200(this.f100, 4).m2142("129"));
                    C0200 c0200 = new C0200(this.f100, 1);
                    jSONObject.put("121", c0200.m1741(c0200.m2143(), "121"));
                    C0200 c02002 = new C0200(this.f100, 2);
                    jSONObject.put("137", c02002.m2142("137"));
                    jSONObject.put("138", c02002.m2142("138"));
                    jSONObject.put("141", c02002.m2142("141"));
                    jSONObject.put("142", c02002.m2142("142"));
                    C0213 c0213 = new C0213(this.f100, 3);
                    JSONArray m2263 = c0213.m2263("150");
                    jSONObject.put("150", m2263);
                    if (m2263 != null) {
                        jSONObject.put("188", c0213.m2265(m2263));
                    }
                }
                if (m17032.m1706(C0145.f325, 1) == 1) {
                    C0178 c0178 = new C0178(this.f100, 100);
                    jSONObject.put("152", c0178.m1890("152"));
                    jSONObject.put("153", c0178.m1890("153"));
                    jSONObject.put("156", c0178.m1890("156"));
                    jSONObject.put("157", c0178.m1890("157"));
                    jSONObject.put("163", c0178.m1890("163"));
                    jSONObject.put("171", c0178.m1887("171", true));
                    jSONObject.put("172", c0178.m1891("172"));
                    jSONObject.put("177", new C0178(this.f100, 500).m1892("177"));
                }
                if ((m1722 || m17222) && m17032.m1706(C0145.f327, 0) == 1) {
                    jSONObject.put("158", new C0178(this.f100, 300).m1891("158"));
                }
                if (m17032.m1706(C0145.f228, 0) == 1) {
                    C0198 c0198 = new C0198(this.f100);
                    jSONObject.put("162", c0198.m2134("162"));
                    jSONObject.put("160", c0198.m1741(c0198.m2136(), "160"));
                    C0178 c01782 = new C0178(this.f100, 400);
                    jSONObject.put("164", c01782.m1890("164"));
                    jSONObject.put("165", c01782.m1890("165"));
                    jSONObject.put("166", c01782.m1886("166"));
                    jSONObject.put("167", c01782.m1890("167"));
                }
                if (m17032.m1706(C0145.f226, 1) == 1) {
                    C0173 c0173 = new C0173(this.f100, IjkMediaCodecInfo.RANK_LAST_CHANCE);
                    jSONObject.put("179", c0173.m1859("179"));
                    jSONObject.put("186", c0173.m1859("186"));
                    jSONObject.put("189", c0173.m1859("189"));
                }
            }
            jSONObject.put("58", C0208.m2231(this.f100));
            jSONObject.put("60", C0201.m2147(this.f100) ? 1 : 0);
            jSONObject.put("11000", Engine.loadSuccess ? 1 : 0);
            jSONObject.put("11002", Engine.soVersion);
            jSONObject.put("11008", m17032.m1709(C0145.f298, C0074.f34));
            jSONObject.put("11009", C0080.m1510(this.f100.getApplicationContext()));
            try {
                jSONObject.put("11301", C0204.m2181(b.t().q()));
                jSONObject.put("11302", C0204.m2181(b.t().r()));
                jSONObject.put("11303", C0204.m2181(b.t().s()));
            } catch (Throwable unused) {
            }
            String m1710 = m17032.m1710(C0145.f306, "", true);
            if (!TextUtils.isEmpty(m1710)) {
                jSONObject.put("183", m1710);
                m17032.m1720(C0145.f306, "");
            }
            jSONObject.put("187", C0223.m2328(this.f100) ? 1 : 0);
            jSONObject.put("11006", m1722 ? 1 : 0);
            jSONObject.put("11029", m17222 ? 1 : 0);
            jSONObject.put("11028", WeaponHI.sKSSdkver);
            jSONObject.put("20000", this.f101);
            jSONObject.put("20001", this.f102);
            try {
                jSONObject.put("02078", A.getE("W_S_V"));
                jSONObject.put("02079", A.getE("W_S_S_V"));
            } catch (Throwable unused2) {
            }
            jSONObject.put("11007", System.currentTimeMillis() - currentTimeMillis);
            jSONObject.put("11017", jSONObject.toString().length());
            return jSONObject;
        } catch (Throwable unused3) {
            return null;
        }
    }
}
