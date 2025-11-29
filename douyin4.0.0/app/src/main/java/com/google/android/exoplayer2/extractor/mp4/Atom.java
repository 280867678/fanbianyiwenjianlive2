package com.google.android.exoplayer2.extractor.mp4;

import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.a */
/* loaded from: classes.dex */
abstract class Atom {

    /* renamed from: a */
    public static final int f16617a = 8;

    /* renamed from: b */
    public static final int f16664b = 12;

    /* renamed from: c */
    public static final int f16665c = 16;

    /* renamed from: d */
    public static final int f16666d = 1;

    /* renamed from: e */
    public static final int f16667e = 0;

    /* renamed from: aU */
    public final int f16689aU;

    /* renamed from: f */
    public static final int f16668f = C2855ab.m22906h("ftyp");

    /* renamed from: g */
    public static final int f16669g = C2855ab.m22906h("avc1");

    /* renamed from: h */
    public static final int f16670h = C2855ab.m22906h("avc3");

    /* renamed from: i */
    public static final int f16671i = C2855ab.m22906h("hvc1");

    /* renamed from: j */
    public static final int f16672j = C2855ab.m22906h("hev1");

    /* renamed from: k */
    public static final int f16673k = C2855ab.m22906h("s263");

    /* renamed from: l */
    public static final int f16674l = C2855ab.m22906h("d263");

    /* renamed from: m */
    public static final int f16675m = C2855ab.m22906h("mdat");

    /* renamed from: n */
    public static final int f16676n = C2855ab.m22906h("mp4a");

    /* renamed from: o */
    public static final int f16677o = C2855ab.m22906h(DefaultHlsExtractorFactory.f18307d);

    /* renamed from: p */
    public static final int f16678p = C2855ab.m22906h("wave");

    /* renamed from: q */
    public static final int f16679q = C2855ab.m22906h("lpcm");

    /* renamed from: r */
    public static final int f16680r = C2855ab.m22906h("sowt");

    /* renamed from: s */
    public static final int f16681s = C2855ab.m22906h("ac-3");

    /* renamed from: t */
    public static final int f16682t = C2855ab.m22906h("dac3");

    /* renamed from: u */
    public static final int f16683u = C2855ab.m22906h("ec-3");

    /* renamed from: v */
    public static final int f16684v = C2855ab.m22906h("dec3");

    /* renamed from: w */
    public static final int f16685w = C2855ab.m22906h("dtsc");

    /* renamed from: x */
    public static final int f16686x = C2855ab.m22906h("dtsh");

    /* renamed from: y */
    public static final int f16687y = C2855ab.m22906h("dtsl");

    /* renamed from: z */
    public static final int f16688z = C2855ab.m22906h("dtse");

    /* renamed from: A */
    public static final int f16591A = C2855ab.m22906h("ddts");

    /* renamed from: B */
    public static final int f16592B = C2855ab.m22906h("tfdt");

    /* renamed from: C */
    public static final int f16593C = C2855ab.m22906h("tfhd");

    /* renamed from: D */
    public static final int f16594D = C2855ab.m22906h("trex");

    /* renamed from: E */
    public static final int f16595E = C2855ab.m22906h("trun");

    /* renamed from: F */
    public static final int f16596F = C2855ab.m22906h("sidx");

    /* renamed from: G */
    public static final int f16597G = C2855ab.m22906h("moov");

    /* renamed from: H */
    public static final int f16598H = C2855ab.m22906h("mvhd");

    /* renamed from: I */
    public static final int f16599I = C2855ab.m22906h("trak");

    /* renamed from: J */
    public static final int f16600J = C2855ab.m22906h("mdia");

    /* renamed from: K */
    public static final int f16601K = C2855ab.m22906h("minf");

    /* renamed from: L */
    public static final int f16602L = C2855ab.m22906h("stbl");

    /* renamed from: M */
    public static final int f16603M = C2855ab.m22906h("avcC");

    /* renamed from: N */
    public static final int f16604N = C2855ab.m22906h("hvcC");

