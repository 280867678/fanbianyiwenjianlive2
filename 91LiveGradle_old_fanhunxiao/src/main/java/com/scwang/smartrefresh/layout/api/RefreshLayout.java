package com.scwang.smartrefresh.layout.api;

import android.support.annotation.FloatRange;
import android.view.ViewGroup;

public interface RefreshLayout {
    ViewGroup getLayout();

    RefreshLayout setEnableAutoLoadMore(boolean z);

    RefreshLayout setEnableLoadMore(boolean z);

    RefreshLayout setEnableNestedScroll(boolean z);

    RefreshLayout setHeaderMaxDragRate(@FloatRange(from = 1.0d, mo94to = 10.0d) float f);
}
