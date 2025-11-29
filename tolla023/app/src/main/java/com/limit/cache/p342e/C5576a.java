package com.limit.cache.p342e;

import android.net.Uri;
import android.text.TextUtils;
import com.arialyy.aria.core.ProtocolType;
import com.efs.sdk.base.Constants;
import com.google.android.exoplayer2.upstream.AbstractC4571c0;
import com.google.android.exoplayer2.upstream.AbstractC4604i;
import com.google.android.exoplayer2.upstream.C4651p;
import com.google.android.exoplayer2.upstream.C4653r;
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
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p184b.p185a.AbstractC2670h;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.e.a */
/* loaded from: classes.dex */
public class C5576a extends AbstractC4604i implements AbstractC4571c0 {

    /* renamed from: f */
    private static final Pattern f23376f = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: g */
    private static final AtomicReference<byte[]> f23377g = new AtomicReference<>();

    /* renamed from: h */
    private final boolean f23378h;

    /* renamed from: i */
    private final int f23379i;

    /* renamed from: j */
    private final int f23380j;

    /* renamed from: k */
    private final String f23381k;

    /* renamed from: l */
    private final AbstractC4571c0.C4578g f23382l;

    /* renamed from: m */
    private final AbstractC4571c0.C4578g f23383m = new AbstractC4571c0.C4578g();

    /* renamed from: n */
    private AbstractC2670h<String> f23384n;

    /* renamed from: o */
    private C4653r f23385o;

    /* renamed from: p */
    private HttpURLConnection f23386p;

    /* renamed from: q */
    private InputStream f23387q;

    /* renamed from: r */
    private boolean f23388r;

    /* renamed from: s */
    private int f23389s;

    /* renamed from: t */
    private long f23390t;

    /* renamed from: u */
    private long f23391u;

    /* renamed from: v */
    private long f23392v;

    /* renamed from: w */
    private long f23393w;

