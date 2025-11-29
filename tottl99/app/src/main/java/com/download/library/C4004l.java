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
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.download.library.l */
/* loaded from: classes.dex */
public class C4004l extends C3979a implements AbstractC4009n {

    /* renamed from: c */
    protected static final SparseArray<String> f15062c;

    /* renamed from: e */
    protected volatile C4002k f15064e;

    /* renamed from: m */
    protected volatile Throwable f15072m;

    /* renamed from: b */
    private static final String f15061b = "Download-" + C4004l.class.getSimpleName();

    /* renamed from: d */
    private static final Handler f15063d = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    private volatile long f15065f = 0;

    /* renamed from: g */
    protected volatile long f15066g = -1;

    /* renamed from: h */
    private long f15067h = 0;

    /* renamed from: i */
    private long f15068i = 0;

    /* renamed from: j */
    private long f15069j = 0;

    /* renamed from: k */
    private volatile long f15070k = 0;

    /* renamed from: l */
    private volatile long f15071l = 0;

    /* renamed from: n */
    protected long f15073n = Long.MAX_VALUE;

    /* renamed from: o */
    protected long f15074o = 10000;

    /* renamed from: p */
    protected volatile boolean f15075p = false;

    /* renamed from: q */
    protected boolean f15076q = false;

    /* renamed from: r */
    protected boolean f15077r = false;

    /* renamed from: s */
    private StringBuffer f15078s = new StringBuffer();

    /* renamed from: com.download.library.l$a */
    /* loaded from: classes.dex */
    public class RunnableC4005a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C4002k f15079a;

