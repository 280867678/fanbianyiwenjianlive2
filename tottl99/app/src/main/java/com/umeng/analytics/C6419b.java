package com.umeng.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.filter.C6423a;
import com.umeng.analytics.filter.C6424b;
import com.umeng.analytics.pro.AbstractC6552n;
import com.umeng.analytics.pro.AbstractC6567t;
import com.umeng.analytics.pro.C6520d;
import com.umeng.analytics.pro.C6541i;
import com.umeng.analytics.pro.C6545j;
import com.umeng.analytics.pro.C6546k;
import com.umeng.analytics.pro.C6547l;
import com.umeng.analytics.pro.C6550m;
import com.umeng.analytics.pro.C6553o;
import com.umeng.analytics.pro.C6559p;
import com.umeng.analytics.pro.C6564s;
import com.umeng.analytics.pro.C6568u;
import com.umeng.analytics.pro.C6571v;
import com.umeng.analytics.pro.C6574y;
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
import com.umeng.commonsdk.utils.C6774b;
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
public class C6419b implements AbstractC6552n, AbstractC6567t {

    /* renamed from: A */
    private static final String f23866A = "umsp_2";

    /* renamed from: B */
    private static final String f23867B = "umsp_3";

    /* renamed from: C */
    private static final String f23868C = "umsp_4";

    /* renamed from: D */
    private static final String f23869D = "umsp_5";

    /* renamed from: a */
    private static Context f23870a = null;

    /* renamed from: h */
    private static final String f23871h = "sp_uapp";

    /* renamed from: i */
    private static final String f23872i = "prepp_uapp";

    /* renamed from: o */
    private static final int f23873o = 128;

    /* renamed from: p */
    private static final int f23874p = 256;

    /* renamed from: q */
    private static String f23875q = "";

    /* renamed from: r */
    private static String f23876r = "";

    /* renamed from: s */
    private static final String f23877s = "ekv_bl";

    /* renamed from: t */
    private static final String f23878t = "ekv_bl_ver";

    /* renamed from: v */
    private static final String f23879v = "ekv_wl";

    /* renamed from: w */
    private static final String f23880w = "ekv_wl_ver";

    /* renamed from: z */
    private static final String f23881z = "umsp_1";

    /* renamed from: b */
    private ISysListener f23882b;

    /* renamed from: c */
    private C6559p f23883c;

    /* renamed from: d */
    private C6571v f23884d;

    /* renamed from: e */
    private C6546k f23885e;

    /* renamed from: f */
    private C6568u f23886f;

    /* renamed from: g */
    private C6547l f23887g;

    /* renamed from: j */
    private boolean f23888j;

    /* renamed from: k */
    private volatile JSONObject f23889k;

    /* renamed from: l */
    private volatile JSONObject f23890l;

    /* renamed from: m */
    private volatile JSONObject f23891m;

    /* renamed from: n */
    private boolean f23892n;

    /* renamed from: u */
    private C6423a f23893u;

    /* renamed from: x */
    private C6424b f23894x;

    /* renamed from: y */
    private C6550m f23895y;

    /* renamed from: com.umeng.analytics.b$a */
    /* loaded from: classes.dex */
    public static class C6421a {

        /* renamed from: a */
        private static final C6419b f23896a = new C6419b();

        private C6421a() {
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f23870a = appContext.getApplicationContext();
        }
    }

    private C6419b() {
        this.f23883c = new C6559p();
        this.f23884d = new C6571v();
        this.f23885e = new C6546k();
        this.f23886f = C6568u.m28742a();
        this.f23887g = null;
        this.f23888j = false;
        this.f23889k = null;
        this.f23890l = null;
        this.f23891m = null;
        this.f23892n = false;
        this.f23893u = null;
        this.f23894x = null;
        this.f23895y = null;
        this.f23883c.mo23832a(this);
    }

    /* renamed from: a */
    public static C6419b m28020a() {
        return C6421a.f23896a;
    }

