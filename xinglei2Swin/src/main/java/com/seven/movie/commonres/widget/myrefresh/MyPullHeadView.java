package com.seven.movie.commonres.widget.myrefresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshKernel;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.util.DensityUtil;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$styleable;

public class MyPullHeadView extends LinearLayout implements RefreshHeader {
    private ImageView imageView;
    private int resId;

    @NonNull
    public View getView() {
        return this;
    }

    public boolean isSupportHorizontalDrag() {
        return false;
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return 0;
    }

    public void onHorizontalDrag(float f, int i, int i2) {
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
    }

    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
    }

    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
    }

    public void setPrimaryColors(int... iArr) {
    }

    public MyPullHeadView(Context context) {
        this(context, null);
    }

    public MyPullHeadView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyPullHeadView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.MyPullHeadView);
        this.resId = attributeSet.getResourceId(R$styleable.MyPullHeadView_mhv_bg_resId, 0);
        attributeSet.recycle();
        this.imageView = new ImageView(getContext());
        this.imageView.setLayoutParams(new LayoutParams(-1, -2));
        addView(this.imageView);
        setImageView(this.resId);
        setMinimumHeight(DensityUtil.dp2px(100.0f));
    }

    public void setImageView(int i) {
        if (i == 0) {
            this.imageView.setBackgroundColor(ContextCompat.getColor(getContext(), R$color.public_white));
        } else {
            this.imageView.setBackgroundResource(i);
        }
    }

    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        return SpinnerStyle.Translate;
    }
}
