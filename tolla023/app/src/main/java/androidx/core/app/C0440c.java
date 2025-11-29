package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: androidx.core.app.c */
/* loaded from: classes.dex */
final class C0440c {

    /* renamed from: a */
    protected static final Class<?> f2689a;

    /* renamed from: d */
    protected static final Method f2692d;

    /* renamed from: e */
    protected static final Method f2693e;

    /* renamed from: f */
    protected static final Method f2694f;

    /* renamed from: g */
    private static final Handler f2695g = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    protected static final Field f2690b = m25757b();

    /* renamed from: c */
    protected static final Field f2691c = m25753f();

    /* renamed from: androidx.core.app.c$a */
    /* loaded from: classes.dex */
    class RunnableC0441a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0444d f2696a;

        /* renamed from: b */
        final /* synthetic */ Object f2697b;

        RunnableC0441a(C0444d c0444d, Object obj) {
            this.f2696a = c0444d;
            this.f2697b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2696a.f2702a = this.f2697b;
        }
    }

    /* renamed from: androidx.core.app.c$b */
    /* loaded from: classes.dex */
    class RunnableC0442b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Application f2698a;

        /* renamed from: b */
        final /* synthetic */ C0444d f2699b;

        RunnableC0442b(Application application, C0444d c0444d) {
            this.f2698a = application;
            this.f2699b = c0444d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2698a.unregisterActivityLifecycleCallbacks(this.f2699b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.c$c */
    /* loaded from: classes.dex */
    public class RunnableC0443c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Object f2700a;

        /* renamed from: b */
        final /* synthetic */ Object f2701b;

        RunnableC0443c(Object obj, Object obj2) {
            this.f2700a = obj;
            this.f2701b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = C0440c.f2692d;
                if (method != null) {
                    method.invoke(this.f2700a, this.f2701b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    C0440c.f2693e.invoke(this.f2700a, this.f2701b, Boolean.FALSE);
                }
            } catch (RuntimeException e) {
                if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                    throw e;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* renamed from: androidx.core.app.c$d */
    /* loaded from: classes.dex */
    private static final class C0444d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        Object f2702a;

        /* renamed from: b */
        private Activity f2703b;

        /* renamed from: c */
        private final int f2704c;

        /* renamed from: d */
        private boolean f2705d = false;

        /* renamed from: e */
        private boolean f2706e = false;

        /* renamed from: f */
        private boolean f2707f = false;

        C0444d(Activity activity) {
            this.f2703b = activity;
            this.f2704c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f2703b == activity) {
                this.f2703b = null;
                this.f2706e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f2706e || this.f2707f || this.f2705d || !C0440c.m25751h(this.f2702a, this.f2704c, activity)) {
                return;
            }
            this.f2707f = true;
            this.f2702a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f2703b == activity) {
                this.f2705d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> m25758a = m25758a();
        f2689a = m25758a;
        f2692d = m25755d(m25758a);
        f2693e = m25756c(m25758a);
        f2694f = m25754e(m25758a);
    }

    /* renamed from: a */
    private static Class<?> m25758a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Field m25757b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static Method m25756c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Method m25755d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    private static Method m25754e(Class<?> cls) {
        if (m25752g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: f */
    private static Field m25753f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: g */
    private static boolean m25752g() {
        int i = Build.VERSION.SDK_INT;
        return i == 26 || i == 27;
    }

    /* renamed from: h */
    protected static boolean m25751h(Object obj, int i, Activity activity) {
        try {
            Object obj2 = f2691c.get(activity);
            if (obj2 == obj && activity.hashCode() == i) {
                f2695g.postAtFrontOfQueue(new RunnableC0443c(f2690b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static boolean m25750i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        } else if (m25752g() && f2694f == null) {
            return false;
        } else {
            if (f2693e == null && f2692d == null) {
                return false;
            }
            try {
                Object obj2 = f2691c.get(activity);
                if (obj2 == null || (obj = f2690b.get(activity)) == null) {
                    return false;
                }
                Application application = activity.getApplication();
                C0444d c0444d = new C0444d(activity);
                application.registerActivityLifecycleCallbacks(c0444d);
                Handler handler = f2695g;
                handler.post(new RunnableC0441a(c0444d, obj2));
                if (m25752g()) {
                    Method method = f2694f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new RunnableC0442b(application, c0444d));
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }
}
