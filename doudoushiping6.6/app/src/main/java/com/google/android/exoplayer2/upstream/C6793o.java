package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Log;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.AbstractC6838t;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.xiaomi.mipush.sdk.C16737c;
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
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.fourthline.cling.model.types.BytesRange;

/* renamed from: com.google.android.exoplayer2.upstream.o */
/* loaded from: classes4.dex */
public class C6793o implements HttpDataSource {

    /* renamed from: a */
    public static final int f22408a = 8000;

    /* renamed from: b */
    public static final int f22409b = 8000;

    /* renamed from: d */
    private static final String f22410d = "DefaultHttpDataSource";

    /* renamed from: e */
    private static final int f22411e = 20;

    /* renamed from: f */
    private static final long f22412f = 2048;

    /* renamed from: g */
    private static final Pattern f22413g = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: h */
    private static final AtomicReference<byte[]> f22414h = new AtomicReference<>();

    /* renamed from: i */
    private final boolean f22415i;

    /* renamed from: j */
    private final int f22416j;

    /* renamed from: k */
    private final int f22417k;

    /* renamed from: l */
    private final String f22418l;

    /* renamed from: m */
    private final AbstractC6838t<String> f22419m;

    /* renamed from: n */
    private final HttpDataSource.C6738c f22420n;

    /* renamed from: o */
    private final HttpDataSource.C6738c f22421o;

    /* renamed from: p */
    private final AbstractC6805x<? super C6793o> f22422p;

    /* renamed from: q */
    private C6785j f22423q;

    /* renamed from: r */
    private HttpURLConnection f22424r;

    /* renamed from: s */
    private InputStream f22425s;

    /* renamed from: t */
    private boolean f22426t;

    /* renamed from: u */
    private long f22427u;

    /* renamed from: v */
    private long f22428v;

    /* renamed from: w */
    private long f22429w;

    /* renamed from: x */
    private long f22430x;

    public C6793o(String str, AbstractC6838t<String> tVar) {
        this(str, tVar, null);
    }

    public C6793o(String str, AbstractC6838t<String> tVar, AbstractC6805x<? super C6793o> xVar) {
        this(str, tVar, xVar, 8000, 8000);
    }

    public C6793o(String str, AbstractC6838t<String> tVar, AbstractC6805x<? super C6793o> xVar, int i, int i2) {
        this(str, tVar, xVar, i, i2, false, null);
    }

