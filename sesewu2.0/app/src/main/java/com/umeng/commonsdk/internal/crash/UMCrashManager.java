package com.umeng.commonsdk.internal.crash;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.internal.UMInternalConfig;
import com.umeng.commonsdk.stateless.UMSLConfig;
import com.umeng.commonsdk.stateless.UMSLEnvelopeBuild;
import com.umeng.commonsdk.stateless.UMSLUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class UMCrashManager {
    private static boolean isReportCrash = false;
    private static Object mObject = new Object();

    public static void reportCrash(final Context context, final Throwable th) {
        if (!isReportCrash) {
            StringBuilder T = outline.m3646T("report is ");
            T.append(isReportCrash);
            ULog.m10325i("walle-crash", T.toString());
            new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.crash.UMCrashManager.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (UMCrashManager.mObject) {
                            if (!(context == null || th == null || UMCrashManager.isReportCrash)) {
                                boolean unused = UMCrashManager.isReportCrash = true;
                                ULog.m10325i("walle-crash", "report thread is " + UMCrashManager.isReportCrash);
                                String a = UMCrashUtils.m10931a(th);
                                if (!TextUtils.isEmpty(a)) {
                                    UMSLUtils.m10392a(context, context.getFilesDir() + "/" + UMSLConfig.f4490e + "/" + Base64.encodeToString(UMInternalConfig.f4062a.getBytes(), 0), 10);
                                    UMSLEnvelopeBuild uMSLEnvelopeBuild = new UMSLEnvelopeBuild();
                                    JSONObject buildSLBaseHeader = uMSLEnvelopeBuild.buildSLBaseHeader(context);
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("content", a);
                                        jSONObject.put("ts", System.currentTimeMillis());
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("crash", jSONObject);
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("tp", jSONObject2);
                                        JSONObject buildSLEnvelope = uMSLEnvelopeBuild.buildSLEnvelope(context, buildSLBaseHeader, jSONObject3, UMInternalConfig.f4062a);
                                        if (buildSLEnvelope != null) {
                                            buildSLEnvelope.has("exception");
                                        }
                                    } catch (JSONException unused2) {
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                }
            }).start();
        }
    }
}
