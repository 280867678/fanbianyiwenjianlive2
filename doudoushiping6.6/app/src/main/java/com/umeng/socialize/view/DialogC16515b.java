package com.umeng.socialize.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.umeng.commonsdk.p406a.C15963a;
import com.umeng.socialize.Config;
import com.umeng.socialize.SocializeException;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.net.utils.C16442a;
import com.umeng.socialize.utils.C16503b;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16507f;
import com.umeng.socialize.utils.C16508g;
import java.lang.ref.WeakReference;

/* renamed from: com.umeng.socialize.view.b */
/* loaded from: classes5.dex */
public class DialogC16515b extends AbstractDialogC16512a {

    /* renamed from: m */
    private static final String f51855m = "OauthDialog";

    /* renamed from: n */
    private static final String f51856n = "https://log.umsns.com/";

    /* renamed from: p */
    private static String f51857p = "error";

    /* renamed from: o */
    private C16517a f51858o;

    /* renamed from: b */
    public void m22494b(String str) {
        f51857p = str;
    }

    public DialogC16515b(Activity activity, SHARE_MEDIA share_media, UMAuthListener uMAuthListener) {
        super(activity, share_media);
        this.f51858o = new C16517a(uMAuthListener, share_media);
        m22500b();
    }

    /* renamed from: a */
    private String m22496a(SHARE_MEDIA share_media) {
        C16507f fVar = new C16507f(this.f51849i);
        fVar.m22522a("https://log.umsns.com/").m22520b("share/auth/").m22518c(C16506e.m22542a(this.f51849i)).m22517d(Config.EntityKey).m22523a(share_media).m22516e("10").m22515f(Config.SessionId).m22514g(C15963a.m24715u(this.f51849i));
        return fVar.m22521b();
    }

    @Override // com.umeng.socialize.view.AbstractDialogC16512a
    /* renamed from: a */
    public void mo22497a(WebView webView) {
        webView.setWebViewClient(m22491e());
        this.f51842b.setWebChromeClient(new C16518b());
    }

    /* renamed from: e */
    private WebViewClient m22491e() {
        return new C16519c();
    }

    /* renamed from: com.umeng.socialize.view.b$b */
    /* loaded from: classes5.dex */
    private static class C16518b extends WebChromeClient {

        /* renamed from: a */
        private WeakReference<DialogC16515b> f51862a;

