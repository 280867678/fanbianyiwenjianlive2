package e.g.a;

import android.text.TextUtils;
import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import com.lzy.okgo.model.HttpHeaders;
import e.g.a.s.a;
import e.g.a.s.b;
import e.g.a.t.c;
import e.g.a.t.d;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpUrlSource.java */
/* loaded from: classes.dex */
public class i implements o {

    /* renamed from: a  reason: collision with root package name */
    public final c f8822a;

    /* renamed from: b  reason: collision with root package name */
    public final b f8823b;

    /* renamed from: c  reason: collision with root package name */
    public p f8824c;

    /* renamed from: d  reason: collision with root package name */
    public HttpURLConnection f8825d;

    /* renamed from: e  reason: collision with root package name */
    public InputStream f8826e;

    public i(String str) {
        this(str, d.a());
    }

    @Override // e.g.a.o
    public void a(long j) throws ProxyCacheException {
        try {
            this.f8825d = a(j, -1);
            String contentType = this.f8825d.getContentType();
            this.f8826e = new BufferedInputStream(this.f8825d.getInputStream(), 8192);
            this.f8824c = new p(this.f8824c.f8844a, a(this.f8825d, j, this.f8825d.getResponseCode()), contentType);
            this.f8822a.a(this.f8824c.f8844a, this.f8824c);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error opening connection for " + this.f8824c.f8844a + " with offset " + j, e2);
        }
    }

    public synchronized String b() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.f8824c.f8846c)) {
            a();
        }
        return this.f8824c.f8846c;
    }

    public String c() {
        return this.f8824c.f8844a;
    }

    @Override // e.g.a.o
    public void close() throws ProxyCacheException {
        Throwable e2;
        HttpURLConnection httpURLConnection = this.f8825d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e3) {
                f.a("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e3);
            } catch (IllegalArgumentException e4) {
                e2 = e4;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e2);
            } catch (NullPointerException e5) {
                e2 = e5;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e2);
            }
        }
    }

    @Override // e.g.a.o
    public synchronized long length() throws ProxyCacheException {
        if (this.f8824c.f8845b == -2147483648L) {
            a();
        }
        return this.f8824c.f8845b;
    }

    @Override // e.g.a.o
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.f8826e;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e2) {
                throw new InterruptedProxyCacheException("Reading source " + this.f8824c.f8844a + " is interrupted", e2);
            } catch (IOException e3) {
                throw new ProxyCacheException("Error reading data from " + this.f8824c.f8844a, e3);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.f8824c.f8844a + ": connection is absent!");
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f8824c + "}";
    }

    public i(String str, c cVar) {
        this(str, cVar, new a());
    }

    public i(String str, c cVar, b bVar) {
        l.a(cVar);
        this.f8822a = cVar;
        l.a(bVar);
        this.f8823b = bVar;
        p a2 = cVar.a(str);
        this.f8824c = a2 == null ? new p(str, -2147483648L, n.d(str)) : a2;
    }

    public final long a(HttpURLConnection httpURLConnection, long j, int i2) throws IOException {
        long a2 = a(httpURLConnection);
        return i2 == 200 ? a2 : i2 == 206 ? a2 + j : this.f8824c.f8845b;
    }

    public i(i iVar) {
        this.f8824c = iVar.f8824c;
        this.f8822a = iVar.f8822a;
        this.f8823b = iVar.f8823b;
    }

    public final long a(HttpURLConnection httpURLConnection) {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() throws com.danikula.videocache.ProxyCacheException {
        /*
            r7 = this;
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r7.a(r0, r2)     // Catch: all -> 0x0035, IOException -> 0x0038
            long r1 = r7.a(r0)     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r4 = r0.getContentType()     // Catch: all -> 0x0031, IOException -> 0x0033
            java.io.InputStream r3 = r0.getInputStream()     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.p r5 = new e.g.a.p     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.p r6 = r7.f8824c     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r6 = r6.f8844a     // Catch: all -> 0x0031, IOException -> 0x0033
            r5.<init>(r6, r1, r4)     // Catch: all -> 0x0031, IOException -> 0x0033
            r7.f8824c = r5     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.t.c r1 = r7.f8822a     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.p r2 = r7.f8824c     // Catch: all -> 0x0031, IOException -> 0x0033
            java.lang.String r2 = r2.f8844a     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.p r4 = r7.f8824c     // Catch: all -> 0x0031, IOException -> 0x0033
            r1.a(r2, r4)     // Catch: all -> 0x0031, IOException -> 0x0033
            e.g.a.n.a(r3)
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
            e.g.a.p r4 = r7.f8824c     // Catch: all -> 0x0031
            java.lang.String r4 = r4.f8844a     // Catch: all -> 0x0031
            r2.append(r4)     // Catch: all -> 0x0031
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x0031
            e.g.a.f.a(r2, r1)     // Catch: all -> 0x0031
            e.g.a.n.a(r3)
            if (r0 == 0) goto L_0x005a
        L_0x0057:
            r0.disconnect()
        L_0x005a:
            return
        L_0x005b:
            e.g.a.n.a(r3)
            if (r0 == 0) goto L_0x0063
            r0.disconnect()
        L_0x0063:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.g.a.i.a():void");
    }

    public final HttpURLConnection a(long j, int i2) throws IOException, ProxyCacheException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str = this.f8824c.f8844a;
        int i3 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            a(httpURLConnection, str);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-");
            }
            if (i2 > 0) {
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                str = httpURLConnection.getHeaderField(HttpHeaders.HEAD_KEY_LOCATION);
                i3++;
                httpURLConnection.disconnect();
            }
            if (i3 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i3);
            }
        } while (z);
        return httpURLConnection;
    }

    public final void a(HttpURLConnection httpURLConnection, String str) {
        Map<String, String> a2 = this.f8823b.a(str);
        if (a2 != null) {
            f.a("****** injectCustomHeaders ****** :" + a2.size());
            for (Map.Entry<String, String> entry : a2.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }
}
