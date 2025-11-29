package com.youdao.sdk.ydonlinetranslate.other;

import android.content.Context;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateParameters;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import java.util.HashMap;
import p067e.p475x.p476a.p477a.C6103b;
import p067e.p475x.p476a.p477a.C6104c;
import p067e.p475x.p476a.p477a.C6112i;

/* renamed from: com.youdao.sdk.ydonlinetranslate.other.b */
/* loaded from: classes2.dex */
public class C3906b {
    /* renamed from: b */
    public static TranslateErrorCode m11065b(int i) {
        TranslateErrorCode a = C3911g.m11057a(i);
        TranslateErrorCode translateErrorCode = TranslateErrorCode.UN_SPECIFIC_ERROR;
        if (a != translateErrorCode) {
            return a;
        }
        if (i == 5001) {
            return TranslateErrorCode.TRANS_UNSUPPORT_OCRTYPE;
        }
        if (i == 5002) {
            return TranslateErrorCode.TRANS_UNSUPPORT_OCR_IMG_TYPE;
        }
        if (i == 5003) {
            return TranslateErrorCode.TRANS_UNSUPPORT_OCR_LANG_TYPE;
        }
        if (i == 5004) {
            return TranslateErrorCode.TRANS_QUERY_IMAGE_TOO_LARGE;
        }
        if (i == 5005) {
            return TranslateErrorCode.TRANS_UNSUPPORT_OCR_IMG_FILE;
        }
        if (i == 5006) {
            return TranslateErrorCode.TRANS_EMPTY_IMG_FILE;
        }
        if (i == 5201) {
            return TranslateErrorCode.TRANS_IMG_DECRYPT_ERROR;
        }
        if (i == 5301) {
            return TranslateErrorCode.TRANS_OCR_PARA_QUERY_FAILED;
        }
        if (i == 5411) {
            return TranslateErrorCode.TRANS_OCR_MAX_QUERY_COUNT_ERROR;
        }
        return i == 5412 ? TranslateErrorCode.TRANS_OCR_MAX_QUERY_SIZE_ERROR : translateErrorCode;
    }

    /* renamed from: a */
    public static void m11066a(String str, OcrTranslateListener ocrTranslateListener, OcrTranslateParameters ocrTranslateParameters, Context context, String str2) {
        HashMap hashMap = new HashMap();
        String[] c = C6103b.m828c(ocrTranslateParameters.paramString(context, str));
        hashMap.put("s", c[0]);
        hashMap.put("et", c[1]);
        String str3 = C6112i.m796c() ? "http://openapi-sg.youdao.com" : "http://nb036x.corp.youdao.com:8681";
        C6104c.m827a(str3 + "/ocrtransopenapi", hashMap, new C3907c(ocrTranslateListener, str, str2), ocrTranslateParameters.getTimeout());
    }
}
