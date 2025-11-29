package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import c.a.c.a.a.b.b;
import com.alipay.apmobilesecuritysdk.e.e;
import com.alipay.apmobilesecuritysdk.e.f;
import com.alipay.apmobilesecuritysdk.f.a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c {
    public static Map<String, String> a(Context context) {
        b b2 = b.b();
        HashMap hashMap = new HashMap();
        f a2 = e.a(context);
        String a3 = b.a(context);
        String b3 = b.b(context);
        String k = b.k(context);
        String m = b.m(context);
        if (a2 != null) {
            if (c.a.c.a.a.a.b.a(a3)) {
                a3 = a2.a();
            }
            if (c.a.c.a.a.a.b.a(b3)) {
                b3 = a2.b();
            }
            if (c.a.c.a.a.a.b.a(k)) {
                k = a2.c();
            }
            if (c.a.c.a.a.a.b.a(m)) {
                m = a2.e();
            }
        }
        f fVar = new f(a3, b3, k, "", m);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.a());
                jSONObject.put("imsi", fVar.b());
                jSONObject.put("mac", fVar.c());
                jSONObject.put("bluetoothmac", fVar.d());
                jSONObject.put("gsi", fVar.e());
                String jSONObject2 = jSONObject.toString();
                a.a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                a.a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e) {
                com.alipay.apmobilesecuritysdk.c.a.a(e);
            }
        }
        hashMap.put("AD1", a3);
        hashMap.put("AD2", b3);
        hashMap.put("AD3", b.f(context));
        hashMap.put("AD5", b.h(context));
        hashMap.put("AD6", b.i(context));
        hashMap.put("AD7", b.j(context));
        hashMap.put("AD8", k);
        hashMap.put("AD9", b.l(context));
        hashMap.put("AD10", m);
        hashMap.put("AD11", b.e());
        hashMap.put("AD12", b2.a());
        hashMap.put("AD13", b.f());
        hashMap.put("AD14", b.h());
        hashMap.put("AD15", b.i());
        hashMap.put("AD16", b.j());
        hashMap.put("AD17", "");
        hashMap.put("AD19", b.n(context));
        hashMap.put("AD20", b.k());
        hashMap.put("AD22", "");
        hashMap.put("AD23", b.p(context));
        hashMap.put("AD24", c.a.c.a.a.a.b.g(b.g(context)));
        hashMap.put("AD26", b.e(context));
        hashMap.put("AD27", b.p());
        hashMap.put("AD28", b.r());
        hashMap.put("AD29", b.t());
        hashMap.put("AD30", b.q());
        hashMap.put("AD31", b.s());
        hashMap.put("AD32", b.n());
        hashMap.put("AD33", b.o());
        hashMap.put("AD34", b.r(context));
        hashMap.put("AD35", b.s(context));
        hashMap.put("AD36", b.q(context));
        hashMap.put("AD37", b.m());
        hashMap.put("AD38", b.l());
        hashMap.put("AD39", b.c(context));
        hashMap.put("AD40", b.d(context));
        hashMap.put("AD41", b.c());
        hashMap.put("AD42", b.d());
        hashMap.put("AL3", b.o(context));
        return hashMap;
    }
}
