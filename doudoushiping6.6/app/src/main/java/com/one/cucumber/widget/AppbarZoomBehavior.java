package com.one.cucumber.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class AppbarZoomBehavior extends AppBarLayout.Behavior {

    /* renamed from: f */
    private static final float f36935f = 500.0f;

    /* renamed from: b */
    ValueAnimator f36936b;

    /* renamed from: c */
    private ImageView f36937c;

    /* renamed from: d */
    private int f36938d;

    /* renamed from: e */
    private int f36939e;

    /* renamed from: g */
    private float f36940g;

    /* renamed from: h */
    private float f36941h;

    /* renamed from: i */
    private int f36942i;

    /* renamed from: j */
    private boolean f36943j;

    public AppbarZoomBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.AppBarLayout.Behavior
    /* renamed from: a */
    public boolean mo35614a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
        boolean a = super.mo35614a(coordinatorLayout, appBarLayout, i);
        m35606d(appBarLayout);
        return a;
    }

    /* renamed from: d */
    private void m35606d(AppBarLayout appBarLayout) {
        appBarLayout.setClipChildren(false);
        this.f36938d = appBarLayout.getHeight();
        this.f36937c = (ImageView) appBarLayout.findViewById(C8607R.C8610id.iv_user_banner);
        ImageView imageView = this.f36937c;
        if (imageView != null) {
            this.f36939e = imageView.getHeight();
        }
    }

    @Override // android.support.design.widget.AppBarLayout.Behavior
    /* renamed from: a */
    public boolean mo35610a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        this.f36943j = true;
        return true;
    }

    @Override // android.support.design.widget.AppBarLayout.Behavior
    /* renamed from: a */
    public void mo35611a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
        if (this.f36937c != null && appBarLayout.getBottom() >= this.f36938d && i2 < 0 && i3 == 0) {
            m35620a(appBarLayout, i2);
        } else if (this.f36937c == null || appBarLayout.getBottom() <= this.f36938d || i2 <= 0 || i3 != 0) {
            ValueAnimator valueAnimator = this.f36936b;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                super.mo35611a(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
            }
        } else {
            iArr[1] = i2;
            m35620a(appBarLayout, i2);
        }
    }

    /* renamed from: a */
    private void m35620a(AppBarLayout appBarLayout, int i) {
        this.f36940g += -i;
        this.f36940g = Math.min(this.f36940g, (float) f36935f);
        this.f36941h = Math.max(1.0f, (this.f36940g / f36935f) + 1.0f);
        ViewCompat.setScaleX(this.f36937c, this.f36941h);
        ViewCompat.setScaleY(this.f36937c, this.f36941h);
        this.f36942i = this.f36938d + ((int) ((this.f36939e / 2) * (this.f36941h - 1.0f)));
        ViewGroup.LayoutParams layoutParams = this.f36937c.getLayoutParams();
        int i2 = this.f36942i;
        layoutParams.height = i2;
        appBarLayout.setBottom(i2);
    }

    /* renamed from: a */
    public boolean mo35613a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f, float f2) {
        if (f2 > 100.0f) {
            this.f36943j = false;
        }
        return super.mo35613a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, f, f2);
    }

    @Override // android.support.design.widget.AppBarLayout.Behavior
    /* renamed from: a */
    public void mo35612a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        m35605e(appBarLayout);
        super.mo35612a(coordinatorLayout, appBarLayout, view, i);
    }

    /* renamed from: e */
    private void m35605e(final AppBarLayout appBarLayout) {
        if (this.f36940g > 0.0f) {
            this.f36940g = 0.0f;
            if (this.f36943j) {
                this.f36936b = ValueAnimator.ofFloat(this.f36941h, 1.0f).setDuration(220L);
                this.f36936b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.AppbarZoomBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ViewCompat.setScaleX(AppbarZoomBehavior.this.f36937c, floatValue);
                        ViewCompat.setScaleY(AppbarZoomBehavior.this.f36937c, floatValue);
                        appBarLayout.setBottom((int) (AppbarZoomBehavior.this.f36942i - ((AppbarZoomBehavior.this.f36942i - AppbarZoomBehavior.this.f36938d) * valueAnimator.getAnimatedFraction())));
                    }
                });
                this.f36936b.start();
                return;
            }
            ViewCompat.setScaleX(this.f36937c, 1.0f);
            ViewCompat.setScaleY(this.f36937c, 1.0f);
            ViewGroup.LayoutParams layoutParams = this.f36937c.getLayoutParams();
            int i = this.f36938d;
            layoutParams.height = i;
            appBarLayout.setBottom(i);
        }
    }
}
