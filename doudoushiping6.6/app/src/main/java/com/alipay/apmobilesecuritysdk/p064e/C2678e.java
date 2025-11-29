package com.alipay.apmobilesecuritysdk.p064e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p062c.C2666a;
import com.alipay.apmobilesecuritysdk.p065f.C2683a;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.utils.C16443b;
import org.json.JSONObject;

/* renamed from: com.alipay.apmobilesecuritysdk.e.e */
/* loaded from: classes2.dex */
public final class C2678e {
    /* renamed from: a */
    public static C2679f m67065a(Context context) {
        if (context == null) {
            return null;
        }
        String a = C2683a.m67015a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C2688a.m67004a(a)) {
            a = C2683a.m67013a("device_feature_file_name", "device_feature_file_key");
        }
        if (C2688a.m67004a(a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(a);
            C2679f fVar = new C2679f();
            fVar.m67063a(jSONObject.getString("imei"));
            fVar.m67061b(jSONObject.getString("imsi"));
            fVar.m67059c(jSONObject.getString(C16443b.f51494f));
            fVar.m67057d(jSONObject.getString(C16041ao.f49844X));
            fVar.m67055e(jSONObject.getString("gsi"));
            return fVar;
        } catch (Exception e) {
            C2666a.m67093a(e);
            return null;
        }
    }
}
