package com.wasai.apk.activity;

import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.CommonWebViewActivity;

/* loaded from: classes2.dex */
public class CommonWebViewActivity_ViewBinding<T extends CommonWebViewActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20512b;

    public CommonWebViewActivity_ViewBinding(T t, View view) {
        this.f20512b = t;
        t.mWebView = (WebView) Utils.m21577a(view, R.id.content_wb, "field 'mWebView'", WebView.class);
        t.mProgressBar = (ProgressBar) Utils.m21577a(view, R.id.progressbar, "field 'mProgressBar'", ProgressBar.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20512b;
        if (t != null) {
            t.mWebView = null;
            t.mProgressBar = null;
            this.f20512b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
