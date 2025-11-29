package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import com.youdao.sdk.ydonlinetranslate.other.C3909e;
import com.youdao.sdk.ydtranslate.TranslateListener;
import p067e.p475x.p476a.p477a.C6112i;
import p067e.p475x.p476a.p479b.C6137f;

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
            C6137f.m726b("translate result callback is null listener!");
            return;
        }
        Context b = C6112i.m797b();
        if (b == null) {
            C6137f.m726b("This application may be not init,please use YouDaoApplication init");
        }
        C3909e.m11059a(str, translateListener, this.parameters, b, str2);
    }
}
