package com.scwang.smartrefresh.layout.api;

import android.support.annotation.FloatRange;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public interface RefreshLayout {
    RefreshLayout finishRefresh();

    ViewGroup getLayout();

    RefreshLayout resetNoMoreData();

    RefreshLayout setEnableAutoLoadMore(boolean z);

    RefreshLayout setEnableLoadMore(boolean z);

    RefreshLayout setEnableNestedScroll(boolean z);

    RefreshLayout setHeaderMaxDragRate(@FloatRange(from = 1.0d, to = 10.0d) float f);
}
