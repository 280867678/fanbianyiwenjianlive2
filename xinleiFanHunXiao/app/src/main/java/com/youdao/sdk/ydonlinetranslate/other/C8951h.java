package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.h */
/* loaded from: classes14.dex */
public final class C8951h implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ String f4232a;

    /* renamed from: b */
    final /* synthetic */ TranslateListener f4233b;

    /* renamed from: c */
    final /* synthetic */ String f4234c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8951h(String str, TranslateListener translateListener, String str2) {
        this.f4232a = str;
        this.f4233b = translateListener;
        this.f4234c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        Translate a = C8950g.m262a(str, this.f4232a);
        if (a == null || !a.success()) {
            this.f4233b.onError(C8950g.m264a(a == null ? 1 : a.getErrorCode()), this.f4234c);
        } else {
            this.f4233b.onResult(a, this.f4232a, this.f4234c);
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m287e("query word " + this.f4232a + " http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f4233b;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f4234c);
        }
    }
}
