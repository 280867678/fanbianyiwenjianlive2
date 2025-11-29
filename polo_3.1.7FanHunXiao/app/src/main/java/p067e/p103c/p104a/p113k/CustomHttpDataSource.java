package p067e.p103c.p104a.p113k;

import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.blmvl.blvl.bean.AppConfig;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.qcloud.core.util.IOUtils;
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
import p067e.p130f.p131a.p135d.Cfb_256crypt;
import p067e.p130f.p131a.p135d.L;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p217v0.DefaultHttpDataSource;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.Predicate;

/* renamed from: e.c.a.k.k */
/* loaded from: classes.dex */
public class CustomHttpDataSource extends DefaultHttpDataSource {

    /* renamed from: K */
    public static final Pattern f13021K = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: L */
    public static final AtomicReference<byte[]> f13022L = new AtomicReference<>();
    @Nullable

    /* renamed from: A */
    public final HttpDataSource.C1508c f13023A;

    /* renamed from: B */
    public final HttpDataSource.C1508c f13024B;
    @Nullable

    /* renamed from: C */
    public DataSpec f13025C;
    @Nullable

    /* renamed from: D */
    public HttpURLConnection f13026D;
    @Nullable

    /* renamed from: E */
    public InputStream f13027E;

    /* renamed from: F */
    public boolean f13028F;

    /* renamed from: G */
    public long f13029G;

    /* renamed from: H */
    public long f13030H;

    /* renamed from: I */
    public long f13031I;

    /* renamed from: J */
    public long f13032J;

    /* renamed from: v */
    public final boolean f13033v;

    /* renamed from: w */
    public final int f13034w;

    /* renamed from: x */
    public final int f13035x;

    /* renamed from: y */
    public final String f13036y;
    @Nullable

    /* renamed from: z */
    public final Predicate<String> f13037z;

    public CustomHttpDataSource(String str, @Nullable Predicate<String> xVar) {
        this(str, xVar, 8000, 8000);
    }

