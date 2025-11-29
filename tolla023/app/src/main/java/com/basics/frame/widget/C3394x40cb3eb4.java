package com.basics.frame.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import p006b.p028g.p038l.C1158w;

/* renamed from: com.basics.frame.widget.AppBarLayoutOverScrollViewBehavior */
/* loaded from: classes.dex */
public class C3394x40cb3eb4 extends AppBarLayout.Behavior {

    /* renamed from: A */
    private ViewGroup f13715A;

    /* renamed from: B */
    private int f13716B;

    /* renamed from: C */
    private boolean f13717C = false;

    /* renamed from: D */
    private final float f13718D = 0.3f;

    /* renamed from: E */
    AbstractC3398d f13719E;

    /* renamed from: s */
    private View f13720s;

    /* renamed from: t */
    private int f13721t;

    /* renamed from: u */
    private int f13722u;

    /* renamed from: v */
    private float f13723v;

    /* renamed from: w */
    private float f13724w;

    /* renamed from: x */
    private int f13725x;

    /* renamed from: y */
    private boolean f13726y;

    /* renamed from: z */
    private Toolbar f13727z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.basics.frame.widget.AppBarLayoutOverScrollViewBehavior$a */
    /* loaded from: classes.dex */
    public class C3395a implements AppBarLayout.AbstractC4738e {
        C3395a() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4736c
        /* renamed from: a */
        public final void mo5214a(AppBarLayout appBarLayout, int i) {
            C3394x40cb3eb4.this.f13727z.setAlpha(Float.valueOf(Math.abs(i)).floatValue() / Float.valueOf(appBarLayout.getTotalScrollRange()).floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.basics.frame.widget.AppBarLayoutOverScrollViewBehavior$b */
    /* loaded from: classes.dex */
    public class C3396b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ AppBarLayout f13729a;

        C3396b(AppBarLayout appBarLayout) {
            this.f13729a = appBarLayout;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C1158w.m22627J0(C3394x40cb3eb4.this.f13720s, floatValue);
            C1158w.m22625K0(C3394x40cb3eb4.this.f13720s, floatValue);
            this.f13729a.setBottom((int) (C3394x40cb3eb4.this.f13725x - ((C3394x40cb3eb4.this.f13725x - C3394x40cb3eb4.this.f13721t) * valueAnimator.getAnimatedFraction())));
            C3394x40cb3eb4.this.f13715A.setTop((int) ((C3394x40cb3eb4.this.f13725x - ((C3394x40cb3eb4.this.f13725x - C3394x40cb3eb4.this.f13721t) * valueAnimator.getAnimatedFraction())) - C3394x40cb3eb4.this.f13716B));
            if (C3394x40cb3eb4.this.f13719E != null) {
                C3394x40cb3eb4.this.f13719E.m15508a(Math.min((floatValue - 1.0f) / 0.3f, 1.0f), true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.basics.frame.widget.AppBarLayoutOverScrollViewBehavior$c */
    /* loaded from: classes.dex */
    public class C3397c implements Animator.AnimatorListener {
        C3397c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3394x40cb3eb4.this.f13717C = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: com.basics.frame.widget.AppBarLayoutOverScrollViewBehavior$d */
    /* loaded from: classes.dex */
    public interface AbstractC3398d {
        /* renamed from: a */
        void m15508a(float f, boolean z);
    }

    public C3394x40cb3eb4() {
    }

    public C3394x40cb3eb4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: A0 */
    private void m15519A0(AppBarLayout appBarLayout) {
        appBarLayout.setClipChildren(false);
        this.f13721t = appBarLayout.getHeight();
        this.f13722u = this.f13720s.getHeight();
        this.f13716B = this.f13715A.getHeight();
    }

    /* renamed from: C0 */
    private void m15517C0(AppBarLayout appBarLayout) {
        if (!this.f13717C && this.f13723v > 0.0f) {
            this.f13717C = true;
            this.f13723v = 0.0f;
            if (this.f13726y) {
                ValueAnimator duration = ValueAnimator.ofFloat(this.f13724w, 1.0f).setDuration(200L);
                duration.addUpdateListener(new C3396b(appBarLayout));
                duration.addListener(new C3397c());
                duration.start();
                return;
            }
            C1158w.m22627J0(this.f13720s, 1.0f);
            C1158w.m22625K0(this.f13720s, 1.0f);
            appBarLayout.setBottom(this.f13721t);
            this.f13715A.setTop(this.f13721t - this.f13716B);
            this.f13717C = false;
            AbstractC3398d abstractC3398d = this.f13719E;
            if (abstractC3398d == null) {
                return;
            }
            abstractC3398d.m15508a(0.0f, true);
        }
    }

    /* renamed from: D0 */
    private void m15516D0(AppBarLayout appBarLayout, View view, int i) {
        float f = this.f13723v + (-i);
        this.f13723v = f;
        float min = Math.min(f, 1500.0f);
        this.f13723v = min;
        float max = Math.max(1.0f, (min / 1500.0f) + 1.0f);
        this.f13724w = max;
        C1158w.m22627J0(this.f13720s, max);
        C1158w.m22625K0(this.f13720s, this.f13724w);
        int i2 = this.f13721t + ((int) ((this.f13722u / 2) * (this.f13724w - 1.0f)));
        this.f13725x = i2;
        appBarLayout.setBottom(i2);
        view.setScrollY(0);
        this.f13715A.setTop(this.f13725x - this.f13716B);
        this.f13715A.setBottom(this.f13725x);
        if (this.f13719E != null) {
            this.f13719E.m15508a(Math.min((this.f13724w - 1.0f) / 0.3f, 1.0f), false);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: B0 */
    public boolean mo11135o(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f, float f2) {
        if (f2 > 100.0f) {
            this.f13726y = false;
        }
        return super.mo11135o(coordinatorLayout, appBarLayout, view, f, f2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, com.google.android.material.appbar.C4746c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: g0 */
    public boolean mo9424l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
        boolean mo11388g0 = super.mo11388g0(coordinatorLayout, appBarLayout, i);
        if (this.f13727z == null) {
            this.f13727z = (Toolbar) coordinatorLayout.findViewWithTag("toolbar");
        }
        if (this.f13715A == null) {
            this.f13715A = (ViewGroup) coordinatorLayout.findViewWithTag("middle");
        }
        if (this.f13720s == null) {
            View findViewWithTag = coordinatorLayout.findViewWithTag("overScroll");
            this.f13720s = findViewWithTag;
            if (findViewWithTag != null) {
                m15519A0(appBarLayout);
            }
        }
        appBarLayout.m11437b(new C3395a());
        return mo11388g0;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: i0 */
    public void mo11132q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
        if (this.f13717C || this.f13720s == null || ((i2 >= 0 || appBarLayout.getBottom() < this.f13721t) && (i2 <= 0 || appBarLayout.getBottom() <= this.f13721t))) {
            super.mo11386i0(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        } else {
            m15516D0(appBarLayout, view, i2);
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: m0 */
    public boolean mo11175A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        this.f13726y = true;
        if (view2 instanceof DisInterceptNestedScrollView) {
            return true;
        }
        return super.mo11382m0(coordinatorLayout, appBarLayout, view, view2, i, i2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: n0 */
    public void mo11173C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        m15517C0(appBarLayout);
        super.mo11381n0(coordinatorLayout, appBarLayout, view, i);
    }
}
