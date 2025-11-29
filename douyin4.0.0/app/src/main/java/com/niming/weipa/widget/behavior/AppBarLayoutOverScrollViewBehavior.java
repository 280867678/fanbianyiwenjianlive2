package com.niming.weipa.widget.behavior;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.niming.weipa.widget.DisInterceptNestedScrollView;

/* loaded from: classes2.dex */
public class AppBarLayoutOverScrollViewBehavior extends AppBarLayout.Behavior {

    /* renamed from: c */
    private static final String f33044c = "overScroll";

    /* renamed from: d */
    private static final String f33045d = "toolbar";

    /* renamed from: e */
    private static final String f33046e = "middle";

    /* renamed from: f */
    private static final String f33047f = "signature";

    /* renamed from: g */
    private static final String f33048g = "viewToolbarBg";

    /* renamed from: h */
    private static final String f33049h = "toolbarTitle";

    /* renamed from: i */
    private static final String f33050i = "whiteBack";

    /* renamed from: j */
    private static final String f33051j = "tvPersonalFlow";

    /* renamed from: k */
    private static final float f33052k = 1500.0f;

    /* renamed from: b */
    AbstractC6630a f33053b;

    /* renamed from: l */
    private View f33054l;

    /* renamed from: m */
    private int f33055m;

    /* renamed from: n */
    private int f33056n;

    /* renamed from: o */
    private float f33057o;

    /* renamed from: p */
    private float f33058p;

    /* renamed from: q */
    private int f33059q;

    /* renamed from: r */
    private boolean f33060r;

    /* renamed from: s */
    private Toolbar f33061s;

    /* renamed from: t */
    private View f33062t;

    /* renamed from: u */
    private View f33063u;

    /* renamed from: v */
    private ViewGroup f33064v;

    /* renamed from: w */
    private int f33065w;

    /* renamed from: x */
    private boolean f33066x = false;

    /* renamed from: y */
    private final float f33067y = 0.3f;

