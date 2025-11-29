package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.ArrowDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalClassics;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.ProgressDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ClassicsHeader extends InternalClassics<ClassicsHeader> implements RefreshHeader {
    public static final int ID_TEXT_UPDATE = R.id.srl_classics_update;
    public static String REFRESH_HEADER_FAILED;
    public static String REFRESH_HEADER_FINISH;
    public static String REFRESH_HEADER_LOADING;
    public static String REFRESH_HEADER_PULLING;
    public static String REFRESH_HEADER_REFRESHING;
    public static String REFRESH_HEADER_RELEASE;
    public static String REFRESH_HEADER_SECONDARY;
    public static String REFRESH_HEADER_UPDATE;
    protected String KEY_LAST_UPDATE_TIME;
    protected boolean mEnableLastTime;
    protected Date mLastTime;
    protected DateFormat mLastUpdateFormat;
    protected TextView mLastUpdateText;
    protected SharedPreferences mShared;
    protected String mTextFailed;
    protected String mTextFinish;
    protected String mTextLoading;
    protected String mTextPulling;
    protected String mTextRefreshing;
    protected String mTextRelease;
    protected String mTextSecondary;
    protected String mTextUpdate;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.ClassicsHeader$1 */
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
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.RefreshReleased;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.ReleaseToRefresh;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.ReleaseToTwoLevel;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Loading;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.ClassicsHeader.1.<clinit>():void");
        }
    }

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        this.KEY_LAST_UPDATE_TIME = "LAST_UPDATE_TIME";
        this.mEnableLastTime = true;
        View.inflate(context, R.layout.fq_srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        this.mArrowView = imageView;
        TextView textView = (TextView) findViewById(R.id.srl_classics_update);
        this.mLastUpdateText = textView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        this.mProgressView = imageView2;
        this.mTitleText = (TextView) findViewById(R.id.srl_classics_title);
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.Common_ClassicsHeader);
        LayoutParams layoutParams = (LayoutParams) imageView.getLayoutParams();
        LayoutParams layoutParams2 = (LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = attributeSet.getDimensionPixelSize(R.styleable.Common_ClassicsHeader_fq_srlTextTimeMarginTop, SmartUtil.dp2px(0.0f));
        layoutParams2.rightMargin = attributeSet.getDimensionPixelSize(R.styleable.Common_ClassicsFooter_fq_srlDrawableMarginRight, SmartUtil.dp2px(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsHeader_fq_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsHeader_fq_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsHeader_fq_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsHeader_fq_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsHeader_fq_srlDrawableSize, layoutParams.width);
        layoutParams.height = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsHeader_fq_srlDrawableSize, layoutParams.height);
        layoutParams2.width = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsHeader_fq_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = attributeSet.getLayoutDimension(R.styleable.Common_ClassicsHeader_fq_srlDrawableSize, layoutParams2.height);
        this.mFinishDuration = attributeSet.getInt(R.styleable.Common_ClassicsHeader_fq_srlFinishDuration, this.mFinishDuration);
        this.mEnableLastTime = attributeSet.getBoolean(R.styleable.Common_ClassicsHeader_fq_srlEnableLastTime, this.mEnableLastTime);
        this.mSpinnerStyle = SpinnerStyle.values[attributeSet.getInt(R.styleable.Common_ClassicsHeader_fq_srlClassicsSpinnerStyle, this.mSpinnerStyle.ordinal)];
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlDrawableArrow)) {
            this.mArrowView.setImageDrawable(attributeSet.getDrawable(R.styleable.Common_ClassicsHeader_fq_srlDrawableArrow));
        } else if (this.mArrowView.getDrawable() == null) {
            this.mArrowDrawable = new ArrowDrawable();
            this.mArrowDrawable.setColor(-10066330);
            this.mArrowView.setImageDrawable(this.mArrowDrawable);
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlDrawableProgress)) {
            this.mProgressView.setImageDrawable(attributeSet.getDrawable(R.styleable.Common_ClassicsHeader_fq_srlDrawableProgress));
        } else if (this.mProgressView.getDrawable() == null) {
            this.mProgressDrawable = new ProgressDrawable();
            this.mProgressDrawable.setColor(-10066330);
            this.mProgressView.setImageDrawable(this.mProgressDrawable);
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextSizeTitle)) {
            this.mTitleText.setTextSize(0, (float) attributeSet.getDimensionPixelSize(R.styleable.Common_ClassicsHeader_fq_srlTextSizeTitle, SmartUtil.dp2px(16.0f)));
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextSizeTime)) {
            this.mLastUpdateText.setTextSize(0, (float) attributeSet.getDimensionPixelSize(R.styleable.Common_ClassicsHeader_fq_srlTextSizeTime, SmartUtil.dp2px(12.0f)));
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlPrimaryColor)) {
            super.setPrimaryColor(attributeSet.getColor(R.styleable.Common_ClassicsHeader_fq_srlPrimaryColor, 0));
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlAccentColor)) {
            setAccentColor(attributeSet.getColor(R.styleable.Common_ClassicsHeader_fq_srlAccentColor, 0));
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextPulling)) {
            this.mTextPulling = attributeSet.getString(R.styleable.Common_ClassicsHeader_fq_srlTextPulling);
        } else {
            str = REFRESH_HEADER_PULLING;
            if (str != null) {
                this.mTextPulling = str;
            } else {
                this.mTextPulling = context.getString(R.string.fq_srl_header_pulling);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextLoading)) {
            this.mTextLoading = attributeSet.getString(R.styleable.Common_ClassicsHeader_fq_srlTextLoading);
        } else {
            str = REFRESH_HEADER_LOADING;
            if (str != null) {
                this.mTextLoading = str;
            } else {
                this.mTextLoading = context.getString(R.string.fq_srl_header_loading);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextRelease)) {
            this.mTextRelease = attributeSet.getString(R.styleable.Common_ClassicsHeader_fq_srlTextRelease);
        } else {
            str = REFRESH_HEADER_RELEASE;
            if (str != null) {
                this.mTextRelease = str;
            } else {
                this.mTextRelease = context.getString(R.string.fq_srl_header_release);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextFinish)) {
            this.mTextFinish = attributeSet.getString(R.styleable.Common_ClassicsHeader_fq_srlTextFinish);
        } else {
            str = REFRESH_HEADER_FINISH;
            if (str != null) {
                this.mTextFinish = str;
            } else {
                this.mTextFinish = context.getString(R.string.fq_srl_header_finish);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextFailed)) {
            this.mTextFailed = attributeSet.getString(R.styleable.Common_ClassicsHeader_fq_srlTextFailed);
        } else {
            str = REFRESH_HEADER_FAILED;
            if (str != null) {
                this.mTextFailed = str;
            } else {
                this.mTextFailed = context.getString(R.string.fq_srl_header_failed);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextSecondary)) {
            this.mTextSecondary = attributeSet.getString(R.styleable.Common_ClassicsHeader_fq_srlTextSecondary);
        } else {
            str = REFRESH_HEADER_SECONDARY;
            if (str != null) {
                this.mTextSecondary = str;
            } else {
                this.mTextSecondary = context.getString(R.string.fq_srl_header_secondary);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextRefreshing)) {
            this.mTextRefreshing = attributeSet.getString(R.styleable.Common_ClassicsHeader_fq_srlTextRefreshing);
        } else {
            str = REFRESH_HEADER_REFRESHING;
            if (str != null) {
                this.mTextRefreshing = str;
            } else {
                this.mTextRefreshing = context.getString(R.string.fq_srl_header_refreshing);
            }
        }
        if (attributeSet.hasValue(R.styleable.Common_ClassicsHeader_fq_srlTextUpdate)) {
            this.mTextUpdate = attributeSet.getString(R.styleable.Common_ClassicsHeader_fq_srlTextUpdate);
        } else {
            str = REFRESH_HEADER_UPDATE;
            if (str != null) {
                this.mTextUpdate = str;
            } else {
                this.mTextUpdate = context.getString(R.string.fq_srl_header_update);
            }
        }
        this.mLastUpdateFormat = new SimpleDateFormat(this.mTextUpdate, Locale.getDefault());
        attributeSet.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.mEnableLastTime != null ? null : 8);
        this.mTitleText.setText(isInEditMode() ? this.mTextRefreshing : this.mTextPulling);
        if (isInEditMode() != null) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) != null) {
                attributeSet = ((FragmentActivity) context).getSupportFragmentManager();
                if (attributeSet != null && attributeSet.getFragments().size() > null) {
                    setLastUpdateTime(new Date());
                    return;
                }
            }
        } catch (AttributeSet attributeSet2) {
            attributeSet2.printStackTrace();
        }
        attributeSet2 = new StringBuilder();
        attributeSet2.append(this.KEY_LAST_UPDATE_TIME);
        attributeSet2.append(context.getClass().getName());
        this.KEY_LAST_UPDATE_TIME = attributeSet2.toString();
        this.mShared = context.getSharedPreferences("ClassicsHeader", 0);
        setLastUpdateTime(new Date(this.mShared.getLong(this.KEY_LAST_UPDATE_TIME, System.currentTimeMillis())));
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (z) {
            this.mTitleText.setText(this.mTextFinish);
            if (this.mLastTime != null) {
                setLastUpdateTime(new Date());
            }
        } else {
            this.mTitleText.setText(this.mTextFailed);
        }
        return super.onFinish(refreshLayout, z);
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        refreshLayout = this.mArrowView;
        refreshState = this.mLastUpdateText;
        int i = 8;
        switch (AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()]) {
            case 1:
                if (this.mEnableLastTime != null) {
                    i = 0;
                }
                refreshState.setVisibility(i);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.mTitleText.setText(this.mTextRefreshing);
                refreshLayout.setVisibility(8);
                return;
            case 5:
                this.mTitleText.setText(this.mTextRelease);
                refreshLayout.animate().rotation(180.0f);
                return;
            case 6:
                this.mTitleText.setText(this.mTextSecondary);
                refreshLayout.animate().rotation(0.0f);
                return;
            case 7:
                refreshLayout.setVisibility(8);
                if (this.mEnableLastTime != null) {
                    i = 4;
                }
                refreshState.setVisibility(i);
                this.mTitleText.setText(this.mTextLoading);
                return;
            default:
                return;
        }
        this.mTitleText.setText(this.mTextPulling);
        refreshLayout.setVisibility(0);
        refreshLayout.animate().rotation(0.0f);
    }

    public ClassicsHeader setLastUpdateTime(Date date) {
        this.mLastTime = date;
        this.mLastUpdateText.setText(this.mLastUpdateFormat.format(date));
        if (!(this.mShared == null || isInEditMode())) {
            this.mShared.edit().putLong(this.KEY_LAST_UPDATE_TIME, date.getTime()).apply();
        }
        return this;
    }

    public ClassicsHeader setTimeFormat(DateFormat dateFormat) {
        this.mLastUpdateFormat = dateFormat;
        dateFormat = this.mLastTime;
        if (dateFormat != null) {
            this.mLastUpdateText.setText(this.mLastUpdateFormat.format(dateFormat));
        }
        return this;
    }

    public ClassicsHeader setLastUpdateText(CharSequence charSequence) {
        this.mLastTime = null;
        this.mLastUpdateText.setText(charSequence);
        return this;
    }

    public ClassicsHeader setAccentColor(@ColorInt int i) {
        this.mLastUpdateText.setTextColor((16777215 & i) | -872415232);
        return (ClassicsHeader) super.setAccentColor(i);
    }

    public ClassicsHeader setEnableLastTime(boolean z) {
        View view = this.mLastUpdateText;
        this.mEnableLastTime = z;
        view.setVisibility(z ? false : true);
        z = this.mRefreshKernel;
        if (z) {
            z.requestRemeasureHeightFor(this);
        }
        return this;
    }

    public ClassicsHeader setTextSizeTime(float f) {
        this.mLastUpdateText.setTextSize(f);
        f = this.mRefreshKernel;
        if (f != null) {
            f.requestRemeasureHeightFor(this);
        }
        return this;
    }

    public ClassicsHeader setTextTimeMarginTop(float f) {
        View view = this.mLastUpdateText;
        MarginLayoutParams marginLayoutParams = (MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = SmartUtil.dp2px(f);
        view.setLayoutParams(marginLayoutParams);
        return this;
    }
}
