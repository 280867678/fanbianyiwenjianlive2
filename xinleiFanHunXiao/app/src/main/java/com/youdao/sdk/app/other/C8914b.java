package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.app.Auth;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.YouDaoLog;

/* renamed from: com.youdao.sdk.app.other.b */
/* loaded from: classes14.dex */
public final class C8914b implements HttpHelper.HttpJsonListener {

    /* renamed from: a */
    final /* synthetic */ Context f4163a;

    public C8914b(Context context) {
        this.f4163a = context;
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onResult(String str) {
        Auth.initAuth(str, this.f4163a);
    }

    @Override // com.youdao.sdk.app.HttpHelper.HttpJsonListener
    public void onError(HttpErrorCode httpErrorCode) {
        YouDaoLog.m281w("check auth error:" + httpErrorCode.name());
    }
}
