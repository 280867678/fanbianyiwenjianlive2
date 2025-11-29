package com.seven.movie.commonres.widget;

import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.loadmore.LoadMoreView;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.loading.LoadingView;

public class HLWLoadMoreView extends LoadMoreView {
    public void visibleLodingAnimation(BaseViewHolder baseViewHolder, boolean z) {
        super.visibleLodingAnimation(baseViewHolder, z);
        LoadingView loadingView = (LoadingView) baseViewHolder.getView(R$id.loading);
        if (z) {
            loadingView.startLoading();
        } else {
            loadingView.releaseLoading();
        }
    }

    public int getLayoutId() {
        return R$layout.view_load_more;
    }

    protected int getLoadingViewId() {
        return R$id.load_more_loading_view;
    }

    protected int getLoadFailViewId() {
        return R$id.load_more_load_fail_view;
    }

    protected int getLoadEndViewId() {
        return R$id.load_more_load_end_view;
    }
}
