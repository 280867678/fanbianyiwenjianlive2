package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.slzhibo.library.ui.view.widget.magicindicator.FragmentContainerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.ArgbEvaluatorHolder;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.UIUtil;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.Arrays;
import java.util.List;

public class BezierPagerIndicator extends View implements IPagerIndicator {
    private List<Integer> mColors;
    private Interpolator mEndInterpolator = new DecelerateInterpolator();
    private float mLeftCircleRadius;
    private float mLeftCircleX;
    private float mMaxCircleRadius;
    private float mMinCircleRadius;
    private Paint mPaint;
    private Path mPath = new Path();
    private List<PositionData> mPositionDataList;
    private float mRightCircleRadius;
    private float mRightCircleX;
    private Interpolator mStartInterpolator = new AccelerateInterpolator();
    private float mYOffset;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }

    public BezierPagerIndicator(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Style.FILL);
        this.mMaxCircleRadius = (float) UIUtil.dip2px(context, 3.5d);
        this.mMinCircleRadius = (float) UIUtil.dip2px(context, 2.0d);
        this.mYOffset = (float) UIUtil.dip2px(context, 1.5d);
    }

    protected void onDraw(Canvas canvas) {
        canvas.drawCircle(this.mLeftCircleX, (((float) getHeight()) - this.mYOffset) - this.mMaxCircleRadius, this.mLeftCircleRadius, this.mPaint);
        canvas.drawCircle(this.mRightCircleX, (((float) getHeight()) - this.mYOffset) - this.mMaxCircleRadius, this.mRightCircleRadius, this.mPaint);
        drawBezierCurve(canvas);
    }

    private void drawBezierCurve(Canvas canvas) {
        this.mPath.reset();
        float height = (((float) getHeight()) - this.mYOffset) - this.mMaxCircleRadius;
        this.mPath.moveTo(this.mRightCircleX, height);
        this.mPath.lineTo(this.mRightCircleX, height - this.mRightCircleRadius);
        Path path = this.mPath;
        float f = this.mRightCircleX;
        float f2 = this.mLeftCircleX;
        path.quadTo(f + ((f2 - f) / 2.0f), height, f2, height - this.mLeftCircleRadius);
        this.mPath.lineTo(this.mLeftCircleX, this.mLeftCircleRadius + height);
        path = this.mPath;
        f = this.mRightCircleX;
        path.quadTo(((this.mLeftCircleX - f) / 2.0f) + f, height, f, this.mRightCircleRadius + height);
        this.mPath.close();
        canvas.drawPath(this.mPath, this.mPaint);
    }

    public void onPageScrolled(int i, float f, int i2) {
        i2 = this.mPositionDataList;
        if (i2 == 0) {
            return;
        }
        if (i2.isEmpty() == 0) {
            i2 = this.mColors;
            if (i2 != 0 && i2.size() > 0) {
                this.mPaint.setColor(ArgbEvaluatorHolder.eval(f, ((Integer) this.mColors.get(Math.abs(i) % this.mColors.size())).intValue(), ((Integer) this.mColors.get(Math.abs(i + 1) % this.mColors.size())).intValue()));
            }
            i2 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i);
            i = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i + 1);
            int i3 = i2.mLeft;
            i2 = (float) (i3 + ((i2.mRight - i3) / 2));
            i3 = i.mLeft;
            i = ((float) (i3 + ((i.mRight - i3) / 2))) - i2;
            this.mLeftCircleX = (this.mStartInterpolator.getInterpolation(f) * i) + i2;
            this.mRightCircleX = i2 + (i * this.mEndInterpolator.getInterpolation(f));
            i = this.mMaxCircleRadius;
            this.mLeftCircleRadius = i + ((this.mMinCircleRadius - i) * this.mEndInterpolator.getInterpolation(f));
            i = this.mMinCircleRadius;
            this.mRightCircleRadius = i + ((this.mMaxCircleRadius - i) * this.mStartInterpolator.getInterpolation(f));
            invalidate();
        }
    }

    public void onPositionDataProvide(List<PositionData> list) {
        this.mPositionDataList = list;
    }

    public float getMaxCircleRadius() {
        return this.mMaxCircleRadius;
    }

    public void setMaxCircleRadius(float f) {
        this.mMaxCircleRadius = f;
    }

    public float getMinCircleRadius() {
        return this.mMinCircleRadius;
    }

    public void setMinCircleRadius(float f) {
        this.mMinCircleRadius = f;
    }

    public float getYOffset() {
        return this.mYOffset;
    }

    public void setYOffset(float f) {
        this.mYOffset = f;
    }

    public void setColors(Integer... numArr) {
        this.mColors = Arrays.asList(numArr);
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.mStartInterpolator = interpolator;
        if (this.mStartInterpolator == null) {
            this.mStartInterpolator = new AccelerateInterpolator();
        }
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.mEndInterpolator = interpolator;
        if (this.mEndInterpolator == null) {
            this.mEndInterpolator = new DecelerateInterpolator();
        }
    }
}
