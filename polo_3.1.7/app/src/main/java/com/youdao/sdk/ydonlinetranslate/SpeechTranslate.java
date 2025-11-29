package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import com.youdao.sdk.ydonlinetranslate.other.e;
import com.youdao.sdk.ydtranslate.TranslateListener;
import e.x.a.a.i;
import e.x.a.b.f;

/* loaded from: classes2.dex */
public class SpeechTranslate {
    public SpeechTranslateParameters parameters;

    public SpeechTranslate(SpeechTranslateParameters speechTranslateParameters) {
        this.parameters = speechTranslateParameters;
    }

    public static SpeechTranslate getInstance(SpeechTranslateParameters speechTranslateParameters) {
        return new SpeechTranslate(speechTranslateParameters);
    }

    public void lookup(String str, String str2, TranslateListener translateListener) {
        if (translateListener == null) {
            f.b("translate result callback is null listener!");
            return;
        }
        Context b2 = i.b();
        if (b2 == null) {
            f.b("This application may be not init,please use YouDaoApplication init");
        }
        e.a(str, translateListener, this.parameters, b2, str2);
    }
}
