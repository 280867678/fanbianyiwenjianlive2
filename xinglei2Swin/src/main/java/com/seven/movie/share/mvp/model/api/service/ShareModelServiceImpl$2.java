package com.seven.movie.share.mvp.model.api.service;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.wallet.bean.Sharep;

class ShareModelServiceImpl$2 extends ResultHandleSubscriber<Sharep> {
    final /* synthetic */ ShareModelServiceImpl this$0;
    final /* synthetic */ NetModelCallback val$callback;

    ShareModelServiceImpl$2(ShareModelServiceImpl shareModelServiceImpl, NetModelCallback netModelCallback) {
        this.this$0 = shareModelServiceImpl;
        this.val$callback = netModelCallback;
    }

    public void onSuccessHandler(Sharep sharep) throws Exception {
        NetModelCallback netModelCallback = this.val$callback;
        if (netModelCallback != null) {
            netModelCallback.onSuccess(sharep);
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