    /* renamed from: O */
    public static final int f16605O = C2855ab.m22906h("esds");

    /* renamed from: P */
    public static final int f16606P = C2855ab.m22906h("moof");

    /* renamed from: Q */
    public static final int f16607Q = C2855ab.m22906h("traf");

    /* renamed from: R */
    public static final int f16608R = C2855ab.m22906h("mvex");

    /* renamed from: S */
    public static final int f16609S = C2855ab.m22906h("mehd");

    /* renamed from: T */
    public static final int f16610T = C2855ab.m22906h("tkhd");

    /* renamed from: U */
    public static final int f16611U = C2855ab.m22906h("edts");

    /* renamed from: V */
    public static final int f16612V = C2855ab.m22906h("elst");

    /* renamed from: W */
    public static final int f16613W = C2855ab.m22906h("mdhd");

    /* renamed from: X */
    public static final int f16614X = C2855ab.m22906h("hdlr");

    /* renamed from: Y */
    public static final int f16615Y = C2855ab.m22906h("stsd");

    /* renamed from: Z */
    public static final int f16616Z = C2855ab.m22906h("pssh");

    /* renamed from: aa */
    public static final int f16638aa = C2855ab.m22906h("sinf");

    /* renamed from: ab */
    public static final int f16639ab = C2855ab.m22906h("schm");

    /* renamed from: ac */
    public static final int f16640ac = C2855ab.m22906h("schi");

    /* renamed from: ad */
    public static final int f16641ad = C2855ab.m22906h("tenc");

    /* renamed from: ae */
    public static final int f16642ae = C2855ab.m22906h("encv");

    /* renamed from: af */
    public static final int f16643af = C2855ab.m22906h("enca");

    /* renamed from: ag */
    public static final int f16644ag = C2855ab.m22906h("frma");

    /* renamed from: ah */
    public static final int f16645ah = C2855ab.m22906h("saiz");

    /* renamed from: ai */
    public static final int f16646ai = C2855ab.m22906h("saio");

    /* renamed from: aj */
    public static final int f16647aj = C2855ab.m22906h("sbgp");

    /* renamed from: ak */
    public static final int f16648ak = C2855ab.m22906h("sgpd");

    /* renamed from: al */
    public static final int f16649al = C2855ab.m22906h("uuid");

    /* renamed from: am */
    public static final int f16650am = C2855ab.m22906h("senc");

    /* renamed from: an */
    public static final int f16651an = C2855ab.m22906h("pasp");

    /* renamed from: ao */
    public static final int f16652ao = C2855ab.m22906h("TTML");

    /* renamed from: ap */
    public static final int f16653ap = C2855ab.m22906h("vmhd");

    /* renamed from: aq */
    public static final int f16654aq = C2855ab.m22906h("mp4v");

    /* renamed from: ar */
    public static final int f16655ar = C2855ab.m22906h("stts");

    /* renamed from: as */
    public static final int f16656as = C2855ab.m22906h("stss");

    /* renamed from: at */
    public static final int f16657at = C2855ab.m22906h("ctts");

    /* renamed from: au */
    public static final int f16658au = C2855ab.m22906h("stsc");

    /* renamed from: av */
    public static final int f16659av = C2855ab.m22906h("stsz");

    /* renamed from: aw */
    public static final int f16660aw = C2855ab.m22906h("stz2");

    /* renamed from: ax */
    public static final int f16661ax = C2855ab.m22906h("stco");

    /* renamed from: ay */
    public static final int f16662ay = C2855ab.m22906h("co64");

    /* renamed from: az */
    public static final int f16663az = C2855ab.m22906h("tx3g");

    /* renamed from: aA */
    public static final int f16618aA = C2855ab.m22906h("wvtt");

    /* renamed from: aB */
    public static final int f16619aB = C2855ab.m22906h("stpp");

    /* renamed from: aC */
    public static final int f16620aC = C2855ab.m22906h("c608");

    /* renamed from: aD */
    public static final int f16621aD = C2855ab.m22906h("samr");

