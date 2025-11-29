package com.slzhibo.library.ui.view.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import com.slzhibo.library.ui.view.span.ImageSpanHelper.VerticalAlignType;
import java.lang.ref.WeakReference;

class SimpleImageSpanHelper implements ImageSpanHelper {
    private WeakReference<Drawable> mDrawableRef;
    private int mHeight;
    private int mMarginBottom;
    private int mMarginLeft;
    private int mMarginRight;
    private final DynamicDrawableSpan mSpan;
    private VerticalAlignType mVerticalAlignType = VerticalAlignType.ALIGN_BOTTOM;
    private int mWidth;

    public SimpleImageSpanHelper(DynamicDrawableSpan dynamicDrawableSpan) {
        this.mSpan = dynamicDrawableSpan;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setMarginLeft(int i) {
        this.mMarginLeft = i;
    }

    public void setMarginRight(int i) {
        this.mMarginRight = i;
    }

    public void setMarginBottom(int i) {
        this.mMarginBottom = i;
    }

    public void setVerticalAlignType(VerticalAlignType verticalAlignType) {
        if (verticalAlignType != null) {
            this.mVerticalAlignType = verticalAlignType;
        }
    }

    public void processDrawable(Drawable drawable) {
        if (drawable != null && this.mHeight > 0) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.mHeight;
            drawable.setBounds(0, 0, (intrinsicWidth * i) / intrinsicHeight, i);
        }
    }

    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        try {
            charSequence = getCachedDrawable();
            canvas.save();
            canvas.translate(f, (float) ((((i5 - i3) - charSequence.getBounds().bottom) / 2) + i3));
            charSequence.draw(canvas);
            canvas.restore();
        } catch (Canvas canvas2) {
            canvas2.printStackTrace();
        }
    }

    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, FontMetricsInt fontMetricsInt) {
        charSequence = getCachedDrawable().getBounds();
        if (fontMetricsInt != null) {
            paint = paint.getFontMetricsInt();
            i = paint.bottom - paint.top;
            paint = (charSequence.bottom - charSequence.top) / 2;
            i /= 4;
            i2 = paint - i;
            paint = -(paint + i);
            fontMetricsInt.ascent = paint;
            fontMetricsInt.top = paint;
            fontMetricsInt.bottom = i2;
            fontMetricsInt.descent = i2;
        }
        return charSequence.right;
    }

    public void updateCacheDrawable() {
        WeakReference weakReference = this.mDrawableRef;
        if (weakReference != null) {
            weakReference.clear();
            this.mDrawableRef = null;
        }
        this.mDrawableRef = new WeakReference(this.mSpan.getDrawable());
    }

    private Drawable getCachedDrawable() {
        WeakReference weakReference = this.mDrawableRef;
        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
        if (drawable != null) {
            return drawable;
        }
        drawable = this.mSpan.getDrawable();
        this.mDrawableRef = new WeakReference(drawable);
        return drawable;
    }
}
