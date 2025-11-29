package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import com.youdao.sdk.ydonlinetranslate.other.C3911g;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import com.youdao.sdk.ydtranslate.TranslateParameters;
import p067e.p475x.p476a.p477a.C6112i;
import p067e.p475x.p476a.p479b.C6137f;

/* loaded from: classes2.dex */
public class Translator {
    public TranslateParameters parameters;

    public Translator(TranslateParameters translateParameters) {
        this.parameters = translateParameters;
    }

    public static Translator getInstance(TranslateParameters translateParameters) {
        return new Translator(translateParameters);
    }

    public synchronized void lookup(String str, String str2, TranslateListener translateListener) {
        if (translateListener == null) {
            C6137f.m726b("translate result callback is null listener!");
        } else if (translateListener == null) {
            C6137f.m726b("translate result callback is null listener!");
            translateListener.onError(TranslateErrorCode.INPUT_PARAM_ILLEGAL, str2);
        } else {
            Context b = C6112i.m797b();
            if (b == null) {
                C6137f.m726b("This application may be not init,please use YouDaoApplication init");
                return;
            }
            this.parameters.getFrom();
            this.parameters.getTo();
            C3911g.m11056a(str, translateListener, this.parameters, b, str2);
        }
    }
}
