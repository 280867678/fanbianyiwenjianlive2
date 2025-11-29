package com.umeng.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.filter.EventBlackList;
import com.umeng.analytics.filter.EventWhiteList;
import com.umeng.analytics.pro.ActivityManualPageTracker;
import com.umeng.analytics.pro.AutoViewPageTracker;
import com.umeng.analytics.pro.CoreProtocolImpl;
import com.umeng.analytics.pro.CrashHandler;
import com.umeng.analytics.pro.ISysListener;
import com.umeng.analytics.pro.OnAppCrashHandler;
import com.umeng.analytics.pro.SessionTracker;
import com.umeng.analytics.pro.UMLogAnalytics;
import com.umeng.analytics.pro.UMStoreManager;
import com.umeng.analytics.pro.ViewPageTracker;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.b */
/* loaded from: classes2.dex */
public class InternalAgent implements OnAppCrashHandler {

    /* renamed from: a */
    public static String f34043a = "";

    /* renamed from: b */
    public static String f34044b = "";

    /* renamed from: c */
    public static boolean f34045c = m7370h();

    /* renamed from: d */
    public Context f34046d;

    /* renamed from: e */
    public ISysListener f34047e;

    /* renamed from: f */
    public CrashHandler f34048f;

    /* renamed from: g */
    public ViewPageTracker f34049g;

    /* renamed from: h */
    public ActivityManualPageTracker f34050h;

    /* renamed from: i */
    public SessionTracker f34051i;

    /* renamed from: j */
    public AutoViewPageTracker f34052j;

    /* renamed from: k */
    public boolean f34053k;

    /* renamed from: l */
    public volatile JSONObject f34054l;

    /* renamed from: m */
    public volatile JSONObject f34055m;

    /* renamed from: n */
    public volatile JSONObject f34056n;

    /* renamed from: o */
    public boolean f34057o;

    /* renamed from: p */
    public EventBlackList f34058p;

    /* renamed from: q */
    public EventWhiteList f34059q;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InternalAgent.java */
    /* renamed from: com.umeng.analytics.b$a */
    /* loaded from: classes2.dex */
    public static class C4947a {

        /* renamed from: a */
        public static final InternalAgent f34060a = new InternalAgent();
    }

    /* renamed from: a */
    public static InternalAgent m7383a() {
        return C4947a.f34060a;
    }

