package com.seven.movie.commonres.utils;

import android.content.Context;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.seven.movie.commonres.widget.myrefresh.MyPullHeadView;

/* loaded from: classes10.dex */
public class PullHeadViewHelper {
    public void initPullHeadView(final SmartRefreshLayout smartRefreshLayout, Context context, int i) {
        MyPullHeadView myPullHeadView = new MyPullHeadView(context);
        myPullHeadView.setImageView(i);
        smartRefreshLayout.setRefreshHeader(myPullHeadView);
        smartRefreshLayout.setHeaderHeight(200.0f);
        smartRefreshLayout.setHeaderMaxDragRate(1.0f);
        smartRefreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.seven.movie.commonres.utils.-$$Lambda$PullHeadViewHelper$xmHGatdpfQdhSYN1h2IQX1z5P-k
            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                SmartRefreshLayout.this.finishRefresh();
            }
        });
    }

    public void initPullHeadView(final SmartRefreshLayout smartRefreshLayout, Context context, int i, int i2) {
        MyPullHeadView myPullHeadView = new MyPullHeadView(context);
        myPullHeadView.setImageView(i);
        smartRefreshLayout.setRefreshHeader(myPullHeadView);
        smartRefreshLayout.setHeaderHeight(i2);
        smartRefreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.seven.movie.commonres.utils.-$$Lambda$PullHeadViewHelper$hLfoS-Ln9BKoL14m6yNZkgcdowA
            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                SmartRefreshLayout.this.finishRefresh();
            }
        });
    }
}
