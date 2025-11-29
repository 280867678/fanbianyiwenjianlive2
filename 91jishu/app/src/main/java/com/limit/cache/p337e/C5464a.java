package com.limit.cache.p337e;

import android.net.Uri;
import android.text.TextUtils;
import com.arialyy.aria.core.ProtocolType;
import com.efs.sdk.base.Constants;
import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.AbstractC4531i;
import com.google.android.exoplayer2.upstream.C4578p;
import com.google.android.exoplayer2.upstream.C4580r;
import com.just.agentweb.AgentWebPermissions;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p182b.p183a.AbstractC2646h;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.e.a */
/* loaded from: classes.dex */
public class C5464a extends AbstractC4531i implements AbstractC4498c0 {

    /* renamed from: f */
    private static final Pattern f23072f = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: g */
    private static final AtomicReference<byte[]> f23073g = new AtomicReference<>();

    /* renamed from: h */
    private final boolean f23074h;

    /* renamed from: i */
    private final int f23075i;

    /* renamed from: j */
    private final int f23076j;

    /* renamed from: k */
    private final String f23077k;

    /* renamed from: l */
    private final AbstractC4498c0.C4505g f23078l;

    /* renamed from: m */
    private final AbstractC4498c0.C4505g f23079m = new AbstractC4498c0.C4505g();

    /* renamed from: n */
    private AbstractC2646h<String> f23080n;

    /* renamed from: o */
    private C4580r f23081o;

    /* renamed from: p */
    private HttpURLConnection f23082p;

    /* renamed from: q */
    private InputStream f23083q;

    /* renamed from: r */
    private boolean f23084r;

    /* renamed from: s */
    private int f23085s;

    /* renamed from: t */
    private long f23086t;

    /* renamed from: u */
    private long f23087u;

    /* renamed from: v */
    private long f23088v;

    /* renamed from: w */
    private long f23089w;

