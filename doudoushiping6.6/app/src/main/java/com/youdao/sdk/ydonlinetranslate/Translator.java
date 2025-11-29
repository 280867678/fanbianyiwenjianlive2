package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import com.youdao.sdk.app.C17329i;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.ydonlinetranslate.other.C17366g;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import com.youdao.sdk.ydtranslate.TranslateParameters;

/* loaded from: classes5.dex */
public class Translator {
    TranslateParameters parameters;

    private Translator(TranslateParameters translateParameters) {
        this.parameters = translateParameters;
    }

    public static Translator getInstance(TranslateParameters translateParameters) {
        return new Translator(translateParameters);
    }

    public synchronized void lookup(String str, String str2, TranslateListener translateListener) {
        if (translateListener == null) {
            C17316h.m18781f("translate result callback is null listener!");
        } else if (translateListener == null) {
            C17316h.m18781f("translate result callback is null listener!");
            translateListener.onError(TranslateErrorCode.INPUT_PARAM_ILLEGAL, str2);
        } else {
            Context d = C17329i.m18723d();
            if (d == null) {
                C17316h.m18781f("This application may be not init,please use YouDaoApplication init");
                return;
            }
            this.parameters.getFrom();
            this.parameters.getTo();
            C17366g.m18600a(str, translateListener, this.parameters, d, str2);
        }
    }
}
