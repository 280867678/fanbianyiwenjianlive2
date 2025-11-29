package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class h implements HttpHelper.HttpJsonListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f1024a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ TranslateListener f1025b;
    final /* synthetic */ String c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str, TranslateListener translateListener, String str2) {
        this.f1024a = str;
        this.f1025b = translateListener;
        this.c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        Translate a2 = g.a(str, this.f1024a);
        if (a2 == null || !a2.success()) {
            this.f1025b.onError(g.a(a2 == null ? 1 : a2.getErrorCode()), this.c);
        } else {
            this.f1025b.onResult(a2, this.f1024a, this.c);
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.e("query word " + this.f1024a + " http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f1025b;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.c);
        }
    }
}
