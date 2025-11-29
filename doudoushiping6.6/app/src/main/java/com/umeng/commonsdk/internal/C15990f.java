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
import com.fasterxml.jackson.databind.annotation.AbstractC4856e;
import com.one.cucumber.constants.C8899c;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.framework.C15971b;
import com.umeng.commonsdk.framework.C15976e;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.internal.utils.C15997f;
import com.umeng.commonsdk.internal.utils.C16007i;
import com.umeng.commonsdk.internal.utils.C16013n;
import com.umeng.commonsdk.internal.utils.C16017o;
import com.umeng.commonsdk.internal.utils.C16018p;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16035ak;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.proguard.C16057ba;
import com.umeng.commonsdk.stateless.C16093a;
import com.umeng.commonsdk.stateless.C16101c;
import com.umeng.commonsdk.stateless.C16108g;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.commonsdk.statistics.p408b.C16147g;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.f */
/* loaded from: classes3.dex */
public class C15990f {
    /* renamed from: a */
    public static void m24617a(Context context) {
        try {
            C16138j.m23900a("walle", "[internal] workEvent send envelope");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C16041ao.f49868au, C15987c.f49620d);
            JSONObject a = C15970a.m24684a(context, jSONObject, m24607e(context));
            if (a != null && !a.has("exception")) {
                C16138j.m23900a("walle", "[internal] workEvent send envelope back, result is ok");
                C15997f.m24560f(context);
                C16013n.m24480d(context);
            }
        } catch (Exception e) {
            C16030ag.m24421a(context, e);
        }
    }

    /* renamed from: b */
    public static void m24613b(Context context) {
        C16138j.m23900a("walle", "[internal] begin by stateful--->>>");
        if (context != null) {
            try {
                if (C15970a.m24686a(context, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                    C15971b.m24681a(context, C15987c.f49621e, C15988d.m24619a(context).m24620a(), null);
                }
            } catch (Throwable th) {
                C16030ag.m24421a(context, th);
            }
        }
    }

    /* renamed from: c */
    public static void m24610c(Context context) {
        if (context != null) {
            try {
                C16138j.m23900a("walle", "[internal] begin by not stateful--->>>");
                context = context.getApplicationContext();
                C16108g.m24058a(context, context.getFilesDir() + "/" + C16101c.f50080e + "/" + Base64.encodeToString(C15987c.f49617a.getBytes(), 0), 10);
                C16093a aVar = new C16093a();
                JSONObject a = aVar.m24162a(context);
                if (a != null && a.has("header")) {
                    try {
                        JSONObject jSONObject = (JSONObject) a.opt("header");
                        if (jSONObject != null) {
                            jSONObject.put(C16041ao.f49868au, C15987c.f49620d);
                        }
                    } catch (Exception unused) {
                    }
                }
                C16138j.m23900a("walle", "[internal] header is " + a.toString());
                JSONObject d = m24608d(context);
                C16138j.m23900a("walle", "[internal] body is " + d.toString());
                C16138j.m23900a("walle", aVar.m24161a(context, a, d, C15987c.f49617a).toString());
            } catch (Throwable th) {
                C16030ag.m24421a(context, th);
            }
        }
    }

    /* renamed from: d */
    public static JSONObject m24608d(Context context) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                try {
                    JSONArray p = m24596p(applicationContext);
                    if (p != null && p.length() > 0) {
                        jSONObject2.put("run_server", p);
                    }
                } catch (Exception e) {
                    C16030ag.m24421a(applicationContext, e);
                }
                try {
                    String k = C15997f.m24551k(applicationContext);
                    if (!TextUtils.isEmpty(k)) {
                        jSONObject2.put("imsi", k);
                    }
                } catch (Exception e2) {
                    C16030ag.m24421a(applicationContext, e2);
                }
                try {
                    String l = C15997f.m24550l(applicationContext);
                    if (!TextUtils.isEmpty(l)) {
                        jSONObject2.put("meid", l);
                    }
                } catch (Exception e3) {
                    C16030ag.m24421a(applicationContext, e3);
                }
                try {
                    jSONObject.put(C15976e.f49582d, jSONObject2);
                } catch (JSONException e4) {
                    C16030ag.m24421a(applicationContext, e4);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    public static JSONObject m24607e(Context context) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                JSONArray p = m24596p(applicationContext);
                if (p != null && p.length() > 0) {
                    jSONObject2.put("rs", p);
                }
            } catch (Exception e) {
                C16030ag.m24421a(applicationContext, e);
            }
            try {
                JSONArray q = m24595q(applicationContext);
                if (q != null && q.length() > 0) {
                    jSONObject2.put("bstn", q);
                }
            } catch (Exception e2) {
                C16030ag.m24421a(applicationContext, e2);
            }
            try {
                JSONArray r = m24594r(applicationContext);
                if (r != null && r.length() > 0) {
                    jSONObject2.put("by", r);
                }
            } catch (Exception e3) {
                C16030ag.m24421a(applicationContext, e3);
            }
            try {
                m24616a(applicationContext, jSONObject2);
            } catch (Exception e4) {
                C16030ag.m24421a(applicationContext, e4);
            }
            try {
                m24612b(applicationContext, jSONObject2);
            } catch (Exception e5) {
                C16030ag.m24421a(applicationContext, e5);
            }
            try {
                JSONObject a = m24618a();
                if (a != null && a.length() > 0) {
                    jSONObject2.put("sd", a);
                }
            } catch (Exception e6) {
                C16030ag.m24421a(applicationContext, e6);
            }
            try {
                JSONObject b = m24614b();
                if (b != null && b.length() > 0) {
                    jSONObject2.put(AbstractC4856e.f14518a, b);
                }
            } catch (Exception e7) {
                C16030ag.m24421a(applicationContext, e7);
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                JSONArray g = m24605g(applicationContext);
                if (g != null && g.length() > 0) {
                    try {
                        jSONObject3.put("a_sr", g);
                    } catch (JSONException unused) {
                    }
                }
                JSONArray c = C16013n.m24482c(applicationContext);
                if (c != null && c.length() > 0) {
                    try {
                        jSONObject3.put("stat", c);
                    } catch (JSONException unused2) {
                    }
                }
                jSONObject2.put("sr", jSONObject3);
            } catch (Exception e8) {
                C16030ag.m24421a(applicationContext, e8);
            }
            try {
                JSONObject h = m24604h(applicationContext);
                if (h != null && h.length() > 0) {
                    jSONObject2.put("scr", h);
                }
            } catch (Exception e9) {
                C16030ag.m24421a(applicationContext, e9);
            }
            try {
                JSONObject i = m24603i(applicationContext);
                if (i != null && i.length() > 0) {
                    jSONObject2.put("sinfo", i);
                }
            } catch (Exception e10) {
                C16030ag.m24421a(applicationContext, e10);
            }
            try {
                JSONObject jSONObject4 = new JSONObject();
                JSONArray e11 = C15997f.m24563e(applicationContext);
                if (e11 != null && e11.length() > 0) {
                    try {
                        jSONObject4.put("wl", e11);
                    } catch (JSONException unused3) {
                    }
                }
                JSONArray j = m24602j(applicationContext);
                if (j != null && j.length() > 0) {
                    try {
                        jSONObject4.put("a_wls", j);
                    } catch (JSONException unused4) {
                    }
                }
                jSONObject2.put("winfo", jSONObject4);
            } catch (Exception e12) {
                C16030ag.m24421a(applicationContext, e12);
            }
            try {
                JSONArray k = m24601k(applicationContext);
                if (k != null && k.length() > 0) {
                    jSONObject2.put("input", k);
                }
            } catch (Exception e13) {
                C16030ag.m24421a(applicationContext, e13);
            }
            try {
                JSONObject o = C15997f.m24547o(applicationContext);
                if (o != null && o.length() > 0) {
                    jSONObject2.put("bt", o);
                }
            } catch (Exception e14) {
                C16030ag.m24421a(applicationContext, e14);
            }
            try {
                JSONArray l = m24600l(applicationContext);
                if (l != null && l.length() > 0) {
                    jSONObject2.put("cam", l);
                }
            } catch (Exception e15) {
                C16030ag.m24421a(applicationContext, e15);
            }
            try {
                JSONArray m = m24599m(applicationContext);
                if (m != null && m.length() > 0) {
                    jSONObject2.put("appls", m);
                }
            } catch (Exception e16) {
                C16030ag.m24421a(applicationContext, e16);
            }
            try {
                JSONObject n = m24598n(applicationContext);
                if (n != null && n.length() > 0) {
                    jSONObject2.put("mem", n);
                }
            } catch (Exception e17) {
                C16030ag.m24421a(applicationContext, e17);
            }
            try {
                JSONObject o2 = m24597o(applicationContext);
                if (o2 != null && o2.length() > 0) {
                    jSONObject2.put("lbs", o2);
                }
            } catch (Exception e18) {
                C16030ag.m24421a(applicationContext, e18);
            }
            try {
                JSONObject d = m24609d();
                if (d != null && d.length() > 0) {
                    jSONObject2.put(C16041ao.f49894v, d);
                }
            } catch (Exception unused5) {
            }
            try {
                JSONObject c2 = m24611c();
                if (c2 != null && c2.length() > 0) {
                    jSONObject2.put("rom", c2);
                }
            } catch (Exception unused6) {
            }
            try {
                jSONObject.put(C16041ao.f49858ak, jSONObject2);
            } catch (JSONException e19) {
                C16030ag.m24421a(applicationContext, e19);
            }
        }
        return jSONObject;
    }

    /* renamed from: c */
    private static JSONObject m24611c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tot_s", C15997f.m24557h());
            jSONObject.put("ava_s", C15997f.m24555i());
            jSONObject.put("ts", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: d */
    private static JSONObject m24609d() {
        JSONObject jSONObject = new JSONObject();
        try {
            C16007i.C16008a a = C16007i.m24525a();
            if (a != null) {
                jSONObject.put("pro", a.f49672a);
                jSONObject.put("pla", a.f49673b);
                jSONObject.put("cpus", a.f49674c);
                jSONObject.put("fea", a.f49675d);
                jSONObject.put("imp", a.f49676e);
                jSONObject.put("arc", a.f49677f);
                jSONObject.put("var", a.f49678g);
                jSONObject.put("par", a.f49679h);
                jSONObject.put("rev", a.f49680i);
                jSONObject.put("har", a.f49681j);
                jSONObject.put("rev", a.f49682k);
                jSONObject.put("ser", a.f49683l);
                jSONObject.put("cur_cpu", C16007i.m24522d());
                jSONObject.put("max_cpu", C16007i.m24524b());
                jSONObject.put("min_cpu", C16007i.m24523c());
                jSONObject.put("ts", System.currentTimeMillis());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: o */
    private static JSONObject m24597o(Context context) {
        if (context != null) {
            return C16035ak.m24412b(context.getApplicationContext());
        }
        return null;
    }

    /* renamed from: p */
    private static JSONArray m24596p(Context context) {
        Throwable th;
        List<ActivityManager.RunningServiceInfo> runningServices;
        JSONArray jSONArray = null;
        if (context == null) {
            return null;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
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
                C16030ag.m24421a(context, th);
                return jSONArray;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: q */
    private static JSONArray m24595q(Context context) {
        JSONArray jSONArray = new JSONArray();
        JSONObject d = C16017o.m24464d(context);
        if (d != null) {
            try {
                String e = C16017o.m24463e(context);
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
    private static JSONArray m24594r(Context context) {
        JSONArray jSONArray = new JSONArray();
        String f = C16017o.m24462f(context);
        if (!TextUtils.isEmpty(f)) {
            try {
                jSONArray.put(new JSONObject(f));
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v3, types: [org.json.JSONObject, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* renamed from: s */
    private static JSONArray m24593s(Context context) {
        ?? jSONArray = new JSONArray();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            String a = C16017o.m24469a(applicationContext);
            JSONObject jSONObject = 0;
            jSONObject = null;
            if (!TextUtils.isEmpty(a)) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put(C16041ao.f49844X, a);
                    } catch (Exception unused) {
                    }
                    jSONObject = jSONObject2;
                } catch (Exception unused2) {
                }
            }
            String b = C16017o.m24467b(applicationContext);
            if (!TextUtils.isEmpty(b)) {
                if (jSONObject == null) {
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused3) {
                    }
                }
                jSONObject.put(C16041ao.f49845Y, b);
            }
            String c = C16017o.m24465c(applicationContext);
            if (!TextUtils.isEmpty(c)) {
                if (jSONObject == null) {
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused4) {
                    }
                }
                jSONObject.put(C16041ao.f49846Z, c);
            }
            ?? d = C16017o.m24464d(applicationContext);
            if (d != null) {
                try {
                    String e = C16017o.m24463e(applicationContext);
                    if (!TextUtils.isEmpty(e)) {
                        d.put("signalscale", e);
                    }
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put(C16041ao.f49849ab, (Object) d);
                } catch (Exception unused5) {
                }
            }
            String f = C16017o.m24462f(applicationContext);
            if (!TextUtils.isEmpty(f)) {
                if (jSONObject == null) {
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused6) {
                    }
                }
                jSONObject.put(C16041ao.f49843W, new JSONObject(f));
            }
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    private static void m24616a(Context context, JSONObject jSONObject) {
        PackageManager packageManager;
        if (context != null && (packageManager = context.getApplicationContext().getPackageManager()) != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            m24615a(jSONObject, "gp", packageManager.hasSystemFeature("android.hardware.location.gps"));
            m24615a(jSONObject, "to", packageManager.hasSystemFeature("android.hardware.touchscreen"));
            m24615a(jSONObject, "mo", packageManager.hasSystemFeature("android.hardware.telephony"));
            m24615a(jSONObject, "ca", packageManager.hasSystemFeature("android.hardware.camera"));
            m24615a(jSONObject, "fl", packageManager.hasSystemFeature("android.hardware.camera.flash"));
        }
    }

    /* renamed from: a */
    private static void m24615a(JSONObject jSONObject, String str, boolean z) {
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

    /* renamed from: b */
    private static void m24612b(Context context, JSONObject jSONObject) {
        if (context != null) {
            String a = C16018p.m24459a(context);
            if (!TextUtils.isEmpty(a)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(a);
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    if (jSONObject2.has(C16018p.f49738d)) {
                        jSONObject.put(C16018p.f49738d, jSONObject2.opt(C16018p.f49738d));
                    }
                    if (jSONObject2.has(C16018p.f49737c)) {
                        jSONObject.put(C16018p.f49737c, jSONObject2.opt(C16018p.f49737c));
                    }
                    if (jSONObject2.has(C16018p.f49736b)) {
                        jSONObject.put(C16018p.f49736b, jSONObject2.opt(C16018p.f49736b));
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: f */
    public static String m24606f(Context context) {
        try {
            C16147g a = C16147g.m23825a(context);
            if (a == null) {
                return null;
            }
            a.m23827a();
            String encodeToString = Base64.encodeToString(new C16057ba().m24342a(a.m23822b()), 0);
            if (!TextUtils.isEmpty(encodeToString)) {
                return encodeToString;
            }
            return null;
        } catch (Exception e) {
            C16030ag.m24421a(context, e);
            return null;
        }
    }

    /* renamed from: a */
    public static JSONObject m24618a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C8899c.C8901b.f28961f, C15997f.m24570c());
            jSONObject.put("t", C15997f.m24567d());
            jSONObject.put("ts", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static JSONObject m24614b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("a_pr", Build.PRODUCT);
            jSONObject.put("a_bl", Build.BOOTLOADER);
            if (Build.VERSION.SDK_INT >= 14) {
                jSONObject.put("a_rv", Build.getRadioVersion());
            }
            jSONObject.put("a_fp", Build.FINGERPRINT);
            jSONObject.put("a_hw", Build.HARDWARE);
            jSONObject.put("a_host", Build.HOST);
            if (Build.VERSION.SDK_INT >= 21) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < Build.SUPPORTED_32_BIT_ABIS.length; i++) {
                    jSONArray.put(Build.SUPPORTED_32_BIT_ABIS[i]);
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("a_s32", jSONArray);
                }
            }
            if (Build.VERSION.SDK_INT >= 21) {
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < Build.SUPPORTED_64_BIT_ABIS.length; i2++) {
                    jSONArray2.put(Build.SUPPORTED_64_BIT_ABIS[i2]);
                }
                if (jSONArray2.length() > 0) {
                    jSONObject.put("a_s64", jSONArray2);
                }
            }
            if (Build.VERSION.SDK_INT >= 21) {
                JSONArray jSONArray3 = new JSONArray();
                for (int i3 = 0; i3 < Build.SUPPORTED_ABIS.length; i3++) {
                    jSONArray3.put(Build.SUPPORTED_ABIS[i3]);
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

    /* renamed from: g */
    public static JSONArray m24605g(Context context) {
        if (context != null) {
            return C16017o.m24461g(context.getApplicationContext());
        }
        return null;
    }

    /* renamed from: h */
    public static JSONObject m24604h(Context context) {
        DisplayMetrics displayMetrics;
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            try {
                jSONObject.put("a_st_h", C15997f.m24556h(context));
                jSONObject.put("a_nav_h", C15997f.m24554i(context));
                if (!(context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null)) {
                    jSONObject.put("a_den", displayMetrics.density);
                    jSONObject.put("a_dpi", displayMetrics.densityDpi);
                }
            } catch (Exception e) {
                C16030ag.m24421a(context, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: i */
    public static JSONObject m24603i(Context context) {
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            String packageName = applicationContext.getPackageName();
            try {
                jSONObject.put("a_fit", C15997f.m24574a(applicationContext, packageName));
                jSONObject.put("a_alut", C15997f.m24571b(applicationContext, packageName));
                jSONObject.put("a_c", C15997f.m24568c(applicationContext, packageName));
                jSONObject.put("a_uid", C15997f.m24565d(applicationContext, packageName));
                if (C15997f.m24577a()) {
                    jSONObject.put("a_root", 1);
                } else {
                    jSONObject.put("a_root", 0);
                }
                jSONObject.put("tf", C15997f.m24573b());
                jSONObject.put("s_fs", C15997f.m24575a(applicationContext));
                jSONObject.put("a_meid", C15997f.m24550l(applicationContext));
                jSONObject.put("a_imsi", C15997f.m24551k(applicationContext));
                jSONObject.put("st", C15997f.m24561f());
                String b = C16017o.m24467b(applicationContext);
                if (!TextUtils.isEmpty(b)) {
                    try {
                        jSONObject.put("a_iccid", b);
                    } catch (Exception unused) {
                    }
                }
                String c = C16017o.m24465c(applicationContext);
                if (!TextUtils.isEmpty(c)) {
                    try {
                        jSONObject.put("a_simei", c);
                    } catch (Exception unused2) {
                    }
                }
                jSONObject.put("hn", C15997f.m24559g());
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                C16030ag.m24421a(applicationContext, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: j */
    public static JSONArray m24602j(Context context) {
        Context applicationContext;
        List<ScanResult> b;
        JSONArray jSONArray = new JSONArray();
        if (!(context == null || (b = C15997f.m24572b((applicationContext = context.getApplicationContext()))) == null || b.size() <= 0)) {
            for (ScanResult scanResult : b) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("a_bssid", scanResult.BSSID);
                    jSONObject.put("a_ssid", scanResult.BSSID);
                    jSONObject.put("a_cap", scanResult.capabilities);
                    jSONObject.put("a_fcy", scanResult.frequency);
                    jSONObject.put("ts", System.currentTimeMillis());
                    if (Build.VERSION.SDK_INT >= 23) {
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
                    }
                    jSONObject.put("a_dc", scanResult.describeContents());
                    jSONArray.put(jSONObject);
                } catch (Exception e) {
                    C16030ag.m24421a(applicationContext, e);
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: k */
    public static JSONArray m24601k(Context context) {
        Context applicationContext;
        List<InputMethodInfo> m;
        JSONArray jSONArray = new JSONArray();
        if (!(context == null || (m = C15997f.m24549m((applicationContext = context.getApplicationContext()))) == null)) {
            for (InputMethodInfo inputMethodInfo : m) {
                try {
                    CharSequence loadLabel = inputMethodInfo.loadLabel(applicationContext.getPackageManager());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("a_la", loadLabel);
                    jSONObject.put("a_pn", inputMethodInfo.getPackageName());
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONArray.put(jSONObject);
                } catch (Exception e) {
                    C16030ag.m24421a(applicationContext, e);
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: l */
    public static JSONArray m24600l(Context context) {
        Context applicationContext;
        List<C16013n.C16016a> e;
        JSONArray jSONArray = new JSONArray();
        if (!(context == null || (e = C16013n.m24478e((applicationContext = context.getApplicationContext()))) == null || e.isEmpty())) {
            for (C16013n.C16016a aVar : e) {
                if (aVar != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("a_w", aVar.f49729a);
                        jSONObject.put("a_h", aVar.f49730b);
                        jSONObject.put("ts", System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception e2) {
                        C16030ag.m24421a(applicationContext, e2);
                    }
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: m */
    public static JSONArray m24599m(Context context) {
        Context applicationContext;
        List<C15997f.C15998a> p;
        JSONArray jSONArray = new JSONArray();
        if (!(context == null || (p = C15997f.m24546p((applicationContext = context.getApplicationContext()))) == null || p.isEmpty())) {
            for (C15997f.C15998a aVar : p) {
                if (aVar != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("a_pn", aVar.f49642a);
                        jSONObject.put("a_la", aVar.f49643b);
                        jSONObject.put("ts", System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception e) {
                        C16030ag.m24421a(applicationContext, e);
                    }
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: n */
    public static JSONObject m24598n(Context context) {
        Context applicationContext;
        ActivityManager.MemoryInfo q;
        JSONObject jSONObject = new JSONObject();
        if (!(context == null || (q = C15997f.m24545q((applicationContext = context.getApplicationContext()))) == null)) {
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    jSONObject.put("t", q.totalMem);
                }
                jSONObject.put(C8899c.C8901b.f28961f, q.availMem);
                jSONObject.put("ts", System.currentTimeMillis());
            } catch (Exception e) {
                C16030ag.m24421a(applicationContext, e);
            }
        }
        return jSONObject;
    }
}
