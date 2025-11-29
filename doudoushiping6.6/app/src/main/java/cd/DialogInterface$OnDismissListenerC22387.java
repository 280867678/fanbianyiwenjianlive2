package cd;

import android.content.DialogInterface;
import android.webkit.WebView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̖̗̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class DialogInterface$OnDismissListenerC22387 implements DialogInterface.OnDismissListener {

    /* renamed from: ̖̖̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertDialogC22384 f67998;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnDismissListenerC22387(AlertDialogC22384 r1) {
        this.f67998 = r1;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        WebView webView;
        WebView webView2;
        webView = this.f67998.f67973;
        webView.stopLoading();
        webView2 = this.f67998.f67973;
        webView2.destroy();
        this.f67998.f67973 = null;
    }
}
