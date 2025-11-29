package com.yanzhenjie.permission.install;

import com.yanzhenjie.permission.source.Source;

class NRequest extends BaseRequest {
    NRequest(Source source) {
        super(source);
    }

    public void start() {
        callbackSucceed();
        install();
    }
}
