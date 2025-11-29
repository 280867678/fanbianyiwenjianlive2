package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.tencent.smtt.export.external.interfaces.ConsoleMessage;
import com.tencent.smtt.export.external.interfaces.GeolocationPermissionsCallback;
import com.tencent.smtt.export.external.interfaces.IX5WebChromeClient;
import com.tencent.smtt.export.external.interfaces.JsPromptResult;
import com.tencent.smtt.export.external.interfaces.JsResult;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebStorage;
import com.tencent.smtt.sdk.WebView;

/* access modifiers changed from: package-private */
public class SystemWebChromeClient extends WebChromeClient {

    /* renamed from: a */
    private WebView f2168a;

    /* renamed from: b */
    private WebChromeClient f2169b;

    /* renamed from: com.tencent.smtt.sdk.SystemWebChromeClient$a */
    private static class C4602a implements ConsoleMessage {

        /* renamed from: a */
        private ConsoleMessage.MessageLevel f2185a;

        /* renamed from: b */
        private String f2186b;

        /* renamed from: c */
        private String f2187c;

        /* renamed from: d */
        private int f2188d;

        C4602a(android.webkit.ConsoleMessage consoleMessage) {
            this.f2185a = ConsoleMessage.MessageLevel.valueOf(consoleMessage.messageLevel().name());
            this.f2186b = consoleMessage.message();
            this.f2187c = consoleMessage.sourceId();
            this.f2188d = consoleMessage.lineNumber();
        }

        C4602a(String str, String str2, int i) {
            this.f2185a = ConsoleMessage.MessageLevel.LOG;
            this.f2186b = str;
            this.f2187c = str2;
            this.f2188d = i;
        }

        @Override // com.tencent.smtt.export.external.interfaces.ConsoleMessage
        public int lineNumber() {
            return this.f2188d;
        }

        @Override // com.tencent.smtt.export.external.interfaces.ConsoleMessage
        public String message() {
            return this.f2186b;
        }

        @Override // com.tencent.smtt.export.external.interfaces.ConsoleMessage
        public ConsoleMessage.MessageLevel messageLevel() {
            return this.f2185a;
        }

