package com.gen.mh.webapp_extensions.views.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.WindowManager.LayoutParams;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.amazonaws.services.s3.internal.Constants;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.views.player.PlayerLoadingView;
import com.gen.mh.webapps.listener.PageLoadFinishListener;
import com.gen.mh.webapps.listener.WebViewClientLoadListener;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.views.DefaultWebView;
import com.google.gson.Gson;

public class ModalDialog extends Dialog implements WebViewClientLoadListener {
    boolean isShow = false;
    boolean loadingViewClose = false;
    Object messageData;
    ModalDialog$ModalCallBack modalCallBack;
    PlayerLoadingView playerLoadingView;
    String url;
    DefaultWebView webView;

    public void receiveTitle(String str) {
    }

    public ModalDialog(@NonNull Context context, ModalDialog$ModalCallBack modalDialog$ModalCallBack) {
        super(context, R.style.clear_dialog_theme);
        this.modalCallBack = modalDialog$ModalCallBack;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_web_sdk_modal_view);
        bundle = getWindow();
        LayoutParams attributes = bundle.getAttributes();
        attributes.alpha = 1.0f;
        attributes.dimAmount = 0.0f;
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 17;
        bundle.setAttributes(attributes);
        initWebView();
    }

    private void initWebView() {
        this.webView = (DefaultWebView) findViewById(R.id.web_view);
        this.webView.setNeedInject(false);
        this.playerLoadingView = (PlayerLoadingView) findViewById(R.id.loading);
        this.webView.setWebViewClientLoadListener(this);
        this.webView.setBackgroundColor(Color.parseColor("#00000000"));
        this.webView.addJavascriptInterface(new ModalDialog$JavascriptObject(this), "opener");
        this.webView.addJavascriptInterface(new ModalDialog$WindowObject(this), "mh");
        String str = this.url;
        if (str != null) {
            this.webView.loadUrl(str);
        }
        this.webView.setPageLoadFinishListener(new PageLoadFinishListener() {
            public void onLoadPageError(RuntimeException runtimeException) {
            }

            public void onLoadPageFinish(String str) {
                ModalDialog.this.webView.setVisibility(0);
            }
        });
    }

    public void loadUrl(String str) {
        this.url = str;
        DefaultWebView defaultWebView = this.webView;
        if (defaultWebView != null) {
            defaultWebView.loadUrl(str);
        }
    }

    public void show(boolean z) {
        PlayerLoadingView playerLoadingView = this.playerLoadingView;
        if (playerLoadingView != null) {
            playerLoadingView.setVisibility(z ? 0 : 8);
        }
        if (!z && !this.loadingViewClose) {
            this.loadingViewClose = true;
            doPostMessage();
        }
    }

    public void doPostMessage() {
        WebView webView = this.webView;
        if (webView != null && this.messageData != null && !this.isShow) {
            this.isShow = true;
            String originalUrl = webView.getOriginalUrl();
            Logger.e("xxx doPostMessage", this.messageData.toString());
            DefaultWebView defaultWebView = this.webView;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("javascript:window.postMessage(");
            stringBuilder.append(this.messageData);
            stringBuilder.append(",'");
            stringBuilder.append(originalUrl);
            stringBuilder.append("')");
            defaultWebView.loadUrl(stringBuilder.toString());
        }
    }

    public void postData(Object obj) {
        this.messageData = new Gson().toJson(obj);
        if (this.loadingViewClose != null) {
            doPostMessage();
        }
        obj = new StringBuilder();
        obj.append("xxx postData messageDat =");
        Object obj2 = this.messageData;
        obj.append(obj2 != null ? obj2.toString() : Constants.NULL_VERSION_ID);
        Logger.e(obj.toString());
    }
}
