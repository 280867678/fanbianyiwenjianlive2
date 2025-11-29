package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.source.hls.C6482d;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import com.googlecode.mp4parser.p235b.C7316a;
import com.googlecode.mp4parser.p235b.C7373d;
import com.googlecode.mp4parser.p235b.C7378e;
import com.googlecode.mp4parser.p235b.p237b.C7338as;
import com.googlecode.mp4parser.p235b.p240e.C7385d;
import com.googlecode.mp4parser.p235b.p242g.C7410b;
import com.googlecode.mp4parser.p235b.p242g.p244b.C7416e;
import com.googlecode.mp4parser.p235b.p242g.p244b.C7417f;
import com.googlecode.mp4parser.p235b.p246i.C7430a;
import com.p117c.p118a.p119a.C3816ad;
import com.p117c.p118a.p119a.C3817ae;
import com.p117c.p118a.p119a.C3818af;
import com.p117c.p118a.p119a.C3819ag;
import com.p117c.p118a.p119a.C3820ah;
import com.p117c.p118a.p119a.C3821ai;
import com.p117c.p118a.p119a.C3824al;
import com.p117c.p118a.p119a.C3828ao;
import com.p117c.p118a.p119a.C3833as;
import com.p117c.p118a.p119a.C3834at;
import com.p117c.p118a.p119a.C3835au;
import com.p117c.p118a.p119a.C3836av;
import com.p117c.p118a.p119a.C3838aw;
import com.p117c.p118a.p119a.C3839ax;
import com.p117c.p118a.p119a.C3841az;
import com.p117c.p118a.p119a.C3849bc;
import com.p117c.p118a.p119a.C3850bd;
import com.p117c.p118a.p119a.C3853bf;
import com.p117c.p118a.p119a.C3854bg;
import com.p117c.p118a.p119a.C3858bk;
import com.p117c.p118a.p119a.C3859bl;
import com.p117c.p118a.p119a.C3860bm;
import com.p117c.p118a.p119a.C3882e;
import com.p117c.p118a.p119a.C3903i;
import com.p117c.p118a.p119a.C3912q;
import com.p117c.p118a.p119a.C3913r;
import com.p117c.p118a.p119a.C3915s;
import com.p117c.p118a.p119a.C3920x;
import com.p117c.p118a.p119a.p120a.C3806c;
import com.p117c.p118a.p119a.p120a.C3810g;
import com.p117c.p118a.p119a.p122c.C3863a;
import com.p117c.p118a.p119a.p122c.C3864b;
import com.p117c.p118a.p119a.p122c.C3865c;
import com.p117c.p118a.p119a.p122c.C3871i;
import com.p117c.p118a.p119a.p122c.C3872j;
import com.p117c.p118a.p119a.p122c.C3873k;
import com.p117c.p118a.p119a.p122c.C3874l;
import com.p117c.p118a.p119a.p122c.C3877n;
import com.p117c.p118a.p119a.p123d.C3880a;
import com.p117c.p118a.p119a.p124e.C3885c;
import com.p117c.p118a.p119a.p124e.C3890g;
import com.p117c.p118a.p119a.p124e.C3893h;
import com.p137d.p138a.p139a.C4323b;
import com.p137d.p138a.p139a.C4324c;
import com.p137d.p138a.p140b.C4325a;
import com.p137d.p138a.p140b.C4327c;
import com.p137d.p138a.p141c.C4338b;
import com.p137d.p138a.p141c.C4341e;
import com.p137d.p142b.p143a.C4358b;
import com.p137d.p142b.p143a.C4359c;
import com.p137d.p144c.p145a.C4360a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.a */
/* loaded from: classes4.dex */
abstract class AbstractC6208a {

    /* renamed from: a */
    public static final int f19029a = 8;

    /* renamed from: b */
    public static final int f19076b = 12;

    /* renamed from: c */
    public static final int f19077c = 16;

    /* renamed from: d */
    public static final int f19078d = 1;

    /* renamed from: e */
    public static final int f19079e = 0;

    /* renamed from: aU */
    public final int f19101aU;

    /* renamed from: f */
    public static final int f19080f = C6812ad.m47729h(C3915s.f11551a);

