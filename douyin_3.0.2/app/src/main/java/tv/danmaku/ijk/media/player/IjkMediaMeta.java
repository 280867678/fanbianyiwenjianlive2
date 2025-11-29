package tv.danmaku.ijk.media.player;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: tv.danmaku.ijk.media.player.i */
/* loaded from: classes2.dex */
public class IjkMediaMeta {

    /* renamed from: A */
    public static final String f34396A = "sar_den";

    /* renamed from: B */
    public static final String f34397B = "sample_rate";

    /* renamed from: C */
    public static final String f34398C = "channel_layout";

    /* renamed from: D */
    public static final String f34399D = "streams";

    /* renamed from: E */
    public static final long f34400E = 1;

    /* renamed from: F */
    public static final long f34401F = 2;

    /* renamed from: G */
    public static final long f34402G = 4;

    /* renamed from: H */
    public static final long f34403H = 8;

    /* renamed from: I */
    public static final long f34404I = 16;

    /* renamed from: J */
    public static final long f34405J = 32;

    /* renamed from: K */
    public static final long f34406K = 64;

    /* renamed from: L */
    public static final long f34407L = 128;

    /* renamed from: M */
    public static final long f34408M = 256;

    /* renamed from: N */
    public static final long f34409N = 512;

    /* renamed from: O */
    public static final long f34410O = 1024;

    /* renamed from: P */
    public static final long f34411P = 2048;

    /* renamed from: Q */
    public static final long f34412Q = 4096;

    /* renamed from: R */
    public static final long f34413R = 8192;

    /* renamed from: S */
    public static final long f34414S = 16384;

    /* renamed from: T */
    public static final long f34415T = 32768;

    /* renamed from: U */
    public static final long f34416U = 65536;

    /* renamed from: V */
    public static final long f34417V = 131072;

    /* renamed from: W */
    public static final long f34418W = 536870912;

    /* renamed from: X */
    public static final long f34419X = 1073741824;

    /* renamed from: Y */
    public static final long f34420Y = 2147483648L;

    /* renamed from: Z */
    public static final long f34421Z = 4294967296L;

    /* renamed from: a */
    public static final String f34422a = "format";

    /* renamed from: aA */
    public static final long f34423aA = 1743;

    /* renamed from: aB */
    public static final long f34424aB = 255;

    /* renamed from: aC */
    public static final long f34425aC = 1847;

    /* renamed from: aD */
    public static final long f34426aD = 1610612736;

    /* renamed from: aE */
    public static final int f34427aE = 512;

    /* renamed from: aF */
    public static final int f34428aF = 2048;

    /* renamed from: aG */
    public static final int f34429aG = 66;

    /* renamed from: aH */
    public static final int f34430aH = 578;

    /* renamed from: aI */
    public static final int f34431aI = 77;

    /* renamed from: aJ */
    public static final int f34432aJ = 88;

    /* renamed from: aK */
    public static final int f34433aK = 100;

    /* renamed from: aL */
    public static final int f34434aL = 110;

    /* renamed from: aM */
    public static final int f34435aM = 2158;

    /* renamed from: aN */
    public static final int f34436aN = 122;

    /* renamed from: aO */
    public static final int f34437aO = 2170;

    /* renamed from: aP */
    public static final int f34438aP = 144;

    /* renamed from: aQ */
    public static final int f34439aQ = 244;

    /* renamed from: aR */
    public static final int f34440aR = 2292;

    /* renamed from: aS */
    public static final int f34441aS = 44;

    /* renamed from: aa */
    public static final long f34442aa = 8589934592L;

    /* renamed from: ab */
    public static final long f34443ab = 17179869184L;

    /* renamed from: ac */
    public static final long f34444ac = 34359738368L;

    /* renamed from: ad */
    public static final long f34445ad = 4;

    /* renamed from: ae */
    public static final long f34446ae = 3;

    /* renamed from: af */
    public static final long f34447af = 11;

    /* renamed from: ag */
    public static final long f34448ag = 259;

    /* renamed from: ah */
    public static final long f34449ah = 7;

    /* renamed from: ai */
    public static final long f34450ai = 15;

    /* renamed from: aj */
    public static final long f34451aj = 263;

    /* renamed from: ak */
    public static final long f34452ak = 271;

    /* renamed from: al */
    public static final long f34453al = 1539;

    /* renamed from: am */
    public static final long f34454am = 51;

    /* renamed from: an */
    public static final long f34455an = 1543;

    /* renamed from: ao */
    public static final long f34456ao = 1551;

    /* renamed from: ap */
    public static final long f34457ap = 55;

    /* renamed from: aq */
    public static final long f34458aq = 63;

    /* renamed from: ar */
    public static final long f34459ar = 1799;

    /* renamed from: as */
    public static final long f34460as = 1731;

    /* renamed from: at */
    public static final long f34461at = 311;

    /* renamed from: au */
    public static final long f34462au = 1807;

    /* renamed from: av */
    public static final long f34463av = 319;

    /* renamed from: aw */
    public static final long f34464aw = 1739;

