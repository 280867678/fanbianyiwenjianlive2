package com.umeng.commonsdk.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.ApplicationLayerUtil;
import com.umeng.commonsdk.stateless.UMSLEnvelopeBuild;
import com.umeng.commonsdk.stateless.UMSLUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.d */
/* loaded from: classes2.dex */
public class UMInternalManager {
    /* renamed from: a */
    public static void m7012a(Context context) {
        ULog.m6601b("walle", "[internal] begin by stateful--->>>");
        if (context != null) {
            try {
                if (UMEnvelopeBuild.m7101a(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                    UMWorkDispatch.m7065a(context, 32769, UMInternalData.m7021a(context).m7022a(), null);
                }
            } catch (Throwable th) {
                UMCrashManager.m7016a(context, th);
            }
        }
    }

    /* renamed from: b */
    public static void m7011b(Context context) {
        if (context != null) {
            try {
                ULog.m6601b("walle", "[internal] begin by not stateful--->>>");
                context = context.getApplicationContext();
                UMSLUtils.m6721a(context, context.getFilesDir() + "/stateless/" + Base64.encodeToString("umpx_internal".getBytes(), 0), 10);
                UMSLEnvelopeBuild uMSLEnvelopeBuild = new UMSLEnvelopeBuild();
                JSONObject a = uMSLEnvelopeBuild.m6790a(context);
                if (a != null && a.has(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER)) {
                    try {
                        JSONObject jSONObject = (JSONObject) a.opt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                        if (jSONObject != null) {
                            jSONObject.put("i_sdk_v", "1.2.0");
                        }
                    } catch (Exception unused) {
                    }
                }
                ULog.m6601b("walle", "[internal] header is " + a.toString());
                JSONObject c = m7010c(context);
                ULog.m6601b("walle", "[internal] body is " + c.toString());
                ULog.m6601b("walle", uMSLEnvelopeBuild.m6789a(context, a, c, "umpx_internal").toString());
            } catch (Throwable th) {
                UMCrashManager.m7016a(context, th);
            }
        }
    }

    /* renamed from: c */
    public static JSONObject m7010c(Context context) {
        JSONArray d;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                try {
                    if (FieldManager.m7128b("internal_run_server") && (d = m7009d(applicationContext)) != null && d.length() > 0) {
                        jSONObject2.put("run_server", d);
                    }
                } catch (Exception e) {
                    UMCrashManager.m7016a(applicationContext, e);
                }
                try {
                    if (FieldManager.m7128b("internal_imsi")) {
                        String d2 = ApplicationLayerUtil.m7004d(applicationContext);
                        if (!TextUtils.isEmpty(d2)) {
                            jSONObject2.put("imsi", d2);
                        }
                    }
                } catch (Exception e2) {
                    UMCrashManager.m7016a(applicationContext, e2);
                }
                try {
                    if (FieldManager.m7128b("internal_meid")) {
                        String e3 = ApplicationLayerUtil.m7003e(applicationContext);
                        if (!TextUtils.isEmpty(e3)) {
                            jSONObject2.put("meid", e3);
                        }
                    }
                } catch (Exception e4) {
                    UMCrashManager.m7016a(applicationContext, e4);
                }
                try {
                    jSONObject.put("internal", jSONObject2);
                } catch (JSONException e5) {
                    UMCrashManager.m7016a(applicationContext, e5);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* renamed from: d */
    public static JSONArray m7009d(Context context) {
        Throwable th;
        List<ActivityManager.RunningServiceInfo> runningServices;
        JSONArray jSONArray = null;
        if (context == null) {
            return null;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService(ServiceManagerNative.ACTIVITY);
            if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null || runningServices.isEmpty()) {
                return null;
            }
            for (int i = 0; i < runningServices.size(); i++) {
                if (!(runningServices.get(i) == null || runningServices.get(i).service == null || runningServices.get(i).service.getClassName() == null || runningServices.get(i).service.getPackageName() == null)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("sn", runningServices.get(i).service.getClassName().toString());
                        jSONObject.put("pn", runningServices.get(i).service.getPackageName().toString());
                        if (jSONArray == null) {
                            jSONArray = new JSONArray();
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
            }
            if (jSONArray == null) {
                return jSONArray;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject2.put("ls", jSONArray);
            } catch (JSONException unused2) {
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("sers", jSONObject2);
            } catch (JSONException unused3) {
            }
            JSONArray jSONArray2 = new JSONArray();
            try {
                jSONArray2.put(jSONObject3);
                return jSONArray2;
            } catch (Throwable th2) {
                th = th2;
                jSONArray = jSONArray2;
                UMCrashManager.m7016a(context, th);
                return jSONArray;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
