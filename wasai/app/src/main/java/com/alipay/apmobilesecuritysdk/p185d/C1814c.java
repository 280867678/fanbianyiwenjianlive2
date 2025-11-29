package com.alipay.apmobilesecuritysdk.p185d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p184c.C1809a;
import com.alipay.apmobilesecuritysdk.p186e.C1821e;
import com.alipay.apmobilesecuritysdk.p186e.C1822f;
import com.alipay.apmobilesecuritysdk.p187f.C1826a;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.p188b.p189a.p190a.p193b.C1837b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.d.c */
/* loaded from: classes.dex */
public final class C1814c {
    /* renamed from: a */
    public static Map<String, String> m16712a(Context context) {
        C1837b a = C1837b.m16596a();
        HashMap hashMap = new HashMap();
        C1822f a2 = C1821e.m16682a(context);
        String a3 = C1837b.m16594a(context);
        String b = C1837b.m16591b(context);
        String k = C1837b.m16573k(context);
        String n = C1837b.m16567n(context);
        String m = C1837b.m16569m(context);
        if (a2 != null) {
            if (C1831a.m16621a(a3)) {
                a3 = a2.m16681a();
            }
            if (C1831a.m16621a(b)) {
                b = a2.m16679b();
            }
            if (C1831a.m16621a(k)) {
                k = a2.m16677c();
            }
            if (C1831a.m16621a(n)) {
                n = a2.m16675d();
            }
            if (C1831a.m16621a(m)) {
                m = a2.m16673e();
            }
        }
        C1822f fVar = new C1822f(a3, b, k, n, m);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.m16681a());
                jSONObject.put("imsi", fVar.m16679b());
                jSONObject.put("mac", fVar.m16677c());
                jSONObject.put("bluetoothmac", fVar.m16675d());
                jSONObject.put("gsi", fVar.m16673e());
                String jSONObject2 = jSONObject.toString();
                C1826a.m16629a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                C1826a.m16631a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e) {
                C1809a.m16718a(e);
            }
        }
        hashMap.put("AD1", a3);
        hashMap.put("AD2", b);
        hashMap.put("AD3", C1837b.m16583f(context));
        hashMap.put("AD5", C1837b.m16579h(context));
        hashMap.put("AD6", C1837b.m16577i(context));
        hashMap.put("AD7", C1837b.m16575j(context));
        hashMap.put("AD8", k);
        hashMap.put("AD9", C1837b.m16571l(context));
        hashMap.put("AD10", m);
        hashMap.put("AD11", C1837b.m16586e());
        hashMap.put("AD12", a.m16584f());
        hashMap.put("AD13", C1837b.m16582g());
        hashMap.put("AD14", C1837b.m16578i());
        hashMap.put("AD15", C1837b.m16576j());
        hashMap.put("AD16", C1837b.m16574k());
        hashMap.put("AD17", "");
        hashMap.put("AD18", n);
        hashMap.put("AD19", C1837b.m16565o(context));
        hashMap.put("AD20", C1837b.m16572l());
        hashMap.put("AD21", C1837b.m16588d());
        hashMap.put("AD22", "");
        hashMap.put("AD23", C1837b.m16570m());
        hashMap.put("AD24", C1831a.m16611g(C1837b.m16581g(context)));
        hashMap.put("AD26", C1837b.m16585e(context));
        hashMap.put("AD27", C1837b.m16560r());
        hashMap.put("AD28", C1837b.m16556t());
        hashMap.put("AD29", C1837b.m16553v());
        hashMap.put("AD30", C1837b.m16558s());
        hashMap.put("AD31", C1837b.m16554u());
        hashMap.put("AD32", C1837b.m16564p());
        hashMap.put("AD33", C1837b.m16562q());
        hashMap.put("AD34", C1837b.m16559r(context));
        hashMap.put("AD35", C1837b.m16557s(context));
        hashMap.put("AD36", C1837b.m16561q(context));
        hashMap.put("AD37", C1837b.m16566o());
        hashMap.put("AD38", C1837b.m16568n());
        hashMap.put("AD39", C1837b.m16589c(context));
        hashMap.put("AD40", C1837b.m16587d(context));
        hashMap.put("AD41", C1837b.m16592b());
        hashMap.put("AD42", C1837b.m16590c());
        hashMap.put("AL3", C1837b.m16563p(context));
        return hashMap;
    }
}