    /* renamed from: g */
    public static final int f19081g = C6812ad.m47729h(C3893h.f11477d);

    /* renamed from: h */
    public static final int f19082h = C6812ad.m47729h(C3893h.f11478e);

    /* renamed from: i */
    public static final int f19083i = C6812ad.m47729h(C3893h.f11480g);

    /* renamed from: j */
    public static final int f19084j = C6812ad.m47729h(C3893h.f11481h);

    /* renamed from: k */
    public static final int f19085k = C6812ad.m47729h(C3893h.f11476c);

    /* renamed from: l */
    public static final int f19086l = C6812ad.m47729h("d263");

    /* renamed from: m */
    public static final int f19087m = C6812ad.m47729h(C3880a.f11408a);

    /* renamed from: n */
    public static final int f19088n = C6812ad.m47729h(C3885c.f11427d);

    /* renamed from: o */
    public static final int f19089o = C6812ad.m47729h(C6482d.f20430d);

    /* renamed from: p */
    public static final int f19090p = C6812ad.m47729h(C3810g.f11192a);

    /* renamed from: q */
    public static final int f19091q = C6812ad.m47729h("lpcm");

    /* renamed from: r */
    public static final int f19092r = C6812ad.m47729h("sowt");

    /* renamed from: s */
    public static final int f19093s = C6812ad.m47729h(C3885c.f11431h);

    /* renamed from: t */
    public static final int f19094t = C6812ad.m47729h(C7316a.f24387a);

    /* renamed from: u */
    public static final int f19095u = C6812ad.m47729h(C3885c.f11432i);

    /* renamed from: v */
    public static final int f19096v = C6812ad.m47729h(C7378e.f24520a);

    /* renamed from: w */
    public static final int f19097w = C6812ad.m47729h("dtsc");

    /* renamed from: x */
    public static final int f19098x = C6812ad.m47729h(C3885c.f11435l);

    /* renamed from: y */
    public static final int f19099y = C6812ad.m47729h(C3885c.f11434k);

    /* renamed from: z */
    public static final int f19100z = C6812ad.m47729h(C3885c.f11436m);

    /* renamed from: A */
    public static final int f19003A = C6812ad.m47729h(C7373d.f24488a);

    /* renamed from: B */
    public static final int f19004B = C6812ad.m47729h(C3872j.f11376a);

    /* renamed from: C */
    public static final int f19005C = C6812ad.m47729h(C3874l.f11379a);

    /* renamed from: D */
    public static final int f19006D = C6812ad.m47729h(C3871i.f11370a);

    /* renamed from: E */
    public static final int f19007E = C6812ad.m47729h(C3877n.f11400a);

    /* renamed from: F */
    public static final int f19008F = C6812ad.m47729h(C7430a.f24753a);

    /* renamed from: G */
    public static final int f19009G = C6812ad.m47729h(C3820ah.f11226a);

    /* renamed from: H */
    public static final int f19010H = C6812ad.m47729h(C3821ai.f11227a);

    /* renamed from: I */
    public static final int f19011I = C6812ad.m47729h(C3853bf.f11320a);

    /* renamed from: J */
    public static final int f19012J = C6812ad.m47729h(C3816ad.f11215a);

    /* renamed from: K */
    public static final int f19013K = C6812ad.m47729h(C3818af.f11222a);

    /* renamed from: L */
    public static final int f19014L = C6812ad.m47729h(C3835au.f11276a);

    /* renamed from: M */
    public static final int f19015M = C6812ad.m47729h(C4325a.f12638a);

    /* renamed from: N */
    public static final int f19016N = C6812ad.m47729h(C4327c.f12657a);

    /* renamed from: O */
    public static final int f19017O = C6812ad.m47729h(C7410b.f24709c);

    /* renamed from: P */
    public static final int f19018P = C6812ad.m47729h(C3865c.f11352a);

    /* renamed from: Q */
    public static final int f19019Q = C6812ad.m47729h(C3873k.f11378a);

    /* renamed from: R */
    public static final int f19020R = C6812ad.m47729h(C3863a.f11349a);

    /* renamed from: S */
    public static final int f19021S = C6812ad.m47729h(C3864b.f11350a);

