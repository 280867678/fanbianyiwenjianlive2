package com.alipay.apmobilesecuritysdk.p323e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p321c.C2532a;
import com.alipay.apmobilesecuritysdk.p324f.C2549a;
import com.alipay.security.mobile.module.p325a.C2654a;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.e */
/* loaded from: classes.dex */
public final class C2544e {
    /* renamed from: a */
    public static C2545f m35782a(Context context) {
        if (context == null) {
            return null;
        }
        String a = C2549a.m35732a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C2654a.m35321a(a)) {
            a = C2549a.m35730a("device_feature_file_name", "device_feature_file_key");
        }
        if (C2654a.m35321a(a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a);
            C2545f fVar = new C2545f();
            fVar.m35780a(jSONObject.getString("imei"));
            fVar.m35778b(jSONObject.getString("imsi"));
            fVar.m35776c(jSONObject.getString("mac"));
            fVar.m35774d(jSONObject.getString("bluetoothmac"));
            fVar.m35772e(jSONObject.getString("gsi"));
            return fVar;
        } catch (Exception e) {
            C2532a.m35810a(e);
            return null;
        }
    }
}
