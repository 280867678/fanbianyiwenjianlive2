package com.seven.movie.p060ad.mvp.p061ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.p060ad.C3685R;

/* renamed from: com.seven.movie.ad.mvp.ui.activity.WebViewActivity_ViewBinding */
/* loaded from: classes8.dex */
public class WebViewActivity_ViewBinding implements Unbinder {
    private WebViewActivity target;

    @UiThread
    public WebViewActivity_ViewBinding(WebViewActivity webViewActivity) {
        this(webViewActivity, webViewActivity.getWindow().getDecorView());
    }

    @UiThread
    public WebViewActivity_ViewBinding(WebViewActivity webViewActivity, View view) {
        this.target = webViewActivity;
        webViewActivity.pbWebview = (ProgressBar) Utils.findRequiredViewAsType(view, C3685R.C3690id.pb_webview, "field 'pbWebview'", ProgressBar.class);
        webViewActivity.webview = (PMWebview) Utils.findRequiredViewAsType(view, C3685R.C3690id.webview, "field 'webview'", PMWebview.class);
        webViewActivity.llShare = (LinearLayout) Utils.findRequiredViewAsType(view, C3685R.C3690id.ll_share, "field 'llShare'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        WebViewActivity webViewActivity = this.target;
        if (webViewActivity != null) {
            this.target = null;
            webViewActivity.pbWebview = null;
            webViewActivity.webview = null;
            webViewActivity.llShare = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
