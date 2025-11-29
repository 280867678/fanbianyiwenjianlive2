package com.alipay.apmobilesecuritysdk.p092e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p090c.C1369a;
import com.alipay.apmobilesecuritysdk.p093f.C1386a;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.a */
/* loaded from: classes.dex */
public final class C1377a {
    /* renamed from: a */
    private static C1378b m29186a(String str) {
        try {
            if (C1391a.m29114a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C1378b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"));
        } catch (Exception e) {
            C1369a.m29203a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m29189a() {
        synchronized (C1377a.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m29188a(Context context) {
        synchronized (C1377a.class) {
            C1386a.m29124a(context, "vkeyid_profiles_v3", "deviceid", "");
            C1386a.m29122a("wxcasxx_v3", "wxcasxx", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m29187a(Context context, C1378b bVar) {
        synchronized (C1377a.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", bVar.f9470a);
                jSONObject.put("deviceInfoHash", bVar.f9471b);
                jSONObject.put("timestamp", bVar.f9472c);
                String jSONObject2 = jSONObject.toString();
                C1386a.m29124a(context, "vkeyid_profiles_v3", "deviceid", jSONObject2);
                C1386a.m29122a("wxcasxx_v3", "wxcasxx", jSONObject2);
            } catch (Exception e) {
                C1369a.m29203a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C1378b m29185b() {
        synchronized (C1377a.class) {
            String a = C1386a.m29123a("wxcasxx_v3", "wxcasxx");
            if (C1391a.m29114a(a)) {
                return null;
            }
            return m29186a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C1378b m29184b(Context context) {
        C1378b a;
        synchronized (C1377a.class) {
            String a2 = C1386a.m29125a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1391a.m29114a(a2)) {
                a2 = C1386a.m29123a("wxcasxx_v3", "wxcasxx");
            }
            a = m29186a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C1378b m29183c(Context context) {
        synchronized (C1377a.class) {
            String a = C1386a.m29125a(context, "vkeyid_profiles_v3", "deviceid");
            if (C1391a.m29114a(a)) {
                return null;
            }
            return m29186a(a);
        }
    }
}
