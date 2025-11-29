package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import com.youdao.sdk.app.C17329i;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.ydonlinetranslate.other.C17364e;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* loaded from: classes5.dex */
public class SpeechTranslate {
    SpeechTranslateParameters parameters;

    private SpeechTranslate(SpeechTranslateParameters speechTranslateParameters) {
        this.parameters = speechTranslateParameters;
    }

    public static SpeechTranslate getInstance(SpeechTranslateParameters speechTranslateParameters) {
        return new SpeechTranslate(speechTranslateParameters);
    }

    public void lookup(String str, String str2, TranslateListener translateListener) {
        if (translateListener == null) {
            C17316h.m18781f("translate result callback is null listener!");
            return;
        }
        Context d = C17329i.m18723d();
        if (d == null) {
            C17316h.m18781f("This application may be not init,please use YouDaoApplication init");
        }
        C17364e.m18603a(str, translateListener, this.parameters, d, str2);
    }
}
