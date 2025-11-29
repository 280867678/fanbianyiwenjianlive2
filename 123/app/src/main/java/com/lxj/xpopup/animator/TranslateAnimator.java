package com.lxj.xpopup.animator;

import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* loaded from: classes.dex */
public class TranslateAnimator extends PopupAnimator {
    private boolean hasInitDefTranslation = false;
    private float initTranslationX;
    private float initTranslationY;
    private int oldHeight;
    private int oldWidth;
    private float startTranslationX;
    private float startTranslationY;

    public TranslateAnimator(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    @Override // com.lxj.xpopup.animator.PopupAnimator
    public void initAnimator() {
        if (!this.hasInitDefTranslation) {
            this.initTranslationX = this.targetView.getTranslationX();
            this.initTranslationY = this.targetView.getTranslationY();
            this.hasInitDefTranslation = true;
        }
        applyTranslation();
        this.startTranslationX = this.targetView.getTranslationX();
        this.startTranslationY = this.targetView.getTranslationY();
        this.oldWidth = this.targetView.getMeasuredWidth();
        this.oldHeight = this.targetView.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lxj.xpopup.animator.TranslateAnimator$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$lxj$xpopup$enums$PopupAnimation = new int[PopupAnimation.values().length];

        static {
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lxj$xpopup$enums$PopupAnimation[PopupAnimation.TranslateFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void applyTranslation() {
        int i = AnonymousClass1.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
        if (i == 1) {
            View view = this.targetView;
            view.setTranslationX(-view.getRight());
        } else if (i == 2) {
            View view2 = this.targetView;
            view2.setTranslationY(-view2.getBottom());
        } else if (i == 3) {
            View view3 = this.targetView;
            view3.setTranslationX(((View) view3.getParent()).getMeasuredWidth() - this.targetView.getLeft());
        } else if (i == 4) {
            View view4 = this.targetView;
            view4.setTranslationY(((View) view4.getParent()).getMeasuredHeight() - this.targetView.getTop());
        }
    }

    @Override // com.lxj.xpopup.animator.PopupAnimator
    public void animateShow() {
        this.targetView.animate().translationX(this.initTranslationX).translationY(this.initTranslationY).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.getAnimationDuration()).withLayer().start();
    }

    @Override // com.lxj.xpopup.animator.PopupAnimator
    public void animateDismiss() {
        int i = AnonymousClass1.$SwitchMap$com$lxj$xpopup$enums$PopupAnimation[this.popupAnimation.ordinal()];
        if (i == 1) {
            this.startTranslationX -= this.targetView.getMeasuredWidth() - this.oldWidth;
        } else if (i == 2) {
            this.startTranslationY -= this.targetView.getMeasuredHeight() - this.oldHeight;
        } else if (i == 3) {
            this.startTranslationX += this.targetView.getMeasuredWidth() - this.oldWidth;
        } else if (i == 4) {
            this.startTranslationY += this.targetView.getMeasuredHeight() - this.oldHeight;
        }
        this.targetView.animate().translationX(this.startTranslationX).translationY(this.startTranslationY).setInterpolator(new FastOutSlowInInterpolator()).setDuration(XPopup.getAnimationDuration()).withLayer().start();
    }
}
