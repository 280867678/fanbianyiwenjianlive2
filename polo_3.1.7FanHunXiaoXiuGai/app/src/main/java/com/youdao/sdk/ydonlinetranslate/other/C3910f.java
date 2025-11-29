package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import p067e.p475x.p476a.p477a.C6104c;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: com.youdao.sdk.ydonlinetranslate.other.f */
/* loaded from: classes2.dex */
public final class C3910f implements C6104c.AbstractC6105a {

    /* renamed from: a */
    public final /* synthetic */ TranslateListener f11694a;

    /* renamed from: b */
    public final /* synthetic */ String f11695b;

    /* renamed from: c */
    public final /* synthetic */ String f11696c;

    public C3910f(TranslateListener translateListener, String str, String str2) {
        this.f11694a = translateListener;
        this.f11695b = str;
        this.f11696c = str2;
    }

    @Override // p067e.p475x.p476a.p477a.C6104c.AbstractC6105a
    public void onError(HttpErrorCode httpErrorCode) {
        C6137f.m724c("recogniz voice  http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f11694a;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f11696c);
        }
    }

    @Override // p067e.p475x.p476a.p477a.C6104c.AbstractC6105a
    public void onResult(String str) {
        TranslateErrorCode b;
        if (this.f11694a != null) {
            Translate a = C3911g.m11055a(str, null);
            if (a.success()) {
                this.f11694a.onResult(a, this.f11695b, this.f11696c);
                return;
            }
            TranslateListener translateListener = this.f11694a;
            b = C3909e.m11058b(a.getErrorCode());
            translateListener.onError(b, this.f11696c);
        }
    }
}
