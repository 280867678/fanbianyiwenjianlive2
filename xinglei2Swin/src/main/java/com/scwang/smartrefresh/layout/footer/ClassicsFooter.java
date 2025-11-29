package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.R;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.ArrowDrawable;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.internal.ProgressDrawable;
import com.scwang.smartrefresh.layout.util.DensityUtil;

public class ClassicsFooter extends InternalClassics<ClassicsFooter> implements RefreshFooter {
    public static String REFRESH_FOOTER_FAILED;
    public static String REFRESH_FOOTER_FINISH;
    public static String REFRESH_FOOTER_LOADING;
    public static String REFRESH_FOOTER_NOTHING;
    public static String REFRESH_FOOTER_PULLING;
    public static String REFRESH_FOOTER_REFRESHING;
    public static String REFRESH_FOOTER_RELEASE;
    protected boolean mNoMoreData;
    protected String mTextFailed;
    protected String mTextFinish;
    protected String mTextLoading;
    protected String mTextNothing;
    protected String mTextPulling;
    protected String mTextRefreshing;
    protected String mTextRelease;

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mNoMoreData = false;
        View.inflate(context, R.layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        this.mArrowView = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        this.mProgressView = imageView2;
        DensityUtil densityUtil = new DensityUtil();
        this.mTitleText = (TextView) findViewById(R.id.srl_classics_title);
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.ClassicsFooter);
        LayoutParams layoutParams = (LayoutParams) imageView.getLayoutParams();
        LayoutParams layoutParams2 = (LayoutParams) imageView2.getLayoutParams();
        layoutParams2.rightMargin = attributeSet.getDimensionPixelSize(R.styleable.ClassicsFooter_srlDrawableMarginRight, densityUtil.dip2px(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = attributeSet.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = attributeSet.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = attributeSet.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = attributeSet.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = attributeSet.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = attributeSet.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = attributeSet.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = attributeSet.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.mFinishDuration = attributeSet.getInt(R.styleable.ClassicsFooter_srlFinishDuration, this.mFinishDuration);
        this.mSpinnerStyle = SpinnerStyle.values()[attributeSet.getInt(R.styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.mSpinnerStyle.ordinal())];
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlDrawableArrow)) {
            this.mArrowView.setImageDrawable(attributeSet.getDrawable(R.styleable.ClassicsFooter_srlDrawableArrow));
        } else if (this.mArrowView.getDrawable() == null) {
            this.mArrowDrawable = new ArrowDrawable();
            this.mArrowDrawable.setColor(-10066330);
            this.mArrowView.setImageDrawable(this.mArrowDrawable);
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlDrawableProgress)) {
            this.mProgressView.setImageDrawable(attributeSet.getDrawable(R.styleable.ClassicsFooter_srlDrawableProgress));
        } else if (this.mProgressView.getDrawable() == null) {
            this.mProgressDrawable = new ProgressDrawable();
            this.mProgressDrawable.setColor(-10066330);
            this.mProgressView.setImageDrawable(this.mProgressDrawable);
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.mTitleText.setTextSize(0, (float) attributeSet.getDimensionPixelSize(R.styleable.ClassicsFooter_srlTextSizeTitle, DensityUtil.dp2px(16.0f)));
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlPrimaryColor)) {
            super.setPrimaryColor(attributeSet.getColor(R.styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlAccentColor)) {
            super.setAccentColor(attributeSet.getColor(R.styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlTextPulling) != 0) {
            this.mTextPulling = attributeSet.getString(R.styleable.ClassicsFooter_srlTextPulling);
        } else {
            i = REFRESH_FOOTER_PULLING;
            if (i != 0) {
                this.mTextPulling = i;
            } else {
                this.mTextPulling = context.getString(R.string.srl_footer_pulling);
            }
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlTextRelease) != 0) {
            this.mTextRelease = attributeSet.getString(R.styleable.ClassicsFooter_srlTextRelease);
        } else {
            i = REFRESH_FOOTER_RELEASE;
            if (i != 0) {
                this.mTextRelease = i;
            } else {
                this.mTextRelease = context.getString(R.string.srl_footer_release);
            }
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlTextLoading) != 0) {
            this.mTextLoading = attributeSet.getString(R.styleable.ClassicsFooter_srlTextLoading);
        } else {
            i = REFRESH_FOOTER_LOADING;
            if (i != 0) {
                this.mTextLoading = i;
            } else {
                this.mTextLoading = context.getString(R.string.srl_footer_loading);
            }
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlTextRefreshing) != 0) {
            this.mTextRefreshing = attributeSet.getString(R.styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            i = REFRESH_FOOTER_REFRESHING;
            if (i != 0) {
                this.mTextRefreshing = i;
            } else {
                this.mTextRefreshing = context.getString(R.string.srl_footer_refreshing);
            }
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlTextFinish) != 0) {
            this.mTextFinish = attributeSet.getString(R.styleable.ClassicsFooter_srlTextFinish);
        } else {
            i = REFRESH_FOOTER_FINISH;
            if (i != 0) {
                this.mTextFinish = i;
            } else {
                this.mTextFinish = context.getString(R.string.srl_footer_finish);
            }
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlTextFailed) != 0) {
            this.mTextFailed = attributeSet.getString(R.styleable.ClassicsFooter_srlTextFailed);
        } else {
            i = REFRESH_FOOTER_FAILED;
            if (i != 0) {
                this.mTextFailed = i;
            } else {
                this.mTextFailed = context.getString(R.string.srl_footer_failed);
            }
        }
        if (attributeSet.hasValue(R.styleable.ClassicsFooter_srlTextNothing) != 0) {
            this.mTextNothing = attributeSet.getString(R.styleable.ClassicsFooter_srlTextNothing);
        } else {
            i = REFRESH_FOOTER_NOTHING;
            if (i != 0) {
                this.mTextNothing = i;
            } else {
                this.mTextNothing = context.getString(R.string.srl_footer_nothing);
            }
        }
        attributeSet.recycle();
        imageView2.animate().setInterpolator(new LinearInterpolator());
        this.mTitleText.setText(isInEditMode() != null ? this.mTextLoading : this.mTextPulling);
        if (isInEditMode() != null) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        if (!this.mNoMoreData) {
            super.onStartAnimator(refreshLayout, i, i2);
        }
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (this.mNoMoreData) {
            return null;
        }
        this.mTitleText.setText(z ? this.mTextFinish : this.mTextFailed);
        return super.onFinish(refreshLayout, z);
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.mSpinnerStyle == SpinnerStyle.FixedBehind) {
            super.setPrimaryColors(iArr);
        }
    }

    public boolean setNoMoreData(boolean z) {
        if (this.mNoMoreData != z) {
            this.mNoMoreData = z;
            View view = this.mArrowView;
            if (z) {
                this.mTitleText.setText(this.mTextNothing);
                view.setVisibility(true);
            } else {
                this.mTitleText.setText(this.mTextPulling);
                view.setVisibility(false);
            }
        }
        return true;
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        refreshLayout = this.mArrowView;
        if (this.mNoMoreData == null) {
            switch (ClassicsFooter$1.$SwitchMap$com$scwang$smartrefresh$layout$constant$RefreshState[refreshState2.ordinal()]) {
                case 1:
                    refreshLayout.setVisibility(null);
                    break;
                case 2:
                    break;
                case 3:
                case 4:
                    refreshLayout.setVisibility(8);
                    this.mTitleText.setText(this.mTextLoading);
                    return;
                case 5:
                    this.mTitleText.setText(this.mTextRelease);
                    refreshLayout.animate().rotation(null);
                    return;
                case 6:
                    this.mTitleText.setText(this.mTextRefreshing);
                    refreshLayout.setVisibility(8);
                    return;
                default:
                    return;
            }
            this.mTitleText.setText(this.mTextPulling);
            refreshLayout.animate().rotation(180.0f);
        }
    }
}
