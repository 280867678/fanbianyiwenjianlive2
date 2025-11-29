package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.slzhibo.library.ui.view.widget.magicindicator.FragmentContainerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.List;

public class DrawablePagerIndicator extends View implements IPagerIndicator {
    public static final int MODE_EXACTLY = 2;
    public static final int MODE_MATCH_EDGE = 0;
    public static final int MODE_WRAP_CONTENT = 1;
    private float mDrawableHeight;
    private Rect mDrawableRect = new Rect();
    private float mDrawableWidth;
    private Interpolator mEndInterpolator = new LinearInterpolator();
    private Drawable mIndicatorDrawable;
    private int mMode;
    private List<PositionData> mPositionDataList;
    private Interpolator mStartInterpolator = new LinearInterpolator();
    private float mXOffset;
    private float mYOffset;

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public DrawablePagerIndicator(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list;
        float f2;
        float f3;
        float f4;
        float f5;
        if (this.mIndicatorDrawable != null && (list = this.mPositionDataList) != null && !list.isEmpty()) {
            PositionData imitativePositionData = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i);
            PositionData imitativePositionData2 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i + 1);
            int i3 = this.mMode;
            if (i3 == 0) {
                f5 = ((float) imitativePositionData.mLeft) + this.mXOffset;
                f4 = ((float) imitativePositionData2.mLeft) + this.mXOffset;
                f2 = ((float) imitativePositionData.mRight) - this.mXOffset;
                f3 = ((float) imitativePositionData2.mRight) - this.mXOffset;
                Rect rect = this.mDrawableRect;
                rect.top = (int) this.mYOffset;
                rect.bottom = (int) (((float) getHeight()) - this.mYOffset);
            } else if (i3 == 1) {
                f5 = ((float) imitativePositionData.mContentLeft) + this.mXOffset;
                f4 = ((float) imitativePositionData2.mContentLeft) + this.mXOffset;
                float f6 = ((float) imitativePositionData.mContentRight) - this.mXOffset;
                f3 = ((float) imitativePositionData2.mContentRight) - this.mXOffset;
                this.mDrawableRect.top = (int) (((float) imitativePositionData.mContentTop) - this.mYOffset);
                this.mDrawableRect.bottom = (int) (((float) imitativePositionData.mContentBottom) + this.mYOffset);
                f2 = f6;
            } else {
                f5 = ((float) imitativePositionData.mLeft) + ((((float) imitativePositionData.width()) - this.mDrawableWidth) / 2.0f);
                f4 = ((float) imitativePositionData2.mLeft) + ((((float) imitativePositionData2.width()) - this.mDrawableWidth) / 2.0f);
                f2 = ((((float) imitativePositionData.width()) + this.mDrawableWidth) / 2.0f) + ((float) imitativePositionData.mLeft);
                f3 = ((((float) imitativePositionData2.width()) + this.mDrawableWidth) / 2.0f) + ((float) imitativePositionData2.mLeft);
                this.mDrawableRect.top = (int) ((((float) getHeight()) - this.mDrawableHeight) - this.mYOffset);
                this.mDrawableRect.bottom = (int) (((float) getHeight()) - this.mYOffset);
            }
            this.mDrawableRect.left = (int) (f5 + ((f4 - f5) * this.mStartInterpolator.getInterpolation(f)));
            this.mDrawableRect.right = (int) (f2 + ((f3 - f2) * this.mEndInterpolator.getInterpolation(f)));
            this.mIndicatorDrawable.setBounds(this.mDrawableRect);
            invalidate();
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Drawable drawable = this.mIndicatorDrawable;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    public void onPositionDataProvide(List<PositionData> list) {
        this.mPositionDataList = list;
    }

    public Drawable getIndicatorDrawable() {
        return this.mIndicatorDrawable;
    }

    public void setIndicatorDrawable(Drawable drawable) {
        this.mIndicatorDrawable = drawable;
    }

    public Interpolator getStartInterpolator() {
        return this.mStartInterpolator;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.mStartInterpolator = interpolator;
    }

    public Interpolator getEndInterpolator() {
        return this.mEndInterpolator;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.mEndInterpolator = interpolator;
    }

    public int getMode() {
        return this.mMode;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.mMode = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    public float getDrawableHeight() {
        return this.mDrawableHeight;
    }

    public void setDrawableHeight(float f) {
        this.mDrawableHeight = f;
    }

    public float getDrawableWidth() {
        return this.mDrawableWidth;
    }

    public void setDrawableWidth(float f) {
        this.mDrawableWidth = f;
    }

    public float getYOffset() {
        return this.mYOffset;
    }

    public void setYOffset(float f) {
        this.mYOffset = f;
    }

    public float getXOffset() {
        return this.mXOffset;
    }

    public void setXOffset(float f) {
        this.mXOffset = f;
    }
}
