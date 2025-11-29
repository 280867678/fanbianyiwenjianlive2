package com.danikula.videocache;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.danikula.videocache.headers.EmptyHeadersInjector;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import com.danikula.videocache.sourcestorage.SourceInfoStorageFactory;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public class HttpUrlSource implements Source {

    /* renamed from: a */
    public final SourceInfoStorage f12582a;

    /* renamed from: b */
    public final HeaderInjector f12583b;

    /* renamed from: c */
    public final HostnameVerifier f12584c;

    /* renamed from: d */
    public final TrustManager[] f12585d;

    /* renamed from: e */
    public SourceInfo f12586e;

    /* renamed from: f */
    public HttpURLConnection f12587f;

    /* renamed from: g */
    public InputStream f12588g;

    public HttpUrlSource(String str, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, SourceInfoStorageFactory.m31659a(), hostnameVerifier, trustManagerArr);
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public void mo31687a(long j) throws ProxyCacheException {
        try {
            this.f12587f = m31728a(j, -1);
            String contentType = this.f12587f.getContentType();
            this.f12588g = new BufferedInputStream(this.f12587f.getInputStream(), 8192);
            this.f12586e = new SourceInfo(this.f12586e.f12604a, m31726a(this.f12587f, j, this.f12587f.getResponseCode()), contentType);
            this.f12582a.mo31660a(this.f12586e.f12604a, this.f12586e);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.f12586e.f12604a + " with offset " + j, e);
        }
    }

    /* renamed from: b */
    public synchronized String m31724b() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.f12586e.f12606c)) {
            m31729a();
        }
        return this.f12586e.f12606c;
    }

    /* renamed from: c */
    public String m31723c() {
        return this.f12586e.f12604a;
    }

    @Override // com.danikula.videocache.Source
    public void close() throws ProxyCacheException {
        Throwable e;
        HttpURLConnection httpURLConnection = this.f12587f;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e2) {
                HttpProxyCacheDebuger.m31774a("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e4) {
                e = e4;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    @Override // com.danikula.videocache.Source
    public synchronized long length() throws ProxyCacheException {
        if (this.f12586e.f12605b == -2147483648L) {
            m31729a();
        }
        return this.f12586e.f12605b;
    }

    @Override // com.danikula.videocache.Source
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.f12588g;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                throw new InterruptedProxyCacheException("Reading source " + this.f12586e.f12604a + " is interrupted", e);
            } catch (IOException e2) {
                throw new ProxyCacheException("Error reading data from " + this.f12586e.f12604a, e2);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.f12586e.f12604a + ": connection is absent!");
        }
    }

    @NonNull
    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f12586e + "}";
    }

    public HttpUrlSource(String str, SourceInfoStorage sourceInfoStorage, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this(str, sourceInfoStorage, new EmptyHeadersInjector(), hostnameVerifier, trustManagerArr);
    }

    public HttpUrlSource(String str, SourceInfoStorage sourceInfoStorage, HeaderInjector headerInjector, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        Preconditions.m31714a(sourceInfoStorage);
        this.f12582a = sourceInfoStorage;
        Preconditions.m31714a(headerInjector);
        this.f12583b = headerInjector;
        this.f12584c = hostnameVerifier;
        this.f12585d = trustManagerArr;
        SourceInfo a = sourceInfoStorage.mo31661a(str);
        this.f12586e = a == null ? new SourceInfo(str, -2147483648L, ProxyCacheUtils.m31688d(str)) : a;
    }

    /* renamed from: a */
    public final long m31726a(HttpURLConnection httpURLConnection, long j, int i) throws IOException {
        long a = m31727a(httpURLConnection);
        return i == 200 ? a : i == 206 ? a + j : this.f12586e.f12605b;
    }

    /* renamed from: a */
    public final long m31727a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    public HttpUrlSource(HttpUrlSource httpUrlSource) {
        this.f12586e = httpUrlSource.f12586e;
        this.f12582a = httpUrlSource.f12582a;
        this.f12583b = httpUrlSource.f12583b;
        this.f12585d = httpUrlSource.f12585d;
        this.f12584c = httpUrlSource.f12584c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m31729a() throws com.danikula.videocache.ProxyCacheException {
        /*
            r7 = this;
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r7.m31728a(r0, r2)     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L38
            long r1 = r7.m31727a(r0)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            java.lang.String r4 = r0.getContentType()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            java.io.InputStream r3 = r0.getInputStream()     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            com.danikula.videocache.SourceInfo r5 = new com.danikula.videocache.SourceInfo     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            com.danikula.videocache.SourceInfo r6 = r7.f12586e     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            java.lang.String r6 = r6.f12604a     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r5.<init>(r6, r1, r4)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r7.f12586e = r5     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            com.danikula.videocache.sourcestorage.SourceInfoStorage r1 = r7.f12582a     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            com.danikula.videocache.SourceInfo r2 = r7.f12586e     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            java.lang.String r2 = r2.f12604a     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            com.danikula.videocache.SourceInfo r4 = r7.f12586e     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            r1.mo31660a(r2, r4)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L33
            com.danikula.videocache.ProxyCacheUtils.m31694a(r3)
            if (r0 == 0) goto L5a
            goto L57
        L31:
            r1 = move-exception
            goto L5b
        L33:
            r1 = move-exception
            goto L3a
        L35:
            r1 = move-exception
            r0 = r3
            goto L5b
        L38:
            r1 = move-exception
            r0 = r3
        L3a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r2.<init>()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = "Error fetching info from "
            r2.append(r4)     // Catch: java.lang.Throwable -> L31
            com.danikula.videocache.SourceInfo r4 = r7.f12586e     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = r4.f12604a     // Catch: java.lang.Throwable -> L31
            r2.append(r4)     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L31
            com.danikula.videocache.HttpProxyCacheDebuger.m31774a(r2, r1)     // Catch: java.lang.Throwable -> L31
            com.danikula.videocache.ProxyCacheUtils.m31694a(r3)
            if (r0 == 0) goto L5a
        L57:
            r0.disconnect()
        L5a:
            return
        L5b:
            com.danikula.videocache.ProxyCacheUtils.m31694a(r3)
            if (r0 == 0) goto L63
            r0.disconnect()
        L63:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.danikula.videocache.HttpUrlSource.m31729a():void");
    }

    /* renamed from: a */
    public final HttpURLConnection m31728a(long j, int i) throws IOException, ProxyCacheException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str = this.f12586e.f12604a;
        int i2 = 0;
        do {
            if (!str.startsWith("https") || this.f12584c == null || this.f12585d == null) {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f12584c);
                try {
                    SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactory.SSL);
                    sSLContext.init(null, this.f12585d, new SecureRandom());
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f12584c);
                } catch (KeyManagementException | NoSuchAlgorithmException e) {
                    e.printStackTrace();
                }
            }
            m31725a(httpURLConnection, str);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-");
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                str = httpURLConnection.getHeaderField("Location");
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    /* renamed from: a */
    public final void m31725a(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> a = this.f12583b.mo8425a(str);
        if (a != null) {
            HttpProxyCacheDebuger.m31775a("****** injectCustomHeaders ****** :" + a.size());
            for (Map.Entry<String, String> entry : a.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }
}
