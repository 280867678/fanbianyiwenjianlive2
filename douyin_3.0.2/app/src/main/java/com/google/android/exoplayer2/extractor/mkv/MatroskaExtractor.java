package com.google.android.exoplayer2.extractor.mkv;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.parser.JSONLexer;
import com.blankj.utilcode.constant.CacheConstants;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.HevcConfig;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes.dex */
public final class MatroskaExtractor implements Extractor {

    /* renamed from: A */
    private static final String f14112A = "A_MPEG/L3";

    /* renamed from: B */
    private static final String f14113B = "A_AC3";

    /* renamed from: C */
    private static final String f14114C = "A_EAC3";

    /* renamed from: D */
    private static final String f14115D = "A_TRUEHD";

    /* renamed from: E */
    private static final String f14116E = "A_DTS";

    /* renamed from: F */
    private static final String f14117F = "A_DTS/EXPRESS";

    /* renamed from: G */
    private static final String f14118G = "A_DTS/LOSSLESS";

    /* renamed from: H */
    private static final String f14119H = "A_FLAC";

    /* renamed from: I */
    private static final String f14120I = "A_MS/ACM";

    /* renamed from: J */
    private static final String f14121J = "A_PCM/INT/LIT";

    /* renamed from: K */
    private static final String f14122K = "S_TEXT/UTF8";

    /* renamed from: L */
    private static final String f14123L = "S_TEXT/ASS";

    /* renamed from: M */
    private static final String f14124M = "S_VOBSUB";

    /* renamed from: N */
    private static final String f14125N = "S_HDMV/PGS";

    /* renamed from: O */
    private static final String f14126O = "S_DVBSUB";

    /* renamed from: P */
    private static final int f14127P = 8192;

    /* renamed from: Q */
    private static final int f14128Q = 5760;

    /* renamed from: R */
    private static final int f14129R = 8;

    /* renamed from: S */
    private static final int f14130S = 2;

    /* renamed from: T */
    private static final int f14131T = 440786851;

    /* renamed from: U */
    private static final int f14132U = 17143;

    /* renamed from: V */
    private static final int f14133V = 17026;

    /* renamed from: W */
    private static final int f14134W = 17029;

    /* renamed from: X */
    private static final int f14135X = 408125543;

    /* renamed from: Y */
    private static final int f14136Y = 357149030;

    /* renamed from: Z */
    private static final int f14137Z = 290298740;

    /* renamed from: aA */
    private static final int f14138aA = 186;

    /* renamed from: aB */
    private static final int f14139aB = 21680;

    /* renamed from: aC */
    private static final int f14140aC = 21690;

    /* renamed from: aD */
    private static final int f14141aD = 21682;

    /* renamed from: aE */
    private static final int f14142aE = 225;

    /* renamed from: aF */
    private static final int f14143aF = 159;

    /* renamed from: aG */
    private static final int f14144aG = 25188;

    /* renamed from: aH */
    private static final int f14145aH = 181;

    /* renamed from: aI */
    private static final int f14146aI = 28032;

    /* renamed from: aJ */
    private static final int f14147aJ = 25152;

    /* renamed from: aK */
    private static final int f14148aK = 20529;

    /* renamed from: aL */
    private static final int f14149aL = 20530;

    /* renamed from: aM */
    private static final int f14150aM = 20532;

    /* renamed from: aN */
    private static final int f14151aN = 16980;

    /* renamed from: aO */
    private static final int f14152aO = 16981;

    /* renamed from: aP */
    private static final int f14153aP = 20533;

    /* renamed from: aQ */
    private static final int f14154aQ = 18401;

    /* renamed from: aR */
    private static final int f14155aR = 18402;

    /* renamed from: aS */
    private static final int f14156aS = 18407;

    /* renamed from: aT */
    private static final int f14157aT = 18408;

    /* renamed from: aU */
    private static final int f14158aU = 475249515;

    /* renamed from: aV */
    private static final int f14159aV = 187;

    /* renamed from: aW */
    private static final int f14160aW = 179;

    /* renamed from: aX */
    private static final int f14161aX = 183;

    /* renamed from: aY */
    private static final int f14162aY = 241;

    /* renamed from: aZ */
    private static final int f14163aZ = 2274716;

    /* renamed from: aa */
    private static final int f14164aa = 19899;

    /* renamed from: ab */
    private static final int f14165ab = 21419;

    /* renamed from: ac */
    private static final int f14166ac = 21420;

    /* renamed from: ad */
    private static final int f14167ad = 357149030;

    /* renamed from: ae */
    private static final int f14168ae = 2807729;

    /* renamed from: af */
    private static final int f14169af = 17545;

    /* renamed from: ag */
    private static final int f14170ag = 524531317;

    /* renamed from: ah */
    private static final int f14171ah = 231;

    /* renamed from: ai */
    private static final int f14172ai = 163;

    /* renamed from: aj */
    private static final int f14173aj = 160;

    /* renamed from: ak */
    private static final int f14174ak = 161;

    /* renamed from: al */
    private static final int f14175al = 155;

    /* renamed from: am */
    private static final int f14176am = 251;

    /* renamed from: an */
    private static final int f14177an = 374648427;

    /* renamed from: ao */
    private static final int f14178ao = 174;

    /* renamed from: ap */
    private static final int f14179ap = 215;

    /* renamed from: aq */
    private static final int f14180aq = 131;

    /* renamed from: ar */
    private static final int f14181ar = 136;

    /* renamed from: as */
    private static final int f14182as = 21930;

    /* renamed from: at */
    private static final int f14183at = 2352003;

    /* renamed from: au */
    private static final int f14184au = 134;

    /* renamed from: av */
    private static final int f14185av = 25506;

    /* renamed from: aw */
    private static final int f14186aw = 22186;

    /* renamed from: ax */
    private static final int f14187ax = 22203;

    /* renamed from: ay */
    private static final int f14188ay = 224;

    /* renamed from: az */
    private static final int f14189az = 176;

    /* renamed from: bB */
    private static final int f14191bB = 19;

    /* renamed from: bD */
    private static final long f14193bD = 1000;

    /* renamed from: bE */
    private static final String f14194bE = "%02d:%02d:%02d,%03d";

    /* renamed from: bH */
    private static final int f14197bH = 21;

    /* renamed from: bI */
    private static final long f14198bI = 10000;

    /* renamed from: bK */
    private static final String f14200bK = "%01d:%02d:%02d:%02d";

    /* renamed from: bL */
    private static final int f14201bL = 18;

    /* renamed from: bM */
    private static final int f14202bM = 65534;

    /* renamed from: bN */
    private static final int f14203bN = 1;

    /* renamed from: ba */
    private static final int f14205ba = 30320;

    /* renamed from: bb */
    private static final int f14206bb = 30322;

    /* renamed from: bc */
    private static final int f14207bc = 21432;

    /* renamed from: bd */
    private static final int f14208bd = 21936;

    /* renamed from: be */
    private static final int f14209be = 21945;

    /* renamed from: bf */
    private static final int f14210bf = 21946;

    /* renamed from: bg */
    private static final int f14211bg = 21947;

    /* renamed from: bh */
    private static final int f14212bh = 21948;

    /* renamed from: bi */
    private static final int f14213bi = 21949;

    /* renamed from: bj */
    private static final int f14214bj = 21968;

    /* renamed from: bk */
    private static final int f14215bk = 21969;

    /* renamed from: bl */
    private static final int f14216bl = 21970;

    /* renamed from: bm */
    private static final int f14217bm = 21971;

    /* renamed from: bn */
    private static final int f14218bn = 21972;

    /* renamed from: bo */
    private static final int f14219bo = 21973;

    /* renamed from: bp */
    private static final int f14220bp = 21974;

    /* renamed from: bq */
    private static final int f14221bq = 21975;

