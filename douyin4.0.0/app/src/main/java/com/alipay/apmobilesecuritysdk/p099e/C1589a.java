package com.alipay.apmobilesecuritysdk.p099e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p097c.C1581a;
import com.alipay.apmobilesecuritysdk.p100f.C1598a;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.a */
/* loaded from: classes.dex */
public final class C1589a {
    /* renamed from: a */
    private static C1590b m33030a(String str) {
        try {
            if (C1603a.m32958a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C1590b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"));
        } catch (Exception e) {
            C1581a.m33047a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m33033a() {
        synchronized (C1589a.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m33032a(Context context) {
        synchronized (C1589a.class) {
            C1598a.m32968a(context, "vkeyid_profiles_v3", "deviceid", "");
            C1598a.m32966a("wxcasxx_v3", "wxcasxx", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m33031a(Context context, C1590b bVar) {
        synchronized (C1589a.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", bVar.f11000a);
                jSONObject.put("deviceInfoHash", bVar.f11001b);
                jSONObject.put("timestamp", bVar.f11002c);
                String jSONObject2 = jSONObject.toString();
                C1598a.m32968a(context, "vkeyid_profiles_v3", "deviceid", jSONObject2);
                C1598a.m32966a("wxcasxx_v3", "wxcasxx", jSONObject2);
            } catch (Exception e) {
                C1581a.m33047a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C1590b m33029b() {
        synchronized (C1589a.class) {
            String a = C1598a.m32967a("wxcasxx_v3", "wxcasxx");
            if (C1603a.m32958a(a)) {
                return null;
            }
            return m33030a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C1590b m33028b(Context context) {
        C1590b a;
        synchronized (C1589a.class) {
            String a2 = C1598a.m32969a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1603a.m32958a(a2)) {
                a2 = C1598a.m32967a("wxcasxx_v3", "wxcasxx");
            }
            a = m33030a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C1590b m33027c(Context context) {
        synchronized (C1589a.class) {
            String a = C1598a.m32969a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1603a.m32958a(a)) {
                return null;
            }
            return m33030a(a);
        }
    }
}
