package com.seven.movie.commonres.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$color;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;

public class PromotionLevelPanelView extends View {
    public static final int PIC_SIZE = 65;
    private boolean isAnimFinish;
    private float mAngleWhenAnim;
    private float mCenterX;
    private float mCenterY;
    private int mCreditValue;
    private int mLength1;
    private int mLength2;
    private int mMax;
    private int mMin;
    private int mPadding;
    private Paint mPaint;
    private int mPortion;
    private int mProgressWidth;
    private int mRadius;
    private RectF mRectFInnerArc;
    private Rect mRectText;
    private int mSection;
    private int mSolidCreditValue;
    private int mSparkleWidth;
    private int mStartAngle;
    private int mStrokeWidth;
    private int mSweepAngle;
    private String[] mTexts;

    public void drawBitmapPostScale(Canvas canvas, int i) {
    }

    public PromotionLevelPanelView(Context context) {
        this(context, null);
    }

    public PromotionLevelPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PromotionLevelPanelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mStartAngle = 190;
        this.mSweepAngle = ErrorCode.STARTDOWNLOAD_1;
        this.mMin = null;
        this.mMax = 100;
        this.mSection = 5;
        this.mPortion = 2;
        this.mCreditValue = 100;
        this.mSolidCreditValue = this.mCreditValue;
        this.mTexts = new String[]{"新手", "入门", "进阶", "达人", "专家", "教授"};
        this.isAnimFinish = true;
        init();
    }

    private void init() {
        this.mSparkleWidth = dp2px(10);
        this.mProgressWidth = dp2px(5);
        this.mStrokeWidth = dp2px(3);
        this.mLength1 = dp2px(16) + this.mStrokeWidth;
        this.mLength2 = dp2px(8) + this.mLength1;
        this.mPaint = new Paint();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStrokeCap(Cap.ROUND);
        this.mRectFInnerArc = new RectF();
        this.mRectText = new Rect();
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.mPadding = Math.max(Math.max(getPaddingLeft(), getPaddingTop()), Math.max(getPaddingRight(), getPaddingBottom()));
        i2 = this.mPadding;
        setPadding(i2, i2, i2, i2);
        i = View.resolveSize(dp2px(150), i);
        this.mRadius = ((i - (this.mPadding * 2)) - (this.mLength2 * 2)) / 3;
        setMeasuredDimension(i, i);
        i = ((float) getMeasuredWidth()) / 1073741824;
        this.mCenterY = i;
        this.mCenterX = i;
        i = this.mRectFInnerArc;
        i2 = this.mCenterX;
        int i3 = this.mRadius;
        float f = i2 - ((float) i3);
        int i4 = this.mProgressWidth;
        f -= (float) i4;
        float f2 = this.mCenterY;
        i.set(f, (f2 - ((float) i3)) - ((float) i4), (i2 + ((float) i3)) + ((float) i4), (f2 + ((float) i3)) + ((float) i4));
    }

    protected void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), R$color.promotion_progress_bg));
        this.mPaint.setStrokeCap(Cap.ROUND);
        this.mPaint.setStyle(Style.STROKE);
        this.mPaint.setStrokeWidth((float) this.mProgressWidth);
        int i2 = 1;
        int i3 = 2;
        canvas.drawArc(this.mRectFInnerArc, (float) (this.mStartAngle + 1), (float) (this.mSweepAngle - 2), false, this.mPaint);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), R$color.promotion_progress_dim));
        RectF rectF = this.mRectFInnerArc;
        int i4 = this.mStartAngle;
        canvas.drawArc(rectF, (float) (i4 + 1), (this.mAngleWhenAnim - ((float) i4)) - 2.0f, false, this.mPaint);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), R$color.promotion_progress_light));
        float[] coordinatePoint = getCoordinatePoint((float) (this.mRadius + (this.mSparkleWidth / 2)), this.mAngleWhenAnim);
        this.mPaint.setStyle(Style.FILL);
        canvas2.drawCircle(coordinatePoint[0], coordinatePoint[1], ((float) this.mSparkleWidth) / 2.0f, this.mPaint);
        canvas.save();
        double cos = Math.cos(Math.toRadians((double) (this.mStartAngle - 180)));
        double sin = Math.sin(Math.toRadians((double) (this.mStartAngle - 180)));
        double d = (double) this.mCenterX;
        i4 = this.mRadius;
        int i5 = this.mLength1;
        double d2 = (double) (i4 + i5);
        Double.isNaN(d2);
        d2 *= cos;
        Double.isNaN(d);
        float f = (float) (d - d2);
        d = (double) this.mCenterY;
        double d3 = (double) (i4 + i5);
        Double.isNaN(d3);
        d3 *= sin;
        Double.isNaN(d);
        float f2 = (float) (d - d3);
        this.mPaint.setStrokeWidth(((float) this.mStrokeWidth) / 2.0f);
        float f3 = (((float) this.mSweepAngle) * 1.0f) / ((float) (this.mSection * this.mPortion));
        for (i = 1; i < r0.mSection * r0.mPortion; i++) {
            canvas2.rotate(f3, r0.mCenterX, r0.mCenterY);
            if (i % r0.mPortion != 0) {
                r0.mPaint.setColor(ContextCompat.getColor(getContext(), ((float) r0.mStartAngle) + (((float) i) * f3) <= r0.mAngleWhenAnim ? R$color.promotion_level_light : R$color.promotion_level_dim));
                canvas2.drawCircle(f, f2, (float) dp2px(3), r0.mPaint);
            }
        }
        canvas.restore();
        canvas.save();
        coordinatePoint = new float[2];
        f = (((float) r0.mSweepAngle) * 1.0f) / ((float) r0.mSection);
        int i6 = 0;
        i = 0;
        while (i6 <= r0.mSection) {
            float f4 = ((float) r0.mStartAngle) + (((float) i6) * f);
            float[] coordinatePoint2 = getCoordinatePoint((float) (r0.mRadius + r0.mLength2), f4);
            r0.mPaint.setTextSize((float) sp2px(14));
            r0.mPaint.setFakeBoldText(i2);
            r0.mPaint.setStyle(Style.FILL);
            r0.mPaint.setColor(ContextCompat.getColor(getContext(), f4 <= r0.mAngleWhenAnim ? R$color.promotion_level_light : R$color.promotion_level_dim));
            r0.mPaint.setTextAlign(Align.CENTER);
            Paint paint = r0.mPaint;
            String[] strArr = r0.mTexts;
            paint.getTextBounds(strArr[i6], 0, strArr[i6].length(), r0.mRectText);
            int height = r0.mRectText.height();
            int width = r0.mRectText.width();
            float[] fArr = new float[i3];
            float f5;
            float f6;
            if (i6 == 0) {
                f5 = (float) (width / 6);
                f6 = (float) height;
                canvas2.drawText(r0.mTexts[i6], coordinatePoint2[0] - f5, coordinatePoint2[i2] + f6, r0.mPaint);
                fArr[0] = coordinatePoint2[0] - f5;
                i2 = 1;
                fArr[1] = coordinatePoint2[1] + f6;
            } else if (i6 == i2) {
                f5 = (float) (width / 3);
                f6 = (float) (height / 2);
                canvas2.drawText(r0.mTexts[i6], coordinatePoint2[0] - f5, coordinatePoint2[i2] + f6, r0.mPaint);
                fArr[0] = coordinatePoint2[0] - f5;
                i2 = 1;
                fArr[1] = coordinatePoint2[1] + f6;
            } else if (i6 == 2) {
                float f7 = (float) (width / 3);
                canvas2.drawText(r0.mTexts[i6], coordinatePoint2[0] - f7, coordinatePoint2[i2], r0.mPaint);
                fArr[0] = coordinatePoint2[0] - f7;
                fArr[i2] = coordinatePoint2[i2];
            } else if (i6 == 3) {
                f5 = (float) (width / 3);
                canvas2.drawText(r0.mTexts[i6], coordinatePoint2[0] + f5, coordinatePoint2[i2], r0.mPaint);
                fArr[0] = coordinatePoint2[0] + f5;
                fArr[i2] = coordinatePoint2[i2];
            } else if (i6 == 4) {
                f5 = (float) (width / 3);
                f6 = (float) (height / 2);
                canvas2.drawText(r0.mTexts[i6], coordinatePoint2[0] + f5, coordinatePoint2[i2] + f6, r0.mPaint);
                fArr[0] = coordinatePoint2[0] + f5;
                i2 = 1;
                fArr[1] = coordinatePoint2[1] + f6;
            } else {
                f5 = (float) (width / 6);
                f6 = (float) height;
                canvas2.drawText(r0.mTexts[i6], coordinatePoint2[0] + f5, coordinatePoint2[i2] + f6, r0.mPaint);
                fArr[0] = coordinatePoint2[0] + f5;
                i2 = 1;
                fArr[1] = coordinatePoint2[1] + f6;
            }
            if (f4 <= r0.mAngleWhenAnim) {
                coordinatePoint[0] = fArr[0];
                coordinatePoint[i2] = fArr[i2];
                i = i6;
            }
            i6++;
            i2 = 1;
            i3 = 2;
        }
        canvas.restore();
        drawBitmapPostScale(canvas2, i);
        r0.mPaint.setStrokeWidth(DeviceUtils.dpToPixel(getContext(), 1.0f));
        r0.mPaint.setStyle(Style.STROKE);
        r0.mPaint.setColor(ContextCompat.getColor(getContext(), R$color.promotion_level_light));
        int height2 = r0.mRectText.height();
        i6 = r0.mRectText.width();
        RectF rectF2 = new RectF();
        f3 = (float) (i6 / 2);
        rectF2.left = (coordinatePoint[0] - f3) - ((float) dp2px(2));
        rectF2.top = (coordinatePoint[1] - ((float) height2)) - ((float) dp2px(1));
        rectF2.right = (coordinatePoint[0] + f3) + ((float) dp2px(2));
        rectF2.bottom = coordinatePoint[1] + ((float) dp2px(4));
        canvas2.drawRoundRect(rectF2, 8.0f, 8.0f, r0.mPaint);
        r0.mPaint.setStyle(Style.FILL);
        r0.mPaint.setColor(ContextCompat.getColor(getContext(), R$color.promotion_level_light));
        r0.mPaint.setTextSize((float) dp2px(14));
        canvas2.drawText(r0.mTexts[i], r0.mCenterX, r0.mCenterY + ((float) dp2px(10)), r0.mPaint);
    }

    private int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, (float) i, Resources.getSystem().getDisplayMetrics());
    }

    private int sp2px(int i) {
        return (int) TypedValue.applyDimension(2, (float) i, Resources.getSystem().getDisplayMetrics());
    }

    private float[] getCoordinatePoint(float f, float f2) {
        float[] fArr = new float[2];
        double toRadians = Math.toRadians((double) f2);
        double d;
        double cos;
        double d2;
        if (f2 < 90.0f) {
            d = (double) this.mCenterX;
            cos = Math.cos(toRadians);
            f = (double) f;
            Double.isNaN(f);
            cos *= f;
            Double.isNaN(d);
            fArr[0] = (float) (d + cos);
            d2 = (double) this.mCenterY;
            toRadians = Math.sin(toRadians);
            Double.isNaN(f);
            toRadians *= f;
            Double.isNaN(d2);
            fArr[1] = (float) (d2 + toRadians);
        } else if (f2 == 90.0f) {
            fArr[0] = this.mCenterX;
            fArr[1] = this.mCenterY + f;
        } else if (f2 > 90.0f && f2 < 180.0f) {
            cos = (double) (180.0f - f2);
            Double.isNaN(cos);
            cos = (cos * 3.141592653589793d) / 180.0d;
            toRadians = (double) this.mCenterX;
            d = Math.cos(cos);
            f = (double) f;
            Double.isNaN(f);
            d *= f;
            Double.isNaN(toRadians);
            fArr[0] = (float) (toRadians - d);
            toRadians = (double) this.mCenterY;
            d2 = Math.sin(cos);
            Double.isNaN(f);
            d2 *= f;
            Double.isNaN(toRadians);
            fArr[1] = (float) (toRadians + d2);
        } else if (f2 == 180.0f) {
            fArr[0] = this.mCenterX - f;
            fArr[1] = this.mCenterY;
        } else if (f2 > 180.0f && f2 < 270.0f) {
            cos = (double) (f2 - 180.0f);
            Double.isNaN(cos);
            cos = (cos * 3.141592653589793d) / 180.0d;
            toRadians = (double) this.mCenterX;
            d = Math.cos(cos);
            f = (double) f;
            Double.isNaN(f);
            d *= f;
            Double.isNaN(toRadians);
            fArr[0] = (float) (toRadians - d);
            toRadians = (double) this.mCenterY;
            d2 = Math.sin(cos);
            Double.isNaN(f);
            d2 *= f;
            Double.isNaN(toRadians);
            fArr[1] = (float) (toRadians - d2);
        } else if (f2 == 270.0f) {
            fArr[0] = this.mCenterX;
            fArr[1] = this.mCenterY - f;
        } else {
            cos = (double) (360.0f - f2);
            Double.isNaN(cos);
            cos = (cos * 3.141592653589793d) / 180.0d;
            toRadians = (double) this.mCenterX;
            d = Math.cos(cos);
            f = (double) f;
            Double.isNaN(f);
            d *= f;
            Double.isNaN(toRadians);
            fArr[0] = (float) (toRadians + d);
            toRadians = (double) this.mCenterY;
            d2 = Math.sin(cos);
            Double.isNaN(f);
            d2 *= f;
            Double.isNaN(toRadians);
            fArr[1] = (float) (toRadians - d2);
        }
        return fArr;
    }

    private float calculateRelativeAngleWithValue(int i) {
        return (float) ((i * this.mSweepAngle) / this.mMax);
    }

    public void setCreditValueWithAnim(int i, int i2) {
        this.mSolidCreditValue = i2;
        i = this.mMin;
        if (i2 < i) {
            this.mSolidCreditValue = i;
        }
        i = this.mMax;
        if (i2 > i) {
            this.mSolidCreditValue = i;
        }
        ValueAnimator.ofInt(new int[]{350, this.mSolidCreditValue}).addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PromotionLevelPanelView.this.mCreditValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                PromotionLevelPanelView.this.postInvalidate();
            }
        });
        float calculateRelativeAngleWithValue = calculateRelativeAngleWithValue(this.mSolidCreditValue);
        r3 = new float[2];
        int i3 = this.mStartAngle;
        r3[0] = (float) i3;
        r3[1] = ((float) i3) + calculateRelativeAngleWithValue;
        ValueAnimator.ofFloat(r3).addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PromotionLevelPanelView.this.mAngleWhenAnim = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(1000).playTogether(new Animator[]{i2, r0});
        animatorSet.addListener(new AnimatorListenerAdapter() {
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                PromotionLevelPanelView.this.isAnimFinish = false;
            }

            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PromotionLevelPanelView.this.isAnimFinish = true;
            }

            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                PromotionLevelPanelView.this.isAnimFinish = true;
            }
        });
        animatorSet.start();
    }
}
