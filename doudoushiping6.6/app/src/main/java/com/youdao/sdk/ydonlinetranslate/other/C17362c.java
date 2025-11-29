package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.C17321c;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.ydonlinetranslate.OCRTranslateResult;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.c */
/* loaded from: classes5.dex */
public final class C17362c implements C17321c.AbstractC17322a {

    /* renamed from: a */
    final /* synthetic */ OcrTranslateListener f55168a;

    /* renamed from: b */
    final /* synthetic */ String f55169b;

    /* renamed from: c */
    final /* synthetic */ String f55170c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17362c(OcrTranslateListener ocrTranslateListener, String str, String str2) {
        this.f55168a = ocrTranslateListener;
        this.f55169b = str;
        this.f55170c = str2;
    }

    @Override // com.youdao.sdk.app.C17321c.AbstractC17322a
    public void onResult(String str) {
        TranslateErrorCode b;
        if (this.f55168a != null) {
            OCRTranslateResult oCRTranslateResult = new OCRTranslateResult(str);
            C17360a.m18614a(oCRTranslateResult);
            if (oCRTranslateResult.success()) {
                this.f55168a.onResult(oCRTranslateResult, this.f55169b, this.f55170c);
                return;
            }
            OcrTranslateListener ocrTranslateListener = this.f55168a;
            b = C17361b.m18609b(oCRTranslateResult.getErrorCode());
            ocrTranslateListener.onError(b, this.f55170c);
        }
    }

    @Override // com.youdao.sdk.app.C17321c.AbstractC17322a
    public void onError(HttpErrorCode httpErrorCode) {
        C17316h.m18783e("recogniz voice  http error:" + httpErrorCode.name());
        OcrTranslateListener ocrTranslateListener = this.f55168a;
        if (ocrTranslateListener != null) {
            ocrTranslateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f55170c);
        }
    }
}
