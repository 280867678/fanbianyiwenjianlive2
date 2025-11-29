package com.alipay.apmobilesecuritysdk.p322d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p321c.C2532a;
import com.alipay.apmobilesecuritysdk.p323e.C2544e;
import com.alipay.apmobilesecuritysdk.p323e.C2545f;
import com.alipay.apmobilesecuritysdk.p324f.C2549a;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.security.mobile.module.p327b.C2660b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.d.c */
/* loaded from: classes.dex */
public final class C2537c {
    /* renamed from: a */
    public static Map<String, String> m35804a(Context context) {
        C2660b a = C2660b.m35299a();
        HashMap hashMap = new HashMap();
        C2545f a2 = C2544e.m35782a(context);
        String a3 = C2660b.m35298a(context);
        String b = C2660b.m35295b(context);
        String k = C2660b.m35277k(context);
        String m = C2660b.m35273m(context);
        if (a2 != null) {
            if (C2654a.m35321a(a3)) {
                a3 = a2.m35781a();
            }
            if (C2654a.m35321a(b)) {
                b = a2.m35779b();
            }
            if (C2654a.m35321a(k)) {
                k = a2.m35777c();
            }
            if (C2654a.m35321a(m)) {
                m = a2.m35773e();
            }
        }
        C2545f fVar = new C2545f(a3, b, k, "", m);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.m35781a());
                jSONObject.put("imsi", fVar.m35779b());
                jSONObject.put("mac", fVar.m35777c());
                jSONObject.put("bluetoothmac", fVar.m35775d());
                jSONObject.put("gsi", fVar.m35773e());
                String jSONObject2 = jSONObject.toString();
                C2549a.m35729a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                C2549a.m35731a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e) {
                C2532a.m35810a(e);
            }
        }
        hashMap.put("AD1", a3);
        hashMap.put("AD2", b);
        hashMap.put("AD3", C2660b.m35287f(context));
        hashMap.put("AD5", C2660b.m35283h(context));
        hashMap.put("AD6", C2660b.m35281i(context));
        hashMap.put("AD7", C2660b.m35279j(context));
        hashMap.put("AD8", k);
        hashMap.put("AD9", C2660b.m35275l(context));
        hashMap.put("AD10", m);
        hashMap.put("AD11", C2660b.m35292d());
        hashMap.put("AD12", a.m35290e());
        hashMap.put("AD13", C2660b.m35288f());
        hashMap.put("AD14", C2660b.m35284h());
        hashMap.put("AD15", C2660b.m35282i());
        hashMap.put("AD16", C2660b.m35280j());
        hashMap.put("AD17", "");
        hashMap.put("AD19", C2660b.m35271n(context));
        hashMap.put("AD20", C2660b.m35278k());
        hashMap.put("AD22", "");
        hashMap.put("AD23", C2660b.m35267p(context));
        hashMap.put("AD24", C2654a.m35311g(C2660b.m35285g(context)));
        hashMap.put("AD26", C2660b.m35289e(context));
        hashMap.put("AD27", C2660b.m35268p());
        hashMap.put("AD28", C2660b.m35264r());
        hashMap.put("AD29", C2660b.m35260t());
        hashMap.put("AD30", C2660b.m35266q());
        hashMap.put("AD31", C2660b.m35262s());
        hashMap.put("AD32", C2660b.m35272n());
        hashMap.put("AD33", C2660b.m35270o());
        hashMap.put("AD34", C2660b.m35263r(context));
        hashMap.put("AD35", C2660b.m35261s(context));
        hashMap.put("AD36", C2660b.m35265q(context));
        hashMap.put("AD37", C2660b.m35274m());
        hashMap.put("AD38", C2660b.m35276l());
        hashMap.put("AD39", C2660b.m35293c(context));
        hashMap.put("AD40", C2660b.m35291d(context));
        hashMap.put("AD41", C2660b.m35296b());
        hashMap.put("AD42", C2660b.m35294c());
        hashMap.put("AL3", C2660b.m35269o(context));
        return hashMap;
    }
}
