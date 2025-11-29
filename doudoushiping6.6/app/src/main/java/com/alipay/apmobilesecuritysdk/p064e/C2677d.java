package com.alipay.apmobilesecuritysdk.p064e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p062c.C2666a;
import com.alipay.apmobilesecuritysdk.p065f.C2683a;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.sdk.p078a.C2720b;
import com.alipay.sdk.p087h.C2779d;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.d */
/* loaded from: classes2.dex */
public final class C2677d {
    /* renamed from: a */
    private static C2676c m67069a(String str) {
        try {
            if (C2688a.m67004a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C2676c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString(C2779d.f5701f), jSONObject.optString("tid"), jSONObject.optString(C2720b.f5366g));
        } catch (Exception e) {
            C2666a.m67093a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m67072a() {
        synchronized (C2677d.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m67071a(Context context) {
        synchronized (C2677d.class) {
            C2683a.m67014a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
            C2683a.m67012a("wxcasxx_v4", "key_wxcasxx_v4", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m67070a(Context context, C2676c cVar) {
        synchronized (C2677d.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", cVar.f5245a);
                jSONObject.put("deviceInfoHash", cVar.f5246b);
                jSONObject.put(C2779d.f5701f, cVar.f5247c);
                jSONObject.put("tid", cVar.f5248d);
                jSONObject.put(C2720b.f5366g, cVar.f5249e);
                String jSONObject2 = jSONObject.toString();
                C2683a.m67014a(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject2);
                C2683a.m67012a("wxcasxx_v4", "key_wxcasxx_v4", jSONObject2);
            } catch (Exception e) {
                C2666a.m67093a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C2676c m67068b() {
        synchronized (C2677d.class) {
            String a = C2683a.m67013a("wxcasxx_v4", "key_wxcasxx_v4");
            if (C2688a.m67004a(a)) {
                return null;
            }
            return m67069a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C2676c m67067b(Context context) {
        C2676c a;
        synchronized (C2677d.class) {
            String a2 = C2683a.m67015a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C2688a.m67004a(a2)) {
                a2 = C2683a.m67013a("wxcasxx_v4", "key_wxcasxx_v4");
            }
            a = m67069a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C2676c m67066c(Context context) {
        synchronized (C2677d.class) {
            String a = C2683a.m67015a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C2688a.m67004a(a)) {
                return null;
            }
            return m67069a(a);
        }
    }
}
