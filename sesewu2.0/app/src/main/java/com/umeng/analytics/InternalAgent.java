package com.umeng.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.filter.EventBlackList;
import com.umeng.analytics.filter.EventWhiteList;
import com.umeng.analytics.pro.ActivityManualPageTracker;
import com.umeng.analytics.pro.AutoViewPageTracker;
import com.umeng.analytics.pro.CoreProtocolImpl;
import com.umeng.analytics.pro.CrashHandler;
import com.umeng.analytics.pro.EventTracker;
import com.umeng.analytics.pro.ISysListener;
import com.umeng.analytics.pro.OnAppCrashHandler;
import com.umeng.analytics.pro.SessionIdManager;
import com.umeng.analytics.pro.SessionTracker;
import com.umeng.analytics.pro.UContent;
import com.umeng.analytics.pro.UMLogAnalytics;
import com.umeng.analytics.pro.UMStoreManager;
import com.umeng.analytics.pro.ViewPageTracker;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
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
public class InternalAgent implements OnAppCrashHandler {

    /* renamed from: A */
    private static final String f3426A = "umsp_2";

    /* renamed from: B */
    private static final String f3427B = "umsp_3";

    /* renamed from: C */
    private static final String f3428C = "umsp_4";

    /* renamed from: D */
    private static final String f3429D = "umsp_5";

    /* renamed from: h */
    private static final String f3430h = "sp_uapp";

    /* renamed from: i */
    private static final String f3431i = "prepp_uapp";

    /* renamed from: o */
    private static final int f3432o = 128;

    /* renamed from: p */
    private static final int f3433p = 256;

    /* renamed from: q */
    private static String f3434q = "";

    /* renamed from: r */
    private static String f3435r = "";

    /* renamed from: s */
    private static final String f3436s = "ekv_bl";

    /* renamed from: t */
    private static final String f3437t = "ekv_bl_ver";

    /* renamed from: v */
    private static final String f3438v = "ekv_wl";

    /* renamed from: w */
    private static final String f3439w = "ekv_wl_ver";

    /* renamed from: y */
    private static boolean f3440y = m11255n();

    /* renamed from: z */
    private static final String f3441z = "umsp_1";

    /* renamed from: a */
    private Context f3442a;

    /* renamed from: b */
    private ISysListener f3443b;

    /* renamed from: c */
    private CrashHandler f3444c;

    /* renamed from: d */
    private ViewPageTracker f3445d;

    /* renamed from: e */
    private ActivityManualPageTracker f3446e;

    /* renamed from: f */
    private SessionTracker f3447f;

    /* renamed from: g */
    private AutoViewPageTracker f3448g;

    /* renamed from: j */
    private boolean f3449j;

    /* renamed from: k */
    private volatile JSONObject f3450k;

    /* renamed from: l */
    private volatile JSONObject f3451l;

    /* renamed from: m */
    private volatile JSONObject f3452m;

    /* renamed from: n */
    private boolean f3453n;

    /* renamed from: u */
    private EventBlackList f3454u;

    /* renamed from: x */
    private EventWhiteList f3455x;

    /* compiled from: InternalAgent.java */
    /* renamed from: com.umeng.analytics.b$a */
    /* loaded from: classes.dex */
    public static class C0612a {

        /* renamed from: a */
        private static final InternalAgent f3456a = new InternalAgent();

        private C0612a() {
        }
    }

    /* renamed from: a */
    public static InternalAgent m11307a() {
        return C0612a.f3456a;
    }

