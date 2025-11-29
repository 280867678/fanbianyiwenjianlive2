package com.kuaishou.weapon.p0;

import android.content.Context;
import com.kwad.sdk.c.b;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼˋ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0100 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f70;

    /* renamed from: ʼ  reason: contains not printable characters */
    public int f71;

    public C0100(Context context, int i) {
        this.f70 = context;
        this.f71 = i;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1557(String str) {
        JSONObject m1558;
        try {
            JSONObject m1567 = new C0104(str, C0102.f82).m1567(this.f70);
            if (m1567 == null || (m1558 = m1558()) == null) {
                return null;
            }
            m1567.put("module_section", m1558);
            return m1567.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1558() {
        JSONArray m1896;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            int m1706 = C0145.m1703(this.f70).m1706(C0145.f310, 0);
            C0145 m1703 = C0145.m1703(this.f70);
            boolean m1722 = m1703.m1722("a1_p_s_p_s");
            boolean m17222 = m1703.m1722("a1_p_s_p_s_c_b");
            if (m1706 == 1 && ((m1722 || m17222) && (m1896 = new C0179(this.f70).m1896(0)) != null)) {
                jSONObject.put("10000", m1896);
                try {
                    jSONObject.put("11301", C0204.m2181(b.t().q()));
                    jSONObject.put("11302", C0204.m2181(b.t().r()));
                    jSONObject.put("11303", C0204.m2181(b.t().s()));
                } catch (Throwable unused) {
                }
                jSONObject.put("11007", System.currentTimeMillis() - currentTimeMillis);
                jSONObject.put("11017", jSONObject.toString().length());
                return jSONObject;
            }
        } catch (Throwable unused2) {
        }
        return null;
    }
}
