package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import com.youdao.sdk.app.C17329i;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.ydonlinetranslate.other.C17361b;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;

/* loaded from: classes5.dex */
public class OcrTranslate {
    OcrTranslateParameters parameters;

    private OcrTranslate(OcrTranslateParameters ocrTranslateParameters) {
        this.parameters = ocrTranslateParameters;
    }

    public static OcrTranslate getInstance(OcrTranslateParameters ocrTranslateParameters) {
        return new OcrTranslate(ocrTranslateParameters);
    }

    public void lookup(String str, String str2, OcrTranslateListener ocrTranslateListener) {
        if (ocrTranslateListener == null) {
            C17316h.m18781f("translate result callback is null listener!");
            return;
        }
        Context d = C17329i.m18723d();
        if (d == null) {
            C17316h.m18781f("This application may be not init,please use YouDaoApplication init");
            ocrTranslateListener.onError(TranslateErrorCode.CONTEXT_ERROR, str2);
        } else if (this.parameters.getTo() == LanguageOcrTranslate.AUTO) {
            ocrTranslateListener.onError(TranslateErrorCode.TRANS_LANGUAGE_ERROR, str2);
        } else {
            C17361b.m18610a(str, ocrTranslateListener, this.parameters, d, str2);
        }
    }
}
