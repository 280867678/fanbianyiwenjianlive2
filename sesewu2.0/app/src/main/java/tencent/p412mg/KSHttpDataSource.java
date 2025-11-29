package tencent.p412mg;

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
import tencent.p127dc.C1543n;
import tencent.p583s1.outline;
import tencent.p712w6.BaseDataSource;
import tencent.p712w6.DataSpec;
import tencent.p712w6.HttpDataSource;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.mg.d */
/* loaded from: classes.dex */
public class KSHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* renamed from: v */
    public static final Pattern f13839v = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: e */
    public final boolean f13840e;

    /* renamed from: f */
    public final int f13841f;

    /* renamed from: g */
    public final int f13842g;

    /* renamed from: h */
    public final String f13843h;

    /* renamed from: i */
    public final HttpDataSource.C6141g f13844i;

    /* renamed from: l */
    public DataSpec f13847l;

    /* renamed from: m */
    public HttpURLConnection f13848m;

    /* renamed from: n */
    public InputStream f13849n;

    /* renamed from: o */
    public byte[] f13850o;

    /* renamed from: p */
    public boolean f13851p;

    /* renamed from: q */
    public int f13852q;

    /* renamed from: r */
    public long f13853r;

    /* renamed from: s */
    public long f13854s;

    /* renamed from: t */
    public long f13855t;

    /* renamed from: u */
    public long f13856u;

    /* renamed from: k */
    public Predicate<String> f13846k = null;

    /* renamed from: j */
    public final HttpDataSource.C6141g f13845j = new HttpDataSource.C6141g();

    /* compiled from: KSHttpDataSource.java */
    /* renamed from: tencent.mg.d$b */
    /* loaded from: classes.dex */
    public static final class C3242b implements HttpDataSource.AbstractC6137c {

        /* renamed from: b */
        public String f13858b;

        /* renamed from: a */
        public final HttpDataSource.C6141g f13857a = new HttpDataSource.C6141g();

        /* renamed from: c */
        public int f13859c = 8000;

        /* renamed from: d */
        public int f13860d = 8000;

        /* renamed from: a */
        public KSHttpDataSource createDataSource() {
            return new KSHttpDataSource(this.f13858b, this.f13859c, this.f13860d, false, this.f13857a, null, null);
        }

        @Override // tencent.p712w6.HttpDataSource.AbstractC6137c
        public HttpDataSource.AbstractC6137c setDefaultRequestProperties(Map map) {
            this.f13857a.m1858a(map);
            return this;
        }
    }

    public KSHttpDataSource(String str, int i, int i2, boolean z, HttpDataSource.C6141g gVar, Predicate fVar, C3241a aVar) {
        super(true);
        this.f13843h = str;
        this.f13841f = i;
        this.f13842g = i2;
        this.f13840e = z;
        this.f13844i = gVar;
    }

    /* renamed from: C */
    public static void m7027C(HttpURLConnection httpURLConnection, long j) {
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
    public static URL m7024z(URL url, String str) {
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
    public final HttpURLConnection m7029A(DataSpec mVar) {
        HttpURLConnection B;
        DataSpec mVar2 = mVar;
        URL url = new URL(mVar2.f23474a.toString());
        int i = mVar2.f23476c;
        byte[] bArr = mVar2.f23477d;
        long j = mVar2.f23479f;
        long j2 = mVar2.f23480g;
        int i2 = 1;
        boolean c = mVar2.m1882c(1);
        if (!this.f13840e) {
            return m7028B(url, i, bArr, j, j2, c, true, mVar2.f23478e);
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
                B = m7028B(url, i, bArr2, j3, j4, c, false, mVar2.f23478e);
                int responseCode = B.getResponseCode();
                String headerField = B.getHeaderField("Location");
                if ((i == i5 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    B.disconnect();
                    url = m7024z(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    B.disconnect();
                    bArr3 = null;
                    url = m7024z(url, headerField);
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
    public final HttpURLConnection m7028B(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f13841f);
        httpURLConnection.setReadTimeout(this.f13842g);
        HashMap hashMap = new HashMap();
        HttpDataSource.C6141g gVar = this.f13844i;
        if (gVar != null) {
            hashMap.putAll(gVar.m1857b());
        }
        hashMap.putAll(this.f13845j.m1857b());
        hashMap.putAll(map);
        String url2 = url.toString();
        String str = C1543n.f7651a;
        StringBuilder sb = new StringBuilder();
        sb.append((System.currentTimeMillis() / 1000) + 60);
        String str2 = "";
        sb.append(str2);
        String sb2 = sb.toString();
        Random random = new Random();
        String str3 = str2;
        for (int i2 = 0; i2 < 8; i2++) {
            String str4 = random.nextInt(2) % 2 == 0 ? "char" : "num";
            if ("char".equalsIgnoreCase(str4)) {
                int i3 = random.nextInt(2) % 2 == 0 ? 65 : 97;
                StringBuilder T = outline.m3646T(str3);
                T.append((char) (random.nextInt(26) + i3));
                str3 = T.toString();
            } else if ("num".equalsIgnoreCase(str4)) {
                StringBuilder T2 = outline.m3646T(str3);
                T2.append(String.valueOf(random.nextInt(10)));
                str3 = T2.toString();
            }
        }
        StringBuilder X = outline.m3642X("md5|", sb2, "|", str3, "|");
        String N = outline.m3652N(outline.m3642X("md5|", str, "|", sb2, "|"), str3, "|", url2);
        boolean z3 = true;
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(N.getBytes("UTF-8"));
            StringBuilder sb3 = new StringBuilder();
            int length = digest.length;
            for (int i4 = 0; i4 < length; i4++) {
                int i5 = digest[i4];
                if (i5 < 0) {
                    i5 += 256;
                }
                if (i5 < 16) {
                    sb3.append("0");
                }
                sb3.append(Integer.toHexString(i5 == 1 ? 1 : 0));
            }
            str2 = sb3.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        X.append(str2);
        hashMap.put("X-JSL-API-AUTH", X.toString());
        hashMap.put("Referer", C1543n.f7654d);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str5 = "bytes=" + j + "-";
            if (j2 != -1) {
                StringBuilder T3 = outline.m3646T(str5);
                T3.append((j + j2) - 1);
                str5 = T3.toString();
            }
            httpURLConnection.setRequestProperty("Range", str5);
        }
        String str6 = this.f13843h;
        if (str6 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str6);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        if (bArr == null) {
            z3 = false;
        }
        httpURLConnection.setDoOutput(z3);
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
    public final void m7026D() {
        if (this.f13855t != this.f13853r) {
            if (this.f13850o == null) {
                this.f13850o = new byte[RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT];
            }
            while (true) {
                long j = this.f13855t;
                long j2 = this.f13853r;
                if (j != j2) {
                    InputStream inputStream = this.f13849n;
                    int i = C6958m0.f26345a;
                    int read = inputStream.read(this.f13850o, 0, (int) Math.min(j2 - j, this.f13850o.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f13855t += read;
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
        throw new UnsupportedOperationException("Method not decompiled: tencent.p412mg.KSHttpDataSource.mo226a(tencent.w6.m):long");
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        try {
            m7026D();
            if (i2 == 0) {
                return 0;
            }
            long j = this.f13854s;
            if (j != -1) {
                long j2 = j - this.f13856u;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                }
                return -1;
            }
            InputStream inputStream = this.f13849n;
            int i3 = C6958m0.f26345a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.f13856u += read;
                m1888u(read);
                return read;
            } else if (this.f13854s == -1) {
                return -1;
            } else {
                throw new EOFException();
            }
        } catch (IOException e) {
            DataSpec mVar = this.f13847l;
            int i4 = C6958m0.f26345a;
            throw new HttpDataSource.C6138d(e, mVar, 2);
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        try {
            InputStream inputStream = this.f13849n;
            if (inputStream != null) {
                HttpURLConnection httpURLConnection = this.f13848m;
                long j = this.f13854s;
                if (j != -1) {
                    j -= this.f13856u;
                }
                m7027C(httpURLConnection, j);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    DataSpec mVar = this.f13847l;
                    int i = C6958m0.f26345a;
                    throw new HttpDataSource.C6138d(e, mVar, 3);
                }
            }
        } finally {
            this.f13849n = null;
            m7025y();
            if (this.f13851p) {
                this.f13851p = false;
                m1887v();
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        HttpURLConnection httpURLConnection = this.f13848m;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        HttpURLConnection httpURLConnection = this.f13848m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* renamed from: y */
    public final void m7025y() {
        HttpURLConnection httpURLConnection = this.f13848m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m585b("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f13848m = null;
        }
    }
}
