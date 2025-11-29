package com.alipay.apmobilesecuritysdk.p043d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p042c.C0909a;
import com.alipay.apmobilesecuritysdk.p044e.C0921e;
import com.alipay.apmobilesecuritysdk.p044e.C0922f;
import com.alipay.apmobilesecuritysdk.p045f.C0926a;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.security.mobile.module.p048b.C1033b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.d.c */
public final class C0914c {
    /* renamed from: a */
    public static Map<String, String> m959a(Context context) {
        C1033b a = C1033b.m1486a();
        HashMap hashMap = new HashMap();
        C0922f a2 = C0921e.m981a(context);
        String a3 = C1033b.m1487a(context);
        String b = C1033b.m1490b(context);
        String k = C1033b.m1507k(context);
        String m = C1033b.m1511m(context);
        if (a2 != null) {
            if (C1027a.m1466a(a3)) {
                a3 = a2.mo12593a();
            }
            if (C1027a.m1466a(b)) {
                b = a2.mo12595b();
            }
            if (C1027a.m1466a(k)) {
                k = a2.mo12597c();
            }
            if (C1027a.m1466a(m)) {
                m = a2.mo12601e();
            }
        }
        C0922f fVar = new C0922f(a3, b, k, "", m);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.mo12593a());
                jSONObject.put("imsi", fVar.mo12595b());
                jSONObject.put("mac", fVar.mo12597c());
                jSONObject.put("bluetoothmac", fVar.mo12599d());
                jSONObject.put("gsi", fVar.mo12601e());
                String jSONObject2 = jSONObject.toString();
                C0926a.m1034a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                C0926a.m1033a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e) {
                C0909a.m953a(e);
            }
        }
        hashMap.put("AD1", a3);
        hashMap.put("AD2", b);
        hashMap.put("AD3", C1033b.m1497f(context));
        hashMap.put("AD5", C1033b.m1501h(context));
        hashMap.put("AD6", C1033b.m1503i(context));
        hashMap.put("AD7", C1033b.m1505j(context));
        hashMap.put("AD8", k);
        hashMap.put("AD9", C1033b.m1509l(context));
        hashMap.put("AD10", m);
        hashMap.put("AD11", C1033b.m1493d());
        hashMap.put("AD12", a.mo12799e());
        hashMap.put("AD13", C1033b.m1496f());
        hashMap.put("AD14", C1033b.m1500h());
        hashMap.put("AD15", C1033b.m1502i());
        hashMap.put("AD16", C1033b.m1504j());
        hashMap.put("AD17", "");
        hashMap.put("AD19", C1033b.m1513n(context));
        hashMap.put("AD20", C1033b.m1506k());
        hashMap.put("AD22", "");
        hashMap.put("AD23", C1033b.m1517p(context));
        hashMap.put("AD24", C1027a.m1474g(C1033b.m1499g(context)));
        hashMap.put("AD26", C1033b.m1495e(context));
        hashMap.put("AD27", C1033b.m1516p());
        hashMap.put("AD28", C1033b.m1520r());
        hashMap.put("AD29", C1033b.m1524t());
        hashMap.put("AD30", C1033b.m1518q());
        hashMap.put("AD31", C1033b.m1522s());
        hashMap.put("AD32", C1033b.m1512n());
        hashMap.put("AD33", C1033b.m1514o());
        hashMap.put("AD34", C1033b.m1521r(context));
        hashMap.put("AD35", C1033b.m1523s(context));
        hashMap.put("AD36", C1033b.m1519q(context));
        hashMap.put("AD37", C1033b.m1510m());
        hashMap.put("AD38", C1033b.m1508l());
        hashMap.put("AD39", C1033b.m1492c(context));
        hashMap.put("AD40", C1033b.m1494d(context));
        hashMap.put("AD41", C1033b.m1489b());
        hashMap.put("AD42", C1033b.m1491c());
        hashMap.put("AL3", C1033b.m1515o(context));
        return hashMap;
    }
}
