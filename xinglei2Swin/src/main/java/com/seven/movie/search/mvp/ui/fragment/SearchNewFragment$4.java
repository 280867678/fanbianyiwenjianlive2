package com.seven.movie.search.mvp.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.search.mvp.model.HistoryUtils;
import com.seven.movie.search.mvp.presenter.SearchNewPresenter;
import org.simple.eventbus.EventBus;

class SearchNewFragment$4 implements BaseQuickAdapter$OnItemClickListener {
    final /* synthetic */ SearchNewFragment this$0;

    SearchNewFragment$4(SearchNewFragment searchNewFragment) {
        this.this$0 = searchNewFragment;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        baseQuickAdapter = StringUtils.emptyString((String) SearchNewFragment.access$600(this.this$0).getData().get(i));
        ((SearchNewPresenter) SearchNewFragment.access$700(this.this$0)).setSearchOnclick(1);
        this.this$0.mEtSearch.setText(baseQuickAdapter);
        ((SearchNewPresenter) SearchNewFragment.access$800(this.this$0)).showFragment(2, baseQuickAdapter);
        HistoryUtils.saveData(baseQuickAdapter);
        EventBus.getDefault().post(baseQuickAdapter, EventBusHub.SEARCH_RESULT);
    }
}
