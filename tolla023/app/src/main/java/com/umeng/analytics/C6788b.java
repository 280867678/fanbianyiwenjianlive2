package com.umeng.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.filter.C6792a;
import com.umeng.analytics.filter.C6793b;
import com.umeng.analytics.pro.AbstractC6921n;
import com.umeng.analytics.pro.AbstractC6936t;
import com.umeng.analytics.pro.C6889d;
import com.umeng.analytics.pro.C6910i;
import com.umeng.analytics.pro.C6914j;
import com.umeng.analytics.pro.C6915k;
import com.umeng.analytics.pro.C6916l;
import com.umeng.analytics.pro.C6919m;
import com.umeng.analytics.pro.C6922o;
import com.umeng.analytics.pro.C6928p;
import com.umeng.analytics.pro.C6933s;
import com.umeng.analytics.pro.C6937u;
import com.umeng.analytics.pro.C6940v;
import com.umeng.analytics.pro.C6943y;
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
import com.umeng.commonsdk.utils.C7143b;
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
public class C6788b implements AbstractC6921n, AbstractC6936t {

    /* renamed from: A */
    private static final String f26785A = "umsp_2";

    /* renamed from: B */
    private static final String f26786B = "umsp_3";

    /* renamed from: C */
    private static final String f26787C = "umsp_4";

    /* renamed from: D */
    private static final String f26788D = "umsp_5";

    /* renamed from: a */
    private static Context f26789a = null;

    /* renamed from: h */
    private static final String f26790h = "sp_uapp";

    /* renamed from: i */
    private static final String f26791i = "prepp_uapp";

    /* renamed from: o */
    private static final int f26792o = 128;

    /* renamed from: p */
    private static final int f26793p = 256;

    /* renamed from: q */
    private static String f26794q = "";

    /* renamed from: r */
    private static String f26795r = "";

    /* renamed from: s */
    private static final String f26796s = "ekv_bl";

    /* renamed from: t */
    private static final String f26797t = "ekv_bl_ver";

    /* renamed from: v */
    private static final String f26798v = "ekv_wl";

    /* renamed from: w */
    private static final String f26799w = "ekv_wl_ver";

    /* renamed from: z */
    private static final String f26800z = "umsp_1";

    /* renamed from: b */
    private ISysListener f26801b;

    /* renamed from: c */
    private C6928p f26802c;

    /* renamed from: d */
    private C6940v f26803d;

    /* renamed from: e */
    private C6915k f26804e;

    /* renamed from: f */
    private C6937u f26805f;

    /* renamed from: g */
    private C6916l f26806g;

    /* renamed from: j */
    private boolean f26807j;

    /* renamed from: k */
    private volatile JSONObject f26808k;

    /* renamed from: l */
    private volatile JSONObject f26809l;

    /* renamed from: m */
    private volatile JSONObject f26810m;

    /* renamed from: n */
    private boolean f26811n;

    /* renamed from: u */
    private C6792a f26812u;

    /* renamed from: x */
    private C6793b f26813x;

    /* renamed from: y */
    private C6919m f26814y;

    /* renamed from: com.umeng.analytics.b$a */
    /* loaded from: classes.dex */
    public static class C6790a {

        /* renamed from: a */
        private static final C6788b f26815a = new C6788b();

        private C6790a() {
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f26789a = appContext.getApplicationContext();
        }
    }

    private C6788b() {
        this.f26802c = new C6928p();
        this.f26803d = new C6940v();
        this.f26804e = new C6915k();
        this.f26805f = C6937u.m3645a();
        this.f26806g = null;
        this.f26807j = false;
        this.f26808k = null;
        this.f26809l = null;
        this.f26810m = null;
        this.f26811n = false;
        this.f26812u = null;
        this.f26813x = null;
        this.f26814y = null;
        this.f26802c.m3674a(this);
    }

    /* renamed from: a */
    public static C6788b m4213a() {
        return C6790a.f26815a;
    }

