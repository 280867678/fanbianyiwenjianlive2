package com.umeng.commonsdk.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.wifi.ScanResult;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import com.umeng.analytics.pro.UContent;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.ApplicationLayerUtil;
import com.umeng.commonsdk.internal.utils.CpuUtil;
import com.umeng.commonsdk.internal.utils.SystemLayerUtil;
import com.umeng.commonsdk.internal.utils.UMInternalUtils;
import com.umeng.commonsdk.internal.utils.UMProbe;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.proguard.UMCommonContent;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import com.umeng.commonsdk.stateless.UMSLConfig;
import com.umeng.commonsdk.stateless.UMSLEnvelopeBuild;
import com.umeng.commonsdk.stateless.UMSLUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.IdTracker;
import com.umeng.commonsdk.utils.UMConstant;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.umeng.commonsdk.internal.d */
/* loaded from: classes.dex */
public class UMInternalManager {
    /* renamed from: a */
    public static void m10929a(Context context) {
        try {
            ULog.m10325i("walle", "[internal] workEvent send envelope");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(UMCommonContent.f4360aw, UMInternalConfig.f4065d);
            JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, m10919e(context));
            if (buildEnvelopeWithExtHeader != null && !buildEnvelopeWithExtHeader.has("exception")) {
                ULog.m10325i("walle", "[internal] workEvent send envelope back, result is ok");
                ApplicationLayerUtil.m10888f(context);
                SystemLayerUtil.m10807d(context);
                UMSysLocationCache.m10674c(context);
            }
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
        }
    }

    /* renamed from: b */
    public static void m10925b(Context context) {
        ULog.m10325i("walle", "[internal] begin by stateful--->>>");
        if (context != null) {
            try {
                if (UMEnvelopeBuild.isReadyBuild(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                    UMWorkDispatch.sendEvent(context, UMInternalConfig.f4066e, UMInternalData.m10932a(context).m10933a(), null);
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(context, th);
            }
        }
    }

    /* renamed from: c */
    public static void m10922c(Context context) {
        if (context != null) {
            try {
                ULog.m10325i("walle", "[internal] begin by not stateful--->>>");
                context = context.getApplicationContext();
                UMSLUtils.m10392a(context, context.getFilesDir() + "/" + UMSLConfig.f4490e + "/" + Base64.encodeToString(UMInternalConfig.f4062a.getBytes(), 0), 10);
                UMSLEnvelopeBuild uMSLEnvelopeBuild = new UMSLEnvelopeBuild();
                JSONObject buildSLBaseHeader = uMSLEnvelopeBuild.buildSLBaseHeader(context);
                if (buildSLBaseHeader != null && buildSLBaseHeader.has("header")) {
                    try {
                        JSONObject jSONObject = (JSONObject) buildSLBaseHeader.opt("header");
                        if (jSONObject != null) {
                            jSONObject.put(UMCommonContent.f4360aw, UMInternalConfig.f4065d);
                        }
                    } catch (Exception unused) {
                    }
                }
                ULog.m10325i("walle", "[internal] header is " + buildSLBaseHeader.toString());
                JSONObject d = m10920d(context);
                ULog.m10325i("walle", "[internal] body is " + d.toString());
                ULog.m10325i("walle", uMSLEnvelopeBuild.buildSLEnvelope(context, buildSLBaseHeader, d, UMInternalConfig.f4062a).toString());
            } catch (Throwable th) {
                UMCrashManager.reportCrash(context, th);
            }
        }
    }

    /* renamed from: d */
    public static JSONObject m10920d(Context context) {
        JSONArray p;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                try {
                    if (FieldManager.allow(UMConstant.f4841ad) && (p = m10908p(applicationContext)) != null && p.length() > 0) {
                        jSONObject2.put("run_server", p);
                    }
                } catch (Exception e) {
                    UMCrashManager.reportCrash(applicationContext, e);
                }
                try {
                    if (FieldManager.allow(UMConstant.f4842ae)) {
                        String k = ApplicationLayerUtil.m10879k(applicationContext);
                        if (!TextUtils.isEmpty(k)) {
                            jSONObject2.put("imsi", k);
                        }
                    }
                } catch (Exception e2) {
                    UMCrashManager.reportCrash(applicationContext, e2);
                }
                try {
                    if (FieldManager.allow(UMConstant.f4843af)) {
                        String l = ApplicationLayerUtil.m10878l(applicationContext);
                        if (!TextUtils.isEmpty(l)) {
                            jSONObject2.put("meid", l);
                        }
                    }
                } catch (Exception e3) {
                    UMCrashManager.reportCrash(applicationContext, e3);
                }
                try {
                    jSONObject.put(UMModuleRegister.INNER, jSONObject2);
                } catch (JSONException e4) {
                    UMCrashManager.reportCrash(applicationContext, e4);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    public static JSONObject m10919e(Context context) {
        JSONObject c;
        JSONObject d;
        JSONArray o;
        JSONObject n;
        JSONArray m;
        JSONArray l;
        JSONObject o2;
        JSONArray k;
        JSONObject i;
        JSONObject h;
        JSONObject b;
        JSONObject a;
        JSONArray r;
        JSONArray q;
        JSONArray p;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                if (FieldManager.allow(UMConstant.f4815E) && (p = m10908p(applicationContext)) != null && p.length() > 0) {
                    jSONObject2.put("rs", p);
                }
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
            try {
                if (FieldManager.allow(UMConstant.f4836Z) && (q = m10907q(applicationContext)) != null && q.length() > 0) {
                    jSONObject2.put("bstn", q);
                }
            } catch (Exception e2) {
                UMCrashManager.reportCrash(applicationContext, e2);
            }
            try {
                if (FieldManager.allow(UMConstant.f4816F) && (r = m10906r(applicationContext)) != null && r.length() > 0) {
                    jSONObject2.put("by", r);
                }
            } catch (Exception e3) {
                UMCrashManager.reportCrash(applicationContext, e3);
            }
            try {
                m10928a(applicationContext, jSONObject2);
            } catch (Exception e4) {
                UMCrashManager.reportCrash(applicationContext, e4);
            }
            try {
                m10924b(applicationContext, jSONObject2);
            } catch (Exception e5) {
                UMCrashManager.reportCrash(applicationContext, e5);
            }
            try {
                if (FieldManager.allow(UMConstant.f4825O) && (a = m10930a()) != null && a.length() > 0) {
                    jSONObject2.put("sd", a);
                }
            } catch (Exception e6) {
                UMCrashManager.reportCrash(applicationContext, e6);
            }
            try {
                if (FieldManager.allow(UMConstant.f4826P) && (b = m10926b()) != null && b.length() > 0) {
                    jSONObject2.put("build", b);
                }
            } catch (Exception e7) {
                UMCrashManager.reportCrash(applicationContext, e7);
            }
            try {
                if (FieldManager.allow(UMConstant.f4827Q)) {
                    JSONObject jSONObject3 = new JSONObject();
                    JSONArray g = m10917g(applicationContext);
                    if (g != null && g.length() > 0) {
                        try {
                            jSONObject3.put("a_sr", g);
                        } catch (JSONException unused) {
                        }
                    }
                    JSONArray c2 = SystemLayerUtil.m10809c(applicationContext);
                    if (c2 != null && c2.length() > 0) {
                        try {
                            jSONObject3.put("stat", c2);
                        } catch (JSONException unused2) {
                        }
                    }
                    jSONObject2.put("sr", jSONObject3);
                }
            } catch (Exception e8) {
                UMCrashManager.reportCrash(applicationContext, e8);
            }
            try {
                if (FieldManager.allow(UMConstant.f4828R) && (h = m10916h(applicationContext)) != null && h.length() > 0) {
                    jSONObject2.put("scr", h);
                }
            } catch (Exception e9) {
                UMCrashManager.reportCrash(applicationContext, e9);
            }
            try {
                if (FieldManager.allow(UMConstant.f4829S) && (i = m10915i(applicationContext)) != null && i.length() > 0) {
                    jSONObject2.put("sinfo", i);
                }
            } catch (Exception e10) {
                UMCrashManager.reportCrash(applicationContext, e10);
            }
            try {
                if (FieldManager.allow(UMConstant.f4830T)) {
                    JSONObject jSONObject4 = new JSONObject();
                    JSONArray e11 = ApplicationLayerUtil.m10891e(applicationContext);
                    if (e11 != null && e11.length() > 0) {
                        try {
                            jSONObject4.put("wl", e11);
                        } catch (JSONException unused3) {
                        }
                    }
                    JSONArray j = m10914j(applicationContext);
                    if (j != null && j.length() > 0) {
                        try {
                            jSONObject4.put("a_wls", j);
                        } catch (JSONException unused4) {
                        }
                    }
                    jSONObject2.put("winfo", jSONObject4);
                }
            } catch (Exception e12) {
                UMCrashManager.reportCrash(applicationContext, e12);
            }
            try {
                if (FieldManager.allow(UMConstant.f4831U) && (k = m10913k(applicationContext)) != null && k.length() > 0) {
                    jSONObject2.put("input", k);
                }
            } catch (Exception e13) {
                UMCrashManager.reportCrash(applicationContext, e13);
            }
            try {
                if (FieldManager.allow(UMConstant.f4832V) && (o2 = ApplicationLayerUtil.m10875o(applicationContext)) != null && o2.length() > 0) {
                    jSONObject2.put("bt", o2);
                }
            } catch (Exception e14) {
                UMCrashManager.reportCrash(applicationContext, e14);
            }
            try {
                if (FieldManager.allow(UMConstant.f4838aa) && (l = m10912l(applicationContext)) != null && l.length() > 0) {
                    jSONObject2.put("cam", l);
                }
            } catch (Exception e15) {
                UMCrashManager.reportCrash(applicationContext, e15);
            }
            try {
                if (FieldManager.allow(UMConstant.f4839ab) && (m = m10911m(applicationContext)) != null && m.length() > 0) {
                    jSONObject2.put("appls", m);
                }
            } catch (Exception e16) {
                UMCrashManager.reportCrash(applicationContext, e16);
            }
            try {
                if (FieldManager.allow(UMConstant.f4833W) && (n = m10910n(applicationContext)) != null && n.length() > 0) {
                    jSONObject2.put("mem", n);
                }
            } catch (Exception e17) {
                UMCrashManager.reportCrash(applicationContext, e17);
            }
            try {
                if (FieldManager.allow(UMConstant.f4840ac) && (o = m10909o(applicationContext)) != null && o.length() > 0) {
                    jSONObject2.put("lbs", o);
                }
            } catch (Exception e18) {
                UMCrashManager.reportCrash(applicationContext, e18);
            }
            try {
                if (FieldManager.allow(UMConstant.f4834X) && (d = m10921d()) != null && d.length() > 0) {
                    jSONObject2.put(UMCommonContent.f4384v, d);
                }
            } catch (Exception unused5) {
            }
            try {
                if (FieldManager.allow(UMConstant.f4835Y) && (c = m10923c()) != null && c.length() > 0) {
                    jSONObject2.put("rom", c);
                }
            } catch (Exception unused6) {
            }
            try {
                jSONObject.put(UMCommonContent.f4348ak, jSONObject2);
            } catch (JSONException e19) {
                UMCrashManager.reportCrash(applicationContext, e19);
            }
        }
        return jSONObject;
    }

    /* renamed from: f */
    public static String m10918f(Context context) {
        try {
            IdTracker a = IdTracker.m10245a(context);
            if (a == null) {
                return null;
            }
            a.m10247a();
            String encodeToString = Base64.encodeToString(new TSerializer().m10532a(a.m10242b()), 0);
            if (!TextUtils.isEmpty(encodeToString)) {
                return encodeToString;
            }
            return null;
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
            return null;
        }
    }

    /* renamed from: g */
    public static JSONArray m10917g(Context context) {
        if (context != null) {
            return UMInternalUtils.m10788g(context.getApplicationContext());
        }
        return null;
    }

    /* renamed from: h */
    public static JSONObject m10916h(Context context) {
        DisplayMetrics displayMetrics;
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            try {
                jSONObject.put("a_st_h", ApplicationLayerUtil.m10884h(context));
                jSONObject.put("a_nav_h", ApplicationLayerUtil.m10882i(context));
                if (!(context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null)) {
                    jSONObject.put("a_den", displayMetrics.density);
                    jSONObject.put("a_dpi", displayMetrics.densityDpi);
                }
            } catch (Exception e) {
                UMCrashManager.reportCrash(context, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: i */
    public static JSONObject m10915i(Context context) {
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            String packageName = applicationContext.getPackageName();
            try {
                jSONObject.put("a_fit", ApplicationLayerUtil.m10902a(applicationContext, packageName));
                jSONObject.put("a_alut", ApplicationLayerUtil.m10899b(applicationContext, packageName));
                jSONObject.put("a_c", ApplicationLayerUtil.m10896c(applicationContext, packageName));
                jSONObject.put("a_uid", ApplicationLayerUtil.m10893d(applicationContext, packageName));
                if (ApplicationLayerUtil.m10905a()) {
                    jSONObject.put("a_root", 1);
                } else {
                    jSONObject.put("a_root", 0);
                }
                jSONObject.put("tf", ApplicationLayerUtil.m10901b());
                jSONObject.put("s_fs", ApplicationLayerUtil.m10903a(applicationContext));
                jSONObject.put("a_meid", ApplicationLayerUtil.m10878l(applicationContext));
                jSONObject.put("a_imsi", ApplicationLayerUtil.m10879k(applicationContext));
                jSONObject.put("st", ApplicationLayerUtil.m10889f());
                String b = UMInternalUtils.m10794b(applicationContext);
                if (!TextUtils.isEmpty(b)) {
                    try {
                        jSONObject.put("a_iccid", b);
                    } catch (Exception unused) {
                    }
                }
                String c = UMInternalUtils.m10792c(applicationContext);
                if (!TextUtils.isEmpty(c)) {
                    try {
                        jSONObject.put("a_simei", c);
                    } catch (Exception unused2) {
                    }
                }
                jSONObject.put("hn", ApplicationLayerUtil.m10887g());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: j */
    public static JSONArray m10914j(Context context) {
        Context applicationContext;
        List<ScanResult> b;
        JSONArray jSONArray = new JSONArray();
        if (!(context == null || (b = ApplicationLayerUtil.m10900b((applicationContext = context.getApplicationContext()))) == null || b.size() <= 0)) {
            for (ScanResult scanResult : b) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("a_bssid", scanResult.BSSID);
                    jSONObject.put("a_ssid", scanResult.SSID);
                    jSONObject.put("a_cap", scanResult.capabilities);
                    jSONObject.put("a_fcy", scanResult.frequency);
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put("a_c0", scanResult.centerFreq0);
                    jSONObject.put("a_c1", scanResult.centerFreq1);
                    jSONObject.put("a_cw", scanResult.channelWidth);
                    if (scanResult.is80211mcResponder()) {
                        jSONObject.put("a_is80211", 1);
                    } else {
                        jSONObject.put("a_is80211", 0);
                    }
                    if (scanResult.isPasspointNetwork()) {
                        jSONObject.put("a_isppn", 1);
                    } else {
                        jSONObject.put("a_isppn", 0);
                    }
                    jSONObject.put("a_ofn", scanResult.operatorFriendlyName);
                    jSONObject.put("a_vn", scanResult.venueName);
                    jSONObject.put("a_dc", scanResult.describeContents());
                    jSONArray.put(jSONObject);
                } catch (Exception e) {
                    UMCrashManager.reportCrash(applicationContext, e);
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: k */
    public static JSONArray m10913k(Context context) {
        Context applicationContext;
        List<InputMethodInfo> m;
        JSONArray jSONArray = new JSONArray();
        if (!(context == null || (m = ApplicationLayerUtil.m10877m((applicationContext = context.getApplicationContext()))) == null)) {
            for (InputMethodInfo inputMethodInfo : m) {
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

    /* renamed from: l */
    public static JSONArray m10912l(Context context) {
        Context applicationContext;
        List<SystemLayerUtil.C0687a> e;
        JSONArray jSONArray = new JSONArray();
        if (!(context == null || (e = SystemLayerUtil.m10805e((applicationContext = context.getApplicationContext()))) == null || e.isEmpty())) {
            for (SystemLayerUtil.C0687a aVar : e) {
                if (aVar != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("a_w", aVar.f4179a);
                        jSONObject.put("a_h", aVar.f4180b);
                        jSONObject.put("ts", System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception e2) {
                        UMCrashManager.reportCrash(applicationContext, e2);
                    }
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: m */
    public static JSONArray m10911m(Context context) {
        Context applicationContext;
        List<ApplicationLayerUtil.C0676a> p;
        JSONArray jSONArray = new JSONArray();
        if (!(context == null || (p = ApplicationLayerUtil.m10874p((applicationContext = context.getApplicationContext()))) == null || p.isEmpty())) {
            for (ApplicationLayerUtil.C0676a aVar : p) {
                if (aVar != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("a_pn", aVar.f4089a);
                        jSONObject.put("a_la", aVar.f4090b);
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

    /* renamed from: n */
    public static JSONObject m10910n(Context context) {
        Context applicationContext;
        ActivityManager.MemoryInfo q;
        JSONObject jSONObject = new JSONObject();
        if (!(context == null || (q = ApplicationLayerUtil.m10873q((applicationContext = context.getApplicationContext()))) == null)) {
            try {
                jSONObject.put(UMCommonContent.f4355ar, q.totalMem);
                jSONObject.put("f", q.availMem);
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                UMCrashManager.reportCrash(applicationContext, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: o */
    private static JSONArray m10909o(Context context) {
        if (context != null) {
            return UMSysLocationCache.m10675b(context.getApplicationContext());
        }
        return null;
    }

    /* renamed from: p */
    private static JSONArray m10908p(Context context) {
        Throwable th;
        List<ActivityManager.RunningServiceInfo> runningServices;
        JSONArray jSONArray = null;
        if (context == null) {
            return null;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
            if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null || runningServices.isEmpty()) {
                return null;
            }
            for (int i = 0; i < runningServices.size(); i++) {
                if (!(runningServices.get(i) == null || runningServices.get(i).service == null || runningServices.get(i).service.getClassName() == null || runningServices.get(i).service.getPackageName() == null)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("sn", runningServices.get(i).service.getClassName().toString());
                        jSONObject.put(UContent.f3503ad, runningServices.get(i).service.getPackageName().toString());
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
                UMCrashManager.reportCrash(context, th);
                return jSONArray;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: q */
    private static JSONArray m10907q(Context context) {
        JSONArray jSONArray = new JSONArray();
        JSONObject d = UMInternalUtils.m10791d(context);
        if (d != null) {
            try {
                String e = UMInternalUtils.m10790e(context);
                if (!TextUtils.isEmpty(e)) {
                    d.put("sig", e);
                }
                jSONArray.put(d);
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }

    /* renamed from: r */
    private static JSONArray m10906r(Context context) {
        JSONArray jSONArray = new JSONArray();
        String f = UMInternalUtils.m10789f(context);
        if (!TextUtils.isEmpty(f)) {
            try {
                jSONArray.put(new JSONObject(f));
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }

    /* renamed from: b */
    private static void m10924b(Context context, JSONObject jSONObject) {
        if (context != null) {
            String a = UMProbe.m10786a(context);
            if (!TextUtils.isEmpty(a)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(a);
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    if (jSONObject2.has(UMProbe.f4188d) && FieldManager.allow(UMConstant.f4822L)) {
                        jSONObject.put(UMProbe.f4188d, jSONObject2.opt(UMProbe.f4188d));
                    }
                    if (jSONObject2.has(UMProbe.f4187c) && FieldManager.allow(UMConstant.f4823M)) {
                        jSONObject.put(UMProbe.f4187c, jSONObject2.opt(UMProbe.f4187c));
                    }
                    if (jSONObject2.has(UMProbe.f4186b) && FieldManager.allow(UMConstant.f4824N)) {
                        jSONObject.put(UMProbe.f4186b, jSONObject2.opt(UMProbe.f4186b));
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: a */
    private static void m10928a(Context context, JSONObject jSONObject) {
        PackageManager packageManager;
        if (context != null && (packageManager = context.getApplicationContext().getPackageManager()) != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (FieldManager.allow(UMConstant.f4817G)) {
                m10927a(jSONObject, "gp", packageManager.hasSystemFeature("android.hardware.location.gps"));
            }
            if (FieldManager.allow(UMConstant.f4818H)) {
                m10927a(jSONObject, "to", packageManager.hasSystemFeature("android.hardware.touchscreen"));
            }
            if (FieldManager.allow(UMConstant.f4819I)) {
                m10927a(jSONObject, "mo", packageManager.hasSystemFeature("android.hardware.telephony"));
            }
            if (FieldManager.allow(UMConstant.f4820J)) {
                m10927a(jSONObject, "ca", packageManager.hasSystemFeature("android.hardware.camera"));
            }
            if (FieldManager.allow(UMConstant.f4821K)) {
                m10927a(jSONObject, "fl", packageManager.hasSystemFeature("android.hardware.camera.flash"));
            }
        }
    }

    /* renamed from: b */
    public static JSONObject m10926b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("a_pr", Build.PRODUCT);
            jSONObject.put("a_bl", Build.BOOTLOADER);
            jSONObject.put("a_rv", Build.getRadioVersion());
            jSONObject.put("a_fp", Build.FINGERPRINT);
            jSONObject.put("a_hw", Build.HARDWARE);
            jSONObject.put("a_host", Build.HOST);
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            int i2 = 0;
            while (true) {
                String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                if (i2 >= strArr.length) {
                    break;
                }
                jSONArray.put(strArr[i2]);
                i2++;
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("a_s32", jSONArray);
            }
            JSONArray jSONArray2 = new JSONArray();
            int i3 = 0;
            while (true) {
                String[] strArr2 = Build.SUPPORTED_64_BIT_ABIS;
                if (i3 >= strArr2.length) {
                    break;
                }
                jSONArray2.put(strArr2[i3]);
                i3++;
            }
            if (jSONArray2.length() > 0) {
                jSONObject.put("a_s64", jSONArray2);
            }
            JSONArray jSONArray3 = new JSONArray();
            while (true) {
                String[] strArr3 = Build.SUPPORTED_ABIS;
                if (i >= strArr3.length) {
                    break;
                }
                jSONArray3.put(strArr3[i]);
                i++;
            }
            if (jSONArray3.length() > 0) {
                jSONObject.put("a_sa", jSONArray3);
            }
            jSONObject.put("a_ta", Build.TAGS);
            jSONObject.put("a_uk", IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN);
            jSONObject.put("a_user", Build.USER);
            jSONObject.put("a_cpu1", Build.CPU_ABI);
            jSONObject.put("a_cpu2", Build.CPU_ABI2);
            jSONObject.put("a_ra", Build.RADIO);
            jSONObject.put("a_bos", Build.VERSION.BASE_OS);
            jSONObject.put("a_pre", Build.VERSION.PREVIEW_SDK_INT);
            jSONObject.put("a_sp", Build.VERSION.SECURITY_PATCH);
            jSONObject.put("a_cn", Build.VERSION.CODENAME);
            jSONObject.put("a_intl", Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: c */
    private static JSONObject m10923c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tot_s", ApplicationLayerUtil.m10885h());
            jSONObject.put("ava_s", ApplicationLayerUtil.m10883i());
            jSONObject.put("ts", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: d */
    private static JSONObject m10921d() {
        try {
            CpuUtil.C0683a a = CpuUtil.m10853a();
            if (a == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pro", a.f4119a);
                jSONObject.put("pla", a.f4120b);
                jSONObject.put("cpus", a.f4121c);
                jSONObject.put("fea", a.f4122d);
                jSONObject.put("imp", a.f4123e);
                jSONObject.put("arc", a.f4124f);
                jSONObject.put("var", a.f4125g);
                jSONObject.put("par", a.f4126h);
                jSONObject.put("rev", a.f4127i);
                jSONObject.put("har", a.f4128j);
                jSONObject.put("rev", a.f4129k);
                jSONObject.put("ser", a.f4130l);
                jSONObject.put("cur_cpu", CpuUtil.m10850d());
                jSONObject.put("max_cpu", CpuUtil.m10852b());
                jSONObject.put("min_cpu", CpuUtil.m10851c());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: a */
    private static void m10927a(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                if (z) {
                    jSONObject.put(str, 1);
                } else {
                    jSONObject.put(str, 0);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static JSONObject m10930a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("f", ApplicationLayerUtil.m10898c());
            jSONObject.put(UMCommonContent.f4355ar, ApplicationLayerUtil.m10895d());
            jSONObject.put("ts", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
