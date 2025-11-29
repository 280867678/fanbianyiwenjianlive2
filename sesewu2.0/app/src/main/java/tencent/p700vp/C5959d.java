package tencent.p700vp;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import tencent.p583s1.outline;
import tencent.p712w6.BaseDataSource;
import tencent.p712w6.DataSpec;
import tencent.p712w6.HttpDataSource;
import tencent.p712w6.HttpUtil;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: SSLIgnoreDefaultHttpDataSource.java */
/* renamed from: tencent.vp.d */
/* loaded from: classes.dex */
public class C5959d extends BaseDataSource implements HttpDataSource {

    /* renamed from: e */
    public final boolean f22748e;

    /* renamed from: f */
    public final int f22749f;

    /* renamed from: g */
    public final int f22750g;

    /* renamed from: h */
    public final String f22751h;

    /* renamed from: i */
    public final HttpDataSource.C6141g f22752i;

    /* renamed from: j */
    public final HttpDataSource.C6141g f22753j = new HttpDataSource.C6141g();

    /* renamed from: k */
    public DataSpec f22754k;

    /* renamed from: l */
    public HttpURLConnection f22755l;

    /* renamed from: m */
    public InputStream f22756m;

    /* renamed from: n */
    public boolean f22757n;

    /* renamed from: o */
    public int f22758o;

    /* renamed from: p */
    public long f22759p;

    /* renamed from: q */
    public long f22760q;

    @Deprecated
    public C5959d(String str, int i, int i2, boolean z, HttpDataSource.C6141g gVar) {
        super(true);
        this.f22751h = str;
        this.f22749f = i;
        this.f22750g = i2;
        this.f22748e = z;
        this.f22752i = gVar;
    }

    /* renamed from: C */
    public static void m2167C(HttpURLConnection httpURLConnection, long j) {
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
    public static URL m2165z(URL url, String str) {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if ("https".equals(protocol) || "http".equals(protocol)) {
                return url2;
            }
            throw new ProtocolException(outline.m3662D("Unsupported protocol redirect: ", protocol));
        }
        throw new ProtocolException("Null location redirect");
    }

    /* renamed from: A */
    public final HttpURLConnection m2169A(DataSpec mVar) {
        HttpURLConnection B;
        DataSpec mVar2 = mVar;
        URL url = new URL(mVar2.f23474a.toString());
        int i = mVar2.f23476c;
        byte[] bArr = mVar2.f23477d;
        long j = mVar2.f23479f;
        long j2 = mVar2.f23480g;
        int i2 = 1;
        boolean c = mVar2.m1882c(1);
        if (!this.f22748e) {
            return m2168B(url, i, bArr, j, j2, c, true, mVar2.f23478e);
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
                B = m2168B(url, i, bArr2, j3, j4, c, false, mVar2.f23478e);
                int responseCode = B.getResponseCode();
                String headerField = B.getHeaderField("Location");
                if ((i == i5 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    B.disconnect();
                    url = m2165z(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    B.disconnect();
                    bArr3 = null;
                    url = m2165z(url, headerField);
                    i = i5;
                }
                i3 = i4;
                i2 = i5;
                bArr = bArr3;
                mVar2 = mVar;
            } else {
                throw new NoRouteToHostException(outline.m3595w("Too many redirects: ", i4));
            }
        }
        return B;
    }

    /* renamed from: B */
    public final HttpURLConnection m2168B(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpsURLConnection httpsURLConnection;
        boolean z3 = false;
        if (url.getProtocol().endsWith("https")) {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
            httpsURLConnection2.setHostnameVerifier(new SSLIgnoreDefaultHttpDataSource(this));
            TrustManager[] trustManagerArr = {new C5957b(this)};
            try {
                SSLContext sSLContext = SSLContext.getInstance("SSL");
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                httpsURLConnection2.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection2.setHostnameVerifier(new C5958c(this));
                httpsURLConnection = httpsURLConnection2;
            } catch (KeyManagementException e) {
                e.printStackTrace();
                httpsURLConnection = httpsURLConnection2;
            } catch (NoSuchAlgorithmException e2) {
                e2.printStackTrace();
                httpsURLConnection = httpsURLConnection2;
            }
        } else {
            httpsURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpsURLConnection.setConnectTimeout(this.f22749f);
        httpsURLConnection.setReadTimeout(this.f22750g);
        HashMap hashMap = new HashMap();
        HttpDataSource.C6141g gVar = this.f22752i;
        if (gVar != null) {
            hashMap.putAll(gVar.m1857b());
        }
        hashMap.putAll(this.f22753j.m1857b());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String a = HttpUtil.m1856a(j, j2);
        if (a != null) {
            httpsURLConnection.setRequestProperty("Range", a);
        }
        String str = this.f22751h;
        if (str != null) {
            httpsURLConnection.setRequestProperty("User-Agent", str);
        }
        httpsURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpsURLConnection.setInstanceFollowRedirects(z2);
        if (bArr != null) {
            z3 = true;
        }
        httpsURLConnection.setDoOutput(z3);
        httpsURLConnection.setRequestMethod(DataSpec.m1883b(i));
        if (bArr != null) {
            httpsURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpsURLConnection.connect();
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpsURLConnection.connect();
        }
        return httpsURLConnection;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
        if (r13 != 0) goto L14;
     */
    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo226a(tencent.p712w6.DataSpec r17) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p700vp.C5959d.mo226a(tencent.w6.m):long");
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.f22759p;
            if (j != -1) {
                long j2 = j - this.f22760q;
                if (j2 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j2);
            }
            InputStream inputStream = this.f22756m;
            int i3 = C6958m0.f26345a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.f22760q += read;
                m1888u(read);
                return read;
            }
            return -1;
        } catch (IOException e) {
            DataSpec mVar = this.f22754k;
            int i4 = C6958m0.f26345a;
            throw new HttpDataSource.C6138d(e, mVar, 2);
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        try {
            InputStream inputStream = this.f22756m;
            if (inputStream != null) {
                long j = this.f22759p;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.f22760q;
                }
                m2167C(this.f22755l, j2);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    DataSpec mVar = this.f22754k;
                    int i = C6958m0.f26345a;
                    throw new HttpDataSource.C6138d(e, mVar, 3);
                }
            }
        } finally {
            this.f22756m = null;
            m2166y();
            if (this.f22757n) {
                this.f22757n = false;
                m1887v();
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        HttpURLConnection httpURLConnection = this.f22755l;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        HttpURLConnection httpURLConnection = this.f22755l;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* renamed from: y */
    public final void m2166y() {
        HttpURLConnection httpURLConnection = this.f22755l;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m585b("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f22755l = null;
        }
    }
}
