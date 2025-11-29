package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.base.Predicate;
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
import java.util.zip.GZIPInputStream;

/* loaded from: classes.dex */
public class DefaultHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* renamed from: e */
    public final boolean f19177e;

    /* renamed from: f */
    public final int f19178f;

    /* renamed from: g */
    public final int f19179g;
    @Nullable

    /* renamed from: h */
    public final String f19180h;
    @Nullable

    /* renamed from: i */
    public final HttpDataSource.RequestProperties f19181i;

    /* renamed from: j */
    public final HttpDataSource.RequestProperties f19182j;
    @Nullable

    /* renamed from: k */
    public Predicate<String> f19183k;
    @Nullable

    /* renamed from: l */
    public DataSpec f19184l;
    @Nullable

    /* renamed from: m */
    public HttpURLConnection f19185m;
    @Nullable

    /* renamed from: n */
    public InputStream f19186n;

    /* renamed from: o */
    public boolean f19187o;

    /* renamed from: p */
    public int f19188p;

    /* renamed from: q */
    public long f19189q;

    /* renamed from: r */
    public long f19190r;

    /* loaded from: classes.dex */
    public static final class Factory implements HttpDataSource.Factory {
        @Nullable

        /* renamed from: b */
        public TransferListener f19192b;
        @Nullable

        /* renamed from: c */
        public Predicate<String> f19193c;
        @Nullable

        /* renamed from: d */
        public String f19194d;

        /* renamed from: g */
        public boolean f19197g;

        /* renamed from: a */
        public final HttpDataSource.RequestProperties f19191a = new HttpDataSource.RequestProperties();

        /* renamed from: e */
        public int f19195e = 8000;

        /* renamed from: f */
        public int f19196f = 8000;

        /* renamed from: b */
        public Factory m25953b(int i) {
            this.f19196f = i;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory
        /* renamed from: a */
        public final Factory mo12501a(Map<String, String> map) {
            this.f19191a.m25948a(map);
            return this;
        }

        /* renamed from: a */
        public Factory m25955a(@Nullable String str) {
            this.f19194d = str;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory, com.google.android.exoplayer2.upstream.DataSource.Factory
        public DefaultHttpDataSource createDataSource() {
            DefaultHttpDataSource defaultHttpDataSource = new DefaultHttpDataSource(this.f19194d, this.f19195e, this.f19196f, this.f19197g, this.f19191a, this.f19193c);
            TransferListener transferListener = this.f19192b;
            if (transferListener != null) {
                defaultHttpDataSource.mo25724a(transferListener);
            }
            return defaultHttpDataSource;
        }

        /* renamed from: a */
        public Factory m25957a(int i) {
            this.f19195e = i;
            return this;
        }

        /* renamed from: a */
        public Factory m25954a(boolean z) {
            this.f19197g = z;
            return this;
        }

        /* renamed from: a */
        public Factory m25956a(@Nullable TransferListener transferListener) {
            this.f19192b = transferListener;
            return this;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BaseDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        HttpURLConnection httpURLConnection = this.f19185m;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            InputStream inputStream = this.f19186n;
            if (inputStream != null) {
                long j = -1;
                if (this.f19189q != -1) {
                    j = this.f19189q - this.f19190r;
                }
                m25964a(this.f19185m, j);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    DataSpec dataSpec = this.f19184l;
                    Util.m25335a(dataSpec);
                    throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 3);
                }
            }
        } finally {
            this.f19186n = null;
            m25958f();
            if (this.f19187o) {
                this.f19187o = false;
                m26015e();
            }
        }
    }

    /* renamed from: d */
    public final HttpURLConnection m25959d(DataSpec dataSpec) throws IOException {
        HttpURLConnection a;
        DataSpec dataSpec2 = dataSpec;
        URL url = new URL(dataSpec2.f19106a.toString());
        int i = dataSpec2.f19108c;
        byte[] bArr = dataSpec2.f19109d;
        long j = dataSpec2.f19112g;
        long j2 = dataSpec2.f19113h;
        boolean b = dataSpec2.m26009b(1);
        if (!this.f19177e) {
            return m25962a(url, i, bArr, j, j2, b, true, dataSpec2.f19110e);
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
                a = m25962a(url, i, bArr, j3, j4, b, false, dataSpec2.f19110e);
                int responseCode = a.getResponseCode();
                String headerField = a.getHeaderField("Location");
                if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    a.disconnect();
                    url = m25961a(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    a.disconnect();
                    bArr2 = null;
                    url = m25961a(url, headerField);
                    i = 1;
                }
                i2 = i3;
                bArr = bArr2;
                dataSpec2 = dataSpec;
            } else {
                StringBuilder sb = new StringBuilder(31);
                sb.append("Too many redirects: ");
                sb.append(i3);
                throw new NoRouteToHostException(sb.toString());
            }
        }
        return a;
    }

    /* renamed from: f */
    public final void m25958f() {
        HttpURLConnection httpURLConnection = this.f19185m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m25599a("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f19185m = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f19185m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            return m25960a(bArr, i, i2);
        } catch (IOException e) {
            DataSpec dataSpec = this.f19184l;
            Util.m25335a(dataSpec);
            throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 2);
        }
    }

    @Deprecated
    public DefaultHttpDataSource() {
        this(null, 8000, 8000);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] bArr;
        this.f19184l = dataSpec;
        long j = 0;
        this.f19190r = 0L;
        this.f19189q = 0L;
        m26017b(dataSpec);
        try {
            this.f19185m = m25959d(dataSpec);
            HttpURLConnection httpURLConnection = this.f19185m;
            try {
                this.f19188p = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                int i = this.f19188p;
                long j2 = -1;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    if (this.f19188p == 416) {
                        if (dataSpec.f19112g == HttpUtil.m25946a(httpURLConnection.getHeaderField("Content-Range"))) {
                            this.f19187o = true;
                            m26016c(dataSpec);
                            long j3 = dataSpec.f19113h;
                            if (j3 != -1) {
                                return j3;
                            }
                            return 0L;
                        }
                    }
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    try {
                        bArr = errorStream != null ? Util.m25337a(errorStream) : Util.f19582f;
                    } catch (IOException unused) {
                        bArr = Util.f19582f;
                    }
                    m25958f();
                    HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(this.f19188p, responseMessage, headerFields, dataSpec, bArr);
                    if (this.f19188p == 416) {
                        invalidResponseCodeException.initCause(new DataSourceException(0));
                    }
                    throw invalidResponseCodeException;
                }
                String contentType = httpURLConnection.getContentType();
                Predicate<String> predicate = this.f19183k;
                if (predicate == null || predicate.apply(contentType)) {
                    if (this.f19188p == 200) {
                        long j4 = dataSpec.f19112g;
                        if (j4 != 0) {
                            j = j4;
                        }
                    }
                    boolean a = m25965a(httpURLConnection);
                    if (!a) {
                        long j5 = dataSpec.f19113h;
                        if (j5 != -1) {
                            this.f19189q = j5;
                        } else {
                            long a2 = HttpUtil.m25945a(httpURLConnection.getHeaderField("Content-Length"), httpURLConnection.getHeaderField("Content-Range"));
                            if (a2 != -1) {
                                j2 = a2 - j;
                            }
                            this.f19189q = j2;
                        }
                    } else {
                        this.f19189q = dataSpec.f19113h;
                    }
                    try {
                        this.f19186n = httpURLConnection.getInputStream();
                        if (a) {
                            this.f19186n = new GZIPInputStream(this.f19186n);
                        }
                        this.f19187o = true;
                        m26016c(dataSpec);
                        try {
                            if (m25966a(j)) {
                                return this.f19189q;
                            }
                            throw new DataSourceException(0);
                        } catch (IOException e) {
                            m25958f();
                            throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 1);
                        }
                    } catch (IOException e2) {
                        m25958f();
                        throw new HttpDataSource.HttpDataSourceException(e2, dataSpec, 1);
                    }
                } else {
                    m25958f();
                    throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
                }
            } catch (IOException e3) {
                m25958f();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect", e3, dataSpec, 1);
            }
        } catch (IOException e4) {
            String message = e4.getMessage();
            if (message == null || !Ascii.m19140a(message).matches("cleartext http traffic.*not permitted.*")) {
                throw new HttpDataSource.HttpDataSourceException("Unable to connect", e4, dataSpec, 1);
            }
            throw new HttpDataSource.CleartextNotPermittedException(e4, dataSpec);
        }
    }

    @Deprecated
    public DefaultHttpDataSource(@Nullable String str, int i, int i2) {
        this(str, i, i2, false, null);
    }

    @Deprecated
    public DefaultHttpDataSource(@Nullable String str, int i, int i2, boolean z, @Nullable HttpDataSource.RequestProperties requestProperties) {
        this(str, i, i2, z, requestProperties, null);
    }

    public DefaultHttpDataSource(@Nullable String str, int i, int i2, boolean z, @Nullable HttpDataSource.RequestProperties requestProperties, @Nullable Predicate<String> predicate) {
        super(true);
        this.f19180h = str;
        this.f19178f = i;
        this.f19179g = i2;
        this.f19177e = z;
        this.f19181i = requestProperties;
        this.f19183k = predicate;
        this.f19182j = new HttpDataSource.RequestProperties();
    }

    /* renamed from: a */
    public final HttpURLConnection m25962a(URL url, int i, @Nullable byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) throws IOException {
        HttpURLConnection a = m25963a(url);
        a.setConnectTimeout(this.f19178f);
        a.setReadTimeout(this.f19179g);
        HashMap hashMap = new HashMap();
        HttpDataSource.RequestProperties requestProperties = this.f19181i;
        if (requestProperties != null) {
            hashMap.putAll(requestProperties.m25949a());
        }
        hashMap.putAll(this.f19182j.m25949a());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            a.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String a2 = HttpUtil.m25947a(j, j2);
        if (a2 != null) {
            a.setRequestProperty("Range", a2);
        }
        String str = this.f19180h;
        if (str != null) {
            a.setRequestProperty("User-Agent", str);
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
    public HttpURLConnection m25963a(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    /* renamed from: a */
    public static URL m25961a(URL url, @Nullable String str) throws IOException {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if ("https".equals(protocol) || "http".equals(protocol)) {
                return url2;
            }
            String valueOf = String.valueOf(protocol);
            throw new ProtocolException(valueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(valueOf) : new String("Unsupported protocol redirect: "));
        }
        throw new ProtocolException("Null location redirect");
    }

    /* renamed from: a */
    public final boolean m25966a(long j) throws IOException {
        if (j == 0) {
            return true;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int min = (int) Math.min(j, bArr.length);
            InputStream inputStream = this.f19186n;
            Util.m25335a(inputStream);
            int read = inputStream.read(bArr, 0, min);
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            } else if (read == -1) {
                return false;
            } else {
                j -= read;
                m26018a(read);
            }
        }
        return true;
    }

    /* renamed from: a */
    public final int m25960a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f19189q;
        if (j != -1) {
            long j2 = j - this.f19190r;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        InputStream inputStream = this.f19186n;
        Util.m25335a(inputStream);
        int read = inputStream.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        this.f19190r += read;
        m26018a(read);
        return read;
    }

    /* renamed from: a */
    public static void m25964a(@Nullable HttpURLConnection httpURLConnection, long j) {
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

    /* renamed from: a */
    public static boolean m25965a(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }
}
