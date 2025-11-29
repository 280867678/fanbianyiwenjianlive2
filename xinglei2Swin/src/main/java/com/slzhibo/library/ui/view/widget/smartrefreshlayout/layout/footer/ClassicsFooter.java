package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.footer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshFooter;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.ArrowDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalClassics;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.ProgressDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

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

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.footer.ClassicsFooter$1 */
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
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullUpToLoad;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Loading;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.LoadReleased;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.ReleaseToLoad;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.footer.ClassicsFooter.1.<clinit>():void");
        }
    }

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        this.mNoMoreData = false;
        View.inflate(context, R.layout.fq_srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        this.mArrowView = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        this.mProgressView = imageView2;
        this.mTitleText = (TextView) findViewById(R.id.srl_classics_title);
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.Common_ClassicsFooter);
        LayoutParams layoutParams = (LayoutParams) imageView.getLayoutParams();
        LayoutParams layoutParams2 = (LayoutParams) imageView2.getLayoutParams();
        layoutParams2.rightMargin = attributeSet.getDimensionPixelSize(R.styleable.Common_ClassicsFooter_fq_srlDrawableMarginRight, SmartUtil.dp2px(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableSize, layoutParams.width);
        layoutParams.height = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableSize, layoutParams.height);
        layoutParams2.width = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableSize, layoutParams2.height);
        this.mFinishDuration = attributeSet.getInt(R.styleable.Common_ClassicsFooter_fq_srlFinishDuration, this.mFinishDuration);
        this.mSpinnerStyle = SpinnerStyle.values[attributeSet.getInt(R.styleable.Common_ClassicsFooter_fq_srlClassicsSpinnerStyle, this.mSpinnerStyle.ordinal)];
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlDrawableArrow)) {
            this.mArrowView.setImageDrawable(attributeSet.getDrawable(R.styleable.Common_ClassicsFooter_fq_srlDrawableArrow));
        } else if (this.mArrowView.getDrawable() == null) {
            this.mArrowDrawable = new ArrowDrawable();
            this.mArrowDrawable.setColor(-10066330);
            this.mArrowView.setImageDrawable(this.mArrowDrawable);
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlDrawableProgress)) {
            this.mProgressView.setImageDrawable(attributeSet.getDrawable(R.styleable.Common_ClassicsFooter_fq_srlDrawableProgress));
        } else if (this.mProgressView.getDrawable() == null) {
            this.mProgressDrawable = new ProgressDrawable();
            this.mProgressDrawable.setColor(-10066330);
            this.mProgressView.setImageDrawable(this.mProgressDrawable);
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextSizeTitle)) {
            this.mTitleText.setTextSize(0, (float) attributeSet.getDimensionPixelSize(R.styleable.Common_ClassicsFooter_fq_srlTextSizeTitle, SmartUtil.dp2px(16.0f)));
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlPrimaryColor)) {
            super.setPrimaryColor(attributeSet.getColor(R.styleable.Common_ClassicsFooter_fq_srlPrimaryColor, 0));
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlAccentColor)) {
            super.setAccentColor(attributeSet.getColor(R.styleable.Common_ClassicsFooter_fq_srlAccentColor, 0));
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextPulling)) {
            this.mTextPulling = attributeSet.getString(R.styleable.Common_ClassicsFooter_fq_srlTextPulling);
        } else {
            str = REFRESH_FOOTER_PULLING;
            if (str != null) {
                this.mTextPulling = str;
            } else {
                this.mTextPulling = context.getString(R.string.fq_srl_footer_pulling);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextRelease)) {
            this.mTextRelease = attributeSet.getString(R.styleable.Common_ClassicsFooter_fq_srlTextRelease);
        } else {
            str = REFRESH_FOOTER_RELEASE;
            if (str != null) {
                this.mTextRelease = str;
            } else {
                this.mTextRelease = context.getString(R.string.fq_srl_footer_release);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextLoading)) {
            this.mTextLoading = attributeSet.getString(R.styleable.Common_ClassicsFooter_fq_srlTextLoading);
        } else {
            str = REFRESH_FOOTER_LOADING;
            if (str != null) {
                this.mTextLoading = str;
            } else {
                this.mTextLoading = context.getString(R.string.fq_srl_footer_loading);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextRefreshing)) {
            this.mTextRefreshing = attributeSet.getString(R.styleable.Common_ClassicsFooter_fq_srlTextRefreshing);
        } else {
            str = REFRESH_FOOTER_REFRESHING;
            if (str != null) {
                this.mTextRefreshing = str;
            } else {
                this.mTextRefreshing = context.getString(R.string.fq_srl_footer_refreshing);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextFinish)) {
            this.mTextFinish = attributeSet.getString(R.styleable.Common_ClassicsFooter_fq_srlTextFinish);
        } else {
            str = REFRESH_FOOTER_FINISH;
            if (str != null) {
                this.mTextFinish = str;
            } else {
                this.mTextFinish = context.getString(R.string.fq_srl_footer_finish);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextFailed)) {
            this.mTextFailed = attributeSet.getString(R.styleable.Common_ClassicsFooter_fq_srlTextFailed);
        } else {
            str = REFRESH_FOOTER_FAILED;
            if (str != null) {
                this.mTextFailed = str;
            } else {
                this.mTextFailed = context.getString(R.string.fq_srl_footer_failed);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextNothing)) {
            this.mTextNothing = attributeSet.getString(R.styleable.Common_ClassicsFooter_fq_srlTextNothing);
        } else {
            str = REFRESH_FOOTER_NOTHING;
            if (str != null) {
                this.mTextNothing = str;
            } else {
                this.mTextNothing = context.getString(R.string.fq_srl_footer_nothing);
            }
        }
        attributeSet.recycle();
        imageView2.animate().setInterpolator(null);
        this.mTitleText.setText(isInEditMode() != null ? this.mTextLoading : this.mTextPulling);
        if (isInEditMode() != null) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        super.onFinish(refreshLayout, z);
        if (this.mNoMoreData != null) {
            return null;
        }
        this.mTitleText.setText(z ? this.mTextFinish : this.mTextFailed);
        return this.mFinishDuration;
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
            switch (AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()]) {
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
