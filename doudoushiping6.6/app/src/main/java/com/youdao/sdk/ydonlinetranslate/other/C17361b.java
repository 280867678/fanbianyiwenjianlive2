package com.youdao.sdk.ydonlinetranslate.other;

import android.content.Context;
import com.umeng.commonsdk.proguard.C16041ao;
import com.youdao.sdk.app.C17320b;
import com.youdao.sdk.app.C17321c;
import com.youdao.sdk.app.C17329i;
import com.youdao.sdk.p449a.C17318i;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateParameters;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import java.util.HashMap;

/* renamed from: com.youdao.sdk.ydonlinetranslate.other.b */
/* loaded from: classes5.dex */
public class C17361b {
    /* renamed from: a */
    public static void m18610a(String str, OcrTranslateListener ocrTranslateListener, OcrTranslateParameters ocrTranslateParameters, Context context, String str2) {
        HashMap hashMap = new HashMap();
        String[] a = C17320b.m18768a(ocrTranslateParameters.paramString(context, str));
        hashMap.put(C16041ao.f49863ap, a[0]);
        hashMap.put("et", a[1]);
        String str3 = C17329i.m18727a() ? C17318i.f55057f : C17318i.f55056e;
        C17321c.m18763a(str3 + "/ocrtransopenapi", hashMap, new C17362c(ocrTranslateListener, str, str2), ocrTranslateParameters.getTimeout());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static TranslateErrorCode m18609b(int i) {
        TranslateErrorCode a = C17366g.m18601a(i);
        if (a != TranslateErrorCode.UN_SPECIFIC_ERROR) {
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
        if (i == 5412) {
            return TranslateErrorCode.TRANS_OCR_MAX_QUERY_SIZE_ERROR;
        }
        return TranslateErrorCode.UN_SPECIFIC_ERROR;
    }
}
