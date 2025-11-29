package com.squareup.okhttp.internal.p332b;

import com.squareup.okhttp.AbstractC11955t;
import com.squareup.okhttp.AbstractC11961v;
import com.squareup.okhttp.C11941m;
import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.C11945o;
import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import com.squareup.okhttp.internal.C11892i;
import com.squareup.okhttp.internal.p331a.C11853i;
import com.squareup.okhttp.internal.p331a.C11860n;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CacheResponse;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.SecureCacheResponse;
import java.net.URI;
import java.net.URLConnection;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okio.AbstractC20178e;
import okio.C20188o;

/* renamed from: com.squareup.okhttp.internal.b.e */
/* loaded from: classes5.dex */
public final class C11873e {
    private C11873e() {
    }

    /* renamed from: a */
    public static C11958u m32423a(URI uri, URLConnection uRLConnection) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        C11958u.C11960a aVar = new C11958u.C11960a();
        Certificate[] certificateArr = null;
        aVar.m31910a(m32424a(uri, httpURLConnection.getRequestMethod(), null));
        C11860n a = C11860n.m32514a(m32417b(httpURLConnection));
        aVar.m31913a(a.f40297c);
        aVar.m31914a(a.f40298d);
        aVar.m31906a(a.f40299e);
        C11942n a2 = m32425a(httpURLConnection);
        aVar.m31911a(a2);
        aVar.m31907a(m32430a(a2, uRLConnection.getInputStream()));
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            try {
                certificateArr = httpsURLConnection.getServerCertificates();
            } catch (SSLPeerUnverifiedException unused) {
            }
            aVar.m31912a(C11941m.m32086a(httpsURLConnection.getCipherSuite(), m32421a(certificateArr), m32421a(httpsURLConnection.getLocalCertificates())));
        }
        return aVar.m31915a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C11958u m32428a(C11952s sVar, CacheResponse cacheResponse) throws IOException {
        List<Certificate> list;
        C11958u.C11960a aVar = new C11958u.C11960a();
        aVar.m31910a(sVar);
        C11860n a = C11860n.m32514a(m32418b(cacheResponse));
        aVar.m31913a(a.f40297c);
        aVar.m31914a(a.f40298d);
        aVar.m31906a(a.f40299e);
        C11942n a2 = m32426a(cacheResponse);
        aVar.m31911a(a2);
        aVar.m31907a(m32430a(a2, cacheResponse.getBody()));
        if (cacheResponse instanceof SecureCacheResponse) {
            SecureCacheResponse secureCacheResponse = (SecureCacheResponse) cacheResponse;
            try {
                list = secureCacheResponse.getServerCertificateChain();
            } catch (SSLPeerUnverifiedException unused) {
                list = Collections.emptyList();
            }
            List<Certificate> localCertificateChain = secureCacheResponse.getLocalCertificateChain();
            if (localCertificateChain == null) {
                localCertificateChain = Collections.emptyList();
            }
            aVar.m31912a(C11941m.m32086a(secureCacheResponse.getCipherSuite(), list, localCertificateChain));
        }
        return aVar.m31915a();
    }

    /* renamed from: a */
    public static C11952s m32424a(URI uri, String str, Map<String, List<String>> map) {
        C11952s.C11954a a = new C11952s.C11954a().m31965a(uri.toString()).m31964a(str, (AbstractC11955t) null);
        if (map != null) {
            a.m31969a(m32422a(map));
        }
        return a.m31953d();
    }

    /* renamed from: a */
    public static CacheResponse m32427a(final C11958u uVar) {
        final C11942n g = uVar.m31928g();
        final AbstractC11961v h = uVar.m31926h();
        if (!uVar.m31943a().m31971j()) {
            return new CacheResponse() { // from class: com.squareup.okhttp.internal.b.e.2
                @Override // java.net.CacheResponse
                public Map<String, List<String>> getHeaders() throws IOException {
                    return C11853i.m32553a(C11942n.this, C11860n.m32515a(uVar).toString());
                }

                @Override // java.net.CacheResponse
                public InputStream getBody() throws IOException {
                    AbstractC11961v vVar = h;
                    if (vVar == null) {
                        return null;
                    }
                    return vVar.m31886d();
                }
            };
        }
        final C11941m f = uVar.m31930f();
        return new SecureCacheResponse() { // from class: com.squareup.okhttp.internal.b.e.1
            @Override // java.net.SecureCacheResponse
            public String getCipherSuite() {
                C11941m mVar = C11941m.this;
                if (mVar != null) {
                    return mVar.m32087a();
                }
                return null;
            }

            @Override // java.net.SecureCacheResponse
            public List<Certificate> getLocalCertificateChain() {
                C11941m mVar = C11941m.this;
                if (mVar == null) {
                    return null;
                }
                List<Certificate> d = mVar.m32082d();
                if (d.size() > 0) {
                    return d;
                }
                return null;
            }

            @Override // java.net.SecureCacheResponse
            public List<Certificate> getServerCertificateChain() throws SSLPeerUnverifiedException {
                C11941m mVar = C11941m.this;
                if (mVar == null) {
                    return null;
                }
                List<Certificate> b = mVar.m32084b();
                if (b.size() > 0) {
                    return b;
                }
                return null;
            }

            @Override // java.net.SecureCacheResponse
            public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
                C11941m mVar = C11941m.this;
                if (mVar == null) {
                    return null;
                }
                return mVar.m32083c();
            }

            @Override // java.net.SecureCacheResponse
            public Principal getLocalPrincipal() {
                C11941m mVar = C11941m.this;
                if (mVar == null) {
                    return null;
                }
                return mVar.m32081e();
            }

            @Override // java.net.CacheResponse
            public Map<String, List<String>> getHeaders() throws IOException {
                return C11853i.m32553a(g, C11860n.m32515a(uVar).toString());
            }

            @Override // java.net.CacheResponse
            public InputStream getBody() throws IOException {
                AbstractC11961v vVar = h;
                if (vVar == null) {
                    return null;
                }
                return vVar.m31886d();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static HttpURLConnection m32419b(C11958u uVar) {
        if (uVar.m31943a().m31971j()) {
            return new C11878b(new C11877a(uVar));
        }
        return new C11877a(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Map<String, List<String>> m32429a(C11952s sVar) {
        return C11853i.m32553a(sVar.m31978e(), (String) null);
    }

    /* renamed from: a */
    private static C11942n m32426a(CacheResponse cacheResponse) throws IOException {
        return m32422a(cacheResponse.getHeaders());
    }

    /* renamed from: a */
    private static C11942n m32425a(HttpURLConnection httpURLConnection) {
        return m32422a(httpURLConnection.getHeaderFields());
    }

    /* renamed from: a */
    static C11942n m32422a(Map<String, List<String>> map) {
        C11942n.C11944a aVar = new C11942n.C11944a();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                for (String str : entry.getValue()) {
                    aVar.m32067a(key, str);
                }
            }
        }
        return aVar.m32070a();
    }

    /* renamed from: b */
    private static String m32417b(HttpURLConnection httpURLConnection) {
        return httpURLConnection.getHeaderField((String) null);
    }

    /* renamed from: b */
    private static String m32418b(CacheResponse cacheResponse) throws IOException {
        return m32416b(cacheResponse.getHeaders());
    }

    /* renamed from: b */
    static String m32416b(Map<String, List<String>> map) {
        List<String> list = map.get(null);
        if (list == null || list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: a */
    private static AbstractC11961v m32430a(final C11942n nVar, InputStream inputStream) {
        final AbstractC20178e a = C20188o.m7401a(C20188o.m7409a(inputStream));
        return new AbstractC11961v() { // from class: com.squareup.okhttp.internal.b.e.3
            @Override // com.squareup.okhttp.AbstractC11961v
            /* renamed from: a */
            public C11945o mo31889a() {
                String a2 = C11942n.this.m32078a("Content-Type");
                if (a2 == null) {
                    return null;
                }
                return C11945o.m32061a(a2);
            }

            @Override // com.squareup.okhttp.AbstractC11961v
            /* renamed from: b */
            public long mo31888b() {
                return C11853i.m32554a(C11942n.this);
            }

            @Override // com.squareup.okhttp.AbstractC11961v
            /* renamed from: c */
            public AbstractC20178e mo31887c() {
                return a;
            }
        };
    }

    /* renamed from: com.squareup.okhttp.internal.b.e$a */
    /* loaded from: classes5.dex */
    private static final class C11877a extends HttpURLConnection {

        /* renamed from: a */
        private final C11952s f40366a;

        /* renamed from: b */
        private final C11958u f40367b;

        @Override // java.net.URLConnection
        public boolean getAllowUserInteraction() {
            return false;
        }

        @Override // java.net.URLConnection
        public int getConnectTimeout() {
            return 0;
        }

        @Override // java.net.URLConnection
        public boolean getDoInput() {
            return true;
        }

        @Override // java.net.HttpURLConnection
        public InputStream getErrorStream() {
            return null;
        }

        @Override // java.net.URLConnection
        public long getIfModifiedSince() {
            return 0L;
        }

        @Override // java.net.URLConnection
        public int getReadTimeout() {
            return 0;
        }

        @Override // java.net.HttpURLConnection
        public boolean usingProxy() {
            return false;
        }

        public C11877a(C11958u uVar) {
            super(uVar.m31943a().m31988a());
            this.f40366a = uVar.m31943a();
            this.f40367b = uVar;
            boolean z = true;
            this.connected = true;
            this.doOutput = uVar.m31926h() != null ? false : z;
            this.method = this.f40366a.m31980d();
        }

        @Override // java.net.URLConnection
        public void connect() throws IOException {
            throw C11873e.m32413e();
        }

        @Override // java.net.HttpURLConnection
        public void disconnect() {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public void setRequestProperty(String str, String str2) {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public void addRequestProperty(String str, String str2) {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public String getRequestProperty(String str) {
            return this.f40366a.m31986a(str);
        }

        @Override // java.net.URLConnection
        public Map<String, List<String>> getRequestProperties() {
            throw C11873e.m32412f();
        }

        @Override // java.net.HttpURLConnection
        public void setFixedLengthStreamingMode(int i) {
            throw C11873e.m32413e();
        }

        @Override // java.net.HttpURLConnection
        public void setFixedLengthStreamingMode(long j) {
            throw C11873e.m32413e();
        }

        @Override // java.net.HttpURLConnection
        public void setChunkedStreamingMode(int i) {
            throw C11873e.m32413e();
        }

        @Override // java.net.HttpURLConnection
        public void setInstanceFollowRedirects(boolean z) {
            throw C11873e.m32413e();
        }

        @Override // java.net.HttpURLConnection
        public boolean getInstanceFollowRedirects() {
            return super.getInstanceFollowRedirects();
        }

        @Override // java.net.HttpURLConnection
        public void setRequestMethod(String str) throws ProtocolException {
            throw C11873e.m32413e();
        }

        @Override // java.net.HttpURLConnection
        public String getRequestMethod() {
            return this.f40366a.m31980d();
        }

        @Override // java.net.HttpURLConnection, java.net.URLConnection
        public String getHeaderFieldKey(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Invalid header index: " + i);
            } else if (i == 0) {
                return null;
            } else {
                return this.f40367b.m31928g().m32079a(i - 1);
            }
        }

        @Override // java.net.HttpURLConnection, java.net.URLConnection
        public String getHeaderField(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Invalid header index: " + i);
            } else if (i == 0) {
                return C11860n.m32515a(this.f40367b).toString();
            } else {
                return this.f40367b.m31928g().m32074b(i - 1);
            }
        }

        @Override // java.net.URLConnection
        public String getHeaderField(String str) {
            return str == null ? C11860n.m32515a(this.f40367b).toString() : this.f40367b.m31928g().m32078a(str);
        }

        @Override // java.net.URLConnection
        public Map<String, List<String>> getHeaderFields() {
            return C11853i.m32553a(this.f40367b.m31928g(), C11860n.m32515a(this.f40367b).toString());
        }

        @Override // java.net.HttpURLConnection
        public int getResponseCode() throws IOException {
            return this.f40367b.m31936c();
        }

        @Override // java.net.HttpURLConnection
        public String getResponseMessage() throws IOException {
            return this.f40367b.m31932e();
        }

        @Override // java.net.URLConnection
        public void setConnectTimeout(int i) {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public void setReadTimeout(int i) {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public Object getContent() throws IOException {
            throw C11873e.m32410h();
        }

        @Override // java.net.URLConnection
        public Object getContent(Class[] clsArr) throws IOException {
            throw C11873e.m32410h();
        }

        @Override // java.net.URLConnection
        public InputStream getInputStream() throws IOException {
            throw C11873e.m32410h();
        }

        @Override // java.net.URLConnection
        public OutputStream getOutputStream() throws IOException {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public void setDoInput(boolean z) {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public void setDoOutput(boolean z) {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public boolean getDoOutput() {
            return this.f40366a.m31976f() != null;
        }

        @Override // java.net.URLConnection
        public void setAllowUserInteraction(boolean z) {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public void setUseCaches(boolean z) {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public boolean getUseCaches() {
            return super.getUseCaches();
        }

        @Override // java.net.URLConnection
        public void setIfModifiedSince(long j) {
            throw C11873e.m32413e();
        }

        @Override // java.net.URLConnection
        public boolean getDefaultUseCaches() {
            return super.getDefaultUseCaches();
        }

        @Override // java.net.URLConnection
        public void setDefaultUseCaches(boolean z) {
            super.setDefaultUseCaches(z);
        }
    }

    /* renamed from: com.squareup.okhttp.internal.b.e$b */
    /* loaded from: classes5.dex */
    private static final class C11878b extends AbstractC11870b {

        /* renamed from: a */
        private final C11877a f40368a;

        public C11878b(C11877a aVar) {
            super(aVar);
            this.f40368a = aVar;
        }

        @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b
        /* renamed from: a */
        protected C11941m mo32408a() {
            return this.f40368a.f40367b.m31930f();
        }

        @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
        public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
            throw C11873e.m32413e();
        }

        @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
        public HostnameVerifier getHostnameVerifier() {
            throw C11873e.m32411g();
        }

        @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
        public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
            throw C11873e.m32413e();
        }

        @Override // com.squareup.okhttp.internal.p332b.AbstractC11870b, javax.net.ssl.HttpsURLConnection
        public SSLSocketFactory getSSLSocketFactory() {
            throw C11873e.m32411g();
        }

        @Override // java.net.URLConnection
        public long getContentLengthLong() {
            return this.f40368a.getContentLengthLong();
        }

        @Override // java.net.HttpURLConnection
        public void setFixedLengthStreamingMode(long j) {
            this.f40368a.setFixedLengthStreamingMode(j);
        }

        @Override // java.net.URLConnection
        public long getHeaderFieldLong(String str, long j) {
            return this.f40368a.getHeaderFieldLong(str, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static RuntimeException m32413e() {
        throw new UnsupportedOperationException("ResponseCache cannot modify the request.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static RuntimeException m32412f() {
        throw new UnsupportedOperationException("ResponseCache cannot access request headers");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static RuntimeException m32411g() {
        throw new UnsupportedOperationException("ResponseCache cannot access SSL internals");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static RuntimeException m32410h() {
        throw new UnsupportedOperationException("ResponseCache cannot access the response body.");
    }

    /* renamed from: a */
    private static <T> List<T> m32421a(T[] tArr) {
        return tArr == null ? Collections.emptyList() : C11892i.m32353a(tArr);
    }
}
