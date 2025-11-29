package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.app.Auth;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;

/* loaded from: classes14.dex */
public final class b implements HttpHelper.HttpJsonListener {
    final /* synthetic */ Context a;

    public b(Context context) {
        this.a = context;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        Auth.initAuth(str, this.a);
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.w("check auth error:" + httpErrorCode.name());
    }
}
