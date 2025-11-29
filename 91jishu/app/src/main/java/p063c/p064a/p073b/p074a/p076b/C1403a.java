package p063c.p064a.p073b.p074a.p076b;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
import p063c.p064a.p073b.p074a.p075a.AbstractC1400b;
import p063c.p064a.p073b.p074a.p077c.C1410a;

/* renamed from: c.a.b.a.b.a */
/* loaded from: classes.dex */
public class C1403a {

    /* renamed from: a */
    private static final String f6513a = null;

    /* renamed from: b */
    private static Map<String, C1407b> f6514b;

    /* renamed from: c */
    private static Map<String, C1406c> f6515c;

    /* renamed from: f */
    private static C1410a f6518f;

    /* renamed from: g */
    private static ExecutorService f6519g;

    /* renamed from: d */
    private static AtomicBoolean f6516d = new AtomicBoolean(false);

    /* renamed from: e */
    private static AtomicBoolean f6517e = new AtomicBoolean(false);

    /* renamed from: h */
    private static AbstractC1400b f6520h = C1408c.m20783a(C1403a.class);

    /* renamed from: i */
    private static boolean f6521i = false;

    /* renamed from: c.a.b.a.b.a$a */
    /* loaded from: classes.dex */
    public static class C1404a implements Application.ActivityLifecycleCallbacks {
        C1404a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (C1403a.f6514b == null || C1403a.f6514b.isEmpty()) {
                return;
            }
            for (C1407b c1407b : C1403a.f6514b.values()) {
                C1403a.m20797j(activity.getApplicationContext(), c1407b);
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
        }
    }

    /* renamed from: c.a.b.a.b.a$b */
    /* loaded from: classes.dex */
    public static class RunnableC1405b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f6522a;

        /* renamed from: b */
        final /* synthetic */ C1407b f6523b;

