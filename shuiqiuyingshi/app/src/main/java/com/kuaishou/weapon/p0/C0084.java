package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import com.kwad.sdk.c.b;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʻᵢ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0084 {

    /* renamed from: ʾ  reason: contains not printable characters */
    public static final byte[] f52 = new byte[0];

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f53;

    /* renamed from: ʼ  reason: contains not printable characters */
    public boolean f54;

    /* renamed from: ʽ  reason: contains not printable characters */
    public int f55;

    public C0084(Context context, int i, boolean z) {
        this.f53 = context;
        this.f54 = z;
        this.f55 = i;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1527(String str) {
        try {
            synchronized (f52) {
                JSONObject m1567 = new C0104(str, C0102.f82).m1567(this.f53);
                if (m1567 == null) {
                    return null;
                }
                JSONObject m1528 = m1528();
                if (m1528 == null) {
                    return null;
                }
                m1567.put("module_section", m1528);
                return m1567.toString();
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x04ea A[Catch: all -> 0x054d, TRY_ENTER, TryCatch #4 {all -> 0x054d, blocks: (B:158:0x038f, B:160:0x0397, B:161:0x039c, B:164:0x03b4, B:166:0x03c1, B:167:0x03ca, B:169:0x03d3, B:170:0x03dc, B:172:0x03e5, B:173:0x03ee, B:175:0x03f7, B:176:0x0400, B:178:0x0409, B:179:0x0412, B:181:0x041b, B:182:0x0424, B:184:0x042d, B:185:0x0436, B:187:0x043f, B:188:0x0448, B:190:0x0451, B:191:0x045a, B:193:0x0463, B:194:0x046c, B:196:0x04b2, B:198:0x04bd, B:200:0x04c8, B:202:0x04d1, B:205:0x04ea, B:207:0x04f7, B:208:0x04fd, B:210:0x0506, B:211:0x050c, B:213:0x0515, B:214:0x051b, B:216:0x0524, B:217:0x0528, B:222:0x052c, B:225:0x0468, B:226:0x0456, B:227:0x0444, B:228:0x0432, B:229:0x0420, B:230:0x040e, B:231:0x03fc, B:232:0x03ea, B:233:0x03d8, B:234:0x03c6, B:235:0x0470), top: B:157:0x038f }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x052c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m1528() {
        Object m1435;
        try {
            JSONObject jSONObject = new JSONObject();
            C0145 m1703 = C0145.m1703(this.f53);
            C0145 m17032 = C0145.m1703(this.f53);
            boolean m1722 = m17032.m1722("a1_p_s_p_s");
            boolean m17222 = m17032.m1722("a1_p_s_p_s_c_b");
            jSONObject.put("11006", m1722 ? 1 : 0);
            jSONObject.put("11029", m17222 ? 1 : 0);
            if (m1703.m1706(C0145.f236, 1) == 1 && (m1722 || m17222)) {
                String m2199 = C0204.m2199(this.f53);
                if (!TextUtils.isEmpty(m2199) && !m2199.startsWith("RISK")) {
                    jSONObject.put("01001", C0075.m1488(m2199));
                }
                String m2208 = C0204.m2208(this.f53);
                if (!TextUtils.isEmpty(m2208) && !m2208.startsWith("RISK")) {
                    jSONObject.put("01003", m2208);
                }
                String m2184 = C0204.m2184(this.f53, 0);
                if (!TextUtils.isEmpty(m2184) && !m2184.startsWith("RISK")) {
                    jSONObject.put("01019", m2184);
                }
                String m21842 = C0204.m2184(this.f53, 1);
                if (!TextUtils.isEmpty(m21842) && !m21842.startsWith("RISK")) {
                    jSONObject.put("01004", C0075.m1488(m21842));
                }
            }
            int m1706 = m1703.m1706(C0145.f235, 1);
            if (m1706 == 1 && (m1722 || m17222)) {
                String m2179 = C0204.m2179(this.f53);
                if (!TextUtils.isEmpty(m2179) && !m2179.startsWith("RISK")) {
                    jSONObject.put("01013", m2179);
                }
            }
            if (m1703.m1706(C0145.f237, 1) == 1 && (m1722 || m17222)) {
                String m2212 = C0204.m2212(this.f53);
                if (!TextUtils.isEmpty(m2212) && !m2212.startsWith("RISK")) {
                    jSONObject.put("01007", m2212);
                }
            }
            if (m1703.m1706(C0145.f238, 1) == 1 && (m1722 || m17222)) {
                jSONObject.put("01011", C0204.m2207(this.f53));
            }
            Object obj = "";
            if (m1722 || m17222) {
                String m2192 = C0204.m2192();
                if ((TextUtils.isEmpty(m2192) || m2192.startsWith("RISK")) && m2192 == null) {
                    jSONObject.put("07005", obj);
                } else {
                    jSONObject.put("07005", m2192);
                }
            }
            if (m1703.m1706(C0145.f240, 1) == 1 && (m1722 || m17222)) {
                String m2193 = C0204.m2193(this.f53);
                if (!TextUtils.isEmpty(m2193) && !m2193.startsWith("RISK")) {
                    jSONObject.put("01016", m2193);
                }
            }
            if (m1722 || m17222) {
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
                } catch (Exception unused) {
                }
            }
            jSONObject.put("11013", Integer.parseInt(C0085.m1529(this.f53.getApplicationContext()), 2));
            jSONObject.put("11012", C0085.m1534(this.f53));
            jSONObject.put("11011", C0204.m2215(this.f53));
            try {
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
            } catch (Throwable unused2) {
            }
            String m2217 = C0204.m2217(this.f53);
            if (!TextUtils.isEmpty(m2217)) {
                jSONObject.put("01026", m2217);
            }
            if (m1706 == 1) {
                try {
                    Object m2268 = C0214.m2268(this.f53);
                    if (m2268 != null) {
                        jSONObject.put("11015", m2268);
                    }
                    if (Engine.loadSuccess) {
                        C0094 c0094 = new C0094(this.f53);
                        jSONObject.put("02001", c0094.m1545("02001") != null ? c0094.m1545("02001") : C0066.m1449());
                        jSONObject.put("02002", c0094.m1545("02002") != null ? c0094.m1545("02002") : C0066.m1428());
                        jSONObject.put("02003", c0094.m1545("02003") != null ? c0094.m1545("02003") : C0066.m1450());
                        jSONObject.put("02007", c0094.m1545("02007") != null ? c0094.m1545("02007") : C0066.m1423());
                        jSONObject.put("02006", c0094.m1545("02006") != null ? c0094.m1545("02006") : C0066.m1437());
                        jSONObject.put("02004", c0094.m1545("02004") != null ? c0094.m1545("02004") : C0066.m1442());
                        jSONObject.put("02005", c0094.m1545("02005") != null ? c0094.m1545("02005") : C0066.m1453());
                        jSONObject.put("02018", c0094.m1545("02018") != null ? c0094.m1545("02018") : C0066.m1439());
                        jSONObject.put("02013", c0094.m1545("02013") != null ? c0094.m1545("02013") : C0066.m1431());
                        if (c0094.m1545("02016") != null) {
                            m1435 = c0094.m1545("02016");
                            jSONObject.put("02016", m1435);
                            jSONObject.put("02021", C0066.m1420(this.f53));
                            jSONObject.put("02022", C0066.m1429(this.f53));
                            jSONObject.put("02044", C0066.m1421());
                            jSONObject.put("11009", C0080.m1510(this.f53.getApplicationContext()));
                            if (!Engine.loadSuccess) {
                                C0087 c0087 = new C0087(this.f53);
                                jSONObject.put("04001", c0087.m1537("04001") != null ? c0087.m1537("04001") : obj);
                                jSONObject.put("04002", c0087.m1537("04002") != null ? c0087.m1537("04002") : obj);
                                jSONObject.put("04003", c0087.m1537("04003") != null ? c0087.m1537("04003") : obj);
                                if (c0087.m1537("04004") != null) {
                                    obj = c0087.m1537("04004");
                                }
                                jSONObject.put("04004", obj);
                            } else {
                                try {
                                    C0064 m1404 = C0065.m1404();
                                    jSONObject.put("04001", C0065.m1403());
                                    jSONObject.put("04002", m1404.m1402());
                                    jSONObject.put("04003", m1404.m1397());
                                    jSONObject.put("04004", m1404.m1400());
                                } catch (Exception unused3) {
                                }
                            }
                        }
                    } else {
                        jSONObject.put("02001", C0066.m1449());
                        jSONObject.put("02002", C0066.m1428());
                        jSONObject.put("02003", C0066.m1450());
                        jSONObject.put("02004", C0066.m1442());
                        jSONObject.put("02005", C0066.m1453());
                        jSONObject.put("02006", C0066.m1437());
                        jSONObject.put("02007", C0066.m1423());
                        jSONObject.put("02018", C0066.m1439());
                        jSONObject.put("02013", C0066.m1431());
                    }
                    m1435 = C0066.m1435();
                    jSONObject.put("02016", m1435);
                    jSONObject.put("02021", C0066.m1420(this.f53));
                    jSONObject.put("02022", C0066.m1429(this.f53));
                    jSONObject.put("02044", C0066.m1421());
                    jSONObject.put("11009", C0080.m1510(this.f53.getApplicationContext()));
                    if (!Engine.loadSuccess) {
                    }
                } catch (Throwable unused4) {
                    return null;
                }
            }
            if (this.f54) {
                jSONObject.put("20004", 1);
            }
            jSONObject.put("11017", jSONObject.toString().length());
            jSONObject.put("20000", this.f55);
            jSONObject.put("11028", WeaponHI.sKSSdkver);
            return jSONObject;
        } catch (Throwable unused5) {
            return null;
        }
    }
}
