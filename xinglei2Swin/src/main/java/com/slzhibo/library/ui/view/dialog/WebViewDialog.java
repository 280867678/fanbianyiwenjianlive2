package com.slzhibo.library.ui.view.dialog;

import android.annotation.TargetApi;
import android.content.DialogInterface;
import android.content.DialogInterface.OnKeyListener;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.Html5WebView.BaseWebChromeClient;
import com.slzhibo.library.ui.view.widget.Html5WebView.BaseWebViewClient;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;

public class WebViewDialog extends BaseBottomDialogFragment {
    private final int CONTENT_TYPE_CONTENT = 2;
    private final int CONTENT_TYPE_FAIL = 3;
    private final int CONTENT_TYPE_LOADING = 1;
    private FrameLayout flContentView;
    private FrameLayout flRetryView;
    private volatile boolean isLoadError = false;
    private String mUrl;
    private Html5WebView mWebView;
    private ProgressBar progressBar;
    private String title;

    private class Html5WebChromeClient extends BaseWebChromeClient {
        private Html5WebChromeClient() {
        }

        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            WebViewDialog.this.progressBar.setProgress(i);
        }
    }

    class Html5WebViewClient extends BaseWebViewClient {
        Html5WebViewClient() {
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewDialog.this.isLoadError = null;
            WebViewDialog.this.initContentView(1);
        }

        public boolean shouldOverrideUrlLoading(com.tencent.smtt.sdk.WebView r5, java.lang.String r6) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = "pt://";
            r0 = r6.startsWith(r0);
            r1 = 0;
            if (r0 == 0) goto L_0x0020;
        L_0x0009:
            r6 = android.net.Uri.parse(r6);	 Catch:{ Exception -> 0x001a }
            r0 = new android.content.Intent;	 Catch:{ Exception -> 0x001a }
            r2 = "android.intent.action.VIEW";	 Catch:{ Exception -> 0x001a }
            r0.<init>(r2, r6);	 Catch:{ Exception -> 0x001a }
            r6 = com.slzhibo.library.ui.view.dialog.WebViewDialog.this;	 Catch:{ Exception -> 0x001a }
            r6.startActivity(r0);	 Catch:{ Exception -> 0x001a }
            goto L_0x001f;
        L_0x001a:
            r6 = "https://www.potato.im/p/androids";
            r5.loadUrl(r6);
        L_0x001f:
            return r1;
        L_0x0020:
            r0 = "http";
            r0 = r6.startsWith(r0);
            r2 = 1;
            if (r0 == 0) goto L_0x003d;
        L_0x0029:
            r0 = "https";
            r0 = r6.startsWith(r0);
            if (r0 != 0) goto L_0x0032;
        L_0x0031:
            goto L_0x003d;
        L_0x0032:
            r0 = android.os.Build.VERSION.SDK_INT;
            r3 = 26;
            if (r0 >= r3) goto L_0x003c;
        L_0x0038:
            r5.loadUrl(r6);
            return r2;
        L_0x003c:
            return r1;
        L_0x003d:
            return r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.WebViewDialog.Html5WebViewClient.shouldOverrideUrlLoading(com.tencent.smtt.sdk.WebView, java.lang.String):boolean");
        }

        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (VERSION.SDK_INT < 23) {
                WebViewDialog.this.loadErrorView();
            }
        }

        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame() != null) {
                WebViewDialog.this.loadErrorView();
            }
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame() != null) {
                WebViewDialog.this.loadErrorView();
            }
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WebViewDialog.this.isLoadError != null) {
                WebViewDialog.this.loadErrorView();
                return;
            }
            WebViewDialog.this.isLoadError = null;
            WebViewDialog.this.initContentView(2);
        }
    }

    public float getDimAmount() {
        return 0.0f;
    }

    public static WebViewDialog newInstance(String str, String str2) {
        Bundle bundle = new Bundle();
        Fragment webViewDialog = new WebViewDialog();
        bundle.putString("title", str);
        bundle.putString("url", str2);
        webViewDialog.setArguments(bundle);
        return webViewDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.title = bundle.getString("title");
        this.mUrl = bundle.getString("url");
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_bottom_webview;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        this.progressBar = (ProgressBar) view.findViewById(R.id.pb);
        this.flContentView = (FrameLayout) view.findViewById(R.id.fl_content_view);
        this.flRetryView = (FrameLayout) view.findViewById(R.id.fl_retry_view);
        textView.setText(TextUtils.isEmpty(this.title) != null ? "" : this.title);
        initWebView();
    }

    protected void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.tv_btn_reload).setOnClickListener(new -$$Lambda$WebViewDialog$XCqennQSv-Et8eEpUFbUiaEotbg());
        view = this.mDialog;
        if (view != null) {
            view.setOnKeyListener(new OnKeyListener() {
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (keyEvent.getAction() != null || i != 4 || WebViewDialog.this.mWebView == null || WebViewDialog.this.mWebView.canGoBack() == null) {
                        return null;
                    }
                    WebViewDialog.this.mWebView.goBack();
                    return true;
                }
            });
        }
    }

    public /* synthetic */ void lambda$initListener$0$WebViewDialog(View view) {
        view = this.mWebView;
        if (view != null) {
            view.loadUrl(this.mUrl);
        }
    }

    public double getHeightScale() {
        return this.maxHeightScale;
    }

    private void initWebView() {
        LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.mWebView = new Html5WebView(this.mContext.getApplicationContext());
        this.mWebView.setLayoutParams(layoutParams);
        this.flContentView.addView(this.mWebView);
        this.mWebView.setWebChromeClient(new Html5WebChromeClient());
        this.mWebView.setWebViewClient(new Html5WebViewClient());
        this.mWebView.setDownloadListener(new -$$Lambda$WebViewDialog$N9Jjx7ujmTbh54KH26uT563EoIA());
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.mUrl);
        }
    }

    public /* synthetic */ void lambda$initWebView$1$WebViewDialog(String str, String str2, String str3, String str4, long j) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (String str5) {
            str5.printStackTrace();
        }
    }

    private void initContentView(int i) {
        int i2 = 0;
        this.progressBar.setVisibility(i == 1 ? 0 : 8);
        this.flRetryView.setVisibility(i == 3 ? 0 : 4);
        WebView webView = this.mWebView;
        if (webView != null) {
            if (i != 2) {
                i2 = 4;
            }
            webView.setVisibility(i2);
        }
    }

    private void loadErrorView() {
        this.isLoadError = true;
        initContentView(3);
    }

    public void onResume() {
        super.onResume();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.onResume();
        }
    }

    public void onPause() {
        super.onPause();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.onPause();
        }
    }

    public void onDestroy() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.onWebViewDestroy();
            this.mWebView = null;
        }
        super.onDestroy();
    }
}
