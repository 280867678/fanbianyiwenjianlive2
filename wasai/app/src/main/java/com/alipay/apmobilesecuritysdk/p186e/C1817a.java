package com.alipay.apmobilesecuritysdk.p186e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p184c.C1809a;
import com.alipay.apmobilesecuritysdk.p187f.C1826a;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.a */
/* loaded from: classes.dex */
public final class C1817a {
    /* renamed from: a */
    private static C1818b m16701a(String str) {
        try {
            if (C1831a.m16621a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C1818b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"));
        } catch (Exception e) {
            C1809a.m16718a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m16704a() {
        synchronized (C1817a.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m16703a(Context context) {
        synchronized (C1817a.class) {
            C1826a.m16631a(context, "vkeyid_profiles_v3", "deviceid", "");
            C1826a.m16629a("wxcasxx_v3", "wxcasxx", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m16702a(Context context, C1818b bVar) {
        synchronized (C1817a.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", bVar.m16697a());
                jSONObject.put("deviceInfoHash", bVar.m16696b());
                jSONObject.put("timestamp", bVar.m16695c());
                String jSONObject2 = jSONObject.toString();
                C1826a.m16631a(context, "vkeyid_profiles_v3", "deviceid", jSONObject2);
                C1826a.m16629a("wxcasxx_v3", "wxcasxx", jSONObject2);
            } catch (Exception e) {
                C1809a.m16718a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C1818b m16700b() {
        synchronized (C1817a.class) {
            String a = C1826a.m16630a("wxcasxx_v3", "wxcasxx");
            if (C1831a.m16621a(a)) {
                return null;
            }
            return m16701a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C1818b m16699b(Context context) {
        C1818b a;
        synchronized (C1817a.class) {
            String a2 = C1826a.m16632a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1831a.m16621a(a2)) {
                a2 = C1826a.m16630a("wxcasxx_v3", "wxcasxx");
            }
            a = m16701a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C1818b m16698c(Context context) {
        synchronized (C1817a.class) {
            String a = C1826a.m16632a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1831a.m16621a(a)) {
                return null;
            }
            return m16701a(a);
        }
    }
}
