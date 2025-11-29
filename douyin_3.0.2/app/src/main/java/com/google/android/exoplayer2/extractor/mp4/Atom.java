package com.google.android.exoplayer2.extractor.mp4;

import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.a */
/* loaded from: classes.dex */
abstract class Atom {

    /* renamed from: a */
    public static final int f14591a = 8;

    /* renamed from: b */
    public static final int f14638b = 12;

    /* renamed from: c */
    public static final int f14639c = 16;

    /* renamed from: d */
    public static final int f14640d = 1;

    /* renamed from: e */
    public static final int f14641e = 0;

    /* renamed from: aU */
    public final int f14663aU;

    /* renamed from: f */
    public static final int f14642f = C2493ab.m20321h("ftyp");

    /* renamed from: g */
    public static final int f14643g = C2493ab.m20321h("avc1");

    /* renamed from: h */
    public static final int f14644h = C2493ab.m20321h("avc3");

    /* renamed from: i */
    public static final int f14645i = C2493ab.m20321h("hvc1");

    /* renamed from: j */
    public static final int f14646j = C2493ab.m20321h("hev1");

    /* renamed from: k */
    public static final int f14647k = C2493ab.m20321h("s263");

    /* renamed from: l */
    public static final int f14648l = C2493ab.m20321h("d263");

    /* renamed from: m */
    public static final int f14649m = C2493ab.m20321h("mdat");

    /* renamed from: n */
    public static final int f14650n = C2493ab.m20321h("mp4a");

    /* renamed from: o */
    public static final int f14651o = C2493ab.m20321h(DefaultHlsExtractorFactory.f16281d);

    /* renamed from: p */
    public static final int f14652p = C2493ab.m20321h("wave");

    /* renamed from: q */
    public static final int f14653q = C2493ab.m20321h("lpcm");

    /* renamed from: r */
    public static final int f14654r = C2493ab.m20321h("sowt");

    /* renamed from: s */
    public static final int f14655s = C2493ab.m20321h("ac-3");

    /* renamed from: t */
    public static final int f14656t = C2493ab.m20321h("dac3");

    /* renamed from: u */
    public static final int f14657u = C2493ab.m20321h("ec-3");

    /* renamed from: v */
    public static final int f14658v = C2493ab.m20321h("dec3");

    /* renamed from: w */
    public static final int f14659w = C2493ab.m20321h("dtsc");

    /* renamed from: x */
    public static final int f14660x = C2493ab.m20321h("dtsh");

    /* renamed from: y */
    public static final int f14661y = C2493ab.m20321h("dtsl");

    /* renamed from: z */
    public static final int f14662z = C2493ab.m20321h("dtse");

    /* renamed from: A */
    public static final int f14565A = C2493ab.m20321h("ddts");

    /* renamed from: B */
    public static final int f14566B = C2493ab.m20321h("tfdt");

    /* renamed from: C */
    public static final int f14567C = C2493ab.m20321h("tfhd");

    /* renamed from: D */
    public static final int f14568D = C2493ab.m20321h("trex");

    /* renamed from: E */
    public static final int f14569E = C2493ab.m20321h("trun");

    /* renamed from: F */
    public static final int f14570F = C2493ab.m20321h("sidx");

    /* renamed from: G */
    public static final int f14571G = C2493ab.m20321h("moov");

    /* renamed from: H */
    public static final int f14572H = C2493ab.m20321h("mvhd");

    /* renamed from: I */
    public static final int f14573I = C2493ab.m20321h("trak");

    /* renamed from: J */
    public static final int f14574J = C2493ab.m20321h("mdia");

    /* renamed from: K */
    public static final int f14575K = C2493ab.m20321h("minf");

    /* renamed from: L */
    public static final int f14576L = C2493ab.m20321h("stbl");

    /* renamed from: M */
    public static final int f14577M = C2493ab.m20321h("avcC");

    /* renamed from: N */
    public static final int f14578N = C2493ab.m20321h("hvcC");

    /* renamed from: O */
    public static final int f14579O = C2493ab.m20321h("esds");

