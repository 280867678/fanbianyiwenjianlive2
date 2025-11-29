package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.umeng.analytics.C6419b;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6521e;
import com.umeng.analytics.pro.C6541i;
import com.umeng.analytics.vshelper.AbstractC6589a;
import com.umeng.analytics.vshelper.C6590b;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.C6774b;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.l */
/* loaded from: classes.dex */
public class C6547l {

    /* renamed from: a */
    public static String f24534a;

    /* renamed from: b */
    boolean f24543b;

    /* renamed from: c */
    boolean f24544c;

    /* renamed from: f */
    AbstractC6589a f24545f;

    /* renamed from: g */
    Application.ActivityLifecycleCallbacks f24546g;

    /* renamed from: h */
    private final Map<String, Long> f24547h;

    /* renamed from: l */
    private boolean f24548l;

    /* renamed from: m */
    private int f24549m;

    /* renamed from: n */
    private int f24550n;

    /* renamed from: i */
    private static JSONArray f24537i = new JSONArray();

    /* renamed from: j */
    private static Object f24538j = new Object();

    /* renamed from: k */
    private static Application f24539k = null;

    /* renamed from: d */
    static String f24535d = null;

    /* renamed from: e */
    static int f24536e = -1;

    /* renamed from: o */
    private static boolean f24540o = true;

    /* renamed from: p */
    private static Object f24541p = new Object();

    /* renamed from: q */
    private static AbstractC6459ar f24542q = new C6590b();

    /* renamed from: com.umeng.analytics.pro.l$a */
    /* loaded from: classes.dex */
    public static class C6549a {

        /* renamed from: a */
        private static final C6547l f24552a = new C6547l();

        private C6549a() {
        }
    }

