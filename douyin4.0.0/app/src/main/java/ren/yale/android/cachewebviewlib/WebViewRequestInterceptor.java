package ren.yale.android.cachewebviewlib;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

/* renamed from: ren.yale.android.cachewebviewlib.h */
/* loaded from: classes2.dex */
public interface WebViewRequestInterceptor {
    /* renamed from: a */
    WebResourceResponse mo502a(WebResourceRequest webResourceRequest);

    /* renamed from: a */
    WebResourceResponse mo499a(String str);

    /* renamed from: a */
    void mo503a();

    /* renamed from: a */
    void mo501a(WebView webView, String str);

    /* renamed from: a */
    void mo500a(WebView webView, String str, Map<String, String> map);

    /* renamed from: a */
    void mo498a(String str, String str2);

    /* renamed from: a */
    void mo497a(String str, Map<String, String> map, String str2);

    /* renamed from: a */
    void mo496a(boolean z);

    /* renamed from: b */
    InputStream mo494b(String str);

    /* renamed from: b */
    void mo495b();

    /* renamed from: c */
    File mo493c();
}
