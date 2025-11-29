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
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.C6422c;
import okhttp3.CacheControl;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import ren.yale.android.cachewebviewlib.p329a.CacheExtensionConfig;
import ren.yale.android.cachewebviewlib.p330b.C6555b;
import ren.yale.android.cachewebviewlib.p330b.MimeTypeMapUtils;
import ren.yale.android.cachewebviewlib.p330b.NetUtils;
import ren.yale.android.cachewebviewlib.p330b.OKHttpFile;

/* renamed from: ren.yale.android.cachewebviewlib.f */
/* loaded from: classes2.dex */
public class WebViewCacheInterceptor implements WebViewRequestInterceptor {

    /* renamed from: a */
    public static final String f34040a = "WebResourceInterceptor-Key-Cache";

    /* renamed from: b */
    private File f34041b;

    /* renamed from: c */
    private long f34042c;

    /* renamed from: d */
    private long f34043d;

    /* renamed from: e */
    private long f34044e;

    /* renamed from: f */
    private CacheExtensionConfig f34045f;

    /* renamed from: g */
    private Context f34046g;

    /* renamed from: h */
    private boolean f34047h;

    /* renamed from: i */
    private CacheType f34048i;

    /* renamed from: j */
    private String f34049j;

    /* renamed from: k */
    private boolean f34050k;

    /* renamed from: l */
    private SSLSocketFactory f34051l;

    /* renamed from: m */
    private X509TrustManager f34052m;

    /* renamed from: n */
    private Dns f34053n;

    /* renamed from: o */
    private ResourceInterceptor f34054o;

    /* renamed from: p */
    private boolean f34055p;

    /* renamed from: q */
    private OkHttpClient f34056q = null;

    /* renamed from: r */
    private String f34057r = "";

    /* renamed from: s */
    private String f34058s = "";

    /* renamed from: t */
    private String f34059t = "";

    public WebViewCacheInterceptor(C6558a aVar) {
        this.f34049j = null;
        this.f34050k = false;
        this.f34051l = null;
        this.f34052m = null;
        this.f34053n = null;
        this.f34055p = false;
        this.f34045f = aVar.f34065e;
        this.f34041b = aVar.f34061a;
        this.f34042c = aVar.f34062b;
        this.f34048i = aVar.f34068h;
        this.f34043d = aVar.f34063c;
        this.f34044e = aVar.f34064d;
        this.f34046g = aVar.f34066f;
        this.f34047h = aVar.f34067g;
        this.f34049j = aVar.f34073m;
        this.f34052m = aVar.f34071k;
        this.f34051l = aVar.f34070j;
        this.f34050k = aVar.f34069i;
        this.f34054o = aVar.f34072l;
        this.f34055p = aVar.f34074n;
        this.f34053n = aVar.f34075o;
        m536f();
        if (m539d()) {
            m537e();
        }
    }

    /* renamed from: d */
    private boolean m539d() {
        return this.f34049j != null;
    }

    /* renamed from: e */
    private void m537e() {
        AssetsLoader.m588a().m587a(this.f34046g).m581b(this.f34049j).m583a(this.f34055p);
    }