    /* renamed from: P */
    public static final int f14580P = C2493ab.m20321h("moof");

    /* renamed from: Q */
    public static final int f14581Q = C2493ab.m20321h("traf");

    /* renamed from: R */
    public static final int f14582R = C2493ab.m20321h("mvex");

    /* renamed from: S */
    public static final int f14583S = C2493ab.m20321h("mehd");

    /* renamed from: T */
    public static final int f14584T = C2493ab.m20321h("tkhd");

    /* renamed from: U */
    public static final int f14585U = C2493ab.m20321h("edts");

    /* renamed from: V */
    public static final int f14586V = C2493ab.m20321h("elst");

    /* renamed from: W */
    public static final int f14587W = C2493ab.m20321h("mdhd");

    /* renamed from: X */
    public static final int f14588X = C2493ab.m20321h("hdlr");

    /* renamed from: Y */
    public static final int f14589Y = C2493ab.m20321h("stsd");

    /* renamed from: Z */
    public static final int f14590Z = C2493ab.m20321h("pssh");

    /* renamed from: aa */
    public static final int f14612aa = C2493ab.m20321h("sinf");

    /* renamed from: ab */
    public static final int f14613ab = C2493ab.m20321h("schm");

    /* renamed from: ac */
    public static final int f14614ac = C2493ab.m20321h("schi");

    /* renamed from: ad */
    public static final int f14615ad = C2493ab.m20321h("tenc");

    /* renamed from: ae */
    public static final int f14616ae = C2493ab.m20321h("encv");

    /* renamed from: af */
    public static final int f14617af = C2493ab.m20321h("enca");

    /* renamed from: ag */
    public static final int f14618ag = C2493ab.m20321h("frma");

    /* renamed from: ah */
    public static final int f14619ah = C2493ab.m20321h("saiz");

    /* renamed from: ai */
    public static final int f14620ai = C2493ab.m20321h("saio");

    /* renamed from: aj */
    public static final int f14621aj = C2493ab.m20321h("sbgp");

    /* renamed from: ak */
    public static final int f14622ak = C2493ab.m20321h("sgpd");

    /* renamed from: al */
    public static final int f14623al = C2493ab.m20321h("uuid");

    /* renamed from: am */
    public static final int f14624am = C2493ab.m20321h("senc");

    /* renamed from: an */
    public static final int f14625an = C2493ab.m20321h("pasp");

    /* renamed from: ao */
    public static final int f14626ao = C2493ab.m20321h("TTML");

    /* renamed from: ap */
    public static final int f14627ap = C2493ab.m20321h("vmhd");

    /* renamed from: aq */
    public static final int f14628aq = C2493ab.m20321h("mp4v");

    /* renamed from: ar */
    public static final int f14629ar = C2493ab.m20321h("stts");

    /* renamed from: as */
    public static final int f14630as = C2493ab.m20321h("stss");

    /* renamed from: at */
    public static final int f14631at = C2493ab.m20321h("ctts");

    /* renamed from: au */
    public static final int f14632au = C2493ab.m20321h("stsc");

    /* renamed from: av */
    public static final int f14633av = C2493ab.m20321h("stsz");

    /* renamed from: aw */
    public static final int f14634aw = C2493ab.m20321h("stz2");

    /* renamed from: ax */
    public static final int f14635ax = C2493ab.m20321h("stco");

    /* renamed from: ay */
    public static final int f14636ay = C2493ab.m20321h("co64");

    /* renamed from: az */
    public static final int f14637az = C2493ab.m20321h("tx3g");

    /* renamed from: aA */
    public static final int f14592aA = C2493ab.m20321h("wvtt");

    /* renamed from: aB */
    public static final int f14593aB = C2493ab.m20321h("stpp");

    /* renamed from: aC */
    public static final int f14594aC = C2493ab.m20321h("c608");

    /* renamed from: aD */
    public static final int f14595aD = C2493ab.m20321h("samr");

