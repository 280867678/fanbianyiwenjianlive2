package com.slzhibo.library.utils.adapter.loadmore;

import com.slzhibo.library.R;

public final class SimpleLoadMoreView extends LoadMoreView {
    public int getLayoutId() {
        return R.layout.fq_brvah_quick_view_load_more;
    }

    protected int getLoadingViewId() {
        return R.id.load_more_loading_view;
    }

    protected int getLoadFailViewId() {
        return R.id.load_more_load_fail_view;
    }

    protected int getLoadEndViewId() {
        return R.id.load_more_load_end_view;
    }
}
