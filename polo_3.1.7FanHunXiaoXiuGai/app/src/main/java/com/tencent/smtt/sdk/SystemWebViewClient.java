package com.tencent.smtt.sdk;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tencent.smtt.export.external.interfaces.ClientCertRequest;
import com.tencent.smtt.export.external.interfaces.HttpAuthHandler;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebViewClient;
import com.tencent.smtt.utils.C3815i;
import com.tencent.smtt.utils.C3821n;
import com.tencent.smtt.utils.TbsLog;
import java.io.InputStream;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Map;

@SuppressLint({"NewApi", "Override"})
/* loaded from: classes2.dex */
public class SystemWebViewClient extends WebViewClient {

    /* renamed from: c */
    public static String f10854c;

    /* renamed from: a */
    public WebViewClient f10855a;

    /* renamed from: b */
    public WebView f10856b;

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$a */
    /* loaded from: classes2.dex */
    public static class C3674a extends ClientCertRequest {

        /* renamed from: a */
        public android.webkit.ClientCertRequest f10862a;

        public C3674a(android.webkit.ClientCertRequest clientCertRequest) {
            this.f10862a = clientCertRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void cancel() {
            this.f10862a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String getHost() {
            return this.f10862a.getHost();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String[] getKeyTypes() {
            return this.f10862a.getKeyTypes();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public int getPort() {
            return this.f10862a.getPort();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public Principal[] getPrincipals() {
            return this.f10862a.getPrincipals();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void ignore() {
            this.f10862a.ignore();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
            this.f10862a.proceed(privateKey, x509CertificateArr);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$b */
    /* loaded from: classes2.dex */
    public static class C3675b implements HttpAuthHandler {

        /* renamed from: a */
        public android.webkit.HttpAuthHandler f10863a;

        public C3675b(android.webkit.HttpAuthHandler httpAuthHandler) {
            this.f10863a = httpAuthHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void cancel() {
            this.f10863a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void proceed(String str, String str2) {
            this.f10863a.proceed(str, str2);
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public boolean useHttpAuthUsernamePassword() {
            return this.f10863a.useHttpAuthUsernamePassword();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$c */
    /* loaded from: classes2.dex */
    public static class C3676c implements SslErrorHandler {

        /* renamed from: a */
        public android.webkit.SslErrorHandler f10864a;

        public C3676c(android.webkit.SslErrorHandler sslErrorHandler) {
            this.f10864a = sslErrorHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void cancel() {
            this.f10864a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void proceed() {
            this.f10864a.proceed();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$d */
    /* loaded from: classes2.dex */
    public static class C3677d implements SslError {

        /* renamed from: a */
        public android.net.http.SslError f10865a;

        public C3677d(android.net.http.SslError sslError) {
            this.f10865a = sslError;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean addError(int i) {
            return this.f10865a.addError(i);
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public SslCertificate getCertificate() {
            return this.f10865a.getCertificate();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public int getPrimaryError() {
            return this.f10865a.getPrimaryError();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public String getUrl() {
            return this.f10865a.getUrl();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean hasError(int i) {
            return this.f10865a.hasError(i);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$e */
    /* loaded from: classes2.dex */
    public static class C3678e implements WebResourceRequest {

        /* renamed from: a */
        public String f10866a;

        /* renamed from: b */
        public boolean f10867b;

        /* renamed from: c */
        public boolean f10868c;

        /* renamed from: d */
        public boolean f10869d;

        /* renamed from: e */
        public String f10870e;

        /* renamed from: f */
        public Map<String, String> f10871f;

        public C3678e(String str, boolean z, boolean z2, boolean z3, String str2, Map<String, String> map) {
            this.f10866a = str;
            this.f10867b = z;
            this.f10868c = z2;
            this.f10869d = z3;
            this.f10870e = str2;
            this.f10871f = map;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f10870e;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.f10871f;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return Uri.parse(this.f10866a);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.f10869d;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.f10867b;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            return this.f10868c;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$f */
    /* loaded from: classes2.dex */
    public static class C3679f implements WebResourceRequest {

        /* renamed from: a */
        public android.webkit.WebResourceRequest f10872a;

        public C3679f(android.webkit.WebResourceRequest webResourceRequest) {
            this.f10872a = webResourceRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f10872a.getMethod();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.f10872a.getRequestHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return this.f10872a.getUrl();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.f10872a.hasGesture();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.f10872a.isForMainFrame();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            if (Build.VERSION.SDK_INT >= 24) {
                Object a = C3815i.m11239a(this.f10872a, "isRedirect");
                if (a instanceof Boolean) {
                    return ((Boolean) a).booleanValue();
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$g */
    /* loaded from: classes2.dex */
    public static class C3680g extends WebResourceResponse {

        /* renamed from: a */
        public android.webkit.WebResourceResponse f10873a;

        public C3680g(android.webkit.WebResourceResponse webResourceResponse) {
            this.f10873a = webResourceResponse;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public InputStream getData() {
            return this.f10873a.getData();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getEncoding() {
            return this.f10873a.getEncoding();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getMimeType() {
            return this.f10873a.getMimeType();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getReasonPhrase() {
            return this.f10873a.getReasonPhrase();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public Map<String, String> getResponseHeaders() {
            return this.f10873a.getResponseHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public int getStatusCode() {
            return this.f10873a.getStatusCode();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setData(InputStream inputStream) {
            this.f10873a.setData(inputStream);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setEncoding(String str) {
            this.f10873a.setEncoding(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setMimeType(String str) {
            this.f10873a.setMimeType(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setResponseHeaders(Map<String, String> map) {
            this.f10873a.setResponseHeaders(map);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setStatusCodeAndReasonPhrase(int i, String str) {
            this.f10873a.setStatusCodeAndReasonPhrase(i, str);
        }
    }

    public SystemWebViewClient(WebView webView, WebViewClient webViewClient) {
        this.f10856b = webView;
        this.f10855a = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        this.f10856b.m11852a(webView);
        this.f10855a.doUpdateVisitedHistory(this.f10856b, str, z);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f10856b.m11852a(webView);
        this.f10855a.onFormResubmission(this.f10856b, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        this.f10856b.m11852a(webView);
        this.f10855a.onLoadResource(this.f10856b, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        this.f10856b.m11852a(webView);
        this.f10855a.onPageCommitVisible(this.f10856b, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C3821n a;
        if (f10854c == null && (a = C3821n.m11206a()) != null) {
            a.m11204a(true);
            f10854c = Boolean.toString(true);
        }
        this.f10856b.m11852a(webView);
        WebView webView2 = this.f10856b;
        webView2.f11022a++;
        this.f10855a.onPageFinished(webView2, str);
        if (TbsConfig.APP_QZONE.equals(webView.getContext().getApplicationInfo().packageName)) {
            this.f10856b.m11855a(webView.getContext());
        }
        TbsLog.app_extra("SystemWebViewClient", webView.getContext());
        WebView.m11842d();
        if (!TbsShareManager.mHasQueryed && this.f10856b.getContext() != null && TbsShareManager.isThirdPartyApp(this.f10856b.getContext())) {
            TbsShareManager.mHasQueryed = true;
            new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.SystemWebViewClient.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!TbsShareManager.forceLoadX5FromTBSDemo(SystemWebViewClient.this.f10856b.getContext()) && TbsDownloader.needDownload(SystemWebViewClient.this.f10856b.getContext(), false)) {
                        TbsDownloader.startDownload(SystemWebViewClient.this.f10856b.getContext());
                    }
                }
            }).start();
        }
        if (this.f10856b.getContext() != null && !TbsLogReport.getInstance(this.f10856b.getContext()).getShouldUploadEventReport()) {
            TbsLogReport.getInstance(this.f10856b.getContext()).setShouldUploadEventReport(true);
            TbsLogReport.getInstance(this.f10856b.getContext()).dailyReport();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f10856b.m11852a(webView);
        this.f10855a.onPageStarted(this.f10856b, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, android.webkit.ClientCertRequest clientCertRequest) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f10856b.m11852a(webView);
            this.f10855a.onReceivedClientCertRequest(this.f10856b, new C3674a(clientCertRequest));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f10856b.m11852a(webView);
        this.f10855a.onReceivedError(this.f10856b, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, android.webkit.WebResourceRequest webResourceRequest, final WebResourceError webResourceError) {
        this.f10856b.m11852a(webView);
        com.tencent.smtt.export.external.interfaces.WebResourceError webResourceError2 = null;
        C3679f fVar = webResourceRequest != null ? new C3679f(webResourceRequest) : null;
        if (webResourceError != null) {
            webResourceError2 = new com.tencent.smtt.export.external.interfaces.WebResourceError() { // from class: com.tencent.smtt.sdk.SystemWebViewClient.2
                @Override // com.tencent.smtt.export.external.interfaces.WebResourceError
                public CharSequence getDescription() {
                    return webResourceError.getDescription();
                }

                @Override // com.tencent.smtt.export.external.interfaces.WebResourceError
                public int getErrorCode() {
                    return webResourceError.getErrorCode();
                }
            };
        }
        this.f10855a.onReceivedError(this.f10856b, fVar, webResourceError2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, android.webkit.HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f10856b.m11852a(webView);
        this.f10855a.onReceivedHttpAuthRequest(this.f10856b, new C3675b(httpAuthHandler), str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, android.webkit.WebResourceRequest webResourceRequest, android.webkit.WebResourceResponse webResourceResponse) {
        this.f10856b.m11852a(webView);
        this.f10855a.onReceivedHttpError(this.f10856b, new C3679f(webResourceRequest), new C3680g(webResourceResponse));
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(12)
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 12) {
            this.f10856b.m11852a(webView);
            this.f10855a.onReceivedLoginRequest(this.f10856b, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(8)
    public void onReceivedSslError(WebView webView, android.webkit.SslErrorHandler sslErrorHandler, android.net.http.SslError sslError) {
        if (Build.VERSION.SDK_INT >= 8) {
            this.f10856b.m11852a(webView);
            this.f10855a.onReceivedSslError(this.f10856b, new C3676c(sslErrorHandler), new C3677d(sslError));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
        this.f10856b.m11852a(webView);
        return this.f10855a.onRenderProcessGone(this.f10856b, new WebViewClient.AbstractC3704a() { // from class: com.tencent.smtt.sdk.SystemWebViewClient.3
        });
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        this.f10856b.m11852a(webView);
        this.f10855a.onScaleChanged(this.f10856b, f, f2);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        this.f10856b.m11852a(webView);
        this.f10855a.onTooManyRedirects(this.f10856b, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f10856b.m11852a(webView);
        this.f10855a.onUnhandledKeyEvent(this.f10856b, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView r10, android.webkit.WebResourceRequest r11) {
        /*
            r9 = this;
            int r10 = android.os.Build.VERSION.SDK_INT
            r0 = 0
            r1 = 21
            if (r10 >= r1) goto L_0x0008
            return r0
        L_0x0008:
            if (r11 != 0) goto L_0x000b
            return r0
        L_0x000b:
            r1 = 0
            r2 = 24
            if (r10 < r2) goto L_0x0022
            java.lang.String r10 = "isRedirect"
            java.lang.Object r10 = com.tencent.smtt.utils.C3815i.m11239a(r11, r10)
            boolean r2 = r10 instanceof java.lang.Boolean
            if (r2 == 0) goto L_0x0022
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r1 = r10.booleanValue()
            r5 = r1
            goto L_0x0023
        L_0x0022:
            r5 = 0
        L_0x0023:
            com.tencent.smtt.sdk.SystemWebViewClient$e r10 = new com.tencent.smtt.sdk.SystemWebViewClient$e
            android.net.Uri r1 = r11.getUrl()
            java.lang.String r3 = r1.toString()
            boolean r4 = r11.isForMainFrame()
            boolean r6 = r11.hasGesture()
            java.lang.String r7 = r11.getMethod()
            java.util.Map r8 = r11.getRequestHeaders()
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.tencent.smtt.sdk.WebViewClient r11 = r9.f10855a
            com.tencent.smtt.sdk.WebView r1 = r9.f10856b
            com.tencent.smtt.export.external.interfaces.WebResourceResponse r10 = r11.shouldInterceptRequest(r1, r10)
            if (r10 != 0) goto L_0x004c
            return r0
        L_0x004c:
            android.webkit.WebResourceResponse r11 = new android.webkit.WebResourceResponse
            java.lang.String r0 = r10.getMimeType()
            java.lang.String r1 = r10.getEncoding()
            java.io.InputStream r2 = r10.getData()
            r11.<init>(r0, r1, r2)
            java.util.Map r0 = r10.getResponseHeaders()
            r11.setResponseHeaders(r0)
            int r0 = r10.getStatusCode()
            java.lang.String r10 = r10.getReasonPhrase()
            int r1 = r11.getStatusCode()
            if (r0 != r1) goto L_0x007e
            if (r10 == 0) goto L_0x0081
            java.lang.String r1 = r11.getReasonPhrase()
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L_0x0081
        L_0x007e:
            r11.setStatusCodeAndReasonPhrase(r0, r10)
        L_0x0081:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.SystemWebViewClient.shouldInterceptRequest(android.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public android.webkit.WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse shouldInterceptRequest;
        if (Build.VERSION.SDK_INT >= 11 && (shouldInterceptRequest = this.f10855a.shouldInterceptRequest(this.f10856b, str)) != null) {
            return new android.webkit.WebResourceResponse(shouldInterceptRequest.getMimeType(), shouldInterceptRequest.getEncoding(), shouldInterceptRequest.getData());
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f10856b.m11852a(webView);
        return this.f10855a.shouldOverrideKeyEvent(this.f10856b, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, android.webkit.WebResourceRequest webResourceRequest) {
        boolean z;
        String uri = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? null : webResourceRequest.getUrl().toString();
        if (uri == null || this.f10856b.showDebugView(uri)) {
            return true;
        }
        this.f10856b.m11852a(webView);
        if (Build.VERSION.SDK_INT >= 24) {
            Object a = C3815i.m11239a(webResourceRequest, "isRedirect");
            if (a instanceof Boolean) {
                z = ((Boolean) a).booleanValue();
                return this.f10855a.shouldOverrideUrlLoading(this.f10856b, new C3678e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
            }
        }
        z = false;
        return this.f10855a.shouldOverrideUrlLoading(this.f10856b, new C3678e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str == null || this.f10856b.showDebugView(str)) {
            return true;
        }
        this.f10856b.m11852a(webView);
        return this.f10855a.shouldOverrideUrlLoading(this.f10856b, str);
    }
}
