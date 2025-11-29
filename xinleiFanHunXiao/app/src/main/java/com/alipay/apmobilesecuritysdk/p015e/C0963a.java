package com.alipay.apmobilesecuritysdk.p015e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p013c.C0955a;
import com.alipay.apmobilesecuritysdk.p016f.C0972a;
import com.alipay.sdk.tid.C1035b;
import com.alipay.security.mobile.module.p017a.C1081a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.a */
/* loaded from: classes.dex */
public final class C0963a {
    /* renamed from: a */
    private static C0964b m2509a(String str) {
        try {
            if (C1081a.m2018a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C0964b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString(C1035b.f599f));
        } catch (Exception e) {
            C0955a.m2526a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m2512a() {
        synchronized (C0963a.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m2511a(Context context) {
        synchronized (C0963a.class) {
            C0972a.m2447a(context, "vkeyid_profiles_v3", "deviceid", "");
            C0972a.m2445a("wxcasxx_v3", "wxcasxx", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m2510a(Context context, C0964b bVar) {
        synchronized (C0963a.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", bVar.f195a);
                jSONObject.put("deviceInfoHash", bVar.f196b);
                jSONObject.put(C1035b.f599f, bVar.f197c);
                String jSONObject2 = jSONObject.toString();
                C0972a.m2447a(context, "vkeyid_profiles_v3", "deviceid", jSONObject2);
                C0972a.m2445a("wxcasxx_v3", "wxcasxx", jSONObject2);
            } catch (Exception e) {
                C0955a.m2526a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C0964b m2508b() {
        synchronized (C0963a.class) {
            String a = C0972a.m2446a("wxcasxx_v3", "wxcasxx");
            if (C1081a.m2018a(a)) {
                return null;
            }
            return m2509a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C0964b m2507b(Context context) {
        C0964b a;
        synchronized (C0963a.class) {
            String a2 = C0972a.m2448a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1081a.m2018a(a2)) {
                a2 = C0972a.m2446a("wxcasxx_v3", "wxcasxx");
            }
            a = m2509a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C0964b m2506c(Context context) {
        synchronized (C0963a.class) {
            String a = C0972a.m2448a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1081a.m2018a(a)) {
                return null;
            }
            return m2509a(a);
        }
    }
}
