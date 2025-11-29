package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.InternalAgent;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.UMDBConfig;
import com.umeng.analytics.pro.UMStoreManager;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.j */
/* loaded from: classes.dex */
public class AutoViewPageTracker {

    /* renamed from: a */
    public static String f3747a;

    /* renamed from: e */
    private static JSONArray f3748e = new JSONArray();

    /* renamed from: f */
    private static Object f3749f = new Object();

    /* renamed from: g */
    private Application f3753g;

    /* renamed from: d */
    private final Map<String, Long> f3752d = new HashMap();

    /* renamed from: h */
    private boolean f3754h = false;

    /* renamed from: b */
    public boolean f3750b = false;

    /* renamed from: c */
    public Application.ActivityLifecycleCallbacks f3751c = new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.analytics.pro.j.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                AutoViewPageTracker.this.m11182b(activity);
                InternalAgent.m11307a().m11261i();
                AutoViewPageTracker.this.f3750b = false;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO && activity != null) {
                AutoViewPageTracker jVar = AutoViewPageTracker.this;
                if (jVar.f3750b) {
                    jVar.f3750b = false;
                    if (!TextUtils.isEmpty(AutoViewPageTracker.f3747a)) {
                        String str = AutoViewPageTracker.f3747a;
                        if (!str.equals(activity.getPackageName() + "." + activity.getLocalClassName())) {
                            AutoViewPageTracker.this.m11186a(activity);
                            InternalAgent.m11307a().m11263h();
                            return;
                        }
                        return;
                    }
                    AutoViewPageTracker.f3747a = activity.getPackageName() + "." + activity.getLocalClassName();
                    return;
                }
                jVar.m11186a(activity);
                InternalAgent.m11307a().m11263h();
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
            if (AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            }
        }
    };

    public AutoViewPageTracker(Context context) {
        this.f3753g = null;
        synchronized (this) {
            if (this.f3753g == null && context != null) {
                if (context instanceof Activity) {
                    this.f3753g = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    this.f3753g = (Application) context;
                }
                if (this.f3753g != null) {
                    m11181b(context);
                }
            }
        }
    }

    /* renamed from: c */
    public void m11179c() {
        m11182b((Activity) null);
        m11183b();
    }

    /* renamed from: b */
    private void m11181b(Context context) {
        if (!this.f3754h) {
            this.f3754h = true;
            Application application = this.f3753g;
            if (application != null) {
                application.registerActivityLifecycleCallbacks(this.f3751c);
            }
        }
    }

    /* renamed from: a */
    public boolean m11187a() {
        return this.f3754h;
    }

    /* renamed from: a */
    public static void m11185a(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f3749f) {
                    jSONArray = f3748e.toString();
                    f3748e = new JSONArray();
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put(UMDBConfig.C0622d.C0623a.f3596c, new JSONArray(jSONArray));
                    UMStoreManager.m11220a(context).m11215a(SessionTracker.m11094a().m11083c(), jSONObject, UMStoreManager.EnumC0631a.AUTOPAGE);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public void m11183b() {
        this.f3754h = false;
        Application application = this.f3753g;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.f3751c);
            this.f3753g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11182b(Activity activity) {
        long j;
        long j2;
        try {
            synchronized (this.f3752d) {
                if (f3747a == null && activity != null) {
                    f3747a = activity.getPackageName() + "." + activity.getLocalClassName();
                }
                j = 0;
                if (TextUtils.isEmpty(f3747a) || !this.f3752d.containsKey(f3747a)) {
                    j2 = 0;
                } else {
                    long longValue = this.f3752d.get(f3747a).longValue();
                    j = System.currentTimeMillis() - longValue;
                    this.f3752d.remove(f3747a);
                    j2 = longValue;
                }
            }
            synchronized (f3749f) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(UContent.f3545u, f3747a);
                    jSONObject.put("duration", j);
                    jSONObject.put(UContent.f3547w, j2);
                    jSONObject.put("type", 0);
                    f3748e.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11186a(Activity activity) {
        f3747a = activity.getPackageName() + "." + activity.getLocalClassName();
        synchronized (this.f3752d) {
            this.f3752d.put(f3747a, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
