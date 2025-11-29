package com.one.tomato.mvp.base.view;

import android.net.Uri;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.TextView;
import com.slzhibo.library.utils.ConstantUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseHtmlActivity.kt */
public final class BaseHtmlActivity$webChromeClient$1 extends WebChromeClient {
    final /* synthetic */ BaseHtmlActivity this$0;

    public void onProgressChanged(WebView webView, int i) {
        Intrinsics.checkParameterIsNotNull(webView, "view");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    BaseHtmlActivity$webChromeClient$1(BaseHtmlActivity baseHtmlActivity) {
        this.this$0 = baseHtmlActivity;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(valueCallback, "uploadMsg");
        Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
        this.this$0.openFileChooseImpleForAndroid(valueCallback);
        return true;
    }

    public void onReceivedTitle(WebView webView, String str) {
        TextView titleTV;
        Intrinsics.checkParameterIsNotNull(webView, "view");
        Intrinsics.checkParameterIsNotNull(str, ConstantUtils.WEB_VIEW_TITLE);
        super.onReceivedTitle(webView, str);
        if (this.this$0.getHtmlConfig().isDynamicTitle() && (titleTV = this.this$0.getTitleTV()) != null) {
            titleTV.setText(str);
        }
    }

    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        Intrinsics.checkParameterIsNotNull(str, "origin");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        callback.invoke(str, true, false);
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }
}
