package com.one.cucumber.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.one.cucumber.constants.C8890b;

/* loaded from: classes4.dex */
public class AppThemeWebView extends WebView {
    public AppThemeWebView(Context context) {
        super(context);
        m35622a();
    }

    public AppThemeWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m35622a();
    }

    public AppThemeWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m35622a();
    }

    /* renamed from: a */
    private void m35622a() {
        WebSettings settings = getSettings();
        settings.setBuiltInZoomControls(false);
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setBackgroundColor(0);
        if (getBackground() != null) {
            getBackground().setAlpha(0);
        }
    }

    /* renamed from: a */
    public void m35621a(String str) {
        loadDataWithBaseURL(null, "<font color='" + C8890b.f28920r + "'>" + str + "</font>", "text/html", "UTF-8", null);
    }
}
