package com.umeng.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.filter.C6450a;
import com.umeng.analytics.filter.C6451b;
import com.umeng.analytics.pro.AbstractC6579n;
import com.umeng.analytics.pro.AbstractC6594t;
import com.umeng.analytics.pro.C6547d;
import com.umeng.analytics.pro.C6568i;
import com.umeng.analytics.pro.C6572j;
import com.umeng.analytics.pro.C6573k;
import com.umeng.analytics.pro.C6574l;
import com.umeng.analytics.pro.C6577m;
import com.umeng.analytics.pro.C6580o;
import com.umeng.analytics.pro.C6586p;
import com.umeng.analytics.pro.C6591s;
import com.umeng.analytics.pro.C6595u;
import com.umeng.analytics.pro.C6598v;
import com.umeng.analytics.pro.C6601y;
import com.umeng.common.ISysListener;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C6801b;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.b */
/* loaded from: classes.dex */
public class C6446b implements AbstractC6579n, AbstractC6594t {

    /* renamed from: A */
    private static final String f26027A = "umsp_2";

    /* renamed from: B */
    private static final String f26028B = "umsp_3";

    /* renamed from: C */
    private static final String f26029C = "umsp_4";

    /* renamed from: D */
    private static final String f26030D = "umsp_5";

    /* renamed from: a */
    private static Context f26031a = null;

    /* renamed from: h */
    private static final String f26032h = "sp_uapp";

    /* renamed from: i */
    private static final String f26033i = "prepp_uapp";

    /* renamed from: o */
    private static final int f26034o = 128;

    /* renamed from: p */
    private static final int f26035p = 256;

    /* renamed from: q */
    private static String f26036q = "";

    /* renamed from: r */
    private static String f26037r = "";

    /* renamed from: s */
    private static final String f26038s = "ekv_bl";

    /* renamed from: t */
    private static final String f26039t = "ekv_bl_ver";

    /* renamed from: v */
    private static final String f26040v = "ekv_wl";

    /* renamed from: w */
    private static final String f26041w = "ekv_wl_ver";

    /* renamed from: z */
    private static final String f26042z = "umsp_1";

    /* renamed from: b */
    private ISysListener f26043b;

    /* renamed from: c */
    private C6586p f26044c;

    /* renamed from: d */
    private C6598v f26045d;

    /* renamed from: e */
    private C6573k f26046e;

    /* renamed from: f */
    private C6595u f26047f;

    /* renamed from: g */
    private C6574l f26048g;

    /* renamed from: j */
    private boolean f26049j;

    /* renamed from: k */
    private volatile JSONObject f26050k;

    /* renamed from: l */
    private volatile JSONObject f26051l;

    /* renamed from: m */
    private volatile JSONObject f26052m;

    /* renamed from: n */
    private boolean f26053n;

    /* renamed from: u */
    private C6450a f26054u;

    /* renamed from: x */
    private C6451b f26055x;

    /* renamed from: y */
    private C6577m f26056y;

    /* renamed from: com.umeng.analytics.b$a */
    /* loaded from: classes.dex */
    public static class C6448a {

        /* renamed from: a */
        private static final C6446b f26057a = new C6446b();

        private C6448a() {
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f26031a = appContext.getApplicationContext();
        }
    }

    private C6446b() {
        this.f26044c = new C6586p();
        this.f26045d = new C6598v();
        this.f26046e = new C6573k();
        this.f26047f = C6595u.m3516a();
        this.f26048g = null;
        this.f26049j = false;
        this.f26050k = null;
        this.f26051l = null;
        this.f26052m = null;
        this.f26053n = false;
        this.f26054u = null;
        this.f26055x = null;
        this.f26056y = null;
        this.f26044c.m3545a(this);
    }

    /* renamed from: a */
    public static C6446b m4084a() {
        return C6448a.f26057a;
    }

    /* renamed from: a */
    private void m4072a(Context context, String str, Map<String, Object> map, long j, boolean z) {
        try {
            if (context == null) {
                MLog.m3164e("context is null in onEventNoCheck, please check!");
                return;
            }
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            if (!this.f26049j || !this.f26053n) {
                m4081a(f26031a);
            }
            if (m4052c(str)) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String str2 = "";
            if (this.f26050k == null) {
                this.f26050k = new JSONObject();
            } else {
                str2 = this.f26050k.toString();
            }
            C6591s.m3532a(f26031a).m3529a(str, map, j, str2, z);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3160e(th);
        }
    }

