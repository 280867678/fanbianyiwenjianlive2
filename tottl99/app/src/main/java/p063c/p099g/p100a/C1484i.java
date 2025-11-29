package p063c.p099g.p100a;

import android.text.TextUtils;
import com.arialyy.aria.core.ProtocolType;
import com.just.agentweb.AgentWebPermissions;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import p063c.p099g.p100a.p102u.AbstractC1511b;
import p063c.p099g.p100a.p102u.C1510a;
import p063c.p099g.p100a.p103v.AbstractC1514c;
import p063c.p099g.p100a.p103v.C1515d;

/* renamed from: c.g.a.i */
/* loaded from: classes.dex */
public class C1484i implements AbstractC1496q {

    /* renamed from: a */
    private final AbstractC1514c f6943a;

    /* renamed from: b */
    private final AbstractC1511b f6944b;

    /* renamed from: c */
    private final HostnameVerifier f6945c;

    /* renamed from: d */
    private final TrustManager[] f6946d;

    /* renamed from: e */
    private C1497r f6947e;

    /* renamed from: f */
    private HttpURLConnection f6948f;

    /* renamed from: g */
    private InputStream f6949g;

    public C1484i(C1484i c1484i) {
        this.f6947e = c1484i.f6947e;
        this.f6943a = c1484i.f6943a;
        this.f6944b = c1484i.f6944b;
        this.f6946d = c1484i.f6946d;
        this.f6945c = c1484i.f6945c;
    }

    public C1484i(String str, AbstractC1514c abstractC1514c, AbstractC1511b abstractC1511b, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f6943a = (AbstractC1514c) C1490m.m7552d(abstractC1514c);
        this.f6944b = (AbstractC1511b) C1490m.m7552d(abstractC1511b);
        this.f6945c = hostnameVerifier;
        this.f6946d = trustManagerArr;
        C1497r mo6859d = abstractC1514c.mo6859d(str);
        this.f6947e = mo6859d == null ? new C1497r(str, -2147483648L, C1495p.m7575g(str)) : mo6859d;
    }

    public C1484i(String str, AbstractC1514c abstractC1514c, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, abstractC1514c, new C1510a(), hostnameVerifier, trustManagerArr);
    }

    public C1484i(String str, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, C1515d.m7616a(), hostnameVerifier, trustManagerArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m7531c() {
        HttpURLConnection httpURLConnection;
        ?? r0 = 0;
        InputStream inputStream = null;
        try {
            try {
                httpURLConnection = m7534h(0L, 10000);
                try {
                    long m7532d = m7532d(httpURLConnection);
                    String contentType = httpURLConnection.getContentType();
                    inputStream = httpURLConnection.getInputStream();
                    C1497r c1497r = new C1497r(this.f6947e.f6967a, m7532d, contentType);
                    this.f6947e = c1497r;
                    this.f6943a.mo6858b(c1497r.f6967a, c1497r);
                    C1495p.m7571c(inputStream);
                    r0 = httpURLConnection;
                } catch (IOException e) {
                    e = e;
                    C1476f.m7485b("Error fetching info from " + this.f6947e.f6967a, e);
                    C1495p.m7571c(inputStream);
                    r0 = httpURLConnection;
                    if (httpURLConnection == null) {
                        return;
                    }
                    r0.disconnect();
                }
            } catch (Throwable th) {
                th = th;
                C1495p.m7571c(inputStream);
                if (r0 != 0) {
                    r0.disconnect();
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            r0 = 0;
            C1495p.m7571c(inputStream);
            if (r0 != 0) {
            }
            throw th;
        }
        r0.disconnect();
    }

    /* renamed from: d */
    private long m7532d(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    /* renamed from: g */
    private void m7533g(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> mo6857a = this.f6944b.mo6857a(str);
        if (mo6857a == null) {
            return;
        }
        C1476f.m7484a("****** injectCustomHeaders ****** :" + mo6857a.size());
        for (Map.Entry<String, String> entry : mo6857a.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: h */
    private HttpURLConnection m7534h(long j, int i) {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str = this.f6947e.f6967a;
        int i2 = 0;
        do {
            if (!str.startsWith("https") || this.f6945c == null || this.f6946d == null) {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f6945c);
                try {
                    SSLContext sSLContext = SSLContext.getInstance(ProtocolType.SSL);
                    sSLContext.init(null, this.f6946d, new SecureRandom());
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f6945c);
                } catch (KeyManagementException e) {
                    e.printStackTrace();
                } catch (NoSuchAlgorithmException e2) {
                    e2.printStackTrace();
                }
            }
            m7533g(httpURLConnection, str);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-");
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                str = httpURLConnection.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new C1494o("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    /* renamed from: i */
    private long m7535i(HttpURLConnection httpURLConnection, long j, int i) {
        long m7532d = m7532d(httpURLConnection);
        return i == 200 ? m7532d : i == 206 ? m7532d + j : this.f6947e.f6968b;
    }

    @Override // p063c.p099g.p100a.AbstractC1496q
    /* renamed from: a */
    public int mo6830a(byte[] bArr) {
        InputStream inputStream = this.f6949g;
        if (inputStream == null) {
            throw new C1494o("Error reading data from " + this.f6947e.f6967a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new C1486k("Reading source " + this.f6947e.f6967a + " is interrupted", e);
        } catch (IOException e2) {
            throw new C1494o("Error reading data from " + this.f6947e.f6967a, e2);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1496q
    /* renamed from: b */
    public void mo6831b(long j) {
        try {
            HttpURLConnection m7534h = m7534h(j, -1);
            this.f6948f = m7534h;
            String contentType = m7534h.getContentType();
            this.f6949g = new BufferedInputStream(this.f6948f.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f6948f;
            C1497r c1497r = new C1497r(this.f6947e.f6967a, m7535i(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.f6947e = c1497r;
            this.f6943a.mo6858b(c1497r.f6967a, c1497r);
        } catch (IOException e) {
            throw new C1494o("Error opening connection for " + this.f6947e.f6967a + " with offset " + j, e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1496q
    public void close() {
        HttpURLConnection httpURLConnection = this.f6948f;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e) {
                C1476f.m7485b("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    /* renamed from: e */
    public synchronized String mo6833e() {
        if (TextUtils.isEmpty(this.f6947e.f6969c)) {
            m7531c();
        }
        return this.f6947e.f6969c;
    }

    /* renamed from: f */
    public String mo6834f() {
        return this.f6947e.f6967a;
    }

    @Override // p063c.p099g.p100a.AbstractC1496q
    public synchronized long length() {
        if (this.f6947e.f6968b == -2147483648L) {
            m7531c();
        }
        return this.f6947e.f6968b;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f6947e + "}";
    }
}
