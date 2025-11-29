package com.scwang.smartrefresh.layout.header;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.scwang.smartrefresh.layout.R;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.util.DensityUtil;

public class BezierRadarHeader extends InternalAbstract implements RefreshHeader {
    protected static final byte PROPERTY_DOT_ALPHA = (byte) 2;
    protected static final byte PROPERTY_RADAR_ANGLE = (byte) 4;
    protected static final byte PROPERTY_RADAR_SCALE = (byte) 0;
    protected static final byte PROPERTY_RIPPLE_RADIUS = (byte) 3;
    protected static final byte PROPERTY_WAVE_HEIGHT = (byte) 1;
    protected int mAccentColor;
    protected Animator mAnimatorSet;
    protected float mDotAlpha;
    protected float mDotFraction;
    protected float mDotRadius;
    protected boolean mEnableHorizontalDrag;
    protected boolean mManualAccentColor;
    protected boolean mManualPrimaryColor;
    protected Paint mPaint;
    protected Path mPath;
    protected int mPrimaryColor;
    protected int mRadarAngle;
    protected float mRadarCircle;
    protected float mRadarRadius;
    protected RectF mRadarRect;
    protected float mRadarScale;
    protected float mRippleRadius;
    protected int mWaveHeight;
    protected int mWaveOffsetX;
    protected boolean mWavePulling;
    protected int mWaveTop;

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mEnableHorizontalDrag = false;
        this.mWaveOffsetX = -1;
        this.mRadarAngle = 0;
        this.mRadarRadius = 0.0f;
        this.mRadarCircle = 0.0f;
        this.mRadarScale = 0.0f;
        this.mRadarRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.mSpinnerStyle = SpinnerStyle.Scale;
        DensityUtil densityUtil = new DensityUtil();
        this.mPath = new Path();
        this.mPaint = new Paint();
        this.mPaint.setAntiAlias(true);
        this.mDotRadius = (float) densityUtil.dip2px(7.0f);
        this.mRadarRadius = (float) densityUtil.dip2px(20.0f);
        this.mRadarCircle = (float) densityUtil.dip2px(7.0f);
        this.mPaint.setStrokeWidth((float) densityUtil.dip2px(3.0f));
        setMinimumHeight(densityUtil.dip2px(100.0f));
        if (isInEditMode()) {
            this.mWaveTop = 1000;
            this.mRadarScale = 1065353216;
            this.mRadarAngle = 270;
        } else {
            this.mRadarScale = 0.0f;
        }
        context = context.obtainStyledAttributes(attributeSet, R.styleable.BezierRadarHeader);
        this.mEnableHorizontalDrag = context.getBoolean(R.styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.mEnableHorizontalDrag);
        setAccentColor(context.getColor(R.styleable.BezierRadarHeader_srlAccentColor, -1));
        setPrimaryColor(context.getColor(R.styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.mManualAccentColor = context.hasValue(R.styleable.BezierRadarHeader_srlAccentColor);
        this.mManualPrimaryColor = context.hasValue(R.styleable.BezierRadarHeader_srlPrimaryColor);
        context.recycle();
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.mAnimatorSet;
        if (animator != null) {
            animator.removeAllListeners();
            this.mAnimatorSet.end();
            this.mAnimatorSet = null;
        }
    }

    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        drawWave(canvas, width);
        drawDot(canvas, width, height);
        drawRadar(canvas, width, height);
        drawRipple(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    protected void drawWave(Canvas canvas, int i) {
        this.mPath.reset();
        this.mPath.lineTo(0.0f, (float) this.mWaveTop);
        Path path = this.mPath;
        int i2 = this.mWaveOffsetX;
        float f = i2 >= 0 ? (float) i2 : ((float) i) / 2.0f;
        int i3 = this.mWaveTop;
        i = (float) i;
        path.quadTo(f, (float) (this.mWaveHeight + i3), i, (float) i3);
        this.mPath.lineTo(i, 0.0f);
        this.mPaint.setColor(this.mPrimaryColor);
        canvas.drawPath(this.mPath, this.mPaint);
    }

    protected void drawDot(Canvas canvas, int i, int i2) {
        float f = 0.0f;
        if (this.mDotAlpha > 0.0f) {
            r0.mPaint.setColor(r0.mAccentColor);
            float px2dp = DensityUtil.px2dp(i2);
            float f2 = (float) i;
            float f3 = 7.0f;
            float f4 = (f2 * 1.0f) / 7.0f;
            float f5 = r0.mDotFraction;
            float f6 = (f4 * f5) - (f5 > 1.0f ? ((f5 - 1.0f) * f4) / f5 : 0.0f);
            f4 = (float) i2;
            f5 = r0.mDotFraction;
            if (f5 > 1.0f) {
                f = (((f5 - 1.0f) * f4) / 2.0f) / f5;
            }
            f4 -= f;
            int i3 = 0;
            while (i3 < 7) {
                int i4 = (((float) i3) + 1.0f) - 4.0f;
                float abs = (1.0f - ((Math.abs(i4) / f3) * 2.0f)) * 255.0f;
                Paint paint = r0.mPaint;
                double d = (double) (r0.mDotAlpha * abs);
                double d2 = (double) px2dp;
                Double.isNaN(d2);
                i2 = i4;
                double pow = 1.0d - (1.0d / Math.pow((d2 / 800.0d) + 1.0d, 15.0d));
                Double.isNaN(d);
                paint.setAlpha((int) (d * pow));
                f3 = r0.mDotRadius * (1.0f - (1.0f / ((px2dp / 10.0f) + 1.0f)));
                canvas.drawCircle(((f2 / 2.0f) - (f3 / 2.0f)) + (f6 * i2), f4 / 2.0f, f3, r0.mPaint);
                i3++;
                f3 = 7.0f;
            }
            r0.mPaint.setAlpha(255);
        }
    }

    protected void drawRadar(Canvas canvas, int i, int i2) {
        if (this.mAnimatorSet != null || isInEditMode()) {
            float f = this.mRadarRadius;
            float f2 = this.mRadarScale;
            f *= f2;
            float f3 = this.mRadarCircle * f2;
            this.mPaint.setColor(this.mAccentColor);
            this.mPaint.setStyle(Style.FILL);
            i = ((float) i) / 1073741824;
            i2 = ((float) i2) / 1073741824;
            canvas.drawCircle(i, i2, f, this.mPaint);
            this.mPaint.setStyle(Style.STROKE);
            f3 += f;
            canvas.drawCircle(i, i2, f3, this.mPaint);
            this.mPaint.setColor((this.mPrimaryColor & 16777215) | 1426063360);
            this.mPaint.setStyle(Style.FILL);
            this.mRadarRect.set(i - f, i2 - f, i + f, f + i2);
            canvas.drawArc(this.mRadarRect, 270.0f, (float) this.mRadarAngle, true, this.mPaint);
            this.mPaint.setStyle(Style.STROKE);
            this.mRadarRect.set(i - f3, i2 - f3, i + f3, i2 + f3);
            canvas.drawArc(this.mRadarRect, 270.0f, (float) this.mRadarAngle, false, this.mPaint);
            this.mPaint.setStyle(Style.FILL);
        }
    }

    protected void drawRipple(Canvas canvas, int i, int i2) {
        if (this.mRippleRadius > 0.0f) {
            this.mPaint.setColor(this.mAccentColor);
            canvas.drawCircle(((float) i) / 1073741824, ((float) i2) / 1073741824, this.mRippleRadius, this.mPaint);
        }
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        if (z || this.mWavePulling) {
            this.mWavePulling = true;
            this.mWaveTop = Math.min(i2, i);
            this.mWaveHeight = (int) (((float) Math.max(0, i - i2)) * true);
            this.mDotFraction = f;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onReleased(@androidx.annotation.NonNull com.scwang.smartrefresh.layout.api.RefreshLayout r9, int r10, int r11) {
        /*
        r8 = this;
        r8.mWaveTop = r10;
        r9 = 0;
        r8.mWavePulling = r9;
        r10 = 2;
        r11 = new int[r10];
        r11 = {0, 360};
        r11 = android.animation.ValueAnimator.ofInt(r11);
        r0 = 720; // 0x2d0 float:1.009E-42 double:3.557E-321;
        r11.setDuration(r0);
        r0 = -1;
        r11.setRepeatCount(r0);
        r0 = new android.view.animation.AccelerateDecelerateInterpolator;
        r0.<init>();
        r11.setInterpolator(r0);
        r0 = new com.scwang.smartrefresh.layout.header.BezierRadarHeader$AnimatorUpdater;
        r1 = 4;
        r0.<init>(r8, r1);
        r11.addUpdateListener(r0);
        r0 = new android.view.animation.DecelerateInterpolator;
        r0.<init>();
        r2 = new float[r10];
        r2 = {1065353216, 0};
        r2 = android.animation.ValueAnimator.ofFloat(r2);
        r2.setInterpolator(r0);
        r3 = new com.scwang.smartrefresh.layout.header.BezierRadarHeader$AnimatorUpdater;
        r3.<init>(r8, r10);
        r2.addUpdateListener(r3);
        r3 = new float[r10];
        r3 = {0, 1065353216};
        r3 = android.animation.ValueAnimator.ofFloat(r3);
        r2.setInterpolator(r0);
        r4 = new com.scwang.smartrefresh.layout.header.BezierRadarHeader$AnimatorUpdater;
        r4.<init>(r8, r9);
        r3.addUpdateListener(r4);
        r4 = new android.animation.AnimatorSet;
        r4.<init>();
        r5 = 3;
        r6 = new android.animation.Animator[r5];
        r6[r9] = r2;
        r2 = 1;
        r6[r2] = r3;
        r6[r10] = r11;
        r4.playSequentially(r6);
        r4.start();
        r11 = 6;
        r11 = new int[r11];
        r3 = r8.mWaveHeight;
        r11[r9] = r3;
        r11[r2] = r9;
        r6 = (float) r3;
        r7 = 1061997773; // 0x3f4ccccd float:0.8 double:5.246966156E-315;
        r6 = r6 * r7;
        r6 = (int) r6;
        r6 = -r6;
        r11[r10] = r6;
        r11[r5] = r9;
        r10 = (float) r3;
        r3 = 1053609165; // 0x3ecccccd float:0.4 double:5.205520926E-315;
        r10 = r10 * r3;
        r10 = (int) r10;
        r10 = -r10;
        r11[r1] = r10;
        r10 = 5;
        r11[r10] = r9;
        r9 = android.animation.ValueAnimator.ofInt(r11);
        r10 = new com.scwang.smartrefresh.layout.header.BezierRadarHeader$AnimatorUpdater;
        r10.<init>(r8, r2);
        r9.addUpdateListener(r10);
        r9.setInterpolator(r0);
        r10 = 800; // 0x320 float:1.121E-42 double:3.953E-321;
        r9.setDuration(r10);
        r9.start();
        r8.mAnimatorSet = r4;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.header.BezierRadarHeader.onReleased(com.scwang.smartrefresh.layout.api.RefreshLayout, int, int):void");
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        refreshLayout = this.mAnimatorSet;
        if (refreshLayout != null) {
            refreshLayout.removeAllListeners();
            this.mAnimatorSet.end();
            this.mAnimatorSet = null;
        }
        refreshLayout = getWidth();
        z = getHeight();
        refreshLayout = (float) Math.sqrt((double) ((refreshLayout * refreshLayout) + (z * z)));
        refreshLayout = ValueAnimator.ofFloat(new float[]{null, refreshLayout});
        refreshLayout.setDuration(400);
        refreshLayout.addUpdateListener(new BezierRadarHeader$AnimatorUpdater(this, PROPERTY_RIPPLE_RADIUS));
        refreshLayout.start();
        return 400;
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        refreshLayout = BezierRadarHeader$1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[refreshState2.ordinal()];
        if (refreshLayout == 1 || refreshLayout == 2) {
            this.mDotAlpha = 1.0f;
            this.mRadarScale = 0.0f;
            this.mRippleRadius = 0.0f;
        }
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0 && !this.mManualPrimaryColor) {
            setPrimaryColor(iArr[0]);
            this.mManualPrimaryColor = false;
        }
        if (iArr.length > 1 && !this.mManualAccentColor) {
            setAccentColor(iArr[1]);
            this.mManualAccentColor = false;
        }
    }

    public boolean isSupportHorizontalDrag() {
        return this.mEnableHorizontalDrag;
    }

    public void onHorizontalDrag(float f, int i, int i2) {
        this.mWaveOffsetX = i;
        invalidate();
    }

    public BezierRadarHeader setPrimaryColor(@ColorInt int i) {
        this.mPrimaryColor = i;
        this.mManualPrimaryColor = true;
        return this;
    }

    public BezierRadarHeader setAccentColor(@ColorInt int i) {
        this.mAccentColor = i;
        this.mManualAccentColor = true;
        return this;
    }

    public BezierRadarHeader setPrimaryColorId(@ColorRes int i) {
        setPrimaryColor(ContextCompat.getColor(getContext(), i));
        return this;
    }

    public BezierRadarHeader setAccentColorId(@ColorRes int i) {
        setAccentColor(ContextCompat.getColor(getContext(), i));
        return this;
    }

    public BezierRadarHeader setEnableHorizontalDrag(boolean z) {
        this.mEnableHorizontalDrag = z;
        if (!z) {
            this.mWaveOffsetX = true;
        }
        return this;
    }
}
