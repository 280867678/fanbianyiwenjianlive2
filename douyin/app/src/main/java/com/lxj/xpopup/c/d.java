package com.lxj.xpopup.c;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;

/* compiled from: ScrollScaleAnimator.java */
/* loaded from: classes2.dex */
public class d extends com.lxj.xpopup.c.b {
    private int e;
    private int f;

    /* renamed from: c  reason: collision with root package name */
    private FloatEvaluator f8064c = new FloatEvaluator();

    /* renamed from: d  reason: collision with root package name */
    private IntEvaluator f8065d = new IntEvaluator();
    private float g = 0.2f;
    private float h = 0.0f;
    public boolean i = false;

    /* compiled from: ScrollScaleAnimator.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.e();
            d dVar = d.this;
            dVar.f8061a.scrollTo(dVar.e, d.this.f);
            if (d.this.f8061a.getBackground() != null) {
                d.this.f8061a.getBackground().setAlpha(0);
            }
        }
    }

    /* compiled from: ScrollScaleAnimator.java */
    /* loaded from: classes2.dex */
    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            d dVar = d.this;
            View view = dVar.f8061a;
            FloatEvaluator floatEvaluator = dVar.f8064c;
            Float valueOf = Float.valueOf(d.this.g);
            Float valueOf2 = Float.valueOf(1.0f);
            view.setAlpha(floatEvaluator.evaluate(animatedFraction, (Number) valueOf, (Number) valueOf2).floatValue());
            d dVar2 = d.this;
            dVar2.f8061a.scrollTo(dVar2.f8065d.evaluate(animatedFraction, Integer.valueOf(d.this.e), (Integer) 0).intValue(), d.this.f8065d.evaluate(animatedFraction, Integer.valueOf(d.this.f), (Integer) 0).intValue());
            float floatValue = d.this.f8064c.evaluate(animatedFraction, (Number) Float.valueOf(d.this.h), (Number) valueOf2).floatValue();
            d.this.f8061a.setScaleX(floatValue);
            d dVar3 = d.this;
            if (!dVar3.i) {
                dVar3.f8061a.setScaleY(floatValue);
            }
            if (animatedFraction >= 0.9f && d.this.f8061a.getBackground() != null) {
                d.this.f8061a.getBackground().setAlpha((int) (((animatedFraction - 0.9f) / 0.1f) * 255.0f));
            }
        }
    }

    /* compiled from: ScrollScaleAnimator.java */
    /* loaded from: classes2.dex */
    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            d dVar = d.this;
            View view = dVar.f8061a;
            FloatEvaluator floatEvaluator = dVar.f8064c;
            Float valueOf = Float.valueOf(1.0f);
            view.setAlpha(floatEvaluator.evaluate(animatedFraction, (Number) valueOf, (Number) Float.valueOf(d.this.g)).floatValue());
            d dVar2 = d.this;
            dVar2.f8061a.scrollTo(dVar2.f8065d.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(d.this.e)).intValue(), d.this.f8065d.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(d.this.f)).intValue());
            float floatValue = d.this.f8064c.evaluate(animatedFraction, (Number) valueOf, (Number) Float.valueOf(d.this.h)).floatValue();
            d.this.f8061a.setScaleX(floatValue);
            d dVar3 = d.this;
            if (!dVar3.i) {
                dVar3.f8061a.setScaleY(floatValue);
            }
            if (d.this.f8061a.getBackground() != null) {
                d.this.f8061a.getBackground().setAlpha((int) (animatedFraction * 255.0f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScrollScaleAnimator.java */
    /* renamed from: com.lxj.xpopup.c.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C0272d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8066a = new int[PopupAnimation.values().length];

        static {
            try {
                f8066a[PopupAnimation.ScrollAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8066a[PopupAnimation.ScrollAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8066a[PopupAnimation.ScrollAlphaFromTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8066a[PopupAnimation.ScrollAlphaFromRightTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8066a[PopupAnimation.ScrollAlphaFromRight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8066a[PopupAnimation.ScrollAlphaFromRightBottom.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8066a[PopupAnimation.ScrollAlphaFromBottom.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8066a[PopupAnimation.ScrollAlphaFromLeftBottom.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public d(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        switch (C0272d.f8066a[this.f8062b.ordinal()]) {
            case 1:
                this.f8061a.setPivotX(0.0f);
                View view = this.f8061a;
                view.setPivotY(view.getMeasuredHeight() / 2);
                this.e = this.f8061a.getMeasuredWidth();
                this.f = 0;
                return;
            case 2:
                this.f8061a.setPivotX(0.0f);
                this.f8061a.setPivotY(0.0f);
                this.e = this.f8061a.getMeasuredWidth();
                this.f = this.f8061a.getMeasuredHeight();
                return;
            case 3:
                View view2 = this.f8061a;
                view2.setPivotX(view2.getMeasuredWidth() / 2);
                this.f8061a.setPivotY(0.0f);
                this.f = this.f8061a.getMeasuredHeight();
                return;
            case 4:
                View view3 = this.f8061a;
                view3.setPivotX(view3.getMeasuredWidth());
                this.f8061a.setPivotY(0.0f);
                this.e = -this.f8061a.getMeasuredWidth();
                this.f = this.f8061a.getMeasuredHeight();
                return;
            case 5:
                View view4 = this.f8061a;
                view4.setPivotX(view4.getMeasuredWidth());
                View view5 = this.f8061a;
                view5.setPivotY(view5.getMeasuredHeight() / 2);
                this.e = -this.f8061a.getMeasuredWidth();
                return;
            case 6:
                View view6 = this.f8061a;
                view6.setPivotX(view6.getMeasuredWidth());
                View view7 = this.f8061a;
                view7.setPivotY(view7.getMeasuredHeight());
                this.e = -this.f8061a.getMeasuredWidth();
                this.f = -this.f8061a.getMeasuredHeight();
                return;
            case 7:
                View view8 = this.f8061a;
                view8.setPivotX(view8.getMeasuredWidth() / 2);
                View view9 = this.f8061a;
                view9.setPivotY(view9.getMeasuredHeight());
                this.f = -this.f8061a.getMeasuredHeight();
                return;
            case 8:
                this.f8061a.setPivotX(0.0f);
                View view10 = this.f8061a;
                view10.setPivotY(view10.getMeasuredHeight());
                this.e = this.f8061a.getMeasuredWidth();
                this.f = -this.f8061a.getMeasuredHeight();
                return;
            default:
                return;
        }
    }

    @Override // com.lxj.xpopup.c.b
    public void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new c());
        ofFloat.setDuration(com.lxj.xpopup.b.a()).setInterpolator(new b.g.b.a.b());
        ofFloat.start();
    }

    @Override // com.lxj.xpopup.c.b
    public void b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new b());
        ofFloat.setDuration(com.lxj.xpopup.b.a()).setInterpolator(new b.g.b.a.b());
        ofFloat.start();
    }

    @Override // com.lxj.xpopup.c.b
    public void d() {
        this.f8061a.setAlpha(this.g);
        this.f8061a.setScaleX(this.h);
        if (!this.i) {
            this.f8061a.setScaleY(this.h);
        }
        this.f8061a.post(new a());
    }
}