    /* renamed from: com.limit.cache.e.a$a */
    /* loaded from: classes.dex */
    public class C5465a implements HostnameVerifier {
        C5465a() {
            C5464a.this = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* renamed from: com.limit.cache.e.a$b */
    /* loaded from: classes.dex */
    public class C5466b implements X509TrustManager {
        C5466b() {
            C5464a.this = r1;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    /* renamed from: com.limit.cache.e.a$c */
    /* loaded from: classes.dex */
    public class C5467c implements HostnameVerifier {
        C5467c() {
            C5464a.this = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    public C5464a(String str, int i, int i2, boolean z, AbstractC4498c0.C4505g c4505g) {
        super(true);
        this.f23077k = C2445f.m17561d(str);
        this.f23075i = i;
        this.f23076j = i2;
        this.f23074h = z;
        this.f23078l = c4505g;
    }

    /* renamed from: A */
    private static void m7228A(HttpURLConnection httpURLConnection, long j) {
        int i = C2476p0.f10472a;
        if (i == 19 || i == 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j <= IjkMediaMeta.AV_CH_TOP_CENTER) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if (!"com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) && !"com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    return;
                }
                Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: B */
    private int m7227B(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f23087u;
        if (j != -1) {
            long j2 = j - this.f23089w;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f23083q.read(bArr, i, i2);
        if (read == -1) {
            if (this.f23087u != -1) {
                throw new EOFException();
            }
            return -1;
        }
        this.f23089w += read;
        m11192p(read);
        return read;
    }

    /* renamed from: C */
    private void m7226C() {
        if (this.f23088v == this.f23086t) {
            return;
        }
        byte[] andSet = f23073g.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (true) {
            long j = this.f23088v;
            long j2 = this.f23086t;
            if (j == j2) {
                f23073g.set(andSet);
                return;
            }
            int read = this.f23083q.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (read == -1) {
                throw new EOFException();
            }
            this.f23088v += read;
            m11192p(read);
        }
    }

    /* renamed from: u */
    private void m7221u() {
        HttpURLConnection httpURLConnection = this.f23082p;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                C2485u.m17300d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f23082p = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003a  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m7220v(HttpURLConnection httpURLConnection) {
        long parseLong;
        String headerField;
        String headerField2 = httpURLConnection.getHeaderField("Content-Length");
        if (!TextUtils.isEmpty(headerField2)) {
            try {
                parseLong = Long.parseLong(headerField2);
            } catch (NumberFormatException unused) {
                C2485u.m17301c("DefaultHttpDataSource", "Unexpected Content-Length [" + headerField2 + "]");
            }
            headerField = httpURLConnection.getHeaderField("Content-Range");
            if (!TextUtils.isEmpty(headerField)) {
                return parseLong;
            }
            Matcher matcher = f23072f.matcher(headerField);
            if (!matcher.find()) {
                return parseLong;
            }
            try {
                long parseLong2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                if (parseLong < 0) {
                    return parseLong2;
                }
                if (parseLong == parseLong2) {
                    return parseLong;
                }
                C2485u.m17296h("DefaultHttpDataSource", "Inconsistent headers [" + headerField2 + "] [" + headerField + "]");
                return Math.max(parseLong, parseLong2);
            } catch (NumberFormatException unused2) {
                C2485u.m17301c("DefaultHttpDataSource", "Unexpected Content-Range [" + headerField + "]");
                return parseLong;
            }
        }
        parseLong = -1;
        headerField = httpURLConnection.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
        }
    }

    /* renamed from: w */
    private static URL m7219w(URL url, String str) {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if ("https".equals(protocol) || "http".equals(protocol)) {
                return url2;
            }
            throw new ProtocolException("Unsupported protocol redirect: " + protocol);
        }
        throw new ProtocolException("Null location redirect");
    }

    /* renamed from: x */
    private static boolean m7218x(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* renamed from: y */
    private HttpURLConnection m7217y(C4580r c4580r) {
        HttpURLConnection m7216z;
        C4580r c4580r2 = c4580r;
        URL url = new URL(c4580r2.f17541a.toString());
        int i = c4580r2.f17543c;
        byte[] bArr = c4580r2.f17544d;
        long j = c4580r2.f17547g;
        long j2 = c4580r2.f17548h;
        boolean m11021d = c4580r2.m11021d(1);
        if (!this.f23074h) {
            return m7216z(url, i, bArr, j, j2, m11021d, true, c4580r2.f17545e);
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i2 > 20) {
                throw new NoRouteToHostException("Too many redirects: " + i3);
            }
            byte[] bArr2 = bArr;
            long j3 = j2;
            long j4 = j;
            m7216z = m7216z(url, i, bArr, j, j2, m11021d, false, c4580r2.f17545e);
            int responseCode = m7216z.getResponseCode();
            String headerField = m7216z.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
            if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                m7216z.disconnect();
                url = m7219w(url, headerField);
            } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                break;
            } else {
                m7216z.disconnect();
                url = m7219w(url, headerField);
                bArr2 = null;
                i = 1;
            }
            i2 = i3;
            bArr = bArr2;
            j2 = j3;
            j = j4;
            c4580r2 = c4580r;
        }
        return m7216z;
    }

    /* renamed from: z */
    private HttpURLConnection m7216z(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpsURLConnection httpsURLConnection;
        boolean z3 = false;
        if (url.getProtocol().endsWith("https")) {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
            httpsURLConnection2.setHostnameVerifier(new C5465a());
            TrustManager[] trustManagerArr = {new C5466b()};
            try {
                SSLContext sSLContext = SSLContext.getInstance(ProtocolType.SSL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                httpsURLConnection2.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection2.setHostnameVerifier(new C5467c());
                httpsURLConnection = httpsURLConnection2;
            } catch (KeyManagementException e) {
                e.printStackTrace();
                httpsURLConnection = httpsURLConnection2;
            } catch (NoSuchAlgorithmException e2) {
                e2.printStackTrace();
                httpsURLConnection = httpsURLConnection2;
            }
        } else {
            httpsURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpsURLConnection.setConnectTimeout(this.f23075i);
        httpsURLConnection.setReadTimeout(this.f23076j);
        HashMap hashMap = new HashMap();
        AbstractC4498c0.C4505g c4505g = this.f23078l;
        if (c4505g != null) {
            hashMap.putAll(c4505g.m11237a());
        }
        hashMap.putAll(this.f23079m.m11237a());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j != 0 || j2 != -1) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpsURLConnection.setRequestProperty("Range", str);
        }
        httpsURLConnection.setRequestProperty("User-Agent", this.f23077k);
        httpsURLConnection.setRequestProperty("Accept-Encoding", z ? Constants.CP_GZIP : "identity");
        httpsURLConnection.setInstanceFollowRedirects(z2);
        if (bArr != null) {
            z3 = true;
        }
        httpsURLConnection.setDoOutput(z3);
        httpsURLConnection.setRequestMethod(C4580r.m11022c(i));
        if (bArr != null) {
            httpsURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpsURLConnection.connect();
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpsURLConnection.connect();
        }
        return httpsURLConnection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081 A[Catch: IOException -> 0x0092, TRY_LEAVE, TryCatch #2 {IOException -> 0x0092, blocks: (B:31:0x0077, B:33:0x0081), top: B:30:0x0077 }] */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo7225a(C4580r c4580r) {
        this.f23081o = c4580r;
        long j = 0;
        this.f23089w = 0L;
        this.f23088v = 0L;
        m11190r(c4580r);
        try {
            HttpURLConnection m7217y = m7217y(c4580r);
            this.f23082p = m7217y;
            try {
                this.f23085s = m7217y.getResponseCode();
                String responseMessage = this.f23082p.getResponseMessage();
                int i = this.f23085s;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = this.f23082p.getHeaderFields();
                    InputStream errorStream = this.f23082p.getErrorStream();
                    try {
                        byte[] m17418S0 = errorStream != null ? C2476p0.m17418S0(errorStream) : C2476p0.f10477f;
                        m7221u();
                        AbstractC4498c0.C4504f c4504f = new AbstractC4498c0.C4504f(this.f23085s, responseMessage, headerFields, c4580r, m17418S0);
                        c4580r = this.f23085s;
                        if (c4580r == 416) {
                            c4504f.initCause(new C4578p(0));
                        }
                        throw c4504f;
                    } catch (IOException e) {
                        throw new AbstractC4498c0.C4502d("Error reading non-2xx response body", e, c4580r, 1);
                    }
                }
                String contentType = this.f23082p.getContentType();
                AbstractC2646h<String> abstractC2646h = this.f23080n;
                if (abstractC2646h != null && !abstractC2646h.apply(contentType)) {
                    m7221u();
                    throw new AbstractC4498c0.C4503e(contentType, c4580r);
                }
                if (this.f23085s == 200) {
                    long j2 = c4580r.f17547g;
                    if (j2 != 0) {
                        j = j2;
                    }
                }
                this.f23086t = j;
                boolean m7218x = m7218x(this.f23082p);
                long j3 = c4580r.f17548h;
                try {
                    if (!m7218x) {
                        long j4 = -1;
                        if (j3 == -1) {
                            long m7220v = m7220v(this.f23082p);
                            if (m7220v != -1) {
                                j4 = m7220v - this.f23086t;
                            }
                            this.f23087u = j4;
                            this.f23083q = this.f23082p.getInputStream();
                            if (m7218x) {
                                this.f23083q = new GZIPInputStream(this.f23083q);
                            }
                            this.f23084r = true;
                            m11189s(c4580r);
                            return this.f23087u;
                        }
                    }
                    this.f23083q = this.f23082p.getInputStream();
                    if (m7218x) {
                    }
                    this.f23084r = true;
                    m11189s(c4580r);
                    return this.f23087u;
                } catch (IOException e2) {
                    m7221u();
                    throw new AbstractC4498c0.C4502d(e2, c4580r, 1);
                }
                this.f23087u = j3;
            } catch (IOException e3) {
                m7221u();
                throw new AbstractC4498c0.C4502d("Unable to connect", e3, c4580r, 1);
            }
        } catch (IOException e4) {
            throw new AbstractC4498c0.C4502d("Unable to connect", e4, c4580r, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        try {
            if (this.f23083q != null) {
                m7228A(this.f23082p, m7222t());
                try {
                    this.f23083q.close();
                } catch (IOException e) {
                    throw new AbstractC4498c0.C4502d(e, this.f23081o, 3);
                }
            }
        } finally {
            this.f23083q = null;
            m7221u();
            if (this.f23084r) {
                this.f23084r = false;
                m11191q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4531i, com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public Map<String, List<String>> mo7224j() {
        HttpURLConnection httpURLConnection = this.f23082p;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        HttpURLConnection httpURLConnection = this.f23082p;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        try {
            m7226C();
            return m7227B(bArr, i, i2);
        } catch (IOException e) {
            throw new AbstractC4498c0.C4502d(e, this.f23081o, 2);
        }
    }

    /* renamed from: t */
    protected final long m7222t() {
        long j = this.f23087u;
        return j == -1 ? j : j - this.f23089w;
    }
}
