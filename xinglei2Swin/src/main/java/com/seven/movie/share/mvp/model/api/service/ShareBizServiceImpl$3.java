package com.seven.movie.share.mvp.model.api.service;

import com.seven.movie.commonres.utils.QRCode;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;

class ShareBizServiceImpl$3 implements BizCallback<String> {
    final /* synthetic */ ShareBizServiceImpl this$0;
    final /* synthetic */ BizCallback val$bizCallback;
    final /* synthetic */ int val$qrcodeSize;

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

    ShareBizServiceImpl$3(ShareBizServiceImpl shareBizServiceImpl, int i, BizCallback bizCallback) {
        this.this$0 = shareBizServiceImpl;
        this.val$qrcodeSize = i;
        this.val$bizCallback = bizCallback;
    }

    public void onSuccess(String str) {
        str = QRCode.createQRWhiteBgCode(str, this.val$qrcodeSize);
        BizCallback bizCallback = this.val$bizCallback;
        if (bizCallback != null) {
            bizCallback.onSuccess(str);
        }
    }

    public void onError(int i) {
        BizCallback bizCallback = this.val$bizCallback;
        if (bizCallback != null) {
            bizCallback.onError(i);
        }
    }
}
