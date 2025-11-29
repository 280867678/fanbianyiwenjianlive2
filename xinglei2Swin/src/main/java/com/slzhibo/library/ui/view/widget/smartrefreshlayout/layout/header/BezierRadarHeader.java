package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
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
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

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
    protected int mWaveOffsetY;
    protected boolean mWavePulling;
    protected int mWaveTop;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.BezierRadarHeader$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.None;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.BezierRadarHeader.1.<clinit>():void");
        }
    }

    protected class AnimatorUpdater implements AnimatorUpdateListener {
        byte propertyName;

        AnimatorUpdater(byte b) {
            this.propertyName = b;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b = this.propertyName;
            if (b == (byte) 0) {
                BezierRadarHeader.this.mRadarScale = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if ((byte) 1 == b) {
                BezierRadarHeader bezierRadarHeader = BezierRadarHeader.this;
                if (bezierRadarHeader.mWavePulling) {
                    valueAnimator.cancel();
                    return;
                }
                bezierRadarHeader.mWaveHeight = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
            } else if ((byte) 2 == b) {
                BezierRadarHeader.this.mDotAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (BezierRadarHeader.PROPERTY_RIPPLE_RADIUS == b) {
                BezierRadarHeader.this.mRippleRadius = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if ((byte) 4 == b) {
                BezierRadarHeader.this.mRadarAngle = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mEnableHorizontalDrag = false;
        this.mWaveOffsetX = -1;
        this.mWaveOffsetY = 0;
        this.mRadarAngle = 0;
        this.mRadarRadius = 0.0f;
        this.mRadarCircle = 0.0f;
        this.mRadarScale = 0.0f;
        this.mRadarRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
        this.mPath = new Path();
        this.mPaint = new Paint();
        this.mPaint.setAntiAlias(true);
        this.mDotRadius = (float) SmartUtil.dp2px(7.0f);
        this.mRadarRadius = (float) SmartUtil.dp2px(20.0f);
        this.mRadarCircle = (float) SmartUtil.dp2px(7.0f);
        this.mPaint.setStrokeWidth((float) SmartUtil.dp2px(3.0f));
        setMinimumHeight(SmartUtil.dp2px(100.0f));
        if (isInEditMode()) {
            this.mWaveTop = 1000;
            this.mRadarScale = 1.0f;
            this.mRadarAngle = 270;
        } else {
            this.mRadarScale = 0.0f;
        }
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_BezierRadarHeader);
        this.mEnableHorizontalDrag = context.getBoolean(R.styleable.Common_BezierRadarHeader_fq_srlEnableHorizontalDrag, this.mEnableHorizontalDrag);
        setAccentColor(context.getColor(R.styleable.Common_BezierRadarHeader_fq_srlAccentColor, -1));
        setPrimaryColor(context.getColor(R.styleable.Common_BezierRadarHeader_fq_srlPrimaryColor, -14540254));
        this.mManualAccentColor = context.hasValue(R.styleable.Common_BezierRadarHeader_fq_srlAccentColor);
        this.mManualPrimaryColor = context.hasValue(R.styleable.Common_BezierRadarHeader_fq_srlPrimaryColor);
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
        int height = isInEditMode() ? getHeight() : this.mWaveOffsetY;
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
            float px2dp = SmartUtil.px2dp(i2);
            float f2 = (float) i;
            float f3 = (f2 * 1.0f) / 7.0f;
            float f4 = r0.mDotFraction;
            float f5 = (f3 * f4) - (f4 > 1.0f ? ((f4 - 1.0f) * f3) / f4 : 0.0f);
            f3 = (float) i2;
            f4 = r0.mDotFraction;
            if (f4 > 1.0f) {
                f = (((f4 - 1.0f) * f3) / 2.0f) / f4;
            }
            int i3 = f3 - f;
            int i4 = 0;
            while (i4 < 7) {
                i4++;
                int i5 = i4 - 4;
                f4 = (float) ((1 - ((Math.abs(i5) / 7) * 2)) * 255);
                Paint paint = r0.mPaint;
                double d = (double) (r0.mDotAlpha * f4);
                double d2 = (double) px2dp;
                Double.isNaN(d2);
                i2 = i3;
                double pow = 1.0d - (1.0d / Math.pow((d2 / 800.0d) + 1.0d, 15.0d));
                Double.isNaN(d);
                paint.setAlpha((int) (d * pow));
                float f6 = r0.mDotRadius * (1.0f - (1.0f / ((px2dp / 10.0f) + 1.0f)));
                canvas.drawCircle(((f2 / 2.0f) - (f6 / 2.0f)) + (((float) i5) * f5), i2 / 2.0f, f6, r0.mPaint);
                i3 = i2;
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
        this.mWaveOffsetY = i;
        if (z || this.mWavePulling) {
            this.mWavePulling = true;
            this.mWaveTop = Math.min(i2, i);
            this.mWaveHeight = (int) (((float) Math.max(0, i - i2)) * true);
            this.mDotFraction = f;
            invalidate();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onReleased(@androidx.annotation.NonNull com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout r8, int r9, int r10) {
        /*
        r7 = this;
        r8 = 1;
        r9 = r9 - r8;
        r7.mWaveTop = r9;
        r9 = 0;
        r7.mWavePulling = r9;
        r10 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
        r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil.INTERPOLATOR_DECELERATE;
        r10.<init>(r0);
        r0 = 2;
        r1 = new float[r0];
        r1 = {1065353216, 0};
        r1 = android.animation.ValueAnimator.ofFloat(r1);
        r1.setInterpolator(r10);
        r2 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.BezierRadarHeader$AnimatorUpdater;
        r2.<init>(r0);
        r1.addUpdateListener(r2);
        r2 = new float[r0];
        r2 = {0, 1065353216};
        r2 = android.animation.ValueAnimator.ofFloat(r2);
        r1.setInterpolator(r10);
        r10 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.BezierRadarHeader$AnimatorUpdater;
        r10.<init>(r9);
        r2.addUpdateListener(r10);
        r10 = new int[r0];
        r10 = {0, 360};
        r10 = android.animation.ValueAnimator.ofInt(r10);
        r3 = 720; // 0x2d0 float:1.009E-42 double:3.557E-321;
        r10.setDuration(r3);
        r3 = -1;
        r10.setRepeatCount(r3);
        r3 = new android.view.animation.AccelerateDecelerateInterpolator;
        r3.<init>();
        r10.setInterpolator(r3);
        r3 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.BezierRadarHeader$AnimatorUpdater;
        r4 = 4;
        r3.<init>(r4);
        r10.addUpdateListener(r3);
        r3 = new android.animation.AnimatorSet;
        r3.<init>();
        r5 = 3;
        r6 = new android.animation.Animator[r5];
        r6[r9] = r1;
        r6[r8] = r2;
        r6[r0] = r10;
        r3.playSequentially(r6);
        r3.start();
        r10 = 6;
        r10 = new int[r10];
        r1 = r7.mWaveHeight;
        r10[r9] = r1;
        r10[r8] = r9;
        r2 = (float) r1;
        r6 = 1061997773; // 0x3f4ccccd float:0.8 double:5.246966156E-315;
        r2 = r2 * r6;
        r2 = (int) r2;
        r2 = -r2;
        r10[r0] = r2;
        r10[r5] = r9;
        r0 = (float) r1;
        r1 = 1053609165; // 0x3ecccccd float:0.4 double:5.205520926E-315;
        r0 = r0 * r1;
        r0 = (int) r0;
        r0 = -r0;
        r10[r4] = r0;
        r0 = 5;
        r10[r0] = r9;
        r9 = android.animation.ValueAnimator.ofInt(r10);
        r10 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.BezierRadarHeader$AnimatorUpdater;
        r10.<init>(r8);
        r9.addUpdateListener(r10);
        r8 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
        r10 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil.INTERPOLATOR_DECELERATE;
        r8.<init>(r10);
        r9.setInterpolator(r8);
        r0 = 800; // 0x320 float:1.121E-42 double:3.953E-321;
        r9.setDuration(r0);
        r9.start();
        r7.mAnimatorSet = r3;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.BezierRadarHeader.onReleased(com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout, int, int):void");
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        refreshLayout = this.mAnimatorSet;
        if (refreshLayout != null) {
            refreshLayout.removeAllListeners();
            this.mAnimatorSet.end();
            this.mAnimatorSet = null;
        }
        refreshLayout = getWidth();
        z = this.mWaveOffsetY;
        refreshLayout = (float) Math.sqrt((double) ((refreshLayout * refreshLayout) + (z * z)));
        refreshLayout = ValueAnimator.ofFloat(new float[]{this.mRadarRadius, refreshLayout});
        refreshLayout.setDuration(400);
        refreshLayout.addUpdateListener(new AnimatorUpdater(PROPERTY_RIPPLE_RADIUS));
        refreshLayout.start();
        return 400;
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        refreshLayout = AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()];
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
