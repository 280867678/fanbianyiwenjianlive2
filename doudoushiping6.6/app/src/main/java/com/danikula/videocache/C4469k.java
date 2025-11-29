package com.danikula.videocache;

import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.danikula.videocache.p152d.AbstractC4441b;
import com.danikula.videocache.p152d.C4440a;
import com.danikula.videocache.p156h.AbstractC4460c;
import com.danikula.videocache.p156h.C4461d;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.fourthline.cling.model.types.BytesRange;
import org.slf4j.AbstractC21529c;
import org.slf4j.C21530d;
import p026c.p027a.C1002b;

/* renamed from: com.danikula.videocache.k */
/* loaded from: classes2.dex */
public class C4469k implements AbstractC4480s {

    /* renamed from: a */
    private static final AbstractC21529c f13055a = C21530d.m1120a("HttpUrlSource");

    /* renamed from: b */
    private static final int f13056b = 5;

    /* renamed from: c */
    private final AbstractC4460c f13057c;

    /* renamed from: d */
    private final AbstractC4441b f13058d;

    /* renamed from: e */
    private C4481t f13059e;

    /* renamed from: f */
    private HttpURLConnection f13060f;

    /* renamed from: g */
    private InputStream f13061g;

    public C4469k(String str) {
        this(str, C4461d.m55687a());
    }

    public C4469k(String str, AbstractC4460c cVar) {
        this(str, cVar, new C4440a());
    }

    public C4469k(String str, AbstractC4460c cVar, AbstractC4441b bVar) {
        this.f13057c = (AbstractC4460c) C4475o.m55617a(cVar);
        this.f13058d = (AbstractC4441b) C4475o.m55617a(bVar);
        C4481t a = cVar.mo55691a(str);
        this.f13059e = a == null ? new C4481t(str, -2147483648L, System.currentTimeMillis(), C4479q.m55595a(str)) : a;
    }

