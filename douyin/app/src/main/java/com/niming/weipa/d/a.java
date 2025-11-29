package com.niming.weipa.d;

import android.net.Uri;
import android.util.Log;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.s;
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

/* compiled from: MyDefaultHttpDataSource.java */
/* loaded from: classes2.dex */
public class a implements HttpDataSource {
    public static final int r = 8000;
    public static final int s = 8000;
    private static final String t = "DefaultHttpDataSource";
    private static final int u = 20;
    private static final long v = 2048;
    private static final Pattern w;
    private static final AtomicReference<byte[]> x;
    private static final String y = "GBK";

    /* renamed from: b  reason: collision with root package name */
    private final boolean f8402b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8403c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8404d;
    private final String e;
    private final s<String> f;
    private final HttpDataSource.d g;
    private final HttpDataSource.d h;
    private final w<? super a> i;
    private DataSpec j;
    private HttpURLConnection k;
    private InputStream l;
    private boolean m;
    private long n;
    private long o;
    private long p;
    private long q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyDefaultHttpDataSource.java */
    /* renamed from: com.niming.weipa.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0291a implements HostnameVerifier {
        C0291a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MyDefaultHttpDataSource.java */
    /* loaded from: classes2.dex */
    public static class b implements X509TrustManager {
        private b() {
        }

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

        /* synthetic */ b(C0291a aVar) {
            this();
        }
    }

    static {
        try {
            j();
            HttpsURLConnection.setDefaultHostnameVerifier(new C0291a());
        } catch (Exception unused) {
        }
        w = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
        x = new AtomicReference<>();
    }

    public a(String str, s<String> sVar) {
        this(str, sVar, null);
    }

