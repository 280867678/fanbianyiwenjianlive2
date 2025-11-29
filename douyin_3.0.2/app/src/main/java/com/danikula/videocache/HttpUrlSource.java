package com.danikula.videocache;

import android.text.TextUtils;
import com.alipay.sdk.util.C1493g;
import com.danikula.videocache.p153b.EmptyHeadersInjector;
import com.danikula.videocache.p153b.HeaderInjector;
import com.danikula.videocache.p154c.SourceInfoStorage;
import com.danikula.videocache.p154c.SourceInfoStorageFactory;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* renamed from: com.danikula.videocache.k */
/* loaded from: classes.dex */
public class HttpUrlSource implements Source {

    /* renamed from: a */
    private static final int f12784a = 5;

    /* renamed from: b */
    private final SourceInfoStorage f12785b;

    /* renamed from: c */
    private final HeaderInjector f12786c;

    /* renamed from: d */
    private SourceInfo f12787d;

    /* renamed from: e */
    private HttpURLConnection f12788e;

    /* renamed from: f */
    private InputStream f12789f;

    public HttpUrlSource(String str) {
        this(str, SourceInfoStorageFactory.m24042a());
    }

    public HttpUrlSource(String str, SourceInfoStorage cVar) {
        this(str, cVar, new EmptyHeadersInjector());
    }

    public HttpUrlSource(String str, SourceInfoStorage cVar, HeaderInjector bVar) {
        this.f12785b = (SourceInfoStorage) C2032n.m23962a(cVar);
        this.f12786c = (HeaderInjector) C2032n.m23962a(bVar);
        SourceInfo a = cVar.mo24044a(str);
        this.f12787d = a == null ? new SourceInfo(str, -2147483648L, ProxyCacheUtils.m23941a(str)) : a;
    }

    public HttpUrlSource(HttpUrlSource kVar) {
        this.f12787d = kVar.f12787d;
        this.f12785b = kVar.f12785b;
        this.f12786c = kVar.f12786c;
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public synchronized long mo23934a() throws ProxyCacheException {
        if (this.f12787d.f12813b == -2147483648L) {
            m23972e();
        }
        return this.f12787d.f12813b;
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: a */
    public void mo23933a(long j) throws ProxyCacheException {
        try {
            this.f12788e = m23978a(j, -1);
            String contentType = this.f12788e.getContentType();
            this.f12789f = new BufferedInputStream(this.f12788e.getInputStream(), 8192);
            this.f12787d = new SourceInfo(this.f12787d.f12812a, m23976a(this.f12788e, j, this.f12788e.getResponseCode()), contentType);
            this.f12785b.mo24043a(this.f12787d.f12812a, this.f12787d);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.f12787d.f12812a + " with offset " + j, e);
        }
    }

    /* renamed from: a */
    private long m23976a(HttpURLConnection httpURLConnection, long j, int i) throws IOException {
        long a = m23977a(httpURLConnection);
        return i == 200 ? a : i == 206 ? a + j : this.f12787d.f12813b;
    }

    /* renamed from: a */
    private long m23977a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField(HttpHeaders.HEAD_KEY_CONTENT_LENGTH);
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    @Override // com.danikula.videocache.Source
    /* renamed from: b */
    public void mo23931b() throws ProxyCacheException {
        Throwable e;
        HttpURLConnection httpURLConnection = this.f12788e;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e2) {
                HttpProxyCacheDebuger.m24026a("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e2);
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
    /* renamed from: a */
    public int mo23932a(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.f12789f;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                throw new InterruptedProxyCacheException("Reading source " + this.f12787d.f12812a + " is interrupted", e);
            } catch (IOException e2) {
                throw new ProxyCacheException("Error reading data from " + this.f12787d.f12812a, e2);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.f12787d.f12812a + ": connection is absent!");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m23972e() throws com.danikula.videocache.ProxyCacheException {
        /*
            r7 = this;
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r7.m23978a(r0, r2)     // Catch: all -> 0x0035, IOException -> 0x0038
            long r1 = r7.m23977a(r0)     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r4 = r0.getContentType()     // Catch: all -> 0x0031, IOException -> 0x0033
            java.io.InputStream r3 = r0.getInputStream()     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.r r5 = new com.danikula.videocache.r     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.r r6 = r7.f12787d     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r6 = r6.f12812a     // Catch: all -> 0x0031, IOException -> 0x0033
            r5.<init>(r6, r1, r4)     // Catch: all -> 0x0031, IOException -> 0x0033
            r7.f12787d = r5     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.c.c r1 = r7.f12785b     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.r r2 = r7.f12787d     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r2 = r2.f12812a     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.r r4 = r7.f12787d     // Catch: all -> 0x0031, IOException -> 0x0033
            r1.mo24043a(r2, r4)     // Catch: all -> 0x0031, IOException -> 0x0033
            com.danikula.videocache.ProxyCacheUtils.m23942a(r3)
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
            com.danikula.videocache.r r4 = r7.f12787d     // Catch: all -> 0x0031
            java.lang.String r4 = r4.f12812a     // Catch: all -> 0x0031
            r2.append(r4)     // Catch: all -> 0x0031
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x0031
            com.danikula.videocache.HttpProxyCacheDebuger.m24026a(r2, r1)     // Catch: all -> 0x0031
            com.danikula.videocache.ProxyCacheUtils.m23942a(r3)
            if (r0 == 0) goto L_0x005a
        L_0x0057:
            r0.disconnect()
        L_0x005a:
            return
        L_0x005b:
            com.danikula.videocache.ProxyCacheUtils.m23942a(r3)
            if (r0 == 0) goto L_0x0063
            r0.disconnect()
        L_0x0063:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.danikula.videocache.HttpUrlSource.m23972e():void");
    }

    /* renamed from: a */
    private HttpURLConnection m23978a(long j, int i) throws IOException, ProxyCacheException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str = this.f12787d.f12812a;
        int i2 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            m23975a(httpURLConnection, str);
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

    /* renamed from: a */
    private void m23975a(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> a = this.f12786c.mo5717a(str);
        if (a != null) {
            HttpProxyCacheDebuger.m24020c("****** injectCustomHeaders ****** :" + a.size());
            for (Map.Entry<String, String> entry : a.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    /* renamed from: c */
    public synchronized String m23974c() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.f12787d.f12814c)) {
            m23972e();
        }
        return this.f12787d.f12814c;
    }

    /* renamed from: d */
    public String m23973d() {
        return this.f12787d.f12812a;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f12787d + C1493g.f10008d;
    }
}
