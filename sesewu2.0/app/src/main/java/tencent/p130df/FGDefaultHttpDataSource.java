package tencent.p130df;

import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.regex.Pattern;
import tencent.p060b9.Predicate;
import tencent.p127dc.C1533i;
import tencent.p583s1.outline;
import tencent.p712w6.BaseDataSource;
import tencent.p712w6.DataSpec;
import tencent.p712w6.HttpDataSource;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.df.d */
/* loaded from: classes.dex */
public class FGDefaultHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* renamed from: v */
    public static final Pattern f7882v = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: e */
    public final boolean f7883e;

    /* renamed from: f */
    public final int f7884f;

    /* renamed from: g */
    public final int f7885g;

    /* renamed from: h */
    public final String f7886h;

    /* renamed from: i */
    public final HttpDataSource.C6141g f7887i;

    /* renamed from: l */
    public DataSpec f7890l;

    /* renamed from: m */
    public HttpURLConnection f7891m;

    /* renamed from: n */
    public InputStream f7892n;

    /* renamed from: o */
    public byte[] f7893o;

    /* renamed from: p */
    public boolean f7894p;

    /* renamed from: q */
    public int f7895q;

    /* renamed from: r */
    public long f7896r;

    /* renamed from: s */
    public long f7897s;

    /* renamed from: t */
    public long f7898t;

    /* renamed from: u */
    public long f7899u;

    /* renamed from: k */
    public Predicate<String> f7889k = null;

    /* renamed from: j */
    public final HttpDataSource.C6141g f7888j = new HttpDataSource.C6141g();

    /* compiled from: FGDefaultHttpDataSource.java */
    /* renamed from: tencent.df.d$b */
    /* loaded from: classes.dex */
    public static final class C1577b implements HttpDataSource.AbstractC6137c {

        /* renamed from: b */
        public String f7901b;

        /* renamed from: a */
        public final HttpDataSource.C6141g f7900a = new HttpDataSource.C6141g();

        /* renamed from: c */
        public int f7902c = 8000;

        /* renamed from: d */
        public int f7903d = 8000;

        /* renamed from: a */
        public FGDefaultHttpDataSource createDataSource() {
            return new FGDefaultHttpDataSource(this.f7901b, this.f7902c, this.f7903d, false, this.f7900a, null, null);
        }

        @Override // tencent.p712w6.HttpDataSource.AbstractC6137c
        public HttpDataSource.AbstractC6137c setDefaultRequestProperties(Map map) {
            this.f7900a.m1858a(map);
            return this;
        }
    }

    public FGDefaultHttpDataSource(String str, int i, int i2, boolean z, HttpDataSource.C6141g gVar, Predicate fVar, C1576a aVar) {
        super(true);
        this.f7886h = str;
        this.f7884f = i;
        this.f7885g = i2;
        this.f7883e = z;
        this.f7887i = gVar;
    }

    /* renamed from: C */
    public static void m9056C(HttpURLConnection httpURLConnection, long j) {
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
    public static URL m9053z(URL url, String str) {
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
    public final HttpURLConnection m9058A(DataSpec mVar) {
        HttpURLConnection B;
        DataSpec mVar2 = mVar;
        URL url = new URL(mVar2.f23474a.toString());
        int i = mVar2.f23476c;
        byte[] bArr = mVar2.f23477d;
        long j = mVar2.f23479f;
        long j2 = mVar2.f23480g;
        int i2 = 1;
        boolean c = mVar2.m1882c(1);
        if (!this.f7883e) {
            return m9057B(url, i, bArr, j, j2, c, true, mVar2.f23478e);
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
                B = m9057B(url, i, bArr2, j3, j4, c, false, mVar2.f23478e);
                int responseCode = B.getResponseCode();
                String headerField = B.getHeaderField("Location");
                if ((i == i5 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    B.disconnect();
                    url = m9053z(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    B.disconnect();
                    bArr3 = null;
                    url = m9053z(url, headerField);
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
    public final HttpURLConnection m9057B(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f7884f);
        httpURLConnection.setReadTimeout(this.f7885g);
        HashMap hashMap = new HashMap();
        HttpDataSource.C6141g gVar = this.f7887i;
        if (gVar != null) {
            hashMap.putAll(gVar.m1857b());
        }
        hashMap.putAll(this.f7888j.m1857b());
        hashMap.putAll(map);
        String url2 = url.toString();
        StringBuilder sb = new StringBuilder();
        sb.append((System.currentTimeMillis() / 1000) + 60);
        String str = "";
        sb.append(str);
        String sb2 = sb.toString();
        Random random = new Random();
        String str2 = str;
        for (int i2 = 0; i2 < 8; i2++) {
            String str3 = random.nextInt(2) % 2 == 0 ? "char" : "num";
            if ("char".equalsIgnoreCase(str3)) {
                int i3 = random.nextInt(2) % 2 == 0 ? 65 : 97;
                StringBuilder T = outline.m3646T(str2);
                T.append((char) (random.nextInt(26) + i3));
                str2 = T.toString();
            } else if ("num".equalsIgnoreCase(str3)) {
                StringBuilder T2 = outline.m3646T(str2);
                T2.append(String.valueOf(random.nextInt(10)));
                str2 = T2.toString();
            }
        }
        StringBuilder T3 = outline.m3646T("md5|");
        outline.m3602s0(T3, C1533i.f7602k, "|", sb2, "|");
        T3.append(str2);
        String sb3 = T3.toString();
        StringBuilder X = outline.m3642X("md5|", sb2, "|", str2, "|");
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(outline.m3661E(sb3, "|", url2).getBytes("UTF-8"));
            StringBuilder sb4 = new StringBuilder();
            for (int i4 = 0; i4 < digest.length; i4++) {
                int i5 = digest[i4];
                if (i5 < 0) {
                    i5 += 256;
                }
                if (i5 < 16) {
                    sb4.append("0");
                }
                sb4.append(Integer.toHexString(i5));
            }
            str = sb4.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        X.append(str);
        hashMap.put("X-JSL-API-AUTH", X.toString());
        hashMap.put("Referer", C1533i.f7603l);
        hashMap.put("User-Agent", "dd");
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str4 = "bytes=" + j + "-";
            if (j2 != -1) {
                StringBuilder T4 = outline.m3646T(str4);
                T4.append((j + j2) - 1);
                str4 = T4.toString();
            }
            httpURLConnection.setRequestProperty("Range", str4);
        }
        String str5 = this.f7886h;
        if (str5 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str5);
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

    /* renamed from: D */
    public final void m9055D() {
        if (this.f7898t != this.f7896r) {
            if (this.f7893o == null) {
                this.f7893o = new byte[RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT];
            }
            while (true) {
                long j = this.f7898t;
                long j2 = this.f7896r;
                if (j != j2) {
                    InputStream inputStream = this.f7892n;
                    int i = C6958m0.f26345a;
                    int read = inputStream.read(this.f7893o, 0, (int) Math.min(j2 - j, this.f7893o.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f7898t += read;
                        m1888u(read);
                    } else {
                        throw new EOFException();
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        if (r7 != 0) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0120  */
    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo226a(tencent.p712w6.DataSpec r20) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p130df.FGDefaultHttpDataSource.mo226a(tencent.w6.m):long");
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        try {
            m9055D();
            if (i2 == 0) {
                return 0;
            }
            long j = this.f7897s;
            if (j != -1) {
                long j2 = j - this.f7899u;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                }
                return -1;
            }
            InputStream inputStream = this.f7892n;
            int i3 = C6958m0.f26345a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.f7899u += read;
                m1888u(read);
                return read;
            } else if (this.f7897s == -1) {
                return -1;
            } else {
                throw new EOFException();
            }
        } catch (IOException e) {
            DataSpec mVar = this.f7890l;
            int i4 = C6958m0.f26345a;
            throw new HttpDataSource.C6138d(e, mVar, 2);
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        try {
            InputStream inputStream = this.f7892n;
            if (inputStream != null) {
                HttpURLConnection httpURLConnection = this.f7891m;
                long j = this.f7897s;
                if (j != -1) {
                    j -= this.f7899u;
                }
                m9056C(httpURLConnection, j);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    DataSpec mVar = this.f7890l;
                    int i = C6958m0.f26345a;
                    throw new HttpDataSource.C6138d(e, mVar, 3);
                }
            }
        } finally {
            this.f7892n = null;
            m9054y();
            if (this.f7894p) {
                this.f7894p = false;
                m1887v();
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        HttpURLConnection httpURLConnection = this.f7891m;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        HttpURLConnection httpURLConnection = this.f7891m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* renamed from: y */
    public final void m9054y() {
        HttpURLConnection httpURLConnection = this.f7891m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m585b("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f7891m = null;
        }
    }
}
