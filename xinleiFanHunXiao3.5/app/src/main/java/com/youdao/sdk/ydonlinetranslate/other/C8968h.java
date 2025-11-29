package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.h */
/* loaded from: classes10.dex */
public final class C8968h implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ String f4235a;

    /* renamed from: b */
    final /* synthetic */ TranslateListener f4236b;

    /* renamed from: c */
    final /* synthetic */ String f4237c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8968h(String str, TranslateListener translateListener, String str2) {
        this.f4235a = str;
        this.f4236b = translateListener;
        this.f4237c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        Translate a = C8967g.m135a(str, this.f4235a);
        if (a == null || !a.success()) {
            this.f4236b.onError(C8967g.m137a(a == null ? 1 : a.getErrorCode()), this.f4237c);
        } else {
            this.f4236b.onResult(a, this.f4235a, this.f4237c);
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m160e("query word " + this.f4235a + " http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f4236b;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f4237c);
        }
    }
}
