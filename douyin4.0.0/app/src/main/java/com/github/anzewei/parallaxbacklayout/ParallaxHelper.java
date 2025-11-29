package com.github.anzewei.parallaxbacklayout;

import android.app.Activity;
import android.app.Application;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.github.anzewei.parallaxbacklayout.p176a.ITransform;
import com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout;

/* renamed from: com.github.anzewei.parallaxbacklayout.c */
/* loaded from: classes.dex */
public class ParallaxHelper implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static ParallaxHelper f14957a;

    /* renamed from: b */
    private LinkedStack<Activity, C2406b> f14958b = new LinkedStack<>();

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

    /* renamed from: a */
    public static ParallaxHelper m26509a() {
        if (f14957a == null) {
            f14957a = new ParallaxHelper();
        }
        return f14957a;
    }

    private ParallaxHelper() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C2406b bVar = new C2406b();
        this.f14958b.m26512a(activity, bVar);
        bVar.f14961a = activity;
        ParallaxBack a = m26505a((Class<? extends Activity>) activity.getClass());
        if (this.f14958b.m26515a() > 0 && a != null) {
            ParallaxBackLayout b = m26503b(activity);
            b.setEdgeFlag(a.edge().getValue());
            b.setEdgeMode(a.edgeMode().getValue());
            b.m26441a(a.layout().getValue(), (ITransform) null);
        }
    }

    /* renamed from: a */
    private ParallaxBack m26505a(Class<? extends Activity> cls) {
        while (Activity.class.isAssignableFrom(cls)) {
            ParallaxBack parallaxBack = (ParallaxBack) cls.getAnnotation(ParallaxBack.class);
            if (parallaxBack != null) {
                return parallaxBack;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f14958b.m26513a((LinkedStack<Activity, C2406b>) activity);
    }

    /* renamed from: a */
    public static void m26508a(Activity activity) {
        ParallaxBackLayout c = m26502c(activity);
        if (c != null) {
            c.setEnableGesture(false);
        }
    }

    /* renamed from: b */
    public static ParallaxBackLayout m26503b(Activity activity) {
        ParallaxBackLayout a = m26507a(activity, true);
        a.setEnableGesture(true);
        return a;
    }

    /* renamed from: c */
    public static ParallaxBackLayout m26502c(Activity activity) {
        return m26507a(activity, false);
    }

    /* renamed from: a */
    public static ParallaxBackLayout m26507a(Activity activity, boolean z) {
        View childAt = ((ViewGroup) activity.getWindow().getDecorView()).getChildAt(0);
        if (childAt instanceof ParallaxBackLayout) {
            return (ParallaxBackLayout) childAt;
        }
        View findViewById = activity.findViewById(C2401R.C2402id.pllayout);
        if (findViewById instanceof ParallaxBackLayout) {
            return (ParallaxBackLayout) findViewById;
        }
        if (!z) {
            return null;
        }
        ParallaxBackLayout parallaxBackLayout = new ParallaxBackLayout(activity);
        parallaxBackLayout.setId(C2401R.C2402id.pllayout);
        parallaxBackLayout.m26440a(activity);
        parallaxBackLayout.setBackgroundView(new C2405a(activity));
        return parallaxBackLayout;
    }

    /* compiled from: ParallaxHelper.java */
    /* renamed from: com.github.anzewei.parallaxbacklayout.c$b */
    /* loaded from: classes.dex */
    public static class C2406b {

        /* renamed from: a */
        private Activity f14961a;
    }

    /* compiled from: ParallaxHelper.java */
    /* renamed from: com.github.anzewei.parallaxbacklayout.c$a */
    /* loaded from: classes.dex */
    public static class C2405a implements ParallaxBackLayout.AbstractC2412a {

        /* renamed from: a */
        private Activity f14959a;

        /* renamed from: b */
        private Activity f14960b;

        private C2405a(Activity activity) {
            this.f14959a = activity;
        }

        @Override // com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout.AbstractC2412a
        /* renamed from: a */
        public void mo26425a(Canvas canvas) {
            Activity activity = this.f14960b;
            if (activity != null) {
                activity.getWindow().getDecorView().requestLayout();
                this.f14960b.getWindow().getDecorView().draw(canvas);
            }
        }

        @Override // com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout.AbstractC2412a
        /* renamed from: a */
        public boolean mo26426a() {
            Activity activity = (Activity) ParallaxHelper.f14957a.f14958b.m26511b(this.f14959a);
            this.f14960b = activity;
            return activity != null;
        }
    }
}
