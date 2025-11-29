package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes14.dex */
public final class h implements HttpHelper.HttpJsonListener {
    final /* synthetic */ String a;
    final /* synthetic */ TranslateListener b;
    final /* synthetic */ String c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str, TranslateListener translateListener, String str2) {
        this.a = str;
        this.b = translateListener;
        this.c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        Translate a = g.a(str, this.a);
        if (a == null || !a.success()) {
            this.b.onError(g.a(a == null ? 1 : a.getErrorCode()), this.c);
        } else {
            this.b.onResult(a, this.a, this.c);
        }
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
