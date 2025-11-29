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
import p063c.p099g.p100a.p102u.AbstractC1544b;
import p063c.p099g.p100a.p102u.C1543a;
import p063c.p099g.p100a.p103v.AbstractC1547c;
import p063c.p099g.p100a.p103v.C1548d;

/* renamed from: c.g.a.i */
/* loaded from: classes.dex */
public class C1517i implements AbstractC1529q {

    /* renamed from: a */
    private final AbstractC1547c f6954a;

    /* renamed from: b */
    private final AbstractC1544b f6955b;

    /* renamed from: c */
    private final HostnameVerifier f6956c;

    /* renamed from: d */
    private final TrustManager[] f6957d;

    /* renamed from: e */
    private C1530r f6958e;

    /* renamed from: f */
    private HttpURLConnection f6959f;

    /* renamed from: g */
    private InputStream f6960g;

    public C1517i(C1517i c1517i) {
        this.f6958e = c1517i.f6958e;
        this.f6954a = c1517i.f6954a;
        this.f6955b = c1517i.f6955b;
        this.f6957d = c1517i.f6957d;
        this.f6956c = c1517i.f6956c;
    }

    public C1517i(String str, AbstractC1547c abstractC1547c, AbstractC1544b abstractC1544b, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f6954a = (AbstractC1547c) C1523m.m21532d(abstractC1547c);
        this.f6955b = (AbstractC1544b) C1523m.m21532d(abstractC1544b);
        this.f6956c = hostnameVerifier;
        this.f6957d = trustManagerArr;
        C1530r mo21479d = abstractC1547c.mo21479d(str);
        this.f6958e = mo21479d == null ? new C1530r(str, -2147483648L, C1528p.m21509g(str)) : mo21479d;
    }

    public C1517i(String str, AbstractC1547c abstractC1547c, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, abstractC1547c, new C1543a(), hostnameVerifier, trustManagerArr);
    }

    public C1517i(String str, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, C1548d.m21478a(), hostnameVerifier, trustManagerArr);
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
    private void m21551c() {
        HttpURLConnection httpURLConnection;
        ?? r0 = 0;
        InputStream inputStream = null;
        try {
            try {
                httpURLConnection = m21546h(0L, 10000);
                try {
                    long m21550d = m21550d(httpURLConnection);
                    String contentType = httpURLConnection.getContentType();
                    inputStream = httpURLConnection.getInputStream();
                    C1530r c1530r = new C1530r(this.f6958e.f6978a, m21550d, contentType);
                    this.f6958e = c1530r;
                    this.f6954a.mo21480b(c1530r.f6978a, c1530r);
                    C1528p.m21513c(inputStream);
                    r0 = httpURLConnection;
                } catch (IOException e) {
                    e = e;
                    C1509f.m21596b("Error fetching info from " + this.f6958e.f6978a, e);
                    C1528p.m21513c(inputStream);
                    r0 = httpURLConnection;
                    if (httpURLConnection == null) {
                        return;
                    }
                    r0.disconnect();
                }
            } catch (Throwable th) {
                th = th;
                C1528p.m21513c(inputStream);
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
            C1528p.m21513c(inputStream);
            if (r0 != 0) {
            }
            throw th;
        }
        r0.disconnect();
    }

    /* renamed from: d */
    private long m21550d(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    /* renamed from: g */
    private void m21547g(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> mo5130a = this.f6955b.mo5130a(str);
        if (mo5130a == null) {
            return;
        }
        C1509f.m21597a("****** injectCustomHeaders ****** :" + mo5130a.size());
        for (Map.Entry<String, String> entry : mo5130a.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: h */
    private HttpURLConnection m21546h(long j, int i) {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str = this.f6958e.f6978a;
        int i2 = 0;
        do {
            if (!str.startsWith("https") || this.f6956c == null || this.f6957d == null) {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f6956c);
                try {
                    SSLContext sSLContext = SSLContext.getInstance(ProtocolType.SSL);
                    sSLContext.init(null, this.f6957d, new SecureRandom());
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f6956c);
                } catch (KeyManagementException e) {
                    e.printStackTrace();
                } catch (NoSuchAlgorithmException e2) {
                    e2.printStackTrace();
                }
            }
            m21547g(httpURLConnection, str);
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
                throw new C1527o("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    /* renamed from: i */
    private long m21545i(HttpURLConnection httpURLConnection, long j, int i) {
        long m21550d = m21550d(httpURLConnection);
        return i == 200 ? m21550d : i == 206 ? m21550d + j : this.f6958e.f6979b;
    }

    @Override // p063c.p099g.p100a.AbstractC1529q
    /* renamed from: a */
    public int mo21508a(byte[] bArr) {
        InputStream inputStream = this.f6960g;
        if (inputStream == null) {
            throw new C1527o("Error reading data from " + this.f6958e.f6978a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new C1519k("Reading source " + this.f6958e.f6978a + " is interrupted", e);
        } catch (IOException e2) {
            throw new C1527o("Error reading data from " + this.f6958e.f6978a, e2);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1529q
    /* renamed from: b */
    public void mo21507b(long j) {
        try {
            HttpURLConnection m21546h = m21546h(j, -1);
            this.f6959f = m21546h;
            String contentType = m21546h.getContentType();
            this.f6960g = new BufferedInputStream(this.f6959f.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f6959f;
            C1530r c1530r = new C1530r(this.f6958e.f6978a, m21545i(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.f6958e = c1530r;
            this.f6954a.mo21480b(c1530r.f6978a, c1530r);
        } catch (IOException e) {
            throw new C1527o("Error opening connection for " + this.f6958e.f6978a + " with offset " + j, e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1529q
    public void close() {
        HttpURLConnection httpURLConnection = this.f6959f;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e) {
                C1509f.m21596b("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e);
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
    public synchronized String m21549e() {
        if (TextUtils.isEmpty(this.f6958e.f6980c)) {
            m21551c();
        }
        return this.f6958e.f6980c;
    }

    /* renamed from: f */
    public String m21548f() {
        return this.f6958e.f6978a;
    }

    @Override // p063c.p099g.p100a.AbstractC1529q
    public synchronized long length() {
        if (this.f6958e.f6979b == -2147483648L) {
            m21551c();
        }
        return this.f6958e.f6979b;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f6958e + "}";
    }
}