        RunnableC1405b(Context context, C1407b c1407b) {
            this.f6522a = context;
            this.f6523b = c1407b;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1403a.m20796k(this.f6522a, this.f6523b);
        }
    }

    /* renamed from: c.a.b.a.b.a$c */
    /* loaded from: classes.dex */
    public static class C1406c {

        /* renamed from: a */
        private int f6524a;

        /* renamed from: b */
        private String f6525b;

        /* renamed from: c */
        private String f6526c;

        private C1406c() {
            this.f6524a = -1;
            this.f6525b = "";
            this.f6526c = "";
        }

        /* synthetic */ C1406c(C1404a c1404a) {
            this();
        }
    }

    /* renamed from: b */
    private static void m20805b(Application application) {
        if (!f6517e.compareAndSet(false, true) || Build.VERSION.SDK_INT < 14) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new C1404a());
    }

    /* renamed from: c */
    private static void m20804c(Context context) {
        if (f6516d.compareAndSet(false, true)) {
            f6514b = new ConcurrentHashMap();
            f6515c = m20798i(context);
            C1410a c1410a = new C1410a();
            f6518f = c1410a;
            c1410a.f6541j = Boolean.valueOf(f6521i);
            f6518f.m20779b(context, "24527540@android", "24527540", m20800g(context), null, null);
            f6518f.f6536e = "56fc10fbe8c6ae7d0d895f49c4fb6838";
            f6519g = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
    }

    /* renamed from: e */
    private static void m20802e(Context context, Map<String, C1406c> map) {
        SharedPreferences.Editor remove;
        if (map == null || map.isEmpty()) {
            remove = context.getSharedPreferences("sp_emas_info", 0).edit().remove("emas_sdk_info");
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str : map.keySet()) {
                C1406c c1406c = map.get(str);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    jSONObject.put("version", c1406c.f6526c);
                    jSONObject.put("time", c1406c.f6525b);
                    jSONObject.put("statu", c1406c.f6524a);
                    jSONArray.put(jSONObject);
                } catch (Exception unused) {
                }
            }
            remove = context.getSharedPreferences("sp_emas_info", 0).edit().putString("emas_sdk_info", jSONArray.toString());
        }
        remove.apply();
    }

    /* renamed from: f */
    public static void m20801f(Application application, C1407b c1407b) {
        if (application == null) {
            f6520h.mo20808d("asyncSend failed. application is null. ");
        } else if (c1407b == null) {
            f6520h.mo20808d("asyncSend failed. sdk info is null. ");
        } else {
            String m20789a = c1407b.m20789a();
            if (TextUtils.isEmpty(m20789a)) {
                f6520h.mo20808d("asyncSend failed. sdk id is empty. ");
            } else if (TextUtils.isEmpty(c1407b.m20788b())) {
                f6520h.mo20808d("asyncSend failed. sdk version is empty. ");
            } else {
                m20804c(application.getApplicationContext());
                m20805b(application);
                f6514b.put(m20789a, c1407b);
                m20797j(application.getApplicationContext(), c1407b);
            }
        }
    }

    /* renamed from: g */
    private static String m20800g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: i */
    private static Map<String, C1406c> m20798i(Context context) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String string = context.getSharedPreferences("sp_emas_info", 0).getString("emas_sdk_info", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string2 = jSONObject.getString("id");
                        C1406c c1406c = new C1406c(null);
                        c1406c.f6525b = jSONObject.getString("time");
                        c1406c.f6524a = jSONObject.getInt("statu");
                        c1406c.f6526c = jSONObject.getString("version");
                        concurrentHashMap.put(string2, c1406c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return concurrentHashMap;
    }

    /* renamed from: j */
    public static void m20797j(Context context, C1407b c1407b) {
        C1406c c1406c = f6515c.get(c1407b.m20789a());
        if (c1406c == null || !TextUtils.equals(new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis())), c1406c.f6525b) || !TextUtils.equals(c1407b.m20788b(), c1406c.f6526c) || c1406c.f6524a != 0) {
            f6519g.execute(new RunnableC1405b(context, c1407b));
            return;
        }
        AbstractC1400b abstractC1400b = f6520h;
        abstractC1400b.mo20808d(c1407b.m20789a() + " " + c1407b.m20788b() + " send abort send. ");
    }

    /* renamed from: k */
    public static void m20796k(Context context, C1407b c1407b) {
        String format = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
        C1406c c1406c = f6515c.get(c1407b.m20789a());
        if (c1406c == null) {
            c1406c = new C1406c(null);
            f6515c.put(c1407b.m20789a(), c1406c);
        } else if (TextUtils.equals(format, c1406c.f6525b) && TextUtils.equals(c1407b.m20788b(), c1406c.f6526c) && c1406c.f6524a == 0) {
            AbstractC1400b abstractC1400b = f6520h;
            abstractC1400b.mo20808d(c1407b.m20789a() + " " + c1407b.m20788b() + " innerSend abort send. ");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("sdkId", c1407b.m20789a());
        hashMap.put("packageName", context.getPackageName());
        hashMap.put("sdkVersion", c1407b.m20788b());
        hashMap.put("kVersion", "1.1.0");
        if (!TextUtils.isEmpty(c1407b.m20787c())) {
            hashMap.put("appKey", c1407b.m20787c());
        }
        Map<String, String> map = c1407b.f6530d;
        if (map != null) {
            hashMap.putAll(map);
        }
        hashMap.put("_aliyun_biz_id", "emas-active");
        AbstractC1400b abstractC1400b2 = f6520h;
        abstractC1400b2.mo20808d(c1407b.m20789a() + " " + c1407b.m20788b() + " start send. ");
        C1410a c1410a = f6518f;
        long currentTimeMillis = System.currentTimeMillis();
        String str = f6513a;
        boolean booleanValue = c1410a.m20778c("adash-emas.cn-hangzhou.aliyuncs.com", currentTimeMillis, str, 19999, c1407b.m20789a() + "_biz_active", null, null, hashMap).booleanValue();
        AbstractC1400b abstractC1400b3 = f6520h;
        StringBuilder sb = new StringBuilder();
        sb.append(c1407b.m20789a());
        sb.append(" ");
        sb.append(c1407b.m20788b());
        sb.append(" send ");
        sb.append(booleanValue ? "success. " : "failed. ");
        abstractC1400b3.mo20808d(sb.toString());
        c1406c.f6525b = format;
        c1406c.f6526c = c1407b.m20788b();
        c1406c.f6524a = booleanValue ? 0 : -1;
        m20802e(context, f6515c);
    }
}
