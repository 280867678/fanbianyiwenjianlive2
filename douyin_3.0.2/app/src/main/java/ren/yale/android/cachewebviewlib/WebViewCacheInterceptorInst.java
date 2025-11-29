package ren.yale.android.cachewebviewlib;

import android.annotation.TargetApi;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptor;

/* renamed from: ren.yale.android.cachewebviewlib.g */
/* loaded from: classes2.dex */
public class WebViewCacheInterceptorInst implements WebViewRequestInterceptor {

    /* renamed from: a */
    private static volatile WebViewCacheInterceptorInst f34076a;

    /* renamed from: b */
    private WebViewRequestInterceptor f34077b;

    /* renamed from: a */
    public void m505a(WebViewCacheInterceptor.C6558a aVar) {
        if (aVar != null) {
            this.f34077b = aVar.m523b();
        }
    }

    /* renamed from: d */
    public static WebViewCacheInterceptorInst m504d() {
        if (f34076a == null) {
            synchronized (WebViewCacheInterceptorInst.class) {
                if (f34076a == null) {
                    f34076a = new WebViewCacheInterceptorInst();
                }
            }
        }
        return f34076a;
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    @TargetApi(21)
    /* renamed from: a */
    public WebResourceResponse mo502a(WebResourceRequest webResourceRequest) {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar == null) {
            return null;
        }
        return hVar.mo502a(webResourceRequest);
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public WebResourceResponse mo499a(String str) {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar == null) {
            return null;
        }
        return hVar.mo499a(str);
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo501a(WebView webView, String str) {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar != null) {
            hVar.mo501a(webView, str);
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo498a(String str, String str2) {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar != null) {
            hVar.mo498a(str, str2);
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo497a(String str, Map<String, String> map, String str2) {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar != null) {
            hVar.mo497a(str, map, str2);
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo500a(WebView webView, String str, Map<String, String> map) {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar != null) {
            hVar.mo500a(webView, str, map);
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo503a() {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar != null) {
            hVar.mo503a();
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo496a(boolean z) {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar != null) {
            hVar.mo496a(z);
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: b */
    public InputStream mo494b(String str) {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar == null) {
            return null;
        }
        return hVar.mo494b(str);
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: b */
    public void mo495b() {
        AssetsLoader.m588a().m582b();
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: c */
    public File mo493c() {
        WebViewRequestInterceptor hVar = this.f34077b;
        if (hVar == null) {
            return null;
        }
        return hVar.mo493c();
    }
}
