package cd;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: cd.̖̖̖̖̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22318 extends WebViewClient {

    /* renamed from: ̙̖̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22319 f67895;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22318(C22319 r1) {
        this.f67895 = r1;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Context context;
        context = this.f67895.f67896.mContext;
        C22361.m69630(context, str);
        return true;
    }
}
