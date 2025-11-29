package com.seven.movie.smallweb.mvp.model.entity;

import android.webkit.JavascriptInterface;

/* loaded from: classes3.dex */
public class ApiCall {
    ApiCallBack apiCallBack;

    public ApiCall(ApiCallBack apiCallBack) {
        this.apiCallBack = apiCallBack;
    }

    @JavascriptInterface
    public void call(String str) {
        ApiCallBack apiCallBack;
        if ("close".equals(str) && (apiCallBack = this.apiCallBack) != null) {
            apiCallBack.onClose();
        }
    }

    @JavascriptInterface
    public void call(String str, Object obj, Object obj2) {
        ApiCallBack apiCallBack = this.apiCallBack;
        if (apiCallBack != null) {
            apiCallBack.onExchange();
        }
    }
}
