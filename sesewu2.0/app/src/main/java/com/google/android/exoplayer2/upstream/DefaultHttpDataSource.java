package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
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
import java.util.Objects;
import tencent.p060b9.Predicate;
import tencent.p583s1.outline;
import tencent.p712w6.BaseDataSource;
import tencent.p712w6.DataSpec;
import tencent.p712w6.HttpDataSource;
import tencent.p712w6.HttpUtil;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class DefaultHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* renamed from: e */
    public final boolean f1861e;

    /* renamed from: f */
    public final int f1862f;

    /* renamed from: g */
    public final int f1863g;

    /* renamed from: h */
    public final String f1864h;

    /* renamed from: i */
    public final HttpDataSource.C6141g f1865i;

    /* renamed from: j */
    public final HttpDataSource.C6141g f1866j = new HttpDataSource.C6141g();

    /* renamed from: k */
    public Predicate<String> f1867k;

    /* renamed from: l */
    public DataSpec f1868l;

    /* renamed from: m */
    public HttpURLConnection f1869m;

    /* renamed from: n */
    public InputStream f1870n;

    /* renamed from: o */
    public boolean f1871o;

    /* renamed from: p */
    public int f1872p;

    /* renamed from: q */
    public long f1873q;

    /* renamed from: r */
    public long f1874r;

    /* loaded from: classes.dex */
    public static final class Factory implements HttpDataSource.AbstractC6137c {
        private boolean allowCrossProtocolRedirects;
        private Predicate<String> contentTypePredicate;
        private TransferListener transferListener;
        private String userAgent;
        private final HttpDataSource.C6141g defaultRequestProperties = new HttpDataSource.C6141g();
        private int connectTimeoutMs = 8000;
        private int readTimeoutMs = 8000;

        @Deprecated
        public final HttpDataSource.C6141g getDefaultRequestProperties() {
            return this.defaultRequestProperties;
        }

        public Factory setAllowCrossProtocolRedirects(boolean z) {
            this.allowCrossProtocolRedirects = z;
            return this;
        }

        public Factory setConnectTimeoutMs(int i) {
            this.connectTimeoutMs = i;
            return this;
        }

        public Factory setContentTypePredicate(Predicate<String> fVar) {
            this.contentTypePredicate = fVar;
            return this;
        }

        public Factory setReadTimeoutMs(int i) {
            this.readTimeoutMs = i;
            return this;
        }

        public Factory setTransferListener(TransferListener d0Var) {
            this.transferListener = d0Var;
            return this;
        }

        public Factory setUserAgent(String str) {
            this.userAgent = str;
            return this;
        }

        @Override // tencent.p712w6.HttpDataSource.AbstractC6137c
        public final Factory setDefaultRequestProperties(Map<String, String> map) {
            this.defaultRequestProperties.m1858a(map);
            return this;
        }

        @Override // tencent.p712w6.HttpDataSource.AbstractC6137c, tencent.p712w6.AbstractC6127k.AbstractC6128a
        public DefaultHttpDataSource createDataSource() {
            DefaultHttpDataSource defaultHttpDataSource = new DefaultHttpDataSource(this.userAgent, this.connectTimeoutMs, this.readTimeoutMs, this.allowCrossProtocolRedirects, this.defaultRequestProperties, this.contentTypePredicate, null);
            TransferListener d0Var = this.transferListener;
            if (d0Var != null) {
                defaultHttpDataSource.mo223m(d0Var);
            }
            return defaultHttpDataSource;
        }
    }

    public DefaultHttpDataSource(String str, int i, int i2, boolean z, HttpDataSource.C6141g gVar, Predicate fVar, C0330a aVar) {
        super(true);
        this.f1864h = str;
        this.f1862f = i;
        this.f1863g = i2;
        this.f1861e = z;
        this.f1865i = gVar;
        this.f1867k = fVar;
    }

    /* renamed from: C */
    public static void m11916C(HttpURLConnection httpURLConnection, long j) {
        int i;
        if (httpURLConnection != null && (i = C6958m0.f26345a) >= 19 && i <= 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j <= IjkMediaMeta.AV_CH_TOP_CENTER) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                    Objects.requireNonNull(superclass);
                    Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, new Object[0]);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: z */
    public static URL m11914z(URL url, String str) {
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

    /* renamed from: A */
    public final HttpURLConnection m11918A(DataSpec mVar) {
        HttpURLConnection B;
        DataSpec mVar2 = mVar;
        URL url = new URL(mVar2.f23474a.toString());
        int i = mVar2.f23476c;
        byte[] bArr = mVar2.f23477d;
        long j = mVar2.f23479f;
        long j2 = mVar2.f23480g;
        int i2 = 1;
        boolean c = mVar2.m1882c(1);
        if (!this.f1861e) {
            return m11917B(url, i, bArr, j, j2, c, true, mVar2.f23478e);
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i3 <= 20) {
                byte[] bArr2 = bArr;
                long j3 = j;
                byte[] bArr3 = bArr;
                int i5 = i2;
                long j4 = j2;
                j2 = j2;
                j = j;
                B = m11917B(url, i, bArr2, j3, j4, c, false, mVar2.f23478e);
                int responseCode = B.getResponseCode();
                String headerField = B.getHeaderField("Location");
                if ((i == i5 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    B.disconnect();
                    url = m11914z(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    B.disconnect();
                    bArr3 = null;
                    url = m11914z(url, headerField);
                    i = i5;
                }
                i3 = i4;
                i2 = i5;
                bArr = bArr3;
                mVar2 = mVar;
            } else {
                throw new NoRouteToHostException(outline.m3609p(31, "Too many redirects: ", i4));
            }
        }
        return B;
    }

    /* renamed from: B */
    public final HttpURLConnection m11917B(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f1862f);
        httpURLConnection.setReadTimeout(this.f1863g);
        HashMap hashMap = new HashMap();
        HttpDataSource.C6141g gVar = this.f1865i;
        if (gVar != null) {
            hashMap.putAll(gVar.m1857b());
        }
        hashMap.putAll(this.f1866j.m1857b());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String a = HttpUtil.m1856a(j, j2);
        if (a != null) {
            httpURLConnection.setRequestProperty("Range", a);
        }
        String str = this.f1864h;
        if (str != null) {
            httpURLConnection.setRequestProperty("User-Agent", str);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(DataSpec.m1883b(i));
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
        if (r13 != 0) goto L20;
     */
    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo226a(tencent.p712w6.DataSpec r17) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.DefaultHttpDataSource.mo226a(tencent.w6.m):long");
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.f1873q;
            if (j != -1) {
                long j2 = j - this.f1874r;
                if (j2 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j2);
            }
            InputStream inputStream = this.f1870n;
            int i3 = C6958m0.f26345a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.f1874r += read;
                m1888u(read);
                return read;
            }
            return -1;
        } catch (IOException e) {
            DataSpec mVar = this.f1868l;
            int i4 = C6958m0.f26345a;
            throw new HttpDataSource.C6138d(e, mVar, 2);
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        try {
            InputStream inputStream = this.f1870n;
            if (inputStream != null) {
                long j = this.f1873q;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.f1874r;
                }
                m11916C(this.f1869m, j2);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    DataSpec mVar = this.f1868l;
                    int i = C6958m0.f26345a;
                    throw new HttpDataSource.C6138d(e, mVar, 3);
                }
            }
        } finally {
            this.f1870n = null;
            m11915y();
            if (this.f1871o) {
                this.f1871o = false;
                m1887v();
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        HttpURLConnection httpURLConnection = this.f1869m;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        HttpURLConnection httpURLConnection = this.f1869m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* renamed from: y */
    public final void m11915y() {
        HttpURLConnection httpURLConnection = this.f1869m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m585b("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f1869m = null;
        }
    }
}