        RunnableC4005a(C4002k c4002k) {
            C4004l.this = r1;
            this.f15079a = c4002k;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3987f mo14253E = this.f15079a.mo14253E();
            C4002k c4002k = this.f15079a;
            mo14253E.onStart(c4002k.f15094g, c4002k.f15098k, c4002k.f15095h, c4002k.f15097j, c4002k.f15053w, c4002k);
        }
    }

    /* renamed from: com.download.library.l$b */
    /* loaded from: classes.dex */
    public final class C4006b extends RandomAccessFile {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4006b(File file) {
            super(file, "rw");
            C4004l.this = r1;
        }

        @Override // java.io.RandomAccessFile, java.io.DataOutput
        public void write(byte[] bArr, int i, int i2) {
            super.write(bArr, i, i2);
            C4004l.this.f15065f += i2;
            C4002k c4002k = C4004l.this.f15064e;
            if (c4002k != null) {
                c4002k.mo14290q0(C4004l.this.f15067h + C4004l.this.f15065f);
            }
            C4004l.this.m17631t();
        }
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>(13);
        f15062c = sparseArray;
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

    protected C4004l() {
    }

    /* renamed from: A */
    private final void m17615A(HttpURLConnection httpURLConnection) {
        C4002k c4002k = this.f15064e;
        if (TextUtils.isEmpty(c4002k.mo14324d())) {
            c4002k.mo14276d0(httpURLConnection.getHeaderField("Content-Disposition"));
            String mo14367p = C4022u.m17689r().mo14367p(c4002k.mo14324d());
            if (!TextUtils.isEmpty(mo14367p) && !c4002k.mo14255G().getName().equals(mo14367p)) {
                File file = new File(c4002k.mo14255G().getParent(), mo14367p);
                if (file.exists()) {
                    c4002k.mo14287n0(file);
                    m17617C();
                } else {
                    File mo14255G = c4002k.mo14255G();
                    if (c4002k.mo14255G().renameTo(file)) {
                        c4002k.mo14287n0(file);
                        m17617C();
                        StringBuffer stringBuffer = this.f15078s;
                        stringBuffer.append("origin=");
                        stringBuffer.append(mo14255G.getName());
                        stringBuffer.append(" rename=");
                        stringBuffer.append(file.getName());
                        stringBuffer.append("\n");
                        mo14255G.delete();
                    }
                }
            }
        }
        if (TextUtils.isEmpty(c4002k.mo14329j())) {
            c4002k.mo14291r0(httpURLConnection.getHeaderField("Content-Type"));
        }
        if (TextUtils.isEmpty(c4002k.mo14332n())) {
            String headerField = httpURLConnection.getHeaderField("User-Agent");
            if (headerField == null) {
                headerField = "";
            }
            c4002k.mo14247A0(headerField);
        }
        c4002k.mo14277e0(m17629r(httpURLConnection, "Content-Length"));
        mo14311u();
    }

    /* renamed from: B */
    private int m17616B(InputStream inputStream, RandomAccessFile randomAccessFile, boolean z) {
        int i;
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        C4002k c4002k = this.f15064e;
        this.f15065f = 0L;
        try {
            if (z) {
                randomAccessFile.seek(randomAccessFile.length());
            } else {
                randomAccessFile.seek(0L);
                this.f15067h = 0L;
            }
            while (!c4002k.mo14264P() && !c4002k.mo14267T() && !c4002k.mo14263O()) {
                try {
                    int read = bufferedInputStream.read(bArr, 0, 8192);
                    if (read != -1) {
                        randomAccessFile.write(bArr, 0, read);
                        if (SystemClock.elapsedRealtime() - this.f15070k > this.f15073n) {
                            this.f15064e.mo14248B();
                            i = 1027;
                            break;
                        }
                    } else {
                        break;
                    }
                } catch (IOException e) {
                    c4002k.mo14248B();
                    throw e;
                }
            }
            if (c4002k.mo14264P()) {
                c4002k.mo14268X();
            } else if (!c4002k.mo14263O()) {
                if (c4002k.mo14267T()) {
                    i = 1030;
                } else {
                    if (!TextUtils.isEmpty(c4002k.mo14330k())) {
                        this.f15064e.mo14286m0(C4022u.m17689r().mo14350A(this.f15064e.f15055y));
                        if (!c4002k.mo14330k().equalsIgnoreCase(c4002k.mo14280h())) {
                            c4002k.mo14248B();
                            i = 1041;
                        }
                    }
                    m17632v();
                    c4002k.mo14249B0();
                    i = IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                }
                return i;
            }
            return 1028;
        } finally {
            mo14309k(randomAccessFile);
            mo14309k(bufferedInputStream);
            mo14309k(inputStream);
        }
    }

    /* renamed from: C */
    private void m17617C() {
        C4002k c4002k = this.f15064e;
        C3989h c3989h = c4002k.f15050S;
        if (c3989h != null) {
            c3989h.mo14230s(c4002k);
        }
    }

    /* renamed from: i */
    private boolean m17622i() {
        C4002k c4002k = this.f15064e;
        return !c4002k.mo14336r() ? C4022u.m17689r().mo14355b(c4002k.mo14252D()) : C4022u.m17689r().mo14354a(c4002k.mo14252D());
    }

    /* renamed from: j */
    private boolean m17623j() {
        C4002k c4002k = this.f15064e;
        if (c4002k.mo14260L() - c4002k.mo14255G().length() > m17627p() - 104857600) {
            C4022u.m17689r().mo14376z(f15061b, " 空间不足");
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public static AbstractC4009n m17624l(C4002k c4002k) {
        C4004l c4004l = new C4004l();
        c4004l.f15064e = c4002k;
        c4004l.f15066g = c4002k.mo14260L();
        c4004l.f15073n = c4002k.mo14327g();
        c4004l.f15074o = c4002k.mo14323c();
        c4004l.f15077r = c4002k.mo14338t();
        c4004l.f15075p = c4002k.mo14335q() || c4002k.mo14254F() != null;
        return c4004l;
    }

    /* renamed from: m */
    private HttpURLConnection m17625m(URL url) {
        C4002k c4002k = this.f15064e;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout((int) this.f15074o);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout((int) c4002k.mo14322b());
        httpURLConnection.setRequestProperty("Accept", "*/*");
        httpURLConnection.setRequestProperty("Accept-Encoding", "deflate,gzip");
        return httpURLConnection;
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x03f7, code lost:
        if (r0 == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03f9, code lost:
        r23.f15066g = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0415, code lost:
        r4.mo14303y0(r23.f15066g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x041a, code lost:
        if (r0 != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0420, code lost:
        if (m17623j() != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0422, code lost:
        r4.mo14248B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0425, code lost:
        r7.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0428, code lost:
        return 1026;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0429, code lost:
        m17635y(r7);
        r4.mo14303y0(r23.f15066g);
        r0 = r23.f15078s;
        r0.append("totals=");
        r0.append(r23.f15066g);
        r0.append("\n");
        r0 = m17616B(m17630s(r7), new com.download.library.C4004l.C4006b(r4.mo14255G()), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0452, code lost:
        r7.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0455, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0408, code lost:
        if (r4.mo14255G().length() < r9) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x040a, code lost:
        r23.f15066g = r9;
        r4.mo14249B0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x040f, code lost:
        r7.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0414, code lost:
        return p485tv.danmaku.ijk.media.player.IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074 A[Catch: all -> 0x0464, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0464, blocks: (B:8:0x0034, B:10:0x0043, B:11:0x0046, B:13:0x004a, B:15:0x0051, B:16:0x0065, B:179:0x006d, B:18:0x0074, B:20:0x007e, B:23:0x009c, B:29:0x00b6, B:33:0x00eb, B:67:0x011e, B:70:0x0127, B:74:0x012e, B:76:0x0134, B:49:0x015b, B:62:0x0167, B:51:0x016e, B:53:0x0187, B:54:0x018c, B:58:0x01b4, B:86:0x01bd, B:90:0x01f2, B:92:0x01fa, B:93:0x0205, B:95:0x020d, B:97:0x021c, B:100:0x0255, B:102:0x0260, B:105:0x0267, B:165:0x02c2, B:111:0x02f1, B:113:0x02f7, B:116:0x0310, B:118:0x031c, B:138:0x0343, B:122:0x0354, B:123:0x035f, B:127:0x036a, B:129:0x039e, B:131:0x03a6, B:133:0x03c7, B:135:0x03cb, B:141:0x03cf, B:143:0x03db, B:146:0x03f9, B:147:0x0415, B:149:0x041c, B:151:0x0422, B:154:0x0429, B:157:0x03fe, B:159:0x040a, B:185:0x0057, B:186:0x0058, B:188:0x0062, B:192:0x0458, B:198:0x0459, B:22:0x008a), top: B:7:0x0034 }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m17626n() {
        String str;
        File mo14255G;
        String str2 = "range not satisfiable .";
        C4002k c4002k = this.f15064e;
        c4002k.mo14251C0(this.f15070k);
        c4002k.mo14269Y();
        HttpURLConnection httpURLConnection = null;
        URL url = TextUtils.isEmpty(c4002k.f15044M) ? new URL(c4002k.mo14331m()) : new URL(c4002k.mo14258J());
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i > 7) {
                c4002k.mo14248B();
                return 1032;
            }
            try {
                StringBuffer stringBuffer = this.f15078s;
                stringBuffer.append("redirectionCount=");
                stringBuffer.append(i2);
                stringBuffer.append("\n");
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (c4002k.f15042K <= 0) {
                    httpURLConnection = m17625m(url);
                    m17636z(c4002k, httpURLConnection);
                    try {
                        httpURLConnection.connect();
                        if (!c4002k.mo14264P()) {
                            c4002k.mo14268X();
                            httpURLConnection.disconnect();
                            return 1028;
                        } else if (c4002k.mo14263O()) {
                            httpURLConnection.disconnect();
                            return 1028;
                        } else if (c4002k.mo14267T()) {
                            httpURLConnection.disconnect();
                            return 1030;
                        } else {
                            boolean equalsIgnoreCase = "chunked".equalsIgnoreCase(httpURLConnection.getHeaderField("Transfer-Encoding"));
                            long m17629r = m17629r(httpURLConnection, "Content-Length");
                            boolean z = m17629r > 0;
                            boolean z2 = (equalsIgnoreCase && z) || (!equalsIgnoreCase && !z);
                            int responseCode = httpURLConnection.getResponseCode();
                            C4022u m17689r = C4022u.m17689r();
                            String str3 = f15061b;
                            m17689r.mo14375y(str3, "responseCode:" + responseCode);
                            StringBuffer stringBuffer2 = this.f15078s;
                            stringBuffer2.append("responseCode=");
                            stringBuffer2.append(responseCode);
                            stringBuffer2.append("\n");
                            if (responseCode == 206 && !z) {
                                c4002k.mo14249B0();
                                httpURLConnection.disconnect();
                                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                            }
                            if (responseCode == 200) {
                                str = str2;
                                if (z2) {
                                    C4022u.m17689r().mo14376z(str3, " error , giving up ,  EncodingChunked:" + equalsIgnoreCase + "  hasLength:" + z + " response length:" + m17629r + " responseCode:" + responseCode);
                                    c4002k.mo14248B();
                                    httpURLConnection.disconnect();
                                    return 1033;
                                }
                                this.f15066g = m17629r;
                                if (c4002k.f15042K <= 0) {
                                    m17615A(httpURLConnection);
                                    c4002k.f15042K++;
                                    if (c4002k.mo14255G().length() > 0 && !equalsIgnoreCase) {
                                        if (c4002k.mo14255G().length() == m17629r) {
                                            int mo14209a = C4022u.m17689r().mo14365n().mo14209a(c4002k.mo14331m(), c4002k.mo14255G(), c4002k.mo14330k(), C4022u.m17689r().mo14350A(c4002k.mo14255G()));
                                            if (mo14209a == 1) {
                                                this.f15067h = m17629r;
                                                m17633w(1);
                                                c4002k.mo14249B0();
                                                httpURLConnection.disconnect();
                                                return IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
                                            } else if (mo14209a == 2) {
                                                c4002k.mo14255G().delete();
                                                mo14255G = c4002k.mo14255G();
                                                mo14255G.createNewFile();
                                            } else {
                                                for (int i3 = 1; i3 < Integer.MAX_VALUE; i3++) {
                                                    File file = new File(c4002k.mo14255G().getParent(), "(" + i3 + ")" + c4002k.mo14255G().getName());
                                                    if (!file.exists()) {
                                                        file.createNewFile();
                                                    } else if (file.length() >= m17629r) {
                                                        C4022u.m17689r().mo14375y(f15061b, "rename download , targetFile exists:" + file.getName());
                                                    }
                                                    c4002k.mo14287n0(file);
                                                }
                                            }
                                        } else if (c4002k.mo14255G().length() >= m17629r) {
                                            C4022u.m17689r().mo14375y(str3, " file length error .");
                                            c4002k.mo14255G().delete();
                                            mo14255G = c4002k.mo14255G();
                                            mo14255G.createNewFile();
                                        }
                                    }
                                }
                            } else if (responseCode == 206) {
                                if (z2) {
                                    C4022u.m17689r().mo14376z(str3, " error , giving up ,  EncodingChunked:" + equalsIgnoreCase + "  hasLength:" + z + " response length:" + m17629r + " responseCode:" + responseCode);
                                    c4002k.mo14248B();
                                    httpURLConnection.disconnect();
                                    return 1033;
                                }
                                if (this.f15066g <= 0) {
                                    this.f15066g = c4002k.mo14255G().length() + m17629r;
                                }
                                if (this.f15066g > 0 && c4002k.mo14255G().length() + m17629r != this.f15066g) {
                                    c4002k.mo14248B();
                                    C4022u.m17689r().mo14376z(str3, "length error, this.mTotals:" + this.f15066g + " contentLength:" + m17629r + " file length:" + c4002k.mo14255G().length());
                                    httpURLConnection.disconnect();
                                    return 1033;
                                }
                                c4002k.mo14303y0(this.f15066g);
                                if (!m17623j()) {
                                    c4002k.mo14248B();
                                    httpURLConnection.disconnect();
                                    return 1026;
                                }
                                C4022u.m17689r().mo14375y(str3, "last:" + this.f15067h + " totals:" + this.f15066g);
                                StringBuffer stringBuffer3 = this.f15078s;
                                stringBuffer3.append("last=");
                                stringBuffer3.append(this.f15067h);
                                stringBuffer3.append(" totals=");
                                stringBuffer3.append(this.f15066g);
                                stringBuffer3.append("\n");
                                int m17616B = m17616B(m17630s(httpURLConnection), new C4006b(c4002k.mo14255G()), true);
                                httpURLConnection.disconnect();
                                return m17616B;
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
                                                        c4002k.mo14248B();
                                                        httpURLConnection.disconnect();
                                                        return 1283;
                                                    default:
                                                        c4002k.mo14248B();
                                                        httpURLConnection.disconnect();
                                                        return 1025;
                                                }
                                        }
                                    } else {
                                        if (c4002k.mo14255G() != null) {
                                            C4022u.m17689r().mo14375y(str3, str2);
                                            StringBuffer stringBuffer4 = this.f15078s;
                                            stringBuffer4.append(str2);
                                            stringBuffer4.append("\n");
                                            c4002k.mo14255G().delete();
                                            c4002k.mo14255G().createNewFile();
                                        }
                                        str = str2;
                                    }
                                }
                                String headerField = httpURLConnection.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
                                if (TextUtils.isEmpty(headerField)) {
                                    c4002k.mo14248B();
                                    httpURLConnection.disconnect();
                                    return 1283;
                                }
                                StringBuffer stringBuffer5 = this.f15078s;
                                stringBuffer5.append("redirect:" + headerField);
                                stringBuffer5.append("\n");
                                try {
                                    URL url2 = new URL(url, headerField);
                                    C4022u.m17689r().mo14375y(str3, "setRedirect:" + url2.toString());
                                    c4002k.mo14295u0(url2.toString());
                                    url = url2;
                                    i = i2;
                                } catch (MalformedURLException unused) {
                                    c4002k.mo14248B();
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
                    httpURLConnection = m17625m(url);
                    m17636z(c4002k, httpURLConnection);
                    m17634x(c4002k, httpURLConnection);
                    try {
                        httpURLConnection.connect();
                        if (!c4002k.mo14264P()) {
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
    private long m17627p() {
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
    private String m17628q() {
        String mo14211a = C4022u.m17689r().mo14370t(this.f15064e.f15054x).mo14211a(C4022u.m17689r().mo14351B(this.f15064e.mo14331m()), "-1");
        if (TextUtils.isEmpty(mo14211a) || "-1".equals(mo14211a)) {
            return null;
        }
        return mo14211a;
    }

    /* renamed from: r */
    private long m17629r(HttpURLConnection httpURLConnection, String str) {
        String headerField = httpURLConnection.getHeaderField(str);
        if (headerField == null) {
            return -1L;
        }
        try {
            return Long.parseLong(headerField);
        } catch (NumberFormatException e) {
            if (C4022u.m17689r().mo14374x()) {
                e.printStackTrace();
            }
            return -1L;
        }
    }

    /* renamed from: s */
    private InputStream m17630s(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getContentEncoding()) ? new GZIPInputStream(httpURLConnection.getInputStream()) : "deflate".equalsIgnoreCase(httpURLConnection.getContentEncoding()) ? new InflaterInputStream(httpURLConnection.getInputStream(), new Inflater(true)) : httpURLConnection.getInputStream();
    }

    /* renamed from: t */
    public void m17631t() {
        if (!this.f15075p) {
            return;
        }
        boolean z = this.f15077r;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.f15069j;
        if (z) {
            if (j < 1200) {
                m17633w(0);
                return;
            }
        } else if (j < 1200) {
            return;
        }
        this.f15069j = elapsedRealtime;
        m17633w(1);
    }

    /* renamed from: v */
    private void m17632v() {
        this.f15069j = SystemClock.elapsedRealtime();
        m17633w(1);
    }

    /* renamed from: w */
    private void m17633w(int i) {
        if (this.f15076q) {
            mo14207c(Integer.valueOf(i));
        } else {
            mo14206b(Integer.valueOf(i));
        }
    }

    /* renamed from: x */
    private void m17634x(C4002k c4002k, HttpURLConnection httpURLConnection) {
        if (c4002k.mo14255G() != null && c4002k.mo14255G().length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("bytes=");
            long length = c4002k.mo14255G().length();
            this.f15067h = length;
            sb.append(length);
            sb.append("-");
            httpURLConnection.setRequestProperty("Range", sb.toString());
        }
        StringBuffer stringBuffer = this.f15078s;
        stringBuffer.append("range=");
        stringBuffer.append(this.f15067h);
        stringBuffer.append("\n");
        httpURLConnection.setRequestProperty("Connection", "close");
    }

    /* renamed from: y */
    private void m17635y(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("ETag");
        if (TextUtils.isEmpty(headerField)) {
            return;
        }
        String mo14351B = C4022u.m17689r().mo14351B(this.f15064e.mo14331m());
        C4022u m17689r = C4022u.m17689r();
        String str = f15061b;
        m17689r.mo14375y(str, "save etag:" + headerField);
        C4022u.m17689r().mo14370t(this.f15064e.f15054x).mo14212b(mo14351B, headerField);
    }

    /* renamed from: z */
    private void m17636z(C4002k c4002k, HttpURLConnection httpURLConnection) {
        Map<String, String> mo14328i = c4002k.mo14328i();
        if (mo14328i != null && !mo14328i.isEmpty()) {
            for (Map.Entry<String, String> entry : mo14328i.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
        }
        String m17628q = m17628q();
        if (!TextUtils.isEmpty(m17628q)) {
            C4022u m17689r = C4022u.m17689r();
            String str = f15061b;
            m17689r.mo14375y(str, "Etag:" + m17628q);
            httpURLConnection.setRequestProperty("If-Match", m17628q());
        }
    }

    @Override // com.download.library.AbstractC4009n
    /* renamed from: a */
    public C4002k mo14307a() {
        return mo14308h();
    }

    @Override // com.download.library.C3979a
    /* renamed from: b */
    protected void mo14206b(Integer... numArr) {
        C4002k c4002k = this.f15064e;
        C3989h c3989h = c4002k.f15050S;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f15070k;
            this.f15068i = elapsedRealtime;
            if (elapsedRealtime == 0) {
                this.f15071l = 0L;
            } else {
                this.f15071l = (this.f15065f * 1000) / this.f15068i;
            }
            if (numArr != null && numArr.length > 0 && numArr[0].intValue() == 1 && c3989h != null) {
                if (this.f15066g > 0) {
                    c3989h.mo14228m((int) ((((float) (this.f15067h + this.f15065f)) / Float.valueOf((float) this.f15066g).floatValue()) * 100.0f));
                } else {
                    c3989h.mo14227l(this.f15067h + this.f15065f);
                }
            }
            if (c4002k.mo14253E() == null) {
                return;
            }
            c4002k.mo14254F().onProgress(c4002k.mo14331m(), this.f15067h + this.f15065f, this.f15066g, c4002k.mo14261M());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: h */
    public final C4002k mo14308h() {
        C4002k c4002k = this.f15064e;
        c4002k.cancel();
        return c4002k;
    }

    /* renamed from: k */
    public void mo14309k(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: o */
    public Integer mo14310o() {
        int i;
        C4002k c4002k = this.f15064e;
        if (c4002k.mo14264P()) {
            c4002k.mo14268X();
            return 1028;
        } else if (c4002k.mo14263O()) {
            return 1028;
        } else {
            if (c4002k.mo14267T()) {
                i = 1030;
            } else {
                this.f15070k = SystemClock.elapsedRealtime();
                if (m17622i()) {
                    StringBuffer stringBuffer = this.f15078s;
                    stringBuffer.append("\r\n");
                    stringBuffer.append("=============");
                    stringBuffer.append("\n");
                    StringBuffer stringBuffer2 = this.f15078s;
                    stringBuffer2.append("Downloader");
                    stringBuffer2.append("\n");
                    StringBuffer stringBuffer3 = this.f15078s;
                    stringBuffer3.append("downloadTask id=");
                    stringBuffer3.append(c4002k.mo14257I());
                    stringBuffer3.append("\n");
                    StringBuffer stringBuffer4 = this.f15078s;
                    stringBuffer4.append("url=");
                    stringBuffer4.append(c4002k.mo14331m());
                    stringBuffer4.append("\n");
                    try {
                        StringBuffer stringBuffer5 = this.f15078s;
                        stringBuffer5.append("file=");
                        stringBuffer5.append(c4002k.mo14255G() == null ? "" : c4002k.mo14255G().getCanonicalPath());
                        stringBuffer5.append("\n");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    String name = Thread.currentThread().getName();
                    Thread currentThread = Thread.currentThread();
                    currentThread.setName("pool-download-thread-" + C4022u.m17689r().mo14360h());
                    try {
                        c4002k.mo14299w0(1002);
                        IOException e2 = null;
                        int i2 = 0;
                        int i3 = 1033;
                        while (i2 <= c4002k.f15107t) {
                            try {
                                i3 = m17626n();
                            } catch (IOException e3) {
                                e2 = e3;
                                this.f15072m = e2;
                                if (C4022u.m17689r().mo14374x()) {
                                    e2.printStackTrace();
                                }
                                i3 = 1033;
                            }
                            if (e2 == null) {
                                break;
                            }
                            if (i2 == c4002k.f15107t) {
                                c4002k.mo14248B();
                                this.f15064e.mo14301x0(e2);
                            }
                            StringBuffer stringBuffer6 = this.f15078s;
                            stringBuffer6.append("download error message: ");
                            stringBuffer6.append(e2.getMessage());
                            stringBuffer6.append("\n");
                            i2++;
                            if (i2 <= c4002k.f15107t) {
                                StringBuffer stringBuffer7 = this.f15078s;
                                stringBuffer7.append("download error , retry ");
                                stringBuffer7.append(i2);
                                stringBuffer7.append("\n");
                            }
                        }
                        StringBuffer stringBuffer8 = this.f15078s;
                        stringBuffer8.append("mLoaded=");
                        stringBuffer8.append(this.f15065f);
                        stringBuffer8.append("\n");
                        StringBuffer stringBuffer9 = this.f15078s;
                        stringBuffer9.append("mLastLoaded=");
                        stringBuffer9.append(this.f15067h);
                        stringBuffer9.append("\n");
                        StringBuffer stringBuffer10 = this.f15078s;
                        stringBuffer10.append("mLoaded+mLastLoaded=");
                        stringBuffer10.append(this.f15065f + this.f15067h);
                        stringBuffer10.append("\n");
                        StringBuffer stringBuffer11 = this.f15078s;
                        stringBuffer11.append("totals=");
                        stringBuffer11.append(this.f15066g);
                        stringBuffer11.append("\n");
                        C4022u m17689r = C4022u.m17689r();
                        String str = f15061b;
                        m17689r.mo14375y(str, "\r\n" + this.f15078s.toString());
                        Thread.currentThread().setName(name);
                        return Integer.valueOf(i3);
                    } catch (Throwable th) {
                        Thread.currentThread().setName(name);
                        throw th;
                    }
                }
                C4022u m17689r2 = C4022u.m17689r();
                String str2 = f15061b;
                m17689r2.mo14376z(str2, " Network error,isForceDownload:" + this.f15064e.mo14336r());
                c4002k.mo14248B();
                i = 1024;
            }
            return Integer.valueOf(i);
        }
    }

    /* renamed from: u */
    protected void mo14311u() {
        C4002k c4002k = this.f15064e;
        if (c4002k == null || c4002k.mo14253E() == null) {
            return;
        }
        f15063d.post(new RunnableC4005a(c4002k));
    }
}
