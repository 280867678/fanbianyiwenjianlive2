package com.alipay.apmobilesecuritysdk.p099e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p097c.C1581a;
import com.alipay.apmobilesecuritysdk.p100f.C1598a;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.e */
/* loaded from: classes.dex */
public final class C1593e {
    /* renamed from: a */
    public static C1594f m33019a(Context context) {
        if (context == null) {
            return null;
        }
        String a = C1598a.m32969a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C1603a.m32958a(a)) {
            a = C1598a.m32967a("device_feature_file_name", "device_feature_file_key");
        }
        if (C1603a.m32958a(a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a);
            C1594f fVar = new C1594f();
            fVar.m33017a(jSONObject.getString("imei"));
            fVar.m33015b(jSONObject.getString("imsi"));
            fVar.m33013c(jSONObject.getString("mac"));
            fVar.m33011d(jSONObject.getString("bluetoothmac"));
            fVar.m33009e(jSONObject.getString("gsi"));
            return fVar;
        } catch (Exception e) {
            C1581a.m33047a(e);
            return null;
        }
    }
}
