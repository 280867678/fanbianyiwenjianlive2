package com.google.android.exoplayer2.extractor.p198b;

import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.C5970a;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6088a;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6826l;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6830o;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.C19592n;
import org.eclipse.jetty.http.AbstractC20557o;

/* renamed from: com.google.android.exoplayer2.extractor.b.d */
/* loaded from: classes4.dex */
public final class C6098d implements AbstractC6138e {

    /* renamed from: A */
    private static final String f18021A = "A_MPEG/L3";

    /* renamed from: B */
    private static final String f18022B = "A_AC3";

    /* renamed from: C */
    private static final String f18023C = "A_EAC3";

    /* renamed from: D */
    private static final String f18024D = "A_TRUEHD";

    /* renamed from: E */
    private static final String f18025E = "A_DTS";

    /* renamed from: F */
    private static final String f18026F = "A_DTS/EXPRESS";

    /* renamed from: G */
    private static final String f18027G = "A_DTS/LOSSLESS";

    /* renamed from: H */
    private static final String f18028H = "A_FLAC";

    /* renamed from: I */
    private static final String f18029I = "A_MS/ACM";

    /* renamed from: J */
    private static final String f18030J = "A_PCM/INT/LIT";

    /* renamed from: K */
    private static final String f18031K = "S_TEXT/UTF8";

    /* renamed from: L */
    private static final String f18032L = "S_TEXT/ASS";

    /* renamed from: M */
    private static final String f18033M = "S_VOBSUB";

    /* renamed from: N */
    private static final String f18034N = "S_HDMV/PGS";

    /* renamed from: O */
    private static final String f18035O = "S_DVBSUB";

    /* renamed from: P */
    private static final int f18036P = 8192;

    /* renamed from: Q */
    private static final int f18037Q = 5760;

    /* renamed from: R */
    private static final int f18038R = 8;

    /* renamed from: S */
    private static final int f18039S = 2;

    /* renamed from: T */
    private static final int f18040T = 440786851;

    /* renamed from: U */
    private static final int f18041U = 17143;

    /* renamed from: V */
    private static final int f18042V = 17026;

    /* renamed from: W */
    private static final int f18043W = 17029;

    /* renamed from: X */
    private static final int f18044X = 408125543;

    /* renamed from: Y */
    private static final int f18045Y = 357149030;

    /* renamed from: Z */
    private static final int f18046Z = 290298740;

    /* renamed from: aA */
    private static final int f18047aA = 186;

    /* renamed from: aB */
    private static final int f18048aB = 21680;

    /* renamed from: aC */
    private static final int f18049aC = 21690;

    /* renamed from: aD */
    private static final int f18050aD = 21682;

    /* renamed from: aE */
    private static final int f18051aE = 225;

    /* renamed from: aF */
    private static final int f18052aF = 159;

    /* renamed from: aG */
    private static final int f18053aG = 25188;

    /* renamed from: aH */
    private static final int f18054aH = 181;

    /* renamed from: aI */
    private static final int f18055aI = 28032;

    /* renamed from: aJ */
    private static final int f18056aJ = 25152;

    /* renamed from: aK */
    private static final int f18057aK = 20529;

    /* renamed from: aL */
    private static final int f18058aL = 20530;

    /* renamed from: aM */
    private static final int f18059aM = 20532;

    /* renamed from: aN */
    private static final int f18060aN = 16980;

    /* renamed from: aO */
    private static final int f18061aO = 16981;

    /* renamed from: aP */
    private static final int f18062aP = 20533;

    /* renamed from: aQ */
    private static final int f18063aQ = 18401;

    /* renamed from: aR */
    private static final int f18064aR = 18402;

    /* renamed from: aS */
    private static final int f18065aS = 18407;

    /* renamed from: aT */
    private static final int f18066aT = 18408;

    /* renamed from: aU */
    private static final int f18067aU = 475249515;

    /* renamed from: aV */
    private static final int f18068aV = 187;

    /* renamed from: aW */
    private static final int f18069aW = 179;

    /* renamed from: aX */
    private static final int f18070aX = 183;

    /* renamed from: aY */
    private static final int f18071aY = 241;

    /* renamed from: aZ */
    private static final int f18072aZ = 2274716;

    /* renamed from: aa */
    private static final int f18073aa = 19899;

    /* renamed from: ab */
    private static final int f18074ab = 21419;

    /* renamed from: ac */
    private static final int f18075ac = 21420;

    /* renamed from: ad */
    private static final int f18076ad = 357149030;

    /* renamed from: ae */
    private static final int f18077ae = 2807729;

    /* renamed from: af */
    private static final int f18078af = 17545;

    /* renamed from: ag */
    private static final int f18079ag = 524531317;

    /* renamed from: ah */
    private static final int f18080ah = 231;

    /* renamed from: ai */
    private static final int f18081ai = 163;

    /* renamed from: aj */
    private static final int f18082aj = 160;

    /* renamed from: ak */
    private static final int f18083ak = 161;

    /* renamed from: al */
    private static final int f18084al = 155;

    /* renamed from: am */
    private static final int f18085am = 251;

    /* renamed from: an */
    private static final int f18086an = 374648427;

    /* renamed from: ao */
    private static final int f18087ao = 174;

    /* renamed from: ap */
    private static final int f18088ap = 215;

    /* renamed from: aq */
    private static final int f18089aq = 131;

    /* renamed from: ar */
    private static final int f18090ar = 136;

    /* renamed from: as */
    private static final int f18091as = 21930;

    /* renamed from: at */
    private static final int f18092at = 2352003;

    /* renamed from: au */
    private static final int f18093au = 134;

    /* renamed from: av */
    private static final int f18094av = 25506;

    /* renamed from: aw */
    private static final int f18095aw = 22186;

    /* renamed from: ax */
    private static final int f18096ax = 22203;

    /* renamed from: ay */
    private static final int f18097ay = 224;

    /* renamed from: az */
    private static final int f18098az = 176;

    /* renamed from: bB */
    private static final int f18100bB = 19;

    /* renamed from: bD */
    private static final long f18102bD = 1000;

    /* renamed from: bE */
    private static final String f18103bE = "%02d:%02d:%02d,%03d";

    /* renamed from: bH */
    private static final int f18106bH = 21;

    /* renamed from: bI */
    private static final long f18107bI = 10000;

    /* renamed from: bK */
    private static final String f18109bK = "%01d:%02d:%02d:%02d";

    /* renamed from: bL */
    private static final int f18110bL = 18;

    /* renamed from: bM */
    private static final int f18111bM = 65534;

    /* renamed from: bN */
    private static final int f18112bN = 1;

    /* renamed from: ba */
    private static final int f18114ba = 30320;

    /* renamed from: bb */
    private static final int f18115bb = 30322;

