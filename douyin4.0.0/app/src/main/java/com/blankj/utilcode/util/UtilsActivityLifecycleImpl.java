package com.blankj.utilcode.util;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.C1973bg;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.blankj.utilcode.util.bh */
/* loaded from: classes.dex */
public final class UtilsActivityLifecycleImpl implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    static final UtilsActivityLifecycleImpl f12788a = new UtilsActivityLifecycleImpl();

    /* renamed from: b */
    private final LinkedList<Activity> f12789b = new LinkedList<>();

    /* renamed from: c */
    private final List<C1973bg.AbstractC1977d> f12790c = new ArrayList();

    /* renamed from: d */
    private final Map<Activity, List<C1973bg.C1974a>> f12791d = new ConcurrentHashMap();

    /* renamed from: e */
    private int f12792e = 0;

    /* renamed from: f */
    private int f12793f = 0;

    /* renamed from: g */
    private boolean f12794g = false;

    UtilsActivityLifecycleImpl() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29972a(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m29964b(Application application) {
        this.f12789b.clear();
        application.unregisterActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Activity m29977a() {
        for (Activity activity : m29968b()) {
            if (UtilsBridge.m29908b(activity)) {
                return activity;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public List<Activity> m29968b() {
        if (!this.f12789b.isEmpty()) {
            return this.f12789b;
        }
        this.f12789b.addAll(m29959d());
        return this.f12789b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29971a(C1973bg.AbstractC1977d dVar) {
        this.f12790c.add(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m29963b(C1973bg.AbstractC1977d dVar) {
        this.f12790c.remove(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29974a(final Activity activity, final C1973bg.C1974a aVar) {
        if (activity != null && aVar != null) {
            UtilsBridge.m29926a(new Runnable() { // from class: com.blankj.utilcode.util.bh.1
                @Override // java.lang.Runnable
                public void run() {
                    UtilsActivityLifecycleImpl.this.m29960c(activity, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Application m29961c() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object invoke = cls.getMethod("getApplication", new Class[0]).invoke(m29957e(), new Object[0]);
            if (invoke == null) {
                return null;
            }
            return (Application) invoke;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m29960c(Activity activity, C1973bg.C1974a aVar) {
        List<C1973bg.C1974a> list = this.f12791d.get(activity);
        if (list == null) {
            list = new ArrayList<>();
            this.f12791d.put(activity, list);
        } else if (list.contains(aVar)) {
            return;
        }
        list.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29976a(final Activity activity) {
        if (activity != null) {
            UtilsBridge.m29926a(new Runnable() { // from class: com.blankj.utilcode.util.bh.2
                @Override // java.lang.Runnable
                public void run() {
                    UtilsActivityLifecycleImpl.this.f12791d.remove(activity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m29966b(final Activity activity, final C1973bg.C1974a aVar) {
        if (activity != null && aVar != null) {
            UtilsBridge.m29926a(new Runnable() { // from class: com.blankj.utilcode.util.bh.3
                @Override // java.lang.Runnable
                public void run() {
                    UtilsActivityLifecycleImpl.this.m29958d(activity, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m29958d(Activity activity, C1973bg.C1974a aVar) {
        List<C1973bg.C1974a> list = this.f12791d.get(activity);
        if (list != null && !list.isEmpty()) {
            list.remove(aVar);
        }
    }

    /* renamed from: a */
    private void m29975a(Activity activity, Lifecycle.Event event) {
        List<C1973bg.C1974a> list = this.f12791d.get(activity);
        if (list != null) {
            for (C1973bg.C1974a aVar : list) {
                aVar.m29989a(activity, event);
                if (event.equals(Lifecycle.Event.ON_CREATE)) {
                    aVar.m29988b(activity);
                } else if (event.equals(Lifecycle.Event.ON_START)) {
                    aVar.m29987c(activity);
                } else if (event.equals(Lifecycle.Event.ON_RESUME)) {
                    aVar.m29986d(activity);
                } else if (event.equals(Lifecycle.Event.ON_PAUSE)) {
                    aVar.m29985e(activity);
                } else if (event.equals(Lifecycle.Event.ON_STOP)) {
                    aVar.m29984f(activity);
                } else if (event.equals(Lifecycle.Event.ON_DESTROY)) {
                    aVar.mo29990a(activity);
                }
            }
            if (event.equals(Lifecycle.Event.ON_DESTROY)) {
                this.f12791d.remove(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        if (activity != null) {
            UtilsBridge.m29888d(activity);
            m29953i();
            m29967b(activity);
            m29975a(activity, Lifecycle.Event.ON_CREATE);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        if (activity != null) {
            if (!this.f12794g) {
                m29967b(activity);
            }
            int i = this.f12793f;
            if (i < 0) {
                this.f12793f = i + 1;
            } else {
                this.f12792e++;
            }
            m29975a(activity, Lifecycle.Event.ON_START);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        if (activity != null) {
            m29967b(activity);
            if (this.f12794g) {
                this.f12794g = false;
                m29965b(activity, true);
            }
            m29973a(activity, false);
            m29975a(activity, Lifecycle.Event.ON_RESUME);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        if (activity != null) {
            m29975a(activity, Lifecycle.Event.ON_PAUSE);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.f12793f--;
        } else {
            this.f12792e--;
            if (this.f12792e <= 0) {
                this.f12794g = true;
                m29965b(activity, false);
            }
        }
        m29973a(activity, true);
        m29975a(activity, Lifecycle.Event.ON_STOP);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, Bundle bundle) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        if (activity != null) {
            this.f12789b.remove(activity);
            UtilsBridge.m29894c(activity);
            m29975a(activity, Lifecycle.Event.ON_DESTROY);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    private void m29973a(final Activity activity, boolean z) {
        if (z) {
            activity.getWindow().getDecorView().setTag(-123, Integer.valueOf(activity.getWindow().getAttributes().softInputMode));
            activity.getWindow().setSoftInputMode(3);
            return;
        }
        final Object tag = activity.getWindow().getDecorView().getTag(-123);
        if (tag instanceof Integer) {
            UtilsBridge.m29925a(new Runnable() { // from class: com.blankj.utilcode.util.bh.4
                @Override // java.lang.Runnable
                public void run() {
                    Window window = activity.getWindow();
                    if (window != null) {
                        window.setSoftInputMode(((Integer) tag).intValue());
                    }
                }
            }, 100L);
        }
    }

    /* renamed from: b */
    private void m29965b(Activity activity, boolean z) {
        if (!this.f12790c.isEmpty()) {
            for (C1973bg.AbstractC1977d dVar : this.f12790c) {
                if (z) {
                    dVar.m29981a(activity);
                } else {
                    dVar.m29980b(activity);
                }
            }
        }
    }

    /* renamed from: b */
    private void m29967b(Activity activity) {
        if (!this.f12789b.contains(activity)) {
            this.f12789b.addFirst(activity);
        } else if (!this.f12789b.getFirst().equals(activity)) {
            this.f12789b.remove(activity);
            this.f12789b.addFirst(activity);
        }
    }

    /* renamed from: d */
    private List<Activity> m29959d() {
        Object obj;
        LinkedList linkedList = new LinkedList();
        Activity activity = null;
        try {
            Object e = m29957e();
            Field declaredField = e.getClass().getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            obj = declaredField.get(e);
        } catch (Exception e2) {
            Log.e("UtilsActivityLifecycle", "getActivitiesByReflect: " + e2.getMessage());
        }
        if (!(obj instanceof Map)) {
            return linkedList;
        }
        for (Object obj2 : ((Map) obj).values()) {
            Class<?> cls = obj2.getClass();
            Field declaredField2 = cls.getDeclaredField("activity");
            declaredField2.setAccessible(true);
            Activity activity2 = (Activity) declaredField2.get(obj2);
            if (activity == null) {
                Field declaredField3 = cls.getDeclaredField("paused");
                declaredField3.setAccessible(true);
                if (!declaredField3.getBoolean(obj2)) {
                    activity = activity2;
                } else {
                    linkedList.add(activity2);
                }
            } else {
                linkedList.add(activity2);
            }
        }
        if (activity != null) {
            linkedList.addFirst(activity);
        }
        return linkedList;
    }

    /* renamed from: e */
    private Object m29957e() {
        Object f = m29956f();
        if (f != null) {
            return f;
        }
        Object g = m29955g();
        return g != null ? g : m29954h();
    }

    /* renamed from: f */
    private Object m29956f() {
        try {
            Field declaredField = Class.forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception e) {
            Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticField: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: g */
    private Object m29955g() {
        try {
            return Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticMethod: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: h */
    private Object m29954h() {
        try {
            Field declaredField = Application.class.getDeclaredField("mLoadedApk");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(C1973bg.m29992a());
            Field declaredField2 = obj.getClass().getDeclaredField("mActivityThread");
            declaredField2.setAccessible(true);
            return declaredField2.get(obj);
        } catch (Exception e) {
            Log.e("UtilsActivityLifecycle", "getActivityThreadInLoadedApkField: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: i */
    private static void m29953i() {
        if (Build.VERSION.SDK_INT < 26 || !ValueAnimator.areAnimatorsEnabled()) {
            try {
                Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
                declaredField.setAccessible(true);
                if (((Float) declaredField.get(null)).floatValue() == 0.0f) {
                    declaredField.set(null, Float.valueOf(1.0f));
                    Log.i("UtilsActivityLifecycle", "setAnimatorsEnabled: Animators are enabled now!");
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
            }
        }
    }
}