    private void h() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e(t, "Unexpected error while disconnecting", e);
            }
            this.k = null;
        }
    }

    private void i() throws IOException {
        if (this.p != this.n) {
            byte[] andSet = x.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.p;
                long j2 = this.n;
                if (j != j2) {
                    int read = this.l.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.p += read;
                        w<? super a> wVar = this.i;
                        if (wVar != null) {
                            wVar.a((w<? super a>) this, read);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    x.set(andSet);
                    return;
                }
            }
        }
    }

    private static void j() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new b(null)};
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init(null, trustManagerArr, null);
        HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public Map<String, List<String>> a() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void b() {
        this.h.a();
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        HttpURLConnection httpURLConnection = this.k;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.h
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            if (this.l != null) {
                a(this.k, e());
                try {
                    this.l.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, this.j, 3);
                }
            }
        } finally {
            this.l = null;
            h();
            boolean z = this.m;
            if (z && z) {
                this.m = false;
                w<? super a> wVar = this.i;
                if (wVar != null) {
                    wVar.a(this);
                }
            }
        }
    }

    protected final long d() {
        return this.q;
    }

    protected final long e() {
        long j = this.o;
        return j == -1 ? j : j - this.q;
    }

    protected final long f() {
        return this.p;
    }

    protected final HttpURLConnection g() {
        return this.k;
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            i();
            return a(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.j, 2);
        }
    }

    public a(String str, s<String> sVar, w<? super a> wVar) {
        this(str, sVar, wVar, 8000, 8000);
    }

    private String c(String str, String str2) {
        Matcher matcher = Pattern.compile("URI=\"(.+?)\"").matcher(str);
        return matcher.replaceAll("URI=\"" + str2 + "\"");
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void a(String str, String str2) {
        com.google.android.exoplayer2.util.a.a(str);
        com.google.android.exoplayer2.util.a.a(str2);
        this.h.a(str, str2);
    }

    public String b(String str, String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    public a(String str, s<String> sVar, w<? super a> wVar, int i, int i2) {
        this(str, sVar, wVar, i, i2, false, null);
    }

    public a(String str, s<String> sVar, w<? super a> wVar, int i, int i2, boolean z, HttpDataSource.d dVar) {
        this.e = com.google.android.exoplayer2.util.a.a(str);
        this.f = sVar;
        this.i = wVar;
        this.h = new HttpDataSource.d();
        this.f8403c = i;
        this.f8404d = i2;
        this.f8402b = z;
        this.g = dVar;
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void a(String str) {
        com.google.android.exoplayer2.util.a.a(str);
        this.h.a(str);
    }

    private HttpURLConnection b(DataSpec dataSpec) throws IOException {
        HttpURLConnection a2;
        URL url = new URL(dataSpec.f5500a.toString());
        byte[] bArr = dataSpec.f5501b;
        long j = dataSpec.f5503d;
        long j2 = dataSpec.e;
        boolean a3 = dataSpec.a(1);
        if (!this.f8402b) {
            Log.e("--test--", "--never triggered---");
            return a(url, bArr, j, j2, a3, true);
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i <= 20) {
                a2 = a(url, bArr, j, j2, a3, false);
                int responseCode = a2.getResponseCode();
                if (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || (bArr == null && (responseCode == 307 || responseCode == 308))) {
                    bArr = null;
                    String headerField = a2.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                    a2.disconnect();
                    url = a(url, headerField);
                    i = i2;
                    j = j;
                }
            } else {
                throw new NoRouteToHostException("Too many redirects: " + i2);
            }
        }
        return a2;
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        this.j = dataSpec;
        long j = 0;
        this.q = 0L;
        this.p = 0L;
        try {
            this.k = b(dataSpec);
            try {
                int responseCode = this.k.getResponseCode();
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = this.k.getHeaderFields();
                    h();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(responseCode, headerFields, dataSpec);
                    if (responseCode == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = this.k.getContentType();
                s<String> sVar = this.f;
                if (sVar == null || sVar.a(contentType)) {
                    if (responseCode == 200) {
                        long j2 = dataSpec.f5503d;
                        if (j2 != 0) {
                            j = j2;
                        }
                    }
                    this.n = j;
                    if (!dataSpec.a(1)) {
                        long j3 = dataSpec.e;
                        long j4 = -1;
                        if (j3 != -1) {
                            this.o = j3;
                        } else {
                            long a2 = a(this.k);
                            if (a2 != -1) {
                                j4 = a2 - this.n;
                            }
                            this.o = j4;
                        }
                    } else {
                        this.o = dataSpec.e;
                    }
                    try {
                        this.l = this.k.getInputStream();
                        this.m = true;
                        w<? super a> wVar = this.i;
                        if (wVar != null) {
                            wVar.a((w<? super a>) this, dataSpec);
                        }
                        return this.o;
                    } catch (IOException e) {
                        h();
                        throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 1);
                    }
                } else {
                    h();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
                }
            } catch (IOException e2) {
                h();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f5500a.toString(), e2, dataSpec, 1);
            }
        } catch (IOException e3) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f5500a.toString(), e3, dataSpec, 1);
        }
    }

    private HttpURLConnection a(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection(Proxy.NO_PROXY);
        httpURLConnection.setConnectTimeout(this.f8403c);
        httpURLConnection.setReadTimeout(this.f8404d);
        HttpDataSource.d dVar = this.g;
        if (dVar != null) {
            for (Map.Entry<String, String> entry : dVar.b().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.h.b().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_RANGE, str);
        }
        httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_USER_AGENT, this.e);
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

    private static URL a(URL url, String str) throws IOException {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (c.a.b.c.b.f2582a.equals(protocol) || "http".equals(protocol)) {
                return url2;
            }
            throw new ProtocolException("Unsupported protocol redirect: " + protocol);
        }
        throw new ProtocolException("Null location redirect");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long a(java.net.HttpURLConnection r10) {
        /*
            java.lang.String r0 = "Content-Length"
            java.lang.String r0 = r10.getHeaderField(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = "]"
            java.lang.String r3 = "DefaultHttpDataSource"
            if (r1 != 0) goto L_0x002c
            long r4 = java.lang.Long.parseLong(r0)     // Catch: NumberFormatException -> 0x0015
            goto L_0x002e
        L_0x0015:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "Unexpected Content-Length ["
            r1.append(r4)
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r3, r1)
        L_0x002c:
            r4 = -1
        L_0x002e:
            java.lang.String r1 = "Content-Range"
            java.lang.String r10 = r10.getHeaderField(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 != 0) goto L_0x00a4
            java.util.regex.Pattern r1 = com.niming.weipa.d.a.w
            java.util.regex.Matcher r1 = r1.matcher(r10)
            boolean r6 = r1.find()
            if (r6 == 0) goto L_0x00a4
            r6 = 2
            java.lang.String r6 = r1.group(r6)     // Catch: NumberFormatException -> 0x008d
            long r6 = java.lang.Long.parseLong(r6)     // Catch: NumberFormatException -> 0x008d
            r8 = 1
            java.lang.String r1 = r1.group(r8)     // Catch: NumberFormatException -> 0x008d
            long r8 = java.lang.Long.parseLong(r1)     // Catch: NumberFormatException -> 0x008d
            long r6 = r6 - r8
            r8 = 1
            long r6 = r6 + r8
            r8 = 0
            int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r1 >= 0) goto L_0x0064
            r4 = r6
            goto L_0x00a4
        L_0x0064:
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto L_0x00a4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: NumberFormatException -> 0x008d
            r1.<init>()     // Catch: NumberFormatException -> 0x008d
            java.lang.String r8 = "Inconsistent headers ["
            r1.append(r8)     // Catch: NumberFormatException -> 0x008d
            r1.append(r0)     // Catch: NumberFormatException -> 0x008d
            java.lang.String r0 = "] ["
            r1.append(r0)     // Catch: NumberFormatException -> 0x008d
            r1.append(r10)     // Catch: NumberFormatException -> 0x008d
            r1.append(r2)     // Catch: NumberFormatException -> 0x008d
            java.lang.String r0 = r1.toString()     // Catch: NumberFormatException -> 0x008d
            android.util.Log.w(r3, r0)     // Catch: NumberFormatException -> 0x008d
            long r0 = java.lang.Math.max(r4, r6)     // Catch: NumberFormatException -> 0x008d
            r4 = r0
            goto L_0x00a4
        L_0x008d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unexpected Content-Range ["
            r0.append(r1)
            r0.append(r10)
            r0.append(r2)
            java.lang.String r10 = r0.toString()
            android.util.Log.e(r3, r10)
        L_0x00a4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.d.a.a(java.net.HttpURLConnection):long");
    }

    private int a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.o;
        if (j != -1) {
            long j2 = j - this.q;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.l.read(bArr, i, i2);
        if (read != -1) {
            this.q += read;
            w<? super a> wVar = this.i;
            if (wVar != null) {
                wVar.a((w<? super a>) this, read);
            }
            return read;
        } else if (this.o == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    private static void a(HttpURLConnection httpURLConnection, long j) {
        int i = b0.f5637a;
        if (i == 19 || i == 20) {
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

    public String a(InputStream inputStream) {
        if (inputStream == null) {
            return "";
        }
        byte[] bArr = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                try {
                    int read = inputStream.read(bArr);
                    if (read > 0) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        try {
                            inputStream.close();
                            return byteArrayOutputStream.toString(y);
                        } catch (UnsupportedEncodingException | Exception unused) {
                            return "";
                        }
                    }
                } catch (Exception unused2) {
                    return "";
                }
            } catch (Exception unused3) {
                inputStream.close();
                return "";
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception unused4) {
                    return "";
                }
            }
        }
    }
}