    private C6547l() {
        this.f24547h = new HashMap();
        this.f24548l = false;
        this.f24543b = false;
        this.f24544c = false;
        this.f24549m = 0;
        this.f24550n = 0;
        this.f24545f = PageNameMonitor.getInstance();
        this.f24546g = new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.analytics.pro.l.1
            {
                C6547l.this = this;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                C6547l.f24542q.mo23608a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (FieldManager.allow(C6774b.f25345F)) {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger enabled.");
                    synchronized (C6547l.f24541p) {
                        if (C6547l.f24540o) {
                            return;
                        }
                    }
                } else {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger disabled.");
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.MANUAL) {
                        return;
                    }
                    C6419b.m28020a().mo23481i();
                    return;
                }
                C6547l.this.m28629c(activity);
                C6419b.m28020a().mo23481i();
                C6547l.this.f24543b = false;
                C6547l.f24542q.mo23614d(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (FieldManager.allow(C6774b.f25345F)) {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger enabled.");
                    synchronized (C6547l.f24541p) {
                        if (C6547l.f24540o) {
                            boolean unused = C6547l.f24540o = false;
                        }
                    }
                } else {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger disabled.");
                }
                C6547l.this.m28621a(activity);
                C6547l.f24542q.mo23613c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                if (activity != null) {
                    if (C6547l.this.f24549m <= 0) {
                        if (C6547l.f24535d == null) {
                            C6547l.f24535d = UUID.randomUUID().toString();
                        }
                        if (C6547l.f24536e == -1) {
                            C6547l.f24536e = activity.isTaskRoot() ? 1 : 0;
                        }
                        if (C6547l.f24536e == 0 && UMUtils.isMainProgress(activity)) {
                            HashMap hashMap = new HashMap();
                            hashMap.put("activityName", activity.toString());
                            hashMap.put("pid", Integer.valueOf(Process.myPid()));
                            hashMap.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            C6419b m28020a = C6419b.m28020a();
                            if (m28020a != null) {
                                m28020a.mo23448a((Context) activity, "$$_onUMengEnterForegroundInitError", (Map<String, Object>) hashMap);
                            }
                            C6547l.f24536e = -2;
                            if (UMConfigure.isDebugLog()) {
                                UMLog.mutlInfo(2, C6545j.f24508ar);
                            }
                        } else if (C6547l.f24536e == 1 || !UMUtils.isMainProgress(activity)) {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("pairUUID", C6547l.f24535d);
                            hashMap2.put("pid", Integer.valueOf(Process.myPid()));
                            hashMap2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            hashMap2.put("activityName", activity.toString());
                            if (C6419b.m28020a() != null) {
                                C6419b.m28020a().mo23448a((Context) activity, "$$_onUMengEnterForeground", (Map<String, Object>) hashMap2);
                            }
                        }
                    }
                    if (C6547l.this.f24550n < 0) {
                        C6547l.m28633e(C6547l.this);
                    } else {
                        C6547l.m28635f(C6547l.this);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                MobclickAgent.PageMode pageMode = UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION;
                MobclickAgent.PageMode pageMode2 = MobclickAgent.PageMode.AUTO;
                if (activity != null) {
                    if (activity.isChangingConfigurations()) {
                        C6547l.m28619a(C6547l.this);
                        return;
                    }
                    C6547l.m28625b(C6547l.this);
                    if (C6547l.this.f24549m > 0) {
                        return;
                    }
                    if (C6547l.f24536e == 0 && UMUtils.isMainProgress(activity)) {
                        return;
                    }
                    int i = C6547l.f24536e;
                    if (i != 1 && (i != 0 || UMUtils.isMainProgress(activity))) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("pairUUID", C6547l.f24535d);
                    hashMap.put("reason", "Normal");
                    hashMap.put("pid", Integer.valueOf(Process.myPid()));
                    hashMap.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                    hashMap.put("activityName", activity.toString());
                    C6419b m28020a = C6419b.m28020a();
                    if (m28020a != null) {
                        m28020a.mo23448a((Context) activity, "$$_onUMengEnterBackground", (Map<String, Object>) hashMap);
                    }
                    if (C6547l.f24535d == null) {
                        return;
                    }
                    C6547l.f24535d = null;
                }
            }
        };
        synchronized (this) {
            if (f24539k != null) {
                m28637g();
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ int m28619a(C6547l c6547l) {
        int i = c6547l.f24550n;
        c6547l.f24550n = i - 1;
        return i;
    }

    /* renamed from: a */
    public static synchronized C6547l m28620a(Context context) {
        C6547l c6547l;
        Application application;
        synchronized (C6547l.class) {
            if (f24539k == null && context != null) {
                if (context instanceof Activity) {
                    application = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    application = (Application) context;
                }
                f24539k = application;
            }
            c6547l = C6549a.f24552a;
        }
        return c6547l;
    }

    /* renamed from: a */
    public void m28621a(Activity activity) {
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.MANUAL) {
                return;
            }
            synchronized (f24541p) {
                C6419b.m28020a().mo23480h();
            }
        } else if (activity == null) {
        } else {
            String str = activity.getPackageName() + "." + activity.getLocalClassName();
            this.f24545f.activityResume(str);
            if (!this.f24543b) {
                m28626b(activity);
                synchronized (f24541p) {
                    C6419b.m28020a().mo23480h();
                }
                return;
            }
            this.f24543b = false;
            if (TextUtils.isEmpty(f24534a)) {
                f24534a = str;
            } else if (f24534a.equals(str)) {
            } else {
                m28626b(activity);
                synchronized (f24541p) {
                    C6419b.m28020a().mo23480h();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m28622a(Context context, String str) {
        if (f24536e != 1 || !UMUtils.isMainProgress(context)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("pairUUID", f24535d);
        hashMap.put("reason", str);
        if (f24535d != null) {
            f24535d = null;
        }
        if (context == null) {
            return;
        }
        hashMap.put("pid", Integer.valueOf(Process.myPid()));
        hashMap.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(context) ? 1 : 0));
        hashMap.put("Context", context.toString());
        C6419b.m28020a().mo23448a(context, "$$_onUMengEnterBackground", (Map<String, Object>) hashMap);
    }

    /* renamed from: b */
    static /* synthetic */ int m28625b(C6547l c6547l) {
        int i = c6547l.f24549m;
        c6547l.f24549m = i - 1;
        return i;
    }

    /* renamed from: b */
    private void m28626b(Activity activity) {
        f24534a = activity.getPackageName() + "." + activity.getLocalClassName();
        synchronized (this.f24547h) {
            this.f24547h.put(f24534a, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* renamed from: c */
    public void m28629c(Activity activity) {
        long j;
        long j2;
        try {
            synchronized (this.f24547h) {
                if (f24534a == null && activity != null) {
                    f24534a = activity.getPackageName() + "." + activity.getLocalClassName();
                }
                j = 0;
                if (TextUtils.isEmpty(f24534a) || !this.f24547h.containsKey(f24534a)) {
                    j2 = 0;
                } else {
                    long longValue = this.f24547h.get(f24534a).longValue();
                    this.f24547h.remove(f24534a);
                    j = System.currentTimeMillis() - longValue;
                    j2 = longValue;
                }
            }
            synchronized (f24538j) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C6520d.f24364v, f24534a);
                    jSONObject.put("duration", j);
                    jSONObject.put(C6520d.f24366x, j2);
                    jSONObject.put("type", 0);
                    f24537i.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: c */
    public static void m28630c(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f24538j) {
                    jSONArray = f24537i.toString();
                    f24537i = new JSONArray();
                }
                if (jSONArray.length() <= 0) {
                    return;
                }
                jSONObject.put(C6521e.C6531d.C6532a.f24414c, new JSONArray(jSONArray));
                C6541i.m28583a(context).mo23769a(C6568u.m28742a().mo23850c(), jSONObject, C6541i.EnumC6543a.AUTOPAGE);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    static /* synthetic */ int m28633e(C6547l c6547l) {
        int i = c6547l.f24550n;
        c6547l.f24550n = i + 1;
        return i;
    }

    /* renamed from: f */
    static /* synthetic */ int m28635f(C6547l c6547l) {
        int i = c6547l.f24549m;
        c6547l.f24549m = i + 1;
        return i;
    }

    /* renamed from: g */
    private void m28637g() {
        if (!this.f24548l) {
            this.f24548l = true;
            if (f24539k == null || Build.VERSION.SDK_INT < 14) {
                return;
            }
            f24539k.registerActivityLifecycleCallbacks(this.f24546g);
        }
    }

    /* renamed from: a */
    public boolean mo23785a() {
        return this.f24548l;
    }

    /* renamed from: b */
    public void mo23786b() {
        this.f24548l = false;
        if (f24539k != null) {
            if (Build.VERSION.SDK_INT >= 14) {
                f24539k.unregisterActivityLifecycleCallbacks(this.f24546g);
            }
            f24539k = null;
        }
    }

    /* renamed from: b */
    public void mo23787b(Context context) {
        synchronized (f24541p) {
            if (!f24540o) {
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: firstResumeCall = false，直接返回。");
                return;
            }
            f24540o = false;
            Activity globleActivity = DeviceConfig.getGlobleActivity(context);
            if (globleActivity == null) {
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 无前台Activity，直接退出。");
                return;
            }
            String localClassName = globleActivity.getLocalClassName();
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 补救成功，前台Activity名：" + localClassName);
            m28621a(globleActivity);
        }
    }

    /* renamed from: c */
    public void mo23788c() {
        m28629c((Activity) null);
        mo23786b();
    }
}
