package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydonlinetranslate.OCRTranslateResult;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.c */
/* loaded from: classes10.dex */
public final class C8963c implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ OcrTranslateListener f4225a;

    /* renamed from: b */
    final /* synthetic */ String f4226b;

    /* renamed from: c */
    final /* synthetic */ String f4227c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8963c(OcrTranslateListener ocrTranslateListener, String str, String str2) {
        this.f4225a = ocrTranslateListener;
        this.f4226b = str;
        this.f4227c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        TranslateErrorCode b;
        if (this.f4225a != null) {
            OCRTranslateResult oCRTranslateResult = new OCRTranslateResult(str);
            C8961a.m150a(oCRTranslateResult);
            if (oCRTranslateResult.success()) {
                this.f4225a.onResult(oCRTranslateResult, this.f4226b, this.f4227c);
                return;
            }
            OcrTranslateListener ocrTranslateListener = this.f4225a;
            b = C8962b.m145b(oCRTranslateResult.getErrorCode());
            ocrTranslateListener.onError(b, this.f4227c);
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m154w("recogniz voice  http error:" + httpErrorCode.name());
        OcrTranslateListener ocrTranslateListener = this.f4225a;
        if (ocrTranslateListener != null) {
            ocrTranslateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f4227c);
        }
    }
}
