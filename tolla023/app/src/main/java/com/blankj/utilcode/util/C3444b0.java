package com.blankj.utilcode.util;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import androidx.lifecycle.AbstractC0618e;
import com.blankj.utilcode.util.C3438a0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.blankj.utilcode.util.b0 */
/* loaded from: classes.dex */
public final class C3444b0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    static final C3444b0 f13883a = new C3444b0();

    /* renamed from: b */
    private static final Activity f13884b = new Activity();

    /* renamed from: c */
    private final LinkedList<Activity> f13885c = new LinkedList<>();

    /* renamed from: d */
    private final List<C3438a0.AbstractC3441c> f13886d = new CopyOnWriteArrayList();

    /* renamed from: e */
    private final Map<Activity, List<C3438a0.C3439a>> f13887e = new ConcurrentHashMap();

    /* renamed from: f */
    private int f13888f = 0;

    /* renamed from: g */
    private int f13889g = 0;

    /* renamed from: h */
    private boolean f13890h = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b0$a */
    /* loaded from: classes.dex */
    public class RunnableC3445a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13891a;

        /* renamed from: b */
        final /* synthetic */ C3438a0.C3439a f13892b;

        RunnableC3445a(Activity activity, C3438a0.C3439a c3439a) {
            this.f13891a = activity;
            this.f13892b = c3439a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3444b0.this.m15364e(this.f13891a, this.f13892b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b0$b */
    /* loaded from: classes.dex */
    public class RunnableC3446b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13894a;

        /* renamed from: b */
        final /* synthetic */ C3438a0.C3439a f13895b;

        RunnableC3446b(Activity activity, C3438a0.C3439a c3439a) {
            this.f13894a = activity;
            this.f13895b = c3439a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3444b0.this.m15349t(this.f13894a, this.f13895b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b0$c */
    /* loaded from: classes.dex */
    public class RunnableC3447c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13897a;

        /* renamed from: b */
        final /* synthetic */ Object f13898b;

        RunnableC3447c(Activity activity, Object obj) {
            this.f13897a = activity;
            this.f13898b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Window window = this.f13897a.getWindow();
                if (window == null) {
                    return;
                }
                window.setSoftInputMode(((Integer) this.f13898b).intValue());
            } catch (Exception unused) {
            }
        }
    }

    C3444b0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m15364e(Activity activity, C3438a0.C3439a c3439a) {
        List<C3438a0.C3439a> list = this.f13887e.get(activity);
        if (list == null) {
            list = new CopyOnWriteArrayList<>();
            this.f13887e.put(activity, list);
        } else if (list.contains(c3439a)) {
            return;
        }
        list.add(c3439a);
    }

    /* renamed from: f */
    private void m15363f(Activity activity, AbstractC0618e.EnumC0619a enumC0619a) {
        m15362g(activity, enumC0619a, this.f13887e.get(activity));
        m15362g(activity, enumC0619a, this.f13887e.get(f13884b));
    }

    /* renamed from: g */
    private void m15362g(Activity activity, AbstractC0618e.EnumC0619a enumC0619a, List<C3438a0.C3439a> list) {
        if (list == null) {
            return;
        }
        for (C3438a0.C3439a c3439a : list) {
            c3439a.m15378g(activity, enumC0619a);
            if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_CREATE)) {
                c3439a.mo15384a(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_START)) {
                c3439a.m15380e(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_RESUME)) {
                c3439a.m15381d(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_PAUSE)) {
                c3439a.m15382c(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_STOP)) {
                c3439a.m15379f(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_DESTROY)) {
                c3439a.m15383b(activity);
            }
        }
        if (!enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_DESTROY)) {
            return;
        }
        this.f13887e.remove(activity);
    }

    /* renamed from: h */
    private List<Activity> m15361h() {
        Object obj;
        LinkedList linkedList = new LinkedList();
        Activity activity = null;
        try {
            Object m15359j = m15359j();
            Field declaredField = m15359j.getClass().getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            obj = declaredField.get(m15359j);
        } catch (Exception e) {
            Log.e("UtilsActivityLifecycle", "getActivitiesByReflect: " + e.getMessage());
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
                }
            }
            linkedList.add(activity2);
        }
        if (activity != null) {
            linkedList.addFirst(activity);
        }
        return linkedList;
    }

    /* renamed from: j */
    private Object m15359j() {
        Object m15358k = m15358k();
        return m15358k != null ? m15358k : m15357l();
    }

    /* renamed from: k */
    private Object m15358k() {
        try {
            Field declaredField = Class.forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception e) {
            Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticField: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: l */
    private Object m15357l() {
        try {
            return Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticMethod: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: p */
    private void m15353p(Activity activity, boolean z) {
        if (this.f13886d.isEmpty()) {
            return;
        }
        for (C3438a0.AbstractC3441c abstractC3441c : this.f13886d) {
            if (z) {
                abstractC3441c.m15377a(activity);
            } else {
                abstractC3441c.m15376b(activity);
            }
        }
    }

    /* renamed from: q */
    private void m15352q(Activity activity, boolean z) {
        try {
            if (z) {
                Window window = activity.getWindow();
                window.getDecorView().setTag(-123, Integer.valueOf(window.getAttributes().softInputMode));
                window.setSoftInputMode(3);
            } else {
                Object tag = activity.getWindow().getDecorView().getTag(-123);
                if (!(tag instanceof Integer)) {
                    return;
                }
                C3449c0.m15338H(new RunnableC3447c(activity, tag), 100L);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m15349t(Activity activity, C3438a0.C3439a c3439a) {
        List<C3438a0.C3439a> list = this.f13887e.get(activity);
        if (list == null || list.isEmpty()) {
            return;
        }
        list.remove(c3439a);
    }

    /* renamed from: u */
    private static void m15348u() {
        if (Build.VERSION.SDK_INT < 26 || !ValueAnimator.areAnimatorsEnabled()) {
            try {
                Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
                declaredField.setAccessible(true);
                if (((Float) declaredField.get(null)).floatValue() != 0.0f) {
                    return;
                }
                declaredField.set(null, Float.valueOf(1.0f));
                Log.i("UtilsActivityLifecycle", "setAnimatorsEnabled: Animators are enabled now!");
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: v */
    private void m15347v(Activity activity) {
        if (this.f13885c.contains(activity)) {
            if (this.f13885c.getFirst().equals(activity)) {
                return;
            }
            this.f13885c.remove(activity);
        }
        this.f13885c.addFirst(activity);
    }

    /* renamed from: c */
    void m15366c(Activity activity, C3438a0.C3439a c3439a) {
        if (activity == null || c3439a == null) {
            return;
        }
        C3449c0.m15339G(new RunnableC3445a(activity, c3439a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m15365d(C3438a0.C3439a c3439a) {
        m15366c(f13884b, c3439a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public List<Activity> m15360i() {
        if (!this.f13885c.isEmpty()) {
            return new LinkedList(this.f13885c);
        }
        this.f13885c.addAll(m15361h());
        return new LinkedList(this.f13885c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public Application m15356m() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object invoke = cls.getMethod("getApplication", new Class[0]).invoke(m15359j(), new Object[0]);
            if (invoke != null) {
                return (Application) invoke;
            }
            return null;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void m15355n(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public boolean m15354o() {
        return !this.f13890h;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        if (this.f13885c.size() == 0) {
            m15353p(activity, true);
        }
        C3462m.m15278a(activity);
        m15348u();
        m15347v(activity);
        m15363f(activity, AbstractC0618e.EnumC0619a.ON_CREATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        this.f13885c.remove(activity);
        C3449c0.m15330e(activity);
        m15363f(activity, AbstractC0618e.EnumC0619a.ON_DESTROY);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        m15363f(activity, AbstractC0618e.EnumC0619a.ON_PAUSE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostDestroyed(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostPaused(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        Objects.requireNonNull(bundle, "Argument 'outState' of type Bundle (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStopped(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreResumed(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        Objects.requireNonNull(bundle, "Argument 'outState' of type Bundle (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStopped(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        m15347v(activity);
        if (this.f13890h) {
            this.f13890h = false;
            m15353p(activity, true);
        }
        m15352q(activity, false);
        m15363f(activity, AbstractC0618e.EnumC0619a.ON_RESUME);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        Objects.requireNonNull(bundle, "Argument 'outState' of type Bundle (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        if (!this.f13890h) {
            m15347v(activity);
        }
        int i = this.f13889g;
        if (i < 0) {
            this.f13889g = i + 1;
        } else {
            this.f13888f++;
        }
        m15363f(activity, AbstractC0618e.EnumC0619a.ON_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.f13889g--;
        } else {
            int i = this.f13888f - 1;
            this.f13888f = i;
            if (i <= 0) {
                this.f13890h = true;
                m15353p(activity, false);
            }
        }
        m15352q(activity, true);
        m15363f(activity, AbstractC0618e.EnumC0619a.ON_STOP);
    }

    /* renamed from: r */
    void m15351r(Activity activity, C3438a0.C3439a c3439a) {
        if (activity == null || c3439a == null) {
            return;
        }
        C3449c0.m15339G(new RunnableC3446b(activity, c3439a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m15350s(C3438a0.C3439a c3439a) {
        m15351r(f13884b, c3439a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w */
    public void m15346w(Application application) {
        this.f13885c.clear();
        application.unregisterActivityLifecycleCallbacks(this);
    }
}
