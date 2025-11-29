package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydonlinetranslate.OCRTranslateResult;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public final class c implements HttpHelper.HttpJsonListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ OcrTranslateListener f2026a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f2027b;
    final /* synthetic */ String c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(OcrTranslateListener ocrTranslateListener, String str, String str2) {
        this.f2026a = ocrTranslateListener;
        this.f2027b = str;
        this.c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        TranslateErrorCode b2;
        if (this.f2026a != null) {
            OCRTranslateResult oCRTranslateResult = new OCRTranslateResult(str);
            a.a(oCRTranslateResult);
            if (oCRTranslateResult.success()) {
                this.f2026a.onResult(oCRTranslateResult, this.f2027b, this.c);
                return;
            }
            OcrTranslateListener ocrTranslateListener = this.f2026a;
            b2 = b.b(oCRTranslateResult.getErrorCode());
            ocrTranslateListener.onError(b2, this.c);
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.w("recogniz voice  http error:" + httpErrorCode.name());
        OcrTranslateListener ocrTranslateListener = this.f2026a;
        if (ocrTranslateListener != null) {
            ocrTranslateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.c);
        }
    }
}