    /* renamed from: a */
    private void m4201a(Context context, String str, Map<String, Object> map, long j, boolean z) {
        try {
            if (context == null) {
                MLog.m3293e("context is null in onEventNoCheck, please check!");
                return;
            }
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            if (!this.f26807j || !this.f26811n) {
                m4210a(f26789a);
            }
            if (m4181c(str)) {
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String str2 = "";
            if (this.f26808k == null) {
                this.f26808k = new JSONObject();
            } else {
                str2 = this.f26808k.toString();
            }
            C6933s.m3661a(f26789a).m3658a(str, map, j, str2, z);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3289e(th);
        }
    }

    /* renamed from: a */
    private void m4194a(String str, Object obj) {
        JSONArray jSONArray;
        try {
            if (this.f26808k == null) {
                this.f26808k = new JSONObject();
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
                this.f26808k.put(str, obj);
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
            this.f26808k.put(str, jSONArray);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private boolean m4185b(String str, Object obj) {
        int i;
        if (TextUtils.isEmpty(str)) {
            MLog.m3293e("key is " + str + ", please check key, illegal");
            return false;
        }
        try {
            i = str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            i = 0;
        }
        if (i > f26792o) {
            MLog.m3293e("key length is " + i + ", please check key, illegal");
            return false;
        } else if (obj instanceof String) {
            if (((String) obj).getBytes("UTF-8").length <= 256) {
                return true;
            }
            MLog.m3293e("value length is " + ((String) obj).getBytes("UTF-8").length + ", please check value, illegal");
            return false;
        } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float)) {
            return true;
        } else {
            MLog.m3293e("value is " + obj + ", please check value, type illegal");
            return false;
        }
    }

    /* renamed from: c */
    private boolean m4181c(String str) {
        if (!this.f26812u.enabled() || !this.f26812u.matchHit(str)) {
            if (!this.f26813x.enabled()) {
                return false;
            }
            if (!this.f26813x.matchHit(str)) {
                return true;
            }
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> white list match! id = " + str);
            return false;
        }
        return true;
    }

    /* renamed from: i */
    private void m4166i(Context context) {
        try {
            if (context == null) {
                MLog.m3293e("unexpected null context in getNativeSuperProperties");
                return;
            }
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (this.f26808k == null) {
                this.f26808k = new JSONObject();
            }
            if (this.f26809l == null) {
                this.f26809l = new JSONObject();
            }
            String string = sharedPreferences.getString(f26791i, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.f26810m = new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            if (this.f26810m != null) {
                return;
            }
            this.f26810m = new JSONObject();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m4212a(double d, double d2) {
        Context context = f26789a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3293e("setLocation can not be called in child process");
            return;
        }
        if (AnalyticsConfig.f26762a == null) {
            AnalyticsConfig.f26762a = new double[2];
        }
        double[] dArr = AnalyticsConfig.f26762a;
        dArr[0] = d;
        dArr[1] = d2;
    }

    /* renamed from: a */
    public void m4211a(long j) {
        Context context = f26789a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3293e("setSessionContinueMillis can not be called in child process");
            return;
        }
        AnalyticsConfig.kContinueSessionMillis = j;
        C6943y.m3616a().m3615a(AnalyticsConfig.kContinueSessionMillis);
    }

    /* renamed from: a */
    public void m4210a(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            if (this.f26812u == null) {
                C6792a c6792a = new C6792a("ekv_bl", "ekv_bl_ver");
                this.f26812u = c6792a;
                c6792a.register(f26789a);
            }
            if (this.f26813x == null) {
                C6793b c6793b = new C6793b("ekv_wl", "ekv_wl_ver");
                this.f26813x = c6793b;
                c6793b.register(f26789a);
            }
            if (!UMUtils.isMainProgress(f26789a)) {
                return;
            }
            if (!this.f26807j) {
                this.f26807j = true;
                m4166i(f26789a);
            }
            if (Build.VERSION.SDK_INT > 13) {
                synchronized (this) {
                    if (!this.f26811n) {
                        C6916l m3765a = C6916l.m3765a(context);
                        this.f26806g = m3765a;
                        if (m3765a.m3767a()) {
                            this.f26811n = true;
                        }
                        this.f26814y = C6919m.m3743a();
                        try {
                            C6919m.m3742a(context);
                            this.f26814y.m3739a(this);
                        } catch (Throwable unused) {
                        }
                    }
                }
            } else {
                this.f26811n = true;
            }
            if (UMConfigure.isDebugLog()) {
                UMLog.mutlInfo(C6914j.f27384B, 3, "", null, null);
            }
            UMWorkDispatch.registerConnStateObserver(CoreProtocol.getInstance(f26789a));
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m4209a(Context context, int i) {
        if (context == null) {
            MLog.m3293e("unexpected null context in setVerticalType");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("setVerticalType can not be called in child process");
            return;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        AnalyticsConfig.m4217a(f26789a, i);
    }

    /* renamed from: a */
    public void m4208a(Context context, MobclickAgent.EScenarioType eScenarioType) {
        String str;
        if (context == null) {
            str = "unexpected null context in setScenarioType";
        } else {
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            if (UMUtils.isMainProgress(f26789a)) {
                if (eScenarioType != null) {
                    m4209a(f26789a, eScenarioType.toValue());
                }
                if (this.f26807j && this.f26811n) {
                    return;
                }
                m4210a(f26789a);
                return;
            }
            str = "setScenarioType can not be called in child process";
        }
        MLog.m3293e(str);
    }

    /* renamed from: a */
    void m4207a(Context context, String str) {
        if (context == null) {
            UMLog.m3494aq(C6914j.f27449w, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("reportError can not be called in child process");
        } else if (TextUtils.isEmpty(str)) {
            if (!UMConfigure.isDebugLog()) {
                return;
            }
            UMLog.m3494aq(C6914j.f27450x, 0, "\\|");
        } else {
            try {
                if (!this.f26807j || !this.f26811n) {
                    m4210a(f26789a);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put(C6889d.f27218Q, 2);
                jSONObject.put(C6889d.f27219R, str);
                jSONObject.put("__ii", this.f26805f.m3633c());
                Context context2 = f26789a;
                UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27520j, CoreProtocol.getInstance(context2), jSONObject);
            } catch (Throwable th) {
                if (!MLog.DEBUG) {
                    return;
                }
                MLog.m3289e(th);
            }
        }
    }

    /* renamed from: a */
    public synchronized void m4206a(Context context, String str, Object obj) {
        JSONArray jSONArray;
        int i = 0;
        if (context == null) {
            UMLog.m3494aq(C6914j.f27415af, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("registerSuperProperty can not be called in child process");
            return;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (!str.equals(f26800z) && !str.equals(f26785A) && !str.equals(f26786B) && !str.equals(f26787C) && !str.equals(f26788D)) {
                MLog.m3293e("property name is " + str + ", please check key, must be correct!");
                return;
            } else if ((obj instanceof String) && !HelperUtils.checkStrLen(obj.toString(), 256)) {
                MLog.m3293e("property value is " + obj + ", please check value, lawless!");
                return;
            } else {
                try {
                    if (this.f26808k == null) {
                        this.f26808k = new JSONObject();
                    }
                    if (obj.getClass().isArray()) {
                        if (obj instanceof String[]) {
                            String[] strArr = (String[]) obj;
                            if (strArr.length > 10) {
                                MLog.m3293e("please check value, size is " + strArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < strArr.length) {
                                if (strArr[i] != null && HelperUtils.checkStrLen(strArr[i], 256)) {
                                    jSONArray.put(strArr[i]);
                                    i++;
                                }
                                MLog.m3293e("please check value, length is " + strArr[i].length() + ", overlength 256!");
                                return;
                            }
                        } else if (obj instanceof long[]) {
                            long[] jArr = (long[]) obj;
                            if (jArr.length > 10) {
                                MLog.m3293e("please check value, size is " + jArr.length + ", overstep 10!");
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
                                MLog.m3293e("please check value, size is " + iArr.length + ", overstep 10!");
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
                                MLog.m3293e("please check value, size is " + fArr.length + ", overstep 10!");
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
                                MLog.m3293e("please check value, size is " + dArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < dArr.length) {
                                jSONArray.put(dArr[i]);
                                i++;
                            }
                        } else if (!(obj instanceof short[])) {
                            MLog.m3293e("please check value, illegal type!");
                            return;
                        } else {
                            short[] sArr = (short[]) obj;
                            if (sArr.length > 10) {
                                MLog.m3293e("please check value, size is " + sArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < sArr.length) {
                                jSONArray.put((int) sArr[i]);
                                i++;
                            }
                        }
                        this.f26808k.put(str, jSONArray);
                    } else {
                        if (!(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Short)) {
                            MLog.m3293e("please check value, illegal type!");
                            return;
                        }
                        this.f26808k.put(str, obj);
                    }
                } catch (Throwable unused) {
                }
                Context context2 = f26789a;
                UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27528r, CoreProtocol.getInstance(context2), this.f26808k.toString());
                return;
            }
        }
        UMLog.m3494aq(C6914j.f27416ag, 0, "\\|");
    }

    /* renamed from: a */
    public void m4205a(Context context, String str, String str2, long j, int i) {
        if (context == null) {
            return;
        }
        try {
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            if (!this.f26807j || !this.f26811n) {
                m4210a(f26789a);
            }
            if (m4181c(str)) {
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String str3 = "";
            if (this.f26808k == null) {
                this.f26808k = new JSONObject();
            } else {
                str3 = this.f26808k.toString();
            }
            C6933s.m3661a(f26789a).m3659a(str, str2, j, i, str3);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3289e(th);
        }
    }

    /* renamed from: a */
    public void m4204a(Context context, String str, HashMap<String, Object> hashMap) {
        if (context == null) {
            return;
        }
        try {
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f26789a)) {
                MLog.m3293e("onGKVEvent can not be called in child process");
                return;
            }
            if (!this.f26807j || !this.f26811n) {
                m4210a(f26789a);
            }
            String str2 = "";
            if (this.f26808k == null) {
                this.f26808k = new JSONObject();
            } else {
                str2 = this.f26808k.toString();
            }
            C6933s.m3661a(f26789a).m3657a(str, hashMap, str2);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3289e(th);
        }
    }

    /* renamed from: a */
    public void m4203a(Context context, String str, Map<String, Object> map) {
        m4201a(context, str, map, -1L, true);
    }

    /* renamed from: a */
    public void m4202a(Context context, String str, Map<String, Object> map, long j) {
        try {
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.m3289e(th);
            }
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m3494aq(C6914j.f27429c, 0, "\\|");
        } else if (Arrays.asList(C6889d.f27234aF).contains(str)) {
            UMLog.m3494aq(C6914j.f27428b, 0, "\\|");
        } else if (map.isEmpty()) {
            UMLog.m3494aq(C6914j.f27430d, 0, "\\|");
        } else {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (Arrays.asList(C6889d.f27234aF).contains(entry.getKey())) {
                    UMLog.m3494aq(C6914j.f27431e, 0, "\\|");
                    return;
                }
            }
            m4201a(context, str, map, j, false);
        }
    }

    /* renamed from: a */
    void m4200a(Context context, Throwable th) {
        if (context == null || th == null) {
            UMLog.m3494aq(C6914j.f27451y, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("reportError can not be called in child process");
            return;
        }
        try {
            if (!this.f26807j || !this.f26811n) {
                m4210a(f26789a);
            }
            m4207a(f26789a, DataHelper.convertExceptionToString(th));
        } catch (Exception e) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3289e(e);
        }
    }

    /* renamed from: a */
    public synchronized void m4199a(Context context, List<String> list) {
        try {
        } catch (Throwable th) {
            MLog.m3289e(th);
        }
        if (context == null) {
            UMLog.m3494aq(C6914j.f27419aj, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("setFirstLaunchEvent can not be called in child process");
            return;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        C6933s.m3661a(f26789a).m3654a(list);
    }

    /* renamed from: a */
    public synchronized void m4198a(Context context, JSONObject jSONObject) {
        String obj;
        Object obj2;
        if (context == null) {
            UMLog.m3494aq(C6914j.f27421al, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("registerPreProperties can not be called in child process");
            return;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        if (this.f26810m == null) {
            this.f26810m = new JSONObject();
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            UMLog.m3494aq(C6914j.f27422am, 0, "\\|");
            return;
        }
        JSONObject jSONObject2 = null;
        try {
            jSONObject2 = new JSONObject(this.f26810m.toString());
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
                if (!m4185b(obj, obj2)) {
                    return;
                }
                jSONObject2.put(obj, obj2);
                if (jSONObject2.length() > 10) {
                    MLog.m3293e("please check propertics, size overlength!");
                    return;
                }
                continue;
            }
        }
        this.f26810m = jSONObject2;
        if (this.f26810m.length() > 0) {
            Context context2 = f26789a;
            UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27531u, CoreProtocol.getInstance(context2), this.f26810m.toString());
        }
    }

    /* renamed from: a */
    public void m4197a(ISysListener iSysListener) {
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("setSysListener can not be called in child process");
        } else {
            this.f26801b = iSysListener;
        }
    }

    /* renamed from: a */
    public synchronized void m4196a(Object obj) {
        Context context;
        try {
            context = f26789a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3293e("registerSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (obj != null) {
            String str = (String) obj;
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f26789a).edit();
            if (edit != null && !TextUtils.isEmpty(str)) {
                edit.putString(f26790h, this.f26808k.toString()).commit();
            }
        }
    }

    /* renamed from: a */
    public void m4195a(String str) {
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("onPageStart can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.LEGACY_AUTO) {
                return;
            }
            this.f26803d.m3624a(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m4193a(String str, String str2) {
        try {
            Context context = f26789a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m3293e("onProfileSignIn can not be called in child process");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6889d.f27214M, str);
            jSONObject.put("uid", str2);
            jSONObject.put("ts", currentTimeMillis);
            Context context2 = f26789a;
            UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27515e, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f26789a;
            UMWorkDispatch.sendEvent(context3, C6922o.C6924a.f27525o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3291e(" Excepthon  in  onProfileSignIn", th);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6936t
    /* renamed from: a */
    public void mo3646a(Throwable th) {
        try {
            Context context = f26789a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m3293e("onAppCrash can not be called in child process");
            } else if (!AnalyticsConfig.enable) {
            } else {
                C6940v c6940v = this.f26803d;
                if (c6940v != null) {
                    c6940v.m3623b();
                }
                C6916l.m3764a(f26789a, "onAppCrash");
                C6915k c6915k = this.f26804e;
                if (c6915k != null) {
                    c6915k.m3623b();
                }
                C6916l c6916l = this.f26806g;
                if (c6916l != null) {
                    c6916l.m3755c();
                }
                C6937u c6937u = this.f26805f;
                if (c6937u != null) {
                    c6937u.m3631c(f26789a, Long.valueOf(System.currentTimeMillis()));
                }
                if (th != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put(C6889d.f27218Q, 1);
                    jSONObject.put(C6889d.f27219R, DataHelper.convertExceptionToString(th));
                    C6910i.m3802a(f26789a).m3799a(this.f26805f.m3633c(), jSONObject.toString(), 1);
                }
                C6922o.m3731a(f26789a).m3711d();
                C6940v.m3625a(f26789a);
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                    C6916l.m3753c(f26789a);
                }
                PreferenceWrapper.getDefault(f26789a).edit().commit();
            }
        } catch (Exception e) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3291e("Exception in onAppCrash", e);
        }
    }

    /* renamed from: a */
    public void m4192a(GL10 gl10) {
        String[] gpu = UMUtils.getGPU(gl10);
        if (gpu.length == 2) {
            AnalyticsConfig.GPU_VENDER = gpu[0];
            AnalyticsConfig.GPU_RENDERER = gpu[1];
        }
    }

    /* renamed from: a */
    public void m4191a(boolean z) {
        Context context = f26789a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3293e("setCatchUncaughtExceptions can not be called in child process");
        } else if (AnalyticsConfig.f26761xa025b839) {
        } else {
            AnalyticsConfig.CATCH_EXCEPTION = z;
        }
    }

    /* renamed from: b */
    public JSONObject m4190b() {
        return this.f26808k;
    }

    /* renamed from: b */
    public void m4189b(Context context) {
        String str;
        if (context == null) {
            str = "unexpected null context in onResume";
        } else if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
            return;
        } else {
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            if (UMUtils.isMainProgress(f26789a)) {
                if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
                    UMLog.m3494aq(C6914j.f27441o, 2, "\\|");
                }
                try {
                    if (!this.f26807j || !this.f26811n) {
                        m4210a(context);
                    }
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                        this.f26804e.m3624a(context.getClass().getName());
                    }
                    m4169h();
                    if (!UMConfigure.isDebugLog() || !(context instanceof Activity)) {
                        return;
                    }
                    f26794q = context.getClass().getName();
                    return;
                } catch (Throwable th) {
                    MLog.m3291e("Exception occurred in Mobclick.onResume(). ", th);
                    return;
                }
            }
            str = "onResume can not be called in child process";
        }
        MLog.m3293e(str);
    }

    /* renamed from: b */
    public void m4188b(Context context, String str) {
        try {
            if (context == null) {
                UMLog.m3494aq(C6914j.f27396N, 0, "\\|");
                return;
            }
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f26789a)) {
                MLog.m3293e("onDeepLinkReceived can not be called in child process");
                return;
            }
            if (!this.f26807j || !this.f26811n) {
                m4210a(f26789a);
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.m3494aq(C6914j.f27397O, 0, "\\|");
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C6889d.f27233aE, str);
            m4201a(f26789a, C6889d.f27232aD, (Map<String, Object>) hashMap, -1L, false);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3289e(th);
        }
    }

    /* renamed from: b */
    public synchronized void m4187b(Object obj) {
        Context context;
        SharedPreferences.Editor remove;
        try {
            context = f26789a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3293e("updateNativePrePropertiesByCoreProtocol can not be called in child process");
            return;
        }
        SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f26789a).edit();
        if (obj == null) {
            if (edit != null) {
                remove = edit.remove(f26791i);
            }
        }
        String str = (String) obj;
        if (edit != null && !TextUtils.isEmpty(str)) {
            remove = edit.putString(f26791i, str);
        }
        remove.commit();
    }

    /* renamed from: b */
    public void m4186b(String str) {
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("onPageEnd can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.LEGACY_AUTO) {
                return;
            }
            this.f26803d.m3622b(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public JSONObject m4184c() {
        return this.f26810m;
    }

    /* renamed from: c */
    public void m4183c(Context context) {
        if (context == null) {
            UMLog.m3494aq(C6914j.f27442p, 0, "\\|");
        } else if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
        } else {
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f26789a)) {
                MLog.m3293e("onPause can not be called in child process");
                return;
            }
            if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
                UMLog.m3494aq(C6914j.f27443q, 2, "\\|");
            }
            try {
                if (!this.f26807j || !this.f26811n) {
                    m4210a(context);
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                    this.f26804e.m3622b(context.getClass().getName());
                }
                m4167i();
            } catch (Throwable th) {
                if (MLog.DEBUG) {
                    MLog.m3291e("Exception occurred in Mobclick.onRause(). ", th);
                }
            }
            if (!UMConfigure.isDebugLog() || !(context instanceof Activity)) {
                return;
            }
            f26795r = context.getClass().getName();
        }
    }

    /* renamed from: c */
    public void m4182c(Context context, String str) {
        if (context == null) {
            UMLog.m3494aq(C6914j.f27452z, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("setSecret can not be called in child process");
            return;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        AnalyticsConfig.m4216a(f26789a, str);
    }

    /* renamed from: d */
    public JSONObject m4180d() {
        return this.f26809l;
    }

    /* renamed from: d */
    public void m4179d(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f26789a == null) {
                f26789a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f26789a)) {
                MLog.m3293e("onKillProcess can not be called in child process");
                return;
            }
            C6916l c6916l = this.f26806g;
            if (c6916l != null) {
                c6916l.m3755c();
            }
            C6916l.m3764a(context, "onKillProcess");
            C6915k c6915k = this.f26804e;
            if (c6915k != null) {
                c6915k.m3623b();
            }
            C6940v c6940v = this.f26803d;
            if (c6940v != null) {
                c6940v.m3623b();
            }
            Context context2 = f26789a;
            if (context2 == null) {
                return;
            }
            C6937u c6937u = this.f26805f;
            if (c6937u != null) {
                c6937u.m3631c(context2, Long.valueOf(System.currentTimeMillis()));
            }
            C6922o.m3731a(f26789a).m3711d();
            C6940v.m3625a(f26789a);
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                C6916l.m3753c(f26789a);
            }
            PreferenceWrapper.getDefault(f26789a).edit().commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public synchronized void m4178d(Context context, String str) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (context == null) {
            UMLog.m3494aq(C6914j.f27417ah, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("unregisterSuperProperty can not be called in child process");
            return;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m3494aq(C6914j.f27416ag, 0, "\\|");
        } else if (!str.equals(f26800z) && !str.equals(f26785A) && !str.equals(f26786B) && !str.equals(f26787C) && !str.equals(f26788D)) {
            MLog.m3293e("please check key or value, must be correct!");
        } else {
            if (this.f26808k == null) {
                this.f26808k = new JSONObject();
            }
            if (this.f26808k.has(str)) {
                this.f26808k.remove(str);
                Context context2 = f26789a;
                UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27530t, CoreProtocol.getInstance(context2), str);
            }
        }
    }

    /* renamed from: e */
    public synchronized Object m4175e(Context context, String str) {
        if (context == null) {
            UMLog.m3494aq(C6914j.f27418ai, 0, "\\|");
            return null;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("getSuperProperty can not be called in child process");
            return null;
        } else if (TextUtils.isEmpty(str)) {
            UMLog.m3494aq(C6914j.f27416ag, 0, "\\|");
            return null;
        } else if (!str.equals(f26800z) && !str.equals(f26785A) && !str.equals(f26786B) && !str.equals(f26787C) && !str.equals(f26788D)) {
            MLog.m3293e("please check key or value, must be correct!");
            return null;
        } else {
            if (this.f26808k == null) {
                this.f26808k = new JSONObject();
            } else if (this.f26808k.has(str)) {
                return this.f26808k.opt(str);
            }
            return null;
        }
    }

    /* renamed from: e */
    public synchronized String m4176e(Context context) {
        if (context == null) {
            UMLog.m3494aq(C6914j.f27418ai, 0, "\\|");
            return null;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("getSuperProperties can not be called in child process");
            return null;
        } else if (this.f26808k != null) {
            return this.f26808k.toString();
        } else {
            this.f26808k = new JSONObject();
            return null;
        }
    }

    /* renamed from: e */
    public void m4177e() {
        this.f26809l = null;
    }

    /* renamed from: f */
    public String m4174f() {
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("getOnResumedActivityName can not be called in child process");
            return null;
        }
        return f26794q;
    }

    /* renamed from: f */
    public synchronized void m4173f(Context context) {
        if (context == null) {
            UMLog.m3494aq(C6914j.f27417ah, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("clearSuperProperties can not be called in child process");
            return;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        this.f26808k = new JSONObject();
        Context context2 = f26789a;
        UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27529s, CoreProtocol.getInstance(context2), null);
    }

    /* renamed from: f */
    public synchronized void m4172f(Context context, String str) {
        if (context == null) {
            UMLog.m3494aq(C6914j.f27423an, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("unregisterPreProperty can not be called in child process");
            return;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        if (this.f26810m == null) {
            this.f26810m = new JSONObject();
        }
        if (str != null && str.length() > 0) {
            if (this.f26810m.has(str)) {
                this.f26810m.remove(str);
                Context context2 = f26789a;
                UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27532v, CoreProtocol.getInstance(context2), this.f26810m.toString());
            } else if (UMConfigure.isDebugLog()) {
                UMLog.m3494aq(C6914j.f27424ao, 0, "\\|");
            }
            return;
        }
        MLog.m3293e("please check propertics, property is null!");
    }

    /* renamed from: g */
    public String m4171g() {
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("getOnPausedActivityName can not be called in child process");
            return null;
        }
        return f26795r;
    }

    /* renamed from: g */
    public synchronized void m4170g(Context context) {
        if (context == null) {
            UMLog.m3494aq(C6914j.f27425ap, 0, "\\|");
            return;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("clearPreProperties can not be called in child process");
            return;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        if (this.f26810m.length() > 0) {
            Context context2 = f26789a;
            UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27533w, CoreProtocol.getInstance(context2), null);
        }
        this.f26810m = new JSONObject();
    }

    /* renamed from: h */
    public synchronized JSONObject m4168h(Context context) {
        if (context == null) {
            UMLog.m3494aq(C6914j.f27426aq, 0, "\\|");
            return null;
        }
        if (f26789a == null) {
            f26789a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f26789a)) {
            MLog.m3293e("getPreProperties can not be called in child process");
            return null;
        }
        if (!this.f26807j || !this.f26811n) {
            m4210a(f26789a);
        }
        if (this.f26810m == null) {
            this.f26810m = new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (this.f26810m.length() > 0) {
            try {
                jSONObject = new JSONObject(this.f26810m.toString());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    /* renamed from: h */
    public void m4169h() {
        try {
            Context context = f26789a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m3293e("onStartSessionInternal can not be called in child process");
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                Context context2 = f26789a;
                UMWorkDispatch.sendEvent(context2, 4352, CoreProtocol.getInstance(context2), Long.valueOf(currentTimeMillis));
                Context context3 = f26789a;
                UMWorkDispatch.sendEvent(context3, C6922o.C6924a.f27517g, CoreProtocol.getInstance(context3), Long.valueOf(currentTimeMillis));
            }
            ISysListener iSysListener = this.f26801b;
            if (iSysListener == null) {
                return;
            }
            iSysListener.onAppResume();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    public void m4167i() {
        try {
            Context context = f26789a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m3293e("onEndSessionInternal can not be called in child process");
                    return;
                }
                Context context2 = f26789a;
                UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27518h, CoreProtocol.getInstance(context2), Long.valueOf(System.currentTimeMillis()));
                Context context3 = f26789a;
                UMWorkDispatch.sendEvent(context3, C6922o.C6924a.f27514d, CoreProtocol.getInstance(context3), null);
                Context context4 = f26789a;
                UMWorkDispatch.sendEvent(context4, C6922o.C6924a.f27513c, CoreProtocol.getInstance(context4), null);
                Context context5 = f26789a;
                UMWorkDispatch.sendEvent(context5, C6922o.C6924a.f27519i, CoreProtocol.getInstance(context5), null);
            }
        } catch (Throwable unused) {
        }
        ISysListener iSysListener = this.f26801b;
        if (iSysListener != null) {
            iSysListener.onAppPause();
        }
    }

    /* renamed from: j */
    public void m4165j() {
        try {
            Context context = f26789a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m3293e("onProfileSignOff can not be called in child process");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", currentTimeMillis);
            Context context2 = f26789a;
            UMWorkDispatch.sendEvent(context2, C6922o.C6924a.f27516f, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f26789a;
            UMWorkDispatch.sendEvent(context3, C6922o.C6924a.f27525o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3291e(" Excepthon  in  onProfileSignOff", th);
        }
    }

    /* renamed from: k */
    public synchronized void m4164k() {
        Context context;
        try {
            context = f26789a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3293e("unregisterSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (this.f26808k != null) {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f26789a).edit();
            edit.putString(f26790h, this.f26808k.toString());
            edit.commit();
        } else {
            this.f26808k = new JSONObject();
        }
    }

    /* renamed from: l */
    public synchronized JSONObject m4163l() {
        Context context;
        try {
            context = f26789a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return null;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m3293e("getSuperPropertiesJSONObject can not be called in child process");
            return null;
        }
        if (this.f26808k == null) {
            this.f26808k = new JSONObject();
        }
        return this.f26808k;
    }

    /* renamed from: m */
    public synchronized void m4162m() {
        try {
            Context context = f26789a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m3293e("clearSuperPropertiesByCoreProtocol can not be called in child process");
                    return;
                }
                SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f26789a).edit();
                edit.remove(f26790h);
                edit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6921n
    /* renamed from: n */
    public void mo3735n() {
        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onIntoBackground triggered.");
        if (!AnalyticsConfig.enable || !FieldManager.m3511b()) {
            return;
        }
        if (!FieldManager.allow(C7143b.f28950D)) {
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> 退出发送策略: 云控控制字关闭。功能不生效");
        } else if (UMWorkDispatch.eventHasExist(C6922o.C6924a.f27536z)) {
        } else {
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> 退出时发送策略 被触发！");
            Context context = f26789a;
            UMWorkDispatch.sendEvent(context, C6922o.C6924a.f27536z, CoreProtocol.getInstance(context), null);
        }
    }
}
