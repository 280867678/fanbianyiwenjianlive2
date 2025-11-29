package com.lxj.xpopup.animator;

import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

public class TranslateAlphaAnimator extends PopupAnimator {
    private float defTranslationX;
    private float defTranslationY;
    private float startTranslationX;
    private float startTranslationY;

    /* renamed from: com.lxj.xpopup.animator.TranslateAlphaAnimator$1 */
    static /* synthetic */ class AnonymousClass1 {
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
            r1 = com.lxj.xpopup.enums.PopupAnimation.TranslateAlphaFromLeft;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.lxj.xpopup.enums.PopupAnimation.TranslateAlphaFromTop;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.lxj.xpopup.enums.PopupAnimation.TranslateAlphaFromRight;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$lxj$xpopup$enums$PopupAnimation;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.lxj.xpopup.enums.PopupAnimation.TranslateAlphaFromBottom;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.animator.TranslateAlphaAnimator.1.<clinit>():void");
        }
    }

    public TranslateAlphaAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    public void initAnimator() {
        this.defTranslationX = this.targetView.getTranslationX();
        this.defTranslationY = this.targetView.getTranslationY();
        this.targetView.setAlpha(0.0f);
        applyTranslation();
        this.startTranslationX = this.targetView.getTranslationX();
        this.startTranslationY = this.targetView.getTranslationY();
    }

    private void applyTranslation() {
        int i = AnonymousClass1.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
        View view;
        if (i == 1) {
            view = this.targetView;
            view.setTranslationX((float) (-view.getMeasuredWidth()));
        } else if (i == 2) {
            view = this.targetView;
            view.setTranslationY((float) (-view.getMeasuredHeight()));
        } else if (i == 3) {
            view = this.targetView;
            view.setTranslationX((float) view.getMeasuredWidth());
        } else if (i == 4) {
            view = this.targetView;
            view.setTranslationY((float) view.getMeasuredHeight());
        }
    }

    public void animateShow() {
        this.targetView.animate().translationX(this.defTranslationX).translationY(this.defTranslationY).alpha(1.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration((long) XPopup.getAnimationDuration()).withLayer().start();
    }

    public void animateDismiss() {
        this.targetView.animate().translationX(this.startTranslationX).translationY(this.startTranslationY).alpha(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration((long) XPopup.getAnimationDuration()).withLayer().start();
    }
}
