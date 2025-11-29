package com.hex.wanshiwu.v2.nidongde.fiftygrey.player;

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
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGVideoHeaderUtil;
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

/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.player.FGDefaultHttpDataSource */
/* loaded from: classes2.dex */
public class FGDefaultHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* renamed from: e */
    public static final Pattern f29812e = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: f */
    public final boolean f29813f;

    /* renamed from: g */
    public final int f29814g;

    /* renamed from: h */
    public final int f29815h;
    @Nullable

    /* renamed from: i */
    public final String f29816i;
    @Nullable

    /* renamed from: j */
    public final HttpDataSource.RequestProperties f29817j;

    /* renamed from: k */
    public final HttpDataSource.RequestProperties f29818k;
    @Nullable

    /* renamed from: l */
    public Predicate<String> f29819l;
    @Nullable

    /* renamed from: m */
    public DataSpec f29820m;
    @Nullable

    /* renamed from: n */
    public HttpURLConnection f29821n;
    @Nullable

    /* renamed from: o */
    public InputStream f29822o;

    /* renamed from: p */
    public byte[] f29823p;

    /* renamed from: q */
    public boolean f29824q;

    /* renamed from: r */
    public int f29825r;

    /* renamed from: s */
    public long f29826s;

    /* renamed from: t */
    public long f29827t;

    /* renamed from: u */
    public long f29828u;

    /* renamed from: v */
    public long f29829v;

    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.player.FGDefaultHttpDataSource$Factory */
    /* loaded from: classes2.dex */
    public static final class Factory implements HttpDataSource.Factory {
        @Nullable

        /* renamed from: b */
        public TransferListener f29831b;
        @Nullable

        /* renamed from: c */
        public Predicate<String> f29832c;
        @Nullable

        /* renamed from: d */
        public String f29833d;

        /* renamed from: g */
        public boolean f29836g;

        /* renamed from: a */
        public final HttpDataSource.RequestProperties f29830a = new HttpDataSource.RequestProperties();

        /* renamed from: e */
        public int f29834e = 8000;

        /* renamed from: f */
        public int f29835f = 8000;

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory
        /* renamed from: a */
        public final Factory mo12501a(Map<String, String> map) {
            this.f29830a.m25948a(map);
            return this;
        }

        /* renamed from: a */
        public Factory m13650a(@Nullable String str) {
            this.f29833d = str;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory, com.google.android.exoplayer2.upstream.DataSource.Factory
        public FGDefaultHttpDataSource createDataSource() {
            FGDefaultHttpDataSource fGDefaultHttpDataSource = new FGDefaultHttpDataSource(this.f29833d, this.f29834e, this.f29835f, this.f29836g, this.f29830a, this.f29832c);
            TransferListener transferListener = this.f29831b;
            if (transferListener != null) {
                fGDefaultHttpDataSource.mo25724a(transferListener);
            }
            return fGDefaultHttpDataSource;
        }
    }

    /* renamed from: b */
    public static boolean m13655b(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    @Override // com.google.android.exoplayer2.upstream.BaseDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        HttpURLConnection httpURLConnection = this.f29821n;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            InputStream inputStream = this.f29822o;
            if (inputStream != null) {
                m13660a(this.f29821n, m13653f());
                try {
                    inputStream.close();
                } catch (IOException e) {
                    DataSpec dataSpec = this.f29820m;
                    Util.m25335a(dataSpec);
                    throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 3);
                }
            }
        } finally {
            this.f29822o = null;
            m13652g();
            if (this.f29824q) {
                this.f29824q = false;
                m26015e();
            }
        }
    }

    /* renamed from: d */
    public final HttpURLConnection m13654d(DataSpec dataSpec) throws IOException {
        HttpURLConnection a;
        DataSpec dataSpec2 = dataSpec;
        URL url = new URL(dataSpec2.f19106a.toString());
        int i = dataSpec2.f19108c;
        byte[] bArr = dataSpec2.f19109d;
        long j = dataSpec2.f19112g;
        long j2 = dataSpec2.f19113h;
        boolean b = dataSpec2.m26009b(1);
        if (!this.f29813f) {
            return m13658a(url, i, bArr, j, j2, b, true, dataSpec2.f19110e);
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
                a = m13658a(url, i, bArr, j3, j4, b, false, dataSpec2.f19110e);
                int responseCode = a.getResponseCode();
                String headerField = a.getHeaderField("Location");
                if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    a.disconnect();
                    url = m13657a(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    a.disconnect();
                    bArr2 = null;
                    url = m13657a(url, headerField);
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
    public final long m13653f() {
        long j = this.f29827t;
        return j == -1 ? j : j - this.f29829v;
    }

    /* renamed from: g */
    public final void m13652g() {
        HttpURLConnection httpURLConnection = this.f29821n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m25599a("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f29821n = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f29821n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* renamed from: h */
    public final void m13651h() throws IOException {
        if (this.f29828u != this.f29826s) {
            if (this.f29823p == null) {
                this.f29823p = new byte[4096];
            }
            while (true) {
                long j = this.f29828u;
                long j2 = this.f29826s;
                if (j != j2) {
                    int min = (int) Math.min(j2 - j, this.f29823p.length);
                    InputStream inputStream = this.f29822o;
                    Util.m25335a(inputStream);
                    int read = inputStream.read(this.f29823p, 0, min);
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f29828u += read;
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
            m13651h();
            return m13656a(bArr, i, i2);
        } catch (IOException e) {
            DataSpec dataSpec = this.f29820m;
            Util.m25335a(dataSpec);
            throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 2);
        }
    }

    @Deprecated
    public FGDefaultHttpDataSource() {
        this(null, 8000, 8000);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] bArr;
        this.f29820m = dataSpec;
        long j = 0;
        this.f29829v = 0L;
        this.f29828u = 0L;
        m26017b(dataSpec);
        try {
            this.f29821n = m13654d(dataSpec);
            HttpURLConnection httpURLConnection = this.f29821n;
            try {
                this.f29825r = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                int i = this.f29825r;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    try {
                        bArr = errorStream != null ? Util.m25337a(errorStream) : Util.f19582f;
                    } catch (IOException unused) {
                        bArr = Util.f19582f;
                    }
                    byte[] bArr2 = bArr;
                    m13652g();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(this.f29825r, responseMessage, headerFields, dataSpec, bArr2);
                    if (this.f29825r == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = httpURLConnection.getContentType();
                Predicate<String> predicate = this.f29819l;
                if (predicate == null || predicate.apply(contentType)) {
                    if (this.f29825r == 200) {
                        long j2 = dataSpec.f19112g;
                        if (j2 != 0) {
                            j = j2;
                        }
                    }
                    this.f29826s = j;
                    boolean b = m13655b(httpURLConnection);
                    if (!b) {
                        long j3 = dataSpec.f19113h;
                        long j4 = -1;
                        if (j3 != -1) {
                            this.f29827t = j3;
                        } else {
                            long a = m13661a(httpURLConnection);
                            if (a != -1) {
                                j4 = a - this.f29826s;
                            }
                            this.f29827t = j4;
                        }
                    } else {
                        this.f29827t = dataSpec.f19113h;
                    }
                    try {
                        this.f29822o = httpURLConnection.getInputStream();
                        if (b) {
                            this.f29822o = new GZIPInputStream(this.f29822o);
                        }
                        this.f29824q = true;
                        m26016c(dataSpec);
                        return this.f29827t;
                    } catch (IOException e) {
                        m13652g();
                        throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 1);
                    }
                } else {
                    m13652g();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
                }
            } catch (IOException e2) {
                m13652g();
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
    public FGDefaultHttpDataSource(@Nullable String str, int i, int i2) {
        this(str, i, i2, false, null);
    }

    @Deprecated
    public FGDefaultHttpDataSource(@Nullable String str, int i, int i2, boolean z, @Nullable HttpDataSource.RequestProperties requestProperties) {
        this(str, i, i2, z, requestProperties, null);
    }

    public FGDefaultHttpDataSource(@Nullable String str, int i, int i2, boolean z, @Nullable HttpDataSource.RequestProperties requestProperties, @Nullable Predicate<String> predicate) {
        super(true);
        this.f29816i = str;
        this.f29814g = i;
        this.f29815h = i2;
        this.f29813f = z;
        this.f29817j = requestProperties;
        this.f29819l = predicate;
        this.f29818k = new HttpDataSource.RequestProperties();
    }

    /* renamed from: a */
    public final HttpURLConnection m13658a(URL url, int i, @Nullable byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) throws IOException {
        HttpURLConnection a = m13659a(url);
        a.setConnectTimeout(this.f29814g);
        a.setReadTimeout(this.f29815h);
        HashMap hashMap = new HashMap();
        HttpDataSource.RequestProperties requestProperties = this.f29817j;
        if (requestProperties != null) {
            hashMap.putAll(requestProperties.m25949a());
        }
        hashMap.putAll(this.f29818k.m25949a());
        hashMap.putAll(map);
        hashMap.put("X-JSL-API-AUTH", FGVideoHeaderUtil.m13549b(url.toString()));
        hashMap.put("Referer", AppConst.FGConfig.f28781h);
        hashMap.put("User-Agent", "dd");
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
        String str2 = this.f29816i;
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
    public HttpURLConnection m13659a(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    /* renamed from: a */
    public static URL m13657a(URL url, @Nullable String str) throws IOException {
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
    public static long m13661a(java.net.HttpURLConnection r10) {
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
            java.util.regex.Pattern r1 = com.hex.wanshiwu.p345v2.nidongde.fiftygrey.player.FGDefaultHttpDataSource.f29812e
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
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.fiftygrey.player.FGDefaultHttpDataSource.m13661a(java.net.HttpURLConnection):long");
    }

    /* renamed from: a */
    public final int m13656a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f29827t;
        if (j != -1) {
            long j2 = j - this.f29829v;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        InputStream inputStream = this.f29822o;
        Util.m25335a(inputStream);
        int read = inputStream.read(bArr, i, i2);
        if (read != -1) {
            this.f29829v += read;
            m26018a(read);
            return read;
        } else if (this.f29827t == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: a */
    public static void m13660a(@Nullable HttpURLConnection httpURLConnection, long j) {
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
