package com.alipay.apmobilesecuritysdk.p044e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p042c.C0909a;
import com.alipay.apmobilesecuritysdk.p045f.C0926a;
import com.alipay.security.mobile.module.p046a.C1027a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.a */
public final class C0917a {
    /* renamed from: a */
    private static C0918b m967a(String str) {
        try {
            if (C1027a.m1466a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C0918b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"));
        } catch (Exception e) {
            C0909a.m953a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m968a() {
        synchronized (C0917a.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m969a(Context context) {
        synchronized (C0917a.class) {
            C0926a.m1033a(context, "vkeyid_profiles_v3", "deviceid", "");
            C0926a.m1034a("wxcasxx_v3", "wxcasxx", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m970a(Context context, C0918b bVar) {
        synchronized (C0917a.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", bVar.f862a);
                jSONObject.put("deviceInfoHash", bVar.f863b);
                jSONObject.put("timestamp", bVar.f864c);
                String jSONObject2 = jSONObject.toString();
                C0926a.m1033a(context, "vkeyid_profiles_v3", "deviceid", jSONObject2);
                C0926a.m1034a("wxcasxx_v3", "wxcasxx", jSONObject2);
            } catch (Exception e) {
                C0909a.m953a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C0918b m971b() {
        synchronized (C0917a.class) {
            String a = C0926a.m1032a("wxcasxx_v3", "wxcasxx");
            if (C1027a.m1466a(a)) {
                return null;
            }
            return m967a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C0918b m972b(Context context) {
        C0918b a;
        synchronized (C0917a.class) {
            String a2 = C0926a.m1031a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1027a.m1466a(a2)) {
                a2 = C0926a.m1032a("wxcasxx_v3", "wxcasxx");
            }
            a = m967a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C0918b m973c(Context context) {
        synchronized (C0917a.class) {
            String a = C0926a.m1031a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1027a.m1466a(a)) {
                return null;
            }
            return m967a(a);
        }
    }
}
