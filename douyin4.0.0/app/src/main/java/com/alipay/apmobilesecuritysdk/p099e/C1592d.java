package com.alipay.apmobilesecuritysdk.p099e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p097c.C1581a;
import com.alipay.apmobilesecuritysdk.p100f.C1598a;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.sdk.p113a.C1635b;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.d */
/* loaded from: classes.dex */
public final class C1592d {
    /* renamed from: a */
    private static C1591c m33023a(String str) {
        try {
            if (C1603a.m32958a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C1591c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"), jSONObject.optString("tid"), jSONObject.optString(C1635b.f11124g));
        } catch (Exception e) {
            C1581a.m33047a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m33026a() {
        synchronized (C1592d.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m33025a(Context context) {
        synchronized (C1592d.class) {
            C1598a.m32968a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
            C1598a.m32966a("wxcasxx_v4", "key_wxcasxx_v4", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m33024a(Context context, C1591c cVar) {
        synchronized (C1592d.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", cVar.f11003a);
                jSONObject.put("deviceInfoHash", cVar.f11004b);
                jSONObject.put("timestamp", cVar.f11005c);
                jSONObject.put("tid", cVar.f11006d);
                jSONObject.put(C1635b.f11124g, cVar.f11007e);
                String jSONObject2 = jSONObject.toString();
                C1598a.m32968a(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject2);
                C1598a.m32966a("wxcasxx_v4", "key_wxcasxx_v4", jSONObject2);
            } catch (Exception e) {
                C1581a.m33047a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C1591c m33022b() {
        synchronized (C1592d.class) {
            String a = C1598a.m32967a("wxcasxx_v4", "key_wxcasxx_v4");
            if (C1603a.m32958a(a)) {
                return null;
            }
            return m33023a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C1591c m33021b(Context context) {
        C1591c a;
        synchronized (C1592d.class) {
            String a2 = C1598a.m32969a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1603a.m32958a(a2)) {
                a2 = C1598a.m32967a("wxcasxx_v4", "key_wxcasxx_v4");
            }
            a = m33023a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C1591c m33020c(Context context) {
        synchronized (C1592d.class) {
            String a = C1598a.m32969a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1603a.m32958a(a)) {
                return null;
            }
            return m33023a(a);
        }
    }
}
