package com.gg.ssp.net.x.d.f;

import android.annotation.TargetApi;
import android.os.Build;
import android.text.TextUtils;
import com.amazonaws.services.s3.Headers;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.gg.ssp.net.x.a.b.e;
import com.gg.ssp.net.x.d.c.f;
import com.gg.ssp.net.x.d.d;
import com.gg.ssp.net.x.d.g;
import com.gg.ssp.net.x.d.m;
import com.gg.ssp.net.x.n.cache.DiskCacheEntity;
import com.gg.ssp.net.x.n.cache.LruDiskCache;
import com.liulishuo.okdownload.core.Util;
import java.io.Closeable;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TimeZone;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: HttpRequest */
public class b extends e {
    private static final CookieManager l = new CookieManager(com.gg.ssp.net.x.d.d.b.INSTANCE, CookiePolicy.ACCEPT_ALL);
    private String a = null;
    private boolean b = false;
    private InputStream i = null;
    private HttpURLConnection j = null;
    private int k = 0;

    public b(m mVar, Type type) {
        super(mVar, type);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.d.f.e
    public String a(m mVar) {
        String h = mVar.h();
        StringBuilder sb = new StringBuilder(h);
        if (!h.contains("?")) {
            sb.append("?");
        } else if (!h.endsWith("?")) {
            sb.append("&");
        }
        List<e> d = mVar.d();
        if (d != null) {
            for (e eVar : d) {
                String str = eVar.a;
                String b2 = eVar.b();
                if (!TextUtils.isEmpty(str) && b2 != null) {
                    sb.append(URLEncoder.encode(str, mVar.a()).replaceAll("\\+", "%20"));
                    sb.append("=");
                    sb.append(URLEncoder.encode(b2, mVar.a()).replaceAll("\\+", "%20"));
                    sb.append("&");
                }
            }
        }
        if (sb.charAt(sb.length() - 1) == '&') {
            sb.deleteCharAt(sb.length() - 1);
        }
        if (sb.charAt(sb.length() - 1) == '?') {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public String b() {
        URL url;
        String str = this.c;
        HttpURLConnection httpURLConnection = this.j;
        return (httpURLConnection == null || (url = httpURLConnection.getURL()) == null) ? str : url.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:73:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0187  */
    @Override // com.gg.ssp.net.x.d.f.e
    @TargetApi(19)
    public void c() {
        f f;
        boolean z = false;
        this.b = false;
        this.k = 0;
        URL url = new URL(this.c);
        Proxy n = this.d.n();
        if (n != null) {
            this.j = (HttpURLConnection) url.openConnection(n);
        } else {
            this.j = (HttpURLConnection) url.openConnection();
        }
        if (Build.VERSION.SDK_INT < 19) {
            this.j.setRequestProperty(Headers.CONNECTION, MainFragment.CLOSE_EVENT);
        }
        this.j.setReadTimeout(this.d.q());
        this.j.setConnectTimeout(this.d.p());
        this.j.setInstanceFollowRedirects(this.d.C() == null);
        if (this.j instanceof HttpsURLConnection) {
            SSLSocketFactory j2 = this.d.j();
            if (j2 != null) {
                ((HttpsURLConnection) this.j).setSSLSocketFactory(j2);
            }
            HostnameVerifier k2 = this.d.k();
            if (k2 != null) {
                ((HttpsURLConnection) this.j).setHostnameVerifier(k2);
            }
        }
        if (this.d.l()) {
            try {
                List<String> list = l.get(url.toURI(), new HashMap(0)).get("Cookie");
                if (list != null) {
                    this.j.setRequestProperty("Cookie", TextUtils.join(";", list));
                }
            } catch (Throwable th) {
                com.gg.ssp.net.x.a.b.f.b(th.getMessage(), th);
            }
        }
        List<d> c = this.d.c();
        if (c != null) {
            for (d dVar : c) {
                String str = dVar.a;
                String b2 = dVar.b();
                if (!TextUtils.isEmpty(str)) {
                    if (dVar.c) {
                        this.j.setRequestProperty(str, b2);
                    } else {
                        this.j.addRequestProperty(str, b2);
                    }
                }
            }
        }
        if (this.g != null) {
            this.g.a(this);
        }
        if (this.h != null) {
            this.h.a(this);
        }
        g b3 = this.d.b();
        try {
            this.j.setRequestMethod(b3.toString());
        } catch (ProtocolException e) {
            Field declaredField = HttpURLConnection.class.getDeclaredField("method");
            declaredField.setAccessible(true);
            declaredField.set(this.j, b3.toString());
        }
        if (g.c(b3) && (f = this.d.f()) != null) {
            if (f instanceof com.gg.ssp.net.x.d.c.e) {
                ((com.gg.ssp.net.x.d.c.e) f).a(this.f);
            }
            String a2 = f.a();
            if (!TextUtils.isEmpty(a2)) {
                this.j.setRequestProperty("Content-Type", a2);
            }
            long b4 = f.b();
            if (b4 < 0) {
                this.j.setChunkedStreamingMode(262144);
            } else {
                if (b4 < 2147483647L) {
                    this.j.setFixedLengthStreamingMode((int) b4);
                } else if (Build.VERSION.SDK_INT >= 19) {
                    this.j.setFixedLengthStreamingMode(b4);
                } else {
                    this.j.setChunkedStreamingMode(262144);
                }
                if (!z) {
                    this.j.setRequestProperty(Util.TRANSFER_ENCODING, Util.VALUE_CHUNKED);
                } else {
                    this.j.setRequestProperty("Content-Length", String.valueOf(b4));
                }
                this.j.setDoOutput(true);
                f.a(this.j.getOutputStream());
            }
            z = true;
            if (!z) {
            }
            this.j.setDoOutput(true);
            f.a(this.j.getOutputStream());
        }
        if (this.d.l()) {
            try {
                Map<String, List<String>> headerFields = this.j.getHeaderFields();
                if (headerFields != null) {
                    l.put(url.toURI(), headerFields);
                }
            } catch (Throwable th2) {
                com.gg.ssp.net.x.a.b.f.b(th2.getMessage(), th2);
            }
        }
        this.k = this.j.getResponseCode();
        if (this.g != null) {
            this.g.b(this);
        }
        if (this.h != null) {
            this.h.b(this);
        }
        int i2 = this.k;
        if (i2 == 204 || i2 == 205) {
            throw new com.gg.ssp.net.x.c.d(this.k, k());
        } else if (i2 < 300) {
            this.b = true;
            return;
        } else {
            com.gg.ssp.net.x.c.d dVar2 = new com.gg.ssp.net.x.c.d(i2, k());
            try {
                dVar2.a(com.gg.ssp.net.x.a.b.d.a(a(), this.d.a()));
            } catch (Throwable th3) {
                com.gg.ssp.net.x.a.b.f.c(th3.getMessage(), th3);
            }
            com.gg.ssp.net.x.a.b.f.b(dVar2.toString() + ", url: " + this.c);
            throw dVar2;
        }
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public boolean d() {
        return this.b;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public String e() {
        if (this.a == null) {
            this.a = this.d.i();
            if (TextUtils.isEmpty(this.a)) {
                this.a = this.d.toString();
            }
        }
        return this.a;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public Object f() {
        this.b = true;
        return super.f();
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public Object g() {
        this.b = true;
        DiskCacheEntity diskCacheEntity = LruDiskCache.getDiskCache(this.d.r()).setMaxSize(this.d.s()).get(e());
        if (diskCacheEntity == null) {
            return null;
        }
        if (g.b(this.d.b())) {
            Date lastModify = diskCacheEntity.getLastModify();
            if (lastModify.getTime() > 0) {
                this.d.a(Headers.GET_OBJECT_IF_MODIFIED_SINCE, a(lastModify));
            }
            String etag = diskCacheEntity.getEtag();
            if (!TextUtils.isEmpty(etag)) {
                this.d.a(Headers.GET_OBJECT_IF_NONE_MATCH, etag);
            }
        }
        return this.e.b(diskCacheEntity);
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public void h() {
        this.d.a(Headers.GET_OBJECT_IF_MODIFIED_SINCE, (String) null);
        this.d.a(Headers.GET_OBJECT_IF_NONE_MATCH, (String) null);
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public InputStream a() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection != null && this.i == null) {
            this.i = httpURLConnection.getResponseCode() >= 400 ? this.j.getErrorStream() : this.j.getInputStream();
        }
        return this.i;
    }

    @Override // com.gg.ssp.net.x.d.f.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = this.i;
        if (inputStream != null) {
            com.gg.ssp.net.x.a.b.d.a((Closeable) inputStream);
            this.i = null;
        }
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public long i() {
        HttpURLConnection httpURLConnection = this.j;
        long j2 = -1;
        if (httpURLConnection != null) {
            try {
                String headerField = httpURLConnection.getHeaderField("content-length");
                if (headerField != null) {
                    j2 = Long.parseLong(headerField);
                }
            } catch (Throwable th) {
                com.gg.ssp.net.x.a.b.f.b(th.getMessage(), th);
            }
        }
        if (j2 >= 1) {
            return j2;
        }
        try {
            return (long) a().available();
        } catch (Throwable unused) {
            return j2;
        }
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public int j() {
        if (this.j != null) {
            return this.k;
        }
        return a() != null ? 200 : 404;
    }

    public String k() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection != null) {
            return URLDecoder.decode(httpURLConnection.getResponseMessage(), this.d.a());
        }
        return null;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public long l() {
        HttpURLConnection httpURLConnection = this.j;
        long j2 = -1;
        if (httpURLConnection == null) {
            return -1;
        }
        String headerField = httpURLConnection.getHeaderField(Headers.CACHE_CONTROL);
        if (!TextUtils.isEmpty(headerField)) {
            StringTokenizer stringTokenizer = new StringTokenizer(headerField, ",");
            while (true) {
                if (!stringTokenizer.hasMoreTokens()) {
                    break;
                }
                String lowerCase = stringTokenizer.nextToken().trim().toLowerCase();
                if (lowerCase.startsWith("max-age")) {
                    int indexOf = lowerCase.indexOf(61);
                    if (indexOf > 0) {
                        try {
                            long parseLong = Long.parseLong(lowerCase.substring(indexOf + 1).trim());
                            if (parseLong > 0) {
                                j2 = System.currentTimeMillis() + (parseLong * 1000);
                            }
                        } catch (Throwable th) {
                            com.gg.ssp.net.x.a.b.f.b(th.getMessage(), th);
                        }
                    }
                }
            }
        }
        if (j2 <= 0) {
            j2 = this.j.getExpiration();
        }
        long currentTimeMillis = (j2 > 0 || this.d.t() <= 0) ? j2 : System.currentTimeMillis() + this.d.t();
        if (currentTimeMillis <= 0) {
            return Long.MAX_VALUE;
        }
        return currentTimeMillis;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public long m() {
        return a(Headers.LAST_MODIFIED, System.currentTimeMillis());
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public String n() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderField(Headers.ETAG);
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public String a(String str) {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderField(str);
    }

    public long a(String str, long j2) {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection == null) {
            return j2;
        }
        return httpURLConnection.getHeaderFieldDate(str, j2);
    }

    private static String a(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM y HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(date);
    }
}
