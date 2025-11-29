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
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: androidx.core.app.d */
/* loaded from: classes.dex */
final class ActivityRecreator {

    /* renamed from: g */
    private static final String f4469g = "ActivityRecreator";

    /* renamed from: h */
    private static final Handler f4470h = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    protected static final Class<?> f4463a = m39956d();

    /* renamed from: b */
    protected static final Field f4464b = m39960b();

    /* renamed from: c */
    protected static final Field f4465c = m39958c();

    /* renamed from: d */
    protected static final Method f4466d = m39962a(f4463a);

    /* renamed from: e */
    protected static final Method f4467e = m39959b(f4463a);

    /* renamed from: f */
    protected static final Method f4468f = m39957c(f4463a);

    private ActivityRecreator() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m39963a(@NonNull Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        } else if (m39964a() && f4468f == null) {
            return false;
        } else {
            if (f4467e == null && f4466d == null) {
                return false;
            }
            try {
                final Object obj2 = f4465c.get(activity);
                if (obj2 == null || (obj = f4464b.get(activity)) == null) {
                    return false;
                }
                final Application application = activity.getApplication();
                final C0489a aVar = new C0489a(activity);
                application.registerActivityLifecycleCallbacks(aVar);
                f4470h.post(new Runnable() { // from class: androidx.core.app.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C0489a.this.f4477a = obj2;
                    }
                });
                if (m39964a()) {
                    f4468f.invoke(obj, obj2, null, null, 0, false, null, null, false, false);
                } else {
                    activity.recreate();
                }
                f4470h.post(new Runnable() { // from class: androidx.core.app.d.2
                    @Override // java.lang.Runnable
                    public void run() {
                        application.unregisterActivityLifecycleCallbacks(aVar);
                    }
                });
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    /* compiled from: ActivityRecreator.java */
    /* renamed from: androidx.core.app.d$a */
    /* loaded from: classes.dex */
    private static final class C0489a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        Object f4477a;

        /* renamed from: b */
        private Activity f4478b;

        /* renamed from: c */
        private boolean f4479c = false;

        /* renamed from: d */
        private boolean f4480d = false;

        /* renamed from: e */
        private boolean f4481e = false;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        C0489a(@NonNull Activity activity) {
            this.f4478b = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f4478b == activity) {
                this.f4479c = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (this.f4480d && !this.f4481e && !this.f4479c && ActivityRecreator.m39961a(this.f4477a, activity)) {
                this.f4481e = true;
                this.f4477a = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f4478b == activity) {
                this.f4478b = null;
                this.f4480d = true;
            }
        }
    }

    /* renamed from: a */
    protected static boolean m39961a(Object obj, Activity activity) {
        try {
            final Object obj2 = f4465c.get(activity);
            if (obj2 != obj) {
                return false;
            }
            final Object obj3 = f4464b.get(activity);
            f4470h.postAtFrontOfQueue(new Runnable() { // from class: androidx.core.app.d.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (ActivityRecreator.f4466d != null) {
                            ActivityRecreator.f4466d.invoke(obj3, obj2, false, "AppCompat recreation");
                        } else {
                            ActivityRecreator.f4467e.invoke(obj3, obj2, false);
                        }
                    } catch (RuntimeException e) {
                        if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        Log.e(ActivityRecreator.f4469g, "Exception while invoking performStopActivity", th);
                    }
                }
            });
            return true;
        } catch (Throwable th) {
            Log.e(f4469g, "Exception while fetching field values", th);
            return false;
        }
    }

    /* renamed from: a */
    private static Method m39962a(Class<?> cls) {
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

    /* renamed from: b */
    private static Method m39959b(Class<?> cls) {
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

    /* renamed from: a */
    private static boolean m39964a() {
        return Build.VERSION.SDK_INT == 26 || Build.VERSION.SDK_INT == 27;
    }

    /* renamed from: c */
    private static Method m39957c(Class<?> cls) {
        if (!m39964a() || cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, Boolean.TYPE, Configuration.class, Configuration.class, Boolean.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Field m39960b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static Field m39958c() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Class<?> m39956d() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }
}
