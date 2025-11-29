package com.alipay.apmobilesecuritysdk.p015e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p013c.C0955a;
import com.alipay.apmobilesecuritysdk.p016f.C0972a;
import com.alipay.sdk.cons.C1002b;
import com.alipay.sdk.tid.C1035b;
import com.alipay.security.mobile.module.p017a.C1081a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.d */
/* loaded from: classes.dex */
public final class C0966d {
    /* renamed from: a */
    private static C0965c m2375a(String str) {
        try {
            if (C1081a.m1891a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C0965c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString(C1035b.f599f), jSONObject.optString("tid"), jSONObject.optString(C1002b.f438g));
        } catch (Exception e) {
            C0955a.m2399a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m2378a() {
        synchronized (C0966d.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m2377a(Context context) {
        synchronized (C0966d.class) {
            C0972a.m2320a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
            C0972a.m2318a("wxcasxx_v4", "key_wxcasxx_v4", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m2376a(Context context, C0965c cVar) {
        synchronized (C0966d.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", cVar.f198a);
                jSONObject.put("deviceInfoHash", cVar.f199b);
                jSONObject.put(C1035b.f599f, cVar.f200c);
                jSONObject.put("tid", cVar.f201d);
                jSONObject.put(C1002b.f438g, cVar.f202e);
                String jSONObject2 = jSONObject.toString();
                C0972a.m2320a(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject2);
                C0972a.m2318a("wxcasxx_v4", "key_wxcasxx_v4", jSONObject2);
            } catch (Exception e) {
                C0955a.m2399a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C0965c m2374b() {
        synchronized (C0966d.class) {
            String a = C0972a.m2319a("wxcasxx_v4", "key_wxcasxx_v4");
            if (C1081a.m1891a(a)) {
                return null;
            }
            return m2375a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C0965c m2373b(Context context) {
        C0965c a;
        synchronized (C0966d.class) {
            String a2 = C0972a.m2321a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1081a.m1891a(a2)) {
                a2 = C0972a.m2319a("wxcasxx_v4", "key_wxcasxx_v4");
            }
            a = m2375a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C0965c m2372c(Context context) {
        synchronized (C0966d.class) {
            String a = C0972a.m2321a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1081a.m1891a(a)) {
                return null;
            }
            return m2375a(a);
        }
    }
}
