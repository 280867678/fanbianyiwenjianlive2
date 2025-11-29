package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import p067e.p475x.p476a.p477a.C6104c;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: com.youdao.sdk.ydonlinetranslate.other.h */
/* loaded from: classes2.dex */
public final class C3912h implements C6104c.AbstractC6105a {

    /* renamed from: a */
    public final /* synthetic */ String f11697a;

    /* renamed from: b */
    public final /* synthetic */ TranslateListener f11698b;

    /* renamed from: c */
    public final /* synthetic */ String f11699c;

    public C3912h(String str, TranslateListener translateListener, String str2) {
        this.f11697a = str;
        this.f11698b = translateListener;
        this.f11699c = str2;
    }

    @Override // p067e.p475x.p476a.p477a.C6104c.AbstractC6105a
    public void onError(HttpErrorCode httpErrorCode) {
        C6137f.m726b("query word " + this.f11697a + " http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f11698b;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f11699c);
        }
    }

    @Override // p067e.p475x.p476a.p477a.C6104c.AbstractC6105a
    public void onResult(String str) {
        Translate a = C3911g.m11055a(str, this.f11697a);
        if (a == null || !a.success()) {
            this.f11698b.onError(C3911g.m11057a(a == null ? 1 : a.getErrorCode()), this.f11699c);
        } else {
            this.f11698b.onResult(a, this.f11697a, this.f11699c);
        }
    }
}
