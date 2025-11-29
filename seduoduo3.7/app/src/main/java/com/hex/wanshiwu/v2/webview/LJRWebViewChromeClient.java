package com.hex.wanshiwu.v2.webview;

import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LJRWebViewChromeClient.kt */
/* renamed from: com.hex.wanshiwu.v2.webview.LJRWebViewChromeClient */
/* loaded from: classes2.dex */
public final class LJRWebViewChromeClient extends WebChromeClient {
    @Nullable

    /* renamed from: a */
    public WebViewLoadProgressListener f32318a;

    /* renamed from: a */
    public final void m8842a(@NotNull WebViewLoadProgressListener progressListener) {
        Intrinsics.m3923c(progressListener, "progressListener");
        this.f32318a = progressListener;
    }

    /* renamed from: b */
    public final void m8841b(@NotNull WebViewLoadProgressListener progressListener) {
        Intrinsics.m3923c(progressListener, "progressListener");
        this.f32318a = null;
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient
    public void onProgressChanged(@Nullable WebView webView, int i) {
        super.onProgressChanged(webView, i);
        WebViewLoadProgressListener webViewLoadProgressListener = this.f32318a;
        if (webViewLoadProgressListener != null) {
            webViewLoadProgressListener.mo8840a(i);
        }
    }
}
