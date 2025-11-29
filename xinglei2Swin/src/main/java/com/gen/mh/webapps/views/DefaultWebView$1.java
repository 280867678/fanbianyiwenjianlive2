package com.gen.mh.webapps.views;

import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.webkit.JsResult;
import android.webkit.WebChromeClient.CustomViewCallback;
import android.webkit.WebView;
import com.gen.mh.webapps.listener.IWebBizOperation;
import com.gen.mh.webapps.listener.PhotoSwitchListener;
import com.gen.mh.webapps.utils.Logger;

class DefaultWebView$1 extends DefaultWebChromeClient {
    final /* synthetic */ DefaultWebView this$0;

    DefaultWebView$1(DefaultWebView defaultWebView, Context context) {
        this.this$0 = defaultWebView;
        super(context);
    }

    public void onShowCustomView(View view, CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (this.this$0.getContext() == null) {
            return null;
        }
        str2 = "NO";
        new Builder(this.this$0.getContext()).setMessage(str2).setPositiveButton("YES", new DefaultWebView$1$3(this, jsResult)).setNegativeButton(str2, new DefaultWebView$1$2(this, jsResult)).setCancelable(true).setOnCancelListener(new DefaultWebView$1$1(this, jsResult)).create().show();
        return true;
    }

    public void switchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
        if (this.this$0.webViewCallback != null) {
            Logger.i("switchPhotoOrAlbum");
            this.this$0.webViewCallback.doSwitchPhotoOrAlbum(photoSwitchListener);
        }
    }

    public void startActivity(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
        IWebBizOperation iWebBizOperation = this.this$0.webViewCallback;
        if (iWebBizOperation != null) {
            iWebBizOperation.checkPermissionAndStart(intent, i, photoSwitchListener);
        }
    }
}
