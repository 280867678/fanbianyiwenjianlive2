package com.alipay.apmobilesecuritysdk.p186e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p184c.C1809a;
import com.alipay.apmobilesecuritysdk.p187f.C1826a;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.d */
/* loaded from: classes.dex */
public final class C1820d {
    /* renamed from: a */
    private static C1819c m16686a(String str) {
        try {
            if (C1831a.m16621a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C1819c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"), jSONObject.optString("tid"), jSONObject.optString("utdid"));
        } catch (Exception e) {
            C1809a.m16718a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m16689a() {
        synchronized (C1820d.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m16688a(Context context) {
        synchronized (C1820d.class) {
            C1826a.m16631a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
            C1826a.m16629a("wxcasxx_v4", "key_wxcasxx_v4", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m16687a(Context context, C1819c cVar) {
        synchronized (C1820d.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", cVar.m16694a());
                jSONObject.put("deviceInfoHash", cVar.m16693b());
                jSONObject.put("timestamp", cVar.m16692c());
                jSONObject.put("tid", cVar.m16691d());
                jSONObject.put("utdid", cVar.m16690e());
                String jSONObject2 = jSONObject.toString();
                C1826a.m16631a(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject2);
                C1826a.m16629a("wxcasxx_v4", "key_wxcasxx_v4", jSONObject2);
            } catch (Exception e) {
                C1809a.m16718a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C1819c m16685b() {
        synchronized (C1820d.class) {
            String a = C1826a.m16630a("wxcasxx_v4", "key_wxcasxx_v4");
            if (C1831a.m16621a(a)) {
                return null;
            }
            return m16686a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C1819c m16684b(Context context) {
        C1819c a;
        synchronized (C1820d.class) {
            String a2 = C1826a.m16632a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1831a.m16621a(a2)) {
                a2 = C1826a.m16630a("wxcasxx_v4", "key_wxcasxx_v4");
            }
            a = m16686a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C1819c m16683c(Context context) {
        synchronized (C1820d.class) {
            String a = C1826a.m16632a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1831a.m16621a(a)) {
                return null;
            }
            return m16686a(a);
        }
    }
}
