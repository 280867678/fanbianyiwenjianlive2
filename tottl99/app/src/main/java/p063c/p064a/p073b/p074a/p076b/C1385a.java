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
import p063c.p064a.p073b.p074a.p075a.AbstractC1382b;
import p063c.p064a.p073b.p074a.p077c.C1392a;

/* renamed from: c.a.b.a.b.a */
/* loaded from: classes.dex */
public class C1385a {

    /* renamed from: a */
    private static final String f6507a = null;

    /* renamed from: b */
    private static Map<String, C1389b> f6508b;

    /* renamed from: c */
    private static Map<String, C1388c> f6509c;

    /* renamed from: f */
    private static C1392a f6512f;

    /* renamed from: g */
    private static ExecutorService f6513g;

    /* renamed from: d */
    private static AtomicBoolean f6510d = new AtomicBoolean(false);

    /* renamed from: e */
    private static AtomicBoolean f6511e = new AtomicBoolean(false);

    /* renamed from: h */
    private static AbstractC1382b f6514h = C1390c.m7251a(C1385a.class);

    /* renamed from: i */
    private static boolean f6515i = false;

    /* renamed from: c.a.b.a.b.a$a */
    /* loaded from: classes.dex */
    public static class C1386a implements Application.ActivityLifecycleCallbacks {
        C1386a() {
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
            if (C1385a.f6508b == null || C1385a.f6508b.isEmpty()) {
                return;
            }
            for (C1389b c1389b : C1385a.f6508b.values()) {
                C1385a.m7237j(activity.getApplicationContext(), c1389b);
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
    public static class RunnableC1387b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f6516a;

        /* renamed from: b */
        final /* synthetic */ C1389b f6517b;

        RunnableC1387b(Context context, C1389b c1389b) {
            this.f6516a = context;
            this.f6517b = c1389b;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1385a.m7238k(this.f6516a, this.f6517b);
        }
    }

    /* renamed from: c.a.b.a.b.a$c */
    /* loaded from: classes.dex */
    public static class C1388c {

        /* renamed from: a */
        private int f6518a;

        /* renamed from: b */
        private String f6519b;

        /* renamed from: c */
        private String f6520c;

        private C1388c() {
            this.f6518a = -1;
            this.f6519b = "";
            this.f6520c = "";
        }

        /* synthetic */ C1388c(C1386a c1386a) {
            this();
        }
    }

    /* renamed from: b */
    private static void m7229b(Application application) {
        if (!f6511e.compareAndSet(false, true) || Build.VERSION.SDK_INT < 14) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new C1386a());
    }

    /* renamed from: c */
    private static void m7230c(Context context) {
        if (f6510d.compareAndSet(false, true)) {
            f6508b = new ConcurrentHashMap();
            f6509c = m7236i(context);
            C1392a c1392a = new C1392a();
            f6512f = c1392a;
            c1392a.f6535j = Boolean.valueOf(f6515i);
            f6512f.mo6721b(context, "24527540@android", "24527540", m7234g(context), null, null);
            f6512f.f6530e = "56fc10fbe8c6ae7d0d895f49c4fb6838";
            f6513g = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
    }

    /* renamed from: e */
    private static void m7232e(Context context, Map<String, C1388c> map) {
        SharedPreferences.Editor remove;
        if (map == null || map.isEmpty()) {
            remove = context.getSharedPreferences("sp_emas_info", 0).edit().remove("emas_sdk_info");
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str : map.keySet()) {
                C1388c c1388c = map.get(str);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    jSONObject.put("version", c1388c.f6520c);
                    jSONObject.put("time", c1388c.f6519b);
                    jSONObject.put("statu", c1388c.f6518a);
                    jSONArray.put(jSONObject);
                } catch (Exception unused) {
                }
            }
            remove = context.getSharedPreferences("sp_emas_info", 0).edit().putString("emas_sdk_info", jSONArray.toString());
        }
        remove.apply();
    }

