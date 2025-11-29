package com.umeng.analytics.pro;

import android.content.Context;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.umeng.analytics.pro.m */
/* loaded from: classes2.dex */
public class DataSpliter {
    /* renamed from: a */
    public static JSONObject m7245a(Context context, long j, JSONObject jSONObject) {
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
                if (jSONObject4.has("gkv")) {
                    jSONObject4.remove("gkv");
                }
                if (jSONObject4.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR)) {
                    jSONObject4.remove(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
                }
                jSONObject3.put("analytics", jSONObject4);
            }
            jSONObject2.put("content", jSONObject3);
            if (jSONObject.has(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER)) {
                jSONObject2.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, jSONObject.getJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER));
            }
            if (m7243a(jSONObject2) <= j) {
                return jSONObject2;
            }
            jSONObject2 = null;
            UMStoreManager.m7337a(context).m7310i();
            UMStoreManager.m7337a(context).m7311h();
            UMStoreManager.m7337a(context).m7320b(true, false);
            UMStoreManager.m7337a(context).m7338a();
            UMRTLog.m7104c("MobclickRT", "--->>> u-app packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject2;
        }
    }

    /* renamed from: a */
    public static long m7243a(JSONObject jSONObject) {
        return jSONObject.toString().getBytes().length;
    }

    /* renamed from: a */
    public static long m7244a(JSONArray jSONArray) {
        return jSONArray.toString().getBytes().length;
    }
}
