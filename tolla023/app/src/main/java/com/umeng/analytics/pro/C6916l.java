package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.umeng.analytics.C6788b;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6890e;
import com.umeng.analytics.pro.C6910i;
import com.umeng.analytics.vshelper.AbstractC6958a;
import com.umeng.analytics.vshelper.C6959b;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.C7143b;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.l */
/* loaded from: classes2.dex */
public class C6916l {

    /* renamed from: a */
    public static String f27453a;

    /* renamed from: b */
    boolean f27462b;

    /* renamed from: c */
    boolean f27463c;

    /* renamed from: f */
    AbstractC6958a f27464f;

    /* renamed from: g */
    Application.ActivityLifecycleCallbacks f27465g;

    /* renamed from: h */
    private final Map<String, Long> f27466h;

    /* renamed from: l */
    private boolean f27467l;

    /* renamed from: m */
    private int f27468m;

    /* renamed from: n */
    private int f27469n;

    /* renamed from: i */
    private static JSONArray f27456i = new JSONArray();

    /* renamed from: j */
    private static Object f27457j = new Object();

    /* renamed from: k */
    private static Application f27458k = null;

    /* renamed from: d */
    static String f27454d = null;

    /* renamed from: e */
    static int f27455e = -1;

    /* renamed from: o */
    private static boolean f27459o = true;

    /* renamed from: p */
    private static Object f27460p = new Object();

    /* renamed from: q */
    private static AbstractC6828ar f27461q = new C6959b();

    /* renamed from: com.umeng.analytics.pro.l$a */
    /* loaded from: classes2.dex */
    public static class C6918a {

        /* renamed from: a */
        private static final C6916l f27471a = new C6916l();

        private C6918a() {
        }
    }

