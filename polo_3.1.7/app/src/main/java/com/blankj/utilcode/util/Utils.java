package com.blankj.utilcode.util;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.support.v4.content.FileProvider;
import android.support.v7.widget.ActivityChooserModel;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import e.b.a.b.i;
import e.b.a.b.m;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class Utils {

    /* renamed from: a  reason: collision with root package name */
    public static final a f167a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final Handler f168b = new Handler(Looper.getMainLooper());
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c  reason: collision with root package name */
    public static Application f169c;

    /* loaded from: classes.dex */
    public static final class FileProvider4UtilCode extends FileProvider {
        @Override // android.support.v4.content.FileProvider, android.content.ContentProvider
        public boolean onCreate() {
            Utils.a(getContext());
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void onActivityDestroyed(Activity activity);
    }

    /* loaded from: classes.dex */
    public interface c {
        void a();

        void b();
    }

    static {
        Executors.newFixedThreadPool(3);
    }

    public static a b() {
        return f167a;
    }

    public static Application c() {
        Application application = f169c;
        if (application != null) {
            return application;
        }
        Application d2 = d();
        a(d2);
        return d2;
    }

    public static Application d() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object invoke = cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]), new Object[0]);
            if (invoke != null) {
                return (Application) invoke;
            }
            throw new NullPointerException("u should init first");
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (NoSuchMethodException e4) {
            e4.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            throw new NullPointerException("u should init first");
        }
    }

    public static String e() {
        String g2 = g();
        if (!TextUtils.isEmpty(g2)) {
            return g2;
        }
        String f2 = f();
        return !TextUtils.isEmpty(f2) ? f2 : h();
    }

    public static String f() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String str;
        ActivityManager activityManager = (ActivityManager) c().getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0)) {
            int myPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid && (str = runningAppProcessInfo.processName) != null) {
                    return str;
                }
            }
        }
        return "";
    }

    public static String g() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));
            String trim = bufferedReader.readLine().trim();
            bufferedReader.close();
            return trim;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String h() {
        try {
            Application c2 = c();
            Field field = c2.getClass().getField("mLoadedApk");
            field.setAccessible(true);
            Object obj = field.get(c2);
            Field declaredField = obj.getClass().getDeclaredField("mActivityThread");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            return (String) obj2.getClass().getDeclaredMethod("getProcessName", new Class[0]).invoke(obj2, new Object[0]);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static m i() {
        return m.d(com.bumptech.glide.integration.webp.decoder.Utils.TAG);
    }

    public static Context j() {
        if (!k()) {
            return c();
        }
        Activity a2 = f167a.a();
        return a2 == null ? c() : a2;
    }

    public static boolean k() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) c().getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0)) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(c().getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void l() {
        if (Build.VERSION.SDK_INT < 26 || !ValueAnimator.areAnimatorsEnabled()) {
            try {
                Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
                declaredField.setAccessible(true);
                if (((Float) declaredField.get(null)).floatValue() == 0.0f) {
                    declaredField.set(null, Float.valueOf(1.0f));
                    Log.i(com.bumptech.glide.integration.webp.decoder.Utils.TAG, "setAnimatorsEnabled: Animators are enabled now!");
                }
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (NoSuchFieldException e3) {
                e3.printStackTrace();
            }
        }
    }

    public static void a(Context context) {
        if (context == null) {
            a(d());
        } else {
            a((Application) context.getApplicationContext());
        }
    }

    public static void a(Application application) {
        if (f169c == null) {
            if (application == null) {
                f169c = d();
            } else {
                f169c = application;
            }
            f169c.registerActivityLifecycleCallbacks(f167a);
        } else if (application != null && application.getClass() != f169c.getClass()) {
            f169c.unregisterActivityLifecycleCallbacks(f167a);
            f167a.f170b.clear();
            f169c = application;
            f169c.registerActivityLifecycleCallbacks(f167a);
        }
    }

    /* loaded from: classes.dex */
    public static class a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: b  reason: collision with root package name */
        public final LinkedList<Activity> f170b = new LinkedList<>();

        /* renamed from: c  reason: collision with root package name */
        public final Map<Object, c> f171c = new HashMap();

        /* renamed from: d  reason: collision with root package name */
        public final Map<Activity, Set<b>> f172d = new HashMap();

        /* renamed from: e  reason: collision with root package name */
        public int f173e = 0;

        /* renamed from: f  reason: collision with root package name */
        public int f174f = 0;

        /* renamed from: g  reason: collision with root package name */
        public boolean f175g = false;

        /* renamed from: com.blankj.utilcode.util.Utils$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0006a implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ Activity f176b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ Object f177c;

            public RunnableC0006a(a aVar, Activity activity, Object obj) {
                this.f176b = activity;
                this.f177c = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f176b.getWindow().setSoftInputMode(((Integer) this.f177c).intValue());
            }
        }

        public Activity a() {
            if (!this.f170b.isEmpty()) {
                for (int size = this.f170b.size() - 1; size >= 0; size--) {
                    Activity activity = this.f170b.get(size);
                    if (!(activity == null || activity.isFinishing() || (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()))) {
                        return activity;
                    }
                }
            }
            Activity b2 = b();
            if (b2 != null) {
                b(b2);
            }
            return b2;
        }

        public final void b(Activity activity) {
            if (!"com.blankj.utilcode.util.PermissionUtils$PermissionActivity".equals(activity.getClass().getName())) {
                if (!this.f170b.contains(activity)) {
                    this.f170b.addLast(activity);
                } else if (!this.f170b.getLast().equals(activity)) {
                    this.f170b.remove(activity);
                    this.f170b.addLast(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            i.a(activity);
            Utils.l();
            b(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            this.f170b.remove(activity);
            a(activity);
            Utils.a(activity.getWindow());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            b(activity);
            if (this.f175g) {
                this.f175g = false;
                a(true);
            }
            a(activity, false);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (!this.f175g) {
                b(activity);
            }
            int i2 = this.f174f;
            if (i2 < 0) {
                this.f174f = i2 + 1;
            } else {
                this.f173e++;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (activity.isChangingConfigurations()) {
                this.f174f--;
            } else {
                this.f173e--;
                if (this.f173e <= 0) {
                    this.f175g = true;
                    a(false);
                }
            }
            a(activity, true);
        }

        public final Activity b() {
            Map map;
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object invoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField("mActivityList");
                declaredField.setAccessible(true);
                map = (Map) declaredField.get(invoke);
            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
            } catch (IllegalAccessException e3) {
                e3.printStackTrace();
            } catch (NoSuchFieldException e4) {
                e4.printStackTrace();
            } catch (NoSuchMethodException e5) {
                e5.printStackTrace();
            } catch (InvocationTargetException e6) {
                e6.printStackTrace();
            }
            if (map == null) {
                return null;
            }
            for (Object obj : map.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
            return null;
        }

        public void a(Activity activity, b bVar) {
            Set<b> set;
            if (activity != null && bVar != null) {
                if (!this.f172d.containsKey(activity)) {
                    set = new HashSet<>();
                    this.f172d.put(activity, set);
                } else {
                    set = this.f172d.get(activity);
                    if (set.contains(bVar)) {
                        return;
                    }
                }
                set.add(bVar);
            }
        }

        public final void a(Activity activity, boolean z) {
            if (z) {
                activity.getWindow().getDecorView().setTag(-123, Integer.valueOf(activity.getWindow().getAttributes().softInputMode));
                activity.getWindow().setSoftInputMode(3);
                return;
            }
            Object tag = activity.getWindow().getDecorView().getTag(-123);
            if (tag instanceof Integer) {
                Utils.a(new RunnableC0006a(this, activity, tag), 100L);
            }
        }

        public final void a(boolean z) {
            c next;
            if (!this.f171c.isEmpty()) {
                Iterator<c> it = this.f171c.values().iterator();
                while (it.hasNext() && (next = it.next()) != null) {
                    if (z) {
                        next.a();
                    } else {
                        next.b();
                    }
                }
            }
        }

        public final void a(Activity activity) {
            Iterator<Map.Entry<Activity, Set<b>>> it = this.f172d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Activity, Set<b>> next = it.next();
                if (next.getKey() == activity) {
                    for (b bVar : next.getValue()) {
                        bVar.onActivityDestroyed(activity);
                    }
                    it.remove();
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f168b.post(runnable);
        }
    }

    public static void a(Runnable runnable, long j) {
        f168b.postDelayed(runnable, j);
    }

    public static void a(Window window) {
        InputMethodManager inputMethodManager = (InputMethodManager) c().getSystemService("input_method");
        if (inputMethodManager != null) {
            for (String str : new String[]{"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"}) {
                try {
                    Field declaredField = InputMethodManager.class.getDeclaredField(str);
                    if (declaredField != null) {
                        if (!declaredField.isAccessible()) {
                            declaredField.setAccessible(true);
                        }
                        Object obj = declaredField.get(inputMethodManager);
                        if ((obj instanceof View) && ((View) obj).getRootView() == window.getDecorView().getRootView()) {
                            declaredField.set(inputMethodManager, null);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
