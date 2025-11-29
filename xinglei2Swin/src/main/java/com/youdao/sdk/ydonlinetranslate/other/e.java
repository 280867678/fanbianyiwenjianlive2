package com.youdao.sdk.ydonlinetranslate.other;

import android.content.Context;
import com.youdao.sdk.app.EncryptHelper;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.common.YoudaoParams;
import com.youdao.sdk.ydonlinetranslate.SpeechTranslateParameters;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import java.util.HashMap;
import java.util.Map;

public class e {
    public static void a(String str, TranslateListener translateListener, SpeechTranslateParameters speechTranslateParameters, Context context, String str2) {
        Map hashMap = new HashMap();
        context = EncryptHelper.generateEncryptV1(speechTranslateParameters.paramString(context, str));
        hashMap.put("s", context[0]);
        hashMap.put("et", context[1]);
        context = YouDaoApplication.isForeignVersion() != null ? YoudaoParams.HOST_FOREIGN : "http://openapi.youdao.com";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context);
        stringBuilder.append("/speechtransopenapi");
        HttpHelper.postRequest(stringBuilder.toString(), hashMap, new f(translateListener, str, str2), speechTranslateParameters.getTimeout());
    }

    private static TranslateErrorCode b(int i) {
        TranslateErrorCode a = g.a(i);
        TranslateErrorCode translateErrorCode = TranslateErrorCode.UN_SPECIFIC_ERROR;
        if (a != translateErrorCode) {
            return a;
        }
        if (i == 2005) {
            return TranslateErrorCode.TRANS_SPEECH_FORMAT_ERROR;
        }
        if (i == 2006) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_ERROR;
        }
        if (i == 2201) {
            return TranslateErrorCode.TRANS_SPEECH_DECRYPT_ERROR;
        }
        if (i == 2301) {
            return TranslateErrorCode.TRANS_SPEECH_SERVER_ERROR;
        }
        if (i == 2411) {
            return TranslateErrorCode.TRANS_SPEECH_FREQUENCY_ERROR;
        }
        if (i == 2412) {
            return TranslateErrorCode.TRANS_SPEECH_MAX_QUERY_LENGTH_ERROR;
        }
        if (i == 3001) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_FORMAT_ERROR;
        }
        if (i == 3002) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_RATE_ERROR;
        }
        if (i == 3003) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_CHANNEL_ERROR;
        }
        if (i == 3004) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_UPLOADTYPE_ERROR;
        }
        if (i == 3005) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_LANGUAGE_ERROR;
        }
        if (i == 3006) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_RECOGNIZE_ERROR;
        }
        if (i == 3007) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_LARGE_ERROR;
        }
        if (i == 3008) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_LONG_ERROR;
        }
        if (i == 3009) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_VOICE_TYPE_ERROR;
        }
        if (i == 3201) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_DECRYPT_ERROR;
        }
        if (i == 3301) {
            return TranslateErrorCode.TRANS_SPEECH_RECOGNIZE_ERROR;
        }
        if (i == 3302) {
            return TranslateErrorCode.TRANS_SPEECH_TRANSLATE_ERROR;
        }
        if (i == 3303) {
            return TranslateErrorCode.TRANS_SPEECH_TRANSLATE_SERVER_ERROR;
        }
        if (i == 3411) {
            return TranslateErrorCode.TRANS_SPEECH_TRANSLATE_FREQUENCY_ERROR;
        }
        return i == 3412 ? TranslateErrorCode.TRANS_SPEECH_TRANSLATE_MAX_QUERY_LENGTH_ERROR : translateErrorCode;
    }
}
