package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import androidx.annotation.ColorInt;

public class WaveView extends View implements OnPreDrawListener {
    protected static final float[][] APPEAR_PHASE_POINTS = new float[][]{new float[]{0.1655f, 0.0f}, new float[]{0.5237f, 0.0553f}, new float[]{0.4557f, 0.0936f}, new float[]{0.3908f, 0.1302f}, new float[]{0.4303f, 0.2173f}, new float[]{0.5f, 0.2173f}};
    protected static final float[][] BEGIN_PHASE_POINTS = new float[][]{new float[]{0.1655f, 0.0f}, new float[]{0.4188f, -0.0109f}, new float[]{0.4606f, -0.0049f}, new float[]{0.4893f, 0.0f}, new float[]{0.4893f, 0.0f}, new float[]{0.5f, 0.0f}};
    protected static final long DROP_BOUNCE_ANIMATOR_DURATION = 500;
    protected static final long DROP_CIRCLE_ANIMATOR_DURATION = 500;
    protected static final int DROP_REMOVE_ANIMATOR_DURATION = 200;
    protected static final long DROP_VERTEX_ANIMATION_DURATION = 500;
    protected static final float[][] EXPAND_PHASE_POINTS = new float[][]{new float[]{0.1655f, 0.0f}, new float[]{0.5909f, 0.0f}, new float[]{0.4557f, 0.1642f}, new float[]{0.3941f, 0.2061f}, new float[]{0.4303f, 0.2889f}, new float[]{0.5f, 0.2889f}};
    protected static final float MAX_WAVE_HEIGHT = 0.2f;
    protected static final int SHADOW_COLOR = -1728053248;
    protected static final int WAVE_ANIMATOR_DURATION = 1000;
    protected AnimatorUpdateListener mAnimatorUpdateListener = new AnimatorUpdateListener() {
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            WaveView.this.postInvalidate();
        }
    };
    protected float mCurrentCircleCenterY;
    protected ValueAnimator mDisappearCircleAnimator;
    protected ValueAnimator mDropBounceHorizontalAnimator;
    protected ValueAnimator mDropBounceVerticalAnimator;
    protected ValueAnimator mDropCircleAnimator;
    protected Path mDropCirclePath;
    protected float mDropCircleRadius = 100.0f;
    protected boolean mDropHeightUpdated = false;
    protected RectF mDropRect;
    protected Path mDropTangentPath;
    protected ValueAnimator mDropVertexAnimator;
    protected boolean mIsManualRefreshing = false;
    protected int mMaxDropHeight;
    protected Paint mPaint;
    protected Path mShadowPath;
    protected int mUpdateMaxDropHeight;
    protected Path mWavePath;
    protected ValueAnimator mWaveReverseAnimator;
    protected int mWidth;

    public WaveView(Context context) {
        super(context);
        context = getResources().getDisplayMetrics().density;
        this.mPaint = new Paint();
        this.mPaint.setColor(-14575885);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Style.FILL);
        this.mPaint.setShadowLayer((float) ((int) ((context * 2.0f) + 0.5f)), 0.0f, 0.0f, SHADOW_COLOR);
        this.mWavePath = new Path();
        this.mDropTangentPath = new Path();
        this.mDropCirclePath = new Path();
        this.mShadowPath = new Path();
        resetAnimator();
        this.mDropRect = new RectF();
        setLayerType(1, null);
        getViewTreeObserver().addOnPreDrawListener(this);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.mWidth = i;
        this.mDropCircleRadius = ((float) i) / 14.4f;
        updateMaxDropHeight((int) Math.min((float) Math.min(i, i2), ((float) getHeight()) - this.mDropCircleRadius));
        super.onSizeChanged(i, i2, i3, i4);
    }

    public boolean onPreDraw() {
        getViewTreeObserver().removeOnPreDrawListener(this);
        if (this.mDropHeightUpdated) {
            updateMaxDropHeight(this.mUpdateMaxDropHeight);
        }
        return false;
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mWavePath, this.mPaint);
        if (!isInEditMode()) {
            this.mWavePath.rewind();
            this.mDropTangentPath.rewind();
            this.mDropCirclePath.rewind();
        }
        float floatValue = ((Float) this.mDropCircleAnimator.getAnimatedValue()).floatValue();
        float f = ((float) this.mWidth) / 2.0f;
        float floatValue2 = ((Float) this.mDisappearCircleAnimator.getAnimatedValue()).floatValue();
        float floatValue3 = ((Float) this.mDropBounceVerticalAnimator.getAnimatedValue()).floatValue();
        float floatValue4 = ((Float) this.mDropBounceHorizontalAnimator.getAnimatedValue()).floatValue();
        RectF rectF = this.mDropRect;
        float f2 = this.mDropCircleRadius;
        float f3 = floatValue3 + 1.0f;
        float f4 = 1.0f + floatValue4;
        rectF.set((f - ((f2 * f3) * floatValue2)) + ((f2 * floatValue4) / 2.0f), (((f2 * f4) * floatValue2) + floatValue) - ((f2 * floatValue3) / 2.0f), (((f3 * f2) * floatValue2) + f) - ((floatValue4 * f2) / 2.0f), (floatValue - ((f4 * f2) * floatValue2)) + ((f2 * floatValue3) / 2.0f));
        float floatValue5 = ((Float) this.mDropVertexAnimator.getAnimatedValue()).floatValue();
        this.mDropTangentPath.moveTo(f, floatValue5);
        double pow = Math.pow((double) this.mDropCircleRadius, 2.0d);
        double d = (double) (floatValue * floatValue5);
        Double.isNaN(d);
        pow += d;
        d = (double) floatValue;
        pow -= Math.pow(d, 2.0d);
        double d2 = (double) (floatValue5 - floatValue);
        Double.isNaN(d2);
        pow /= d2;
        double d3 = (double) this.mWidth;
        Double.isNaN(d3);
        d3 = (d3 * -2.0d) / 2.0d;
        Double.isNaN(d);
        double d4 = -d3;
        d3 = (d3 * d3) - (((Math.pow(pow - d, 2.0d) + Math.pow((double) f, 2.0d)) - Math.pow((double) this.mDropCircleRadius, 2.0d)) * 4.0d);
        d = (Math.sqrt(d3) + d4) / 2.0d;
        d4 = (d4 - Math.sqrt(d3)) / 2.0d;
        floatValue2 = (float) pow;
        this.mDropTangentPath.lineTo((float) d, floatValue2);
        this.mDropTangentPath.lineTo((float) d4, floatValue2);
        this.mDropTangentPath.close();
        this.mShadowPath.set(this.mDropTangentPath);
        this.mShadowPath.addOval(this.mDropRect, Direction.CCW);
        this.mDropCirclePath.addOval(this.mDropRect, Direction.CCW);
        canvas.drawPath(this.mDropTangentPath, this.mPaint);
        canvas.drawPath(this.mDropCirclePath, this.mPaint);
    }

    protected void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.mDisappearCircleAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mDisappearCircleAnimator.removeAllUpdateListeners();
        }
        valueAnimator = this.mDropCircleAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mDropCircleAnimator.removeAllUpdateListeners();
        }
        valueAnimator = this.mDropVertexAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mDropVertexAnimator.removeAllUpdateListeners();
        }
        valueAnimator = this.mWaveReverseAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mWaveReverseAnimator.removeAllUpdateListeners();
        }
        valueAnimator = this.mDropBounceHorizontalAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mDropBounceHorizontalAnimator.removeAllUpdateListeners();
        }
        valueAnimator = this.mDropBounceVerticalAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mDropBounceVerticalAnimator.removeAllUpdateListeners();
        }
        super.onDetachedFromWindow();
    }

    protected void resetAnimator() {
        this.mDropVertexAnimator = ValueAnimator.ofFloat(new float[]{0.0f, 0.0f});
        this.mDropBounceVerticalAnimator = ValueAnimator.ofFloat(new float[]{0.0f, 0.0f});
        this.mDropBounceHorizontalAnimator = ValueAnimator.ofFloat(new float[]{0.0f, 0.0f});
        this.mDropCircleAnimator = ValueAnimator.ofFloat(new float[]{-1000.0f, -1000.0f});
        this.mDropCircleAnimator.start();
        this.mDisappearCircleAnimator = ValueAnimator.ofFloat(new float[]{1.0f, 1.0f});
        this.mDisappearCircleAnimator.setDuration(1);
        this.mDisappearCircleAnimator.start();
    }

    protected void onPreDragWave() {
        ValueAnimator valueAnimator = this.mWaveReverseAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mWaveReverseAnimator.cancel();
        }
    }

    public void manualRefresh() {
        if (!this.mIsManualRefreshing) {
            this.mIsManualRefreshing = true;
            r2 = new float[2];
            int i = this.mMaxDropHeight;
            r2[0] = (float) i;
            r2[1] = (float) i;
            this.mDropCircleAnimator = ValueAnimator.ofFloat(r2);
            this.mDropCircleAnimator.start();
            float[] fArr = new float[2];
            int i2 = this.mMaxDropHeight;
            float f = (float) i2;
            float f2 = this.mDropCircleRadius;
            fArr[0] = f - f2;
            fArr[1] = ((float) i2) - f2;
            this.mDropVertexAnimator = ValueAnimator.ofFloat(fArr);
            this.mDropVertexAnimator.start();
            this.mCurrentCircleCenterY = (float) this.mMaxDropHeight;
            postInvalidate();
        }
    }

    public void beginPhase(float f) {
        onPreDragWave();
        this.mWavePath.moveTo(0.0f, 0.0f);
        Path path = this.mWavePath;
        int i = this.mWidth;
        float f2 = (float) i;
        float[][] fArr = BEGIN_PHASE_POINTS;
        path.cubicTo(f2 * fArr[0][0], fArr[0][1], ((float) i) * fArr[1][0], ((float) i) * (fArr[1][1] + f), ((float) i) * fArr[2][0], ((float) i) * (fArr[2][1] + f));
        Path path2 = this.mWavePath;
        i = this.mWidth;
        f2 = (float) i;
        float[][] fArr2 = BEGIN_PHASE_POINTS;
        path2.cubicTo(f2 * fArr2[3][0], ((float) i) * (fArr2[3][1] + f), ((float) i) * fArr2[4][0], ((float) i) * (fArr2[4][1] + f), ((float) i) * fArr2[5][0], ((float) i) * (fArr2[5][1] + f));
        Path path3 = this.mWavePath;
        int i2 = this.mWidth;
        float f3 = (float) i2;
        float f4 = (float) i2;
        float[][] fArr3 = BEGIN_PHASE_POINTS;
        path3.cubicTo(f3 - (f4 * fArr3[4][0]), ((float) i2) * (fArr3[4][1] + f), ((float) i2) - (((float) i2) * fArr3[3][0]), ((float) i2) * (fArr3[3][1] + f), ((float) i2) - (((float) i2) * fArr3[2][0]), ((float) i2) * (fArr3[2][1] + f));
        Path path4 = this.mWavePath;
        i = this.mWidth;
        f3 = (float) i;
        float f5 = (float) i;
        float[][] fArr4 = BEGIN_PHASE_POINTS;
        path4.cubicTo(f3 - (f5 * fArr4[1][0]), ((float) i) * (fArr4[1][1] + f), ((float) i) - (((float) i) * fArr4[0][0]), fArr4[0][1], (float) i, 0.0f);
        if (VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    public void appearPhase(float f, float f2) {
        onPreDragWave();
        this.mWavePath.moveTo(0.0f, 0.0f);
        Path path = this.mWavePath;
        int i = this.mWidth;
        float f3 = (float) i;
        float[][] fArr = APPEAR_PHASE_POINTS;
        path.cubicTo(f3 * fArr[0][0], ((float) i) * fArr[0][1], ((float) i) * Math.min(BEGIN_PHASE_POINTS[1][0] + f2, fArr[1][0]), ((float) this.mWidth) * Math.max((BEGIN_PHASE_POINTS[1][1] + f) - f2, APPEAR_PHASE_POINTS[1][1]), ((float) this.mWidth) * Math.max(BEGIN_PHASE_POINTS[2][0] - f2, APPEAR_PHASE_POINTS[2][0]), ((float) this.mWidth) * Math.max((BEGIN_PHASE_POINTS[2][1] + f) - f2, APPEAR_PHASE_POINTS[2][1]));
        Path path2 = this.mWavePath;
        float max = ((float) this.mWidth) * Math.max(BEGIN_PHASE_POINTS[3][0] - f2, APPEAR_PHASE_POINTS[3][0]);
        float min = ((float) this.mWidth) * Math.min((BEGIN_PHASE_POINTS[3][1] + f) + f2, APPEAR_PHASE_POINTS[3][1]);
        float max2 = ((float) this.mWidth) * Math.max(BEGIN_PHASE_POINTS[4][0] - f2, APPEAR_PHASE_POINTS[4][0]);
        float min2 = ((float) this.mWidth) * Math.min((BEGIN_PHASE_POINTS[4][1] + f) + f2, APPEAR_PHASE_POINTS[4][1]);
        i = this.mWidth;
        f3 = (float) i;
        float[][] fArr2 = APPEAR_PHASE_POINTS;
        path2.cubicTo(max, min, max2, min2, f3 * fArr2[5][0], ((float) i) * Math.min((BEGIN_PHASE_POINTS[0][1] + f) + f2, fArr2[5][1]));
        Path path3 = this.mWavePath;
        int i2 = this.mWidth;
        float max3 = ((float) i2) - (((float) i2) * Math.max(BEGIN_PHASE_POINTS[4][0] - f2, APPEAR_PHASE_POINTS[4][0]));
        float min3 = ((float) this.mWidth) * Math.min((BEGIN_PHASE_POINTS[4][1] + f) + f2, APPEAR_PHASE_POINTS[4][1]);
        i2 = this.mWidth;
        float max4 = ((float) i2) - (((float) i2) * Math.max(BEGIN_PHASE_POINTS[3][0] - f2, APPEAR_PHASE_POINTS[3][0]));
        float min4 = ((float) this.mWidth) * Math.min((BEGIN_PHASE_POINTS[3][1] + f) + f2, APPEAR_PHASE_POINTS[3][1]);
        i2 = this.mWidth;
        path3.cubicTo(max3, min3, max4, min4, ((float) i2) - (((float) i2) * Math.max(BEGIN_PHASE_POINTS[2][0] - f2, APPEAR_PHASE_POINTS[2][0])), ((float) this.mWidth) * Math.max((BEGIN_PHASE_POINTS[2][1] + f) - f2, APPEAR_PHASE_POINTS[2][1]));
        Path path4 = this.mWavePath;
        i = this.mWidth;
        float min5 = ((float) i) - (((float) i) * Math.min(BEGIN_PHASE_POINTS[1][0] + f2, APPEAR_PHASE_POINTS[1][0]));
        max = ((float) this.mWidth) * Math.max((BEGIN_PHASE_POINTS[1][1] + f) - f2, APPEAR_PHASE_POINTS[1][1]);
        i = this.mWidth;
        f3 = (float) i;
        float f4 = (float) i;
        fArr2 = APPEAR_PHASE_POINTS;
        path4.cubicTo(min5, max, f3 - (f4 * fArr2[0][0]), ((float) i) * fArr2[0][1], (float) i, 0.0f);
        this.mCurrentCircleCenterY = (((float) this.mWidth) * Math.min((BEGIN_PHASE_POINTS[3][1] + f) + f2, APPEAR_PHASE_POINTS[3][1])) + this.mDropCircleRadius;
        if (VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    public void expandPhase(float f, float f2, float f3) {
        onPreDragWave();
        this.mWavePath.moveTo(0.0f, 0.0f);
        Path path = this.mWavePath;
        int i = this.mWidth;
        float f4 = (float) i;
        float[][] fArr = EXPAND_PHASE_POINTS;
        path.cubicTo(f4 * fArr[0][0], ((float) i) * fArr[0][1], ((float) i) * Math.min(Math.min(BEGIN_PHASE_POINTS[1][0] + f2, APPEAR_PHASE_POINTS[1][0]) + f3, EXPAND_PHASE_POINTS[1][0]), ((float) this.mWidth) * Math.max(Math.max((BEGIN_PHASE_POINTS[1][1] + f) - f2, APPEAR_PHASE_POINTS[1][1]) - f3, EXPAND_PHASE_POINTS[1][1]), ((float) this.mWidth) * Math.max(BEGIN_PHASE_POINTS[2][0] - f2, EXPAND_PHASE_POINTS[2][0]), ((float) this.mWidth) * Math.min(Math.max((BEGIN_PHASE_POINTS[2][1] + f) - f2, APPEAR_PHASE_POINTS[2][1]) + f3, EXPAND_PHASE_POINTS[2][1]));
        Path path2 = this.mWavePath;
        float min = ((float) this.mWidth) * Math.min(Math.max(BEGIN_PHASE_POINTS[3][0] - f2, APPEAR_PHASE_POINTS[3][0]) + f3, EXPAND_PHASE_POINTS[3][0]);
        float min2 = ((float) this.mWidth) * Math.min(Math.min((BEGIN_PHASE_POINTS[3][1] + f) + f2, APPEAR_PHASE_POINTS[3][1]) + f3, EXPAND_PHASE_POINTS[3][1]);
        float max = ((float) this.mWidth) * Math.max(BEGIN_PHASE_POINTS[4][0] - f2, EXPAND_PHASE_POINTS[4][0]);
        float min3 = ((float) this.mWidth) * Math.min(Math.min((BEGIN_PHASE_POINTS[4][1] + f) + f2, APPEAR_PHASE_POINTS[4][1]) + f3, EXPAND_PHASE_POINTS[4][1]);
        i = this.mWidth;
        path2.cubicTo(min, min2, max, min3, ((float) i) * EXPAND_PHASE_POINTS[5][0], ((float) i) * Math.min(Math.min((BEGIN_PHASE_POINTS[0][1] + f) + f2, APPEAR_PHASE_POINTS[5][1]) + f3, EXPAND_PHASE_POINTS[5][1]));
        Path path3 = this.mWavePath;
        int i2 = this.mWidth;
        float max2 = ((float) i2) - (((float) i2) * Math.max(BEGIN_PHASE_POINTS[4][0] - f2, EXPAND_PHASE_POINTS[4][0]));
        float min4 = ((float) this.mWidth) * Math.min(Math.min((BEGIN_PHASE_POINTS[4][1] + f) + f2, APPEAR_PHASE_POINTS[4][1]) + f3, EXPAND_PHASE_POINTS[4][1]);
        i2 = this.mWidth;
        float min5 = ((float) i2) - (((float) i2) * Math.min(Math.max(BEGIN_PHASE_POINTS[3][0] - f2, APPEAR_PHASE_POINTS[3][0]) + f3, EXPAND_PHASE_POINTS[3][0]));
        float min6 = ((float) this.mWidth) * Math.min(Math.min((BEGIN_PHASE_POINTS[3][1] + f) + f2, APPEAR_PHASE_POINTS[3][1]) + f3, EXPAND_PHASE_POINTS[3][1]);
        i2 = this.mWidth;
        path3.cubicTo(max2, min4, min5, min6, ((float) i2) - (((float) i2) * Math.max(BEGIN_PHASE_POINTS[2][0] - f2, EXPAND_PHASE_POINTS[2][0])), ((float) this.mWidth) * Math.min(Math.max((BEGIN_PHASE_POINTS[2][1] + f) - f2, APPEAR_PHASE_POINTS[2][1]) + f3, EXPAND_PHASE_POINTS[2][1]));
        Path path4 = this.mWavePath;
        i = this.mWidth;
        float min7 = ((float) i) - (((float) i) * Math.min(Math.min(BEGIN_PHASE_POINTS[1][0] + f2, APPEAR_PHASE_POINTS[1][0]) + f3, EXPAND_PHASE_POINTS[1][0]));
        min = ((float) this.mWidth) * Math.max(Math.max((BEGIN_PHASE_POINTS[1][1] + f) - f2, APPEAR_PHASE_POINTS[1][1]) - f3, EXPAND_PHASE_POINTS[1][1]);
        i = this.mWidth;
        f4 = (float) i;
        float f5 = (float) i;
        float[][] fArr2 = EXPAND_PHASE_POINTS;
        path4.cubicTo(min7, min, f4 - (f5 * fArr2[0][0]), ((float) i) * fArr2[0][1], (float) i, 0.0f);
        this.mCurrentCircleCenterY = (((float) this.mWidth) * Math.min(Math.min((BEGIN_PHASE_POINTS[3][1] + f) + f2, APPEAR_PHASE_POINTS[3][1]) + f3, EXPAND_PHASE_POINTS[3][1])) + this.mDropCircleRadius;
        if (VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    protected void updateMaxDropHeight(int i) {
        i = (float) i;
        if ((((float) this.mWidth) / 1440.0f) * 500.0f <= i) {
            this.mMaxDropHeight = (int) Math.min(i, ((float) getHeight()) - this.mDropCircleRadius);
            if (this.mIsManualRefreshing != 0) {
                this.mIsManualRefreshing = false;
                manualRefresh();
            }
        }
    }

    public void startDropAnimation() {
        this.mDisappearCircleAnimator = ValueAnimator.ofFloat(new float[]{1.0f, 1.0f});
        this.mDisappearCircleAnimator.setDuration(1);
        this.mDisappearCircleAnimator.start();
        this.mDropCircleAnimator = ValueAnimator.ofFloat(new float[]{(((float) this.mWidth) / 1440.0f) * 500.0f, (float) this.mMaxDropHeight});
        this.mDropCircleAnimator.setDuration(500);
        this.mDropCircleAnimator.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                WaveView.this.mCurrentCircleCenterY = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                valueAnimator = WaveView.this;
                if (VERSION.SDK_INT >= 16) {
                    valueAnimator.postInvalidateOnAnimation();
                } else {
                    valueAnimator.invalidate();
                }
            }
        });
        this.mDropCircleAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        this.mDropCircleAnimator.start();
        this.mDropVertexAnimator = ValueAnimator.ofFloat(new float[]{0.0f, ((float) this.mMaxDropHeight) - this.mDropCircleRadius});
        this.mDropVertexAnimator.setDuration(500);
        this.mDropVertexAnimator.addUpdateListener(this.mAnimatorUpdateListener);
        this.mDropVertexAnimator.start();
        this.mDropBounceVerticalAnimator = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.mDropBounceVerticalAnimator.setDuration(500);
        this.mDropBounceVerticalAnimator.addUpdateListener(this.mAnimatorUpdateListener);
        this.mDropBounceVerticalAnimator.setInterpolator(new DropBounceInterpolator());
        this.mDropBounceVerticalAnimator.setStartDelay(500);
        this.mDropBounceVerticalAnimator.start();
        this.mDropBounceHorizontalAnimator = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.mDropBounceHorizontalAnimator.setDuration(500);
        this.mDropBounceHorizontalAnimator.addUpdateListener(this.mAnimatorUpdateListener);
        this.mDropBounceHorizontalAnimator.setInterpolator(new DropBounceInterpolator());
        this.mDropBounceHorizontalAnimator.setStartDelay(625);
        this.mDropBounceHorizontalAnimator.start();
    }

    public void startDisappearCircleAnimation() {
        this.mDisappearCircleAnimator = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        this.mDisappearCircleAnimator.addUpdateListener(this.mAnimatorUpdateListener);
        this.mDisappearCircleAnimator.setDuration(200);
        this.mDisappearCircleAnimator.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                WaveView.this.resetAnimator();
                WaveView.this.mIsManualRefreshing = false;
            }
        });
        this.mDisappearCircleAnimator.start();
    }

    public void startWaveAnimation(float f) {
        f = Math.min(f, MAX_WAVE_HEIGHT) * ((float) this.mWidth);
        this.mWaveReverseAnimator = ValueAnimator.ofFloat(new float[]{f, 0.0f});
        this.mWaveReverseAnimator.setDuration(1000);
        this.mWaveReverseAnimator.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WaveView.this.mWavePath.moveTo(0.0f, 0.0f);
                WaveView waveView = WaveView.this;
                Path path = waveView.mWavePath;
                int i = waveView.mWidth;
                float f = valueAnimator * 0.5f;
                path.quadTo(((float) i) * 0.25f, 0.0f, ((float) i) * 0.333f, f);
                waveView = WaveView.this;
                path = waveView.mWavePath;
                i = waveView.mWidth;
                path.quadTo(((float) i) * 0.5f, valueAnimator * 1.4f, ((float) i) * 0.666f, f);
                valueAnimator = WaveView.this;
                Path path2 = valueAnimator.mWavePath;
                valueAnimator = valueAnimator.mWidth;
                path2.quadTo(((float) valueAnimator) * 0.75f, 0.0f, (float) valueAnimator, 0.0f);
                WaveView.this.postInvalidate();
            }
        });
        this.mWaveReverseAnimator.setInterpolator(new BounceInterpolator());
        this.mWaveReverseAnimator.start();
    }

    public void animationDropCircle() {
        if (!this.mDisappearCircleAnimator.isRunning()) {
            startDropAnimation();
            startWaveAnimation(0.1f);
        }
    }

    public float getCurrentCircleCenterY() {
        return this.mCurrentCircleCenterY;
    }

    public void setShadow(int i, int i2) {
        this.mPaint.setShadowLayer((float) i, 0.0f, 0.0f, i2);
    }

    public void setWaveColor(@ColorInt int i) {
        this.mPaint.setColor(i);
        invalidate();
    }
}
