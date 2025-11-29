package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.umeng.analytics.C6446b;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6548e;
import com.umeng.analytics.pro.C6568i;
import com.umeng.analytics.vshelper.AbstractC6616a;
import com.umeng.analytics.vshelper.C6617b;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.C6801b;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.l */
/* loaded from: classes.dex */
public class C6574l {

    /* renamed from: a */
    public static String f26695a;

    /* renamed from: b */
    boolean f26704b;

    /* renamed from: c */
    boolean f26705c;

    /* renamed from: f */
    AbstractC6616a f26706f;

    /* renamed from: g */
    Application.ActivityLifecycleCallbacks f26707g;

    /* renamed from: h */
    private final Map<String, Long> f26708h;

    /* renamed from: l */
    private boolean f26709l;

    /* renamed from: m */
    private int f26710m;

    /* renamed from: n */
    private int f26711n;

    /* renamed from: i */
    private static JSONArray f26698i = new JSONArray();

    /* renamed from: j */
    private static Object f26699j = new Object();

    /* renamed from: k */
    private static Application f26700k = null;

    /* renamed from: d */
    static String f26696d = null;

    /* renamed from: e */
    static int f26697e = -1;

    /* renamed from: o */
    private static boolean f26701o = true;

    /* renamed from: p */
    private static Object f26702p = new Object();

    /* renamed from: q */
    private static AbstractC6486ar f26703q = new C6617b();

    /* renamed from: com.umeng.analytics.pro.l$a */
    /* loaded from: classes.dex */
    public static class C6576a {

        /* renamed from: a */
        private static final C6574l f26713a = new C6574l();

        private C6576a() {
        }
    }

