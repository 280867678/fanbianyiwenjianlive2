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
    public static final String f37914A = "sar_den";

    /* renamed from: B */
    public static final String f37915B = "sample_rate";

    /* renamed from: C */
    public static final String f37916C = "channel_layout";

    /* renamed from: D */
    public static final String f37917D = "streams";

    /* renamed from: E */
    public static final long f37918E = 1;

    /* renamed from: F */
    public static final long f37919F = 2;

    /* renamed from: G */
    public static final long f37920G = 4;

    /* renamed from: H */
    public static final long f37921H = 8;

    /* renamed from: I */
    public static final long f37922I = 16;

    /* renamed from: J */
    public static final long f37923J = 32;

    /* renamed from: K */
    public static final long f37924K = 64;

    /* renamed from: L */
    public static final long f37925L = 128;

    /* renamed from: M */
    public static final long f37926M = 256;

    /* renamed from: N */
    public static final long f37927N = 512;

    /* renamed from: O */
    public static final long f37928O = 1024;

    /* renamed from: P */
    public static final long f37929P = 2048;

    /* renamed from: Q */
    public static final long f37930Q = 4096;

    /* renamed from: R */
    public static final long f37931R = 8192;

    /* renamed from: S */
    public static final long f37932S = 16384;

    /* renamed from: T */
    public static final long f37933T = 32768;

    /* renamed from: U */
    public static final long f37934U = 65536;

    /* renamed from: V */
    public static final long f37935V = 131072;

    /* renamed from: W */
    public static final long f37936W = 536870912;

    /* renamed from: X */
    public static final long f37937X = 1073741824;

    /* renamed from: Y */
    public static final long f37938Y = 2147483648L;

    /* renamed from: Z */
    public static final long f37939Z = 4294967296L;

    /* renamed from: a */
    public static final String f37940a = "format";

    /* renamed from: aA */
    public static final long f37941aA = 1743;

    /* renamed from: aB */
    public static final long f37942aB = 255;

    /* renamed from: aC */
    public static final long f37943aC = 1847;

    /* renamed from: aD */
    public static final long f37944aD = 1610612736;

    /* renamed from: aE */
    public static final int f37945aE = 512;

    /* renamed from: aF */
    public static final int f37946aF = 2048;

    /* renamed from: aG */
    public static final int f37947aG = 66;

    /* renamed from: aH */
    public static final int f37948aH = 578;

    /* renamed from: aI */
    public static final int f37949aI = 77;

    /* renamed from: aJ */
    public static final int f37950aJ = 88;

    /* renamed from: aK */
    public static final int f37951aK = 100;

    /* renamed from: aL */
    public static final int f37952aL = 110;

    /* renamed from: aM */
    public static final int f37953aM = 2158;

    /* renamed from: aN */
    public static final int f37954aN = 122;

    /* renamed from: aO */
    public static final int f37955aO = 2170;

    /* renamed from: aP */
    public static final int f37956aP = 144;

    /* renamed from: aQ */
    public static final int f37957aQ = 244;

    /* renamed from: aR */
    public static final int f37958aR = 2292;

    /* renamed from: aS */
    public static final int f37959aS = 44;

    /* renamed from: aa */
    public static final long f37960aa = 8589934592L;

    /* renamed from: ab */
    public static final long f37961ab = 17179869184L;

    /* renamed from: ac */
    public static final long f37962ac = 34359738368L;

    /* renamed from: ad */
    public static final long f37963ad = 4;

    /* renamed from: ae */
    public static final long f37964ae = 3;

    /* renamed from: af */
    public static final long f37965af = 11;

    /* renamed from: ag */
    public static final long f37966ag = 259;

    /* renamed from: ah */
    public static final long f37967ah = 7;

    /* renamed from: ai */
    public static final long f37968ai = 15;

    /* renamed from: aj */
    public static final long f37969aj = 263;

    /* renamed from: ak */
    public static final long f37970ak = 271;

    /* renamed from: al */
    public static final long f37971al = 1539;

    /* renamed from: am */
    public static final long f37972am = 51;

    /* renamed from: an */
    public static final long f37973an = 1543;

    /* renamed from: ao */
    public static final long f37974ao = 1551;

    /* renamed from: ap */
    public static final long f37975ap = 55;

    /* renamed from: aq */
    public static final long f37976aq = 63;

    /* renamed from: ar */
    public static final long f37977ar = 1799;

    /* renamed from: as */
    public static final long f37978as = 1731;

    /* renamed from: at */
    public static final long f37979at = 311;

    /* renamed from: au */
    public static final long f37980au = 1807;

    /* renamed from: av */
    public static final long f37981av = 319;

    /* renamed from: aw */
    public static final long f37982aw = 1739;

    /* renamed from: ax */
    public static final long f37983ax = 1591;

    /* renamed from: ay */
    public static final long f37984ay = 1735;

    /* renamed from: az */
    public static final long f37985az = 1599;

    /* renamed from: b */
    public static final String f37986b = "duration_us";

    /* renamed from: c */
    public static final String f37987c = "start_us";

    /* renamed from: d */
    public static final String f37988d = "bitrate";

    /* renamed from: e */
    public static final String f37989e = "video";

    /* renamed from: f */
    public static final String f37990f = "audio";

    /* renamed from: g */
    public static final String f37991g = "timedtext";

    /* renamed from: h */
    public static final String f37992h = "type";

    /* renamed from: i */
    public static final String f37993i = "video";

    /* renamed from: j */
    public static final String f37994j = "audio";

    /* renamed from: k */
    public static final String f37995k = "timedtext";

    /* renamed from: l */
    public static final String f37996l = "unknown";

    /* renamed from: m */
    public static final String f37997m = "language";

    /* renamed from: n */
    public static final String f37998n = "codec_name";

    /* renamed from: o */
    public static final String f37999o = "codec_profile";

    /* renamed from: p */
    public static final String f38000p = "codec_level";

    /* renamed from: q */
    public static final String f38001q = "codec_long_name";

    /* renamed from: r */
    public static final String f38002r = "codec_pixel_format";

    /* renamed from: s */
    public static final String f38003s = "codec_profile_id";

    /* renamed from: t */
    public static final String f38004t = "width";

    /* renamed from: u */
    public static final String f38005u = "height";

    /* renamed from: v */
    public static final String f38006v = "fps_num";

    /* renamed from: w */
    public static final String f38007w = "fps_den";

    /* renamed from: x */
    public static final String f38008x = "tbr_num";

    /* renamed from: y */
    public static final String f38009y = "tbr_den";

    /* renamed from: z */
    public static final String f38010z = "sar_num";

    /* renamed from: aT */
    public Bundle f38011aT;

    /* renamed from: aU */
    public String f38012aU;

    /* renamed from: aV */
    public long f38013aV;

    /* renamed from: aW */
    public long f38014aW;

    /* renamed from: aX */
    public long f38015aX;

    /* renamed from: aY */
    public final ArrayList<C7672a> f38016aY = new ArrayList<>();

    /* renamed from: aZ */
    public C7672a f38017aZ;

    /* renamed from: ba */
    public C7672a f38018ba;

    /* renamed from: a */
    public String m172a(String str) {
        return this.f38011aT.getString(str);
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
        return this.f38011aT.getParcelableArrayList(str);
    }

    /* renamed from: a */
    public String m174a() {
        long j = (this.f38013aV + DefaultRenderersFactory.f15193a) / 1000000;
        long j2 = j / 60;
        return String.format(Locale.US, "%02d:%02d:%02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60), Long.valueOf(j % 60));
    }

    /* renamed from: a */
    public static IjkMediaMeta m173a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        IjkMediaMeta iVar = new IjkMediaMeta();
        iVar.f38011aT = bundle;
        iVar.f38012aU = iVar.m172a(f37940a);
        iVar.f38013aV = iVar.m168c(f37986b);
        iVar.f38014aW = iVar.m168c(f37987c);
        iVar.f38015aX = iVar.m168c(f37988d);
        int i = -1;
        int a = iVar.m171a("video", -1);
        int a2 = iVar.m171a("audio", -1);
        iVar.m171a("timedtext", -1);
        ArrayList<Bundle> d = iVar.m167d(f37917D);
        if (d == null) {
            return iVar;
        }
        Iterator<Bundle> it = d.iterator();
        while (it.hasNext()) {
            Bundle next = it.next();
            i++;
            if (next != null) {
                C7672a aVar = new C7672a(i);
                aVar.f38019a = next;
                aVar.f38021c = aVar.m165a("type");
                aVar.f38022d = aVar.m165a(f37997m);
                if (!TextUtils.isEmpty(aVar.f38021c)) {
                    aVar.f38023e = aVar.m165a(f37998n);
                    aVar.f38024f = aVar.m165a(f37999o);
                    aVar.f38025g = aVar.m165a(f38001q);
                    aVar.f38026h = aVar.m161b(f37988d);
                    if (aVar.f38021c.equalsIgnoreCase("video")) {
                        aVar.f38027i = aVar.m161b("width");
                        aVar.f38028j = aVar.m161b("height");
                        aVar.f38029k = aVar.m161b(f38006v);
                        aVar.f38030l = aVar.m161b(f38007w);
                        aVar.f38031m = aVar.m161b(f38008x);
                        aVar.f38032n = aVar.m161b(f38009y);
                        aVar.f38033o = aVar.m161b(f38010z);
                        aVar.f38034p = aVar.m161b(f37914A);
                        if (a == i) {
                            iVar.f38017aZ = aVar;
                        }
                    } else if (aVar.f38021c.equalsIgnoreCase("audio")) {
                        aVar.f38035q = aVar.m161b(f37915B);
                        aVar.f38036r = aVar.m159c(f37916C);
                        if (a2 == i) {
                            iVar.f38018ba = aVar;
                        }
                    }
                    iVar.f38016aY.add(aVar);
                }
            }
        }
        return iVar;
    }

    /* compiled from: IjkMediaMeta.java */
    /* renamed from: tv.danmaku.ijk.media.player.i$a */
    /* loaded from: classes2.dex */
    public static class C7672a {

        /* renamed from: a */
        public Bundle f38019a;

        /* renamed from: b */
        public final int f38020b;

        /* renamed from: c */
        public String f38021c;

        /* renamed from: d */
        public String f38022d;

        /* renamed from: e */
        public String f38023e;

        /* renamed from: f */
        public String f38024f;

        /* renamed from: g */
        public String f38025g;

        /* renamed from: h */
        public long f38026h;

        /* renamed from: i */
        public int f38027i;

        /* renamed from: j */
        public int f38028j;

        /* renamed from: k */
        public int f38029k;

        /* renamed from: l */
        public int f38030l;

        /* renamed from: m */
        public int f38031m;

        /* renamed from: n */
        public int f38032n;

        /* renamed from: o */
        public int f38033o;

        /* renamed from: p */
        public int f38034p;

        /* renamed from: q */
        public int f38035q;

        /* renamed from: r */
        public long f38036r;

        public C7672a(int i) {
            this.f38020b = i;
        }

        /* renamed from: a */
        public String m165a(String str) {
            return this.f38019a.getString(str);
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
            if (!TextUtils.isEmpty(this.f38025g)) {
                return this.f38025g;
            }
            return !TextUtils.isEmpty(this.f38023e) ? this.f38023e : "N/A";
        }

        /* renamed from: b */
        public String m162b() {
            return !TextUtils.isEmpty(this.f38023e) ? this.f38023e : "N/A";
        }

        /* renamed from: c */
        public String m160c() {
            return (this.f38027i <= 0 || this.f38028j <= 0) ? "N/A" : (this.f38033o <= 0 || this.f38034p <= 0) ? String.format(Locale.US, "%d x %d", Integer.valueOf(this.f38027i), Integer.valueOf(this.f38028j)) : String.format(Locale.US, "%d x %d [SAR %d:%d]", Integer.valueOf(this.f38027i), Integer.valueOf(this.f38028j), Integer.valueOf(this.f38033o), Integer.valueOf(this.f38034p));
        }

        /* renamed from: d */
        public String m158d() {
            int i;
            int i2 = this.f38029k;
            return (i2 <= 0 || (i = this.f38030l) <= 0) ? "N/A" : String.valueOf(i2 / i);
        }

        /* renamed from: e */
        public String m157e() {
            long j = this.f38026h;
            return j <= 0 ? "N/A" : j < 1000 ? String.format(Locale.US, "%d bit/s", Long.valueOf(this.f38026h)) : String.format(Locale.US, "%d kb/s", Long.valueOf(this.f38026h / 1000));
        }

        /* renamed from: f */
        public String m156f() {
            return this.f38035q <= 0 ? "N/A" : String.format(Locale.US, "%d Hz", Integer.valueOf(this.f38035q));
        }

        /* renamed from: g */
        public String m155g() {
            long j = this.f38036r;
            return j <= 0 ? "N/A" : j == 4 ? "mono" : j == 3 ? "stereo" : String.format(Locale.US, "%x", Long.valueOf(this.f38036r));
        }
    }
}