    /* renamed from: i */
    private void m11260i(Context context) {
        try {
            if (context == null) {
                MLog.m10364e("unexpected null context in getNativeSuperProperties");
                return;
            }
            if (this.f3442a == null) {
                this.f3442a = context.getApplicationContext();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (this.f3450k == null) {
                this.f3450k = new JSONObject();
            }
            if (this.f3451l == null) {
                this.f3451l = new JSONObject();
            }
            String string = sharedPreferences.getString(f3431i, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.f3452m = new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            if (this.f3452m == null) {
                this.f3452m = new JSONObject();
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: n */
    private static boolean m11255n() {
        try {
            return Class.forName("com.umeng.commonsdk.UMConfigure").getMethod("getInitStatus", new Class[0]) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: o */
    private static boolean m11254o() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.UMConfigure");
            Method method = cls.getMethod("getInitStatus", new Class[0]);
            if (method != null) {
                return ((Boolean) method.invoke(cls, new Object[0])).booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public JSONObject m11285b() {
        return this.f3450k;
    }

    /* renamed from: c */
    public JSONObject m11278c() {
        return this.f3452m;
    }

    /* renamed from: d */
    public JSONObject m11274d() {
        return this.f3451l;
    }

    /* renamed from: e */
    public void m11271e() {
        this.f3451l = null;
    }

    /* renamed from: f */
    public String m11268f() {
        if (UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            return f3434q;
        }
        MLog.m10364e("getOnResumedActivityName can not be called in child process");
        return null;
    }

    /* renamed from: g */
    public String m11265g() {
        if (UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            return f3435r;
        }
        MLog.m10364e("getOnPausedActivityName can not be called in child process");
        return null;
    }

    /* renamed from: h */
    public void m11263h() {
        try {
            if (this.f3442a != null) {
                if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                    MLog.m10364e("onStartSessionInternal can not be called in child process");
                    return;
                }
                if (UMConfigure.isDebugLog() && f3440y && !m11254o()) {
                    UMLog.mutlInfo(UMLogAnalytics.f3653H, 3, "", null, null);
                }
                long currentTimeMillis = System.currentTimeMillis();
                Context context = this.f3442a;
                UMWorkDispatch.sendEvent(context, CoreProtocolImpl.C0635a.f3789k, CoreProtocol.getInstance(context), Long.valueOf(currentTimeMillis));
                Context context2 = this.f3442a;
                UMWorkDispatch.sendEvent(context2, CoreProtocolImpl.C0635a.f3785g, CoreProtocol.getInstance(context2), Long.valueOf(currentTimeMillis));
            }
            ISysListener xVar = this.f3443b;
            if (xVar != null) {
                xVar.m11044a();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: j */
    public void m11259j() {
        try {
            if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                MLog.m10364e("onProfileSignOff can not be called in child process");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", currentTimeMillis);
            Context context = this.f3442a;
            UMWorkDispatch.sendEvent(context, CoreProtocolImpl.C0635a.f3784f, CoreProtocol.getInstance(context), jSONObject);
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.m10362e(" Excepthon  in  onProfileSignOff", th);
            }
        }
    }

    /* renamed from: k */
    public synchronized void m11258k() {
        Context context;
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("unregisterSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (this.f3450k == null || (context = this.f3442a) == null) {
            this.f3450k = new JSONObject();
        } else {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString(f3430h, this.f3450k.toString());
            edit.commit();
        }
    }

    /* renamed from: l */
    public synchronized JSONObject m11257l() {
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("getSuperPropertiesJSONObject can not be called in child process");
            return null;
        }
        if (this.f3450k == null) {
            this.f3450k = new JSONObject();
        }
        return this.f3450k;
    }

    /* renamed from: m */
    public synchronized void m11256m() {
        try {
            if (this.f3442a != null) {
                if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                    MLog.m10364e("clearSuperPropertiesByCoreProtocol can not be called in child process");
                    return;
                }
                SharedPreferences.Editor edit = PreferenceWrapper.getDefault(this.f3442a).edit();
                edit.remove(f3430h);
                edit.commit();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private InternalAgent() {
        this.f3442a = null;
        this.f3444c = new CrashHandler();
        this.f3445d = new ViewPageTracker();
        this.f3446e = new ActivityManualPageTracker();
        this.f3447f = SessionTracker.m11094a();
        this.f3448g = null;
        this.f3449j = false;
        this.f3450k = null;
        this.f3451l = null;
        this.f3452m = null;
        this.f3453n = false;
        this.f3454u = null;
        this.f3455x = null;
        this.f3444c.m11123a(this);
    }

    /* renamed from: a */
    public void m11304a(Context context) {
        if (context != null) {
            try {
                if (this.f3442a == null) {
                    this.f3442a = context.getApplicationContext();
                }
                if (this.f3454u == null) {
                    EventBlackList aVar = new EventBlackList("ekv_bl", "ekv_bl_ver");
                    this.f3454u = aVar;
                    aVar.register(this.f3442a);
                }
                if (this.f3455x == null) {
                    EventWhiteList bVar = new EventWhiteList("ekv_wl", "ekv_wl_ver");
                    this.f3455x = bVar;
                    bVar.register(this.f3442a);
                }
                if (UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                    if (!this.f3449j) {
                        this.f3449j = true;
                        m11260i(this.f3442a);
                    }
                    synchronized (this) {
                        if (!this.f3453n) {
                            AutoViewPageTracker jVar = new AutoViewPageTracker(context);
                            this.f3448g = jVar;
                            if (jVar.m11187a()) {
                                this.f3453n = true;
                            }
                        }
                    }
                    if (UMConfigure.isDebugLog()) {
                        UMLog.mutlInfo(UMLogAnalytics.f3647B, 3, "", null, null);
                    }
                    UMWorkDispatch.registerConnStateObserver(CoreProtocol.getInstance(this.f3442a));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public void m11280b(String str) {
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("onPageEnd can not be called in child process");
            return;
        }
        try {
            if (AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_AUTO) {
                this.f3445d.m11074b(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m11277c(Context context) {
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3736p, 0, "\\|");
        } else if (AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            if (this.f3442a == null) {
                this.f3442a = context.getApplicationContext();
            }
            if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                MLog.m10364e("onPause can not be called in child process");
                return;
            }
            if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
                UMLog.m10994aq(UMLogAnalytics.f3737q, 2, "\\|");
            }
            try {
                if (!this.f3449j || !this.f3453n) {
                    m11304a(context);
                }
                if (AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                    this.f3446e.m11074b(context.getClass().getName());
                }
                m11261i();
            } catch (Throwable th) {
                if (MLog.DEBUG) {
                    MLog.m10362e("Exception occurred in Mobclick.onRause(). ", th);
                }
            }
            if (UMConfigure.isDebugLog() && (context instanceof Activity)) {
                f3435r = context.getClass().getName();
            }
        }
    }

    /* renamed from: d */
    public void m11273d(Context context) {
        if (context != null) {
            try {
                if (this.f3442a == null) {
                    this.f3442a = context.getApplicationContext();
                }
                if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                    MLog.m10364e("onKillProcess can not be called in child process");
                    return;
                }
                AutoViewPageTracker jVar = this.f3448g;
                if (jVar != null) {
                    jVar.m11179c();
                }
                ActivityManualPageTracker iVar = this.f3446e;
                if (iVar != null) {
                    iVar.m11075b();
                }
                ViewPageTracker rVar = this.f3445d;
                if (rVar != null) {
                    rVar.m11075b();
                }
                Context context2 = this.f3442a;
                if (context2 != null) {
                    SessionTracker qVar = this.f3447f;
                    if (qVar != null) {
                        qVar.m11080c(context2, Long.valueOf(System.currentTimeMillis()));
                    }
                    CoreProtocolImpl.m11175a(this.f3442a).m11157d();
                    ViewPageTracker.m11077a(this.f3442a);
                    AutoViewPageTracker.m11185a(this.f3442a);
                    PreferenceWrapper.getDefault(this.f3442a).edit().commit();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    public synchronized Object m11269e(Context context, String str) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3704ai, 0, "\\|");
            return null;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("getSuperProperty can not be called in child process");
            return null;
        } else if (TextUtils.isEmpty(str)) {
            UMLog.m10994aq(UMLogAnalytics.f3702ag, 0, "\\|");
            return null;
        } else if (str.equals(f3441z) || str.equals(f3426A) || str.equals(f3427B) || str.equals(f3428C) || str.equals(f3429D)) {
            if (this.f3450k == null) {
                this.f3450k = new JSONObject();
            } else if (this.f3450k.has(str)) {
                return this.f3450k.opt(str);
            }
            return null;
        } else {
            MLog.m10364e("please check key or value, must be correct!");
            return null;
        }
    }

    /* renamed from: f */
    public synchronized void m11267f(Context context) {
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3703ah, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("clearSuperProperties can not be called in child process");
            return;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        this.f3450k = new JSONObject();
        Context context2 = this.f3442a;
        UMWorkDispatch.sendEvent(context2, CoreProtocolImpl.C0635a.f3795q, CoreProtocol.getInstance(context2), null);
    }

    /* renamed from: g */
    public synchronized void m11264g(Context context) {
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3711ap, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("clearPreProperties can not be called in child process");
            return;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        if (this.f3452m.length() > 0) {
            Context context2 = this.f3442a;
            UMWorkDispatch.sendEvent(context2, CoreProtocolImpl.C0635a.f3799u, CoreProtocol.getInstance(context2), null);
        }
        this.f3452m = new JSONObject();
    }

    /* renamed from: b */
    public void m11284b(Context context) {
        if (context == null) {
            MLog.m10364e("unexpected null context in onResume");
        } else if (AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            if (this.f3442a == null) {
                this.f3442a = context.getApplicationContext();
            }
            if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                MLog.m10364e("onResume can not be called in child process");
                return;
            }
            if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
                UMLog.m10994aq(UMLogAnalytics.f3735o, 2, "\\|");
            }
            try {
                if (!this.f3449j || !this.f3453n) {
                    m11304a(context);
                }
                if (AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                    this.f3446e.m11076a(context.getClass().getName());
                }
                m11263h();
                if (UMConfigure.isDebugLog() && (context instanceof Activity)) {
                    f3434q = context.getClass().getName();
                }
            } catch (Throwable th) {
                MLog.m10362e("Exception occurred in Mobclick.onResume(). ", th);
            }
        }
    }

    /* renamed from: i */
    public void m11261i() {
        try {
            if (this.f3442a != null) {
                if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                    MLog.m10364e("onEndSessionInternal can not be called in child process");
                    return;
                }
                Context context = this.f3442a;
                UMWorkDispatch.sendEvent(context, CoreProtocolImpl.C0635a.f3786h, CoreProtocol.getInstance(context), Long.valueOf(System.currentTimeMillis()));
                Context context2 = this.f3442a;
                UMWorkDispatch.sendEvent(context2, CoreProtocolImpl.C0635a.f3782d, CoreProtocol.getInstance(context2), null);
                Context context3 = this.f3442a;
                UMWorkDispatch.sendEvent(context3, CoreProtocolImpl.C0635a.f3781c, CoreProtocol.getInstance(context3), null);
                Context context4 = this.f3442a;
                UMWorkDispatch.sendEvent(context4, CoreProtocolImpl.C0635a.f3787i, CoreProtocol.getInstance(context4), null);
            }
        } catch (Throwable unused) {
        }
        ISysListener xVar = this.f3443b;
        if (xVar != null) {
            xVar.m11043b();
        }
    }

    /* renamed from: h */
    public synchronized JSONObject m11262h(Context context) {
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3712aq, 0, "\\|");
            return null;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("getPreProperties can not be called in child process");
            return null;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        if (this.f3452m == null) {
            this.f3452m = new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (this.f3452m.length() > 0) {
            try {
                jSONObject = new JSONObject(this.f3452m.toString());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    /* renamed from: f */
    public synchronized void m11266f(Context context, String str) {
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3709an, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("unregisterPreProperty can not be called in child process");
            return;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        if (this.f3452m == null) {
            this.f3452m = new JSONObject();
        }
        if (str != null && str.length() > 0) {
            if (this.f3452m.has(str)) {
                this.f3452m.remove(str);
                Context context2 = this.f3442a;
                UMWorkDispatch.sendEvent(context2, CoreProtocolImpl.C0635a.f3798t, CoreProtocol.getInstance(context2), this.f3452m.toString());
            } else if (UMConfigure.isDebugLog()) {
                UMLog.m10994aq(UMLogAnalytics.f3710ao, 0, "\\|");
            }
            return;
        }
        MLog.m10364e("please check propertics, property is null!");
    }

    /* renamed from: d */
    public synchronized void m11272d(Context context, String str) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3703ah, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("unregisterSuperProperty can not be called in child process");
            return;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m10994aq(UMLogAnalytics.f3702ag, 0, "\\|");
        } else if (str.equals(f3441z) || str.equals(f3426A) || str.equals(f3427B) || str.equals(f3428C) || str.equals(f3429D)) {
            if (this.f3450k == null) {
                this.f3450k = new JSONObject();
            }
            if (this.f3450k.has(str)) {
                this.f3450k.remove(str);
                Context context2 = this.f3442a;
                UMWorkDispatch.sendEvent(context2, CoreProtocolImpl.C0635a.f3796r, CoreProtocol.getInstance(context2), str);
            }
        } else {
            MLog.m10364e("please check key or value, must be correct!");
        }
    }

    /* renamed from: c */
    private boolean m11275c(String str) {
        if (this.f3454u.enabled() && this.f3454u.matchHit(str)) {
            return true;
        }
        if (!this.f3455x.enabled()) {
            return false;
        }
        if (!this.f3455x.matchHit(str)) {
            return true;
        }
        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> white list match! id = " + str);
        return false;
    }

    /* renamed from: a */
    public void m11290a(String str) {
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("onPageStart can not be called in child process");
            return;
        }
        try {
            if (AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_AUTO) {
                this.f3445d.m11076a(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m11283b(Context context, String str) {
        try {
            if (context == null) {
                UMLog.m10994aq(UMLogAnalytics.f3659N, 0, "\\|");
                return;
            }
            if (this.f3442a == null) {
                this.f3442a = context.getApplicationContext();
            }
            if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                MLog.m10364e("onDeepLinkReceived can not be called in child process");
                return;
            }
            if (!this.f3449j || !this.f3453n) {
                m11304a(this.f3442a);
            }
            if (!TextUtils.isEmpty(str)) {
                HashMap hashMap = new HashMap();
                hashMap.put(UContent.f3496aB, str);
                m11282b(this.f3442a, UContent.f3495aA, hashMap, -1L);
                return;
            }
            UMLog.m10994aq(UMLogAnalytics.f3660O, 0, "\\|");
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.m10360e(th);
            }
        }
    }

    /* renamed from: e */
    public synchronized String m11270e(Context context) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3704ai, 0, "\\|");
            return null;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("getSuperProperties can not be called in child process");
            return null;
        } else if (this.f3450k != null) {
            return this.f3450k.toString();
        } else {
            this.f3450k = new JSONObject();
            return null;
        }
    }

    /* renamed from: c */
    public void m11276c(Context context, String str) {
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3746z, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("setSecret can not be called in child process");
            return;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        AnalyticsConfig.m11310a(this.f3442a, str);
    }

    /* renamed from: a */
    public void m11292a(ISysListener xVar) {
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("setSysListener can not be called in child process");
        } else {
            this.f3443b = xVar;
        }
    }

    /* renamed from: a */
    public void m11303a(Context context, int i) {
        if (context == null) {
            MLog.m10364e("unexpected null context in setVerticalType");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("setVerticalType can not be called in child process");
            return;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        AnalyticsConfig.m11311a(this.f3442a, i);
    }

    /* renamed from: b */
    private void m11282b(Context context, String str, Map<String, Object> map, long j) {
        try {
            if (context == null) {
                MLog.m10364e("context is null in onEventNoCheck, please check!");
                return;
            }
            if (this.f3442a == null) {
                this.f3442a = context.getApplicationContext();
            }
            if (!this.f3449j || !this.f3453n) {
                m11304a(this.f3442a);
            }
            if (m11275c(str)) {
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String str2 = "";
            if (this.f3450k == null) {
                this.f3450k = new JSONObject();
            } else {
                str2 = this.f3450k.toString();
            }
            EventTracker.m11110a(this.f3442a).m11107a(str, map, j, str2);
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.m10360e(th);
            }
        }
    }

    /* renamed from: a */
    public void m11298a(Context context, String str, HashMap<String, Object> hashMap) {
        if (context != null) {
            try {
                if (this.f3442a == null) {
                    this.f3442a = context.getApplicationContext();
                }
                if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                    MLog.m10364e("onGKVEvent can not be called in child process");
                    return;
                }
                if (!this.f3449j || !this.f3453n) {
                    m11304a(this.f3442a);
                }
                String str2 = "";
                if (this.f3450k == null) {
                    this.f3450k = new JSONObject();
                } else {
                    str2 = this.f3450k.toString();
                }
                EventTracker.m11110a(this.f3442a).m11106a(str, hashMap, str2);
            } catch (Throwable th) {
                if (MLog.DEBUG) {
                    MLog.m10360e(th);
                }
            }
        }
    }

    /* renamed from: a */
    public void m11301a(Context context, String str) {
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3743w, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("reportError can not be called in child process");
        } else if (!TextUtils.isEmpty(str)) {
            try {
                if (!this.f3449j || !this.f3453n) {
                    m11304a(this.f3442a);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put(UContent.f3483P, 2);
                jSONObject.put(UContent.f3484Q, str);
                jSONObject.put("__ii", this.f3447f.m11083c());
                Context context2 = this.f3442a;
                UMWorkDispatch.sendEvent(context2, CoreProtocolImpl.C0635a.f3788j, CoreProtocol.getInstance(context2), jSONObject);
            } catch (Throwable th) {
                if (MLog.DEBUG) {
                    MLog.m10360e(th);
                }
            }
        } else if (UMConfigure.isDebugLog()) {
            UMLog.m10994aq(UMLogAnalytics.f3744x, 0, "\\|");
        }
    }

    /* renamed from: b */
    public synchronized void m11281b(Object obj) {
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("updateNativePrePropertiesByCoreProtocol can not be called in child process");
            return;
        }
        SharedPreferences.Editor edit = PreferenceWrapper.getDefault(this.f3442a).edit();
        if (obj != null) {
            String str = (String) obj;
            if (edit != null && !TextUtils.isEmpty(str)) {
                edit.putString(f3431i, str).commit();
            }
        } else if (edit != null) {
            edit.remove(f3431i).commit();
        }
    }

    /* renamed from: b */
    private boolean m11279b(String str, Object obj) {
        int i;
        if (TextUtils.isEmpty(str)) {
            MLog.m10364e("key is " + str + ", please check key, illegal");
            return false;
        }
        try {
            i = str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            i = 0;
        }
        if (i > 128) {
            MLog.m10364e("key length is " + i + ", please check key, illegal");
            return false;
        } else if (obj instanceof String) {
            if (((String) obj).getBytes("UTF-8").length <= 256) {
                return true;
            }
            MLog.m10364e("value length is " + ((String) obj).getBytes("UTF-8").length + ", please check value, illegal");
            return false;
        } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float)) {
            return true;
        } else {
            MLog.m10364e("value is " + obj + ", please check value, type illegal");
            return false;
        }
    }

    /* renamed from: a */
    public void m11296a(Context context, Throwable th) {
        if (context == null || th == null) {
            UMLog.m10994aq(UMLogAnalytics.f3745y, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("reportError can not be called in child process");
            return;
        }
        try {
            if (!this.f3449j || !this.f3453n) {
                m11304a(this.f3442a);
            }
            m11301a(this.f3442a, DataHelper.convertExceptionToString(th));
        } catch (Exception e) {
            if (MLog.DEBUG) {
                MLog.m10360e(e);
            }
        }
    }

    /* renamed from: a */
    public void m11299a(Context context, String str, String str2, long j, int i) {
        if (context != null) {
            try {
                if (this.f3442a == null) {
                    this.f3442a = context.getApplicationContext();
                }
                if (!this.f3449j || !this.f3453n) {
                    m11304a(this.f3442a);
                }
                if (m11275c(str)) {
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                    return;
                }
                String str3 = "";
                if (this.f3450k == null) {
                    this.f3450k = new JSONObject();
                } else {
                    str3 = this.f3450k.toString();
                }
                EventTracker.m11110a(this.f3442a).m11108a(str, str2, j, i, str3);
            } catch (Throwable th) {
                if (MLog.DEBUG) {
                    MLog.m10360e(th);
                }
            }
        }
    }

    /* renamed from: a */
    public void m11297a(Context context, String str, Map<String, Object> map, long j) {
        try {
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.m10360e(th);
            }
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m10994aq(UMLogAnalytics.f3723c, 0, "\\|");
        } else if (Arrays.asList(UContent.f3497aC).contains(str)) {
            UMLog.m10994aq(UMLogAnalytics.f3722b, 0, "\\|");
        } else if (map.isEmpty()) {
            UMLog.m10994aq(UMLogAnalytics.f3724d, 0, "\\|");
        } else {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (Arrays.asList(UContent.f3497aC).contains(entry.getKey())) {
                    UMLog.m10994aq(UMLogAnalytics.f3725e, 0, "\\|");
                    return;
                }
            }
            m11282b(context, str, map, j);
        }
    }

    @Override // com.umeng.analytics.pro.OnAppCrashHandler
    /* renamed from: a */
    public void mo11095a(Throwable th) {
        try {
            if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                MLog.m10364e("onAppCrash can not be called in child process");
                return;
            }
            ViewPageTracker rVar = this.f3445d;
            if (rVar != null) {
                rVar.m11075b();
            }
            ActivityManualPageTracker iVar = this.f3446e;
            if (iVar != null) {
                iVar.m11075b();
            }
            AutoViewPageTracker jVar = this.f3448g;
            if (jVar != null) {
                jVar.m11179c();
            }
            Context context = this.f3442a;
            if (context != null) {
                SessionTracker qVar = this.f3447f;
                if (qVar != null) {
                    qVar.m11080c(context, Long.valueOf(System.currentTimeMillis()));
                }
                if (th != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put(UContent.f3483P, 1);
                    jSONObject.put(UContent.f3484Q, DataHelper.convertExceptionToString(th));
                    UMStoreManager.m11220a(this.f3442a).m11218a(this.f3447f.m11083c(), jSONObject.toString(), 1);
                }
                CoreProtocolImpl.m11175a(this.f3442a).m11157d();
                ViewPageTracker.m11077a(this.f3442a);
                AutoViewPageTracker.m11185a(this.f3442a);
                PreferenceWrapper.getDefault(this.f3442a).edit().commit();
            }
        } catch (Exception e) {
            if (MLog.DEBUG) {
                MLog.m10362e("Exception in onAppCrash", e);
            }
        }
    }

    /* renamed from: a */
    public void m11288a(String str, String str2) {
        try {
            if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
                MLog.m10364e("onProfileSignIn can not be called in child process");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(UContent.f3479L, str);
            jSONObject.put("uid", str2);
            jSONObject.put("ts", currentTimeMillis);
            Context context = this.f3442a;
            UMWorkDispatch.sendEvent(context, CoreProtocolImpl.C0635a.f3783e, CoreProtocol.getInstance(context), jSONObject);
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.m10362e(" Excepthon  in  onProfileSignIn", th);
            }
        }
    }

    /* renamed from: a */
    public void m11286a(boolean z) {
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("setCatchUncaughtExceptions can not be called in child process");
        } else if (!AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW) {
            AnalyticsConfig.CATCH_EXCEPTION = z;
        }
    }

    /* renamed from: a */
    public void m11287a(GL10 gl10) {
        String[] gpu = UMUtils.getGPU(gl10);
        if (gpu.length == 2) {
            AnalyticsConfig.GPU_VENDER = gpu[0];
            AnalyticsConfig.GPU_RENDERER = gpu[1];
        }
    }

    /* renamed from: a */
    public void m11293a(MobclickAgent.PageMode pageMode) {
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("setPageCollectionMode can not be called in child process");
        } else {
            AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION = pageMode;
        }
    }

