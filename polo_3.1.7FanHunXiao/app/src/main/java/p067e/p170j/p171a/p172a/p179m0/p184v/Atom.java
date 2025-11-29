package p067e.p170j.p171a.p172a.p179m0.p184v;

import android.support.annotation.Nullable;
import android.support.p001v4.view.ViewCompat;
import com.lzy.okgo.cache.CacheEntity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.v.c */
/* loaded from: classes.dex */
public abstract class Atom {

    /* renamed from: a */
    public final int f14190a;

    /* renamed from: b */
    public static final int f14140b = C4643i0.m6238b("ftyp");

    /* renamed from: c */
    public static final int f14142c = C4643i0.m6238b("avc1");

    /* renamed from: d */
    public static final int f14144d = C4643i0.m6238b("avc3");

    /* renamed from: e */
    public static final int f14146e = C4643i0.m6238b("hvc1");

    /* renamed from: f */
    public static final int f14148f = C4643i0.m6238b("hev1");

    /* renamed from: g */
    public static final int f14150g = C4643i0.m6238b("s263");

    /* renamed from: h */
    public static final int f14152h = C4643i0.m6238b("d263");

    /* renamed from: i */
    public static final int f14154i = C4643i0.m6238b("mdat");

    /* renamed from: j */
    public static final int f14156j = C4643i0.m6238b("mp4a");

    /* renamed from: k */
    public static final int f14158k = C4643i0.m6238b(".mp3");

    /* renamed from: l */
    public static final int f14160l = C4643i0.m6238b("wave");

    /* renamed from: m */
    public static final int f14162m = C4643i0.m6238b("lpcm");

    /* renamed from: n */
    public static final int f14164n = C4643i0.m6238b("sowt");

    /* renamed from: o */
    public static final int f14166o = C4643i0.m6238b("ac-3");

    /* renamed from: p */
    public static final int f14168p = C4643i0.m6238b("dac3");

    /* renamed from: q */
    public static final int f14170q = C4643i0.m6238b("ec-3");

    /* renamed from: r */
    public static final int f14172r = C4643i0.m6238b("dec3");

    /* renamed from: s */
    public static final int f14174s = C4643i0.m6238b("dtsc");

    /* renamed from: t */
    public static final int f14176t = C4643i0.m6238b("dtsh");

    /* renamed from: u */
    public static final int f14178u = C4643i0.m6238b("dtsl");

    /* renamed from: v */
    public static final int f14180v = C4643i0.m6238b("dtse");

    /* renamed from: w */
    public static final int f14182w = C4643i0.m6238b("ddts");

    /* renamed from: x */
    public static final int f14184x = C4643i0.m6238b("tfdt");

    /* renamed from: y */
    public static final int f14186y = C4643i0.m6238b("tfhd");

    /* renamed from: z */
    public static final int f14188z = C4643i0.m6238b("trex");

    /* renamed from: A */
    public static final int f14092A = C4643i0.m6238b("trun");

    /* renamed from: B */
    public static final int f14094B = C4643i0.m6238b("sidx");

    /* renamed from: C */
    public static final int f14096C = C4643i0.m6238b("moov");

    /* renamed from: D */
    public static final int f14098D = C4643i0.m6238b("mvhd");

    /* renamed from: E */
    public static final int f14100E = C4643i0.m6238b("trak");

    /* renamed from: F */
    public static final int f14102F = C4643i0.m6238b("mdia");

    /* renamed from: G */
    public static final int f14104G = C4643i0.m6238b("minf");

    /* renamed from: H */
    public static final int f14106H = C4643i0.m6238b("stbl");

    /* renamed from: I */
    public static final int f14108I = C4643i0.m6238b("avcC");

    /* renamed from: J */
    public static final int f14110J = C4643i0.m6238b("hvcC");

    /* renamed from: K */
    public static final int f14112K = C4643i0.m6238b("esds");

    /* renamed from: L */
    public static final int f14114L = C4643i0.m6238b("moof");

    /* renamed from: M */
    public static final int f14116M = C4643i0.m6238b("traf");

    /* renamed from: N */
    public static final int f14118N = C4643i0.m6238b("mvex");

    /* renamed from: O */
    public static final int f14120O = C4643i0.m6238b("mehd");