    /* renamed from: a */
    private void m28021a(Context context, String str, Map<String, Object> map, long j, boolean z) {
        try {
            if (context == null) {
                MLog.m29102e("context is null in onEventNoCheck, please check!");
                return;
            }
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            if (!this.f23888j || !this.f23892n) {
                mo23441a(f23870a);
            }
            if (m28024c(str)) {
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String str2 = "";
            if (this.f23889k == null) {
                this.f23889k = new JSONObject();
            } else {
                str2 = this.f23889k.toString();
            }
            C6564s.m28724a(f23870a).mo23838a(str, map, j, str2, z);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m29106e(th);
        }
    }

    /* renamed from: a */
    private void m28022a(String str, Object obj) {
        JSONArray jSONArray;
        try {
            if (this.f23889k == null) {
                this.f23889k = new JSONObject();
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
                this.f23889k.put(str, obj);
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
            this.f23889k.put(str, jSONArray);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private boolean m28023b(String str, Object obj) {
        int i;
        if (TextUtils.isEmpty(str)) {
            MLog.m29102e("key is " + str + ", please check key, illegal");
            return false;
        }
        try {
            i = str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            i = 0;
        }
        if (i > f23873o) {
            MLog.m29102e("key length is " + i + ", please check key, illegal");
            return false;
        } else if (obj instanceof String) {
            if (((String) obj).getBytes("UTF-8").length <= 256) {
                return true;
            }
            MLog.m29102e("value length is " + ((String) obj).getBytes("UTF-8").length + ", please check value, illegal");
            return false;
        } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float)) {
            return true;
        } else {
            MLog.m29102e("value is " + obj + ", please check value, type illegal");
            return false;
        }
    }

    /* renamed from: c */
    private boolean m28024c(String str) {
        if (!this.f23893u.enabled() || !this.f23893u.matchHit(str)) {
            if (!this.f23894x.enabled()) {
                return false;
            }
            if (!this.f23894x.matchHit(str)) {
                return true;
            }
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> white list match! id = " + str);
            return false;
        }
        return true;
    }

    /* renamed from: i */
    private void m28025i(Context context) {
        try {
            if (context == null) {
                MLog.m29102e("unexpected null context in getNativeSuperProperties");
                return;
            }
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (this.f23889k == null) {
                this.f23889k = new JSONObject();
            }
            if (this.f23890l == null) {
                this.f23890l = new JSONObject();
            }
            String string = sharedPreferences.getString(f23872i, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.f23891m = new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            if (this.f23891m != null) {
                return;
            }
            this.f23891m = new JSONObject();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void mo23439a(double d, double d2) {
        Context context = f23870a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m29102e("setLocation can not be called in child process");
            return;
        }
        if (AnalyticsConfig.f23843a == null) {
            AnalyticsConfig.f23843a = new double[2];
        }
        double[] dArr = AnalyticsConfig.f23843a;
        dArr[0] = d;
        dArr[1] = d2;
    }

    /* renamed from: a */
    public void mo23440a(long j) {
        Context context = f23870a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m29102e("setSessionContinueMillis can not be called in child process");
            return;
        }
        AnalyticsConfig.kContinueSessionMillis = j;
        C6574y.m28778a().mo23863a(AnalyticsConfig.kContinueSessionMillis);
    }

    /* renamed from: a */
    public void mo23441a(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            if (this.f23893u == null) {
                C6423a c6423a = new C6423a("ekv_bl", "ekv_bl_ver");
                this.f23893u = c6423a;
                c6423a.register(f23870a);
            }
            if (this.f23894x == null) {
                C6424b c6424b = new C6424b("ekv_wl", "ekv_wl_ver");
                this.f23894x = c6424b;
                c6424b.register(f23870a);
            }
            if (!UMUtils.isMainProgress(f23870a)) {
                return;
            }
            if (!this.f23888j) {
                this.f23888j = true;
                m28025i(f23870a);
            }
            if (Build.VERSION.SDK_INT > 13) {
                synchronized (this) {
                    if (!this.f23892n) {
                        C6547l m28620a = C6547l.m28620a(context);
                        this.f23887g = m28620a;
                        if (m28620a.mo23785a()) {
                            this.f23892n = true;
                        }
                        this.f23895y = C6550m.m28643a();
                        try {
                            C6550m.m28644a(context);
                            this.f23895y.mo23796a(this);
                        } catch (Throwable unused) {
                        }
                    }
                }
            } else {
                this.f23892n = true;
            }
            if (UMConfigure.isDebugLog()) {
                UMLog.mutlInfo(C6545j.f24465B, 3, "", null, null);
            }
            UMWorkDispatch.registerConnStateObserver(CoreProtocol.getInstance(f23870a));
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void mo23442a(Context context, int i) {
        if (context == null) {
            MLog.m29102e("unexpected null context in setVerticalType");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("setVerticalType can not be called in child process");
            return;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        AnalyticsConfig.m28016a(f23870a, i);
    }

    /* renamed from: a */
    public void mo23443a(Context context, MobclickAgent.EScenarioType eScenarioType) {
        String str;
        if (context == null) {
            str = "unexpected null context in setScenarioType";
        } else {
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            if (UMUtils.isMainProgress(f23870a)) {
                if (eScenarioType != null) {
                    mo23442a(f23870a, eScenarioType.toValue());
                }
                if (this.f23888j && this.f23892n) {
                    return;
                }
                mo23441a(f23870a);
                return;
            }
            str = "setScenarioType can not be called in child process";
        }
        MLog.m29102e(str);
    }

    /* renamed from: a */
    void mo23444a(Context context, String str) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24530w, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("reportError can not be called in child process");
        } else if (TextUtils.isEmpty(str)) {
            if (!UMConfigure.isDebugLog()) {
                return;
            }
            UMLog.m28902aq(C6545j.f24531x, 0, "\\|");
        } else {
            try {
                if (!this.f23888j || !this.f23892n) {
                    mo23441a(f23870a);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put(C6520d.f24299Q, 2);
                jSONObject.put(C6520d.f24300R, str);
                jSONObject.put("__ii", this.f23886f.mo23850c());
                Context context2 = f23870a;
                UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24601j, CoreProtocol.getInstance(context2), jSONObject);
            } catch (Throwable th) {
                if (!MLog.DEBUG) {
                    return;
                }
                MLog.m29106e(th);
            }
        }
    }

    /* renamed from: a */
    public synchronized void mo23445a(Context context, String str, Object obj) {
        JSONArray jSONArray;
        int i = 0;
        if (context == null) {
            UMLog.m28902aq(C6545j.f24496af, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("registerSuperProperty can not be called in child process");
            return;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (!str.equals(f23881z) && !str.equals(f23866A) && !str.equals(f23867B) && !str.equals(f23868C) && !str.equals(f23869D)) {
                MLog.m29102e("property name is " + str + ", please check key, must be correct!");
                return;
            } else if ((obj instanceof String) && !HelperUtils.checkStrLen(obj.toString(), 256)) {
                MLog.m29102e("property value is " + obj + ", please check value, lawless!");
                return;
            } else {
                try {
                    if (this.f23889k == null) {
                        this.f23889k = new JSONObject();
                    }
                    if (obj.getClass().isArray()) {
                        if (obj instanceof String[]) {
                            String[] strArr = (String[]) obj;
                            if (strArr.length > 10) {
                                MLog.m29102e("please check value, size is " + strArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < strArr.length) {
                                if (strArr[i] != null && HelperUtils.checkStrLen(strArr[i], 256)) {
                                    jSONArray.put(strArr[i]);
                                    i++;
                                }
                                MLog.m29102e("please check value, length is " + strArr[i].length() + ", overlength 256!");
                                return;
                            }
                        } else if (obj instanceof long[]) {
                            long[] jArr = (long[]) obj;
                            if (jArr.length > 10) {
                                MLog.m29102e("please check value, size is " + jArr.length + ", overstep 10!");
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
                                MLog.m29102e("please check value, size is " + iArr.length + ", overstep 10!");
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
                                MLog.m29102e("please check value, size is " + fArr.length + ", overstep 10!");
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
                                MLog.m29102e("please check value, size is " + dArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < dArr.length) {
                                jSONArray.put(dArr[i]);
                                i++;
                            }
                        } else if (!(obj instanceof short[])) {
                            MLog.m29102e("please check value, illegal type!");
                            return;
                        } else {
                            short[] sArr = (short[]) obj;
                            if (sArr.length > 10) {
                                MLog.m29102e("please check value, size is " + sArr.length + ", overstep 10!");
                                return;
                            }
                            jSONArray = new JSONArray();
                            while (i < sArr.length) {
                                jSONArray.put((int) sArr[i]);
                                i++;
                            }
                        }
                        this.f23889k.put(str, jSONArray);
                    } else {
                        if (!(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Short)) {
                            MLog.m29102e("please check value, illegal type!");
                            return;
                        }
                        this.f23889k.put(str, obj);
                    }
                } catch (Throwable unused) {
                }
                Context context2 = f23870a;
                UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24609r, CoreProtocol.getInstance(context2), this.f23889k.toString());
                return;
            }
        }
        UMLog.m28902aq(C6545j.f24497ag, 0, "\\|");
    }

    /* renamed from: a */
    public void mo23446a(Context context, String str, String str2, long j, int i) {
        if (context == null) {
            return;
        }
        try {
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            if (!this.f23888j || !this.f23892n) {
                mo23441a(f23870a);
            }
            if (m28024c(str)) {
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String str3 = "";
            if (this.f23889k == null) {
                this.f23889k = new JSONObject();
            } else {
                str3 = this.f23889k.toString();
            }
            C6564s.m28724a(f23870a).mo23837a(str, str2, j, i, str3);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m29106e(th);
        }
    }

    /* renamed from: a */
    public void mo23447a(Context context, String str, HashMap<String, Object> hashMap) {
        if (context == null) {
            return;
        }
        try {
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23870a)) {
                MLog.m29102e("onGKVEvent can not be called in child process");
                return;
            }
            if (!this.f23888j || !this.f23892n) {
                mo23441a(f23870a);
            }
            String str2 = "";
            if (this.f23889k == null) {
                this.f23889k = new JSONObject();
            } else {
                str2 = this.f23889k.toString();
            }
            C6564s.m28724a(f23870a).mo23839a(str, hashMap, str2);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m29106e(th);
        }
    }

    /* renamed from: a */
    public void mo23448a(Context context, String str, Map<String, Object> map) {
        m28021a(context, str, map, -1L, true);
    }

    /* renamed from: a */
    public void mo23449a(Context context, String str, Map<String, Object> map, long j) {
        try {
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.m29106e(th);
            }
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m28902aq(C6545j.f24510c, 0, "\\|");
        } else if (Arrays.asList(C6520d.f24315aF).contains(str)) {
            UMLog.m28902aq(C6545j.f24509b, 0, "\\|");
        } else if (map.isEmpty()) {
            UMLog.m28902aq(C6545j.f24511d, 0, "\\|");
        } else {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (Arrays.asList(C6520d.f24315aF).contains(entry.getKey())) {
                    UMLog.m28902aq(C6545j.f24512e, 0, "\\|");
                    return;
                }
            }
            m28021a(context, str, map, j, false);
        }
    }

    /* renamed from: a */
    void mo23450a(Context context, Throwable th) {
        if (context == null || th == null) {
            UMLog.m28902aq(C6545j.f24532y, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("reportError can not be called in child process");
            return;
        }
        try {
            if (!this.f23888j || !this.f23892n) {
                mo23441a(f23870a);
            }
            mo23444a(f23870a, DataHelper.convertExceptionToString(th));
        } catch (Exception e) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m29106e(e);
        }
    }

    /* renamed from: a */
    public synchronized void mo23451a(Context context, List<String> list) {
        try {
        } catch (Throwable th) {
            MLog.m29106e(th);
        }
        if (context == null) {
            UMLog.m28902aq(C6545j.f24500aj, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("setFirstLaunchEvent can not be called in child process");
            return;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        C6564s.m28724a(f23870a).mo23840a(list);
    }

    /* renamed from: a */
    public synchronized void mo23452a(Context context, JSONObject jSONObject) {
        String obj;
        Object obj2;
        if (context == null) {
            UMLog.m28902aq(C6545j.f24502al, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("registerPreProperties can not be called in child process");
            return;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        if (this.f23891m == null) {
            this.f23891m = new JSONObject();
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            UMLog.m28902aq(C6545j.f24503am, 0, "\\|");
            return;
        }
        JSONObject jSONObject2 = null;
        try {
            jSONObject2 = new JSONObject(this.f23891m.toString());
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
                if (!m28023b(obj, obj2)) {
                    return;
                }
                jSONObject2.put(obj, obj2);
                if (jSONObject2.length() > 10) {
                    MLog.m29102e("please check propertics, size overlength!");
                    return;
                }
                continue;
            }
        }
        this.f23891m = jSONObject2;
        if (this.f23891m.length() > 0) {
            Context context2 = f23870a;
            UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24612u, CoreProtocol.getInstance(context2), this.f23891m.toString());
        }
    }

    /* renamed from: a */
    public void mo23453a(ISysListener iSysListener) {
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("setSysListener can not be called in child process");
        } else {
            this.f23882b = iSysListener;
        }
    }

    /* renamed from: a */
    public synchronized void mo23454a(Object obj) {
        Context context;
        try {
            context = f23870a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m29102e("registerSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (obj != null) {
            String str = (String) obj;
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f23870a).edit();
            if (edit != null && !TextUtils.isEmpty(str)) {
                edit.putString(f23871h, this.f23889k.toString()).commit();
            }
        }
    }

    /* renamed from: a */
    public void mo23455a(String str) {
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("onPageStart can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.LEGACY_AUTO) {
                return;
            }
            this.f23884d.mo23853a(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void mo23456a(String str, String str2) {
        try {
            Context context = f23870a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m29102e("onProfileSignIn can not be called in child process");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6520d.f24295M, str);
            jSONObject.put("uid", str2);
            jSONObject.put("ts", currentTimeMillis);
            Context context2 = f23870a;
            UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24596e, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f23870a;
            UMWorkDispatch.sendEvent(context3, C6553o.C6555a.f24606o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m29104e(" Excepthon  in  onProfileSignIn", th);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6567t
    /* renamed from: a */
    public void mo23457a(Throwable th) {
        try {
            Context context = f23870a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m29102e("onAppCrash can not be called in child process");
            } else if (!AnalyticsConfig.enable) {
            } else {
                C6571v c6571v = this.f23884d;
                if (c6571v != null) {
                    c6571v.mo23854b();
                }
                C6547l.m28622a(f23870a, "onAppCrash");
                C6546k c6546k = this.f23885e;
                if (c6546k != null) {
                    c6546k.mo23854b();
                }
                C6547l c6547l = this.f23887g;
                if (c6547l != null) {
                    c6547l.mo23788c();
                }
                C6568u c6568u = this.f23886f;
                if (c6568u != null) {
                    c6568u.mo23852c(f23870a, Long.valueOf(System.currentTimeMillis()));
                }
                if (th != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put(C6520d.f24299Q, 1);
                    jSONObject.put(C6520d.f24300R, DataHelper.convertExceptionToString(th));
                    C6541i.m28583a(f23870a).mo23768a(this.f23886f.mo23850c(), jSONObject.toString(), 1);
                }
                C6553o.m28652a(f23870a).mo23819d();
                C6571v.m28762a(f23870a);
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                    C6547l.m28630c(f23870a);
                }
                PreferenceWrapper.getDefault(f23870a).edit().commit();
            }
        } catch (Exception e) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m29104e("Exception in onAppCrash", e);
        }
    }

    /* renamed from: a */
    public void mo23458a(GL10 gl10) {
        String[] gpu = UMUtils.getGPU(gl10);
        if (gpu.length == 2) {
            AnalyticsConfig.GPU_VENDER = gpu[0];
            AnalyticsConfig.GPU_RENDERER = gpu[1];
        }
    }

    /* renamed from: a */
    public void mo23459a(boolean z) {
        Context context = f23870a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m29102e("setCatchUncaughtExceptions can not be called in child process");
        } else if (AnalyticsConfig.f30280xa025b839) {
        } else {
            AnalyticsConfig.CATCH_EXCEPTION = z;
        }
    }

    /* renamed from: b */
    public JSONObject mo23460b() {
        return this.f23889k;
    }

    /* renamed from: b */
    public void mo23461b(Context context) {
        String str;
        if (context == null) {
            str = "unexpected null context in onResume";
        } else if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
            return;
        } else {
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            if (UMUtils.isMainProgress(f23870a)) {
                if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
                    UMLog.m28902aq(C6545j.f24522o, 2, "\\|");
                }
                try {
                    if (!this.f23888j || !this.f23892n) {
                        mo23441a(context);
                    }
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                        this.f23885e.mo23853a(context.getClass().getName());
                    }
                    mo23480h();
                    if (!UMConfigure.isDebugLog() || !(context instanceof Activity)) {
                        return;
                    }
                    f23875q = context.getClass().getName();
                    return;
                } catch (Throwable th) {
                    MLog.m29104e("Exception occurred in Mobclick.onResume(). ", th);
                    return;
                }
            }
            str = "onResume can not be called in child process";
        }
        MLog.m29102e(str);
    }

