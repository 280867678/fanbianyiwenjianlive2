package com.lxj.xpopup.animator;

import android.view.View;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* loaded from: classes7.dex */
public abstract class PopupAnimator {
    public PopupAnimation popupAnimation;
    public View targetView;

    public abstract void animateDismiss();

    public abstract void animateShow();

    public abstract void initAnimator();

    public PopupAnimator() {
    }

    public PopupAnimator(View view) {
        this(view, null);
    }

    public PopupAnimator(View view, PopupAnimation popupAnimation) {
        this.targetView = view;
        this.popupAnimation = popupAnimation;
    }

    public int getDuration() {
        return XPopup.getAnimationDuration();
    }
}
