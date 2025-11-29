package com.niming.weipa.browser.activity;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class WebViewActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private WebViewActivity f29176b;

    @UiThread
    public WebViewActivity_ViewBinding(WebViewActivity webViewActivity) {
        this(webViewActivity, webViewActivity.getWindow().getDecorView());
    }

    @UiThread
    public WebViewActivity_ViewBinding(WebViewActivity webViewActivity, View view) {
        this.f29176b = webViewActivity;
        webViewActivity.webview = (WebView) Utils.m34300b(view, R.id.webview, "field 'webview'", WebView.class);
        webViewActivity.toolbar = (Toolbar) Utils.m34300b(view, R.id.toolbar, "field 'toolbar'", Toolbar.class);
        webViewActivity.titleView = (TitleView) Utils.m34300b(view, R.id.titleView, "field 'titleView'", TitleView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        WebViewActivity webViewActivity = this.f29176b;
        if (webViewActivity != null) {
            this.f29176b = null;
            webViewActivity.webview = null;
            webViewActivity.toolbar = null;
            webViewActivity.titleView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
