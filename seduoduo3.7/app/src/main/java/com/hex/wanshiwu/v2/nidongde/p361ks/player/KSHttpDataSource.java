package com.hex.wanshiwu.v2.nidongde.p361ks.player;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.upstream.BaseDataSource;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.base.Predicate;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSHeaderUtil;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.player.KSHttpDataSource */
/* loaded from: classes2.dex */
public class KSHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* renamed from: e */
    public static final Pattern f30315e = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: f */
    public final boolean f30316f;

    /* renamed from: g */
    public final int f30317g;

    /* renamed from: h */
    public final int f30318h;
    @Nullable

    /* renamed from: i */
    public final String f30319i;
    @Nullable

    /* renamed from: j */
    public final HttpDataSource.RequestProperties f30320j;

    /* renamed from: k */
    public final HttpDataSource.RequestProperties f30321k;
    @Nullable

    /* renamed from: l */
    public Predicate<String> f30322l;
    @Nullable

    /* renamed from: m */
    public DataSpec f30323m;
    @Nullable

    /* renamed from: n */
    public HttpURLConnection f30324n;
    @Nullable

    /* renamed from: o */
    public InputStream f30325o;

    /* renamed from: p */
    public byte[] f30326p;

    /* renamed from: q */
    public boolean f30327q;

    /* renamed from: r */
    public int f30328r;

    /* renamed from: s */
    public long f30329s;

    /* renamed from: t */
    public long f30330t;

    /* renamed from: u */
    public long f30331u;

    /* renamed from: v */
    public long f30332v;

    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.player.KSHttpDataSource$Factory */
    /* loaded from: classes2.dex */
    public static final class Factory implements HttpDataSource.Factory {
        @Nullable

        /* renamed from: b */
        public TransferListener f30334b;
        @Nullable

        /* renamed from: c */
        public Predicate<String> f30335c;
        @Nullable

        /* renamed from: d */
        public String f30336d;

        /* renamed from: g */
        public boolean f30339g;

        /* renamed from: a */
        public final HttpDataSource.RequestProperties f30333a = new HttpDataSource.RequestProperties();

        /* renamed from: e */
        public int f30337e = 8000;

        /* renamed from: f */
        public int f30338f = 8000;

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory
        /* renamed from: a */
        public final Factory mo12501a(Map<String, String> map) {
            this.f30333a.m25948a(map);
            return this;
        }

        /* renamed from: a */
        public Factory m12859a(@Nullable String str) {
            this.f30336d = str;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory, com.google.android.exoplayer2.upstream.DataSource.Factory
        public KSHttpDataSource createDataSource() {
            KSHttpDataSource kSHttpDataSource = new KSHttpDataSource(this.f30336d, this.f30337e, this.f30338f, this.f30339g, this.f30333a, this.f30335c);
            TransferListener transferListener = this.f30334b;
            if (transferListener != null) {
                kSHttpDataSource.mo25724a(transferListener);
            }
            return kSHttpDataSource;
        }
    }

    /* renamed from: b */
    public static boolean m12864b(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    @Override // com.google.android.exoplayer2.upstream.BaseDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        HttpURLConnection httpURLConnection = this.f30324n;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            InputStream inputStream = this.f30325o;
            if (inputStream != null) {
                m12869a(this.f30324n, m12862f());
                try {
                    inputStream.close();
                } catch (IOException e) {
                    DataSpec dataSpec = this.f30323m;
                    Util.m25335a(dataSpec);
                    throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 3);
                }
            }
        } finally {
            this.f30325o = null;
            m12861g();
            if (this.f30327q) {
                this.f30327q = false;
                m26015e();
            }
        }
    }

    /* renamed from: d */
    public final HttpURLConnection m12863d(DataSpec dataSpec) throws IOException {
        HttpURLConnection a;
        DataSpec dataSpec2 = dataSpec;
        URL url = new URL(dataSpec2.f19106a.toString());
        int i = dataSpec2.f19108c;
        byte[] bArr = dataSpec2.f19109d;
        long j = dataSpec2.f19112g;
        long j2 = dataSpec2.f19113h;
        boolean b = dataSpec2.m26009b(1);
        if (!this.f30316f) {
            return m12867a(url, i, bArr, j, j2, b, true, dataSpec2.f19110e);
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i2 <= 20) {
                long j3 = j;
                byte[] bArr2 = bArr;
                long j4 = j2;
                j2 = j2;
                j = j;
                a = m12867a(url, i, bArr, j3, j4, b, false, dataSpec2.f19110e);
                int responseCode = a.getResponseCode();
                String headerField = a.getHeaderField("Location");
                if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    a.disconnect();
                    url = m12866a(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    a.disconnect();
                    bArr2 = null;
                    url = m12866a(url, headerField);
                    i = 1;
                }
                i2 = i3;
                bArr = bArr2;
                dataSpec2 = dataSpec;
            } else {
                throw new NoRouteToHostException("Too many redirects: " + i3);
            }
        }
        return a;
    }

    /* renamed from: f */
    public final long m12862f() {
        long j = this.f30330t;
        return j == -1 ? j : j - this.f30332v;
    }

    /* renamed from: g */
    public final void m12861g() {
        HttpURLConnection httpURLConnection = this.f30324n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m25599a("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f30324n = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f30324n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* renamed from: h */
    public final void m12860h() throws IOException {
        if (this.f30331u != this.f30329s) {
            if (this.f30326p == null) {
                this.f30326p = new byte[4096];
            }
            while (true) {
                long j = this.f30331u;
                long j2 = this.f30329s;
                if (j != j2) {
                    int min = (int) Math.min(j2 - j, this.f30326p.length);
                    InputStream inputStream = this.f30325o;
                    Util.m25335a(inputStream);
                    int read = inputStream.read(this.f30326p, 0, min);
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f30331u += read;
                        m26018a(read);
                    } else {
                        throw new EOFException();
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            m12860h();
            return m12865a(bArr, i, i2);
        } catch (IOException e) {
            DataSpec dataSpec = this.f30323m;
            Util.m25335a(dataSpec);
            throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 2);
        }
    }

    @Deprecated
    public KSHttpDataSource() {
        this(null, 8000, 8000);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] bArr;
        this.f30323m = dataSpec;
        long j = 0;
        this.f30332v = 0L;
        this.f30331u = 0L;
        m26017b(dataSpec);
        try {
            this.f30324n = m12863d(dataSpec);
            HttpURLConnection httpURLConnection = this.f30324n;
            try {
                this.f30328r = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                int i = this.f30328r;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    try {
                        bArr = errorStream != null ? Util.m25337a(errorStream) : Util.f19582f;
                    } catch (IOException unused) {
                        bArr = Util.f19582f;
                    }
                    byte[] bArr2 = bArr;
                    m12861g();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(this.f30328r, responseMessage, headerFields, dataSpec, bArr2);
                    if (this.f30328r == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = httpURLConnection.getContentType();
                Predicate<String> predicate = this.f30322l;
                if (predicate == null || predicate.apply(contentType)) {
                    if (this.f30328r == 200) {
                        long j2 = dataSpec.f19112g;
                        if (j2 != 0) {
                            j = j2;
                        }
                    }
                    this.f30329s = j;
                    boolean b = m12864b(httpURLConnection);
                    if (!b) {
                        long j3 = dataSpec.f19113h;
                        long j4 = -1;
                        if (j3 != -1) {
                            this.f30330t = j3;
                        } else {
                            long a = m12870a(httpURLConnection);
                            if (a != -1) {
                                j4 = a - this.f30329s;
                            }
                            this.f30330t = j4;
                        }
                    } else {
                        this.f30330t = dataSpec.f19113h;
                    }
                    try {
                        this.f30325o = httpURLConnection.getInputStream();
                        if (b) {
                            this.f30325o = new GZIPInputStream(this.f30325o);
                        }
                        this.f30327q = true;
                        m26016c(dataSpec);
                        return this.f30330t;
                    } catch (IOException e) {
                        m12861g();
                        throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 1);
                    }
                } else {
                    m12861g();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
                }
            } catch (IOException e2) {
                m12861g();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect", e2, dataSpec, 1);
            }
        } catch (IOException e3) {
            String message = e3.getMessage();
            if (message == null || !Ascii.m19140a(message).matches("cleartext http traffic.*not permitted.*")) {
                throw new HttpDataSource.HttpDataSourceException("Unable to connect", e3, dataSpec, 1);
            }
            throw new HttpDataSource.CleartextNotPermittedException(e3, dataSpec);
        }
    }

    @Deprecated
    public KSHttpDataSource(@Nullable String str, int i, int i2) {
        this(str, i, i2, false, null);
    }

    public KSHttpDataSource(@Nullable String str, int i, int i2, boolean z, @Nullable HttpDataSource.RequestProperties requestProperties) {
        this(str, i, i2, z, requestProperties, null);
    }

    public KSHttpDataSource(@Nullable String str, int i, int i2, boolean z, @Nullable HttpDataSource.RequestProperties requestProperties, @Nullable Predicate<String> predicate) {
        super(true);
        this.f30319i = str;
        this.f30317g = i;
        this.f30318h = i2;
        this.f30316f = z;
        this.f30320j = requestProperties;
        this.f30322l = predicate;
        this.f30321k = new HttpDataSource.RequestProperties();
    }

    /* renamed from: a */
    public final HttpURLConnection m12867a(URL url, int i, @Nullable byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) throws IOException {
        HttpURLConnection a = m12868a(url);
        a.setConnectTimeout(this.f30317g);
        a.setReadTimeout(this.f30318h);
        HashMap hashMap = new HashMap();
        HttpDataSource.RequestProperties requestProperties = this.f30320j;
        if (requestProperties != null) {
            hashMap.putAll(requestProperties.m25949a());
        }
        hashMap.putAll(this.f30321k.m25949a());
        hashMap.putAll(map);
        hashMap.put("X-JSL-API-AUTH", KSHeaderUtil.m12806b(url.toString()));
        hashMap.put("Referer", AppConst.KSConfig.f28812d);
        for (Map.Entry entry : hashMap.entrySet()) {
            a.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            a.setRequestProperty("Range", str);
        }
        String str2 = this.f30319i;
        if (str2 != null) {
            a.setRequestProperty("User-Agent", str2);
        }
        a.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        a.setInstanceFollowRedirects(z2);
        a.setDoOutput(bArr != null);
        a.setRequestMethod(DataSpec.m26013a(i));
        if (bArr != null) {
            a.setFixedLengthStreamingMode(bArr.length);
            a.connect();
            OutputStream outputStream = a.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            a.connect();
        }
        return a;
    }

    @VisibleForTesting
    /* renamed from: a */
    public HttpURLConnection m12868a(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    /* renamed from: a */
    public static URL m12866a(URL url, @Nullable String str) throws IOException {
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
    public static long m12870a(java.net.HttpURLConnection r10) {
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
            com.google.android.exoplayer2.util.Log.m25596b(r3, r1)
        L2c:
            r4 = -1
        L2e:
            java.lang.String r1 = "Content-Range"
            java.lang.String r10 = r10.getHeaderField(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 != 0) goto Lae
            java.util.regex.Pattern r1 = com.hex.wanshiwu.p345v2.nidongde.p361ks.player.KSHttpDataSource.f30315e
            java.util.regex.Matcher r1 = r1.matcher(r10)
            boolean r6 = r1.find()
            if (r6 == 0) goto Lae
            r6 = 2
            java.lang.String r6 = r1.group(r6)     // Catch: java.lang.NumberFormatException -> L97
            com.google.android.exoplayer2.util.Assertions.m25717a(r6)     // Catch: java.lang.NumberFormatException -> L97
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.NumberFormatException -> L97
            long r6 = java.lang.Long.parseLong(r6)     // Catch: java.lang.NumberFormatException -> L97
            r8 = 1
            java.lang.String r1 = r1.group(r8)     // Catch: java.lang.NumberFormatException -> L97
            com.google.android.exoplayer2.util.Assertions.m25717a(r1)     // Catch: java.lang.NumberFormatException -> L97
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.NumberFormatException -> L97
            long r8 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L97
            long r6 = r6 - r8
            r8 = 1
            long r6 = r6 + r8
            r8 = 0
            int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r1 >= 0) goto L6e
            r4 = r6
            goto Lae
        L6e:
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto Lae
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L97
            r1.<init>()     // Catch: java.lang.NumberFormatException -> L97
            java.lang.String r8 = "Inconsistent headers ["
            r1.append(r8)     // Catch: java.lang.NumberFormatException -> L97
            r1.append(r0)     // Catch: java.lang.NumberFormatException -> L97
            java.lang.String r0 = "] ["
            r1.append(r0)     // Catch: java.lang.NumberFormatException -> L97
            r1.append(r10)     // Catch: java.lang.NumberFormatException -> L97
            r1.append(r2)     // Catch: java.lang.NumberFormatException -> L97
            java.lang.String r0 = r1.toString()     // Catch: java.lang.NumberFormatException -> L97
            com.google.android.exoplayer2.util.Log.m25592d(r3, r0)     // Catch: java.lang.NumberFormatException -> L97
            long r0 = java.lang.Math.max(r4, r6)     // Catch: java.lang.NumberFormatException -> L97
            r4 = r0
            goto Lae
        L97:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unexpected Content-Range ["
            r0.append(r1)
            r0.append(r10)
            r0.append(r2)
            java.lang.String r10 = r0.toString()
            com.google.android.exoplayer2.util.Log.m25596b(r3, r10)
        Lae:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.p361ks.player.KSHttpDataSource.m12870a(java.net.HttpURLConnection):long");
    }

    /* renamed from: a */
    public final int m12865a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f30330t;
        if (j != -1) {
            long j2 = j - this.f30332v;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        InputStream inputStream = this.f30325o;
        Util.m25335a(inputStream);
        int read = inputStream.read(bArr, i, i2);
        if (read != -1) {
            this.f30332v += read;
            m26018a(read);
            return read;
        } else if (this.f30330t == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    public static void m12869a(@Nullable HttpURLConnection httpURLConnection, long j) {
        int i;
        if (httpURLConnection != null && (i = Util.f19577a) >= 19 && i <= 20) {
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
                    Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                    Assertions.m25717a(superclass);
                    Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, new Object[0]);
                }
            } catch (Exception unused) {
            }
        }
    }
}
