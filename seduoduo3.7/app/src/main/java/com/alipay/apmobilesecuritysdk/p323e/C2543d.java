package com.alipay.apmobilesecuritysdk.p323e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p321c.C2532a;
import com.alipay.apmobilesecuritysdk.p324f.C2549a;
import com.alipay.security.mobile.module.p325a.C2654a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.d */
/* loaded from: classes.dex */
public final class C2543d {
    /* renamed from: a */
    public static C2542c m35786a(String str) {
        try {
            if (C2654a.m35321a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C2542c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"), jSONObject.optString("tid"), jSONObject.optString("utdid"));
        } catch (Exception e) {
            C2532a.m35810a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m35789a() {
        synchronized (C2543d.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m35788a(Context context) {
        synchronized (C2543d.class) {
            C2549a.m35731a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
            C2549a.m35729a("wxcasxx_v4", "key_wxcasxx_v4", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m35787a(Context context, C2542c cVar) {
        synchronized (C2543d.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", cVar.f8716a);
                jSONObject.put("deviceInfoHash", cVar.f8717b);
                jSONObject.put("timestamp", cVar.f8718c);
                jSONObject.put("tid", cVar.f8719d);
                jSONObject.put("utdid", cVar.f8720e);
                String jSONObject2 = jSONObject.toString();
                C2549a.m35731a(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject2);
                C2549a.m35729a("wxcasxx_v4", "key_wxcasxx_v4", jSONObject2);
            } catch (Exception e) {
                C2532a.m35810a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C2542c m35785b() {
        synchronized (C2543d.class) {
            String a = C2549a.m35730a("wxcasxx_v4", "key_wxcasxx_v4");
            if (C2654a.m35321a(a)) {
                return null;
            }
            return m35786a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C2542c m35784b(Context context) {
        C2542c a;
        synchronized (C2543d.class) {
            String a2 = C2549a.m35732a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C2654a.m35321a(a2)) {
                a2 = C2549a.m35730a("wxcasxx_v4", "key_wxcasxx_v4");
            }
            a = m35786a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C2542c m35783c(Context context) {
        synchronized (C2543d.class) {
            String a = C2549a.m35732a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C2654a.m35321a(a)) {
                return null;
            }
            return m35786a(a);
        }
    }
}
