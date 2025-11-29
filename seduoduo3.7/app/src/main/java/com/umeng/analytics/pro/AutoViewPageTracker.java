package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.InternalAgent;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.UMStoreManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.j */
/* loaded from: classes2.dex */
public class AutoViewPageTracker {

    /* renamed from: a */
    public static String f34196a;

    /* renamed from: b */
    public static JSONArray f34197b = new JSONArray();

    /* renamed from: c */
    public static Object f34198c = new Object();

    /* renamed from: e */
    public Application f34200e;

    /* renamed from: d */
    public final Map<String, Long> f34199d = new HashMap();

    /* renamed from: f */
    public boolean f34201f = false;

    /* renamed from: g */
    public boolean f34202g = false;

    /* renamed from: h */
    public Application.ActivityLifecycleCallbacks f34203h = new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.analytics.pro.j.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (AnalyticsConfig.f34019e == MobclickAgent.PageMode.AUTO) {
                AutoViewPageTracker.this.m7301b(activity);
                InternalAgent.m7383a().m7373e();
                AutoViewPageTracker.this.f34202g = false;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (AnalyticsConfig.f34019e == MobclickAgent.PageMode.AUTO && activity != null) {
                AutoViewPageTracker jVar = AutoViewPageTracker.this;
                if (jVar.f34202g) {
                    jVar.f34202g = false;
                    if (!TextUtils.isEmpty(AutoViewPageTracker.f34196a)) {
                        String str = AutoViewPageTracker.f34196a;
                        if (!str.equals(activity.getPackageName() + "." + activity.getLocalClassName())) {
                            AutoViewPageTracker.this.m7305a(activity);
                            InternalAgent.m7383a().m7375d();
                            return;
                        }
                        return;
                    }
                    AutoViewPageTracker.f34196a = activity.getPackageName() + "." + activity.getLocalClassName();
                    return;
                }
                jVar.m7305a(activity);
                InternalAgent.m7383a().m7375d();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (AnalyticsConfig.f34019e != MobclickAgent.PageMode.AUTO) {
            }
        }
    };

    public AutoViewPageTracker(Context context) {
        this.f34200e = null;
        synchronized (this) {
            if (this.f34200e == null && context != null) {
                if (context instanceof Activity) {
                    this.f34200e = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    this.f34200e = (Application) context;
                }
                if (this.f34200e != null) {
                    m7300b(context);
                }
            }
        }
    }

    /* renamed from: c */
    public void m7298c() {
        m7301b((Activity) null);
        m7302b();
    }

    /* renamed from: a */
    public boolean m7306a() {
        return this.f34201f;
    }

    /* renamed from: b */
    public final void m7300b(Context context) {
        if (!this.f34201f) {
            this.f34201f = true;
            Application application = this.f34200e;
            if (application != null && Build.VERSION.SDK_INT >= 14) {
                application.registerActivityLifecycleCallbacks(this.f34203h);
            }
        }
    }

    /* renamed from: a */
    public static void m7304a(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f34198c) {
                    jSONArray = f34197b.toString();
                    f34197b = new JSONArray();
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("__b", new JSONArray(jSONArray));
                    UMStoreManager.m7337a(context).m7332a(SessionTracker.m7229a().m7218c(), jSONObject, UMStoreManager.EnumC4966a.AUTOPAGE);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public void m7302b() {
        this.f34201f = false;
        Application application = this.f34200e;
        if (application != null) {
            if (Build.VERSION.SDK_INT >= 14) {
                application.unregisterActivityLifecycleCallbacks(this.f34203h);
            }
            this.f34200e = null;
        }
    }

    /* renamed from: b */
    public final void m7301b(Activity activity) {
        long j;
        long j2;
        try {
            synchronized (this.f34199d) {
                if (f34196a == null && activity != null) {
                    f34196a = activity.getPackageName() + "." + activity.getLocalClassName();
                }
                j = 0;
                if (TextUtils.isEmpty(f34196a) || !this.f34199d.containsKey(f34196a)) {
                    j2 = 0;
                } else {
                    long longValue = this.f34199d.get(f34196a).longValue();
                    j = System.currentTimeMillis() - longValue;
                    this.f34199d.remove(f34196a);
                    j2 = longValue;
                }
            }
            synchronized (f34198c) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("page_name", f34196a);
                    jSONObject.put("duration", j);
                    jSONObject.put("page_start", j2);
                    jSONObject.put("type", 0);
                    f34197b.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public final void m7305a(Activity activity) {
        f34196a = activity.getPackageName() + "." + activity.getLocalClassName();
        synchronized (this.f34199d) {
            this.f34199d.put(f34196a, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
