package e.c.a.k;

import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.blmvl.blvl.bean.AppConfig;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.qcloud.core.util.IOUtils;
import e.f.a.d.e;
import e.f.a.d.t;
import e.j.a.a.v0.l;
import e.j.a.a.v0.q;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.x;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* compiled from: CustomHttpDataSource.java */
/* loaded from: classes.dex */
public class k extends q {
    public static final Pattern K = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final AtomicReference<byte[]> L = new AtomicReference<>();
    @Nullable
    public final HttpDataSource.c A;
    public final HttpDataSource.c B;
    @Nullable
    public l C;
    @Nullable
    public HttpURLConnection D;
    @Nullable
    public InputStream E;
    public boolean F;
    public long G;
    public long H;
    public long I;
    public long J;
    public final boolean v;
    public final int w;
    public final int x;
    public final String y;
    @Nullable
    public final x<String> z;

    public k(String str, @Nullable x<String> xVar) {
        this(str, xVar, 8000, 8000);
    }

    private HttpURLConnection d(l lVar) throws IOException {
        HttpURLConnection a2;
        URL url = new URL(lVar.f10750a.toString());
        int i2 = lVar.f10751b;
        byte[] bArr = lVar.f10752c;
        long j = lVar.f10754e;
        long j2 = lVar.f10755f;
        boolean a3 = lVar.a(1);
        if (!this.v) {
            return a(url, i2, bArr, j, j2, a3, true);
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i3 <= 20) {
                a2 = a(url, i2, bArr, j, j2, a3, false);
                int responseCode = a2.getResponseCode();
                String headerField = a2.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                if ((i2 == 1 || i2 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    a2.disconnect();
                    url = a(url, headerField);
                } else if (i2 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    a2.disconnect();
                    bArr = null;
                    url = a(url, headerField);
                    i2 = 1;
                }
                i3 = i4;
                j2 = j2;
            } else {
                throw new NoRouteToHostException("Too many redirects: " + i4);
            }
        }
        return a2;
    }

