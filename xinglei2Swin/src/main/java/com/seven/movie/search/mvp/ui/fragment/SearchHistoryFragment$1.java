package com.seven.movie.search.mvp.ui.fragment;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

class SearchHistoryFragment$1 extends LinearLayoutManager {
    final /* synthetic */ SearchHistoryFragment this$0;

    public boolean canScrollVertically() {
        return false;
    }

    SearchHistoryFragment$1(SearchHistoryFragment searchHistoryFragment, Context context) {
        this.this$0 = searchHistoryFragment;
        super(context);
    }
}
