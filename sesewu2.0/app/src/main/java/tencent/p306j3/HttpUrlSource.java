package tencent.p306j3;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.recyclerview.widget.RecyclerView;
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
import java.util.Objects;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import tencent.p368l3.HeaderInjector;
import tencent.p399m3.SourceInfoStorage;
import tencent.p583s1.outline;

/* renamed from: tencent.j3.i */
/* loaded from: classes.dex */
public class HttpUrlSource implements Source {

    /* renamed from: a */
    public final SourceInfoStorage f11396a;

    /* renamed from: b */
    public final HeaderInjector f11397b;

    /* renamed from: c */
    public final HostnameVerifier f11398c;

    /* renamed from: d */
    public final TrustManager[] f11399d;

    /* renamed from: e */
    public SourceInfo f11400e;

    /* renamed from: f */
    public HttpURLConnection f11401f;

    /* renamed from: g */
    public InputStream f11402g;

    public HttpUrlSource(String str, SourceInfoStorage cVar, HeaderInjector bVar, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        Objects.requireNonNull(cVar);
        this.f11396a = cVar;
        Objects.requireNonNull(bVar);
        this.f11397b = bVar;
        this.f11398c = hostnameVerifier;
        this.f11399d = trustManagerArr;
        SourceInfo b = cVar.mo7072b(str);
        if (b == null) {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
            b = new SourceInfo(str, -2147483648L, TextUtils.isEmpty(fileExtensionFromUrl) ? null : singleton.getMimeTypeFromExtension(fileExtensionFromUrl));
        }
        this.f11400e = b;
    }

    @Override // tencent.p306j3.Source
    /* renamed from: a */
    public int mo7860a(byte[] bArr) {
        InputStream inputStream = this.f11402g;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                throw new InterruptedProxyCacheException(outline.m3653M(outline.m3646T("Reading source "), this.f11400e.f11418a, " is interrupted"), e);
            } catch (IOException e2) {
                StringBuilder T = outline.m3646T("Error reading data from ");
                T.append(this.f11400e.f11418a);
                throw new ProxyCacheException(T.toString(), e2);
            }
        } else {
            throw new ProxyCacheException(outline.m3653M(outline.m3646T("Error reading data from "), this.f11400e.f11418a, ": connection is absent!"));
        }
    }

    @Override // tencent.p306j3.Source
    /* renamed from: b */
    public void mo7859b(long j) {
        try {
            HttpURLConnection d = m7871d(j, -1);
            this.f11401f = d;
            String contentType = d.getContentType();
            this.f11402g = new BufferedInputStream(this.f11401f.getInputStream(), RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
            HttpURLConnection httpURLConnection = this.f11401f;
            int responseCode = httpURLConnection.getResponseCode();
            String headerField = httpURLConnection.getHeaderField("Content-Length");
            long parseLong = headerField == null ? -1L : Long.parseLong(headerField);
            if (responseCode != 200) {
                parseLong = responseCode == 206 ? parseLong + j : this.f11400e.f11419b;
            }
            String str = this.f11400e.f11418a;
            SourceInfo qVar = new SourceInfo(str, parseLong, contentType);
            this.f11400e = qVar;
            this.f11396a.mo7071q(str, qVar);
        } catch (IOException e) {
            StringBuilder T = outline.m3646T("Error opening connection for ");
            T.append(this.f11400e.f11418a);
            T.append(" with offset ");
            T.append(j);
            throw new ProxyCacheException(T.toString(), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7872c() {
        /*
            r8 = this;
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r8.m7871d(r0, r2)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3e
            java.lang.String r1 = "Content-Length"
            java.lang.String r1 = r0.getHeaderField(r1)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            if (r1 != 0) goto L14
            r1 = -1
            goto L18
        L14:
            long r1 = java.lang.Long.parseLong(r1)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
        L18:
            java.lang.String r4 = r0.getContentType()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            java.io.InputStream r3 = r0.getInputStream()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            tencent.j3.q r5 = new tencent.j3.q     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            tencent.j3.q r6 = r8.f11400e     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            java.lang.String r6 = r6.f11418a     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            r5.<init>(r6, r1, r4)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            r8.f11400e = r5     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            tencent.m3.c r1 = r8.f11396a     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            r1.mo7071q(r6, r5)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39
            tencent.p306j3.ProxyCacheUtils.m7862a(r3)
            goto L5d
        L34:
            r1 = move-exception
            r7 = r3
            r3 = r0
            r0 = r7
            goto L61
        L39:
            r1 = move-exception
            goto L40
        L3b:
            r0 = move-exception
            r1 = r3
            goto L65
        L3e:
            r1 = move-exception
            r0 = r3
        L40:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L34
            r2.<init>()     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = "Error fetching info from "
            r2.append(r4)     // Catch: java.lang.Throwable -> L34
            tencent.j3.q r4 = r8.f11400e     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = r4.f11418a     // Catch: java.lang.Throwable -> L34
            r2.append(r4)     // Catch: java.lang.Throwable -> L34
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L34
            tencent.p306j3.HttpProxyCacheDebuger.m7885a(r2, r1)     // Catch: java.lang.Throwable -> L34
            tencent.p306j3.ProxyCacheUtils.m7862a(r3)
            if (r0 == 0) goto L60
        L5d:
            r0.disconnect()
        L60:
            return
        L61:
            r7 = r3
            r3 = r0
            r0 = r1
            r1 = r7
        L65:
            tencent.p306j3.ProxyCacheUtils.m7862a(r3)
            if (r1 == 0) goto L6d
            r1.disconnect()
        L6d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p306j3.HttpUrlSource.m7872c():void");
    }

    @Override // tencent.p306j3.Source
    public void close() {
        Throwable e;
        HttpURLConnection httpURLConnection = this.f11401f;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e2) {
                HttpProxyCacheDebuger.m7885a("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(", e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e4) {
                e = e4;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    /* renamed from: d */
    public final HttpURLConnection m7871d(long j, int i) {
        HttpURLConnection httpURLConnection;
        boolean z;
        String str = this.f11400e.f11418a;
        int i2 = 0;
        do {
            if (!str.startsWith("https") || this.f11398c == null || this.f11399d == null) {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f11398c);
                try {
                    SSLContext sSLContext = SSLContext.getInstance("SSL");
                    sSLContext.init(null, this.f11399d, new SecureRandom());
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.f11398c);
                } catch (KeyManagementException | NoSuchAlgorithmException e) {
                    e.printStackTrace();
                }
            }
            Map<String, String> a = this.f11397b.mo1737a(str);
            if (a != null) {
                StringBuilder T = outline.m3646T("****** injectCustomHeaders ****** :");
                T.append(a.size());
                String sb = T.toString();
                if (!TextUtils.isEmpty(sb)) {
                    Log.e("HttpProxyCacheDebuger", sb);
                }
                for (Map.Entry<String, String> entry : a.entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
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
                throw new ProxyCacheException(outline.m3595w("Too many redirects: ", i2));
            }
        } while (z);
        return httpURLConnection;
    }

    @Override // tencent.p306j3.Source
    public synchronized long length() {
        if (this.f11400e.f11419b == -2147483648L) {
            m7872c();
        }
        return this.f11400e.f11419b;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HttpUrlSource{sourceInfo='");
        T.append(this.f11400e);
        T.append("}");
        return T.toString();
    }

    public HttpUrlSource(HttpUrlSource iVar) {
        this.f11400e = iVar.f11400e;
        this.f11396a = iVar.f11396a;
        this.f11397b = iVar.f11397b;
        this.f11399d = iVar.f11399d;
        this.f11398c = iVar.f11398c;
    }
}
