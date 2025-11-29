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
import p063c.p099g.p100a.p102u.AbstractC1529b;
import p063c.p099g.p100a.p102u.C1528a;
import p063c.p099g.p100a.p103v.AbstractC1532c;
import p063c.p099g.p100a.p103v.C1533d;

/* renamed from: c.g.a.i */
/* loaded from: classes.dex */
public class C1502i implements AbstractC1514q {

    /* renamed from: a */
    private final AbstractC1532c f6949a;

    /* renamed from: b */
    private final AbstractC1529b f6950b;

    /* renamed from: c */
    private final HostnameVerifier f6951c;

    /* renamed from: d */
    private final TrustManager[] f6952d;

    /* renamed from: e */
    private C1515r f6953e;

    /* renamed from: f */
    private HttpURLConnection f6954f;

    /* renamed from: g */
    private InputStream f6955g;

    public C1502i(C1502i c1502i) {
        this.f6953e = c1502i.f6953e;
        this.f6949a = c1502i.f6949a;
        this.f6950b = c1502i.f6950b;
        this.f6952d = c1502i.f6952d;
        this.f6951c = c1502i.f6951c;
    }

    public C1502i(String str, AbstractC1532c abstractC1532c, AbstractC1529b abstractC1529b, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f6949a = (AbstractC1532c) C1508m.m20502d(abstractC1532c);
        this.f6950b = (AbstractC1529b) C1508m.m20502d(abstractC1529b);
        this.f6951c = hostnameVerifier;
        this.f6952d = trustManagerArr;
        C1515r mo20449d = abstractC1532c.mo20449d(str);
        this.f6953e = mo20449d == null ? new C1515r(str, -2147483648L, C1513p.m20479g(str)) : mo20449d;
    }

    public C1502i(String str, AbstractC1532c abstractC1532c, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, abstractC1532c, new C1528a(), hostnameVerifier, trustManagerArr);
    }

    public C1502i(String str, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, C1533d.m20448a(), hostnameVerifier, trustManagerArr);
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
    private void m20521c() {
        HttpURLConnection httpURLConnection;
        ?? r0 = 0;
        InputStream inputStream = null;
        try {
            try {
                httpURLConnection = m20516h(0L, 10000);
                try {
                    long m20520d = m20520d(httpURLConnection);
                    String contentType = httpURLConnection.getContentType();
                    inputStream = httpURLConnection.getInputStream();
                    C1515r c1515r = new C1515r(this.f6953e.f6973a, m20520d, contentType);
                    this.f6953e = c1515r;
                    this.f6949a.mo20450b(c1515r.f6973a, c1515r);
                    C1513p.m20483c(inputStream);
                    r0 = httpURLConnection;
                } catch (IOException e) {
                    e = e;
                    C1494f.m20566b("Error fetching info from " + this.f6953e.f6973a, e);
                    C1513p.m20483c(inputStream);
                    r0 = httpURLConnection;
                    if (httpURLConnection == null) {
                        return;
                    }
                    r0.disconnect();
                }
            } catch (Throwable th) {
                th = th;
                C1513p.m20483c(inputStream);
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
            C1513p.m20483c(inputStream);
            if (r0 != 0) {
            }
            throw th;
        }
        r0.disconnect();
    }

    /* renamed from: d */
    private long m20520d(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    /* renamed from: g */
    private void m20517g(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> mo5003a = this.f6950b.mo5003a(str);
        if (mo5003a == null) {
            return;
        }
        C1494f.m20567a("****** injectCustomHeaders ****** :" + mo5003a.size());
        for (Map.Entry<String, String> entry : mo5003a.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: h */
    private HttpURLConnection m20516h(long j, int i) {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str = this.f6953e.f6973a;
        int i2 = 0;
        do {
            if (!str.startsWith("https") || this.f6951c == null || this.f6952d == null) {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f6951c);
                try {
                    SSLContext sSLContext = SSLContext.getInstance(ProtocolType.SSL);
                    sSLContext.init(null, this.f6952d, new SecureRandom());
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f6951c);
                } catch (KeyManagementException e) {
                    e.printStackTrace();
                } catch (NoSuchAlgorithmException e2) {
                    e2.printStackTrace();
                }
            }
            m20517g(httpURLConnection, str);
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
                throw new C1512o("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    /* renamed from: i */
    private long m20515i(HttpURLConnection httpURLConnection, long j, int i) {
        long m20520d = m20520d(httpURLConnection);
        return i == 200 ? m20520d : i == 206 ? m20520d + j : this.f6953e.f6974b;
    }

    @Override // p063c.p099g.p100a.AbstractC1514q
    /* renamed from: a */
    public int mo20478a(byte[] bArr) {
        InputStream inputStream = this.f6955g;
        if (inputStream == null) {
            throw new C1512o("Error reading data from " + this.f6953e.f6973a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new C1504k("Reading source " + this.f6953e.f6973a + " is interrupted", e);
        } catch (IOException e2) {
            throw new C1512o("Error reading data from " + this.f6953e.f6973a, e2);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1514q
    /* renamed from: b */
    public void mo20477b(long j) {
        try {
            HttpURLConnection m20516h = m20516h(j, -1);
            this.f6954f = m20516h;
            String contentType = m20516h.getContentType();
            this.f6955g = new BufferedInputStream(this.f6954f.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f6954f;
            C1515r c1515r = new C1515r(this.f6953e.f6973a, m20515i(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.f6953e = c1515r;
            this.f6949a.mo20450b(c1515r.f6973a, c1515r);
        } catch (IOException e) {
            throw new C1512o("Error opening connection for " + this.f6953e.f6973a + " with offset " + j, e);
        }
    }

    @Override // p063c.p099g.p100a.AbstractC1514q
    public void close() {
        HttpURLConnection httpURLConnection = this.f6954f;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e) {
                C1494f.m20566b("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e);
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
    public synchronized String m20519e() {
        if (TextUtils.isEmpty(this.f6953e.f6975c)) {
            m20521c();
        }
        return this.f6953e.f6975c;
    }

    /* renamed from: f */
    public String m20518f() {
        return this.f6953e.f6973a;
    }

    @Override // p063c.p099g.p100a.AbstractC1514q
    public synchronized long length() {
        if (this.f6953e.f6974b == -2147483648L) {
            m20521c();
        }
        return this.f6953e.f6974b;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f6953e + "}";
    }
}
