package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Log;
import com.alipay.sdk.p106a.C1423b;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.Predicate;
import com.lzy.okgo.model.HttpHeaders;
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

/* renamed from: com.google.android.exoplayer2.upstream.n */
/* loaded from: classes.dex */
public class DefaultHttpDataSource implements HttpDataSource {

    /* renamed from: a */
    public static final int f18259a = 8000;

    /* renamed from: b */
    public static final int f18260b = 8000;

    /* renamed from: d */
    private static final String f18261d = "DefaultHttpDataSource";

    /* renamed from: e */
    private static final int f18262e = 20;

    /* renamed from: f */
    private static final long f18263f = 2048;

    /* renamed from: g */
    private static final Pattern f18264g = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: h */
    private static final AtomicReference<byte[]> f18265h = new AtomicReference<>();

    /* renamed from: i */
    private final boolean f18266i;

    /* renamed from: j */
    private final int f18267j;

    /* renamed from: k */
    private final int f18268k;

    /* renamed from: l */
    private final String f18269l;

    /* renamed from: m */
    private final Predicate<String> f18270m;

    /* renamed from: n */
    private final HttpDataSource.C2473c f18271n;

    /* renamed from: o */
    private final HttpDataSource.C2473c f18272o;

    /* renamed from: p */
    private final TransferListener<? super DefaultHttpDataSource> f18273p;

    /* renamed from: q */
    private DataSpec f18274q;

    /* renamed from: r */
    private HttpURLConnection f18275r;

    /* renamed from: s */
    private InputStream f18276s;

    /* renamed from: t */
    private boolean f18277t;

    /* renamed from: u */
    private long f18278u;

    /* renamed from: v */
    private long f18279v;

    /* renamed from: w */
    private long f18280w;

    /* renamed from: x */
    private long f18281x;

    public DefaultHttpDataSource(String str, Predicate<String> sVar) {
        this(str, sVar, null);
    }

    public DefaultHttpDataSource(String str, Predicate<String> sVar, TransferListener<? super DefaultHttpDataSource> wVar) {
        this(str, sVar, wVar, 8000, 8000);
    }

    public DefaultHttpDataSource(String str, Predicate<String> sVar, TransferListener<? super DefaultHttpDataSource> wVar, int i, int i2) {
        this(str, sVar, wVar, i, i2, false, null);
    }

