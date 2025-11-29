package com.umeng.socialize.p421e.p427f;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.handler.C16361a;
import com.umeng.socialize.net.C16432g;
import com.umeng.socialize.net.C16433h;
import com.umeng.socialize.net.base.C16394a;
import com.umeng.socialize.net.utils.C16442a;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.p421e.p425d.C16323b;
import com.umeng.socialize.p421e.p425d.C16325c;
import com.umeng.socialize.p421e.p426e.C16326a;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16508g;
import com.umeng.socialize.view.AbstractDialogC16512a;

/* renamed from: com.umeng.socialize.e.f.a */
/* loaded from: classes5.dex */
public class DialogC16327a extends AbstractDialogC16512a {

    /* renamed from: m */
    private C16323b f50981m;

    /* renamed from: n */
    private boolean f50982n = false;

    /* renamed from: o */
    private UMShareListener f50983o;

    /* renamed from: p */
    private C16361a f50984p;

    /* renamed from: com.umeng.socialize.e.f.a$a */
    /* loaded from: classes5.dex */
    class C16331a extends WebViewClient {

        /* renamed from: b */
        private Activity f50991b;

        /* renamed from: c */
        private C16323b f50992c;

        public C16331a(Activity activity, C16323b bVar) {
            this.f50991b = activity;
            this.f50992c = bVar;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith("sinaweibo://browser/close")) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            Bundle f = C16442a.m22811f(str);
            String string = f.getString(C16323b.f50960t);
            final String string2 = f.getString("msg");
            if (DialogC16327a.this.f50984p != null) {
                DialogC16327a.this.f50984p.m23119a(f).m23112g();
            }
            DialogC16327a.this.f50982n = true;
            if (TextUtils.isEmpty(string)) {
                DialogC16327a.this.f50983o.onCancel(DialogC16327a.this.f51851k);
            } else {
                C16302a.m23290a(!"0".equals(string) ? new Runnable() { // from class: com.umeng.socialize.e.f.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        UMShareListener uMShareListener = DialogC16327a.this.f50983o;
                        SHARE_MEDIA share_media = DialogC16327a.this.f51851k;
                        uMShareListener.onError(share_media, new Throwable(UmengErrorCode.ShareFailed.getMessage() + string2));
                    }
                } : new Runnable() { // from class: com.umeng.socialize.e.f.a.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DialogC16327a.this.f50983o.onResult(DialogC16327a.this.f51851k);
                        C16506e.m22543a(DialogC16327a.this);
                    }
                });
            }
            return true;
        }
    }

    public DialogC16327a(Activity activity, SHARE_MEDIA share_media, UMShareListener uMShareListener, C16323b bVar) {
        super(activity, share_media);
        this.f50984p = null;
        this.f50981m = bVar;
        this.f50983o = uMShareListener;
        m22500b();
        this.f51848h.setText(bVar.m23240c());
        this.f51844d.setVisibility(8);
        this.f50984p = new C16361a(activity, SHARE_MEDIA.SINA.toString());
    }

    /* renamed from: d */
    private void m23186d() {
        final C16323b bVar = this.f50981m;
        if (bVar.m23228d()) {
            C16302a.m23289a(new Runnable() { // from class: com.umeng.socialize.e.f.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C16325c cVar = new C16325c(bVar.m23221g());
                    String g = bVar.m23221g();
                    String b = C16326a.m23190b(DialogC16327a.this.f51850j, g);
                    String f = bVar.m23223f();
                    C16325c a = bVar.m23234a(cVar);
                    C16432g gVar = new C16432g(b, f, g);
                    for (String str : a.m23199c()) {
                        gVar.m22831a(str, a.m23212a(str).toString());
                    }
                    C16433h hVar = (C16433h) new C16394a().m22962a((URequest) gVar);
                    if (hVar != null) {
                        final String c = bVar.m23229c(hVar.f51443b);
                        C16302a.m23290a((hVar == null || hVar.f51442a != 1 || TextUtils.isEmpty(hVar.f51443b)) ? new Runnable() { // from class: com.umeng.socialize.e.f.a.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                UMShareListener uMShareListener = DialogC16327a.this.f50983o;
                                SHARE_MEDIA share_media = DialogC16327a.this.f51851k;
                                uMShareListener.onError(share_media, new Throwable(UmengErrorCode.ShareFailed.getMessage() + C16508g.f51744L));
                                C16506e.m22543a(DialogC16327a.this);
                            }
                        } : new Runnable() { // from class: com.umeng.socialize.e.f.a.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (DialogC16327a.this.f51842b != null) {
                                    DialogC16327a.this.f51842b.loadUrl(c);
                                }
                            }
                        });
                    }
                }
            }, true);
        } else if (this.f51842b != null) {
            this.f51842b.loadUrl(this.f50981m.m23242b());
        }
    }

    @Override // com.umeng.socialize.view.AbstractDialogC16512a
    /* renamed from: a */
    public void mo22497a(WebView webView) {
        webView.setWebViewClient(new C16331a(this.f51850j, this.f50981m));
        webView.setWebChromeClient(new WebChromeClient());
    }

    @Override // com.umeng.socialize.view.AbstractDialogC16512a
    /* renamed from: a */
    public boolean mo22502a() {
        boolean a = super.mo22502a();
        this.f51842b.getSettings().setUserAgentString(C16326a.m23192a(this.f51850j));
        return a;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!this.f50982n) {
            this.f50983o.onCancel(this.f51851k);
        }
        m22498c();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m23186d();
    }
}
