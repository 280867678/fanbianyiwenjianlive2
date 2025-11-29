package com.hex.wanshiwu.v2.webview;

import android.app.Activity;
import com.fanchen.imovie.util.SystemUtil;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsJVM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LJRWebViewClient.kt */
/* renamed from: com.hex.wanshiwu.v2.webview.LJRWebViewClient */
/* loaded from: classes2.dex */
public final class LJRWebViewClient extends WebViewClient {
    @NotNull

    /* renamed from: b */
    public final String f32319b;
    @NotNull

    /* renamed from: c */
    public final Activity f32320c;

    public LJRWebViewClient(@NotNull Activity activity) {
        Intrinsics.m3923c(activity, "activity");
        String simpleName = LJRWebViewClient.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "LJRWebViewClient::class.java.simpleName");
        this.f32319b = simpleName;
        this.f32320c = activity;
    }

    @Override // com.tencent.smtt.sdk.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        if (str == null || !StringsJVM.m3705a(str, ".apk", false, 2, null)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        SystemUtil.m31506a(this.f32320c, str);
        return true;
    }
}
