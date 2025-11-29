package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.h */
public final class C4848h implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ String f2950a;

    /* renamed from: b */
    final /* synthetic */ TranslateListener f2951b;

    /* renamed from: c */
    final /* synthetic */ String f2952c;

    C4848h(String str, TranslateListener translateListener, String str2) {
        this.f2950a = str;
        this.f2951b = translateListener;
        this.f2952c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        int i;
        Translate a = C4847g.m3228a(str, this.f2950a);
        if (a == null || !a.success()) {
            if (a == null) {
                i = 1;
            } else {
                i = a.getErrorCode();
            }
            this.f2951b.onError(C4847g.m3229a(i), this.f2952c);
            return;
        }
        this.f2951b.onResult(a, this.f2950a, this.f2952c);
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m3209e("query word " + this.f2950a + " http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f2951b;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f2952c);
        }
    }
}
