package cd;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* renamed from: cd.̖̖̖̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22319 extends WebChromeClient {

    /* renamed from: ̖̖̖̗̗̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertDialogC22314 f67896;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22319(AlertDialogC22314 r1) {
        this.f67896 = r1;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        WebView webView2 = new WebView(webView.getContext());
        webView2.getSettings().setJavaScriptEnabled(true);
        webView2.setWebViewClient(new C22318(this));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }
}
