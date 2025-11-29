package com.seven.movie.commonres.widget.myrefresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.NestedScrollView.OnScrollChangeListener;
import com.jess.arms.utils.DeviceUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;

public class MySmartRefreshLayout extends LinearLayout {
    private MyPullFooterView mMyPullFooterView;
    private MyPullHeadView mMyPullHeadView;
    private NestedScrollView mNestedScrollView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private OnScrollChangeListener onScrollChangeListener;
    private int resId;

    public MySmartRefreshLayout(Context context) {
        this(context, null);
    }

    public MySmartRefreshLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MySmartRefreshLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.MySmartRefreshLayout);
        this.resId = attributeSet.getResourceId(R$styleable.MySmartRefreshLayout_mrl_bg_resId, 0);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.widget_smart_refresh, null, false);
        attributeSet.setLayoutParams(new LayoutParams(-1, -2));
        addView(attributeSet);
        this.mSmartRefreshLayout = (SmartRefreshLayout) attributeSet.findViewById(R$id.st_refresh);
        this.mNestedScrollView = (NestedScrollView) attributeSet.findViewById(R$id.nsv_scrollview);
        this.mMyPullFooterView = (MyPullFooterView) attributeSet.findViewById(R$id.mpf_foot);
        initRefresh();
        setImageViewResId(this.resId);
        this.mNestedScrollView.setNestedScrollingEnabled(false);
        this.mNestedScrollView.setOnScrollChangeListener(new -$$Lambda$MySmartRefreshLayout$aE69y8UM_GIStW5AifV7N0eGNNY());
    }

    public /* synthetic */ void lambda$initView$0$MySmartRefreshLayout(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        OnScrollChangeListener onScrollChangeListener = this.onScrollChangeListener;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.onScrollChange(nestedScrollView, i, i2, i3, i4);
        }
    }

    public void initRefresh() {
        this.mMyPullHeadView = new MyPullHeadView(getContext());
        this.mSmartRefreshLayout.setRefreshHeader(this.mMyPullHeadView);
        this.mSmartRefreshLayout.setHeaderHeight(DeviceUtils.dpToPixel(getContext(), 160.0f));
    }

    public void setImageViewResId(int i) {
        this.mMyPullHeadView.setImageView(i);
    }

    public void setNestedScrollViewListener(OnScrollChangeListener onScrollChangeListener) {
        this.onScrollChangeListener = onScrollChangeListener;
    }
}
