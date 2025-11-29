package com.limit.cache.p338e;

import android.net.Uri;
import android.text.TextUtils;
import com.arialyy.aria.core.ProtocolType;
import com.efs.sdk.base.Constants;
import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.AbstractC4509i;
import com.google.android.exoplayer2.upstream.C4556p;
import com.google.android.exoplayer2.upstream.C4558r;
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
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p182b.p183a.AbstractC2628h;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.e.a */
/* loaded from: classes.dex */
public class C5438a extends AbstractC4509i implements AbstractC4476c0 {

    /* renamed from: f */
    private static final Pattern f20920f = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: g */
    private static final AtomicReference<byte[]> f20921g = new AtomicReference<>();

    /* renamed from: h */
    private final boolean f20922h;

    /* renamed from: i */
    private final int f20923i;

    /* renamed from: j */
    private final int f20924j;

    /* renamed from: k */
    private final String f20925k;

    /* renamed from: l */
    private final AbstractC4476c0.C4483g f20926l;

    /* renamed from: m */
    private final AbstractC4476c0.C4483g f20927m = new AbstractC4476c0.C4483g();

    /* renamed from: n */
    private AbstractC2628h<String> f20928n;

    /* renamed from: o */
    private C4558r f20929o;

    /* renamed from: p */
    private HttpURLConnection f20930p;

    /* renamed from: q */
    private InputStream f20931q;

    /* renamed from: r */
    private boolean f20932r;

    /* renamed from: s */
    private int f20933s;

    /* renamed from: t */
    private long f20934t;

    /* renamed from: u */
    private long f20935u;

    /* renamed from: v */
    private long f20936v;

    /* renamed from: w */
    private long f20937w;

