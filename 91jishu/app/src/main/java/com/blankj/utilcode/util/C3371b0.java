package com.blankj.utilcode.util;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Window;
import androidx.lifecycle.AbstractC0618e;
import com.blankj.utilcode.util.C3365a0;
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
public final class C3371b0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    static final C3371b0 f13710a = new C3371b0();

    /* renamed from: b */
    private static final Activity f13711b = new Activity();

    /* renamed from: c */
    private final LinkedList<Activity> f13712c = new LinkedList<>();

    /* renamed from: d */
    private final List<C3365a0.AbstractC3368c> f13713d = new CopyOnWriteArrayList();

    /* renamed from: e */
    private final Map<Activity, List<C3365a0.C3366a>> f13714e = new ConcurrentHashMap();

    /* renamed from: f */
    private int f13715f = 0;

    /* renamed from: g */
    private int f13716g = 0;

    /* renamed from: h */
    private boolean f13717h = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b0$a */
    /* loaded from: classes.dex */
    public class RunnableC3372a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13718a;

        /* renamed from: b */
        final /* synthetic */ C3365a0.C3366a f13719b;

        RunnableC3372a(Activity activity, C3365a0.C3366a c3366a) {
            this.f13718a = activity;
            this.f13719b = c3366a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3371b0.this.m14454e(this.f13718a, this.f13719b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b0$b */
    /* loaded from: classes.dex */
    public class RunnableC3373b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13721a;

        /* renamed from: b */
        final /* synthetic */ C3365a0.C3366a f13722b;

        RunnableC3373b(Activity activity, C3365a0.C3366a c3366a) {
            this.f13721a = activity;
            this.f13722b = c3366a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3371b0.this.m14439t(this.f13721a, this.f13722b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b0$c */
    /* loaded from: classes.dex */
    public class RunnableC3374c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f13724a;

        /* renamed from: b */
        final /* synthetic */ Object f13725b;

        RunnableC3374c(Activity activity, Object obj) {
            this.f13724a = activity;
            this.f13725b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Window window = this.f13724a.getWindow();
                if (window == null) {
                    return;
                }
                window.setSoftInputMode(((Integer) this.f13725b).intValue());
            } catch (Exception unused) {
            }
        }
    }

    C3371b0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m14454e(Activity activity, C3365a0.C3366a c3366a) {
        List<C3365a0.C3366a> list = this.f13714e.get(activity);
        if (list == null) {
            list = new CopyOnWriteArrayList<>();
            this.f13714e.put(activity, list);
        } else if (list.contains(c3366a)) {
            return;
        }
        list.add(c3366a);
    }

    /* renamed from: f */
    private void m14453f(Activity activity, AbstractC0618e.EnumC0619a enumC0619a) {
        m14452g(activity, enumC0619a, this.f13714e.get(activity));
        m14452g(activity, enumC0619a, this.f13714e.get(f13711b));
    }

    /* renamed from: g */
    private void m14452g(Activity activity, AbstractC0618e.EnumC0619a enumC0619a, List<C3365a0.C3366a> list) {
        if (list == null) {
            return;
        }
        for (C3365a0.C3366a c3366a : list) {
            c3366a.m14468g(activity, enumC0619a);
            if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_CREATE)) {
                c3366a.mo14474a(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_START)) {
                c3366a.m14470e(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_RESUME)) {
                c3366a.m14471d(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_PAUSE)) {
                c3366a.m14472c(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_STOP)) {
                c3366a.m14469f(activity);
            } else if (enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_DESTROY)) {
                c3366a.m14473b(activity);
            }
        }
        if (!enumC0619a.equals(AbstractC0618e.EnumC0619a.ON_DESTROY)) {
            return;
        }
        this.f13714e.remove(activity);
    }

    /* renamed from: h */
    private List<Activity> m14451h() {
        Object obj;
        LinkedList linkedList = new LinkedList();
        Activity activity = null;
        try {
            Object m14449j = m14449j();
            Field declaredField = m14449j.getClass().getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            obj = declaredField.get(m14449j);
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
    private Object m14449j() {
        Object m14448k = m14448k();
        return m14448k != null ? m14448k : m14447l();
    }

    /* renamed from: k */
    private Object m14448k() {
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
    private Object m14447l() {
        try {
            return Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.e("UtilsActivityLifecycle", "getActivityThreadInActivityThreadStaticMethod: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: p */
    private void m14443p(Activity activity, boolean z) {
        if (this.f13713d.isEmpty()) {
            return;
        }
        for (C3365a0.AbstractC3368c abstractC3368c : this.f13713d) {
            if (z) {
                abstractC3368c.m14467a(activity);
            } else {
                abstractC3368c.m14466b(activity);
            }
        }
    }

    /* renamed from: q */
    private void m14442q(Activity activity, boolean z) {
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
                C3376c0.m14429G(new RunnableC3374c(activity, tag), 100L);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m14439t(Activity activity, C3365a0.C3366a c3366a) {
        List<C3365a0.C3366a> list = this.f13714e.get(activity);
        if (list == null || list.isEmpty()) {
            return;
        }
        list.remove(c3366a);
    }

    /* renamed from: u */
    private static void m14438u() {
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
    private void m14437v(Activity activity) {
        if (this.f13712c.contains(activity)) {
            if (this.f13712c.getFirst().equals(activity)) {
                return;
            }
            this.f13712c.remove(activity);
        }
        this.f13712c.addFirst(activity);
    }

    /* renamed from: c */
    void m14456c(Activity activity, C3365a0.C3366a c3366a) {
        if (activity == null || c3366a == null) {
            return;
        }
        C3376c0.m14430F(new RunnableC3372a(activity, c3366a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m14455d(C3365a0.C3366a c3366a) {
        m14456c(f13711b, c3366a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public List<Activity> m14450i() {
        if (!this.f13712c.isEmpty()) {
            return new LinkedList(this.f13712c);
        }
        this.f13712c.addAll(m14451h());
        return new LinkedList(this.f13712c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public Application m14446m() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object invoke = cls.getMethod("getApplication", new Class[0]).invoke(m14449j(), new Object[0]);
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
    public void m14445n(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public boolean m14444o() {
        return !this.f13717h;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        if (this.f13712c.size() == 0) {
            m14443p(activity, true);
        }
        C3389m.m14367a(activity);
        m14438u();
        m14437v(activity);
        m14453f(activity, AbstractC0618e.EnumC0619a.ON_CREATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        this.f13712c.remove(activity);
        C3376c0.m14421e(activity);
        m14453f(activity, AbstractC0618e.EnumC0619a.ON_DESTROY);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        m14453f(activity, AbstractC0618e.EnumC0619a.ON_PAUSE);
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
        m14437v(activity);
        if (this.f13717h) {
            this.f13717h = false;
            m14443p(activity, true);
        }
        m14442q(activity, false);
        m14453f(activity, AbstractC0618e.EnumC0619a.ON_RESUME);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        Objects.requireNonNull(bundle, "Argument 'outState' of type Bundle (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Objects.requireNonNull(activity, "Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        if (!this.f13717h) {
            m14437v(activity);
        }
        int i = this.f13716g;
        if (i < 0) {
            this.f13716g = i + 1;
        } else {
            this.f13715f++;
        }
        m14453f(activity, AbstractC0618e.EnumC0619a.ON_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.f13716g--;
        } else {
            int i = this.f13715f - 1;
            this.f13715f = i;
            if (i <= 0) {
                this.f13717h = true;
                m14443p(activity, false);
            }
        }
        m14442q(activity, true);
        m14453f(activity, AbstractC0618e.EnumC0619a.ON_STOP);
    }

    /* renamed from: r */
    void m14441r(Activity activity, C3365a0.C3366a c3366a) {
        if (activity == null || c3366a == null) {
            return;
        }
        C3376c0.m14430F(new RunnableC3373b(activity, c3366a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m14440s(C3365a0.C3366a c3366a) {
        m14441r(f13711b, c3366a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w */
    public void m14436w(Application application) {
        this.f13712c.clear();
        application.unregisterActivityLifecycleCallbacks(this);
    }
}
