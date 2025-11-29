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

class i extends X5ProxyWebViewClient {
    private static String c;
    private WebViewClient a;
    private WebView b;

    public i(IX5WebViewClient iX5WebViewClient, WebView webView, WebViewClient webViewClient) {
        super(iX5WebViewClient);
        this.b = webView;
        this.a = webViewClient;
    }

    public void a(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(this.b.c(), 0, 0, str, bitmap);
    }

    public void a(String str) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(str));
        intent.addFlags(268435456);
        try {
            if (this.b.getContext() != null) {
                this.b.getContext().startActivity(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void countPVContentCacheCallBack(String str) {
        WebView webView = this.b;
        webView.a++;
    }

    public void doUpdateVisitedHistory(IX5WebViewBase iX5WebViewBase, String str, boolean z) {
        this.b.a(iX5WebViewBase);
        this.a.doUpdateVisitedHistory(this.b, str, z);
    }

    public void onDetectedBlankScreen(IX5WebViewBase iX5WebViewBase, String str, int i) {
        this.b.a(iX5WebViewBase);
        this.a.onDetectedBlankScreen(str, i);
    }

    public void onFormResubmission(IX5WebViewBase iX5WebViewBase, Message message, Message message2) {
        this.b.a(iX5WebViewBase);
        this.a.onFormResubmission(this.b, message, message2);
    }

    public void onLoadResource(IX5WebViewBase iX5WebViewBase, String str) {
        this.b.a(iX5WebViewBase);
        this.a.onLoadResource(this.b, str);
    }

    public void onPageCommitVisible(IX5WebViewBase iX5WebViewBase, String str) {
        this.b.a(iX5WebViewBase);
        this.a.onPageCommitVisible(this.b, str);
    }

    public void onPageFinished(com.tencent.smtt.export.external.interfaces.IX5WebViewBase r1, int r2, int r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.i.onPageFinished(com.tencent.smtt.export.external.interfaces.IX5WebViewBase, int, int, java.lang.String):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = c;
        if (r0 != 0) goto L_0x0014;
        r0 = com.tencent.smtt.utils.n.a();
        if (r0 == 0) goto L_0x0014;
        r1 = 0;
        r0.a(r1);
        r0 = java.lang.Boolean.toString(r1);
        c = r0;
        r0 = r3.b;
        r0.a(r4);
        r0 = r3.b;
        r1 = r0.a;
        r2 = 1;
        r1 = r1 + r2;
        r0.a = r1;
        r1 = r3.a;
        r1.onPageFinished(r0, r7);
        r0 = r4.getView();
        r0 = r0.getContext();
        r0 = r0.getApplicationInfo();
        r0 = r0.packageName;
        r1 = "com.qzone";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x0049;
        r0 = r3.b;
        r1 = r4.getView();
        r1 = r1.getContext();
        r0.a(r1);
        r0 = r4.getView();
        r0 = r0.getContext();
        r1 = "SmttWebViewClient";
        com.tencent.smtt.utils.TbsLog.app_extra(r1, r0);
        super.onPageFinished(r4, r5, r6, r7);
        goto L_0x005b;
        com.tencent.smtt.sdk.WebView.d();
        r4 = com.tencent.smtt.sdk.TbsShareManager.mHasQueryed;
        if (r4 != 0) goto L_0x0085;
        r4 = r3.b;
        r4 = r4.getContext();
        if (r4 == 0) goto L_0x0085;
        r4 = r3.b;
        r4 = r4.getContext();
        r4 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r4);
        if (r4 == 0) goto L_0x0085;
        com.tencent.smtt.sdk.TbsShareManager.mHasQueryed = r2;
        r4 = new java.lang.Thread;
        r5 = new com.tencent.smtt.sdk.i$1;
        r5.<init>(r3);
        r4.<init>(r5);
        r4.start();
        r4 = r3.b;
        r4 = r4.getContext();
        if (r4 == 0) goto L_0x00b7;
        r4 = r3.b;
        r4 = r4.getContext();
        r4 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r4);
        r4 = r4.getShouldUploadEventReport();
        if (r4 != 0) goto L_0x00b7;
        r4 = r3.b;
        r4 = r4.getContext();
        r4 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r4);
        r4.setShouldUploadEventReport(r2);
        r4 = r3.b;
        r4 = r4.getContext();
        r4 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r4);
        r4.dailyReport();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.i.onPageFinished(com.tencent.smtt.export.external.interfaces.IX5WebViewBase, int, int, java.lang.String):void");
    }

    public void onPageFinished(IX5WebViewBase iX5WebViewBase, String str) {
        onPageFinished(iX5WebViewBase, 0, 0, str);
    }

    public void onPageStarted(IX5WebViewBase iX5WebViewBase, int i, int i2, String str, Bitmap bitmap) {
        this.b.a(iX5WebViewBase);
        this.a.onPageStarted(this.b, str, bitmap);
    }

    public void onPageStarted(IX5WebViewBase iX5WebViewBase, String str, Bitmap bitmap) {
        onPageStarted(iX5WebViewBase, 0, 0, str, bitmap);
    }

    public void onReceivedClientCertRequest(IX5WebViewBase iX5WebViewBase, ClientCertRequest clientCertRequest) {
        this.b.a(iX5WebViewBase);
        this.a.onReceivedClientCertRequest(this.b, clientCertRequest);
    }

    public void onReceivedError(IX5WebViewBase iX5WebViewBase, int i, String str, String str2) {
        if (i < -15) {
            if (i == -17) {
                i = -1;
            } else {
                return;
            }
        }
        this.b.a(iX5WebViewBase);
        this.a.onReceivedError(this.b, i, str, str2);
    }

    public void onReceivedError(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.b.a(iX5WebViewBase);
        this.a.onReceivedError(this.b, webResourceRequest, webResourceError);
    }

    public void onReceivedHttpAuthRequest(IX5WebViewBase iX5WebViewBase, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.b.a(iX5WebViewBase);
        this.a.onReceivedHttpAuthRequest(this.b, httpAuthHandler, str, str2);
    }

    public void onReceivedHttpError(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.b.a(iX5WebViewBase);
        this.a.onReceivedHttpError(this.b, webResourceRequest, webResourceResponse);
    }

    public void onReceivedLoginRequest(IX5WebViewBase iX5WebViewBase, String str, String str2, String str3) {
        this.b.a(iX5WebViewBase);
        this.a.onReceivedLoginRequest(this.b, str, str2, str3);
    }

    public void onReceivedSslError(IX5WebViewBase iX5WebViewBase, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.b.a(iX5WebViewBase);
        this.a.onReceivedSslError(this.b, sslErrorHandler, sslError);
    }

    public void onScaleChanged(IX5WebViewBase iX5WebViewBase, float f, float f2) {
        this.b.a(iX5WebViewBase);
        this.a.onScaleChanged(this.b, f, f2);
    }

    public void onTooManyRedirects(IX5WebViewBase iX5WebViewBase, Message message, Message message2) {
        this.b.a(iX5WebViewBase);
        this.a.onTooManyRedirects(this.b, message, message2);
    }

    public void onUnhandledKeyEvent(IX5WebViewBase iX5WebViewBase, KeyEvent keyEvent) {
        this.b.a(iX5WebViewBase);
        this.a.onUnhandledKeyEvent(this.b, keyEvent);
    }

    public WebResourceResponse shouldInterceptRequest(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest) {
        this.b.a(iX5WebViewBase);
        return this.a.shouldInterceptRequest(this.b, webResourceRequest);
    }

    public WebResourceResponse shouldInterceptRequest(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest, Bundle bundle) {
        this.b.a(iX5WebViewBase);
        return this.a.shouldInterceptRequest(this.b, webResourceRequest, bundle);
    }

    public WebResourceResponse shouldInterceptRequest(IX5WebViewBase iX5WebViewBase, String str) {
        this.b.a(iX5WebViewBase);
        return this.a.shouldInterceptRequest(this.b, str);
    }

    public boolean shouldOverrideKeyEvent(IX5WebViewBase iX5WebViewBase, KeyEvent keyEvent) {
        this.b.a(iX5WebViewBase);
        return this.a.shouldOverrideKeyEvent(this.b, keyEvent);
    }

    public boolean shouldOverrideUrlLoading(IX5WebViewBase iX5WebViewBase, WebResourceRequest webResourceRequest) {
        String uri = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? null : webResourceRequest.getUrl().toString();
        if (uri != null) {
            if (!this.b.showDebugView(uri)) {
                this.b.a(iX5WebViewBase);
                boolean shouldOverrideUrlLoading = this.a.shouldOverrideUrlLoading(this.b, webResourceRequest);
                if (!shouldOverrideUrlLoading) {
                    boolean startsWith = uri.startsWith("wtai://wp/mc;");
                    String str = WebView.SCHEME_TEL;
                    if (startsWith) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(uri.substring(13));
                        this.b.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(stringBuilder.toString())));
                        return true;
                    } else if (uri.startsWith(str)) {
                        a(uri);
                        return true;
                    }
                }
                return shouldOverrideUrlLoading;
            }
        }
        return true;
    }

    public boolean shouldOverrideUrlLoading(IX5WebViewBase iX5WebViewBase, String str) {
        if (str != null) {
            if (!this.b.showDebugView(str)) {
                this.b.a(iX5WebViewBase);
                boolean shouldOverrideUrlLoading = this.a.shouldOverrideUrlLoading(this.b, str);
                if (!shouldOverrideUrlLoading) {
                    boolean startsWith = str.startsWith("wtai://wp/mc;");
                    String str2 = WebView.SCHEME_TEL;
                    if (startsWith) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append(str.substring(13));
                        this.b.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(stringBuilder.toString())));
                        return true;
                    } else if (str.startsWith(str2)) {
                        a(str);
                        return true;
                    }
                }
                return shouldOverrideUrlLoading;
            }
        }
        return true;
    }
}
