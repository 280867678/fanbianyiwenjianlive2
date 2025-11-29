package com.github.anzewei.parallaxbacklayout;

import android.app.Activity;
import android.app.Application;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout;

/* compiled from: ParallaxHelper.java */
/* loaded from: classes.dex */
public class c implements Application.ActivityLifecycleCallbacks {
    private static c p0;
    private com.github.anzewei.parallaxbacklayout.b<Activity, C0174c> o0 = new com.github.anzewei.parallaxbacklayout.b<>();

    /* compiled from: ParallaxHelper.java */
    /* loaded from: classes.dex */
    public static class b implements ParallaxBackLayout.b {

        /* renamed from: a  reason: collision with root package name */
        private Activity f4412a;

        /* renamed from: b  reason: collision with root package name */
        private Activity f4413b;

        @Override // com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout.b
        public boolean a() {
            Activity activity = (Activity) c.p0.o0.a((com.github.anzewei.parallaxbacklayout.b) this.f4412a);
            this.f4413b = activity;
            return activity != null;
        }

        @Override // com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout.b
        public void draw(Canvas canvas) {
            Activity activity = this.f4413b;
            if (activity != null) {
                activity.getWindow().getDecorView().requestLayout();
                this.f4413b.getWindow().getDecorView().draw(canvas);
            }
        }

        private b(Activity activity) {
            this.f4412a = activity;
        }
    }

    /* compiled from: ParallaxHelper.java */
    /* renamed from: com.github.anzewei.parallaxbacklayout.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0174c {

        /* renamed from: a  reason: collision with root package name */
        private Activity f4414a;
    }

    private c() {
    }

    public static c b() {
        if (p0 == null) {
            p0 = new c();
        }
        return p0;
    }

    public static ParallaxBackLayout c(Activity activity) {
        return a(activity, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C0174c cVar = new C0174c();
        this.o0.a(activity, cVar);
        cVar.f4414a = activity;
        ParallaxBack a2 = a((Class<? extends Activity>) activity.getClass());
        if (this.o0.a() > 0 && a2 != null) {
            ParallaxBackLayout b2 = b(activity);
            b2.setEdgeFlag(a2.edge().getValue());
            b2.setEdgeMode(a2.edgeMode().getValue());
            b2.a(a2.layout().getValue(), (com.github.anzewei.parallaxbacklayout.e.b) null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.o0.c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    private ParallaxBack a(Class<? extends Activity> cls) {
        while (Activity.class.isAssignableFrom(cls)) {
            ParallaxBack parallaxBack = (ParallaxBack) cls.getAnnotation(ParallaxBack.class);
            if (parallaxBack != null) {
                return parallaxBack;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static ParallaxBackLayout b(Activity activity) {
        ParallaxBackLayout a2 = a(activity, true);
        a2.setEnableGesture(true);
        return a2;
    }

    public static void a(Activity activity) {
        ParallaxBackLayout c2 = c(activity);
        if (c2 != null) {
            c2.setEnableGesture(false);
        }
    }

    public static ParallaxBackLayout a(Activity activity, boolean z) {
        View childAt = ((ViewGroup) activity.getWindow().getDecorView()).getChildAt(0);
        if (childAt instanceof ParallaxBackLayout) {
            return (ParallaxBackLayout) childAt;
        }
        View findViewById = activity.findViewById(R.id.pllayout);
        if (findViewById instanceof ParallaxBackLayout) {
            return (ParallaxBackLayout) findViewById;
        }
        if (!z) {
            return null;
        }
        ParallaxBackLayout parallaxBackLayout = new ParallaxBackLayout(activity);
        parallaxBackLayout.setId(R.id.pllayout);
        parallaxBackLayout.a(activity);
        parallaxBackLayout.setBackgroundView(new b(activity));
        return parallaxBackLayout;
    }
}
