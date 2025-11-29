package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshKernel;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.util.DensityUtil;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.loading.LoadingView;
import pl.droidsonroids.gif.GifDrawable;

public class PullRefreshView extends LinearLayout implements RefreshHeader {
    private ImageView imageView;
    private LoadingView mLoadingView;

    @NonNull
    public View getView() {
        return this;
    }

    public boolean isSupportHorizontalDrag() {
        return false;
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        return 500;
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

    public PullRefreshView(Context context) {
        super(context);
        initView(context);
    }

    public PullRefreshView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    public PullRefreshView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    public void initView(Context context) {
        setGravity(17);
        context = LayoutInflater.from(context).inflate(R$layout.view_loading_top, null, false);
        this.mLoadingView = (LoadingView) context.findViewById(R$id.lv_loading);
        addView(context, DensityUtil.dp2px(40.0f), DensityUtil.dp2px(40.0f));
        setMinimumHeight(DensityUtil.dp2px(65.0f));
        this.mLoadingView.startLoading();
    }

    public void setImageView(int i) {
        Drawable gifDrawable;
        try {
            gifDrawable = new GifDrawable(getResources(), i);
        } catch (int i2) {
            i2.printStackTrace();
            gifDrawable = null;
        }
        this.imageView.setImageDrawable(gifDrawable);
    }

    public LoadingView getLoadingView() {
        return this.mLoadingView;
    }

    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        return SpinnerStyle.Translate;
    }
}
