package com.hex.wanshiwu.module.webview;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.hex.wanshiwu.base.C4194L;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import java.util.Locale;

/* loaded from: classes2.dex */
public class BDWebViewClient extends WebViewClient {

    /* renamed from: b */
    public WebViewFragment f28690b;

    /* renamed from: c */
    public String f28691c = "";

    public BDWebViewClient(WebViewFragment webViewFragment) {
        this.f28690b = webViewFragment;
    }

    /* renamed from: a */
    public final boolean m14777a(Uri uri) {
        this.f28690b.m14767a(uri);
        return true;
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
        if (this.f28690b.m14771Sa()) {
            this.f28690b.m14775Oa();
            this.f28690b.m14761n(false);
        }
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.f28690b.m14769Ua();
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        C4194L.m14954a(String.format(Locale.getDefault(), "on receive error %d", Integer.valueOf(i)));
        this.f28690b.m14768Va();
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri parse = Uri.parse(str);
        if (str.toString().contains("alipays://platformapi") || ((!str.toString().startsWith("http") && !str.toString().startsWith("file:")) || str.toString().contains("outmyWiew"))) {
            try {
                ContextCompat.m40148a(webView.getContext(), new Intent("android.intent.action.VIEW", Uri.parse(str.toString())), (Bundle) null);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        } else {
            this.f28691c = str.toString();
            return m14777a(parse);
        }
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri uri = Uri.EMPTY;
        if (Build.VERSION.SDK_INT >= 21) {
            uri = webResourceRequest.getUrl();
            if (webResourceRequest.getUrl().toString().contains("alipays://platformapi") || ((!webResourceRequest.getUrl().toString().startsWith("http") && !webResourceRequest.getUrl().toString().startsWith("file:")) || webResourceRequest.getUrl().toString().toString().contains("outmyWiew"))) {
                try {
                    ContextCompat.m40148a(webView.getContext(), new Intent("android.intent.action.VIEW", Uri.parse(webResourceRequest.getUrl().toString())), (Bundle) null);
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    return true;
                }
            }
        }
        this.f28691c = uri.toString();
        return m14777a(uri);
    }
}
