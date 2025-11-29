package ren.yale.android.cachewebviewlib;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.lzy.okgo.model.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7490c;
import okhttp3.CacheControl;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import ren.yale.android.cachewebviewlib.p356a.CacheExtensionConfig;
import ren.yale.android.cachewebviewlib.p357b.C7623b;
import ren.yale.android.cachewebviewlib.p357b.MimeTypeMapUtils;
import ren.yale.android.cachewebviewlib.p357b.NetUtils;
import ren.yale.android.cachewebviewlib.p357b.OKHttpFile;

/* renamed from: ren.yale.android.cachewebviewlib.f */
/* loaded from: classes2.dex */
public class WebViewCacheInterceptor implements WebViewRequestInterceptor {

    /* renamed from: a */
    public static final String f37558a = "WebResourceInterceptor-Key-Cache";

    /* renamed from: b */
    private File f37559b;

    /* renamed from: c */
    private long f37560c;

    /* renamed from: d */
    private long f37561d;

    /* renamed from: e */
    private long f37562e;

    /* renamed from: f */
    private CacheExtensionConfig f37563f;

    /* renamed from: g */
    private Context f37564g;

    /* renamed from: h */
    private boolean f37565h;

    /* renamed from: i */
    private CacheType f37566i;

    /* renamed from: j */
    private String f37567j;

    /* renamed from: k */
    private boolean f37568k;

    /* renamed from: l */
    private SSLSocketFactory f37569l;

    /* renamed from: m */
    private X509TrustManager f37570m;

    /* renamed from: n */
    private Dns f37571n;

    /* renamed from: o */
    private ResourceInterceptor f37572o;

    /* renamed from: p */
    private boolean f37573p;

    /* renamed from: q */
    private OkHttpClient f37574q = null;

    /* renamed from: r */
    private String f37575r = "";

    /* renamed from: s */
    private String f37576s = "";

    /* renamed from: t */
    private String f37577t = "";

    public WebViewCacheInterceptor(C7626a aVar) {
        this.f37567j = null;
        this.f37568k = false;
        this.f37569l = null;
        this.f37570m = null;
        this.f37571n = null;
        this.f37573p = false;
        this.f37563f = aVar.f37583e;
        this.f37559b = aVar.f37579a;
        this.f37560c = aVar.f37580b;
        this.f37566i = aVar.f37586h;
        this.f37561d = aVar.f37581c;
        this.f37562e = aVar.f37582d;
        this.f37564g = aVar.f37584f;
        this.f37565h = aVar.f37585g;
        this.f37567j = aVar.f37591m;
        this.f37570m = aVar.f37589k;
        this.f37569l = aVar.f37588j;
        this.f37568k = aVar.f37587i;
        this.f37572o = aVar.f37590l;
        this.f37573p = aVar.f37592n;
        this.f37571n = aVar.f37593o;
        m536f();
        if (m539d()) {
            m537e();
        }
    }

    /* renamed from: d */
    private boolean m539d() {
        return this.f37567j != null;
    }

    /* renamed from: e */
    private void m537e() {
        AssetsLoader.m588a().m587a(this.f37564g).m581b(this.f37567j).m583a(this.f37573p);
    }

