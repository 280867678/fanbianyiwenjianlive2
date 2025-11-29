package com.alipay.apmobilesecuritysdk.p064e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p062c.C2666a;
import com.alipay.apmobilesecuritysdk.p065f.C2683a;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.sdk.p087h.C2779d;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.a */
/* loaded from: classes2.dex */
public final class C2674a {
    /* renamed from: a */
    private static C2675b m67076a(String str) {
        try {
            if (C2688a.m67004a(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C2675b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString(C2779d.f5701f));
        } catch (Exception e) {
            C2666a.m67093a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m67079a() {
        synchronized (C2674a.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m67078a(Context context) {
        synchronized (C2674a.class) {
            C2683a.m67014a(context, "vkeyid_profiles_v3", "deviceid", "");
            C2683a.m67012a("wxcasxx_v3", "wxcasxx", "");
        }
    }

    /* renamed from: a */
    public static synchronized void m67077a(Context context, C2675b bVar) {
        synchronized (C2674a.class) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("apdid", bVar.f5242a);
                jSONObject.put("deviceInfoHash", bVar.f5243b);
                jSONObject.put(C2779d.f5701f, bVar.f5244c);
                String jSONObject2 = jSONObject.toString();
                C2683a.m67014a(context, "vkeyid_profiles_v3", "deviceid", jSONObject2);
                C2683a.m67012a("wxcasxx_v3", "wxcasxx", jSONObject2);
            } catch (Exception e) {
                C2666a.m67093a(e);
            }
        }
    }

    /* renamed from: b */
    public static synchronized C2675b m67075b() {
        synchronized (C2674a.class) {
            String a = C2683a.m67013a("wxcasxx_v3", "wxcasxx");
            if (C2688a.m67004a(a)) {
                return null;
            }
            return m67076a(a);
        }
    }

    /* renamed from: b */
    public static synchronized C2675b m67074b(Context context) {
        C2675b a;
        synchronized (C2674a.class) {
            String a2 = C2683a.m67015a(context, "vkeyid_profiles_v3", "deviceid");
            if (C2688a.m67004a(a2)) {
                a2 = C2683a.m67013a("wxcasxx_v3", "wxcasxx");
            }
            a = m67076a(a2);
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized C2675b m67073c(Context context) {
        synchronized (C2674a.class) {
            String a = C2683a.m67015a(context, "vkeyid_profiles_v3", "deviceid");
            if (C2688a.m67004a(a)) {
                return null;
            }
            return m67076a(a);
        }
    }
}