    /* renamed from: ax */
    public static final long f34465ax = 1591;

    /* renamed from: ay */
    public static final long f34466ay = 1735;

    /* renamed from: az */
    public static final long f34467az = 1599;

    /* renamed from: b */
    public static final String f34468b = "duration_us";

    /* renamed from: c */
    public static final String f34469c = "start_us";

    /* renamed from: d */
    public static final String f34470d = "bitrate";

    /* renamed from: e */
    public static final String f34471e = "video";

    /* renamed from: f */
    public static final String f34472f = "audio";

    /* renamed from: g */
    public static final String f34473g = "timedtext";

    /* renamed from: h */
    public static final String f34474h = "type";

    /* renamed from: i */
    public static final String f34475i = "video";

    /* renamed from: j */
    public static final String f34476j = "audio";

    /* renamed from: k */
    public static final String f34477k = "timedtext";

    /* renamed from: l */
    public static final String f34478l = "unknown";

    /* renamed from: m */
    public static final String f34479m = "language";

    /* renamed from: n */
    public static final String f34480n = "codec_name";

    /* renamed from: o */
    public static final String f34481o = "codec_profile";

    /* renamed from: p */
    public static final String f34482p = "codec_level";

    /* renamed from: q */
    public static final String f34483q = "codec_long_name";

    /* renamed from: r */
    public static final String f34484r = "codec_pixel_format";

    /* renamed from: s */
    public static final String f34485s = "codec_profile_id";

    /* renamed from: t */
    public static final String f34486t = "width";

    /* renamed from: u */
    public static final String f34487u = "height";

    /* renamed from: v */
    public static final String f34488v = "fps_num";

    /* renamed from: w */
    public static final String f34489w = "fps_den";

    /* renamed from: x */
    public static final String f34490x = "tbr_num";

    /* renamed from: y */
    public static final String f34491y = "tbr_den";

    /* renamed from: z */
    public static final String f34492z = "sar_num";

    /* renamed from: aT */
    public Bundle f34493aT;

    /* renamed from: aU */
    public String f34494aU;

    /* renamed from: aV */
    public long f34495aV;

    /* renamed from: aW */
    public long f34496aW;

    /* renamed from: aX */
    public long f34497aX;

    /* renamed from: aY */
    public final ArrayList<C6604a> f34498aY = new ArrayList<>();

    /* renamed from: aZ */
    public C6604a f34499aZ;

    /* renamed from: ba */
    public C6604a f34500ba;

    /* renamed from: a */
    public String m172a(String str) {
        return this.f34493aT.getString(str);
    }

    /* renamed from: b */
    public int m169b(String str) {
        return m171a(str, 0);
    }

