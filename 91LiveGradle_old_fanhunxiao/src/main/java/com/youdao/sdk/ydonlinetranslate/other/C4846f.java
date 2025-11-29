package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.f */
public final class C4846f implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ TranslateListener f2947a;

    /* renamed from: b */
    final /* synthetic */ String f2948b;

    /* renamed from: c */
    final /* synthetic */ String f2949c;

    C4846f(TranslateListener translateListener, String str, String str2) {
        this.f2947a = translateListener;
        this.f2948b = str;
        this.f2949c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        if (this.f2947a != null) {
            Translate a = C4847g.m3228a(str, null);
            if (a.success()) {
                this.f2947a.onResult(a, this.f2948b, this.f2949c);
            } else {
                this.f2947a.onError(C4845e.m3227b(a.getErrorCode()), this.f2949c);
            }
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m3211w("recogniz voice  http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f2947a;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f2949c);
        }
    }
}
