package com.seven.movie.search.app.service;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import java.util.List;

class SearchServiceImpl$2 extends ResultHandleSubscriber<List<LVideoPage>> {
    final /* synthetic */ SearchServiceImpl this$0;
    final /* synthetic */ NetModelCallback val$callback;

    SearchServiceImpl$2(SearchServiceImpl searchServiceImpl, NetModelCallback netModelCallback) {
        this.this$0 = searchServiceImpl;
        this.val$callback = netModelCallback;
    }

    public void onSuccessHandler(List<LVideoPage> list) throws Exception {
        RankDataHelper.INSTANCE.saveShortRankInfo(list);
        NetModelCallback netModelCallback = this.val$callback;
        if (netModelCallback != null) {
            netModelCallback.onSuccess(list);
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
