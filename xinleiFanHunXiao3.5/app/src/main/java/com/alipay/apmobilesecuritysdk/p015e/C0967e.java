package com.alipay.apmobilesecuritysdk.p015e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p013c.C0955a;
import com.alipay.apmobilesecuritysdk.p016f.C0972a;
import com.alipay.security.mobile.module.p017a.C1081a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.e */
/* loaded from: classes.dex */
public final class C0967e {
    /* renamed from: a */
    public static C0968f m2371a(Context context) {
        if (context == null) {
            return null;
        }
        String a = C0972a.m2321a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C1081a.m1891a(a)) {
            a = C0972a.m2319a("device_feature_file_name", "device_feature_file_key");
        }
        if (C1081a.m1891a(a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a);
            C0968f fVar = new C0968f();
            fVar.m2369a(jSONObject.getString("imei"));
            fVar.m2367b(jSONObject.getString("imsi"));
            fVar.m2365c(jSONObject.getString("mac"));
            fVar.m2363d(jSONObject.getString("bluetoothmac"));
            fVar.m2361e(jSONObject.getString("gsi"));
            return fVar;
        } catch (Exception e) {
            C0955a.m2399a(e);
            return null;
        }
    }
}
