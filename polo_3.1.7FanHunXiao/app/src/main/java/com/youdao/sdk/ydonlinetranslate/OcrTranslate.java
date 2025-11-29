package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import com.youdao.sdk.ydonlinetranslate.other.C3906b;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import p067e.p475x.p476a.p477a.C6112i;
import p067e.p475x.p476a.p479b.C6137f;

/* loaded from: classes2.dex */
public class OcrTranslate {
    public OcrTranslateParameters parameters;

    public OcrTranslate(OcrTranslateParameters ocrTranslateParameters) {
        this.parameters = ocrTranslateParameters;
    }

    public static OcrTranslate getInstance(OcrTranslateParameters ocrTranslateParameters) {
        return new OcrTranslate(ocrTranslateParameters);
    }

    public void lookup(String str, String str2, OcrTranslateListener ocrTranslateListener) {
        if (ocrTranslateListener == null) {
            C6137f.m726b("translate result callback is null listener!");
            return;
        }
        Context b = C6112i.m797b();
        if (b == null) {
            C6137f.m726b("This application may be not init,please use YouDaoApplication init");
            ocrTranslateListener.onError(TranslateErrorCode.CONTEXT_ERROR, str2);
        } else if (this.parameters.getTo() == LanguageOcrTranslate.AUTO) {
            ocrTranslateListener.onError(TranslateErrorCode.TRANS_LANGUAGE_ERROR, str2);
        } else {
            C3906b.m11066a(str, ocrTranslateListener, this.parameters, b, str2);
        }
    }
}