    /* renamed from: aE */
    public static final int f14596aE = C2493ab.m20321h("sawb");

    /* renamed from: aF */
    public static final int f14597aF = C2493ab.m20321h("udta");

    /* renamed from: aG */
    public static final int f14598aG = C2493ab.m20321h("meta");

    /* renamed from: aH */
    public static final int f14599aH = C2493ab.m20321h("ilst");

    /* renamed from: aI */
    public static final int f14600aI = C2493ab.m20321h("mean");

    /* renamed from: aJ */
    public static final int f14601aJ = C2493ab.m20321h("name");

    /* renamed from: aK */
    public static final int f14602aK = C2493ab.m20321h("data");

    /* renamed from: aL */
    public static final int f14603aL = C2493ab.m20321h("emsg");

    /* renamed from: aM */
    public static final int f14604aM = C2493ab.m20321h("st3d");

    /* renamed from: aN */
    public static final int f14605aN = C2493ab.m20321h("sv3d");

    /* renamed from: aO */
    public static final int f14606aO = C2493ab.m20321h("proj");

    /* renamed from: aP */
    public static final int f14607aP = C2493ab.m20321h("vp08");

    /* renamed from: aQ */
    public static final int f14608aQ = C2493ab.m20321h("vp09");

    /* renamed from: aR */
    public static final int f14609aR = C2493ab.m20321h("vpcC");

    /* renamed from: aS */
    public static final int f14610aS = C2493ab.m20321h("camm");

    /* renamed from: aT */
    public static final int f14611aT = C2493ab.m20321h("alac");

    /* renamed from: a */
    public static int m22936a(int i) {
        return (i >> 24) & 255;
    }

    /* renamed from: b */
    public static int m22935b(int i) {
        return i & ViewCompat.f3798r;
    }

    public Atom(int i) {
        this.f14663aU = i;
    }

    public String toString() {
        return m22934c(this.f14663aU);
    }

    /* compiled from: Atom.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.a$b */
    /* loaded from: classes.dex */
    static final class C2180b extends Atom {

        /* renamed from: aV */
        public final ParsableByteArray f14667aV;

        public C2180b(int i, ParsableByteArray qVar) {
            super(i);
            this.f14667aV = qVar;
        }
    }

    /* compiled from: Atom.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.a$a */
    /* loaded from: classes.dex */
    static final class C2179a extends Atom {

        /* renamed from: aV */
        public final long f14664aV;

        /* renamed from: aW */
        public final List<C2180b> f14665aW = new ArrayList();

        /* renamed from: aX */
        public final List<C2179a> f14666aX = new ArrayList();

        public C2179a(int i, long j) {
            super(i);
            this.f14664aV = j;
        }

        /* renamed from: a */
        public void m22932a(C2180b bVar) {
            this.f14665aW.add(bVar);
        }

        /* renamed from: a */
        public void m22933a(C2179a aVar) {
            this.f14666aX.add(aVar);
        }

        /* renamed from: d */
        public C2180b m22931d(int i) {
            int size = this.f14665aW.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2180b bVar = this.f14665aW.get(i2);
                if (bVar.f14663aU == i) {
                    return bVar;
                }
            }
            return null;
        }

        /* renamed from: e */
        public C2179a m22930e(int i) {
            int size = this.f14666aX.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2179a aVar = this.f14666aX.get(i2);
                if (aVar.f14663aU == i) {
                    return aVar;
                }
            }
            return null;
        }

        /* renamed from: f */
        public int m22929f(int i) {
            int size = this.f14665aW.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f14665aW.get(i3).f14663aU == i) {
                    i2++;
                }
            }
            int size2 = this.f14666aX.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (this.f14666aX.get(i4).f14663aU == i) {
                    i2++;
                }
            }
            return i2;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.Atom
        public String toString() {
            return m22934c(this.f14663aU) + " leaves: " + Arrays.toString(this.f14665aW.toArray()) + " containers: " + Arrays.toString(this.f14666aX.toArray());
        }
    }

    /* renamed from: c */
    public static String m22934c(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }
}
