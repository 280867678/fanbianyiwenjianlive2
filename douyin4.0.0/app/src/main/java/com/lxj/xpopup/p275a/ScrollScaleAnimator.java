package com.lxj.xpopup.p275a;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* renamed from: com.lxj.xpopup.a.d */
/* loaded from: classes2.dex */
public class ScrollScaleAnimator extends PopupAnimator {

    /* renamed from: f */
    private int f27761f;

    /* renamed from: g */
    private int f27762g;

    /* renamed from: d */
    private FloatEvaluator f27759d = new FloatEvaluator();

    /* renamed from: e */
    private IntEvaluator f27760e = new IntEvaluator();

    /* renamed from: h */
    private float f27763h = 0.2f;

    /* renamed from: i */
    private float f27764i = 0.0f;

    /* renamed from: c */
    public boolean f27758c = false;

    public ScrollScaleAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: a */
    public void mo13192a() {
        this.f27754a.setAlpha(this.f27763h);
        this.f27754a.setScaleX(this.f27764i);
        if (!this.f27758c) {
            this.f27754a.setScaleY(this.f27764i);
        }
        this.f27754a.post(new Runnable() { // from class: com.lxj.xpopup.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollScaleAnimator.this.m13198e();
                ScrollScaleAnimator.this.f27754a.scrollTo(ScrollScaleAnimator.this.f27761f, ScrollScaleAnimator.this.f27762g);
                if (ScrollScaleAnimator.this.f27754a.getBackground() != null) {
                    ScrollScaleAnimator.this.f27754a.getBackground().setAlpha(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m13198e() {
        switch (this.f27755b) {
            case ScrollAlphaFromLeft:
                this.f27754a.setPivotX(0.0f);
                this.f27754a.setPivotY(this.f27754a.getMeasuredHeight() / 2);
                this.f27761f = this.f27754a.getMeasuredWidth();
                this.f27762g = 0;
                return;
            case ScrollAlphaFromLeftTop:
                this.f27754a.setPivotX(0.0f);
                this.f27754a.setPivotY(0.0f);
                this.f27761f = this.f27754a.getMeasuredWidth();
                this.f27762g = this.f27754a.getMeasuredHeight();
                return;
            case ScrollAlphaFromTop:
                this.f27754a.setPivotX(this.f27754a.getMeasuredWidth() / 2);
                this.f27754a.setPivotY(0.0f);
                this.f27762g = this.f27754a.getMeasuredHeight();
                return;
            case ScrollAlphaFromRightTop:
                this.f27754a.setPivotX(this.f27754a.getMeasuredWidth());
                this.f27754a.setPivotY(0.0f);
                this.f27761f = -this.f27754a.getMeasuredWidth();
                this.f27762g = this.f27754a.getMeasuredHeight();
                return;
            case ScrollAlphaFromRight:
                this.f27754a.setPivotX(this.f27754a.getMeasuredWidth());
                this.f27754a.setPivotY(this.f27754a.getMeasuredHeight() / 2);
                this.f27761f = -this.f27754a.getMeasuredWidth();
                return;
            case ScrollAlphaFromRightBottom:
                this.f27754a.setPivotX(this.f27754a.getMeasuredWidth());
                this.f27754a.setPivotY(this.f27754a.getMeasuredHeight());
                this.f27761f = -this.f27754a.getMeasuredWidth();
                this.f27762g = -this.f27754a.getMeasuredHeight();
                return;
            case ScrollAlphaFromBottom:
                this.f27754a.setPivotX(this.f27754a.getMeasuredWidth() / 2);
                this.f27754a.setPivotY(this.f27754a.getMeasuredHeight());
                this.f27762g = -this.f27754a.getMeasuredHeight();
                return;
            case ScrollAlphaFromLeftBottom:
                this.f27754a.setPivotX(0.0f);
                this.f27754a.setPivotY(this.f27754a.getMeasuredHeight());
                this.f27761f = this.f27754a.getMeasuredWidth();
                this.f27762g = -this.f27754a.getMeasuredHeight();
                return;
            default:
                return;
        }
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: b */
    public void mo13191b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.a.d.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                ScrollScaleAnimator.this.f27754a.setAlpha(ScrollScaleAnimator.this.f27759d.evaluate(animatedFraction, (Number) Float.valueOf(ScrollScaleAnimator.this.f27763h), (Number) Float.valueOf(1.0f)).floatValue());
                ScrollScaleAnimator.this.f27754a.scrollTo(ScrollScaleAnimator.this.f27760e.evaluate(animatedFraction, Integer.valueOf(ScrollScaleAnimator.this.f27761f), (Integer) 0).intValue(), ScrollScaleAnimator.this.f27760e.evaluate(animatedFraction, Integer.valueOf(ScrollScaleAnimator.this.f27762g), (Integer) 0).intValue());
                float floatValue = ScrollScaleAnimator.this.f27759d.evaluate(animatedFraction, (Number) Float.valueOf(ScrollScaleAnimator.this.f27764i), (Number) Float.valueOf(1.0f)).floatValue();
                ScrollScaleAnimator.this.f27754a.setScaleX(floatValue);
                if (!ScrollScaleAnimator.this.f27758c) {
                    ScrollScaleAnimator.this.f27754a.setScaleY(floatValue);
                }
                if (animatedFraction >= 0.9f && ScrollScaleAnimator.this.f27754a.getBackground() != null) {
                    ScrollScaleAnimator.this.f27754a.getBackground().setAlpha((int) (((animatedFraction - 0.9f) / 0.1f) * 255.0f));
                }
            }
        });
        ofFloat.setDuration(XPopup.m13184c()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }

    @Override // com.lxj.xpopup.p275a.PopupAnimator
    /* renamed from: c */
    public void mo13190c() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.a.d.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                ScrollScaleAnimator.this.f27754a.setAlpha(ScrollScaleAnimator.this.f27759d.evaluate(animatedFraction, (Number) Float.valueOf(1.0f), (Number) Float.valueOf(ScrollScaleAnimator.this.f27763h)).floatValue());
                ScrollScaleAnimator.this.f27754a.scrollTo(ScrollScaleAnimator.this.f27760e.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(ScrollScaleAnimator.this.f27761f)).intValue(), ScrollScaleAnimator.this.f27760e.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(ScrollScaleAnimator.this.f27762g)).intValue());
                float floatValue = ScrollScaleAnimator.this.f27759d.evaluate(animatedFraction, (Number) Float.valueOf(1.0f), (Number) Float.valueOf(ScrollScaleAnimator.this.f27764i)).floatValue();
                ScrollScaleAnimator.this.f27754a.setScaleX(floatValue);
                if (!ScrollScaleAnimator.this.f27758c) {
                    ScrollScaleAnimator.this.f27754a.setScaleY(floatValue);
                }
                if (ScrollScaleAnimator.this.f27754a.getBackground() != null) {
                    ScrollScaleAnimator.this.f27754a.getBackground().setAlpha((int) (animatedFraction * 255.0f));
                }
            }
        });
        ofFloat.setDuration(XPopup.m13184c()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }
}
