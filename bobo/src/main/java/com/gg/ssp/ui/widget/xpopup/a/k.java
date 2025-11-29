package com.gg.ssp.ui.widget.xpopup.a;

import android.animation.ValueAnimator;

/* access modifiers changed from: package-private */
/* compiled from: ShadowBgAnimator */
public class k implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ i a;

    k(i iVar) {
        this.a = iVar;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.a.a.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
