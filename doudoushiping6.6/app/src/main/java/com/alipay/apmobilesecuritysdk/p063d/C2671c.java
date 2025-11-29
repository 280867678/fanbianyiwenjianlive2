package com.alipay.apmobilesecuritysdk.p063d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p062c.C2666a;
import com.alipay.apmobilesecuritysdk.p064e.C2678e;
import com.alipay.apmobilesecuritysdk.p064e.C2679f;
import com.alipay.apmobilesecuritysdk.p065f.C2683a;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p071b.C2694b;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.utils.C16443b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.d.c */
/* loaded from: classes2.dex */
public final class C2671c {
    /* renamed from: a */
    public static Map<String, String> m67087a(Context context) {
        C2694b a = C2694b.m66982a();
        HashMap hashMap = new HashMap();
        C2679f a2 = C2678e.m67065a(context);
        String a3 = C2694b.m66981a(context);
        String b = C2694b.m66978b(context);
        String k = C2694b.m66960k(context);
        String m = C2694b.m66956m(context);
        if (a2 != null) {
            if (C2688a.m67004a(a3)) {
                a3 = a2.m67064a();
            }
            if (C2688a.m67004a(b)) {
                b = a2.m67062b();
            }
            if (C2688a.m67004a(k)) {
                k = a2.m67060c();
            }
            if (C2688a.m67004a(m)) {
                m = a2.m67056e();
            }
        }
        C2679f fVar = new C2679f(a3, b, k, "", m);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.m67064a());
                jSONObject.put("imsi", fVar.m67062b());
                jSONObject.put(C16443b.f51494f, fVar.m67060c());
                jSONObject.put(C16041ao.f49844X, fVar.m67058d());
                jSONObject.put("gsi", fVar.m67056e());
                String jSONObject2 = jSONObject.toString();
                C2683a.m67012a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                C2683a.m67014a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e) {
                C2666a.m67093a(e);
            }
        }
        hashMap.put("AD1", a3);
        hashMap.put("AD2", b);
        hashMap.put("AD3", C2694b.m66970f(context));
        hashMap.put("AD5", C2694b.m66966h(context));
        hashMap.put("AD6", C2694b.m66964i(context));
        hashMap.put("AD7", C2694b.m66962j(context));
        hashMap.put("AD8", k);
        hashMap.put("AD9", C2694b.m66958l(context));
        hashMap.put("AD10", m);
        hashMap.put("AD11", C2694b.m66975d());
        hashMap.put("AD12", a.m66973e());
        hashMap.put("AD13", C2694b.m66971f());
        hashMap.put("AD14", C2694b.m66967h());
        hashMap.put("AD15", C2694b.m66965i());
        hashMap.put("AD16", C2694b.m66963j());
        hashMap.put("AD17", "");
        hashMap.put("AD19", C2694b.m66954n(context));
        hashMap.put("AD20", C2694b.m66961k());
        hashMap.put("AD22", "");
        hashMap.put("AD23", C2694b.m66950p(context));
        hashMap.put("AD24", C2688a.m66994g(C2694b.m66968g(context)));
        hashMap.put("AD26", C2694b.m66972e(context));
        hashMap.put("AD27", C2694b.m66951p());
        hashMap.put("AD28", C2694b.m66947r());
        hashMap.put("AD29", C2694b.m66943t());
        hashMap.put("AD30", C2694b.m66949q());
        hashMap.put("AD31", C2694b.m66945s());
        hashMap.put("AD32", C2694b.m66955n());
        hashMap.put("AD33", C2694b.m66953o());
        hashMap.put("AD34", C2694b.m66946r(context));
        hashMap.put("AD35", C2694b.m66944s(context));
        hashMap.put("AD36", C2694b.m66948q(context));
        hashMap.put("AD37", C2694b.m66957m());
        hashMap.put("AD38", C2694b.m66959l());
        hashMap.put("AD39", C2694b.m66976c(context));
        hashMap.put("AD40", C2694b.m66974d(context));
        hashMap.put("AD41", C2694b.m66979b());
        hashMap.put("AD42", C2694b.m66977c());
        hashMap.put("AL3", C2694b.m66952o(context));
        return hashMap;
    }
}
