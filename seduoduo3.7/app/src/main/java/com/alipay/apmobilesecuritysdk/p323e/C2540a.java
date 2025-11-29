package com.alipay.apmobilesecuritysdk.p323e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p321c.C2532a;
import com.alipay.apmobilesecuritysdk.p324f.C2549a;
import com.alipay.security.mobile.module.p325a.C2654a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.a */
/* loaded from: classes.dex */
public final class C2540a {
    /* renamed from: a */
    public static C2541b m35793a(String str) {
        try {
            if (C2654a.m35321a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C2541b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"));
        } catch (Exception e) {
            C2532a.m35810a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m35796a() {
        synchronized (C2540a.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m35795a(Context context) {
        synchronized (C2540a.class) {
            C2549a.m35731a(context, "vkeyid_profiles_v3", "deviceid", "");
            C2549a.m35729a("wxcasxx_v3", "wxcasxx", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m35794a(Context context, C2541b bVar) {
        synchronized (C2540a.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", bVar.f8713a);
                jSONObject.put("deviceInfoHash", bVar.f8714b);
                jSONObject.put("timestamp", bVar.f8715c);
                String jSONObject2 = jSONObject.toString();
                C2549a.m35731a(context, "vkeyid_profiles_v3", "deviceid", jSONObject2);
                C2549a.m35729a("wxcasxx_v3", "wxcasxx", jSONObject2);
            } catch (Exception e) {
                C2532a.m35810a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C2541b m35792b() {
        synchronized (C2540a.class) {
            String a = C2549a.m35730a("wxcasxx_v3", "wxcasxx");
            if (C2654a.m35321a(a)) {
                return null;
            }
            return m35793a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C2541b m35791b(Context context) {
        C2541b a;
        synchronized (C2540a.class) {
            String a2 = C2549a.m35732a(context, "vkeyid_profiles_v3", "deviceid");
            if (C2654a.m35321a(a2)) {
                a2 = C2549a.m35730a("wxcasxx_v3", "wxcasxx");
            }
            a = m35793a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C2541b m35790c(Context context) {
        synchronized (C2540a.class) {
            String a = C2549a.m35732a(context, "vkeyid_profiles_v3", "deviceid");
            if (C2654a.m35321a(a)) {
                return null;
            }
            return m35793a(a);
        }
    }
}