    /* renamed from: f */
    private void m536f() {
        X509TrustManager x509TrustManager;
        OkHttpClient.C7587a b = new OkHttpClient.C7587a().m855a(new C7490c(this.f37559b, this.f37560c)).m843b(this.f37561d, TimeUnit.SECONDS).m836c(this.f37562e, TimeUnit.SECONDS).m839b(new HttpCacheInterceptor());
        if (this.f37568k) {
            b.m859a(new HostnameVerifier() { // from class: ren.yale.android.cachewebviewlib.f.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
        }
        SSLSocketFactory sSLSocketFactory = this.f37569l;
        if (!(sSLSocketFactory == null || (x509TrustManager = this.f37570m) == null)) {
            b.m857a(sSLSocketFactory, x509TrustManager);
        }
        Dns qVar = this.f37571n;
        if (qVar != null) {
            b.m849a(qVar);
        }
        this.f37574q = b.m837c();
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    @TargetApi(21)
    /* renamed from: a */
    public WebResourceResponse mo502a(WebResourceRequest webResourceRequest) {
        return m542a(webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
    }

    /* renamed from: g */
    private Map<String, String> m535g() {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(this.f37575r)) {
            hashMap.put("Origin", this.f37575r);
        }
        if (!TextUtils.isEmpty(this.f37576s)) {
            hashMap.put("Referer", this.f37576s);
        }
        if (!TextUtils.isEmpty(this.f37577t)) {
            hashMap.put(HttpHeaders.HEAD_KEY_USER_AGENT, this.f37577t);
        }
        return hashMap;
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public WebResourceResponse mo499a(String str) {
        return m542a(str, m535g());
    }

    /* renamed from: d */
    private boolean m538d(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("http")) {
            return false;
        }
        ResourceInterceptor eVar = this.f37572o;
        if (eVar != null && !eVar.m543a(str)) {
            return false;
        }
        String a = MimeTypeMapUtils.m558a(str);
        return !TextUtils.isEmpty(a) && !this.f37563f.m569c(a) && this.f37563f.m568d(a);
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo501a(WebView webView, String str) {
        if (m540c(str)) {
            webView.loadUrl(str);
            this.f37576s = webView.getUrl();
            this.f37575r = NetUtils.m554a(this.f37576s);
            this.f37577t = webView.getSettings().getUserAgentString();
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo498a(String str, String str2) {
        if (m540c(str)) {
            this.f37576s = str;
            this.f37575r = NetUtils.m554a(this.f37576s);
            this.f37577t = str2;
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo497a(String str, Map<String, String> map, String str2) {
        if (m540c(str)) {
            this.f37576s = str;
            this.f37575r = NetUtils.m554a(this.f37576s);
            this.f37577t = str2;
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo500a(WebView webView, String str, Map<String, String> map) {
        if (m540c(str)) {
            webView.loadUrl(str, map);
            this.f37576s = webView.getUrl();
            this.f37575r = NetUtils.m554a(this.f37576s);
            this.f37577t = webView.getSettings().getUserAgentString();
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo503a() {
        C7623b.m562a(this.f37559b.getAbsolutePath(), false);
        AssetsLoader.m588a().m580c();
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo496a(boolean z) {
        if (z) {
            this.f37566i = CacheType.FORCE;
        } else {
            this.f37566i = CacheType.NORMAL;
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: b */
    public InputStream mo494b(String str) {
        return OKHttpFile.m552a(this.f37559b, str);
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: b */
    public void mo495b() {
        AssetsLoader.m588a().m582b();
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: c */
    public File mo493c() {
        return this.f37559b;
    }

    /* renamed from: a */
    public void m541a(C7478ab.C7479a aVar, Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                aVar.m1868b(entry.getKey(), entry.getValue());
            }
        }
    }

    /* renamed from: a */
    private WebResourceResponse m542a(String str, Map<String, String> map) {
        InputStream a;
        if (this.f37566i == CacheType.NORMAL || !m538d(str)) {
            return null;
        }
        if (!m539d() || (a = AssetsLoader.m588a().m586a(str)) == null) {
            try {
                C7478ab.C7479a a2 = new C7478ab.C7479a().m1878a(str);
                if (this.f37563f.m565g(MimeTypeMapUtils.m558a(str))) {
                    map.put(f37558a, this.f37566i.ordinal() + "");
                }
                m541a(a2, map);
                if (!NetUtils.m555a(this.f37564g)) {
                    a2.m1873a(CacheControl.f36490b);
                }
                C7483ad b = this.f37574q.mo908a(a2.m1864d()).mo1744b();
                if (b.m1842l() != null) {
                    CacheWebViewLog.m545a(String.format("from cache: %s", str), this.f37565h);
                } else {
                    CacheWebViewLog.m545a(String.format("from server: %s", str), this.f37565h);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(MimeTypeMapUtils.m557b(str), "", b.m1846h().m1813e());
                if (b.m1851c() == 504 && !NetUtils.m555a(this.f37564g)) {
                    return null;
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    String e = b.m1849e();
                    if (TextUtils.isEmpty(e)) {
                        e = "OK";
                    }
                    try {
                        webResourceResponse.setStatusCodeAndReasonPhrase(b.m1851c(), e);
                        webResourceResponse.setResponseHeaders(NetUtils.m553a(b.m1847g().m1051e()));
                    } catch (Exception unused) {
                        return null;
                    }
                }
                return webResourceResponse;
            } catch (IOException e2) {
                e2.printStackTrace();
                return null;
            }
        } else {
            CacheWebViewLog.m545a(String.format("from assets: %s", str), this.f37565h);
            return new WebResourceResponse(MimeTypeMapUtils.m557b(str), "", a);
        }
    }

    /* compiled from: WebViewCacheInterceptor.java */
    /* renamed from: ren.yale.android.cachewebviewlib.f$a */
    /* loaded from: classes2.dex */
    public static class C7626a {

        /* renamed from: a */
        private File f37579a;

        /* renamed from: f */
        private Context f37584f;

        /* renamed from: l */
        private ResourceInterceptor f37590l;

        /* renamed from: b */
        private long f37580b = 104857600;

        /* renamed from: c */
        private long f37581c = 20;

        /* renamed from: d */
        private long f37582d = 20;

        /* renamed from: g */
        private boolean f37585g = true;

        /* renamed from: h */
        private CacheType f37586h = CacheType.FORCE;

        /* renamed from: i */
        private boolean f37587i = false;

        /* renamed from: j */
        private SSLSocketFactory f37588j = null;

        /* renamed from: k */
        private X509TrustManager f37589k = null;

        /* renamed from: m */
        private String f37591m = null;

        /* renamed from: n */
        private boolean f37592n = false;

        /* renamed from: o */
        private Dns f37593o = null;

        /* renamed from: e */
        private CacheExtensionConfig f37583e = new CacheExtensionConfig();

        public C7626a(Context context) {
            this.f37584f = context;
            this.f37579a = new File(context.getCacheDir().toString(), "CacheWebViewCache");
        }

        /* renamed from: a */
        public void m526a(ResourceInterceptor eVar) {
            this.f37590l = eVar;
        }

        /* renamed from: a */
        public C7626a m534a() {
            this.f37587i = true;
            return this;
        }

        /* renamed from: a */
        public C7626a m530a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (!(sSLSocketFactory == null || x509TrustManager == null)) {
                this.f37588j = sSLSocketFactory;
                this.f37589k = x509TrustManager;
            }
            return this;
        }

        /* renamed from: a */
        public C7626a m532a(File file) {
            if (file != null) {
                this.f37579a = file;
            }
            return this;
        }

        /* renamed from: a */
        public C7626a m533a(long j) {
            if (j > 1024) {
                this.f37580b = j;
            }
            return this;
        }

        /* renamed from: b */
        public C7626a m522b(long j) {
            if (j >= 0) {
                this.f37582d = j;
            }
            return this;
        }

        /* renamed from: c */
        public C7626a m519c(long j) {
            if (j >= 0) {
                this.f37581c = j;
            }
            return this;
        }

        /* renamed from: a */
        public C7626a m527a(CacheExtensionConfig aVar) {
            if (aVar != null) {
                this.f37583e = aVar;
            }
            return this;
        }

        /* renamed from: a */
        public C7626a m524a(boolean z) {
            this.f37585g = z;
            return this;
        }

        /* renamed from: a */
        public C7626a m528a(CacheType cacheType) {
            this.f37586h = cacheType;
            return this;
        }

        /* renamed from: b */
        public C7626a m520b(boolean z) {
            this.f37592n = z;
            return this;
        }

        /* renamed from: a */
        public C7626a m531a(String str) {
            if (str != null) {
                this.f37591m = str;
            }
            return this;
        }

        /* renamed from: a */
        public void m529a(Dns qVar) {
            this.f37593o = qVar;
        }

        /* renamed from: b */
        public WebViewRequestInterceptor m523b() {
            return new WebViewCacheInterceptor(this);
        }
    }

    /* renamed from: c */
    boolean m540c(String str) {
        return URLUtil.isValidUrl(str);
    }
}
