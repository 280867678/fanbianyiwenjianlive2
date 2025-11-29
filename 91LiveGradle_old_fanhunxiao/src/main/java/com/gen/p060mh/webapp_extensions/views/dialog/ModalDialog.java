package com.gen.p060mh.webapp_extensions.views.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import com.gen.p060mh.webapp_extensions.R$id;
import com.gen.p060mh.webapp_extensions.R$layout;
import com.gen.p060mh.webapp_extensions.R$style;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.gen.p060mh.webapp_extensions.views.player.PlayerLoadingView;
import com.gen.p060mh.webapps.listener.PageLoadFinishListener;
import com.gen.p060mh.webapps.listener.WebViewClientLoadListener;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.views.DefaultWebView;
import com.google.gson.Gson;

/* renamed from: com.gen.mh.webapp_extensions.views.dialog.ModalDialog */
public class ModalDialog extends Dialog implements WebViewClientLoadListener {
    boolean isShow = false;
    boolean loadingViewClose = false;
    Object messageData;
    ModalCallBack modalCallBack;
    PlayerLoadingView playerLoadingView;
    String url;
    DefaultWebView webView;

    /* renamed from: com.gen.mh.webapp_extensions.views.dialog.ModalDialog$ModalCallBack */
    public interface ModalCallBack {
        void onEvent(String str, Object obj);
    }

    @Override // com.gen.p060mh.webapps.listener.WebViewClientLoadListener
    public void receiveTitle(String str) {
    }

    public ModalDialog(@NonNull Context context, ModalCallBack modalCallBack2) {
        super(context, R$style.clear_dialog_theme);
        this.modalCallBack = modalCallBack2;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_web_sdk_modal_view);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 1.0f;
        attributes.dimAmount = 0.0f;
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 17;
        window.setAttributes(attributes);
        initWebView();
    }

    private void initWebView() {
        this.webView = (DefaultWebView) findViewById(R$id.web_view);
        this.webView.setNeedInject(false);
        this.playerLoadingView = (PlayerLoadingView) findViewById(R$id.loading);
        this.webView.setWebViewClientLoadListener(this);
        this.webView.setBackgroundColor(Color.parseColor("#00000000"));
        this.webView.addJavascriptInterface(new JavascriptObject(), "opener");
        this.webView.addJavascriptInterface(new WindowObject(), "mh");
        String str = this.url;
        if (str != null) {
            this.webView.loadUrl(str);
        }
        this.webView.setPageLoadFinishListener(new PageLoadFinishListener() {
            /* class com.gen.p060mh.webapp_extensions.views.dialog.ModalDialog.C16801 */

            @Override // com.gen.p060mh.webapps.listener.PageLoadFinishListener
            public void onLoadPageError(RuntimeException runtimeException) {
            }

            @Override // com.gen.p060mh.webapps.listener.PageLoadFinishListener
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

    @Override // com.gen.p060mh.webapps.listener.WebViewClientLoadListener
    public void show(boolean z) {
        PlayerLoadingView playerLoadingView2 = this.playerLoadingView;
        if (playerLoadingView2 != null) {
            playerLoadingView2.setVisibility(z ? 0 : 8);
        }
        if (!z && !this.loadingViewClose) {
            this.loadingViewClose = true;
            doPostMessage();
        }
    }

    public void doPostMessage() {
        DefaultWebView defaultWebView = this.webView;
        if (defaultWebView != null && this.messageData != null && !this.isShow) {
            this.isShow = true;
            String originalUrl = defaultWebView.getOriginalUrl();
            Logger.m1710e("xxx doPostMessage", this.messageData.toString());
            DefaultWebView defaultWebView2 = this.webView;
            defaultWebView2.loadUrl("javascript:window.postMessage(" + this.messageData + ",'" + originalUrl + "')");
        }
    }

    public void postData(Object obj) {
        this.messageData = new Gson().toJson(obj);
        if (this.loadingViewClose) {
            doPostMessage();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("xxx postData messageDat =");
        Object obj2 = this.messageData;
        sb.append(obj2 != null ? obj2.toString() : "null");
        Logger.m1709e(sb.toString());
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.views.dialog.ModalDialog$JavascriptObject */
    public class JavascriptObject {
        JavascriptObject() {
        }

        @JavascriptInterface
        public void postMessage(final String str) {
            ModalDialog.this.webView.post(new Runnable() {
                /* class com.gen.p060mh.webapp_extensions.views.dialog.ModalDialog.JavascriptObject.RunnableC16811 */

                public void run() {
                    if (ModalDialog.this.modalCallBack != null) {
                        Logger.m1710e("xxx", str);
                        ModalDialog.this.modalCallBack.onEvent("message", str);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.views.dialog.ModalDialog$WindowObject */
    public class WindowObject {
        WindowObject() {
        }

        @JavascriptInterface
        public void close() {
            ModalDialog.this.webView.post(new Runnable() {
                /* class com.gen.p060mh.webapp_extensions.views.dialog.ModalDialog.WindowObject.RunnableC16821 */

                public void run() {
                    Logger.m1709e(MainFragment.CLOSE_EVENT);
                    ModalDialog.this.dismiss();
                }
            });
        }
    }
}
