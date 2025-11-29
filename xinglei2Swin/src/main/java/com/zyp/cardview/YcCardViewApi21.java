package com.zyp.cardview;

import android.content.Context;
import android.util.Log;

class YcCardViewApi21 implements YcCardViewImpl {
    public void initStatic() {
    }

    YcCardViewApi21() {
    }

    public void initialize(YcCardViewDelegate ycCardViewDelegate, Context context, int i, float f, float f2, float f3, int i2, int i3) {
        Log.e("AAA", "CardViewApi21");
        ycCardViewDelegate.setCardBackground(new YcRoundRectDrawable(i, f));
        context = ycCardViewDelegate.getCardView();
        context.setClipToOutline(1);
        context.setElevation(f2);
        setMaxElevation(ycCardViewDelegate, f3);
    }

    public void setRadius(YcCardViewDelegate ycCardViewDelegate, float f) {
        getCardBackground(ycCardViewDelegate).setRadius(f);
    }

    public void setMaxElevation(YcCardViewDelegate ycCardViewDelegate, float f) {
        getCardBackground(ycCardViewDelegate).setPadding(f, ycCardViewDelegate.getUseCompatPadding(), ycCardViewDelegate.getPreventCornerOverlap());
        updatePadding(ycCardViewDelegate);
    }

    public float getMaxElevation(YcCardViewDelegate ycCardViewDelegate) {
        return getCardBackground(ycCardViewDelegate).getPadding();
    }

    public float getMinWidth(YcCardViewDelegate ycCardViewDelegate) {
        return getRadius(ycCardViewDelegate) * 2.0f;
    }

    public float getMinHeight(YcCardViewDelegate ycCardViewDelegate) {
        return getRadius(ycCardViewDelegate) * 2.0f;
    }

    public float getRadius(YcCardViewDelegate ycCardViewDelegate) {
        return getCardBackground(ycCardViewDelegate).getRadius();
    }

    public void setElevation(YcCardViewDelegate ycCardViewDelegate, float f) {
        ycCardViewDelegate.getCardView().setElevation(f);
    }

    public float getElevation(YcCardViewDelegate ycCardViewDelegate) {
        return ycCardViewDelegate.getCardView().getElevation();
    }

    public void updatePadding(YcCardViewDelegate ycCardViewDelegate) {
        if (ycCardViewDelegate.getUseCompatPadding()) {
            float maxElevation = getMaxElevation(ycCardViewDelegate);
            float radius = getRadius(ycCardViewDelegate);
            int ceil = (int) Math.ceil((double) YcRoundRectDrawableWithShadow.calculateHorizontalPadding(maxElevation, radius, ycCardViewDelegate.getPreventCornerOverlap()));
            int ceil2 = (int) Math.ceil((double) YcRoundRectDrawableWithShadow.calculateVerticalPadding(maxElevation, radius, ycCardViewDelegate.getPreventCornerOverlap()));
            ycCardViewDelegate.setShadowPadding(ceil, ceil2, ceil, ceil2);
            return;
        }
        ycCardViewDelegate.setShadowPadding(0, 0, 0, 0);
    }

    public void onCompatPaddingChanged(YcCardViewDelegate ycCardViewDelegate) {
        setMaxElevation(ycCardViewDelegate, getMaxElevation(ycCardViewDelegate));
    }

    public void onPreventCornerOverlapChanged(YcCardViewDelegate ycCardViewDelegate) {
        setMaxElevation(ycCardViewDelegate, getMaxElevation(ycCardViewDelegate));
    }

    public void setBackgroundColor(YcCardViewDelegate ycCardViewDelegate, int i) {
        getCardBackground(ycCardViewDelegate).setColor(i);
    }

    private YcRoundRectDrawable getCardBackground(YcCardViewDelegate ycCardViewDelegate) {
        return (YcRoundRectDrawable) ycCardViewDelegate.getCardBackground();
    }
}
