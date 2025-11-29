package com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.api;

import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.ScrollBoundaryDecider */
public interface ScrollBoundaryDecider {
    boolean canLoadMore(View view);

    boolean canRefresh(View view);
}