    /* renamed from: a */
    public void m11306a(double d, double d2) {
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("setLocation can not be called in child process");
            return;
        }
        if (AnalyticsConfig.f3406a == null) {
            AnalyticsConfig.f3406a = new double[2];
        }
        double[] dArr = AnalyticsConfig.f3406a;
        dArr[0] = d;
        dArr[1] = d2;
    }

    /* renamed from: a */
    public void m11302a(Context context, MobclickAgent.EScenarioType eScenarioType) {
        if (context == null) {
            MLog.m10364e("unexpected null context in setScenarioType");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("setScenarioType can not be called in child process");
            return;
        }
        if (eScenarioType != null) {
            m11303a(this.f3442a, eScenarioType.toValue());
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
    }

    /* renamed from: a */
    public void m11305a(long j) {
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("setSessionContinueMillis can not be called in child process");
            return;
        }
        AnalyticsConfig.kContinueSessionMillis = j;
        SessionIdManager.m11068a().m11067a(AnalyticsConfig.kContinueSessionMillis);
    }

    /* renamed from: a */
    public synchronized void m11300a(Context context, String str, Object obj) {
        int i = 0;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3701af, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("registerSuperProperty can not be called in child process");
            return;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (!str.equals(f3441z) && !str.equals(f3426A) && !str.equals(f3427B) && !str.equals(f3428C) && !str.equals(f3429D)) {
                MLog.m10364e("property name is " + str + ", please check key, must be correct!");
                return;
            } else if (!(obj instanceof String) || HelperUtils.checkStrLen(obj.toString(), 256)) {
                try {
                    if (this.f3450k == null) {
                        this.f3450k = new JSONObject();
                    }
                    new JSONObject();
                    if (!obj.getClass().isArray()) {
                        if (!(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Short)) {
                            MLog.m10364e("please check value, illegal type!");
                            return;
                        }
                        this.f3450k.put(str, obj);
                    } else if (obj instanceof String[]) {
                        String[] strArr = (String[]) obj;
                        if (strArr.length > 10) {
                            MLog.m10364e("please check value, size is " + strArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray = new JSONArray();
                        while (i < strArr.length) {
                            if (strArr[i] != null && HelperUtils.checkStrLen(strArr[i], 256)) {
                                jSONArray.put(strArr[i]);
                                i++;
                            }
                            MLog.m10364e("please check value, length is " + strArr[i].length() + ", overlength 256!");
                            return;
                        }
                        this.f3450k.put(str, jSONArray);
                    } else if (obj instanceof long[]) {
                        long[] jArr = (long[]) obj;
                        if (jArr.length > 10) {
                            MLog.m10364e("please check value, size is " + jArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        while (i < jArr.length) {
                            jSONArray2.put(jArr[i]);
                            i++;
                        }
                        this.f3450k.put(str, jSONArray2);
                    } else if (obj instanceof int[]) {
                        int[] iArr = (int[]) obj;
                        if (iArr.length > 10) {
                            MLog.m10364e("please check value, size is " + iArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray3 = new JSONArray();
                        while (i < iArr.length) {
                            jSONArray3.put(iArr[i]);
                            i++;
                        }
                        this.f3450k.put(str, jSONArray3);
                    } else if (obj instanceof float[]) {
                        float[] fArr = (float[]) obj;
                        if (fArr.length > 10) {
                            MLog.m10364e("please check value, size is " + fArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray4 = new JSONArray();
                        while (i < fArr.length) {
                            jSONArray4.put(fArr[i]);
                            i++;
                        }
                        this.f3450k.put(str, jSONArray4);
                    } else if (obj instanceof double[]) {
                        double[] dArr = (double[]) obj;
                        if (dArr.length > 10) {
                            MLog.m10364e("please check value, size is " + dArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray5 = new JSONArray();
                        while (i < dArr.length) {
                            jSONArray5.put(dArr[i]);
                            i++;
                        }
                        this.f3450k.put(str, jSONArray5);
                    } else if (obj instanceof short[]) {
                        short[] sArr = (short[]) obj;
                        if (sArr.length > 10) {
                            MLog.m10364e("please check value, size is " + sArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray6 = new JSONArray();
                        while (i < sArr.length) {
                            jSONArray6.put((int) sArr[i]);
                            i++;
                        }
                        this.f3450k.put(str, jSONArray6);
                    } else {
                        MLog.m10364e("please check value, illegal type!");
                        return;
                    }
                } catch (Throwable unused) {
                }
                Context context2 = this.f3442a;
                UMWorkDispatch.sendEvent(context2, CoreProtocolImpl.C0635a.f3794p, CoreProtocol.getInstance(context2), this.f3450k.toString());
                return;
            } else {
                MLog.m10364e("property value is " + obj + ", please check value, lawless!");
                return;
            }
        }
        UMLog.m10994aq(UMLogAnalytics.f3702ag, 0, "\\|");
    }

    /* renamed from: a */
    private void m11289a(String str, Object obj) {
        try {
            if (this.f3450k == null) {
                this.f3450k = new JSONObject();
            }
            new JSONObject();
            int i = 0;
            if (obj.getClass().isArray()) {
                if (obj instanceof String[]) {
                    String[] strArr = (String[]) obj;
                    if (strArr.length <= 10) {
                        JSONArray jSONArray = new JSONArray();
                        while (i < strArr.length) {
                            if (strArr[i] != null && !HelperUtils.checkStrLen(strArr[i], 256)) {
                                jSONArray.put(strArr[i]);
                            }
                            i++;
                        }
                        this.f3450k.put(str, jSONArray);
                    }
                } else if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    JSONArray jSONArray2 = new JSONArray();
                    while (i < jArr.length) {
                        jSONArray2.put(jArr[i]);
                        i++;
                    }
                    this.f3450k.put(str, jSONArray2);
                } else if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    JSONArray jSONArray3 = new JSONArray();
                    while (i < iArr.length) {
                        jSONArray3.put(iArr[i]);
                        i++;
                    }
                    this.f3450k.put(str, jSONArray3);
                } else if (obj instanceof float[]) {
                    float[] fArr = (float[]) obj;
                    JSONArray jSONArray4 = new JSONArray();
                    while (i < fArr.length) {
                        jSONArray4.put(fArr[i]);
                        i++;
                    }
                    this.f3450k.put(str, jSONArray4);
                } else if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    JSONArray jSONArray5 = new JSONArray();
                    while (i < dArr.length) {
                        jSONArray5.put(dArr[i]);
                        i++;
                    }
                    this.f3450k.put(str, jSONArray5);
                } else if (obj instanceof short[]) {
                    short[] sArr = (short[]) obj;
                    JSONArray jSONArray6 = new JSONArray();
                    while (i < sArr.length) {
                        jSONArray6.put((int) sArr[i]);
                        i++;
                    }
                    this.f3450k.put(str, jSONArray6);
                }
            } else if (obj instanceof List) {
                List list = (List) obj;
                JSONArray jSONArray7 = new JSONArray();
                while (i < list.size()) {
                    Object obj2 = list.get(i);
                    if ((obj2 instanceof String) || (obj2 instanceof Long) || (obj2 instanceof Integer) || (obj2 instanceof Float) || (obj2 instanceof Double) || (obj2 instanceof Short)) {
                        jSONArray7.put(list.get(i));
                    }
                    i++;
                }
                this.f3450k.put(str, jSONArray7);
            } else if ((obj instanceof String) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short)) {
                this.f3450k.put(str, obj);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public synchronized void m11291a(Object obj) {
        Context context;
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("registerSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (!(obj == null || (context = this.f3442a) == null)) {
            String str = (String) obj;
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            if (edit != null && !TextUtils.isEmpty(str)) {
                edit.putString(f3430h, this.f3450k.toString()).commit();
            }
        }
    }

    /* renamed from: a */
    public synchronized void m11295a(Context context, List<String> list) {
        try {
        } catch (Throwable th) {
            MLog.m10360e(th);
        }
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3705aj, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("setFirstLaunchEvent can not be called in child process");
            return;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        EventTracker.m11110a(this.f3442a).m11103a(list);
    }

    /* renamed from: a */
    public synchronized void m11294a(Context context, JSONObject jSONObject) {
        String obj;
        Object obj2;
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3707al, 0, "\\|");
            return;
        }
        if (this.f3442a == null) {
            this.f3442a = context.getApplicationContext();
        }
        if (!UMGlobalContext.getInstance().isMainProcess(this.f3442a)) {
            MLog.m10364e("registerPreProperties can not be called in child process");
            return;
        }
        if (!this.f3449j || !this.f3453n) {
            m11304a(this.f3442a);
        }
        if (this.f3452m == null) {
            this.f3452m = new JSONObject();
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            UMLog.m10994aq(UMLogAnalytics.f3708am, 0, "\\|");
            return;
        }
        JSONObject jSONObject2 = null;
        try {
            jSONObject2 = new JSONObject(this.f3452m.toString());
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
                if (m11279b(obj, obj2)) {
                    jSONObject2.put(obj, obj2);
                    if (jSONObject2.length() > 10) {
                        MLog.m10364e("please check propertics, size overlength!");
                        return;
                    }
                    continue;
                } else {
                    return;
                }
            }
        }
        this.f3452m = jSONObject2;
        if (this.f3452m.length() > 0) {
            Context context2 = this.f3442a;
            UMWorkDispatch.sendEvent(context2, CoreProtocolImpl.C0635a.f3797s, CoreProtocol.getInstance(context2), this.f3452m.toString());
        }
    }
}