    /* renamed from: aE */
    public static final int f16622aE = C2855ab.m22906h("sawb");

    /* renamed from: aF */
    public static final int f16623aF = C2855ab.m22906h("udta");

    /* renamed from: aG */
    public static final int f16624aG = C2855ab.m22906h("meta");

    /* renamed from: aH */
    public static final int f16625aH = C2855ab.m22906h("ilst");

    /* renamed from: aI */
    public static final int f16626aI = C2855ab.m22906h("mean");

    /* renamed from: aJ */
    public static final int f16627aJ = C2855ab.m22906h("name");

    /* renamed from: aK */
    public static final int f16628aK = C2855ab.m22906h("data");

    /* renamed from: aL */
    public static final int f16629aL = C2855ab.m22906h("emsg");

    /* renamed from: aM */
    public static final int f16630aM = C2855ab.m22906h("st3d");

    /* renamed from: aN */
    public static final int f16631aN = C2855ab.m22906h("sv3d");

    /* renamed from: aO */
    public static final int f16632aO = C2855ab.m22906h("proj");

    /* renamed from: aP */
    public static final int f16633aP = C2855ab.m22906h("vp08");

    /* renamed from: aQ */
    public static final int f16634aQ = C2855ab.m22906h("vp09");

    /* renamed from: aR */
    public static final int f16635aR = C2855ab.m22906h("vpcC");

    /* renamed from: aS */
    public static final int f16636aS = C2855ab.m22906h("camm");

    /* renamed from: aT */
    public static final int f16637aT = C2855ab.m22906h("alac");

    /* renamed from: a */
    public static int m25521a(int i) {
        return (i >> 24) & 255;
    }

    /* renamed from: b */
    public static int m25520b(int i) {
        return i & ViewCompat.f5178r;
    }

    public Atom(int i) {
        this.f16689aU = i;
    }

    public String toString() {
        return m25519c(this.f16689aU);
    }

    /* compiled from: Atom.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.a$b */
    /* loaded from: classes.dex */
    static final class C2542b extends Atom {

        /* renamed from: aV */
        public final ParsableByteArray f16693aV;

        public C2542b(int i, ParsableByteArray qVar) {
            super(i);
            this.f16693aV = qVar;
        }
    }

    /* compiled from: Atom.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.a$a */
    /* loaded from: classes.dex */
    static final class C2541a extends Atom {

        /* renamed from: aV */
        public final long f16690aV;

        /* renamed from: aW */
        public final List<C2542b> f16691aW = new ArrayList();

        /* renamed from: aX */
        public final List<C2541a> f16692aX = new ArrayList();

        public C2541a(int i, long j) {
            super(i);
            this.f16690aV = j;
        }

        /* renamed from: a */
        public void m25517a(C2542b bVar) {
            this.f16691aW.add(bVar);
        }

        /* renamed from: a */
        public void m25518a(C2541a aVar) {
            this.f16692aX.add(aVar);
        }

        /* renamed from: d */
        public C2542b m25516d(int i) {
            int size = this.f16691aW.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2542b bVar = this.f16691aW.get(i2);
                if (bVar.f16689aU == i) {
                    return bVar;
                }
            }
            return null;
        }

        /* renamed from: e */
        public C2541a m25515e(int i) {
            int size = this.f16692aX.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2541a aVar = this.f16692aX.get(i2);
                if (aVar.f16689aU == i) {
                    return aVar;
                }
            }
            return null;
        }

        /* renamed from: f */
        public int m25514f(int i) {
            int size = this.f16691aW.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f16691aW.get(i3).f16689aU == i) {
                    i2++;
                }
            }
            int size2 = this.f16692aX.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (this.f16692aX.get(i4).f16689aU == i) {
                    i2++;
                }
            }
            return i2;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.Atom
        public String toString() {
            return m25519c(this.f16689aU) + " leaves: " + Arrays.toString(this.f16691aW.toArray()) + " containers: " + Arrays.toString(this.f16692aX.toArray());
        }
    }

    /* renamed from: c */
    public static String m25519c(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }
}
