package com.download.library;

import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.efs.sdk.base.Constants;
import com.just.agentweb.AgentWebPermissions;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.download.library.l */
/* loaded from: classes.dex */
public class C4098l extends C4073a implements AbstractC4103n {

    /* renamed from: c */
    protected static final SparseArray<String> f15246c;

    /* renamed from: e */
    protected volatile C4096k f15248e;

    /* renamed from: m */
    protected volatile Throwable f15256m;

    /* renamed from: b */
    private static final String f15245b = "Download-" + C4098l.class.getSimpleName();

    /* renamed from: d */
    private static final Handler f15247d = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    private volatile long f15249f = 0;

    /* renamed from: g */
    protected volatile long f15250g = -1;

    /* renamed from: h */
    private long f15251h = 0;

    /* renamed from: i */
    private long f15252i = 0;

    /* renamed from: j */
    private long f15253j = 0;

    /* renamed from: k */
    private volatile long f15254k = 0;

    /* renamed from: l */
    private volatile long f15255l = 0;

    /* renamed from: n */
    protected long f15257n = Long.MAX_VALUE;

    /* renamed from: o */
    protected long f15258o = 10000;

    /* renamed from: p */
    protected volatile boolean f15259p = false;

    /* renamed from: q */
    protected boolean f15260q = false;

    /* renamed from: r */
    protected boolean f15261r = false;

    /* renamed from: s */
    private StringBuffer f15262s = new StringBuffer();

    /* renamed from: com.download.library.l$a */
    /* loaded from: classes.dex */
    public class RunnableC4099a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C4096k f15263a;

