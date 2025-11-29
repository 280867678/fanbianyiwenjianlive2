package com.gen.mh.webapps.views;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.AttributeSet;
import android.webkit.JsResult;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import com.gen.mh.webapps.listener.PhotoSwitchListener;
import com.gen.mh.webapps.listener.WebViewCallback;
import java.util.Map;
import org.slf4j.Marker;

/* loaded from: classes.dex */
public class NoScrollerView extends WebView {
    public static boolean WebViewDebug = false;
    PaxWebChromeClient chromeClient;
    public Context mContext;
    public EditText mFocusDistraction;
    WebViewCallback webViewCallback;

    public NoScrollerView(Context context) {
        super(context);
        init(context);
    }

    public NoScrollerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public NoScrollerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    @SuppressLint({"NewApi"})
    public NoScrollerView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i, z);
        init(context);
    }

    private void initWebViewParams() {
        setScrollContainer(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setDomStorageEnabled(true);
        getSettings().setGeolocationEnabled(true);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 16) {
            getSettings().setAllowFileAccessFromFileURLs(true);
            getSettings().setAllowUniversalAccessFromFileURLs(true);
        }
        getSettings().setAllowContentAccess(true);
        if (Build.VERSION.SDK_INT >= 17) {
            getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        this.chromeClient = new PaxWebChromeClient(getContext()) { // from class: com.gen.mh.webapps.views.NoScrollerView.1
            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
                if (NoScrollerView.this.getContext() == null) {
                    return false;
                }
                new AlertDialog.Builder(NoScrollerView.this.getContext()).setMessage(str2).setPositiveButton("YES", new DialogInterface.OnClickListener() { // from class: com.gen.mh.webapps.views.NoScrollerView.1.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.confirm();
                    }
                }).setNegativeButton("NO", new DialogInterface.OnClickListener() { // from class: com.gen.mh.webapps.views.NoScrollerView.1.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.cancel();
                    }
                }).setCancelable(true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.gen.mh.webapps.views.NoScrollerView.1.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        jsResult.cancel();
                    }
                }).create().show();
                return true;
            }

            @Override // com.gen.mh.webapps.views.PaxWebChromeClient
            public void startActivity(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
                WebViewCallback webViewCallback = NoScrollerView.this.webViewCallback;
                if (webViewCallback != null) {
                    webViewCallback.checkPermissionAndStart(intent, i, photoSwitchListener);
                }
            }

            @Override // com.gen.mh.webapps.views.PaxWebChromeClient
            public void switchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
                WebViewCallback webViewCallback = NoScrollerView.this.webViewCallback;
                if (webViewCallback != null) {
                    webViewCallback.doSwitchPhotoOrAlbum(photoSwitchListener);
                }
            }
        };
        setWebChromeClient(this.chromeClient);
        if (Build.VERSION.SDK_INT >= 19) {
            WebView.setWebContentsDebuggingEnabled(WebViewDebug);
        }
        setWebViewClient(new WebViewClient() { // from class: com.gen.mh.webapps.views.NoScrollerView.2
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebResourceResponse shouldInterceptRequest = super.shouldInterceptRequest(webView, str);
                if (shouldInterceptRequest != null && Build.VERSION.SDK_INT >= 21) {
                    Map<String, String> responseHeaders = shouldInterceptRequest.getResponseHeaders();
                    responseHeaders.put("Access-Control-Allow-Origin", Marker.ANY_MARKER);
                    responseHeaders.put("Access-Control-Allow-Headers", "X-Requested-With");
                    responseHeaders.put("Access-Control-Allow-Methods", "GET,POST,OPTIONS");
                    shouldInterceptRequest.setResponseHeaders(responseHeaders);
                }
                return shouldInterceptRequest;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                return false;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return false;
            }
        });
    }

    public PaxWebChromeClient getPaxWebChromeClient() {
        return this.chromeClient;
    }

    public void init(Context context) {
        if (!isInEditMode()) {
            this.mContext = context;
            this.mFocusDistraction = new EditText(context);
            this.mFocusDistraction.setBackgroundResource(17170445);
            addView(this.mFocusDistraction);
            this.mFocusDistraction.getLayoutParams().width = 1;
            this.mFocusDistraction.getLayoutParams().height = 1;
            initWebViewParams();
        }
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        WebViewCallback webViewCallback = this.webViewCallback;
        if (webViewCallback != null) {
            webViewCallback.onScrollerChange(i3, i4);
        }
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
    }

    public void setUserAgent(String str) {
        getSettings().setUserAgentString(str);
    }

    public void setWebViewCallback(WebViewCallback webViewCallback) {
        this.webViewCallback = webViewCallback;
    }
}
