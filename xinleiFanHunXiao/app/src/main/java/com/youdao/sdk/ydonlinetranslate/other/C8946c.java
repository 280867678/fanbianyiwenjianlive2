package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydonlinetranslate.OCRTranslateResult;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.c */
/* loaded from: classes14.dex */
public final class C8946c implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ OcrTranslateListener f4222a;

    /* renamed from: b */
    final /* synthetic */ String f4223b;

    /* renamed from: c */
    final /* synthetic */ String f4224c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8946c(OcrTranslateListener ocrTranslateListener, String str, String str2) {
        this.f4222a = ocrTranslateListener;
        this.f4223b = str;
        this.f4224c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        TranslateErrorCode b;
        if (this.f4222a != null) {
            OCRTranslateResult oCRTranslateResult = new OCRTranslateResult(str);
            C8944a.m277a(oCRTranslateResult);
            if (oCRTranslateResult.success()) {
                this.f4222a.onResult(oCRTranslateResult, this.f4223b, this.f4224c);
                return;
            }
            OcrTranslateListener ocrTranslateListener = this.f4222a;
            b = C8945b.m272b(oCRTranslateResult.getErrorCode());
            ocrTranslateListener.onError(b, this.f4224c);
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m281w("recogniz voice  http error:" + httpErrorCode.name());
        OcrTranslateListener ocrTranslateListener = this.f4222a;
        if (ocrTranslateListener != null) {
            ocrTranslateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f4224c);
        }
    }
}
