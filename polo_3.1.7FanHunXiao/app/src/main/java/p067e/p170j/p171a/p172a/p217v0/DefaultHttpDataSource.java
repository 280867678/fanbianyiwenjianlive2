package p067e.p170j.p171a.p172a.p217v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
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
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.Predicate;

/* renamed from: e.j.a.a.v0.q */
/* loaded from: classes.dex */
public class DefaultHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* renamed from: t */
    public static final Pattern f16344t = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: u */
    public static final AtomicReference<byte[]> f16345u = new AtomicReference<>();

    /* renamed from: e */
    public final boolean f16346e;

    /* renamed from: f */
    public final int f16347f;

    /* renamed from: g */
    public final int f16348g;

    /* renamed from: h */
    public final String f16349h;
    @Nullable

    /* renamed from: i */
    public final Predicate<String> f16350i;
    @Nullable

    /* renamed from: j */
    public final HttpDataSource.C1508c f16351j;

    /* renamed from: k */
    public final HttpDataSource.C1508c f16352k = new HttpDataSource.C1508c();
    @Nullable

    /* renamed from: l */
    public DataSpec f16353l;
    @Nullable

    /* renamed from: m */
    public HttpURLConnection f16354m;
    @Nullable

    /* renamed from: n */
    public InputStream f16355n;

    /* renamed from: o */
    public boolean f16356o;

    /* renamed from: p */
    public long f16357p;

    /* renamed from: q */
    public long f16358q;

    /* renamed from: r */
    public long f16359r;

    /* renamed from: s */
    public long f16360s;

    public DefaultHttpDataSource(String str, @Nullable Predicate<String> xVar, int i, int i2, boolean z, @Nullable HttpDataSource.C1508c cVar) {
        super(true);
        Assertions.m6344a(str);
        this.f16349h = str;
        this.f16350i = xVar;
        this.f16347f = i;
        this.f16348g = i2;
        this.f16346e = z;
        this.f16351j = cVar;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.BaseDataSource, p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public Map<String, List<String>> mo6400a() {
        HttpURLConnection httpURLConnection = this.f16354m;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        HttpURLConnection httpURLConnection = this.f16354m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            if (this.f16355n != null) {
                m6426a(this.f16354m, m6422d());
                try {
                    this.f16355n.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, this.f16353l, 3);
                }
            }
        } finally {
            this.f16355n = null;
            m6420e();
            if (this.f16356o) {
                this.f16356o = false;
                m6469c();
            }
        }
    }

    /* renamed from: d */
    public final long m6422d() {
        long j = this.f16358q;
        return j == -1 ? j : j - this.f16360s;
    }

    /* renamed from: e */
    public final void m6420e() {
        HttpURLConnection httpURLConnection = this.f16354m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                C4646o.m6187a("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f16354m = null;
        }
    }

    /* renamed from: f */
    public final void m6419f() throws IOException {
        if (this.f16359r != this.f16357p) {
            byte[] andSet = f16345u.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.f16359r;
                long j2 = this.f16357p;
                if (j != j2) {
                    int read = this.f16355n.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f16359r += read;
                        m6471a(read);
                    } else {
                        throw new EOFException();
                    }
                } else {
                    f16345u.set(andSet);
                    return;
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            m6419f();
            return m6423a(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.f16353l, 2);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws HttpDataSource.HttpDataSourceException {
        this.f16353l = lVar;
        long j = 0;
        this.f16360s = 0L;
        this.f16359r = 0L;
        m6470b(lVar);
        try {
            this.f16354m = m6421d(lVar);
            try {
                int responseCode = this.f16354m.getResponseCode();
                String responseMessage = this.f16354m.getResponseMessage();
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = this.f16354m.getHeaderFields();
                    m6420e();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(responseCode, responseMessage, headerFields, lVar);
                    if (responseCode == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = this.f16354m.getContentType();
                Predicate<String> xVar = this.f16350i;
                if (xVar == null || xVar.mo6080a(contentType)) {
                    if (responseCode == 200) {
                        long j2 = lVar.f16299e;
                        if (j2 != 0) {
                            j = j2;
                        }
                    }
                    this.f16357p = j;
                    if (!lVar.m6461a(1)) {
                        long j3 = lVar.f16300f;
                        long j4 = -1;
                        if (j3 != -1) {
                            this.f16358q = j3;
                        } else {
                            long a = m6427a(this.f16354m);
                            if (a != -1) {
                                j4 = a - this.f16357p;
                            }
                            this.f16358q = j4;
                        }
                    } else {
                        this.f16358q = lVar.f16300f;
                    }
                    try {
                        this.f16355n = this.f16354m.getInputStream();
                        this.f16356o = true;
                        m6468c(lVar);
                        return this.f16358q;
                    } catch (IOException e) {
                        m6420e();
                        throw new HttpDataSource.HttpDataSourceException(e, lVar, 1);
                    }
                } else {
                    m6420e();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, lVar);
                }
            } catch (IOException e2) {
                m6420e();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + lVar.f16295a.toString(), e2, lVar, 1);
            }
        } catch (IOException e3) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + lVar.f16295a.toString(), e3, lVar, 1);
        }
    }

    /* renamed from: d */
    public final HttpURLConnection m6421d(DataSpec lVar) throws IOException {
        HttpURLConnection a;
        URL url = new URL(lVar.f16295a.toString());
        int i = lVar.f16296b;
        byte[] bArr = lVar.f16297c;
        long j = lVar.f16299e;
        long j2 = lVar.f16300f;
        boolean a2 = lVar.m6461a(1);
        if (!this.f16346e) {
            return m6425a(url, i, bArr, j, j2, a2, true);
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i2 <= 20) {
                a = m6425a(url, i, bArr, j, j2, a2, false);
                int responseCode = a.getResponseCode();
                String headerField = a.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    a.disconnect();
                    url = m6424a(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    a.disconnect();
                    bArr = null;
                    url = m6424a(url, headerField);
                    i = 1;
                }
                i2 = i3;
                j2 = j2;
            } else {
                throw new NoRouteToHostException("Too many redirects: " + i3);
            }
        }
        return a;
    }

    /* renamed from: a */
    public final HttpURLConnection m6425a(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f16347f);
        httpURLConnection.setReadTimeout(this.f16348g);
        HttpDataSource.C1508c cVar = this.f16351j;
        if (cVar != null) {
            for (Map.Entry<String, String> entry : cVar.m18899a().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.f16352k.m18899a().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty("Range", str);
        }
        httpURLConnection.setRequestProperty("User-Agent", this.f16349h);
        if (!z) {
            httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(DataSpec.m6458b(i));
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    /* renamed from: a */
    public static URL m6424a(URL url, String str) throws IOException {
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
    public static long m6427a(java.net.HttpURLConnection r10) {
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
            p067e.p170j.p171a.p172a.p219w0.C4646o.m6185b(r3, r1)
        L_0x002c:
            r4 = -1
        L_0x002e:
            java.lang.String r1 = "Content-Range"
            java.lang.String r10 = r10.getHeaderField(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 != 0) goto L_0x00a4
            java.util.regex.Pattern r1 = p067e.p170j.p171a.p172a.p217v0.DefaultHttpDataSource.f16344t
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
            p067e.p170j.p171a.p172a.p219w0.C4646o.m6182d(r3, r0)     // Catch: NumberFormatException -> 0x008d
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
            p067e.p170j.p171a.p172a.p219w0.C4646o.m6185b(r3, r10)
        L_0x00a4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p217v0.DefaultHttpDataSource.m6427a(java.net.HttpURLConnection):long");
    }

    /* renamed from: a */
    public final int m6423a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f16358q;
        if (j != -1) {
            long j2 = j - this.f16360s;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f16355n.read(bArr, i, i2);
        if (read != -1) {
            this.f16360s += read;
            m6471a(read);
            return read;
        } else if (this.f16358q == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    public static void m6426a(HttpURLConnection httpURLConnection, long j) {
        int i = C4643i0.f16423a;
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
}
