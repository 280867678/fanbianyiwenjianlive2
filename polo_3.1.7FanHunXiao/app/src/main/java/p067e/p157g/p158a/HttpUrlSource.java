package p067e.p157g.p158a;

import android.text.TextUtils;
import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import p067e.p157g.p158a.p160s.EmptyHeadersInjector;
import p067e.p157g.p158a.p160s.HeaderInjector;
import p067e.p157g.p158a.p161t.SourceInfoStorage;
import p067e.p157g.p158a.p161t.SourceInfoStorageFactory;

/* renamed from: e.g.a.i */
/* loaded from: classes.dex */
public class HttpUrlSource implements Source {

    /* renamed from: a */
    public final SourceInfoStorage f13303a;

    /* renamed from: b */
    public final HeaderInjector f13304b;

    /* renamed from: c */
    public SourceInfo f13305c;

    /* renamed from: d */
    public HttpURLConnection f13306d;

    /* renamed from: e */
    public InputStream f13307e;

    public HttpUrlSource(String str) {
        this(str, SourceInfoStorageFactory.m8851a());
    }

    @Override // p067e.p157g.p158a.Source
    /* renamed from: a */
    public void mo8878a(long j) throws ProxyCacheException {
        try {
            this.f13306d = m8919a(j, -1);
            String contentType = this.f13306d.getContentType();
            this.f13307e = new BufferedInputStream(this.f13306d.getInputStream(), 8192);
            this.f13305c = new SourceInfo(this.f13305c.f13325a, m8917a(this.f13306d, j, this.f13306d.getResponseCode()), contentType);
            this.f13303a.mo8852a(this.f13305c.f13325a, this.f13305c);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.f13305c.f13325a + " with offset " + j, e);
        }
    }

    /* renamed from: b */
    public synchronized String m8915b() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.f13305c.f13327c)) {
            m8920a();
        }
        return this.f13305c.f13327c;
    }

    /* renamed from: c */
    public String m8914c() {
        return this.f13305c.f13325a;
    }

    @Override // p067e.p157g.p158a.Source
    public void close() throws ProxyCacheException {
        Throwable e;
        HttpURLConnection httpURLConnection = this.f13306d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e2) {
                HttpProxyCacheDebuger.m8960a("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e4) {
                e = e4;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    @Override // p067e.p157g.p158a.Source
    public synchronized long length() throws ProxyCacheException {
        if (this.f13305c.f13326b == -2147483648L) {
            m8920a();
        }
        return this.f13305c.f13326b;
    }

    @Override // p067e.p157g.p158a.Source
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.f13307e;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                throw new InterruptedProxyCacheException("Reading source " + this.f13305c.f13325a + " is interrupted", e);
            } catch (IOException e2) {
                throw new ProxyCacheException("Error reading data from " + this.f13305c.f13325a, e2);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.f13305c.f13325a + ": connection is absent!");
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f13305c + "}";
    }

    public HttpUrlSource(String str, SourceInfoStorage cVar) {
        this(str, cVar, new EmptyHeadersInjector());
    }

    public HttpUrlSource(String str, SourceInfoStorage cVar, HeaderInjector bVar) {
        Preconditions.m8905a(cVar);
        this.f13303a = cVar;
        Preconditions.m8905a(bVar);
        this.f13304b = bVar;
        SourceInfo a = cVar.mo8853a(str);
        this.f13305c = a == null ? new SourceInfo(str, -2147483648L, ProxyCacheUtils.m8879d(str)) : a;
    }

    /* renamed from: a */
    public final long m8917a(HttpURLConnection httpURLConnection, long j, int i) throws IOException {
        long a = m8918a(httpURLConnection);
        return i == 200 ? a : i == 206 ? a + j : this.f13305c.f13326b;
    }

    public HttpUrlSource(HttpUrlSource iVar) {
        this.f13305c = iVar.f13305c;
        this.f13303a = iVar.f13303a;
        this.f13304b = iVar.f13304b;
    }

    /* renamed from: a */
    public final long m8918a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8920a() throws com.danikula.videocache.ProxyCacheException {
        /*
            r7 = this;
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r7.m8919a(r0, r2)     // Catch: all -> 0x0035, IOException -> 0x0038
            long r1 = r7.m8918a(r0)     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r4 = r0.getContentType()     // Catch: all -> 0x0031, IOException -> 0x0033
            java.io.InputStream r3 = r0.getInputStream()     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.p r5 = new e.g.a.p     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.p r6 = r7.f13305c     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r6 = r6.f13325a     // Catch: all -> 0x0031, IOException -> 0x0033
            r5.<init>(r6, r1, r4)     // Catch: all -> 0x0031, IOException -> 0x0033
            r7.f13305c = r5     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.t.c r1 = r7.f13303a     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.p r2 = r7.f13305c     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r2 = r2.f13325a     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.p r4 = r7.f13305c     // Catch: all -> 0x0031, IOException -> 0x0033
            r1.mo8852a(r2, r4)     // Catch: all -> 0x0031, IOException -> 0x0033
            p067e.p157g.p158a.ProxyCacheUtils.m8885a(r3)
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
            e.g.a.p r4 = r7.f13305c     // Catch: all -> 0x0031
            java.lang.String r4 = r4.f13325a     // Catch: all -> 0x0031
            r2.append(r4)     // Catch: all -> 0x0031
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x0031
            p067e.p157g.p158a.HttpProxyCacheDebuger.m8960a(r2, r1)     // Catch: all -> 0x0031
            p067e.p157g.p158a.ProxyCacheUtils.m8885a(r3)
            if (r0 == 0) goto L_0x005a
        L_0x0057:
            r0.disconnect()
        L_0x005a:
            return
        L_0x005b:
            p067e.p157g.p158a.ProxyCacheUtils.m8885a(r3)
            if (r0 == 0) goto L_0x0063
            r0.disconnect()
        L_0x0063:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p157g.p158a.HttpUrlSource.m8920a():void");
    }

    /* renamed from: a */
    public final HttpURLConnection m8919a(long j, int i) throws IOException, ProxyCacheException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str = this.f13305c.f13325a;
        int i2 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            m8916a(httpURLConnection, str);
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
    public final void m8916a(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> a = this.f13304b.mo4675a(str);
        if (a != null) {
            HttpProxyCacheDebuger.m8961a("****** injectCustomHeaders ****** :" + a.size());
            for (Map.Entry<String, String> entry : a.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }
}
