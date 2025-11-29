package com.danikula.videocache;

import android.text.TextUtils;
import com.alipay.sdk.util.g;
import com.danikula.videocache.u.a;
import com.danikula.videocache.u.b;
import com.danikula.videocache.v.c;
import com.danikula.videocache.v.d;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpUrlSource.java */
/* loaded from: classes.dex */
public class k implements q {
    private static final int f = 5;

    /* renamed from: a  reason: collision with root package name */
    private final c f4352a;

    /* renamed from: b  reason: collision with root package name */
    private final b f4353b;

    /* renamed from: c  reason: collision with root package name */
    private r f4354c;

    /* renamed from: d  reason: collision with root package name */
    private HttpURLConnection f4355d;
    private InputStream e;

    public k(String str) {
        this(str, d.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c() throws com.danikula.videocache.ProxyCacheException {
        /*
            r7 = this;
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r7.a(r0, r2)     // Catch: all -> 0x0035, IOException -> 0x0038
            long r1 = r7.a(r0)     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r4 = r0.getContentType()     // Catch: all -> 0x0031, IOException -> 0x0033
            java.io.InputStream r3 = r0.getInputStream()     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.r r5 = new com.danikula.videocache.r     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.r r6 = r7.f4354c     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r6 = r6.f4371a     // Catch: all -> 0x0031, IOException -> 0x0033
            r5.<init>(r6, r1, r4)     // Catch: all -> 0x0031, IOException -> 0x0033
            r7.f4354c = r5     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.v.c r1 = r7.f4352a     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.r r2 = r7.f4354c     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r2 = r2.f4371a     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.r r4 = r7.f4354c     // Catch: all -> 0x0031, IOException -> 0x0033
            r1.a(r2, r4)     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.p.a(r3)
            if (r0 == 0) goto L_0x005a
            goto L_0x0057
        L_0x0031:
            r1 = move-exception
            goto L_0x005b
        L_0x0033:
            r1 = move-exception
            goto L_0x003a
        L_0x0035:
            r1 = move-exception
            r0 = r3
            goto L_0x005b
        L_0x0038:
            r1 = move-exception
            r0 = r3
        L_0x003a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0031
            r2.<init>()     // Catch: all -> 0x0031
            java.lang.String r4 = "Error fetching info from "
            r2.append(r4)     // Catch: all -> 0x0031
            com.danikula.videocache.r r4 = r7.f4354c     // Catch: all -> 0x0031
            java.lang.String r4 = r4.f4371a     // Catch: all -> 0x0031
            r2.append(r4)     // Catch: all -> 0x0031
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x0031
            com.danikula.videocache.h.a(r2, r1)     // Catch: all -> 0x0031
            com.danikula.videocache.p.a(r3)
            if (r0 == 0) goto L_0x005a
        L_0x0057:
            r0.disconnect()
        L_0x005a:
            return
        L_0x005b:
            com.danikula.videocache.p.a(r3)
            if (r0 == 0) goto L_0x0063
            r0.disconnect()
        L_0x0063:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.danikula.videocache.k.c():void");
    }

    @Override // com.danikula.videocache.q
    public void a(long j) throws ProxyCacheException {
        try {
            this.f4355d = a(j, -1);
            String contentType = this.f4355d.getContentType();
            this.e = new BufferedInputStream(this.f4355d.getInputStream(), 8192);
            this.f4354c = new r(this.f4354c.f4371a, a(this.f4355d, j, this.f4355d.getResponseCode()), contentType);
            this.f4352a.a(this.f4354c.f4371a, this.f4354c);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.f4354c.f4371a + " with offset " + j, e);
        }
    }

    public String b() {
        return this.f4354c.f4371a;
    }

    @Override // com.danikula.videocache.q
    public void close() throws ProxyCacheException {
        Throwable e;
        HttpURLConnection httpURLConnection = this.f4355d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e2) {
                h.a("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e4) {
                e = e4;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    @Override // com.danikula.videocache.q
    public synchronized long length() throws ProxyCacheException {
        if (this.f4354c.f4372b == -2147483648L) {
            c();
        }
        return this.f4354c.f4372b;
    }

    @Override // com.danikula.videocache.q
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                throw new InterruptedProxyCacheException("Reading source " + this.f4354c.f4371a + " is interrupted", e);
            } catch (IOException e2) {
                throw new ProxyCacheException("Error reading data from " + this.f4354c.f4371a, e2);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.f4354c.f4371a + ": connection is absent!");
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f4354c + g.f3195d;
    }

    public k(String str, c cVar) {
        this(str, cVar, new a());
    }

    public k(String str, c cVar, b bVar) {
        this.f4352a = (c) n.a(cVar);
        this.f4353b = (b) n.a(bVar);
        r rVar = cVar.get(str);
        this.f4354c = rVar == null ? new r(str, -2147483648L, p.d(str)) : rVar;
    }

    private long a(HttpURLConnection httpURLConnection, long j, int i) throws IOException {
        long a2 = a(httpURLConnection);
        return i == 200 ? a2 : i == 206 ? a2 + j : this.f4354c.f4372b;
    }

    public k(k kVar) {
        this.f4354c = kVar.f4354c;
        this.f4352a = kVar.f4352a;
        this.f4353b = kVar.f4353b;
    }

    private long a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField(HttpHeaders.HEAD_KEY_CONTENT_LENGTH);
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    private HttpURLConnection a(long j, int i) throws IOException, ProxyCacheException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str = this.f4354c.f4371a;
        int i2 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            a(httpURLConnection, str);
            if (j > 0) {
                httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_RANGE, "bytes=" + j + "-");
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                str = httpURLConnection.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    private void a(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> a2 = this.f4353b.a(str);
        if (a2 != null) {
            h.a("****** injectCustomHeaders ****** :" + a2.size());
            for (Map.Entry<String, String> entry : a2.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    public synchronized String a() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.f4354c.f4373c)) {
            c();
        }
        return this.f4354c.f4373c;
    }
}