    private C6574l() {
        this.f26708h = new HashMap();
        this.f26709l = false;
        this.f26704b = false;
        this.f26705c = false;
        this.f26710m = 0;
        this.f26711n = 0;
        this.f26706f = PageNameMonitor.getInstance();
        this.f26707g = new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.analytics.pro.l.1
            {
                C6574l.this = this;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                C6574l.f26703q.mo3449a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (FieldManager.allow(C6801b.f28194F)) {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger enabled.");
                    synchronized (C6574l.f26702p) {
                        if (C6574l.f26701o) {
                            return;
                        }
                    }
                } else {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger disabled.");
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.MANUAL) {
                        return;
                    }
                    C6446b.m4084a().m4038i();
                    return;
                }
                C6574l.this.m3625c(activity);
                C6446b.m4084a().m4038i();
                C6574l.this.f26704b = false;
                C6574l.f26703q.mo3443d(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (FieldManager.allow(C6801b.f28194F)) {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger enabled.");
                    synchronized (C6574l.f26702p) {
                        if (C6574l.f26701o) {
                            boolean unused = C6574l.f26701o = false;
                        }
                    }
                } else {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger disabled.");
                }
                C6574l.this.m3637a(activity);
                C6574l.f26703q.mo3444c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                if (activity != null) {
                    if (C6574l.this.f26710m <= 0) {
                        if (C6574l.f26696d == null) {
                            C6574l.f26696d = UUID.randomUUID().toString();
                        }
                        if (C6574l.f26697e == -1) {
                            C6574l.f26697e = activity.isTaskRoot() ? 1 : 0;
                        }
                        if (C6574l.f26697e == 0 && UMUtils.isMainProgress(activity)) {
                            HashMap hashMap = new HashMap();
                            hashMap.put("activityName", activity.toString());
                            hashMap.put("pid", Integer.valueOf(Process.myPid()));
                            hashMap.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            C6446b m4084a = C6446b.m4084a();
                            if (m4084a != null) {
                                m4084a.m4074a((Context) activity, "$$_onUMengEnterForegroundInitError", (Map<String, Object>) hashMap);
                            }
                            C6574l.f26697e = -2;
                            if (UMConfigure.isDebugLog()) {
                                UMLog.mutlInfo(2, C6572j.f26669ar);
                            }
                        } else if (C6574l.f26697e == 1 || !UMUtils.isMainProgress(activity)) {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("pairUUID", C6574l.f26696d);
                            hashMap2.put("pid", Integer.valueOf(Process.myPid()));
                            hashMap2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            hashMap2.put("activityName", activity.toString());
                            if (C6446b.m4084a() != null) {
                                C6446b.m4084a().m4074a((Context) activity, "$$_onUMengEnterForeground", (Map<String, Object>) hashMap2);
                            }
                        }
                    }
                    if (C6574l.this.f26711n < 0) {
                        C6574l.m3619e(C6574l.this);
                    } else {
                        C6574l.m3617f(C6574l.this);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                MobclickAgent.PageMode pageMode = UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION;
                MobclickAgent.PageMode pageMode2 = MobclickAgent.PageMode.AUTO;
                if (activity != null) {
                    if (activity.isChangingConfigurations()) {
                        C6574l.m3634a(C6574l.this);
                        return;
                    }
                    C6574l.m3628b(C6574l.this);
                    if (C6574l.this.f26710m > 0) {
                        return;
                    }
                    if (C6574l.f26697e == 0 && UMUtils.isMainProgress(activity)) {
                        return;
                    }
                    int i = C6574l.f26697e;
                    if (i != 1 && (i != 0 || UMUtils.isMainProgress(activity))) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("pairUUID", C6574l.f26696d);
                    hashMap.put("reason", "Normal");
                    hashMap.put("pid", Integer.valueOf(Process.myPid()));
                    hashMap.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                    hashMap.put("activityName", activity.toString());
                    C6446b m4084a = C6446b.m4084a();
                    if (m4084a != null) {
                        m4084a.m4074a((Context) activity, "$$_onUMengEnterBackground", (Map<String, Object>) hashMap);
                    }
                    if (C6574l.f26696d == null) {
                        return;
                    }
                    C6574l.f26696d = null;
                }
            }
        };
        synchronized (this) {
            if (f26700k != null) {
                m3616g();
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ int m3634a(C6574l c6574l) {
        int i = c6574l.f26711n;
        c6574l.f26711n = i - 1;
        return i;
    }

    /* renamed from: a */
    public static synchronized C6574l m3636a(Context context) {
        C6574l c6574l;
        Application application;
        synchronized (C6574l.class) {
            if (f26700k == null && context != null) {
                if (context instanceof Activity) {
                    application = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    application = (Application) context;
                }
                f26700k = application;
            }
            c6574l = C6576a.f26713a;
        }
        return c6574l;
    }

    /* renamed from: a */
    public void m3637a(Activity activity) {
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.MANUAL) {
                return;
            }
            synchronized (f26702p) {
                C6446b.m4084a().m4040h();
            }
        } else if (activity == null) {
        } else {
            String str = activity.getPackageName() + "." + activity.getLocalClassName();
            this.f26706f.activityResume(str);
            if (!this.f26704b) {
                m3630b(activity);
                synchronized (f26702p) {
                    C6446b.m4084a().m4040h();
                }
                return;
            }
            this.f26704b = false;
            if (TextUtils.isEmpty(f26695a)) {
                f26695a = str;
            } else if (f26695a.equals(str)) {
            } else {
                m3630b(activity);
                synchronized (f26702p) {
                    C6446b.m4084a().m4040h();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m3635a(Context context, String str) {
        if (f26697e != 1 || !UMUtils.isMainProgress(context)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("pairUUID", f26696d);
        hashMap.put("reason", str);
        if (f26696d != null) {
            f26696d = null;
        }
        if (context == null) {
            return;
        }
        hashMap.put("pid", Integer.valueOf(Process.myPid()));
        hashMap.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(context) ? 1 : 0));
        hashMap.put("Context", context.toString());
        C6446b.m4084a().m4074a(context, "$$_onUMengEnterBackground", (Map<String, Object>) hashMap);
    }

    /* renamed from: b */
    static /* synthetic */ int m3628b(C6574l c6574l) {
        int i = c6574l.f26710m;
        c6574l.f26710m = i - 1;
        return i;
    }

    /* renamed from: b */
    private void m3630b(Activity activity) {
        f26695a = activity.getPackageName() + "." + activity.getLocalClassName();
        synchronized (this.f26708h) {
            this.f26708h.put(f26695a, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* renamed from: c */
    public void m3625c(Activity activity) {
        long j;
        long j2;
        try {
            synchronized (this.f26708h) {
                if (f26695a == null && activity != null) {
                    f26695a = activity.getPackageName() + "." + activity.getLocalClassName();
                }
                j = 0;
                if (TextUtils.isEmpty(f26695a) || !this.f26708h.containsKey(f26695a)) {
                    j2 = 0;
                } else {
                    long longValue = this.f26708h.get(f26695a).longValue();
                    this.f26708h.remove(f26695a);
                    j = System.currentTimeMillis() - longValue;
                    j2 = longValue;
                }
            }
            synchronized (f26699j) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C6547d.f26525v, f26695a);
                    jSONObject.put("duration", j);
                    jSONObject.put(C6547d.f26527x, j2);
                    jSONObject.put("type", 0);
                    f26698i.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: c */
    public static void m3624c(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f26699j) {
                    jSONArray = f26698i.toString();
                    f26698i = new JSONArray();
                }
                if (jSONArray.length() <= 0) {
                    return;
                }
                jSONObject.put(C6548e.C6558d.C6559a.f26575c, new JSONArray(jSONArray));
                C6568i.m3673a(context).m3667a(C6595u.m3516a().m3504c(), jSONObject, C6568i.EnumC6570a.AUTOPAGE);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    static /* synthetic */ int m3619e(C6574l c6574l) {
        int i = c6574l.f26711n;
        c6574l.f26711n = i + 1;
        return i;
    }

    /* renamed from: f */
    static /* synthetic */ int m3617f(C6574l c6574l) {
        int i = c6574l.f26710m;
        c6574l.f26710m = i + 1;
        return i;
    }

    /* renamed from: g */
    private void m3616g() {
        if (!this.f26709l) {
            this.f26709l = true;
            if (f26700k == null || Build.VERSION.SDK_INT < 14) {
                return;
            }
            f26700k.registerActivityLifecycleCallbacks(this.f26707g);
        }
    }

    /* renamed from: a */
    public boolean m3638a() {
        return this.f26709l;
    }

    /* renamed from: b */
    public void m3631b() {
        this.f26709l = false;
        if (f26700k != null) {
            if (Build.VERSION.SDK_INT >= 14) {
                f26700k.unregisterActivityLifecycleCallbacks(this.f26707g);
            }
            f26700k = null;
        }
    }

    /* renamed from: b */
    public void m3629b(Context context) {
        synchronized (f26702p) {
            if (!f26701o) {
                UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: firstResumeCall = false，直接返回。");
                return;
            }
            f26701o = false;
            Activity globleActivity = DeviceConfig.getGlobleActivity(context);
            if (globleActivity == null) {
                UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 无前台Activity，直接退出。");
                return;
            }
            String localClassName = globleActivity.getLocalClassName();
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 补救成功，前台Activity名：" + localClassName);
            m3637a(globleActivity);
        }
    }

    /* renamed from: c */
    public void m3626c() {
        m3625c((Activity) null);
        m3631b();
    }
}
