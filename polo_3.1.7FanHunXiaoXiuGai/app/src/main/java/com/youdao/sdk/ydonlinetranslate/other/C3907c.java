package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.ydonlinetranslate.OCRTranslateResult;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import p067e.p475x.p476a.p477a.C6104c;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: com.youdao.sdk.ydonlinetranslate.other.c */
/* loaded from: classes2.dex */
public final class C3907c implements C6104c.AbstractC6105a {

    /* renamed from: a */
    public final /* synthetic */ OcrTranslateListener f11687a;

    /* renamed from: b */
    public final /* synthetic */ String f11688b;

    /* renamed from: c */
    public final /* synthetic */ String f11689c;

    public C3907c(OcrTranslateListener ocrTranslateListener, String str, String str2) {
        this.f11687a = ocrTranslateListener;
        this.f11688b = str;
        this.f11689c = str2;
    }

    @Override // p067e.p475x.p476a.p477a.C6104c.AbstractC6105a
    public void onError(HttpErrorCode httpErrorCode) {
        C6137f.m724c("recogniz voice  http error:" + httpErrorCode.name());
        OcrTranslateListener ocrTranslateListener = this.f11687a;
        if (ocrTranslateListener != null) {
            ocrTranslateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f11689c);
        }
    }

    @Override // p067e.p475x.p476a.p477a.C6104c.AbstractC6105a
    public void onResult(String str) {
        TranslateErrorCode b;
        if (this.f11687a != null) {
            OCRTranslateResult oCRTranslateResult = new OCRTranslateResult(str);
            C3905a.m11070a(oCRTranslateResult);
            if (oCRTranslateResult.success()) {
                this.f11687a.onResult(oCRTranslateResult, this.f11688b, this.f11689c);
                return;
            }
            OcrTranslateListener ocrTranslateListener = this.f11687a;
            b = C3906b.m11065b(oCRTranslateResult.getErrorCode());
            ocrTranslateListener.onError(b, this.f11689c);
        }
    }
}
