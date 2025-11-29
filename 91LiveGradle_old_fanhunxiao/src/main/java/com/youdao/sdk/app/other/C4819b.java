package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.app.Auth;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;

/* renamed from: com.youdao.sdk.app.other.b */
public final class C4819b implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ Context f2897a;

    public C4819b(Context context) {
        this.f2897a = context;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        Auth.access$000(str, this.f2897a);
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m3211w("check auth error:" + httpErrorCode.name());
    }
}