    /* renamed from: h */
    public static boolean m7370h() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.UMConfigure");
            if (cls != null) {
                if (cls.getMethod("getInitStatus", new Class[0]) != null) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: i */
    public static boolean m7369i() {
        Method method;
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.UMConfigure");
            if (cls == null || (method = cls.getMethod("getInitStatus", new Class[0])) == null) {
                return false;
            }
            return ((Boolean) method.invoke(cls, new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public JSONObject m7380b() {
        return this.f34054l;
    }

    /* renamed from: c */
    public JSONObject m7377c() {
        return this.f34056n;
    }

    /* renamed from: d */
    public final void m7374d(Context context) {
        try {
            if (context == null) {
                MLog.m6627b("unexpected null context in getNativeSuperProperties");
                return;
            }
            if (this.f34046d == null) {
                this.f34046d = context.getApplicationContext();
            }
            SharedPreferences a = PreferenceWrapper.m6519a(context);
            if (this.f34054l == null) {
                this.f34054l = new JSONObject();
            }
            if (this.f34055m == null) {
                this.f34055m = new JSONObject();
            }
            String string = a.getString("prepp_uapp", null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.f34056n = new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            if (this.f34056n == null) {
                this.f34056n = new JSONObject();
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: e */
    public void m7373e() {
        try {
            if (this.f34046d != null) {
                if (!UMGlobalContext.m6794b().m6793b(this.f34046d)) {
                    MLog.m6627b("onEndSessionInternal can not be called in child process");
                    return;
                }
                UMWorkDispatch.m7065a(this.f34046d, 4104, CoreProtocol.m7387a(this.f34046d), Long.valueOf(System.currentTimeMillis()));
                UMWorkDispatch.m7065a(this.f34046d, 4100, CoreProtocol.m7387a(this.f34046d), null);
                UMWorkDispatch.m7065a(this.f34046d, 4099, CoreProtocol.m7387a(this.f34046d), null);
                UMWorkDispatch.m7065a(this.f34046d, 4105, CoreProtocol.m7387a(this.f34046d), null);
            }
        } catch (Throwable unused) {
        }
        ISysListener xVar = this.f34047e;
        if (xVar != null) {
            xVar.m7182b();
        }
    }

    /* renamed from: f */
    public synchronized void m7372f() {
        if (!UMGlobalContext.m6794b().m6793b(this.f34046d)) {
            MLog.m6627b("unregisterSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (this.f34054l == null || this.f34046d == null) {
            this.f34054l = new JSONObject();
        } else {
            SharedPreferences.Editor edit = PreferenceWrapper.m6519a(this.f34046d).edit();
            edit.putString("sp_uapp", this.f34054l.toString());
            edit.commit();
        }
    }

    /* renamed from: g */
    public synchronized void m7371g() {
        try {
            if (this.f34046d != null) {
                if (!UMGlobalContext.m6794b().m6793b(this.f34046d)) {
                    MLog.m6627b("clearSuperPropertiesByCoreProtocol can not be called in child process");
                    return;
                }
                SharedPreferences.Editor edit = PreferenceWrapper.m6519a(this.f34046d).edit();
                edit.remove("sp_uapp");
                edit.commit();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public InternalAgent() {
        this.f34046d = null;
        this.f34048f = new CrashHandler();
        this.f34049g = new ViewPageTracker();
        this.f34050h = new ActivityManualPageTracker();
        this.f34051i = SessionTracker.m7229a();
        this.f34052j = null;
        this.f34053k = false;
        this.f34054l = null;
        this.f34055m = null;
        this.f34056n = null;
        this.f34057o = false;
        this.f34058p = null;
        this.f34059q = null;
        this.f34048f.m7247a(this);
    }

    /* renamed from: a */
    public void m7382a(Context context) {
        if (context != null) {
            try {
                if (this.f34046d == null) {
                    this.f34046d = context.getApplicationContext();
                }
                if (this.f34058p == null) {
                    this.f34058p = new EventBlackList("ekv_bl", "ekv_bl_ver");
                    this.f34058p.m7364a(this.f34046d);
                }
                if (this.f34059q == null) {
                    this.f34059q = new EventWhiteList("ekv_wl", "ekv_wl_ver");
                    this.f34059q.m7364a(this.f34046d);
                }
                if (UMGlobalContext.m6794b().m6793b(this.f34046d)) {
                    if (!this.f34053k) {
                        this.f34053k = true;
                        m7374d(this.f34046d);
                    }
                    if (Build.VERSION.SDK_INT > 13) {
                        synchronized (this) {
                            if (!this.f34057o) {
                                this.f34052j = new AutoViewPageTracker(context);
                                if (this.f34052j.m7306a()) {
                                    this.f34057o = true;
                                }
                            }
                        }
                    } else {
                        this.f34057o = true;
                    }
                    if (UMConfigure.m7137a()) {
                        UMLog.m7116a("统计SDK常见问题索引贴 详见链接 http://developer.umeng.com/docs/66650/cate/66650", 3, "", null, null);
                    }
                    UMWorkDispatch.m7064a(CoreProtocol.m7387a(this.f34046d));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public void m7379b(Context context) {
        if (context == null) {
            MLog.m6627b("unexpected null context in onResume");
        } else if (AnalyticsConfig.f34019e != MobclickAgent.PageMode.AUTO) {
            if (this.f34046d == null) {
                this.f34046d = context.getApplicationContext();
            }
            if (!UMGlobalContext.m6794b().m6793b(this.f34046d)) {
                MLog.m6627b("onResume can not be called in child process");
                return;
            }
            if (UMConfigure.m7137a() && !(context instanceof Activity)) {
                UMLog.m7117a(UMLogAnalytics.f34172o, 2, "\\|");
            }
            try {
                if (!this.f34053k || !this.f34057o) {
                    m7382a(context);
                }
                if (AnalyticsConfig.f34019e != MobclickAgent.PageMode.LEGACY_MANUAL) {
                    this.f34050h.m7211a(context.getClass().getName());
                }
                m7375d();
                if (UMConfigure.m7137a() && (context instanceof Activity)) {
                    f34043a = context.getClass().getName();
                }
            } catch (Throwable th) {
                MLog.m6630a("Exception occurred in Mobclick.onResume(). ", th);
            }
        }
    }

    /* renamed from: c */
    public void m7376c(Context context) {
        if (context == null) {
            UMLog.m7117a(UMLogAnalytics.f34174p, 0, "\\|");
        } else if (AnalyticsConfig.f34019e != MobclickAgent.PageMode.AUTO) {
            if (this.f34046d == null) {
                this.f34046d = context.getApplicationContext();
            }
            if (!UMGlobalContext.m6794b().m6793b(this.f34046d)) {
                MLog.m6627b("onPause can not be called in child process");
                return;
            }
            if (UMConfigure.m7137a() && !(context instanceof Activity)) {
                UMLog.m7117a(UMLogAnalytics.f34176q, 2, "\\|");
            }
            try {
                if (!this.f34053k || !this.f34057o) {
                    m7382a(context);
                }
                if (AnalyticsConfig.f34019e != MobclickAgent.PageMode.LEGACY_MANUAL) {
                    this.f34050h.m7209b(context.getClass().getName());
                }
                m7373e();
            } catch (Throwable th) {
                if (MLog.f34760a) {
                    MLog.m6630a("Exception occurred in Mobclick.onRause(). ", th);
                }
            }
            if (UMConfigure.m7137a() && (context instanceof Activity)) {
                f34044b = context.getClass().getName();
            }
        }
    }

    /* renamed from: d */
    public void m7375d() {
        try {
            if (this.f34046d != null) {
                if (!UMGlobalContext.m6794b().m6793b(this.f34046d)) {
                    MLog.m6627b("onStartSessionInternal can not be called in child process");
                    return;
                }
                if (UMConfigure.m7137a() && f34045c && !m7369i()) {
                    UMLog.m7116a("检测到进入页面生命周期时尚未完成SDK初始化，请检查是否未在Application.onCreate函数中执行SDK初始化函数。", 3, "", null, null);
                }
                long currentTimeMillis = System.currentTimeMillis();
                UMWorkDispatch.m7065a(this.f34046d, 4352, CoreProtocol.m7387a(this.f34046d), Long.valueOf(currentTimeMillis));
                UMWorkDispatch.m7065a(this.f34046d, 4103, CoreProtocol.m7387a(this.f34046d), Long.valueOf(currentTimeMillis));
            }
            if (this.f34047e != null) {
                this.f34047e.m7183a();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public synchronized void m7378b(Object obj) {
        if (!UMGlobalContext.m6794b().m6793b(this.f34046d)) {
            MLog.m6627b("updateNativePrePropertiesByCoreProtocol can not be called in child process");
            return;
        }
        SharedPreferences.Editor edit = PreferenceWrapper.m6519a(this.f34046d).edit();
        if (obj != null) {
            String str = (String) obj;
            if (edit != null && !TextUtils.isEmpty(str)) {
                edit.putString("prepp_uapp", str).commit();
            }
        } else if (edit != null) {
            edit.remove("prepp_uapp").commit();
        }
    }

    @Override // com.umeng.analytics.pro.OnAppCrashHandler
    /* renamed from: a */
    public void mo7230a(Throwable th) {
        try {
            if (!UMGlobalContext.m6794b().m6793b(this.f34046d)) {
                MLog.m6627b("onAppCrash can not be called in child process");
                return;
            }
            if (this.f34049g != null) {
                this.f34049g.m7210b();
            }
            if (this.f34050h != null) {
                this.f34050h.m7210b();
            }
            if (this.f34052j != null) {
                this.f34052j.m7298c();
            }
            if (this.f34046d != null) {
                if (this.f34051i != null) {
                    this.f34051i.m7215c(this.f34046d, Long.valueOf(System.currentTimeMillis()));
                }
                if (th != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put("error_source", 1);
                    jSONObject.put("context", DataHelper.m6697a(th));
                    UMStoreManager.m7337a(this.f34046d).m7335a(this.f34051i.m7218c(), jSONObject.toString(), 1);
                }
                CoreProtocolImpl.m7294a(this.f34046d).m7276d();
                ViewPageTracker.m7212a(this.f34046d);
                AutoViewPageTracker.m7304a(this.f34046d);
                PreferenceWrapper.m6519a(this.f34046d).edit().commit();
            }
        } catch (Exception e) {
            if (MLog.f34760a) {
                MLog.m6630a("Exception in onAppCrash", e);
            }
        }
    }

    /* renamed from: a */
    public synchronized void m7381a(Object obj) {
        if (!UMGlobalContext.m6794b().m6793b(this.f34046d)) {
            MLog.m6627b("registerSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (!(obj == null || this.f34046d == null)) {
            String str = (String) obj;
            SharedPreferences.Editor edit = PreferenceWrapper.m6519a(this.f34046d).edit();
            if (edit != null && !TextUtils.isEmpty(str)) {
                edit.putString("sp_uapp", this.f34054l.toString()).commit();
            }
        }
    }
}
