package com.seven.movie.search.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.search.mvp.contract.SearchHistoryContract.View;
import java.util.LinkedList;

class SearchHistoryPresenter$2 extends ResultHandleSubscriber<LinkedList<String>> {
    final /* synthetic */ SearchHistoryPresenter this$0;

    SearchHistoryPresenter$2(SearchHistoryPresenter searchHistoryPresenter, Context context) {
        this.this$0 = searchHistoryPresenter;
        super(context);
    }

    public void onSuccessHandler(LinkedList<String> linkedList) throws Exception {
        if (SearchHistoryPresenter.access$800(this.this$0) != null) {
            if (linkedList == null || linkedList.size() <= 0) {
                ((View) SearchHistoryPresenter.access$1100(this.this$0)).hideSearchData();
                SearchHistoryPresenter.access$1002(this.this$0, false);
            } else {
                ((View) SearchHistoryPresenter.access$900(this.this$0)).showSearchData(linkedList);
                SearchHistoryPresenter.access$1002(this.this$0, true);
            }
        }
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        if (SearchHistoryPresenter.access$1200(this.this$0) != null) {
            ((View) SearchHistoryPresenter.access$1300(this.this$0)).hideSearchData();
            SearchHistoryPresenter.access$1002(this.this$0, false);
        }
    }
}
