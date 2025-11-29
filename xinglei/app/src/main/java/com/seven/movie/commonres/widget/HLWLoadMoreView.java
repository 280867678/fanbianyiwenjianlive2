package com.seven.movie.commonres.widget;

import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.loadmore.LoadMoreView;
import com.seven.movie.commonres.R;
import com.seven.movie.commonres.loading.LoadingView;

/* loaded from: classes10.dex */
public class HLWLoadMoreView extends LoadMoreView {
    @Override // com.chad.library.adapter.base.loadmore.LoadMoreView
    public void visibleLodingAnimation(BaseViewHolder baseViewHolder, boolean z) {
        super.visibleLodingAnimation(baseViewHolder, z);
        LoadingView loadingView = (LoadingView) baseViewHolder.getView(R.id.loading);
        if (z) {
            loadingView.startLoading();
        } else {
            loadingView.releaseLoading();
        }
    }

    @Override // com.chad.library.adapter.base.loadmore.LoadMoreView
    public int getLayoutId() {
        return R.layout.view_load_more;
    }

    @Override // com.chad.library.adapter.base.loadmore.LoadMoreView
    protected int getLoadingViewId() {
        return R.id.load_more_loading_view;
    }

    @Override // com.chad.library.adapter.base.loadmore.LoadMoreView
    protected int getLoadFailViewId() {
        return R.id.load_more_load_fail_view;
    }

    @Override // com.chad.library.adapter.base.loadmore.LoadMoreView
    protected int getLoadEndViewId() {
        return R.id.load_more_load_end_view;
    }
}