    /* renamed from: P */
    public static final int f14122P = C4643i0.m6238b("tkhd");

    /* renamed from: Q */
    public static final int f14124Q = C4643i0.m6238b("edts");

    /* renamed from: R */
    public static final int f14126R = C4643i0.m6238b("elst");

    /* renamed from: S */
    public static final int f14128S = C4643i0.m6238b("mdhd");

    /* renamed from: T */
    public static final int f14130T = C4643i0.m6238b("hdlr");

    /* renamed from: U */
    public static final int f14132U = C4643i0.m6238b("stsd");

    /* renamed from: V */
    public static final int f14134V = C4643i0.m6238b("pssh");

    /* renamed from: W */
    public static final int f14135W = C4643i0.m6238b("sinf");

    /* renamed from: X */
    public static final int f14136X = C4643i0.m6238b("schm");

    /* renamed from: Y */
    public static final int f14137Y = C4643i0.m6238b("schi");

    /* renamed from: Z */
    public static final int f14138Z = C4643i0.m6238b("tenc");

    /* renamed from: a0 */
    public static final int f14139a0 = C4643i0.m6238b("encv");

    /* renamed from: b0 */
    public static final int f14141b0 = C4643i0.m6238b("enca");

    /* renamed from: c0 */
    public static final int f14143c0 = C4643i0.m6238b("frma");

    /* renamed from: d0 */
    public static final int f14145d0 = C4643i0.m6238b("saiz");

    /* renamed from: e0 */
    public static final int f14147e0 = C4643i0.m6238b("saio");

    /* renamed from: f0 */
    public static final int f14149f0 = C4643i0.m6238b("sbgp");

    /* renamed from: g0 */
    public static final int f14151g0 = C4643i0.m6238b("sgpd");

    /* renamed from: h0 */
    public static final int f14153h0 = C4643i0.m6238b("uuid");

    /* renamed from: i0 */
    public static final int f14155i0 = C4643i0.m6238b("senc");

    /* renamed from: j0 */
    public static final int f14157j0 = C4643i0.m6238b("pasp");

    /* renamed from: k0 */
    public static final int f14159k0 = C4643i0.m6238b("TTML");

    /* renamed from: l0 */
    public static final int f14161l0 = C4643i0.m6238b("mp4v");

    /* renamed from: m0 */
    public static final int f14163m0 = C4643i0.m6238b("stts");

    /* renamed from: n0 */
    public static final int f14165n0 = C4643i0.m6238b("stss");

    /* renamed from: o0 */
    public static final int f14167o0 = C4643i0.m6238b("ctts");

    /* renamed from: p0 */
    public static final int f14169p0 = C4643i0.m6238b("stsc");

    /* renamed from: q0 */
    public static final int f14171q0 = C4643i0.m6238b("stsz");

    /* renamed from: r0 */
    public static final int f14173r0 = C4643i0.m6238b("stz2");

    /* renamed from: s0 */
    public static final int f14175s0 = C4643i0.m6238b("stco");

    /* renamed from: t0 */
    public static final int f14177t0 = C4643i0.m6238b("co64");

    /* renamed from: u0 */
    public static final int f14179u0 = C4643i0.m6238b("tx3g");

    /* renamed from: v0 */
    public static final int f14181v0 = C4643i0.m6238b("wvtt");

    /* renamed from: w0 */
    public static final int f14183w0 = C4643i0.m6238b("stpp");

    /* renamed from: x0 */
    public static final int f14185x0 = C4643i0.m6238b("c608");

    /* renamed from: y0 */
    public static final int f14187y0 = C4643i0.m6238b("samr");

    /* renamed from: z0 */
    public static final int f14189z0 = C4643i0.m6238b("sawb");

    /* renamed from: A0 */
    public static final int f14093A0 = C4643i0.m6238b("udta");

    /* renamed from: B0 */
    public static final int f14095B0 = C4643i0.m6238b("meta");

    /* renamed from: C0 */
    public static final int f14097C0 = C4643i0.m6238b("ilst");

    /* renamed from: D0 */
    public static final int f14099D0 = C4643i0.m6238b("mean");

    /* renamed from: E0 */
    public static final int f14101E0 = C4643i0.m6238b("name");

