package com.kuaishou.weapon.p0;

import android.content.Context;
import com.kwad.sdk.c.b;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼˊ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0099 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f68;

    /* renamed from: ʼ  reason: contains not printable characters */
    public int f69;

    public C0099(Context context, int i) {
        this.f68 = context;
        this.f69 = i;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1555(String str) {
        JSONObject m1556;
        try {
            JSONObject m1567 = new C0104(str, C0102.f82).m1567(this.f68);
            if (m1567 == null || (m1556 = m1556()) == null) {
                return null;
            }
            m1567.put("module_section", m1556);
            return m1567.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1556() {
        JSONArray m1899;
        try {
            System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            if (C0145.m1703(this.f68).m1706(C0145.f329, 1) == 1 && (m1899 = new C0181().m1899(this.f68)) != null && m1899.length() > 0) {
                jSONObject.put("10000", m1899);
                try {
                    jSONObject.put("11203", C0204.m2172(b.t().p()));
                    jSONObject.put("11301", C0204.m2181(b.t().q()));
                    jSONObject.put("11302", C0204.m2181(b.t().r()));
                    jSONObject.put("11303", C0204.m2181(b.t().s()));
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        } catch (Throwable unused2) {
        }
        return null;
    }
}
