package cd;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̙̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22383 extends WebViewClient {

    /* renamed from: ̖̖̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertDialogC22384 f67971;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22383(AlertDialogC22384 r1) {
        this.f67971 = r1;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str.startsWith(CryptoBox.decrypt("0C0285679C042A08"))) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        return false;
    }
}