    /* renamed from: bc */
    private static final int f18116bc = 21432;

    /* renamed from: bd */
    private static final int f18117bd = 21936;

    /* renamed from: be */
    private static final int f18118be = 21945;

    /* renamed from: bf */
    private static final int f18119bf = 21946;

    /* renamed from: bg */
    private static final int f18120bg = 21947;

    /* renamed from: bh */
    private static final int f18121bh = 21948;

    /* renamed from: bi */
    private static final int f18122bi = 21949;

    /* renamed from: bj */
    private static final int f18123bj = 21968;

    /* renamed from: bk */
    private static final int f18124bk = 21969;

    /* renamed from: bl */
    private static final int f18125bl = 21970;

    /* renamed from: bm */
    private static final int f18126bm = 21971;

    /* renamed from: bn */
    private static final int f18127bn = 21972;

    /* renamed from: bo */
    private static final int f18128bo = 21973;

    /* renamed from: bp */
    private static final int f18129bp = 21974;

    /* renamed from: bq */
    private static final int f18130bq = 21975;

    /* renamed from: br */
    private static final int f18131br = 21976;

    /* renamed from: bs */
    private static final int f18132bs = 21977;

    /* renamed from: bt */
    private static final int f18133bt = 21978;

    /* renamed from: bu */
    private static final int f18134bu = 0;

    /* renamed from: bv */
    private static final int f18135bv = 1;

    /* renamed from: bw */
    private static final int f18136bw = 2;

    /* renamed from: bx */
    private static final int f18137bx = 3;

    /* renamed from: by */
    private static final int f18138by = 826496599;

    /* renamed from: bz */
    private static final int f18139bz = 1482049860;

    /* renamed from: e */
    public static final int f18141e = 1;

    /* renamed from: f */
    private static final String f18142f = "MatroskaExtractor";

    /* renamed from: g */
    private static final int f18143g = -1;

    /* renamed from: h */
    private static final int f18144h = 0;

    /* renamed from: i */
    private static final int f18145i = 1;

    /* renamed from: j */
    private static final int f18146j = 2;

    /* renamed from: k */
    private static final String f18147k = "matroska";

    /* renamed from: l */
    private static final String f18148l = "webm";

    /* renamed from: m */
    private static final String f18149m = "V_VP8";

    /* renamed from: n */
    private static final String f18150n = "V_VP9";

    /* renamed from: o */
    private static final String f18151o = "V_MPEG2";

    /* renamed from: p */
    private static final String f18152p = "V_MPEG4/ISO/SP";

    /* renamed from: q */
    private static final String f18153q = "V_MPEG4/ISO/ASP";

    /* renamed from: r */
    private static final String f18154r = "V_MPEG4/ISO/AP";

    /* renamed from: s */
    private static final String f18155s = "V_MPEG4/ISO/AVC";

    /* renamed from: t */
    private static final String f18156t = "V_MPEGH/ISO/HEVC";

    /* renamed from: u */
    private static final String f18157u = "V_MS/VFW/FOURCC";

    /* renamed from: v */
    private static final String f18158v = "V_THEORA";

    /* renamed from: w */
    private static final String f18159w = "A_VORBIS";

    /* renamed from: x */
    private static final String f18160x = "A_OPUS";

    /* renamed from: y */
    private static final String f18161y = "A_AAC";

    /* renamed from: z */
    private static final String f18162z = "A_MPEG/L2";

    /* renamed from: bP */
    private final AbstractC6095b f18163bP;

    /* renamed from: bQ */
    private final C6105f f18164bQ;

    /* renamed from: bR */
    private final SparseArray<C6102c> f18165bR;

    /* renamed from: bS */
    private final boolean f18166bS;

    /* renamed from: bT */
    private final C6836r f18167bT;

    /* renamed from: bU */
    private final C6836r f18168bU;

    /* renamed from: bV */
    private final C6836r f18169bV;

    /* renamed from: bW */
    private final C6836r f18170bW;

    /* renamed from: bX */
    private final C6836r f18171bX;

    /* renamed from: bY */
    private final C6836r f18172bY;

    /* renamed from: bZ */
    private final C6836r f18173bZ;

    /* renamed from: cA */
    private int f18174cA;

    /* renamed from: cB */
    private int f18175cB;

    /* renamed from: cC */
    private int f18176cC;

    /* renamed from: cD */
    private boolean f18177cD;

    /* renamed from: cE */
    private boolean f18178cE;

    /* renamed from: cF */
    private boolean f18179cF;

    /* renamed from: cG */
    private boolean f18180cG;

    /* renamed from: cH */
    private byte f18181cH;

    /* renamed from: cI */
    private int f18182cI;

    /* renamed from: cJ */
    private int f18183cJ;

    /* renamed from: cK */
    private int f18184cK;

    /* renamed from: cL */
    private boolean f18185cL;

    /* renamed from: cM */
    private boolean f18186cM;

    /* renamed from: cN */
    private AbstractC6187g f18187cN;

    /* renamed from: ca */
    private final C6836r f18188ca;

    /* renamed from: cb */
    private final C6836r f18189cb;

    /* renamed from: cc */
    private ByteBuffer f18190cc;

    /* renamed from: cd */
    private long f18191cd;

    /* renamed from: ce */
    private long f18192ce;

    /* renamed from: cf */
    private long f18193cf;

    /* renamed from: cg */
    private long f18194cg;

    /* renamed from: ch */
    private long f18195ch;

    /* renamed from: ci */
    private C6102c f18196ci;

    /* renamed from: cj */
    private boolean f18197cj;

    /* renamed from: ck */
    private int f18198ck;

    /* renamed from: cl */
    private long f18199cl;

    /* renamed from: cm */
    private boolean f18200cm;

    /* renamed from: cn */
    private long f18201cn;

    /* renamed from: co */
    private long f18202co;

    /* renamed from: cp */
    private long f18203cp;

    /* renamed from: cq */
    private C6826l f18204cq;

    /* renamed from: cr */
    private C6826l f18205cr;

    /* renamed from: cs */
    private boolean f18206cs;

    /* renamed from: ct */
    private int f18207ct;

    /* renamed from: cu */
    private long f18208cu;

    /* renamed from: cv */
    private long f18209cv;

    /* renamed from: cw */
    private int f18210cw;

    /* renamed from: cx */
    private int f18211cx;

    /* renamed from: cy */
    private int[] f18212cy;

    /* renamed from: cz */
    private int f18213cz;

