package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper.HttpJsonListener;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

final class f implements HttpJsonListener {
    final /* synthetic */ TranslateListener a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    f(TranslateListener translateListener, String str, String str2) {
        this.a = translateListener;
        this.b = str;
        this.c = str2;
    }

    public void onResult(String str) {
        if (this.a != null) {
            str = g.a(str, null);
            if (str.success()) {
                this.a.onResult(str, this.b, this.c);
            } else {
                this.a.onError(e.b(str.getErrorCode()), this.c);
            }
        }
    }

    public void onError(HttpErrorCode httpErrorCode) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("recogniz voice  http error:");
        stringBuilder.append(httpErrorCode.name());
        YouDaoLog.w(stringBuilder.toString());
        httpErrorCode = this.a;
        if (httpErrorCode != null) {
            httpErrorCode.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.c);
        }
    }
}
