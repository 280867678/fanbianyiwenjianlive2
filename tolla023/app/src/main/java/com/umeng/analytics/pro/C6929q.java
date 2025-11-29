package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.q */
/* loaded from: classes2.dex */
public class C6929q {
    /* renamed from: a */
    public static long m3671a(JSONArray jSONArray) {
        return jSONArray.toString().getBytes().length;
    }

    /* renamed from: a */
    public static long m3670a(JSONObject jSONObject) {
        return jSONObject.toString().getBytes().length;
    }

    /* renamed from: a */
    public static JSONObject m3672a(Context context, long j, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!jSONObject.has("content")) {
                return jSONObject2;
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("content");
            if (jSONObject3.has("analytics")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("analytics");
                if (jSONObject4.has("ekv")) {
                    jSONObject4.remove("ekv");
                }
                if (jSONObject4.has(C6889d.f27221T)) {
                    jSONObject4.remove(C6889d.f27221T);
                }
                if (jSONObject4.has("error")) {
                    jSONObject4.remove("error");
                }
                jSONObject3.put("analytics", jSONObject4);
            }
            jSONObject2.put("content", jSONObject3);
            if (jSONObject.has("header")) {
                jSONObject2.put("header", jSONObject.getJSONObject("header"));
            }
            if (m3670a(jSONObject2) <= j) {
                return jSONObject2;
            }
            jSONObject2 = null;
            C6910i.m3802a(context).m3772i();
            C6910i.m3802a(context).m3773h();
            C6910i.m3802a(context).m3782b(true, false);
            C6910i.m3802a(context).m3803a();
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> u-app packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject2;
        }
    }
}