    /* renamed from: f */
    private void m536f() {
        X509TrustManager x509TrustManager;
        OkHttpClient.C6519a b = new OkHttpClient.C6519a().m855a(new C6422c(this.f34041b, this.f34042c)).m843b(this.f34043d, TimeUnit.SECONDS).m836c(this.f34044e, TimeUnit.SECONDS).m839b(new HttpCacheInterceptor());
        if (this.f34050k) {
            b.m859a(new HostnameVerifier() { // from class: ren.yale.android.cachewebviewlib.f.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
        }
        SSLSocketFactory sSLSocketFactory = this.f34051l;
        if (!(sSLSocketFactory == null || (x509TrustManager = this.f34052m) == null)) {
            b.m857a(sSLSocketFactory, x509TrustManager);
        }
        Dns qVar = this.f34053n;
        if (qVar != null) {
            b.m849a(qVar);
        }
        this.f34056q = b.m837c();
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
        if (!TextUtils.isEmpty(this.f34057r)) {
            hashMap.put("Origin", this.f34057r);
        }
        if (!TextUtils.isEmpty(this.f34058s)) {
            hashMap.put("Referer", this.f34058s);
        }
        if (!TextUtils.isEmpty(this.f34059t)) {
            hashMap.put(HttpHeaders.HEAD_KEY_USER_AGENT, this.f34059t);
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
        ResourceInterceptor eVar = this.f34054o;
        if (eVar != null && !eVar.m543a(str)) {
            return false;
        }
        String a = MimeTypeMapUtils.m558a(str);
        return !TextUtils.isEmpty(a) && !this.f34045f.m569c(a) && this.f34045f.m568d(a);
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo501a(WebView webView, String str) {
        if (m540c(str)) {
            webView.loadUrl(str);
            this.f34058s = webView.getUrl();
            this.f34057r = NetUtils.m554a(this.f34058s);
            this.f34059t = webView.getSettings().getUserAgentString();
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo498a(String str, String str2) {
        if (m540c(str)) {
            this.f34058s = str;
            this.f34057r = NetUtils.m554a(this.f34058s);
            this.f34059t = str2;
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo497a(String str, Map<String, String> map, String str2) {
        if (m540c(str)) {
            this.f34058s = str;
            this.f34057r = NetUtils.m554a(this.f34058s);
            this.f34059t = str2;
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo500a(WebView webView, String str, Map<String, String> map) {
        if (m540c(str)) {
            webView.loadUrl(str, map);
            this.f34058s = webView.getUrl();
            this.f34057r = NetUtils.m554a(this.f34058s);
            this.f34059t = webView.getSettings().getUserAgentString();
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo503a() {
        C6555b.m562a(this.f34041b.getAbsolutePath(), false);
        AssetsLoader.m588a().m580c();
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: a */
    public void mo496a(boolean z) {
        if (z) {
            this.f34048i = CacheType.FORCE;
        } else {
            this.f34048i = CacheType.NORMAL;
        }
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: b */
    public InputStream mo494b(String str) {
        return OKHttpFile.m552a(this.f34041b, str);
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: b */
    public void mo495b() {
        AssetsLoader.m588a().m582b();
    }

    @Override // ren.yale.android.cachewebviewlib.WebViewRequestInterceptor
    /* renamed from: c */
    public File mo493c() {
        return this.f34041b;
    }

    /* renamed from: a */
    public void m541a(C6410ab.C6411a aVar, Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                aVar.m1868b(entry.getKey(), entry.getValue());
            }
        }
    }

    /* renamed from: a */
    private WebResourceResponse m542a(String str, Map<String, String> map) {
        InputStream a;
        if (this.f34048i == CacheType.NORMAL || !m538d(str)) {
            return null;
        }
        if (!m539d() || (a = AssetsLoader.m588a().m586a(str)) == null) {
            try {
                C6410ab.C6411a a2 = new C6410ab.C6411a().m1878a(str);
                if (this.f34045f.m565g(MimeTypeMapUtils.m558a(str))) {
                    map.put(f34040a, this.f34048i.ordinal() + "");
                }
                m541a(a2, map);
                if (!NetUtils.m555a(this.f34046g)) {
                    a2.m1873a(CacheControl.f32972b);
                }
                C6415ad b = this.f34056q.mo908a(a2.m1864d()).mo1744b();
                if (b.m1842l() != null) {
                    CacheWebViewLog.m545a(String.format("from cache: %s", str), this.f34047h);
                } else {
                    CacheWebViewLog.m545a(String.format("from server: %s", str), this.f34047h);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(MimeTypeMapUtils.m557b(str), "", b.m1846h().m1813e());
                if (b.m1851c() == 504 && !NetUtils.m555a(this.f34046g)) {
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
            CacheWebViewLog.m545a(String.format("from assets: %s", str), this.f34047h);
            return new WebResourceResponse(MimeTypeMapUtils.m557b(str), "", a);
        }
    }

    /* compiled from: WebViewCacheInterceptor.java */
    /* renamed from: ren.yale.android.cachewebviewlib.f$a */
    /* loaded from: classes2.dex */
    public static class C6558a {

        /* renamed from: a */
        private File f34061a;

        /* renamed from: f */
        private Context f34066f;

        /* renamed from: l */
        private ResourceInterceptor f34072l;

        /* renamed from: b */
        private long f34062b = 104857600;

        /* renamed from: c */
        private long f34063c = 20;

        /* renamed from: d */
        private long f34064d = 20;

        /* renamed from: g */
        private boolean f34067g = true;

        /* renamed from: h */
        private CacheType f34068h = CacheType.FORCE;

        /* renamed from: i */
        private boolean f34069i = false;

        /* renamed from: j */
        private SSLSocketFactory f34070j = null;

        /* renamed from: k */
        private X509TrustManager f34071k = null;

        /* renamed from: m */
        private String f34073m = null;

        /* renamed from: n */
        private boolean f34074n = false;

        /* renamed from: o */
        private Dns f34075o = null;

        /* renamed from: e */
        private CacheExtensionConfig f34065e = new CacheExtensionConfig();

        public C6558a(Context context) {
            this.f34066f = context;
            this.f34061a = new File(context.getCacheDir().toString(), "CacheWebViewCache");
        }

        /* renamed from: a */
        public void m526a(ResourceInterceptor eVar) {
            this.f34072l = eVar;
        }

        /* renamed from: a */
        public C6558a m534a() {
            this.f34069i = true;
            return this;
        }

        /* renamed from: a */
        public C6558a m530a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (!(sSLSocketFactory == null || x509TrustManager == null)) {
                this.f34070j = sSLSocketFactory;
                this.f34071k = x509TrustManager;
            }
            return this;
        }

        /* renamed from: a */
        public C6558a m532a(File file) {
            if (file != null) {
                this.f34061a = file;
            }
            return this;
        }

        /* renamed from: a */
        public C6558a m533a(long j) {
            if (j > 1024) {
                this.f34062b = j;
            }
            return this;
        }

        /* renamed from: b */
        public C6558a m522b(long j) {
            if (j >= 0) {
                this.f34064d = j;
            }
            return this;
        }

        /* renamed from: c */
        public C6558a m519c(long j) {
            if (j >= 0) {
                this.f34063c = j;
            }
            return this;
        }

        /* renamed from: a */
        public C6558a m527a(CacheExtensionConfig aVar) {
            if (aVar != null) {
                this.f34065e = aVar;
            }
            return this;
        }

        /* renamed from: a */
        public C6558a m524a(boolean z) {
            this.f34067g = z;
            return this;
        }

        /* renamed from: a */
        public C6558a m528a(CacheType cacheType) {
            this.f34068h = cacheType;
            return this;
        }

        /* renamed from: b */
        public C6558a m520b(boolean z) {
            this.f34074n = z;
            return this;
        }

        /* renamed from: a */
        public C6558a m531a(String str) {
            if (str != null) {
                this.f34073m = str;
            }
            return this;
        }

        /* renamed from: a */
        public void m529a(Dns qVar) {
            this.f34075o = qVar;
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
