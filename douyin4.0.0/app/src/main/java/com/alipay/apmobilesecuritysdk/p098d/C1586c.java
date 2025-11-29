package com.alipay.apmobilesecuritysdk.p098d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p097c.C1581a;
import com.alipay.apmobilesecuritysdk.p099e.C1593e;
import com.alipay.apmobilesecuritysdk.p099e.C1594f;
import com.alipay.apmobilesecuritysdk.p100f.C1598a;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p106b.C1609b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.d.c */
/* loaded from: classes.dex */
public final class C1586c {
    /* renamed from: a */
    public static Map<String, String> m33041a(Context context) {
        C1609b a = C1609b.m32936a();
        HashMap hashMap = new HashMap();
        C1594f a2 = C1593e.m33019a(context);
        String a3 = C1609b.m32935a(context);
        String b = C1609b.m32932b(context);
        String k = C1609b.m32914k(context);
        String m = C1609b.m32910m(context);
        if (a2 != null) {
            if (C1603a.m32958a(a3)) {
                a3 = a2.m33018a();
            }
            if (C1603a.m32958a(b)) {
                b = a2.m33016b();
            }
            if (C1603a.m32958a(k)) {
                k = a2.m33014c();
            }
            if (C1603a.m32958a(m)) {
                m = a2.m33010e();
            }
        }
        C1594f fVar = new C1594f(a3, b, k, "", m);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.m33018a());
                jSONObject.put("imsi", fVar.m33016b());
                jSONObject.put("mac", fVar.m33014c());
                jSONObject.put("bluetoothmac", fVar.m33012d());
                jSONObject.put("gsi", fVar.m33010e());
                String jSONObject2 = jSONObject.toString();
                C1598a.m32966a("device_feature_file_name", "device_feature_file_key", jSONObject2);
                C1598a.m32968a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2);
            } catch (Exception e) {
                C1581a.m33047a(e);
            }
        }
        hashMap.put("AD1", a3);
        hashMap.put("AD2", b);
        hashMap.put("AD3", C1609b.m32924f(context));
        hashMap.put("AD5", C1609b.m32920h(context));
        hashMap.put("AD6", C1609b.m32918i(context));
        hashMap.put("AD7", C1609b.m32916j(context));
        hashMap.put("AD8", k);
        hashMap.put("AD9", C1609b.m32912l(context));
        hashMap.put("AD10", m);
        hashMap.put("AD11", C1609b.m32929d());
        hashMap.put("AD12", a.m32927e());
        hashMap.put("AD13", C1609b.m32925f());
        hashMap.put("AD14", C1609b.m32921h());
        hashMap.put("AD15", C1609b.m32919i());
        hashMap.put("AD16", C1609b.m32917j());
        hashMap.put("AD17", "");
        hashMap.put("AD19", C1609b.m32908n(context));
        hashMap.put("AD20", C1609b.m32915k());
        hashMap.put("AD22", "");
        hashMap.put("AD23", C1609b.m32904p(context));
        hashMap.put("AD24", C1603a.m32948g(C1609b.m32922g(context)));
        hashMap.put("AD26", C1609b.m32926e(context));
        hashMap.put("AD27", C1609b.m32905p());
        hashMap.put("AD28", C1609b.m32901r());
        hashMap.put("AD29", C1609b.m32897t());
        hashMap.put("AD30", C1609b.m32903q());
        hashMap.put("AD31", C1609b.m32899s());
        hashMap.put("AD32", C1609b.m32909n());
        hashMap.put("AD33", C1609b.m32907o());
        hashMap.put("AD34", C1609b.m32900r(context));
        hashMap.put("AD35", C1609b.m32898s(context));
        hashMap.put("AD36", C1609b.m32902q(context));
        hashMap.put("AD37", C1609b.m32911m());
        hashMap.put("AD38", C1609b.m32913l());
        hashMap.put("AD39", C1609b.m32930c(context));
        hashMap.put("AD40", C1609b.m32928d(context));
        hashMap.put("AD41", C1609b.m32933b());
        hashMap.put("AD42", C1609b.m32931c());
        hashMap.put("AL3", C1609b.m32906o(context));
        return hashMap;
    }
}
