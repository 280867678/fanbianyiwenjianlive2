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
import okhttp3.b0;
import okhttp3.c;
import okhttp3.d0;
import okhttp3.q;
import okhttp3.z;
import ren.yale.android.cachewebviewlib.j.d;
import ren.yale.android.cachewebviewlib.j.e;

/* compiled from: WebViewCacheInterceptor.java */
/* loaded from: classes2.dex */
public class f implements h {
    public static final String t = "WebResourceInterceptor-Key-Cache";

    /* renamed from: a  reason: collision with root package name */
    private File f10610a;

    /* renamed from: b  reason: collision with root package name */
    private long f10611b;

    /* renamed from: c  reason: collision with root package name */
    private long f10612c;

    /* renamed from: d  reason: collision with root package name */
    private long f10613d;
    private ren.yale.android.cachewebviewlib.i.a e;
    private Context f;
    private boolean g;
    private CacheType h;
    private String i;
    private boolean j;
    private SSLSocketFactory k;
    private X509TrustManager l;
    private q m;
    private e n;
    private boolean o;
    private z p = null;
    private String q = "";
    private String r = "";
    private String s = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebViewCacheInterceptor.java */
    /* loaded from: classes2.dex */
    public class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* compiled from: WebViewCacheInterceptor.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private File f10615a;
        private Context f;
        private e l;

        /* renamed from: b  reason: collision with root package name */
        private long f10616b = 104857600;

        /* renamed from: c  reason: collision with root package name */
        private long f10617c = 20;

        /* renamed from: d  reason: collision with root package name */
        private long f10618d = 20;
        private boolean g = true;
        private CacheType h = CacheType.FORCE;
        private boolean i = false;
        private SSLSocketFactory j = null;
        private X509TrustManager k = null;
        private String m = null;
        private boolean n = false;
        private q o = null;
        private ren.yale.android.cachewebviewlib.i.a e = new ren.yale.android.cachewebviewlib.i.a();

        public b(Context context) {
            this.f = context;
            this.f10615a = new File(context.getCacheDir().toString(), "CacheWebViewCache");
        }

        public void a(e eVar) {
            this.l = eVar;
        }

        public b b() {
            this.i = true;
            return this;
        }

        public b c(long j) {
            if (j >= 0) {
                this.f10618d = j;
            }
            return this;
        }

