package com.seven.movie.commonres.widget.myrefresh;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.jess.arms.utils.DeviceUtils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class MySmartRefreshLayout extends LinearLayout {
    private MyPullFooterView mMyPullFooterView;
    private MyPullHeadView mMyPullHeadView;
    private NestedScrollView mNestedScrollView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private NestedScrollView.OnScrollChangeListener onScrollChangeListener;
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
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.MySmartRefreshLayout);
        this.resId = obtainStyledAttributes.getResourceId(C4053R.styleable.MySmartRefreshLayout_mrl_bg_resId, 0);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_smart_refresh, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        addView(inflate);
        this.mSmartRefreshLayout = (SmartRefreshLayout) inflate.findViewById(C4053R.C4058id.st_refresh);
        this.mNestedScrollView = (NestedScrollView) inflate.findViewById(C4053R.C4058id.nsv_scrollview);
        this.mMyPullFooterView = (MyPullFooterView) inflate.findViewById(C4053R.C4058id.mpf_foot);
        initRefresh();
        setImageViewResId(this.resId);
        this.mNestedScrollView.setNestedScrollingEnabled(false);
        this.mNestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.seven.movie.commonres.widget.myrefresh.-$$Lambda$MySmartRefreshLayout$aE69y8UM_GIStW5AifV7N0eGNNY
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                MySmartRefreshLayout.this.lambda$initView$0$MySmartRefreshLayout(nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$MySmartRefreshLayout(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        NestedScrollView.OnScrollChangeListener onScrollChangeListener = this.onScrollChangeListener;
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

    public void setNestedScrollViewListener(NestedScrollView.OnScrollChangeListener onScrollChangeListener) {
        this.onScrollChangeListener = onScrollChangeListener;
    }
}
