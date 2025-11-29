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
    private static final String f3112g = "ActivityRecreator";

    /* renamed from: h */
    private static final Handler f3113h = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    protected static final Class<?> f3106a = m36155d();

    /* renamed from: b */
    protected static final Field f3107b = m36159b();

    /* renamed from: c */
    protected static final Field f3108c = m36157c();

    /* renamed from: d */
    protected static final Method f3109d = m36161a(f3106a);

    /* renamed from: e */
    protected static final Method f3110e = m36158b(f3106a);

    /* renamed from: f */
    protected static final Method f3111f = m36156c(f3106a);

    private ActivityRecreator() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m36162a(@NonNull Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        } else if (m36163a() && f3111f == null) {
            return false;
        } else {
            if (f3110e == null && f3109d == null) {
                return false;
            }
            try {
                final Object obj2 = f3108c.get(activity);
                if (obj2 == null || (obj = f3107b.get(activity)) == null) {
                    return false;
                }
                final Application application = activity.getApplication();
                final C0373a aVar = new C0373a(activity);
                application.registerActivityLifecycleCallbacks(aVar);
                f3113h.post(new Runnable() { // from class: androidx.core.app.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C0373a.this.f3120a = obj2;
                    }
                });
                if (m36163a()) {
                    f3111f.invoke(obj, obj2, null, null, 0, false, null, null, false, false);
                } else {
                    activity.recreate();
                }
                f3113h.post(new Runnable() { // from class: androidx.core.app.d.2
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
    private static final class C0373a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        Object f3120a;

        /* renamed from: b */
        private Activity f3121b;

        /* renamed from: c */
        private boolean f3122c = false;

        /* renamed from: d */
        private boolean f3123d = false;

        /* renamed from: e */
        private boolean f3124e = false;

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

        C0373a(@NonNull Activity activity) {
            this.f3121b = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f3121b == activity) {
                this.f3122c = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (this.f3123d && !this.f3124e && !this.f3122c && ActivityRecreator.m36160a(this.f3120a, activity)) {
                this.f3124e = true;
                this.f3120a = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f3121b == activity) {
                this.f3121b = null;
                this.f3123d = true;
            }
        }
    }

    /* renamed from: a */
    protected static boolean m36160a(Object obj, Activity activity) {
        try {
            final Object obj2 = f3108c.get(activity);
            if (obj2 != obj) {
                return false;
            }
            final Object obj3 = f3107b.get(activity);
            f3113h.postAtFrontOfQueue(new Runnable() { // from class: androidx.core.app.d.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (ActivityRecreator.f3109d != null) {
                            ActivityRecreator.f3109d.invoke(obj3, obj2, false, "AppCompat recreation");
                        } else {
                            ActivityRecreator.f3110e.invoke(obj3, obj2, false);
                        }
                    } catch (RuntimeException e) {
                        if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        Log.e(ActivityRecreator.f3112g, "Exception while invoking performStopActivity", th);
                    }
                }
            });
            return true;
        } catch (Throwable th) {
            Log.e(f3112g, "Exception while fetching field values", th);
            return false;
        }
    }

    /* renamed from: a */
    private static Method m36161a(Class<?> cls) {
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
    private static Method m36158b(Class<?> cls) {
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
    private static boolean m36163a() {
        return Build.VERSION.SDK_INT == 26 || Build.VERSION.SDK_INT == 27;
    }

    /* renamed from: c */
    private static Method m36156c(Class<?> cls) {
        if (!m36163a() || cls == null) {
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
    private static Field m36159b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static Field m36157c() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Class<?> m36155d() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }
}
