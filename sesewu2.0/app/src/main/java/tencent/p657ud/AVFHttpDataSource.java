package tencent.p657ud;

import android.net.Uri;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.commonsdk.proguard.UMCommonContent;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import tencent.p060b9.Predicate;
import tencent.p127dc.AppConst;
import tencent.p444nh.LSJUtil;
import tencent.p583s1.outline;
import tencent.p712w6.BaseDataSource;
import tencent.p712w6.DataSpec;
import tencent.p712w6.HttpDataSource;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.ud.d */
/* loaded from: classes.dex */
public class AVFHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* renamed from: v */
    public static final Pattern f21356v = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: e */
    public final boolean f21357e;

    /* renamed from: f */
    public final int f21358f;

    /* renamed from: g */
    public final int f21359g;

    /* renamed from: h */
    public final String f21360h;

    /* renamed from: i */
    public final HttpDataSource.C6141g f21361i;

    /* renamed from: l */
    public DataSpec f21364l;

    /* renamed from: m */
    public HttpURLConnection f21365m;

    /* renamed from: n */
    public InputStream f21366n;

    /* renamed from: o */
    public byte[] f21367o;

    /* renamed from: p */
    public boolean f21368p;

    /* renamed from: q */
    public int f21369q;

    /* renamed from: r */
    public long f21370r;

    /* renamed from: s */
    public long f21371s;

    /* renamed from: t */
    public long f21372t;

    /* renamed from: u */
    public long f21373u;

    /* renamed from: k */
    public Predicate<String> f21363k = null;

    /* renamed from: j */
    public final HttpDataSource.C6141g f21362j = new HttpDataSource.C6141g();

    /* compiled from: AVFHttpDataSource.java */
    /* renamed from: tencent.ud.d$b */
    /* loaded from: classes.dex */
    public static final class C5591b implements HttpDataSource.AbstractC6137c {

        /* renamed from: b */
        public String f21375b;

        /* renamed from: a */
        public final HttpDataSource.C6141g f21374a = new HttpDataSource.C6141g();

        /* renamed from: c */
        public int f21376c = 8000;

        /* renamed from: d */
        public int f21377d = 8000;

        /* renamed from: a */
        public AVFHttpDataSource createDataSource() {
            return new AVFHttpDataSource(this.f21375b, this.f21376c, this.f21377d, false, this.f21374a, null, null);
        }

        @Override // tencent.p712w6.HttpDataSource.AbstractC6137c
        public HttpDataSource.AbstractC6137c setDefaultRequestProperties(Map map) {
            this.f21374a.m1858a(map);
            return this;
        }
    }

    public AVFHttpDataSource(String str, int i, int i2, boolean z, HttpDataSource.C6141g gVar, Predicate fVar, C5590a aVar) {
        super(true);
        this.f21360h = str;
        this.f21358f = i;
        this.f21359g = i2;
        this.f21357e = z;
        this.f21361i = gVar;
    }

    /* renamed from: C */
    public static void m3052C(HttpURLConnection httpURLConnection, long j) {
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
    public static URL m3049z(URL url, String str) {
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
    public final HttpURLConnection m3054A(DataSpec mVar) {
        HttpURLConnection B;
        DataSpec mVar2 = mVar;
        URL url = new URL(mVar2.f23474a.toString());
        int i = mVar2.f23476c;
        byte[] bArr = mVar2.f23477d;
        long j = mVar2.f23479f;
        long j2 = mVar2.f23480g;
        int i2 = 1;
        boolean c = mVar2.m1882c(1);
        if (!this.f21357e) {
            return m3053B(url, i, bArr, j, j2, c, true, mVar2.f23478e);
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
                B = m3053B(url, i, bArr2, j3, j4, c, false, mVar2.f23478e);
                int responseCode = B.getResponseCode();
                String headerField = B.getHeaderField("Location");
                if ((i == i5 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    B.disconnect();
                    url = m3049z(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    B.disconnect();
                    bArr3 = null;
                    url = m3049z(url, headerField);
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
    public final HttpURLConnection m3053B(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f21358f);
        httpURLConnection.setReadTimeout(this.f21359g);
        HashMap hashMap = new HashMap();
        HttpDataSource.C6141g gVar = this.f21361i;
        if (gVar != null) {
            hashMap.putAll(gVar.m1857b());
        }
        hashMap.putAll(this.f21362j.m1857b());
        hashMap.putAll(map);
        Pair<String, String> p = LSJUtil.m6744p();
        hashMap.put(UMCommonContent.f4355ar, (String) p.first);
        hashMap.put(UMCommonContent.f4353ap, (String) p.second);
        hashMap.put("aut", AppConst.f7504d);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                StringBuilder T = outline.m3646T(str);
                T.append((j + j2) - 1);
                str = T.toString();
            }
            httpURLConnection.setRequestProperty("Range", str);
        }
        String str2 = this.f21360h;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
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
    public final void m3051D() {
        if (this.f21372t != this.f21370r) {
            if (this.f21367o == null) {
                this.f21367o = new byte[RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT];
            }
            while (true) {
                long j = this.f21372t;
                long j2 = this.f21370r;
                if (j != j2) {
                    InputStream inputStream = this.f21366n;
                    int i = C6958m0.f26345a;
                    int read = inputStream.read(this.f21367o, 0, (int) Math.min(j2 - j, this.f21367o.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f21372t += read;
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
        throw new UnsupportedOperationException("Method not decompiled: tencent.p657ud.AVFHttpDataSource.mo226a(tencent.w6.m):long");
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        try {
            m3051D();
            if (i2 == 0) {
                return 0;
            }
            long j = this.f21371s;
            if (j != -1) {
                long j2 = j - this.f21373u;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                }
                return -1;
            }
            InputStream inputStream = this.f21366n;
            int i3 = C6958m0.f26345a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.f21373u += read;
                m1888u(read);
                return read;
            } else if (this.f21371s == -1) {
                return -1;
            } else {
                throw new EOFException();
            }
        } catch (IOException e) {
            DataSpec mVar = this.f21364l;
            int i4 = C6958m0.f26345a;
            throw new HttpDataSource.C6138d(e, mVar, 2);
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        try {
            InputStream inputStream = this.f21366n;
            if (inputStream != null) {
                HttpURLConnection httpURLConnection = this.f21365m;
                long j = this.f21371s;
                if (j != -1) {
                    j -= this.f21373u;
                }
                m3052C(httpURLConnection, j);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    DataSpec mVar = this.f21364l;
                    int i = C6958m0.f26345a;
                    throw new HttpDataSource.C6138d(e, mVar, 3);
                }
            }
        } finally {
            this.f21366n = null;
            m3050y();
            if (this.f21368p) {
                this.f21368p = false;
                m1887v();
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        HttpURLConnection httpURLConnection = this.f21365m;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        HttpURLConnection httpURLConnection = this.f21365m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* renamed from: y */
    public final void m3050y() {
        HttpURLConnection httpURLConnection = this.f21365m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m585b("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f21365m = null;
        }
    }
}
