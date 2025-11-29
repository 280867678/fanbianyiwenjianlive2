package com.seven.movie.commonres.utils;

import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PullHeadViewHelper$hLfoS-Ln9BKoL14m6yNZkgcdowA implements OnRefreshListener {
    private final /* synthetic */ SmartRefreshLayout f$0;

    public /* synthetic */ -$$Lambda$PullHeadViewHelper$hLfoS-Ln9BKoL14m6yNZkgcdowA(SmartRefreshLayout smartRefreshLayout) {
        this.f$0 = smartRefreshLayout;
    }

    public final void onRefresh(RefreshLayout refreshLayout) {
        this.f$0.finishRefresh();
    }
}
