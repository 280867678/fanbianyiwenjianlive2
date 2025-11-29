package com.lxj.xpopup.animator;

import android.animation.FloatEvaluator;
import android.graphics.Bitmap;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.util.XPopupUtils;

public class BlurAnimator extends PopupAnimator {
    public Bitmap decorBitmap;
    private FloatEvaluator evaluate = new FloatEvaluator();
    public boolean hasShadowBg = false;

    public void animateDismiss() {
    }

    public void animateShow() {
    }

    public BlurAnimator(View view) {
        super(view);
    }

    public void initAnimator() {
        Drawable bitmapDrawable = new BitmapDrawable(this.targetView.getResources(), XPopupUtils.renderScriptBlur(this.targetView.getContext(), this.decorBitmap, 25.0f, true));
        if (this.hasShadowBg) {
            bitmapDrawable.setColorFilter(XPopup.getShadowBgColor(), Mode.SRC_OVER);
        }
        this.targetView.setBackground(bitmapDrawable);
    }
}
