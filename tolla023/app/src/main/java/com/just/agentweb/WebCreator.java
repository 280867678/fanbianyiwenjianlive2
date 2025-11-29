package com.just.agentweb;

import android.webkit.WebView;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public interface WebCreator extends IWebIndicator {
    /* renamed from: create */
    WebCreator mo27674create();

    FrameLayout getWebParentLayout();

    WebView getWebView();

    int getWebViewType();
}
