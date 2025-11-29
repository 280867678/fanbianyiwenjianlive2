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
import android.support.p019v4.content.FileProvider;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.tinker.loader.hotplug.EnvConsts;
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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public final class Utils {

    /* renamed from: b */
    private static final String f10830b = "com.blankj.utilcode.util.PermissionUtils$PermissionActivity";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: e */
    private static Application f10833e;

    /* renamed from: c */
    private static final C3601a f10831c = new C3601a();

    /* renamed from: d */
    private static final ExecutorService f10832d = Executors.newFixedThreadPool(3);

    /* renamed from: a */
    static final Handler f10829a = new Handler(Looper.getMainLooper());

    /* renamed from: com.blankj.utilcode.util.Utils$b */
    /* loaded from: classes3.dex */
    public interface AbstractC3602b<T> {
        /* renamed from: a */
        void m59764a(T t);
    }

    /* renamed from: com.blankj.utilcode.util.Utils$c */
    /* loaded from: classes3.dex */
    public interface AbstractC3603c {
        /* renamed from: a */
        void mo58821a(Activity activity);
    }

    /* renamed from: com.blankj.utilcode.util.Utils$d */
    /* loaded from: classes3.dex */
    public interface AbstractC3604d {
        /* renamed from: a */
        void m59763a();

        /* renamed from: b */
        void m59762b();
    }

    private Utils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m59789a(Context context) {
        if (context == null) {
            m59790a(m59776k());
        } else {
            m59790a((Application) context.getApplicationContext());
        }
    }

    /* renamed from: a */
    public static void m59790a(Application application) {
        if (f10833e == null) {
            if (application == null) {
                f10833e = m59776k();
            } else {
                f10833e = application;
            }
            f10833e.registerActivityLifecycleCallbacks(f10831c);
        } else if (application != null && application.getClass() != f10833e.getClass()) {
            f10833e.unregisterActivityLifecycleCallbacks(f10831c);
            f10831c.f10834a.clear();
            f10833e = application;
            f10833e.registerActivityLifecycleCallbacks(f10831c);
        }
    }

    /* renamed from: a */
    public static Application m59791a() {
        Application application = f10833e;
        if (application != null) {
            return application;
        }
        Application k = m59776k();
        m59790a(k);
        return k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C3601a m59785b() {
        return f10831c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static LinkedList<Activity> m59784c() {
        return f10831c.f10834a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Context m59783d() {
        if (!m59782e()) {
            return m59791a();
        }
        Activity a = f10831c.m59774a();
        return a == null ? m59791a() : a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static boolean m59782e() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) m59791a().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0)) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(m59791a().getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> AbstractRunnableC3605e<T> m59788a(AbstractRunnableC3605e<T> eVar) {
        f10832d.execute(eVar);
        return eVar;
    }

    /* renamed from: a */
    public static void m59787a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f10829a.post(runnable);
        }
    }

    /* renamed from: a */
    public static void m59786a(Runnable runnable, long j) {
        f10829a.postDelayed(runnable, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static String m59781f() {
        String h = m59779h();
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        String i = m59778i();
        return !TextUtils.isEmpty(i) ? i : m59777j();
    }

    /* renamed from: h */
    private static String m59779h() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));
            String trim = bufferedReader.readLine().trim();
            bufferedReader.close();
            return trim;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: i */
    private static String m59778i() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) m59791a().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0)) {
            int myPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid && runningAppProcessInfo.processName != null) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return "";
    }

    /* renamed from: j */
    private static String m59777j() {
        try {
            Application a = m59791a();
            Field field = a.getClass().getField("mLoadedApk");
            field.setAccessible(true);
            Object obj = field.get(a);
            Field declaredField = obj.getClass().getDeclaredField("mActivityThread");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            return (String) obj2.getClass().getDeclaredMethod("getProcessName", new Class[0]).invoke(obj2, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: k */
    private static Application m59776k() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object invoke = cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]), new Object[0]);
            if (invoke != null) {
                return (Application) invoke;
            }
            throw new NullPointerException("u should init first");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            throw new NullPointerException("u should init first");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static void m59775l() {
        if (Build.VERSION.SDK_INT < 26 || !ValueAnimator.areAnimatorsEnabled()) {
            try {
                Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
                declaredField.setAccessible(true);
                if (((Float) declaredField.get(null)).floatValue() == 0.0f) {
                    declaredField.set(null, Float.valueOf(1.0f));
                    Log.i("Utils", "setAnimatorsEnabled: Animators are enabled now!");
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.Utils$a */
    /* loaded from: classes3.dex */
    public static class C3601a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        final LinkedList<Activity> f10834a = new LinkedList<>();

        /* renamed from: b */
        final Map<Object, AbstractC3604d> f10835b = new HashMap();

        /* renamed from: c */
        final Map<Activity, Set<AbstractC3603c>> f10836c = new HashMap();

        /* renamed from: d */
        private int f10837d = 0;

        /* renamed from: e */
        private int f10838e = 0;

        /* renamed from: f */
        private boolean f10839f = false;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        C3601a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            C3615ae.m59458a(activity);
            Utils.m59775l();
            m59767b(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (!this.f10839f) {
                m59767b(activity);
            }
            int i = this.f10838e;
            if (i < 0) {
                this.f10838e = i + 1;
            } else {
                this.f10837d++;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            m59767b(activity);
            if (this.f10839f) {
                this.f10839f = false;
                m59769a(true);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (activity.isChangingConfigurations()) {
                this.f10838e--;
                return;
            }
            this.f10837d--;
            if (this.f10837d <= 0) {
                this.f10839f = true;
                m59769a(false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            this.f10834a.remove(activity);
            m59766c(activity);
            m59765d(activity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public Activity m59774a() {
            if (!this.f10834a.isEmpty()) {
                for (int size = this.f10834a.size() - 1; size >= 0; size--) {
                    Activity activity = this.f10834a.get(size);
                    if (!(activity == null || activity.isFinishing() || (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()))) {
                        return activity;
                    }
                }
            }
            Activity b = m59768b();
            if (b != null) {
                m59767b(b);
            }
            return b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m59770a(Object obj, AbstractC3604d dVar) {
            this.f10835b.put(obj, dVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m59771a(Object obj) {
            this.f10835b.remove(obj);
        }

        /* renamed from: a */
        void m59773a(Activity activity) {
            if (activity != null) {
                this.f10836c.remove(activity);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m59772a(Activity activity, AbstractC3603c cVar) {
            Set<AbstractC3603c> set;
            if (activity != null && cVar != null) {
                if (!this.f10836c.containsKey(activity)) {
                    set = new HashSet<>();
                    this.f10836c.put(activity, set);
                } else {
                    set = this.f10836c.get(activity);
                    if (set.contains(cVar)) {
                        return;
                    }
                }
                set.add(cVar);
            }
        }

        /* renamed from: a */
        private void m59769a(boolean z) {
            AbstractC3604d next;
            if (!this.f10835b.isEmpty()) {
                Iterator<AbstractC3604d> it2 = this.f10835b.values().iterator();
                while (it2.hasNext() && (next = it2.next()) != null) {
                    if (z) {
                        next.m59763a();
                    } else {
                        next.m59762b();
                    }
                }
            }
        }

        /* renamed from: b */
        private void m59767b(Activity activity) {
            if (!Utils.f10830b.equals(activity.getClass().getName())) {
                if (!this.f10834a.contains(activity)) {
                    this.f10834a.addLast(activity);
                } else if (!this.f10834a.getLast().equals(activity)) {
                    this.f10834a.remove(activity);
                    this.f10834a.addLast(activity);
                }
            }
        }

        /* renamed from: c */
        private void m59766c(Activity activity) {
            Iterator<Map.Entry<Activity, Set<AbstractC3603c>>> it2 = this.f10836c.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Activity, Set<AbstractC3603c>> next = it2.next();
                if (next.getKey() == activity) {
                    for (AbstractC3603c cVar : next.getValue()) {
                        cVar.mo58821a(activity);
                    }
                    it2.remove();
                }
            }
        }

        /* renamed from: b */
        private Activity m59768b() {
            Map map;
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object invoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField("mActivityList");
                declaredField.setAccessible(true);
                map = (Map) declaredField.get(invoke);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (NoSuchFieldException e3) {
                e3.printStackTrace();
            } catch (NoSuchMethodException e4) {
                e4.printStackTrace();
            } catch (InvocationTargetException e5) {
                e5.printStackTrace();
            }
            if (map == null) {
                return null;
            }
            for (Object obj : map.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
            return null;
        }

        /* renamed from: d */
        private static void m59765d(Activity activity) {
            InputMethodManager inputMethodManager;
            if (!(activity == null || (inputMethodManager = (InputMethodManager) Utils.m59791a().getSystemService("input_method")) == null)) {
                for (String str : new String[]{"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"}) {
                    try {
                        Field declaredField = InputMethodManager.class.getDeclaredField(str);
                        if (declaredField != null) {
                            if (!declaredField.isAccessible()) {
                                declaredField.setAccessible(true);
                            }
                            Object obj = declaredField.get(inputMethodManager);
                            if ((obj instanceof View) && ((View) obj).getRootView() == activity.getWindow().getDecorView().getRootView()) {
                                declaredField.set(inputMethodManager, null);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class FileProvider4UtilCode extends FileProvider {
        @Override // android.support.p019v4.content.FileProvider, android.content.ContentProvider
        public boolean onCreate() {
            Utils.m59789a(getContext());
            return true;
        }
    }

    /* renamed from: com.blankj.utilcode.util.Utils$e */
    /* loaded from: classes3.dex */
    public static abstract class AbstractRunnableC3605e<Result> implements Runnable {

        /* renamed from: a */
        private static final int f10840a = 0;

        /* renamed from: b */
        private static final int f10841b = 1;

        /* renamed from: c */
        private static final int f10842c = 2;

        /* renamed from: d */
        private static final int f10843d = 3;

        /* renamed from: e */
        private volatile int f10844e = 0;

        /* renamed from: f */
        private AbstractC3602b<Result> f10845f;

        /* renamed from: b */
        abstract Result mo59018b();

        public AbstractRunnableC3605e(AbstractC3602b<Result> bVar) {
            this.f10845f = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                final Result b = mo59018b();
                if (this.f10844e == 0) {
                    this.f10844e = 1;
                    Utils.f10829a.post(new Runnable() { // from class: com.blankj.utilcode.util.Utils.e.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractRunnableC3605e.this.f10845f.m59764a(b);
                        }
                    });
                }
            } catch (Throwable unused) {
                if (this.f10844e == 0) {
                    this.f10844e = 3;
                }
            }
        }

        /* renamed from: c */
        public void m59760c() {
            this.f10844e = 2;
        }

        /* renamed from: d */
        public boolean m59759d() {
            return this.f10844e != 0;
        }

        /* renamed from: e */
        public boolean m59758e() {
            return this.f10844e == 2;
        }
    }
}
