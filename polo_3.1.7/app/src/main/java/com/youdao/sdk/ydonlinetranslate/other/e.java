package com.youdao.sdk.ydonlinetranslate.other;

import android.content.Context;
import com.youdao.sdk.ydonlinetranslate.SpeechTranslateParameters;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import e.x.a.a.b;
import e.x.a.a.c;
import e.x.a.a.i;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class e {
    public static TranslateErrorCode b(int i2) {
        TranslateErrorCode a2 = g.a(i2);
        TranslateErrorCode translateErrorCode = TranslateErrorCode.UN_SPECIFIC_ERROR;
        if (a2 != translateErrorCode) {
            return a2;
        }
        if (i2 == 2005) {
            return TranslateErrorCode.TRANS_SPEECH_FORMAT_ERROR;
        }
        if (i2 == 2006) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_ERROR;
        }
        if (i2 == 2201) {
            return TranslateErrorCode.TRANS_SPEECH_DECRYPT_ERROR;
        }
        if (i2 == 2301) {
            return TranslateErrorCode.TRANS_SPEECH_SERVER_ERROR;
        }
        if (i2 == 2411) {
            return TranslateErrorCode.TRANS_SPEECH_FREQUENCY_ERROR;
        }
        if (i2 == 2412) {
            return TranslateErrorCode.TRANS_SPEECH_MAX_QUERY_LENGTH_ERROR;
        }
        if (i2 == 3001) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_FORMAT_ERROR;
        }
        if (i2 == 3002) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_RATE_ERROR;
        }
        if (i2 == 3003) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_CHANNEL_ERROR;
        }
        if (i2 == 3004) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_UPLOADTYPE_ERROR;
        }
        if (i2 == 3005) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_LANGUAGE_ERROR;
        }
        if (i2 == 3006) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_RECOGNIZE_ERROR;
        }
        if (i2 == 3007) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_LARGE_ERROR;
        }
        if (i2 == 3008) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_LONG_ERROR;
        }
        if (i2 == 3009) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_VOICE_TYPE_ERROR;
        }
        if (i2 == 3201) {
            return TranslateErrorCode.TRANS_SPEECH_SOUND_DECRYPT_ERROR;
        }
        if (i2 == 3301) {
            return TranslateErrorCode.TRANS_SPEECH_RECOGNIZE_ERROR;
        }
        if (i2 == 3302) {
            return TranslateErrorCode.TRANS_SPEECH_TRANSLATE_ERROR;
        }
        if (i2 == 3303) {
            return TranslateErrorCode.TRANS_SPEECH_TRANSLATE_SERVER_ERROR;
        }
        if (i2 == 3411) {
            return TranslateErrorCode.TRANS_SPEECH_TRANSLATE_FREQUENCY_ERROR;
        }
        return i2 == 3412 ? TranslateErrorCode.TRANS_SPEECH_TRANSLATE_MAX_QUERY_LENGTH_ERROR : translateErrorCode;
    }

    public static void a(String str, TranslateListener translateListener, SpeechTranslateParameters speechTranslateParameters, Context context, String str2) {
        HashMap hashMap = new HashMap();
        String[] c2 = b.c(speechTranslateParameters.paramString(context, str));
        hashMap.put("s", c2[0]);
        hashMap.put("et", c2[1]);
        String str3 = i.c() ? "http://openapi-sg.youdao.com" : "http://openapi.youdao.com";
        c.a(str3 + "/speechtransopenapi", hashMap, new f(translateListener, str, str2), speechTranslateParameters.getTimeout());
    }
}
