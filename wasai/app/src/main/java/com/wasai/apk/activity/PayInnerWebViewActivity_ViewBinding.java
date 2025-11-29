package com.wasai.apk.activity;

import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.PayInnerWebViewActivity;

/* loaded from: classes2.dex */
public class PayInnerWebViewActivity_ViewBinding<T extends PayInnerWebViewActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20782b;

    public PayInnerWebViewActivity_ViewBinding(T t, View view) {
        this.f20782b = t;
        t.mWebView = (WebView) Utils.m21577a(view, R.id.content_wb, "field 'mWebView'", WebView.class);
        t.mProgressBar = (ProgressBar) Utils.m21577a(view, R.id.progressbar, "field 'mProgressBar'", ProgressBar.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20782b;
        if (t != null) {
            t.mWebView = null;
            t.mProgressBar = null;
            this.f20782b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
