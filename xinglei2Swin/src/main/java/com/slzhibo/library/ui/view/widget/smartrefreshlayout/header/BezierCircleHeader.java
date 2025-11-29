package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public class BezierCircleHeader extends InternalAbstract implements RefreshHeader {
    protected static final int TARGET_DEGREE = 270;
    protected Paint mBackPaint;
    protected float mBollRadius;
    protected float mBollY;
    protected float mFinishRatio;
    protected Paint mFrontPaint;
    protected float mHeadHeight;
    protected int mHeight;
    protected RefreshKernel mKernel;
    protected boolean mOuterIsStart;
    protected Paint mOuterPaint;
    protected Path mPath;
    protected int mRefreshStart;
    protected int mRefreshStop;
    protected boolean mShowBoll;
    protected boolean mShowBollTail;
    protected boolean mShowOuter;
    protected float mSpringRatio;
    protected float mWaveHeight;
    protected boolean mWavePulling;

    public BezierCircleHeader(Context context) {
        this(context, null);
    }

    public BezierCircleHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mRefreshStop = 90;
        this.mRefreshStart = 90;
        this.mOuterIsStart = true;
        this.mWavePulling = false;
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
        setMinimumHeight(SmartUtil.dp2px(100.0f));
        this.mBackPaint = new Paint();
        this.mBackPaint.setColor(-15614977);
        this.mBackPaint.setAntiAlias(true);
        this.mFrontPaint = new Paint();
        this.mFrontPaint.setColor(-1);
        this.mFrontPaint.setAntiAlias(true);
        this.mOuterPaint = new Paint();
        this.mOuterPaint.setAntiAlias(true);
        this.mOuterPaint.setColor(-1);
        this.mOuterPaint.setStyle(Style.STROKE);
        this.mOuterPaint.setStrokeWidth((float) SmartUtil.dp2px(2.0f));
        this.mPath = new Path();
    }

    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i = this.mHeight;
        RefreshKernel refreshKernel = this.mKernel;
        Object obj = (refreshKernel == null || !equals(refreshKernel.getRefreshLayout().getRefreshFooter())) ? null : 1;
        if (obj != null) {
            canvas.save();
            canvas.translate(0.0f, (float) getHeight());
            canvas.scale(1.0f, -1.0f);
        }
        if (isInEditMode()) {
            this.mShowBoll = true;
            this.mShowOuter = true;
            this.mHeadHeight = (float) i;
            this.mRefreshStop = 270;
            float f = this.mHeadHeight;
            this.mBollY = f / 2.0f;
            this.mBollRadius = f / 6.0f;
        }
        drawWave(canvas, width, i);
        drawSpringUp(canvas, width);
        drawBoll(canvas, width);
        drawOuter(canvas, width);
        drawFinish(canvas, width);
        if (obj != null) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    protected void drawWave(Canvas canvas, int i, int i2) {
        float min = Math.min(this.mHeadHeight, (float) i2);
        if (this.mWaveHeight != 0) {
            this.mPath.reset();
            i = (float) i;
            this.mPath.lineTo(i, 0.0f);
            this.mPath.lineTo(i, min);
            this.mPath.quadTo(i / 1073741824, (this.mWaveHeight * 2.0f) + min, 0.0f, min);
            this.mPath.close();
            canvas.drawPath(this.mPath, this.mBackPaint);
            return;
        }
        canvas.drawRect(0.0f, 0.0f, (float) i, min, this.mBackPaint);
    }

    protected void drawSpringUp(Canvas canvas, int i) {
        float f = this.mSpringRatio;
        if (f > 0.0f) {
            i = (float) i;
            float f2 = i / 2.0f;
            float f3 = this.mBollRadius;
            float f4 = (f2 - (4.0f * f3)) + ((3.0f * f) * f3);
            if (((double) f) < 0.9d) {
                this.mPath.reset();
                this.mPath.moveTo(f4, this.mBollY);
                Path path = this.mPath;
                f3 = this.mBollY;
                path.quadTo(f2, f3 - ((this.mBollRadius * this.mSpringRatio) * 2.0f), i - f4, f3);
                canvas.drawPath(this.mPath, this.mFrontPaint);
                return;
            }
            canvas.drawCircle(f2, this.mBollY, f3, this.mFrontPaint);
        }
    }

    protected void drawBoll(Canvas canvas, int i) {
        if (this.mShowBoll) {
            canvas.drawCircle(((float) i) / 2.0f, this.mBollY, this.mBollRadius, this.mFrontPaint);
            float f = this.mHeadHeight;
            drawBollTail(canvas, i, (this.mWaveHeight + f) / f);
        }
    }

    protected void drawBollTail(Canvas canvas, int i, float f) {
        if (this.mShowBollTail) {
            float f2 = this.mHeadHeight + this.mWaveHeight;
            float f3 = this.mBollY;
            float f4 = this.mBollRadius;
            f3 += (f4 * f) / 2.0f;
            i = (float) i;
            float f5 = i / 2.0f;
            f4 = ((float) Math.sqrt((double) ((f4 * f4) * (1.0f - ((f * f) / 4.0f))))) + f5;
            float f6 = this.mBollRadius;
            f5 += ((3.0f * f6) / 4.0f) * (1.0f - f);
            f6 += f5;
            this.mPath.reset();
            this.mPath.moveTo(f4, f3);
            this.mPath.quadTo(f5, f2, f6, f2);
            this.mPath.lineTo(i - f6, f2);
            this.mPath.quadTo(i - f5, f2, i - f4, f3);
            canvas.drawPath(this.mPath, this.mFrontPaint);
        }
    }

    protected void drawOuter(Canvas canvas, int i) {
        if (this.mShowOuter) {
            float strokeWidth = this.mBollRadius + (this.mOuterPaint.getStrokeWidth() * 2.0f);
            int i2 = 3;
            this.mRefreshStart += this.mOuterIsStart ? 3 : 10;
            int i3 = this.mRefreshStop;
            if (this.mOuterIsStart) {
                i2 = 10;
            }
            this.mRefreshStop = i3 + i2;
            this.mRefreshStart %= 360;
            this.mRefreshStop %= 360;
            i3 = this.mRefreshStop - this.mRefreshStart;
            if (i3 < 0) {
                i3 += 360;
            }
            i = ((float) i) / 1073741824;
            float f = i - strokeWidth;
            float f2 = this.mBollY;
            canvas.drawArc(new RectF(f, f2 - strokeWidth, i + strokeWidth, f2 + strokeWidth), (float) this.mRefreshStart, (float) i3, false, this.mOuterPaint);
            if (i3 >= 270) {
                this.mOuterIsStart = null;
            } else if (i3 <= 10) {
                this.mOuterIsStart = true;
            }
            invalidate();
        }
    }

    protected void drawFinish(Canvas canvas, int i) {
        Canvas canvas2 = canvas;
        int i2 = i;
        if (this.mFinishRatio > 0.0f) {
            float f;
            float f2;
            float strokeWidth;
            float f3;
            int color = r0.mOuterPaint.getColor();
            if (((double) r0.mFinishRatio) < 0.3d) {
                f = ((float) i2) / 2.0f;
                canvas2.drawCircle(f, r0.mBollY, r0.mBollRadius, r0.mFrontPaint);
                f2 = r0.mBollRadius;
                strokeWidth = r0.mOuterPaint.getStrokeWidth() * 2.0f;
                float f4 = r0.mFinishRatio;
                int i3 = (int) (f2 + (strokeWidth * ((f4 / 0.3f) + 1.0f)));
                r0.mOuterPaint.setColor(ColorUtils.setAlphaComponent(color, (int) ((1.0f - (f4 / 0.3f)) * 255.0f)));
                f2 = (float) i3;
                f4 = f - f2;
                f3 = r0.mBollY;
                canvas.drawArc(new RectF(f4, f3 - f2, f + f2, f3 + f2), 0.0f, 360.0f, false, r0.mOuterPaint);
            }
            r0.mOuterPaint.setColor(color);
            f = r0.mFinishRatio;
            if (((double) f) >= 0.3d && ((double) f) < 0.7d) {
                f = (f - 0.3f) / 0.4f;
                f2 = r0.mHeadHeight;
                r0.mBollY = (float) ((int) ((f2 / 2.0f) + ((f2 - (f2 / 2.0f)) * f)));
                canvas2.drawCircle(((float) i2) / 2.0f, r0.mBollY, r0.mBollRadius, r0.mFrontPaint);
                if (r0.mBollY >= r0.mHeadHeight - (r0.mBollRadius * 2.0f)) {
                    r0.mShowBollTail = true;
                    drawBollTail(canvas2, i2, f);
                }
                r0.mShowBollTail = false;
            }
            f = r0.mFinishRatio;
            if (((double) f) >= 0.7d && f <= 1.0f) {
                f = (f - 0.7f) / 0.3f;
                f2 = ((float) i2) / 2.0f;
                strokeWidth = r0.mBollRadius;
                int i4 = (int) ((f2 - strokeWidth) - ((strokeWidth * 2.0f) * f));
                r0.mPath.reset();
                r0.mPath.moveTo((float) i4, r0.mHeadHeight);
                Path path = r0.mPath;
                f3 = r0.mHeadHeight;
                path.quadTo(f2, f3 - (r0.mBollRadius * (1.0f - f)), (float) (i2 - i4), f3);
                canvas2.drawPath(r0.mPath, r0.mFrontPaint);
            }
        }
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mKernel = refreshKernel;
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        this.mHeight = i;
        if (z || this.mWavePulling) {
            this.mWavePulling = true;
            this.mHeadHeight = (float) i2;
            this.mWaveHeight = ((float) Math.max(i - i2, false)) * true;
        }
        invalidate();
    }

    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.mWavePulling = false;
        i = (float) i;
        this.mHeadHeight = i;
        this.mBollRadius = i / 1086324736;
        i = new DecelerateInterpolator();
        i2 = Math.min(this.mWaveHeight * 1061997773, this.mHeadHeight / 2.0f);
        refreshLayout = ValueAnimator.ofFloat(new float[]{this.mWaveHeight, 0.0f, -(1.0f * i2), 0.0f, -(0.4f * i2), 0.0f});
        refreshLayout.addUpdateListener(new AnimatorUpdateListener() {
            float speed = 0.0f;
            float springBollY;
            float springRatio = 0.0f;
            int status = null;

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (this.status == 0 && floatValue <= 0.0f) {
                    this.status = 1;
                    this.speed = Math.abs(floatValue - BezierCircleHeader.this.mWaveHeight);
                }
                if (this.status == 1) {
                    this.springRatio = (-floatValue) / i2;
                    float f = this.springRatio;
                    BezierCircleHeader bezierCircleHeader = BezierCircleHeader.this;
                    if (f >= bezierCircleHeader.mSpringRatio) {
                        bezierCircleHeader.mSpringRatio = f;
                        bezierCircleHeader.mBollY = bezierCircleHeader.mHeadHeight + floatValue;
                        this.speed = Math.abs(floatValue - bezierCircleHeader.mWaveHeight);
                    } else {
                        this.status = 2;
                        bezierCircleHeader.mSpringRatio = 0.0f;
                        bezierCircleHeader.mShowBoll = true;
                        bezierCircleHeader.mShowBollTail = true;
                        this.springBollY = bezierCircleHeader.mBollY;
                    }
                }
                if (this.status == 2) {
                    BezierCircleHeader bezierCircleHeader2 = BezierCircleHeader.this;
                    float f2 = bezierCircleHeader2.mBollY;
                    float f3 = bezierCircleHeader2.mHeadHeight;
                    if (f2 > f3 / 2.0f) {
                        bezierCircleHeader2.mBollY = Math.max(f3 / 2.0f, f2 - this.speed);
                        valueAnimator = valueAnimator.getAnimatedFraction();
                        bezierCircleHeader2 = BezierCircleHeader.this;
                        f2 = bezierCircleHeader2.mHeadHeight / 2.0f;
                        f3 = this.springBollY;
                        valueAnimator = (valueAnimator * (f2 - f3)) + f3;
                        if (bezierCircleHeader2.mBollY > valueAnimator) {
                            bezierCircleHeader2.mBollY = valueAnimator;
                        }
                    }
                }
                valueAnimator = BezierCircleHeader.this;
                if (valueAnimator.mShowBollTail && floatValue < valueAnimator.mWaveHeight) {
                    valueAnimator.mShowOuter = true;
                    valueAnimator.mShowBollTail = false;
                    valueAnimator.mOuterIsStart = true;
                    valueAnimator.mRefreshStart = 90;
                    valueAnimator.mRefreshStop = 90;
                }
                valueAnimator = BezierCircleHeader.this;
                if (!valueAnimator.mWavePulling) {
                    valueAnimator.mWaveHeight = floatValue;
                    valueAnimator.invalidate();
                }
            }
        });
        refreshLayout.setInterpolator(i);
        refreshLayout.setDuration(1000);
        refreshLayout.start();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int onFinish(@androidx.annotation.NonNull com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout r3, boolean r4) {
        /*
        r2 = this;
        r3 = 0;
        r2.mShowBoll = r3;
        r2.mShowOuter = r3;
        r3 = 2;
        r3 = new float[r3];
        r3 = {0, 1065353216};
        r3 = android.animation.ValueAnimator.ofFloat(r3);
        r4 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.BezierCircleHeader$2;
        r4.<init>();
        r3.addUpdateListener(r4);
        r4 = new android.view.animation.AccelerateInterpolator;
        r4.<init>();
        r3.setInterpolator(r4);
        r0 = 800; // 0x320 float:1.121E-42 double:3.953E-321;
        r3.setDuration(r0);
        r3.start();
        r3 = 800; // 0x320 float:1.121E-42 double:3.953E-321;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.BezierCircleHeader.onFinish(com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout, boolean):int");
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mBackPaint.setColor(iArr[0]);
            if (iArr.length > 1) {
                this.mFrontPaint.setColor(iArr[1]);
                this.mOuterPaint.setColor(iArr[1]);
            }
        }
    }
}
