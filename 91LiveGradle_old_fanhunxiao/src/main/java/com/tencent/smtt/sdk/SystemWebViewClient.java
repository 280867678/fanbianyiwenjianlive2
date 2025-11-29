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
import com.tencent.smtt.utils.C4752i;
import com.tencent.smtt.utils.C4758n;
import com.tencent.smtt.utils.TbsLog;
import java.io.InputStream;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Map;

/* access modifiers changed from: package-private */
@SuppressLint({"NewApi", "Override"})
public class SystemWebViewClient extends WebViewClient {

    /* renamed from: c */
    private static String f2199c;

    /* renamed from: a */
    private WebViewClient f2200a;

    /* renamed from: b */
    private WebView f2201b;

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$a */
    private static class C4611a extends ClientCertRequest {

        /* renamed from: a */
        private android.webkit.ClientCertRequest f2207a;

        public C4611a(android.webkit.ClientCertRequest clientCertRequest) {
            this.f2207a = clientCertRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void cancel() {
            this.f2207a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String getHost() {
            return this.f2207a.getHost();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public String[] getKeyTypes() {
            return this.f2207a.getKeyTypes();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public int getPort() {
            return this.f2207a.getPort();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public Principal[] getPrincipals() {
            return this.f2207a.getPrincipals();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void ignore() {
            this.f2207a.ignore();
        }

        @Override // com.tencent.smtt.export.external.interfaces.ClientCertRequest
        public void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
            this.f2207a.proceed(privateKey, x509CertificateArr);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$b */
    private static class C4612b implements HttpAuthHandler {

        /* renamed from: a */
        private android.webkit.HttpAuthHandler f2208a;

        C4612b(android.webkit.HttpAuthHandler httpAuthHandler) {
            this.f2208a = httpAuthHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void cancel() {
            this.f2208a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public void proceed(String str, String str2) {
            this.f2208a.proceed(str, str2);
        }

        @Override // com.tencent.smtt.export.external.interfaces.HttpAuthHandler
        public boolean useHttpAuthUsernamePassword() {
            return this.f2208a.useHttpAuthUsernamePassword();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$c */
    private static class C4613c implements SslErrorHandler {

        /* renamed from: a */
        android.webkit.SslErrorHandler f2209a;

        C4613c(android.webkit.SslErrorHandler sslErrorHandler) {
            this.f2209a = sslErrorHandler;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void cancel() {
            this.f2209a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslErrorHandler
        public void proceed() {
            this.f2209a.proceed();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$d */
    private static class C4614d implements SslError {

        /* renamed from: a */
        android.net.http.SslError f2210a;

        C4614d(android.net.http.SslError sslError) {
            this.f2210a = sslError;
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean addError(int i) {
            return this.f2210a.addError(i);
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public SslCertificate getCertificate() {
            return this.f2210a.getCertificate();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public int getPrimaryError() {
            return this.f2210a.getPrimaryError();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public String getUrl() {
            return this.f2210a.getUrl();
        }

        @Override // com.tencent.smtt.export.external.interfaces.SslError
        public boolean hasError(int i) {
            return this.f2210a.hasError(i);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$e */
    static class C4615e implements WebResourceRequest {

        /* renamed from: a */
        private String f2211a;

        /* renamed from: b */
        private boolean f2212b;

        /* renamed from: c */
        private boolean f2213c;

        /* renamed from: d */
        private boolean f2214d;

        /* renamed from: e */
        private String f2215e;

        /* renamed from: f */
        private Map<String, String> f2216f;

        public C4615e(String str, boolean z, boolean z2, boolean z3, String str2, Map<String, String> map) {
            this.f2211a = str;
            this.f2212b = z;
            this.f2213c = z2;
            this.f2214d = z3;
            this.f2215e = str2;
            this.f2216f = map;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f2215e;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.f2216f;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return Uri.parse(this.f2211a);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.f2214d;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.f2212b;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            return this.f2213c;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$f */
    private static class C4616f implements WebResourceRequest {

        /* renamed from: a */
        android.webkit.WebResourceRequest f2217a;

        C4616f(android.webkit.WebResourceRequest webResourceRequest) {
            this.f2217a = webResourceRequest;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public String getMethod() {
            return this.f2217a.getMethod();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            return this.f2217a.getRequestHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public Uri getUrl() {
            return this.f2217a.getUrl();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean hasGesture() {
            return this.f2217a.hasGesture();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isForMainFrame() {
            return this.f2217a.isForMainFrame();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceRequest
        public boolean isRedirect() {
            if (Build.VERSION.SDK_INT >= 24) {
                Object a = C4752i.m3081a(this.f2217a, "isRedirect");
                if (a instanceof Boolean) {
                    return ((Boolean) a).booleanValue();
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebViewClient$g */
    private static class C4617g extends WebResourceResponse {

        /* renamed from: a */
        android.webkit.WebResourceResponse f2218a;

        public C4617g(android.webkit.WebResourceResponse webResourceResponse) {
            this.f2218a = webResourceResponse;
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public InputStream getData() {
            return this.f2218a.getData();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getEncoding() {
            return this.f2218a.getEncoding();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getMimeType() {
            return this.f2218a.getMimeType();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public String getReasonPhrase() {
            return this.f2218a.getReasonPhrase();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public Map<String, String> getResponseHeaders() {
            return this.f2218a.getResponseHeaders();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public int getStatusCode() {
            return this.f2218a.getStatusCode();
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setData(InputStream inputStream) {
            this.f2218a.setData(inputStream);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setEncoding(String str) {
            this.f2218a.setEncoding(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setMimeType(String str) {
            this.f2218a.setMimeType(str);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setResponseHeaders(Map<String, String> map) {
            this.f2218a.setResponseHeaders(map);
        }

        @Override // com.tencent.smtt.export.external.interfaces.WebResourceResponse
        public void setStatusCodeAndReasonPhrase(int i, String str) {
            this.f2218a.setStatusCodeAndReasonPhrase(i, str);
        }
    }

    SystemWebViewClient(WebView webView, WebViewClient webViewClient) {
        this.f2201b = webView;
        this.f2200a = webViewClient;
    }

    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        this.f2201b.mo52050a(webView);
        this.f2200a.doUpdateVisitedHistory(this.f2201b, str, z);
    }

    public void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onFormResubmission(this.f2201b, message, message2);
    }

    public void onLoadResource(WebView webView, String str) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onLoadResource(this.f2201b, str);
    }

    public void onPageCommitVisible(WebView webView, String str) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onPageCommitVisible(this.f2201b, str);
    }

    public void onPageFinished(WebView webView, String str) {
        C4758n a;
        if (f2199c == null && (a = C4758n.m3114a()) != null) {
            a.mo52644a(true);
            f2199c = Boolean.toString(true);
        }
        this.f2201b.mo52050a(webView);
        WebView webView2 = this.f2201b;
        webView2.f2367a++;
        this.f2200a.onPageFinished(webView2, str);
        if (TbsConfig.APP_QZONE.equals(webView.getContext().getApplicationInfo().packageName)) {
            this.f2201b.mo52049a(webView.getContext());
        }
        TbsLog.app_extra("SystemWebViewClient", webView.getContext());
        WebView.m2457d();
        if (!TbsShareManager.mHasQueryed && this.f2201b.getContext() != null && TbsShareManager.isThirdPartyApp(this.f2201b.getContext())) {
            TbsShareManager.mHasQueryed = true;
            new Thread(new Runnable() {
                /* class com.tencent.smtt.sdk.SystemWebViewClient.RunnableC46081 */

                public void run() {
                    if (!TbsShareManager.forceLoadX5FromTBSDemo(SystemWebViewClient.this.f2201b.getContext()) && TbsDownloader.needDownload(SystemWebViewClient.this.f2201b.getContext(), false)) {
                        TbsDownloader.startDownload(SystemWebViewClient.this.f2201b.getContext());
                    }
                }
            }).start();
        }
        if (this.f2201b.getContext() != null && !TbsLogReport.getInstance(this.f2201b.getContext()).getShouldUploadEventReport()) {
            TbsLogReport.getInstance(this.f2201b.getContext()).setShouldUploadEventReport(true);
            TbsLogReport.getInstance(this.f2201b.getContext()).dailyReport();
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onPageStarted(this.f2201b, str, bitmap);
    }

    public void onReceivedClientCertRequest(WebView webView, android.webkit.ClientCertRequest clientCertRequest) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f2201b.mo52050a(webView);
            this.f2200a.onReceivedClientCertRequest(this.f2201b, new C4611a(clientCertRequest));
        }
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onReceivedError(this.f2201b, i, str, str2);
    }

    public void onReceivedError(WebView webView, android.webkit.WebResourceRequest webResourceRequest, final WebResourceError webResourceError) {
        this.f2201b.mo52050a(webView);
        C46092 r2 = null;
        C4616f fVar = webResourceRequest != null ? new C4616f(webResourceRequest) : null;
        if (webResourceError != null) {
            r2 = new com.tencent.smtt.export.external.interfaces.WebResourceError() {
                /* class com.tencent.smtt.sdk.SystemWebViewClient.C46092 */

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
        this.f2200a.onReceivedError(this.f2201b, fVar, r2);
    }

    public void onReceivedHttpAuthRequest(WebView webView, android.webkit.HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onReceivedHttpAuthRequest(this.f2201b, new C4612b(httpAuthHandler), str, str2);
    }

    public void onReceivedHttpError(WebView webView, android.webkit.WebResourceRequest webResourceRequest, android.webkit.WebResourceResponse webResourceResponse) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onReceivedHttpError(this.f2201b, new C4616f(webResourceRequest), new C4617g(webResourceResponse));
    }

    @TargetApi(12)
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 12) {
            this.f2201b.mo52050a(webView);
            this.f2200a.onReceivedLoginRequest(this.f2201b, str, str2, str3);
        }
    }

    @TargetApi(8)
    public void onReceivedSslError(WebView webView, android.webkit.SslErrorHandler sslErrorHandler, android.net.http.SslError sslError) {
        if (Build.VERSION.SDK_INT >= 8) {
            this.f2201b.mo52050a(webView);
            this.f2200a.onReceivedSslError(this.f2201b, new C4613c(sslErrorHandler), new C4614d(sslError));
        }
    }

    public boolean onRenderProcessGone(WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
        this.f2201b.mo52050a(webView);
        return this.f2200a.onRenderProcessGone(this.f2201b, new WebViewClient.AbstractC4641a() {
            /* class com.tencent.smtt.sdk.SystemWebViewClient.C46103 */
        });
    }

    public void onScaleChanged(WebView webView, float f, float f2) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onScaleChanged(this.f2201b, f, f2);
    }

    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onTooManyRedirects(this.f2201b, message, message2);
    }

    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f2201b.mo52050a(webView);
        this.f2200a.onUnhandledKeyEvent(this.f2201b, keyEvent);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x004c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004d  */
    @Override // android.webkit.WebViewClient
    public android.webkit.WebResourceResponse shouldInterceptRequest(WebView webView, android.webkit.WebResourceRequest webResourceRequest) {
        boolean z;
        WebResourceResponse shouldInterceptRequest;
        int i = Build.VERSION.SDK_INT;
        if (i < 21 || webResourceRequest == null) {
            return null;
        }
        if (i >= 24) {
            Object a = C4752i.m3081a(webResourceRequest, "isRedirect");
            if (a instanceof Boolean) {
                z = ((Boolean) a).booleanValue();
                shouldInterceptRequest = this.f2200a.shouldInterceptRequest(this.f2201b, new C4615e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
                if (shouldInterceptRequest != null) {
                    return null;
                }
                android.webkit.WebResourceResponse webResourceResponse = new android.webkit.WebResourceResponse(shouldInterceptRequest.getMimeType(), shouldInterceptRequest.getEncoding(), shouldInterceptRequest.getData());
                webResourceResponse.setResponseHeaders(shouldInterceptRequest.getResponseHeaders());
                int statusCode = shouldInterceptRequest.getStatusCode();
                String reasonPhrase = shouldInterceptRequest.getReasonPhrase();
                if (statusCode != webResourceResponse.getStatusCode() || (reasonPhrase != null && !reasonPhrase.equals(webResourceResponse.getReasonPhrase()))) {
                    webResourceResponse.setStatusCodeAndReasonPhrase(statusCode, reasonPhrase);
                }
                return webResourceResponse;
            }
        }
        z = false;
        shouldInterceptRequest = this.f2200a.shouldInterceptRequest(this.f2201b, new C4615e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
        if (shouldInterceptRequest != null) {
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public android.webkit.WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse shouldInterceptRequest;
        if (Build.VERSION.SDK_INT >= 11 && (shouldInterceptRequest = this.f2200a.shouldInterceptRequest(this.f2201b, str)) != null) {
            return new android.webkit.WebResourceResponse(shouldInterceptRequest.getMimeType(), shouldInterceptRequest.getEncoding(), shouldInterceptRequest.getData());
        }
        return null;
    }

    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        this.f2201b.mo52050a(webView);
        return this.f2200a.shouldOverrideKeyEvent(this.f2201b, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, android.webkit.WebResourceRequest webResourceRequest) {
        boolean z;
        String uri = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? null : webResourceRequest.getUrl().toString();
        if (uri == null || this.f2201b.showDebugView(uri)) {
            return true;
        }
        this.f2201b.mo52050a(webView);
        if (Build.VERSION.SDK_INT >= 24) {
            Object a = C4752i.m3081a(webResourceRequest, "isRedirect");
            if (a instanceof Boolean) {
                z = ((Boolean) a).booleanValue();
                return this.f2200a.shouldOverrideUrlLoading(this.f2201b, new C4615e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
            }
        }
        z = false;
        return this.f2200a.shouldOverrideUrlLoading(this.f2201b, new C4615e(webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), z, webResourceRequest.hasGesture(), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders()));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str == null || this.f2201b.showDebugView(str)) {
            return true;
        }
        this.f2201b.mo52050a(webView);
        return this.f2200a.shouldOverrideUrlLoading(this.f2201b, str);
    }
}