    /* renamed from: T */
    public static final int f19022T = C6812ad.m47729h(C3854bg.f11322a);

    /* renamed from: U */
    public static final int f19023U = C6812ad.m47729h(C3912q.f11544a);

    /* renamed from: V */
    public static final int f19024V = C6812ad.m47729h(C3913r.f11545a);

    /* renamed from: W */
    public static final int f19025W = C6812ad.m47729h(C3817ae.f11216a);

    /* renamed from: X */
    public static final int f19026X = C6812ad.m47729h(C3920x.f11566a);

    /* renamed from: Y */
    public static final int f19027Y = C6812ad.m47729h(C3833as.f11269a);

    /* renamed from: Z */
    public static final int f19028Z = C6812ad.m47729h(C4358b.f12783a);

    /* renamed from: aa */
    public static final int f19050aa = C6812ad.m47729h(C3828ao.f11258a);

    /* renamed from: ab */
    public static final int f19051ab = C6812ad.m47729h(C3839ax.f11284a);

    /* renamed from: ac */
    public static final int f19052ac = C6812ad.m47729h(C3838aw.f11283a);

    /* renamed from: ad */
    public static final int f19053ad = C6812ad.m47729h(C4359c.f12790d);

    /* renamed from: ae */
    public static final int f19054ae = C6812ad.m47729h(C3893h.f11482i);

    /* renamed from: af */
    public static final int f19055af = C6812ad.m47729h(C3885c.f11437n);

    /* renamed from: ag */
    public static final int f19056ag = C6812ad.m47729h(C3824al.f11248a);

    /* renamed from: ah */
    public static final int f19057ah = C6812ad.m47729h(C4324c.f12631a);

    /* renamed from: ai */
    public static final int f19058ai = C6812ad.m47729h(C4323b.f12627a);

    /* renamed from: aj */
    public static final int f19059aj = C6812ad.m47729h(C7417f.f24728a);

    /* renamed from: ak */
    public static final int f19060ak = C6812ad.m47729h(C7416e.f24725a);

    /* renamed from: al */
    public static final int f19061al = C6812ad.m47729h(C3858bk.f11338b);

    /* renamed from: am */
    public static final int f19062am = C6812ad.m47729h(C7385d.f24553e);

    /* renamed from: an */
    public static final int f19063an = C6812ad.m47729h(C7338as.f24425a);

    /* renamed from: ao */
    public static final int f19064ao = C6812ad.m47729h("TTML");

    /* renamed from: ap */
    public static final int f19065ap = C6812ad.m47729h(C3860bm.f11341a);

    /* renamed from: aq */
    public static final int f19066aq = C6812ad.m47729h(C3893h.f11475b);

    /* renamed from: ar */
    public static final int f19067ar = C6812ad.m47729h(C3850bd.f11311a);

    /* renamed from: as */
    public static final int f19068as = C6812ad.m47729h(C3849bc.f11309a);

    /* renamed from: at */
    public static final int f19069at = C6812ad.m47729h(C3903i.f11525a);

    /* renamed from: au */
    public static final int f19070au = C6812ad.m47729h(C3836av.f11278b);

    /* renamed from: av */
    public static final int f19071av = C6812ad.m47729h(C3834at.f11272a);

    /* renamed from: aw */
    public static final int f19072aw = C6812ad.m47729h("stz2");

    /* renamed from: ax */
    public static final int f19073ax = C6812ad.m47729h(C3841az.f11291a);

    /* renamed from: ay */
    public static final int f19074ay = C6812ad.m47729h(C3882e.f11416a);

    /* renamed from: az */
    public static final int f19075az = C6812ad.m47729h(C3890g.f11457b);

    /* renamed from: aA */
    public static final int f19030aA = C6812ad.m47729h(C4338b.f12734b);

    /* renamed from: aB */
    public static final int f19031aB = C6812ad.m47729h(C4341e.f12740b);

    /* renamed from: aC */
    public static final int f19032aC = C6812ad.m47729h("c608");

    /* renamed from: aD */
    public static final int f19033aD = C6812ad.m47729h(C3885c.f11425b);