    /* renamed from: br */
    private static final int f14222br = 21976;

    /* renamed from: bs */
    private static final int f14223bs = 21977;

    /* renamed from: bt */
    private static final int f14224bt = 21978;

    /* renamed from: bu */
    private static final int f14225bu = 0;

    /* renamed from: bv */
    private static final int f14226bv = 1;

    /* renamed from: bw */
    private static final int f14227bw = 2;

    /* renamed from: bx */
    private static final int f14228bx = 3;

    /* renamed from: by */
    private static final int f14229by = 826496599;

    /* renamed from: bz */
    private static final int f14230bz = 1482049860;

    /* renamed from: e */
    public static final int f14232e = 1;

    /* renamed from: f */
    private static final String f14233f = "MatroskaExtractor";

    /* renamed from: g */
    private static final int f14234g = -1;

    /* renamed from: h */
    private static final int f14235h = 0;

    /* renamed from: i */
    private static final int f14236i = 1;

    /* renamed from: j */
    private static final int f14237j = 2;

    /* renamed from: k */
    private static final String f14238k = "matroska";

    /* renamed from: l */
    private static final String f14239l = "webm";

    /* renamed from: m */
    private static final String f14240m = "V_VP8";

    /* renamed from: n */
    private static final String f14241n = "V_VP9";

    /* renamed from: o */
    private static final String f14242o = "V_MPEG2";

    /* renamed from: p */
    private static final String f14243p = "V_MPEG4/ISO/SP";

    /* renamed from: q */
    private static final String f14244q = "V_MPEG4/ISO/ASP";

    /* renamed from: r */
    private static final String f14245r = "V_MPEG4/ISO/AP";

    /* renamed from: s */
    private static final String f14246s = "V_MPEG4/ISO/AVC";

    /* renamed from: t */
    private static final String f14247t = "V_MPEGH/ISO/HEVC";

    /* renamed from: u */
    private static final String f14248u = "V_MS/VFW/FOURCC";

    /* renamed from: v */
    private static final String f14249v = "V_THEORA";

    /* renamed from: w */
    private static final String f14250w = "A_VORBIS";

    /* renamed from: x */
    private static final String f14251x = "A_OPUS";

    /* renamed from: y */
    private static final String f14252y = "A_AAC";

    /* renamed from: z */
    private static final String f14253z = "A_MPEG/L2";

    /* renamed from: bP */
    private final EbmlReader f14254bP;

    /* renamed from: bQ */
    private final VarintReader f14255bQ;

    /* renamed from: bR */
    private final SparseArray<C2162b> f14256bR;

    /* renamed from: bS */
    private final boolean f14257bS;

    /* renamed from: bT */
    private final ParsableByteArray f14258bT;

    /* renamed from: bU */
    private final ParsableByteArray f14259bU;

    /* renamed from: bV */
    private final ParsableByteArray f14260bV;

    /* renamed from: bW */
    private final ParsableByteArray f14261bW;

    /* renamed from: bX */
    private final ParsableByteArray f14262bX;

    /* renamed from: bY */
    private final ParsableByteArray f14263bY;

    /* renamed from: bZ */
    private final ParsableByteArray f14264bZ;

    /* renamed from: cA */
    private int f14265cA;

    /* renamed from: cB */
    private int f14266cB;

    /* renamed from: cC */
    private int f14267cC;

    /* renamed from: cD */
    private boolean f14268cD;

    /* renamed from: cE */
    private boolean f14269cE;

    /* renamed from: cF */
    private boolean f14270cF;

    /* renamed from: cG */
    private boolean f14271cG;

    /* renamed from: cH */
    private byte f14272cH;

    /* renamed from: cI */
    private int f14273cI;

    /* renamed from: cJ */
    private int f14274cJ;

    /* renamed from: cK */
    private int f14275cK;

    /* renamed from: cL */
    private boolean f14276cL;

    /* renamed from: cM */
    private boolean f14277cM;

    /* renamed from: cN */
    private ExtractorOutput f14278cN;

    /* renamed from: ca */
    private final ParsableByteArray f14279ca;

    /* renamed from: cb */
    private final ParsableByteArray f14280cb;

    /* renamed from: cc */
    private ByteBuffer f14281cc;

    /* renamed from: cd */
    private long f14282cd;

    /* renamed from: ce */
    private long f14283ce;

    /* renamed from: cf */
    private long f14284cf;

    /* renamed from: cg */
    private long f14285cg;

    /* renamed from: ch */
    private long f14286ch;

    /* renamed from: ci */
    private C2162b f14287ci;

    /* renamed from: cj */
    private boolean f14288cj;

    /* renamed from: ck */
    private int f14289ck;

    /* renamed from: cl */
    private long f14290cl;

    /* renamed from: cm */
    private boolean f14291cm;

    /* renamed from: cn */
    private long f14292cn;

    /* renamed from: co */
    private long f14293co;

    /* renamed from: cp */
    private long f14294cp;

    /* renamed from: cq */
    private LongArray f14295cq;

    /* renamed from: cr */
    private LongArray f14296cr;

    /* renamed from: cs */
    private boolean f14297cs;

    /* renamed from: ct */
    private int f14298ct;

    /* renamed from: cu */
    private long f14299cu;

    /* renamed from: cv */
    private long f14300cv;

    /* renamed from: cw */
    private int f14301cw;

    /* renamed from: cx */
    private int f14302cx;

    /* renamed from: cy */
    private int[] f14303cy;

    /* renamed from: cz */
    private int f14304cz;

