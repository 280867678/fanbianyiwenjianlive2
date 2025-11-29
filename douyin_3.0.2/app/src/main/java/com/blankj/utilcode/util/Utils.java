package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.FileProvider;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class Utils {

    /* renamed from: a */
    private static final String f10947a = "com.blankj.utilcode.util.PermissionUtils$PermissionActivity";

    /* renamed from: b */
    private static final C1675a f10948b = new C1675a();
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c */
    private static Application f10949c;

    /* renamed from: com.blankj.utilcode.util.Utils$b */
    /* loaded from: classes.dex */
    public interface AbstractC1676b {
        /* renamed from: a */
        void mo26561a(Activity activity);
    }

    /* renamed from: com.blankj.utilcode.util.Utils$c */
    /* loaded from: classes.dex */
    public interface AbstractC1677c {
        /* renamed from: a */
        void m27406a();

        /* renamed from: b */
        void m27405b();
    }

    private Utils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m27422a(Context context) {
        if (context == null) {
            m27423a(m27417f());
        } else {
            m27423a((Application) context.getApplicationContext());
        }
    }

    /* renamed from: a */
    public static void m27423a(Application application) {
        if (f10949c == null) {
            if (application == null) {
                f10949c = m27417f();
            } else {
                f10949c = application;
            }
            f10949c.registerActivityLifecycleCallbacks(f10948b);
        } else if (application != null && application.getClass() != f10949c.getClass()) {
            f10949c.unregisterActivityLifecycleCallbacks(f10948b);
            f10948b.f10950a.clear();
            f10949c = application;
            f10949c.registerActivityLifecycleCallbacks(f10948b);
        }
    }

    /* renamed from: a */
    public static Application m27424a() {
        Application application = f10949c;
        if (application != null) {
            return application;
        }
        Application f = m27417f();
        m27423a(f);
        return f;
    }

    /* renamed from: f */
    private static Application m27417f() {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C1675a m27421b() {
        return f10948b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static LinkedList<Activity> m27420c() {
        return f10948b.f10950a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Context m27419d() {
        if (!m27418e()) {
            return m27424a();
        }
        Activity a = f10948b.m27416a();
        return a == null ? m27424a() : a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static boolean m27418e() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) m27424a().getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100) {
                return runningAppProcessInfo.processName.equals(m27424a().getPackageName());
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.Utils$a */
    /* loaded from: classes.dex */
    public static class C1675a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        final LinkedList<Activity> f10950a = new LinkedList<>();

        /* renamed from: b */
        final Map<Object, AbstractC1677c> f10951b = new HashMap();

        /* renamed from: c */
        final Map<Activity, Set<AbstractC1676b>> f10952c = new HashMap();

        /* renamed from: d */
        private int f10953d = 0;

        /* renamed from: e */
        private int f10954e = 0;

        /* renamed from: f */
        private boolean f10955f = false;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        C1675a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            m27409b(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (!this.f10955f) {
                m27409b(activity);
            }
            int i = this.f10954e;
            if (i < 0) {
                this.f10954e = i + 1;
            } else {
                this.f10953d++;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            m27409b(activity);
            if (this.f10955f) {
                this.f10955f = false;
                m27411a(true);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (activity.isChangingConfigurations()) {
                this.f10954e--;
                return;
            }
            this.f10953d--;
            if (this.f10953d <= 0) {
                this.f10955f = true;
                m27411a(false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            this.f10950a.remove(activity);
            m27408c(activity);
            m27407d(activity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public Activity m27416a() {
            Activity last;
            if (!this.f10950a.isEmpty() && (last = this.f10950a.getLast()) != null) {
                return last;
            }
            Activity b = m27410b();
            if (b != null) {
                m27409b(b);
            }
            return b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m27412a(Object obj, AbstractC1677c cVar) {
            this.f10951b.put(obj, cVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m27413a(Object obj) {
            this.f10951b.remove(obj);
        }

        /* renamed from: a */
        void m27415a(Activity activity) {
            if (activity != null) {
                this.f10952c.remove(activity);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m27414a(Activity activity, AbstractC1676b bVar) {
            Set<AbstractC1676b> set;
            if (activity != null && bVar != null) {
                if (!this.f10952c.containsKey(activity)) {
                    set = new HashSet<>();
                    this.f10952c.put(activity, set);
                } else {
                    set = this.f10952c.get(activity);
                    if (set.contains(bVar)) {
                        return;
                    }
                }
                set.add(bVar);
            }
        }

        /* renamed from: a */
        private void m27411a(boolean z) {
            AbstractC1677c next;
            if (!this.f10951b.isEmpty()) {
                Iterator<AbstractC1677c> it = this.f10951b.values().iterator();
                while (it.hasNext() && (next = it.next()) != null) {
                    if (z) {
                        next.m27406a();
                    } else {
                        next.m27405b();
                    }
                }
            }
        }

        /* renamed from: b */
        private void m27409b(Activity activity) {
            if (!Utils.f10947a.equals(activity.getClass().getName())) {
                if (!this.f10950a.contains(activity)) {
                    this.f10950a.addLast(activity);
                } else if (!this.f10950a.getLast().equals(activity)) {
                    this.f10950a.remove(activity);
                    this.f10950a.addLast(activity);
                }
            }
        }

        /* renamed from: c */
        private void m27408c(Activity activity) {
            Iterator<Map.Entry<Activity, Set<AbstractC1676b>>> it = this.f10952c.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Activity, Set<AbstractC1676b>> next = it.next();
                if (next.getKey() == activity) {
                    for (AbstractC1676b bVar : next.getValue()) {
                        bVar.mo26561a(activity);
                    }
                    it.remove();
                }
            }
        }

        /* renamed from: b */
        private Activity m27410b() {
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
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
            return null;
        }

        /* renamed from: d */
        private static void m27407d(Activity activity) {
            InputMethodManager inputMethodManager;
            if (!(activity == null || (inputMethodManager = (InputMethodManager) Utils.m27424a().getSystemService("input_method")) == null)) {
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

    /* loaded from: classes.dex */
    public static final class FileProvider4UtilCode extends FileProvider {
        @Override // androidx.core.content.FileProvider, android.content.ContentProvider
        public boolean onCreate() {
            Utils.m27422a(getContext());
            return true;
        }
    }
}
