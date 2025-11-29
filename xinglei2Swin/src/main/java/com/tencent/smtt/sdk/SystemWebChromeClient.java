package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Message;
import android.view.View;
import android.webkit.GeolocationPermissions.Callback;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebChromeClient.FileChooserParams;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.tencent.smtt.export.external.interfaces.ConsoleMessage;
import com.tencent.smtt.export.external.interfaces.ConsoleMessage.MessageLevel;
import com.tencent.smtt.export.external.interfaces.GeolocationPermissionsCallback;
import com.tencent.smtt.export.external.interfaces.IX5WebChromeClient.CustomViewCallback;
import com.tencent.smtt.export.external.interfaces.JsPromptResult;
import com.tencent.smtt.export.external.interfaces.JsResult;
import com.tencent.smtt.sdk.WebStorage.QuotaUpdater;
import com.tencent.smtt.sdk.WebView.WebViewTransport;

class SystemWebChromeClient extends WebChromeClient {
    private WebView a;
    private WebChromeClient b;

    private static class a implements ConsoleMessage {
        private MessageLevel a;
        private String b;
        private String c;
        private int d;

        a(android.webkit.ConsoleMessage consoleMessage) {
            this.a = MessageLevel.valueOf(consoleMessage.messageLevel().name());
            this.b = consoleMessage.message();
            this.c = consoleMessage.sourceId();
            this.d = consoleMessage.lineNumber();
        }

        a(String str, String str2, int i) {
            this.a = MessageLevel.LOG;
            this.b = str;
            this.c = str2;
            this.d = i;
        }

        public int lineNumber() {
            return this.d;
        }

        public String message() {
            return this.b;
        }

        public MessageLevel messageLevel() {
            return this.a;
        }

        public String sourceId() {
            return this.c;
        }
    }

    class b implements CustomViewCallback {
        WebChromeClient.CustomViewCallback a;
        final /* synthetic */ SystemWebChromeClient b;

        b(SystemWebChromeClient systemWebChromeClient, WebChromeClient.CustomViewCallback customViewCallback) {
            this.b = systemWebChromeClient;
            this.a = customViewCallback;
        }

        public void onCustomViewHidden() {
            this.a.onCustomViewHidden();
        }
    }

    class c implements GeolocationPermissionsCallback {
        Callback a;
        final /* synthetic */ SystemWebChromeClient b;

        c(SystemWebChromeClient systemWebChromeClient, Callback callback) {
            this.b = systemWebChromeClient;
            this.a = callback;
        }

        public void invoke(String str, boolean z, boolean z2) {
            this.a.invoke(str, z, z2);
        }
    }

    private class d implements JsPromptResult {
        android.webkit.JsPromptResult a;
        final /* synthetic */ SystemWebChromeClient b;

        d(SystemWebChromeClient systemWebChromeClient, android.webkit.JsPromptResult jsPromptResult) {
            this.b = systemWebChromeClient;
            this.a = jsPromptResult;
        }

        public void cancel() {
            this.a.cancel();
        }

        public void confirm() {
            this.a.confirm();
        }

        public void confirm(String str) {
            this.a.confirm(str);
        }
    }

    private class e implements JsResult {
        android.webkit.JsResult a;
        final /* synthetic */ SystemWebChromeClient b;

        e(SystemWebChromeClient systemWebChromeClient, android.webkit.JsResult jsResult) {
            this.b = systemWebChromeClient;
            this.a = jsResult;
        }

        public void cancel() {
            this.a.cancel();
        }

        public void confirm() {
            this.a.confirm();
        }
    }

    class f implements QuotaUpdater {
        WebStorage.QuotaUpdater a;
        final /* synthetic */ SystemWebChromeClient b;

        f(SystemWebChromeClient systemWebChromeClient, WebStorage.QuotaUpdater quotaUpdater) {
            this.b = systemWebChromeClient;
            this.a = quotaUpdater;
        }

        public void updateQuota(long j) {
            this.a.updateQuota(j);
        }
    }

    SystemWebChromeClient(WebView webView, WebChromeClient webChromeClient) {
        this.a = webView;
        this.b = webChromeClient;
    }

