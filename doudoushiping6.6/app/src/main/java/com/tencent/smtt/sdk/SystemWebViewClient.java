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
import com.tencent.smtt.utils.C13291i;
import com.tencent.smtt.utils.C13297n;
import com.tencent.smtt.utils.TbsLog;
import java.io.InputStream;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"NewApi", "Override"})
/* loaded from: classes3.dex */
public class SystemWebViewClient extends WebViewClient {

    /* renamed from: c */
    private static String f45906c;

    /* renamed from: a */
    private WebViewClient f45907a;

    /* renamed from: b */
    private WebView f45908b;

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$a */
    /* loaded from: classes5.dex */
    private static class C13150a extends ClientCertRequest {

        /* renamed from: a */
        private android.webkit.ClientCertRequest f45914a;

        public C13150a(android.webkit.ClientCertRequest clientCertRequest) {
            this.f45914a = clientCertRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void cancel() {
            this.f45914a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String getHost() {
            return this.f45914a.getHost();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String[] getKeyTypes() {
            return this.f45914a.getKeyTypes();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public int getPort() {
            return this.f45914a.getPort();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public Principal[] getPrincipals() {
            return this.f45914a.getPrincipals();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void ignore() {
            this.f45914a.ignore();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
            this.f45914a.proceed(privateKey, x509CertificateArr);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$b */
    /* loaded from: classes5.dex */
    private static class C13151b implements HttpAuthHandler {

        /* renamed from: a */
        private android.webkit.HttpAuthHandler f45915a;

        C13151b(android.webkit.HttpAuthHandler httpAuthHandler) {
            this.f45915a = httpAuthHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void cancel() {
            this.f45915a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void proceed(String str, String str2) {
            this.f45915a.proceed(str, str2);
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public boolean useHttpAuthUsernamePassword() {
            return this.f45915a.useHttpAuthUsernamePassword();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$c */
    /* loaded from: classes5.dex */
    private static class C13152c implements SslErrorHandler {

        /* renamed from: a */
        android.webkit.SslErrorHandler f45916a;

        C13152c(android.webkit.SslErrorHandler sslErrorHandler) {
            this.f45916a = sslErrorHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void cancel() {
            this.f45916a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void proceed() {
            this.f45916a.proceed();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$d */
    /* loaded from: classes5.dex */
    private static class C13153d implements SslError {

        /* renamed from: a */
        android.net.http.SslError f45917a;

        C13153d(android.net.http.SslError sslError) {
            this.f45917a = sslError;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean addError(int i) {
            return this.f45917a.addError(i);
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public SslCertificate getCertificate() {
            return this.f45917a.getCertificate();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public int getPrimaryError() {
            return this.f45917a.getPrimaryError();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public String getUrl() {
            return this.f45917a.getUrl();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean hasError(int i) {
            return this.f45917a.hasError(i);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$e */
    /* loaded from: classes5.dex */
    static class C13154e implements WebResourceRequest {

        /* renamed from: a */
        private String f45918a;

        /* renamed from: b */
        private boolean f45919b;

        /* renamed from: c */
        private boolean f45920c;

        /* renamed from: d */
        private boolean f45921d;

        /* renamed from: e */
        private String f45922e;

        /* renamed from: f */
        private Map<String, String> f45923f;

        public C13154e(String str, boolean z, boolean z2, boolean z3, String str2, Map<String, String> map) {
            this.f45918a = str;
            this.f45919b = z;
            this.f45920c = z2;
            this.f45921d = z3;
            this.f45922e = str2;
            this.f45923f = map;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f45922e;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.f45923f;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return Uri.parse(this.f45918a);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.f45921d;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.f45919b;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            return this.f45920c;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$f */
    /* loaded from: classes5.dex */
    private static class C13155f implements WebResourceRequest {

        /* renamed from: a */
        android.webkit.WebResourceRequest f45924a;

        C13155f(android.webkit.WebResourceRequest webResourceRequest) {
            this.f45924a = webResourceRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f45924a.getMethod();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.f45924a.getRequestHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return this.f45924a.getUrl();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.f45924a.hasGesture();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.f45924a.isForMainFrame();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            if (Build.VERSION.SDK_INT >= 24) {
                Object a = C13291i.m26500a(this.f45924a, "isRedirect");
                if (a instanceof Boolean) {
                    return ((Boolean) a).booleanValue();
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$g */
    /* loaded from: classes5.dex */
    private static class C13156g extends WebResourceResponse {

        /* renamed from: a */
        android.webkit.WebResourceResponse f45925a;

        public C13156g(android.webkit.WebResourceResponse webResourceResponse) {
            this.f45925a = webResourceResponse;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public InputStream getData() {
            return this.f45925a.getData();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getEncoding() {
            return this.f45925a.getEncoding();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getMimeType() {
            return this.f45925a.getMimeType();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getReasonPhrase() {
            return this.f45925a.getReasonPhrase();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public Map<String, String> getResponseHeaders() {
            return this.f45925a.getResponseHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public int getStatusCode() {
            return this.f45925a.getStatusCode();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setData(InputStream inputStream) {
            this.f45925a.setData(inputStream);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setEncoding(String str) {
            this.f45925a.setEncoding(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setMimeType(String str) {
            this.f45925a.setMimeType(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setResponseHeaders(Map<String, String> map) {
            this.f45925a.setResponseHeaders(map);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setStatusCodeAndReasonPhrase(int i, String str) {
            this.f45925a.setStatusCodeAndReasonPhrase(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemWebViewClient(WebView webView, WebViewClient webViewClient) {
        this.f45908b = webView;
        this.f45907a = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        this.f45908b.m27113a(webView);
        this.f45907a.doUpdateVisitedHistory(this.f45908b, str, z);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f45908b.m27113a(webView);
        this.f45907a.onFormResubmission(this.f45908b, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        this.f45908b.m27113a(webView);
        this.f45907a.onLoadResource(this.f45908b, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        this.f45908b.m27113a(webView);
        this.f45907a.onPageCommitVisible(this.f45908b, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C13297n a;
        if (f45906c == null && (a = C13297n.m26467a()) != null) {
            a.m26465a(true);
            f45906c = Boolean.toString(true);
        }
        this.f45908b.m27113a(webView);
        this.f45908b.f46074a++;
        this.f45907a.onPageFinished(this.f45908b, str);
        if (TbsConfig.APP_QZONE.equals(webView.getContext().getApplicationInfo().packageName)) {
            this.f45908b.m27116a(webView.getContext());
        }
        TbsLog.app_extra("SystemWebViewClient", webView.getContext());
        WebView.m27103d();
        if (!TbsShareManager.mHasQueryed && this.f45908b.getContext() != null && TbsShareManager.isThirdPartyApp(this.f45908b.getContext())) {
            TbsShareManager.mHasQueryed = true;
            new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.SystemWebViewClient.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!TbsShareManager.forceLoadX5FromTBSDemo(SystemWebViewClient.this.f45908b.getContext()) && TbsDownloader.needDownload(SystemWebViewClient.this.f45908b.getContext(), false)) {
                        TbsDownloader.startDownload(SystemWebViewClient.this.f45908b.getContext());
                    }
                }
            }).start();
        }
        if (this.f45908b.getContext() != null && !TbsLogReport.getInstance(this.f45908b.getContext()).getShouldUploadEventReport()) {
            TbsLogReport.getInstance(this.f45908b.getContext()).setShouldUploadEventReport(true);
            TbsLogReport.getInstance(this.f45908b.getContext()).dailyReport();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f45908b.m27113a(webView);
        this.f45907a.onPageStarted(this.f45908b, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, android.webkit.ClientCertRequest clientCertRequest) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f45908b.m27113a(webView);
            this.f45907a.onReceivedClientCertRequest(this.f45908b, new C13150a(clientCertRequest));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f45908b.m27113a(webView);
        this.f45907a.onReceivedError(this.f45908b, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, android.webkit.WebResourceRequest webResourceRequest, final WebResourceError webResourceError) {
        this.f45908b.m27113a(webView);
        com.tencent.smtt.export.external.interfaces.WebResourceError webResourceError2 = null;
        C13155f fVar = webResourceRequest != null ? new C13155f(webResourceRequest) : null;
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
        this.f45907a.onReceivedError(this.f45908b, fVar, webResourceError2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, android.webkit.HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f45908b.m27113a(webView);
        this.f45907a.onReceivedHttpAuthRequest(this.f45908b, new C13151b(httpAuthHandler), str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, android.webkit.WebResourceRequest webResourceRequest, android.webkit.WebResourceResponse webResourceResponse) {
        this.f45908b.m27113a(webView);
        this.f45907a.onReceivedHttpError(this.f45908b, new C13155f(webResourceRequest), new C13156g(webResourceResponse));
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(12)
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 12) {
            this.f45908b.m27113a(webView);
            this.f45907a.onReceivedLoginRequest(this.f45908b, str, str2, str3);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(8)
    public void onReceivedSslError(WebView webView, android.webkit.SslErrorHandler sslErrorHandler, android.net.http.SslError sslError) {
        if (Build.VERSION.SDK_INT >= 8) {
            this.f45908b.m27113a(webView);
            this.f45907a.onReceivedSslError(this.f45908b, new C13152c(sslErrorHandler), new C13153d(sslError));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
        this.f45908b.m27113a(webView);
        return this.f45907a.onRenderProcessGone(this.f45908b, new WebViewClient.AbstractC13180a() { // from class: com.tencent.smtt.sdk.SystemWebViewClient.3
        });
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        this.f45908b.m27113a(webView);
        this.f45907a.onScaleChanged(this.f45908b, f, f2);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        this.f45908b.m27113a(webView);
        this.f45907a.onTooManyRedirects(this.f45908b, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f45908b.m27113a(webView);
        this.f45907a.onUnhandledKeyEvent(this.f45908b, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView r9, android.webkit.WebResourceRequest r10) {
        /*
            r8 = this;
            int r9 = android.os.Build.VERSION.SDK_INT
            r0 = 0
            r1 = 21
            if (r9 >= r1) goto L8
            return r0
        L8:
            if (r10 != 0) goto Lb
            return r0
        Lb:
            r9 = 0
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 24
            if (r1 < r2) goto L24
            java.lang.String r1 = "isRedirect"
            java.lang.Object r1 = com.tencent.smtt.utils.C13291i.m26500a(r10, r1)
            boolean r2 = r1 instanceof java.lang.Boolean
            if (r2 == 0) goto L24
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r9 = r1.booleanValue()
            r4 = r9
            goto L25
        L24:
            r4 = 0
        L25:
            com.tencent.smtt.sdk.SystemWebViewClient$e r9 = new com.tencent.smtt.sdk.SystemWebViewClient$e
            android.net.Uri r1 = r10.getUrl()
            java.lang.String r2 = r1.toString()
            boolean r3 = r10.isForMainFrame()
            boolean r5 = r10.hasGesture()
            java.lang.String r6 = r10.getMethod()
            java.util.Map r7 = r10.getRequestHeaders()
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.tencent.smtt.sdk.WebViewClient r10 = r8.f45907a
            com.tencent.smtt.sdk.WebView r1 = r8.f45908b
            com.tencent.smtt.export.external.interfaces.WebResourceResponse r9 = r10.shouldInterceptRequest(r1, r9)
            if (r9 != 0) goto L4e
            return r0
        L4e:
            android.webkit.WebResourceResponse r10 = new android.webkit.WebResourceResponse
            java.lang.String r0 = r9.getMimeType()
            java.lang.String r1 = r9.getEncoding()
            java.io.InputStream r2 = r9.getData()
            r10.<init>(r0, r1, r2)
            java.util.Map r0 = r9.getResponseHeaders()
            r10.setResponseHeaders(r0)
            int r0 = r9.getStatusCode()
            java.lang.String r9 = r9.getReasonPhrase()
            int r1 = r10.getStatusCode()
            if (r0 != r1) goto L80
            if (r9 == 0) goto L83
            java.lang.String r1 = r10.getReasonPhrase()
            boolean r1 = r9.equals(r1)
            if (r1 != 0) goto L83
        L80:
            r10.setStatusCodeAndReasonPhrase(r0, r9)
        L83:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.SystemWebViewClient.shouldInterceptRequest(android.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public android.webkit.WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse shouldInterceptRequest;
        if (Build.VERSION.SDK_INT >= 11 && (shouldInterceptRequest = this.f45907a.shouldInterceptRequest(this.f45908b, str)) != null) {
            return new android.webkit.WebResourceResponse(shouldInterceptRequest.getMimeType(), shouldInterceptRequest.getEncoding(), shouldInterceptRequest.getData());
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f45908b.m27113a(webView);
        return this.f45907a.shouldOverrideKeyEvent(this.f45908b, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, android.webkit.WebResourceRequest webResourceRequest) {
        boolean z;
        String uri = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? null : webResourceRequest.getUrl().toString();
        if (uri == null || this.f45908b.showDebugView(uri)) {
            return true;
        }
        this.f45908b.m27113a(webView);
        if (Build.VERSION.SDK_INT >= 24) {
            Object a = C13291i.m26500a(webResourceRequest, "isRedirect");
            if (a instanceof Boolean) {
                z = ((Boolean) a).booleanValue();
                return this.f45907a.shouldOverrideUrlLoading(this.f45908b, new C13154e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
            }
        }
        z = false;
        return this.f45907a.shouldOverrideUrlLoading(this.f45908b, new C13154e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str == null || this.f45908b.showDebugView(str)) {
            return true;
        }
        this.f45908b.m27113a(webView);
        return this.f45907a.shouldOverrideUrlLoading(this.f45908b, str);
    }
}