    /* renamed from: d */
    private HttpURLConnection m9477d(DataSpec lVar) throws IOException {
        HttpURLConnection a;
        URL url = new URL(lVar.f16295a.toString());
        int i = lVar.f16296b;
        byte[] bArr = lVar.f16297c;
        long j = lVar.f16299e;
        long j2 = lVar.f16300f;
        boolean a2 = lVar.m6461a(1);
        if (!this.f13033v) {
            return m9480a(url, i, bArr, j, j2, a2, true);
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i2 <= 20) {
                a = m9480a(url, i, bArr, j, j2, a2, false);
                int responseCode = a.getResponseCode();
                String headerField = a.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    a.disconnect();
                    url = m9479a(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    a.disconnect();
                    bArr = null;
                    url = m9479a(url, headerField);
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

    /* renamed from: e */
    private void m9476e() {
        HttpURLConnection httpURLConnection = this.f13026D;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                C4646o.m6187a("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f13026D = null;
        }
    }

    /* renamed from: f */
    private void m9475f() throws IOException {
        if (this.f13031I != this.f13029G) {
            byte[] andSet = f13022L.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.f13031I;
                long j2 = this.f13029G;
                if (j != j2) {
                    int read = this.f13027E.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f13031I += read;
                        m6471a(read);
                    } else {
                        throw new EOFException();
                    }
                } else {
                    f13022L.set(andSet);
                    return;
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.DefaultHttpDataSource, p067e.p170j.p171a.p172a.p217v0.BaseDataSource, p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public Map<String, List<String>> mo6400a() {
        HttpURLConnection httpURLConnection = this.f13026D;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.DefaultHttpDataSource, p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        HttpURLConnection httpURLConnection = this.f13026D;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.DefaultHttpDataSource, p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            if (this.f13027E != null) {
                m9481a(this.f13026D, m6422d());
                try {
                    this.f13027E.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, this.f13025C, 3);
                }
            }
        } finally {
            this.f13027E = null;
            m9476e();
            if (this.f13028F) {
                this.f13028F = false;
                m6469c();
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.DefaultHttpDataSource, p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            m9475f();
            return m9478a(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.f13025C, 2);
        }
    }

    public CustomHttpDataSource(String str, @Nullable Predicate<String> xVar, int i, int i2) {
        this(str, xVar, i, i2, false, null);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.DefaultHttpDataSource, p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws HttpDataSource.HttpDataSourceException {
        this.f13025C = lVar;
        long j = 0;
        this.f13032J = 0L;
        this.f13031I = 0L;
        m6470b(lVar);
        L.m9079a("---->getPath()---->" + lVar.f16295a);
        try {
            this.f13026D = m9477d(lVar);
            try {
                int responseCode = this.f13026D.getResponseCode();
                String responseMessage = this.f13026D.getResponseMessage();
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = this.f13026D.getHeaderFields();
                    m9476e();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(responseCode, responseMessage, headerFields, lVar);
                    if (responseCode == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = this.f13026D.getContentType();
                Predicate<String> xVar = this.f13037z;
                if (xVar == null || xVar.mo6080a(contentType)) {
                    if (responseCode == 200) {
                        long j2 = lVar.f16299e;
                        if (j2 != 0) {
                            j = j2;
                        }
                    }
                    this.f13029G = j;
                    if (!lVar.m6461a(1)) {
                        long j3 = lVar.f16300f;
                        long j4 = -1;
                        if (j3 != -1) {
                            this.f13030H = j3;
                        } else {
                            long a = m9482a(this.f13026D);
                            if (a != -1) {
                                j4 = a - this.f13029G;
                            }
                            this.f13030H = j4;
                        }
                    } else {
                        this.f13030H = lVar.f16300f;
                    }
                    try {
                        L.m9079a("-------open--url--path---->" + lVar.f16295a);
                        if (lVar.f16295a == null || TextUtils.isEmpty(lVar.f16295a.toString()) || !lVar.f16295a.toString().toLowerCase().contains(".m3u8")) {
                            this.f13027E = this.f13026D.getInputStream();
                        } else {
                            InputStream inputStream = this.f13026D.getInputStream();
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
                                this.f13027E = byteArrayInputStream2;
                            } else {
                                String a2 = Cfb_256crypt.m9209a(dekey, stringWriter.toString());
                                this.f13027E = new ByteArrayInputStream(a2.getBytes());
                                this.f13030H = a2.getBytes().length;
                            }
                        }
                        this.f13028F = true;
                        m6468c(lVar);
                        return this.f13030H;
                    } catch (IOException e) {
                        m9476e();
                        throw new HttpDataSource.HttpDataSourceException(e, lVar, 1);
                    }
                } else {
                    m9476e();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, lVar);
                }
            } catch (IOException e2) {
                m9476e();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + lVar.f16295a.toString(), e2, lVar, 1);
            }
        } catch (IOException e3) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + lVar.f16295a.toString(), e3, lVar, 1);
        }
    }

    public CustomHttpDataSource(String str, @Nullable Predicate<String> xVar, int i, int i2, boolean z, @Nullable HttpDataSource.C1508c cVar) {
        super(str, xVar, i, i2, z, cVar);
        Assertions.m6344a(str);
        this.f13036y = str;
        this.f13037z = xVar;
        this.f13024B = new HttpDataSource.C1508c();
        this.f13034w = i;
        this.f13035x = i2;
        this.f13033v = z;
        this.f13023A = cVar;
    }

    /* renamed from: a */
    private HttpURLConnection m9480a(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        URL url2 = (!url.toString().endsWith(".ts") || !TsAuthManager.m9509b().m9511a()) ? url : new URL(TsAuthManager.m9509b().m9510a(url.toString()));
        HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection();
        httpURLConnection.setConnectTimeout(this.f13034w);
        httpURLConnection.setReadTimeout(this.f13035x);
        HttpDataSource.C1508c cVar = this.f13023A;
        if (cVar != null) {
            for (Map.Entry<String, String> entry : cVar.m18899a().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.f13024B.m18899a().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty("Range", str);
        }
        httpURLConnection.setRequestProperty("User-Agent", this.f13036y);
        if (!z) {
            httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        }
        L.m9079a("url---->" + url2.toString());
        if (url2.toString().endsWith(".ts") || url2.toString().startsWith("http://") || url2.toString().startsWith("https://")) {
            String b = Utils.m9500b(url2.toString());
            L.m9079a("auth---添加头部信息:-->" + b);
            httpURLConnection.setRequestProperty("X-JSL-API-AUTH", CustomWordUtil.m9462a(b));
            httpURLConnection.setRequestProperty("Referer", CustomWordUtil.m9462a(AppConfig.getInstance().getConfig().getPlayer_cfg().getRefer()));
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
    public static URL m9479a(URL url, String str) throws IOException {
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
    public static long m9482a(java.net.HttpURLConnection r10) {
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
            java.util.regex.Pattern r1 = p067e.p103c.p104a.p113k.CustomHttpDataSource.f13021K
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p103c.p104a.p113k.CustomHttpDataSource.m9482a(java.net.HttpURLConnection):long");
    }

    /* renamed from: a */
    private int m9478a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f13030H;
        if (j != -1) {
            long j2 = j - this.f13032J;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f13027E.read(bArr, i, i2);
        if (read != -1) {
            this.f13032J += read;
            m6471a(read);
            return read;
        } else if (this.f13030H == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    public static void m9481a(HttpURLConnection httpURLConnection, long j) {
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
