package com.youdao.sdk.ydonlinetranslate.other;

import android.content.Context;
import com.tencent.smtt.sdk.TbsReaderView.ReaderCallback;
import com.youdao.sdk.app.EncryptHelper;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.common.YoudaoParams;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateListener;
import com.youdao.sdk.ydonlinetranslate.OcrTranslateParameters;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import java.util.HashMap;
import java.util.Map;

public class b {
    public static void a(String str, OcrTranslateListener ocrTranslateListener, OcrTranslateParameters ocrTranslateParameters, Context context, String str2) {
        Map hashMap = new HashMap();
        context = EncryptHelper.generateEncryptV1(ocrTranslateParameters.paramString(context, str));
        hashMap.put("s", context[0]);
        hashMap.put("et", context[1]);
        context = YouDaoApplication.isForeignVersion() != null ? YoudaoParams.HOST_FOREIGN : YoudaoParams.HOST_OCR_TRANSLATE;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context);
        stringBuilder.append("/ocrtransopenapi");
        HttpHelper.postRequest(stringBuilder.toString(), hashMap, new c(ocrTranslateListener, str, str2), ocrTranslateParameters.getTimeout());
    }

    private static TranslateErrorCode b(int i) {
        TranslateErrorCode a = g.a(i);
        TranslateErrorCode translateErrorCode = TranslateErrorCode.UN_SPECIFIC_ERROR;
        if (a != translateErrorCode) {
            return a;
        }
        if (i == ReaderCallback.HIDDEN_BAR) {
            return TranslateErrorCode.TRANS_UNSUPPORT_OCRTYPE;
        }
        if (i == ReaderCallback.SHOW_BAR) {
            return TranslateErrorCode.TRANS_UNSUPPORT_OCR_IMG_TYPE;
        }
        if (i == ReaderCallback.COPY_SELECT_TEXT) {
            return TranslateErrorCode.TRANS_UNSUPPORT_OCR_LANG_TYPE;
        }
        if (i == ReaderCallback.SEARCH_SELECT_TEXT) {
            return TranslateErrorCode.TRANS_QUERY_IMAGE_TOO_LARGE;
        }
        if (i == ReaderCallback.READER_TOAST) {
            return TranslateErrorCode.TRANS_UNSUPPORT_OCR_IMG_FILE;
        }
        if (i == ReaderCallback.SHOW_DIALOG) {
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
}
