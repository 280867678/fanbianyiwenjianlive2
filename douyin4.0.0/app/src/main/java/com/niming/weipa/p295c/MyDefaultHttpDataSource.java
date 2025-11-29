package com.niming.weipa.p295c;

import android.net.Uri;
import android.util.Log;
import com.alipay.sdk.p113a.C1635b;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.AbstractC2862s;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.lzy.okgo.model.HttpHeaders;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* renamed from: com.niming.weipa.c.a */
/* loaded from: classes2.dex */
public class MyDefaultHttpDataSource implements HttpDataSource {

    /* renamed from: a */
    public static final int f29177a = 8000;

    /* renamed from: b */
    public static final int f29178b = 8000;

    /* renamed from: d */
    private static final String f29179d = "DefaultHttpDataSource";

    /* renamed from: e */
    private static final int f29180e = 20;

    /* renamed from: f */
    private static final long f29181f = 2048;

    /* renamed from: g */
    private static final Pattern f29182g;

    /* renamed from: h */
    private static final AtomicReference<byte[]> f29183h;

    /* renamed from: y */
    private static final String f29184y = "GBK";

    /* renamed from: i */
    private final boolean f29185i;

    /* renamed from: j */
    private final int f29186j;

    /* renamed from: k */
    private final int f29187k;

    /* renamed from: l */
    private final String f29188l;

    /* renamed from: m */
    private final AbstractC2862s<String> f29189m;

    /* renamed from: n */
    private final HttpDataSource.C2835c f29190n;

    /* renamed from: o */
    private final HttpDataSource.C2835c f29191o;

    /* renamed from: p */
    private final TransferListener<? super MyDefaultHttpDataSource> f29192p;

    /* renamed from: q */
    private DataSpec f29193q;

    /* renamed from: r */
    private HttpURLConnection f29194r;

    /* renamed from: s */
    private InputStream f29195s;

    /* renamed from: t */
    private boolean f29196t;

    /* renamed from: u */
    private long f29197u;

    /* renamed from: v */
    private long f29198v;

    /* renamed from: w */
    private long f29199w;

    /* renamed from: x */
    private long f29200x;

    static {
        try {
            m11370i();
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: com.niming.weipa.c.a.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
        } catch (Exception unused) {
        }
        f29182g = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
        f29183h = new AtomicReference<>();
    }