    /* renamed from: com.niming.weipa.widget.behavior.AppBarLayoutOverScrollViewBehavior$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6630a {
        /* renamed from: a */
        void m6096a(float f, boolean z);
    }

    public AppBarLayoutOverScrollViewBehavior() {
    }

    public AppBarLayoutOverScrollViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: a */
    public boolean mo6088a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
        boolean a = super.mo6113a(coordinatorLayout, appBarLayout, i);
        if (this.f33061s == null) {
            this.f33061s = (Toolbar) coordinatorLayout.findViewWithTag(f33045d);
        }
        if (this.f33064v == null) {
            this.f33064v = (ViewGroup) coordinatorLayout.findViewWithTag(f33046e);
        }
        if (this.f33062t == null) {
            this.f33062t = coordinatorLayout.findViewWithTag(f33048g);
        }
        if (this.f33063u == null) {
            this.f33063u = coordinatorLayout.findViewWithTag(f33049h);
        }
        if (this.f33054l == null) {
            this.f33054l = coordinatorLayout.findViewWithTag(f33044c);
            if (this.f33054l != null) {
                m6102d(appBarLayout);
            }
        }
        appBarLayout.m18076a(new AppBarLayout.AbstractC4220b() { // from class: com.niming.weipa.widget.behavior.AppBarLayoutOverScrollViewBehavior.1
            @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4220b, com.google.android.material.appbar.AppBarLayout.AbstractC4219a
            /* renamed from: a */
            public final void mo5800a(AppBarLayout appBarLayout2, int i2) {
                AppBarLayoutOverScrollViewBehavior.this.f33063u.setAlpha(Math.abs(i2) / appBarLayout2.getTotalScrollRange());
                AppBarLayoutOverScrollViewBehavior.this.f33062t.setAlpha(Math.abs(i2) / appBarLayout2.getTotalScrollRange());
            }
        });
        return a;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: a */
    public boolean mo6114a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        this.f33060r = true;
        if (view2 instanceof DisInterceptNestedScrollView) {
            return true;
        }
        return super.mo6109a(coordinatorLayout, appBarLayout, view, view2, i, i2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: a */
    public void mo6115a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
        if (this.f33066x || this.f33054l == null || ((i2 >= 0 || appBarLayout.getBottom() < this.f33055m) && (i2 <= 0 || appBarLayout.getBottom() <= this.f33055m))) {
            super.mo6110a(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        } else {
            m6108a(appBarLayout, view, i2);
        }
    }

    /* renamed from: a */
    public boolean mo6086a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f, float f2) {
        if (f2 > 100.0f) {
            this.f33060r = false;
        }
        return super.mo6086a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, f, f2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: a */
    public void mo6116a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        m6100e(appBarLayout);
        super.mo6111a(coordinatorLayout, appBarLayout, view, i);
    }

    /* renamed from: d */
    private void m6102d(AppBarLayout appBarLayout) {
        appBarLayout.setClipChildren(false);
        this.f33055m = appBarLayout.getHeight();
        this.f33056n = this.f33054l.getHeight();
        this.f33065w = this.f33064v.getHeight();
    }

    /* renamed from: a */
    private void m6108a(AppBarLayout appBarLayout, View view, int i) {
        this.f33057o += -i;
        this.f33057o = Math.min(this.f33057o, (float) f33052k);
        this.f33058p = Math.max(1.0f, (this.f33057o / f33052k) + 1.0f);
        ViewCompat.m38974i(this.f33054l, this.f33058p);
        ViewCompat.m38970j(this.f33054l, this.f33058p);
        this.f33059q = this.f33055m + ((int) ((this.f33056n / 2) * (this.f33058p - 1.0f)));
        appBarLayout.setBottom(this.f33059q);
        view.setScrollY(0);
        this.f33064v.setTop(this.f33059q - this.f33065w);
        this.f33064v.setBottom(this.f33059q);
        if (this.f33053b != null) {
            this.f33053b.m6096a(Math.min((this.f33058p - 1.0f) / 0.3f, 1.0f), false);
        }
    }

    /* renamed from: a */
    public void m6107a(AbstractC6630a aVar) {
        this.f33053b = aVar;
    }

    /* renamed from: e */
    private void m6100e(final AppBarLayout appBarLayout) {
        if (!this.f33066x && this.f33057o > 0.0f) {
            this.f33066x = true;
            this.f33057o = 0.0f;
            if (this.f33060r) {
                ValueAnimator duration = ValueAnimator.ofFloat(this.f33058p, 1.0f).setDuration(200L);
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.niming.weipa.widget.behavior.AppBarLayoutOverScrollViewBehavior.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ViewCompat.m38974i(AppBarLayoutOverScrollViewBehavior.this.f33054l, floatValue);
                        ViewCompat.m38970j(AppBarLayoutOverScrollViewBehavior.this.f33054l, floatValue);
                        appBarLayout.setBottom((int) (AppBarLayoutOverScrollViewBehavior.this.f33059q - ((AppBarLayoutOverScrollViewBehavior.this.f33059q - AppBarLayoutOverScrollViewBehavior.this.f33055m) * valueAnimator.getAnimatedFraction())));
                        AppBarLayoutOverScrollViewBehavior.this.f33064v.setTop((int) ((AppBarLayoutOverScrollViewBehavior.this.f33059q - ((AppBarLayoutOverScrollViewBehavior.this.f33059q - AppBarLayoutOverScrollViewBehavior.this.f33055m) * valueAnimator.getAnimatedFraction())) - AppBarLayoutOverScrollViewBehavior.this.f33065w));
                        if (AppBarLayoutOverScrollViewBehavior.this.f33053b != null) {
                            AppBarLayoutOverScrollViewBehavior.this.f33053b.m6096a(Math.min((floatValue - 1.0f) / 0.3f, 1.0f), true);
                        }
                    }
                });
                duration.addListener(new Animator.AnimatorListener() { // from class: com.niming.weipa.widget.behavior.AppBarLayoutOverScrollViewBehavior.3
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        AppBarLayoutOverScrollViewBehavior.this.f33066x = false;
                    }
                });
                duration.start();
                return;
            }
            ViewCompat.m38974i(this.f33054l, 1.0f);
            ViewCompat.m38970j(this.f33054l, 1.0f);
            appBarLayout.setBottom(this.f33055m);
            this.f33064v.setTop(this.f33055m - this.f33065w);
            this.f33066x = false;
            AbstractC6630a aVar = this.f33053b;
            if (aVar != null) {
                aVar.m6096a(0.0f, true);
            }
        }
    }
}
