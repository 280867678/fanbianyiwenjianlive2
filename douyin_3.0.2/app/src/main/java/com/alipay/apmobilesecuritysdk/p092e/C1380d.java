package com.alipay.apmobilesecuritysdk.p092e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p090c.C1369a;
import com.alipay.apmobilesecuritysdk.p093f.C1386a;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.sdk.p106a.C1423b;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.d */
/* loaded from: classes.dex */
public final class C1380d {
    /* renamed from: a */
    private static C1379c m29179a(String str) {
        try {
            if (C1391a.m29114a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C1379c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"), jSONObject.optString("tid"), jSONObject.optString(C1423b.f9594g));
        } catch (Exception e) {
            C1369a.m29203a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m29182a() {
        synchronized (C1380d.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m29181a(Context context) {
        synchronized (C1380d.class) {
            C1386a.m29124a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
            C1386a.m29122a("wxcasxx_v4", "key_wxcasxx_v4", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m29180a(Context context, C1379c cVar) {
        synchronized (C1380d.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", cVar.f9473a);
                jSONObject.put("deviceInfoHash", cVar.f9474b);
                jSONObject.put("timestamp", cVar.f9475c);
                jSONObject.put("tid", cVar.f9476d);
                jSONObject.put(C1423b.f9594g, cVar.f9477e);
                String jSONObject2 = jSONObject.toString();
                C1386a.m29124a(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject2);
                C1386a.m29122a("wxcasxx_v4", "key_wxcasxx_v4", jSONObject2);
            } catch (Exception e) {
                C1369a.m29203a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C1379c m29178b() {
        synchronized (C1380d.class) {
            String a = C1386a.m29123a("wxcasxx_v4", "key_wxcasxx_v4");
            if (C1391a.m29114a(a)) {
                return null;
            }
            return m29179a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C1379c m29177b(Context context) {
        C1379c a;
        synchronized (C1380d.class) {
            String a2 = C1386a.m29125a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1391a.m29114a(a2)) {
                a2 = C1386a.m29123a("wxcasxx_v4", "key_wxcasxx_v4");
            }
            a = m29179a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C1379c m29176c(Context context) {
        synchronized (C1380d.class) {
            String a = C1386a.m29125a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C1391a.m29114a(a)) {
                return null;
            }
            return m29179a(a);
        }
    }
}
