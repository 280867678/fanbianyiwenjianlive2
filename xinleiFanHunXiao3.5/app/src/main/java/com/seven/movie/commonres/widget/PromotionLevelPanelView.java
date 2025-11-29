package com.seven.movie.commonres.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes10.dex */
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
        this.mSweepAngle = TbsListener.ErrorCode.STARTDOWNLOAD_1;
        this.mMin = 0;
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
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mRectFInnerArc = new RectF();
        this.mRectText = new Rect();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.mPadding = Math.max(Math.max(getPaddingLeft(), getPaddingTop()), Math.max(getPaddingRight(), getPaddingBottom()));
        int i3 = this.mPadding;
        setPadding(i3, i3, i3, i3);
        int resolveSize = View.resolveSize(dp2px(150), i);
        this.mRadius = ((resolveSize - (this.mPadding * 2)) - (this.mLength2 * 2)) / 3;
        setMeasuredDimension(resolveSize, resolveSize);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        this.mCenterY = measuredWidth;
        this.mCenterX = measuredWidth;
        RectF rectF = this.mRectFInnerArc;
        float f = this.mCenterX;
        int i4 = this.mRadius;
        int i5 = this.mProgressWidth;
        float f2 = this.mCenterY;
        rectF.set((f - i4) - i5, (f2 - i4) - i5, f + i4 + i5, f2 + i4 + i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onDraw(Canvas canvas) {
        int i;
        char c;
        super.onDraw(canvas);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), C4053R.C4056color.promotion_progress_bg));
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mProgressWidth);
        ?? r8 = 1;
        int i2 = 2;
        canvas.drawArc(this.mRectFInnerArc, this.mStartAngle + 1, this.mSweepAngle - 2, false, this.mPaint);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), C4053R.C4056color.promotion_progress_dim));
        canvas.drawArc(this.mRectFInnerArc, i + 1, (this.mAngleWhenAnim - this.mStartAngle) - 2.0f, false, this.mPaint);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), C4053R.C4056color.promotion_progress_light));
        float[] coordinatePoint = getCoordinatePoint(this.mRadius + (this.mSparkleWidth / 2), this.mAngleWhenAnim);
        this.mPaint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(coordinatePoint[0], coordinatePoint[1], this.mSparkleWidth / 2.0f, this.mPaint);
        canvas.save();
        double cos = Math.cos(Math.toRadians(this.mStartAngle - 180));
        double sin = Math.sin(Math.toRadians(this.mStartAngle - 180));
        double d = this.mCenterX;
        int i3 = this.mRadius;
        int i4 = this.mLength1;
        double d2 = i3 + i4;
        Double.isNaN(d2);
        Double.isNaN(d);
        float f = (float) (d - (d2 * cos));
        double d3 = this.mCenterY;
        double d4 = i3 + i4;
        Double.isNaN(d4);
        Double.isNaN(d3);
        float f2 = (float) (d3 - (d4 * sin));
        this.mPaint.setStrokeWidth(this.mStrokeWidth / 2.0f);
        float f3 = (this.mSweepAngle * 1.0f) / (this.mSection * this.mPortion);
        for (int i5 = 1; i5 < this.mSection * this.mPortion; i5++) {
            canvas.rotate(f3, this.mCenterX, this.mCenterY);
            if (i5 % this.mPortion != 0) {
                this.mPaint.setColor(ContextCompat.getColor(getContext(), ((float) this.mStartAngle) + (((float) i5) * f3) <= this.mAngleWhenAnim ? C4053R.C4056color.promotion_level_light : C4053R.C4056color.promotion_level_dim));
                canvas.drawCircle(f, f2, dp2px(3), this.mPaint);
            }
        }
        canvas.restore();
        canvas.save();
        float[] fArr = new float[2];
        float f4 = (this.mSweepAngle * 1.0f) / this.mSection;
        int i6 = 0;
        int i7 = 0;
        while (i6 <= this.mSection) {
            float f5 = this.mStartAngle + (i6 * f4);
            float[] coordinatePoint2 = getCoordinatePoint(this.mRadius + this.mLength2, f5);
            this.mPaint.setTextSize(sp2px(14));
            this.mPaint.setFakeBoldText(r8);
            this.mPaint.setStyle(Paint.Style.FILL);
            this.mPaint.setColor(ContextCompat.getColor(getContext(), f5 <= this.mAngleWhenAnim ? C4053R.C4056color.promotion_level_light : C4053R.C4056color.promotion_level_dim));
            this.mPaint.setTextAlign(Paint.Align.CENTER);
            Paint paint = this.mPaint;
            String[] strArr = this.mTexts;
            paint.getTextBounds(strArr[i6], 0, strArr[i6].length(), this.mRectText);
            int height = this.mRectText.height();
            int width = this.mRectText.width();
            float[] fArr2 = new float[i2];
            if (i6 == 0) {
                float f6 = width / 6;
                float f7 = height;
                canvas.drawText(this.mTexts[i6], coordinatePoint2[0] - f6, coordinatePoint2[r8] + f7, this.mPaint);
                fArr2[0] = coordinatePoint2[0] - f6;
                c = 1;
                fArr2[1] = coordinatePoint2[1] + f7;
            } else if (i6 == r8) {
                float f8 = width / 3;
                float f9 = height / 2;
                canvas.drawText(this.mTexts[i6], coordinatePoint2[0] - f8, coordinatePoint2[r8] + f9, this.mPaint);
                fArr2[0] = coordinatePoint2[0] - f8;
                c = 1;
                fArr2[1] = coordinatePoint2[1] + f9;
            } else if (i6 == 2) {
                float f10 = width / 3;
                canvas.drawText(this.mTexts[i6], coordinatePoint2[0] - f10, coordinatePoint2[r8], this.mPaint);
                fArr2[0] = coordinatePoint2[0] - f10;
                fArr2[r8] = coordinatePoint2[r8];
                c = r8;
            } else if (i6 == 3) {
                float f11 = width / 3;
                canvas.drawText(this.mTexts[i6], coordinatePoint2[0] + f11, coordinatePoint2[r8], this.mPaint);
                fArr2[0] = coordinatePoint2[0] + f11;
                fArr2[r8] = coordinatePoint2[r8];
                c = r8;
            } else if (i6 == 4) {
                float f12 = width / 3;
                float f13 = height / 2;
                canvas.drawText(this.mTexts[i6], coordinatePoint2[0] + f12, coordinatePoint2[r8] + f13, this.mPaint);
                fArr2[0] = coordinatePoint2[0] + f12;
                c = 1;
                fArr2[1] = coordinatePoint2[1] + f13;
            } else {
                float f14 = width / 6;
                char c2 = r8 == true ? 1 : 0;
                char c3 = r8 == true ? 1 : 0;
                char c4 = r8 == true ? 1 : 0;
                float f15 = height;
                canvas.drawText(this.mTexts[i6], coordinatePoint2[0] + f14, coordinatePoint2[c2] + f15, this.mPaint);
                fArr2[0] = coordinatePoint2[0] + f14;
                c = 1;
                fArr2[1] = coordinatePoint2[1] + f15;
            }
            if (f5 <= this.mAngleWhenAnim) {
                fArr[0] = fArr2[0];
                char c5 = c == 1 ? 1 : 0;
                char c6 = c == 1 ? 1 : 0;
                char c7 = c == 1 ? 1 : 0;
                char c8 = c == 1 ? 1 : 0;
                fArr[c] = fArr2[c5];
                i7 = i6;
            }
            i6++;
            r8 = 1;
            i2 = 2;
        }
        canvas.restore();
        drawBitmapPostScale(canvas, i7);
        this.mPaint.setStrokeWidth(DeviceUtils.dpToPixel(getContext(), 1.0f));
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), C4053R.C4056color.promotion_level_light));
        int height2 = this.mRectText.height();
        int width2 = this.mRectText.width();
        RectF rectF = new RectF();
        float f16 = width2 / 2;
        rectF.left = (fArr[0] - f16) - dp2px(2);
        rectF.top = (fArr[1] - height2) - dp2px(1);
        rectF.right = fArr[0] + f16 + dp2px(2);
        rectF.bottom = fArr[1] + dp2px(4);
        canvas.drawRoundRect(rectF, 8.0f, 8.0f, this.mPaint);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(ContextCompat.getColor(getContext(), C4053R.C4056color.promotion_level_light));
        this.mPaint.setTextSize(dp2px(14));
        canvas.drawText(this.mTexts[i7], this.mCenterX, this.mCenterY + dp2px(10), this.mPaint);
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
        return (i * this.mSweepAngle) / this.mMax;
    }

    public void setCreditValueWithAnim(int i, int i2) {
        this.mSolidCreditValue = i2;
        int i3 = this.mMin;
        if (i2 < i3) {
            this.mSolidCreditValue = i3;
        }
        int i4 = this.mMax;
        if (i2 > i4) {
            this.mSolidCreditValue = i4;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(350, this.mSolidCreditValue);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.commonres.widget.PromotionLevelPanelView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PromotionLevelPanelView.this.mCreditValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                PromotionLevelPanelView.this.postInvalidate();
            }
        });
        float calculateRelativeAngleWithValue = calculateRelativeAngleWithValue(this.mSolidCreditValue);
        int i5 = this.mStartAngle;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(i5, i5 + calculateRelativeAngleWithValue);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.commonres.widget.PromotionLevelPanelView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PromotionLevelPanelView.this.mAngleWhenAnim = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(1000L).playTogether(ofInt, ofFloat);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.commonres.widget.PromotionLevelPanelView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                PromotionLevelPanelView.this.isAnimFinish = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PromotionLevelPanelView.this.isAnimFinish = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                PromotionLevelPanelView.this.isAnimFinish = true;
            }
        });
        animatorSet.start();
    }
}
