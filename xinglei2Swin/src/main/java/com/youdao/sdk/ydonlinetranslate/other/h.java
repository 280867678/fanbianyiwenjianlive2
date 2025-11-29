package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper.HttpJsonListener;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

final class h implements HttpJsonListener {
    final /* synthetic */ String a;
    final /* synthetic */ TranslateListener b;
    final /* synthetic */ String c;

    h(String str, TranslateListener translateListener, String str2) {
        this.a = str;
        this.b = translateListener;
        this.c = str2;
    }

    public void onResult(String str) {
        str = g.a(str, this.a);
        if (str != null) {
            if (str.success()) {
                this.b.onResult(str, this.a, this.c);
                return;
            }
        }
        if (str == null) {
            str = true;
        } else {
            str = str.getErrorCode();
        }
        this.b.onError(g.a(str), this.c);
    }

    public void onError(HttpErrorCode httpErrorCode) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("query word ");
        stringBuilder.append(this.a);
        stringBuilder.append(" http error:");
        stringBuilder.append(httpErrorCode.name());
        YouDaoLog.e(stringBuilder.toString());
        httpErrorCode = this.b;
        if (httpErrorCode != null) {
            httpErrorCode.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.c);
        }
    }
}
