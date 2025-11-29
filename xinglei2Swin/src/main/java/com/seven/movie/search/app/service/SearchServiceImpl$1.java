package com.seven.movie.search.app.service;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.commonservice.search.bean.RankInfo;
import java.util.List;
import java.util.Map;

class SearchServiceImpl$1 extends ResultHandleSubscriber<Map<Integer, List<RankInfo>>> {
    final /* synthetic */ SearchServiceImpl this$0;
    final /* synthetic */ NetModelCallback val$callback;

    SearchServiceImpl$1(SearchServiceImpl searchServiceImpl, NetModelCallback netModelCallback) {
        this.this$0 = searchServiceImpl;
        this.val$callback = netModelCallback;
    }

    public void onSuccessHandler(Map<Integer, List<RankInfo>> map) throws Exception {
        RankDataHelper.INSTANCE.saveRankInfo(map);
        NetModelCallback netModelCallback = this.val$callback;
        if (netModelCallback != null) {
            netModelCallback.onSuccess(map);
        }
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        NetModelCallback netModelCallback = this.val$callback;
        if (netModelCallback != null) {
            netModelCallback.onFail(str);
        }
    }
}
