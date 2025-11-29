package com.youdao.sdk.ydonlinetranslate.other;

import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.youdao.sdk.ydonlinetranslate.other.f */
/* loaded from: classes14.dex */
public final class C8949f implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ TranslateListener f4229a;

    /* renamed from: b */
    final /* synthetic */ String f4230b;

    /* renamed from: c */
    final /* synthetic */ String f4231c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8949f(TranslateListener translateListener, String str, String str2) {
        this.f4229a = translateListener;
        this.f4230b = str;
        this.f4231c = str2;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        TranslateErrorCode b;
        if (this.f4229a != null) {
            Translate a = C8950g.m262a(str, null);
            if (a.success()) {
                this.f4229a.onResult(a, this.f4230b, this.f4231c);
                return;
            }
            TranslateListener translateListener = this.f4229a;
            b = C8948e.m265b(a.getErrorCode());
            translateListener.onError(b, this.f4231c);
        }
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m281w("recogniz voice  http error:" + httpErrorCode.name());
        TranslateListener translateListener = this.f4229a;
        if (translateListener != null) {
            translateListener.onError(TranslateErrorCode.HTTP_REQUEST_ERROR, this.f4231c);
        }
    }
}
