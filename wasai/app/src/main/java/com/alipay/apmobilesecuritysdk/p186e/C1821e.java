package com.alipay.apmobilesecuritysdk.p186e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p184c.C1809a;
import com.alipay.apmobilesecuritysdk.p187f.C1826a;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.e */
/* loaded from: classes.dex */
public final class C1821e {
    /* renamed from: a */
    public static C1822f m16682a(Context context) {
        if (context == null) {
            return null;
        }
        String a = C1826a.m16632a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C1831a.m16621a(a)) {
            a = C1826a.m16630a("device_feature_file_name", "device_feature_file_key");
        }
        if (C1831a.m16621a(a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a);
            C1822f fVar = new C1822f();
            fVar.m16680a(jSONObject.getString("imei"));
            fVar.m16678b(jSONObject.getString("imsi"));
            fVar.m16676c(jSONObject.getString("mac"));
            fVar.m16674d(jSONObject.getString("bluetoothmac"));
            fVar.m16672e(jSONObject.getString("gsi"));
            return fVar;
        } catch (Exception e) {
            C1809a.m16718a(e);
            return null;
        }
    }
}
