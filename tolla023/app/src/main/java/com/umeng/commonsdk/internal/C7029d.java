package com.umeng.commonsdk.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.C7030a;
import com.umeng.commonsdk.internal.utils.C7035c;
import com.umeng.commonsdk.internal.utils.C7043i;
import com.umeng.commonsdk.internal.utils.C7044j;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.C7143b;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.d */
/* loaded from: classes2.dex */
public class C7029d {
    /* renamed from: a */
    public static JSONObject m3431a() {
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
    public static void m3430a(Context context) {
        try {
            ULog.m3254i("walle", "[internal] workEvent send envelope");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6817am.f26903aM, C7020a.f28599e);
            JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, m3423d(context), UMServerURL.PATH_ANALYTICS, C6817am.f26893aC, C7020a.f28599e);
            if (buildEnvelopeWithExtHeader == null || buildEnvelopeWithExtHeader.has("exception")) {
                return;
            }
            ULog.m3254i("walle", "[internal] workEvent send envelope back, result is ok");
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
        }
    }

    /* renamed from: a */
    private static void m3429a(Context context, JSONObject jSONObject) {
        PackageManager packageManager;
        if (context == null || (packageManager = context.getApplicationContext().getPackageManager()) == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        m3428a(jSONObject, "gp", packageManager.hasSystemFeature("android.hardware.location.gps"));
        m3428a(jSONObject, "to", packageManager.hasSystemFeature("android.hardware.touchscreen"));
        m3428a(jSONObject, "mo", packageManager.hasSystemFeature("android.hardware.telephony"));
        m3428a(jSONObject, "ca", packageManager.hasSystemFeature("android.hardware.camera"));
        m3428a(jSONObject, "fl", packageManager.hasSystemFeature("android.hardware.camera.flash"));
    }

    /* renamed from: a */
    private static void m3428a(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, z ? 1 : 0);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private static JSONObject m3427b() {
        try {
            C7035c.C7036a m3389a = C7035c.m3389a();
            if (m3389a == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pro", m3389a.f28651a);
                jSONObject.put("pla", m3389a.f28652b);
                jSONObject.put("cpus", m3389a.f28653c);
                jSONObject.put("fea", m3389a.f28654d);
                jSONObject.put("imp", m3389a.f28655e);
                jSONObject.put("arc", m3389a.f28656f);
                jSONObject.put("var", m3389a.f28657g);
                jSONObject.put("par", m3389a.f28658h);
                jSONObject.put("rev", m3389a.f28659i);
                jSONObject.put("har", m3389a.f28660j);
                jSONObject.put("rev", m3389a.f28661k);
                jSONObject.put("ser", m3389a.f28662l);
                jSONObject.put("cur_cpu", C7035c.m3386d());
                jSONObject.put("max_cpu", C7035c.m3388b());
                jSONObject.put("min_cpu", C7035c.m3387c());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m3426b(Context context) {
        ULog.m3254i("walle", "[internal] begin by stateful--->>>");
        if (context != null) {
            m3417j(context);
        }
    }

    /* renamed from: b */
    private static void m3425b(Context context, JSONObject jSONObject) {
        if (context != null) {
            String m3374a = C7044j.m3374a(context);
            if (TextUtils.isEmpty(m3374a)) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(m3374a);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                if (jSONObject2.has(C7044j.f28674d)) {
                    jSONObject.put(C7044j.f28674d, jSONObject2.opt(C7044j.f28674d));
                }
                if (jSONObject2.has(C7044j.f28673c)) {
                    jSONObject.put(C7044j.f28673c, jSONObject2.opt(C7044j.f28673c));
                }
                if (!jSONObject2.has(C7044j.f28672b)) {
                    return;
                }
                jSONObject.put(C7044j.f28672b, jSONObject2.opt(C7044j.f28672b));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static void m3424c(Context context) {
        ULog.m3254i("walle", "[internal] begin by stateful--->>>");
        if (context == null || !UMEnvelopeBuild.getTransmissionSendFlag()) {
            return;
        }
        m3417j(context);
    }

    /* renamed from: d */
    public static JSONObject m3423d(Context context) {
        JSONObject m3427b;
        JSONArray m3419h;
        JSONObject m3431a;
        JSONArray m3415l;
        JSONArray m3416k;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                if (FieldManager.allow(C7143b.f28956J) && (m3416k = m3416k(applicationContext)) != null && m3416k.length() > 0) {
                    jSONObject2.put("rs", m3416k);
                }
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
            try {
                if (FieldManager.allow(C7143b.f28988ao) && (m3415l = m3415l(applicationContext)) != null && m3415l.length() > 0) {
                    jSONObject2.put("by", m3415l);
                }
            } catch (Exception e2) {
                UMCrashManager.reportCrash(applicationContext, e2);
            }
            try {
                m3429a(applicationContext, jSONObject2);
            } catch (Exception e3) {
                UMCrashManager.reportCrash(applicationContext, e3);
            }
            try {
                m3425b(applicationContext, jSONObject2);
            } catch (Exception e4) {
                UMCrashManager.reportCrash(applicationContext, e4);
            }
            try {
                if (FieldManager.allow(C7143b.f28989ap) && (m3431a = m3431a()) != null && m3431a.length() > 0) {
                    jSONObject2.put("build", m3431a);
                }
            } catch (Exception e5) {
                UMCrashManager.reportCrash(applicationContext, e5);
            }
            try {
                JSONObject m3422e = m3422e(applicationContext);
                if (m3422e != null && m3422e.length() > 0) {
                    jSONObject2.put("scr", m3422e);
                }
            } catch (Exception e6) {
                UMCrashManager.reportCrash(applicationContext, e6);
            }
            try {
                JSONObject m3421f = m3421f(applicationContext);
                if (m3421f != null && m3421f.length() > 0) {
                    jSONObject2.put("sinfo", m3421f);
                }
            } catch (Exception e7) {
                UMCrashManager.reportCrash(applicationContext, e7);
            }
            try {
                JSONArray m3420g = m3420g(applicationContext);
                if (m3420g != null && m3420g.length() > 0) {
                    jSONObject2.put("input", m3420g);
                }
            } catch (Exception e8) {
                UMCrashManager.reportCrash(applicationContext, e8);
            }
            try {
                if (FieldManager.allow(C7143b.f28980ag) && (m3419h = m3419h(applicationContext)) != null && m3419h.length() > 0) {
                    jSONObject2.put("appls", m3419h);
                }
            } catch (Exception e9) {
                UMCrashManager.reportCrash(applicationContext, e9);
            }
            try {
                JSONObject m3418i = m3418i(applicationContext);
                if (m3418i != null && m3418i.length() > 0) {
                    jSONObject2.put("mem", m3418i);
                }
            } catch (Exception e10) {
                UMCrashManager.reportCrash(applicationContext, e10);
            }
            try {
                if (FieldManager.allow(C7143b.f28990aq) && (m3427b = m3427b()) != null && m3427b.length() > 0) {
                    jSONObject2.put(C6817am.f26979w, m3427b);
                }
            } catch (Exception unused) {
            }
            try {
                jSONObject.put(C6817am.f26937au, jSONObject2);
            } catch (JSONException e11) {
                UMCrashManager.reportCrash(applicationContext, e11);
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    public static JSONObject m3422e(Context context) {
        DisplayMetrics displayMetrics;
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            try {
                jSONObject.put("a_st_h", C7030a.m3407c(context));
                jSONObject.put("a_nav_h", C7030a.m3404d(context));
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
    public static JSONObject m3421f(Context context) {
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            String packageName = applicationContext.getPackageName();
            try {
                jSONObject.put("a_fit", C7030a.m3412a(applicationContext, packageName));
                jSONObject.put("a_alut", C7030a.m3409b(applicationContext, packageName));
                jSONObject.put("a_c", C7030a.m3406c(applicationContext, packageName));
                jSONObject.put("a_uid", C7030a.m3403d(applicationContext, packageName));
                if (C7030a.m3414a()) {
                    jSONObject.put("a_root", 1);
                } else {
                    jSONObject.put("a_root", 0);
                }
                jSONObject.put("tf", C7030a.m3411b());
                jSONObject.put("s_fs", C7030a.m3413a(applicationContext));
                jSONObject.put("a_meid", DeviceConfig.getMeid(applicationContext));
                jSONObject.put("a_imsi", DeviceConfig.getImsi(applicationContext));
                jSONObject.put("st", C7030a.m3408c());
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
                jSONObject.put("hn", C7030a.m3405d());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: g */
    public static JSONArray m3420g(Context context) {
        Context applicationContext;
        List<InputMethodInfo> m3400f;
        JSONArray jSONArray = new JSONArray();
        if (context != null && (m3400f = C7030a.m3400f((applicationContext = context.getApplicationContext()))) != null) {
            for (InputMethodInfo inputMethodInfo : m3400f) {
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
    public static JSONArray m3419h(Context context) {
        Context applicationContext;
        List<C7030a.C7031a> m3399g;
        JSONArray jSONArray = new JSONArray();
        if (context != null && (m3399g = C7030a.m3399g((applicationContext = context.getApplicationContext()))) != null && !m3399g.isEmpty()) {
            for (C7030a.C7031a c7031a : m3399g) {
                if (c7031a != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("a_pn", c7031a.f28643a);
                        jSONObject.put("a_la", c7031a.f28644b);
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
    public static JSONObject m3418i(Context context) {
        Context applicationContext;
        ActivityManager.MemoryInfo m3398h;
        JSONObject jSONObject = new JSONObject();
        if (context != null && (m3398h = C7030a.m3398h((applicationContext = context.getApplicationContext()))) != null) {
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    jSONObject.put(C6817am.f26898aH, m3398h.totalMem);
                }
                jSONObject.put("f", m3398h.availMem);
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: j */
    private static void m3417j(Context context) {
        try {
            if (UMEnvelopeBuild.isReadyBuild(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                UMWorkDispatch.sendEvent(context, C7020a.f28600f, C7021b.m3449a(context).m3450a(), null);
            }
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 冷启动：5秒后触发2号数据仓遗留信封检查动作。");
            UMWorkDispatch.sendEvent(context, C7020a.f28616v, C7021b.m3449a(context).m3450a(), null, 5000L);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    /* renamed from: k */
    private static JSONArray m3416k(Context context) {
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
    private static JSONArray m3415l(Context context) {
        JSONArray jSONArray = new JSONArray();
        String m3377a = C7043i.m3377a(context);
        if (!TextUtils.isEmpty(m3377a)) {
            try {
                jSONArray.put(new JSONObject(m3377a));
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }
}
