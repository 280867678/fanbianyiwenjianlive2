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
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.ArgbEvaluatorHolder;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.UIUtil;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.Arrays;
import java.util.List;

public class LinePagerIndicator extends View implements IPagerIndicator {
    public static final int MODE_EXACTLY = 2;
    public static final int MODE_MATCH_EDGE = 0;
    public static final int MODE_WRAP_CONTENT = 1;
    private List<Integer> mColors;
    private Interpolator mEndInterpolator = new LinearInterpolator();
    private float mLineHeight;
    private RectF mLineRect = new RectF();
    private float mLineWidth;
    private int mMode;
    private Paint mPaint;
    private List<PositionData> mPositionDataList;
    private float mRoundRadius;
    private Interpolator mStartInterpolator = new LinearInterpolator();
    private float mXOffset;
    private float mYOffset;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageSelected(int i) {
    }

    public LinePagerIndicator(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Style.FILL);
        this.mLineHeight = (float) UIUtil.dip2px(context, 3.0d);
        this.mLineWidth = (float) UIUtil.dip2px(context, 10.0d);
    }

    protected void onDraw(Canvas canvas) {
        RectF rectF = this.mLineRect;
        float f = this.mRoundRadius;
        canvas.drawRoundRect(rectF, f, f, this.mPaint);
    }

    public void onPageScrolled(int i, float f, int i2) {
        i2 = this.mPositionDataList;
        if (i2 == 0) {
            return;
        }
        if (i2.isEmpty() == 0) {
            float f2;
            float f3;
            float f4;
            i2 = this.mColors;
            if (i2 != 0 && i2.size() > 0) {
                this.mPaint.setColor(ArgbEvaluatorHolder.eval(f, ((Integer) this.mColors.get(Math.abs(i) % this.mColors.size())).intValue(), ((Integer) this.mColors.get(Math.abs(i + 1) % this.mColors.size())).intValue()));
            }
            i2 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i);
            i = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i + 1);
            int i3 = this.mMode;
            if (i3 == 0) {
                f2 = (float) i2.mLeft;
                f3 = this.mXOffset;
                f2 += f3;
                f4 = ((float) i.mLeft) + f3;
                i2 = ((float) i2.mRight) - f3;
                i = i.mRight;
            } else if (i3 == 1) {
                f2 = (float) i2.mContentLeft;
                f3 = this.mXOffset;
                f2 += f3;
                f4 = ((float) i.mContentLeft) + f3;
                i2 = ((float) i2.mContentRight) - f3;
                i = i.mContentRight;
            } else {
                f2 = ((float) i2.mLeft) + ((((float) i2.width()) - this.mLineWidth) / 2.0f);
                f3 = ((float) i.mLeft) + ((((float) i.width()) - this.mLineWidth) / 2.0f);
                i2 = ((((float) i2.width()) + this.mLineWidth) / 1073741824) + ((float) i2.mLeft);
                i = ((((float) i.width()) + this.mLineWidth) / 1073741824) + ((float) i.mLeft);
                f4 = f3;
                this.mLineRect.left = f2 + ((f4 - f2) * this.mStartInterpolator.getInterpolation(f));
                this.mLineRect.right = i2 + ((i - i2) * this.mEndInterpolator.getInterpolation(f));
                this.mLineRect.top = (((float) getHeight()) - this.mLineHeight) - this.mYOffset;
                this.mLineRect.bottom = ((float) getHeight()) - this.mYOffset;
                invalidate();
            }
            i = ((float) i) - f3;
            this.mLineRect.left = f2 + ((f4 - f2) * this.mStartInterpolator.getInterpolation(f));
            this.mLineRect.right = i2 + ((i - i2) * this.mEndInterpolator.getInterpolation(f));
            this.mLineRect.top = (((float) getHeight()) - this.mLineHeight) - this.mYOffset;
            this.mLineRect.bottom = ((float) getHeight()) - this.mYOffset;
            invalidate();
        }
    }

    public void onPositionDataProvide(List<PositionData> list) {
        this.mPositionDataList = list;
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

    public float getLineHeight() {
        return this.mLineHeight;
    }

    public void setLineHeight(float f) {
        this.mLineHeight = f;
    }

    public float getLineWidth() {
        return this.mLineWidth;
    }

    public void setLineWidth(float f) {
        this.mLineWidth = f;
    }

    public float getRoundRadius() {
        return this.mRoundRadius;
    }

    public void setRoundRadius(float f) {
        this.mRoundRadius = f;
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

    public Paint getPaint() {
        return this.mPaint;
    }

    public List<Integer> getColors() {
        return this.mColors;
    }

    public void setColors(Integer... numArr) {
        this.mColors = Arrays.asList(numArr);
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
