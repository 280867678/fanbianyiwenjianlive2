package com.one.tomato.dialog;

import android.net.Uri;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.slzhibo.library.utils.ConstantUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GamePlayDialog.kt */
public final class GamePlayDialog$webChromeClient$1 extends WebChromeClient {
    public void onProgressChanged(WebView webView, int i) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(valueCallback, "uploadMsg");
        Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
        return true;
    }

    GamePlayDialog$webChromeClient$1() {
    }

    public void onReceivedTitle(WebView webView, String str) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, ConstantUtils.WEB_VIEW_TITLE);
        super.onReceivedTitle(webView, str);
    }

    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        Intrinsics.checkParameterIsNotNull(str, "origin");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        callback.invoke(str, true, false);
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }
}