    /* renamed from: aE */
    public static final int f19034aE = C6812ad.m47729h(C3885c.f11426c);

    /* renamed from: aF */
    public static final int f19035aF = C6812ad.m47729h(C3859bl.f11340a);

    /* renamed from: aG */
    public static final int f19036aG = C6812ad.m47729h(C3819ag.f11223a);

    /* renamed from: aH */
    public static final int f19037aH = C6812ad.m47729h(C3806c.f11177a);

    /* renamed from: aI */
    public static final int f19038aI = C6812ad.m47729h("mean");

    /* renamed from: aJ */
    public static final int f19039aJ = C6812ad.m47729h("name");

    /* renamed from: aK */
    public static final int f19040aK = C6812ad.m47729h("data");

    /* renamed from: aL */
    public static final int f19041aL = C6812ad.m47729h(C4360a.f12791a);

    /* renamed from: aM */
    public static final int f19042aM = C6812ad.m47729h("st3d");

    /* renamed from: aN */
    public static final int f19043aN = C6812ad.m47729h("sv3d");

    /* renamed from: aO */
    public static final int f19044aO = C6812ad.m47729h("proj");

    /* renamed from: aP */
    public static final int f19045aP = C6812ad.m47729h("vp08");

    /* renamed from: aQ */
    public static final int f19046aQ = C6812ad.m47729h("vp09");

    /* renamed from: aR */
    public static final int f19047aR = C6812ad.m47729h("vpcC");

    /* renamed from: aS */
    public static final int f19048aS = C6812ad.m47729h("camm");

    /* renamed from: aT */
    public static final int f19049aT = C6812ad.m47729h("alac");

    /* renamed from: a */
    public static int m50253a(int i) {
        return (i >> 24) & 255;
    }

    /* renamed from: b */
    public static int m50252b(int i) {
        return i & 16777215;
    }

    public AbstractC6208a(int i) {
        this.f19101aU = i;
    }

    public String toString() {
        return m50251c(this.f19101aU);
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.a$b */
    /* loaded from: classes4.dex */
    static final class C6210b extends AbstractC6208a {

        /* renamed from: aV */
        public final C6836r f19105aV;

        public C6210b(int i, C6836r rVar) {
            super(i);
            this.f19105aV = rVar;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.a$a */
    /* loaded from: classes4.dex */
    static final class C6209a extends AbstractC6208a {

        /* renamed from: aV */
        public final long f19102aV;

        /* renamed from: aW */
        public final List<C6210b> f19103aW = new ArrayList();

        /* renamed from: aX */
        public final List<C6209a> f19104aX = new ArrayList();

        public C6209a(int i, long j) {
            super(i);
            this.f19102aV = j;
        }

        /* renamed from: a */
        public void m50249a(C6210b bVar) {
            this.f19103aW.add(bVar);
        }

        /* renamed from: a */
        public void m50250a(C6209a aVar) {
            this.f19104aX.add(aVar);
        }

        /* renamed from: d */
        public C6210b m50248d(int i) {
            int size = this.f19103aW.size();
            for (int i2 = 0; i2 < size; i2++) {
                C6210b bVar = this.f19103aW.get(i2);
                if (bVar.f19101aU == i) {
                    return bVar;
                }
            }
            return null;
        }

        /* renamed from: e */
        public C6209a m50247e(int i) {
            int size = this.f19104aX.size();
            for (int i2 = 0; i2 < size; i2++) {
                C6209a aVar = this.f19104aX.get(i2);
                if (aVar.f19101aU == i) {
                    return aVar;
                }
            }
            return null;
        }

        /* renamed from: f */
        public int m50246f(int i) {
            int size = this.f19103aW.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f19103aW.get(i3).f19101aU == i) {
                    i2++;
                }
            }
            int size2 = this.f19104aX.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (this.f19104aX.get(i4).f19101aU == i) {
                    i2++;
                }
            }
            return i2;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AbstractC6208a
        public String toString() {
            return m50251c(this.f19101aU) + " leaves: " + Arrays.toString(this.f19103aW.toArray()) + " containers: " + Arrays.toString(this.f19104aX.toArray());
        }
    }

    /* renamed from: c */
    public static String m50251c(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }
}
