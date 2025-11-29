package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.slzhibo.library.http.utils.EncryptUtil;

/* renamed from: com.slzhibo.library.ui.view.widget.BannerWebView */
/* loaded from: classes2.dex */
public class BannerWebView extends FrameLayout {

    /* renamed from: b */
    public Html5WebView f8085b;

    public BannerWebView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14380a() {
        this.f8085b = new Html5WebView(getContext().getApplicationContext());
        this.f8085b.setBackgroundColor(0);
        this.f8085b.getSettings().setUseWideViewPort(true);
        this.f8085b.getSettings().setLoadWithOverviewMode(true);
        this.f8085b.getSettings().setBuiltInZoomControls(false);
        this.f8085b.getSettings().setSupportZoom(false);
        this.f8085b.getSettings().setDisplayZoomControls(false);
        this.f8085b.getSettings().setTextZoom(100);
        this.f8085b.setHorizontalScrollBarEnabled(false);
        this.f8085b.setVerticalScrollBarEnabled(false);
        this.f8085b.setTouchEnable(false);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f8085b.getSettings().setMixedContentMode(0);
        }
        addView(this.f8085b, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: b */
    public boolean m14378b() {
        Html5WebView html5WebView = this.f8085b;
        return html5WebView != null && html5WebView.m14369i();
    }

    /* renamed from: c */
    public void m14377c() {
        Html5WebView html5WebView = this.f8085b;
        if (html5WebView != null) {
            html5WebView.loadDataWithBaseURL(null, "", "text/html", EncryptUtil.CHARSET, null);
            this.f8085b.clearHistory();
            removeView(this.f8085b);
            this.f8085b.destroy();
            this.f8085b = null;
        }
    }

    public BannerWebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BannerWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14380a();
    }

    /* renamed from: a */
    public void m14379a(String str) {
        Html5WebView html5WebView = this.f8085b;
        if (html5WebView != null) {
            html5WebView.loadUrl(str);
        }
    }
}
