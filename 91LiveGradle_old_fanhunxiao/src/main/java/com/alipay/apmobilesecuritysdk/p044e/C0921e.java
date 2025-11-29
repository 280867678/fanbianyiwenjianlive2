package com.alipay.apmobilesecuritysdk.p044e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p042c.C0909a;
import com.alipay.apmobilesecuritysdk.p045f.C0926a;
import com.alipay.security.mobile.module.p046a.C1027a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.e */
public final class C0921e {
    /* renamed from: a */
    public static C0922f m981a(Context context) {
        if (context == null) {
            return null;
        }
        String a = C0926a.m1031a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C1027a.m1466a(a)) {
            a = C0926a.m1032a("device_feature_file_name", "device_feature_file_key");
        }
        if (C1027a.m1466a(a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a);
            C0922f fVar = new C0922f();
            fVar.mo12594a(jSONObject.getString("imei"));
            fVar.mo12596b(jSONObject.getString("imsi"));
            fVar.mo12598c(jSONObject.getString("mac"));
            fVar.mo12600d(jSONObject.getString("bluetoothmac"));
            fVar.mo12602e(jSONObject.getString("gsi"));
            return fVar;
        } catch (Exception e) {
            C0909a.m953a(e);
            return null;
        }
    }
}
