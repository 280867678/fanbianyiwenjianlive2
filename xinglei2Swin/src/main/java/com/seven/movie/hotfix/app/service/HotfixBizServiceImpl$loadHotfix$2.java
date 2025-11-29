package com.seven.movie.hotfix.app.service;

import android.util.Log;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/hotfix/app/service/HotfixBizServiceImpl$loadHotfix$2", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "onError", "", "onSuccess", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HotfixBizServiceImpl$loadHotfix$2 implements BizCallback<String> {
    final /* synthetic */ BizCallback $bizCallback;

    public /* synthetic */ void onError(int i) {
        -CC.$default$onError(this, i);
    }

    public /* synthetic */ void onError(String str) {
        -CC.$default$onError(this, str);
    }

    public /* synthetic */ void onProgress() {
        -CC.$default$onProgress(this);
    }

    public /* synthetic */ void onSuccess(T t) {
        -CC.$default$onSuccess(this, t);
    }

    HotfixBizServiceImpl$loadHotfix$2(BizCallback bizCallback) {
        this.$bizCallback = bizCallback;
    }

    public void onSuccess() {
        -CC.$default$onSuccess(this);
        Log.i("FixCtl", "onSuccess");
        BizCallback bizCallback = this.$bizCallback;
        if (bizCallback != null) {
            bizCallback.onSuccess();
        }
    }

    public void onError() {
        -CC.$default$onError(this);
        Log.i("FixCtl", "onError");
        BizCallback bizCallback = this.$bizCallback;
        if (bizCallback != null) {
            bizCallback.onError();
        }
    }
}