    /* renamed from: com.limit.cache.e.a$a */
    /* loaded from: classes.dex */
    public class C5439a implements HostnameVerifier {
        C5439a() {
            C5438a.this = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* renamed from: com.limit.cache.e.a$b */
    /* loaded from: classes.dex */
    public class C5440b implements X509TrustManager {
        C5440b() {
            C5438a.this = r1;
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
    public class C5441c implements HostnameVerifier {
        C5441c() {
            C5438a.this = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    public C5438a(String str, int i, int i2, boolean z, AbstractC4476c0.C4483g c4483g) {
        super(true);
        this.f20925k = C2427f.m11765d(str);
        this.f20923i = i;
        this.f20924j = i2;
        this.f20922h = z;
        this.f20926l = c4483g;
    }

    /* renamed from: A */
    private static void m24151A(HttpURLConnection httpURLConnection, long j) {
        int i = C2458p0.f10466a;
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
    private int m24152B(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f20935u;
        if (j != -1) {
            long j2 = j - this.f20937w;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f20931q.read(bArr, i, i2);
        if (read == -1) {
            if (this.f20935u != -1) {
                throw new EOFException();
            }
            return -1;
        }
        this.f20937w += read;
        mo15753p(read);
        return read;
    }

    /* renamed from: C */
    private void m24153C() {
        if (this.f20936v == this.f20934t) {
            return;
        }
        byte[] andSet = f20921g.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (true) {
            long j = this.f20936v;
            long j2 = this.f20934t;
            if (j == j2) {
                f20921g.set(andSet);
                return;
            }
            int read = this.f20931q.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (read == -1) {
                throw new EOFException();
            }
            this.f20936v += read;
            mo15753p(read);
        }
    }

    /* renamed from: u */
    private void m24154u() {
        HttpURLConnection httpURLConnection = this.f20930p;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                C2467u.m12050d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f20930p = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003a  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m24155v(HttpURLConnection httpURLConnection) {
        long parseLong;
        String headerField;
        String headerField2 = httpURLConnection.getHeaderField("Content-Length");
        if (!TextUtils.isEmpty(headerField2)) {
            try {
                parseLong = Long.parseLong(headerField2);
            } catch (NumberFormatException unused) {
                C2467u.m12049c("DefaultHttpDataSource", "Unexpected Content-Length [" + headerField2 + "]");
            }
            headerField = httpURLConnection.getHeaderField("Content-Range");
            if (!TextUtils.isEmpty(headerField)) {
                return parseLong;
            }
            Matcher matcher = f20920f.matcher(headerField);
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
                C2467u.m12054h("DefaultHttpDataSource", "Inconsistent headers [" + headerField2 + "] [" + headerField + "]");
                return Math.max(parseLong, parseLong2);
            } catch (NumberFormatException unused2) {
                C2467u.m12049c("DefaultHttpDataSource", "Unexpected Content-Range [" + headerField + "]");
                return parseLong;
            }
        }
        parseLong = -1;
        headerField = httpURLConnection.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
        }
    }

    /* renamed from: w */
    private static URL m24156w(URL url, String str) {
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
    private static boolean m24157x(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* renamed from: y */
    private HttpURLConnection m24158y(C4558r c4558r) {
        HttpURLConnection m24159z;
        C4558r c4558r2 = c4558r;
        URL url = new URL(c4558r2.f17528a.toString());
        int i = c4558r2.f17530c;
        byte[] bArr = c4558r2.f17531d;
        long j = c4558r2.f17534g;
        long j2 = c4558r2.f17535h;
        boolean mo15862d = c4558r2.mo15862d(1);
        if (!this.f20922h) {
            return m24159z(url, i, bArr, j, j2, mo15862d, true, c4558r2.f17532e);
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
            m24159z = m24159z(url, i, bArr, j, j2, mo15862d, false, c4558r2.f17532e);
            int responseCode = m24159z.getResponseCode();
            String headerField = m24159z.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
            if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                m24159z.disconnect();
                url = m24156w(url, headerField);
            } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                break;
            } else {
                m24159z.disconnect();
                url = m24156w(url, headerField);
                bArr2 = null;
                i = 1;
            }
            i2 = i3;
            bArr = bArr2;
            j2 = j3;
            j = j4;
            c4558r2 = c4558r;
        }
        return m24159z;
    }

    /* renamed from: z */
    private HttpURLConnection m24159z(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpsURLConnection httpsURLConnection;
        boolean z3 = false;
        if (url.getProtocol().endsWith("https")) {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
            httpsURLConnection2.setHostnameVerifier(new C5439a());
            TrustManager[] trustManagerArr = {new C5440b()};
            try {
                SSLContext sSLContext = SSLContext.getInstance(ProtocolType.SSL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                httpsURLConnection2.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection2.setHostnameVerifier(new C5441c());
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
        httpsURLConnection.setConnectTimeout(this.f20923i);
        httpsURLConnection.setReadTimeout(this.f20924j);
        HashMap hashMap = new HashMap();
        AbstractC4476c0.C4483g c4483g = this.f20926l;
        if (c4483g != null) {
            hashMap.putAll(c4483g.mo15715a());
        }
        hashMap.putAll(this.f20927m.mo15715a());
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
        httpsURLConnection.setRequestProperty("User-Agent", this.f20925k);
        httpsURLConnection.setRequestProperty("Accept-Encoding", z ? Constants.CP_GZIP : "identity");
        httpsURLConnection.setInstanceFollowRedirects(z2);
        if (bArr != null) {
            z3 = true;
        }
        httpsURLConnection.setDoOutput(z3);
        httpsURLConnection.setRequestMethod(C4558r.m19745c(i));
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
    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo7588a(C4558r c4558r) {
        this.f20929o = c4558r;
        long j = 0;
        this.f20937w = 0L;
        this.f20936v = 0L;
        mo15755r(c4558r);
        try {
            HttpURLConnection m24158y = m24158y(c4558r);
            this.f20930p = m24158y;
            try {
                this.f20933s = m24158y.getResponseCode();
                String responseMessage = this.f20930p.getResponseMessage();
                int i = this.f20933s;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = this.f20930p.getHeaderFields();
                    InputStream errorStream = this.f20930p.getErrorStream();
                    try {
                        byte[] m11931S0 = errorStream != null ? C2458p0.m11931S0(errorStream) : C2458p0.f10471f;
                        m24154u();
                        AbstractC4476c0.C4482f c4482f = new AbstractC4476c0.C4482f(this.f20933s, responseMessage, headerFields, c4558r, m11931S0);
                        c4558r = this.f20933s;
                        if (c4558r == 416) {
                            c4482f.initCause(new C4556p(0));
                        }
                        throw c4482f;
                    } catch (IOException e) {
                        throw new AbstractC4476c0.C4480d("Error reading non-2xx response body", e, c4558r, 1);
                    }
                }
                String contentType = this.f20930p.getContentType();
                AbstractC2628h<String> abstractC2628h = this.f20928n;
                if (abstractC2628h != null && !abstractC2628h.apply(contentType)) {
                    m24154u();
                    throw new AbstractC4476c0.C4481e(contentType, c4558r);
                }
                if (this.f20933s == 200) {
                    long j2 = c4558r.f17534g;
                    if (j2 != 0) {
                        j = j2;
                    }
                }
                this.f20934t = j;
                boolean m24157x = m24157x(this.f20930p);
                long j3 = c4558r.f17535h;
                try {
                    if (!m24157x) {
                        long j4 = -1;
                        if (j3 == -1) {
                            long m24155v = m24155v(this.f20930p);
                            if (m24155v != -1) {
                                j4 = m24155v - this.f20934t;
                            }
                            this.f20935u = j4;
                            this.f20931q = this.f20930p.getInputStream();
                            if (m24157x) {
                                this.f20931q = new GZIPInputStream(this.f20931q);
                            }
                            this.f20932r = true;
                            mo15756s(c4558r);
                            return this.f20935u;
                        }
                    }
                    this.f20931q = this.f20930p.getInputStream();
                    if (m24157x) {
                    }
                    this.f20932r = true;
                    mo15756s(c4558r);
                    return this.f20935u;
                } catch (IOException e2) {
                    m24154u();
                    throw new AbstractC4476c0.C4480d(e2, c4558r, 1);
                }
                this.f20935u = j3;
            } catch (IOException e3) {
                m24154u();
                throw new AbstractC4476c0.C4480d("Unable to connect", e3, c4558r, 1);
            }
        } catch (IOException e4) {
            throw new AbstractC4476c0.C4480d("Unable to connect", e4, c4558r, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        try {
            if (this.f20931q != null) {
                m24151A(this.f20930p, mo20971t());
                try {
                    this.f20931q.close();
                } catch (IOException e) {
                    throw new AbstractC4476c0.C4480d(e, this.f20929o, 3);
                }
            }
        } finally {
            this.f20931q = null;
            m24154u();
            if (this.f20932r) {
                this.f20932r = false;
                mo15754q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4509i, com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public Map<String, List<String>> mo8485j() {
        HttpURLConnection httpURLConnection = this.f20930p;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        HttpURLConnection httpURLConnection = this.f20930p;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        try {
            m24153C();
            return m24152B(bArr, i, i2);
        } catch (IOException e) {
            throw new AbstractC4476c0.C4480d(e, this.f20929o, 2);
        }
    }

    /* renamed from: t */
    protected final long mo20971t() {
        long j = this.f20935u;
        return j == -1 ? j : j - this.f20937w;
    }
}
