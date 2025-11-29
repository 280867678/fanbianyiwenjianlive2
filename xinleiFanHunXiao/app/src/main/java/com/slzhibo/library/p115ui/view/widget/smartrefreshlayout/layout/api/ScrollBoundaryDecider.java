package com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api;

import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.ScrollBoundaryDecider */
/* loaded from: classes11.dex */
public interface ScrollBoundaryDecider {
    boolean canLoadMore(View view);

    boolean canRefresh(View view);
}
