package com.alipay.apmobilesecuritysdk.p091d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p090c.C1369a;
import com.alipay.apmobilesecuritysdk.p092e.C1381e;
import com.alipay.apmobilesecuritysdk.p092e.C1382f;
import com.alipay.apmobilesecuritysdk.p093f.C1386a;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p099b.C1397b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.d.c */
/* loaded from: classes.dex */
public final class C1374c {
    /* renamed from: a */
    public static Map<String, String> m29197a(Context context) {
        C1397b a = C1397b.m29092a();
        HashMap hashMap = new HashMap();
        C1382f a2 = C1381e.m29175a(context);
        String a3 = C1397b.m29091a(context);
        String b = C1397b.m29088b(context);
        String k = C1397b.m29070k(context);
        String m = C1397b.m29066m(context);
        if (a2 != null) {
            if (C1391a.m29114a(a3)) {
                a3 = a2.m29174a();
            }
            if (C1391a.m29114a(b)) {
                b = a2.m29172b();
            }
            if (C1391a.m29114a(k)) {
                k = a2.m29170c();
            }
            if (C1391a.m29114a(m)) {
                m = a2.m29166e();
            }
        }
        C1382f fVar = new C1382f(a3, b, k, "", m);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.m29174a());
                jSONObject.put("imsi", fVar.m29172b());
                jSONObject.put("mac", fVar.m29170c());
                jSONObject.put("bluetoothmac", fVar.m29168d());
                jSONObject.put("gsi", fVar.m29166e());
                String jSONObject2 = jSONObject.toString();
                C1386a.m29122a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                C1386a.m29124a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e) {
                C1369a.m29203a(e);
            }
        }
        hashMap.put("AD1", a3);
        hashMap.put("AD2", b);
        hashMap.put("AD3", C1397b.m29080f(context));
        hashMap.put("AD5", C1397b.m29076h(context));
        hashMap.put("AD6", C1397b.m29074i(context));
        hashMap.put("AD7", C1397b.m29072j(context));
        hashMap.put("AD8", k);
        hashMap.put("AD9", C1397b.m29068l(context));
        hashMap.put("AD10", m);
        hashMap.put("AD11", C1397b.m29085d());
        hashMap.put("AD12", a.m29083e());
        hashMap.put("AD13", C1397b.m29081f());
        hashMap.put("AD14", C1397b.m29077h());
        hashMap.put("AD15", C1397b.m29075i());
        hashMap.put("AD16", C1397b.m29073j());
        hashMap.put("AD17", "");
        hashMap.put("AD19", C1397b.m29064n(context));
        hashMap.put("AD20", C1397b.m29071k());
        hashMap.put("AD22", "");
        hashMap.put("AD23", C1397b.m29060p(context));
        hashMap.put("AD24", C1391a.m29104g(C1397b.m29078g(context)));
        hashMap.put("AD26", C1397b.m29082e(context));
        hashMap.put("AD27", C1397b.m29061p());
        hashMap.put("AD28", C1397b.m29057r());
        hashMap.put("AD29", C1397b.m29053t());
        hashMap.put("AD30", C1397b.m29059q());
        hashMap.put("AD31", C1397b.m29055s());
        hashMap.put("AD32", C1397b.m29065n());
        hashMap.put("AD33", C1397b.m29063o());
        hashMap.put("AD34", C1397b.m29056r(context));
        hashMap.put("AD35", C1397b.m29054s(context));
        hashMap.put("AD36", C1397b.m29058q(context));
        hashMap.put("AD37", C1397b.m29067m());
        hashMap.put("AD38", C1397b.m29069l());
        hashMap.put("AD39", C1397b.m29086c(context));
        hashMap.put("AD40", C1397b.m29084d(context));
        hashMap.put("AD41", C1397b.m29089b());
        hashMap.put("AD42", C1397b.m29087c());
        hashMap.put("AL3", C1397b.m29062o(context));
        return hashMap;
    }
}
