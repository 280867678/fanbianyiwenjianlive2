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
import com.tencent.smtt.utils.C4902i;
import com.tencent.smtt.utils.C4908n;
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
    public static String f33270c;

    /* renamed from: a */
    public WebViewClient f33271a;

    /* renamed from: b */
    public WebView f33272b;

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$a */
    /* loaded from: classes2.dex */
    private static class C4776a extends ClientCertRequest {

        /* renamed from: a */
        public android.webkit.ClientCertRequest f33278a;

        public C4776a(android.webkit.ClientCertRequest clientCertRequest) {
            this.f33278a = clientCertRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void cancel() {
            this.f33278a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String getHost() {
            return this.f33278a.getHost();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String[] getKeyTypes() {
            return this.f33278a.getKeyTypes();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public int getPort() {
            return this.f33278a.getPort();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public Principal[] getPrincipals() {
            return this.f33278a.getPrincipals();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void ignore() {
            this.f33278a.ignore();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
            this.f33278a.proceed(privateKey, x509CertificateArr);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$b */
    /* loaded from: classes2.dex */
    private static class C4777b implements HttpAuthHandler {

        /* renamed from: a */
        public android.webkit.HttpAuthHandler f33279a;

        public C4777b(android.webkit.HttpAuthHandler httpAuthHandler) {
            this.f33279a = httpAuthHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void cancel() {
            this.f33279a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void proceed(String str, String str2) {
            this.f33279a.proceed(str, str2);
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public boolean useHttpAuthUsernamePassword() {
            return this.f33279a.useHttpAuthUsernamePassword();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$c */
    /* loaded from: classes2.dex */
    private static class C4778c implements SslErrorHandler {

        /* renamed from: a */
        public android.webkit.SslErrorHandler f33280a;

        public C4778c(android.webkit.SslErrorHandler sslErrorHandler) {
            this.f33280a = sslErrorHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void cancel() {
            this.f33280a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void proceed() {
            this.f33280a.proceed();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$d */
    /* loaded from: classes2.dex */
    private static class C4779d implements SslError {

        /* renamed from: a */
        public android.net.http.SslError f33281a;

        public C4779d(android.net.http.SslError sslError) {
            this.f33281a = sslError;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean addError(int i) {
            return this.f33281a.addError(i);
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public SslCertificate getCertificate() {
            return this.f33281a.getCertificate();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public int getPrimaryError() {
            return this.f33281a.getPrimaryError();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public String getUrl() {
            return this.f33281a.getUrl();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean hasError(int i) {
            return this.f33281a.hasError(i);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$e */
    /* loaded from: classes2.dex */
    static class C4780e implements WebResourceRequest {

        /* renamed from: a */
        public String f33282a;

        /* renamed from: b */
        public boolean f33283b;

        /* renamed from: c */
        public boolean f33284c;

        /* renamed from: d */
        public boolean f33285d;

        /* renamed from: e */
        public String f33286e;

        /* renamed from: f */
        public Map<String, String> f33287f;

        public C4780e(String str, boolean z, boolean z2, boolean z3, String str2, Map<String, String> map) {
            this.f33282a = str;
            this.f33283b = z;
            this.f33284c = z2;
            this.f33285d = z3;
            this.f33286e = str2;
            this.f33287f = map;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f33286e;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.f33287f;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return Uri.parse(this.f33282a);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.f33285d;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.f33283b;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            return this.f33284c;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$f */
    /* loaded from: classes2.dex */
    private static class C4781f implements WebResourceRequest {

        /* renamed from: a */
        public android.webkit.WebResourceRequest f33288a;

        public C4781f(android.webkit.WebResourceRequest webResourceRequest) {
            this.f33288a = webResourceRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f33288a.getMethod();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.f33288a.getRequestHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return this.f33288a.getUrl();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.f33288a.hasGesture();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.f33288a.isForMainFrame();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            if (Build.VERSION.SDK_INT >= 24) {
                Object a = C4902i.m7520a(this.f33288a, "isRedirect");
                if (a instanceof Boolean) {
                    return ((Boolean) a).booleanValue();
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$g */
    /* loaded from: classes2.dex */
    private static class C4782g extends WebResourceResponse {

        /* renamed from: a */
        public android.webkit.WebResourceResponse f33289a;

        public C4782g(android.webkit.WebResourceResponse webResourceResponse) {
            this.f33289a = webResourceResponse;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public InputStream getData() {
            return this.f33289a.getData();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getEncoding() {
            return this.f33289a.getEncoding();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getMimeType() {
            return this.f33289a.getMimeType();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getReasonPhrase() {
            return this.f33289a.getReasonPhrase();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public Map<String, String> getResponseHeaders() {
            return this.f33289a.getResponseHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public int getStatusCode() {
            return this.f33289a.getStatusCode();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setData(InputStream inputStream) {
            this.f33289a.setData(inputStream);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setEncoding(String str) {
            this.f33289a.setEncoding(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setMimeType(String str) {
            this.f33289a.setMimeType(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setResponseHeaders(Map<String, String> map) {
            this.f33289a.setResponseHeaders(map);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setStatusCodeAndReasonPhrase(int i, String str) {
            this.f33289a.setStatusCodeAndReasonPhrase(i, str);
        }
    }

    public SystemWebViewClient(WebView webView, WebViewClient webViewClient) {
        this.f33272b = webView;
        this.f33271a = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        this.f33272b.m8073a(webView);
        this.f33271a.doUpdateVisitedHistory(this.f33272b, str, z);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f33272b.m8073a(webView);
        this.f33271a.onFormResubmission(this.f33272b, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        this.f33272b.m8073a(webView);
        this.f33271a.onLoadResource(this.f33272b, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        this.f33272b.m8073a(webView);
        this.f33271a.onPageCommitVisible(this.f33272b, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C4908n a;
        if (f33270c == null && (a = C4908n.m7488a()) != null) {
            a.m7486a(true);
            f33270c = Boolean.toString(true);
        }
        this.f33272b.m8073a(webView);
        WebView webView2 = this.f33272b;
        webView2.f33437a++;
        this.f33271a.onPageFinished(webView2, str);
        if (TbsConfig.APP_QZONE.equals(webView.getContext().getApplicationInfo().packageName)) {
            this.f33272b.m8076a(webView.getContext());
        }
        TbsLog.app_extra("SystemWebViewClient", webView.getContext());
        WebView.m8063d();
        if (!TbsShareManager.mHasQueryed && this.f33272b.getContext() != null && TbsShareManager.isThirdPartyApp(this.f33272b.getContext())) {
            TbsShareManager.mHasQueryed = true;
            new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.SystemWebViewClient.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!TbsShareManager.forceLoadX5FromTBSDemo(SystemWebViewClient.this.f33272b.getContext()) && TbsDownloader.needDownload(SystemWebViewClient.this.f33272b.getContext(), false)) {
                        TbsDownloader.startDownload(SystemWebViewClient.this.f33272b.getContext());
                    }
                }
            }).start();
        }
        if (this.f33272b.getContext() != null && !TbsLogReport.getInstance(this.f33272b.getContext()).getShouldUploadEventReport()) {
            TbsLogReport.getInstance(this.f33272b.getContext()).setShouldUploadEventReport(true);
            TbsLogReport.getInstance(this.f33272b.getContext()).dailyReport();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f33272b.m8073a(webView);
        this.f33271a.onPageStarted(this.f33272b, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, android.webkit.ClientCertRequest clientCertRequest) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f33272b.m8073a(webView);
            this.f33271a.onReceivedClientCertRequest(this.f33272b, new C4776a(clientCertRequest));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f33272b.m8073a(webView);
        this.f33271a.onReceivedError(this.f33272b, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, android.webkit.WebResourceRequest webResourceRequest, final WebResourceError webResourceError) {
        this.f33272b.m8073a(webView);
        com.tencent.smtt.export.external.interfaces.WebResourceError webResourceError2 = null;
        C4781f fVar = webResourceRequest != null ? new C4781f(webResourceRequest) : null;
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
        this.f33271a.onReceivedError(this.f33272b, fVar, webResourceError2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, android.webkit.HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f33272b.m8073a(webView);
        this.f33271a.onReceivedHttpAuthRequest(this.f33272b, new C4777b(httpAuthHandler), str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, android.webkit.WebResourceRequest webResourceRequest, android.webkit.WebResourceResponse webResourceResponse) {
        this.f33272b.m8073a(webView);
        this.f33271a.onReceivedHttpError(this.f33272b, new C4781f(webResourceRequest), new C4782g(webResourceResponse));
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(12)
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 12) {
            this.f33272b.m8073a(webView);
            this.f33271a.onReceivedLoginRequest(this.f33272b, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(8)
    public void onReceivedSslError(WebView webView, android.webkit.SslErrorHandler sslErrorHandler, android.net.http.SslError sslError) {
        if (Build.VERSION.SDK_INT >= 8) {
            this.f33272b.m8073a(webView);
            this.f33271a.onReceivedSslError(this.f33272b, new C4778c(sslErrorHandler), new C4779d(sslError));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
        this.f33272b.m8073a(webView);
        return this.f33271a.onRenderProcessGone(this.f33272b, new WebViewClient.AbstractC4805a() { // from class: com.tencent.smtt.sdk.SystemWebViewClient.3
        });
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        this.f33272b.m8073a(webView);
        this.f33271a.onScaleChanged(this.f33272b, f, f2);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        this.f33272b.m8073a(webView);
        this.f33271a.onTooManyRedirects(this.f33272b, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f33272b.m8073a(webView);
        this.f33271a.onUnhandledKeyEvent(this.f33272b, keyEvent);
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
            if (r10 >= r1) goto L8
            return r0
        L8:
            if (r11 != 0) goto Lb
            return r0
        Lb:
            r1 = 0
            r2 = 24
            if (r10 < r2) goto L22
            java.lang.String r10 = "isRedirect"
            java.lang.Object r10 = com.tencent.smtt.utils.C4902i.m7520a(r11, r10)
            boolean r2 = r10 instanceof java.lang.Boolean
            if (r2 == 0) goto L22
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r1 = r10.booleanValue()
            r5 = r1
            goto L23
        L22:
            r5 = 0
        L23:
            com.tencent.smtt.sdk.SystemWebViewClient$e r10 = new com.tencent.smtt.sdk.SystemWebViewClient$e
            android.net.Uri r1 = r11.getUrl()
            java.lang.String r3 = r1.toString()
            boolean r4 = r11.isForMainFrame()
            boolean r6 = r11.hasGesture()
            java.lang.String r7 = r11.getMethod()
            java.util.Map r8 = r11.getRequestHeaders()
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.tencent.smtt.sdk.WebViewClient r11 = r9.f33271a
            com.tencent.smtt.sdk.WebView r1 = r9.f33272b
            com.tencent.smtt.export.external.interfaces.WebResourceResponse r10 = r11.shouldInterceptRequest(r1, r10)
            if (r10 != 0) goto L4c
            return r0
        L4c:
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
            if (r0 != r1) goto L7e
            if (r10 == 0) goto L81
            java.lang.String r1 = r11.getReasonPhrase()
            boolean r1 = r10.equals(r1)
            if (r1 != 0) goto L81
        L7e:
            r11.setStatusCodeAndReasonPhrase(r0, r10)
        L81:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.SystemWebViewClient.shouldInterceptRequest(android.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public android.webkit.WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse shouldInterceptRequest;
        if (Build.VERSION.SDK_INT >= 11 && (shouldInterceptRequest = this.f33271a.shouldInterceptRequest(this.f33272b, str)) != null) {
            return new android.webkit.WebResourceResponse(shouldInterceptRequest.getMimeType(), shouldInterceptRequest.getEncoding(), shouldInterceptRequest.getData());
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f33272b.m8073a(webView);
        return this.f33271a.shouldOverrideKeyEvent(this.f33272b, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, android.webkit.WebResourceRequest webResourceRequest) {
        boolean z;
        String uri = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? null : webResourceRequest.getUrl().toString();
        if (uri == null || this.f33272b.showDebugView(uri)) {
            return true;
        }
        this.f33272b.m8073a(webView);
        if (Build.VERSION.SDK_INT >= 24) {
            Object a = C4902i.m7520a(webResourceRequest, "isRedirect");
            if (a instanceof Boolean) {
                z = ((Boolean) a).booleanValue();
                return this.f33271a.shouldOverrideUrlLoading(this.f33272b, new C4780e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
            }
        }
        z = false;
        return this.f33271a.shouldOverrideUrlLoading(this.f33272b, new C4780e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str == null || this.f33272b.showDebugView(str)) {
            return true;
        }
        this.f33272b.m8073a(webView);
        return this.f33271a.shouldOverrideUrlLoading(this.f33272b, str);
    }
}
