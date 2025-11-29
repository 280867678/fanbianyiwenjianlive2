package com.seven.movie.search.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.search.mvp.contract.SearchHistoryContract.View;
import java.util.List;
import java.util.Map;

class SearchHistoryPresenter$1 implements NetModelCallback<Map<Integer, List<RankInfo>>> {
    final /* synthetic */ SearchHistoryPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    SearchHistoryPresenter$1(SearchHistoryPresenter searchHistoryPresenter) {
        this.this$0 = searchHistoryPresenter;
    }

    public void onSuccess(Map<Integer, List<RankInfo>> map) {
        if (SearchHistoryPresenter.access$000(this.this$0) != null) {
            if ((map == null || map.size() <= 0) && SearchHistoryPresenter.access$100(this.this$0).hasLongVideo()) {
                ((View) SearchHistoryPresenter.access$500(this.this$0)).hideRankInfo();
                SearchHistoryPresenter.access$302(this.this$0, false);
            } else {
                ((View) SearchHistoryPresenter.access$200(this.this$0)).getTagDataSuccess(map);
                SearchHistoryPresenter.access$302(this.this$0, true);
                ((View) SearchHistoryPresenter.access$400(this.this$0)).showRankInfo();
            }
            this.this$0.showEmptyData();
        }
    }

    public void onFail(String str) {
        if (SearchHistoryPresenter.access$600(this.this$0) != null) {
            SearchHistoryPresenter.access$302(this.this$0, false);
            ((View) SearchHistoryPresenter.access$700(this.this$0)).hideRankInfo();
            this.this$0.showEmptyData();
        }
    }
}
