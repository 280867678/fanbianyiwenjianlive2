package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewCallbackClient;

public class BannerWebView extends FrameLayout {
    private Html5WebView webView;

    public BannerWebView(@NonNull Context context) {
        this(context, null);
    }

    public BannerWebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BannerWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        this.webView = new Html5WebView(getContext().getApplicationContext());
        this.webView.setBackgroundColor(0);
        this.webView.getSettings().setUseWideViewPort(true);
        this.webView.getSettings().setLoadWithOverviewMode(true);
        this.webView.getSettings().setBuiltInZoomControls(false);
        this.webView.getSettings().setSupportZoom(false);
        this.webView.getSettings().setDisplayZoomControls(false);
        this.webView.getSettings().setTextZoom(100);
        this.webView.setHorizontalScrollBarEnabled(false);
        this.webView.setVerticalScrollBarEnabled(false);
        this.webView.setWebViewCallbackClient(new WebViewCallbackClient() {
            public void computeScroll(View view) {
            }

            public boolean dispatchTouchEvent(MotionEvent motionEvent, View view) {
                return false;
            }

            public void invalidate() {
            }

            public boolean onInterceptTouchEvent(MotionEvent motionEvent, View view) {
                return false;
            }

            public void onOverScrolled(int i, int i2, boolean z, boolean z2, View view) {
            }

            public void onScrollChanged(int i, int i2, int i3, int i4, View view) {
            }

            public boolean onTouchEvent(MotionEvent motionEvent, View view) {
                return true;
            }

            public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, View view) {
                return false;
            }
        });
        if (VERSION.SDK_INT >= 21) {
            this.webView.getSettings().setMixedContentMode(0);
        }
        addView(this.webView, new LayoutParams(-1, -1));
    }

    public boolean isLoadBoolean() {
        Html5WebView html5WebView = this.webView;
        return html5WebView != null && html5WebView.isLoadBoolean();
    }

    public void loadUrl(String str) {
        Html5WebView html5WebView = this.webView;
        if (html5WebView != null) {
            html5WebView.loadUrl(str);
        }
    }

    public void onDestroyWebView() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.loadDataWithBaseURL(null, "", "text/html", EncryptUtil.CHARSET, null);
            this.webView.clearHistory();
            removeView(this.webView);
            this.webView.destroy();
            this.webView = null;
        }
    }
}
