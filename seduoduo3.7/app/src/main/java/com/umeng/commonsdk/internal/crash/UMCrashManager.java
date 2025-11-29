package com.umeng.commonsdk.internal.crash;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.stateless.UMSLEnvelopeBuild;
import com.umeng.commonsdk.stateless.UMSLUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UMCrashManager {

    /* renamed from: a */
    public static boolean f34447a;

    /* renamed from: b */
    public static Object f34448b = new Object();

    /* renamed from: a */
    public static void m7016a(final Context context, final Throwable th) {
        if (!f34447a) {
            ULog.m6601b("walle-crash", "report is " + f34447a);
            new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.crash.UMCrashManager.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (UMCrashManager.f34448b) {
                            if (!(context == null || th == null || UMCrashManager.f34447a)) {
                                boolean unused = UMCrashManager.f34447a = true;
                                ULog.m6601b("walle-crash", "report thread is " + UMCrashManager.f34447a);
                                String a = UMCrashUtils.m7013a(th);
                                if (!TextUtils.isEmpty(a)) {
                                    UMSLUtils.m6721a(context, context.getFilesDir() + "/stateless/" + Base64.encodeToString("umpx_internal".getBytes(), 0), 10);
                                    UMSLEnvelopeBuild uMSLEnvelopeBuild = new UMSLEnvelopeBuild();
                                    JSONObject a2 = uMSLEnvelopeBuild.m6790a(context);
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("content", a);
                                        jSONObject.put("ts", System.currentTimeMillis());
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("crash", jSONObject);
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("tp", jSONObject2);
                                        JSONObject a3 = uMSLEnvelopeBuild.m6789a(context, a2, jSONObject3, "umpx_internal");
                                        if (a3 != null) {
                                            a3.has("exception");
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
