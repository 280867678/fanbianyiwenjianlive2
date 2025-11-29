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
public class C4025l extends C4000a implements AbstractC4030n {

    /* renamed from: c */
    protected static final SparseArray<String> f15073c;

    /* renamed from: e */
    protected volatile C4023k f15075e;

    /* renamed from: m */
    protected volatile Throwable f15083m;

    /* renamed from: b */
    private static final String f15072b = "Download-" + C4025l.class.getSimpleName();

    /* renamed from: d */
    private static final Handler f15074d = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    private volatile long f15076f = 0;

    /* renamed from: g */
    protected volatile long f15077g = -1;

    /* renamed from: h */
    private long f15078h = 0;

    /* renamed from: i */
    private long f15079i = 0;

    /* renamed from: j */
    private long f15080j = 0;

    /* renamed from: k */
    private volatile long f15081k = 0;

    /* renamed from: l */
    private volatile long f15082l = 0;

    /* renamed from: n */
    protected long f15084n = Long.MAX_VALUE;

    /* renamed from: o */
    protected long f15085o = 10000;

    /* renamed from: p */
    protected volatile boolean f15086p = false;

    /* renamed from: q */
    protected boolean f15087q = false;

    /* renamed from: r */
    protected boolean f15088r = false;

    /* renamed from: s */
    private StringBuffer f15089s = new StringBuffer();

    /* renamed from: com.download.library.l$a */
    /* loaded from: classes.dex */
    public class RunnableC4026a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C4023k f15090a;

