package com.seven.movie.commonres.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.C4053R;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes10.dex */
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
        this.mMin = 0;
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
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mRectFProgressArc = new RectF();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int resolveSize = View.resolveSize(dp2px(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS), i);
        this.mRadius = (resolveSize - (this.mPadding * 2)) / 2;
        setMeasuredDimension(resolveSize, resolveSize);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        this.mCenterY = measuredWidth;
        this.mCenterX = measuredWidth;
        RectF rectF = this.mRectFProgressArc;
        int i3 = this.mPadding;
        int i4 = this.mSparkleWidth;
        rectF.set(i3 + (i4 / 2.0f), i3 + (i4 / 2.0f), getMeasuredWidth() - (this.mSparkleWidth / 2.0f), getMeasuredWidth() - (this.mSparkleWidth / 2.0f));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), C4053R.C4056color.black_transparent_30));
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mProgressWidth);
        canvas.drawArc(this.mRectFProgressArc, this.mStartAngle + 1, this.mSweepAngle - 2, false, this.mPaint);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), C4053R.C4056color.theme));
        RectF rectF = this.mRectFProgressArc;
        int i = this.mStartAngle;
        canvas.drawArc(rectF, i + 1, (this.mAngleWhenAnim - i) - 2.0f, false, this.mPaint);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), C4053R.C4056color.public_white));
        float[] coordinatePoint = getCoordinatePoint(this.mRadius - (this.mSparkleWidth / 2.0f), this.mAngleWhenAnim);
        this.mPaint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(coordinatePoint[0], coordinatePoint[1], this.mSparkleWidth / 2.0f, this.mPaint);
        drawBitmapPostScale(canvas);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), C4053R.C4056color.promotion_progress_light));
        this.mPaint.setTextSize(dp2px(15));
        canvas.drawText(!TextUtils.isEmpty(this.text) ? this.text : "新手", this.mCenterX - dp2px(15), this.mCenterY + dp2px(32), this.mPaint);
    }

    private int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }

    private int sp2px(int i) {
        return (int) TypedValue.applyDimension(2, i, Resources.getSystem().getDisplayMetrics());
    }

    private float[] getCoordinatePoint(float f, float f2) {
        float[] fArr = new float[2];
        double radians = Math.toRadians(f2);
        if (f2 < 90.0f) {
            double d = this.mCenterX;
            double cos = Math.cos(radians);
            double d2 = f;
            Double.isNaN(d2);
            Double.isNaN(d);
            fArr[0] = (float) (d + (cos * d2));
            double d3 = this.mCenterY;
            double sin = Math.sin(radians);
            Double.isNaN(d2);
            Double.isNaN(d3);
            fArr[1] = (float) (d3 + (sin * d2));
        } else if (f2 == 90.0f) {
            fArr[0] = this.mCenterX;
            fArr[1] = this.mCenterY + f;
        } else if (f2 > 90.0f && f2 < 180.0f) {
            double d4 = 180.0f - f2;
            Double.isNaN(d4);
            double d5 = (d4 * 3.141592653589793d) / 180.0d;
            double d6 = this.mCenterX;
            double cos2 = Math.cos(d5);
            double d7 = f;
            Double.isNaN(d7);
            Double.isNaN(d6);
            fArr[0] = (float) (d6 - (cos2 * d7));
            double d8 = this.mCenterY;
            double sin2 = Math.sin(d5);
            Double.isNaN(d7);
            Double.isNaN(d8);
            fArr[1] = (float) (d8 + (sin2 * d7));
        } else if (f2 == 180.0f) {
            fArr[0] = this.mCenterX - f;
            fArr[1] = this.mCenterY;
        } else if (f2 > 180.0f && f2 < 270.0f) {
            double d9 = f2 - 180.0f;
            Double.isNaN(d9);
            double d10 = (d9 * 3.141592653589793d) / 180.0d;
            double d11 = this.mCenterX;
            double cos3 = Math.cos(d10);
            double d12 = f;
            Double.isNaN(d12);
            Double.isNaN(d11);
            fArr[0] = (float) (d11 - (cos3 * d12));
            double d13 = this.mCenterY;
            double sin3 = Math.sin(d10);
            Double.isNaN(d12);
            Double.isNaN(d13);
            fArr[1] = (float) (d13 - (sin3 * d12));
        } else if (f2 == 270.0f) {
            fArr[0] = this.mCenterX;
            fArr[1] = this.mCenterY - f;
        } else {
            double d14 = 360.0f - f2;
            Double.isNaN(d14);
            double d15 = (d14 * 3.141592653589793d) / 180.0d;
            double d16 = this.mCenterX;
            double cos4 = Math.cos(d15);
            double d17 = f;
            Double.isNaN(d17);
            Double.isNaN(d16);
            fArr[0] = (float) (d16 + (cos4 * d17));
            double d18 = this.mCenterY;
            double sin4 = Math.sin(d15);
            Double.isNaN(d17);
            Double.isNaN(d18);
            fArr[1] = (float) (d18 - (sin4 * d17));
        }
        return fArr;
    }

    private float calculateRelativeAngleWithValue(int i) {
        return (i * 240) / 100;
    }

    public void setCreditValueWithAnim(int i) {
        if (this.mMin >= 0 && this.mMax <= 100 && this.isAnimFinish) {
            this.mSolidCreditValue = i;
            ValueAnimator ofInt = ValueAnimator.ofInt(350, this.mSolidCreditValue);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.commonres.widget.PromotionView.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PromotionView.this.mCreditValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    PromotionView.this.postInvalidate();
                }
            });
            float calculateRelativeAngleWithValue = calculateRelativeAngleWithValue(this.mSolidCreditValue);
            int i2 = this.mStartAngle;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, i2 + calculateRelativeAngleWithValue);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.commonres.widget.PromotionView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PromotionView.this.mAngleWhenAnim = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(1000L).playTogether(ofInt, ofFloat);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.commonres.widget.PromotionView.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    PromotionView.this.isAnimFinish = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    PromotionView.this.isAnimFinish = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    PromotionView.this.isAnimFinish = true;
                }
            });
            animatorSet.start();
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
