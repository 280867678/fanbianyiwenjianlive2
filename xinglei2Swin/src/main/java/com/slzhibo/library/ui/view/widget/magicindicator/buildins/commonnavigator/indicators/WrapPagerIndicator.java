package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.slzhibo.library.ui.view.widget.magicindicator.FragmentContainerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.UIUtil;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.List;

public class WrapPagerIndicator extends View implements IPagerIndicator {
    private Interpolator mEndInterpolator = new LinearInterpolator();
    private int mFillColor;
    private int mHorizontalPadding;
    private Paint mPaint;
    private List<PositionData> mPositionDataList;
    private RectF mRect = new RectF();
    private float mRoundRadius;
    private boolean mRoundRadiusSet;
    private Interpolator mStartInterpolator = new LinearInterpolator();
    private int mVerticalPadding;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }

    public WrapPagerIndicator(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Style.FILL);
        this.mVerticalPadding = UIUtil.dip2px(context, 5.0d);
        this.mHorizontalPadding = UIUtil.dip2px(context, 12.0d);
    }

    protected void onDraw(Canvas canvas) {
        this.mPaint.setColor(this.mFillColor);
        RectF rectF = this.mRect;
        float f = this.mRoundRadius;
        canvas.drawRoundRect(rectF, f, f, this.mPaint);
    }

    public void onPageScrolled(int i, float f, int i2) {
        i2 = this.mPositionDataList;
        if (i2 == 0) {
            return;
        }
        if (i2.isEmpty() == 0) {
            i2 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i);
            i = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i + 1);
            RectF rectF = this.mRect;
            int i3 = i2.mContentLeft;
            rectF.left = ((float) (i3 - this.mHorizontalPadding)) + (((float) (i.mContentLeft - i3)) * this.mEndInterpolator.getInterpolation(f));
            rectF = this.mRect;
            rectF.top = (float) (i2.mContentTop - this.mVerticalPadding);
            i3 = i2.mContentRight;
            rectF.right = ((float) (this.mHorizontalPadding + i3)) + (((float) (i.mContentRight - i3)) * this.mStartInterpolator.getInterpolation(f));
            i = this.mRect;
            i.bottom = (float) (i2.mContentBottom + this.mVerticalPadding);
            if (this.mRoundRadiusSet == null) {
                this.mRoundRadius = i.height() / 1073741824;
            }
            invalidate();
        }
    }

    public void onPositionDataProvide(List<PositionData> list) {
        this.mPositionDataList = list;
    }

    public Paint getPaint() {
        return this.mPaint;
    }

    public int getVerticalPadding() {
        return this.mVerticalPadding;
    }

    public void setVerticalPadding(int i) {
        this.mVerticalPadding = i;
    }

    public int getHorizontalPadding() {
        return this.mHorizontalPadding;
    }

    public void setHorizontalPadding(int i) {
        this.mHorizontalPadding = i;
    }

    public int getFillColor() {
        return this.mFillColor;
    }

    public void setFillColor(int i) {
        this.mFillColor = i;
    }

    public float getRoundRadius() {
        return this.mRoundRadius;
    }

    public void setRoundRadius(float f) {
        this.mRoundRadius = f;
        this.mRoundRadiusSet = true;
    }

    public Interpolator getStartInterpolator() {
        return this.mStartInterpolator;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.mStartInterpolator = interpolator;
        if (this.mStartInterpolator == null) {
            this.mStartInterpolator = new LinearInterpolator();
        }
    }

    public Interpolator getEndInterpolator() {
        return this.mEndInterpolator;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.mEndInterpolator = interpolator;
        if (this.mEndInterpolator == null) {
            this.mEndInterpolator = new LinearInterpolator();
        }
    }
}
