package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydonlinetranslate.OCRTranslateResult;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;

/* loaded from: classes3.dex */
public final class c implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ OcrTranslateListener f1018a;

    /* renamed from: b */
    final /* synthetic */ String f1019b;
    final /* synthetic */ String c;

    public c(OcrTranslateListener ocrTranslateListener, String str, String str2) {
        this.f1018a = ocrTranslateListener;
        this.f1019b = str;
        this.c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        TranslateErrorCode b2;
        if (this.f1018a != null) {
            OCRTranslateResult oCRTranslateResult = new OCRTranslateResult(str);
            a.a(oCRTranslateResult);
            if (oCRTranslateResult.success()) {
                this.f1018a.onResult(oCRTranslateResult, this.f1019b, this.c);
                return;
            }
            OcrTranslateListener ocrTranslateListener = this.f1018a;
            b2 = b.b(oCRTranslateResult.getErrorCode());
            ocrTranslateListener.onError(b2, this.c);
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.w("recogniz voice  http error:" + httpErrorCode.name());
        OcrTranslateListener ocrTranslateListener = this.f1018a;
        if (ocrTranslateListener != null) {
            ocrTranslateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.c);
        }
    }
}
