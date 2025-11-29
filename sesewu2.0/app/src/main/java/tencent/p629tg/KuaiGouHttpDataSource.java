package tencent.p629tg;

import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import tencent.p060b9.Predicate;
import tencent.p583s1.outline;
import tencent.p712w6.BaseDataSource;
import tencent.p712w6.DataSpec;
import tencent.p712w6.HttpDataSource;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.tg.d */
/* loaded from: classes.dex */
public class KuaiGouHttpDataSource extends BaseDataSource implements HttpDataSource {

    /* renamed from: v */
    public static final Pattern f20741v = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: e */
    public final boolean f20742e;

    /* renamed from: f */
    public final int f20743f;

    /* renamed from: g */
    public final int f20744g;

    /* renamed from: h */
    public final String f20745h;

    /* renamed from: i */
    public final HttpDataSource.C6141g f20746i;

    /* renamed from: l */
    public DataSpec f20749l;

    /* renamed from: m */
    public HttpURLConnection f20750m;

    /* renamed from: n */
    public InputStream f20751n;

    /* renamed from: o */
    public byte[] f20752o;

    /* renamed from: p */
    public boolean f20753p;

    /* renamed from: q */
    public int f20754q;

    /* renamed from: r */
    public long f20755r;

    /* renamed from: s */
    public long f20756s;

    /* renamed from: t */
    public long f20757t;

    /* renamed from: u */
    public long f20758u;

    /* renamed from: k */
    public Predicate<String> f20748k = null;

    /* renamed from: j */
    public final HttpDataSource.C6141g f20747j = new HttpDataSource.C6141g();

    /* compiled from: KuaiGouHttpDataSource.java */
    /* renamed from: tencent.tg.d$b */
    /* loaded from: classes.dex */
    public static final class C5479b implements HttpDataSource.AbstractC6137c {

        /* renamed from: b */
        public String f20760b;

        /* renamed from: a */
        public final HttpDataSource.C6141g f20759a = new HttpDataSource.C6141g();

        /* renamed from: c */
        public int f20761c = 8000;

        /* renamed from: d */
        public int f20762d = 8000;

        /* renamed from: a */
        public KuaiGouHttpDataSource createDataSource() {
            return new KuaiGouHttpDataSource(this.f20760b, this.f20761c, this.f20762d, false, this.f20759a, null, null);
        }

        @Override // tencent.p712w6.HttpDataSource.AbstractC6137c
        public HttpDataSource.AbstractC6137c setDefaultRequestProperties(Map map) {
            this.f20759a.m1858a(map);
            return this;
        }
    }

    public KuaiGouHttpDataSource(String str, int i, int i2, boolean z, HttpDataSource.C6141g gVar, Predicate fVar, C5478a aVar) {
        super(true);
        this.f20745h = str;
        this.f20743f = i;
        this.f20744g = i2;
        this.f20742e = z;
        this.f20746i = gVar;
    }

    /* renamed from: C */
    public static void m3316C(HttpURLConnection httpURLConnection, long j) {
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
    public static URL m3313z(URL url, String str) {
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
    public final HttpURLConnection m3318A(DataSpec mVar) {
        HttpURLConnection B;
        DataSpec mVar2 = mVar;
        URL url = new URL(mVar2.f23474a.toString());
        int i = mVar2.f23476c;
        byte[] bArr = mVar2.f23477d;
        long j = mVar2.f23479f;
        long j2 = mVar2.f23480g;
        int i2 = 1;
        boolean c = mVar2.m1882c(1);
        if (!this.f20742e) {
            return m3317B(url, i, bArr, j, j2, c, true, mVar2.f23478e);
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
                B = m3317B(url, i, bArr2, j3, j4, c, false, mVar2.f23478e);
                int responseCode = B.getResponseCode();
                String headerField = B.getHeaderField("Location");
                if ((i == i5 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                    B.disconnect();
                    url = m3313z(url, headerField);
                } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                } else {
                    B.disconnect();
                    bArr3 = null;
                    url = m3313z(url, headerField);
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

    /* JADX WARN: Removed duplicated region for block: B:49:0x0140 A[LOOP:2: B:47:0x013a->B:49:0x0140, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cc  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.net.HttpURLConnection m3317B(java.net.URL r17, int r18, byte[] r19, long r20, long r22, boolean r24, boolean r25, java.util.Map<java.lang.String, java.lang.String> r26) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p629tg.KuaiGouHttpDataSource.m3317B(java.net.URL, int, byte[], long, long, boolean, boolean, java.util.Map):java.net.HttpURLConnection");
    }

    /* renamed from: D */
    public final void m3315D() {
        if (this.f20757t != this.f20755r) {
            if (this.f20752o == null) {
                this.f20752o = new byte[RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT];
            }
            while (true) {
                long j = this.f20757t;
                long j2 = this.f20755r;
                if (j != j2) {
                    InputStream inputStream = this.f20751n;
                    int i = C6958m0.f26345a;
                    int read = inputStream.read(this.f20752o, 0, (int) Math.min(j2 - j, this.f20752o.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f20757t += read;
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
        throw new UnsupportedOperationException("Method not decompiled: tencent.p629tg.KuaiGouHttpDataSource.mo226a(tencent.w6.m):long");
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        try {
            m3315D();
            if (i2 == 0) {
                return 0;
            }
            long j = this.f20756s;
            if (j != -1) {
                long j2 = j - this.f20758u;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                }
                return -1;
            }
            InputStream inputStream = this.f20751n;
            int i3 = C6958m0.f26345a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.f20758u += read;
                m1888u(read);
                return read;
            } else if (this.f20756s == -1) {
                return -1;
            } else {
                throw new EOFException();
            }
        } catch (IOException e) {
            DataSpec mVar = this.f20749l;
            int i4 = C6958m0.f26345a;
            throw new HttpDataSource.C6138d(e, mVar, 2);
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        try {
            InputStream inputStream = this.f20751n;
            if (inputStream != null) {
                HttpURLConnection httpURLConnection = this.f20750m;
                long j = this.f20756s;
                if (j != -1) {
                    j -= this.f20758u;
                }
                m3316C(httpURLConnection, j);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    DataSpec mVar = this.f20749l;
                    int i = C6958m0.f26345a;
                    throw new HttpDataSource.C6138d(e, mVar, 3);
                }
            }
        } finally {
            this.f20751n = null;
            m3314y();
            if (this.f20753p) {
                this.f20753p = false;
                m1887v();
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        HttpURLConnection httpURLConnection = this.f20750m;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        HttpURLConnection httpURLConnection = this.f20750m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* renamed from: y */
    public final void m3314y() {
        HttpURLConnection httpURLConnection = this.f20750m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m585b("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f20750m = null;
        }
    }
}
