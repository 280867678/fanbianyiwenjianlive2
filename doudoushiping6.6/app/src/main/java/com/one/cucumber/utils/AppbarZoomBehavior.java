package com.one.cucumber.utils;

import android.animation.ValueAnimator;
import android.content.Context;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class AppbarZoomBehavior extends AppBarLayout.Behavior {

    /* renamed from: f */
    private static final float f36001f = 500.0f;

    /* renamed from: b */
    ValueAnimator f36002b;

    /* renamed from: c */
    private ImageView f36003c;

    /* renamed from: d */
    private int f36004d;

    /* renamed from: e */
    private int f36005e;

    /* renamed from: g */
    private float f36006g;

    /* renamed from: h */
    private float f36007h;

    /* renamed from: i */
    private int f36008i;

    /* renamed from: j */
    private boolean f36009j;

    public AppbarZoomBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.AppBarLayout.Behavior
    /* renamed from: a */
    public boolean mo35614a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
        boolean a = super.mo35614a(coordinatorLayout, appBarLayout, i);
        m36771d(appBarLayout);
        return a;
    }

    /* renamed from: d */
    private void m36771d(AppBarLayout appBarLayout) {
        appBarLayout.setClipChildren(false);
        this.f36004d = appBarLayout.getHeight();
        this.f36003c = (ImageView) appBarLayout.findViewById(C8607R.C8610id.iv_bg);
        ImageView imageView = this.f36003c;
        if (imageView != null) {
            this.f36005e = imageView.getHeight();
        }
    }

    @Override // android.support.design.widget.AppBarLayout.Behavior
    /* renamed from: a */
    public boolean mo35610a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        this.f36009j = true;
        return true;
    }

    @Override // android.support.design.widget.AppBarLayout.Behavior
    /* renamed from: a */
    public void mo35611a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
        if (this.f36003c != null && appBarLayout.getBottom() >= this.f36004d && i2 < 0 && i3 == 0) {
            m36776a(appBarLayout, i2);
        } else if (this.f36003c == null || appBarLayout.getBottom() <= this.f36004d || i2 <= 0 || i3 != 0) {
            ValueAnimator valueAnimator = this.f36002b;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                super.mo35611a(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
            }
        } else {
            iArr[1] = i2;
            m36776a(appBarLayout, i2);
        }
    }

    /* renamed from: a */
    private void m36776a(AppBarLayout appBarLayout, int i) {
        this.f36006g += -i;
        this.f36006g = Math.min(this.f36006g, (float) f36001f);
        this.f36007h = Math.max(1.0f, (this.f36006g / f36001f) + 1.0f);
        ViewCompat.setScaleX(this.f36003c, this.f36007h);
        ViewCompat.setScaleY(this.f36003c, this.f36007h);
        this.f36008i = this.f36004d + ((int) ((this.f36005e / 2) * (this.f36007h - 1.0f)));
        appBarLayout.setBottom(this.f36008i);
    }

    /* renamed from: a */
    public boolean mo35613a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, float f, float f2) {
        if (f2 > 100.0f) {
            this.f36009j = false;
        }
        return super.mo35613a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, f, f2);
    }

    @Override // android.support.design.widget.AppBarLayout.Behavior
    /* renamed from: a */
    public void mo35612a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        m36770e(appBarLayout);
        super.mo35612a(coordinatorLayout, appBarLayout, view, i);
    }

    /* renamed from: e */
    private void m36770e(final AppBarLayout appBarLayout) {
        if (this.f36006g > 0.0f) {
            this.f36006g = 0.0f;
            if (this.f36009j) {
                this.f36002b = ValueAnimator.ofFloat(this.f36007h, 1.0f).setDuration(220L);
                this.f36002b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.utils.AppbarZoomBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ViewCompat.setScaleX(AppbarZoomBehavior.this.f36003c, floatValue);
                        ViewCompat.setScaleY(AppbarZoomBehavior.this.f36003c, floatValue);
                        appBarLayout.setBottom((int) (AppbarZoomBehavior.this.f36008i - ((AppbarZoomBehavior.this.f36008i - AppbarZoomBehavior.this.f36004d) * valueAnimator.getAnimatedFraction())));
                    }
                });
                this.f36002b.start();
                return;
            }
            ViewCompat.setScaleX(this.f36003c, 1.0f);
            ViewCompat.setScaleY(this.f36003c, 1.0f);
            appBarLayout.setBottom(this.f36004d);
        }
    }
}
