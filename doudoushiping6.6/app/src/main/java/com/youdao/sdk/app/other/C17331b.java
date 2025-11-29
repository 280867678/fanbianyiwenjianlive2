package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.app.C17319a;
import com.youdao.sdk.app.C17321c;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.p449a.C17316h;

/* renamed from: com.youdao.sdk.app.other.b */
/* loaded from: classes5.dex */
public final class C17331b implements C17321c.AbstractC17322a {

    /* renamed from: a */
    final /* synthetic */ Context f55098a;

    public C17331b(Context context) {
        this.f55098a = context;
    }

    @Override // com.youdao.sdk.app.C17321c.AbstractC17322a
    public void onResult(String str) {
        C17319a.m18772b(str, this.f55098a);
    }

    @Override // com.youdao.sdk.app.C17321c.AbstractC17322a
    public void onError(HttpErrorCode httpErrorCode) {
        C17316h.m18783e("check auth error:" + httpErrorCode.name());
    }
}
