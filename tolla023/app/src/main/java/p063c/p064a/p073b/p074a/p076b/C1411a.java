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
import p063c.p064a.p073b.p074a.p075a.AbstractC1408b;
import p063c.p064a.p073b.p074a.p077c.C1418a;

/* renamed from: c.a.b.a.b.a */
/* loaded from: classes.dex */
public class C1411a {

    /* renamed from: a */
    private static final String f6500a = null;

    /* renamed from: b */
    private static Map<String, C1415b> f6501b;

    /* renamed from: c */
    private static Map<String, C1414c> f6502c;

    /* renamed from: f */
    private static C1418a f6505f;

    /* renamed from: g */
    private static ExecutorService f6506g;

    /* renamed from: d */
    private static AtomicBoolean f6503d = new AtomicBoolean(false);

    /* renamed from: e */
    private static AtomicBoolean f6504e = new AtomicBoolean(false);

    /* renamed from: h */
    private static AbstractC1408b f6507h = C1416c.m21828a(C1411a.class);

    /* renamed from: i */
    private static boolean f6508i = false;

    /* renamed from: c.a.b.a.b.a$a */
    /* loaded from: classes.dex */
    public static class C1412a implements Application.ActivityLifecycleCallbacks {
        C1412a() {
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
            if (C1411a.f6501b == null || C1411a.f6501b.isEmpty()) {
                return;
            }
            for (C1415b c1415b : C1411a.f6501b.values()) {
                C1411a.m21842j(activity.getApplicationContext(), c1415b);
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
    public static class RunnableC1413b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f6509a;

        /* renamed from: b */
        final /* synthetic */ C1415b f6510b;

        RunnableC1413b(Context context, C1415b c1415b) {
            this.f6509a = context;
            this.f6510b = c1415b;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1411a.m21841k(this.f6509a, this.f6510b);
        }
    }

    /* renamed from: c.a.b.a.b.a$c */
    /* loaded from: classes.dex */
    public static class C1414c {

        /* renamed from: a */
        private int f6511a;

        /* renamed from: b */
        private String f6512b;

        /* renamed from: c */
        private String f6513c;

        private C1414c() {
            this.f6511a = -1;
            this.f6512b = "";
            this.f6513c = "";
        }

        /* synthetic */ C1414c(C1412a c1412a) {
            this();
        }
    }

    /* renamed from: b */
    private static void m21850b(Application application) {
        if (!f6504e.compareAndSet(false, true) || Build.VERSION.SDK_INT < 14) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new C1412a());
    }

    /* renamed from: c */
    private static void m21849c(Context context) {
        if (f6503d.compareAndSet(false, true)) {
            f6501b = new ConcurrentHashMap();
            f6502c = m21843i(context);
            C1418a c1418a = new C1418a();
            f6505f = c1418a;
            c1418a.f6528j = Boolean.valueOf(f6508i);
            f6505f.m21824b(context, "24527540@android", "24527540", m21845g(context), null, null);
            f6505f.f6523e = "56fc10fbe8c6ae7d0d895f49c4fb6838";
            f6506g = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
    }

    /* renamed from: e */
    private static void m21847e(Context context, Map<String, C1414c> map) {
        SharedPreferences.Editor remove;
        if (map == null || map.isEmpty()) {
            remove = context.getSharedPreferences("sp_emas_info", 0).edit().remove("emas_sdk_info");
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str : map.keySet()) {
                C1414c c1414c = map.get(str);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    jSONObject.put("version", c1414c.f6513c);
                    jSONObject.put("time", c1414c.f6512b);
                    jSONObject.put("statu", c1414c.f6511a);
                    jSONArray.put(jSONObject);
                } catch (Exception unused) {
                }
            }
            remove = context.getSharedPreferences("sp_emas_info", 0).edit().putString("emas_sdk_info", jSONArray.toString());
        }
        remove.apply();
    }

