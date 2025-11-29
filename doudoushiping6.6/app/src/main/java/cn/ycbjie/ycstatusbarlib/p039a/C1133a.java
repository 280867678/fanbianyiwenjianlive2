package cn.ycbjie.ycstatusbarlib.p039a;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.p022v7.widget.Toolbar;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import cn.ycbjie.ycstatusbarlib.C1127R;
import cn.ycbjie.ycstatusbarlib.C1142b;

@TargetApi(19)
/* renamed from: cn.ycbjie.ycstatusbarlib.a.a */
/* loaded from: classes2.dex */
final class C1133a {

    /* renamed from: a */
    private static final String f3483a = "statusBarView";

    /* renamed from: b */
    private static final String f3484b = "marginAdded";

    C1133a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m68640a(Activity activity, int i) {
        Window window = activity.getWindow();
        window.addFlags(67108864);
        View childAt = ((ViewGroup) window.findViewById(16908290)).getChildAt(0);
        int a = C1142b.m68617a((Context) activity);
        m68636b(activity);
        m68639a(activity, i, a);
        m68637a(childAt, a);
        if (childAt != null) {
            childAt.setFitsSystemWindows(false);
        }
        if (activity.findViewById(activity.getResources().getIdentifier("action_bar", "id", activity.getPackageName())) != null) {
            TypedValue typedValue = new TypedValue();
            if (activity.getTheme().resolveAttribute(C1127R.attr.actionBarSize, typedValue, true)) {
                C1141c.m68621c(activity, TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m68641a(Activity activity) {
        activity.getWindow().addFlags(67108864);
        View childAt = ((ViewGroup) activity.findViewById(16908290)).getChildAt(0);
        m68636b(activity);
        m68634b(childAt, C1142b.m68617a((Context) activity));
        if (childAt != null) {
            childAt.setFitsSystemWindows(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m68638a(Activity activity, AppBarLayout appBarLayout, final CollapsingToolbarLayout collapsingToolbarLayout, Toolbar toolbar, int i) {
        Window window = activity.getWindow();
        window.addFlags(67108864);
        View childAt = ((ViewGroup) window.findViewById(16908290)).getChildAt(0);
        childAt.setFitsSystemWindows(false);
        ((View) appBarLayout.getParent()).setFitsSystemWindows(false);
        appBarLayout.setFitsSystemWindows(false);
        collapsingToolbarLayout.setFitsSystemWindows(false);
        collapsingToolbarLayout.getChildAt(0).setFitsSystemWindows(false);
        toolbar.setFitsSystemWindows(false);
        if (toolbar.getTag() == null) {
            CollapsingToolbarLayout.LayoutParams layoutParams = (CollapsingToolbarLayout.LayoutParams) toolbar.getLayoutParams();
            int a = C1142b.m68617a((Context) activity);
            layoutParams.height += a;
            toolbar.setLayoutParams(layoutParams);
            toolbar.setPadding(toolbar.getPaddingLeft(), toolbar.getPaddingTop() + a, toolbar.getPaddingRight(), toolbar.getPaddingBottom());
            toolbar.setTag(true);
        }
        int a2 = C1142b.m68617a((Context) activity);
        m68636b(activity);
        m68634b(childAt, a2);
        final View a3 = m68639a(activity, i, a2);
        CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0393e) appBarLayout.getLayoutParams()).m71427b();
        if (b == null || !(b instanceof AppBarLayout.Behavior)) {
            a3.setAlpha(0.0f);
        } else if (Math.abs(((AppBarLayout.Behavior) b).mo71281d()) > appBarLayout.getHeight() - collapsingToolbarLayout.getScrimVisibleHeightTrigger()) {
            a3.setAlpha(1.0f);
        } else {
            a3.setAlpha(0.0f);
        }
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.AbstractC0347a() { // from class: cn.ycbjie.ycstatusbarlib.a.a.1
            @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
            public void onOffsetChanged(AppBarLayout appBarLayout2, int i2) {
                if (Math.abs(i2) > appBarLayout2.getHeight() - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) {
                    if (a3.getAlpha() == 0.0f) {
                        a3.animate().cancel();
                        a3.animate().alpha(1.0f).setDuration(CollapsingToolbarLayout.this.getScrimAnimationDuration()).start();
                    }
                } else if (a3.getAlpha() == 1.0f) {
                    a3.animate().cancel();
                    a3.animate().alpha(0.0f).setDuration(CollapsingToolbarLayout.this.getScrimAnimationDuration()).start();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m68635b(final Activity activity, AppBarLayout appBarLayout, final CollapsingToolbarLayout collapsingToolbarLayout, Toolbar toolbar, int i) {
        Window window = activity.getWindow();
        window.addFlags(67108864);
        ((ViewGroup) window.findViewById(16908290)).getChildAt(0).setFitsSystemWindows(false);
        ((View) appBarLayout.getParent()).setFitsSystemWindows(false);
        appBarLayout.setFitsSystemWindows(false);
        collapsingToolbarLayout.setFitsSystemWindows(false);
        collapsingToolbarLayout.getChildAt(0).setFitsSystemWindows(false);
        toolbar.setFitsSystemWindows(false);
        if (toolbar.getTag() == null) {
            CollapsingToolbarLayout.LayoutParams layoutParams = (CollapsingToolbarLayout.LayoutParams) toolbar.getLayoutParams();
            int a = C1142b.m68617a((Context) activity);
            layoutParams.height += a;
            toolbar.setLayoutParams(layoutParams);
            toolbar.setPadding(toolbar.getPaddingLeft(), toolbar.getPaddingTop() + a, toolbar.getPaddingRight(), toolbar.getPaddingBottom());
            toolbar.setTag(true);
        }
        int a2 = C1142b.m68617a((Context) activity);
        int i2 = -16777216;
        try {
            Class.forName("android.view.MiuiWindowManager$LayoutParams");
            i2 = i;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        try {
            WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            i = i2;
        }
        final View a3 = m68639a(activity, i, a2);
        CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0393e) appBarLayout.getLayoutParams()).m71427b();
        if (b == null || !(b instanceof AppBarLayout.Behavior)) {
            a3.setAlpha(0.0f);
        } else if (Math.abs(((AppBarLayout.Behavior) b).mo71281d()) > appBarLayout.getHeight() - collapsingToolbarLayout.getScrimVisibleHeightTrigger()) {
            a3.setAlpha(1.0f);
        } else {
            a3.setAlpha(0.0f);
        }
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.AbstractC0347a() { // from class: cn.ycbjie.ycstatusbarlib.a.a.2

            /* renamed from: d */
            private static final int f3487d = 0;

            /* renamed from: e */
            private static final int f3488e = 1;

            /* renamed from: f */
            private int f3492f;

            @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
            @SuppressLint({"NewApi"})
            public void onOffsetChanged(AppBarLayout appBarLayout2, int i3) {
                if (Math.abs(i3) >= appBarLayout2.getTotalScrollRange() - C1141c.m68625a((Context) activity, 56.0f)) {
                    if (this.f3492f != 1) {
                        this.f3492f = 1;
                        if (!C1141c.m68622b(activity, true)) {
                            C1141c.m68620c(activity, true);
                        }
                        if (a3.getAlpha() == 0.0f) {
                            a3.animate().cancel();
                            a3.animate().alpha(1.0f).setDuration(collapsingToolbarLayout.getScrimAnimationDuration()).start();
                        }
                    }
                } else if (this.f3492f != 0) {
                    this.f3492f = 0;
                    if (!C1141c.m68622b(activity, false)) {
                        C1141c.m68620c(activity, false);
                    }
                    if (a3.getAlpha() == 1.0f) {
                        a3.animate().cancel();
                        a3.animate().alpha(0.0f).setDuration(collapsingToolbarLayout.getScrimAnimationDuration()).start();
                    }
                    C1133a.m68641a(activity);
                }
            }
        });
    }

    /* renamed from: b */
    private static void m68636b(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View findViewWithTag = viewGroup.findViewWithTag(f3483a);
        if (findViewWithTag != null) {
            viewGroup.removeView(findViewWithTag);
        }
    }

    /* renamed from: a */
    private static View m68639a(Activity activity, int i, int i2) {
        View view = new View(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i2);
        layoutParams.gravity = 48;
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(i);
        view.setTag(f3483a);
        ((ViewGroup) activity.getWindow().getDecorView()).addView(view);
        return view;
    }

    /* renamed from: a */
    private static void m68637a(View view, int i) {
        if (view != null && !f3484b.equals(view.getTag())) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.topMargin += i;
            view.setLayoutParams(layoutParams);
            view.setTag(f3484b);
        }
    }

    /* renamed from: b */
    private static void m68634b(View view, int i) {
        if (view != null && f3484b.equals(view.getTag())) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.topMargin -= i;
            view.setLayoutParams(layoutParams);
            view.setTag(null);
        }
    }
}
