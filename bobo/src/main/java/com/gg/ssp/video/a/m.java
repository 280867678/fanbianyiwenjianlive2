package com.gg.ssp.video.a;

import android.text.TextUtils;
import com.gg.ssp.video.a.b.a;
import com.gg.ssp.video.a.b.b;
import com.gg.ssp.video.a.c.c;
import com.gg.ssp.video.a.c.d;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpUrlSource */
public class m implements y {
    private final c a;
    private final b b;
    private z c;
    private HttpURLConnection d;
    private InputStream e;

    public m(String str) {
        this(str, d.a());
    }

    public m(String str, c cVar) {
        this(str, cVar, new a());
    }

    public m(String str, c cVar, b bVar) {
        this.a = (c) s.a(cVar);
        this.b = (b) s.a(bVar);
        z a2 = cVar.a(str);
        this.c = a2 == null ? new z(str, -2147483648L, x.a(str)) : a2;
    }

    public m(m mVar) {
        this.c = mVar.c;
        this.a = mVar.a;
        this.b = mVar.b;
    }

    @Override // com.gg.ssp.video.a.y
    public synchronized long a() {
        if (this.c.b == -2147483648L) {
            e();
        }
        return this.c.b;
    }

    @Override // com.gg.ssp.video.a.y
    public void a(long j) {
        try {
            this.d = a(j, -1);
            String contentType = this.d.getContentType();
            this.e = new BufferedInputStream(this.d.getInputStream(), 8192);
            this.c = new z(this.c.a, a(this.d, j, this.d.getResponseCode()), contentType);
            this.a.a(this.c.a, this.c);
        } catch (IOException unused) {
        }
    }

    private long a(HttpURLConnection httpURLConnection, long j, int i) {
        long a2 = a(httpURLConnection);
        if (i == 200) {
            return a2;
        }
        if (i == 206) {
            return a2 + j;
        }
        return this.c.b;
    }

    private long a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1;
        }
        return Long.parseLong(headerField);
    }

    @Override // com.gg.ssp.video.a.y
    public void b() {
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (IllegalArgumentException | NullPointerException e2) {
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e2);
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
    }

    @Override // com.gg.ssp.video.a.y
    public int a(byte[] bArr) {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e2) {
                throw new o("Reading source " + this.c.a + " is interrupted", e2);
            } catch (IOException e3) {
                throw new w("Error reading data from " + this.c.a, e3);
            }
        } else {
            throw new w("Error reading data from " + this.c.a + ": connection is absent!");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    private void e() {
        HttpURLConnection httpURLConnection;
        Throwable th;
        InputStream inputStream = null;
        try {
            httpURLConnection = a(0, 10000);
            try {
                long a2 = a(httpURLConnection);
                String contentType = httpURLConnection.getContentType();
                inputStream = httpURLConnection.getInputStream();
                this.c = new z(this.c.a, a2, contentType);
                this.a.a(this.c.a, this.c);
                x.a(inputStream);
                if (httpURLConnection == null) {
                    return;
                }
            } catch (IOException unused) {
                x.a(inputStream);
                if (httpURLConnection == null) {
                }
                httpURLConnection.disconnect();
            } catch (Throwable th2) {
                th = th2;
                x.a(inputStream);
                if (httpURLConnection != null) {
                }
                throw th;
            }
        } catch (IOException unused2) {
            httpURLConnection = null;
            x.a(inputStream);
            if (httpURLConnection == null) {
                return;
            }
            httpURLConnection.disconnect();
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            x.a(inputStream);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
        httpURLConnection.disconnect();
    }

    private HttpURLConnection a(long j, int i) {
        String str = this.c.a;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        a(httpURLConnection, str);
        if (j > 0) {
            httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-");
        }
        if (i > 0) {
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setReadTimeout(i);
        }
        return httpURLConnection;
    }

    private void a(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.b.a(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public synchronized String c() {
        if (TextUtils.isEmpty(this.c.c)) {
            e();
        }
        return this.c.c;
    }

    public String d() {
        return this.c.a;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.c + "}";
    }
}