        @Override // com.tencent.smtt.export.external.interfaces.ConsoleMessage
        public String sourceId() {
            return this.f2187c;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebChromeClient$b */
    class C4603b implements IX5WebChromeClient.CustomViewCallback {

        /* renamed from: a */
        WebChromeClient.CustomViewCallback f2189a;

        C4603b(WebChromeClient.CustomViewCallback customViewCallback) {
            this.f2189a = customViewCallback;
        }

        @Override // com.tencent.smtt.export.external.interfaces.IX5WebChromeClient.CustomViewCallback
        public void onCustomViewHidden() {
            this.f2189a.onCustomViewHidden();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebChromeClient$c */
    class C4604c implements GeolocationPermissionsCallback {

        /* renamed from: a */
        GeolocationPermissions.Callback f2191a;

        C4604c(GeolocationPermissions.Callback callback) {
            this.f2191a = callback;
        }

        @Override // com.tencent.smtt.export.external.interfaces.GeolocationPermissionsCallback
        public void invoke(String str, boolean z, boolean z2) {
            this.f2191a.invoke(str, z, z2);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebChromeClient$d */
    private class C4605d implements JsPromptResult {

        /* renamed from: a */
        android.webkit.JsPromptResult f2193a;

        C4605d(android.webkit.JsPromptResult jsPromptResult) {
            this.f2193a = jsPromptResult;
        }

        @Override // com.tencent.smtt.export.external.interfaces.JsResult
        public void cancel() {
            this.f2193a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.JsResult
        public void confirm() {
            this.f2193a.confirm();
        }

        @Override // com.tencent.smtt.export.external.interfaces.JsPromptResult
        public void confirm(String str) {
            this.f2193a.confirm(str);
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebChromeClient$e */
    private class C4606e implements JsResult {

        /* renamed from: a */
        android.webkit.JsResult f2195a;

        C4606e(android.webkit.JsResult jsResult) {
            this.f2195a = jsResult;
        }

        @Override // com.tencent.smtt.export.external.interfaces.JsResult
        public void cancel() {
            this.f2195a.cancel();
        }

        @Override // com.tencent.smtt.export.external.interfaces.JsResult
        public void confirm() {
            this.f2195a.confirm();
        }
    }

    /* renamed from: com.tencent.smtt.sdk.SystemWebChromeClient$f */
    class C4607f implements WebStorage.QuotaUpdater {

        /* renamed from: a */
        WebStorage.QuotaUpdater f2197a;

        C4607f(WebStorage.QuotaUpdater quotaUpdater) {
            this.f2197a = quotaUpdater;
        }

        @Override // com.tencent.smtt.sdk.WebStorage.QuotaUpdater
        public void updateQuota(long j) {
            this.f2197a.updateQuota(j);
        }
    }

    SystemWebChromeClient(WebView webView, WebChromeClient webChromeClient) {
        this.f2168a = webView;
        this.f2169b = webChromeClient;
    }

    @TargetApi(7)
    public Bitmap getDefaultVideoPoster() {
        Bitmap defaultVideoPoster = this.f2169b.getDefaultVideoPoster();
        if (defaultVideoPoster != null) {
            return defaultVideoPoster;
        }
        try {
            return Build.VERSION.SDK_INT >= 24 ? BitmapFactory.decodeResource(this.f2168a.getResources(), 17301540) : defaultVideoPoster;
        } catch (Exception unused) {
            return defaultVideoPoster;
        }
    }

    @TargetApi(7)
    public View getVideoLoadingProgressView() {
        return this.f2169b.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public void getVisitedHistory(final ValueCallback<String[]> valueCallback) {
        this.f2169b.getVisitedHistory(new ValueCallback<String[]>() {
            /* class com.tencent.smtt.sdk.SystemWebChromeClient.C45951 */

            /* renamed from: a */
            public void onReceiveValue(String[] strArr) {
                valueCallback.onReceiveValue(strArr);
            }
        });
    }

    public void onCloseWindow(WebView webView) {
        this.f2168a.mo52050a(webView);
        this.f2169b.onCloseWindow(this.f2168a);
    }

    public void onConsoleMessage(String str, int i, String str2) {
        this.f2169b.onConsoleMessage(new C4602a(str, str2, i));
    }

    public boolean onConsoleMessage(android.webkit.ConsoleMessage consoleMessage) {
        return this.f2169b.onConsoleMessage(new C4602a(consoleMessage));
    }

    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, final Message message) {
        WebView webView2 = this.f2168a;
        webView2.getClass();
        final WebView.WebViewTransport webViewTransport = new WebView.WebViewTransport();
        Message obtain = Message.obtain(message.getTarget(), new Runnable() {
            /* class com.tencent.smtt.sdk.SystemWebChromeClient.RunnableC45962 */

            public void run() {
                WebView webView = webViewTransport.getWebView();
                if (webView != null) {
                    ((WebView.WebViewTransport) message.obj).setWebView(webView.mo52054b());
                }
                message.sendToTarget();
            }
        });
        obtain.obj = webViewTransport;
        return this.f2169b.onCreateWindow(this.f2168a, z, z2, obtain);
    }

    @TargetApi(5)
    @Deprecated
    public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        this.f2169b.onExceededDatabaseQuota(str, str2, j, j2, j3, new C4607f(quotaUpdater));
    }

    @TargetApi(5)
    public void onGeolocationPermissionsHidePrompt() {
        this.f2169b.onGeolocationPermissionsHidePrompt();
    }

    @TargetApi(5)
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        this.f2169b.onGeolocationPermissionsShowPrompt(str, new C4604c(callback));
    }

    @TargetApi(7)
    public void onHideCustomView() {
        this.f2169b.onHideCustomView();
    }

    public boolean onJsAlert(android.webkit.WebView webView, String str, String str2, android.webkit.JsResult jsResult) {
        this.f2168a.mo52050a(webView);
        return this.f2169b.onJsAlert(this.f2168a, str, str2, new C4606e(jsResult));
    }

    public boolean onJsBeforeUnload(android.webkit.WebView webView, String str, String str2, android.webkit.JsResult jsResult) {
        this.f2168a.mo52050a(webView);
        return this.f2169b.onJsBeforeUnload(this.f2168a, str, str2, new C4606e(jsResult));
    }

    public boolean onJsConfirm(android.webkit.WebView webView, String str, String str2, android.webkit.JsResult jsResult) {
        this.f2168a.mo52050a(webView);
        return this.f2169b.onJsConfirm(this.f2168a, str, str2, new C4606e(jsResult));
    }

    public boolean onJsPrompt(android.webkit.WebView webView, String str, String str2, String str3, android.webkit.JsPromptResult jsPromptResult) {
        this.f2168a.mo52050a(webView);
        return this.f2169b.onJsPrompt(this.f2168a, str, str2, str3, new C4605d(jsPromptResult));
    }

    @TargetApi(7)
    public boolean onJsTimeout() {
        return this.f2169b.onJsTimeout();
    }

    public void onPermissionRequest(final PermissionRequest permissionRequest) {
        this.f2169b.onPermissionRequest(new com.tencent.smtt.export.external.interfaces.PermissionRequest() {
            /* class com.tencent.smtt.sdk.SystemWebChromeClient.C46006 */

            @Override // com.tencent.smtt.export.external.interfaces.PermissionRequest
            public void deny() {
                if (Build.VERSION.SDK_INT >= 21) {
                    permissionRequest.deny();
                }
            }

            @Override // com.tencent.smtt.export.external.interfaces.PermissionRequest
            public Uri getOrigin() {
                if (Build.VERSION.SDK_INT >= 21) {
                    return permissionRequest.getOrigin();
                }
                return null;
            }

            @Override // com.tencent.smtt.export.external.interfaces.PermissionRequest
            public String[] getResources() {
                return Build.VERSION.SDK_INT >= 21 ? permissionRequest.getResources() : new String[0];
            }

            @Override // com.tencent.smtt.export.external.interfaces.PermissionRequest
            public void grant(String[] strArr) {
                if (Build.VERSION.SDK_INT >= 21) {
                    permissionRequest.grant(strArr);
                }
            }
        });
    }

    public void onPermissionRequestCanceled(final PermissionRequest permissionRequest) {
        this.f2169b.onPermissionRequestCanceled(new com.tencent.smtt.export.external.interfaces.PermissionRequest() {
            /* class com.tencent.smtt.sdk.SystemWebChromeClient.C46017 */

            @Override // com.tencent.smtt.export.external.interfaces.PermissionRequest
            public void deny() {
                if (Build.VERSION.SDK_INT >= 21) {
                    permissionRequest.deny();
                }
            }

            @Override // com.tencent.smtt.export.external.interfaces.PermissionRequest
            public Uri getOrigin() {
                if (Build.VERSION.SDK_INT >= 21) {
                    return permissionRequest.getOrigin();
                }
                return null;
            }

            @Override // com.tencent.smtt.export.external.interfaces.PermissionRequest
            public String[] getResources() {
                return Build.VERSION.SDK_INT >= 21 ? permissionRequest.getResources() : new String[0];
            }

            @Override // com.tencent.smtt.export.external.interfaces.PermissionRequest
            public void grant(String[] strArr) {
                if (Build.VERSION.SDK_INT >= 21) {
                    permissionRequest.grant(strArr);
                }
            }
        });
    }

    public void onProgressChanged(android.webkit.WebView webView, int i) {
        this.f2168a.mo52050a(webView);
        this.f2169b.onProgressChanged(this.f2168a, i);
    }

    @TargetApi(7)
    @Deprecated
    public void onReachedMaxAppCacheSize(long j, long j2, WebStorage.QuotaUpdater quotaUpdater) {
        this.f2169b.onReachedMaxAppCacheSize(j, j2, new C4607f(quotaUpdater));
    }

    public void onReceivedIcon(android.webkit.WebView webView, Bitmap bitmap) {
        this.f2168a.mo52050a(webView);
        this.f2169b.onReceivedIcon(this.f2168a, bitmap);
    }

    public void onReceivedTitle(android.webkit.WebView webView, String str) {
        this.f2168a.mo52050a(webView);
        this.f2169b.onReceivedTitle(this.f2168a, str);
    }

    @TargetApi(7)
    public void onReceivedTouchIconUrl(android.webkit.WebView webView, String str, boolean z) {
        this.f2168a.mo52050a(webView);
        this.f2169b.onReceivedTouchIconUrl(this.f2168a, str, z);
    }

    public void onRequestFocus(android.webkit.WebView webView) {
        this.f2168a.mo52050a(webView);
        this.f2169b.onRequestFocus(this.f2168a);
    }

    @TargetApi(14)
    @Deprecated
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        this.f2169b.onShowCustomView(view, i, new C4603b(customViewCallback));
    }

    @TargetApi(7)
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.f2169b.onShowCustomView(view, new C4603b(customViewCallback));
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(android.webkit.WebView webView, final ValueCallback<Uri[]> valueCallback, final WebChromeClient.FileChooserParams fileChooserParams) {
        C45984 r0 = new ValueCallback<Uri[]>() {
            /* class com.tencent.smtt.sdk.SystemWebChromeClient.C45984 */

            /* renamed from: a */
            public void onReceiveValue(Uri[] uriArr) {
                valueCallback.onReceiveValue(uriArr);
            }
        };
        C45995 r3 = new WebChromeClient.FileChooserParams() {
            /* class com.tencent.smtt.sdk.SystemWebChromeClient.C45995 */

            @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
            public Intent createIntent() {
                return fileChooserParams.createIntent();
            }

            @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
            public String[] getAcceptTypes() {
                return fileChooserParams.getAcceptTypes();
            }

            @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
            public String getFilenameHint() {
                return fileChooserParams.getFilenameHint();
            }

            @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
            public int getMode() {
                return fileChooserParams.getMode();
            }

            @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
            public CharSequence getTitle() {
                return fileChooserParams.getTitle();
            }

            @Override // com.tencent.smtt.sdk.WebChromeClient.FileChooserParams
            public boolean isCaptureEnabled() {
                return fileChooserParams.isCaptureEnabled();
            }
        };
        this.f2168a.mo52050a(webView);
        return this.f2169b.onShowFileChooser(this.f2168a, r0, r3);
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback) {
        openFileChooser(valueCallback, null, null);
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
        openFileChooser(valueCallback, str, null);
    }

    public void openFileChooser(final ValueCallback<Uri> valueCallback, String str, String str2) {
        this.f2169b.openFileChooser(new ValueCallback<Uri>() {
            /* class com.tencent.smtt.sdk.SystemWebChromeClient.C45973 */

            /* renamed from: a */
            public void onReceiveValue(Uri uri) {
                valueCallback.onReceiveValue(uri);
            }
        }, str, str2);
    }

    public void setupAutoFill(Message message) {
    }
}
