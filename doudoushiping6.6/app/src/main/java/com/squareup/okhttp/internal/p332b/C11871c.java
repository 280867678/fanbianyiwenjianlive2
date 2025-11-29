package com.squareup.okhttp.internal.p332b;

import com.squareup.okhttp.AbstractC11955t;
import com.squareup.okhttp.C11812c;
import com.squareup.okhttp.C11826h;
import com.squareup.okhttp.C11941m;
import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.C11948q;
import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import com.squareup.okhttp.C11962w;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.AbstractC11883d;
import com.squareup.okhttp.internal.C11886g;
import com.squareup.okhttp.internal.C11892i;
import com.squareup.okhttp.internal.p331a.C11847e;
import com.squareup.okhttp.internal.p331a.C11849f;
import com.squareup.okhttp.internal.p331a.C11851g;
import com.squareup.okhttp.internal.p331a.C11853i;
import com.squareup.okhttp.internal.p331a.C11856k;
import com.squareup.okhttp.internal.p331a.C11860n;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpRetryException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketPermission;
import java.net.URL;
import java.security.Permission;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okio.AbstractC20177d;
import okio.AbstractC20203v;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.util.security.Constraint;

/* renamed from: com.squareup.okhttp.internal.b.c */
/* loaded from: classes5.dex */
public class C11871c extends HttpURLConnection {

    /* renamed from: a */
    final C11948q f40347a;

    /* renamed from: b */
    protected IOException f40348b;

    /* renamed from: c */
    protected C11849f f40349c;

    /* renamed from: d */
    C11941m f40350d;

    /* renamed from: e */
    private C11942n.C11944a f40351e = new C11942n.C11944a();

    /* renamed from: f */
    private long f40352f = -1;

    /* renamed from: g */
    private int f40353g;

    /* renamed from: h */
    private C11942n f40354h;

    /* renamed from: i */
    private C11962w f40355i;

    public C11871c(URL url, C11948q qVar) {
        super(url);
        this.f40347a = qVar;
    }

