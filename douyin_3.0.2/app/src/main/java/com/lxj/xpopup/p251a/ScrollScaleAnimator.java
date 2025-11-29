package com.lxj.xpopup.p251a;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* renamed from: com.lxj.xpopup.a.d */
/* loaded from: classes2.dex */
public class ScrollScaleAnimator extends PopupAnimator {

    /* renamed from: f */
    private int f25577f;

    /* renamed from: g */
    private int f25578g;

    /* renamed from: d */
    private FloatEvaluator f25575d = new FloatEvaluator();

    /* renamed from: e */
    private IntEvaluator f25576e = new IntEvaluator();

    /* renamed from: h */
    private float f25579h = 0.2f;

    /* renamed from: i */
    private float f25580i = 0.0f;

    /* renamed from: c */
    public boolean f25574c = false;

    public ScrollScaleAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: a */
    public void mo10790a() {
        this.f25570a.setAlpha(this.f25579h);
        this.f25570a.setScaleX(this.f25580i);
        if (!this.f25574c) {
            this.f25570a.setScaleY(this.f25580i);
        }
        this.f25570a.post(new Runnable() { // from class: com.lxj.xpopup.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollScaleAnimator.this.m10796e();
                ScrollScaleAnimator.this.f25570a.scrollTo(ScrollScaleAnimator.this.f25577f, ScrollScaleAnimator.this.f25578g);
                if (ScrollScaleAnimator.this.f25570a.getBackground() != null) {
                    ScrollScaleAnimator.this.f25570a.getBackground().setAlpha(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m10796e() {
        switch (this.f25571b) {
            case ScrollAlphaFromLeft:
                this.f25570a.setPivotX(0.0f);
                this.f25570a.setPivotY(this.f25570a.getMeasuredHeight() / 2);
                this.f25577f = this.f25570a.getMeasuredWidth();
                this.f25578g = 0;
                return;
            case ScrollAlphaFromLeftTop:
                this.f25570a.setPivotX(0.0f);
                this.f25570a.setPivotY(0.0f);
                this.f25577f = this.f25570a.getMeasuredWidth();
                this.f25578g = this.f25570a.getMeasuredHeight();
                return;
            case ScrollAlphaFromTop:
                this.f25570a.setPivotX(this.f25570a.getMeasuredWidth() / 2);
                this.f25570a.setPivotY(0.0f);
                this.f25578g = this.f25570a.getMeasuredHeight();
                return;
            case ScrollAlphaFromRightTop:
                this.f25570a.setPivotX(this.f25570a.getMeasuredWidth());
                this.f25570a.setPivotY(0.0f);
                this.f25577f = -this.f25570a.getMeasuredWidth();
                this.f25578g = this.f25570a.getMeasuredHeight();
                return;
            case ScrollAlphaFromRight:
                this.f25570a.setPivotX(this.f25570a.getMeasuredWidth());
                this.f25570a.setPivotY(this.f25570a.getMeasuredHeight() / 2);
                this.f25577f = -this.f25570a.getMeasuredWidth();
                return;
            case ScrollAlphaFromRightBottom:
                this.f25570a.setPivotX(this.f25570a.getMeasuredWidth());
                this.f25570a.setPivotY(this.f25570a.getMeasuredHeight());
                this.f25577f = -this.f25570a.getMeasuredWidth();
                this.f25578g = -this.f25570a.getMeasuredHeight();
                return;
            case ScrollAlphaFromBottom:
                this.f25570a.setPivotX(this.f25570a.getMeasuredWidth() / 2);
                this.f25570a.setPivotY(this.f25570a.getMeasuredHeight());
                this.f25578g = -this.f25570a.getMeasuredHeight();
                return;
            case ScrollAlphaFromLeftBottom:
                this.f25570a.setPivotX(0.0f);
                this.f25570a.setPivotY(this.f25570a.getMeasuredHeight());
                this.f25577f = this.f25570a.getMeasuredWidth();
                this.f25578g = -this.f25570a.getMeasuredHeight();
                return;
            default:
                return;
        }
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: b */
    public void mo10789b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.a.d.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                ScrollScaleAnimator.this.f25570a.setAlpha(ScrollScaleAnimator.this.f25575d.evaluate(animatedFraction, (Number) Float.valueOf(ScrollScaleAnimator.this.f25579h), (Number) Float.valueOf(1.0f)).floatValue());
                ScrollScaleAnimator.this.f25570a.scrollTo(ScrollScaleAnimator.this.f25576e.evaluate(animatedFraction, Integer.valueOf(ScrollScaleAnimator.this.f25577f), (Integer) 0).intValue(), ScrollScaleAnimator.this.f25576e.evaluate(animatedFraction, Integer.valueOf(ScrollScaleAnimator.this.f25578g), (Integer) 0).intValue());
                float floatValue = ScrollScaleAnimator.this.f25575d.evaluate(animatedFraction, (Number) Float.valueOf(ScrollScaleAnimator.this.f25580i), (Number) Float.valueOf(1.0f)).floatValue();
                ScrollScaleAnimator.this.f25570a.setScaleX(floatValue);
                if (!ScrollScaleAnimator.this.f25574c) {
                    ScrollScaleAnimator.this.f25570a.setScaleY(floatValue);
                }
                if (animatedFraction >= 0.9f && ScrollScaleAnimator.this.f25570a.getBackground() != null) {
                    ScrollScaleAnimator.this.f25570a.getBackground().setAlpha((int) (((animatedFraction - 0.9f) / 0.1f) * 255.0f));
                }
            }
        });
        ofFloat.setDuration(XPopup.m10782c()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }

    @Override // com.lxj.xpopup.p251a.PopupAnimator
    /* renamed from: c */
    public void mo10788c() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lxj.xpopup.a.d.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                ScrollScaleAnimator.this.f25570a.setAlpha(ScrollScaleAnimator.this.f25575d.evaluate(animatedFraction, (Number) Float.valueOf(1.0f), (Number) Float.valueOf(ScrollScaleAnimator.this.f25579h)).floatValue());
                ScrollScaleAnimator.this.f25570a.scrollTo(ScrollScaleAnimator.this.f25576e.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(ScrollScaleAnimator.this.f25577f)).intValue(), ScrollScaleAnimator.this.f25576e.evaluate(animatedFraction, (Integer) 0, Integer.valueOf(ScrollScaleAnimator.this.f25578g)).intValue());
                float floatValue = ScrollScaleAnimator.this.f25575d.evaluate(animatedFraction, (Number) Float.valueOf(1.0f), (Number) Float.valueOf(ScrollScaleAnimator.this.f25580i)).floatValue();
                ScrollScaleAnimator.this.f25570a.setScaleX(floatValue);
                if (!ScrollScaleAnimator.this.f25574c) {
                    ScrollScaleAnimator.this.f25570a.setScaleY(floatValue);
                }
                if (ScrollScaleAnimator.this.f25570a.getBackground() != null) {
                    ScrollScaleAnimator.this.f25570a.getBackground().setAlpha((int) (animatedFraction * 255.0f));
                }
            }
        });
        ofFloat.setDuration(XPopup.m10782c()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }
}