    public DefaultHttpDataSource(String str, Predicate<String> sVar, TransferListener<? super DefaultHttpDataSource> wVar, int i, int i2, boolean z, HttpDataSource.C2473c cVar) {
        this.f18269l = Assertions.m20404a(str);
        this.f18270m = sVar;
        this.f18273p = wVar;
        this.f18272o = new HttpDataSource.C2473c();
        this.f18267j = i;
        this.f18268k = i2;
        this.f18266i = z;
        this.f18271n = cVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        HttpURLConnection httpURLConnection = this.f18275r;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: c */
    public Map<String, List<String>> mo9030c() {
        HttpURLConnection httpURLConnection = this.f18275r;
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
        this.f18272o.m20651a(str, str2);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo9036a(String str) {
        Assertions.m20406a(str);
        this.f18272o.m20652a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: d */
    public void mo9029d() {
        this.f18272o.m20653a();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        this.f18274q = dataSpec;
        long j = 0;
        this.f18281x = 0L;
        this.f18280w = 0L;
        try {
            this.f18275r = m20447b(dataSpec);
            try {
                int responseCode = this.f18275r.getResponseCode();
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = this.f18275r.getHeaderFields();
                    m20440j();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(responseCode, headerFields, dataSpec);
                    if (responseCode == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = this.f18275r.getContentType();
                Predicate<String> sVar = this.f18270m;
                if (sVar == null || sVar.mo20151a(contentType)) {
                    if (responseCode == 200 && dataSpec.f18005f != 0) {
                        j = dataSpec.f18005f;
                    }
                    this.f18278u = j;
                    if (!dataSpec.m20663a(1)) {
                        long j2 = -1;
                        if (dataSpec.f18006g != -1) {
                            this.f18279v = dataSpec.f18006g;
                        } else {
                            long a = m20451a(this.f18275r);
                            if (a != -1) {
                                j2 = a - this.f18278u;
                            }
                            this.f18279v = j2;
                        }
                    } else {
                        this.f18279v = dataSpec.f18006g;
                    }
                    try {
                        this.f18276s = this.f18275r.getInputStream();
                        this.f18277t = true;
                        TransferListener<? super DefaultHttpDataSource> wVar = this.f18273p;
                        if (wVar != null) {
                            wVar.mo20426a((TransferListener<? super DefaultHttpDataSource>) this, dataSpec);
                        }
                        return this.f18279v;
                    } catch (IOException e) {
                        m20440j();
                        throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 1);
                    }
                } else {
                    m20440j();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
                }
            } catch (IOException e2) {
                m20440j();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f18002c.toString(), e2, dataSpec, 1);
            }
        } catch (IOException e3) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f18002c.toString(), e3, dataSpec, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            m20441i();
            return m20446b(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.f18274q, 2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws HttpDataSource.HttpDataSourceException {
        boolean z;
        try {
            if (this.f18276s != null) {
                m20450a(this.f18275r, m20442h());
                try {
                    this.f18276s.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, this.f18274q, 3);
                }
            }
            if (!z) {
                return;
            }
        } finally {
            this.f18276s = null;
            m20440j();
            if (this.f18277t) {
                this.f18277t = false;
                TransferListener<? super DefaultHttpDataSource> wVar = this.f18273p;
                if (wVar != null) {
                    wVar.mo20428a(this);
                }
            }
        }
    }

    /* renamed from: e */
    protected final HttpURLConnection m20445e() {
        return this.f18275r;
    }

    /* renamed from: f */
    protected final long m20444f() {
        return this.f18280w;
    }

    /* renamed from: g */
    protected final long m20443g() {
        return this.f18281x;
    }

    /* renamed from: h */
    protected final long m20442h() {
        long j = this.f18279v;
        return j == -1 ? j : j - this.f18281x;
    }

    /* renamed from: b */
    private HttpURLConnection m20447b(DataSpec dataSpec) throws IOException {
        HttpURLConnection a;
        URL url = new URL(dataSpec.f18002c.toString());
        byte[] bArr = dataSpec.f18003d;
        long j = dataSpec.f18005f;
        long j2 = dataSpec.f18006g;
        boolean a2 = dataSpec.m20663a(1);
        if (!this.f18266i) {
            return m20448a(url, bArr, j, j2, a2, true);
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i <= 20) {
                a = m20448a(url, bArr, j, j2, a2, false);
                int responseCode = a.getResponseCode();
                if (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || (bArr == null && (responseCode == 307 || responseCode == 308))) {
                    bArr = null;
                    String headerField = a.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                    a.disconnect();
                    url = m20449a(url, headerField);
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
    private HttpURLConnection m20448a(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f18267j);
        httpURLConnection.setReadTimeout(this.f18268k);
        HttpDataSource.C2473c cVar = this.f18271n;
        if (cVar != null) {
            for (Map.Entry<String, String> entry : cVar.m20649b().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.f18272o.m20649b().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_RANGE, str);
        }
        httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_USER_AGENT, this.f18269l);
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
    private static URL m20449a(URL url, String str) throws IOException {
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
    private static long m20451a(java.net.HttpURLConnection r8) {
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
            java.util.regex.Pattern r3 = com.google.android.exoplayer2.upstream.DefaultHttpDataSource.f18264g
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.DefaultHttpDataSource.m20451a(java.net.HttpURLConnection):long");
    }

    /* renamed from: i */
    private void m20441i() throws IOException {
        if (this.f18280w != this.f18278u) {
            byte[] andSet = f18265h.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.f18280w;
                long j2 = this.f18278u;
                if (j != j2) {
                    int read = this.f18276s.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f18280w += read;
                        TransferListener<? super DefaultHttpDataSource> wVar = this.f18273p;
                        if (wVar != null) {
                            wVar.mo20427a((TransferListener<? super DefaultHttpDataSource>) this, read);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    f18265h.set(andSet);
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    private int m20446b(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f18279v;
        if (j != -1) {
            long j2 = j - this.f18281x;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f18276s.read(bArr, i, i2);
        if (read != -1) {
            this.f18281x += read;
            TransferListener<? super DefaultHttpDataSource> wVar = this.f18273p;
            if (wVar != null) {
                wVar.mo20427a((TransferListener<? super DefaultHttpDataSource>) this, read);
            }
            return read;
        } else if (this.f18279v == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    private static void m20450a(HttpURLConnection httpURLConnection, long j) {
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

    /* renamed from: j */
    private void m20440j() {
        HttpURLConnection httpURLConnection = this.f18275r;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e(f18261d, "Unexpected error while disconnecting", e);
            }
            this.f18275r = null;
        }
    }
}
