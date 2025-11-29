package com.seven.movie.search.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;

class SearchNewPresenter$1 implements NetModelCallback<String> {
    final /* synthetic */ SearchNewPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    SearchNewPresenter$1(SearchNewPresenter searchNewPresenter) {
        this.this$0 = searchNewPresenter;
    }

    public void onSuccess(String str) {
        if (SearchNewPresenter.access$000(this.this$0) != null) {
            str = this.this$0;
            SearchNewPresenter.access$102(str, str.fileCacheService.getSearchContentData());
        }
    }
}