        RunnableC4099a(C4096k c4096k) {
            C4098l.this = r1;
            this.f15263a = c4096k;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4081f m13760E = this.f15263a.m13760E();
            C4096k c4096k = this.f15263a;
            m13760E.onStart(c4096k.f15278g, c4096k.f15282k, c4096k.f15279h, c4096k.f15281j, c4096k.f15237w, c4096k);
        }
    }

    /* renamed from: com.download.library.l$b */
    /* loaded from: classes.dex */
    public final class C4100b extends RandomAccessFile {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4100b(File file) {
            super(file, "rw");
            C4098l.this = r1;
        }

        @Override // java.io.RandomAccessFile, java.io.DataOutput
        public void write(byte[] bArr, int i, int i2) {
            super.write(bArr, i, i2);
            C4098l.this.f15249f += i2;
            C4096k c4096k = C4098l.this.f15248e;
            if (c4096k != null) {
                c4096k.m13726q0(C4098l.this.f15251h + C4098l.this.f15249f);
            }
            C4098l.this.m13690t();
        }
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>(13);
        f15246c = sparseArray;
        sparseArray.append(1024, "Network connection error . ");
        sparseArray.append(1025, "Response code non-200 or non-206 . ");
        sparseArray.append(1026, "Insufficient memory space . ");
        sparseArray.append(1031, "Shutdown . ");
        sparseArray.append(1027, "Download time is overtime . ");
        sparseArray.append(1030, "The user canceled the download . ");
        sparseArray.append(1040, "Resource not found . ");
        sparseArray.append(1028, "paused . ");
        sparseArray.append(1033, "IO Error . ");
        sparseArray.append(1283, "Service Unavailable . ");
        sparseArray.append(1032, "Too many redirects . ");
        sparseArray.append(1041, "Md5 check fails . ");
        sparseArray.append(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, "Download successful . ");
    }

    protected C4098l() {
    }

    /* renamed from: A */
    private final void m13710A(HttpURLConnection httpURLConnection) {
        C4096k c4096k = this.f15248e;
        if (TextUtils.isEmpty(c4096k.m13669d())) {
            c4096k.m13739d0(httpURLConnection.getHeaderField("Content-Disposition"));
            String m13620p = C4116u.m13618r().m13620p(c4096k.m13669d());
            if (!TextUtils.isEmpty(m13620p) && !c4096k.m13758G().getName().equals(m13620p)) {
                File file = new File(c4096k.m13758G().getParent(), m13620p);
                if (file.exists()) {
                    c4096k.m13729n0(file);
                    m13708C();
                } else {
                    File m13758G = c4096k.m13758G();
                    if (c4096k.m13758G().renameTo(file)) {
                        c4096k.m13729n0(file);
                        m13708C();
                        StringBuffer stringBuffer = this.f15262s;
                        stringBuffer.append("origin=");
                        stringBuffer.append(m13758G.getName());
                        stringBuffer.append(" rename=");
                        stringBuffer.append(file.getName());
                        stringBuffer.append("\n");
                        m13758G.delete();
                    }
                }
            }
        }
        if (TextUtils.isEmpty(c4096k.m13663j())) {
            c4096k.m13725r0(httpURLConnection.getHeaderField("Content-Type"));
        }
        if (TextUtils.isEmpty(c4096k.m13660m())) {
            String headerField = httpURLConnection.getHeaderField("User-Agent");
            if (headerField == null) {
                headerField = "";
            }
            c4096k.m13766A0(headerField);
        }
        c4096k.m13738e0(m13692r(httpURLConnection, "Content-Length"));
        m13689u();
    }

    /* renamed from: B */
    private int m13709B(InputStream inputStream, RandomAccessFile randomAccessFile, boolean z) {
        int i;
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        C4096k c4096k = this.f15248e;
        this.f15249f = 0L;
        try {
            if (z) {
                randomAccessFile.seek(randomAccessFile.length());
            } else {
                randomAccessFile.seek(0L);
                this.f15251h = 0L;
            }
            while (!c4096k.m13749P() && !c4096k.m13746T() && !c4096k.m13750O()) {
                try {
                    int read = bufferedInputStream.read(bArr, 0, 8192);
                    if (read != -1) {
                        randomAccessFile.write(bArr, 0, read);
                        if (SystemClock.elapsedRealtime() - this.f15254k > this.f15257n) {
                            this.f15248e.m13765B();
                            i = 1027;
                            break;
                        }
                    } else {
                        break;
                    }
                } catch (IOException e) {
                    c4096k.m13765B();
                    throw e;
                }
            }
            if (c4096k.m13749P()) {
                c4096k.m13745X();
            } else if (!c4096k.m13750O()) {
                if (c4096k.m13746T()) {
                    i = 1030;
                } else {
                    if (!TextUtils.isEmpty(c4096k.m13662k())) {
                        this.f15248e.m13730m0(C4116u.m13618r().m13639A(this.f15248e.f15239y));
                        if (!c4096k.m13662k().equalsIgnoreCase(c4096k.mo13665h())) {
                            c4096k.m13765B();
                            i = 1041;
                        }
                    }
                    m13688v();
                    c4096k.m13764B0();
                    i = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                }
                return i;
            }
            return 1028;
        } finally {
            m13699k(randomAccessFile);
            m13699k(bufferedInputStream);
            m13699k(inputStream);
        }
    }

    /* renamed from: C */
    private void m13708C() {
        C4096k c4096k = this.f15248e;
        C4083h c4083h = c4096k.f15234S;
        if (c4083h != null) {
            c4083h.m13785s(c4096k);
        }
    }

    /* renamed from: i */
    private boolean m13701i() {
        C4096k c4096k = this.f15248e;
        return !c4096k.m13656r() ? C4116u.m13618r().m13634b(c4096k.m13761D()) : C4116u.m13618r().m13635a(c4096k.m13761D());
    }

    /* renamed from: j */
    private boolean m13700j() {
        C4096k c4096k = this.f15248e;
        if (c4096k.m13753L() - c4096k.m13758G().length() > m13694p() - 104857600) {
            C4116u.m13618r().m13610z(f15245b, " 空间不足");
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public static AbstractC4103n m13698l(C4096k c4096k) {
        C4098l c4098l = new C4098l();
        c4098l.f15248e = c4096k;
        c4098l.f15250g = c4096k.m13753L();
        c4098l.f15257n = c4096k.m13666g();
        c4098l.f15258o = c4096k.m13670c();
        c4098l.f15261r = c4096k.m13654t();
        c4098l.f15259p = c4096k.m13657q() || c4096k.m13759F() != null;
        return c4098l;
    }

    /* renamed from: m */
    private HttpURLConnection m13697m(URL url) {
        C4096k c4096k = this.f15248e;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout((int) this.f15258o);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout((int) c4096k.m13671b());
        httpURLConnection.setRequestProperty("Accept", "*/*");
        httpURLConnection.setRequestProperty("Accept-Encoding", "deflate,gzip");
        return httpURLConnection;
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x03f7, code lost:
        if (r0 == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03f9, code lost:
        r23.f15250g = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0415, code lost:
        r4.m13713y0(r23.f15250g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x041a, code lost:
        if (r0 != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0420, code lost:
        if (m13700j() != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0422, code lost:
        r4.m13765B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0425, code lost:
        r7.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0428, code lost:
        return 1026;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0429, code lost:
        m13685y(r7);
        r4.m13713y0(r23.f15250g);
        r0 = r23.f15262s;
        r0.append("totals=");
        r0.append(r23.f15250g);
        r0.append("\n");
        r0 = m13709B(m13691s(r7), new com.download.library.C4098l.C4100b(r4.m13758G()), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0452, code lost:
        r7.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0455, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0408, code lost:
        if (r4.m13758G().length() < r9) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x040a, code lost:
        r23.f15250g = r9;
        r4.m13764B0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x040f, code lost:
        r7.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0414, code lost:
        return tv.danmaku.ijk.media.player.IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074 A[Catch: all -> 0x0464, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0464, blocks: (B:8:0x0034, B:10:0x0043, B:11:0x0046, B:13:0x004a, B:15:0x0051, B:16:0x0065, B:179:0x006d, B:18:0x0074, B:20:0x007e, B:23:0x009c, B:29:0x00b6, B:33:0x00eb, B:67:0x011e, B:70:0x0127, B:74:0x012e, B:76:0x0134, B:49:0x015b, B:62:0x0167, B:51:0x016e, B:53:0x0187, B:54:0x018c, B:58:0x01b4, B:86:0x01bd, B:90:0x01f2, B:92:0x01fa, B:93:0x0205, B:95:0x020d, B:97:0x021c, B:100:0x0255, B:102:0x0260, B:105:0x0267, B:165:0x02c2, B:111:0x02f1, B:113:0x02f7, B:116:0x0310, B:118:0x031c, B:138:0x0343, B:122:0x0354, B:123:0x035f, B:127:0x036a, B:129:0x039e, B:131:0x03a6, B:133:0x03c7, B:135:0x03cb, B:141:0x03cf, B:143:0x03db, B:146:0x03f9, B:147:0x0415, B:149:0x041c, B:151:0x0422, B:154:0x0429, B:157:0x03fe, B:159:0x040a, B:185:0x0057, B:186:0x0058, B:188:0x0062, B:192:0x0458, B:198:0x0459, B:22:0x008a), top: B:7:0x0034 }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m13696n() {
        String str;
        File m13758G;
        String str2 = "range not satisfiable .";
        C4096k c4096k = this.f15248e;
        c4096k.m13762C0(this.f15254k);
        c4096k.m13744Y();
        HttpURLConnection httpURLConnection = null;
        URL url = TextUtils.isEmpty(c4096k.f15228M) ? new URL(c4096k.m13661l()) : new URL(c4096k.m13755J());
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i > 7) {
                c4096k.m13765B();
                return 1032;
            }
            try {
                StringBuffer stringBuffer = this.f15262s;
                stringBuffer.append("redirectionCount=");
                stringBuffer.append(i2);
                stringBuffer.append("\n");
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (c4096k.f15226K <= 0) {
                    httpURLConnection = m13697m(url);
                    m13684z(c4096k, httpURLConnection);
                    try {
                        httpURLConnection.connect();
                        if (!c4096k.m13749P()) {
                            c4096k.m13745X();
                            httpURLConnection.disconnect();
                            return 1028;
                        } else if (c4096k.m13750O()) {
                            httpURLConnection.disconnect();
                            return 1028;
                        } else if (c4096k.m13746T()) {
                            httpURLConnection.disconnect();
                            return 1030;
                        } else {
                            boolean equalsIgnoreCase = "chunked".equalsIgnoreCase(httpURLConnection.getHeaderField("Transfer-Encoding"));
                            long m13692r = m13692r(httpURLConnection, "Content-Length");
                            boolean z = m13692r > 0;
                            boolean z2 = (equalsIgnoreCase && z) || (!equalsIgnoreCase && !z);
                            int responseCode = httpURLConnection.getResponseCode();
                            C4116u m13618r = C4116u.m13618r();
                            String str3 = f15245b;
                            m13618r.m13611y(str3, "responseCode:" + responseCode);
                            StringBuffer stringBuffer2 = this.f15262s;
                            stringBuffer2.append("responseCode=");
                            stringBuffer2.append(responseCode);
                            stringBuffer2.append("\n");
                            if (responseCode == 206 && !z) {
                                c4096k.m13764B0();
                                httpURLConnection.disconnect();
                                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                            }
                            if (responseCode == 200) {
                                str = str2;
                                if (z2) {
                                    C4116u.m13618r().m13610z(str3, " error , giving up ,  EncodingChunked:" + equalsIgnoreCase + "  hasLength:" + z + " response length:" + m13692r + " responseCode:" + responseCode);
                                    c4096k.m13765B();
                                    httpURLConnection.disconnect();
                                    return 1033;
                                }
                                this.f15250g = m13692r;
                                if (c4096k.f15226K <= 0) {
                                    m13710A(httpURLConnection);
                                    c4096k.f15226K++;
                                    if (c4096k.m13758G().length() > 0 && !equalsIgnoreCase) {
                                        if (c4096k.m13758G().length() == m13692r) {
                                            int mo13653a = C4116u.m13618r().m13622n().mo13653a(c4096k.m13661l(), c4096k.m13758G(), c4096k.m13662k(), C4116u.m13618r().m13639A(c4096k.m13758G()));
                                            if (mo13653a == 1) {
                                                this.f15251h = m13692r;
                                                m13687w(1);
                                                c4096k.m13764B0();
                                                httpURLConnection.disconnect();
                                                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                                            } else if (mo13653a == 2) {
                                                c4096k.m13758G().delete();
                                                m13758G = c4096k.m13758G();
                                                m13758G.createNewFile();
                                            } else {
                                                for (int i3 = 1; i3 < Integer.MAX_VALUE; i3++) {
                                                    File file = new File(c4096k.m13758G().getParent(), "(" + i3 + ")" + c4096k.m13758G().getName());
                                                    if (!file.exists()) {
                                                        file.createNewFile();
                                                    } else if (file.length() >= m13692r) {
                                                        C4116u.m13618r().m13611y(f15245b, "rename download , targetFile exists:" + file.getName());
                                                    }
                                                    c4096k.m13729n0(file);
                                                }
                                            }
                                        } else if (c4096k.m13758G().length() >= m13692r) {
                                            C4116u.m13618r().m13611y(str3, " file length error .");
                                            c4096k.m13758G().delete();
                                            m13758G = c4096k.m13758G();
                                            m13758G.createNewFile();
                                        }
                                    }
                                }
                            } else if (responseCode == 206) {
                                if (z2) {
                                    C4116u.m13618r().m13610z(str3, " error , giving up ,  EncodingChunked:" + equalsIgnoreCase + "  hasLength:" + z + " response length:" + m13692r + " responseCode:" + responseCode);
                                    c4096k.m13765B();
                                    httpURLConnection.disconnect();
                                    return 1033;
                                }
                                if (this.f15250g <= 0) {
                                    this.f15250g = c4096k.m13758G().length() + m13692r;
                                }
                                if (this.f15250g > 0 && c4096k.m13758G().length() + m13692r != this.f15250g) {
                                    c4096k.m13765B();
                                    C4116u.m13618r().m13610z(str3, "length error, this.mTotals:" + this.f15250g + " contentLength:" + m13692r + " file length:" + c4096k.m13758G().length());
                                    httpURLConnection.disconnect();
                                    return 1033;
                                }
                                c4096k.m13713y0(this.f15250g);
                                if (!m13700j()) {
                                    c4096k.m13765B();
                                    httpURLConnection.disconnect();
                                    return 1026;
                                }
                                C4116u.m13618r().m13611y(str3, "last:" + this.f15251h + " totals:" + this.f15250g);
                                StringBuffer stringBuffer3 = this.f15262s;
                                stringBuffer3.append("last=");
                                stringBuffer3.append(this.f15251h);
                                stringBuffer3.append(" totals=");
                                stringBuffer3.append(this.f15250g);
                                stringBuffer3.append("\n");
                                int m13709B = m13709B(m13691s(httpURLConnection), new C4100b(c4096k.m13758G()), true);
                                httpURLConnection.disconnect();
                                return m13709B;
                            } else {
                                if (responseCode != 307) {
                                    if (responseCode == 404) {
                                        httpURLConnection.disconnect();
                                        return 1040;
                                    } else if (responseCode != 416) {
                                        switch (responseCode) {
                                            case 301:
                                            case 302:
                                            case 303:
                                                break;
                                            default:
                                                switch (responseCode) {
                                                    case 500:
                                                    case 501:
                                                    case 502:
                                                    case 503:
                                                        c4096k.m13765B();
                                                        httpURLConnection.disconnect();
                                                        return 1283;
                                                    default:
                                                        c4096k.m13765B();
                                                        httpURLConnection.disconnect();
                                                        return 1025;
                                                }
                                        }
                                    } else {
                                        if (c4096k.m13758G() != null) {
                                            C4116u.m13618r().m13611y(str3, str2);
                                            StringBuffer stringBuffer4 = this.f15262s;
                                            stringBuffer4.append(str2);
                                            stringBuffer4.append("\n");
                                            c4096k.m13758G().delete();
                                            c4096k.m13758G().createNewFile();
                                        }
                                        str = str2;
                                    }
                                }
                                String headerField = httpURLConnection.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
                                if (TextUtils.isEmpty(headerField)) {
                                    c4096k.m13765B();
                                    httpURLConnection.disconnect();
                                    return 1283;
                                }
                                StringBuffer stringBuffer5 = this.f15262s;
                                stringBuffer5.append("redirect:" + headerField);
                                stringBuffer5.append("\n");
                                try {
                                    URL url2 = new URL(url, headerField);
                                    C4116u.m13618r().m13611y(str3, "setRedirect:" + url2.toString());
                                    c4096k.m13721u0(url2.toString());
                                    url = url2;
                                    i = i2;
                                } catch (MalformedURLException unused) {
                                    c4096k.m13765B();
                                    httpURLConnection.disconnect();
                                    return 1283;
                                }
                            }
                            i = i2;
                            str2 = str;
                        }
                    } catch (IOException e) {
                        throw e;
                    }
                } else {
                    httpURLConnection = m13697m(url);
                    m13684z(c4096k, httpURLConnection);
                    m13686x(c4096k, httpURLConnection);
                    try {
                        httpURLConnection.connect();
                        if (!c4096k.m13749P()) {
                        }
                    } catch (IOException e2) {
                        throw e2;
                    }
                }
            } finally {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }
        }
    }

    /* renamed from: p */
    private long m13694p() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().toString());
            if (Build.VERSION.SDK_INT >= 18) {
                return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
            }
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (RuntimeException unused) {
            return 0L;
        }
    }

    /* renamed from: q */
    private String m13693q() {
        String mo13608a = C4116u.m13618r().m13616t(this.f15248e.f15238x).mo13608a(C4116u.m13618r().m13638B(this.f15248e.m13661l()), "-1");
        if (TextUtils.isEmpty(mo13608a) || "-1".equals(mo13608a)) {
            return null;
        }
        return mo13608a;
    }

    /* renamed from: r */
    private long m13692r(HttpURLConnection httpURLConnection, String str) {
        String headerField = httpURLConnection.getHeaderField(str);
        if (headerField == null) {
            return -1L;
        }
        try {
            return Long.parseLong(headerField);
        } catch (NumberFormatException e) {
            if (C4116u.m13618r().m13612x()) {
                e.printStackTrace();
            }
            return -1L;
        }
    }

    /* renamed from: s */
    private InputStream m13691s(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getContentEncoding()) ? new GZIPInputStream(httpURLConnection.getInputStream()) : "deflate".equalsIgnoreCase(httpURLConnection.getContentEncoding()) ? new InflaterInputStream(httpURLConnection.getInputStream(), new Inflater(true)) : httpURLConnection.getInputStream();
    }

    /* renamed from: t */
    public void m13690t() {
        if (!this.f15259p) {
            return;
        }
        boolean z = this.f15261r;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.f15253j;
        if (z) {
            if (j < 1200) {
                m13687w(0);
                return;
            }
        } else if (j < 1200) {
            return;
        }
        this.f15253j = elapsedRealtime;
        m13687w(1);
    }

    /* renamed from: v */
    private void m13688v() {
        this.f15253j = SystemClock.elapsedRealtime();
        m13687w(1);
    }

    /* renamed from: w */
    private void m13687w(int i) {
        if (this.f15260q) {
            m13812c(Integer.valueOf(i));
        } else {
            mo13707b(Integer.valueOf(i));
        }
    }

    /* renamed from: x */
    private void m13686x(C4096k c4096k, HttpURLConnection httpURLConnection) {
        if (c4096k.m13758G() != null && c4096k.m13758G().length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("bytes=");
            long length = c4096k.m13758G().length();
            this.f15251h = length;
            sb.append(length);
            sb.append("-");
            httpURLConnection.setRequestProperty("Range", sb.toString());
        }
        StringBuffer stringBuffer = this.f15262s;
        stringBuffer.append("range=");
        stringBuffer.append(this.f15251h);
        stringBuffer.append("\n");
        httpURLConnection.setRequestProperty("Connection", "close");
    }

    /* renamed from: y */
    private void m13685y(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("ETag");
        if (TextUtils.isEmpty(headerField)) {
            return;
        }
        String m13638B = C4116u.m13618r().m13638B(this.f15248e.m13661l());
        C4116u m13618r = C4116u.m13618r();
        String str = f15245b;
        m13618r.m13611y(str, "save etag:" + headerField);
        C4116u.m13618r().m13616t(this.f15248e.f15238x).mo13607b(m13638B, headerField);
    }

    /* renamed from: z */
    private void m13684z(C4096k c4096k, HttpURLConnection httpURLConnection) {
        Map<String, String> m13664i = c4096k.m13664i();
        if (m13664i != null && !m13664i.isEmpty()) {
            for (Map.Entry<String, String> entry : m13664i.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
        }
        String m13693q = m13693q();
        if (!TextUtils.isEmpty(m13693q)) {
            C4116u m13618r = C4116u.m13618r();
            String str = f15245b;
            m13618r.m13611y(str, "Etag:" + m13693q);
            httpURLConnection.setRequestProperty("If-Match", m13693q());
        }
    }

    @Override // com.download.library.AbstractC4103n
    /* renamed from: a */
    public C4096k mo13683a() {
        return m13702h();
    }

    @Override // com.download.library.C4073a
    /* renamed from: b */
    protected void mo13707b(Integer... numArr) {
        C4096k c4096k = this.f15248e;
        C4083h c4083h = c4096k.f15234S;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f15254k;
            this.f15252i = elapsedRealtime;
            if (elapsedRealtime == 0) {
                this.f15255l = 0L;
            } else {
                this.f15255l = (this.f15249f * 1000) / this.f15252i;
            }
            if (numArr != null && numArr.length > 0 && numArr[0].intValue() == 1 && c4083h != null) {
                if (this.f15250g > 0) {
                    c4083h.m13791m((int) ((((float) (this.f15251h + this.f15249f)) / Float.valueOf((float) this.f15250g).floatValue()) * 100.0f));
                } else {
                    c4083h.m13792l(this.f15251h + this.f15249f);
                }
            }
            if (c4096k.m13760E() == null) {
                return;
            }
            c4096k.m13759F().onProgress(c4096k.m13661l(), this.f15251h + this.f15249f, this.f15250g, c4096k.m13752M());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: h */
    public final C4096k m13702h() {
        C4096k c4096k = this.f15248e;
        c4096k.cancel();
        return c4096k;
    }

    /* renamed from: k */
    public void m13699k(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: o */
    public Integer m13695o() {
        int i;
        C4096k c4096k = this.f15248e;
        if (c4096k.m13749P()) {
            c4096k.m13745X();
            return 1028;
        } else if (c4096k.m13750O()) {
            return 1028;
        } else {
            if (c4096k.m13746T()) {
                i = 1030;
            } else {
                this.f15254k = SystemClock.elapsedRealtime();
                if (m13701i()) {
                    StringBuffer stringBuffer = this.f15262s;
                    stringBuffer.append("\r\n");
                    stringBuffer.append("=============");
                    stringBuffer.append("\n");
                    StringBuffer stringBuffer2 = this.f15262s;
                    stringBuffer2.append("Downloader");
                    stringBuffer2.append("\n");
                    StringBuffer stringBuffer3 = this.f15262s;
                    stringBuffer3.append("downloadTask id=");
                    stringBuffer3.append(c4096k.m13756I());
                    stringBuffer3.append("\n");
                    StringBuffer stringBuffer4 = this.f15262s;
                    stringBuffer4.append("url=");
                    stringBuffer4.append(c4096k.m13661l());
                    stringBuffer4.append("\n");
                    try {
                        StringBuffer stringBuffer5 = this.f15262s;
                        stringBuffer5.append("file=");
                        stringBuffer5.append(c4096k.m13758G() == null ? "" : c4096k.m13758G().getCanonicalPath());
                        stringBuffer5.append("\n");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    String name = Thread.currentThread().getName();
                    Thread currentThread = Thread.currentThread();
                    currentThread.setName("pool-download-thread-" + C4116u.m13618r().m13628h());
                    try {
                        c4096k.m13717w0(1002);
                        IOException e2 = null;
                        int i2 = 0;
                        int i3 = 1033;
                        while (i2 <= c4096k.f15291t) {
                            try {
                                i3 = m13696n();
                            } catch (IOException e3) {
                                e2 = e3;
                                this.f15256m = e2;
                                if (C4116u.m13618r().m13612x()) {
                                    e2.printStackTrace();
                                }
                                i3 = 1033;
                            }
                            if (e2 == null) {
                                break;
                            }
                            if (i2 == c4096k.f15291t) {
                                c4096k.m13765B();
                                this.f15248e.m13715x0(e2);
                            }
                            StringBuffer stringBuffer6 = this.f15262s;
                            stringBuffer6.append("download error message: ");
                            stringBuffer6.append(e2.getMessage());
                            stringBuffer6.append("\n");
                            i2++;
                            if (i2 <= c4096k.f15291t) {
                                StringBuffer stringBuffer7 = this.f15262s;
                                stringBuffer7.append("download error , retry ");
                                stringBuffer7.append(i2);
                                stringBuffer7.append("\n");
                            }
                        }
                        StringBuffer stringBuffer8 = this.f15262s;
                        stringBuffer8.append("mLoaded=");
                        stringBuffer8.append(this.f15249f);
                        stringBuffer8.append("\n");
                        StringBuffer stringBuffer9 = this.f15262s;
                        stringBuffer9.append("mLastLoaded=");
                        stringBuffer9.append(this.f15251h);
                        stringBuffer9.append("\n");
                        StringBuffer stringBuffer10 = this.f15262s;
                        stringBuffer10.append("mLoaded+mLastLoaded=");
                        stringBuffer10.append(this.f15249f + this.f15251h);
                        stringBuffer10.append("\n");
                        StringBuffer stringBuffer11 = this.f15262s;
                        stringBuffer11.append("totals=");
                        stringBuffer11.append(this.f15250g);
                        stringBuffer11.append("\n");
                        C4116u m13618r = C4116u.m13618r();
                        String str = f15245b;
                        m13618r.m13611y(str, "\r\n" + this.f15262s.toString());
                        Thread.currentThread().setName(name);
                        return Integer.valueOf(i3);
                    } catch (Throwable th) {
                        Thread.currentThread().setName(name);
                        throw th;
                    }
                }
                C4116u m13618r2 = C4116u.m13618r();
                String str2 = f15245b;
                m13618r2.m13610z(str2, " Network error,isForceDownload:" + this.f15248e.m13656r());
                c4096k.m13765B();
                i = 1024;
            }
            return Integer.valueOf(i);
        }
    }

    /* renamed from: u */
    protected void m13689u() {
        C4096k c4096k = this.f15248e;
        if (c4096k == null || c4096k.m13760E() == null) {
            return;
        }
        f15247d.post(new RunnableC4099a(c4096k));
    }
}
