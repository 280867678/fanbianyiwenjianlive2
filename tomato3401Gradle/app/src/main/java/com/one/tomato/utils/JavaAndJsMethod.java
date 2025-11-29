package com.one.tomato.utils;

import android.app.Activity;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.one.tomato.mvp.ui.login.view.LoginActivity;
import com.one.tomato.ui.mine.MyShareActivity;

/* loaded from: classes3.dex */
public class JavaAndJsMethod {
    private Activity activity;

    public JavaAndJsMethod(Activity activity, WebView webView) {
        this.activity = activity;
    }

    @JavascriptInterface
    public void login() {
        LoginActivity.Companion.startActivity(this.activity);
    }

    @JavascriptInterface
    public void finish() {
        Activity activity = this.activity;
        if (activity != null && !activity.isDestroyed()) {
            this.activity.finish();
        }
    }

    @JavascriptInterface
    public void jumpToPotato() {
        AppUtil.startBrowseView(DBUtil.getSystemParam().getPotatoUrl());
    }

    @JavascriptInterface
    public void startActionView(int i, String str) {
        AppUtil.startActionView(i, str, this.activity);
    }

    @JavascriptInterface
    public void startShareView() {
        MyShareActivity.startActivity(this.activity);
    }
}
