package com.seven.movie.smallweb.mvp.model.entity;

import android.webkit.JavascriptInterface;

public class ApiCall {
    ApiCallBack apiCallBack;

    public ApiCall(ApiCallBack apiCallBack) {
        this.apiCallBack = apiCallBack;
    }

    @JavascriptInterface
    public void call(String str) {
        if ("close".equals(str) != null) {
            str = this.apiCallBack;
            if (str != null) {
                str.onClose();
            }
        }
    }

    @JavascriptInterface
    public void call(String str, Object obj, Object obj2) {
        str = this.apiCallBack;
        if (str != null) {
            str.onExchange();
        }
    }
}
