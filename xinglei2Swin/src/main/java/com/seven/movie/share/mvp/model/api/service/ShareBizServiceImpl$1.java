package com.seven.movie.share.mvp.model.api.service;

import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.wallet.bean.Sharep;

class ShareBizServiceImpl$1 implements NetModelCallback<Sharep> {
    final /* synthetic */ ShareBizServiceImpl this$0;
    final /* synthetic */ BizCallback val$bizCallback;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ShareBizServiceImpl$1(ShareBizServiceImpl shareBizServiceImpl, BizCallback bizCallback) {
        this.this$0 = shareBizServiceImpl;
        this.val$bizCallback = bizCallback;
    }

    public void onSuccess(Sharep sharep) {
        if (sharep != null) {
            this.val$bizCallback.onSuccess(sharep.getShortAddr());
        }
    }

    public void onFail(String str) {
        this.val$bizCallback.onError(10);
    }
}
