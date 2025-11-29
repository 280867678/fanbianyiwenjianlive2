package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.f */
/* loaded from: classes10.dex */
public final class C8966f implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ TranslateListener f4232a;

    /* renamed from: b */
    final /* synthetic */ String f4233b;

    /* renamed from: c */
    final /* synthetic */ String f4234c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8966f(TranslateListener translateListener, String str, String str2) {
        this.f4232a = translateListener;
        this.f4233b = str;
        this.f4234c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        TranslateErrorCode b;
        if (this.f4232a != null) {
            Translate a = C8967g.m135a(str, null);
            if (a.success()) {
                this.f4232a.onResult(a, this.f4233b, this.f4234c);
                return;
            }
            TranslateListener translateListener = this.f4232a;
            b = C8965e.m138b(a.getErrorCode());
            translateListener.onError(b, this.f4234c);
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m154w("recogniz voice  http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f4232a;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f4234c);
        }
    }
}
