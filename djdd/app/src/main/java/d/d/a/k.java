package d.d.a;

import android.text.TextUtils;
import d.d.a.x.b;
import d.g.a.a.a;
import f.d.h.a;
import i.c.c;
import i.c.d;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpUrlSource.java */
/* loaded from: classes.dex */
public class k implements t {

    /* renamed from: f  reason: collision with root package name */
    private static final c f7704f = d.a("HttpUrlSource");

    /* renamed from: g  reason: collision with root package name */
    private static final int f7705g = 5;

    /* renamed from: a  reason: collision with root package name */
    private final d.d.a.y.c f7706a;

    /* renamed from: b  reason: collision with root package name */
    private final b f7707b;

    /* renamed from: c  reason: collision with root package name */
    private u f7708c;

    /* renamed from: d  reason: collision with root package name */
    private HttpURLConnection f7709d;

    /* renamed from: e  reason: collision with root package name */
    private InputStream f7710e;

    public k(String str) {
        this(str, d.d.a.y.d.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c() throws d.d.a.q {
        /*
            r7 = this;
            i.c.c r0 = d.d.a.k.f7704f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Read content info from "
            r1.append(r2)
            d.d.a.u r2 = r7.f7708c
            java.lang.String r2 = r2.f7737a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.b(r1)
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r7.a(r0, r2)     // Catch: all -> 0x0067, IOException -> 0x006a
            long r1 = r7.a(r0)     // Catch: all -> 0x0063, IOException -> 0x0065
            java.lang.String r4 = r0.getContentType()     // Catch: all -> 0x0063, IOException -> 0x0065
            java.io.InputStream r3 = r0.getInputStream()     // Catch: all -> 0x0063, IOException -> 0x0065
            d.d.a.u r5 = new d.d.a.u     // Catch: all -> 0x0063, IOException -> 0x0065
            d.d.a.u r6 = r7.f7708c     // Catch: all -> 0x0063, IOException -> 0x0065
            java.lang.String r6 = r6.f7737a     // Catch: all -> 0x0063, IOException -> 0x0065
            r5.<init>(r6, r1, r4)     // Catch: all -> 0x0063, IOException -> 0x0065
            r7.f7708c = r5     // Catch: all -> 0x0063, IOException -> 0x0065
            d.d.a.y.c r1 = r7.f7706a     // Catch: all -> 0x0063, IOException -> 0x0065
            d.d.a.u r2 = r7.f7708c     // Catch: all -> 0x0063, IOException -> 0x0065
            java.lang.String r2 = r2.f7737a     // Catch: all -> 0x0063, IOException -> 0x0065
            d.d.a.u r4 = r7.f7708c     // Catch: all -> 0x0063, IOException -> 0x0065
            r1.a(r2, r4)     // Catch: all -> 0x0063, IOException -> 0x0065
            i.c.c r1 = d.d.a.k.f7704f     // Catch: all -> 0x0063, IOException -> 0x0065
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0063, IOException -> 0x0065
            r2.<init>()     // Catch: all -> 0x0063, IOException -> 0x0065
            java.lang.String r4 = "Source info fetched: "
            r2.append(r4)     // Catch: all -> 0x0063, IOException -> 0x0065
            d.d.a.u r4 = r7.f7708c     // Catch: all -> 0x0063, IOException -> 0x0065
            r2.append(r4)     // Catch: all -> 0x0063, IOException -> 0x0065
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x0063, IOException -> 0x0065
            r1.b(r2)     // Catch: all -> 0x0063, IOException -> 0x0065
            d.d.a.r.a(r3)
            if (r0 == 0) goto L_0x008e
            goto L_0x008b
        L_0x0063:
            r1 = move-exception
            goto L_0x008f
        L_0x0065:
            r1 = move-exception
            goto L_0x006c
        L_0x0067:
            r1 = move-exception
            r0 = r3
            goto L_0x008f
        L_0x006a:
            r1 = move-exception
            r0 = r3
        L_0x006c:
            i.c.c r2 = d.d.a.k.f7704f     // Catch: all -> 0x0063
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0063
            r4.<init>()     // Catch: all -> 0x0063
            java.lang.String r5 = "Error fetching info from "
            r4.append(r5)     // Catch: all -> 0x0063
            d.d.a.u r5 = r7.f7708c     // Catch: all -> 0x0063
            java.lang.String r5 = r5.f7737a     // Catch: all -> 0x0063
            r4.append(r5)     // Catch: all -> 0x0063
            java.lang.String r4 = r4.toString()     // Catch: all -> 0x0063
            r2.a(r4, r1)     // Catch: all -> 0x0063
            d.d.a.r.a(r3)
            if (r0 == 0) goto L_0x008e
        L_0x008b:
            r0.disconnect()
        L_0x008e:
            return
        L_0x008f:
            d.d.a.r.a(r3)
            if (r0 == 0) goto L_0x0097
            r0.disconnect()
        L_0x0097:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d.d.a.k.c():void");
    }

    @Override // d.d.a.t
    public void a(long j2) throws q {
        try {
            this.f7709d = a(j2, -1);
            String contentType = this.f7709d.getContentType();
            this.f7710e = new BufferedInputStream(this.f7709d.getInputStream(), a.DEFAULT_SOCKET_BUFFER_SIZE);
            this.f7708c = new u(this.f7708c.f7737a, a(this.f7709d, j2, this.f7709d.getResponseCode()), contentType);
            this.f7706a.a(this.f7708c.f7737a, this.f7708c);
        } catch (IOException e2) {
            throw new q("Error opening connection for " + this.f7708c.f7737a + " with offset " + j2, e2);
        }
    }

    public String b() {
        return this.f7708c.f7737a;
    }

    @Override // d.d.a.t
    public void close() throws q {
        Throwable e2;
        HttpURLConnection httpURLConnection = this.f7709d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e3) {
                f7704f.a("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", (Throwable) e3);
            } catch (IllegalArgumentException e4) {
                e2 = e4;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e2);
            } catch (NullPointerException e5) {
                e2 = e5;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e2);
            }
        }
    }

    @Override // d.d.a.t
    public synchronized long length() throws q {
        if (this.f7708c.f7738b == -2147483648L) {
            c();
        }
        return this.f7708c.f7738b;
    }

    @Override // d.d.a.t
    public int read(byte[] bArr) throws q {
        InputStream inputStream = this.f7710e;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e2) {
                throw new m("Reading source " + this.f7708c.f7737a + " is interrupted", e2);
            } catch (IOException e3) {
                throw new q("Error reading data from " + this.f7708c.f7737a, e3);
            }
        } else {
            throw new q("Error reading data from " + this.f7708c.f7737a + ": connection is absent!");
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f7708c + "}";
    }

    public k(String str, d.d.a.y.c cVar) {
        this(str, cVar, new d.d.a.x.a());
    }

    public k(String str, d.d.a.y.c cVar, b bVar) {
        this.f7706a = (d.d.a.y.c) o.a(cVar);
        this.f7707b = (b) o.a(bVar);
        u a2 = cVar.a(str);
        this.f7708c = a2 == null ? new u(str, -2147483648L, r.d(str)) : a2;
    }

    private long a(HttpURLConnection httpURLConnection, long j2, int i2) throws IOException {
        long a2 = a(httpURLConnection);
        return i2 == 200 ? a2 : i2 == 206 ? a2 + j2 : this.f7708c.f7738b;
    }

    public k(k kVar) {
        this.f7708c = kVar.f7708c;
        this.f7706a = kVar.f7706a;
        this.f7707b = kVar.f7707b;
    }

    private long a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField(a.b.CONTENT_LENGTH);
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    private HttpURLConnection a(long j2, int i2) throws IOException, q {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z;
        String str2 = this.f7708c.f7737a;
        int i3 = 0;
        do {
            c cVar = f7704f;
            StringBuilder sb = new StringBuilder();
            sb.append("Open connection ");
            if (j2 > 0) {
                str = " with offset " + j2;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(str2);
            cVar.b(sb.toString());
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            a(httpURLConnection, str2);
            if (j2 > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j2 + "-");
            }
            if (i2 > 0) {
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                str2 = httpURLConnection.getHeaderField("Location");
                i3++;
                httpURLConnection.disconnect();
            }
            if (i3 > 5) {
                throw new q("Too many redirects: " + i3);
            }
        } while (z);
        return httpURLConnection;
    }

    private void a(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.f7707b.a(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public synchronized String a() throws q {
        if (TextUtils.isEmpty(this.f7708c.f7739c)) {
            c();
        }
        return this.f7708c.f7739c;
    }
}