    public C6793o(String str, AbstractC6838t<String> tVar, AbstractC6805x<? super C6793o> xVar, int i, int i2, boolean z, HttpDataSource.C6738c cVar) {
        this.f22418l = C6808a.m47826a(str);
        this.f22419m = tVar;
        this.f22422p = xVar;
        this.f22421o = new HttpDataSource.C6738c();
        this.f22416j = i;
        this.f22417k = i2;
        this.f22415i = z;
        this.f22420n = cVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        HttpURLConnection httpURLConnection = this.f22424r;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: c */
    public Map<String, List<String>> mo47870c() {
        HttpURLConnection httpURLConnection = this.f22424r;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo47877a(String str, String str2) {
        C6808a.m47828a(str);
        C6808a.m47828a(str2);
        this.f22421o.m48082a(str, str2);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo47878a(String str) {
        C6808a.m47828a(str);
        this.f22421o.m48083a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: d */
    public void mo47869d() {
        this.f22421o.m48084a();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws HttpDataSource.HttpDataSourceException {
        this.f22423q = jVar;
        long j = 0;
        this.f22430x = 0L;
        this.f22429w = 0L;
        try {
            this.f22424r = m47872b(jVar);
            try {
                int responseCode = this.f22424r.getResponseCode();
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = this.f22424r.getHeaderFields();
                    m47863j();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(responseCode, headerFields, jVar);
                    if (responseCode == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = this.f22424r.getContentType();
                AbstractC6838t<String> tVar = this.f22419m;
                if (tVar == null || tVar.mo47557a(contentType)) {
                    if (responseCode == 200 && jVar.f22354f != 0) {
                        j = jVar.f22354f;
                    }
                    this.f22427u = j;
                    if (!jVar.m47905a(1)) {
                        long j2 = -1;
                        if (jVar.f22355g != -1) {
                            this.f22428v = jVar.f22355g;
                        } else {
                            long a = m47876a(this.f22424r);
                            if (a != -1) {
                                j2 = a - this.f22427u;
                            }
                            this.f22428v = j2;
                        }
                    } else {
                        this.f22428v = jVar.f22355g;
                    }
                    try {
                        this.f22425s = this.f22424r.getInputStream();
                        this.f22426t = true;
                        AbstractC6805x<? super C6793o> xVar = this.f22422p;
                        if (xVar != null) {
                            xVar.mo47844a((AbstractC6805x<? super C6793o>) this, jVar);
                        }
                        return this.f22428v;
                    } catch (IOException e) {
                        m47863j();
                        throw new HttpDataSource.HttpDataSourceException(e, jVar, 1);
                    }
                } else {
                    m47863j();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, jVar);
                }
            } catch (IOException e2) {
                m47863j();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + jVar.f22351c.toString(), e2, jVar, 1);
            }
        } catch (IOException e3) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + jVar.f22351c.toString(), e3, jVar, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            m47864i();
            return m47871b(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.f22423q, 2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws HttpDataSource.HttpDataSourceException {
        boolean z;
        try {
            if (this.f22425s != null) {
                m47875a(this.f22424r, m47865h());
                try {
                    this.f22425s.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, this.f22423q, 3);
                }
            }
            if (!z) {
                return;
            }
        } finally {
            this.f22425s = null;
            m47863j();
            if (this.f22426t) {
                this.f22426t = false;
                AbstractC6805x<? super C6793o> xVar = this.f22422p;
                if (xVar != null) {
                    xVar.mo47846a(this);
                }
            }
        }
    }

    /* renamed from: e */
    protected final HttpURLConnection m47868e() {
        return this.f22424r;
    }

    /* renamed from: f */
    protected final long m47867f() {
        return this.f22429w;
    }

    /* renamed from: g */
    protected final long m47866g() {
        return this.f22430x;
    }

    /* renamed from: h */
    protected final long m47865h() {
        long j = this.f22428v;
        return j == -1 ? j : j - this.f22430x;
    }

    /* renamed from: b */
    private HttpURLConnection m47872b(C6785j jVar) throws IOException {
        HttpURLConnection a;
        URL url = new URL(jVar.f22351c.toString());
        byte[] bArr = jVar.f22352d;
        long j = jVar.f22354f;
        long j2 = jVar.f22355g;
        boolean a2 = jVar.m47905a(1);
        if (!this.f22415i) {
            return m47873a(url, bArr, j, j2, a2, true);
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i <= 20) {
                long j3 = j;
                j = j;
                a = m47873a(url, bArr, j3, j2, a2, false);
                int responseCode = a.getResponseCode();
                if (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || (bArr == null && (responseCode == 307 || responseCode == 308))) {
                    bArr = null;
                    String headerField = a.getHeaderField("Location");
                    a.disconnect();
                    url = m47874a(url, headerField);
                    i = i2;
                }
            } else {
                throw new NoRouteToHostException("Too many redirects: " + i2);
            }
        }
        return a;
    }

    /* renamed from: a */
    private HttpURLConnection m47873a(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f22416j);
        httpURLConnection.setReadTimeout(this.f22417k);
        HttpDataSource.C6738c cVar = this.f22420n;
        if (cVar != null) {
            for (Map.Entry<String, String> entry : cVar.m48080b().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.f22421o.m48080b().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = BytesRange.PREFIX + j + C16737c.f52603s;
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty("Range", str);
        }
        httpURLConnection.setRequestProperty("User-Agent", this.f22418l);
        if (!z) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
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
    private static URL m47874a(URL url, String str) throws IOException {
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

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long m47876a(java.net.HttpURLConnection r10) {
        /*
            java.lang.String r0 = "Content-Length"
            java.lang.String r0 = r10.getHeaderField(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = "]"
            java.lang.String r3 = "DefaultHttpDataSource"
            if (r1 != 0) goto L2c
            long r4 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L15
            goto L2e
        L15:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "Unexpected Content-Length ["
            r1.append(r4)
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r3, r1)
        L2c:
            r4 = -1
        L2e:
            java.lang.String r1 = "Content-Range"
            java.lang.String r10 = r10.getHeaderField(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 != 0) goto La4
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.upstream.C6793o.f22413g
            java.util.regex.Matcher r1 = r1.matcher(r10)
            boolean r6 = r1.find()
            if (r6 == 0) goto La4
            r6 = 2
            java.lang.String r6 = r1.group(r6)     // Catch: java.lang.NumberFormatException -> L8d
            long r6 = java.lang.Long.parseLong(r6)     // Catch: java.lang.NumberFormatException -> L8d
            r8 = 1
            java.lang.String r1 = r1.group(r8)     // Catch: java.lang.NumberFormatException -> L8d
            long r8 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L8d
            long r6 = r6 - r8
            r8 = 1
            long r6 = r6 + r8
            r8 = 0
            int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r1 >= 0) goto L64
            r4 = r6
            goto La4
        L64:
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto La4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L8d
            r1.<init>()     // Catch: java.lang.NumberFormatException -> L8d
            java.lang.String r8 = "Inconsistent headers ["
            r1.append(r8)     // Catch: java.lang.NumberFormatException -> L8d
            r1.append(r0)     // Catch: java.lang.NumberFormatException -> L8d
            java.lang.String r0 = "] ["
            r1.append(r0)     // Catch: java.lang.NumberFormatException -> L8d
            r1.append(r10)     // Catch: java.lang.NumberFormatException -> L8d
            r1.append(r2)     // Catch: java.lang.NumberFormatException -> L8d
            java.lang.String r0 = r1.toString()     // Catch: java.lang.NumberFormatException -> L8d
            android.util.Log.w(r3, r0)     // Catch: java.lang.NumberFormatException -> L8d
            long r0 = java.lang.Math.max(r4, r6)     // Catch: java.lang.NumberFormatException -> L8d
            r4 = r0
            goto La4
        L8d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unexpected Content-Range ["
            r0.append(r1)
            r0.append(r10)
            r0.append(r2)
            java.lang.String r10 = r0.toString()
            android.util.Log.e(r3, r10)
        La4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.C6793o.m47876a(java.net.HttpURLConnection):long");
    }

    /* renamed from: i */
    private void m47864i() throws IOException {
        if (this.f22429w != this.f22427u) {
            byte[] andSet = f22414h.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.f22429w;
                long j2 = this.f22427u;
                if (j != j2) {
                    int read = this.f22425s.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f22429w += read;
                        AbstractC6805x<? super C6793o> xVar = this.f22422p;
                        if (xVar != null) {
                            xVar.mo47845a((AbstractC6805x<? super C6793o>) this, read);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    f22414h.set(andSet);
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    private int m47871b(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f22428v;
        if (j != -1) {
            long j2 = j - this.f22430x;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f22425s.read(bArr, i, i2);
        if (read != -1) {
            this.f22430x += read;
            AbstractC6805x<? super C6793o> xVar = this.f22422p;
            if (xVar != null) {
                xVar.mo47845a((AbstractC6805x<? super C6793o>) this, read);
            }
            return read;
        } else if (this.f22428v == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    private static void m47875a(HttpURLConnection httpURLConnection, long j) {
        if (C6812ad.f22479a == 19 || C6812ad.f22479a == 20) {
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

    /* renamed from: j */
    private void m47863j() {
        HttpURLConnection httpURLConnection = this.f22424r;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e(f22410d, "Unexpected error while disconnecting", e);
            }
            this.f22424r = null;
        }
    }
}
