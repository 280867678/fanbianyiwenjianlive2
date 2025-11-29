package com.lxj.xpopup.animator;

import android.animation.FloatEvaluator;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.util.XPopupUtils;

/* loaded from: classes7.dex */
public class BlurAnimator extends PopupAnimator {
    public Bitmap decorBitmap;
    private FloatEvaluator evaluate = new FloatEvaluator();
    public boolean hasShadowBg = false;

    @Override // com.lxj.xpopup.animator.PopupAnimator
    public void animateDismiss() {
    }

    @Override // com.lxj.xpopup.animator.PopupAnimator
    public void animateShow() {
    }

    public BlurAnimator(View view) {
        super(view);
    }

    public BlurAnimator() {
    }

    @Override // com.lxj.xpopup.animator.PopupAnimator
    public void initAnimator() {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.targetView.getResources(), XPopupUtils.renderScriptBlur(this.targetView.getContext(), this.decorBitmap, 25.0f, true));
        if (this.hasShadowBg) {
            bitmapDrawable.setColorFilter(XPopup.getShadowBgColor(), PorterDuff.Mode.SRC_OVER);
        }
        this.targetView.setBackground(bitmapDrawable);
    }
}