    /* renamed from: d */
    public static final AbstractC6193h f18140d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.b.d.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6098d()};
        }
    };

    /* renamed from: bA */
    private static final byte[] f18099bA = {49, 10, 48, 48, AbstractC20557o.f63714a, 48, 48, AbstractC20557o.f63714a, 48, 48, 44, 48, 48, 48, AbstractC20557o.f63715b, 45, 45, 62, AbstractC20557o.f63715b, 48, 48, AbstractC20557o.f63714a, 48, 48, AbstractC20557o.f63714a, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: bC */
    private static final byte[] f18101bC = {AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b};

    /* renamed from: bF */
    private static final byte[] f18104bF = C6812ad.m47741c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: bG */
    private static final byte[] f18105bG = {68, 105, 97, 108, 111, 103, 117, 101, AbstractC20557o.f63714a, AbstractC20557o.f63715b, 48, AbstractC20557o.f63714a, 48, 48, AbstractC20557o.f63714a, 48, 48, AbstractC20557o.f63714a, 48, 48, 44, 48, AbstractC20557o.f63714a, 48, 48, AbstractC20557o.f63714a, 48, 48, AbstractC20557o.f63714a, 48, 48, 44};

    /* renamed from: bJ */
    private static final byte[] f18108bJ = {AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b, AbstractC20557o.f63715b};

    /* renamed from: bO */
    private static final UUID f18113bO = new UUID(72057594037932032L, -9223371306706625679L);

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.b.d$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6100a {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    public C6098d() {
        this(0);
    }

    public C6098d(int i) {
        this(new C6092a(), i);
    }

    C6098d(AbstractC6095b bVar, int i) {
        this.f18192ce = -1L;
        this.f18193cf = C6011c.f17743b;
        this.f18194cg = C6011c.f17743b;
        this.f18195ch = C6011c.f17743b;
        this.f18201cn = -1L;
        this.f18202co = -1L;
        this.f18203cp = C6011c.f17743b;
        this.f18163bP = bVar;
        this.f18163bP.mo50587a(new C6101b());
        this.f18166bS = (i & 1) != 0 ? false : true;
        this.f18164bQ = new C6105f();
        this.f18165bR = new SparseArray<>();
        this.f18169bV = new C6836r(4);
        this.f18170bW = new C6836r(ByteBuffer.allocate(4).putInt(-1).array());
        this.f18171bX = new C6836r(4);
        this.f18167bT = new C6836r(C6830o.f22601a);
        this.f18168bU = new C6836r(4);
        this.f18172bY = new C6836r();
        this.f18173bZ = new C6836r();
        this.f18188ca = new C6836r(8);
        this.f18189cb = new C6836r();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        return new C6104e().m50543a(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f18187cN = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f18203cp = C6011c.f17743b;
        this.f18207ct = 0;
        this.f18163bP.mo50588a();
        this.f18164bQ.m50541a();
        m50565d();
        for (int i = 0; i < this.f18165bR.size(); i++) {
            this.f18165bR.valueAt(i).m50550b();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        this.f18185cL = false;
        boolean z = true;
        while (z && !this.f18185cL) {
            z = this.f18163bP.mo50586a(fVar);
            if (z && m50570a(lVar, fVar.mo50436c())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.f18165bR.size(); i++) {
            this.f18165bR.valueAt(i).m50555a();
        }
        return -1;
    }

    /* renamed from: a */
    void m50580a(int i, long j, long j2) throws ParserException {
        if (i == 160) {
            this.f18186cM = false;
        } else if (i == 174) {
            this.f18196ci = new C6102c();
        } else if (i == 187) {
            this.f18206cs = false;
        } else if (i == f18073aa) {
            this.f18198ck = -1;
            this.f18199cl = -1L;
        } else if (i == f18062aP) {
            this.f18196ci.f18240e = true;
        } else if (i == f18123bj) {
            this.f18196ci.f18252q = true;
        } else if (i == f18056aJ) {
        } else {
            if (i == f18044X) {
                long j3 = this.f18192ce;
                if (j3 == -1 || j3 == j) {
                    this.f18192ce = j;
                    this.f18191cd = j2;
                    return;
                }
                throw new ParserException("Multiple Segment elements not supported");
            } else if (i == f18067aU) {
                this.f18204cq = new C6826l();
                this.f18205cr = new C6826l();
            } else if (i != f18079ag || this.f18197cj) {
            } else {
                if (!this.f18166bS || this.f18201cn == -1) {
                    this.f18187cN.mo49036a(new AbstractC6199m.C6201b(this.f18195ch));
                    this.f18197cj = true;
                    return;
                }
                this.f18200cm = true;
            }
        }
    }

    /* renamed from: a */
    void m50584a(int i) throws ParserException {
        if (i != 160) {
            if (i == 174) {
                if (m50569a(this.f18196ci.f18236a)) {
                    C6102c cVar = this.f18196ci;
                    cVar.m50553a(this.f18187cN, cVar.f18237b);
                    this.f18165bR.put(this.f18196ci.f18237b, this.f18196ci);
                }
                this.f18196ci = null;
            } else if (i == f18073aa) {
                int i2 = this.f18198ck;
                if (i2 != -1) {
                    long j = this.f18199cl;
                    if (j != -1) {
                        if (i2 == f18067aU) {
                            this.f18201cn = j;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i != f18056aJ) {
                if (i != f18055aI) {
                    if (i == 357149030) {
                        if (this.f18193cf == C6011c.f17743b) {
                            this.f18193cf = 1000000L;
                        }
                        long j2 = this.f18194cg;
                        if (j2 != C6011c.f17743b) {
                            this.f18195ch = m50578a(j2);
                        }
                    } else if (i != f18086an) {
                        if (i == f18067aU && !this.f18197cj) {
                            this.f18187cN.mo49036a(m50564e());
                            this.f18197cj = true;
                        }
                    } else if (this.f18165bR.size() != 0) {
                        this.f18187cN.mo49041a();
                    } else {
                        throw new ParserException("No valid tracks were found");
                    }
                } else if (this.f18196ci.f18240e && this.f18196ci.f18241f != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
            } else if (!this.f18196ci.f18240e) {
            } else {
                if (this.f18196ci.f18242g != null) {
                    this.f18196ci.f18244i = new DrmInitData(new DrmInitData.SchemeData(C6011c.f17756bh, C6828n.f22577f, this.f18196ci.f18242g.f19296b));
                    return;
                }
                throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
            }
        } else if (this.f18207ct == 2) {
            if (!this.f18186cM) {
                this.f18175cB |= 1;
            }
            m50577a(this.f18165bR.get(this.f18213cz), this.f18208cu);
            this.f18207ct = 0;
        }
    }

    /* renamed from: a */
    void m50581a(int i, long j) throws ParserException {
        if (i != f18057aK) {
            if (i != f18058aL) {
                boolean z = false;
                switch (i) {
                    case 131:
                        this.f18196ci.f18238c = (int) j;
                        return;
                    case 136:
                        C6102c cVar = this.f18196ci;
                        if (j == 1) {
                            z = true;
                        }
                        cVar.f18232N = z;
                        return;
                    case 155:
                        this.f18209cv = m50578a(j);
                        return;
                    case 159:
                        this.f18196ci.f18225G = (int) j;
                        return;
                    case 176:
                        this.f18196ci.f18245j = (int) j;
                        return;
                    case 179:
                        this.f18204cq.m47659a(m50578a(j));
                        return;
                    case 186:
                        this.f18196ci.f18246k = (int) j;
                        return;
                    case 215:
                        this.f18196ci.f18237b = (int) j;
                        return;
                    case 231:
                        this.f18203cp = m50578a(j);
                        return;
                    case 241:
                        if (!this.f18206cs) {
                            this.f18205cr.m47659a(j);
                            this.f18206cs = true;
                            return;
                        }
                        return;
                    case f18085am /* 251 */:
                        this.f18186cM = true;
                        return;
                    case f18060aN /* 16980 */:
                        if (j != 3) {
                            throw new ParserException("ContentCompAlgo " + j + " not supported");
                        }
                        return;
                    case f18043W /* 17029 */:
                        if (j < 1 || j > 2) {
                            throw new ParserException("DocTypeReadVersion " + j + " not supported");
                        }
                        return;
                    case f18041U /* 17143 */:
                        if (j != 1) {
                            throw new ParserException("EBMLReadVersion " + j + " not supported");
                        }
                        return;
                    case f18063aQ /* 18401 */:
                        if (j != 5) {
                            throw new ParserException("ContentEncAlgo " + j + " not supported");
                        }
                        return;
                    case f18066aT /* 18408 */:
                        if (j != 1) {
                            throw new ParserException("AESSettingsCipherMode " + j + " not supported");
                        }
                        return;
                    case f18075ac /* 21420 */:
                        this.f18199cl = j + this.f18192ce;
                        return;
                    case f18116bc /* 21432 */:
                        int i2 = (int) j;
                        if (i2 == 0) {
                            this.f18196ci.f18251p = 0;
                            return;
                        } else if (i2 == 1) {
                            this.f18196ci.f18251p = 2;
                            return;
                        } else if (i2 == 3) {
                            this.f18196ci.f18251p = 1;
                            return;
                        } else if (i2 == 15) {
                            this.f18196ci.f18251p = 3;
                            return;
                        } else {
                            return;
                        }
                    case f18048aB /* 21680 */:
                        this.f18196ci.f18247l = (int) j;
                        return;
                    case f18050aD /* 21682 */:
                        this.f18196ci.f18249n = (int) j;
                        return;
                    case f18049aC /* 21690 */:
                        this.f18196ci.f18248m = (int) j;
                        return;
                    case f18091as /* 21930 */:
                        C6102c cVar2 = this.f18196ci;
                        if (j == 1) {
                            z = true;
                        }
                        cVar2.f18231M = z;
                        return;
                    case f18095aw /* 22186 */:
                        this.f18196ci.f18228J = j;
                        return;
                    case f18096ax /* 22203 */:
                        this.f18196ci.f18229K = j;
                        return;
                    case f18053aG /* 25188 */:
                        this.f18196ci.f18226H = (int) j;
                        return;
                    case f18092at /* 2352003 */:
                        this.f18196ci.f18239d = (int) j;
                        return;
                    case f18077ae /* 2807729 */:
                        this.f18193cf = j;
                        return;
                    default:
                        switch (i) {
                            case f18118be /* 21945 */:
                                int i3 = (int) j;
                                if (i3 == 1) {
                                    this.f18196ci.f18255t = 2;
                                    return;
                                } else if (i3 == 2) {
                                    this.f18196ci.f18255t = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case f18119bf /* 21946 */:
                                int i4 = (int) j;
                                if (i4 != 1) {
                                    if (i4 == 16) {
                                        this.f18196ci.f18254s = 6;
                                        return;
                                    } else if (i4 == 18) {
                                        this.f18196ci.f18254s = 7;
                                        return;
                                    } else if (!(i4 == 6 || i4 == 7)) {
                                        return;
                                    }
                                }
                                this.f18196ci.f18254s = 3;
                                return;
                            case f18120bg /* 21947 */:
                                C6102c cVar3 = this.f18196ci;
                                cVar3.f18252q = true;
                                int i5 = (int) j;
                                if (i5 == 1) {
                                    cVar3.f18253r = 1;
                                    return;
                                } else if (i5 == 9) {
                                    cVar3.f18253r = 6;
                                    return;
                                } else if (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) {
                                    this.f18196ci.f18253r = 2;
                                    return;
                                } else {
                                    return;
                                }
                            case f18121bh /* 21948 */:
                                this.f18196ci.f18256u = (int) j;
                                return;
                            case f18122bi /* 21949 */:
                                this.f18196ci.f18257v = (int) j;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j != 1) {
                throw new ParserException("ContentEncodingScope " + j + " not supported");
            }
        } else if (j != 0) {
            throw new ParserException("ContentEncodingOrder " + j + " not supported");
        }
    }

    /* renamed from: a */
    void m50583a(int i, double d) {
        if (i == 181) {
            this.f18196ci.f18227I = (int) d;
        } else if (i != f18078af) {
            switch (i) {
                case f18124bk /* 21969 */:
                    this.f18196ci.f18258w = (float) d;
                    return;
                case f18125bl /* 21970 */:
                    this.f18196ci.f18259x = (float) d;
                    return;
                case f18126bm /* 21971 */:
                    this.f18196ci.f18260y = (float) d;
                    return;
                case f18127bn /* 21972 */:
                    this.f18196ci.f18261z = (float) d;
                    return;
                case f18128bo /* 21973 */:
                    this.f18196ci.f18219A = (float) d;
                    return;
                case f18129bp /* 21974 */:
                    this.f18196ci.f18220B = (float) d;
                    return;
                case f18130bq /* 21975 */:
                    this.f18196ci.f18221C = (float) d;
                    return;
                case f18131br /* 21976 */:
                    this.f18196ci.f18222D = (float) d;
                    return;
                case f18132bs /* 21977 */:
                    this.f18196ci.f18223E = (float) d;
                    return;
                case f18133bt /* 21978 */:
                    this.f18196ci.f18224F = (float) d;
                    return;
                default:
                    return;
            }
        } else {
            this.f18194cg = (long) d;
        }
    }

    /* renamed from: a */
    void m50579a(int i, String str) throws ParserException {
        if (i == 134) {
            this.f18196ci.f18236a = str;
        } else if (i != f18042V) {
            if (i == f18072aZ) {
                this.f18196ci.f18235U = str;
            }
        } else if (!f18148l.equals(str) && !f18147k.equals(str)) {
            throw new ParserException("DocType " + str + " not supported");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0201, code lost:
        throw new com.google.android.exoplayer2.ParserException("EBML lacing sample size out of range.");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m50582a(int r20, int r21, com.google.android.exoplayer2.extractor.AbstractC6140f r22) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 698
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p198b.C6098d.m50582a(int, int, com.google.android.exoplayer2.extractor.f):void");
    }

    /* renamed from: a */
    private void m50577a(C6102c cVar, long j) {
        if (cVar.f18230L != null) {
            cVar.f18230L.m50545a(cVar, j);
        } else {
            if (f18031K.equals(cVar.f18236a)) {
                m50576a(cVar, f18103bE, 19, 1000L, f18101bC);
            } else if (f18032L.equals(cVar.f18236a)) {
                m50576a(cVar, f18109bK, 21, f18107bI, f18108bJ);
            }
            cVar.f18233O.mo48812a(j, this.f18175cB, this.f18184cK, 0, cVar.f18242g);
        }
        this.f18185cL = true;
        m50565d();
    }

    /* renamed from: d */
    private void m50565d() {
        this.f18176cC = 0;
        this.f18184cK = 0;
        this.f18183cJ = 0;
        this.f18177cD = false;
        this.f18178cE = false;
        this.f18180cG = false;
        this.f18182cI = 0;
        this.f18181cH = (byte) 0;
        this.f18179cF = false;
        this.f18172bY.m47606a();
    }

    /* renamed from: a */
    private void m50575a(AbstractC6140f fVar, int i) throws IOException, InterruptedException {
        if (this.f18169bV.m47597c() < i) {
            if (this.f18169bV.m47593e() < i) {
                C6836r rVar = this.f18169bV;
                rVar.m47601a(Arrays.copyOf(rVar.f22633a, Math.max(this.f18169bV.f22633a.length * 2, i)), this.f18169bV.m47597c());
            }
            fVar.mo50438b(this.f18169bV.f22633a, this.f18169bV.m47597c(), i - this.f18169bV.m47597c());
            this.f18169bV.m47598b(i);
        }
    }

    /* renamed from: a */
    private void m50574a(AbstractC6140f fVar, C6102c cVar, int i) throws IOException, InterruptedException {
        int i2;
        if (f18031K.equals(cVar.f18236a)) {
            m50572a(fVar, f18099bA, i);
        } else if (f18032L.equals(cVar.f18236a)) {
            m50572a(fVar, f18105bG, i);
        } else {
            AbstractC6234o oVar = cVar.f18233O;
            boolean z = true;
            if (!this.f18177cD) {
                if (cVar.f18240e) {
                    this.f18175cB &= -1073741825;
                    int i3 = 128;
                    if (!this.f18178cE) {
                        fVar.mo50438b(this.f18169bV.f22633a, 0, 1);
                        this.f18176cC++;
                        if ((this.f18169bV.f22633a[0] & C19592n.f60139a) != 128) {
                            this.f18181cH = this.f18169bV.f22633a[0];
                            this.f18178cE = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    if ((this.f18181cH & 1) == 1) {
                        boolean z2 = (this.f18181cH & 2) == 2;
                        this.f18175cB |= 1073741824;
                        if (!this.f18179cF) {
                            fVar.mo50438b(this.f18188ca.f22633a, 0, 8);
                            this.f18176cC += 8;
                            this.f18179cF = true;
                            byte[] bArr = this.f18169bV.f22633a;
                            if (!z2) {
                                i3 = 0;
                            }
                            bArr[0] = (byte) (i3 | 8);
                            this.f18169bV.m47596c(0);
                            oVar.mo48801a(this.f18169bV, 1);
                            this.f18184cK++;
                            this.f18188ca.m47596c(0);
                            oVar.mo48801a(this.f18188ca, 8);
                            this.f18184cK += 8;
                        }
                        if (z2) {
                            if (!this.f18180cG) {
                                fVar.mo50438b(this.f18169bV.f22633a, 0, 1);
                                this.f18176cC++;
                                this.f18169bV.m47596c(0);
                                this.f18182cI = this.f18169bV.m47588h();
                                this.f18180cG = true;
                            }
                            int i4 = this.f18182cI * 4;
                            this.f18169bV.m47605a(i4);
                            fVar.mo50438b(this.f18169bV.f22633a, 0, i4);
                            this.f18176cC += i4;
                            short s = (short) ((this.f18182cI / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.f18190cc;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.f18190cc = ByteBuffer.allocate(i5);
                            }
                            this.f18190cc.position(0);
                            this.f18190cc.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.f18182cI;
                                if (i6 >= i2) {
                                    break;
                                }
                                int y = this.f18169bV.m47571y();
                                if (i6 % 2 == 0) {
                                    this.f18190cc.putShort((short) (y - i7));
                                } else {
                                    this.f18190cc.putInt(y - i7);
                                }
                                i6++;
                                i7 = y;
                            }
                            int i8 = (i - this.f18176cC) - i7;
                            if (i2 % 2 == 1) {
                                this.f18190cc.putInt(i8);
                            } else {
                                this.f18190cc.putShort((short) i8);
                                this.f18190cc.putInt(0);
                            }
                            this.f18189cb.m47601a(this.f18190cc.array(), i5);
                            oVar.mo48801a(this.f18189cb, i5);
                            this.f18184cK += i5;
                        }
                    }
                } else if (cVar.f18241f != null) {
                    this.f18172bY.m47601a(cVar.f18241f, cVar.f18241f.length);
                }
                this.f18177cD = true;
            }
            int c = i + this.f18172bY.m47597c();
            if (!f18155s.equals(cVar.f18236a) && !f18156t.equals(cVar.f18236a)) {
                if (cVar.f18230L != null) {
                    if (this.f18172bY.m47597c() != 0) {
                        z = false;
                    }
                    C6808a.m47822b(z);
                    cVar.f18230L.m50544a(fVar, this.f18175cB, c);
                }
                while (true) {
                    int i9 = this.f18176cC;
                    if (i9 >= c) {
                        break;
                    }
                    m50573a(fVar, oVar, c - i9);
                }
            } else {
                byte[] bArr2 = this.f18168bU.f22633a;
                bArr2[0] = 0;
                bArr2[1] = 0;
                bArr2[2] = 0;
                int i10 = cVar.f18234P;
                int i11 = 4 - cVar.f18234P;
                while (this.f18176cC < c) {
                    int i12 = this.f18183cJ;
                    if (i12 == 0) {
                        m50571a(fVar, bArr2, i11, i10);
                        this.f18168bU.m47596c(0);
                        this.f18183cJ = this.f18168bU.m47571y();
                        this.f18167bT.m47596c(0);
                        oVar.mo48801a(this.f18167bT, 4);
                        this.f18184cK += 4;
                    } else {
                        this.f18183cJ = i12 - m50573a(fVar, oVar, i12);
                    }
                }
            }
            if (f18159w.equals(cVar.f18236a)) {
                this.f18170bW.m47596c(0);
                oVar.mo48801a(this.f18170bW, 4);
                this.f18184cK += 4;
            }
        }
    }

    /* renamed from: a */
    private void m50572a(AbstractC6140f fVar, byte[] bArr, int i) throws IOException, InterruptedException {
        int length = bArr.length + i;
        if (this.f18173bZ.m47593e() < length) {
            this.f18173bZ.f22633a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.f18173bZ.f22633a, 0, bArr.length);
        }
        fVar.mo50438b(this.f18173bZ.f22633a, bArr.length, i);
        this.f18173bZ.m47605a(length);
    }

    /* renamed from: a */
    private void m50576a(C6102c cVar, String str, int i, long j, byte[] bArr) {
        m50568a(this.f18173bZ.f22633a, this.f18209cv, str, i, j, bArr);
        AbstractC6234o oVar = cVar.f18233O;
        C6836r rVar = this.f18173bZ;
        oVar.mo48801a(rVar, rVar.m47597c());
        this.f18184cK += this.f18173bZ.m47597c();
    }

    /* renamed from: a */
    private static void m50568a(byte[] bArr, long j, String str, int i, long j2, byte[] bArr2) {
        byte[] bArr3;
        byte[] bArr4;
        if (j == C6011c.f17743b) {
            bArr4 = bArr2;
            bArr3 = bArr4;
        } else {
            int i2 = (int) (j / 3600000000L);
            long j3 = j - ((i2 * 3600) * 1000000);
            int i3 = (int) (j3 / 60000000);
            long j4 = j3 - ((i3 * 60) * 1000000);
            int i4 = (int) (j4 / 1000000);
            bArr3 = C6812ad.m47741c(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (i4 * 1000000)) / j2))));
            bArr4 = bArr2;
        }
        System.arraycopy(bArr3, 0, bArr, i, bArr4.length);
    }

    /* renamed from: a */
    private void m50571a(AbstractC6140f fVar, byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int min = Math.min(i2, this.f18172bY.m47599b());
        fVar.mo50438b(bArr, i + min, i2 - min);
        if (min > 0) {
            this.f18172bY.m47600a(bArr, i, min);
        }
        this.f18176cC += i2;
    }

    /* renamed from: a */
    private int m50573a(AbstractC6140f fVar, AbstractC6234o oVar, int i) throws IOException, InterruptedException {
        int i2;
        int b = this.f18172bY.m47599b();
        if (b > 0) {
            i2 = Math.min(i, b);
            oVar.mo48801a(this.f18172bY, i2);
        } else {
            i2 = oVar.mo48805a(fVar, i, false);
        }
        this.f18176cC += i2;
        this.f18184cK += i2;
        return i2;
    }

    /* renamed from: e */
    private AbstractC6199m m50564e() {
        C6826l lVar;
        C6826l lVar2;
        if (this.f18192ce == -1 || this.f18195ch == C6011c.f17743b || (lVar = this.f18204cq) == null || lVar.m47661a() == 0 || (lVar2 = this.f18205cr) == null || lVar2.m47661a() != this.f18204cq.m47661a()) {
            this.f18204cq = null;
            this.f18205cr = null;
            return new AbstractC6199m.C6201b(this.f18195ch);
        }
        int a = this.f18204cq.m47661a();
        int[] iArr = new int[a];
        long[] jArr = new long[a];
        long[] jArr2 = new long[a];
        long[] jArr3 = new long[a];
        int i = 0;
        for (int i2 = 0; i2 < a; i2++) {
            jArr3[i2] = this.f18204cq.m47660a(i2);
            jArr[i2] = this.f18192ce + this.f18205cr.m47660a(i2);
        }
        while (true) {
            int i3 = a - 1;
            if (i < i3) {
                int i4 = i + 1;
                iArr[i] = (int) (jArr[i4] - jArr[i]);
                jArr2[i] = jArr3[i4] - jArr3[i];
                i = i4;
            } else {
                iArr[i3] = (int) ((this.f18192ce + this.f18191cd) - jArr[i3]);
                jArr2[i3] = this.f18195ch - jArr3[i3];
                this.f18204cq = null;
                this.f18205cr = null;
                return new C6088a(iArr, jArr, jArr2, jArr3);
            }
        }
    }

    /* renamed from: a */
    private boolean m50570a(C6198l lVar, long j) {
        if (this.f18200cm) {
            this.f18202co = j;
            lVar.f18964a = this.f18201cn;
            this.f18200cm = false;
            return true;
        }
        if (this.f18197cj) {
            long j2 = this.f18202co;
            if (j2 != -1) {
                lVar.f18964a = j2;
                this.f18202co = -1L;
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private long m50578a(long j) throws ParserException {
        long j2 = this.f18193cf;
        if (j2 != C6011c.f17743b) {
            return C6812ad.m47739d(j, j2, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    /* renamed from: a */
    private static boolean m50569a(String str) {
        return f18149m.equals(str) || f18150n.equals(str) || f18151o.equals(str) || f18152p.equals(str) || f18153q.equals(str) || f18154r.equals(str) || f18155s.equals(str) || f18156t.equals(str) || f18157u.equals(str) || f18158v.equals(str) || f18160x.equals(str) || f18159w.equals(str) || f18161y.equals(str) || f18162z.equals(str) || f18021A.equals(str) || f18022B.equals(str) || f18023C.equals(str) || f18024D.equals(str) || f18025E.equals(str) || f18026F.equals(str) || f18027G.equals(str) || f18028H.equals(str) || f18029I.equals(str) || f18030J.equals(str) || f18031K.equals(str) || f18032L.equals(str) || f18033M.equals(str) || f18034N.equals(str) || f18035O.equals(str);
    }

    /* renamed from: a */
    private static int[] m50567a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    /* renamed from: com.google.android.exoplayer2.extractor.b.d$b */
    /* loaded from: classes4.dex */
    private final class C6101b implements AbstractC6096c {
        @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6096c
        /* renamed from: a */
        public int mo50563a(int i) {
            switch (i) {
                case 131:
                case 136:
                case 155:
                case 159:
                case 176:
                case 179:
                case 186:
                case 215:
                case 231:
                case 241:
                case C6098d.f18085am /* 251 */:
                case C6098d.f18060aN /* 16980 */:
                case C6098d.f18043W /* 17029 */:
                case C6098d.f18041U /* 17143 */:
                case C6098d.f18063aQ /* 18401 */:
                case C6098d.f18066aT /* 18408 */:
                case C6098d.f18057aK /* 20529 */:
                case C6098d.f18058aL /* 20530 */:
                case C6098d.f18075ac /* 21420 */:
                case C6098d.f18116bc /* 21432 */:
                case C6098d.f18048aB /* 21680 */:
                case C6098d.f18050aD /* 21682 */:
                case C6098d.f18049aC /* 21690 */:
                case C6098d.f18091as /* 21930 */:
                case C6098d.f18118be /* 21945 */:
                case C6098d.f18119bf /* 21946 */:
                case C6098d.f18120bg /* 21947 */:
                case C6098d.f18121bh /* 21948 */:
                case C6098d.f18122bi /* 21949 */:
                case C6098d.f18095aw /* 22186 */:
                case C6098d.f18096ax /* 22203 */:
                case C6098d.f18053aG /* 25188 */:
                case C6098d.f18092at /* 2352003 */:
                case C6098d.f18077ae /* 2807729 */:
                    return 2;
                case 134:
                case C6098d.f18042V /* 17026 */:
                case C6098d.f18072aZ /* 2274716 */:
                    return 3;
                case 160:
                case 174:
                case 183:
                case 187:
                case 224:
                case 225:
                case C6098d.f18065aS /* 18407 */:
                case C6098d.f18073aa /* 19899 */:
                case C6098d.f18059aM /* 20532 */:
                case C6098d.f18062aP /* 20533 */:
                case C6098d.f18117bd /* 21936 */:
                case C6098d.f18123bj /* 21968 */:
                case C6098d.f18056aJ /* 25152 */:
                case C6098d.f18055aI /* 28032 */:
                case C6098d.f18114ba /* 30320 */:
                case C6098d.f18046Z /* 290298740 */:
                case 357149030:
                case C6098d.f18086an /* 374648427 */:
                case C6098d.f18044X /* 408125543 */:
                case C6098d.f18040T /* 440786851 */:
                case C6098d.f18067aU /* 475249515 */:
                case C6098d.f18079ag /* 524531317 */:
                    return 1;
                case 161:
                case 163:
                case C6098d.f18061aO /* 16981 */:
                case C6098d.f18064aR /* 18402 */:
                case C6098d.f18074ab /* 21419 */:
                case C6098d.f18094av /* 25506 */:
                case C6098d.f18115bb /* 30322 */:
                    return 4;
                case 181:
                case C6098d.f18078af /* 17545 */:
                case C6098d.f18124bk /* 21969 */:
                case C6098d.f18125bl /* 21970 */:
                case C6098d.f18126bm /* 21971 */:
                case C6098d.f18127bn /* 21972 */:
                case C6098d.f18128bo /* 21973 */:
                case C6098d.f18129bp /* 21974 */:
                case C6098d.f18130bq /* 21975 */:
                case C6098d.f18131br /* 21976 */:
                case C6098d.f18132bs /* 21977 */:
                case C6098d.f18133bt /* 21978 */:
                    return 5;
                default:
                    return 0;
            }
        }

        @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6096c
        /* renamed from: b */
        public boolean mo50557b(int i) {
            return i == 357149030 || i == C6098d.f18079ag || i == C6098d.f18067aU || i == C6098d.f18086an;
        }

        private C6101b() {
        }

        @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6096c
        /* renamed from: a */
        public void mo50559a(int i, long j, long j2) throws ParserException {
            C6098d.this.m50580a(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6096c
        /* renamed from: c */
        public void mo50556c(int i) throws ParserException {
            C6098d.this.m50584a(i);
        }

        @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6096c
        /* renamed from: a */
        public void mo50560a(int i, long j) throws ParserException {
            C6098d.this.m50581a(i, j);
        }

        @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6096c
        /* renamed from: a */
        public void mo50562a(int i, double d) throws ParserException {
            C6098d.this.m50583a(i, d);
        }

        @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6096c
        /* renamed from: a */
        public void mo50558a(int i, String str) throws ParserException {
            C6098d.this.m50579a(i, str);
        }

        @Override // com.google.android.exoplayer2.extractor.p198b.AbstractC6096c
        /* renamed from: a */
        public void mo50561a(int i, int i2, AbstractC6140f fVar) throws IOException, InterruptedException {
            C6098d.this.m50582a(i, i2, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.b.d$d */
    /* loaded from: classes4.dex */
    public static final class C6103d {

        /* renamed from: a */
        private final byte[] f18262a = new byte[10];

        /* renamed from: b */
        private boolean f18263b;

        /* renamed from: c */
        private int f18264c;

        /* renamed from: d */
        private int f18265d;

        /* renamed from: e */
        private long f18266e;

        /* renamed from: f */
        private int f18267f;

        /* renamed from: a */
        public void m50547a() {
            this.f18263b = false;
        }

        /* renamed from: a */
        public void m50544a(AbstractC6140f fVar, int i, int i2) throws IOException, InterruptedException {
            if (!this.f18263b) {
                fVar.mo50434c(this.f18262a, 0, 10);
                fVar.mo50447a();
                if (C5970a.m50933b(this.f18262a) != -1) {
                    this.f18263b = true;
                    this.f18264c = 0;
                } else {
                    return;
                }
            }
            if (this.f18264c == 0) {
                this.f18267f = i;
                this.f18265d = 0;
            }
            this.f18265d += i2;
        }

        /* renamed from: a */
        public void m50545a(C6102c cVar, long j) {
            if (this.f18263b) {
                int i = this.f18264c;
                this.f18264c = i + 1;
                if (i == 0) {
                    this.f18266e = j;
                }
                if (this.f18264c >= 16) {
                    cVar.f18233O.mo48812a(this.f18266e, this.f18267f, this.f18265d, 0, cVar.f18242g);
                    this.f18264c = 0;
                }
            }
        }

        /* renamed from: a */
        public void m50546a(C6102c cVar) {
            if (this.f18263b && this.f18264c > 0) {
                cVar.f18233O.mo48812a(this.f18266e, this.f18267f, this.f18265d, 0, cVar.f18242g);
                this.f18264c = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.b.d$c */
    /* loaded from: classes4.dex */
    public static final class C6102c {

        /* renamed from: Q */
        private static final int f18215Q = 0;

        /* renamed from: R */
        private static final int f18216R = 50000;

        /* renamed from: S */
        private static final int f18217S = 1000;

        /* renamed from: T */
        private static final int f18218T = 200;

        /* renamed from: A */
        public float f18219A;

        /* renamed from: B */
        public float f18220B;

        /* renamed from: C */
        public float f18221C;

        /* renamed from: D */
        public float f18222D;

        /* renamed from: E */
        public float f18223E;

        /* renamed from: F */
        public float f18224F;

        /* renamed from: G */
        public int f18225G;

        /* renamed from: H */
        public int f18226H;

        /* renamed from: I */
        public int f18227I;

        /* renamed from: J */
        public long f18228J;

        /* renamed from: K */
        public long f18229K;
        @AbstractC0209ag

        /* renamed from: L */
        public C6103d f18230L;

        /* renamed from: M */
        public boolean f18231M;

        /* renamed from: N */
        public boolean f18232N;

        /* renamed from: O */
        public AbstractC6234o f18233O;

        /* renamed from: P */
        public int f18234P;

        /* renamed from: U */
        private String f18235U;

        /* renamed from: a */
        public String f18236a;

        /* renamed from: b */
        public int f18237b;

        /* renamed from: c */
        public int f18238c;

        /* renamed from: d */
        public int f18239d;

        /* renamed from: e */
        public boolean f18240e;

        /* renamed from: f */
        public byte[] f18241f;

        /* renamed from: g */
        public AbstractC6234o.C6235a f18242g;

        /* renamed from: h */
        public byte[] f18243h;

        /* renamed from: i */
        public DrmInitData f18244i;

        /* renamed from: j */
        public int f18245j;

        /* renamed from: k */
        public int f18246k;

        /* renamed from: l */
        public int f18247l;

        /* renamed from: m */
        public int f18248m;

        /* renamed from: n */
        public int f18249n;

        /* renamed from: o */
        public byte[] f18250o;

        /* renamed from: p */
        public int f18251p;

        /* renamed from: q */
        public boolean f18252q;

        /* renamed from: r */
        public int f18253r;

        /* renamed from: s */
        public int f18254s;

        /* renamed from: t */
        public int f18255t;

        /* renamed from: u */
        public int f18256u;

        /* renamed from: v */
        public int f18257v;

        /* renamed from: w */
        public float f18258w;

        /* renamed from: x */
        public float f18259x;

        /* renamed from: y */
        public float f18260y;

        /* renamed from: z */
        public float f18261z;

        private C6102c() {
            this.f18245j = -1;
            this.f18246k = -1;
            this.f18247l = -1;
            this.f18248m = -1;
            this.f18249n = 0;
            this.f18250o = null;
            this.f18251p = -1;
            this.f18252q = false;
            this.f18253r = -1;
            this.f18254s = -1;
            this.f18255t = -1;
            this.f18256u = 1000;
            this.f18257v = 200;
            this.f18258w = -1.0f;
            this.f18259x = -1.0f;
            this.f18260y = -1.0f;
            this.f18261z = -1.0f;
            this.f18219A = -1.0f;
            this.f18220B = -1.0f;
            this.f18221C = -1.0f;
            this.f18222D = -1.0f;
            this.f18223E = -1.0f;
            this.f18224F = -1.0f;
            this.f18225G = 1;
            this.f18226H = -1;
            this.f18227I = 8000;
            this.f18228J = 0L;
            this.f18229K = 0L;
            this.f18232N = true;
            this.f18235U = "eng";
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0320  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x0328  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x034d  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m50553a(com.google.android.exoplayer2.extractor.AbstractC6187g r34, int r35) throws com.google.android.exoplayer2.ParserException {
            /*
                Method dump skipped, instructions count: 1292
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p198b.C6098d.C6102c.m50553a(com.google.android.exoplayer2.extractor.g, int):void");
        }

        /* renamed from: a */
        public void m50555a() {
            C6103d dVar = this.f18230L;
            if (dVar != null) {
                dVar.m50546a(this);
            }
        }

        /* renamed from: b */
        public void m50550b() {
            C6103d dVar = this.f18230L;
            if (dVar != null) {
                dVar.m50547a();
            }
        }

        /* renamed from: c */
        private byte[] m50548c() {
            if (this.f18258w == -1.0f || this.f18259x == -1.0f || this.f18260y == -1.0f || this.f18261z == -1.0f || this.f18219A == -1.0f || this.f18220B == -1.0f || this.f18221C == -1.0f || this.f18222D == -1.0f || this.f18223E == -1.0f || this.f18224F == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((this.f18258w * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f18259x * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f18260y * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f18261z * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f18219A * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f18220B * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f18221C * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f18222D * 50000.0f) + 0.5f));
            wrap.putShort((short) (this.f18223E + 0.5f));
            wrap.putShort((short) (this.f18224F + 0.5f));
            wrap.putShort((short) this.f18256u);
            wrap.putShort((short) this.f18257v);
            return bArr;
        }

        /* renamed from: a */
        private static Pair<String, List<byte[]>> m50552a(C6836r rVar) throws ParserException {
            try {
                rVar.m47594d(16);
                long r = rVar.m47578r();
                if (r == 1482049860) {
                    return new Pair<>("video/3gpp", null);
                }
                if (r == 826496599) {
                    byte[] bArr = rVar.f22633a;
                    for (int d = rVar.m47595d() + 20; d < bArr.length - 4; d++) {
                        if (bArr[d] == 0 && bArr[d + 1] == 0 && bArr[d + 2] == 1 && bArr[d + 3] == 15) {
                            return new Pair<>(C6828n.f22586o, Collections.singletonList(Arrays.copyOfRange(bArr, d, bArr.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                Log.w(C6098d.f18142f, "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(C6828n.f22587p, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        /* renamed from: a */
        private static List<byte[]> m50551a(byte[] bArr) throws ParserException {
            try {
                if (bArr[0] == 2) {
                    int i = 1;
                    int i2 = 0;
                    while (bArr[i] == -1) {
                        i2 += 255;
                        i++;
                    }
                    int i3 = i + 1;
                    int i4 = i2 + bArr[i];
                    int i5 = 0;
                    while (bArr[i3] == -1) {
                        i5 += 255;
                        i3++;
                    }
                    int i6 = i3 + 1;
                    int i7 = i5 + bArr[i3];
                    if (bArr[i6] == 1) {
                        byte[] bArr2 = new byte[i4];
                        System.arraycopy(bArr, i6, bArr2, 0, i4);
                        int i8 = i6 + i4;
                        if (bArr[i8] == 3) {
                            int i9 = i8 + i7;
                            if (bArr[i9] == 5) {
                                byte[] bArr3 = new byte[bArr.length - i9];
                                System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                                ArrayList arrayList = new ArrayList(2);
                                arrayList.add(bArr2);
                                arrayList.add(bArr3);
                                return arrayList;
                            }
                            throw new ParserException("Error parsing vorbis codec private");
                        }
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    throw new ParserException("Error parsing vorbis codec private");
                }
                throw new ParserException("Error parsing vorbis codec private");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }

        /* renamed from: b */
        private static boolean m50549b(C6836r rVar) throws ParserException {
            try {
                int j = rVar.m47586j();
                if (j == 1) {
                    return true;
                }
                if (j != C6098d.f18111bM) {
                    return false;
                }
                rVar.m47596c(24);
                if (rVar.m47575u() == C6098d.f18113bO.getMostSignificantBits()) {
                    if (rVar.m47575u() == C6098d.f18113bO.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }
    }
}
