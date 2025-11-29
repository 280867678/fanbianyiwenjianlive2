package com.alipay.apmobilesecuritysdk.p014d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p013c.C0955a;
import com.alipay.apmobilesecuritysdk.p015e.C0967e;
import com.alipay.apmobilesecuritysdk.p015e.C0968f;
import com.alipay.apmobilesecuritysdk.p016f.C0972a;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.security.mobile.module.p019b.C1087b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.d.c */
/* loaded from: classes.dex */
public final class C0960c {
    /* renamed from: a */
    public static Map<String, String> m2520a(Context context) {
        C1087b a = C1087b.m1996a();
        HashMap hashMap = new HashMap();
        C0968f a2 = C0967e.m2498a(context);
        String a3 = C1087b.m1995a(context);
        String b = C1087b.m1992b(context);
        String k = C1087b.m1974k(context);
        String m = C1087b.m1970m(context);
        if (a2 != null) {
            if (C1081a.m2018a(a3)) {
                a3 = a2.m2497a();
            }
            if (C1081a.m2018a(b)) {
                b = a2.m2495b();
            }
            if (C1081a.m2018a(k)) {
                k = a2.m2493c();
            }
            if (C1081a.m2018a(m)) {
                m = a2.m2489e();
            }
        }
        C0968f fVar = new C0968f(a3, b, k, "", m);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.m2497a());
                jSONObject.put("imsi", fVar.m2495b());
                jSONObject.put("mac", fVar.m2493c());
                jSONObject.put("bluetoothmac", fVar.m2491d());
                jSONObject.put("gsi", fVar.m2489e());
                String jSONObject2 = jSONObject.toString();
                C0972a.m2445a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                C0972a.m2447a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e) {
                C0955a.m2526a(e);
            }
        }
        hashMap.put("AD1", a3);
        hashMap.put("AD2", b);
        hashMap.put("AD3", C1087b.m1984f(context));
        hashMap.put("AD5", C1087b.m1980h(context));
        hashMap.put("AD6", C1087b.m1978i(context));
        hashMap.put("AD7", C1087b.m1976j(context));
        hashMap.put("AD8", k);
        hashMap.put("AD9", C1087b.m1972l(context));
        hashMap.put("AD10", m);
        hashMap.put("AD11", C1087b.m1989d());
        hashMap.put("AD12", a.m1987e());
        hashMap.put("AD13", C1087b.m1985f());
        hashMap.put("AD14", C1087b.m1981h());
        hashMap.put("AD15", C1087b.m1979i());
        hashMap.put("AD16", C1087b.m1977j());
        hashMap.put("AD17", "");
        hashMap.put("AD19", C1087b.m1968n(context));
        hashMap.put("AD20", C1087b.m1975k());
        hashMap.put("AD22", "");
        hashMap.put("AD23", C1087b.m1964p(context));
        hashMap.put("AD24", C1081a.m2008g(C1087b.m1982g(context)));
        hashMap.put("AD26", C1087b.m1986e(context));
        hashMap.put("AD27", C1087b.m1965p());
        hashMap.put("AD28", C1087b.m1961r());
        hashMap.put("AD29", C1087b.m1957t());
        hashMap.put("AD30", C1087b.m1963q());
        hashMap.put("AD31", C1087b.m1959s());
        hashMap.put("AD32", C1087b.m1969n());
        hashMap.put("AD33", C1087b.m1967o());
        hashMap.put("AD34", C1087b.m1960r(context));
        hashMap.put("AD35", C1087b.m1958s(context));
        hashMap.put("AD36", C1087b.m1962q(context));
        hashMap.put("AD37", C1087b.m1971m());
        hashMap.put("AD38", C1087b.m1973l());
        hashMap.put("AD39", C1087b.m1990c(context));
        hashMap.put("AD40", C1087b.m1988d(context));
        hashMap.put("AD41", C1087b.m1993b());
        hashMap.put("AD42", C1087b.m1991c());
        hashMap.put("AL3", C1087b.m1966o(context));
        return hashMap;
    }
}
