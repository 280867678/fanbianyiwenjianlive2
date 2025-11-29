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
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.R$color;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;

public class PromotionView extends View {
    public static final int PIC_SIZE = 65;
    private boolean isAnimFinish;
    private float mAngleWhenAnim;
    private float mCenterX;
    private float mCenterY;
    private int mCreditValue;
    private int mMax;
    private int mMin;
    private int mPadding;
    private Paint mPaint;
    private int mProgressWidth;
    private int mRadius;
    private RectF mRectFProgressArc;
    private int mSolidCreditValue;
    private int mSparkleWidth;
    private int mStartAngle;
    private int mSweepAngle;
    private int resId;
    private String text;

    private void drawBitmapPostScale(Canvas canvas) {
    }

    public PromotionView(Context context) {
        this(context, null);
    }

    public PromotionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PromotionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mStartAngle = 150;
        this.mSweepAngle = 240;
        this.mMin = null;
        this.mMax = 100;
        this.mCreditValue = 100;
        this.mSolidCreditValue = this.mCreditValue;
        this.isAnimFinish = true;
        init();
    }

    private void init() {
        this.mSparkleWidth = dp2px(10);
        this.mProgressWidth = dp2px(3);
        this.mPaint = new Paint();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStrokeCap(Cap.ROUND);
        this.mRectFProgressArc = new RectF();
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        i = View.resolveSize(dp2px(ErrorCode.COPY_INSTALL_SUCCESS), i);
        this.mRadius = (i - (this.mPadding * 2)) / 2;
        setMeasuredDimension(i, i);
        i = ((float) getMeasuredWidth()) / 1073741824;
        this.mCenterY = i;
        this.mCenterX = i;
        i = this.mRectFProgressArc;
        int i3 = this.mPadding;
        float f = (float) i3;
        int i4 = this.mSparkleWidth;
        i.set(f + (((float) i4) / 2.0f), ((float) i3) + (((float) i4) / 2.0f), ((float) getMeasuredWidth()) - (((float) this.mSparkleWidth) / 2.0f), ((float) getMeasuredWidth()) - (((float) this.mSparkleWidth) / 2.0f));
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), R$color.black_transparent_30));
        this.mPaint.setStrokeCap(Cap.ROUND);
        this.mPaint.setStyle(Style.STROKE);
        this.mPaint.setStrokeWidth((float) this.mProgressWidth);
        canvas.drawArc(this.mRectFProgressArc, (float) (this.mStartAngle + 1), (float) (this.mSweepAngle - 2), false, this.mPaint);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), R$color.theme));
        RectF rectF = this.mRectFProgressArc;
        int i = this.mStartAngle;
        canvas.drawArc(rectF, (float) (i + 1), (this.mAngleWhenAnim - ((float) i)) - 2.0f, false, this.mPaint);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), R$color.public_white));
        float[] coordinatePoint = getCoordinatePoint(((float) this.mRadius) - (((float) this.mSparkleWidth) / 2.0f), this.mAngleWhenAnim);
        this.mPaint.setStyle(Style.FILL);
        canvas.drawCircle(coordinatePoint[0], coordinatePoint[1], ((float) this.mSparkleWidth) / 2.0f, this.mPaint);
        drawBitmapPostScale(canvas);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), R$color.promotion_progress_light));
        this.mPaint.setTextSize((float) dp2px(15));
        canvas.drawText(!TextUtils.isEmpty(this.text) ? this.text : "新手", this.mCenterX - ((float) dp2px(15)), this.mCenterY + ((float) dp2px(32)), this.mPaint);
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
        return (float) ((i * 240) / 100);
    }

    public void setCreditValueWithAnim(int i) {
        if (this.mMin >= 0 && this.mMax <= 100) {
            if (this.isAnimFinish) {
                this.mSolidCreditValue = i;
                ValueAnimator.ofInt(new int[]{350, this.mSolidCreditValue}).addUpdateListener(new AnimatorUpdateListener() {
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        PromotionView.this.mCreditValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        PromotionView.this.postInvalidate();
                    }
                });
                float calculateRelativeAngleWithValue = calculateRelativeAngleWithValue(this.mSolidCreditValue);
                r4 = new float[2];
                int i2 = this.mStartAngle;
                r4[0] = (float) i2;
                r4[1] = ((float) i2) + calculateRelativeAngleWithValue;
                ValueAnimator.ofFloat(r4).addUpdateListener(new AnimatorUpdateListener() {
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        PromotionView.this.mAngleWhenAnim = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(1000).playTogether(new Animator[]{r0, r1});
                animatorSet.addListener(new AnimatorListenerAdapter() {
                    public void onAnimationStart(Animator animator) {
                        super.onAnimationStart(animator);
                        PromotionView.this.isAnimFinish = false;
                    }

                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        PromotionView.this.isAnimFinish = true;
                    }

                    public void onAnimationCancel(Animator animator) {
                        super.onAnimationCancel(animator);
                        PromotionView.this.isAnimFinish = true;
                    }
                });
                animatorSet.start();
            }
        }
    }

    public void setImageViewResId(int i) {
        this.resId = i;
        postInvalidate();
    }

    public void setText(String str) {
        this.text = str;
        postInvalidate();
    }
}
