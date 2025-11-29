package cd;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: cd.̖̖̗̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22388 extends WebViewClient {

    /* renamed from: ̖̖̖̗̗̖̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22389 f67999;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22388(C22389 r1) {
        this.f67999 = r1;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Context context;
        context = this.f67999.f68000.mContext;
        C22361.m69630(context, str);
        return true;
    }
}
