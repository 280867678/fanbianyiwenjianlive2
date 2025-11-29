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
    private static final String f29419c = "overScroll";

    /* renamed from: d */
    private static final String f29420d = "toolbar";

    /* renamed from: e */
    private static final String f29421e = "middle";

    /* renamed from: f */
    private static final String f29422f = "signature";

    /* renamed from: g */
    private static final String f29423g = "whiteBack";

    /* renamed from: h */
    private static final String f29424h = "tvPersonalFlow";

    /* renamed from: i */
    private static final float f29425i = 1500.0f;

    /* renamed from: b */
    AbstractC5564a f29426b;

    /* renamed from: j */
    private View f29427j;

    /* renamed from: k */
    private int f29428k;

    /* renamed from: l */
    private int f29429l;

    /* renamed from: m */
    private float f29430m;

    /* renamed from: n */
    private float f29431n;

    /* renamed from: o */
    private int f29432o;

    /* renamed from: p */
    private boolean f29433p;

    /* renamed from: q */
    private Toolbar f29434q;

    /* renamed from: r */
    private View f29435r;

    /* renamed from: s */
    private View f29436s;

    /* renamed from: t */
    private View f29437t;

    /* renamed from: u */
    private ViewGroup f29438u;

    /* renamed from: v */
    private int f29439v;

    /* renamed from: w */
    private boolean f29440w = false;

    /* renamed from: x */
    private final float f29441x = 0.3f;

    /* renamed from: com.niming.weipa.widget.behavior.AppBarLayoutOverScrollViewBehavior$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5564a {
        /* renamed from: a */
        void m6167a(float f, boolean z);
    }

    public AppBarLayoutOverScrollViewBehavior() {
    }

    public AppBarLayoutOverScrollViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: a */
    public boolean mo6159a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
        boolean a = super.mo6186a(coordinatorLayout, appBarLayout, i);
        if (this.f29434q == null) {
            this.f29434q = (Toolbar) coordinatorLayout.findViewWithTag(f29420d);
        }
        if (this.f29438u == null) {
            this.f29438u = (ViewGroup) coordinatorLayout.findViewWithTag(f29421e);
        }
        if (this.f29435r == null) {
            this.f29435r = coordinatorLayout.findViewWithTag(f29422f);
        }
        if (this.f29436s == null) {
            this.f29436s = coordinatorLayout.findViewWithTag(f29424h);
        }
        if (this.f29437t == null) {
            this.f29437t = coordinatorLayout.findViewWithTag(f29423g);
        }
        if (this.f29427j == null) {
            this.f29427j = coordinatorLayout.findViewWithTag(f29419c);
            if (this.f29427j != null) {
                m6175d(appBarLayout);
            }
        }
        appBarLayout.m15491a(new AppBarLayout.AbstractC3857b() { // from class: com.niming.weipa.widget.behavior.AppBarLayoutOverScrollViewBehavior.1
            @Override // com.google.android.material.appbar.AppBarLayout.AbstractC3857b, com.google.android.material.appbar.AppBarLayout.AbstractC3856a
            /* renamed from: a */
            public final void mo5879a(AppBarLayout appBarLayout2, int i2) {
                AppBarLayoutOverScrollViewBehavior.this.f29434q.setAlpha(Math.abs(i2) / appBarLayout2.getTotalScrollRange());
                AppBarLayoutOverScrollViewBehavior.this.f29435r.setAlpha(1.0f - (Math.abs(i2) / appBarLayout2.getTotalScrollRange()));
                AppBarLayoutOverScrollViewBehavior.this.f29436s.setAlpha(1.0f - (Math.abs(i2) / appBarLayout2.getTotalScrollRange()));
                AppBarLayoutOverScrollViewBehavior.this.f29437t.setAlpha(1.0f - (Math.abs(i2) / appBarLayout2.getTotalScrollRange()));
            }
        });
        return a;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: a */
    public boolean mo6187a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        this.f29433p = true;
        if (view2 instanceof DisInterceptNestedScrollView) {
            return true;
        }
        return super.mo6182a(coordinatorLayout, appBarLayout, view, view2, i, i2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: a */
    public void mo6188a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
        if (this.f29440w || this.f29427j == null || ((i2 >= 0 || appBarLayout.getBottom() < this.f29428k) && (i2 <= 0 || appBarLayout.getBottom() <= this.f29428k))) {
            super.mo6183a(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        } else {
            m6181a(appBarLayout, view, i2);
        }
    }

    /* renamed from: a */
    public boolean mo6157a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f, float f2) {
        if (f2 > 100.0f) {
            this.f29433p = false;
        }
        return super.mo6157a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, f, f2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: a */
    public void mo6189a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        m6173e(appBarLayout);
        super.mo6184a(coordinatorLayout, appBarLayout, view, i);
    }

    /* renamed from: d */
    private void m6175d(AppBarLayout appBarLayout) {
        appBarLayout.setClipChildren(false);
        this.f29428k = appBarLayout.getHeight();
        this.f29429l = this.f29427j.getHeight();
        this.f29439v = this.f29438u.getHeight();
    }

    /* renamed from: a */
    private void m6181a(AppBarLayout appBarLayout, View view, int i) {
        this.f29430m += -i;
        this.f29430m = Math.min(this.f29430m, (float) f29425i);
        this.f29431n = Math.max(1.0f, (this.f29430m / f29425i) + 1.0f);
        ViewCompat.m35212i(this.f29427j, this.f29431n);
        ViewCompat.m35208j(this.f29427j, this.f29431n);
        this.f29432o = this.f29428k + ((int) ((this.f29429l / 2) * (this.f29431n - 1.0f)));
        appBarLayout.setBottom(this.f29432o);
        view.setScrollY(0);
        this.f29438u.setTop(this.f29432o - this.f29439v);
        this.f29438u.setBottom(this.f29432o);
        if (this.f29426b != null) {
            this.f29426b.m6167a(Math.min((this.f29431n - 1.0f) / 0.3f, 1.0f), false);
        }
    }

    /* renamed from: a */
    public void m6180a(AbstractC5564a aVar) {
        this.f29426b = aVar;
    }

    /* renamed from: e */
    private void m6173e(final AppBarLayout appBarLayout) {
        if (!this.f29440w && this.f29430m > 0.0f) {
            this.f29440w = true;
            this.f29430m = 0.0f;
            if (this.f29433p) {
                ValueAnimator duration = ValueAnimator.ofFloat(this.f29431n, 1.0f).setDuration(200L);
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.niming.weipa.widget.behavior.AppBarLayoutOverScrollViewBehavior.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ViewCompat.m35212i(AppBarLayoutOverScrollViewBehavior.this.f29427j, floatValue);
                        ViewCompat.m35208j(AppBarLayoutOverScrollViewBehavior.this.f29427j, floatValue);
                        appBarLayout.setBottom((int) (AppBarLayoutOverScrollViewBehavior.this.f29432o - ((AppBarLayoutOverScrollViewBehavior.this.f29432o - AppBarLayoutOverScrollViewBehavior.this.f29428k) * valueAnimator.getAnimatedFraction())));
                        AppBarLayoutOverScrollViewBehavior.this.f29438u.setTop((int) ((AppBarLayoutOverScrollViewBehavior.this.f29432o - ((AppBarLayoutOverScrollViewBehavior.this.f29432o - AppBarLayoutOverScrollViewBehavior.this.f29428k) * valueAnimator.getAnimatedFraction())) - AppBarLayoutOverScrollViewBehavior.this.f29439v));
                        if (AppBarLayoutOverScrollViewBehavior.this.f29426b != null) {
                            AppBarLayoutOverScrollViewBehavior.this.f29426b.m6167a(Math.min((floatValue - 1.0f) / 0.3f, 1.0f), true);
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
                        AppBarLayoutOverScrollViewBehavior.this.f29440w = false;
                    }
                });
                duration.start();
                return;
            }
            ViewCompat.m35212i(this.f29427j, 1.0f);
            ViewCompat.m35208j(this.f29427j, 1.0f);
            appBarLayout.setBottom(this.f29428k);
            this.f29438u.setTop(this.f29428k - this.f29439v);
            this.f29440w = false;
            AbstractC5564a aVar = this.f29426b;
            if (aVar != null) {
                aVar.m6167a(0.0f, true);
            }
        }
    }
}
