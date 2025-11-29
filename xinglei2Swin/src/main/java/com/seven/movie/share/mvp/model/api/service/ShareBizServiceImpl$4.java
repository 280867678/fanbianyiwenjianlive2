package com.seven.movie.share.mvp.model.api.service;

import android.text.ClipboardManager;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;

class ShareBizServiceImpl$4 implements BizCallback<String> {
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

    ShareBizServiceImpl$4(ShareBizServiceImpl shareBizServiceImpl, BizCallback bizCallback) {
        this.this$0 = shareBizServiceImpl;
        this.val$bizCallback = bizCallback;
    }

    public void onSuccess(String str) {
        ((ClipboardManager) ShareBizServiceImpl.access$200(this.this$0).getSystemService("clipboard")).setText(str);
        ToastUtils.showShort("复制成功");
    }

    public void onError(int i) {
        BizCallback bizCallback = this.val$bizCallback;
        if (bizCallback != null) {
            bizCallback.onError(i);
        }
    }
}
