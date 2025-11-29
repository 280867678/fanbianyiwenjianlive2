package a.h.b;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final Class<?> f750a;

    /* renamed from: b  reason: collision with root package name */
    public static final Field f751b;

    /* renamed from: c  reason: collision with root package name */
    public static final Field f752c;

    /* renamed from: d  reason: collision with root package name */
    public static final Method f753d;

    /* renamed from: e  reason: collision with root package name */
    public static final Method f754e;

    /* renamed from: f  reason: collision with root package name */
    public static final Method f755f;

    /* renamed from: g  reason: collision with root package name */
    public static final Handler f756g = new Handler(Looper.getMainLooper());

    /* loaded from: classes.dex */
    public static final class a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a  reason: collision with root package name */
        public Object f757a;

        /* renamed from: b  reason: collision with root package name */
        public Activity f758b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f759c = false;

        /* renamed from: d  reason: collision with root package name */
        public boolean f760d = false;

        /* renamed from: e  reason: collision with root package name */
        public boolean f761e = false;

        public a(Activity activity) {
            this.f758b = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f758b == activity) {
                this.f758b = null;
                this.f760d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (this.f760d && !this.f761e && !this.f759c) {
                Object obj = this.f757a;
                boolean z = false;
                try {
                    Object obj2 = f.f752c.get(activity);
                    if (obj2 == obj) {
                        f.f756g.postAtFrontOfQueue(new e(f.f751b.get(activity), obj2));
                        z = true;
                    }
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while fetching field values", th);
                }
                if (z) {
                    this.f761e = true;
                    this.f757a = null;
                }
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
            if (this.f758b == activity) {
                this.f759c = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            java.lang.Class r0 = java.lang.Boolean.TYPE
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            a.h.b.f.f756g = r1
            r1 = 0
            java.lang.String r2 = "android.app.ActivityThread"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: all -> 0x0015
            goto L_0x0016
        L_0x0015:
            r2 = r1
        L_0x0016:
            a.h.b.f.f750a = r2
            r2 = 1
            java.lang.Class<android.app.Activity> r3 = android.app.Activity.class
            java.lang.String r4 = "mMainThread"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: all -> 0x0025
            r3.setAccessible(r2)     // Catch: all -> 0x0025
            goto L_0x0026
        L_0x0025:
            r3 = r1
        L_0x0026:
            a.h.b.f.f751b = r3
            java.lang.Class<android.app.Activity> r3 = android.app.Activity.class
            java.lang.String r4 = "mToken"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: all -> 0x0034
            r3.setAccessible(r2)     // Catch: all -> 0x0034
            goto L_0x0035
        L_0x0034:
            r3 = r1
        L_0x0035:
            a.h.b.f.f752c = r3
            java.lang.Class<?> r3 = a.h.b.f.f750a
            r4 = 3
            java.lang.String r5 = "performStopActivity"
            r6 = 2
            r7 = 0
            if (r3 != 0) goto L_0x0042
        L_0x0040:
            r3 = r1
            goto L_0x0055
        L_0x0042:
            java.lang.Class[] r8 = new java.lang.Class[r4]     // Catch: all -> 0x0040
            java.lang.Class<android.os.IBinder> r9 = android.os.IBinder.class
            r8[r7] = r9     // Catch: all -> 0x0040
            r8[r2] = r0     // Catch: all -> 0x0040
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            r8[r6] = r9     // Catch: all -> 0x0040
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r5, r8)     // Catch: all -> 0x0040
            r3.setAccessible(r2)     // Catch: all -> 0x0040
        L_0x0055:
            a.h.b.f.f753d = r3
            java.lang.Class<?> r3 = a.h.b.f.f750a
            if (r3 != 0) goto L_0x005d
        L_0x005b:
            r3 = r1
            goto L_0x006c
        L_0x005d:
            java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch: all -> 0x005b
            java.lang.Class<android.os.IBinder> r9 = android.os.IBinder.class
            r8[r7] = r9     // Catch: all -> 0x005b
            r8[r2] = r0     // Catch: all -> 0x005b
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r5, r8)     // Catch: all -> 0x005b
            r3.setAccessible(r2)     // Catch: all -> 0x005b
        L_0x006c:
            a.h.b.f.f754e = r3
            java.lang.Class<?> r3 = a.h.b.f.f750a
            boolean r5 = a()
            if (r5 == 0) goto L_0x00ab
            if (r3 != 0) goto L_0x0079
            goto L_0x00ab
        L_0x0079:
            java.lang.String r5 = "requestRelaunchActivity"
            r8 = 9
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch: all -> 0x00ab
            java.lang.Class<android.os.IBinder> r9 = android.os.IBinder.class
            r8[r7] = r9     // Catch: all -> 0x00ab
            java.lang.Class<java.util.List> r7 = java.util.List.class
            r8[r2] = r7     // Catch: all -> 0x00ab
            java.lang.Class<java.util.List> r7 = java.util.List.class
            r8[r6] = r7     // Catch: all -> 0x00ab
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch: all -> 0x00ab
            r8[r4] = r6     // Catch: all -> 0x00ab
            r4 = 4
            r8[r4] = r0     // Catch: all -> 0x00ab
            r4 = 5
            java.lang.Class<android.content.res.Configuration> r6 = android.content.res.Configuration.class
            r8[r4] = r6     // Catch: all -> 0x00ab
            r4 = 6
            java.lang.Class<android.content.res.Configuration> r6 = android.content.res.Configuration.class
            r8[r4] = r6     // Catch: all -> 0x00ab
            r4 = 7
            r8[r4] = r0     // Catch: all -> 0x00ab
            r4 = 8
            r8[r4] = r0     // Catch: all -> 0x00ab
            java.lang.reflect.Method r0 = r3.getDeclaredMethod(r5, r8)     // Catch: all -> 0x00ab
            r0.setAccessible(r2)     // Catch: all -> 0x00ab
            r1 = r0
        L_0x00ab:
            a.h.b.f.f755f = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.h.b.f.<clinit>():void");
    }

    public static boolean a() {
        int i = Build.VERSION.SDK_INT;
        return i == 26 || i == 27;
    }
}
