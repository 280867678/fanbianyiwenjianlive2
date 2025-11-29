package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.ydonlinetranslate.OCRTranslateResult;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import e.x.a.a.c;
import e.x.a.b.f;

/* loaded from: classes2.dex */
public final class c implements c.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OcrTranslateListener f7481a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f7482b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f7483c;

    public c(OcrTranslateListener ocrTranslateListener, String str, String str2) {
        this.f7481a = ocrTranslateListener;
        this.f7482b = str;
        this.f7483c = str2;
    }

    @Override // e.x.a.a.c.a
    public void onError(HttpErrorCode httpErrorCode) {
        f.c("recogniz voice  http error:" + httpErrorCode.name());
        OcrTranslateListener ocrTranslateListener = this.f7481a;
        if (ocrTranslateListener != null) {
            ocrTranslateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f7483c);
        }
    }

    @Override // e.x.a.a.c.a
    public void onResult(String str) {
        TranslateErrorCode b2;
        if (this.f7481a != null) {
            OCRTranslateResult oCRTranslateResult = new OCRTranslateResult(str);
            a.a(oCRTranslateResult);
            if (oCRTranslateResult.success()) {
                this.f7481a.onResult(oCRTranslateResult, this.f7482b, this.f7483c);
                return;
            }
            OcrTranslateListener ocrTranslateListener = this.f7481a;
            b2 = b.b(oCRTranslateResult.getErrorCode());
            ocrTranslateListener.onError(b2, this.f7483c);
        }
    }
}
