package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.app.Auth;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper.HttpJsonListener;
import com.youdao.sdk.common.YouDaoLog;

public final class b implements HttpJsonListener {
    final /* synthetic */ Context a;

    public b(Context context) {
        this.a = context;
    }

    public void onResult(String str) {
        Auth.initAuth(str, this.a);
    }

    public void onError(HttpErrorCode httpErrorCode) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("check auth error:");
        stringBuilder.append(httpErrorCode.name());
        YouDaoLog.w(stringBuilder.toString());
    }
}