    private C6916l() {
        this.f27466h = new HashMap();
        this.f27467l = false;
        this.f27462b = false;
        this.f27463c = false;
        this.f27468m = 0;
        this.f27469n = 0;
        this.f27464f = PageNameMonitor.getInstance();
        this.f27465g = new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.analytics.pro.l.1
            {
                C6916l.this = this;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                C6916l.f27461q.mo3578a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (FieldManager.allow(C7143b.f28952F)) {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger enabled.");
                    synchronized (C6916l.f27460p) {
                        if (C6916l.f27459o) {
                            return;
                        }
                    }
                } else {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger disabled.");
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.MANUAL) {
                        return;
                    }
                    C6788b.m4213a().m4167i();
                    return;
                }
                C6916l.this.m3754c(activity);
                C6788b.m4213a().m4167i();
                C6916l.this.f27462b = false;
                C6916l.f27461q.mo3572d(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (FieldManager.allow(C7143b.f28952F)) {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger enabled.");
                    synchronized (C6916l.f27460p) {
                        if (C6916l.f27459o) {
                            boolean unused = C6916l.f27459o = false;
                        }
                    }
                } else {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger disabled.");
                }
                C6916l.this.m3766a(activity);
                C6916l.f27461q.mo3573c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                if (activity != null) {
                    if (C6916l.this.f27468m <= 0) {
                        if (C6916l.f27454d == null) {
                            C6916l.f27454d = UUID.randomUUID().toString();
                        }
                        if (C6916l.f27455e == -1) {
                            C6916l.f27455e = activity.isTaskRoot() ? 1 : 0;
                        }
                        if (C6916l.f27455e == 0 && UMUtils.isMainProgress(activity)) {
                            HashMap hashMap = new HashMap();
                            hashMap.put("activityName", activity.toString());
                            hashMap.put("pid", Integer.valueOf(Process.myPid()));
                            hashMap.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            C6788b m4213a = C6788b.m4213a();
                            if (m4213a != null) {
                                m4213a.m4203a((Context) activity, "$$_onUMengEnterForegroundInitError", (Map<String, Object>) hashMap);
                            }
                            C6916l.f27455e = -2;
                            if (UMConfigure.isDebugLog()) {
                                UMLog.mutlInfo(2, C6914j.f27427ar);
                            }
                        } else if (C6916l.f27455e == 1 || !UMUtils.isMainProgress(activity)) {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("pairUUID", C6916l.f27454d);
                            hashMap2.put("pid", Integer.valueOf(Process.myPid()));
                            hashMap2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            hashMap2.put("activityName", activity.toString());
                            if (C6788b.m4213a() != null) {
                                C6788b.m4213a().m4203a((Context) activity, "$$_onUMengEnterForeground", (Map<String, Object>) hashMap2);
                            }
                        }
                    }
                    if (C6916l.this.f27469n < 0) {
                        C6916l.m3748e(C6916l.this);
                    } else {
                        C6916l.m3746f(C6916l.this);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                MobclickAgent.PageMode pageMode = UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION;
                MobclickAgent.PageMode pageMode2 = MobclickAgent.PageMode.AUTO;
                if (activity != null) {
                    if (activity.isChangingConfigurations()) {
                        C6916l.m3763a(C6916l.this);
                        return;
                    }
                    C6916l.m3757b(C6916l.this);
                    if (C6916l.this.f27468m > 0) {
                        return;
                    }
                    if (C6916l.f27455e == 0 && UMUtils.isMainProgress(activity)) {
                        return;
                    }
                    int i = C6916l.f27455e;
                    if (i != 1 && (i != 0 || UMUtils.isMainProgress(activity))) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("pairUUID", C6916l.f27454d);
                    hashMap.put("reason", "Normal");
                    hashMap.put("pid", Integer.valueOf(Process.myPid()));
                    hashMap.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                    hashMap.put("activityName", activity.toString());
                    C6788b m4213a = C6788b.m4213a();
                    if (m4213a != null) {
                        m4213a.m4203a((Context) activity, "$$_onUMengEnterBackground", (Map<String, Object>) hashMap);
                    }
                    if (C6916l.f27454d == null) {
                        return;
                    }
                    C6916l.f27454d = null;
                }
            }
        };
        synchronized (this) {
            if (f27458k != null) {
                m3745g();
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ int m3763a(C6916l c6916l) {
        int i = c6916l.f27469n;
        c6916l.f27469n = i - 1;
        return i;
    }

    /* renamed from: a */
    public static synchronized C6916l m3765a(Context context) {
        C6916l c6916l;
        Application application;
        synchronized (C6916l.class) {
            if (f27458k == null && context != null) {
                if (context instanceof Activity) {
                    application = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    application = (Application) context;
                }
                f27458k = application;
            }
            c6916l = C6918a.f27471a;
        }
        return c6916l;
    }

    /* renamed from: a */
    public void m3766a(Activity activity) {
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.MANUAL) {
                return;
            }
            synchronized (f27460p) {
                C6788b.m4213a().m4169h();
            }
        } else if (activity == null) {
        } else {
            String str = activity.getPackageName() + "." + activity.getLocalClassName();
            this.f27464f.activityResume(str);
            if (!this.f27462b) {
                m3759b(activity);
                synchronized (f27460p) {
                    C6788b.m4213a().m4169h();
                }
                return;
            }
            this.f27462b = false;
            if (TextUtils.isEmpty(f27453a)) {
                f27453a = str;
            } else if (f27453a.equals(str)) {
            } else {
                m3759b(activity);
                synchronized (f27460p) {
                    C6788b.m4213a().m4169h();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m3764a(Context context, String str) {
        if (f27455e != 1 || !UMUtils.isMainProgress(context)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("pairUUID", f27454d);
        hashMap.put("reason", str);
        if (f27454d != null) {
            f27454d = null;
        }
        if (context == null) {
            return;
        }
        hashMap.put("pid", Integer.valueOf(Process.myPid()));
        hashMap.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(context) ? 1 : 0));
        hashMap.put("Context", context.toString());
        C6788b.m4213a().m4203a(context, "$$_onUMengEnterBackground", (Map<String, Object>) hashMap);
    }

    /* renamed from: b */
    static /* synthetic */ int m3757b(C6916l c6916l) {
        int i = c6916l.f27468m;
        c6916l.f27468m = i - 1;
        return i;
    }

    /* renamed from: b */
    private void m3759b(Activity activity) {
        f27453a = activity.getPackageName() + "." + activity.getLocalClassName();
        synchronized (this.f27466h) {
            this.f27466h.put(f27453a, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* renamed from: c */
    public void m3754c(Activity activity) {
        long j;
        long j2;
        try {
            synchronized (this.f27466h) {
                if (f27453a == null && activity != null) {
                    f27453a = activity.getPackageName() + "." + activity.getLocalClassName();
                }
                j = 0;
                if (TextUtils.isEmpty(f27453a) || !this.f27466h.containsKey(f27453a)) {
                    j2 = 0;
                } else {
                    long longValue = this.f27466h.get(f27453a).longValue();
                    this.f27466h.remove(f27453a);
                    j = System.currentTimeMillis() - longValue;
                    j2 = longValue;
                }
            }
            synchronized (f27457j) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C6889d.f27283v, f27453a);
                    jSONObject.put("duration", j);
                    jSONObject.put(C6889d.f27285x, j2);
                    jSONObject.put("type", 0);
                    f27456i.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: c */
    public static void m3753c(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f27457j) {
                    jSONArray = f27456i.toString();
                    f27456i = new JSONArray();
                }
                if (jSONArray.length() <= 0) {
                    return;
                }
                jSONObject.put(C6890e.C6900d.C6901a.f27333c, new JSONArray(jSONArray));
                C6910i.m3802a(context).m3796a(C6937u.m3645a().m3633c(), jSONObject, C6910i.EnumC6912a.AUTOPAGE);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    static /* synthetic */ int m3748e(C6916l c6916l) {
        int i = c6916l.f27469n;
        c6916l.f27469n = i + 1;
        return i;
    }

    /* renamed from: f */
    static /* synthetic */ int m3746f(C6916l c6916l) {
        int i = c6916l.f27468m;
        c6916l.f27468m = i + 1;
        return i;
    }

    /* renamed from: g */
    private void m3745g() {
        if (!this.f27467l) {
            this.f27467l = true;
            if (f27458k == null || Build.VERSION.SDK_INT < 14) {
                return;
            }
            f27458k.registerActivityLifecycleCallbacks(this.f27465g);
        }
    }

    /* renamed from: a */
    public boolean m3767a() {
        return this.f27467l;
    }

    /* renamed from: b */
    public void m3760b() {
        this.f27467l = false;
        if (f27458k != null) {
            if (Build.VERSION.SDK_INT >= 14) {
                f27458k.unregisterActivityLifecycleCallbacks(this.f27465g);
            }
            f27458k = null;
        }
    }

    /* renamed from: b */
    public void m3758b(Context context) {
        synchronized (f27460p) {
            if (!f27459o) {
                UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: firstResumeCall = false，直接返回。");
                return;
            }
            f27459o = false;
            Activity globleActivity = DeviceConfig.getGlobleActivity(context);
            if (globleActivity == null) {
                UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 无前台Activity，直接退出。");
                return;
            }
            String localClassName = globleActivity.getLocalClassName();
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 补救成功，前台Activity名：" + localClassName);
            m3766a(globleActivity);
        }
    }

    /* renamed from: c */
    public void m3755c() {
        m3754c((Activity) null);
        m3760b();
    }
}
