package com.zyp.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

class YcCardViewEclairMr1 implements YcCardViewImpl {
    final RectF sCornerRect = new RectF();

    public void onCompatPaddingChanged(YcCardViewDelegate ycCardViewDelegate) {
    }

    YcCardViewEclairMr1() {
    }

    public void initStatic() {
        YcRoundRectDrawableWithShadow.sRoundRectHelper = new RoundRectHelper() {
            public void drawRoundRect(Canvas canvas, RectF rectF, float f, Paint paint) {
                AnonymousClass1 anonymousClass1 = this;
                Canvas canvas2 = canvas;
                RectF rectF2 = rectF;
                float f2 = 2.0f * f;
                float width = (rectF.width() - f2) - 1.0f;
                float height = (rectF.height() - f2) - 1.0f;
                if (f >= 1.0f) {
                    float f3 = f + 0.5f;
                    float f4 = -f3;
                    YcCardViewEclairMr1.this.sCornerRect.set(f4, f4, f3, f3);
                    int save = canvas.save();
                    canvas2.translate(rectF2.left + f3, rectF2.top + f3);
                    Paint paint2 = paint;
                    canvas.drawArc(YcCardViewEclairMr1.this.sCornerRect, 180.0f, 90.0f, true, paint2);
                    canvas2.translate(width, 0.0f);
                    canvas2.rotate(90.0f);
                    canvas.drawArc(YcCardViewEclairMr1.this.sCornerRect, 180.0f, 90.0f, true, paint2);
                    canvas2.translate(height, 0.0f);
                    canvas2.rotate(90.0f);
                    canvas.drawArc(YcCardViewEclairMr1.this.sCornerRect, 180.0f, 90.0f, true, paint2);
                    canvas2.translate(width, 0.0f);
                    canvas2.rotate(90.0f);
                    canvas.drawArc(YcCardViewEclairMr1.this.sCornerRect, 180.0f, 90.0f, true, paint2);
                    canvas2.restoreToCount(save);
                    f4 = (rectF2.left + f3) - 1.0f;
                    float f5 = rectF2.top;
                    canvas.drawRect(f4, f5, (rectF2.right - f3) + 1.0f, f5 + f3, paint2);
                    f4 = (rectF2.left + f3) - 1.0f;
                    float f6 = rectF2.bottom;
                    canvas.drawRect(f4, (f6 - f3) + 1.0f, (rectF2.right - f3) + 1.0f, f6, paint2);
                }
                canvas.drawRect(rectF2.left, Math.max(0.0f, f - 1.0f) + rectF2.top, rectF2.right, (rectF2.bottom - f) + 1.0f, paint);
            }
        };
    }

    public void initialize(YcCardViewDelegate ycCardViewDelegate, Context context, int i, float f, float f2, float f3, int i2, int i3) {
        Drawable createBackground = createBackground(context, i, f, f2, f3, i2, i3);
        createBackground.setAddPaddingForCorners(ycCardViewDelegate.getPreventCornerOverlap());
        YcCardViewDelegate ycCardViewDelegate2 = ycCardViewDelegate;
        ycCardViewDelegate.setCardBackground(createBackground);
        updatePadding(ycCardViewDelegate);
    }

    private YcRoundRectDrawableWithShadow createBackground(Context context, int i, float f, float f2, float f3, int i2, int i3) {
        return new YcRoundRectDrawableWithShadow(context.getResources(), i, f, f2, f3, i2, i3);
    }

    public void updatePadding(YcCardViewDelegate ycCardViewDelegate) {
        Rect rect = new Rect();
        getShadowBackground(ycCardViewDelegate).getMaxShadowAndCornerPadding(rect);
        ycCardViewDelegate.setMinWidthHeightInternal((int) Math.ceil((double) getMinWidth(ycCardViewDelegate)), (int) Math.ceil((double) getMinHeight(ycCardViewDelegate)));
        ycCardViewDelegate.setShadowPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void onPreventCornerOverlapChanged(YcCardViewDelegate ycCardViewDelegate) {
        getShadowBackground(ycCardViewDelegate).setAddPaddingForCorners(ycCardViewDelegate.getPreventCornerOverlap());
        updatePadding(ycCardViewDelegate);
    }

    public void setBackgroundColor(YcCardViewDelegate ycCardViewDelegate, int i) {
        getShadowBackground(ycCardViewDelegate).setColor(i);
    }

    public void setRadius(YcCardViewDelegate ycCardViewDelegate, float f) {
        getShadowBackground(ycCardViewDelegate).setCornerRadius(f);
        updatePadding(ycCardViewDelegate);
    }

    public float getRadius(YcCardViewDelegate ycCardViewDelegate) {
        return getShadowBackground(ycCardViewDelegate).getCornerRadius();
    }

    public void setElevation(YcCardViewDelegate ycCardViewDelegate, float f) {
        getShadowBackground(ycCardViewDelegate).setShadowSize(f);
    }

    public float getElevation(YcCardViewDelegate ycCardViewDelegate) {
        return getShadowBackground(ycCardViewDelegate).getShadowSize();
    }

    public void setMaxElevation(YcCardViewDelegate ycCardViewDelegate, float f) {
        getShadowBackground(ycCardViewDelegate).setMaxShadowSize(f);
        updatePadding(ycCardViewDelegate);
    }

    public float getMaxElevation(YcCardViewDelegate ycCardViewDelegate) {
        return getShadowBackground(ycCardViewDelegate).getMaxShadowSize();
    }

    public float getMinWidth(YcCardViewDelegate ycCardViewDelegate) {
        return getShadowBackground(ycCardViewDelegate).getMinWidth();
    }

    public float getMinHeight(YcCardViewDelegate ycCardViewDelegate) {
        return getShadowBackground(ycCardViewDelegate).getMinHeight();
    }

    private YcRoundRectDrawableWithShadow getShadowBackground(YcCardViewDelegate ycCardViewDelegate) {
        return (YcRoundRectDrawableWithShadow) ycCardViewDelegate.getCardBackground();
    }
}
