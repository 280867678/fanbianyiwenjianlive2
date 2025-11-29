package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@RestrictTo({Scope.LIBRARY})
final class ActivityRecreator {
    private static final String LOG_TAG = "ActivityRecreator";
    protected static final Class<?> activityThreadClass = getActivityThreadClass();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    protected static final Field mainThreadField = getMainThreadField();
    protected static final Method performStopActivity2ParamsMethod = getPerformStopActivity2Params(activityThreadClass);
    protected static final Method performStopActivity3ParamsMethod = getPerformStopActivity3Params(activityThreadClass);
    protected static final Method requestRelaunchActivityMethod = getRequestRelaunchActivityMethod(activityThreadClass);
    protected static final Field tokenField = getTokenField();

    /* renamed from: androidx.core.app.ActivityRecreator$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ LifecycleCheckCallbacks val$callbacks;
        final /* synthetic */ Object val$token;

        AnonymousClass1(LifecycleCheckCallbacks lifecycleCheckCallbacks, Object obj) {
            this.val$callbacks = lifecycleCheckCallbacks;
            this.val$token = obj;
        }

        public void run() {
            this.val$callbacks.currentlyRecreatingToken = this.val$token;
        }
    }

    /* renamed from: androidx.core.app.ActivityRecreator$2 */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ Application val$application;
        final /* synthetic */ LifecycleCheckCallbacks val$callbacks;

        AnonymousClass2(Application application, LifecycleCheckCallbacks lifecycleCheckCallbacks) {
            this.val$application = application;
            this.val$callbacks = lifecycleCheckCallbacks;
        }

        public void run() {
            this.val$application.unregisterActivityLifecycleCallbacks(this.val$callbacks);
        }
    }

    /* renamed from: androidx.core.app.ActivityRecreator$3 */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ Object val$activityThread;
        final /* synthetic */ Object val$token;

        AnonymousClass3(Object obj, Object obj2) {
            this.val$activityThread = obj;
            this.val$token = obj2;
        }

        public void run() {
            try {
                if (ActivityRecreator.performStopActivity3ParamsMethod != null) {
                    ActivityRecreator.performStopActivity3ParamsMethod.invoke(this.val$activityThread, new Object[]{this.val$token, Boolean.valueOf(false), "AppCompat recreation"});
                    return;
                }
                ActivityRecreator.performStopActivity2ParamsMethod.invoke(this.val$activityThread, new Object[]{this.val$token, Boolean.valueOf(false)});
            } catch (RuntimeException e) {
                if (e.getClass() == RuntimeException.class && e.getMessage() != null) {
                    if (e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                }
            } catch (Throwable th) {
                Log.e(ActivityRecreator.LOG_TAG, "Exception while invoking performStopActivity", th);
            }
        }
    }

    private static final class LifecycleCheckCallbacks implements ActivityLifecycleCallbacks {
        Object currentlyRecreatingToken;
        private Activity mActivity;
        private boolean mDestroyed = false;
        private boolean mStarted = false;
        private boolean mStopQueued = false;

        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        public void onActivityResumed(Activity activity) {
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStopped(Activity activity) {
        }

        LifecycleCheckCallbacks(@NonNull Activity activity) {
            this.mActivity = activity;
        }

        public void onActivityStarted(Activity activity) {
            if (this.mActivity == activity) {
                this.mStarted = true;
            }
        }

        public void onActivityPaused(Activity activity) {
            if (this.mDestroyed && !this.mStopQueued && !this.mStarted && ActivityRecreator.queueOnStopIfNecessary(this.currentlyRecreatingToken, activity) != null) {
                this.mStopQueued = true;
                this.currentlyRecreatingToken = null;
            }
        }

        public void onActivityDestroyed(Activity activity) {
            if (this.mActivity == activity) {
                this.mActivity = null;
                this.mDestroyed = true;
            }
        }
    }

    private ActivityRecreator() {
    }

    static boolean recreate(@androidx.annotation.NonNull android.app.Activity r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 1;
        r2 = 28;
        if (r0 < r2) goto L_0x000b;
    L_0x0007:
        r9.recreate();
        return r1;
    L_0x000b:
        r0 = needsRelaunchCall();
        r2 = 0;
        if (r0 == 0) goto L_0x0017;
    L_0x0012:
        r0 = requestRelaunchActivityMethod;
        if (r0 != 0) goto L_0x0017;
    L_0x0016:
        return r2;
    L_0x0017:
        r0 = performStopActivity2ParamsMethod;
        if (r0 != 0) goto L_0x0020;
    L_0x001b:
        r0 = performStopActivity3ParamsMethod;
        if (r0 != 0) goto L_0x0020;
    L_0x001f:
        return r2;
    L_0x0020:
        r0 = tokenField;	 Catch:{ all -> 0x009d }
        r0 = r0.get(r9);	 Catch:{ all -> 0x009d }
        if (r0 != 0) goto L_0x0029;	 Catch:{ all -> 0x009d }
    L_0x0028:
        return r2;	 Catch:{ all -> 0x009d }
    L_0x0029:
        r3 = mainThreadField;	 Catch:{ all -> 0x009d }
        r3 = r3.get(r9);	 Catch:{ all -> 0x009d }
        if (r3 != 0) goto L_0x0032;	 Catch:{ all -> 0x009d }
    L_0x0031:
        return r2;	 Catch:{ all -> 0x009d }
    L_0x0032:
        r4 = r9.getApplication();	 Catch:{ all -> 0x009d }
        r5 = new androidx.core.app.ActivityRecreator$LifecycleCheckCallbacks;	 Catch:{ all -> 0x009d }
        r5.<init>(r9);	 Catch:{ all -> 0x009d }
        r4.registerActivityLifecycleCallbacks(r5);	 Catch:{ all -> 0x009d }
        r6 = mainHandler;	 Catch:{ all -> 0x009d }
        r7 = new androidx.core.app.ActivityRecreator$1;	 Catch:{ all -> 0x009d }
        r7.<init>(r5, r0);	 Catch:{ all -> 0x009d }
        r6.post(r7);	 Catch:{ all -> 0x009d }
        r6 = needsRelaunchCall();	 Catch:{ all -> 0x0091 }
        if (r6 == 0) goto L_0x0083;	 Catch:{ all -> 0x0091 }
    L_0x004e:
        r9 = requestRelaunchActivityMethod;	 Catch:{ all -> 0x0091 }
        r6 = 9;	 Catch:{ all -> 0x0091 }
        r6 = new java.lang.Object[r6];	 Catch:{ all -> 0x0091 }
        r6[r2] = r0;	 Catch:{ all -> 0x0091 }
        r0 = 0;	 Catch:{ all -> 0x0091 }
        r6[r1] = r0;	 Catch:{ all -> 0x0091 }
        r7 = 2;	 Catch:{ all -> 0x0091 }
        r6[r7] = r0;	 Catch:{ all -> 0x0091 }
        r7 = 3;	 Catch:{ all -> 0x0091 }
        r8 = java.lang.Integer.valueOf(r2);	 Catch:{ all -> 0x0091 }
        r6[r7] = r8;	 Catch:{ all -> 0x0091 }
        r7 = 4;	 Catch:{ all -> 0x0091 }
        r8 = java.lang.Boolean.valueOf(r2);	 Catch:{ all -> 0x0091 }
        r6[r7] = r8;	 Catch:{ all -> 0x0091 }
        r7 = 5;	 Catch:{ all -> 0x0091 }
        r6[r7] = r0;	 Catch:{ all -> 0x0091 }
        r7 = 6;	 Catch:{ all -> 0x0091 }
        r6[r7] = r0;	 Catch:{ all -> 0x0091 }
        r0 = 7;	 Catch:{ all -> 0x0091 }
        r7 = java.lang.Boolean.valueOf(r2);	 Catch:{ all -> 0x0091 }
        r6[r0] = r7;	 Catch:{ all -> 0x0091 }
        r0 = 8;	 Catch:{ all -> 0x0091 }
        r7 = java.lang.Boolean.valueOf(r2);	 Catch:{ all -> 0x0091 }
        r6[r0] = r7;	 Catch:{ all -> 0x0091 }
        r9.invoke(r3, r6);	 Catch:{ all -> 0x0091 }
        goto L_0x0086;	 Catch:{ all -> 0x0091 }
    L_0x0083:
        r9.recreate();	 Catch:{ all -> 0x0091 }
    L_0x0086:
        r9 = mainHandler;	 Catch:{ all -> 0x009d }
        r0 = new androidx.core.app.ActivityRecreator$2;	 Catch:{ all -> 0x009d }
        r0.<init>(r4, r5);	 Catch:{ all -> 0x009d }
        r9.post(r0);	 Catch:{ all -> 0x009d }
        return r1;	 Catch:{ all -> 0x009d }
    L_0x0091:
        r9 = move-exception;	 Catch:{ all -> 0x009d }
        r0 = mainHandler;	 Catch:{ all -> 0x009d }
        r1 = new androidx.core.app.ActivityRecreator$2;	 Catch:{ all -> 0x009d }
        r1.<init>(r4, r5);	 Catch:{ all -> 0x009d }
        r0.post(r1);	 Catch:{ all -> 0x009d }
        throw r9;	 Catch:{ all -> 0x009d }
    L_0x009d:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.recreate(android.app.Activity):boolean");
    }

    protected static boolean queueOnStopIfNecessary(Object obj, Activity activity) {
        try {
            Object obj2 = tokenField.get(activity);
            if (obj2 != obj) {
                return false;
            }
            mainHandler.postAtFrontOfQueue(new AnonymousClass3(mainThreadField.get(activity), obj2));
            return true;
        } catch (Object obj3) {
            Log.e(LOG_TAG, "Exception while fetching field values", obj3);
            return false;
        }
    }

    private static java.lang.reflect.Method getPerformStopActivity3Params(java.lang.Class<?> r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r6 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = "performStopActivity";	 Catch:{ all -> 0x0020 }
        r2 = 3;	 Catch:{ all -> 0x0020 }
        r2 = new java.lang.Class[r2];	 Catch:{ all -> 0x0020 }
        r3 = 0;	 Catch:{ all -> 0x0020 }
        r4 = android.os.IBinder.class;	 Catch:{ all -> 0x0020 }
        r2[r3] = r4;	 Catch:{ all -> 0x0020 }
        r3 = java.lang.Boolean.TYPE;	 Catch:{ all -> 0x0020 }
        r4 = 1;	 Catch:{ all -> 0x0020 }
        r2[r4] = r3;	 Catch:{ all -> 0x0020 }
        r3 = 2;	 Catch:{ all -> 0x0020 }
        r5 = java.lang.String.class;	 Catch:{ all -> 0x0020 }
        r2[r3] = r5;	 Catch:{ all -> 0x0020 }
        r6 = r6.getDeclaredMethod(r1, r2);	 Catch:{ all -> 0x0020 }
        r6.setAccessible(r4);	 Catch:{ all -> 0x0020 }
        return r6;
    L_0x0020:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getPerformStopActivity3Params(java.lang.Class):java.lang.reflect.Method");
    }

    private static java.lang.reflect.Method getPerformStopActivity2Params(java.lang.Class<?> r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r5 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = "performStopActivity";	 Catch:{ all -> 0x001b }
        r2 = 2;	 Catch:{ all -> 0x001b }
        r2 = new java.lang.Class[r2];	 Catch:{ all -> 0x001b }
        r3 = 0;	 Catch:{ all -> 0x001b }
        r4 = android.os.IBinder.class;	 Catch:{ all -> 0x001b }
        r2[r3] = r4;	 Catch:{ all -> 0x001b }
        r3 = java.lang.Boolean.TYPE;	 Catch:{ all -> 0x001b }
        r4 = 1;	 Catch:{ all -> 0x001b }
        r2[r4] = r3;	 Catch:{ all -> 0x001b }
        r5 = r5.getDeclaredMethod(r1, r2);	 Catch:{ all -> 0x001b }
        r5.setAccessible(r4);	 Catch:{ all -> 0x001b }
        return r5;
    L_0x001b:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getPerformStopActivity2Params(java.lang.Class):java.lang.reflect.Method");
    }

    private static boolean needsRelaunchCall() {
        int i = VERSION.SDK_INT;
        if (i != 26) {
            if (i != 27) {
                return false;
            }
        }
        return true;
    }

    private static java.lang.reflect.Method getRequestRelaunchActivityMethod(java.lang.Class<?> r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = needsRelaunchCall();
        r1 = 0;
        if (r0 == 0) goto L_0x0046;
    L_0x0007:
        if (r6 != 0) goto L_0x000a;
    L_0x0009:
        goto L_0x0046;
    L_0x000a:
        r0 = "requestRelaunchActivity";	 Catch:{ all -> 0x0046 }
        r2 = 9;	 Catch:{ all -> 0x0046 }
        r2 = new java.lang.Class[r2];	 Catch:{ all -> 0x0046 }
        r3 = 0;	 Catch:{ all -> 0x0046 }
        r4 = android.os.IBinder.class;	 Catch:{ all -> 0x0046 }
        r2[r3] = r4;	 Catch:{ all -> 0x0046 }
        r3 = java.util.List.class;	 Catch:{ all -> 0x0046 }
        r4 = 1;	 Catch:{ all -> 0x0046 }
        r2[r4] = r3;	 Catch:{ all -> 0x0046 }
        r3 = 2;	 Catch:{ all -> 0x0046 }
        r5 = java.util.List.class;	 Catch:{ all -> 0x0046 }
        r2[r3] = r5;	 Catch:{ all -> 0x0046 }
        r3 = 3;	 Catch:{ all -> 0x0046 }
        r5 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x0046 }
        r2[r3] = r5;	 Catch:{ all -> 0x0046 }
        r3 = 4;	 Catch:{ all -> 0x0046 }
        r5 = java.lang.Boolean.TYPE;	 Catch:{ all -> 0x0046 }
        r2[r3] = r5;	 Catch:{ all -> 0x0046 }
        r3 = 5;	 Catch:{ all -> 0x0046 }
        r5 = android.content.res.Configuration.class;	 Catch:{ all -> 0x0046 }
        r2[r3] = r5;	 Catch:{ all -> 0x0046 }
        r3 = 6;	 Catch:{ all -> 0x0046 }
        r5 = android.content.res.Configuration.class;	 Catch:{ all -> 0x0046 }
        r2[r3] = r5;	 Catch:{ all -> 0x0046 }
        r3 = 7;	 Catch:{ all -> 0x0046 }
        r5 = java.lang.Boolean.TYPE;	 Catch:{ all -> 0x0046 }
        r2[r3] = r5;	 Catch:{ all -> 0x0046 }
        r3 = 8;	 Catch:{ all -> 0x0046 }
        r5 = java.lang.Boolean.TYPE;	 Catch:{ all -> 0x0046 }
        r2[r3] = r5;	 Catch:{ all -> 0x0046 }
        r6 = r6.getDeclaredMethod(r0, r2);	 Catch:{ all -> 0x0046 }
        r6.setAccessible(r4);	 Catch:{ all -> 0x0046 }
        return r6;
    L_0x0046:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getRequestRelaunchActivityMethod(java.lang.Class):java.lang.reflect.Method");
    }

    private static java.lang.reflect.Field getMainThreadField() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.app.Activity.class;	 Catch:{ all -> 0x000d }
        r1 = "mMainThread";	 Catch:{ all -> 0x000d }
        r0 = r0.getDeclaredField(r1);	 Catch:{ all -> 0x000d }
        r1 = 1;	 Catch:{ all -> 0x000d }
        r0.setAccessible(r1);	 Catch:{ all -> 0x000d }
        return r0;
    L_0x000d:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getMainThreadField():java.lang.reflect.Field");
    }

    private static java.lang.reflect.Field getTokenField() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.app.Activity.class;	 Catch:{ all -> 0x000d }
        r1 = "mToken";	 Catch:{ all -> 0x000d }
        r0 = r0.getDeclaredField(r1);	 Catch:{ all -> 0x000d }
        r1 = 1;	 Catch:{ all -> 0x000d }
        r0.setAccessible(r1);	 Catch:{ all -> 0x000d }
        return r0;
    L_0x000d:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getTokenField():java.lang.reflect.Field");
    }

    private static java.lang.Class<?> getActivityThreadClass() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "android.app.ActivityThread";	 Catch:{ all -> 0x0007 }
        r0 = java.lang.Class.forName(r0);	 Catch:{ all -> 0x0007 }
        return r0;
    L_0x0007:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getActivityThreadClass():java.lang.Class<?>");
    }
}
