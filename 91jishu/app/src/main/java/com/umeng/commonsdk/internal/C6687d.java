package com.umeng.commonsdk.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.C6688a;
import com.umeng.commonsdk.internal.utils.C6693c;
import com.umeng.commonsdk.internal.utils.C6701i;
import com.umeng.commonsdk.internal.utils.C6702j;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.C6801b;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.d */
/* loaded from: classes.dex */
public class C6687d {
    /* renamed from: a */
    public static JSONObject m3302a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("a_pr", Build.PRODUCT);
            jSONObject.put("a_bl", Build.BOOTLOADER);
            int i = Build.VERSION.SDK_INT;
            if (i >= 14) {
                jSONObject.put("a_rv", Build.getRadioVersion());
            }
            jSONObject.put("a_fp", Build.FINGERPRINT);
            jSONObject.put("a_hw", Build.HARDWARE);
            jSONObject.put("a_host", Build.HOST);
            int i2 = 0;
            if (i >= 21) {
                JSONArray jSONArray = new JSONArray();
                int i3 = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                    if (i3 >= strArr.length) {
                        break;
                    }
                    jSONArray.put(strArr[i3]);
                    i3++;
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("a_s32", jSONArray);
                }
            }
            if (Build.VERSION.SDK_INT >= 21) {
                JSONArray jSONArray2 = new JSONArray();
                int i4 = 0;
                while (true) {
                    String[] strArr2 = Build.SUPPORTED_64_BIT_ABIS;
                    if (i4 >= strArr2.length) {
                        break;
                    }
                    jSONArray2.put(strArr2[i4]);
                    i4++;
                }
                if (jSONArray2.length() > 0) {
                    jSONObject.put("a_s64", jSONArray2);
                }
            }
            if (Build.VERSION.SDK_INT >= 21) {
                JSONArray jSONArray3 = new JSONArray();
                while (true) {
                    String[] strArr3 = Build.SUPPORTED_ABIS;
                    if (i2 >= strArr3.length) {
                        break;
                    }
                    jSONArray3.put(strArr3[i2]);
                    i2++;
                }
                if (jSONArray3.length() > 0) {
                    jSONObject.put("a_sa", jSONArray3);
                }
            }
            jSONObject.put("a_ta", Build.TAGS);
            jSONObject.put("a_uk", "unknown");
            jSONObject.put("a_user", Build.USER);
            jSONObject.put("a_cpu1", Build.CPU_ABI);
            jSONObject.put("a_cpu2", Build.CPU_ABI2);
            jSONObject.put("a_ra", Build.RADIO);
            if (Build.VERSION.SDK_INT >= 23) {
                jSONObject.put("a_bos", Build.VERSION.BASE_OS);
                jSONObject.put("a_pre", Build.VERSION.PREVIEW_SDK_INT);
                jSONObject.put("a_sp", Build.VERSION.SECURITY_PATCH);
            }
            jSONObject.put("a_cn", Build.VERSION.CODENAME);
            jSONObject.put("a_intl", Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m3301a(Context context) {
        try {
            ULog.m3125i("walle", "[internal] workEvent send envelope");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6475am.f26145aM, C6678a.f27841e);
            JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, m3294d(context), UMServerURL.PATH_ANALYTICS, C6475am.f26135aC, C6678a.f27841e);
            if (buildEnvelopeWithExtHeader == null || buildEnvelopeWithExtHeader.has("exception")) {
                return;
            }
            ULog.m3125i("walle", "[internal] workEvent send envelope back, result is ok");
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
        }
    }

    /* renamed from: a */
    private static void m3300a(Context context, JSONObject jSONObject) {
        PackageManager packageManager;
        if (context == null || (packageManager = context.getApplicationContext().getPackageManager()) == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        m3299a(jSONObject, "gp", packageManager.hasSystemFeature("android.hardware.location.gps"));
        m3299a(jSONObject, "to", packageManager.hasSystemFeature("android.hardware.touchscreen"));
        m3299a(jSONObject, "mo", packageManager.hasSystemFeature("android.hardware.telephony"));
        m3299a(jSONObject, "ca", packageManager.hasSystemFeature("android.hardware.camera"));
        m3299a(jSONObject, "fl", packageManager.hasSystemFeature("android.hardware.camera.flash"));
    }

    /* renamed from: a */
    private static void m3299a(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, z ? 1 : 0);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private static JSONObject m3298b() {
        try {
            C6693c.C6694a m3260a = C6693c.m3260a();
            if (m3260a == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pro", m3260a.f27893a);
                jSONObject.put("pla", m3260a.f27894b);
                jSONObject.put("cpus", m3260a.f27895c);
                jSONObject.put("fea", m3260a.f27896d);
                jSONObject.put("imp", m3260a.f27897e);
                jSONObject.put("arc", m3260a.f27898f);
                jSONObject.put("var", m3260a.f27899g);
                jSONObject.put("par", m3260a.f27900h);
                jSONObject.put("rev", m3260a.f27901i);
                jSONObject.put("har", m3260a.f27902j);
                jSONObject.put("rev", m3260a.f27903k);
                jSONObject.put("ser", m3260a.f27904l);
                jSONObject.put("cur_cpu", C6693c.m3257d());
                jSONObject.put("max_cpu", C6693c.m3259b());
                jSONObject.put("min_cpu", C6693c.m3258c());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m3297b(Context context) {
        ULog.m3125i("walle", "[internal] begin by stateful--->>>");
        if (context != null) {
            m3288j(context);
        }
    }

    /* renamed from: b */
    private static void m3296b(Context context, JSONObject jSONObject) {
        if (context != null) {
            String m3245a = C6702j.m3245a(context);
            if (TextUtils.isEmpty(m3245a)) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(m3245a);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                if (jSONObject2.has(C6702j.f27916d)) {
                    jSONObject.put(C6702j.f27916d, jSONObject2.opt(C6702j.f27916d));
                }
                if (jSONObject2.has(C6702j.f27915c)) {
                    jSONObject.put(C6702j.f27915c, jSONObject2.opt(C6702j.f27915c));
                }
                if (!jSONObject2.has(C6702j.f27914b)) {
                    return;
                }
                jSONObject.put(C6702j.f27914b, jSONObject2.opt(C6702j.f27914b));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static void m3295c(Context context) {
        ULog.m3125i("walle", "[internal] begin by stateful--->>>");
        if (context == null || !UMEnvelopeBuild.getTransmissionSendFlag()) {
            return;
        }
        m3288j(context);
    }

    /* renamed from: d */
    public static JSONObject m3294d(Context context) {
        JSONObject m3298b;
        JSONArray m3290h;
        JSONObject m3302a;
        JSONArray m3286l;
        JSONArray m3287k;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                if (FieldManager.allow(C6801b.f28198J) && (m3287k = m3287k(applicationContext)) != null && m3287k.length() > 0) {
                    jSONObject2.put("rs", m3287k);
                }
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
            try {
                if (FieldManager.allow(C6801b.f28230ao) && (m3286l = m3286l(applicationContext)) != null && m3286l.length() > 0) {
                    jSONObject2.put("by", m3286l);
                }
            } catch (Exception e2) {
                UMCrashManager.reportCrash(applicationContext, e2);
            }
            try {
                m3300a(applicationContext, jSONObject2);
            } catch (Exception e3) {
                UMCrashManager.reportCrash(applicationContext, e3);
            }
            try {
                m3296b(applicationContext, jSONObject2);
            } catch (Exception e4) {
                UMCrashManager.reportCrash(applicationContext, e4);
            }
            try {
                if (FieldManager.allow(C6801b.f28231ap) && (m3302a = m3302a()) != null && m3302a.length() > 0) {
                    jSONObject2.put("build", m3302a);
                }
            } catch (Exception e5) {
                UMCrashManager.reportCrash(applicationContext, e5);
            }
            try {
                JSONObject m3293e = m3293e(applicationContext);
                if (m3293e != null && m3293e.length() > 0) {
                    jSONObject2.put("scr", m3293e);
                }
            } catch (Exception e6) {
                UMCrashManager.reportCrash(applicationContext, e6);
            }
            try {
                JSONObject m3292f = m3292f(applicationContext);
                if (m3292f != null && m3292f.length() > 0) {
                    jSONObject2.put("sinfo", m3292f);
                }
            } catch (Exception e7) {
                UMCrashManager.reportCrash(applicationContext, e7);
            }
            try {
                JSONArray m3291g = m3291g(applicationContext);
                if (m3291g != null && m3291g.length() > 0) {
                    jSONObject2.put("input", m3291g);
                }
            } catch (Exception e8) {
                UMCrashManager.reportCrash(applicationContext, e8);
            }
            try {
                if (FieldManager.allow(C6801b.f28222ag) && (m3290h = m3290h(applicationContext)) != null && m3290h.length() > 0) {
                    jSONObject2.put("appls", m3290h);
                }
            } catch (Exception e9) {
                UMCrashManager.reportCrash(applicationContext, e9);
            }
            try {
                JSONObject m3289i = m3289i(applicationContext);
                if (m3289i != null && m3289i.length() > 0) {
                    jSONObject2.put("mem", m3289i);
                }
            } catch (Exception e10) {
                UMCrashManager.reportCrash(applicationContext, e10);
            }
            try {
                if (FieldManager.allow(C6801b.f28232aq) && (m3298b = m3298b()) != null && m3298b.length() > 0) {
                    jSONObject2.put(C6475am.f26221w, m3298b);
                }
            } catch (Exception unused) {
            }
            try {
                jSONObject.put(C6475am.f26179au, jSONObject2);
            } catch (JSONException e11) {
                UMCrashManager.reportCrash(applicationContext, e11);
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    public static JSONObject m3293e(Context context) {
        DisplayMetrics displayMetrics;
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            try {
                jSONObject.put("a_st_h", C6688a.m3278c(context));
                jSONObject.put("a_nav_h", C6688a.m3275d(context));
                if (context.getResources() != null && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
                    jSONObject.put("a_den", displayMetrics.density);
                    jSONObject.put("a_dpi", displayMetrics.densityDpi);
                }
            } catch (Exception e) {
                UMCrashManager.reportCrash(context, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: f */
    public static JSONObject m3292f(Context context) {
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            String packageName = applicationContext.getPackageName();
            try {
                jSONObject.put("a_fit", C6688a.m3283a(applicationContext, packageName));
                jSONObject.put("a_alut", C6688a.m3280b(applicationContext, packageName));
                jSONObject.put("a_c", C6688a.m3277c(applicationContext, packageName));
                jSONObject.put("a_uid", C6688a.m3274d(applicationContext, packageName));
                if (C6688a.m3285a()) {
                    jSONObject.put("a_root", 1);
                } else {
                    jSONObject.put("a_root", 0);
                }
                jSONObject.put("tf", C6688a.m3282b());
                jSONObject.put("s_fs", C6688a.m3284a(applicationContext));
                jSONObject.put("a_meid", DeviceConfig.getMeid(applicationContext));
                jSONObject.put("a_imsi", DeviceConfig.getImsi(applicationContext));
                jSONObject.put("st", C6688a.m3279c());
                String simICCID = DeviceConfig.getSimICCID(applicationContext);
                if (!TextUtils.isEmpty(simICCID)) {
                    try {
                        jSONObject.put("a_iccid", simICCID);
                    } catch (Exception unused) {
                    }
                }
                String secondSimIMEi = DeviceConfig.getSecondSimIMEi(applicationContext);
                if (!TextUtils.isEmpty(secondSimIMEi)) {
                    try {
                        jSONObject.put("a_simei", secondSimIMEi);
                    } catch (Exception unused2) {
                    }
                }
                jSONObject.put("hn", C6688a.m3276d());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: g */
    public static JSONArray m3291g(Context context) {
        Context applicationContext;
        List<InputMethodInfo> m3271f;
        JSONArray jSONArray = new JSONArray();
        if (context != null && (m3271f = C6688a.m3271f((applicationContext = context.getApplicationContext()))) != null) {
            for (InputMethodInfo inputMethodInfo : m3271f) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("a_id", inputMethodInfo.getId());
                    jSONObject.put("a_pn", inputMethodInfo.getPackageName());
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONArray.put(jSONObject);
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(applicationContext, th);
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: h */
    public static JSONArray m3290h(Context context) {
        Context applicationContext;
        List<C6688a.C6689a> m3270g;
        JSONArray jSONArray = new JSONArray();
        if (context != null && (m3270g = C6688a.m3270g((applicationContext = context.getApplicationContext()))) != null && !m3270g.isEmpty()) {
            for (C6688a.C6689a c6689a : m3270g) {
                if (c6689a != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("a_pn", c6689a.f27885a);
                        jSONObject.put("a_la", c6689a.f27886b);
                        jSONObject.put("ts", System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception e) {
                        UMCrashManager.reportCrash(applicationContext, e);
                    }
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: i */
    public static JSONObject m3289i(Context context) {
        Context applicationContext;
        ActivityManager.MemoryInfo m3269h;
        JSONObject jSONObject = new JSONObject();
        if (context != null && (m3269h = C6688a.m3269h((applicationContext = context.getApplicationContext()))) != null) {
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    jSONObject.put(C6475am.f26140aH, m3269h.totalMem);
                }
                jSONObject.put("f", m3269h.availMem);
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: j */
    private static void m3288j(Context context) {
        try {
            if (UMEnvelopeBuild.isReadyBuild(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                UMWorkDispatch.sendEvent(context, C6678a.f27842f, C6679b.m3320a(context).m3321a(), null);
            }
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 冷启动：5秒后触发2号数据仓遗留信封检查动作。");
            UMWorkDispatch.sendEvent(context, C6678a.f27858v, C6679b.m3320a(context).m3321a(), null, 5000L);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    /* renamed from: k */
    private static JSONArray m3287k(Context context) {
        List<ActivityManager.RunningServiceInfo> runningServices;
        JSONArray jSONArray = null;
        if (context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
                if (activityManager == null || (runningServices = activityManager.getRunningServices(SubsamplingScaleImageView.TILE_SIZE_AUTO)) == null || runningServices.isEmpty()) {
                    return null;
                }
                for (int i = 0; i < runningServices.size(); i++) {
                    if (runningServices.get(i) != null && runningServices.get(i).service != null && runningServices.get(i).service.getClassName() != null && runningServices.get(i).service.getPackageName() != null) {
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
                } catch (Throwable th) {
                    th = th;
                    jSONArray = jSONArray2;
                    UMCrashManager.reportCrash(context, th);
                    return jSONArray;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            return null;
        }
    }

    /* renamed from: l */
    private static JSONArray m3286l(Context context) {
        JSONArray jSONArray = new JSONArray();
        String m3248a = C6701i.m3248a(context);
        if (!TextUtils.isEmpty(m3248a)) {
            try {
                jSONArray.put(new JSONObject(m3248a));
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }
}
