package com.alipay.apmobilesecuritysdk.p044e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p042c.C0909a;
import com.alipay.apmobilesecuritysdk.p045f.C0926a;
import com.alipay.security.mobile.module.p046a.C1027a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.d */
public final class C0920d {
    /* renamed from: a */
    private static C0919c m974a(String str) {
        try {
            if (C1027a.m1466a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C0919c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"), jSONObject.optString("tid"), jSONObject.optString("utdid"));
        } catch (Exception e) {
            C0909a.m953a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m975a() {
        synchronized (C0920d.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m976a(Context context) {
        synchronized (C0920d.class) {
            C0926a.m1033a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
            C0926a.m1034a("wxcasxx_v4", "key_wxcasxx_v4", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m977a(Context context, C0919c cVar) {
        synchronized (C0920d.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", cVar.f865a);
                jSONObject.put("deviceInfoHash", cVar.f866b);
                jSONObject.put("timestamp", cVar.f867c);
                jSONObject.put("tid", cVar.f868d);
                jSONObject.put("utdid", cVar.f869e);
                String jSONObject2 = jSONObject.toString();
                C0926a.m1033a(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject2);
                C0926a.m1034a("wxcasxx_v4", "key_wxcasxx_v4", jSONObject2);
            } catch (Exception e) {
                C0909a.m953a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C0919c m978b() {
        synchronized (C0920d.class) {
            String a = C0926a.m1032a("wxcasxx_v4", "key_wxcasxx_v4");
            if (C1027a.m1466a(a)) {
                return null;
            }
            return m974a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C0919c m979b(Context context) {
        C0919c a;
        synchronized (C0920d.class) {
            String a2 = C0926a.m1031a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1027a.m1466a(a2)) {
                a2 = C0926a.m1032a("wxcasxx_v4", "key_wxcasxx_v4");
            }
            a = m974a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C0919c m980c(Context context) {
        synchronized (C0920d.class) {
            String a = C0926a.m1031a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1027a.m1466a(a)) {
                return null;
            }
            return m974a(a);
        }
    }
}
