package cd;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class AlertDialogC22384 extends AlertDialogC22379 {
    private Context mContext;

    /* renamed from: ̙̖̙̖̗̖̙  reason: not valid java name and contains not printable characters */
    private String f67972;

    /* renamed from: ̙̙̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    private WebView f67973;

    @Override // cd.AlertDialogC22379
    public void setMessage(String str) {
    }

    public AlertDialogC22384(Context context, String str) {
        super(context);
        this.mContext = context;
        this.f67972 = str;
        m72687();
    }

    /* renamed from: ̗̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    public void m72687() {
        this.f67973 = new WebView(this.mContext);
        WebSettings settings = this.f67973.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportMultipleWindows(true);
        this.f67973.setWebViewClient(new C22383(this));
        this.f67973.setWebChromeClient(new C22389(this));
        setOnDismissListener(new DialogInterface$OnDismissListenerC22387(this));
        this.f67973.loadData(this.f67972, CryptoBox.decrypt("A790F71AB57DD5C2DE1326DCDC5471F9"), CryptoBox.decrypt("20CDEC9616F5F551"));
        setView(this.f67973);
    }
}