        public b a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (!(sSLSocketFactory == null || x509TrustManager == null)) {
                this.j = sSLSocketFactory;
                this.k = x509TrustManager;
            }
            return this;
        }

        public b b(long j) {
            if (j >= 0) {
                this.f10617c = j;
            }
            return this;
        }

        public b b(boolean z) {
            this.g = z;
            return this;
        }

        public b a(File file) {
            if (file != null) {
                this.f10615a = file;
            }
            return this;
        }

        public b a(long j) {
            if (j > 1024) {
                this.f10616b = j;
            }
            return this;
        }

        public b a(ren.yale.android.cachewebviewlib.i.a aVar) {
            if (aVar != null) {
                this.e = aVar;
            }
            return this;
        }

        public b a(CacheType cacheType) {
            this.h = cacheType;
            return this;
        }

        public b a(boolean z) {
            this.n = z;
            return this;
        }

        public b a(String str) {
            if (str != null) {
                this.m = str;
            }
            return this;
        }

        public void a(q qVar) {
            this.o = qVar;
        }

        public h a() {
            return new f(this);
        }
    }

    public f(b bVar) {
        this.i = null;
        this.j = false;
        this.k = null;
        this.l = null;
        this.m = null;
        this.o = false;
        this.e = bVar.e;
        this.f10610a = bVar.f10615a;
        this.f10611b = bVar.f10616b;
        this.h = bVar.h;
        this.f10612c = bVar.f10617c;
        this.f10613d = bVar.f10618d;
        this.f = bVar.f;
        this.g = bVar.g;
        this.i = bVar.m;
        this.l = bVar.k;
        this.k = bVar.j;
        this.j = bVar.i;
        this.n = bVar.l;
        this.o = bVar.n;
        this.m = bVar.o;
        f();
        if (g()) {
            e();
        }
    }

    private Map<String, String> d() {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(this.q)) {
            hashMap.put("Origin", this.q);
        }
        if (!TextUtils.isEmpty(this.r)) {
            hashMap.put("Referer", this.r);
        }
        if (!TextUtils.isEmpty(this.s)) {
            hashMap.put(HttpHeaders.HEAD_KEY_USER_AGENT, this.s);
        }
        return hashMap;
    }

    private void e() {
        ren.yale.android.cachewebviewlib.a.c().a(this.f).c(this.i).a(this.o);
    }

    private void f() {
        X509TrustManager x509TrustManager;
        z.b b2 = new z.b().a(new c(this.f10610a, this.f10611b)).b(this.f10612c, TimeUnit.SECONDS).d(this.f10613d, TimeUnit.SECONDS).b(new d());
        if (this.j) {
            b2.a(new a());
        }
        SSLSocketFactory sSLSocketFactory = this.k;
        if (!(sSLSocketFactory == null || (x509TrustManager = this.l) == null)) {
            b2.a(sSLSocketFactory, x509TrustManager);
        }
        q qVar = this.m;
        if (qVar != null) {
            b2.a(qVar);
        }
        this.p = b2.a();
    }

    private boolean g() {
        return this.i != null;
    }

    @Override // ren.yale.android.cachewebviewlib.h
    @TargetApi(21)
    public WebResourceResponse a(WebResourceRequest webResourceRequest) {
        return a(webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public void b() {
        ren.yale.android.cachewebviewlib.j.b.a(this.f10610a.getAbsolutePath(), false);
        ren.yale.android.cachewebviewlib.a.c().a();
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public File c() {
        return this.f10610a;
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public WebResourceResponse a(String str) {
        return a(str, d());
    }

    boolean c(String str) {
        return URLUtil.isValidUrl(str);
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public void a(WebView webView, String str) {
        if (c(str)) {
            webView.loadUrl(str);
            this.r = webView.getUrl();
            this.q = e.a(this.r);
            this.s = webView.getSettings().getUserAgentString();
        }
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public InputStream b(String str) {
        return ren.yale.android.cachewebviewlib.j.f.a(this.f10610a, str);
    }

    private boolean d(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("http")) {
            return false;
        }
        e eVar = this.n;
        if (eVar != null && !eVar.a(str)) {
            return false;
        }
        String a2 = d.a(str);
        return !TextUtils.isEmpty(a2) && !this.e.d(a2) && this.e.b(a2);
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public void a(String str, String str2) {
        if (c(str)) {
            this.r = str;
            this.q = e.a(this.r);
            this.s = str2;
        }
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public void a(String str, Map<String, String> map, String str2) {
        if (c(str)) {
            this.r = str;
            this.q = e.a(this.r);
            this.s = str2;
        }
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public void a(WebView webView, String str, Map<String, String> map) {
        if (c(str)) {
            webView.loadUrl(str, map);
            this.r = webView.getUrl();
            this.q = e.a(this.r);
            this.s = webView.getSettings().getUserAgentString();
        }
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public void a(boolean z) {
        if (z) {
            this.h = CacheType.FORCE;
        } else {
            this.h = CacheType.NORMAL;
        }
    }

    @Override // ren.yale.android.cachewebviewlib.h
    public void a() {
        ren.yale.android.cachewebviewlib.a.c().b();
    }

    public void a(b0.a aVar, Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                aVar.a(entry.getKey(), entry.getValue());
            }
        }
    }

    private WebResourceResponse a(String str, Map<String, String> map) {
        InputStream b2;
        if (this.h == CacheType.NORMAL || !d(str)) {
            return null;
        }
        if (!g() || (b2 = ren.yale.android.cachewebviewlib.a.c().b(str)) == null) {
            try {
                b0.a b3 = new b0.a().b(str);
                if (this.e.c(d.a(str))) {
                    map.put(t, this.h.ordinal() + "");
                }
                a(b3, map);
                if (!e.a(this.f)) {
                    b3.a(okhttp3.d.o);
                }
                d0 b4 = this.p.a(b3.a()).b();
                if (b4.S() != null) {
                    c.a(String.format("from cache: %s", str), this.g);
                } else {
                    c.a(String.format("from server: %s", str), this.g);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(d.c(str), "", b4.Q().Q());
                if (b4.U() == 504 && !e.a(this.f)) {
                    return null;
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    String Z = b4.Z();
                    if (TextUtils.isEmpty(Z)) {
                        Z = "OK";
                    }
                    try {
                        webResourceResponse.setStatusCodeAndReasonPhrase(b4.U(), Z);
                        webResourceResponse.setResponseHeaders(e.a(b4.W().e()));
                    } catch (Exception unused) {
                        return null;
                    }
                }
                return webResourceResponse;
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            c.a(String.format("from assets: %s", str), this.g);
            return new WebResourceResponse(d.c(str), "", b2);
        }
    }
}