    /* renamed from: com.limit.cache.e.a$a */
    /* loaded from: classes.dex */
    public class C5577a implements HostnameVerifier {
        C5577a() {
            C5576a.this = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* renamed from: com.limit.cache.e.a$b */
    /* loaded from: classes.dex */
    public class C5578b implements X509TrustManager {
        C5578b() {
            C5576a.this = r1;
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
    public class C5579c implements HostnameVerifier {
        C5579c() {
            C5576a.this = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    public C5576a(String str, int i, int i2, boolean z, AbstractC4571c0.C4578g c4578g) {
        super(true);
        this.f23381k = C2469f.m18568d(str);
        this.f23379i = i;
        this.f23380j = i2;
        this.f23378h = z;
        this.f23382l = c4578g;
    }

    /* renamed from: A */
    private static void m7989A(HttpURLConnection httpURLConnection, long j) {
        int i = C2500p0.f10500a;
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
    private int m7988B(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f23391u;
        if (j != -1) {
            long j2 = j - this.f23393w;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f23387q.read(bArr, i, i2);
        if (read == -1) {
            if (this.f23391u != -1) {
                throw new EOFException();
            }
            return -1;
        }
        this.f23393w += read;
        m12102p(read);
        return read;
    }

    /* renamed from: C */
    private void m7987C() {
        if (this.f23392v == this.f23390t) {
            return;
        }
        byte[] andSet = f23377g.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (true) {
            long j = this.f23392v;
            long j2 = this.f23390t;
            if (j == j2) {
                f23377g.set(andSet);
                return;
            }
            int read = this.f23387q.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (read == -1) {
                throw new EOFException();
            }
            this.f23392v += read;
            m12102p(read);
        }
    }

    /* renamed from: u */
    private void m7982u() {
        HttpURLConnection httpURLConnection = this.f23386p;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                C2509u.m18307d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f23386p = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003a  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m7981v(HttpURLConnection httpURLConnection) {
        long parseLong;
        String headerField;
        String headerField2 = httpURLConnection.getHeaderField("Content-Length");
        if (!TextUtils.isEmpty(headerField2)) {
            try {
                parseLong = Long.parseLong(headerField2);
            } catch (NumberFormatException unused) {
                C2509u.m18308c("DefaultHttpDataSource", "Unexpected Content-Length [" + headerField2 + "]");
            }
            headerField = httpURLConnection.getHeaderField("Content-Range");
            if (!TextUtils.isEmpty(headerField)) {
                return parseLong;
            }
            Matcher matcher = f23376f.matcher(headerField);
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
                C2509u.m18303h("DefaultHttpDataSource", "Inconsistent headers [" + headerField2 + "] [" + headerField + "]");
                return Math.max(parseLong, parseLong2);
            } catch (NumberFormatException unused2) {
                C2509u.m18308c("DefaultHttpDataSource", "Unexpected Content-Range [" + headerField + "]");
                return parseLong;
            }
        }
        parseLong = -1;
        headerField = httpURLConnection.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
        }
    }

    /* renamed from: w */
    private static URL m7980w(URL url, String str) {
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
    private static boolean m7979x(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* renamed from: y */
    private HttpURLConnection m7978y(C4653r c4653r) {
        HttpURLConnection m7977z;
        C4653r c4653r2 = c4653r;
        URL url = new URL(c4653r2.f17714a.toString());
        int i = c4653r2.f17716c;
        byte[] bArr = c4653r2.f17717d;
        long j = c4653r2.f17720g;
        long j2 = c4653r2.f17721h;
        boolean m11931d = c4653r2.m11931d(1);
        if (!this.f23378h) {
            return m7977z(url, i, bArr, j, j2, m11931d, true, c4653r2.f17718e);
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
            m7977z = m7977z(url, i, bArr, j, j2, m11931d, false, c4653r2.f17718e);
            int responseCode = m7977z.getResponseCode();
            String headerField = m7977z.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
            if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                m7977z.disconnect();
                url = m7980w(url, headerField);
            } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                break;
            } else {
                m7977z.disconnect();
                url = m7980w(url, headerField);
                bArr2 = null;
                i = 1;
            }
            i2 = i3;
            bArr = bArr2;
            j2 = j3;
            j = j4;
            c4653r2 = c4653r;
        }
        return m7977z;
    }

    /* renamed from: z */
    private HttpURLConnection m7977z(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpsURLConnection httpsURLConnection;
        boolean z3 = false;
        if (url.getProtocol().endsWith("https")) {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
            httpsURLConnection2.setHostnameVerifier(new C5577a());
            TrustManager[] trustManagerArr = {new C5578b()};
            try {
                SSLContext sSLContext = SSLContext.getInstance(ProtocolType.SSL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                httpsURLConnection2.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection2.setHostnameVerifier(new C5579c());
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
        httpsURLConnection.setConnectTimeout(this.f23379i);
        httpsURLConnection.setReadTimeout(this.f23380j);
        HashMap hashMap = new HashMap();
        AbstractC4571c0.C4578g c4578g = this.f23382l;
        if (c4578g != null) {
            hashMap.putAll(c4578g.m12147a());
        }
        hashMap.putAll(this.f23383m.m12147a());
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
        httpsURLConnection.setRequestProperty("User-Agent", this.f23381k);
        httpsURLConnection.setRequestProperty("Accept-Encoding", z ? Constants.CP_GZIP : "identity");
        httpsURLConnection.setInstanceFollowRedirects(z2);
        if (bArr != null) {
            z3 = true;
        }
        httpsURLConnection.setDoOutput(z3);
        httpsURLConnection.setRequestMethod(C4653r.m11932c(i));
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
    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo7986a(C4653r c4653r) {
        this.f23385o = c4653r;
        long j = 0;
        this.f23393w = 0L;
        this.f23392v = 0L;
        m12100r(c4653r);
        try {
            HttpURLConnection m7978y = m7978y(c4653r);
            this.f23386p = m7978y;
            try {
                this.f23389s = m7978y.getResponseCode();
                String responseMessage = this.f23386p.getResponseMessage();
                int i = this.f23389s;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = this.f23386p.getHeaderFields();
                    InputStream errorStream = this.f23386p.getErrorStream();
                    try {
                        byte[] m18425S0 = errorStream != null ? C2500p0.m18425S0(errorStream) : C2500p0.f10505f;
                        m7982u();
                        AbstractC4571c0.C4577f c4577f = new AbstractC4571c0.C4577f(this.f23389s, responseMessage, headerFields, c4653r, m18425S0);
                        c4653r = this.f23389s;
                        if (c4653r == 416) {
                            c4577f.initCause(new C4651p(0));
                        }
                        throw c4577f;
                    } catch (IOException e) {
                        throw new AbstractC4571c0.C4575d("Error reading non-2xx response body", e, c4653r, 1);
                    }
                }
                String contentType = this.f23386p.getContentType();
                AbstractC2670h<String> abstractC2670h = this.f23384n;
                if (abstractC2670h != null && !abstractC2670h.apply(contentType)) {
                    m7982u();
                    throw new AbstractC4571c0.C4576e(contentType, c4653r);
                }
                if (this.f23389s == 200) {
                    long j2 = c4653r.f17720g;
                    if (j2 != 0) {
                        j = j2;
                    }
                }
                this.f23390t = j;
                boolean m7979x = m7979x(this.f23386p);
                long j3 = c4653r.f17721h;
                try {
                    if (!m7979x) {
                        long j4 = -1;
                        if (j3 == -1) {
                            long m7981v = m7981v(this.f23386p);
                            if (m7981v != -1) {
                                j4 = m7981v - this.f23390t;
                            }
                            this.f23391u = j4;
                            this.f23387q = this.f23386p.getInputStream();
                            if (m7979x) {
                                this.f23387q = new GZIPInputStream(this.f23387q);
                            }
                            this.f23388r = true;
                            m12099s(c4653r);
                            return this.f23391u;
                        }
                    }
                    this.f23387q = this.f23386p.getInputStream();
                    if (m7979x) {
                    }
                    this.f23388r = true;
                    m12099s(c4653r);
                    return this.f23391u;
                } catch (IOException e2) {
                    m7982u();
                    throw new AbstractC4571c0.C4575d(e2, c4653r, 1);
                }
                this.f23391u = j3;
            } catch (IOException e3) {
                m7982u();
                throw new AbstractC4571c0.C4575d("Unable to connect", e3, c4653r, 1);
            }
        } catch (IOException e4) {
            throw new AbstractC4571c0.C4575d("Unable to connect", e4, c4653r, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        try {
            if (this.f23387q != null) {
                m7989A(this.f23386p, m7983t());
                try {
                    this.f23387q.close();
                } catch (IOException e) {
                    throw new AbstractC4571c0.C4575d(e, this.f23385o, 3);
                }
            }
        } finally {
            this.f23387q = null;
            m7982u();
            if (this.f23388r) {
                this.f23388r = false;
                m12101q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4604i, com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public Map<String, List<String>> mo7985j() {
        HttpURLConnection httpURLConnection = this.f23386p;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        HttpURLConnection httpURLConnection = this.f23386p;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        try {
            m7987C();
            return m7988B(bArr, i, i2);
        } catch (IOException e) {
            throw new AbstractC4571c0.C4575d(e, this.f23385o, 2);
        }
    }

    /* renamed from: t */
    protected final long m7983t() {
        long j = this.f23391u;
        return j == -1 ? j : j - this.f23393w;
    }
}