    /* renamed from: f */
    public static void m21846f(Application application, C1415b c1415b) {
        if (application == null) {
            f6507h.mo21853d("asyncSend failed. application is null. ");
        } else if (c1415b == null) {
            f6507h.mo21853d("asyncSend failed. sdk info is null. ");
        } else {
            String m21834a = c1415b.m21834a();
            if (TextUtils.isEmpty(m21834a)) {
                f6507h.mo21853d("asyncSend failed. sdk id is empty. ");
            } else if (TextUtils.isEmpty(c1415b.m21833b())) {
                f6507h.mo21853d("asyncSend failed. sdk version is empty. ");
            } else {
                m21849c(application.getApplicationContext());
                m21850b(application);
                f6501b.put(m21834a, c1415b);
                m21842j(application.getApplicationContext(), c1415b);
            }
        }
    }

    /* renamed from: g */
    private static String m21845g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: i */
    private static Map<String, C1414c> m21843i(Context context) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String string = context.getSharedPreferences("sp_emas_info", 0).getString("emas_sdk_info", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string2 = jSONObject.getString("id");
                        C1414c c1414c = new C1414c(null);
                        c1414c.f6512b = jSONObject.getString("time");
                        c1414c.f6511a = jSONObject.getInt("statu");
                        c1414c.f6513c = jSONObject.getString("version");
                        concurrentHashMap.put(string2, c1414c);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return concurrentHashMap;
    }

    /* renamed from: j */
    public static void m21842j(Context context, C1415b c1415b) {
        C1414c c1414c = f6502c.get(c1415b.m21834a());
        if (c1414c == null || !TextUtils.equals(new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis())), c1414c.f6512b) || !TextUtils.equals(c1415b.m21833b(), c1414c.f6513c) || c1414c.f6511a != 0) {
            f6506g.execute(new RunnableC1413b(context, c1415b));
            return;
        }
        AbstractC1408b abstractC1408b = f6507h;
        abstractC1408b.mo21853d(c1415b.m21834a() + " " + c1415b.m21833b() + " send abort send. ");
    }

    /* renamed from: k */
    public static void m21841k(Context context, C1415b c1415b) {
        String format = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
        C1414c c1414c = f6502c.get(c1415b.m21834a());
        if (c1414c == null) {
            c1414c = new C1414c(null);
            f6502c.put(c1415b.m21834a(), c1414c);
        } else if (TextUtils.equals(format, c1414c.f6512b) && TextUtils.equals(c1415b.m21833b(), c1414c.f6513c) && c1414c.f6511a == 0) {
            AbstractC1408b abstractC1408b = f6507h;
            abstractC1408b.mo21853d(c1415b.m21834a() + " " + c1415b.m21833b() + " innerSend abort send. ");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("sdkId", c1415b.m21834a());
        hashMap.put("packageName", context.getPackageName());
        hashMap.put("sdkVersion", c1415b.m21833b());
        hashMap.put("kVersion", "1.1.0");
        if (!TextUtils.isEmpty(c1415b.m21832c())) {
            hashMap.put("appKey", c1415b.m21832c());
        }
        Map<String, String> map = c1415b.f6517d;
        if (map != null) {
            hashMap.putAll(map);
        }
        hashMap.put("_aliyun_biz_id", "emas-active");
        AbstractC1408b abstractC1408b2 = f6507h;
        abstractC1408b2.mo21853d(c1415b.m21834a() + " " + c1415b.m21833b() + " start send. ");
        C1418a c1418a = f6505f;
        long currentTimeMillis = System.currentTimeMillis();
        String str = f6500a;
        boolean booleanValue = c1418a.m21823c("adash-emas.cn-hangzhou.aliyuncs.com", currentTimeMillis, str, 19999, c1415b.m21834a() + "_biz_active", null, null, hashMap).booleanValue();
        AbstractC1408b abstractC1408b3 = f6507h;
        StringBuilder sb = new StringBuilder();
        sb.append(c1415b.m21834a());
        sb.append(" ");
        sb.append(c1415b.m21833b());
        sb.append(" send ");
        sb.append(booleanValue ? "success. " : "failed. ");
        abstractC1408b3.mo21853d(sb.toString());
        c1414c.f6512b = format;
        c1414c.f6513c = c1415b.m21833b();
        c1414c.f6511a = booleanValue ? 0 : -1;
        m21847e(context, f6502c);
    }
}
