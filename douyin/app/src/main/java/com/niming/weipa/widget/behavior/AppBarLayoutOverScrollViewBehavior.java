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
    private static final String K = "overScroll";
    private static final String L = "toolbar";
    private static final String M = "middle";
    private static final String N = "signature";
    private static final String O = "viewToolbarBg";
    private static final String P = "toolbarTitle";
    private static final String Q = "whiteBack";
    private static final String R = "tvPersonalFlow";
    private static final float S = 1500.0f;
    private int A;
    private boolean B;
    private Toolbar C;
    private View D;
    private View E;
    private ViewGroup F;
    private int G;
    private boolean H = false;
    private final float I = 0.3f;
    d J;
    private View v;
    private int w;
    private int x;
    private float y;
    private float z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements AppBarLayout.c {
        a() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c, com.google.android.material.appbar.AppBarLayout.b
        public final void a(AppBarLayout appBarLayout, int i) {
            AppBarLayoutOverScrollViewBehavior.this.E.setAlpha(Math.abs(i) / appBarLayout.getTotalScrollRange());
            AppBarLayoutOverScrollViewBehavior.this.D.setAlpha(Math.abs(i) / appBarLayout.getTotalScrollRange());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ AppBarLayout o0;

        b(AppBarLayout appBarLayout) {
            this.o0 = appBarLayout;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ViewCompat.h(AppBarLayoutOverScrollViewBehavior.this.v, floatValue);
            ViewCompat.i(AppBarLayoutOverScrollViewBehavior.this.v, floatValue);
            this.o0.setBottom((int) (AppBarLayoutOverScrollViewBehavior.this.A - ((AppBarLayoutOverScrollViewBehavior.this.A - AppBarLayoutOverScrollViewBehavior.this.w) * valueAnimator.getAnimatedFraction())));
            AppBarLayoutOverScrollViewBehavior.this.F.setTop((int) ((AppBarLayoutOverScrollViewBehavior.this.A - ((AppBarLayoutOverScrollViewBehavior.this.A - AppBarLayoutOverScrollViewBehavior.this.w) * valueAnimator.getAnimatedFraction())) - AppBarLayoutOverScrollViewBehavior.this.G));
            if (AppBarLayoutOverScrollViewBehavior.this.J != null) {
                AppBarLayoutOverScrollViewBehavior.this.J.a(Math.min((floatValue - 1.0f) / 0.3f, 1.0f), true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Animator.AnimatorListener {
        c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AppBarLayoutOverScrollViewBehavior.this.H = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(float f, boolean z);
    }

    public AppBarLayoutOverScrollViewBehavior() {
    }

    private void d(AppBarLayout appBarLayout) {
        appBarLayout.setClipChildren(false);
        this.w = appBarLayout.getHeight();
        this.x = this.v.getHeight();
        this.G = this.F.getHeight();
    }

    private void e(AppBarLayout appBarLayout) {
        if (!this.H && this.y > 0.0f) {
            this.H = true;
            this.y = 0.0f;
            if (this.B) {
                ValueAnimator duration = ValueAnimator.ofFloat(this.z, 1.0f).setDuration(200L);
                duration.addUpdateListener(new b(appBarLayout));
                duration.addListener(new c());
                duration.start();
                return;
            }
            ViewCompat.h(this.v, 1.0f);
            ViewCompat.i(this.v, 1.0f);
            appBarLayout.setBottom(this.w);
            this.F.setTop(this.w - this.G);
            this.H = false;
            d dVar = this.J;
            if (dVar != null) {
                dVar.a(0.0f, true);
            }
        }
    }

    public AppBarLayoutOverScrollViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
        boolean a2 = super.a(coordinatorLayout, appBarLayout, i);
        if (this.C == null) {
            this.C = (Toolbar) coordinatorLayout.findViewWithTag(L);
        }
        if (this.F == null) {
            this.F = (ViewGroup) coordinatorLayout.findViewWithTag(M);
        }
        if (this.D == null) {
            this.D = coordinatorLayout.findViewWithTag(O);
        }
        if (this.E == null) {
            this.E = coordinatorLayout.findViewWithTag(P);
        }
        if (this.v == null) {
            this.v = coordinatorLayout.findViewWithTag(K);
            if (this.v != null) {
                d(appBarLayout);
            }
        }
        appBarLayout.a((AppBarLayout.c) new a());
        return a2;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /* renamed from: a */
    public boolean b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        this.B = true;
        if (view2 instanceof DisInterceptNestedScrollView) {
            return true;
        }
        return super.a(coordinatorLayout, appBarLayout, view, view2, i, i2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
        if (this.H || this.v == null || ((i2 >= 0 || appBarLayout.getBottom() < this.w) && (i2 <= 0 || appBarLayout.getBottom() <= this.w))) {
            super.a(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        } else {
            a(appBarLayout, view, i2);
        }
    }

    public boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f, float f2) {
        if (f2 > 100.0f) {
            this.B = false;
        }
        return super.a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, f, f2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        e(appBarLayout);
        super.a(coordinatorLayout, appBarLayout, view, i);
    }

    private void a(AppBarLayout appBarLayout, View view, int i) {
        this.y += -i;
        this.y = Math.min(this.y, (float) S);
        this.z = Math.max(1.0f, (this.y / S) + 1.0f);
        ViewCompat.h(this.v, this.z);
        ViewCompat.i(this.v, this.z);
        this.A = this.w + ((int) ((this.x / 2) * (this.z - 1.0f)));
        appBarLayout.setBottom(this.A);
        view.setScrollY(0);
        this.F.setTop(this.A - this.G);
        this.F.setBottom(this.A);
        if (this.J != null) {
            this.J.a(Math.min((this.z - 1.0f) / 0.3f, 1.0f), false);
        }
    }

    public void a(d dVar) {
        this.J = dVar;
    }
}
