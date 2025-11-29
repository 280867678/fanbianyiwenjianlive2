package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydonlinetranslate.OCRTranslateResult;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;

/* access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.c */
public final class C4843c implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ OcrTranslateListener f2940a;

    /* renamed from: b */
    final /* synthetic */ String f2941b;

    /* renamed from: c */
    final /* synthetic */ String f2942c;

    C4843c(OcrTranslateListener ocrTranslateListener, String str, String str2) {
        this.f2940a = ocrTranslateListener;
        this.f2941b = str;
        this.f2942c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        if (this.f2940a != null) {
            OCRTranslateResult oCRTranslateResult = new OCRTranslateResult(str);
            C4841a.m3216a(oCRTranslateResult);
            if (oCRTranslateResult.success()) {
                this.f2940a.onResult(oCRTranslateResult, this.f2941b, this.f2942c);
            } else {
                this.f2940a.onError(C4842b.m3220b(oCRTranslateResult.getErrorCode()), this.f2942c);
            }
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m3211w("recogniz voice  http error:" + httpErrorCode.name());
        OcrTranslateListener ocrTranslateListener = this.f2940a;
        if (ocrTranslateListener != null) {
            ocrTranslateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f2942c);
        }
    }
}
