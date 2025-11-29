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

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }

    public DrawablePagerIndicator(Context context) {
        super(context);
    }

    public void onPageScrolled(int i, float f, int i2) {
        if (this.mIndicatorDrawable != 0) {
            i2 = this.mPositionDataList;
            if (i2 != 0) {
                if (i2.isEmpty() == 0) {
                    float f2;
                    float f3;
                    i2 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i);
                    i = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i + 1);
                    int i3 = this.mMode;
                    float f4;
                    Rect rect;
                    if (i3 == 0) {
                        f2 = (float) i2.mLeft;
                        f4 = this.mXOffset;
                        f2 += f4;
                        f3 = ((float) i.mLeft) + f4;
                        i2 = ((float) i2.mRight) - f4;
                        i = ((float) i.mRight) - f4;
                        rect = this.mDrawableRect;
                        rect.top = (int) this.mYOffset;
                        rect.bottom = (int) (((float) getHeight()) - this.mYOffset);
                    } else if (i3 == 1) {
                        f2 = (float) i2.mContentLeft;
                        f4 = this.mXOffset;
                        f2 += f4;
                        f3 = ((float) i.mContentLeft) + f4;
                        int i4 = ((float) i2.mContentRight) - f4;
                        i = ((float) i.mContentRight) - f4;
                        rect = this.mDrawableRect;
                        float f5 = (float) i2.mContentTop;
                        float f6 = this.mYOffset;
                        rect.top = (int) (f5 - f6);
                        rect.bottom = (int) (((float) i2.mContentBottom) + f6);
                        i2 = i4;
                    } else {
                        f2 = ((float) i2.mLeft) + ((((float) i2.width()) - this.mDrawableWidth) / 2.0f);
                        f4 = ((float) i.mLeft) + ((((float) i.width()) - this.mDrawableWidth) / 2.0f);
                        i2 = ((((float) i2.width()) + this.mDrawableWidth) / 1073741824) + ((float) i2.mLeft);
                        i = ((((float) i.width()) + this.mDrawableWidth) / 1073741824) + ((float) i.mLeft);
                        this.mDrawableRect.top = (int) ((((float) getHeight()) - this.mDrawableHeight) - this.mYOffset);
                        this.mDrawableRect.bottom = (int) (((float) getHeight()) - this.mYOffset);
                        f3 = f4;
                    }
                    this.mDrawableRect.left = (int) (f2 + ((f3 - f2) * this.mStartInterpolator.getInterpolation(f)));
                    this.mDrawableRect.right = (int) (i2 + ((i - i2) * this.mEndInterpolator.getInterpolation(f)));
                    this.mIndicatorDrawable.setBounds(this.mDrawableRect);
                    invalidate();
                }
            }
        }
    }

    protected void onDraw(Canvas canvas) {
        Drawable drawable = this.mIndicatorDrawable;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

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
        if (!(i == 2 || i == 0)) {
            if (i != 1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("mode ");
                stringBuilder.append(i);
                stringBuilder.append(" not supported.");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        this.mMode = i;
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
