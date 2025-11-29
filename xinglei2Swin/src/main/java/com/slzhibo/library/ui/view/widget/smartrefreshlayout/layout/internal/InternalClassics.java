package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public abstract class InternalClassics<T extends InternalClassics> extends InternalAbstract implements RefreshInternal {
    public static final int ID_IMAGE_ARROW = R.id.srl_classics_arrow;
    public static final int ID_IMAGE_PROGRESS = R.id.srl_classics_progress;
    public static final int ID_TEXT_TITLE = R.id.srl_classics_title;
    protected PaintDrawable mArrowDrawable;
    protected ImageView mArrowView;
    protected int mBackgroundColor;
    protected int mFinishDuration = 500;
    protected int mMinHeightOfContent = null;
    protected int mPaddingBottom = 20;
    protected int mPaddingTop = 20;
    protected PaintDrawable mProgressDrawable;
    protected ImageView mProgressView;
    protected RefreshKernel mRefreshKernel;
    protected boolean mSetAccentColor;
    protected boolean mSetPrimaryColor;
    protected TextView mTitleText;

    protected T self() {
        return this;
    }

    public InternalClassics(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    protected void onMeasure(int i, int i2) {
        int i3 = 0;
        if (this.mMinHeightOfContent == 0) {
            this.mPaddingTop = getPaddingTop();
            this.mPaddingBottom = getPaddingBottom();
            if (this.mPaddingTop == 0 || this.mPaddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i4 = this.mPaddingTop;
                if (i4 == 0) {
                    i4 = SmartUtil.dp2px(20.0f);
                }
                this.mPaddingTop = i4;
                i4 = this.mPaddingBottom;
                if (i4 == 0) {
                    i4 = SmartUtil.dp2px(20.0f);
                }
                this.mPaddingBottom = i4;
                setPadding(paddingLeft, this.mPaddingTop, paddingRight, this.mPaddingBottom);
            }
            setClipToPadding(false);
        }
        if (MeasureSpec.getMode(i2) == 1073741824) {
            paddingLeft = MeasureSpec.getSize(i2);
            paddingRight = this.mMinHeightOfContent;
            if (paddingLeft < paddingRight) {
                paddingLeft = (paddingLeft - paddingRight) / 2;
                setPadding(getPaddingLeft(), paddingLeft, getPaddingRight(), paddingLeft);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.mPaddingTop, getPaddingRight(), this.mPaddingBottom);
        }
        super.onMeasure(i, i2);
        if (this.mMinHeightOfContent == 0) {
            while (i3 < getChildCount()) {
                i = getChildAt(i3).getMeasuredHeight();
                if (this.mMinHeightOfContent < i) {
                    this.mMinHeightOfContent = i;
                }
                i3++;
            }
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (VERSION.SDK_INT >= 14) {
            View view = this.mArrowView;
            View view2 = this.mProgressView;
            view.animate().cancel();
            view2.animate().cancel();
        }
        Drawable drawable = this.mProgressView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mRefreshKernel = refreshKernel;
        this.mRefreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
    }

    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        refreshLayout = this.mProgressView;
        if (refreshLayout.getVisibility() != 0) {
            refreshLayout.setVisibility(0);
            i = this.mProgressView.getDrawable();
            if ((i instanceof Animatable) != 0) {
                ((Animatable) i).start();
            } else {
                refreshLayout.animate().rotation(1192009728).setDuration(100000);
            }
        }
    }

    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        onStartAnimator(refreshLayout, i, i2);
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        refreshLayout = this.mProgressView;
        z = refreshLayout.getDrawable();
        if (z instanceof Animatable) {
            Animatable animatable = (Animatable) z;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            refreshLayout.animate().rotation(0.0f).setDuration(0);
        }
        refreshLayout.setVisibility(true);
        return this.mFinishDuration;
    }

    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!((getBackground() instanceof BitmapDrawable) || this.mSetPrimaryColor)) {
                setPrimaryColor(iArr[0]);
                this.mSetPrimaryColor = false;
            }
            if (!this.mSetAccentColor) {
                if (iArr.length > 1) {
                    setAccentColor(iArr[1]);
                } else {
                    int i = -1;
                    if (iArr[0] == -1) {
                        i = -10066330;
                    }
                    setAccentColor(i);
                }
                this.mSetAccentColor = false;
            }
        }
    }

    public T setProgressDrawable(Drawable drawable) {
        this.mProgressDrawable = null;
        this.mProgressView.setImageDrawable(drawable);
        return self();
    }

    public T setProgressResource(@DrawableRes int i) {
        this.mProgressDrawable = null;
        this.mProgressView.setImageResource(i);
        return self();
    }

    public T setArrowDrawable(Drawable drawable) {
        this.mArrowDrawable = null;
        this.mArrowView.setImageDrawable(drawable);
        return self();
    }

    public T setArrowResource(@DrawableRes int i) {
        this.mArrowDrawable = null;
        this.mArrowView.setImageResource(i);
        return self();
    }

    public T setSpinnerStyle(SpinnerStyle spinnerStyle) {
        this.mSpinnerStyle = spinnerStyle;
        return self();
    }

    public T setPrimaryColor(@ColorInt int i) {
        this.mSetPrimaryColor = true;
        this.mBackgroundColor = i;
        RefreshKernel refreshKernel = this.mRefreshKernel;
        if (refreshKernel != null) {
            refreshKernel.requestDrawBackgroundFor(this, i);
        }
        return self();
    }

    public T setAccentColor(@ColorInt int i) {
        this.mSetAccentColor = true;
        this.mTitleText.setTextColor(i);
        PaintDrawable paintDrawable = this.mArrowDrawable;
        if (paintDrawable != null) {
            paintDrawable.setColor(i);
            this.mArrowView.invalidateDrawable(this.mArrowDrawable);
        }
        paintDrawable = this.mProgressDrawable;
        if (paintDrawable != null) {
            paintDrawable.setColor(i);
            this.mProgressView.invalidateDrawable(this.mProgressDrawable);
        }
        return self();
    }

    public T setPrimaryColorId(@ColorRes int i) {
        setPrimaryColor(ContextCompat.getColor(getContext(), i));
        return self();
    }

    public T setAccentColorId(@ColorRes int i) {
        setAccentColor(ContextCompat.getColor(getContext(), i));
        return self();
    }

    public T setFinishDuration(int i) {
        this.mFinishDuration = i;
        return self();
    }

    public T setTextSizeTitle(float f) {
        this.mTitleText.setTextSize(f);
        f = this.mRefreshKernel;
        if (f != null) {
            f.requestRemeasureHeightFor(this);
        }
        return self();
    }

    public T setDrawableMarginRight(float f) {
        View view = this.mArrowView;
        View view2 = this.mProgressView;
        MarginLayoutParams marginLayoutParams = (MarginLayoutParams) view.getLayoutParams();
        MarginLayoutParams marginLayoutParams2 = (MarginLayoutParams) view2.getLayoutParams();
        f = SmartUtil.dp2px(f);
        marginLayoutParams2.rightMargin = f;
        marginLayoutParams.rightMargin = f;
        view.setLayoutParams(marginLayoutParams);
        view2.setLayoutParams(marginLayoutParams2);
        return self();
    }

    public T setDrawableSize(float f) {
        View view = this.mArrowView;
        View view2 = this.mProgressView;
        LayoutParams layoutParams = view.getLayoutParams();
        LayoutParams layoutParams2 = view2.getLayoutParams();
        int dp2px = SmartUtil.dp2px(f);
        layoutParams2.width = dp2px;
        layoutParams.width = dp2px;
        f = SmartUtil.dp2px(f);
        layoutParams2.height = f;
        layoutParams.height = f;
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
        return self();
    }

    public T setDrawableArrowSize(float f) {
        View view = this.mArrowView;
        LayoutParams layoutParams = view.getLayoutParams();
        f = SmartUtil.dp2px(f);
        layoutParams.width = f;
        layoutParams.height = f;
        view.setLayoutParams(layoutParams);
        return self();
    }

    public T setDrawableProgressSize(float f) {
        View view = this.mProgressView;
        LayoutParams layoutParams = view.getLayoutParams();
        f = SmartUtil.dp2px(f);
        layoutParams.width = f;
        layoutParams.height = f;
        view.setLayoutParams(layoutParams);
        return self();
    }
}
