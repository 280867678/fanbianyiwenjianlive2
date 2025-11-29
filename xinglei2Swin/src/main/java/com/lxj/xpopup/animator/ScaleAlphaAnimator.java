package com.lxj.xpopup.animator;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

public class ScaleAlphaAnimator extends PopupAnimator {

    /* renamed from: com.lxj.xpopup.animator.ScaleAlphaAnimator$2 */
    static /* synthetic */ class AnonymousClass2 {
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
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScaleAlphaFromCenter;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScaleAlphaFromLeftTop;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScaleAlphaFromRightTop;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScaleAlphaFromLeftBottom;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.lxj.xpopup.enums.PopupAnimation.ScaleAlphaFromRightBottom;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.animator.ScaleAlphaAnimator.2.<clinit>():void");
        }
    }

    public ScaleAlphaAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    public void initAnimator() {
        this.targetView.setScaleX(0.0f);
        this.targetView.setScaleY(0.0f);
        this.targetView.setAlpha(0.0f);
        this.targetView.post(new Runnable() {
            public void run() {
                ScaleAlphaAnimator.this.applyPivot();
            }
        });
    }

    private void applyPivot() {
        int i = AnonymousClass2.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
        View view;
        if (i == 1) {
            view = this.targetView;
            view.setPivotX((float) (view.getMeasuredWidth() / 2));
            view = this.targetView;
            view.setPivotY((float) (view.getMeasuredHeight() / 2));
        } else if (i == 2) {
            this.targetView.setPivotX(0.0f);
            this.targetView.setPivotY(0.0f);
        } else if (i == 3) {
            view = this.targetView;
            view.setPivotX((float) view.getMeasuredWidth());
            this.targetView.setPivotY(0.0f);
        } else if (i == 4) {
            this.targetView.setPivotX(0.0f);
            view = this.targetView;
            view.setPivotY((float) view.getMeasuredHeight());
        } else if (i == 5) {
            view = this.targetView;
            view.setPivotX((float) view.getMeasuredWidth());
            view = this.targetView;
            view.setPivotY((float) view.getMeasuredHeight());
        }
    }

    public void animateShow() {
        this.targetView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration((long) XPopup.getAnimationDuration()).setInterpolator(new OvershootInterpolator(1.0f)).withLayer().start();
    }

    public void animateDismiss() {
        this.targetView.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration((long) XPopup.getAnimationDuration()).setInterpolator(new FastOutSlowInInterpolator()).withLayer().start();
    }
}
