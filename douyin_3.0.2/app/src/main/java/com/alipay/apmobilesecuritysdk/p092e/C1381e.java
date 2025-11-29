package com.alipay.apmobilesecuritysdk.p092e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p090c.C1369a;
import com.alipay.apmobilesecuritysdk.p093f.C1386a;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.e */
/* loaded from: classes.dex */
public final class C1381e {
    /* renamed from: a */
    public static C1382f m29175a(Context context) {
        if (context == null) {
            return null;
        }
        String a = C1386a.m29125a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C1391a.m29114a(a)) {
            a = C1386a.m29123a("device_feature_file_name", "device_feature_file_key");
        }
        if (C1391a.m29114a(a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a);
            C1382f fVar = new C1382f();
            fVar.m29173a(jSONObject.getString("imei"));
            fVar.m29171b(jSONObject.getString("imsi"));
            fVar.m29169c(jSONObject.getString("mac"));
            fVar.m29167d(jSONObject.getString("bluetoothmac"));
            fVar.m29165e(jSONObject.getString("gsi"));
            return fVar;
        } catch (Exception e) {
            C1369a.m29203a(e);
            return null;
        }
    }
}
