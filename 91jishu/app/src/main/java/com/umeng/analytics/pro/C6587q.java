package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.q */
/* loaded from: classes.dex */
public class C6587q {
    /* renamed from: a */
    public static long m3542a(JSONArray jSONArray) {
        return jSONArray.toString().getBytes().length;
    }

    /* renamed from: a */
    public static long m3541a(JSONObject jSONObject) {
        return jSONObject.toString().getBytes().length;
    }

    /* renamed from: a */
    public static JSONObject m3543a(Context context, long j, JSONObject jSONObject) {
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
                if (jSONObject4.has(C6547d.f26463T)) {
                    jSONObject4.remove(C6547d.f26463T);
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
            if (m3541a(jSONObject2) <= j) {
                return jSONObject2;
            }
            jSONObject2 = null;
            C6568i.m3673a(context).m3643i();
            C6568i.m3673a(context).m3644h();
            C6568i.m3673a(context).m3653b(true, false);
            C6568i.m3673a(context).m3674a();
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> u-app packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject2;
        }
    }
}