    /* renamed from: i */
    private static void m11370i() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new C5239a()};
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init(null, trustManagerArr, null);
        HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MyDefaultHttpDataSource.java */
    /* renamed from: com.niming.weipa.c.a$a */
    /* loaded from: classes2.dex */
    public static class C5239a implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }

        private C5239a() {
        }
    }

    public MyDefaultHttpDataSource(String str, AbstractC2862s<String> sVar) {
        this(str, sVar, null);
    }

    public MyDefaultHttpDataSource(String str, AbstractC2862s<String> sVar, TransferListener<? super MyDefaultHttpDataSource> wVar) {
        this(str, sVar, wVar, 8000, 8000);
    }

    public MyDefaultHttpDataSource(String str, AbstractC2862s<String> sVar, TransferListener<? super MyDefaultHttpDataSource> wVar, int i, int i2) {
        this(str, sVar, wVar, i, i2, false, null);
    }

    public MyDefaultHttpDataSource(String str, AbstractC2862s<String> sVar, TransferListener<? super MyDefaultHttpDataSource> wVar, int i, int i2, boolean z, HttpDataSource.C2835c cVar) {
        this.f29188l = Assertions.m22989a(str);
        this.f29189m = sVar;
        this.f29192p = wVar;
        this.f29191o = new HttpDataSource.C2835c();
        this.f29186j = i;
        this.f29187k = i2;
        this.f29185i = z;
        this.f29190n = cVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        HttpURLConnection httpURLConnection = this.f29194r;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: c */
    public Map<String, List<String>> mo11327c() {
        HttpURLConnection httpURLConnection = this.f29194r;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo11332a(String str, String str2) {
        Assertions.m22991a(str);
        Assertions.m22991a(str2);
        this.f29191o.m23236a(str, str2);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo11333a(String str) {
        Assertions.m22991a(str);
        this.f29191o.m23237a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: d */
    public void mo11326d() {
        this.f29191o.m23238a();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        this.f29193q = dataSpec;
        long j = 0;
        this.f29200x = 0L;
        this.f29199w = 0L;
        try {
            this.f29194r = m11378b(dataSpec);
            try {
                int responseCode = this.f29194r.getResponseCode();
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = this.f29194r.getHeaderFields();
                    m11368k();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(responseCode, headerFields, dataSpec);
                    if (responseCode == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = this.f29194r.getContentType();
                AbstractC2862s<String> sVar = this.f29189m;
                if (sVar == null || sVar.mo22736a(contentType)) {
                    if (responseCode == 200 && dataSpec.f20031f != 0) {
                        j = dataSpec.f20031f;
                    }
                    this.f29197u = j;
                    if (!dataSpec.m23248a(1)) {
                        long j2 = -1;
                        if (dataSpec.f20032g != -1) {
                            this.f29198v = dataSpec.f20032g;
                        } else {
                            long a = m11382a(this.f29194r);
                            if (a != -1) {
                                j2 = a - this.f29197u;
                            }
                            this.f29198v = j2;
                        }
                    } else {
                        this.f29198v = dataSpec.f20032g;
                    }
                    try {
                        this.f29195s = this.f29194r.getInputStream();
                        this.f29196t = true;
                        TransferListener<? super MyDefaultHttpDataSource> wVar = this.f29192p;
                        if (wVar != null) {
                            wVar.mo23011a((TransferListener<? super MyDefaultHttpDataSource>) this, dataSpec);
                        }
                        return this.f29198v;
                    } catch (IOException e) {
                        m11368k();
                        throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 1);
                    }
                } else {
                    m11368k();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
                }
            } catch (IOException e2) {
                m11368k();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f20028c.toString(), e2, dataSpec, 1);
            }
        } catch (IOException e3) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f20028c.toString(), e3, dataSpec, 1);
        }
    }

    /* renamed from: c */
    private String m11375c(String str, String str2) {
        Matcher matcher = Pattern.compile("URI=\"(.+?)\"").matcher(str);
        return matcher.replaceAll("URI=\"" + str2 + "\"");
    }

    /* renamed from: b */
    public String m11377b(String str, String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            m11369j();
            return m11376b(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.f29193q, 2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws HttpDataSource.HttpDataSourceException {
        try {
            if (this.f29195s != null) {
                m11381a(this.f29194r, m11371h());
                try {
                    this.f29195s.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, this.f29193q, 3);
                }
            }
        } finally {
            this.f29195s = null;
            m11368k();
            boolean z = this.f29196t;
            if (z && z) {
                this.f29196t = false;
                TransferListener<? super MyDefaultHttpDataSource> wVar = this.f29192p;
                if (wVar != null) {
                    wVar.mo23013a(this);
                }
            }
        }
    }

    /* renamed from: e */
    protected final HttpURLConnection m11374e() {
        return this.f29194r;
    }

    /* renamed from: f */
    protected final long m11373f() {
        return this.f29199w;
    }

    /* renamed from: g */
    protected final long m11372g() {
        return this.f29200x;
    }

    /* renamed from: h */
    protected final long m11371h() {
        long j = this.f29198v;
        return j == -1 ? j : j - this.f29200x;
    }

    /* renamed from: b */
    private HttpURLConnection m11378b(DataSpec dataSpec) throws IOException {
        HttpURLConnection a;
        URL url = new URL(dataSpec.f20028c.toString());
        byte[] bArr = dataSpec.f20029d;
        long j = dataSpec.f20031f;
        long j2 = dataSpec.f20032g;
        boolean a2 = dataSpec.m23248a(1);
        if (!this.f29185i) {
            Log.e("--test--", "--never triggered---");
            return m11379a(url, bArr, j, j2, a2, true);
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i <= 20) {
                a = m11379a(url, bArr, j, j2, a2, false);
                int responseCode = a.getResponseCode();
                if (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || (bArr == null && (responseCode == 307 || responseCode == 308))) {
                    bArr = null;
                    String headerField = a.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                    a.disconnect();
                    url = m11380a(url, headerField);
                    i = i2;
                    j = j;
                }
            } else {
                throw new NoRouteToHostException("Too many redirects: " + i2);
            }
        }
        return a;
    }

    /* renamed from: a */
    private HttpURLConnection m11379a(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection(Proxy.NO_PROXY);
        httpURLConnection.setConnectTimeout(this.f29186j);
        httpURLConnection.setReadTimeout(this.f29187k);
        HttpDataSource.C2835c cVar = this.f29190n;
        if (cVar != null) {
            for (Map.Entry<String, String> entry : cVar.m23234b().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.f29191o.m23234b().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_RANGE, str);
        }
        httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_USER_AGENT, this.f29188l);
        if (!z) {
            httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod("POST");
            if (bArr.length == 0) {
                httpURLConnection.connect();
            } else {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
            }
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    /* renamed from: a */
    private static URL m11380a(URL url, String str) throws IOException {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (C1635b.f11118a.equals(protocol) || "http".equals(protocol)) {
                return url2;
            }
            throw new ProtocolException("Unsupported protocol redirect: " + protocol);
        }
        throw new ProtocolException("Null location redirect");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long m11382a(java.net.HttpURLConnection r8) {
        /*
            java.lang.String r0 = "Content-Length"
            java.lang.String r0 = r8.getHeaderField(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x002c
            long r1 = java.lang.Long.parseLong(r0)     // Catch: NumberFormatException -> 0x0011
            goto L_0x002e
        L_0x0011:
            java.lang.String r1 = "DefaultHttpDataSource"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unexpected Content-Length ["
            r2.append(r3)
            r2.append(r0)
            java.lang.String r3 = "]"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r1, r2)
        L_0x002c:
            r1 = -1
        L_0x002e:
            java.lang.String r3 = "Content-Range"
            java.lang.String r8 = r8.getHeaderField(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r8)
            if (r3 != 0) goto L_0x00ac
            java.util.regex.Pattern r3 = com.niming.weipa.p295c.MyDefaultHttpDataSource.f29182g
            java.util.regex.Matcher r3 = r3.matcher(r8)
            boolean r4 = r3.find()
            if (r4 == 0) goto L_0x00ac
            r4 = 2
            java.lang.String r4 = r3.group(r4)     // Catch: NumberFormatException -> 0x0091
            long r4 = java.lang.Long.parseLong(r4)     // Catch: NumberFormatException -> 0x0091
            r6 = 1
            java.lang.String r3 = r3.group(r6)     // Catch: NumberFormatException -> 0x0091
            long r6 = java.lang.Long.parseLong(r3)     // Catch: NumberFormatException -> 0x0091
            long r4 = r4 - r6
            r6 = 1
            long r4 = r4 + r6
            r6 = 0
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 >= 0) goto L_0x0064
            r1 = r4
            goto L_0x00ac
        L_0x0064:
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x00ac
            java.lang.String r3 = "DefaultHttpDataSource"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: NumberFormatException -> 0x0091
            r6.<init>()     // Catch: NumberFormatException -> 0x0091
            java.lang.String r7 = "Inconsistent headers ["
            r6.append(r7)     // Catch: NumberFormatException -> 0x0091
            r6.append(r0)     // Catch: NumberFormatException -> 0x0091
            java.lang.String r0 = "] ["
            r6.append(r0)     // Catch: NumberFormatException -> 0x0091
            r6.append(r8)     // Catch: NumberFormatException -> 0x0091
            java.lang.String r0 = "]"
            r6.append(r0)     // Catch: NumberFormatException -> 0x0091
            java.lang.String r0 = r6.toString()     // Catch: NumberFormatException -> 0x0091
            android.util.Log.w(r3, r0)     // Catch: NumberFormatException -> 0x0091
            long r0 = java.lang.Math.max(r1, r4)     // Catch: NumberFormatException -> 0x0091
            r1 = r0
            goto L_0x00ac
        L_0x0091:
            java.lang.String r0 = "DefaultHttpDataSource"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unexpected Content-Range ["
            r3.append(r4)
            r3.append(r8)
            java.lang.String r8 = "]"
            r3.append(r8)
            java.lang.String r8 = r3.toString()
            android.util.Log.e(r0, r8)
        L_0x00ac:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p295c.MyDefaultHttpDataSource.m11382a(java.net.HttpURLConnection):long");
    }

    /* renamed from: j */
    private void m11369j() throws IOException {
        if (this.f29199w != this.f29197u) {
            byte[] andSet = f29183h.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.f29199w;
                long j2 = this.f29197u;
                if (j != j2) {
                    int read = this.f29195s.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f29199w += read;
                        TransferListener<? super MyDefaultHttpDataSource> wVar = this.f29192p;
                        if (wVar != null) {
                            wVar.mo23012a((TransferListener<? super MyDefaultHttpDataSource>) this, read);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    f29183h.set(andSet);
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    private int m11376b(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f29198v;
        if (j != -1) {
            long j2 = j - this.f29200x;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f29195s.read(bArr, i, i2);
        if (read != -1) {
            this.f29200x += read;
            TransferListener<? super MyDefaultHttpDataSource> wVar = this.f29192p;
            if (wVar != null) {
                wVar.mo23012a((TransferListener<? super MyDefaultHttpDataSource>) this, read);
            }
            return read;
        } else if (this.f29198v == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    private static void m11381a(HttpURLConnection httpURLConnection, long j) {
        if (C2855ab.f20360a == 19 || C2855ab.f20360a == 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, new Object[0]);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: k */
    private void m11368k() {
        HttpURLConnection httpURLConnection = this.f29194r;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e(f29179d, "Unexpected error while disconnecting", e);
            }
            this.f29194r = null;
        }
    }

    /* renamed from: a */
    public String m11383a(InputStream inputStream) {
        if (inputStream == null) {
            return "";
        }
        byte[] bArr = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    try {
                        inputStream.close();
                        try {
                            return byteArrayOutputStream.toString(f29184y);
                        } catch (UnsupportedEncodingException unused) {
                            return "";
                        }
                    } catch (Exception unused2) {
                        return "";
                    }
                }
            } catch (Exception unused3) {
                try {
                    inputStream.close();
                    return "";
                } catch (Exception unused4) {
                    return "";
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception unused5) {
                    return "";
                }
            }
        }
    }
}
