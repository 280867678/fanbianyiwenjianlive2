package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.internal.UMInternalConfig;
import com.umeng.commonsdk.internal.UMInternalManager;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.ApplicationLayerUtil;
import com.umeng.commonsdk.internal.utils.BaseStationUtils;
import com.umeng.commonsdk.internal.utils.BatteryUtils;
import com.umeng.commonsdk.internal.utils.SystemLayerUtil;
import com.umeng.commonsdk.internal.utils.UMProbe;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import com.umeng.commonsdk.stateless.UMSLConfig;
import com.umeng.commonsdk.stateless.UMSLEnvelopeBuild;
import com.umeng.commonsdk.stateless.UMSLUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.UMConstant;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UMConfigureImpl {

    /* renamed from: a */
    private static boolean f3902a = false;

    /* renamed from: b */
    private static boolean f3903b = false;

    /* renamed from: a */
    private static synchronized void m11015a(final Context context) {
        synchronized (UMConfigureImpl.class) {
            try {
                if (FieldManager.allow(UMConstant.f4844ag) && context != null && !f3903b) {
                    String currentProcessName = UMFrUtils.getCurrentProcessName(context);
                    String packageName = context.getPackageName();
                    if (!TextUtils.isEmpty(currentProcessName) && !TextUtils.isEmpty(packageName) && currentProcessName.equals(packageName)) {
                        new Thread(new Runnable() { // from class: com.umeng.commonsdk.UMConfigureImpl.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    JSONArray b = UMSysLocationCache.m10675b(context);
                                    if (b != null && b.length() > 0) {
                                        UMSLUtils.m10392a(context, context.getFilesDir() + "/" + UMSLConfig.f4490e + "/" + Base64.encodeToString(UMInternalConfig.f4075n.getBytes(), 0), 10);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("lbs", b);
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("tp", jSONObject);
                                        UMSLEnvelopeBuild uMSLEnvelopeBuild = new UMSLEnvelopeBuild();
                                        uMSLEnvelopeBuild.buildSLEnvelope(context, uMSLEnvelopeBuild.buildSLBaseHeader(context), jSONObject2, UMInternalConfig.f4075n);
                                    }
                                } catch (Exception e) {
                                    UMCrashManager.reportCrash(context, e);
                                }
                            }
                        }).start();
                    }
                    f3903b = true;
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(context, th);
            }
        }
    }

    /* renamed from: b */
    private static synchronized void m11014b(final Context context) {
        synchronized (UMConfigureImpl.class) {
            if (context != null) {
                try {
                    if (!f3902a) {
                        new Thread(new Runnable() { // from class: com.umeng.commonsdk.UMConfigureImpl.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    String currentProcessName = UMFrUtils.getCurrentProcessName(context);
                                    String packageName = context.getPackageName();
                                    if (!TextUtils.isEmpty(currentProcessName) && !TextUtils.isEmpty(packageName) && currentProcessName.equals(packageName)) {
                                        if (FieldManager.allow(UMConstant.f4840ac)) {
                                            UMSysLocationCache.m10677a(context);
                                        }
                                        if (FieldManager.allow(UMConstant.f4816F) && !BatteryUtils.m10858a(context).m10859a()) {
                                            BatteryUtils.m10858a(context).m10857b();
                                        }
                                        UMProbe.m10782b(context);
                                        if (FieldManager.allow(UMConstant.f4832V)) {
                                            ApplicationLayerUtil.m10876n(context);
                                        }
                                        if (FieldManager.allow(UMConstant.f4830T)) {
                                            ApplicationLayerUtil.m10894d(context);
                                        }
                                        if (FieldManager.allow(UMConstant.f4827Q)) {
                                            SystemLayerUtil.m10811b(context);
                                        }
                                        UMInternalManager.m10925b(context);
                                        try {
                                            UMInternalManager.m10922c(context);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                } catch (Throwable th) {
                                    UMCrashManager.reportCrash(context, th);
                                }
                            }
                        }).start();
                        if (!BaseStationUtils.m10868a(context).m10869a() && FieldManager.allow(UMConstant.f4836Z)) {
                            BaseStationUtils.m10868a(context).m10865b();
                        }
                        f3902a = true;
                    }
                } catch (Throwable th) {
                    ULog.m10331e(UMModuleRegister.INNER, "e is " + th.getMessage());
                    UMCrashManager.reportCrash(context, th);
                }
            }
        }
    }

    public static void init(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            m11014b(applicationContext);
            m11015a(applicationContext);
        }
    }
}
