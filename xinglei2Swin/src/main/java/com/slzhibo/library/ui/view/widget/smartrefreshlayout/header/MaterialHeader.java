package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View.MeasureSpec;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.material.CircleImageView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public class MaterialHeader extends InternalAbstract implements RefreshHeader {
    protected static final int CIRCLE_BG_LIGHT = -328966;
    @VisibleForTesting
    protected static final int CIRCLE_DIAMETER = 40;
    @VisibleForTesting
    protected static final int CIRCLE_DIAMETER_LARGE = 56;
    protected static final float MAX_PROGRESS_ANGLE = 0.8f;
    public static final int SIZE_DEFAULT = 1;
    public static final int SIZE_LARGE = 0;
    protected Paint mBezierPaint;
    protected Path mBezierPath;
    protected int mCircleDiameter;
    protected ImageView mCircleView;
    protected boolean mFinished;
    protected int mHeadHeight;
    protected MaterialProgressDrawable mProgress;
    protected boolean mScrollableWhenRefreshing;
    protected boolean mShowBezierWave;
    protected RefreshState mState;
    protected int mWaveHeight;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.MaterialHeader$1 */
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
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.ReleaseToRefresh;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.MaterialHeader.1.<clinit>():void");
        }
    }

    public MaterialHeader(Context context) {
        this(context, null);
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mShowBezierWave = false;
        this.mScrollableWhenRefreshing = true;
        this.mSpinnerStyle = SpinnerStyle.MatchLayout;
        setMinimumHeight(SmartUtil.dp2px(100.0f));
        this.mProgress = new MaterialProgressDrawable(this);
        this.mProgress.setColorSchemeColors(-16737844, -48060, -10053376, -5609780, -30720);
        this.mCircleView = new CircleImageView(context, CIRCLE_BG_LIGHT);
        this.mCircleView.setImageDrawable(this.mProgress);
        this.mCircleView.setAlpha(0.0f);
        addView(this.mCircleView);
        this.mCircleDiameter = (int) (getResources().getDisplayMetrics().density * 40.0f);
        this.mBezierPath = new Path();
        this.mBezierPaint = new Paint();
        this.mBezierPaint.setAntiAlias(true);
        this.mBezierPaint.setStyle(Style.FILL);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_MaterialHeader);
        this.mShowBezierWave = context.getBoolean(R.styleable.Common_MaterialHeader_common_mhShowBezierWave, this.mShowBezierWave);
        this.mScrollableWhenRefreshing = context.getBoolean(R.styleable.Common_MaterialHeader_common_mhScrollableWhenRefreshing, this.mScrollableWhenRefreshing);
        this.mBezierPaint.setColor(context.getColor(R.styleable.Common_MaterialHeader_common_mhPrimaryColor, -15614977));
        if (context.hasValue(R.styleable.Common_MaterialHeader_common_mhShadowRadius) != null) {
            attributeSet = context.getDimensionPixelOffset(R.styleable.Common_MaterialHeader_common_mhShadowRadius, 0);
            this.mBezierPaint.setShadowLayer((float) attributeSet, 0.0f, 0.0f, context.getColor(R.styleable.Common_MaterialHeader_common_mhShadowColor, -16777216));
            setLayerType(1, null);
        }
        context.recycle();
    }

    public void onMeasure(int i, int i2) {
        super.setMeasuredDimension(MeasureSpec.getSize(i), MeasureSpec.getSize(i2));
        this.mCircleView.measure(MeasureSpec.makeMeasureSpec(this.mCircleDiameter, 1073741824), MeasureSpec.makeMeasureSpec(this.mCircleDiameter, 1073741824));
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount()) {
            z = this.mCircleView;
            i = getMeasuredWidth();
            i2 = z.getMeasuredWidth();
            i3 = z.getMeasuredHeight();
            if (isInEditMode() != 0) {
                i4 = this.mHeadHeight;
                if (i4 > 0) {
                    i4 -= i3 / 2;
                    i /= 2;
                    i2 /= 2;
                    z.layout(i - i2, i4, i + i2, i3 + i4);
                    this.mProgress.showArrow(1);
                    this.mProgress.setStartEndTrim(0, 1061997773);
                    this.mProgress.setArrowScale(1.0f);
                    z.setAlpha(1.0f);
                    z.setVisibility(0);
                }
            }
            i /= 2;
            i2 /= 2;
            z.layout(i - i2, -i3, i + i2, 0);
        }
    }

    protected void dispatchDraw(Canvas canvas) {
        if (this.mShowBezierWave) {
            this.mBezierPath.reset();
            this.mBezierPath.lineTo(0.0f, (float) this.mHeadHeight);
            this.mBezierPath.quadTo(((float) getMeasuredWidth()) / 2.0f, ((float) this.mHeadHeight) + (((float) this.mWaveHeight) * 1.9f), (float) getMeasuredWidth(), (float) this.mHeadHeight);
            this.mBezierPath.lineTo((float) getMeasuredWidth(), 0.0f);
            canvas.drawPath(this.mBezierPath, this.mBezierPaint);
        }
        super.dispatchDraw(canvas);
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        if (this.mShowBezierWave == 0) {
            refreshKernel.requestDefaultTranslationContentFor(this, 0);
        }
        if (isInEditMode() != null) {
            i /= 2;
            this.mHeadHeight = i;
            this.mWaveHeight = i;
        }
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        if (this.mState != RefreshState.Refreshing) {
            if (this.mShowBezierWave != null) {
                this.mHeadHeight = Math.min(i, i2);
                this.mWaveHeight = Math.max(0.0f, i - i2);
                postInvalidate();
            }
            if (z || !(this.mProgress.isRunning() || this.mFinished)) {
                if (this.mState != RefreshState.Refreshing) {
                    f = (float) i2;
                    double min = (double) Math.min(1.0f, Math.abs((((float) i) * true) / f));
                    Double.isNaN(min);
                    z = (((float) Math.max(min - 0.4d, 0.0d)) * true) / true;
                    min = (double) (Math.max(0.0f, Math.min((float) (Math.abs(i) - i2), f * 2.0f) / f) / 1082130432);
                    double pow = Math.pow(min, 2.0d);
                    Double.isNaN(min);
                    i2 = ((float) (min - pow)) * 1073741824;
                    float f2 = z * MAX_PROGRESS_ANGLE;
                    this.mProgress.showArrow(true);
                    this.mProgress.setStartEndTrim(0.0f, Math.min(MAX_PROGRESS_ANGLE, f2));
                    this.mProgress.setArrowScale(Math.min(1.0f, z));
                    this.mProgress.setProgressRotation((((z * true) - true) + (i2 * 1073741824)) * true);
                }
                z = this.mCircleView;
                f = (float) i;
                z.setTranslationY(Math.min(f, (f / 1073741824) + (((float) this.mCircleDiameter) / 1073741824)));
                z.setAlpha(Math.min(1.0f, (f * 4.0f) / ((float) this.mCircleDiameter)));
            }
        }
    }

    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.mProgress.start();
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        refreshLayout = this.mCircleView;
        this.mState = refreshState2;
        refreshState = AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()];
        if (refreshState != 1 && refreshState != 2 && refreshState != 3) {
            if (refreshState == 4) {
                this.mFinished = false;
                refreshLayout.setVisibility(0);
                refreshLayout.setTranslationY(null);
                refreshLayout.setScaleX(1.0f);
                refreshLayout.setScaleY(1.0f);
            }
        }
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        refreshLayout = this.mCircleView;
        this.mProgress.stop();
        refreshLayout.animate().scaleX(0.0f).scaleY(0.0f);
        this.mFinished = true;
        return null;
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mBezierPaint.setColor(iArr[0]);
        }
    }

    public MaterialHeader setProgressBackgroundColorSchemeResource(@ColorRes int i) {
        return setProgressBackgroundColorSchemeColor(ContextCompat.getColor(getContext(), i));
    }

    public MaterialHeader setProgressBackgroundColorSchemeColor(@ColorInt int i) {
        this.mCircleView.setBackgroundColor(i);
        return this;
    }

    public MaterialHeader setColorSchemeColors(@ColorInt int... iArr) {
        this.mProgress.setColorSchemeColors(iArr);
        return this;
    }

    public MaterialHeader setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ContextCompat.getColor(context, iArr[i]);
        }
        return setColorSchemeColors(iArr2);
    }

    public MaterialHeader setSize(int i) {
        if (i != 0 && i != 1) {
            return this;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i == 0) {
            this.mCircleDiameter = (int) (displayMetrics.density * 56.0f);
        } else {
            this.mCircleDiameter = (int) (displayMetrics.density * 40.0f);
        }
        this.mCircleView.setImageDrawable(null);
        this.mProgress.updateSizes(i);
        this.mCircleView.setImageDrawable(this.mProgress);
        return this;
    }

    public MaterialHeader setShowBezierWave(boolean z) {
        this.mShowBezierWave = z;
        return this;
    }

    public MaterialHeader setScrollableWhenRefreshing(boolean z) {
        this.mScrollableWhenRefreshing = z;
        return this;
    }
}