    private void e() {
        HttpURLConnection httpURLConnection = this.D;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                o.a("DefaultHttpDataSource", "Unexpected error while disconnecting", e2);
            }
            this.D = null;
        }
    }

    private void f() throws IOException {
        if (this.I != this.G) {
            byte[] andSet = L.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.I;
                long j2 = this.G;
                if (j != j2) {
                    int read = this.E.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.I += read;
                        a(read);
                    } else {
                        throw new EOFException();
                    }
                } else {
                    L.set(andSet);
                    return;
                }
            }
        }
    }

    @Override // e.j.a.a.v0.q, e.j.a.a.v0.f, e.j.a.a.v0.j
    public Map<String, List<String>> a() {
        HttpURLConnection httpURLConnection = this.D;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // e.j.a.a.v0.q, e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        HttpURLConnection httpURLConnection = this.D;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // e.j.a.a.v0.q, e.j.a.a.v0.j
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            if (this.E != null) {
                a(this.D, d());
                try {
                    this.E.close();
                } catch (IOException e2) {
                    throw new HttpDataSource.HttpDataSourceException(e2, this.C, 3);
                }
            }
        } finally {
            this.E = null;
            e();
            if (this.F) {
                this.F = false;
                c();
            }
        }
    }

    @Override // e.j.a.a.v0.q, e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws HttpDataSource.HttpDataSourceException {
        try {
            f();
            return a(bArr, i2, i3);
        } catch (IOException e2) {
            throw new HttpDataSource.HttpDataSourceException(e2, this.C, 2);
        }
    }

    public k(String str, @Nullable x<String> xVar, int i2, int i3) {
        this(str, xVar, i2, i3, false, null);
    }

    @Override // e.j.a.a.v0.q, e.j.a.a.v0.j
    public long a(l lVar) throws HttpDataSource.HttpDataSourceException {
        this.C = lVar;
        long j = 0;
        this.J = 0L;
        this.I = 0L;
        b(lVar);
        t.a("---->getPath()---->" + lVar.f10750a);
        try {
            this.D = d(lVar);
            try {
                int responseCode = this.D.getResponseCode();
                String responseMessage = this.D.getResponseMessage();
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = this.D.getHeaderFields();
                    e();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(responseCode, responseMessage, headerFields, lVar);
                    if (responseCode == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = this.D.getContentType();
                x<String> xVar = this.z;
                if (xVar == null || xVar.a(contentType)) {
                    if (responseCode == 200) {
                        long j2 = lVar.f10754e;
                        if (j2 != 0) {
                            j = j2;
                        }
                    }
                    this.G = j;
                    if (!lVar.a(1)) {
                        long j3 = lVar.f10755f;
                        long j4 = -1;
                        if (j3 != -1) {
                            this.H = j3;
                        } else {
                            long a2 = a(this.D);
                            if (a2 != -1) {
                                j4 = a2 - this.G;
                            }
                            this.H = j4;
                        }
                    } else {
                        this.H = lVar.f10755f;
                    }
                    try {
                        t.a("-------open--url--path---->" + lVar.f10750a);
                        if (lVar.f10750a == null || TextUtils.isEmpty(lVar.f10750a.toString()) || !lVar.f10750a.toString().toLowerCase().contains(".m3u8")) {
                            this.E = this.D.getInputStream();
                        } else {
                            InputStream inputStream = this.D.getInputStream();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int read = inputStream.read(bArr);
                                if (read <= -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, read);
                            }
                            byteArrayOutputStream.flush();
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                            StringWriter stringWriter = new StringWriter();
                            IOUtils.copy(byteArrayInputStream, stringWriter, StandardCharsets.UTF_8.name());
                            String dekey = AppConfig.getInstance().getConfig().getPlayer_cfg().getDekey();
                            if (TextUtils.isEmpty(dekey) || stringWriter.toString().startsWith("#EXTM3U")) {
                                this.E = byteArrayInputStream2;
                            } else {
                                String a3 = e.a(dekey, stringWriter.toString());
                                this.E = new ByteArrayInputStream(a3.getBytes());
                                this.H = a3.getBytes().length;
                            }
                        }
                        this.F = true;
                        c(lVar);
                        return this.H;
                    } catch (IOException e2) {
                        e();
                        throw new HttpDataSource.HttpDataSourceException(e2, lVar, 1);
                    }
                } else {
                    e();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, lVar);
                }
            } catch (IOException e3) {
                e();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + lVar.f10750a.toString(), e3, lVar, 1);
            }
        } catch (IOException e4) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + lVar.f10750a.toString(), e4, lVar, 1);
        }
    }

    public k(String str, @Nullable x<String> xVar, int i2, int i3, boolean z, @Nullable HttpDataSource.c cVar) {
        super(str, xVar, i2, i3, z, cVar);
        e.j.a.a.w0.e.a(str);
        this.y = str;
        this.z = xVar;
        this.B = new HttpDataSource.c();
        this.w = i2;
        this.x = i3;
        this.v = z;
        this.A = cVar;
    }

    private HttpURLConnection a(URL url, int i2, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        URL url2 = (!url.toString().endsWith(".ts") || !d0.b().a()) ? url : new URL(d0.b().a(url.toString()));
        HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection();
        httpURLConnection.setConnectTimeout(this.w);
        httpURLConnection.setReadTimeout(this.x);
        HttpDataSource.c cVar = this.A;
        if (cVar != null) {
            for (Map.Entry<String, String> entry : cVar.a().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.B.a().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty("Range", str);
        }
        httpURLConnection.setRequestProperty("User-Agent", this.y);
        if (!z) {
            httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        }
        t.a("url---->" + url2.toString());
        if (url2.toString().endsWith(".ts") || url2.toString().startsWith("http://") || url2.toString().startsWith("https://")) {
            String b2 = f0.b(url2.toString());
            t.a("auth---添加头部信息:-->" + b2);
            httpURLConnection.setRequestProperty("X-JSL-API-AUTH", n.a(b2));
            httpURLConnection.setRequestProperty("Referer", n.a(AppConfig.getInstance().getConfig().getPlayer_cfg().getRefer()));
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(l.b(i2));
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

    public static URL a(URL url, String str) throws IOException {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long a(java.net.HttpURLConnection r10) {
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
            e.j.a.a.w0.o.b(r3, r1)
        L_0x002c:
            r4 = -1
        L_0x002e:
            java.lang.String r1 = "Content-Range"
            java.lang.String r10 = r10.getHeaderField(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 != 0) goto L_0x00a4
            java.util.regex.Pattern r1 = e.c.a.k.k.K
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
            e.j.a.a.w0.o.d(r3, r0)     // Catch: NumberFormatException -> 0x008d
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
            e.j.a.a.w0.o.b(r3, r10)
        L_0x00a4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: e.c.a.k.k.a(java.net.HttpURLConnection):long");
    }

    private int a(byte[] bArr, int i2, int i3) throws IOException {
        if (i3 == 0) {
            return 0;
        }
        long j = this.H;
        if (j != -1) {
            long j2 = j - this.J;
            if (j2 == 0) {
                return -1;
            }
            i3 = (int) Math.min(i3, j2);
        }
        int read = this.E.read(bArr, i2, i3);
        if (read != -1) {
            this.J += read;
            a(read);
            return read;
        } else if (this.H == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    public static void a(HttpURLConnection httpURLConnection, long j) {
        int i2 = i0.f10860a;
        if (i2 == 19 || i2 == 20) {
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
