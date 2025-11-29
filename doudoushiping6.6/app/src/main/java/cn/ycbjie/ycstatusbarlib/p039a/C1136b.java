package cn.ycbjie.ycstatusbarlib.p039a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.p019v4.view.OnApplyWindowInsetsListener;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import cn.ycbjie.ycstatusbarlib.C1142b;
import com.one.cucumber.utils.C10678bc;

@TargetApi(21)
/* renamed from: cn.ycbjie.ycstatusbarlib.a.b */
/* loaded from: classes2.dex */
class C1136b {
    C1136b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m68633a(Activity activity, int i) {
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i);
        window.getDecorView().setSystemUiVisibility(0);
        View childAt = ((ViewGroup) window.findViewById(16908290)).getChildAt(0);
        if (childAt != null) {
            childAt.setFitsSystemWindows(false);
            ViewCompat.requestApplyInsets(childAt);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m68631a(Activity activity, boolean z) {
        Window window = activity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        if (z) {
            window.clearFlags(67108864);
            window.setStatusBarColor(0);
            window.getDecorView().setSystemUiVisibility(C10678bc.f36266a);
        } else {
            window.addFlags(67108864);
            window.getDecorView().setSystemUiVisibility(0);
        }
        View childAt = ((ViewGroup) window.findViewById(16908290)).getChildAt(0);
        if (childAt != null) {
            childAt.setFitsSystemWindows(false);
            ViewCompat.requestApplyInsets(childAt);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m68632a(final Activity activity, AppBarLayout appBarLayout, final CollapsingToolbarLayout collapsingToolbarLayout, Toolbar toolbar, final int i) {
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.getDecorView().setSystemUiVisibility(0);
        ViewCompat.setOnApplyWindowInsetsListener(collapsingToolbarLayout, new OnApplyWindowInsetsListener() { // from class: cn.ycbjie.ycstatusbarlib.a.b.1
            @Override // android.support.p019v4.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return windowInsetsCompat;
            }
        });
        View childAt = ((ViewGroup) window.findViewById(16908290)).getChildAt(0);
        if (childAt != null) {
            childAt.setFitsSystemWindows(false);
            ViewCompat.requestApplyInsets(childAt);
        }
        ((View) appBarLayout.getParent()).setFitsSystemWindows(false);
        appBarLayout.setFitsSystemWindows(false);
        collapsingToolbarLayout.setFitsSystemWindows(false);
        collapsingToolbarLayout.getChildAt(0).setFitsSystemWindows(false);
        collapsingToolbarLayout.setStatusBarScrimColor(i);
        toolbar.setFitsSystemWindows(false);
        if (toolbar.getTag() == null) {
            CollapsingToolbarLayout.LayoutParams layoutParams = (CollapsingToolbarLayout.LayoutParams) toolbar.getLayoutParams();
            int a = C1142b.m68617a((Context) activity);
            layoutParams.height += a;
            toolbar.setLayoutParams(layoutParams);
            toolbar.setPadding(toolbar.getPaddingLeft(), toolbar.getPaddingTop() + a, toolbar.getPaddingRight(), toolbar.getPaddingBottom());
            toolbar.setTag(true);
        }
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.AbstractC0347a() { // from class: cn.ycbjie.ycstatusbarlib.a.b.2

            /* renamed from: d */
            private static final int f3493d = 0;

            /* renamed from: e */
            private static final int f3494e = 1;

            /* renamed from: f */
            private int f3498f;

            @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
            public void onOffsetChanged(AppBarLayout appBarLayout2, int i2) {
                if (Math.abs(i2) > CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) {
                    if (this.f3498f != 1) {
                        this.f3498f = 1;
                        C1136b.m68633a(activity, i);
                    }
                } else if (this.f3498f != 0) {
                    this.f3498f = 0;
                    C1136b.m68631a(activity, true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m68630b(final Activity activity, AppBarLayout appBarLayout, final CollapsingToolbarLayout collapsingToolbarLayout, Toolbar toolbar, final int i) {
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.getDecorView().setSystemUiVisibility(0);
        ViewCompat.setOnApplyWindowInsetsListener(collapsingToolbarLayout, new OnApplyWindowInsetsListener() { // from class: cn.ycbjie.ycstatusbarlib.a.b.3
            @Override // android.support.p019v4.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return windowInsetsCompat;
            }
        });
        View childAt = ((ViewGroup) window.findViewById(16908290)).getChildAt(0);
        if (childAt != null) {
            childAt.setFitsSystemWindows(false);
            ViewCompat.requestApplyInsets(childAt);
        }
        ((View) appBarLayout.getParent()).setFitsSystemWindows(false);
        appBarLayout.setFitsSystemWindows(false);
        toolbar.setFitsSystemWindows(false);
        if (toolbar.getTag() == null) {
            CollapsingToolbarLayout.LayoutParams layoutParams = (CollapsingToolbarLayout.LayoutParams) toolbar.getLayoutParams();
            int a = C1142b.m68617a((Context) activity);
            layoutParams.height += a;
            toolbar.setLayoutParams(layoutParams);
            toolbar.setPadding(toolbar.getPaddingLeft(), toolbar.getPaddingTop() + a, toolbar.getPaddingRight(), toolbar.getPaddingBottom());
            toolbar.setTag(true);
        }
        collapsingToolbarLayout.setFitsSystemWindows(false);
        collapsingToolbarLayout.getChildAt(0).setFitsSystemWindows(false);
        collapsingToolbarLayout.setStatusBarScrimColor(i);
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.AbstractC0347a() { // from class: cn.ycbjie.ycstatusbarlib.a.b.4

            /* renamed from: d */
            private static final int f3499d = 0;

            /* renamed from: e */
            private static final int f3500e = 1;

            /* renamed from: f */
            private int f3504f;

            @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
            public void onOffsetChanged(AppBarLayout appBarLayout2, int i2) {
                if (Math.abs(i2) > CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) {
                    if (this.f3504f != 1) {
                        this.f3504f = 1;
                        if (!C1141c.m68622b(activity, true)) {
                            if (Build.VERSION.SDK_INT >= 23) {
                                activity.getWindow().setBackgroundDrawableResource(17170445);
                                activity.getWindow().getDecorView().setSystemUiVisibility(9216);
                                activity.getWindow().setStatusBarColor(i);
                            } else if (!C1141c.m68620c(activity, true)) {
                                C1136b.m68633a(activity, i);
                            }
                        }
                    }
                } else if (this.f3504f != 0) {
                    this.f3504f = 0;
                    if (C1141c.m68622b(activity, false)) {
                        C1136b.m68631a(activity, true);
                        return;
                    }
                    if (Build.VERSION.SDK_INT >= 23) {
                        activity.getWindow().getDecorView().setSystemUiVisibility(256);
                    } else {
                        C1141c.m68620c(activity, true);
                    }
                    C1136b.m68631a(activity, true);
                }
            }
        });
    }
}
