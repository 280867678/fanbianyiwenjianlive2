package com.niming.weipa.p271c;

import android.net.Uri;
import android.util.Log;
import com.alipay.sdk.p106a.C1423b;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.Predicate;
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
    public static final int f26921a = 8000;

    /* renamed from: b */
    public static final int f26922b = 8000;

    /* renamed from: d */
    private static final String f26923d = "DefaultHttpDataSource";

    /* renamed from: e */
    private static final int f26924e = 20;

    /* renamed from: f */
    private static final long f26925f = 2048;

    /* renamed from: g */
    private static final Pattern f26926g;

    /* renamed from: h */
    private static final AtomicReference<byte[]> f26927h;

    /* renamed from: y */
    private static final String f26928y = "GBK";

    /* renamed from: i */
    private final boolean f26929i;

    /* renamed from: j */
    private final int f26930j;

    /* renamed from: k */
    private final int f26931k;

    /* renamed from: l */
    private final String f26932l;

    /* renamed from: m */
    private final Predicate<String> f26933m;

    /* renamed from: n */
    private final HttpDataSource.C2473c f26934n;

    /* renamed from: o */
    private final HttpDataSource.C2473c f26935o;

    /* renamed from: p */
    private final TransferListener<? super MyDefaultHttpDataSource> f26936p;

    /* renamed from: q */
    private DataSpec f26937q;

    /* renamed from: r */
    private HttpURLConnection f26938r;

    /* renamed from: s */
    private InputStream f26939s;

    /* renamed from: t */
    private boolean f26940t;

    /* renamed from: u */
    private long f26941u;

    /* renamed from: v */
    private long f26942v;

    /* renamed from: w */
    private long f26943w;

    /* renamed from: x */
    private long f26944x;

    static {
        try {
            m9072i();
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: com.niming.weipa.c.a.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
        } catch (Exception unused) {
        }
        f26926g = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
        f26927h = new AtomicReference<>();
    }

    /* renamed from: i */
    private static void m9072i() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new C4826a()};
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init(null, trustManagerArr, null);
        HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MyDefaultHttpDataSource.java */
    /* renamed from: com.niming.weipa.c.a$a */
    /* loaded from: classes2.dex */
    public static class C4826a implements X509TrustManager {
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

        private C4826a() {
        }
    }

    public MyDefaultHttpDataSource(String str, Predicate<String> sVar) {
        this(str, sVar, null);
    }

    public MyDefaultHttpDataSource(String str, Predicate<String> sVar, TransferListener<? super MyDefaultHttpDataSource> wVar) {
        this(str, sVar, wVar, 8000, 8000);
    }

    public MyDefaultHttpDataSource(String str, Predicate<String> sVar, TransferListener<? super MyDefaultHttpDataSource> wVar, int i, int i2) {
        this(str, sVar, wVar, i, i2, false, null);
    }

    public MyDefaultHttpDataSource(String str, Predicate<String> sVar, TransferListener<? super MyDefaultHttpDataSource> wVar, int i, int i2, boolean z, HttpDataSource.C2473c cVar) {
        this.f26932l = Assertions.m20404a(str);
        this.f26933m = sVar;
        this.f26936p = wVar;
        this.f26935o = new HttpDataSource.C2473c();
        this.f26930j = i;
        this.f26931k = i2;
        this.f26929i = z;
        this.f26934n = cVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        HttpURLConnection httpURLConnection = this.f26938r;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: c */
    public Map<String, List<String>> mo9030c() {
        HttpURLConnection httpURLConnection = this.f26938r;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo9035a(String str, String str2) {
        Assertions.m20406a(str);
        Assertions.m20406a(str2);
        this.f26935o.m20651a(str, str2);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo9036a(String str) {
        Assertions.m20406a(str);
        this.f26935o.m20652a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: d */
    public void mo9029d() {
        this.f26935o.m20653a();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        this.f26937q = dataSpec;
        long j = 0;
        this.f26944x = 0L;
        this.f26943w = 0L;
        try {
            this.f26938r = m9080b(dataSpec);
            try {
                int responseCode = this.f26938r.getResponseCode();
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = this.f26938r.getHeaderFields();
                    m9070k();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(responseCode, headerFields, dataSpec);
                    if (responseCode == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = this.f26938r.getContentType();
                Predicate<String> sVar = this.f26933m;
                if (sVar == null || sVar.mo20151a(contentType)) {
                    if (responseCode == 200 && dataSpec.f18005f != 0) {
                        j = dataSpec.f18005f;
                    }
                    this.f26941u = j;
                    if (!dataSpec.m20663a(1)) {
                        long j2 = -1;
                        if (dataSpec.f18006g != -1) {
                            this.f26942v = dataSpec.f18006g;
                        } else {
                            long a = m9084a(this.f26938r);
                            if (a != -1) {
                                j2 = a - this.f26941u;
                            }
                            this.f26942v = j2;
                        }
                    } else {
                        this.f26942v = dataSpec.f18006g;
                    }
                    try {
                        this.f26939s = this.f26938r.getInputStream();
                        this.f26940t = true;
                        TransferListener<? super MyDefaultHttpDataSource> wVar = this.f26936p;
                        if (wVar != null) {
                            wVar.mo20426a((TransferListener<? super MyDefaultHttpDataSource>) this, dataSpec);
                        }
                        return this.f26942v;
                    } catch (IOException e) {
                        m9070k();
                        throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 1);
                    }
                } else {
                    m9070k();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
                }
            } catch (IOException e2) {
                m9070k();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f18002c.toString(), e2, dataSpec, 1);
            }
        } catch (IOException e3) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f18002c.toString(), e3, dataSpec, 1);
        }
    }

    /* renamed from: c */
    private String m9077c(String str, String str2) {
        Matcher matcher = Pattern.compile("URI=\"(.+?)\"").matcher(str);
        return matcher.replaceAll("URI=\"" + str2 + "\"");
    }

    /* renamed from: b */
    public String m9079b(String str, String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            m9071j();
            return m9078b(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.f26937q, 2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws HttpDataSource.HttpDataSourceException {
        try {
            if (this.f26939s != null) {
                m9083a(this.f26938r, m9073h());
                try {
                    this.f26939s.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, this.f26937q, 3);
                }
            }
        } finally {
            this.f26939s = null;
            m9070k();
            boolean z = this.f26940t;
            if (z && z) {
                this.f26940t = false;
                TransferListener<? super MyDefaultHttpDataSource> wVar = this.f26936p;
                if (wVar != null) {
                    wVar.mo20428a(this);
                }
            }
        }
    }

    /* renamed from: e */
    protected final HttpURLConnection m9076e() {
        return this.f26938r;
    }

    /* renamed from: f */
    protected final long m9075f() {
        return this.f26943w;
    }

    /* renamed from: g */
    protected final long m9074g() {
        return this.f26944x;
    }

    /* renamed from: h */
    protected final long m9073h() {
        long j = this.f26942v;
        return j == -1 ? j : j - this.f26944x;
    }

    /* renamed from: b */
    private HttpURLConnection m9080b(DataSpec dataSpec) throws IOException {
        HttpURLConnection a;
        URL url = new URL(dataSpec.f18002c.toString());
        byte[] bArr = dataSpec.f18003d;
        long j = dataSpec.f18005f;
        long j2 = dataSpec.f18006g;
        boolean a2 = dataSpec.m20663a(1);
        if (!this.f26929i) {
            Log.e("--test--", "--never triggered---");
            return m9081a(url, bArr, j, j2, a2, true);
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i <= 20) {
                a = m9081a(url, bArr, j, j2, a2, false);
                int responseCode = a.getResponseCode();
                if (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || (bArr == null && (responseCode == 307 || responseCode == 308))) {
                    bArr = null;
                    String headerField = a.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                    a.disconnect();
                    url = m9082a(url, headerField);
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
    private HttpURLConnection m9081a(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection(Proxy.NO_PROXY);
        httpURLConnection.setConnectTimeout(this.f26930j);
        httpURLConnection.setReadTimeout(this.f26931k);
        HttpDataSource.C2473c cVar = this.f26934n;
        if (cVar != null) {
            for (Map.Entry<String, String> entry : cVar.m20649b().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.f26935o.m20649b().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_RANGE, str);
        }
        httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_USER_AGENT, this.f26932l);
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
    private static URL m9082a(URL url, String str) throws IOException {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (C1423b.f9588a.equals(protocol) || "http".equals(protocol)) {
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
    private static long m9084a(java.net.HttpURLConnection r8) {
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
            java.util.regex.Pattern r3 = com.niming.weipa.p271c.MyDefaultHttpDataSource.f26926g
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
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p271c.MyDefaultHttpDataSource.m9084a(java.net.HttpURLConnection):long");
    }

    /* renamed from: j */
    private void m9071j() throws IOException {
        if (this.f26943w != this.f26941u) {
            byte[] andSet = f26927h.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.f26943w;
                long j2 = this.f26941u;
                if (j != j2) {
                    int read = this.f26939s.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f26943w += read;
                        TransferListener<? super MyDefaultHttpDataSource> wVar = this.f26936p;
                        if (wVar != null) {
                            wVar.mo20427a((TransferListener<? super MyDefaultHttpDataSource>) this, read);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    f26927h.set(andSet);
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    private int m9078b(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f26942v;
        if (j != -1) {
            long j2 = j - this.f26944x;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f26939s.read(bArr, i, i2);
        if (read != -1) {
            this.f26944x += read;
            TransferListener<? super MyDefaultHttpDataSource> wVar = this.f26936p;
            if (wVar != null) {
                wVar.mo20427a((TransferListener<? super MyDefaultHttpDataSource>) this, read);
            }
            return read;
        } else if (this.f26942v == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    private static void m9083a(HttpURLConnection httpURLConnection, long j) {
        if (C2493ab.f18334a == 19 || C2493ab.f18334a == 20) {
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
    private void m9070k() {
        HttpURLConnection httpURLConnection = this.f26938r;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e(f26923d, "Unexpected error while disconnecting", e);
            }
            this.f26938r = null;
        }
    }

    /* renamed from: a */
    public String m9085a(InputStream inputStream) {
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
                            return byteArrayOutputStream.toString(f26928y);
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
