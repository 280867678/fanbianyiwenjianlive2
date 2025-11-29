package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.m */
/* loaded from: classes.dex */
public class DataSpliter {
    /* renamed from: a */
    public static JSONObject m11121a(Context context, long j, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!jSONObject.has("content")) {
                return jSONObject2;
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("content");
            if (jSONObject3.has("analytics")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("analytics");
                if (jSONObject4.has(UContent.f3485R)) {
                    jSONObject4.remove(UContent.f3485R);
                }
                if (jSONObject4.has(UContent.f3486S)) {
                    jSONObject4.remove(UContent.f3486S);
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
            if (m11119a(jSONObject2) <= j) {
                return jSONObject2;
            }
            jSONObject2 = null;
            UMStoreManager.m11220a(context).m11192i();
            UMStoreManager.m11220a(context).m11193h();
            UMStoreManager.m11220a(context).m11202b(true, false);
            UMStoreManager.m11220a(context).m11221a();
            UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> u-app packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject2;
        }
    }

    /* renamed from: a */
    public static long m11119a(JSONObject jSONObject) {
        return jSONObject.toString().getBytes().length;
    }

    /* renamed from: a */
    public static long m11120a(JSONArray jSONArray) {
        return jSONArray.toString().getBytes().length;
    }
}
