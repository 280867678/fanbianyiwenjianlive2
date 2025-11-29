package com.lxj.xpopup.animator;

import android.view.View;
import com.lxj.xpopup.XPopup;

public class EmptyAnimator extends PopupAnimator {
    public EmptyAnimator(View view) {
        super(view, null);
    }

    public void initAnimator() {
        this.targetView.setAlpha(0.0f);
    }

    public void animateShow() {
        this.targetView.animate().alpha(1.0f).setDuration((long) XPopup.getAnimationDuration()).withLayer().start();
    }

    public void animateDismiss() {
        this.targetView.animate().alpha(0.0f).setDuration((long) XPopup.getAnimationDuration()).withLayer().start();
    }
}