    @Override // java.net.URLConnection
    public final void connect() throws IOException {
        m32436b();
        do {
        } while (!m32437a(false));
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() {
        C11849f fVar = this.f40349c;
        if (fVar != null) {
            fVar.m32563n();
        }
    }

    @Override // java.net.HttpURLConnection
    public final InputStream getErrorStream() {
        try {
            C11849f d = m32432d();
            if (!d.m32561p() || d.m32569h().m31936c() < 400) {
                return null;
            }
            return d.m32567j();
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private C11942n m32442a() throws IOException {
        if (this.f40354h == null) {
            C11958u h = m32432d().m32569h();
            C11942n.C11944a c = h.m31928g().m32072c();
            this.f40354h = c.m32067a(C11886g.m32386a().m32382b() + "-Response-Source", m32440a(h)).m32070a();
        }
        return this.f40354h;
    }

    /* renamed from: a */
    private static String m32440a(C11958u uVar) {
        if (uVar.m31920k() == null) {
            if (uVar.m31919l() == null) {
                return Constraint.NONE;
            }
            return "CACHE " + uVar.m31936c();
        } else if (uVar.m31919l() == null) {
            return "NETWORK " + uVar.m31936c();
        } else {
            return "CONDITIONAL_CACHE " + uVar.m31920k().m31936c();
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) {
        try {
            return m32442a().m32074b(i);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        try {
            return str == null ? C11860n.m32515a(m32432d().m32569h()).toString() : m32442a().m32078a(str);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i) {
        try {
            return m32442a().m32079a(i);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getHeaderFields() {
        try {
            return C11853i.m32553a(m32442a(), C11860n.m32515a(m32432d().m32569h()).toString());
        } catch (IOException unused) {
            return Collections.emptyMap();
        }
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getRequestProperties() {
        if (!this.connected) {
            return C11853i.m32553a(this.f40351e.m32070a(), (String) null);
        }
        throw new IllegalStateException("Cannot access request header fields after connection is set");
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() throws IOException {
        if (this.doInput) {
            C11849f d = m32432d();
            if (getResponseCode() < 400) {
                InputStream j = d.m32567j();
                if (j != null) {
                    return j;
                }
                throw new ProtocolException("No response body exists; responseCode=" + getResponseCode());
            }
            throw new FileNotFoundException(this.url.toString());
        }
        throw new ProtocolException("This protocol does not support input");
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() throws IOException {
        connect();
        AbstractC20177d e = this.f40349c.m32572e();
        if (e == null) {
            throw new ProtocolException("method does not support a request body: " + this.method);
        } else if (!this.f40349c.m32571f()) {
            return e.mo7380c();
        } else {
            throw new ProtocolException("cannot write request body after response has been read");
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final Permission getPermission() throws IOException {
        String host = getURL().getHost();
        int a = C11892i.m32356a(getURL());
        if (usingProxy()) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) this.f40347a.m32029d().address();
            String hostName = inetSocketAddress.getHostName();
            a = inetSocketAddress.getPort();
            host = hostName;
        }
        return new SocketPermission(host + C16737c.f52579I + a, "connect, resolve");
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String str) {
        if (str == null) {
            return null;
        }
        return this.f40351e.m32064c(str);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        this.f40347a.m32050a(i, TimeUnit.MILLISECONDS);
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f40347a.m32051a();
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
        this.f40347a.m32032b(i, TimeUnit.MILLISECONDS);
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f40347a.m32033b();
    }

    /* renamed from: b */
    private void m32436b() throws IOException {
        IOException iOException = this.f40348b;
        if (iOException != null) {
            throw iOException;
        } else if (this.f40349c == null) {
            this.connected = true;
            try {
                if (this.doOutput) {
                    if (this.method.equals("GET")) {
                        this.method = "POST";
                    } else if (!C11851g.m32556b(this.method)) {
                        throw new ProtocolException(this.method + " does not support writing");
                    }
                }
                this.f40349c = m32439a(this.method, null, (!this.doOutput || this.f40352f != 0) ? null : C11892i.m32368a(), null);
            } catch (IOException e) {
                this.f40348b = e;
                throw e;
            }
        }
    }

    /* renamed from: a */
    private C11849f m32439a(String str, C11826h hVar, C11856k kVar, C11958u uVar) {
        boolean z;
        C11952s.C11954a a = new C11952s.C11954a().m31962a(getURL()).m31964a(str, (AbstractC11955t) null);
        C11942n a2 = this.f40351e.m32070a();
        boolean z2 = false;
        for (int i = 0; i < a2.m32080a(); i++) {
            a.m31957b(a2.m32079a(i), a2.m32074b(i));
        }
        if (C11851g.m32556b(str)) {
            long j = this.f40352f;
            if (j != -1) {
                a.m31963a("Content-Length", Long.toString(j));
            } else if (this.chunkLength > 0) {
                a.m31963a(C20552k.f63617g, C20551j.f63427b);
            } else {
                z2 = true;
            }
            if (a2.m32078a("Content-Type") == null) {
                a.m31963a("Content-Type", "application/x-www-form-urlencoded");
            }
            z = z2;
        } else {
            z = false;
        }
        if (a2.m32078a("User-Agent") == null) {
            a.m31963a("User-Agent", m32434c());
        }
        C11952s d = a.m31953d();
        C11948q qVar = this.f40347a;
        if (AbstractC11883d.f40381a.mo32004a(qVar) != null && !getUseCaches()) {
            qVar = this.f40347a.clone().m32048a((C11812c) null);
        }
        return new C11849f(qVar, d, z, hVar, null, kVar, uVar);
    }

    /* renamed from: c */
    private String m32434c() {
        String property = System.getProperty("http.agent");
        if (property != null) {
            return property;
        }
        return "Java" + System.getProperty("java.version");
    }

    /* renamed from: d */
    private C11849f m32432d() throws IOException {
        m32436b();
        if (this.f40349c.m32571f()) {
            return this.f40349c;
        }
        while (true) {
            if (m32437a(true)) {
                C11958u h = this.f40349c.m32569h();
                C11952s r = this.f40349c.m32559r();
                if (r == null) {
                    this.f40349c.m32564m();
                    return this.f40349c;
                }
                if (h.m31922j()) {
                    int i = this.f40353g + 1;
                    this.f40353g = i;
                    if (i > 20) {
                        throw new ProtocolException("Too many redirects: " + this.f40353g);
                    }
                }
                this.url = r.m31988a();
                this.f40351e = r.m31978e().m32072c();
                AbstractC20203v d = this.f40349c.m32573d();
                if (!r.m31980d().equals(this.method)) {
                    d = null;
                }
                if (d == null || (d instanceof C11856k)) {
                    if (!this.f40349c.m32575b(r.m31988a())) {
                        this.f40349c.m32564m();
                    }
                    this.f40349c = m32439a(r.m31980d(), this.f40349c.m32562o(), (C11856k) d, h);
                } else {
                    throw new HttpRetryException("Cannot retry streamed HTTP body", this.responseCode);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m32437a(boolean z) throws IOException {
        try {
            this.f40349c.m32589a();
            this.f40355i = this.f40349c.m32565l();
            this.f40350d = this.f40349c.m32566k() != null ? this.f40349c.m32566k().m32669k() : null;
            if (!z) {
                return true;
            }
            this.f40349c.m32560q();
            return true;
        } catch (IOException e) {
            C11849f a = this.f40349c.m32582a(e);
            if (a != null) {
                this.f40349c = a;
                return false;
            }
            this.f40348b = e;
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        C11962w wVar = this.f40355i;
        Proxy b = wVar != null ? wVar.m31880b() : this.f40347a.m32029d();
        return (b == null || b.type() == Proxy.Type.DIRECT) ? false : true;
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        return m32432d().m32569h().m31932e();
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() throws IOException {
        return m32432d().m32569h().m31936c();
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        if (this.connected) {
            throw new IllegalStateException("Cannot set request property after connection is made");
        } else if (str == null) {
            throw new NullPointerException("field == null");
        } else if (str2 == null) {
            C11886g a = C11886g.m32386a();
            a.m32385a("Ignoring header " + str + " because its value was null.");
        } else if ("X-Android-Transports".equals(str) || "X-Android-Protocols".equals(str)) {
            m32438a(str2, false);
        } else {
            this.f40351e.m32065b(str, str2);
        }
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
        super.setIfModifiedSince(j);
        if (this.ifModifiedSince != 0) {
            this.f40351e.m32065b("If-Modified-Since", C11847e.m32591a(new Date(this.ifModifiedSince)));
        } else {
            this.f40351e.m32066b("If-Modified-Since");
        }
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        if (this.connected) {
            throw new IllegalStateException("Cannot add request property after connection is made");
        } else if (str == null) {
            throw new NullPointerException("field == null");
        } else if (str2 == null) {
            C11886g a = C11886g.m32386a();
            a.m32385a("Ignoring header " + str + " because its value was null.");
        } else if ("X-Android-Transports".equals(str) || "X-Android-Protocols".equals(str)) {
            m32438a(str2, true);
        } else {
            this.f40351e.m32067a(str, str2);
        }
    }

    /* renamed from: a */
    private void m32438a(String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.addAll(this.f40347a.m32016q());
        }
        for (String str2 : str.split(C16737c.f52602r, -1)) {
            try {
                arrayList.add(Protocol.get(str2));
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        this.f40347a.m32038a((List<Protocol>) arrayList);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        if (C11851g.f40255a.contains(str)) {
            this.method = str;
            return;
        }
        throw new ProtocolException("Expected one of " + C11851g.f40255a + " but was " + str);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i) {
        setFixedLengthStreamingMode(i);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j) {
        if (((HttpURLConnection) this).connected) {
            throw new IllegalStateException("Already connected");
        } else if (this.chunkLength > 0) {
            throw new IllegalStateException("Already in chunked mode");
        } else if (j >= 0) {
            this.f40352f = j;
            ((HttpURLConnection) this).fixedContentLength = (int) Math.min(j, 2147483647L);
        } else {
            throw new IllegalArgumentException("contentLength < 0");
        }
    }
}
