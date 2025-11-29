package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.A;
import com.kuaishou.weapon.p0.jni.Engine;
import com.kwad.sdk.c.b;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼـ */
/* loaded from: classes6.dex */
public class C0105 {

    /* renamed from: ʻ */
    public Context f115;

    /* renamed from: ʼ */
    public int f116;

    public C0105(Context context, int i) {
        this.f115 = context;
        this.f116 = i;
    }

    /* renamed from: ʻ */
    public String m1591(String str) {
        JSONObject m1592;
        try {
            JSONObject m1567 = new C0104(str, C0102.f82).m1567(this.f115);
            if (m1567 == null || (m1592 = m1592()) == null) {
                return null;
            }
            m1567.put("module_section", m1592);
            return m1567.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ */
    public JSONObject m1592() {
        long j;
        C0145 c0145;
        boolean z;
        boolean z2;
        String str;
        String str2;
        C0105 c0105;
        String m1548;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            C0145 m1703 = C0145.m1703(this.f115);
            C0145 m17032 = C0145.m1703(this.f115);
            boolean m1722 = m17032.m1722("a1_p_s_p_s");
            boolean m17222 = m17032.m1722("a1_p_s_p_s_c_b");
            if (m1703.m1706(C0145.f257, 1) == 1 && (m1722 || m17222)) {
                String m2199 = C0204.m2199(this.f115);
                if (!TextUtils.isEmpty(m2199) && !m2199.startsWith("RISK")) {
                    jSONObject.put("01001", m2199);
                }
                String m2208 = C0204.m2208(this.f115);
                if (!TextUtils.isEmpty(m2208) && !m2208.startsWith("RISK")) {
                    jSONObject.put("01003", m2208);
                }
                String m2184 = C0204.m2184(this.f115, 0);
                if (!TextUtils.isEmpty(m2184) && !m2184.startsWith("RISK")) {
                    jSONObject.put("01019", m2184);
                }
                String m21842 = C0204.m2184(this.f115, 1);
                if (!TextUtils.isEmpty(m21842) && !m21842.startsWith("RISK")) {
                    jSONObject.put("01004", m21842);
                }
            }
            if (m1703.m1706(C0145.f258, 1) == 1 && (m1722 || m17222)) {
                String m2212 = C0204.m2212(this.f115);
                if (!TextUtils.isEmpty(m2212) && !m2212.startsWith("RISK")) {
                    jSONObject.put("01007", m2212);
                }
            }
            if (m1703.m1706(C0145.f259, 1) == 1 && (m1722 || m17222)) {
                jSONObject.put("01011", C0204.m2207(this.f115));
            }
            if (m1703.m1706(C0145.f260, 1) == 1 && (m1722 || m17222)) {
                String m2193 = C0204.m2193(this.f115);
                if (!TextUtils.isEmpty(m2193) && !m2193.startsWith("RISK")) {
                    jSONObject.put("01016", m2193);
                }
            }
            try {
                if (m1703.m1706(C0145.f248, 1) == 1) {
                    if (m1722 || m17222) {
                        String m2179 = C0204.m2179(this.f115);
                        if (!TextUtils.isEmpty(m2179) && !m2179.startsWith("RISK")) {
                            jSONObject.put("01013", m2179);
                        }
                        jSONObject.put("02042", C0204.m2164(this.f115));
                        jSONObject.put("02024", C0096.m1549(this.f115));
                        jSONObject.put("02066", C0096.m1550(this.f115));
                    }
                    jSONObject.put("02054", C0204.m2182(this.f115));
                    j = currentTimeMillis;
                    str = "RISK";
                    z = m17222;
                    z2 = m1722;
                    try {
                        if (Engine.loadSuccess) {
                            try {
                                jSONObject.put("02019", C0066.m1432(this.f115));
                                jSONObject.put("02021", C0066.m1420(this.f115));
                                jSONObject.put("02022", C0066.m1429(this.f115));
                                jSONObject.put("02030", C0066.m1411(this.f115));
                                C0094 c0094 = new C0094(this.f115);
                                try {
                                    jSONObject.put("01014", c0094.m1545("01014") != null ? c0094.m1545("01014") : "");
                                    jSONObject.put("02001", c0094.m1545("02001") != null ? c0094.m1545("02001") : C0066.m1449());
                                    jSONObject.put("02002", c0094.m1545("02002") != null ? c0094.m1545("02002") : C0066.m1428());
                                    jSONObject.put("02003", c0094.m1545("02003") != null ? c0094.m1545("02003") : C0066.m1450());
                                    jSONObject.put("02004", c0094.m1545("02004") != null ? c0094.m1545("02004") : C0066.m1442());
                                    jSONObject.put("02005", c0094.m1545("02005") != null ? c0094.m1545("02005") : C0066.m1453());
                                    jSONObject.put("02006", c0094.m1545("02006") != null ? c0094.m1545("02006") : C0066.m1437());
                                    jSONObject.put("02007", c0094.m1545("02007") != null ? c0094.m1545("02007") : C0066.m1423());
                                    jSONObject.put("02008", c0094.m1545("02008") != null ? c0094.m1545("02008") : C0066.m1445());
                                    jSONObject.put("02009", c0094.m1545("02009") != null ? c0094.m1545("02009") : C0066.m1430());
                                    jSONObject.put("02010", c0094.m1545("02010") != null ? c0094.m1545("02010") : C0066.m1424());
                                    jSONObject.put("02011", c0094.m1545("02011") != null ? c0094.m1545("02011") : C0066.m1418());
                                    jSONObject.put("02012", c0094.m1545("02012") != null ? c0094.m1545("02012") : C0066.m1426());
                                    jSONObject.put("02013", c0094.m1545("02013") != null ? c0094.m1545("02013") : C0066.m1431());
                                    jSONObject.put("02014", c0094.m1545("02014") != null ? c0094.m1545("02014") : C0066.m1438());
                                    jSONObject.put("02015", c0094.m1545("02015") != null ? c0094.m1545("02015") : C0066.m1448());
                                    jSONObject.put("02016", c0094.m1545("02016") != null ? c0094.m1545("02016") : C0066.m1435());
                                    jSONObject.put("02017", c0094.m1545("02017") != null ? c0094.m1545("02017") : Integer.valueOf(C0066.m1406()));
                                    jSONObject.put("02018", c0094.m1545("02018") != null ? c0094.m1545("02018") : C0066.m1439());
                                    jSONObject.put("02020", c0094.m1545("02020") != null ? c0094.m1545("02020") : C0066.m1427());
                                    if (c0094.m1545("02023") != null) {
                                        m1548 = c0094.m1545("02023");
                                        c0105 = this;
                                    } else {
                                        c0105 = this;
                                        try {
                                            m1548 = C0096.m1548(c0105.f115);
                                        } catch (Exception unused) {
                                        }
                                    }
                                    jSONObject.put("02023", m1548);
                                    jSONObject.put("02031", c0094.m1545("02031") != null ? c0094.m1545("02031") : C0066.m1451());
                                    jSONObject.put("02032", c0094.m1545("02032") != null ? c0094.m1545("02032") : C0066.m1434());
                                    jSONObject.put("02033", c0094.m1545("02033") != null ? c0094.m1545("02033") : C0066.m1447());
                                    jSONObject.put("02034", c0094.m1545("02034") != null ? c0094.m1545("02034") : C0066.m1443());
                                    jSONObject.put("02035", c0094.m1545("02035") != null ? c0094.m1545("02035") : C0066.m1417());
                                    jSONObject.put("02036", c0094.m1545("02036") != null ? c0094.m1545("02036") : "");
                                    jSONObject.put("02037", c0094.m1545("02037") != null ? c0094.m1545("02037") : C0066.m1436());
                                    jSONObject.put("02038", c0094.m1545("02038") != null ? c0094.m1545("02038") : C0066.m1454());
                                    jSONObject.put("02045", c0094.m1545("02045") != null ? c0094.m1545("02045") : C0066.m1419());
                                } catch (Exception unused2) {
                                    c0105 = this;
                                }
                            } catch (Exception unused3) {
                                c0105 = this;
                            }
                        } else {
                            jSONObject.put("02001", C0066.m1449());
                            jSONObject.put("02002", C0066.m1428());
                            jSONObject.put("02003", C0066.m1450());
                            jSONObject.put("02004", C0066.m1442());
                            jSONObject.put("02005", C0066.m1453());
                            jSONObject.put("02006", C0066.m1437());
                            jSONObject.put("02007", C0066.m1423());
                            jSONObject.put("02008", C0066.m1445());
                            jSONObject.put("02009", C0066.m1430());
                            jSONObject.put("02010", C0066.m1424());
                            jSONObject.put("02011", C0066.m1418());
                            jSONObject.put("02012", C0066.m1426());
                            jSONObject.put("02013", C0066.m1431());
                            jSONObject.put("02014", C0066.m1438());
                            jSONObject.put("02015", C0066.m1448());
                            jSONObject.put("02016", C0066.m1435());
                            jSONObject.put("02017", C0066.m1406());
                            jSONObject.put("02018", C0066.m1439());
                            c0105 = this;
                            jSONObject.put("02019", C0066.m1432(c0105.f115));
                            jSONObject.put("02020", C0066.m1427());
                            jSONObject.put("02021", C0066.m1420(c0105.f115));
                            jSONObject.put("02022", C0066.m1429(c0105.f115));
                            jSONObject.put("02023", C0096.m1548(c0105.f115));
                            jSONObject.put("02030", C0066.m1411(c0105.f115));
                            jSONObject.put("02031", C0066.m1451());
                            jSONObject.put("02032", C0066.m1434());
                            jSONObject.put("02033", C0066.m1447());
                            jSONObject.put("02034", C0066.m1443());
                            jSONObject.put("02035", C0066.m1417());
                            jSONObject.put("02037", C0066.m1436());
                            jSONObject.put("02038", C0066.m1454());
                            jSONObject.put("02045", C0066.m1419());
                        }
                        str2 = "";
                        jSONObject.put("02067", c0105.f115.getApplicationContext().getPackageResourcePath().replace("/data/app/", str2).replace("/base.apk", str2));
                        jSONObject.put("02039", C0204.m2173());
                        jSONObject.put("02040", C0204.m2178());
                        jSONObject.put("02041", C0204.m2219(c0105.f115));
                        jSONObject.put("02043", C0204.m2216(c0105.f115));
                        jSONObject.put("02044", C0066.m1421());
                        jSONObject.put("02046", C0066.m1452());
                        String m2168 = C0204.m2168("persist.service.adb.enable");
                        if (!TextUtils.isEmpty(m2168)) {
                            jSONObject.put("03058", m2168);
                        }
                        String m21682 = C0204.m2168("sys.resettype");
                        if (!TextUtils.isEmpty(m21682)) {
                            jSONObject.put("03057", m21682);
                        }
                        String m21683 = C0204.m2168("ro.boot.bootreason");
                        if (!TextUtils.isEmpty(m21683)) {
                            jSONObject.put("03056", m21683);
                        }
                        String m21684 = C0204.m2168("ro.runtime.firstboot");
                        if (!TextUtils.isEmpty(m21684)) {
                            jSONObject.put("03055", m21684);
                        }
                        String m21685 = C0204.m2168("init.svc.atcmdserver");
                        if (!TextUtils.isEmpty(m21685)) {
                            jSONObject.put("03054", m21685);
                        }
                        String m21686 = C0204.m2168("ro.build.date.utc");
                        if (!TextUtils.isEmpty(m21686)) {
                            jSONObject.put("03061", m21686);
                        }
                        String m21687 = C0204.m2168("ro.bootimage.build.date.utc");
                        if (!TextUtils.isEmpty(m21687)) {
                            jSONObject.put("03062", m21687);
                        }
                        String m21688 = C0204.m2168("ro.build.date.YmdHM");
                        if (!TextUtils.isEmpty(m21688)) {
                            jSONObject.put("03063", m21688);
                        }
                        String m21689 = C0204.m2168("dhcp.ipv6.wlan0.dns1");
                        if (!TextUtils.isEmpty(m21689)) {
                            jSONObject.put("03067", m21689);
                        }
                        String m216810 = C0204.m2168("dhcp.ipv6.wlan0.dns2");
                        if (!TextUtils.isEmpty(m216810)) {
                            jSONObject.put("03068", m216810);
                        }
                        String m216811 = C0204.m2168("dhcp.wlan0.dns1");
                        if (!TextUtils.isEmpty(m216811)) {
                            jSONObject.put("03069", m216811);
                        }
                        String m216812 = C0204.m2168("dhcp.wlan0.dns2");
                        if (!TextUtils.isEmpty(m216812)) {
                            jSONObject.put("03070", m216812);
                        }
                        String m216813 = C0204.m2168("net.change");
                        if (!TextUtils.isEmpty(m216813)) {
                            jSONObject.put("03071", m216813);
                        }
                        String m216814 = C0204.m2168("net.dns1");
                        if (!TextUtils.isEmpty(m216814)) {
                            jSONObject.put("03072", m216814);
                        }
                        String m216815 = C0204.m2168("net.dns2");
                        if (!TextUtils.isEmpty(m216815)) {
                            jSONObject.put("03073", m216815);
                        }
                        c0145 = m1703;
                        long m1707 = c0145.m1707(C0145.f292, -1L);
                        if (m1707 != -1) {
                            jSONObject.put("03074", m1707 + System.currentTimeMillis());
                        }
                        jSONObject.put("03064", Settings.System.getInt(c0105.f115.getContentResolver(), "screen_brightness_mode"));
                        jSONObject.put("03065", Settings.System.getInt(c0105.f115.getContentResolver(), "accelerometer_rotation"));
                        jSONObject.put("03081", C0066.m1444());
                        jSONObject.put("03053", C0204.m2218(c0105.f115));
                        jSONObject.put("03052", C0066.m1433(c0105.f115));
                        jSONObject.put("03050", C0066.m1422(c0105.f115));
                        jSONObject.put("03049", C0066.m1425(c0105.f115));
                        jSONObject.put("02027", C0066.m1446());
                        jSONObject.put("02028", C0066.m1441());
                        jSONObject.put("02029", C0066.m1414());
                        jSONObject.put("02057", C0066.m1415());
                        jSONObject.put("02058", C0066.m1408());
                    } catch (Throwable unused4) {
                        return null;
                    }
                } else {
                    j = currentTimeMillis;
                    c0145 = m1703;
                    z = m17222;
                    z2 = m1722;
                    str = "RISK";
                    str2 = "";
                    c0105 = this;
                }
                if (c0145.m1706(C0145.f249, 1) == 1) {
                    jSONObject.put("03001", C0069.m1468());
                    jSONObject.put("03002", C0069.m1470());
                    jSONObject.put("03001", C0069.m1468());
                    jSONObject.put("03002", C0069.m1470());
                    jSONObject.put("03043", SystemClock.elapsedRealtime());
                    jSONObject.put("03044", SystemClock.uptimeMillis());
                    jSONObject.put("03045", System.currentTimeMillis() - SystemClock.elapsedRealtime());
                    C0086 c0086 = new C0086(c0105.f115);
                    if (Engine.loadSuccess) {
                        jSONObject.put("03004", c0086.m1536("03004") != null ? c0086.m1536("03004") : str2);
                        jSONObject.put("03036", c0086.m1535("03036") != null ? c0086.m1535("03036") : str2);
                        jSONObject.put("03039", c0086.m1536("03039") != null ? c0086.m1536("03039") : str2);
                        jSONObject.put("03040", c0086.m1536("03040") != null ? c0086.m1536("03040") : str2);
                        jSONObject.put("03041", c0086.m1536("03041") != null ? c0086.m1536("03041") : str2);
                        jSONObject.put("03042", c0086.m1536("03042") != null ? c0086.m1536("03042") : str2);
                        jSONObject.put("03079", c0086.m1536("03079") != null ? c0086.m1536("03079") : null);
                        jSONObject.put("03080", c0086.m1536("03080") != null ? c0086.m1536("03080") : null);
                    }
                    jSONObject.put("03007", C0083.m1525(c0105.f115));
                    jSONObject.put("03008", C0083.m1524(c0105.f115));
                    jSONObject.put("03011", C0226.m2331(c0105.f115));
                    jSONObject.put("03012", C0226.m2330());
                    jSONObject.put("03014", C0204.m2189(c0105.f115));
                    jSONObject.put("03034", C0204.m2186(c0105.f115));
                    jSONObject.put("03020", C0083.m1523(c0105.f115));
                    jSONObject.put("03037", C0066.m1410());
                    jSONObject.put("03038", C0066.m1412());
                    jSONObject.put("03077", C0066.m1440());
                }
                try {
                    C0222 c0222 = new C0222();
                    jSONObject.put("03006", c0222.m2323(c0105.f115));
                    jSONObject.put("03010", c0222.m2326(c0105.f115));
                    jSONObject.put("03033", c0222.m2327(c0105.f115));
                    jSONObject.put("03013", c0222.m2324());
                    jSONObject.put("03021", c0222.m2322(c0105.f115));
                    jSONObject.put("03030", C0222.m2318(c0105.f115));
                    jSONObject.put("10020", c0222.m2325(c0105.f115));
                    jSONObject.put("10031", c0222.m2321());
                } catch (Exception unused5) {
                }
                if (c0145.m1706(C0145.f263, 1) == 1) {
                    jSONObject.put("03019", C0204.m2197(c0105.f115));
                    String m2214 = C0204.m2214(c0105.f115);
                    if (!TextUtils.isEmpty(m2214)) {
                        jSONObject.put("03046", m2214);
                    }
                    String m2202 = C0204.m2202(c0105.f115);
                    if (!TextUtils.isEmpty(m2202)) {
                        jSONObject.put("03047", m2202);
                    }
                    jSONObject.put("03018", C0204.m2174(c0105.f115));
                }
                if (c0145.m1706(C0145.f264, 1) == 1) {
                    jSONObject.put("02059", C0067.m1455(c0105.f115));
                    jSONObject.put("02060", C0067.m1460());
                    jSONObject.put("02061", C0067.m1459());
                    jSONObject.put("02062", C0067.m1457());
                    if (Engine.loadSuccess) {
                        C0088 c0088 = new C0088(c0105.f115);
                        jSONObject.put("08001", c0088.m1538("08001") != null ? c0088.m1538("08001") : str2);
                    }
                    JSONObject m1456 = C0067.m1456();
                    if (m1456 != null && m1456.length() > 0) {
                        jSONObject.put("10050", m1456);
                    }
                }
                if (c0145.m1706(C0145.f262, 1) == 1 && (z2 || z)) {
                    jSONObject.put("03029", C0204.m2213(c0105.f115));
                }
                if (c0145.m1706(C0145.f250, 1) == 1) {
                    if (Engine.loadSuccess) {
                        C0087 c0087 = new C0087(c0105.f115);
                        jSONObject.put("04001", c0087.m1537("04001") != null ? c0087.m1537("04001") : str2);
                        jSONObject.put("04002", c0087.m1537("04002") != null ? c0087.m1537("04002") : str2);
                        jSONObject.put("04003", c0087.m1537("04003") != null ? c0087.m1537("04003") : str2);
                        jSONObject.put("04004", c0087.m1537("04004") != null ? c0087.m1537("04004") : str2);
                    } else {
                        try {
                            C0064 m1404 = C0065.m1404();
                            jSONObject.put("04001", C0065.m1403());
                            jSONObject.put("04002", m1404.m1402());
                            jSONObject.put("04003", m1404.m1397());
                            jSONObject.put("04004", m1404.m1400());
                        } catch (Exception unused6) {
                        }
                    }
                }
                if (c0145.m1706(C0145.f253, 0) == 1 && (z2 || z)) {
                    JSONArray m2203 = C0204.m2203();
                    if (m2203 != null) {
                        jSONObject.put("06014", m2203);
                    }
                    if (Engine.loadSuccess) {
                        C0095 c0095 = new C0095(c0105.f115);
                        jSONObject.put("06015", c0095.m1546("06015") != null ? c0095.m1546("06015") : str2);
                    }
                }
                if (z2 || z) {
                    String m2192 = C0204.m2192();
                    if ((TextUtils.isEmpty(m2192) || m2192.startsWith(str)) && m2192 == null) {
                        jSONObject.put("07005", str2);
                    } else {
                        jSONObject.put("07005", m2192);
                    }
                }
                if (c0145.m1706(C0145.f251, 0) == 1 && (z2 || z)) {
                    if (Engine.loadSuccess) {
                        jSONObject.put("07007", new C0092(c0105.f115).m1543("07007"));
                    }
                    JSONArray m1492 = C0076.m1492(c0105.f115);
                    if (m1492 != null && m1492.length() > 0) {
                        jSONObject.put("03035", m1492);
                    }
                }
                if (z2 || z) {
                    try {
                        double m2187 = C0204.m2187();
                        if (m2187 > 0.0d) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(m2187);
                            jSONObject.put("09002", sb.toString());
                        }
                        double m2190 = C0204.m2190();
                        if (m2190 > 0.0d) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(m2190);
                            jSONObject.put("09003", sb2.toString());
                        }
                        jSONObject.put("09001", C0204.m2198());
                    } catch (Exception unused7) {
                    }
                }
                if (c0145.m1706(C0145.f255, 1) == 1 && (z2 || z)) {
                    jSONObject.put("10002", new C0179(c0105.f115).m1896(1));
                }
                if (c0145.m1706(C0145.f252, 1) == 1 && Engine.loadSuccess) {
                    String m1544 = new C0093(c0105.f115).m1544("05001");
                    try {
                        if (!TextUtils.isEmpty(m1544) && m1544.length() > 10) {
                            jSONObject.put("05001", new JSONArray(m1544));
                        }
                    } catch (Exception unused8) {
                    }
                }
                if (Engine.loadSuccess) {
                    C0090 c0090 = new C0090(c0105.f115);
                    jSONObject.put("13001", c0090.m1541("13001") != null ? c0090.m1541("13001") : str2);
                }
                jSONObject.put("11000", Engine.loadSuccess ? 1 : 0);
                jSONObject.put("11002", Engine.soVersion);
                jSONObject.put("11003", C0224.f717);
                jSONObject.put("11004", Engine.loadSoCount);
                jSONObject.put("11006", z2 ? 1 : 0);
                jSONObject.put("11029", z ? 1 : 0);
                jSONObject.put("11008", c0145.m1709(C0145.f298, C0074.f34));
                jSONObject.put("11009", C0080.m1510(c0105.f115.getApplicationContext()));
                try {
                    String m2217 = C0204.m2217(c0105.f115);
                    if (!TextUtils.isEmpty(m2217)) {
                        jSONObject.put("01026", m2217);
                    }
                    if (c0145.m1706(C0145.f254, 1) == 1) {
                        String c = b.t().c();
                        if (!TextUtils.isEmpty(c)) {
                            jSONObject.put("11102", c);
                        }
                        jSONObject.put("11104", b.t().k());
                        jSONObject.put("11105", b.t().l());
                        jSONObject.put("11106", b.t().h());
                        jSONObject.put("11107", b.t().a());
                        jSONObject.put("11108", b.t().e());
                        jSONObject.put("11109", b.t().f());
                        jSONObject.put("11110", b.t().g());
                        jSONObject.put("11111", b.t().m());
                        jSONObject.put("11112", b.t().o());
                        jSONObject.put("11113", b.t().b());
                        jSONObject.put("11114", b.t().d());
                        jSONObject.put("11115", b.t().j());
                        jSONObject.put("11116", b.t().i());
                        jSONObject.put("11202", C0204.m2172(b.t().c()));
                        jSONObject.put("11203", C0204.m2172(b.t().p()));
                        jSONObject.put("11204", C0204.m2172(b.t().k()));
                        jSONObject.put("11205", C0204.m2172(b.t().l()));
                        jSONObject.put("11206", C0204.m2172(b.t().h()));
                        jSONObject.put("11207", C0204.m2172(b.t().a()));
                        jSONObject.put("11208", C0204.m2172(b.t().e()));
                        jSONObject.put("11209", C0204.m2172(b.t().f()));
                        jSONObject.put("11210", C0204.m2172(b.t().g()));
                        jSONObject.put("11211", C0204.m2172(b.t().m()));
                        jSONObject.put("11212", C0204.m2172(b.t().o()));
                        jSONObject.put("11213", C0204.m2172(b.t().b()));
                        jSONObject.put("11214", C0204.m2172(b.t().d()));
                        jSONObject.put("11215", C0204.m2172(b.t().j()));
                        jSONObject.put("11216", C0204.m2172(b.t().i()));
                        jSONObject.put("11301", C0204.m2181(b.t().q()));
                        jSONObject.put("11302", C0204.m2181(b.t().r()));
                        jSONObject.put("11303", C0204.m2181(b.t().s()));
                    }
                } catch (Throwable unused9) {
                }
                try {
                    jSONObject.put("02078", A.getE("W_S_V"));
                    jSONObject.put("02079", A.getE("W_S_S_V"));
                } catch (Throwable unused10) {
                }
                jSONObject.put("11007", System.currentTimeMillis() - j);
                jSONObject.put("11017", jSONObject.toString().length());
                return jSONObject;
            } catch (Throwable unused11) {
                return null;
            }
        } catch (Throwable unused12) {
            return null;
        }
    }
}
