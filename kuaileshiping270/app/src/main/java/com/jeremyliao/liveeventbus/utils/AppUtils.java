package com.jeremyliao.liveeventbus.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.FileProvider;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public final class AppUtils {
    public static final OooO00o OooO00o = new OooO00o();
    @SuppressLint({"StaticFieldLeak"})
    public static Application OooO0O0;

    /* loaded from: classes6.dex */
    public static final class FileProvider4UtilCode extends FileProvider {
        @Override // androidx.core.content.FileProvider, android.content.ContentProvider
        public boolean onCreate() {
            AppUtils.OooO0Oo(getContext());
            return true;
        }
    }

    /* loaded from: classes6.dex */
    public static class OooO00o implements Application.ActivityLifecycleCallbacks {
        public final LinkedList<Activity> OooO0Oo = new LinkedList<>();
        public final Map<Object, OooO0OO> OooO0o0 = new HashMap();
        public final Map<Activity, Set<OooO0O0>> OooO0o = new HashMap();
        public int OooO0oO = 0;
        public int OooO0oo = 0;
        public boolean OooO = false;

        public static void OooO0O0(Activity activity) {
            InputMethodManager inputMethodManager;
            if (!(activity == null || (inputMethodManager = (InputMethodManager) AppUtils.OooO00o().getSystemService("input_method")) == null)) {
                String[] strArr = {"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"};
                for (int i = 0; i < 4; i++) {
                    try {
                        Field declaredField = InputMethodManager.class.getDeclaredField(strArr[i]);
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

        public final void OooO00o(Activity activity) {
            Iterator<Map.Entry<Activity, Set<OooO0O0>>> it = this.OooO0o.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Activity, Set<OooO0O0>> next = it.next();
                if (next.getKey() == activity) {
                    for (OooO0O0 oooO0O0 : next.getValue()) {
                        oooO0O0.onActivityDestroyed(activity);
                    }
                    it.remove();
                }
            }
        }

        public final void OooO0OO(boolean z) {
            OooO0OO next;
            if (!this.OooO0o0.isEmpty()) {
                Iterator<OooO0OO> it = this.OooO0o0.values().iterator();
                while (it.hasNext() && (next = it.next()) != null) {
                    if (z) {
                        next.OooO00o();
                    } else {
                        next.OooO0O0();
                    }
                }
            }
        }

        public final void OooO0Oo(Activity activity) {
            if (!"com.blankj.utilcode.util.PermissionUtils$PermissionActivity".equals(activity.getClass().getName())) {
                if (!this.OooO0Oo.contains(activity)) {
                    this.OooO0Oo.addLast(activity);
                } else if (!this.OooO0Oo.getLast().equals(activity)) {
                    this.OooO0Oo.remove(activity);
                    this.OooO0Oo.addLast(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            OooO0Oo(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            this.OooO0Oo.remove(activity);
            OooO00o(activity);
            OooO0O0(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            OooO0Oo(activity);
            if (this.OooO) {
                this.OooO = false;
                OooO0OO(true);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (!this.OooO) {
                OooO0Oo(activity);
            }
            int i = this.OooO0oo;
            if (i < 0) {
                this.OooO0oo = i + 1;
            } else {
                this.OooO0oO++;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (activity.isChangingConfigurations()) {
                this.OooO0oo--;
                return;
            }
            int i = this.OooO0oO - 1;
            this.OooO0oO = i;
            if (i <= 0) {
                this.OooO = true;
                OooO0OO(false);
            }
        }
    }

    /* loaded from: classes6.dex */
    public interface OooO0O0 {
        void onActivityDestroyed(Activity activity);
    }

    /* loaded from: classes6.dex */
    public interface OooO0OO {
        void OooO00o();

        void OooO0O0();
    }

    public static Application OooO00o() {
        Application application = OooO0O0;
        if (application != null) {
            return application;
        }
        Application OooO0O02 = OooO0O0();
        OooO0OO(OooO0O02);
        return OooO0O02;
    }

    public static Application OooO0O0() {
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

    public static void OooO0OO(Application application) {
        if (OooO0O0 == null) {
            if (application == null) {
                OooO0O0 = OooO0O0();
            } else {
                OooO0O0 = application;
            }
            OooO0O0.registerActivityLifecycleCallbacks(OooO00o);
        } else if (application != null && application.getClass() != OooO0O0.getClass()) {
            OooO0O0.unregisterActivityLifecycleCallbacks(OooO00o);
            OooO00o.OooO0Oo.clear();
            OooO0O0 = application;
            application.registerActivityLifecycleCallbacks(OooO00o);
        }
    }

    public static void OooO0Oo(Context context) {
        if (context == null) {
            OooO0OO(OooO0O0());
        } else {
            OooO0OO((Application) context.getApplicationContext());
        }
    }
}