    /* renamed from: f */
    public static void m7233f(Application application, C1389b c1389b) {
        if (application == null) {
            f6514h.mo6706d("asyncSend failed. application is null. ");
        } else if (c1389b == null) {
            f6514h.mo6706d("asyncSend failed. sdk info is null. ");
        } else {
            String mo6715a = c1389b.mo6715a();
            if (TextUtils.isEmpty(mo6715a)) {
                f6514h.mo6706d("asyncSend failed. sdk id is empty. ");
            } else if (TextUtils.isEmpty(c1389b.mo6716b())) {
                f6514h.mo6706d("asyncSend failed. sdk version is empty. ");
            } else {
                m7230c(application.getApplicationContext());
                m7229b(application);
                f6508b.put(mo6715a, c1389b);
                m7237j(application.getApplicationContext(), c1389b);
            }
        }
    }

    /* renamed from: g */
    private static String m7234g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: i */
    private static Map<String, C1388c> m7236i(Context context) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String string = context.getSharedPreferences("sp_emas_info", 0).getString("emas_sdk_info", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string2 = jSONObject.getString("id");
                        C1388c c1388c = new C1388c(null);
                        c1388c.f6519b = jSONObject.getString("time");
                        c1388c.f6518a = jSONObject.getInt("statu");
                        c1388c.f6520c = jSONObject.getString("version");
                        concurrentHashMap.put(string2, c1388c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return concurrentHashMap;
    }

    /* renamed from: j */
    public static void m7237j(Context context, C1389b c1389b) {
        C1388c c1388c = f6509c.get(c1389b.mo6715a());
        if (c1388c == null || !TextUtils.equals(new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis())), c1388c.f6519b) || !TextUtils.equals(c1389b.mo6716b(), c1388c.f6520c) || c1388c.f6518a != 0) {
            f6513g.execute(new RunnableC1387b(context, c1389b));
            return;
        }
        AbstractC1382b abstractC1382b = f6514h;
        abstractC1382b.mo6706d(c1389b.mo6715a() + " " + c1389b.mo6716b() + " send abort send. ");
    }

    /* renamed from: k */
    public static void m7238k(Context context, C1389b c1389b) {
        String format = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
        C1388c c1388c = f6509c.get(c1389b.mo6715a());
        if (c1388c == null) {
            c1388c = new C1388c(null);
            f6509c.put(c1389b.mo6715a(), c1388c);
        } else if (TextUtils.equals(format, c1388c.f6519b) && TextUtils.equals(c1389b.mo6716b(), c1388c.f6520c) && c1388c.f6518a == 0) {
            AbstractC1382b abstractC1382b = f6514h;
            abstractC1382b.mo6706d(c1389b.mo6715a() + " " + c1389b.mo6716b() + " innerSend abort send. ");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("sdkId", c1389b.mo6715a());
        hashMap.put("packageName", context.getPackageName());
        hashMap.put("sdkVersion", c1389b.mo6716b());
        hashMap.put("kVersion", "1.1.0");
        if (!TextUtils.isEmpty(c1389b.mo6717c())) {
            hashMap.put("appKey", c1389b.mo6717c());
        }
        Map<String, String> map = c1389b.f6524d;
        if (map != null) {
            hashMap.putAll(map);
        }
        hashMap.put("_aliyun_biz_id", "emas-active");
        AbstractC1382b abstractC1382b2 = f6514h;
        abstractC1382b2.mo6706d(c1389b.mo6715a() + " " + c1389b.mo6716b() + " start send. ");
        C1392a c1392a = f6512f;
        long currentTimeMillis = System.currentTimeMillis();
        String str = f6507a;
        boolean booleanValue = c1392a.mo6722c("adash-emas.cn-hangzhou.aliyuncs.com", currentTimeMillis, str, 19999, c1389b.mo6715a() + "_biz_active", null, null, hashMap).booleanValue();
        AbstractC1382b abstractC1382b3 = f6514h;
        StringBuilder sb = new StringBuilder();
        sb.append(c1389b.mo6715a());
        sb.append(" ");
        sb.append(c1389b.mo6716b());
        sb.append(" send ");
        sb.append(booleanValue ? "success. " : "failed. ");
        abstractC1382b3.mo6706d(sb.toString());
        c1388c.f6519b = format;
        c1388c.f6520c = c1389b.mo6716b();
        c1388c.f6518a = booleanValue ? 0 : -1;
        m7232e(context, f6509c);
    }
}
