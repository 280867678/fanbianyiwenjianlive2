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
    public static Map<String, String> m2393a(Context context) {
        C1087b a = C1087b.m1869a();
        HashMap hashMap = new HashMap();
        C0968f a2 = C0967e.m2371a(context);
        String a3 = C1087b.m1868a(context);
        String b = C1087b.m1865b(context);
        String k = C1087b.m1847k(context);
        String m = C1087b.m1843m(context);
        if (a2 != null) {
            if (C1081a.m1891a(a3)) {
                a3 = a2.m2370a();
            }
            if (C1081a.m1891a(b)) {
                b = a2.m2368b();
            }
            if (C1081a.m1891a(k)) {
                k = a2.m2366c();
            }
            if (C1081a.m1891a(m)) {
                m = a2.m2362e();
            }
        }
        C0968f fVar = new C0968f(a3, b, k, "", m);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.m2370a());
                jSONObject.put("imsi", fVar.m2368b());
                jSONObject.put("mac", fVar.m2366c());
                jSONObject.put("bluetoothmac", fVar.m2364d());
                jSONObject.put("gsi", fVar.m2362e());
                String jSONObject2 = jSONObject.toString();
                C0972a.m2318a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                C0972a.m2320a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e) {
                C0955a.m2399a(e);
            }
        }
        hashMap.put("AD1", a3);
        hashMap.put("AD2", b);
        hashMap.put("AD3", C1087b.m1857f(context));
        hashMap.put("AD5", C1087b.m1853h(context));
        hashMap.put("AD6", C1087b.m1851i(context));
        hashMap.put("AD7", C1087b.m1849j(context));
        hashMap.put("AD8", k);
        hashMap.put("AD9", C1087b.m1845l(context));
        hashMap.put("AD10", m);
        hashMap.put("AD11", C1087b.m1862d());
        hashMap.put("AD12", a.m1860e());
        hashMap.put("AD13", C1087b.m1858f());
        hashMap.put("AD14", C1087b.m1854h());
        hashMap.put("AD15", C1087b.m1852i());
        hashMap.put("AD16", C1087b.m1850j());
        hashMap.put("AD17", "");
        hashMap.put("AD19", C1087b.m1841n(context));
        hashMap.put("AD20", C1087b.m1848k());
        hashMap.put("AD22", "");
        hashMap.put("AD23", C1087b.m1837p(context));
        hashMap.put("AD24", C1081a.m1881g(C1087b.m1855g(context)));
        hashMap.put("AD26", C1087b.m1859e(context));
        hashMap.put("AD27", C1087b.m1838p());
        hashMap.put("AD28", C1087b.m1834r());
        hashMap.put("AD29", C1087b.m1830t());
        hashMap.put("AD30", C1087b.m1836q());
        hashMap.put("AD31", C1087b.m1832s());
        hashMap.put("AD32", C1087b.m1842n());
        hashMap.put("AD33", C1087b.m1840o());
        hashMap.put("AD34", C1087b.m1833r(context));
        hashMap.put("AD35", C1087b.m1831s(context));
        hashMap.put("AD36", C1087b.m1835q(context));
        hashMap.put("AD37", C1087b.m1844m());
        hashMap.put("AD38", C1087b.m1846l());
        hashMap.put("AD39", C1087b.m1863c(context));
        hashMap.put("AD40", C1087b.m1861d(context));
        hashMap.put("AD41", C1087b.m1866b());
        hashMap.put("AD42", C1087b.m1864c());
        hashMap.put("AL3", C1087b.m1839o(context));
        return hashMap;
    }
}
