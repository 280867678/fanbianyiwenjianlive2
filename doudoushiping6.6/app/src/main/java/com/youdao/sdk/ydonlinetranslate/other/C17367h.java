package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.C17321c;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.h */
/* loaded from: classes5.dex */
public final class C17367h implements C17321c.AbstractC17322a {

    /* renamed from: a */
    final /* synthetic */ String f55178a;

    /* renamed from: b */
    final /* synthetic */ TranslateListener f55179b;

    /* renamed from: c */
    final /* synthetic */ String f55180c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17367h(String str, TranslateListener translateListener, String str2) {
        this.f55178a = str;
        this.f55179b = translateListener;
        this.f55180c = str2;
    }

    @Override // com.youdao.sdk.app.C17321c.AbstractC17322a
    public void onResult(String str) {
        Translate a = C17366g.m18599a(str, this.f55178a);
        if (a == null || !a.success()) {
            this.f55179b.onError(C17366g.m18601a(a == null ? 1 : a.getErrorCode()), this.f55180c);
        } else {
            this.f55179b.onResult(a, this.f55178a, this.f55180c);
        }
    }

    @Override // com.youdao.sdk.app.C17321c.AbstractC17322a
    public void onError(HttpErrorCode httpErrorCode) {
        C17316h.m18781f("query word " + this.f55178a + " http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f55179b;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f55180c);
        }
    }
}