        RunnableC4026a(C4023k c4023k) {
            C4025l.this = r1;
            this.f15090a = c4023k;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4008f m12849E = this.f15090a.m12849E();
            C4023k c4023k = this.f15090a;
            m12849E.onStart(c4023k.f15105g, c4023k.f15109k, c4023k.f15106h, c4023k.f15108j, c4023k.f15064w, c4023k);
        }
    }

    /* renamed from: com.download.library.l$b */
    /* loaded from: classes.dex */
    public final class C4027b extends RandomAccessFile {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4027b(File file) {
            super(file, "rw");
            C4025l.this = r1;
        }

        @Override // java.io.RandomAccessFile, java.io.DataOutput
        public void write(byte[] bArr, int i, int i2) {
            super.write(bArr, i, i2);
            C4025l.this.f15076f += i2;
            C4023k c4023k = C4025l.this.f15075e;
            if (c4023k != null) {
                c4023k.m12815q0(C4025l.this.f15078h + C4025l.this.f15076f);
            }
            C4025l.this.m12779t();
        }
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>(13);
        f15073c = sparseArray;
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

    protected C4025l() {
    }

    /* renamed from: A */
    private final void m12799A(HttpURLConnection httpURLConnection) {
        C4023k c4023k = this.f15075e;
        if (TextUtils.isEmpty(c4023k.m12758d())) {
            c4023k.m12828d0(httpURLConnection.getHeaderField("Content-Disposition"));
            String m12709p = C4043u.m12707r().m12709p(c4023k.m12758d());
            if (!TextUtils.isEmpty(m12709p) && !c4023k.m12847G().getName().equals(m12709p)) {
                File file = new File(c4023k.m12847G().getParent(), m12709p);
                if (file.exists()) {
                    c4023k.m12818n0(file);
                    m12797C();
                } else {
                    File m12847G = c4023k.m12847G();
                    if (c4023k.m12847G().renameTo(file)) {
                        c4023k.m12818n0(file);
                        m12797C();
                        StringBuffer stringBuffer = this.f15089s;
                        stringBuffer.append("origin=");
                        stringBuffer.append(m12847G.getName());
                        stringBuffer.append(" rename=");
                        stringBuffer.append(file.getName());
                        stringBuffer.append("\n");
                        m12847G.delete();
                    }
                }
            }
        }
        if (TextUtils.isEmpty(c4023k.m12752j())) {
            c4023k.m12814r0(httpURLConnection.getHeaderField("Content-Type"));
        }
        if (TextUtils.isEmpty(c4023k.m12749n())) {
            String headerField = httpURLConnection.getHeaderField("User-Agent");
            if (headerField == null) {
                headerField = "";
            }
            c4023k.m12855A0(headerField);
        }
        c4023k.m12827e0(m12781r(httpURLConnection, "Content-Length"));
        m12778u();
    }

    /* renamed from: B */
    private int m12798B(InputStream inputStream, RandomAccessFile randomAccessFile, boolean z) {
        int i;
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        C4023k c4023k = this.f15075e;
        this.f15076f = 0L;
        try {
            if (z) {
                randomAccessFile.seek(randomAccessFile.length());
            } else {
                randomAccessFile.seek(0L);
                this.f15078h = 0L;
            }
            while (!c4023k.m12838P() && !c4023k.m12835T() && !c4023k.m12839O()) {
                try {
                    int read = bufferedInputStream.read(bArr, 0, 8192);
                    if (read != -1) {
                        randomAccessFile.write(bArr, 0, read);
                        if (SystemClock.elapsedRealtime() - this.f15081k > this.f15084n) {
                            this.f15075e.m12854B();
                            i = 1027;
                            break;
                        }
                    } else {
                        break;
                    }
                } catch (IOException e) {
                    c4023k.m12854B();
                    throw e;
                }
            }
            if (c4023k.m12838P()) {
                c4023k.m12834X();
            } else if (!c4023k.m12839O()) {
                if (c4023k.m12835T()) {
                    i = 1030;
                } else {
                    if (!TextUtils.isEmpty(c4023k.m12751k())) {
                        this.f15075e.m12819m0(C4043u.m12707r().m12728A(this.f15075e.f15066y));
                        if (!c4023k.m12751k().equalsIgnoreCase(c4023k.mo12754h())) {
                            c4023k.m12854B();
                            i = 1041;
                        }
                    }
                    m12777v();
                    c4023k.m12853B0();
                    i = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                }
                return i;
            }
            return 1028;
        } finally {
            m12788k(randomAccessFile);
            m12788k(bufferedInputStream);
            m12788k(inputStream);
        }
    }

    /* renamed from: C */
    private void m12797C() {
        C4023k c4023k = this.f15075e;
        C4010h c4010h = c4023k.f15061S;
        if (c4010h != null) {
            c4010h.m12874s(c4023k);
        }
    }

    /* renamed from: i */
    private boolean m12790i() {
        C4023k c4023k = this.f15075e;
        return !c4023k.m12745r() ? C4043u.m12707r().m12723b(c4023k.m12850D()) : C4043u.m12707r().m12724a(c4023k.m12850D());
    }

    /* renamed from: j */
    private boolean m12789j() {
        C4023k c4023k = this.f15075e;
        if (c4023k.m12842L() - c4023k.m12847G().length() > m12783p() - 104857600) {
            C4043u.m12707r().m12699z(f15072b, " 空间不足");
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public static AbstractC4030n m12787l(C4023k c4023k) {
        C4025l c4025l = new C4025l();
        c4025l.f15075e = c4023k;
        c4025l.f15077g = c4023k.m12842L();
        c4025l.f15084n = c4023k.m12755g();
        c4025l.f15085o = c4023k.m12759c();
        c4025l.f15088r = c4023k.m12743t();
        c4025l.f15086p = c4023k.m12746q() || c4023k.m12848F() != null;
        return c4025l;
    }

    /* renamed from: m */
    private HttpURLConnection m12786m(URL url) {
        C4023k c4023k = this.f15075e;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout((int) this.f15085o);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout((int) c4023k.m12760b());
        httpURLConnection.setRequestProperty("Accept", "*/*");
        httpURLConnection.setRequestProperty("Accept-Encoding", "deflate,gzip");
        return httpURLConnection;
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x03f7, code lost:
        if (r0 == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03f9, code lost:
        r23.f15077g = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0415, code lost:
        r4.m12802y0(r23.f15077g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x041a, code lost:
        if (r0 != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0420, code lost:
        if (m12789j() != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0422, code lost:
        r4.m12854B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0425, code lost:
        r7.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0428, code lost:
        return 1026;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0429, code lost:
        m12774y(r7);
        r4.m12802y0(r23.f15077g);
        r0 = r23.f15089s;
        r0.append("totals=");
        r0.append(r23.f15077g);
        r0.append("\n");
        r0 = m12798B(m12780s(r7), new com.download.library.C4025l.C4027b(r4.m12847G()), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0452, code lost:
        r7.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0455, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0408, code lost:
        if (r4.m12847G().length() < r9) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x040a, code lost:
        r23.f15077g = r9;
        r4.m12853B0();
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
    private int m12785n() {
        String str;
        File m12847G;
        String str2 = "range not satisfiable .";
        C4023k c4023k = this.f15075e;
        c4023k.m12851C0(this.f15081k);
        c4023k.m12833Y();
        HttpURLConnection httpURLConnection = null;
        URL url = TextUtils.isEmpty(c4023k.f15055M) ? new URL(c4023k.m12750m()) : new URL(c4023k.m12844J());
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i > 7) {
                c4023k.m12854B();
                return 1032;
            }
            try {
                StringBuffer stringBuffer = this.f15089s;
                stringBuffer.append("redirectionCount=");
                stringBuffer.append(i2);
                stringBuffer.append("\n");
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (c4023k.f15053K <= 0) {
                    httpURLConnection = m12786m(url);
                    m12773z(c4023k, httpURLConnection);
                    try {
                        httpURLConnection.connect();
                        if (!c4023k.m12838P()) {
                            c4023k.m12834X();
                            httpURLConnection.disconnect();
                            return 1028;
                        } else if (c4023k.m12839O()) {
                            httpURLConnection.disconnect();
                            return 1028;
                        } else if (c4023k.m12835T()) {
                            httpURLConnection.disconnect();
                            return 1030;
                        } else {
                            boolean equalsIgnoreCase = "chunked".equalsIgnoreCase(httpURLConnection.getHeaderField("Transfer-Encoding"));
                            long m12781r = m12781r(httpURLConnection, "Content-Length");
                            boolean z = m12781r > 0;
                            boolean z2 = (equalsIgnoreCase && z) || (!equalsIgnoreCase && !z);
                            int responseCode = httpURLConnection.getResponseCode();
                            C4043u m12707r = C4043u.m12707r();
                            String str3 = f15072b;
                            m12707r.m12700y(str3, "responseCode:" + responseCode);
                            StringBuffer stringBuffer2 = this.f15089s;
                            stringBuffer2.append("responseCode=");
                            stringBuffer2.append(responseCode);
                            stringBuffer2.append("\n");
                            if (responseCode == 206 && !z) {
                                c4023k.m12853B0();
                                httpURLConnection.disconnect();
                                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                            }
                            if (responseCode == 200) {
                                str = str2;
                                if (z2) {
                                    C4043u.m12707r().m12699z(str3, " error , giving up ,  EncodingChunked:" + equalsIgnoreCase + "  hasLength:" + z + " response length:" + m12781r + " responseCode:" + responseCode);
                                    c4023k.m12854B();
                                    httpURLConnection.disconnect();
                                    return 1033;
                                }
                                this.f15077g = m12781r;
                                if (c4023k.f15053K <= 0) {
                                    m12799A(httpURLConnection);
                                    c4023k.f15053K++;
                                    if (c4023k.m12847G().length() > 0 && !equalsIgnoreCase) {
                                        if (c4023k.m12847G().length() == m12781r) {
                                            int mo12742a = C4043u.m12707r().m12711n().mo12742a(c4023k.m12750m(), c4023k.m12847G(), c4023k.m12751k(), C4043u.m12707r().m12728A(c4023k.m12847G()));
                                            if (mo12742a == 1) {
                                                this.f15078h = m12781r;
                                                m12776w(1);
                                                c4023k.m12853B0();
                                                httpURLConnection.disconnect();
                                                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                                            } else if (mo12742a == 2) {
                                                c4023k.m12847G().delete();
                                                m12847G = c4023k.m12847G();
                                                m12847G.createNewFile();
                                            } else {
                                                for (int i3 = 1; i3 < Integer.MAX_VALUE; i3++) {
                                                    File file = new File(c4023k.m12847G().getParent(), "(" + i3 + ")" + c4023k.m12847G().getName());
                                                    if (!file.exists()) {
                                                        file.createNewFile();
                                                    } else if (file.length() >= m12781r) {
                                                        C4043u.m12707r().m12700y(f15072b, "rename download , targetFile exists:" + file.getName());
                                                    }
                                                    c4023k.m12818n0(file);
                                                }
                                            }
                                        } else if (c4023k.m12847G().length() >= m12781r) {
                                            C4043u.m12707r().m12700y(str3, " file length error .");
                                            c4023k.m12847G().delete();
                                            m12847G = c4023k.m12847G();
                                            m12847G.createNewFile();
                                        }
                                    }
                                }
                            } else if (responseCode == 206) {
                                if (z2) {
                                    C4043u.m12707r().m12699z(str3, " error , giving up ,  EncodingChunked:" + equalsIgnoreCase + "  hasLength:" + z + " response length:" + m12781r + " responseCode:" + responseCode);
                                    c4023k.m12854B();
                                    httpURLConnection.disconnect();
                                    return 1033;
                                }
                                if (this.f15077g <= 0) {
                                    this.f15077g = c4023k.m12847G().length() + m12781r;
                                }
                                if (this.f15077g > 0 && c4023k.m12847G().length() + m12781r != this.f15077g) {
                                    c4023k.m12854B();
                                    C4043u.m12707r().m12699z(str3, "length error, this.mTotals:" + this.f15077g + " contentLength:" + m12781r + " file length:" + c4023k.m12847G().length());
                                    httpURLConnection.disconnect();
                                    return 1033;
                                }
                                c4023k.m12802y0(this.f15077g);
                                if (!m12789j()) {
                                    c4023k.m12854B();
                                    httpURLConnection.disconnect();
                                    return 1026;
                                }
                                C4043u.m12707r().m12700y(str3, "last:" + this.f15078h + " totals:" + this.f15077g);
                                StringBuffer stringBuffer3 = this.f15089s;
                                stringBuffer3.append("last=");
                                stringBuffer3.append(this.f15078h);
                                stringBuffer3.append(" totals=");
                                stringBuffer3.append(this.f15077g);
                                stringBuffer3.append("\n");
                                int m12798B = m12798B(m12780s(httpURLConnection), new C4027b(c4023k.m12847G()), true);
                                httpURLConnection.disconnect();
                                return m12798B;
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
                                                        c4023k.m12854B();
                                                        httpURLConnection.disconnect();
                                                        return 1283;
                                                    default:
                                                        c4023k.m12854B();
                                                        httpURLConnection.disconnect();
                                                        return 1025;
                                                }
                                        }
                                    } else {
                                        if (c4023k.m12847G() != null) {
                                            C4043u.m12707r().m12700y(str3, str2);
                                            StringBuffer stringBuffer4 = this.f15089s;
                                            stringBuffer4.append(str2);
                                            stringBuffer4.append("\n");
                                            c4023k.m12847G().delete();
                                            c4023k.m12847G().createNewFile();
                                        }
                                        str = str2;
                                    }
                                }
                                String headerField = httpURLConnection.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
                                if (TextUtils.isEmpty(headerField)) {
                                    c4023k.m12854B();
                                    httpURLConnection.disconnect();
                                    return 1283;
                                }
                                StringBuffer stringBuffer5 = this.f15089s;
                                stringBuffer5.append("redirect:" + headerField);
                                stringBuffer5.append("\n");
                                try {
                                    URL url2 = new URL(url, headerField);
                                    C4043u.m12707r().m12700y(str3, "setRedirect:" + url2.toString());
                                    c4023k.m12810u0(url2.toString());
                                    url = url2;
                                    i = i2;
                                } catch (MalformedURLException unused) {
                                    c4023k.m12854B();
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
                    httpURLConnection = m12786m(url);
                    m12773z(c4023k, httpURLConnection);
                    m12775x(c4023k, httpURLConnection);
                    try {
                        httpURLConnection.connect();
                        if (!c4023k.m12838P()) {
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
    private long m12783p() {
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
    private String m12782q() {
        String mo12697a = C4043u.m12707r().m12705t(this.f15075e.f15065x).mo12697a(C4043u.m12707r().m12727B(this.f15075e.m12750m()), "-1");
        if (TextUtils.isEmpty(mo12697a) || "-1".equals(mo12697a)) {
            return null;
        }
        return mo12697a;
    }

    /* renamed from: r */
    private long m12781r(HttpURLConnection httpURLConnection, String str) {
        String headerField = httpURLConnection.getHeaderField(str);
        if (headerField == null) {
            return -1L;
        }
        try {
            return Long.parseLong(headerField);
        } catch (NumberFormatException e) {
            if (C4043u.m12707r().m12701x()) {
                e.printStackTrace();
            }
            return -1L;
        }
    }

    /* renamed from: s */
    private InputStream m12780s(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getContentEncoding()) ? new GZIPInputStream(httpURLConnection.getInputStream()) : "deflate".equalsIgnoreCase(httpURLConnection.getContentEncoding()) ? new InflaterInputStream(httpURLConnection.getInputStream(), new Inflater(true)) : httpURLConnection.getInputStream();
    }

    /* renamed from: t */
    public void m12779t() {
        if (!this.f15086p) {
            return;
        }
        boolean z = this.f15088r;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.f15080j;
        if (z) {
            if (j < 1200) {
                m12776w(0);
                return;
            }
        } else if (j < 1200) {
            return;
        }
        this.f15080j = elapsedRealtime;
        m12776w(1);
    }

    /* renamed from: v */
    private void m12777v() {
        this.f15080j = SystemClock.elapsedRealtime();
        m12776w(1);
    }

    /* renamed from: w */
    private void m12776w(int i) {
        if (this.f15087q) {
            m12901c(Integer.valueOf(i));
        } else {
            mo12796b(Integer.valueOf(i));
        }
    }

    /* renamed from: x */
    private void m12775x(C4023k c4023k, HttpURLConnection httpURLConnection) {
        if (c4023k.m12847G() != null && c4023k.m12847G().length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("bytes=");
            long length = c4023k.m12847G().length();
            this.f15078h = length;
            sb.append(length);
            sb.append("-");
            httpURLConnection.setRequestProperty("Range", sb.toString());
        }
        StringBuffer stringBuffer = this.f15089s;
        stringBuffer.append("range=");
        stringBuffer.append(this.f15078h);
        stringBuffer.append("\n");
        httpURLConnection.setRequestProperty("Connection", "close");
    }

    /* renamed from: y */
    private void m12774y(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("ETag");
        if (TextUtils.isEmpty(headerField)) {
            return;
        }
        String m12727B = C4043u.m12707r().m12727B(this.f15075e.m12750m());
        C4043u m12707r = C4043u.m12707r();
        String str = f15072b;
        m12707r.m12700y(str, "save etag:" + headerField);
        C4043u.m12707r().m12705t(this.f15075e.f15065x).mo12696b(m12727B, headerField);
    }

    /* renamed from: z */
    private void m12773z(C4023k c4023k, HttpURLConnection httpURLConnection) {
        Map<String, String> m12753i = c4023k.m12753i();
        if (m12753i != null && !m12753i.isEmpty()) {
            for (Map.Entry<String, String> entry : m12753i.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
        }
        String m12782q = m12782q();
        if (!TextUtils.isEmpty(m12782q)) {
            C4043u m12707r = C4043u.m12707r();
            String str = f15072b;
            m12707r.m12700y(str, "Etag:" + m12782q);
            httpURLConnection.setRequestProperty("If-Match", m12782q());
        }
    }

    @Override // com.download.library.AbstractC4030n
    /* renamed from: a */
    public C4023k mo12772a() {
        return m12791h();
    }

    @Override // com.download.library.C4000a
    /* renamed from: b */
    protected void mo12796b(Integer... numArr) {
        C4023k c4023k = this.f15075e;
        C4010h c4010h = c4023k.f15061S;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f15081k;
            this.f15079i = elapsedRealtime;
            if (elapsedRealtime == 0) {
                this.f15082l = 0L;
            } else {
                this.f15082l = (this.f15076f * 1000) / this.f15079i;
            }
            if (numArr != null && numArr.length > 0 && numArr[0].intValue() == 1 && c4010h != null) {
                if (this.f15077g > 0) {
                    c4010h.m12880m((int) ((((float) (this.f15078h + this.f15076f)) / Float.valueOf((float) this.f15077g).floatValue()) * 100.0f));
                } else {
                    c4010h.m12881l(this.f15078h + this.f15076f);
                }
            }
            if (c4023k.m12849E() == null) {
                return;
            }
            c4023k.m12848F().onProgress(c4023k.m12750m(), this.f15078h + this.f15076f, this.f15077g, c4023k.m12841M());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: h */
    public final C4023k m12791h() {
        C4023k c4023k = this.f15075e;
        c4023k.cancel();
        return c4023k;
    }

    /* renamed from: k */
    public void m12788k(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: o */
    public Integer m12784o() {
        int i;
        C4023k c4023k = this.f15075e;
        if (c4023k.m12838P()) {
            c4023k.m12834X();
            return 1028;
        } else if (c4023k.m12839O()) {
            return 1028;
        } else {
            if (c4023k.m12835T()) {
                i = 1030;
            } else {
                this.f15081k = SystemClock.elapsedRealtime();
                if (m12790i()) {
                    StringBuffer stringBuffer = this.f15089s;
                    stringBuffer.append("\r\n");
                    stringBuffer.append("=============");
                    stringBuffer.append("\n");
                    StringBuffer stringBuffer2 = this.f15089s;
                    stringBuffer2.append("Downloader");
                    stringBuffer2.append("\n");
                    StringBuffer stringBuffer3 = this.f15089s;
                    stringBuffer3.append("downloadTask id=");
                    stringBuffer3.append(c4023k.m12845I());
                    stringBuffer3.append("\n");
                    StringBuffer stringBuffer4 = this.f15089s;
                    stringBuffer4.append("url=");
                    stringBuffer4.append(c4023k.m12750m());
                    stringBuffer4.append("\n");
                    try {
                        StringBuffer stringBuffer5 = this.f15089s;
                        stringBuffer5.append("file=");
                        stringBuffer5.append(c4023k.m12847G() == null ? "" : c4023k.m12847G().getCanonicalPath());
                        stringBuffer5.append("\n");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    String name = Thread.currentThread().getName();
                    Thread currentThread = Thread.currentThread();
                    currentThread.setName("pool-download-thread-" + C4043u.m12707r().m12717h());
                    try {
                        c4023k.m12806w0(1002);
                        IOException e2 = null;
                        int i2 = 0;
                        int i3 = 1033;
                        while (i2 <= c4023k.f15118t) {
                            try {
                                i3 = m12785n();
                            } catch (IOException e3) {
                                e2 = e3;
                                this.f15083m = e2;
                                if (C4043u.m12707r().m12701x()) {
                                    e2.printStackTrace();
                                }
                                i3 = 1033;
                            }
                            if (e2 == null) {
                                break;
                            }
                            if (i2 == c4023k.f15118t) {
                                c4023k.m12854B();
                                this.f15075e.m12804x0(e2);
                            }
                            StringBuffer stringBuffer6 = this.f15089s;
                            stringBuffer6.append("download error message: ");
                            stringBuffer6.append(e2.getMessage());
                            stringBuffer6.append("\n");
                            i2++;
                            if (i2 <= c4023k.f15118t) {
                                StringBuffer stringBuffer7 = this.f15089s;
                                stringBuffer7.append("download error , retry ");
                                stringBuffer7.append(i2);
                                stringBuffer7.append("\n");
                            }
                        }
                        StringBuffer stringBuffer8 = this.f15089s;
                        stringBuffer8.append("mLoaded=");
                        stringBuffer8.append(this.f15076f);
                        stringBuffer8.append("\n");
                        StringBuffer stringBuffer9 = this.f15089s;
                        stringBuffer9.append("mLastLoaded=");
                        stringBuffer9.append(this.f15078h);
                        stringBuffer9.append("\n");
                        StringBuffer stringBuffer10 = this.f15089s;
                        stringBuffer10.append("mLoaded+mLastLoaded=");
                        stringBuffer10.append(this.f15076f + this.f15078h);
                        stringBuffer10.append("\n");
                        StringBuffer stringBuffer11 = this.f15089s;
                        stringBuffer11.append("totals=");
                        stringBuffer11.append(this.f15077g);
                        stringBuffer11.append("\n");
                        C4043u m12707r = C4043u.m12707r();
                        String str = f15072b;
                        m12707r.m12700y(str, "\r\n" + this.f15089s.toString());
                        Thread.currentThread().setName(name);
                        return Integer.valueOf(i3);
                    } catch (Throwable th) {
                        Thread.currentThread().setName(name);
                        throw th;
                    }
                }
                C4043u m12707r2 = C4043u.m12707r();
                String str2 = f15072b;
                m12707r2.m12699z(str2, " Network error,isForceDownload:" + this.f15075e.m12745r());
                c4023k.m12854B();
                i = 1024;
            }
            return Integer.valueOf(i);
        }
    }

    /* renamed from: u */
    protected void m12778u() {
        C4023k c4023k = this.f15075e;
        if (c4023k == null || c4023k.m12849E() == null) {
            return;
        }
        f15074d.post(new RunnableC4026a(c4023k));
    }
}
