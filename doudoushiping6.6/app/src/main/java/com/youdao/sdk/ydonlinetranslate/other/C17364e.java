package com.youdao.sdk.ydonlinetranslate.other;

import android.content.Context;
import com.umeng.commonsdk.proguard.C16041ao;
import com.youdao.sdk.app.C17320b;
import com.youdao.sdk.app.C17321c;
import com.youdao.sdk.app.C17329i;
import com.youdao.sdk.p449a.C17318i;
import com.youdao.sdk.ydonlinetranslate.SpeechTranslateParameters;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import java.util.HashMap;

/* renamed from: com.youdao.sdk.ydonlinetranslate.other.e */
/* loaded from: classes5.dex */
public class C17364e {
    /* renamed from: a */
    public static void m18603a(String str, TranslateListener translateListener, SpeechTranslateParameters speechTranslateParameters, Context context, String str2) {
        HashMap hashMap = new HashMap();
        String[] a = C17320b.m18768a(speechTranslateParameters.paramString(context, str));
        hashMap.put(C16041ao.f49863ap, a[0]);
        hashMap.put("et", a[1]);
        String str3 = C17329i.m18727a() ? C17318i.f55057f : "http://openapi.youdao.com";
        C17321c.m18763a(str3 + "/speechtransopenapi", hashMap, new C17365f(translateListener, str, str2), speechTranslateParameters.getTimeout());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static TranslateErrorCode m18602b(int i) {
        TranslateErrorCode a = C17366g.m18601a(i);
        if (a != TranslateErrorCode.UN_SPECIFIC_ERROR) {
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
        if (i == 3412) {
            return TranslateErrorCode.TRANS_SPEECH_TRANSLATE_MAX_QUERY_LENGTH_ERROR;
        }
        return TranslateErrorCode.UN_SPECIFIC_ERROR;
    }
}