    public C4469k(C4469k kVar) {
        this.f13059e = kVar.f13059e;
        this.f13057c = kVar.f13057c;
        this.f13058d = kVar.f13058d;
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: a */
    public synchronized long mo55588a() throws ProxyCacheException {
        if (this.f13059e.f13088b == -2147483648L) {
            m55627e();
        }
        return this.f13059e.f13088b;
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: a */
    public void mo55587a(long j) throws ProxyCacheException {
        try {
            this.f13060f = m55633a(j, -1);
            String contentType = this.f13060f.getContentType();
            this.f13061g = new BufferedInputStream(this.f13060f.getInputStream(), 8192);
            this.f13059e = new C4481t(this.f13059e.f13087a, m55631a(this.f13060f, j, this.f13060f.getResponseCode()), System.currentTimeMillis(), contentType);
            this.f13057c.mo55690a(this.f13059e.f13087a, this.f13059e);
        } catch (IOException e) {
            e.printStackTrace();
            throw new ProxyCacheException("Error opening connection for " + this.f13059e.f13087a + " with offset " + j, e);
        }
    }

    /* renamed from: a */
    private long m55631a(HttpURLConnection httpURLConnection, long j, int i) throws IOException {
        long a = m55632a(httpURLConnection);
        return i == 200 ? a : i == 206 ? a + j : this.f13059e.f13088b;
    }

    /* renamed from: a */
    private long m55632a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: b */
    public void mo55585b() throws ProxyCacheException {
        Throwable e;
        HttpURLConnection httpURLConnection = this.f13060f;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e2) {
                f13055a.error("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", (Throwable) e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e4) {
                e = e4;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: a */
    public int mo55586a(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.f13061g;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                e.printStackTrace();
                throw new InterruptedProxyCacheException("Reading source " + this.f13059e.f13087a + " is interrupted", e);
            } catch (IOException e2) {
                e2.printStackTrace();
                throw new ProxyCacheException("Error reading data from " + this.f13059e.f13087a, e2);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.f13059e.f13087a + ": connection is absent!");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m55627e() throws com.danikula.videocache.ProxyCacheException {
        /*
            r11 = this;
            org.slf4j.c r0 = com.danikula.videocache.C4469k.f13055a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Read content info from "
            r1.append(r2)
            com.danikula.videocache.t r2 = r11.f13059e
            java.lang.String r2 = r2.f13087a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.debug(r1)
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r11.m55633a(r0, r2)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f
            long r6 = r11.m55632a(r0)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r10 = r0.getContentType()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.io.InputStream r3 = r0.getInputStream()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            com.danikula.videocache.t r1 = new com.danikula.videocache.t     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            com.danikula.videocache.t r2 = r11.f13059e     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r5 = r2.f13087a     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r4 = r1
            r4.<init>(r5, r6, r8, r10)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r11.f13059e = r1     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            com.danikula.videocache.h.c r1 = r11.f13057c     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            com.danikula.videocache.t r2 = r11.f13059e     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r2 = r2.f13087a     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            com.danikula.videocache.t r4 = r11.f13059e     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r1.mo55690a(r2, r4)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            org.slf4j.c r1 = com.danikula.videocache.C4469k.f13055a     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r2.<init>()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r4 = "Source info fetched: "
            r2.append(r4)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            com.danikula.videocache.t r4 = r11.f13059e     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r2.append(r4)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            r1.debug(r2)     // Catch: java.lang.Throwable -> L68 java.io.IOException -> L6a
            com.danikula.videocache.C4479q.m55596a(r3)
            if (r0 == 0) goto L96
            goto L93
        L68:
            r1 = move-exception
            goto L97
        L6a:
            r1 = move-exception
            goto L71
        L6c:
            r1 = move-exception
            r0 = r3
            goto L97
        L6f:
            r1 = move-exception
            r0 = r3
        L71:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L68
            org.slf4j.c r2 = com.danikula.videocache.C4469k.f13055a     // Catch: java.lang.Throwable -> L68
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L68
            r4.<init>()     // Catch: java.lang.Throwable -> L68
            java.lang.String r5 = "Error fetching info from "
            r4.append(r5)     // Catch: java.lang.Throwable -> L68
            com.danikula.videocache.t r5 = r11.f13059e     // Catch: java.lang.Throwable -> L68
            java.lang.String r5 = r5.f13087a     // Catch: java.lang.Throwable -> L68
            r4.append(r5)     // Catch: java.lang.Throwable -> L68
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L68
            r2.error(r4, r1)     // Catch: java.lang.Throwable -> L68
            com.danikula.videocache.C4479q.m55596a(r3)
            if (r0 == 0) goto L96
        L93:
            r0.disconnect()
        L96:
            return
        L97:
            com.danikula.videocache.C4479q.m55596a(r3)
            if (r0 == 0) goto L9f
            r0.disconnect()
        L9f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.danikula.videocache.C4469k.m55627e():void");
    }

    /* renamed from: a */
    private HttpURLConnection m55633a(long j, int i) throws IOException, ProxyCacheException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str;
        String str2 = this.f13059e.f13087a;
        int i2 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            m55630a(httpURLConnection, str2);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", BytesRange.PREFIX + j + C16737c.f52603s);
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
            Object[] objArr = new Object[1];
            StringBuilder sb = new StringBuilder();
            sb.append("Open connection ");
            if (j > 0) {
                str = " with offset " + j;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(str2);
            sb.append(" code:");
            sb.append(responseCode);
            objArr[0] = sb.toString();
            a.mo70352c("TTT", objArr);
            if (z) {
                str2 = httpURLConnection.getHeaderField("Location");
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
    private void m55630a(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.f13058d.mo33114a(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: c */
    public synchronized String m55629c() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.f13059e.f13090d)) {
            m55627e();
        }
        return this.f13059e.f13090d;
    }

    /* renamed from: d */
    public String m55628d() {
        return this.f13059e.f13087a;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f13059e + C2794j.f5766d;
    }
}
