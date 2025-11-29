package com.blankj.utilcode.util;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import androidx.lifecycle.AbstractC0605e;
import com.blankj.utilcode.util.C3347a0;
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
public final class C3353b0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    static final C3353b0 f13704a = new C3353b0();

    /* renamed from: b */
    private static final Activity f13705b = new Activity();

    /* renamed from: c */
    private final LinkedList<Activity> f13706c = new LinkedList<>();

    /* renamed from: d */
    private final List<C3347a0.AbstractC3350c> f13707d = new CopyOnWriteArrayList();

    /* renamed from: e */
    private final Map<Activity, List<C3347a0.C3348a>> f13708e = new ConcurrentHashMap();

    /* renamed from: f */
    private int f13709f = 0;

    /* renamed from: g */
    private int f13710g = 0;

    /* renamed from: h */
    private boolean f13711h = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b0$a */
    /* loaded from: classes.dex */
    public class RunnableC3354a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13712a;

        /* renamed from: b */
        final /* synthetic */ C3347a0.C3348a f13713b;

        RunnableC3354a(Activity activity, C3347a0.C3348a c3348a) {
            this.f13712a = activity;
            this.f13713b = c3348a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3353b0.this.m15368e(this.f13712a, this.f13713b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b0$b */
    /* loaded from: classes.dex */
    public class RunnableC3355b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13715a;

        /* renamed from: b */
        final /* synthetic */ C3347a0.C3348a f13716b;

        RunnableC3355b(Activity activity, C3347a0.C3348a c3348a) {
            this.f13715a = activity;
            this.f13716b = c3348a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3353b0.this.m15377t(this.f13715a, this.f13716b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b0$c */
    /* loaded from: classes.dex */
    public class RunnableC3356c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13718a;

        /* renamed from: b */
        final /* synthetic */ Object f13719b;

        RunnableC3356c(Activity activity, Object obj) {
            this.f13718a = activity;
            this.f13719b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Window window = this.f13718a.getWindow();
                if (window == null) {
                    return;
                }
                window.setSoftInputMode(((Integer) this.f13719b).intValue());
            } catch (Exception unused) {
            }
        }
    }

    C3353b0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m15368e(Activity activity, C3347a0.C3348a c3348a) {
        List<C3347a0.C3348a> list = this.f13708e.get(activity);
        if (list == null) {
            list = new CopyOnWriteArrayList<>();
            this.f13708e.put(activity, list);
        } else if (list.contains(c3348a)) {
            return;
        }
        list.add(c3348a);
    }

    /* renamed from: f */
    private void m15369f(Activity activity, AbstractC0605e.EnumC0606a enumC0606a) {
        m15370g(activity, enumC0606a, this.f13708e.get(activity));
        m15370g(activity, enumC0606a, this.f13708e.get(f13705b));
    }

    /* renamed from: g */
    private void m15370g(Activity activity, AbstractC0605e.EnumC0606a enumC0606a, List<C3347a0.C3348a> list) {
        if (list == null) {
            return;
        }
        for (C3347a0.C3348a c3348a : list) {
            c3348a.mo12613g(activity, enumC0606a);
            if (enumC0606a.equals(AbstractC0605e.EnumC0606a.ON_CREATE)) {
                c3348a.mo12592a(activity);
            } else if (enumC0606a.equals(AbstractC0605e.EnumC0606a.ON_START)) {
                c3348a.mo12611e(activity);
            } else if (enumC0606a.equals(AbstractC0605e.EnumC0606a.ON_RESUME)) {
                c3348a.mo12610d(activity);
            } else if (enumC0606a.equals(AbstractC0605e.EnumC0606a.ON_PAUSE)) {
                c3348a.mo12609c(activity);
            } else if (enumC0606a.equals(AbstractC0605e.EnumC0606a.ON_STOP)) {
                c3348a.mo12612f(activity);
            } else if (enumC0606a.equals(AbstractC0605e.EnumC0606a.ON_DESTROY)) {
                c3348a.mo12608b(activity);
            }
        }
        if (!enumC0606a.equals(AbstractC0605e.EnumC0606a.ON_DESTROY)) {
            return;
        }
        this.f13708e.remove(activity);
    }

    /* renamed from: h */
    private List<Activity> m15371h() {
        Object obj;
        LinkedList linkedList = new LinkedList();
        Activity activity = null;
        try {
            Object m15372j = m15372j();
            Field declaredField = m15372j.getClass().getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            obj = declaredField.get(m15372j);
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
    private Object m15372j() {
        Object m15373k = m15373k();
        return m15373k != null ? m15373k : m15374l();
    }

    /* renamed from: k */
    private Object m15373k() {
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
    private Object m15374l() {
        try {
            return Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticMethod: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: p */
    private void m15375p(Activity activity, boolean z) {
        if (this.f13707d.isEmpty()) {
            return;
        }
        for (C3347a0.AbstractC3350c abstractC3350c : this.f13707d) {
            if (z) {
                abstractC3350c.mo12615a(activity);
            } else {
                abstractC3350c.mo12616b(activity);
            }
        }
    }

    /* renamed from: q */
    private void m15376q(Activity activity, boolean z) {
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
                C3358c0.m15395G(new RunnableC3356c(activity, tag), 100L);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m15377t(Activity activity, C3347a0.C3348a c3348a) {
        List<C3347a0.C3348a> list = this.f13708e.get(activity);
        if (list == null || list.isEmpty()) {
            return;
        }
        list.remove(c3348a);
    }

    /* renamed from: u */
    private static void m15378u() {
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
    private void m15379v(Activity activity) {
        if (this.f13706c.contains(activity)) {
            if (this.f13706c.getFirst().equals(activity)) {
                return;
            }
            this.f13706c.remove(activity);
        }
        this.f13706c.addFirst(activity);
    }

    /* renamed from: c */
    void mo12618c(Activity activity, C3347a0.C3348a c3348a) {
        if (activity == null || c3348a == null) {
            return;
        }
        C3358c0.m15394F(new RunnableC3354a(activity, c3348a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo12619d(C3347a0.C3348a c3348a) {
        mo12618c(f13705b, c3348a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public List<Activity> mo12620i() {
        if (!this.f13706c.isEmpty()) {
            return new LinkedList(this.f13706c);
        }
        this.f13706c.addAll(m15371h());
        return new LinkedList(this.f13706c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public Application mo12621m() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object invoke = cls.getMethod("getApplication", new Class[0]).invoke(m15372j(), new Object[0]);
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
    public void mo12622n(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public boolean mo12623o() {
        return !this.f13711h;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        if (this.f13706c.size() == 0) {
            m15375p(activity, true);
        }
        C3371m.m15457a(activity);
        m15378u();
        m15379v(activity);
        m15369f(activity, AbstractC0605e.EnumC0606a.ON_CREATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        this.f13706c.remove(activity);
        C3358c0.m15403e(activity);
        m15369f(activity, AbstractC0605e.EnumC0606a.ON_DESTROY);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        m15369f(activity, AbstractC0605e.EnumC0606a.ON_PAUSE);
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
        m15379v(activity);
        if (this.f13711h) {
            this.f13711h = false;
            m15375p(activity, true);
        }
        m15376q(activity, false);
        m15369f(activity, AbstractC0605e.EnumC0606a.ON_RESUME);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        Objects.requireNonNull(bundle, "Argument 'outState' of type Bundle (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        if (!this.f13711h) {
            m15379v(activity);
        }
        int i = this.f13710g;
        if (i < 0) {
            this.f13710g = i + 1;
        } else {
            this.f13709f++;
        }
        m15369f(activity, AbstractC0605e.EnumC0606a.ON_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.f13710g--;
        } else {
            int i = this.f13709f - 1;
            this.f13709f = i;
            if (i <= 0) {
                this.f13711h = true;
                m15375p(activity, false);
            }
        }
        m15376q(activity, true);
        m15369f(activity, AbstractC0605e.EnumC0606a.ON_STOP);
    }

    /* renamed from: r */
    void mo12645r(Activity activity, C3347a0.C3348a c3348a) {
        if (activity == null || c3348a == null) {
            return;
        }
        C3358c0.m15394F(new RunnableC3355b(activity, c3348a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void mo12646s(C3347a0.C3348a c3348a) {
        mo12645r(f13705b, c3348a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w */
    public void mo12647w(Application application) {
        this.f13706c.clear();
        application.unregisterActivityLifecycleCallbacks(this);
    }
}
