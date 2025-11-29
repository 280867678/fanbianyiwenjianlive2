package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import e.x.a.a.c;
import e.x.a.b.f;

/* loaded from: classes2.dex */
public final class h implements c.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f7491a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TranslateListener f7492b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f7493c;

    public h(String str, TranslateListener translateListener, String str2) {
        this.f7491a = str;
        this.f7492b = translateListener;
        this.f7493c = str2;
    }

    @Override // e.x.a.a.c.a
    public void onError(HttpErrorCode httpErrorCode) {
        f.b("query word " + this.f7491a + " http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f7492b;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f7493c);
        }
    }

    @Override // e.x.a.a.c.a
    public void onResult(String str) {
        Translate a2 = g.a(str, this.f7491a);
        if (a2 == null || !a2.success()) {
            this.f7492b.onError(g.a(a2 == null ? 1 : a2.getErrorCode()), this.f7493c);
        } else {
            this.f7492b.onResult(a2, this.f7491a, this.f7493c);
        }
    }
}
