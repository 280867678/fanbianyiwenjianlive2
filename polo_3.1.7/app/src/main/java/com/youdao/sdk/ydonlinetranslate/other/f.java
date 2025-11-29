package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import e.x.a.a.c;

/* loaded from: classes2.dex */
public final class f implements c.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TranslateListener f7488a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f7489b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f7490c;

    public f(TranslateListener translateListener, String str, String str2) {
        this.f7488a = translateListener;
        this.f7489b = str;
        this.f7490c = str2;
    }

    @Override // e.x.a.a.c.a
    public void onError(HttpErrorCode httpErrorCode) {
        e.x.a.b.f.c("recogniz voice  http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f7488a;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f7490c);
        }
    }

    @Override // e.x.a.a.c.a
    public void onResult(String str) {
        TranslateErrorCode b2;
        if (this.f7488a != null) {
            Translate a2 = g.a(str, null);
            if (a2.success()) {
                this.f7488a.onResult(a2, this.f7489b, this.f7490c);
                return;
            }
            TranslateListener translateListener = this.f7488a;
            b2 = e.b(a2.getErrorCode());
            translateListener.onError(b2, this.f7490c);
        }
    }
}