    /* renamed from: d */
    public static final ExtractorsFactory f14231d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new MatroskaExtractor()};
        }
    };

    /* renamed from: bA */
    private static final byte[] f14190bA = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: bC */
    private static final byte[] f14192bC = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    /* renamed from: bF */
    private static final byte[] f14195bF = C2493ab.m20333c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: bG */
    private static final byte[] f14196bG = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: bJ */
    private static final byte[] f14199bJ = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    /* renamed from: bO */
    private static final UUID f14204bO = new UUID(72057594037932032L, -9223371306706625679L);

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    public MatroskaExtractor() {
        this(0);
    }

    public MatroskaExtractor(int i) {
        this(new DefaultEbmlReader(), i);
    }

    MatroskaExtractor(EbmlReader bVar, int i) {
        this.f14283ce = -1L;
        this.f14284cf = C2061C.f13111b;
        this.f14285cg = C2061C.f13111b;
        this.f14286ch = C2061C.f13111b;
        this.f14292cn = -1L;
        this.f14293co = -1L;
        this.f14294cp = C2061C.f13111b;
        this.f14254bP = bVar;
        this.f14254bP.mo23046a(new C2161a());
        this.f14257bS = (i & 1) != 0 ? false : true;
        this.f14255bQ = new VarintReader();
        this.f14256bR = new SparseArray<>();
        this.f14260bV = new ParsableByteArray(4);
        this.f14261bW = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.f14262bX = new ParsableByteArray(4);
        this.f14258bT = new ParsableByteArray(NalUnitUtil.f18456a);
        this.f14259bU = new ParsableByteArray(4);
        this.f14263bY = new ParsableByteArray();
        this.f14264bZ = new ParsableByteArray();
        this.f14279ca = new ParsableByteArray(8);
        this.f14280cb = new ParsableByteArray();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        return new Sniffer().m23045a(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f14278cN = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f14294cp = C2061C.f13111b;
        this.f14298ct = 0;
        this.f14254bP.mo23048a();
        this.f14255bQ.m23043a();
        m23076d();
        for (int i = 0; i < this.f14256bR.size(); i++) {
            this.f14256bR.valueAt(i).m23061b();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        this.f14276cL = false;
        boolean z = true;
        while (z && !this.f14276cL) {
            z = this.f14254bP.mo23047a(fVar);
            if (z && m23083a(lVar, fVar.mo23128c())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.f14256bR.size(); i++) {
            this.f14256bR.valueAt(i).m23066a();
        }
        return -1;
    }

    /* renamed from: a */
    void m23091a(int i, long j, long j2) throws ParserException {
        if (i == f14173aj) {
            this.f14277cM = false;
        } else if (i == f14178ao) {
            this.f14287ci = new C2162b();
        } else if (i == f14159aV) {
            this.f14297cs = false;
        } else if (i == f14164aa) {
            this.f14289ck = -1;
            this.f14290cl = -1L;
        } else if (i == f14153aP) {
            this.f14287ci.f14331e = true;
        } else if (i == f14214bj) {
            this.f14287ci.f14343q = true;
        } else if (i == f14147aJ) {
        } else {
            if (i == f14135X) {
                long j3 = this.f14283ce;
                if (j3 == -1 || j3 == j) {
                    this.f14283ce = j;
                    this.f14282cd = j2;
                    return;
                }
                throw new ParserException("Multiple Segment elements not supported");
            } else if (i == f14158aU) {
                this.f14295cq = new LongArray();
                this.f14296cr = new LongArray();
            } else if (i != f14170ag || this.f14288cj) {
            } else {
                if (!this.f14257bS || this.f14292cn == -1) {
                    this.f14278cN.mo21612a(new SeekMap.C2159b(this.f14286ch));
                    this.f14288cj = true;
                    return;
                }
                this.f14291cm = true;
            }
        }
    }

    /* renamed from: a */
    void m23095a(int i) throws ParserException {
        if (i != f14173aj) {
            if (i == f14178ao) {
                if (m23080a(this.f14287ci.f14327a)) {
                    C2162b bVar = this.f14287ci;
                    bVar.m23065a(this.f14278cN, bVar.f14328b);
                    this.f14256bR.put(this.f14287ci.f14328b, this.f14287ci);
                }
                this.f14287ci = null;
            } else if (i == f14164aa) {
                int i2 = this.f14289ck;
                if (i2 != -1) {
                    long j = this.f14290cl;
                    if (j != -1) {
                        if (i2 == f14158aU) {
                            this.f14292cn = j;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i != f14147aJ) {
                if (i != f14146aI) {
                    if (i == 357149030) {
                        if (this.f14284cf == C2061C.f13111b) {
                            this.f14284cf = 1000000L;
                        }
                        long j2 = this.f14285cg;
                        if (j2 != C2061C.f13111b) {
                            this.f14286ch = m23089a(j2);
                        }
                    } else if (i != f14177an) {
                        if (i == f14158aU && !this.f14288cj) {
                            this.f14278cN.mo21612a(m23075e());
                            this.f14288cj = true;
                        }
                    } else if (this.f14256bR.size() != 0) {
                        this.f14278cN.mo21617a();
                    } else {
                        throw new ParserException("No valid tracks were found");
                    }
                } else if (this.f14287ci.f14331e && this.f14287ci.f14332f != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
            } else if (!this.f14287ci.f14331e) {
            } else {
                if (this.f14287ci.f14333g != null) {
                    this.f14287ci.f14335i = new DrmInitData(new DrmInitData.SchemeData(C2061C.f13124bh, MimeTypes.f18432f, this.f14287ci.f14333g.f14754b));
                    return;
                }
                throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
            }
        } else if (this.f14298ct == 2) {
            if (!this.f14277cM) {
                this.f14266cB |= 1;
            }
            m23082a(this.f14256bR.get(this.f14304cz), this.f14299cu);
            this.f14298ct = 0;
        }
    }

    /* renamed from: a */
    void m23092a(int i, long j) throws ParserException {
        boolean z = false;
        switch (i) {
            case f14180aq /* 131 */:
                this.f14287ci.f14329c = (int) j;
                return;
            case f14181ar /* 136 */:
                C2162b bVar = this.f14287ci;
                if (j == 1) {
                    z = true;
                }
                bVar.f14323N = z;
                return;
            case f14175al /* 155 */:
                this.f14300cv = m23089a(j);
                return;
            case f14143aF /* 159 */:
                this.f14287ci.f14316G = (int) j;
                return;
            case f14189az /* 176 */:
                this.f14287ci.f14336j = (int) j;
                return;
            case f14160aW /* 179 */:
                this.f14295cq.m20251a(m23089a(j));
                return;
            case f14138aA /* 186 */:
                this.f14287ci.f14337k = (int) j;
                return;
            case f14179ap /* 215 */:
                this.f14287ci.f14328b = (int) j;
                return;
            case f14171ah /* 231 */:
                this.f14294cp = m23089a(j);
                return;
            case f14162aY /* 241 */:
                if (!this.f14297cs) {
                    this.f14296cr.m20251a(j);
                    this.f14297cs = true;
                    return;
                }
                return;
            case f14176am /* 251 */:
                this.f14277cM = true;
                return;
            case f14151aN /* 16980 */:
                if (j != 3) {
                    throw new ParserException("ContentCompAlgo " + j + " not supported");
                }
                return;
            case f14134W /* 17029 */:
                if (j < 1 || j > 2) {
                    throw new ParserException("DocTypeReadVersion " + j + " not supported");
                }
                return;
            case f14132U /* 17143 */:
                if (j != 1) {
                    throw new ParserException("EBMLReadVersion " + j + " not supported");
                }
                return;
            case f14154aQ /* 18401 */:
                if (j != 5) {
                    throw new ParserException("ContentEncAlgo " + j + " not supported");
                }
                return;
            case f14157aT /* 18408 */:
                if (j != 1) {
                    throw new ParserException("AESSettingsCipherMode " + j + " not supported");
                }
                return;
            case f14148aK /* 20529 */:
                if (j != 0) {
                    throw new ParserException("ContentEncodingOrder " + j + " not supported");
                }
                return;
            case f14149aL /* 20530 */:
                if (j != 1) {
                    throw new ParserException("ContentEncodingScope " + j + " not supported");
                }
                return;
            case f14166ac /* 21420 */:
                this.f14290cl = j + this.f14283ce;
                return;
            case f14207bc /* 21432 */:
                int i2 = (int) j;
                if (i2 == 3) {
                    this.f14287ci.f14342p = 1;
                    return;
                } else if (i2 != 15) {
                    switch (i2) {
                        case 0:
                            this.f14287ci.f14342p = 0;
                            return;
                        case 1:
                            this.f14287ci.f14342p = 2;
                            return;
                        default:
                            return;
                    }
                } else {
                    this.f14287ci.f14342p = 3;
                    return;
                }
            case f14139aB /* 21680 */:
                this.f14287ci.f14338l = (int) j;
                return;
            case f14141aD /* 21682 */:
                this.f14287ci.f14340n = (int) j;
                return;
            case f14140aC /* 21690 */:
                this.f14287ci.f14339m = (int) j;
                return;
            case f14182as /* 21930 */:
                C2162b bVar2 = this.f14287ci;
                if (j == 1) {
                    z = true;
                }
                bVar2.f14322M = z;
                return;
            case f14209be /* 21945 */:
                switch ((int) j) {
                    case 1:
                        this.f14287ci.f14346t = 2;
                        return;
                    case 2:
                        this.f14287ci.f14346t = 1;
                        return;
                    default:
                        return;
                }
            case f14210bf /* 21946 */:
                int i3 = (int) j;
                if (i3 != 1) {
                    if (i3 == 16) {
                        this.f14287ci.f14345s = 6;
                        return;
                    } else if (i3 != 18) {
                        switch (i3) {
                            case 6:
                            case 7:
                                break;
                            default:
                                return;
                        }
                    } else {
                        this.f14287ci.f14345s = 7;
                        return;
                    }
                }
                this.f14287ci.f14345s = 3;
                return;
            case f14211bg /* 21947 */:
                C2162b bVar3 = this.f14287ci;
                bVar3.f14343q = true;
                int i4 = (int) j;
                if (i4 == 1) {
                    bVar3.f14344r = 1;
                    return;
                } else if (i4 != 9) {
                    switch (i4) {
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            bVar3.f14344r = 2;
                            return;
                        default:
                            return;
                    }
                } else {
                    bVar3.f14344r = 6;
                    return;
                }
            case f14212bh /* 21948 */:
                this.f14287ci.f14347u = (int) j;
                return;
            case f14213bi /* 21949 */:
                this.f14287ci.f14348v = (int) j;
                return;
            case f14186aw /* 22186 */:
                this.f14287ci.f14319J = j;
                return;
            case f14187ax /* 22203 */:
                this.f14287ci.f14320K = j;
                return;
            case f14144aG /* 25188 */:
                this.f14287ci.f14317H = (int) j;
                return;
            case f14183at /* 2352003 */:
                this.f14287ci.f14330d = (int) j;
                return;
            case f14168ae /* 2807729 */:
                this.f14284cf = j;
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    void m23094a(int i, double d) {
        if (i == f14145aH) {
            this.f14287ci.f14318I = (int) d;
        } else if (i != f14169af) {
            switch (i) {
                case f14215bk /* 21969 */:
                    this.f14287ci.f14349w = (float) d;
                    return;
                case f14216bl /* 21970 */:
                    this.f14287ci.f14350x = (float) d;
                    return;
                case f14217bm /* 21971 */:
                    this.f14287ci.f14351y = (float) d;
                    return;
                case f14218bn /* 21972 */:
                    this.f14287ci.f14352z = (float) d;
                    return;
                case f14219bo /* 21973 */:
                    this.f14287ci.f14310A = (float) d;
                    return;
                case f14220bp /* 21974 */:
                    this.f14287ci.f14311B = (float) d;
                    return;
                case f14221bq /* 21975 */:
                    this.f14287ci.f14312C = (float) d;
                    return;
                case f14222br /* 21976 */:
                    this.f14287ci.f14313D = (float) d;
                    return;
                case f14223bs /* 21977 */:
                    this.f14287ci.f14314E = (float) d;
                    return;
                case f14224bt /* 21978 */:
                    this.f14287ci.f14315F = (float) d;
                    return;
                default:
                    return;
            }
        } else {
            this.f14285cg = (long) d;
        }
    }

    /* renamed from: a */
    void m23090a(int i, String str) throws ParserException {
        if (i == 134) {
            this.f14287ci.f14327a = str;
        } else if (i != 17026) {
            if (i == f14163aZ) {
                this.f14287ci.f14326U = str;
            }
        } else if (!f14239l.equals(str) && !f14238k.equals(str)) {
            throw new ParserException("DocType " + str + " not supported");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0205, code lost:
        throw new com.google.android.exoplayer2.ParserException("EBML lacing sample size out of range.");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m23093a(int r20, int r21, com.google.android.exoplayer2.extractor.ExtractorInput r22) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.m23093a(int, int, com.google.android.exoplayer2.extractor.f):void");
    }

    /* renamed from: a */
    private void m23082a(C2162b bVar, long j) {
        if (bVar.f14321L != null) {
            bVar.f14321L.m23055a(bVar, j);
        } else {
            if (f14122K.equals(bVar.f14327a)) {
                m23081a(bVar, f14194bE, 19, 1000L, f14192bC);
            } else if (f14123L.equals(bVar.f14327a)) {
                m23081a(bVar, f14200bK, 21, 10000L, f14199bJ);
            }
            bVar.f14324O.mo21387a(j, this.f14266cB, this.f14275cK, 0, bVar.f14333g);
        }
        this.f14276cL = true;
        m23076d();
    }

    /* renamed from: d */
    private void m23076d() {
        this.f14267cC = 0;
        this.f14275cK = 0;
        this.f14274cJ = 0;
        this.f14268cD = false;
        this.f14269cE = false;
        this.f14271cG = false;
        this.f14273cI = 0;
        this.f14272cH = (byte) 0;
        this.f14270cF = false;
        this.f14263bY.m20200a();
    }

    /* renamed from: a */
    private void m23088a(ExtractorInput fVar, int i) throws IOException, InterruptedException {
        if (this.f14260bV.m20191c() < i) {
            if (this.f14260bV.m20187e() < i) {
                ParsableByteArray qVar = this.f14260bV;
                qVar.m20195a(Arrays.copyOf(qVar.f18482a, Math.max(this.f14260bV.f18482a.length * 2, i)), this.f14260bV.m20191c());
            }
            fVar.mo23130b(this.f14260bV.f18482a, this.f14260bV.m20191c(), i - this.f14260bV.m20191c());
            this.f14260bV.m20192b(i);
        }
    }

    /* renamed from: a */
    private void m23087a(ExtractorInput fVar, C2162b bVar, int i) throws IOException, InterruptedException {
        int i2;
        if (f14122K.equals(bVar.f14327a)) {
            m23085a(fVar, f14190bA, i);
        } else if (f14123L.equals(bVar.f14327a)) {
            m23085a(fVar, f14196bG, i);
        } else {
            TrackOutput oVar = bVar.f14324O;
            boolean z = true;
            if (!this.f14268cD) {
                if (bVar.f14331e) {
                    this.f14266cB &= -1073741825;
                    int i3 = 128;
                    if (!this.f14269cE) {
                        fVar.mo23130b(this.f14260bV.f18482a, 0, 1);
                        this.f14267cC++;
                        if ((this.f14260bV.f18482a[0] & ByteCompanionObject.MIN_VALUE) != 128) {
                            this.f14272cH = this.f14260bV.f18482a[0];
                            this.f14269cE = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    if ((this.f14272cH & 1) == 1) {
                        boolean z2 = (this.f14272cH & 2) == 2;
                        this.f14266cB |= 1073741824;
                        if (!this.f14270cF) {
                            fVar.mo23130b(this.f14279ca.f18482a, 0, 8);
                            this.f14267cC += 8;
                            this.f14270cF = true;
                            byte[] bArr = this.f14260bV.f18482a;
                            if (!z2) {
                                i3 = 0;
                            }
                            bArr[0] = (byte) (i3 | 8);
                            this.f14260bV.m20190c(0);
                            oVar.mo21376a(this.f14260bV, 1);
                            this.f14275cK++;
                            this.f14279ca.m20190c(0);
                            oVar.mo21376a(this.f14279ca, 8);
                            this.f14275cK += 8;
                        }
                        if (z2) {
                            if (!this.f14271cG) {
                                fVar.mo23130b(this.f14260bV.f18482a, 0, 1);
                                this.f14267cC++;
                                this.f14260bV.m20190c(0);
                                this.f14273cI = this.f14260bV.m20182h();
                                this.f14271cG = true;
                            }
                            int i4 = this.f14273cI * 4;
                            this.f14260bV.m20199a(i4);
                            fVar.mo23130b(this.f14260bV.f18482a, 0, i4);
                            this.f14267cC += i4;
                            short s = (short) ((this.f14273cI / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.f14281cc;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.f14281cc = ByteBuffer.allocate(i5);
                            }
                            this.f14281cc.position(0);
                            this.f14281cc.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.f14273cI;
                                if (i6 >= i2) {
                                    break;
                                }
                                int y = this.f14260bV.m20165y();
                                if (i6 % 2 == 0) {
                                    this.f14281cc.putShort((short) (y - i7));
                                } else {
                                    this.f14281cc.putInt(y - i7);
                                }
                                i6++;
                                i7 = y;
                            }
                            int i8 = (i - this.f14267cC) - i7;
                            if (i2 % 2 == 1) {
                                this.f14281cc.putInt(i8);
                            } else {
                                this.f14281cc.putShort((short) i8);
                                this.f14281cc.putInt(0);
                            }
                            this.f14280cb.m20195a(this.f14281cc.array(), i5);
                            oVar.mo21376a(this.f14280cb, i5);
                            this.f14275cK += i5;
                        }
                    }
                } else if (bVar.f14332f != null) {
                    this.f14263bY.m20195a(bVar.f14332f, bVar.f14332f.length);
                }
                this.f14268cD = true;
            }
            int c = i + this.f14263bY.m20191c();
            if (!f14246s.equals(bVar.f14327a) && !f14247t.equals(bVar.f14327a)) {
                if (bVar.f14321L != null) {
                    if (this.f14263bY.m20191c() != 0) {
                        z = false;
                    }
                    Assertions.m20400b(z);
                    bVar.f14321L.m23057a(fVar, this.f14266cB, c);
                }
                while (true) {
                    int i9 = this.f14267cC;
                    if (i9 >= c) {
                        break;
                    }
                    m23086a(fVar, oVar, c - i9);
                }
            } else {
                byte[] bArr2 = this.f14259bU.f18482a;
                bArr2[0] = 0;
                bArr2[1] = 0;
                bArr2[2] = 0;
                int i10 = bVar.f14325P;
                int i11 = 4 - bVar.f14325P;
                while (this.f14267cC < c) {
                    int i12 = this.f14274cJ;
                    if (i12 == 0) {
                        m23084a(fVar, bArr2, i11, i10);
                        this.f14259bU.m20190c(0);
                        this.f14274cJ = this.f14259bU.m20165y();
                        this.f14258bT.m20190c(0);
                        oVar.mo21376a(this.f14258bT, 4);
                        this.f14275cK += 4;
                    } else {
                        this.f14274cJ = i12 - m23086a(fVar, oVar, i12);
                    }
                }
            }
            if (f14250w.equals(bVar.f14327a)) {
                this.f14261bW.m20190c(0);
                oVar.mo21376a(this.f14261bW, 4);
                this.f14275cK += 4;
            }
        }
    }

    /* renamed from: a */
    private void m23085a(ExtractorInput fVar, byte[] bArr, int i) throws IOException, InterruptedException {
        int length = bArr.length + i;
        if (this.f14264bZ.m20187e() < length) {
            this.f14264bZ.f18482a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.f14264bZ.f18482a, 0, bArr.length);
        }
        fVar.mo23130b(this.f14264bZ.f18482a, bArr.length, i);
        this.f14264bZ.m20199a(length);
    }

    /* renamed from: a */
    private void m23081a(C2162b bVar, String str, int i, long j, byte[] bArr) {
        m23079a(this.f14264bZ.f18482a, this.f14300cv, str, i, j, bArr);
        TrackOutput oVar = bVar.f14324O;
        ParsableByteArray qVar = this.f14264bZ;
        oVar.mo21376a(qVar, qVar.m20191c());
        this.f14275cK += this.f14264bZ.m20191c();
    }

    /* renamed from: a */
    private static void m23079a(byte[] bArr, long j, String str, int i, long j2, byte[] bArr2) {
        byte[] bArr3;
        byte[] bArr4;
        if (j == C2061C.f13111b) {
            bArr4 = bArr2;
            bArr3 = bArr4;
        } else {
            int i2 = (int) (j / 3600000000L);
            long j3 = j - ((i2 * CacheConstants.f10734c) * 1000000);
            int i3 = (int) (j3 / 60000000);
            long j4 = j3 - ((i3 * 60) * 1000000);
            int i4 = (int) (j4 / 1000000);
            bArr3 = C2493ab.m20333c(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (i4 * 1000000)) / j2))));
            bArr4 = bArr2;
        }
        System.arraycopy(bArr3, 0, bArr, i, bArr4.length);
    }

    /* renamed from: a */
    private void m23084a(ExtractorInput fVar, byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int min = Math.min(i2, this.f14263bY.m20193b());
        fVar.mo23130b(bArr, i + min, i2 - min);
        if (min > 0) {
            this.f14263bY.m20194a(bArr, i, min);
        }
        this.f14267cC += i2;
    }

    /* renamed from: a */
    private int m23086a(ExtractorInput fVar, TrackOutput oVar, int i) throws IOException, InterruptedException {
        int i2;
        int b = this.f14263bY.m20193b();
        if (b > 0) {
            i2 = Math.min(i, b);
            oVar.mo21376a(this.f14263bY, i2);
        } else {
            i2 = oVar.mo21380a(fVar, i, false);
        }
        this.f14267cC += i2;
        this.f14275cK += i2;
        return i2;
    }

    /* renamed from: e */
    private SeekMap m23075e() {
        LongArray lVar;
        LongArray lVar2;
        if (this.f14283ce == -1 || this.f14286ch == C2061C.f13111b || (lVar = this.f14295cq) == null || lVar.m20253a() == 0 || (lVar2 = this.f14296cr) == null || lVar2.m20253a() != this.f14295cq.m20253a()) {
            this.f14295cq = null;
            this.f14296cr = null;
            return new SeekMap.C2159b(this.f14286ch);
        }
        int a = this.f14295cq.m20253a();
        int[] iArr = new int[a];
        long[] jArr = new long[a];
        long[] jArr2 = new long[a];
        long[] jArr3 = new long[a];
        int i = 0;
        for (int i2 = 0; i2 < a; i2++) {
            jArr3[i2] = this.f14295cq.m20252a(i2);
            jArr[i2] = this.f14283ce + this.f14296cr.m20252a(i2);
        }
        while (true) {
            int i3 = a - 1;
            if (i < i3) {
                int i4 = i + 1;
                iArr[i] = (int) (jArr[i4] - jArr[i]);
                jArr2[i] = jArr3[i4] - jArr3[i];
                i = i4;
            } else {
                iArr[i3] = (int) ((this.f14283ce + this.f14282cd) - jArr[i3]);
                jArr2[i3] = this.f14286ch - jArr3[i3];
                this.f14295cq = null;
                this.f14296cr = null;
                return new ChunkIndex(iArr, jArr, jArr2, jArr3);
            }
        }
    }

    /* renamed from: a */
    private boolean m23083a(PositionHolder lVar, long j) {
        if (this.f14291cm) {
            this.f14293co = j;
            lVar.f14101a = this.f14292cn;
            this.f14291cm = false;
            return true;
        }
        if (this.f14288cj) {
            long j2 = this.f14293co;
            if (j2 != -1) {
                lVar.f14101a = j2;
                this.f14293co = -1L;
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private long m23089a(long j) throws ParserException {
        long j2 = this.f14284cf;
        if (j2 != C2061C.f13111b) {
            return C2493ab.m20331d(j, j2, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    /* renamed from: a */
    private static boolean m23080a(String str) {
        return f14240m.equals(str) || f14241n.equals(str) || f14242o.equals(str) || f14243p.equals(str) || f14244q.equals(str) || f14245r.equals(str) || f14246s.equals(str) || f14247t.equals(str) || f14248u.equals(str) || f14249v.equals(str) || f14251x.equals(str) || f14250w.equals(str) || f14252y.equals(str) || f14253z.equals(str) || f14112A.equals(str) || f14113B.equals(str) || f14114C.equals(str) || f14115D.equals(str) || f14116E.equals(str) || f14117F.equals(str) || f14118G.equals(str) || f14119H.equals(str) || f14120I.equals(str) || f14121J.equals(str) || f14122K.equals(str) || f14123L.equals(str) || f14124M.equals(str) || f14125N.equals(str) || f14126O.equals(str);
    }

    /* renamed from: a */
    private static int[] m23078a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$a */
    /* loaded from: classes.dex */
    private final class C2161a implements EbmlReaderOutput {
        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public int mo23074a(int i) {
            switch (i) {
                case MatroskaExtractor.f14180aq /* 131 */:
                case MatroskaExtractor.f14181ar /* 136 */:
                case MatroskaExtractor.f14175al /* 155 */:
                case MatroskaExtractor.f14143aF /* 159 */:
                case MatroskaExtractor.f14189az /* 176 */:
                case MatroskaExtractor.f14160aW /* 179 */:
                case MatroskaExtractor.f14138aA /* 186 */:
                case MatroskaExtractor.f14179ap /* 215 */:
                case MatroskaExtractor.f14171ah /* 231 */:
                case MatroskaExtractor.f14162aY /* 241 */:
                case MatroskaExtractor.f14176am /* 251 */:
                case MatroskaExtractor.f14151aN /* 16980 */:
                case MatroskaExtractor.f14134W /* 17029 */:
                case MatroskaExtractor.f14132U /* 17143 */:
                case MatroskaExtractor.f14154aQ /* 18401 */:
                case MatroskaExtractor.f14157aT /* 18408 */:
                case MatroskaExtractor.f14148aK /* 20529 */:
                case MatroskaExtractor.f14149aL /* 20530 */:
                case MatroskaExtractor.f14166ac /* 21420 */:
                case MatroskaExtractor.f14207bc /* 21432 */:
                case MatroskaExtractor.f14139aB /* 21680 */:
                case MatroskaExtractor.f14141aD /* 21682 */:
                case MatroskaExtractor.f14140aC /* 21690 */:
                case MatroskaExtractor.f14182as /* 21930 */:
                case MatroskaExtractor.f14209be /* 21945 */:
                case MatroskaExtractor.f14210bf /* 21946 */:
                case MatroskaExtractor.f14211bg /* 21947 */:
                case MatroskaExtractor.f14212bh /* 21948 */:
                case MatroskaExtractor.f14213bi /* 21949 */:
                case MatroskaExtractor.f14186aw /* 22186 */:
                case MatroskaExtractor.f14187ax /* 22203 */:
                case MatroskaExtractor.f14144aG /* 25188 */:
                case MatroskaExtractor.f14183at /* 2352003 */:
                case MatroskaExtractor.f14168ae /* 2807729 */:
                    return 2;
                case 134:
                case 17026:
                case MatroskaExtractor.f14163aZ /* 2274716 */:
                    return 3;
                case MatroskaExtractor.f14173aj /* 160 */:
                case MatroskaExtractor.f14178ao /* 174 */:
                case MatroskaExtractor.f14161aX /* 183 */:
                case MatroskaExtractor.f14159aV /* 187 */:
                case 224:
                case MatroskaExtractor.f14142aE /* 225 */:
                case MatroskaExtractor.f14156aS /* 18407 */:
                case MatroskaExtractor.f14164aa /* 19899 */:
                case MatroskaExtractor.f14150aM /* 20532 */:
                case MatroskaExtractor.f14153aP /* 20533 */:
                case MatroskaExtractor.f14208bd /* 21936 */:
                case MatroskaExtractor.f14214bj /* 21968 */:
                case MatroskaExtractor.f14147aJ /* 25152 */:
                case MatroskaExtractor.f14146aI /* 28032 */:
                case MatroskaExtractor.f14205ba /* 30320 */:
                case MatroskaExtractor.f14137Z /* 290298740 */:
                case 357149030:
                case MatroskaExtractor.f14177an /* 374648427 */:
                case MatroskaExtractor.f14135X /* 408125543 */:
                case MatroskaExtractor.f14131T /* 440786851 */:
                case MatroskaExtractor.f14158aU /* 475249515 */:
                case MatroskaExtractor.f14170ag /* 524531317 */:
                    return 1;
                case MatroskaExtractor.f14174ak /* 161 */:
                case MatroskaExtractor.f14172ai /* 163 */:
                case MatroskaExtractor.f14152aO /* 16981 */:
                case MatroskaExtractor.f14155aR /* 18402 */:
                case MatroskaExtractor.f14165ab /* 21419 */:
                case MatroskaExtractor.f14185av /* 25506 */:
                case MatroskaExtractor.f14206bb /* 30322 */:
                    return 4;
                case MatroskaExtractor.f14145aH /* 181 */:
                case MatroskaExtractor.f14169af /* 17545 */:
                case MatroskaExtractor.f14215bk /* 21969 */:
                case MatroskaExtractor.f14216bl /* 21970 */:
                case MatroskaExtractor.f14217bm /* 21971 */:
                case MatroskaExtractor.f14218bn /* 21972 */:
                case MatroskaExtractor.f14219bo /* 21973 */:
                case MatroskaExtractor.f14220bp /* 21974 */:
                case MatroskaExtractor.f14221bq /* 21975 */:
                case MatroskaExtractor.f14222br /* 21976 */:
                case MatroskaExtractor.f14223bs /* 21977 */:
                case MatroskaExtractor.f14224bt /* 21978 */:
                    return 5;
                default:
                    return 0;
            }
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: b */
        public boolean mo23068b(int i) {
            return i == 357149030 || i == MatroskaExtractor.f14170ag || i == MatroskaExtractor.f14158aU || i == MatroskaExtractor.f14177an;
        }

        private C2161a() {
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo23070a(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.m23091a(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: c */
        public void mo23067c(int i) throws ParserException {
            MatroskaExtractor.this.m23095a(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo23071a(int i, long j) throws ParserException {
            MatroskaExtractor.this.m23092a(i, j);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo23073a(int i, double d) throws ParserException {
            MatroskaExtractor.this.m23094a(i, d);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo23069a(int i, String str) throws ParserException {
            MatroskaExtractor.this.m23090a(i, str);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo23072a(int i, int i2, ExtractorInput fVar) throws IOException, InterruptedException {
            MatroskaExtractor.this.m23093a(i, i2, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$c */
    /* loaded from: classes.dex */
    public static final class C2163c {

        /* renamed from: a */
        private final byte[] f14353a = new byte[10];

        /* renamed from: b */
        private boolean f14354b;

        /* renamed from: c */
        private int f14355c;

        /* renamed from: d */
        private int f14356d;

        /* renamed from: e */
        private long f14357e;

        /* renamed from: f */
        private int f14358f;

        /* renamed from: a */
        public void m23058a() {
            this.f14354b = false;
        }

        /* renamed from: a */
        public void m23057a(ExtractorInput fVar, int i, int i2) throws IOException, InterruptedException {
            if (!this.f14354b) {
                fVar.mo23126c(this.f14353a, 0, 10);
                fVar.mo23139a();
                if (Ac3Util.m23624b(this.f14353a) != -1) {
                    this.f14354b = true;
                    this.f14355c = 0;
                } else {
                    return;
                }
            }
            if (this.f14355c == 0) {
                this.f14358f = i;
                this.f14356d = 0;
            }
            this.f14356d += i2;
        }

        /* renamed from: a */
        public void m23055a(C2162b bVar, long j) {
            if (this.f14354b) {
                int i = this.f14355c;
                this.f14355c = i + 1;
                if (i == 0) {
                    this.f14357e = j;
                }
                if (this.f14355c >= 16) {
                    bVar.f14324O.mo21387a(this.f14357e, this.f14358f, this.f14356d, 0, bVar.f14333g);
                    this.f14355c = 0;
                }
            }
        }

        /* renamed from: a */
        public void m23056a(C2162b bVar) {
            if (this.f14354b && this.f14355c > 0) {
                bVar.f14324O.mo21387a(this.f14357e, this.f14358f, this.f14356d, 0, bVar.f14333g);
                this.f14355c = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$b */
    /* loaded from: classes.dex */
    public static final class C2162b {

        /* renamed from: Q */
        private static final int f14306Q = 0;

        /* renamed from: R */
        private static final int f14307R = 50000;

        /* renamed from: S */
        private static final int f14308S = 1000;

        /* renamed from: T */
        private static final int f14309T = 200;

        /* renamed from: A */
        public float f14310A;

        /* renamed from: B */
        public float f14311B;

        /* renamed from: C */
        public float f14312C;

        /* renamed from: D */
        public float f14313D;

        /* renamed from: E */
        public float f14314E;

        /* renamed from: F */
        public float f14315F;

        /* renamed from: G */
        public int f14316G;

        /* renamed from: H */
        public int f14317H;

        /* renamed from: I */
        public int f14318I;

        /* renamed from: J */
        public long f14319J;

        /* renamed from: K */
        public long f14320K;
        @Nullable

        /* renamed from: L */
        public C2163c f14321L;

        /* renamed from: M */
        public boolean f14322M;

        /* renamed from: N */
        public boolean f14323N;

        /* renamed from: O */
        public TrackOutput f14324O;

        /* renamed from: P */
        public int f14325P;

        /* renamed from: U */
        private String f14326U;

        /* renamed from: a */
        public String f14327a;

        /* renamed from: b */
        public int f14328b;

        /* renamed from: c */
        public int f14329c;

        /* renamed from: d */
        public int f14330d;

        /* renamed from: e */
        public boolean f14331e;

        /* renamed from: f */
        public byte[] f14332f;

        /* renamed from: g */
        public TrackOutput.C2185a f14333g;

        /* renamed from: h */
        public byte[] f14334h;

        /* renamed from: i */
        public DrmInitData f14335i;

        /* renamed from: j */
        public int f14336j;

        /* renamed from: k */
        public int f14337k;

        /* renamed from: l */
        public int f14338l;

        /* renamed from: m */
        public int f14339m;

        /* renamed from: n */
        public int f14340n;

        /* renamed from: o */
        public byte[] f14341o;

        /* renamed from: p */
        public int f14342p;

        /* renamed from: q */
        public boolean f14343q;

        /* renamed from: r */
        public int f14344r;

        /* renamed from: s */
        public int f14345s;

        /* renamed from: t */
        public int f14346t;

        /* renamed from: u */
        public int f14347u;

        /* renamed from: v */
        public int f14348v;

        /* renamed from: w */
        public float f14349w;

        /* renamed from: x */
        public float f14350x;

        /* renamed from: y */
        public float f14351y;

        /* renamed from: z */
        public float f14352z;

        private C2162b() {
            this.f14336j = -1;
            this.f14337k = -1;
            this.f14338l = -1;
            this.f14339m = -1;
            this.f14340n = 0;
            this.f14341o = null;
            this.f14342p = -1;
            this.f14343q = false;
            this.f14344r = -1;
            this.f14345s = -1;
            this.f14346t = -1;
            this.f14347u = 1000;
            this.f14348v = 200;
            this.f14349w = -1.0f;
            this.f14350x = -1.0f;
            this.f14351y = -1.0f;
            this.f14352z = -1.0f;
            this.f14310A = -1.0f;
            this.f14311B = -1.0f;
            this.f14312C = -1.0f;
            this.f14313D = -1.0f;
            this.f14314E = -1.0f;
            this.f14315F = -1.0f;
            this.f14316G = 1;
            this.f14317H = -1;
            this.f14318I = 8000;
            this.f14319J = 0L;
            this.f14320K = 0L;
            this.f14323N = true;
            this.f14326U = "eng";
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        public void m23065a(ExtractorOutput gVar, int i) throws ParserException {
            char c;
            int i2;
            int i3;
            String str;
            List<byte[]> list;
            Format format;
            int i4;
            int i5;
            String str2 = this.f14327a;
            int i6 = 0;
            int i7 = 3;
            switch (str2.hashCode()) {
                case -2095576542:
                    if (str2.equals(MatroskaExtractor.f14245r)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -2095575984:
                    if (str2.equals(MatroskaExtractor.f14243p)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1985379776:
                    if (str2.equals(MatroskaExtractor.f14120I)) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case -1784763192:
                    if (str2.equals(MatroskaExtractor.f14115D)) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case -1730367663:
                    if (str2.equals(MatroskaExtractor.f14250w)) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641358:
                    if (str2.equals(MatroskaExtractor.f14253z)) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641357:
                    if (str2.equals(MatroskaExtractor.f14112A)) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case -1373388978:
                    if (str2.equals(MatroskaExtractor.f14248u)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -933872740:
                    if (str2.equals(MatroskaExtractor.f14126O)) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363189:
                    if (str2.equals(MatroskaExtractor.f14244q)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363109:
                    if (str2.equals(MatroskaExtractor.f14246s)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -425012669:
                    if (str2.equals(MatroskaExtractor.f14124M)) {
                        c = JSONLexer.f9192a;
                        break;
                    }
                    c = 65535;
                    break;
                case -356037306:
                    if (str2.equals(MatroskaExtractor.f14118G)) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 62923557:
                    if (str2.equals(MatroskaExtractor.f14252y)) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 62923603:
                    if (str2.equals(MatroskaExtractor.f14113B)) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 62927045:
                    if (str2.equals(MatroskaExtractor.f14116E)) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338133:
                    if (str2.equals(MatroskaExtractor.f14240m)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338134:
                    if (str2.equals(MatroskaExtractor.f14241n)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 99146302:
                    if (str2.equals(MatroskaExtractor.f14125N)) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 444813526:
                    if (str2.equals(MatroskaExtractor.f14249v)) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 542569478:
                    if (str2.equals(MatroskaExtractor.f14117F)) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 725957860:
                    if (str2.equals(MatroskaExtractor.f14121J)) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case 738597099:
                    if (str2.equals(MatroskaExtractor.f14123L)) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 855502857:
                    if (str2.equals(MatroskaExtractor.f14247t)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1422270023:
                    if (str2.equals(MatroskaExtractor.f14122K)) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 1809237540:
                    if (str2.equals(MatroskaExtractor.f14242o)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950749482:
                    if (str2.equals(MatroskaExtractor.f14114C)) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950789798:
                    if (str2.equals(MatroskaExtractor.f14119H)) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951062397:
                    if (str2.equals(MatroskaExtractor.f14251x)) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    str = MimeTypes.f18436j;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 1:
                    str = MimeTypes.f18437k;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 2:
                    str = MimeTypes.f18440n;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 3:
                case 4:
                case 5:
                    str = MimeTypes.f18438l;
                    byte[] bArr = this.f14334h;
                    list = bArr == null ? null : Collections.singletonList(bArr);
                    i3 = -1;
                    i2 = -1;
                    break;
                case 6:
                    str = MimeTypes.f18434h;
                    AvcConfig a = AvcConfig.m20097a(new ParsableByteArray(this.f14334h));
                    List<byte[]> list2 = a.f18537a;
                    this.f14325P = a.f18538b;
                    list = list2;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 7:
                    str = MimeTypes.f18435i;
                    HevcConfig a2 = HevcConfig.m20095a(new ParsableByteArray(this.f14334h));
                    List<byte[]> list3 = a2.f18542a;
                    this.f14325P = a2.f18543b;
                    list = list3;
                    i3 = -1;
                    i2 = -1;
                    break;
                case '\b':
                    Pair<String, List<byte[]>> a3 = m23063a(new ParsableByteArray(this.f14334h));
                    str = (String) a3.first;
                    list = (List) a3.second;
                    i3 = -1;
                    i2 = -1;
                    break;
                case '\t':
                    str = MimeTypes.f18442p;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case '\n':
                    str = MimeTypes.f18395G;
                    list = m23062a(this.f14334h);
                    i3 = 8192;
                    i2 = -1;
                    break;
                case 11:
                    str = MimeTypes.f18396H;
                    ArrayList arrayList = new ArrayList(3);
                    arrayList.add(this.f14334h);
                    arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.f14319J).array());
                    arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.f14320K).array());
                    list = arrayList;
                    i3 = MatroskaExtractor.f14128Q;
                    i2 = -1;
                    break;
                case '\f':
                    str = MimeTypes.f18444r;
                    list = Collections.singletonList(this.f14334h);
                    i3 = -1;
                    i2 = -1;
                    break;
                case '\r':
                    str = MimeTypes.f18448v;
                    list = null;
                    i3 = 4096;
                    i2 = -1;
                    break;
                case 14:
                    str = MimeTypes.f18446t;
                    list = null;
                    i3 = 4096;
                    i2 = -1;
                    break;
                case 15:
                    str = MimeTypes.f18452z;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 16:
                    str = MimeTypes.f18389A;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 17:
                    str = MimeTypes.f18391C;
                    this.f14321L = new C2163c();
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 18:
                case 19:
                    str = MimeTypes.f18392D;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 20:
                    str = MimeTypes.f18393E;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 21:
                    str = MimeTypes.f18399K;
                    list = Collections.singletonList(this.f14334h);
                    i3 = -1;
                    i2 = -1;
                    break;
                case 22:
                    str = MimeTypes.f18449w;
                    if (!m23060b(new ParsableByteArray(this.f14334h))) {
                        Log.w(MatroskaExtractor.f14233f, "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.f18402N);
                        str = MimeTypes.f18402N;
                        list = null;
                        i3 = -1;
                        i2 = -1;
                        break;
                    } else {
                        int b = C2493ab.m20350b(this.f14317H);
                        if (b != 0) {
                            i2 = b;
                            list = null;
                            i3 = -1;
                            break;
                        } else {
                            Log.w(MatroskaExtractor.f14233f, "Unsupported PCM bit depth: " + this.f14317H + ". Setting mimeType to " + MimeTypes.f18402N);
                            str = MimeTypes.f18402N;
                            list = null;
                            i3 = -1;
                            i2 = -1;
                            break;
                        }
                    }
                case 23:
                    str = MimeTypes.f18449w;
                    int b2 = C2493ab.m20350b(this.f14317H);
                    if (b2 != 0) {
                        i2 = b2;
                        list = null;
                        i3 = -1;
                        break;
                    } else {
                        Log.w(MatroskaExtractor.f14233f, "Unsupported PCM bit depth: " + this.f14317H + ". Setting mimeType to " + MimeTypes.f18402N);
                        str = MimeTypes.f18402N;
                        list = null;
                        i3 = -1;
                        i2 = -1;
                        break;
                    }
                case 24:
                    str = MimeTypes.f18413Y;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 25:
                    str = MimeTypes.f18404P;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 26:
                    str = MimeTypes.f18420ae;
                    list = Collections.singletonList(this.f14334h);
                    i3 = -1;
                    i2 = -1;
                    break;
                case 27:
                    str = MimeTypes.f18421af;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 28:
                    str = MimeTypes.f18425aj;
                    byte[] bArr2 = this.f14334h;
                    list = Collections.singletonList(new byte[]{bArr2[0], bArr2[1], bArr2[2], bArr2[3]});
                    i3 = -1;
                    i2 = -1;
                    break;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
            int i8 = (this.f14323N ? 1 : 0) | 0;
            if (this.f14322M) {
                i6 = 2;
            }
            int i9 = i8 | i6;
            if (MimeTypes.m20248a(str)) {
                format = Format.m23782a(Integer.toString(i), str, (String) null, -1, i3, this.f14316G, this.f14318I, i2, list, this.f14335i, i9, this.f14326U);
                i7 = 1;
            } else if (MimeTypes.m20246b(str)) {
                if (this.f14340n == 0) {
                    int i10 = this.f14338l;
                    if (i10 == -1) {
                        i10 = this.f14336j;
                    }
                    this.f14338l = i10;
                    int i11 = this.f14339m;
                    if (i11 == -1) {
                        i11 = this.f14337k;
                    }
                    this.f14339m = i11;
                }
                format = Format.m23785a(Integer.toString(i), str, (String) null, -1, i3, this.f14336j, this.f14337k, -1.0f, list, -1, (this.f14338l == -1 || (i5 = this.f14339m) == -1) ? -1.0f : (this.f14337k * i4) / (this.f14336j * i5), this.f14341o, this.f14342p, this.f14343q ? new ColorInfo(this.f14344r, this.f14346t, this.f14345s, m23059c()) : null, this.f14335i);
                i7 = 2;
            } else if (MimeTypes.f18413Y.equals(str)) {
                format = Format.m23788a(Integer.toString(i), str, i9, this.f14326U, this.f14335i);
            } else if (MimeTypes.f18404P.equals(str)) {
                ArrayList arrayList2 = new ArrayList(2);
                arrayList2.add(MatroskaExtractor.f14195bF);
                arrayList2.add(this.f14334h);
                format = Format.m23778a(Integer.toString(i), str, (String) null, -1, i9, this.f14326U, -1, this.f14335i, Long.MAX_VALUE, arrayList2);
            } else if (MimeTypes.f18420ae.equals(str) || MimeTypes.f18421af.equals(str) || MimeTypes.f18425aj.equals(str)) {
                format = Format.m23776a(Integer.toString(i), str, (String) null, -1, i9, list, this.f14326U, this.f14335i);
            } else {
                throw new ParserException("Unexpected MIME type.");
            }
            this.f14324O = gVar.mo21615a(this.f14328b, i7);
            this.f14324O.mo21383a(format);
        }

        /* renamed from: a */
        public void m23066a() {
            C2163c cVar = this.f14321L;
            if (cVar != null) {
                cVar.m23056a(this);
            }
        }

        /* renamed from: b */
        public void m23061b() {
            C2163c cVar = this.f14321L;
            if (cVar != null) {
                cVar.m23058a();
            }
        }

        /* renamed from: c */
        private byte[] m23059c() {
            if (this.f14349w == -1.0f || this.f14350x == -1.0f || this.f14351y == -1.0f || this.f14352z == -1.0f || this.f14310A == -1.0f || this.f14311B == -1.0f || this.f14312C == -1.0f || this.f14313D == -1.0f || this.f14314E == -1.0f || this.f14315F == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((this.f14349w * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14350x * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14351y * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14352z * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14310A * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14311B * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14312C * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14313D * 50000.0f) + 0.5f));
            wrap.putShort((short) (this.f14314E + 0.5f));
            wrap.putShort((short) (this.f14315F + 0.5f));
            wrap.putShort((short) this.f14347u);
            wrap.putShort((short) this.f14348v);
            return bArr;
        }

        /* renamed from: a */
        private static Pair<String, List<byte[]>> m23063a(ParsableByteArray qVar) throws ParserException {
            try {
                qVar.m20188d(16);
                long r = qVar.m20172r();
                if (r == 1482049860) {
                    return new Pair<>(MimeTypes.f18433g, null);
                }
                if (r == 826496599) {
                    byte[] bArr = qVar.f18482a;
                    for (int d = qVar.m20189d() + 20; d < bArr.length - 4; d++) {
                        if (bArr[d] == 0 && bArr[d + 1] == 0 && bArr[d + 2] == 1 && bArr[d + 3] == 15) {
                            return new Pair<>(MimeTypes.f18441o, Collections.singletonList(Arrays.copyOfRange(bArr, d, bArr.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                Log.w(MatroskaExtractor.f14233f, "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(MimeTypes.f18442p, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        /* renamed from: a */
        private static List<byte[]> m23062a(byte[] bArr) throws ParserException {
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
        private static boolean m23060b(ParsableByteArray qVar) throws ParserException {
            try {
                int j = qVar.m20180j();
                if (j == 1) {
                    return true;
                }
                if (j != MatroskaExtractor.f14202bM) {
                    return false;
                }
                qVar.m20190c(24);
                if (qVar.m20169u() == MatroskaExtractor.f14204bO.getMostSignificantBits()) {
                    if (qVar.m20169u() == MatroskaExtractor.f14204bO.getLeastSignificantBits()) {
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
