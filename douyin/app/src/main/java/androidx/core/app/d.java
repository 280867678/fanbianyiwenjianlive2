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

/* compiled from: ActivityRecreator.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f745a = "ActivityRecreator";
    private static final Handler h = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    protected static final Class<?> f746b = a();

    /* renamed from: c  reason: collision with root package name */
    protected static final Field f747c = b();

    /* renamed from: d  reason: collision with root package name */
    protected static final Field f748d = c();
    protected static final Method e = b(f746b);
    protected static final Method f = a(f746b);
    protected static final Method g = c(f746b);

    /* compiled from: ActivityRecreator.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ C0017d o0;
        final /* synthetic */ Object p0;

        a(C0017d dVar, Object obj) {
            this.o0 = dVar;
            this.p0 = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.o0 = this.p0;
        }
    }

    /* compiled from: ActivityRecreator.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        final /* synthetic */ Application o0;
        final /* synthetic */ C0017d p0;

        b(Application application, C0017d dVar) {
            this.o0 = application;
            this.p0 = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.unregisterActivityLifecycleCallbacks(this.p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActivityRecreator.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        final /* synthetic */ Object o0;
        final /* synthetic */ Object p0;

        c(Object obj, Object obj2) {
            this.o0 = obj;
            this.p0 = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.e != null) {
                    d.e.invoke(this.o0, this.p0, false, "AppCompat recreation");
                } else {
                    d.f.invoke(this.o0, this.p0, false);
                }
            } catch (RuntimeException e) {
                if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                    throw e;
                }
            } catch (Throwable th) {
                Log.e(d.f745a, "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* compiled from: ActivityRecreator.java */
    /* renamed from: androidx.core.app.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0017d implements Application.ActivityLifecycleCallbacks {
        Object o0;
        private Activity p0;
        private boolean q0 = false;
        private boolean r0 = false;
        private boolean s0 = false;

        C0017d(@NonNull Activity activity) {
            this.p0 = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.p0 == activity) {
                this.p0 = null;
                this.r0 = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (this.r0 && !this.s0 && !this.q0 && d.a(this.o0, activity)) {
                this.s0 = true;
                this.o0 = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.p0 == activity) {
                this.q0 = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(@NonNull Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        } else if (d() && g == null) {
            return false;
        } else {
            if (f == null && e == null) {
                return false;
            }
            try {
                Object obj2 = f748d.get(activity);
                if (obj2 == null || (obj = f747c.get(activity)) == null) {
                    return false;
                }
                Application application = activity.getApplication();
                C0017d dVar = new C0017d(activity);
                application.registerActivityLifecycleCallbacks(dVar);
                h.post(new a(dVar, obj2));
                if (d()) {
                    g.invoke(obj, obj2, null, null, 0, false, null, null, false, false);
                } else {
                    activity.recreate();
                }
                h.post(new b(application, dVar));
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    private static Method b(Class<?> cls) {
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

    private static Method c(Class<?> cls) {
        if (d() && cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, Boolean.TYPE, Configuration.class, Configuration.class, Boolean.TYPE, Boolean.TYPE);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static boolean d() {
        int i = Build.VERSION.SDK_INT;
        return i == 26 || i == 27;
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field c() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    protected static boolean a(Object obj, Activity activity) {
        try {
            Object obj2 = f748d.get(activity);
            if (obj2 != obj) {
                return false;
            }
            h.postAtFrontOfQueue(new c(f747c.get(activity), obj2));
            return true;
        } catch (Throwable th) {
            Log.e(f745a, "Exception while fetching field values", th);
            return false;
        }
    }

    private static Method a(Class<?> cls) {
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

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }
}