    /* renamed from: b */
    public void mo23462b(Context context, String str) {
        try {
            if (context == null) {
                UMLog.m28902aq(C6545j.f24477N, 0, "\\|");
                return;
            }
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23870a)) {
                MLog.m29102e("onDeepLinkReceived can not be called in child process");
                return;
            }
            if (!this.f23888j || !this.f23892n) {
                mo23441a(f23870a);
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.m28902aq(C6545j.f24478O, 0, "\\|");
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C6520d.f24314aE, str);
            m28021a(f23870a, C6520d.f24313aD, (Map<String, Object>) hashMap, -1L, false);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m29106e(th);
        }
    }

    /* renamed from: b */
    public synchronized void mo23463b(Object obj) {
        Context context;
        SharedPreferences.Editor remove;
        try {
            context = f23870a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m29102e("updateNativePrePropertiesByCoreProtocol can not be called in child process");
            return;
        }
        SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f23870a).edit();
        if (obj == null) {
            if (edit != null) {
                remove = edit.remove(f23872i);
            }
        }
        String str = (String) obj;
        if (edit != null && !TextUtils.isEmpty(str)) {
            remove = edit.putString(f23872i, str);
        }
        remove.commit();
    }

    /* renamed from: b */
    public void mo23464b(String str) {
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("onPageEnd can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.LEGACY_AUTO) {
                return;
            }
            this.f23884d.mo23855b(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public JSONObject mo23465c() {
        return this.f23891m;
    }

    /* renamed from: c */
    public void mo23466c(Context context) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24523p, 0, "\\|");
        } else if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
        } else {
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23870a)) {
                MLog.m29102e("onPause can not be called in child process");
                return;
            }
            if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
                UMLog.m28902aq(C6545j.f24524q, 2, "\\|");
            }
            try {
                if (!this.f23888j || !this.f23892n) {
                    mo23441a(context);
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                    this.f23885e.mo23855b(context.getClass().getName());
                }
                mo23481i();
            } catch (Throwable th) {
                if (MLog.DEBUG) {
                    MLog.m29104e("Exception occurred in Mobclick.onRause(). ", th);
                }
            }
            if (!UMConfigure.isDebugLog() || !(context instanceof Activity)) {
                return;
            }
            f23876r = context.getClass().getName();
        }
    }

    /* renamed from: c */
    public void mo23467c(Context context, String str) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24533z, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("setSecret can not be called in child process");
            return;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        AnalyticsConfig.m28017a(f23870a, str);
    }

    /* renamed from: d */
    public JSONObject mo23468d() {
        return this.f23890l;
    }

    /* renamed from: d */
    public void mo23469d(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f23870a == null) {
                f23870a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f23870a)) {
                MLog.m29102e("onKillProcess can not be called in child process");
                return;
            }
            C6547l c6547l = this.f23887g;
            if (c6547l != null) {
                c6547l.mo23788c();
            }
            C6547l.m28622a(context, "onKillProcess");
            C6546k c6546k = this.f23885e;
            if (c6546k != null) {
                c6546k.mo23854b();
            }
            C6571v c6571v = this.f23884d;
            if (c6571v != null) {
                c6571v.mo23854b();
            }
            Context context2 = f23870a;
            if (context2 == null) {
                return;
            }
            C6568u c6568u = this.f23886f;
            if (c6568u != null) {
                c6568u.mo23852c(context2, Long.valueOf(System.currentTimeMillis()));
            }
            C6553o.m28652a(f23870a).mo23819d();
            C6571v.m28762a(f23870a);
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                C6547l.m28630c(f23870a);
            }
            PreferenceWrapper.getDefault(f23870a).edit().commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public synchronized void mo23470d(Context context, String str) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (context == null) {
            UMLog.m28902aq(C6545j.f24498ah, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("unregisterSuperProperty can not be called in child process");
            return;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m28902aq(C6545j.f24497ag, 0, "\\|");
        } else if (!str.equals(f23881z) && !str.equals(f23866A) && !str.equals(f23867B) && !str.equals(f23868C) && !str.equals(f23869D)) {
            MLog.m29102e("please check key or value, must be correct!");
        } else {
            if (this.f23889k == null) {
                this.f23889k = new JSONObject();
            }
            if (this.f23889k.has(str)) {
                this.f23889k.remove(str);
                Context context2 = f23870a;
                UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24611t, CoreProtocol.getInstance(context2), str);
            }
        }
    }

    /* renamed from: e */
    public synchronized Object mo23471e(Context context, String str) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24499ai, 0, "\\|");
            return null;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("getSuperProperty can not be called in child process");
            return null;
        } else if (TextUtils.isEmpty(str)) {
            UMLog.m28902aq(C6545j.f24497ag, 0, "\\|");
            return null;
        } else if (!str.equals(f23881z) && !str.equals(f23866A) && !str.equals(f23867B) && !str.equals(f23868C) && !str.equals(f23869D)) {
            MLog.m29102e("please check key or value, must be correct!");
            return null;
        } else {
            if (this.f23889k == null) {
                this.f23889k = new JSONObject();
            } else if (this.f23889k.has(str)) {
                return this.f23889k.opt(str);
            }
            return null;
        }
    }

    /* renamed from: e */
    public synchronized String mo23472e(Context context) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24499ai, 0, "\\|");
            return null;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("getSuperProperties can not be called in child process");
            return null;
        } else if (this.f23889k != null) {
            return this.f23889k.toString();
        } else {
            this.f23889k = new JSONObject();
            return null;
        }
    }

    /* renamed from: e */
    public void mo23473e() {
        this.f23890l = null;
    }

    /* renamed from: f */
    public String mo23474f() {
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("getOnResumedActivityName can not be called in child process");
            return null;
        }
        return f23875q;
    }

    /* renamed from: f */
    public synchronized void mo23475f(Context context) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24498ah, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("clearSuperProperties can not be called in child process");
            return;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        this.f23889k = new JSONObject();
        Context context2 = f23870a;
        UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24610s, CoreProtocol.getInstance(context2), null);
    }

    /* renamed from: f */
    public synchronized void mo23476f(Context context, String str) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24504an, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("unregisterPreProperty can not be called in child process");
            return;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        if (this.f23891m == null) {
            this.f23891m = new JSONObject();
        }
        if (str != null && str.length() > 0) {
            if (this.f23891m.has(str)) {
                this.f23891m.remove(str);
                Context context2 = f23870a;
                UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24613v, CoreProtocol.getInstance(context2), this.f23891m.toString());
            } else if (UMConfigure.isDebugLog()) {
                UMLog.m28902aq(C6545j.f24505ao, 0, "\\|");
            }
            return;
        }
        MLog.m29102e("please check propertics, property is null!");
    }

    /* renamed from: g */
    public String mo23477g() {
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("getOnPausedActivityName can not be called in child process");
            return null;
        }
        return f23876r;
    }

    /* renamed from: g */
    public synchronized void mo23478g(Context context) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24506ap, 0, "\\|");
            return;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("clearPreProperties can not be called in child process");
            return;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        if (this.f23891m.length() > 0) {
            Context context2 = f23870a;
            UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24614w, CoreProtocol.getInstance(context2), null);
        }
        this.f23891m = new JSONObject();
    }

    /* renamed from: h */
    public synchronized JSONObject mo23479h(Context context) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24507aq, 0, "\\|");
            return null;
        }
        if (f23870a == null) {
            f23870a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f23870a)) {
            MLog.m29102e("getPreProperties can not be called in child process");
            return null;
        }
        if (!this.f23888j || !this.f23892n) {
            mo23441a(f23870a);
        }
        if (this.f23891m == null) {
            this.f23891m = new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (this.f23891m.length() > 0) {
            try {
                jSONObject = new JSONObject(this.f23891m.toString());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    /* renamed from: h */
    public void mo23480h() {
        try {
            Context context = f23870a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m29102e("onStartSessionInternal can not be called in child process");
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                Context context2 = f23870a;
                UMWorkDispatch.sendEvent(context2, 4352, CoreProtocol.getInstance(context2), Long.valueOf(currentTimeMillis));
                Context context3 = f23870a;
                UMWorkDispatch.sendEvent(context3, C6553o.C6555a.f24598g, CoreProtocol.getInstance(context3), Long.valueOf(currentTimeMillis));
            }
            ISysListener iSysListener = this.f23882b;
            if (iSysListener == null) {
                return;
            }
            iSysListener.onAppResume();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    public void mo23481i() {
        try {
            Context context = f23870a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m29102e("onEndSessionInternal can not be called in child process");
                    return;
                }
                Context context2 = f23870a;
                UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24599h, CoreProtocol.getInstance(context2), Long.valueOf(System.currentTimeMillis()));
                Context context3 = f23870a;
                UMWorkDispatch.sendEvent(context3, C6553o.C6555a.f24595d, CoreProtocol.getInstance(context3), null);
                Context context4 = f23870a;
                UMWorkDispatch.sendEvent(context4, C6553o.C6555a.f24594c, CoreProtocol.getInstance(context4), null);
                Context context5 = f23870a;
                UMWorkDispatch.sendEvent(context5, C6553o.C6555a.f24600i, CoreProtocol.getInstance(context5), null);
            }
        } catch (Throwable unused) {
        }
        ISysListener iSysListener = this.f23882b;
        if (iSysListener != null) {
            iSysListener.onAppPause();
        }
    }

    /* renamed from: j */
    public void mo23482j() {
        try {
            Context context = f23870a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m29102e("onProfileSignOff can not be called in child process");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", currentTimeMillis);
            Context context2 = f23870a;
            UMWorkDispatch.sendEvent(context2, C6553o.C6555a.f24597f, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f23870a;
            UMWorkDispatch.sendEvent(context3, C6553o.C6555a.f24606o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m29104e(" Excepthon  in  onProfileSignOff", th);
        }
    }

    /* renamed from: k */
    public synchronized void mo23483k() {
        Context context;
        try {
            context = f23870a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m29102e("unregisterSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (this.f23889k != null) {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f23870a).edit();
            edit.putString(f23871h, this.f23889k.toString());
            edit.commit();
        } else {
            this.f23889k = new JSONObject();
        }
    }

    /* renamed from: l */
    public synchronized JSONObject mo23484l() {
        Context context;
        try {
            context = f23870a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return null;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m29102e("getSuperPropertiesJSONObject can not be called in child process");
            return null;
        }
        if (this.f23889k == null) {
            this.f23889k = new JSONObject();
        }
        return this.f23889k;
    }

    /* renamed from: m */
    public synchronized void mo23485m() {
        try {
            Context context = f23870a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m29102e("clearSuperPropertiesByCoreProtocol can not be called in child process");
                    return;
                }
                SharedPreferences.Editor edit = PreferenceWrapper.getDefault(f23870a).edit();
                edit.remove(f23871h);
                edit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6552n
    /* renamed from: n */
    public void mo23486n() {
        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onIntoBackground triggered.");
        if (!AnalyticsConfig.enable || !FieldManager.m28880b()) {
            return;
        }
        if (!FieldManager.allow(C6774b.f25343D)) {
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> 退出发送策略: 云控控制字关闭。功能不生效");
        } else if (UMWorkDispatch.eventHasExist(C6553o.C6555a.f24617z)) {
        } else {
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> 退出时发送策略 被触发！");
            Context context = f23870a;
            UMWorkDispatch.sendEvent(context, C6553o.C6555a.f24617z, CoreProtocol.getInstance(context), null);
        }
    }
}