    @android.annotation.TargetApi(7)
    public android.graphics.Bitmap getDefaultVideoPoster() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.b;
        r0 = r0.getDefaultVideoPoster();
        if (r0 != 0) goto L_0x001b;
    L_0x0008:
        r1 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x001b }
        r2 = 24;	 Catch:{ Exception -> 0x001b }
        if (r1 < r2) goto L_0x001b;	 Catch:{ Exception -> 0x001b }
    L_0x000e:
        r1 = r3.a;	 Catch:{ Exception -> 0x001b }
        r1 = r1.getResources();	 Catch:{ Exception -> 0x001b }
        r2 = 17301540; // 0x1080024 float:2.4979356E-38 double:8.5480965E-317;	 Catch:{ Exception -> 0x001b }
        r0 = android.graphics.BitmapFactory.decodeResource(r1, r2);	 Catch:{ Exception -> 0x001b }
    L_0x001b:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.SystemWebChromeClient.getDefaultVideoPoster():android.graphics.Bitmap");
    }

    @TargetApi(7)
    public View getVideoLoadingProgressView() {
        return this.b.getVideoLoadingProgressView();
    }

    public void getVisitedHistory(final ValueCallback<String[]> valueCallback) {
        this.b.getVisitedHistory(new ValueCallback<String[]>(this) {
            final /* synthetic */ SystemWebChromeClient b;

            public void a(String[] strArr) {
                valueCallback.onReceiveValue(strArr);
            }

            public /* synthetic */ void onReceiveValue(Object obj) {
                a((String[]) obj);
            }
        });
    }

    public void onCloseWindow(WebView webView) {
        this.a.a(webView);
        this.b.onCloseWindow(this.a);
    }

    public void onConsoleMessage(String str, int i, String str2) {
        this.b.onConsoleMessage(new a(str, str2, i));
    }

    public boolean onConsoleMessage(android.webkit.ConsoleMessage consoleMessage) {
        return this.b.onConsoleMessage(new a(consoleMessage));
    }

    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, final Message message) {
        WebView webView2 = this.a;
        webView2.getClass();
        final WebViewTransport webViewTransport = new WebViewTransport(webView2);
        message = Message.obtain(message.getTarget(), new Runnable(this) {
            final /* synthetic */ SystemWebChromeClient c;

            public void run() {
                WebView webView = webViewTransport.getWebView();
                if (webView != null) {
                    ((WebView.WebViewTransport) message.obj).setWebView(webView.b());
                }
                message.sendToTarget();
            }
        });
        message.obj = webViewTransport;
        return this.b.onCreateWindow(this.a, z, z2, message);
    }

    @TargetApi(5)
    @Deprecated
    public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        this.b.onExceededDatabaseQuota(str, str2, j, j2, j3, new f(this, quotaUpdater));
    }

    @TargetApi(5)
    public void onGeolocationPermissionsHidePrompt() {
        this.b.onGeolocationPermissionsHidePrompt();
    }

    @TargetApi(5)
    public void onGeolocationPermissionsShowPrompt(String str, Callback callback) {
        this.b.onGeolocationPermissionsShowPrompt(str, new c(this, callback));
    }

    @TargetApi(7)
    public void onHideCustomView() {
        this.b.onHideCustomView();
    }

    public boolean onJsAlert(WebView webView, String str, String str2, android.webkit.JsResult jsResult) {
        this.a.a(webView);
        return this.b.onJsAlert(this.a, str, str2, new e(this, jsResult));
    }

    public boolean onJsBeforeUnload(WebView webView, String str, String str2, android.webkit.JsResult jsResult) {
        this.a.a(webView);
        return this.b.onJsBeforeUnload(this.a, str, str2, new e(this, jsResult));
    }

    public boolean onJsConfirm(WebView webView, String str, String str2, android.webkit.JsResult jsResult) {
        this.a.a(webView);
        return this.b.onJsConfirm(this.a, str, str2, new e(this, jsResult));
    }

    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, android.webkit.JsPromptResult jsPromptResult) {
        this.a.a(webView);
        return this.b.onJsPrompt(this.a, str, str2, str3, new d(this, jsPromptResult));
    }

    @TargetApi(7)
    public boolean onJsTimeout() {
        return this.b.onJsTimeout();
    }

    public void onPermissionRequest(final PermissionRequest permissionRequest) {
        this.b.onPermissionRequest(new com.tencent.smtt.export.external.interfaces.PermissionRequest(this) {
            final /* synthetic */ SystemWebChromeClient b;

            public void deny() {
                if (VERSION.SDK_INT >= 21) {
                    permissionRequest.deny();
                }
            }

            public Uri getOrigin() {
                return VERSION.SDK_INT >= 21 ? permissionRequest.getOrigin() : null;
            }

            public String[] getResources() {
                return VERSION.SDK_INT >= 21 ? permissionRequest.getResources() : new String[0];
            }

            public void grant(String[] strArr) {
                if (VERSION.SDK_INT >= 21) {
                    permissionRequest.grant(strArr);
                }
            }
        });
    }

    public void onPermissionRequestCanceled(final PermissionRequest permissionRequest) {
        this.b.onPermissionRequestCanceled(new com.tencent.smtt.export.external.interfaces.PermissionRequest(this) {
            final /* synthetic */ SystemWebChromeClient b;

            public void deny() {
                if (VERSION.SDK_INT >= 21) {
                    permissionRequest.deny();
                }
            }

            public Uri getOrigin() {
                return VERSION.SDK_INT >= 21 ? permissionRequest.getOrigin() : null;
            }

            public String[] getResources() {
                return VERSION.SDK_INT >= 21 ? permissionRequest.getResources() : new String[0];
            }

            public void grant(String[] strArr) {
                if (VERSION.SDK_INT >= 21) {
                    permissionRequest.grant(strArr);
                }
            }
        });
    }

    public void onProgressChanged(WebView webView, int i) {
        this.a.a(webView);
        this.b.onProgressChanged(this.a, i);
    }

    @TargetApi(7)
    @Deprecated
    public void onReachedMaxAppCacheSize(long j, long j2, WebStorage.QuotaUpdater quotaUpdater) {
        this.b.onReachedMaxAppCacheSize(j, j2, new f(this, quotaUpdater));
    }

    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        this.a.a(webView);
        this.b.onReceivedIcon(this.a, bitmap);
    }

    public void onReceivedTitle(WebView webView, String str) {
        this.a.a(webView);
        this.b.onReceivedTitle(this.a, str);
    }

    @TargetApi(7)
    public void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        this.a.a(webView);
        this.b.onReceivedTouchIconUrl(this.a, str, z);
    }

    public void onRequestFocus(WebView webView) {
        this.a.a(webView);
        this.b.onRequestFocus(this.a);
    }

    @TargetApi(14)
    @Deprecated
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        this.b.onShowCustomView(view, i, new b(this, customViewCallback));
    }

    @TargetApi(7)
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.b.onShowCustomView(view, new b(this, customViewCallback));
    }

    public boolean onShowFileChooser(WebView webView, final ValueCallback<Uri[]> valueCallback, final FileChooserParams fileChooserParams) {
        ValueCallback anonymousClass4 = new ValueCallback<Uri[]>(this) {
            final /* synthetic */ SystemWebChromeClient b;

            public void a(Uri[] uriArr) {
                valueCallback.onReceiveValue(uriArr);
            }

            public /* synthetic */ void onReceiveValue(Object obj) {
                a((Uri[]) obj);
            }
        };
        WebChromeClient.FileChooserParams anonymousClass5 = new WebChromeClient.FileChooserParams(this) {
            final /* synthetic */ SystemWebChromeClient b;

            public Intent createIntent() {
                return fileChooserParams.createIntent();
            }

            public String[] getAcceptTypes() {
                return fileChooserParams.getAcceptTypes();
            }

            public String getFilenameHint() {
                return fileChooserParams.getFilenameHint();
            }

            public int getMode() {
                return fileChooserParams.getMode();
            }

            public CharSequence getTitle() {
                return fileChooserParams.getTitle();
            }

            public boolean isCaptureEnabled() {
                return fileChooserParams.isCaptureEnabled();
            }
        };
        this.a.a(webView);
        return this.b.onShowFileChooser(this.a, anonymousClass4, anonymousClass5);
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback) {
        openFileChooser(valueCallback, null, null);
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
        openFileChooser(valueCallback, str, null);
    }

    public void openFileChooser(final ValueCallback<Uri> valueCallback, String str, String str2) {
        this.b.openFileChooser(new ValueCallback<Uri>(this) {
            final /* synthetic */ SystemWebChromeClient b;

            public void a(Uri uri) {
                valueCallback.onReceiveValue(uri);
            }

            public /* synthetic */ void onReceiveValue(Object obj) {
                a((Uri) obj);
            }
        }, str, str2);
    }

    public void setupAutoFill(Message message) {
    }
}
