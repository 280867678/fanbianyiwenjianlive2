package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.app.Auth;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;

/* renamed from: com.youdao.sdk.app.other.b */
/* loaded from: classes10.dex */
public final class C8931b implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ Context f4166a;

    public C8931b(Context context) {
        this.f4166a = context;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        Auth.initAuth(str, this.f4166a);
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m154w("check auth error:" + httpErrorCode.name());
    }
}