    /* renamed from: a */
    public int m171a(String str, int i) {
        String a = m172a(str);
        if (TextUtils.isEmpty(a)) {
            return i;
        }
        try {
            return Integer.parseInt(a);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    /* renamed from: c */
    public long m168c(String str) {
        return m170a(str, 0L);
    }

    /* renamed from: a */
    public long m170a(String str, long j) {
        String a = m172a(str);
        if (TextUtils.isEmpty(a)) {
            return j;
        }
        try {
            return Long.parseLong(a);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    /* renamed from: d */
    public ArrayList<Bundle> m167d(String str) {
        return this.f34493aT.getParcelableArrayList(str);
    }

    /* renamed from: a */
    public String m174a() {
        long j = (this.f34495aV + DefaultRenderersFactory.f13167a) / 1000000;
        long j2 = j / 60;
        return String.format(Locale.US, "%02d:%02d:%02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60), Long.valueOf(j % 60));
    }

    /* renamed from: a */
    public static IjkMediaMeta m173a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        IjkMediaMeta iVar = new IjkMediaMeta();
        iVar.f34493aT = bundle;
        iVar.f34494aU = iVar.m172a(f34422a);
        iVar.f34495aV = iVar.m168c(f34468b);
        iVar.f34496aW = iVar.m168c(f34469c);
        iVar.f34497aX = iVar.m168c(f34470d);
        int i = -1;
        int a = iVar.m171a("video", -1);
        int a2 = iVar.m171a("audio", -1);
        iVar.m171a("timedtext", -1);
        ArrayList<Bundle> d = iVar.m167d(f34399D);
        if (d == null) {
            return iVar;
        }
        Iterator<Bundle> it = d.iterator();
        while (it.hasNext()) {
            Bundle next = it.next();
            i++;
            if (next != null) {
                C6604a aVar = new C6604a(i);
                aVar.f34501a = next;
                aVar.f34503c = aVar.m165a("type");
                aVar.f34504d = aVar.m165a(f34479m);
                if (!TextUtils.isEmpty(aVar.f34503c)) {
                    aVar.f34505e = aVar.m165a(f34480n);
                    aVar.f34506f = aVar.m165a(f34481o);
                    aVar.f34507g = aVar.m165a(f34483q);
                    aVar.f34508h = aVar.m161b(f34470d);
                    if (aVar.f34503c.equalsIgnoreCase("video")) {
                        aVar.f34509i = aVar.m161b("width");
                        aVar.f34510j = aVar.m161b("height");
                        aVar.f34511k = aVar.m161b(f34488v);
                        aVar.f34512l = aVar.m161b(f34489w);
                        aVar.f34513m = aVar.m161b(f34490x);
                        aVar.f34514n = aVar.m161b(f34491y);
                        aVar.f34515o = aVar.m161b(f34492z);
                        aVar.f34516p = aVar.m161b(f34396A);
                        if (a == i) {
                            iVar.f34499aZ = aVar;
                        }
                    } else if (aVar.f34503c.equalsIgnoreCase("audio")) {
                        aVar.f34517q = aVar.m161b(f34397B);
                        aVar.f34518r = aVar.m159c(f34398C);
                        if (a2 == i) {
                            iVar.f34500ba = aVar;
                        }
                    }
                    iVar.f34498aY.add(aVar);
                }
            }
        }
        return iVar;
    }

    /* compiled from: IjkMediaMeta.java */
    /* renamed from: tv.danmaku.ijk.media.player.i$a */
    /* loaded from: classes2.dex */
    public static class C6604a {

        /* renamed from: a */
        public Bundle f34501a;

        /* renamed from: b */
        public final int f34502b;

        /* renamed from: c */
        public String f34503c;

        /* renamed from: d */
        public String f34504d;

        /* renamed from: e */
        public String f34505e;

        /* renamed from: f */
        public String f34506f;

        /* renamed from: g */
        public String f34507g;

        /* renamed from: h */
        public long f34508h;

        /* renamed from: i */
        public int f34509i;

        /* renamed from: j */
        public int f34510j;

        /* renamed from: k */
        public int f34511k;

        /* renamed from: l */
        public int f34512l;

        /* renamed from: m */
        public int f34513m;

        /* renamed from: n */
        public int f34514n;

        /* renamed from: o */
        public int f34515o;

        /* renamed from: p */
        public int f34516p;

        /* renamed from: q */
        public int f34517q;

        /* renamed from: r */
        public long f34518r;

        public C6604a(int i) {
            this.f34502b = i;
        }

        /* renamed from: a */
        public String m165a(String str) {
            return this.f34501a.getString(str);
        }

        /* renamed from: b */
        public int m161b(String str) {
            return m164a(str, 0);
        }

        /* renamed from: a */
        public int m164a(String str, int i) {
            String a = m165a(str);
            if (TextUtils.isEmpty(a)) {
                return i;
            }
            try {
                return Integer.parseInt(a);
            } catch (NumberFormatException unused) {
                return i;
            }
        }

        /* renamed from: c */
        public long m159c(String str) {
            return m163a(str, 0L);
        }

        /* renamed from: a */
        public long m163a(String str, long j) {
            String a = m165a(str);
            if (TextUtils.isEmpty(a)) {
                return j;
            }
            try {
                return Long.parseLong(a);
            } catch (NumberFormatException unused) {
                return j;
            }
        }

        /* renamed from: a */
        public String m166a() {
            if (!TextUtils.isEmpty(this.f34507g)) {
                return this.f34507g;
            }
            return !TextUtils.isEmpty(this.f34505e) ? this.f34505e : "N/A";
        }

        /* renamed from: b */
        public String m162b() {
            return !TextUtils.isEmpty(this.f34505e) ? this.f34505e : "N/A";
        }

        /* renamed from: c */
        public String m160c() {
            return (this.f34509i <= 0 || this.f34510j <= 0) ? "N/A" : (this.f34515o <= 0 || this.f34516p <= 0) ? String.format(Locale.US, "%d x %d", Integer.valueOf(this.f34509i), Integer.valueOf(this.f34510j)) : String.format(Locale.US, "%d x %d [SAR %d:%d]", Integer.valueOf(this.f34509i), Integer.valueOf(this.f34510j), Integer.valueOf(this.f34515o), Integer.valueOf(this.f34516p));
        }

        /* renamed from: d */
        public String m158d() {
            int i;
            int i2 = this.f34511k;
            return (i2 <= 0 || (i = this.f34512l) <= 0) ? "N/A" : String.valueOf(i2 / i);
        }

        /* renamed from: e */
        public String m157e() {
            long j = this.f34508h;
            return j <= 0 ? "N/A" : j < 1000 ? String.format(Locale.US, "%d bit/s", Long.valueOf(this.f34508h)) : String.format(Locale.US, "%d kb/s", Long.valueOf(this.f34508h / 1000));
        }

        /* renamed from: f */
        public String m156f() {
            return this.f34517q <= 0 ? "N/A" : String.format(Locale.US, "%d Hz", Integer.valueOf(this.f34517q));
        }

        /* renamed from: g */
        public String m155g() {
            long j = this.f34518r;
            return j <= 0 ? "N/A" : j == 4 ? "mono" : j == 3 ? "stereo" : String.format(Locale.US, "%x", Long.valueOf(this.f34518r));
        }
    }
}
