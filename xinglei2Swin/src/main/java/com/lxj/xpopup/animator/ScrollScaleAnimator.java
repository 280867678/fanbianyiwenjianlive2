package com.lxj.xpopup.animator;

import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

public class ScrollScaleAnimator extends PopupAnimator {
    private IntEvaluator intEvaluator = new IntEvaluator();
    public boolean isOnlyScaleX = null;
    private float startAlpha = 0.0f;
    private float startScale = 0.0f;
    private int startScrollX;
    private int startScrollY;

    /* renamed from: com.lxj.xpopup.animator.ScrollScaleAnimator$4 */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$lxj$xpopup$enums$PopupAnimation = new int[PopupAnimation.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.lxj.xpopup.enums.PopupAnimation.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$lxj$xpopup$enums$PopupAnimation = r0;
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScrollAlphaFromLeft;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScrollAlphaFromLeftTop;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScrollAlphaFromTop;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScrollAlphaFromRightTop;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScrollAlphaFromRight;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScrollAlphaFromRightBottom;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScrollAlphaFromBottom;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScrollAlphaFromLeftBottom;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r2 = 8;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.animator.ScrollScaleAnimator.4.<clinit>():void");
        }
    }

    public ScrollScaleAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    public void initAnimator() {
        this.targetView.setAlpha(this.startAlpha);
        this.targetView.setScaleX(this.startScale);
        if (!this.isOnlyScaleX) {
            this.targetView.setScaleY(this.startScale);
        }
        this.targetView.post(new Runnable() {
            public void run() {
                ScrollScaleAnimator.this.applyPivot();
                PopupAnimator popupAnimator = ScrollScaleAnimator.this;
                popupAnimator.targetView.scrollTo(popupAnimator.startScrollX, ScrollScaleAnimator.this.startScrollY);
            }
        });
    }

    private void applyPivot() {
        View view;
        switch (AnonymousClass4.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()]) {
            case 1:
                this.targetView.setPivotX(0.0f);
                view = this.targetView;
                view.setPivotY((float) (view.getMeasuredHeight() / 2));
                this.startScrollX = this.targetView.getMeasuredWidth();
                this.startScrollY = 0;
                return;
            case 2:
                this.targetView.setPivotX(0.0f);
                this.targetView.setPivotY(0.0f);
                this.startScrollX = this.targetView.getMeasuredWidth();
                this.startScrollY = this.targetView.getMeasuredHeight();
                return;
            case 3:
                view = this.targetView;
                view.setPivotX((float) (view.getMeasuredWidth() / 2));
                this.targetView.setPivotY(0.0f);
                this.startScrollY = this.targetView.getMeasuredHeight();
                return;
            case 4:
                view = this.targetView;
                view.setPivotX((float) view.getMeasuredWidth());
                this.targetView.setPivotY(0.0f);
                this.startScrollX = -this.targetView.getMeasuredWidth();
                this.startScrollY = this.targetView.getMeasuredHeight();
                return;
            case 5:
                view = this.targetView;
                view.setPivotX((float) view.getMeasuredWidth());
                view = this.targetView;
                view.setPivotY((float) (view.getMeasuredHeight() / 2));
                this.startScrollX = -this.targetView.getMeasuredWidth();
                return;
            case 6:
                view = this.targetView;
                view.setPivotX((float) view.getMeasuredWidth());
                view = this.targetView;
                view.setPivotY((float) view.getMeasuredHeight());
                this.startScrollX = -this.targetView.getMeasuredWidth();
                this.startScrollY = -this.targetView.getMeasuredHeight();
                return;
            case 7:
                view = this.targetView;
                view.setPivotX((float) (view.getMeasuredWidth() / 2));
                view = this.targetView;
                view.setPivotY((float) view.getMeasuredHeight());
                this.startScrollY = -this.targetView.getMeasuredHeight();
                return;
            case 8:
                this.targetView.setPivotX(0.0f);
                view = this.targetView;
                view.setPivotY((float) view.getMeasuredHeight());
                this.startScrollX = this.targetView.getMeasuredWidth();
                this.startScrollY = -this.targetView.getMeasuredHeight();
                return;
            default:
                return;
        }
    }

    public void animateShow() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = valueAnimator.getAnimatedFraction();
                ScrollScaleAnimator.this.targetView.setAlpha(valueAnimator);
                PopupAnimator popupAnimator = ScrollScaleAnimator.this;
                View view = popupAnimator.targetView;
                IntEvaluator access$300 = popupAnimator.intEvaluator;
                Integer valueOf = Integer.valueOf(ScrollScaleAnimator.this.startScrollX);
                Integer valueOf2 = Integer.valueOf(0);
                view.scrollTo(access$300.evaluate(valueAnimator, valueOf, valueOf2).intValue(), ScrollScaleAnimator.this.intEvaluator.evaluate(valueAnimator, Integer.valueOf(ScrollScaleAnimator.this.startScrollY), valueOf2).intValue());
                ScrollScaleAnimator.this.targetView.setScaleX(valueAnimator);
                popupAnimator = ScrollScaleAnimator.this;
                if (!popupAnimator.isOnlyScaleX) {
                    popupAnimator.targetView.setScaleY(valueAnimator);
                }
            }
        });
        ofFloat.setDuration((long) XPopup.getAnimationDuration()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }

    public void animateDismiss() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = valueAnimator.getAnimatedFraction();
                float f = 1.0f - valueAnimator;
                ScrollScaleAnimator.this.targetView.setAlpha(f);
                PopupAnimator popupAnimator = ScrollScaleAnimator.this;
                View view = popupAnimator.targetView;
                IntEvaluator access$300 = popupAnimator.intEvaluator;
                Integer valueOf = Integer.valueOf(0);
                view.scrollTo(access$300.evaluate(valueAnimator, valueOf, Integer.valueOf(ScrollScaleAnimator.this.startScrollX)).intValue(), ScrollScaleAnimator.this.intEvaluator.evaluate(valueAnimator, valueOf, Integer.valueOf(ScrollScaleAnimator.this.startScrollY)).intValue());
                ScrollScaleAnimator.this.targetView.setScaleX(f);
                valueAnimator = ScrollScaleAnimator.this;
                if (!valueAnimator.isOnlyScaleX) {
                    valueAnimator.targetView.setScaleY(f);
                }
            }
        });
        ofFloat.setDuration((long) XPopup.getAnimationDuration()).setInterpolator(new FastOutSlowInInterpolator());
        ofFloat.start();
    }
}
