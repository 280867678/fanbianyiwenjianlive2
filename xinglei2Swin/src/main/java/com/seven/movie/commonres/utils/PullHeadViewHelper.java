package com.seven.movie.commonres.utils;

import android.content.Context;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.seven.movie.commonres.widget.myrefresh.MyPullHeadView;

public class PullHeadViewHelper {
    public void initPullHeadView(SmartRefreshLayout smartRefreshLayout, Context context, int i) {
        RefreshHeader myPullHeadView = new MyPullHeadView(context);
        myPullHeadView.setImageView(i);
        smartRefreshLayout.setRefreshHeader(myPullHeadView);
        smartRefreshLayout.setHeaderHeight(200.0f);
        smartRefreshLayout.setHeaderMaxDragRate(1.0f);
        smartRefreshLayout.setOnRefreshListener(new -$$Lambda$PullHeadViewHelper$xmHGatdpfQdhSYN1h2IQX1z5P-k(smartRefreshLayout));
    }

    public void initPullHeadView(SmartRefreshLayout smartRefreshLayout, Context context, int i, int i2) {
        RefreshHeader myPullHeadView = new MyPullHeadView(context);
        myPullHeadView.setImageView(i);
        smartRefreshLayout.setRefreshHeader(myPullHeadView);
        smartRefreshLayout.setHeaderHeight((float) i2);
        smartRefreshLayout.setOnRefreshListener(new -$$Lambda$PullHeadViewHelper$hLfoS-Ln9BKoL14m6yNZkgcdowA(smartRefreshLayout));
    }
}
