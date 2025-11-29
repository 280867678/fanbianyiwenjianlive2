package cd;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* renamed from: cd.̖̖̖̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class AlertDialogC22314 extends AlertDialogC22379 {
    private Context mContext;

    /* renamed from: ̙̙̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    private WebView f67877;

    /* renamed from: ̙̙̙̗̖̖̗  reason: not valid java name and contains not printable characters */
    private String f67878;

    @Override // cd.AlertDialogC22379
    public void setMessage(String str) {
    }

    public AlertDialogC22314(Context context, String str) {
        super(context);
        this.mContext = context;
        this.f67878 = str;
        m72604();
    }

    /* renamed from: ̗̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    public void m72604() {
        this.f67877 = new WebView(this.mContext);
        WebSettings settings = this.f67877.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportMultipleWindows(true);
        this.f67877.setWebViewClient(new C22320(this));
        this.f67877.setWebChromeClient(new C22319(this));
        setOnDismissListener(new DialogInterface$OnDismissListenerC22324(this));
        this.f67877.loadUrl(this.f67878);
        setView(this.f67877);
    }
}