    /* renamed from: a */
    private void m4065a(String str, Object obj) {
        JSONArray jSONArray;
        try {
            if (this.f26050k == null) {
                this.f26050k = new JSONObject();
            }
            int i = 0;
            if (obj.getClass().isArray()) {
                if (obj instanceof String[]) {
                    String[] strArr = (String[]) obj;
                    if (strArr.length > 10) {
                        return;
                    }
                    jSONArray = new JSONArray();
                    while (i < strArr.length) {
                        if (strArr[i] != null && !HelperUtils.checkStrLen(strArr[i], 256)) {
                            jSONArray.put(strArr[i]);
                        }
                        i++;
                    }
                } else if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    jSONArray = new JSONArray();
                    while (i < jArr.length) {
                        jSONArray.put(jArr[i]);
                        i++;
                    }
                } else if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    jSONArray = new JSONArray();
                    while (i < iArr.length) {
                        jSONArray.put(iArr[i]);
                        i++;
                    }
                } else if (obj instanceof float[]) {
                    float[] fArr = (float[]) obj;
                    jSONArray = new JSONArray();
                    while (i < fArr.length) {
                        jSONArray.put(fArr[i]);
                        i++;
                    }
                } else if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    jSONArray = new JSONArray();
                    while (i < dArr.length) {
                        jSONArray.put(dArr[i]);
                        i++;
                    }
                } else if (!(obj instanceof short[])) {
                    return;
                } else {
                    short[] sArr = (short[]) obj;
                    jSONArray = new JSONArray();
                    while (i < sArr.length) {
                        jSONArray.put((int) sArr[i]);
                        i++;
                    }
                }
            } else if (!(obj instanceof List)) {
                if (!(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Short)) {
                    return;
                }
                this.f26050k.put(str, obj);
                return;
            } else {
                List list = (List) obj;
                jSONArray = new JSONArray();
                while (i < list.size()) {
                    Object obj2 = list.get(i);
                    if ((obj2 instanceof String) || (obj2 instanceof Long) || (obj2 instanceof Integer) || (obj2 instanceof Float) || (obj2 instanceof Double) || (obj2 instanceof Short)) {
                        jSONArray.put(list.get(i));
                    }
                    i++;
                }
            }
            this.f26050k.put(str, jSONArray);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private boolean m4056b(String str, Object obj) {
        int i;
        if (TextUtils.isEmpty(str)) {
            MLog.m3164e("key is " + str + ", please check key, illegal");
            return false;
        }
        try {
            i = str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            i = 0;
        }
        if (i > f26034o) {
            MLog.m3164e("key length is " + i + ", please check key, illegal");
            return false;
        } else if (obj instanceof String) {
            if (((String) obj).getBytes("UTF-8").length <= 256) {
                return true;
            }
            MLog.m3164e("value length is " + ((String) obj).getBytes("UTF-8").length + ", please check value, illegal");
            return false;
        } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float)) {
            return true;
        } else {
            MLog.m3164e("value is " + obj + ", please check value, type illegal");
            return false;
        }
    }

    /* renamed from: c */
    private boolean m4052c(String str) {
        if (!this.f26054u.enabled() || !this.f26054u.matchHit(str)) {
            if (!this.f26055x.enabled()) {
                return false;
            }
            if (!this.f26055x.matchHit(str)) {
                return true;
            }
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> white list match! id = " + str);
            return false;
        }
        return true;
    }

    /* renamed from: i */
    private void m4037i(Context context) {
        try {
            if (context == null) {
                MLog.m3164e("unexpected null context in getNativeSuperProperties");
                return;
            }
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (this.f26050k == null) {
                this.f26050k = new JSONObject();
            }
            if (this.f26051l == null) {
                this.f26051l = new JSONObject();
            }
            String string = sharedPreferences.getString(f26033i, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.f26052m = new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            if (this.f26052m != null) {
                return;
            }
            this.f26052m = new JSONObject();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m4083a(double d, double d2) {
        Context context = f26031a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3164e("setLocation can not be called in child process");
            return;
        }
        if (AnalyticsConfig.f26004a == null) {
            AnalyticsConfig.f26004a = new double[2];
        }
        double[] dArr = AnalyticsConfig.f26004a;
        dArr[0] = d;
        dArr[1] = d2;
    }

    /* renamed from: a */
    public void m4082a(long j) {
        Context context = f26031a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3164e("setSessionContinueMillis can not be called in child process");
            return;
        }
        AnalyticsConfig.kContinueSessionMillis = j;
        C6601y.m3487a().m3486a(AnalyticsConfig.kContinueSessionMillis);
    }

    /* renamed from: a */
    public void m4081a(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            if (this.f26054u == null) {
                C6450a c6450a = new C6450a("ekv_bl", "ekv_bl_ver");
                this.f26054u = c6450a;
                c6450a.register(f26031a);
            }
            if (this.f26055x == null) {
                C6451b c6451b = new C6451b("ekv_wl", "ekv_wl_ver");
                this.f26055x = c6451b;
                c6451b.register(f26031a);
            }
            if (!UMUtils.isMainProgress(f26031a)) {
                return;
            }
            if (!this.f26049j) {
                this.f26049j = true;
                m4037i(f26031a);
            }
            if (Build.VERSION.SDK_INT > 13) {
                synchronized (this) {
                    if (!this.f26053n) {
                        C6574l m3636a = C6574l.m3636a(context);
                        this.f26048g = m3636a;
                        if (m3636a.m3638a()) {
                            this.f26053n = true;
                        }
                        this.f26056y = C6577m.m3614a();
                        try {
                            C6577m.m3613a(context);
                            this.f26056y.m3610a(this);
                        } catch (Throwable unused) {
                        }
                    }
                }
            } else {
                this.f26053n = true;
            }
            if (UMConfigure.isDebugLog()) {
                UMLog.mutlInfo(C6572j.f26626B, 3, "", null, null);
            }
            UMWorkDispatch.registerConnStateObserver(CoreProtocol.getInstance(f26031a));
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m4080a(Context context, int i) {
        if (context == null) {
            MLog.m3164e("unexpected null context in setVerticalType");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("setVerticalType can not be called in child process");
            return;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        AnalyticsConfig.m4088a(f26031a, i);
    }

    /* renamed from: a */
    public void m4079a(Context context, MobclickAgent.EScenarioType eScenarioType) {
        String str;
        if (context == null) {
            str = "unexpected null context in setScenarioType";
        } else {
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            if (UMUtils.isMainProgress(f26031a)) {
                if (eScenarioType != null) {
                    m4080a(f26031a, eScenarioType.toValue());
                }
                if (this.f26049j && this.f26053n) {
                    return;
                }
                m4081a(f26031a);
                return;
            }
            str = "setScenarioType can not be called in child process";
        }
        MLog.m3164e(str);
    }

    /* renamed from: a */
    void m4078a(Context context, String str) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26691w, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("reportError can not be called in child process");
        } else if (TextUtils.isEmpty(str)) {
            if (!UMConfigure.isDebugLog()) {
                return;
            }
            UMLog.m3365aq(C6572j.f26692x, 0, "\\|");
        } else {
            try {
                if (!this.f26049j || !this.f26053n) {
                    m4081a(f26031a);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put(C6547d.f26460Q, 2);
                jSONObject.put(C6547d.f26461R, str);
                jSONObject.put("__ii", this.f26047f.m3504c());
                Context context2 = f26031a;
                UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26762j, CoreProtocol.getInstance(context2), jSONObject);
            } catch (Throwable th) {
                if (!MLog.DEBUG) {
                    return;
                }
                MLog.m3160e(th);
            }
        }
    }

    /* renamed from: a */
    public synchronized void m4077a(Context context, String str, Object obj) {
        JSONArray jSONArray;
        int i = 0;
        if (context == null) {
            UMLog.m3365aq(C6572j.f26657af, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("registerSuperProperty can not be called in child process");
            return;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (!str.equals(f26042z) && !str.equals(f26027A) && !str.equals(f26028B) && !str.equals(f26029C) && !str.equals(f26030D)) {
                MLog.m3164e("property name is " + str + ", please check key, must be correct!");
                return;
            } else if ((obj instanceof String) && !HelperUtils.checkStrLen(obj.toString(), 256)) {
                MLog.m3164e("property value is " + obj + ", please check value, lawless!");
                return;
            } else {
                try {
                    if (this.f26050k == null) {
                        this.f26050k = new JSONObject();
                    }
                    if (obj.getClass().isArray()) {
                        if (obj instanceof String[]) {
                            String[] strArr = (String[]) obj;
                            if (strArr.length > 10) {
                                MLog.m3164e("please check value, size is " + strArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < strArr.length) {
                                if (strArr[i] != null && HelperUtils.checkStrLen(strArr[i], 256)) {
                                    jSONArray.put(strArr[i]);
                                    i++;
                                }
                                MLog.m3164e("please check value, length is " + strArr[i].length() + ", overlength 256!");
                                return;
                            }
                        } else if (obj instanceof long[]) {
                            long[] jArr = (long[]) obj;
                            if (jArr.length > 10) {
                                MLog.m3164e("please check value, size is " + jArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < jArr.length) {
                                jSONArray.put(jArr[i]);
                                i++;
                            }
                        } else if (obj instanceof int[]) {
                            int[] iArr = (int[]) obj;
                            if (iArr.length > 10) {
                                MLog.m3164e("please check value, size is " + iArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < iArr.length) {
                                jSONArray.put(iArr[i]);
                                i++;
                            }
                        } else if (obj instanceof float[]) {
                            float[] fArr = (float[]) obj;
                            if (fArr.length > 10) {
                                MLog.m3164e("please check value, size is " + fArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < fArr.length) {
                                jSONArray.put(fArr[i]);
                                i++;
                            }
                        } else if (obj instanceof double[]) {
                            double[] dArr = (double[]) obj;
                            if (dArr.length > 10) {
                                MLog.m3164e("please check value, size is " + dArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < dArr.length) {
                                jSONArray.put(dArr[i]);
                                i++;
                            }
                        } else if (!(obj instanceof short[])) {
                            MLog.m3164e("please check value, illegal type!");
                            return;
                        } else {
                            short[] sArr = (short[]) obj;
                            if (sArr.length > 10) {
                                MLog.m3164e("please check value, size is " + sArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < sArr.length) {
                                jSONArray.put((int) sArr[i]);
                                i++;
                            }
                        }
                        this.f26050k.put(str, jSONArray);
                    } else {
                        if (!(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Short)) {
                            MLog.m3164e("please check value, illegal type!");
                            return;
                        }
                        this.f26050k.put(str, obj);
                    }
                } catch (Throwable unused) {
                }
                Context context2 = f26031a;
                UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26770r, CoreProtocol.getInstance(context2), this.f26050k.toString());
                return;
            }
        }
        UMLog.m3365aq(C6572j.f26658ag, 0, "\\|");
    }

    /* renamed from: a */
    public void m4076a(Context context, String str, String str2, long j, int i) {
        if (context == null) {
            return;
        }
        try {
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            if (!this.f26049j || !this.f26053n) {
                m4081a(f26031a);
            }
            if (m4052c(str)) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String str3 = "";
            if (this.f26050k == null) {
                this.f26050k = new JSONObject();
            } else {
                str3 = this.f26050k.toString();
            }
            C6591s.m3532a(f26031a).m3530a(str, str2, j, i, str3);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3160e(th);
        }
    }

    /* renamed from: a */
    public void m4075a(Context context, String str, HashMap<String, Object> hashMap) {
        if (context == null) {
            return;
        }
        try {
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f26031a)) {
                MLog.m3164e("onGKVEvent can not be called in child process");
                return;
            }
            if (!this.f26049j || !this.f26053n) {
                m4081a(f26031a);
            }
            String str2 = "";
            if (this.f26050k == null) {
                this.f26050k = new JSONObject();
            } else {
                str2 = this.f26050k.toString();
            }
            C6591s.m3532a(f26031a).m3528a(str, hashMap, str2);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3160e(th);
        }
    }

    /* renamed from: a */
    public void m4074a(Context context, String str, Map<String, Object> map) {
        m4072a(context, str, map, -1L, true);
    }

    /* renamed from: a */
    public void m4073a(Context context, String str, Map<String, Object> map, long j) {
        try {
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.m3160e(th);
            }
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m3365aq(C6572j.f26671c, 0, "\\|");
        } else if (Arrays.asList(C6547d.f26476aF).contains(str)) {
            UMLog.m3365aq(C6572j.f26670b, 0, "\\|");
        } else if (map.isEmpty()) {
            UMLog.m3365aq(C6572j.f26672d, 0, "\\|");
        } else {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (Arrays.asList(C6547d.f26476aF).contains(entry.getKey())) {
                    UMLog.m3365aq(C6572j.f26673e, 0, "\\|");
                    return;
                }
            }
            m4072a(context, str, map, j, false);
        }
    }

    /* renamed from: a */
    void m4071a(Context context, Throwable th) {
        if (context == null || th == null) {
            UMLog.m3365aq(C6572j.f26693y, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("reportError can not be called in child process");
            return;
        }
        try {
            if (!this.f26049j || !this.f26053n) {
                m4081a(f26031a);
            }
            m4078a(f26031a, DataHelper.convertExceptionToString(th));
        } catch (Exception e) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3160e(e);
        }
    }

    /* renamed from: a */
    public synchronized void m4070a(Context context, List<String> list) {
        try {
        } catch (Throwable th) {
            MLog.m3160e(th);
        }
        if (context == null) {
            UMLog.m3365aq(C6572j.f26661aj, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("setFirstLaunchEvent can not be called in child process");
            return;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        C6591s.m3532a(f26031a).m3525a(list);
    }

    /* renamed from: a */
    public synchronized void m4069a(Context context, JSONObject jSONObject) {
        String obj;
        Object obj2;
        if (context == null) {
            UMLog.m3365aq(C6572j.f26663al, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("registerPreProperties can not be called in child process");
            return;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        if (this.f26052m == null) {
            this.f26052m = new JSONObject();
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            UMLog.m3365aq(C6572j.f26664am, 0, "\\|");
            return;
        }
        JSONObject jSONObject2 = null;
        try {
            jSONObject2 = new JSONObject(this.f26052m.toString());
        } catch (Exception unused) {
        }
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        Iterator<String> keys = jSONObject.keys();
        if (keys != null) {
            while (keys.hasNext()) {
                try {
                    obj = keys.next().toString();
                    obj2 = jSONObject.get(obj);
                } catch (Exception unused2) {
                }
                if (!m4056b(obj, obj2)) {
                    return;
                }
                jSONObject2.put(obj, obj2);
                if (jSONObject2.length() > 10) {
                    MLog.m3164e("please check propertics, size overlength!");
                    return;
                }
                continue;
            }
        }
        this.f26052m = jSONObject2;
        if (this.f26052m.length() > 0) {
            Context context2 = f26031a;
            UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26773u, CoreProtocol.getInstance(context2), this.f26052m.toString());
        }
    }

    /* renamed from: a */
    public void m4068a(ISysListener iSysListener) {
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("setSysListener can not be called in child process");
        } else {
            this.f26043b = iSysListener;
        }
    }

    /* renamed from: a */
    public synchronized void m4067a(Object obj) {
        Context context;
        try {
            context = f26031a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3164e("registerSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (obj != null) {
            String str = (String) obj;
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f26031a).edit();
            if (edit != null && !TextUtils.isEmpty(str)) {
                edit.putString(f26032h, this.f26050k.toString()).commit();
            }
        }
    }

    /* renamed from: a */
    public void m4066a(String str) {
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("onPageStart can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.LEGACY_AUTO) {
                return;
            }
            this.f26045d.m3495a(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m4064a(String str, String str2) {
        try {
            Context context = f26031a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m3164e("onProfileSignIn can not be called in child process");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6547d.f26456M, str);
            jSONObject.put("uid", str2);
            jSONObject.put("ts", currentTimeMillis);
            Context context2 = f26031a;
            UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26757e, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f26031a;
            UMWorkDispatch.sendEvent(context3, C6580o.C6582a.f26767o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3162e(" Excepthon  in  onProfileSignIn", th);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6594t
    /* renamed from: a */
    public void mo3517a(Throwable th) {
        try {
            Context context = f26031a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m3164e("onAppCrash can not be called in child process");
            } else if (!AnalyticsConfig.enable) {
            } else {
                C6598v c6598v = this.f26045d;
                if (c6598v != null) {
                    c6598v.m3494b();
                }
                C6574l.m3635a(f26031a, "onAppCrash");
                C6573k c6573k = this.f26046e;
                if (c6573k != null) {
                    c6573k.m3494b();
                }
                C6574l c6574l = this.f26048g;
                if (c6574l != null) {
                    c6574l.m3626c();
                }
                C6595u c6595u = this.f26047f;
                if (c6595u != null) {
                    c6595u.m3502c(f26031a, Long.valueOf(System.currentTimeMillis()));
                }
                if (th != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put(C6547d.f26460Q, 1);
                    jSONObject.put(C6547d.f26461R, DataHelper.convertExceptionToString(th));
                    C6568i.m3673a(f26031a).m3670a(this.f26047f.m3504c(), jSONObject.toString(), 1);
                }
                C6580o.m3602a(f26031a).m3582d();
                C6598v.m3496a(f26031a);
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                    C6574l.m3624c(f26031a);
                }
                PreferenceWrapper.getDefault(f26031a).edit().commit();
            }
        } catch (Exception e) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3162e("Exception in onAppCrash", e);
        }
    }

    /* renamed from: a */
    public void m4063a(GL10 gl10) {
        String[] gpu = UMUtils.getGPU(gl10);
        if (gpu.length == 2) {
            AnalyticsConfig.GPU_VENDER = gpu[0];
            AnalyticsConfig.GPU_RENDERER = gpu[1];
        }
    }

    /* renamed from: a */
    public void m4062a(boolean z) {
        Context context = f26031a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3164e("setCatchUncaughtExceptions can not be called in child process");
        } else if (AnalyticsConfig.f26003xa025b839) {
        } else {
            AnalyticsConfig.CATCH_EXCEPTION = z;
        }
    }

    /* renamed from: b */
    public JSONObject m4061b() {
        return this.f26050k;
    }

    /* renamed from: b */
    public void m4060b(Context context) {
        String str;
        if (context == null) {
            str = "unexpected null context in onResume";
        } else if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
            return;
        } else {
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            if (UMUtils.isMainProgress(f26031a)) {
                if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
                    UMLog.m3365aq(C6572j.f26683o, 2, "\\|");
                }
                try {
                    if (!this.f26049j || !this.f26053n) {
                        m4081a(context);
                    }
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                        this.f26046e.m3495a(context.getClass().getName());
                    }
                    m4040h();
                    if (!UMConfigure.isDebugLog() || !(context instanceof Activity)) {
                        return;
                    }
                    f26036q = context.getClass().getName();
                    return;
                } catch (Throwable th) {
                    MLog.m3162e("Exception occurred in Mobclick.onResume(). ", th);
                    return;
                }
            }
            str = "onResume can not be called in child process";
        }
        MLog.m3164e(str);
    }

    /* renamed from: b */
    public void m4059b(Context context, String str) {
        try {
            if (context == null) {
                UMLog.m3365aq(C6572j.f26638N, 0, "\\|");
                return;
            }
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f26031a)) {
                MLog.m3164e("onDeepLinkReceived can not be called in child process");
                return;
            }
            if (!this.f26049j || !this.f26053n) {
                m4081a(f26031a);
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.m3365aq(C6572j.f26639O, 0, "\\|");
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C6547d.f26475aE, str);
            m4072a(f26031a, C6547d.f26474aD, (Map<String, Object>) hashMap, -1L, false);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3160e(th);
        }
    }

    /* renamed from: b */
    public synchronized void m4058b(Object obj) {
        Context context;
        SharedPreferences.Editor remove;
        try {
            context = f26031a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3164e("updateNativePrePropertiesByCoreProtocol can not be called in child process");
            return;
        }
        SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f26031a).edit();
        if (obj == null) {
            if (edit != null) {
                remove = edit.remove(f26033i);
            }
        }
        String str = (String) obj;
        if (edit != null && !TextUtils.isEmpty(str)) {
            remove = edit.putString(f26033i, str);
        }
        remove.commit();
    }

    /* renamed from: b */
    public void m4057b(String str) {
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("onPageEnd can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.LEGACY_AUTO) {
                return;
            }
            this.f26045d.m3493b(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public JSONObject m4055c() {
        return this.f26052m;
    }

    /* renamed from: c */
    public void m4054c(Context context) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26684p, 0, "\\|");
        } else if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
        } else {
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f26031a)) {
                MLog.m3164e("onPause can not be called in child process");
                return;
            }
            if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
                UMLog.m3365aq(C6572j.f26685q, 2, "\\|");
            }
            try {
                if (!this.f26049j || !this.f26053n) {
                    m4081a(context);
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                    this.f26046e.m3493b(context.getClass().getName());
                }
                m4038i();
            } catch (Throwable th) {
                if (MLog.DEBUG) {
                    MLog.m3162e("Exception occurred in Mobclick.onRause(). ", th);
                }
            }
            if (!UMConfigure.isDebugLog() || !(context instanceof Activity)) {
                return;
            }
            f26037r = context.getClass().getName();
        }
    }

    /* renamed from: c */
    public void m4053c(Context context, String str) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26694z, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("setSecret can not be called in child process");
            return;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        AnalyticsConfig.m4087a(f26031a, str);
    }

    /* renamed from: d */
    public JSONObject m4051d() {
        return this.f26051l;
    }

    /* renamed from: d */
    public void m4050d(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f26031a == null) {
                f26031a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f26031a)) {
                MLog.m3164e("onKillProcess can not be called in child process");
                return;
            }
            C6574l c6574l = this.f26048g;
            if (c6574l != null) {
                c6574l.m3626c();
            }
            C6574l.m3635a(context, "onKillProcess");
            C6573k c6573k = this.f26046e;
            if (c6573k != null) {
                c6573k.m3494b();
            }
            C6598v c6598v = this.f26045d;
            if (c6598v != null) {
                c6598v.m3494b();
            }
            Context context2 = f26031a;
            if (context2 == null) {
                return;
            }
            C6595u c6595u = this.f26047f;
            if (c6595u != null) {
                c6595u.m3502c(context2, Long.valueOf(System.currentTimeMillis()));
            }
            C6580o.m3602a(f26031a).m3582d();
            C6598v.m3496a(f26031a);
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                C6574l.m3624c(f26031a);
            }
            PreferenceWrapper.getDefault(f26031a).edit().commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public synchronized void m4049d(Context context, String str) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (context == null) {
            UMLog.m3365aq(C6572j.f26659ah, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("unregisterSuperProperty can not be called in child process");
            return;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m3365aq(C6572j.f26658ag, 0, "\\|");
        } else if (!str.equals(f26042z) && !str.equals(f26027A) && !str.equals(f26028B) && !str.equals(f26029C) && !str.equals(f26030D)) {
            MLog.m3164e("please check key or value, must be correct!");
        } else {
            if (this.f26050k == null) {
                this.f26050k = new JSONObject();
            }
            if (this.f26050k.has(str)) {
                this.f26050k.remove(str);
                Context context2 = f26031a;
                UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26772t, CoreProtocol.getInstance(context2), str);
            }
        }
    }

    /* renamed from: e */
    public synchronized Object m4046e(Context context, String str) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26660ai, 0, "\\|");
            return null;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("getSuperProperty can not be called in child process");
            return null;
        } else if (TextUtils.isEmpty(str)) {
            UMLog.m3365aq(C6572j.f26658ag, 0, "\\|");
            return null;
        } else if (!str.equals(f26042z) && !str.equals(f26027A) && !str.equals(f26028B) && !str.equals(f26029C) && !str.equals(f26030D)) {
            MLog.m3164e("please check key or value, must be correct!");
            return null;
        } else {
            if (this.f26050k == null) {
                this.f26050k = new JSONObject();
            } else if (this.f26050k.has(str)) {
                return this.f26050k.opt(str);
            }
            return null;
        }
    }

    /* renamed from: e */
    public synchronized String m4047e(Context context) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26660ai, 0, "\\|");
            return null;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("getSuperProperties can not be called in child process");
            return null;
        } else if (this.f26050k != null) {
            return this.f26050k.toString();
        } else {
            this.f26050k = new JSONObject();
            return null;
        }
    }

    /* renamed from: e */
    public void m4048e() {
        this.f26051l = null;
    }

    /* renamed from: f */
    public String m4045f() {
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("getOnResumedActivityName can not be called in child process");
            return null;
        }
        return f26036q;
    }

    /* renamed from: f */
    public synchronized void m4044f(Context context) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26659ah, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("clearSuperProperties can not be called in child process");
            return;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        this.f26050k = new JSONObject();
        Context context2 = f26031a;
        UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26771s, CoreProtocol.getInstance(context2), null);
    }

    /* renamed from: f */
    public synchronized void m4043f(Context context, String str) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26665an, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("unregisterPreProperty can not be called in child process");
            return;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        if (this.f26052m == null) {
            this.f26052m = new JSONObject();
        }
        if (str != null && str.length() > 0) {
            if (this.f26052m.has(str)) {
                this.f26052m.remove(str);
                Context context2 = f26031a;
                UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26774v, CoreProtocol.getInstance(context2), this.f26052m.toString());
            } else if (UMConfigure.isDebugLog()) {
                UMLog.m3365aq(C6572j.f26666ao, 0, "\\|");
            }
            return;
        }
        MLog.m3164e("please check propertics, property is null!");
    }

    /* renamed from: g */
    public String m4042g() {
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("getOnPausedActivityName can not be called in child process");
            return null;
        }
        return f26037r;
    }

    /* renamed from: g */
    public synchronized void m4041g(Context context) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26667ap, 0, "\\|");
            return;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("clearPreProperties can not be called in child process");
            return;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        if (this.f26052m.length() > 0) {
            Context context2 = f26031a;
            UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26775w, CoreProtocol.getInstance(context2), null);
        }
        this.f26052m = new JSONObject();
    }

    /* renamed from: h */
    public synchronized JSONObject m4039h(Context context) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26668aq, 0, "\\|");
            return null;
        }
        if (f26031a == null) {
            f26031a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26031a)) {
            MLog.m3164e("getPreProperties can not be called in child process");
            return null;
        }
        if (!this.f26049j || !this.f26053n) {
            m4081a(f26031a);
        }
        if (this.f26052m == null) {
            this.f26052m = new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (this.f26052m.length() > 0) {
            try {
                jSONObject = new JSONObject(this.f26052m.toString());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    /* renamed from: h */
    public void m4040h() {
        try {
            Context context = f26031a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m3164e("onStartSessionInternal can not be called in child process");
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                Context context2 = f26031a;
                UMWorkDispatch.sendEvent(context2, 4352, CoreProtocol.getInstance(context2), Long.valueOf(currentTimeMillis));
                Context context3 = f26031a;
                UMWorkDispatch.sendEvent(context3, C6580o.C6582a.f26759g, CoreProtocol.getInstance(context3), Long.valueOf(currentTimeMillis));
            }
            ISysListener iSysListener = this.f26043b;
            if (iSysListener == null) {
                return;
            }
            iSysListener.onAppResume();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    public void m4038i() {
        try {
            Context context = f26031a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m3164e("onEndSessionInternal can not be called in child process");
                    return;
                }
                Context context2 = f26031a;
                UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26760h, CoreProtocol.getInstance(context2), Long.valueOf(System.currentTimeMillis()));
                Context context3 = f26031a;
                UMWorkDispatch.sendEvent(context3, C6580o.C6582a.f26756d, CoreProtocol.getInstance(context3), null);
                Context context4 = f26031a;
                UMWorkDispatch.sendEvent(context4, C6580o.C6582a.f26755c, CoreProtocol.getInstance(context4), null);
                Context context5 = f26031a;
                UMWorkDispatch.sendEvent(context5, C6580o.C6582a.f26761i, CoreProtocol.getInstance(context5), null);
            }
        } catch (Throwable unused) {
        }
        ISysListener iSysListener = this.f26043b;
        if (iSysListener != null) {
            iSysListener.onAppPause();
        }
    }

    /* renamed from: j */
    public void m4036j() {
        try {
            Context context = f26031a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m3164e("onProfileSignOff can not be called in child process");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", currentTimeMillis);
            Context context2 = f26031a;
            UMWorkDispatch.sendEvent(context2, C6580o.C6582a.f26758f, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f26031a;
            UMWorkDispatch.sendEvent(context3, C6580o.C6582a.f26767o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3162e(" Excepthon  in  onProfileSignOff", th);
        }
    }

    /* renamed from: k */
    public synchronized void m4035k() {
        Context context;
        try {
            context = f26031a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3164e("unregisterSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (this.f26050k != null) {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f26031a).edit();
            edit.putString(f26032h, this.f26050k.toString());
            edit.commit();
        } else {
            this.f26050k = new JSONObject();
        }
    }

    /* renamed from: l */
    public synchronized JSONObject m4034l() {
        Context context;
        try {
            context = f26031a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return null;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3164e("getSuperPropertiesJSONObject can not be called in child process");
            return null;
        }
        if (this.f26050k == null) {
            this.f26050k = new JSONObject();
        }
        return this.f26050k;
    }

    /* renamed from: m */
    public synchronized void m4033m() {
        try {
            Context context = f26031a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m3164e("clearSuperPropertiesByCoreProtocol can not be called in child process");
                    return;
                }
                SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f26031a).edit();
                edit.remove(f26032h);
                edit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6579n
    /* renamed from: n */
    public void mo3606n() {
        UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onIntoBackground triggered.");
        if (!AnalyticsConfig.enable || !FieldManager.m3382b()) {
            return;
        }
        if (!FieldManager.allow(C6801b.f28192D)) {
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> 退出发送策略: 云控控制字关闭。功能不生效");
        } else if (UMWorkDispatch.eventHasExist(C6580o.C6582a.f26778z)) {
        } else {
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> 退出时发送策略 被触发！");
            Context context = f26031a;
            UMWorkDispatch.sendEvent(context, C6580o.C6582a.f26778z, CoreProtocol.getInstance(context), null);
        }
    }
}
