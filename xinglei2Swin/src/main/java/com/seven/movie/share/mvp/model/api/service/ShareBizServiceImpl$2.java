package com.seven.movie.share.mvp.model.api.service;

import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.share.mvp.model.entity.QQrcode;

class ShareBizServiceImpl$2 implements BizCallback<String> {
    final /* synthetic */ ShareBizServiceImpl this$0;
    final /* synthetic */ BizCallback val$bizCallback;

    public /* synthetic */ void onError() {
        -CC.$default$onError(this);
    }

    public /* synthetic */ void onError(String str) {
        -CC.$default$onError(this, str);
    }

    public /* synthetic */ void onProgress() {
        -CC.$default$onProgress(this);
    }

    public /* synthetic */ void onSuccess() {
        -CC.$default$onSuccess(this);
    }

    ShareBizServiceImpl$2(ShareBizServiceImpl shareBizServiceImpl, BizCallback bizCallback) {
        this.this$0 = shareBizServiceImpl;
        this.val$bizCallback = bizCallback;
    }

    public void onSuccess(final String str) {
        final QrcodeCtl qrcodeCtl = new QrcodeCtl(ShareBizServiceImpl.access$000(this.this$0), this.val$bizCallback);
        ShareBizServiceImpl.access$100(this.this$0).loadQrcodeConfig(this.this$0.composeNewIO(), new NetModelCallback<QQrcode>() {
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.-CC.$default$onError(this, th);
            }

            public void onSuccess(QQrcode qQrcode) {
                qrcodeCtl.createShareImg(qQrcode, str);
            }

            public void onFail(String str) {
                qrcodeCtl.fetchCacheQrcode();
            }
        });
    }

    public void onError(int i) {
        BizCallback bizCallback = this.val$bizCallback;
        if (bizCallback != null) {
            bizCallback.onError(i);
        }
    }
}
