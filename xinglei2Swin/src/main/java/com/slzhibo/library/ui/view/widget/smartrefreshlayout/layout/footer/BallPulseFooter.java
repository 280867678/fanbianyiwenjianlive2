package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.footer;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshFooter;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public class BallPulseFooter extends InternalAbstract implements RefreshFooter {
    protected int mAnimatingColor;
    protected float mCircleSpacing;
    protected TimeInterpolator mInterpolator;
    protected boolean mIsStarted;
    protected boolean mManualAnimationColor;
    protected boolean mManualNormalColor;
    protected int mNormalColor;
    protected Paint mPaint;
    protected long mStartTime;

    public BallPulseFooter(Context context) {
        this(context, null);
    }

    public BallPulseFooter(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mNormalColor = -1118482;
        this.mAnimatingColor = -1615546;
        this.mStartTime = 0;
        this.mIsStarted = false;
        this.mInterpolator = new AccelerateDecelerateInterpolator();
        setMinimumHeight(SmartUtil.dp2px(60.0f));
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_BallPulseFooter);
        this.mPaint = new Paint();
        this.mPaint.setColor(-1);
        this.mPaint.setStyle(Style.FILL);
        this.mPaint.setAntiAlias(true);
        this.mSpinnerStyle = SpinnerStyle.Translate;
        this.mSpinnerStyle = SpinnerStyle.values[context.getInt(R.styleable.Common_BallPulseFooter_fq_srlClassicsSpinnerStyle, this.mSpinnerStyle.ordinal)];
        if (context.hasValue(R.styleable.Common_BallPulseFooter_fq_srlNormalColor) != null) {
            setNormalColor(context.getColor(R.styleable.Common_BallPulseFooter_fq_srlNormalColor, 0));
        }
        if (context.hasValue(R.styleable.Common_BallPulseFooter_fq_srlAnimatingColor) != null) {
            setAnimatingColor(context.getColor(R.styleable.Common_BallPulseFooter_fq_srlAnimatingColor, 0));
        }
        context.recycle();
        this.mCircleSpacing = (float) SmartUtil.dp2px(4.0f);
    }

    protected void dispatchDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        int width = getWidth();
        int height = getHeight();
        float min = (float) Math.min(width, height);
        float f = this.mCircleSpacing;
        min = (min - (f * 2.0f)) / 6.0f;
        float f2 = min * 2.0f;
        float f3 = (((float) width) / 2.0f) - (f + f2);
        float f4 = ((float) height) / 2.0f;
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            long j = (currentTimeMillis - r0.mStartTime) - ((long) (i2 * 120));
            float interpolation = r0.mInterpolator.getInterpolation(j > 0 ? ((float) (j % 750)) / 750.0f : 0.0f);
            canvas.save();
            f = (float) i;
            canvas2.translate(((f2 * f) + f3) + (r0.mCircleSpacing * f), f4);
            if (((double) interpolation) < 0.5d) {
                float f5 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas2.scale(f5, f5);
            } else {
                interpolation = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas2.scale(interpolation, interpolation);
            }
            canvas2.drawCircle(0.0f, 0.0f, min, r0.mPaint);
            canvas.restore();
            i = i2;
        }
        super.dispatchDraw(canvas);
        if (r0.mIsStarted) {
            invalidate();
        }
    }

    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        if (this.mIsStarted == null) {
            invalidate();
            this.mIsStarted = true;
            this.mStartTime = System.currentTimeMillis();
            this.mPaint.setColor(this.mAnimatingColor);
        }
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mIsStarted = false;
        this.mStartTime = 0;
        this.mPaint.setColor(this.mNormalColor);
        return 0;
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.mManualAnimationColor && iArr.length > 1) {
            setAnimatingColor(iArr[0]);
            this.mManualAnimationColor = false;
        }
        if (!this.mManualNormalColor) {
            if (iArr.length > 1) {
                setNormalColor(iArr[1]);
            } else if (iArr.length > 0) {
                setNormalColor(ColorUtils.compositeColors(-1711276033, iArr[0]));
            }
            this.mManualNormalColor = false;
        }
    }

    public BallPulseFooter setSpinnerStyle(SpinnerStyle spinnerStyle) {
        this.mSpinnerStyle = spinnerStyle;
        return this;
    }

    public BallPulseFooter setNormalColor(@ColorInt int i) {
        this.mNormalColor = i;
        this.mManualNormalColor = true;
        if (!this.mIsStarted) {
            this.mPaint.setColor(i);
        }
        return this;
    }

    public BallPulseFooter setAnimatingColor(@ColorInt int i) {
        this.mAnimatingColor = i;
        this.mManualAnimationColor = true;
        if (this.mIsStarted) {
            this.mPaint.setColor(i);
        }
        return this;
    }
}
