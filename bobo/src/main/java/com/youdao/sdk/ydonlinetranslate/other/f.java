package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* access modifiers changed from: package-private */
public final class f implements HttpHelper.HttpJsonListener {
    final /* synthetic */ TranslateListener a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    f(TranslateListener translateListener, String str, String str2) {
        this.a = translateListener;
        this.b = str;
        this.c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        if (this.a != null) {
            Translate a2 = g.a(str, null);
            if (a2.success()) {
                this.a.onResult(a2, this.b, this.c);
            } else {
                this.a.onError(e.b(a2.getErrorCode()), this.c);
            }
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.w("recogniz voice  http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.a;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.c);
        }
    }
}
