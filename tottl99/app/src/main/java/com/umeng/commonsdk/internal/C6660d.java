package com.umeng.commonsdk.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.C6661a;
import com.umeng.commonsdk.internal.utils.C6666c;
import com.umeng.commonsdk.internal.utils.C6674i;
import com.umeng.commonsdk.internal.utils.C6675j;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.C6774b;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.d */
/* loaded from: classes.dex */
public class C6660d {
    /* renamed from: a */
    public static JSONObject m28964a() {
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
    public static void m28965a(Context context) {
        try {
            ULog.m29141i("walle", "[internal] workEvent send envelope");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6448am.f23984aM, C6651a.f24992e);
            JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, m28972d(context), UMServerURL.PATH_ANALYTICS, C6448am.f23974aC, C6651a.f24992e);
            if (buildEnvelopeWithExtHeader == null || buildEnvelopeWithExtHeader.has("exception")) {
                return;
            }
            ULog.m29141i("walle", "[internal] workEvent send envelope back, result is ok");
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
        }
    }

    /* renamed from: a */
    private static void m28966a(Context context, JSONObject jSONObject) {
        PackageManager packageManager;
        if (context == null || (packageManager = context.getApplicationContext().getPackageManager()) == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        m28967a(jSONObject, "gp", packageManager.hasSystemFeature("android.hardware.location.gps"));
        m28967a(jSONObject, "to", packageManager.hasSystemFeature("android.hardware.touchscreen"));
        m28967a(jSONObject, "mo", packageManager.hasSystemFeature("android.hardware.telephony"));
        m28967a(jSONObject, "ca", packageManager.hasSystemFeature("android.hardware.camera"));
        m28967a(jSONObject, "fl", packageManager.hasSystemFeature("android.hardware.camera.flash"));
    }

    /* renamed from: a */
    private static void m28967a(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.put(str, z ? 1 : 0);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private static JSONObject m28968b() {
        try {
            C6666c.C6667a m29006a = C6666c.m29006a();
            if (m29006a == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pro", m29006a.f25044a);
                jSONObject.put("pla", m29006a.f25045b);
                jSONObject.put("cpus", m29006a.f25046c);
                jSONObject.put("fea", m29006a.f25047d);
                jSONObject.put("imp", m29006a.f25048e);
                jSONObject.put("arc", m29006a.f25049f);
                jSONObject.put("var", m29006a.f25050g);
                jSONObject.put("par", m29006a.f25051h);
                jSONObject.put("rev", m29006a.f25052i);
                jSONObject.put("har", m29006a.f25053j);
                jSONObject.put("rev", m29006a.f25054k);
                jSONObject.put("ser", m29006a.f25055l);
                jSONObject.put("cur_cpu", C6666c.m29009d());
                jSONObject.put("max_cpu", C6666c.m29007b());
                jSONObject.put("min_cpu", C6666c.m29008c());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m28969b(Context context) {
        ULog.m29141i("walle", "[internal] begin by stateful--->>>");
        if (context != null) {
            m28978j(context);
        }
    }

    /* renamed from: b */
    private static void m28970b(Context context, JSONObject jSONObject) {
        if (context != null) {
            String m29022a = C6675j.m29022a(context);
            if (TextUtils.isEmpty(m29022a)) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(m29022a);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                if (jSONObject2.has(C6675j.f25067d)) {
                    jSONObject.put(C6675j.f25067d, jSONObject2.opt(C6675j.f25067d));
                }
                if (jSONObject2.has(C6675j.f25066c)) {
                    jSONObject.put(C6675j.f25066c, jSONObject2.opt(C6675j.f25066c));
                }
                if (!jSONObject2.has(C6675j.f25065b)) {
                    return;
                }
                jSONObject.put(C6675j.f25065b, jSONObject2.opt(C6675j.f25065b));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static void m28971c(Context context) {
        ULog.m29141i("walle", "[internal] begin by stateful--->>>");
        if (context == null || !UMEnvelopeBuild.getTransmissionSendFlag()) {
            return;
        }
        m28978j(context);
    }

    /* renamed from: d */
    public static JSONObject m28972d(Context context) {
        JSONObject m28968b;
        JSONArray m28976h;
        JSONObject m28964a;
        JSONArray m28980l;
        JSONArray m28979k;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                if (FieldManager.allow(C6774b.f25349J) && (m28979k = m28979k(applicationContext)) != null && m28979k.length() > 0) {
                    jSONObject2.put("rs", m28979k);
                }
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
            try {
                if (FieldManager.allow(C6774b.f25381ao) && (m28980l = m28980l(applicationContext)) != null && m28980l.length() > 0) {
                    jSONObject2.put("by", m28980l);
                }
            } catch (Exception e2) {
                UMCrashManager.reportCrash(applicationContext, e2);
            }
            try {
                m28966a(applicationContext, jSONObject2);
            } catch (Exception e3) {
                UMCrashManager.reportCrash(applicationContext, e3);
            }
            try {
                m28970b(applicationContext, jSONObject2);
            } catch (Exception e4) {
                UMCrashManager.reportCrash(applicationContext, e4);
            }
            try {
                if (FieldManager.allow(C6774b.f25382ap) && (m28964a = m28964a()) != null && m28964a.length() > 0) {
                    jSONObject2.put("build", m28964a);
                }
            } catch (Exception e5) {
                UMCrashManager.reportCrash(applicationContext, e5);
            }
            try {
                JSONObject m28973e = m28973e(applicationContext);
                if (m28973e != null && m28973e.length() > 0) {
                    jSONObject2.put("scr", m28973e);
                }
            } catch (Exception e6) {
                UMCrashManager.reportCrash(applicationContext, e6);
            }
            try {
                JSONObject m28974f = m28974f(applicationContext);
                if (m28974f != null && m28974f.length() > 0) {
                    jSONObject2.put("sinfo", m28974f);
                }
            } catch (Exception e7) {
                UMCrashManager.reportCrash(applicationContext, e7);
            }
            try {
                JSONArray m28975g = m28975g(applicationContext);
                if (m28975g != null && m28975g.length() > 0) {
                    jSONObject2.put("input", m28975g);
                }
            } catch (Exception e8) {
                UMCrashManager.reportCrash(applicationContext, e8);
            }
            try {
                if (FieldManager.allow(C6774b.f25373ag) && (m28976h = m28976h(applicationContext)) != null && m28976h.length() > 0) {
                    jSONObject2.put("appls", m28976h);
                }
            } catch (Exception e9) {
                UMCrashManager.reportCrash(applicationContext, e9);
            }
            try {
                JSONObject m28977i = m28977i(applicationContext);
                if (m28977i != null && m28977i.length() > 0) {
                    jSONObject2.put("mem", m28977i);
                }
            } catch (Exception e10) {
                UMCrashManager.reportCrash(applicationContext, e10);
            }
            try {
                if (FieldManager.allow(C6774b.f25383aq) && (m28968b = m28968b()) != null && m28968b.length() > 0) {
                    jSONObject2.put(C6448am.f24060w, m28968b);
                }
            } catch (Exception unused) {
            }
            try {
                jSONObject.put(C6448am.f24018au, jSONObject2);
            } catch (JSONException e11) {
                UMCrashManager.reportCrash(applicationContext, e11);
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    public static JSONObject m28973e(Context context) {
        DisplayMetrics displayMetrics;
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            try {
                jSONObject.put("a_st_h", C6661a.m28987c(context));
                jSONObject.put("a_nav_h", C6661a.m28990d(context));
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
    public static JSONObject m28974f(Context context) {
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            String packageName = applicationContext.getPackageName();
            try {
                jSONObject.put("a_fit", C6661a.m28982a(applicationContext, packageName));
                jSONObject.put("a_alut", C6661a.m28984b(applicationContext, packageName));
                jSONObject.put("a_c", C6661a.m28989c(applicationContext, packageName));
                jSONObject.put("a_uid", C6661a.m28991d(applicationContext, packageName));
                if (C6661a.m28983a()) {
                    jSONObject.put("a_root", 1);
                } else {
                    jSONObject.put("a_root", 0);
                }
                jSONObject.put("tf", C6661a.m28985b());
                jSONObject.put("s_fs", C6661a.m28981a(applicationContext));
                jSONObject.put("a_meid", DeviceConfig.getMeid(applicationContext));
                jSONObject.put("a_imsi", DeviceConfig.getImsi(applicationContext));
                jSONObject.put("st", C6661a.m28988c());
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
                jSONObject.put("hn", C6661a.m28992d());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: g */
    public static JSONArray m28975g(Context context) {
        Context applicationContext;
        List<InputMethodInfo> m28995f;
        JSONArray jSONArray = new JSONArray();
        if (context != null && (m28995f = C6661a.m28995f((applicationContext = context.getApplicationContext()))) != null) {
            for (InputMethodInfo inputMethodInfo : m28995f) {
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
    public static JSONArray m28976h(Context context) {
        Context applicationContext;
        List<C6661a.C6662a> m28996g;
        JSONArray jSONArray = new JSONArray();
        if (context != null && (m28996g = C6661a.m28996g((applicationContext = context.getApplicationContext()))) != null && !m28996g.isEmpty()) {
            for (C6661a.C6662a c6662a : m28996g) {
                if (c6662a != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("a_pn", c6662a.f25036a);
                        jSONObject.put("a_la", c6662a.f25037b);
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
    public static JSONObject m28977i(Context context) {
        Context applicationContext;
        ActivityManager.MemoryInfo m28997h;
        JSONObject jSONObject = new JSONObject();
        if (context != null && (m28997h = C6661a.m28997h((applicationContext = context.getApplicationContext()))) != null) {
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    jSONObject.put(C6448am.f23979aH, m28997h.totalMem);
                }
                jSONObject.put("f", m28997h.availMem);
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: j */
    private static void m28978j(Context context) {
        try {
            if (UMEnvelopeBuild.isReadyBuild(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                UMWorkDispatch.sendEvent(context, C6651a.f24993f, C6652b.m28945a(context).mo23951a(), null);
            }
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 冷启动：5秒后触发2号数据仓遗留信封检查动作。");
            UMWorkDispatch.sendEvent(context, C6651a.f25009v, C6652b.m28945a(context).mo23951a(), null, 5000L);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    /* renamed from: k */
    private static JSONArray m28979k(Context context) {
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
    private static JSONArray m28980l(Context context) {
        JSONArray jSONArray = new JSONArray();
        String m29018a = C6674i.m29018a(context);
        if (!TextUtils.isEmpty(m29018a)) {
            try {
                jSONArray.put(new JSONObject(m29018a));
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }
}
