package com.gen.mh.webapps.listener;

public interface OnAppInfoResponse {
    void onComplete(AppResponse appResponse);

    void onFail(IErrorInfo iErrorInfo);
}
