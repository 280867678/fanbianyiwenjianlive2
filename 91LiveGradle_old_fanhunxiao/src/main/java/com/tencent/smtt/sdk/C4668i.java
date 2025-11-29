package com.tencent.smtt.sdk;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import com.tencent.smtt.export.external.interfaces.ClientCertRequest;
import com.tencent.smtt.export.external.interfaces.HttpAuthHandler;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.export.external.interfaces.IX5WebViewClient;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.export.external.proxy.X5ProxyWebViewClient;
import com.tencent.smtt.utils.C4758n;
import com.tencent.smtt.utils.TbsLog;

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.i */
public class C4668i extends X5ProxyWebViewClient {

    /* renamed from: c */
    private static String f2498c;

    /* renamed from: a */
    private WebViewClient f2499a;

    /* renamed from: b */
    private WebView f2500b;

    public C4668i(IX5WebViewClient iX5WebViewClient, WebView webView, WebViewClient webViewClient) {
        super(iX5WebViewClient);
        this.f2500b = webView;
        this.f2499a = webViewClient;
        this.f2499a.f2400a = this;
    }

    /* renamed from: a */
    public void mo52316a(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(this.f2500b.mo52055c(), 0, 0, str, bitmap);
    }

    /* renamed from: a */
    public void mo52317a(String str) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(str));
        intent.addFlags(268435456);
        try {
            if (this.f2500b.getContext() != null) {
                this.f2500b.getContext().startActivity(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void countPVContentCacheCallBack(String str) {
        this.f2500b.f2367a++;
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void doUpdateVisitedHistory(IX5WebViewBase iX5WebViewBase, String str, boolean z) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.doUpdateVisitedHistory(this.f2500b, str, z);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onDetectedBlankScreen(IX5WebViewBase iX5WebViewBase, String str, int i) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onDetectedBlankScreen(str, i);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onFormResubmission(IX5WebViewBase iX5WebViewBase, Message message, Message message2) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onFormResubmission(this.f2500b, message, message2);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onLoadResource(IX5WebViewBase iX5WebViewBase, String str) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onLoadResource(this.f2500b, str);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onPageCommitVisible(IX5WebViewBase iX5WebViewBase, String str) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onPageCommitVisible(this.f2500b, str);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onPageFinished(IX5WebViewBase iX5WebViewBase, int i, int i2, String str) {
        C4758n a;
        if (f2498c == null && (a = C4758n.m3114a()) != null) {
            a.mo52644a(false);
            f2498c = Boolean.toString(false);
        }
        this.f2500b.mo52051a(iX5WebViewBase);
        WebView webView = this.f2500b;
        webView.f2367a++;
        this.f2499a.onPageFinished(webView, str);
        if (TbsConfig.APP_QZONE.equals(iX5WebViewBase.getView().getContext().getApplicationInfo().packageName)) {
            this.f2500b.mo52049a(iX5WebViewBase.getView().getContext());
        }
        TbsLog.app_extra("SmttWebViewClient", iX5WebViewBase.getView().getContext());
        try {
            super.onPageFinished(iX5WebViewBase, i, i2, str);
        } catch (Exception unused) {
        }
        WebView.m2457d();
        if (!TbsShareManager.mHasQueryed && this.f2500b.getContext() != null && TbsShareManager.isThirdPartyApp(this.f2500b.getContext())) {
            TbsShareManager.mHasQueryed = true;
            new Thread(new Runnable() {
                /* class com.tencent.smtt.sdk.C4668i.RunnableC46691 */

                public void run() {
                    if (!TbsShareManager.forceLoadX5FromTBSDemo(C4668i.this.f2500b.getContext()) && TbsDownloader.needDownload(C4668i.this.f2500b.getContext(), false)) {
                        TbsDownloader.startDownload(C4668i.this.f2500b.getContext());
                    }
                }
            }).start();
        }
        if (this.f2500b.getContext() != null && !TbsLogReport.getInstance(this.f2500b.getContext()).getShouldUploadEventReport()) {
            TbsLogReport.getInstance(this.f2500b.getContext()).setShouldUploadEventReport(true);
            TbsLogReport.getInstance(this.f2500b.getContext()).dailyReport();
        }
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onPageFinished(IX5WebViewBase iX5WebViewBase, String str) {
        onPageFinished(iX5WebViewBase, 0, 0, str);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onPageStarted(IX5WebViewBase iX5WebViewBase, int i, int i2, String str, Bitmap bitmap) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onPageStarted(this.f2500b, str, bitmap);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onPageStarted(IX5WebViewBase iX5WebViewBase, String str, Bitmap bitmap) {
        onPageStarted(iX5WebViewBase, 0, 0, str, bitmap);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onReceivedClientCertRequest(IX5WebViewBase iX5WebViewBase, ClientCertRequest clientCertRequest) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onReceivedClientCertRequest(this.f2500b, clientCertRequest);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onReceivedError(IX5WebViewBase iX5WebViewBase, int i, String str, String str2) {
        if (i < -15) {
            if (i == -17) {
                i = -1;
            } else {
                return;
            }
        }
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onReceivedError(this.f2500b, i, str, str2);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onReceivedError(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onReceivedError(this.f2500b, webResourceRequest, webResourceError);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onReceivedHttpAuthRequest(IX5WebViewBase iX5WebViewBase, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onReceivedHttpAuthRequest(this.f2500b, httpAuthHandler, str, str2);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onReceivedHttpError(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onReceivedHttpError(this.f2500b, webResourceRequest, webResourceResponse);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onReceivedLoginRequest(IX5WebViewBase iX5WebViewBase, String str, String str2, String str3) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onReceivedLoginRequest(this.f2500b, str, str2, str3);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onReceivedSslError(IX5WebViewBase iX5WebViewBase, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onReceivedSslError(this.f2500b, sslErrorHandler, sslError);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onScaleChanged(IX5WebViewBase iX5WebViewBase, float f, float f2) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onScaleChanged(this.f2500b, f, f2);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onTooManyRedirects(IX5WebViewBase iX5WebViewBase, Message message, Message message2) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onTooManyRedirects(this.f2500b, message, message2);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public void onUnhandledKeyEvent(IX5WebViewBase iX5WebViewBase, KeyEvent keyEvent) {
        this.f2500b.mo52051a(iX5WebViewBase);
        this.f2499a.onUnhandledKeyEvent(this.f2500b, keyEvent);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public WebResourceResponse shouldInterceptRequest(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest) {
        this.f2500b.mo52051a(iX5WebViewBase);
        return this.f2499a.shouldInterceptRequest(this.f2500b, webResourceRequest);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public WebResourceResponse shouldInterceptRequest(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest, Bundle bundle) {
        this.f2500b.mo52051a(iX5WebViewBase);
        return this.f2499a.shouldInterceptRequest(this.f2500b, webResourceRequest, bundle);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public WebResourceResponse shouldInterceptRequest(IX5WebViewBase iX5WebViewBase, String str) {
        this.f2500b.mo52051a(iX5WebViewBase);
        return this.f2499a.shouldInterceptRequest(this.f2500b, str);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public boolean shouldOverrideKeyEvent(IX5WebViewBase iX5WebViewBase, KeyEvent keyEvent) {
        this.f2500b.mo52051a(iX5WebViewBase);
        return this.f2499a.shouldOverrideKeyEvent(this.f2500b, keyEvent);
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public boolean shouldOverrideUrlLoading(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest) {
        String uri = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? null : webResourceRequest.getUrl().toString();
        if (uri == null || this.f2500b.showDebugView(uri)) {
            return true;
        }
        this.f2500b.mo52051a(iX5WebViewBase);
        boolean shouldOverrideUrlLoading = this.f2499a.shouldOverrideUrlLoading(this.f2500b, webResourceRequest);
        if (!shouldOverrideUrlLoading) {
            if (uri.startsWith("wtai://wp/mc;")) {
                this.f2500b.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(WebView.SCHEME_TEL + uri.substring(13))));
                return true;
            } else if (uri.startsWith(WebView.SCHEME_TEL)) {
                mo52317a(uri);
                return true;
            }
        }
        return shouldOverrideUrlLoading;
    }

    @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewClient, com.tencent.smtt.export.external.proxy.ProxyWebViewClient
    public boolean shouldOverrideUrlLoading(IX5WebViewBase iX5WebViewBase, String str) {
        if (str == null || this.f2500b.showDebugView(str)) {
            return true;
        }
        this.f2500b.mo52051a(iX5WebViewBase);
        boolean shouldOverrideUrlLoading = this.f2499a.shouldOverrideUrlLoading(this.f2500b, str);
        if (!shouldOverrideUrlLoading) {
            if (str.startsWith("wtai://wp/mc;")) {
                this.f2500b.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(WebView.SCHEME_TEL + str.substring(13))));
                return true;
            } else if (str.startsWith(WebView.SCHEME_TEL)) {
                mo52317a(str);
                return true;
            }
        }
        return shouldOverrideUrlLoading;
    }
}
