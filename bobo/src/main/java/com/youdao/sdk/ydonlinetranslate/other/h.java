package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* access modifiers changed from: package-private */
public final class h implements HttpHelper.HttpJsonListener {
    final /* synthetic */ String a;
    final /* synthetic */ TranslateListener b;
    final /* synthetic */ String c;

    h(String str, TranslateListener translateListener, String str2) {
        this.a = str;
        this.b = translateListener;
        this.c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        int i;
        Translate a2 = g.a(str, this.a);
        if (a2 == null || !a2.success()) {
            if (a2 == null) {
                i = 1;
            } else {
                i = a2.getErrorCode();
            }
            this.b.onError(g.a(i), this.c);
            return;
        }
        this.b.onResult(a2, this.a, this.c);
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.e("query word " + this.a + " http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.b;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.c);
        }
    }
}