    /* renamed from: F0 */
    public static final int f14103F0 = C4643i0.m6238b(CacheEntity.DATA);

    /* renamed from: G0 */
    public static final int f14105G0 = C4643i0.m6238b("emsg");

    /* renamed from: H0 */
    public static final int f14107H0 = C4643i0.m6238b("st3d");

    /* renamed from: I0 */
    public static final int f14109I0 = C4643i0.m6238b("sv3d");

    /* renamed from: J0 */
    public static final int f14111J0 = C4643i0.m6238b("proj");

    /* renamed from: K0 */
    public static final int f14113K0 = C4643i0.m6238b("vp08");

    /* renamed from: L0 */
    public static final int f14115L0 = C4643i0.m6238b("vp09");

    /* renamed from: M0 */
    public static final int f14117M0 = C4643i0.m6238b("vpcC");

    /* renamed from: N0 */
    public static final int f14119N0 = C4643i0.m6238b("camm");

    /* renamed from: O0 */
    public static final int f14121O0 = C4643i0.m6238b("alac");

    /* renamed from: P0 */
    public static final int f14123P0 = C4643i0.m6238b("alaw");

    /* renamed from: Q0 */
    public static final int f14125Q0 = C4643i0.m6238b("ulaw");

    /* renamed from: R0 */
    public static final int f14127R0 = C4643i0.m6238b("Opus");

    /* renamed from: S0 */
    public static final int f14129S0 = C4643i0.m6238b("dOps");

    /* renamed from: T0 */
    public static final int f14131T0 = C4643i0.m6238b("fLaC");

    /* renamed from: U0 */
    public static final int f14133U0 = C4643i0.m6238b("dfLa");

    /* compiled from: Atom.java */
    /* renamed from: e.j.a.a.m0.v.c$a */
    /* loaded from: classes.dex */
    public static final class C4426a extends Atom {

        /* renamed from: V0 */
        public final long f14191V0;

        /* renamed from: W0 */
        public final List<C4427b> f14192W0 = new ArrayList();

        /* renamed from: X0 */
        public final List<C4426a> f14193X0 = new ArrayList();

        public C4426a(int i, long j) {
            super(i);
            this.f14191V0 = j;
        }

        /* renamed from: a */
        public void m8169a(C4427b bVar) {
            this.f14192W0.add(bVar);
        }

        @Nullable
        /* renamed from: d */
        public C4426a m8168d(int i) {
            int size = this.f14193X0.size();
            for (int i2 = 0; i2 < size; i2++) {
                C4426a aVar = this.f14193X0.get(i2);
                if (aVar.f14190a == i) {
                    return aVar;
                }
            }
            return null;
        }

        @Nullable
        /* renamed from: e */
        public C4427b m8167e(int i) {
            int size = this.f14192W0.size();
            for (int i2 = 0; i2 < size; i2++) {
                C4427b bVar = this.f14192W0.get(i2);
                if (bVar.f14190a == i) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p184v.Atom
        public String toString() {
            return Atom.m8173a(this.f14190a) + " leaves: " + Arrays.toString(this.f14192W0.toArray()) + " containers: " + Arrays.toString(this.f14193X0.toArray());
        }

        /* renamed from: a */
        public void m8170a(C4426a aVar) {
            this.f14193X0.add(aVar);
        }
    }

    /* compiled from: Atom.java */
    /* renamed from: e.j.a.a.m0.v.c$b */
    /* loaded from: classes.dex */
    public static final class C4427b extends Atom {

        /* renamed from: V0 */
        public final ParsableByteArray f14194V0;

        public C4427b(int i, ParsableByteArray vVar) {
            super(i);
            this.f14194V0 = vVar;
        }
    }

    static {
        C4643i0.m6238b("vmhd");
    }

    public Atom(int i) {
        this.f14190a = i;
    }

    /* renamed from: a */
    public static String m8173a(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    /* renamed from: b */
    public static int m8172b(int i) {
        return i & ViewCompat.MEASURED_SIZE_MASK;
    }

    /* renamed from: c */
    public static int m8171c(int i) {
        return (i >> 24) & 255;
    }

    public String toString() {
        return m8173a(this.f14190a);
    }
}