        private C16518b(DialogC16515b bVar) {
            this.f51862a = new WeakReference<>(bVar);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            WeakReference<DialogC16515b> weakReference = this.f51862a;
            DialogC16515b bVar = weakReference == null ? null : weakReference.get();
            if (bVar == null) {
                return;
            }
            if (i < 90) {
                bVar.f51844d.setVisibility(0);
            } else {
                bVar.f51852l.sendEmptyMessage(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.socialize.view.b$c */
    /* loaded from: classes5.dex */
    public static class C16519c extends WebViewClient {

        /* renamed from: a */
        private WeakReference<DialogC16515b> f51863a;

        private C16519c(DialogC16515b bVar) {
            this.f51863a = new WeakReference<>(bVar);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            WeakReference<DialogC16515b> weakReference = this.f51863a;
            DialogC16515b bVar = weakReference == null ? null : weakReference.get();
            if (bVar != null) {
                Context applicationContext = bVar.f51849i.getApplicationContext();
                if (!C16503b.m22587d(applicationContext)) {
                    Toast.makeText(applicationContext, C16508g.f51783p, 0).show();
                    return true;
                }
                if (str.contains("?ud_get=")) {
                    str = bVar.m22493c(str);
                }
                if (str.contains(bVar.f51847g)) {
                    m22487a(str);
                }
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            C16504c.m22577b(DialogC16515b.f51855m, "onReceivedError: " + str2 + "\nerrCode: " + i + " description:" + str);
            WeakReference<DialogC16515b> weakReference = this.f51863a;
            DialogC16515b bVar = weakReference == null ? null : weakReference.get();
            if (bVar != null) {
                View view = bVar.f51844d;
                if (view.getVisibility() == 0) {
                    view.setVisibility(8);
                }
            }
            super.onReceivedError(webView, i, str, str2);
            if (bVar != null) {
                C16506e.m22543a(bVar);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            WeakReference<DialogC16515b> weakReference = this.f51863a;
            DialogC16515b bVar = weakReference == null ? null : weakReference.get();
            if (bVar != null) {
                String c = str.contains("?ud_get=") ? bVar.m22493c(str) : "";
                if (!c.contains("access_key") || !c.contains("access_secret")) {
                    if (str.startsWith(DialogC16515b.f51857p)) {
                        m22486b(str);
                    }
                } else if (str.contains(bVar.f51847g)) {
                    m22487a(str);
                    return;
                } else {
                    return;
                }
            }
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            WeakReference<DialogC16515b> weakReference = this.f51863a;
            DialogC16515b bVar = weakReference == null ? null : weakReference.get();
            if (bVar != null) {
                bVar.f51852l.sendEmptyMessage(1);
                super.onPageFinished(webView, str);
                if (bVar.f51845e == 0 && str.contains(bVar.f51847g)) {
                    m22487a(str);
                }
            }
        }

        /* renamed from: a */
        private void m22487a(String str) {
            WeakReference<DialogC16515b> weakReference = this.f51863a;
            DialogC16515b bVar = weakReference == null ? null : weakReference.get();
            if (bVar != null) {
                bVar.f51845e = 1;
                bVar.f51846f = C16506e.m22537a(str);
                if (bVar.isShowing()) {
                    C16506e.m22543a(bVar);
                }
            }
        }

        /* renamed from: b */
        private void m22486b(String str) {
            C16504c.m22574c(DialogC16515b.f51855m, DialogC16515b.f51855m + str);
            WeakReference<DialogC16515b> weakReference = this.f51863a;
            DialogC16515b bVar = weakReference == null ? null : weakReference.get();
            if (bVar != null) {
                bVar.f51845e = 1;
                bVar.f51846f = C16442a.m22812e(str);
                if (bVar.isShowing()) {
                    C16506e.m22543a(bVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m22493c(String str) {
        try {
            String[] split = str.split("ud_get=");
            return split[0] + split[1];
        } catch (Exception e) {
            C16504c.m22575c(C16508g.f51782o);
            e.printStackTrace();
            return str;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.f51846f = null;
        if (this.f51851k == SHARE_MEDIA.SINA) {
            this.f51842b.loadUrl(this.f51847g);
            return;
        }
        this.f51842b.loadUrl(m22496a(this.f51851k));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.f51846f != null) {
            String string = this.f51846f.getString("uid");
            String string2 = this.f51846f.getString("error_code");
            String string3 = this.f51846f.getString("error_description");
            if (this.f51851k == SHARE_MEDIA.SINA && !TextUtils.isEmpty(string3)) {
                C16517a aVar = this.f51858o;
                aVar.m22488a(new SocializeException(UmengErrorCode.AuthorizeFailed.getMessage() + "errorcode:" + string2 + " message:" + string3));
            } else if (TextUtils.isEmpty(string)) {
                C16517a aVar2 = this.f51858o;
                aVar2.m22488a(new SocializeException(UmengErrorCode.AuthorizeFailed.getMessage() + "unfetch usid..."));
            } else {
                C16504c.m22574c(f51855m, "### dismiss ");
                this.f51846f.putString("accessToken", this.f51846f.getString("access_key"));
                this.f51846f.putString("expiration", this.f51846f.getString("expires_in"));
                this.f51858o.m22489a(this.f51846f);
            }
        } else {
            this.f51858o.m22490a();
        }
        super.dismiss();
        m22498c();
    }

    /* renamed from: com.umeng.socialize.view.b$a */
    /* loaded from: classes5.dex */
    static class C16517a {

        /* renamed from: a */
        private UMAuthListener f51859a;

        /* renamed from: b */
        private SHARE_MEDIA f51860b;

        /* renamed from: c */
        private int f51861c;

        public C16517a(UMAuthListener uMAuthListener, SHARE_MEDIA share_media) {
            this.f51859a = null;
            this.f51859a = uMAuthListener;
            this.f51860b = share_media;
        }

        /* renamed from: a */
        public void m22488a(Exception exc) {
            UMAuthListener uMAuthListener = this.f51859a;
            if (uMAuthListener != null) {
                uMAuthListener.onError(this.f51860b, this.f51861c, exc);
            }
        }

        /* renamed from: a */
        public void m22489a(Bundle bundle) {
            UMAuthListener uMAuthListener = this.f51859a;
            if (uMAuthListener != null) {
                uMAuthListener.onComplete(this.f51860b, this.f51861c, C16506e.m22539a(bundle));
            }
        }

        /* renamed from: a */
        public void m22490a() {
            UMAuthListener uMAuthListener = this.f51859a;
            if (uMAuthListener != null) {
                uMAuthListener.onCancel(this.f51860b, this.f51861c);
            }
        }
    }
}
