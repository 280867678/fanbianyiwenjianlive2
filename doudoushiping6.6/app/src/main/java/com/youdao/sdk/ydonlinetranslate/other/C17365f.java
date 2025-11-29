package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.C17321c;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.f */
/* loaded from: classes5.dex */
public final class C17365f implements C17321c.AbstractC17322a {

    /* renamed from: a */
    final /* synthetic */ TranslateListener f55175a;

    /* renamed from: b */
    final /* synthetic */ String f55176b;

    /* renamed from: c */
    final /* synthetic */ String f55177c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17365f(TranslateListener translateListener, String str, String str2) {
        this.f55175a = translateListener;
        this.f55176b = str;
        this.f55177c = str2;
    }

    @Override // com.youdao.sdk.app.C17321c.AbstractC17322a
    public void onResult(String str) {
        TranslateErrorCode b;
        if (this.f55175a != null) {
            Translate a = C17366g.m18599a(str, null);
            if (a.success()) {
                this.f55175a.onResult(a, this.f55176b, this.f55177c);
                return;
            }
            TranslateListener translateListener = this.f55175a;
            b = C17364e.m18602b(a.getErrorCode());
            translateListener.onError(b, this.f55177c);
        }
    }

    @Override // com.youdao.sdk.app.C17321c.AbstractC17322a
    public void onError(HttpErrorCode httpErrorCode) {
        C17316h.m18783e("recogniz voice  http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f55175a;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f55177c);
        }
    }
}
