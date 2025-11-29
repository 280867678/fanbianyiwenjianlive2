package com.hex.wanshiwu.module.webview;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;

/* loaded from: classes2.dex */
public class WebViewFragment_ViewBinding implements Unbinder {

    /* renamed from: a */
    public WebViewFragment f28697a;

    @UiThread
    public WebViewFragment_ViewBinding(WebViewFragment webViewFragment, View view) {
        this.f28697a = webViewFragment;
        webViewFragment.mWebView = (BDWebView) Utils.m36106b(view, R.id.web_view, "field 'mWebView'", BDWebView.class);
        webViewFragment.tabHead_title = (LinearLayout) Utils.m36106b(view, R.id.webview_tabHead_title, "field 'tabHead_title'", LinearLayout.class);
        webViewFragment.txtTitle = (TextView) Utils.m36106b(view, R.id.txtTitle, "field 'txtTitle'", TextView.class);
        webViewFragment.btn_back = (LinearLayout) Utils.m36106b(view, R.id.btn_back, "field 'btn_back'", LinearLayout.class);
        webViewFragment.mSwipeRefreshLayout = (SwipeRefreshLayout) Utils.m36106b(view, R.id.swipe_refresh_layout, "field 'mSwipeRefreshLayout'", SwipeRefreshLayout.class);
        webViewFragment.progressBar = (ProgressBar) Utils.m36106b(view, R.id.progress, "field 'progressBar'", ProgressBar.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        WebViewFragment webViewFragment = this.f28697a;
        if (webViewFragment != null) {
            this.f28697a = null;
            webViewFragment.mWebView = null;
            webViewFragment.tabHead_title = null;
            webViewFragment.txtTitle = null;
            webViewFragment.btn_back = null;
            webViewFragment.mSwipeRefreshLayout = null;
            webViewFragment.progressBar = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
