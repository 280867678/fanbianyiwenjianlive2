package com.google.android.exoplayer2.extractor.mkv;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.parser.JSONLexer;
import com.blankj.utilcode.constant.CacheConstants;
import com.google.android.exoplayer2.C2423C;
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
import com.google.android.exoplayer2.util.C2855ab;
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
    private static final String f16138A = "A_MPEG/L3";

    /* renamed from: B */
    private static final String f16139B = "A_AC3";

    /* renamed from: C */
    private static final String f16140C = "A_EAC3";

    /* renamed from: D */
    private static final String f16141D = "A_TRUEHD";

    /* renamed from: E */
    private static final String f16142E = "A_DTS";

    /* renamed from: F */
    private static final String f16143F = "A_DTS/EXPRESS";

    /* renamed from: G */
    private static final String f16144G = "A_DTS/LOSSLESS";

    /* renamed from: H */
    private static final String f16145H = "A_FLAC";

    /* renamed from: I */
    private static final String f16146I = "A_MS/ACM";

    /* renamed from: J */
    private static final String f16147J = "A_PCM/INT/LIT";

    /* renamed from: K */
    private static final String f16148K = "S_TEXT/UTF8";

    /* renamed from: L */
    private static final String f16149L = "S_TEXT/ASS";

    /* renamed from: M */
    private static final String f16150M = "S_VOBSUB";

    /* renamed from: N */
    private static final String f16151N = "S_HDMV/PGS";

    /* renamed from: O */
    private static final String f16152O = "S_DVBSUB";

    /* renamed from: P */
    private static final int f16153P = 8192;

    /* renamed from: Q */
    private static final int f16154Q = 5760;

    /* renamed from: R */
    private static final int f16155R = 8;

    /* renamed from: S */
    private static final int f16156S = 2;

    /* renamed from: T */
    private static final int f16157T = 440786851;

    /* renamed from: U */
    private static final int f16158U = 17143;

    /* renamed from: V */
    private static final int f16159V = 17026;

    /* renamed from: W */
    private static final int f16160W = 17029;

    /* renamed from: X */
    private static final int f16161X = 408125543;

    /* renamed from: Y */
    private static final int f16162Y = 357149030;

    /* renamed from: Z */
    private static final int f16163Z = 290298740;

    /* renamed from: aA */
    private static final int f16164aA = 186;

    /* renamed from: aB */
    private static final int f16165aB = 21680;

    /* renamed from: aC */
    private static final int f16166aC = 21690;

    /* renamed from: aD */
    private static final int f16167aD = 21682;

    /* renamed from: aE */
    private static final int f16168aE = 225;

    /* renamed from: aF */
    private static final int f16169aF = 159;

    /* renamed from: aG */
    private static final int f16170aG = 25188;

    /* renamed from: aH */
    private static final int f16171aH = 181;

    /* renamed from: aI */
    private static final int f16172aI = 28032;

    /* renamed from: aJ */
    private static final int f16173aJ = 25152;

    /* renamed from: aK */
    private static final int f16174aK = 20529;

    /* renamed from: aL */
    private static final int f16175aL = 20530;

    /* renamed from: aM */
    private static final int f16176aM = 20532;

    /* renamed from: aN */
    private static final int f16177aN = 16980;

    /* renamed from: aO */
    private static final int f16178aO = 16981;

    /* renamed from: aP */
    private static final int f16179aP = 20533;

    /* renamed from: aQ */
    private static final int f16180aQ = 18401;

    /* renamed from: aR */
    private static final int f16181aR = 18402;

    /* renamed from: aS */
    private static final int f16182aS = 18407;

    /* renamed from: aT */
    private static final int f16183aT = 18408;

    /* renamed from: aU */
    private static final int f16184aU = 475249515;

    /* renamed from: aV */
    private static final int f16185aV = 187;

    /* renamed from: aW */
    private static final int f16186aW = 179;

    /* renamed from: aX */
    private static final int f16187aX = 183;

    /* renamed from: aY */
    private static final int f16188aY = 241;

    /* renamed from: aZ */
    private static final int f16189aZ = 2274716;

    /* renamed from: aa */
    private static final int f16190aa = 19899;

    /* renamed from: ab */
    private static final int f16191ab = 21419;

    /* renamed from: ac */
    private static final int f16192ac = 21420;

    /* renamed from: ad */
    private static final int f16193ad = 357149030;

    /* renamed from: ae */
    private static final int f16194ae = 2807729;

    /* renamed from: af */
    private static final int f16195af = 17545;

    /* renamed from: ag */
    private static final int f16196ag = 524531317;

    /* renamed from: ah */
    private static final int f16197ah = 231;

    /* renamed from: ai */
    private static final int f16198ai = 163;

    /* renamed from: aj */
    private static final int f16199aj = 160;

    /* renamed from: ak */
    private static final int f16200ak = 161;

    /* renamed from: al */
    private static final int f16201al = 155;

    /* renamed from: am */
    private static final int f16202am = 251;

    /* renamed from: an */
    private static final int f16203an = 374648427;

    /* renamed from: ao */
    private static final int f16204ao = 174;

    /* renamed from: ap */
    private static final int f16205ap = 215;

    /* renamed from: aq */
    private static final int f16206aq = 131;

    /* renamed from: ar */
    private static final int f16207ar = 136;

    /* renamed from: as */
    private static final int f16208as = 21930;

    /* renamed from: at */
    private static final int f16209at = 2352003;

    /* renamed from: au */
    private static final int f16210au = 134;

    /* renamed from: av */
    private static final int f16211av = 25506;

    /* renamed from: aw */
    private static final int f16212aw = 22186;

    /* renamed from: ax */
    private static final int f16213ax = 22203;

    /* renamed from: ay */
    private static final int f16214ay = 224;

    /* renamed from: az */
    private static final int f16215az = 176;

    /* renamed from: bB */
    private static final int f16217bB = 19;

    /* renamed from: bD */
    private static final long f16219bD = 1000;

    /* renamed from: bE */
    private static final String f16220bE = "%02d:%02d:%02d,%03d";

    /* renamed from: bH */
    private static final int f16223bH = 21;

    /* renamed from: bI */
    private static final long f16224bI = 10000;

    /* renamed from: bK */
    private static final String f16226bK = "%01d:%02d:%02d:%02d";

    /* renamed from: bL */
    private static final int f16227bL = 18;

    /* renamed from: bM */
    private static final int f16228bM = 65534;

    /* renamed from: bN */
    private static final int f16229bN = 1;

    /* renamed from: ba */
    private static final int f16231ba = 30320;

    /* renamed from: bb */
    private static final int f16232bb = 30322;

    /* renamed from: bc */
    private static final int f16233bc = 21432;

    /* renamed from: bd */
    private static final int f16234bd = 21936;

    /* renamed from: be */
    private static final int f16235be = 21945;

    /* renamed from: bf */
    private static final int f16236bf = 21946;

    /* renamed from: bg */
    private static final int f16237bg = 21947;

    /* renamed from: bh */
    private static final int f16238bh = 21948;

    /* renamed from: bi */
    private static final int f16239bi = 21949;

    /* renamed from: bj */
    private static final int f16240bj = 21968;

    /* renamed from: bk */
    private static final int f16241bk = 21969;

    /* renamed from: bl */
    private static final int f16242bl = 21970;

    /* renamed from: bm */
    private static final int f16243bm = 21971;

    /* renamed from: bn */
    private static final int f16244bn = 21972;

    /* renamed from: bo */
    private static final int f16245bo = 21973;

    /* renamed from: bp */
    private static final int f16246bp = 21974;

    /* renamed from: bq */
    private static final int f16247bq = 21975;

    /* renamed from: br */
    private static final int f16248br = 21976;

    /* renamed from: bs */
    private static final int f16249bs = 21977;

    /* renamed from: bt */
    private static final int f16250bt = 21978;

    /* renamed from: bu */
    private static final int f16251bu = 0;

    /* renamed from: bv */
    private static final int f16252bv = 1;

    /* renamed from: bw */
    private static final int f16253bw = 2;

    /* renamed from: bx */
    private static final int f16254bx = 3;

    /* renamed from: by */
    private static final int f16255by = 826496599;

    /* renamed from: bz */
    private static final int f16256bz = 1482049860;

    /* renamed from: e */
    public static final int f16258e = 1;

    /* renamed from: f */
    private static final String f16259f = "MatroskaExtractor";

    /* renamed from: g */
    private static final int f16260g = -1;

    /* renamed from: h */
    private static final int f16261h = 0;

    /* renamed from: i */
    private static final int f16262i = 1;

    /* renamed from: j */
    private static final int f16263j = 2;

    /* renamed from: k */
    private static final String f16264k = "matroska";

    /* renamed from: l */
    private static final String f16265l = "webm";

    /* renamed from: m */
    private static final String f16266m = "V_VP8";

    /* renamed from: n */
    private static final String f16267n = "V_VP9";

    /* renamed from: o */
    private static final String f16268o = "V_MPEG2";

    /* renamed from: p */
    private static final String f16269p = "V_MPEG4/ISO/SP";

    /* renamed from: q */
    private static final String f16270q = "V_MPEG4/ISO/ASP";

    /* renamed from: r */
    private static final String f16271r = "V_MPEG4/ISO/AP";

    /* renamed from: s */
    private static final String f16272s = "V_MPEG4/ISO/AVC";

    /* renamed from: t */
    private static final String f16273t = "V_MPEGH/ISO/HEVC";

    /* renamed from: u */
    private static final String f16274u = "V_MS/VFW/FOURCC";

    /* renamed from: v */
    private static final String f16275v = "V_THEORA";

    /* renamed from: w */
    private static final String f16276w = "A_VORBIS";

    /* renamed from: x */
    private static final String f16277x = "A_OPUS";

    /* renamed from: y */
    private static final String f16278y = "A_AAC";

    /* renamed from: z */
    private static final String f16279z = "A_MPEG/L2";

    /* renamed from: bP */
    private final EbmlReader f16280bP;

    /* renamed from: bQ */
    private final VarintReader f16281bQ;

    /* renamed from: bR */
    private final SparseArray<C2524b> f16282bR;

    /* renamed from: bS */
    private final boolean f16283bS;

    /* renamed from: bT */
    private final ParsableByteArray f16284bT;

    /* renamed from: bU */
    private final ParsableByteArray f16285bU;

    /* renamed from: bV */
    private final ParsableByteArray f16286bV;

    /* renamed from: bW */
    private final ParsableByteArray f16287bW;

    /* renamed from: bX */
    private final ParsableByteArray f16288bX;

    /* renamed from: bY */
    private final ParsableByteArray f16289bY;

    /* renamed from: bZ */
    private final ParsableByteArray f16290bZ;

    /* renamed from: cA */
    private int f16291cA;

    /* renamed from: cB */
    private int f16292cB;

    /* renamed from: cC */
    private int f16293cC;

    /* renamed from: cD */
    private boolean f16294cD;

    /* renamed from: cE */
    private boolean f16295cE;

    /* renamed from: cF */
    private boolean f16296cF;

    /* renamed from: cG */
    private boolean f16297cG;

    /* renamed from: cH */
    private byte f16298cH;

    /* renamed from: cI */
    private int f16299cI;

    /* renamed from: cJ */
    private int f16300cJ;

    /* renamed from: cK */
    private int f16301cK;

    /* renamed from: cL */
    private boolean f16302cL;

    /* renamed from: cM */
    private boolean f16303cM;

    /* renamed from: cN */
    private ExtractorOutput f16304cN;

    /* renamed from: ca */
    private final ParsableByteArray f16305ca;

    /* renamed from: cb */
    private final ParsableByteArray f16306cb;

    /* renamed from: cc */
    private ByteBuffer f16307cc;

    /* renamed from: cd */
    private long f16308cd;

    /* renamed from: ce */
    private long f16309ce;

    /* renamed from: cf */
    private long f16310cf;

    /* renamed from: cg */
    private long f16311cg;

    /* renamed from: ch */
    private long f16312ch;

    /* renamed from: ci */
    private C2524b f16313ci;

    /* renamed from: cj */
    private boolean f16314cj;

    /* renamed from: ck */
    private int f16315ck;

    /* renamed from: cl */
    private long f16316cl;

    /* renamed from: cm */
    private boolean f16317cm;

    /* renamed from: cn */
    private long f16318cn;

    /* renamed from: co */
    private long f16319co;

    /* renamed from: cp */
    private long f16320cp;

    /* renamed from: cq */
    private LongArray f16321cq;

    /* renamed from: cr */
    private LongArray f16322cr;

    /* renamed from: cs */
    private boolean f16323cs;

    /* renamed from: ct */
    private int f16324ct;

    /* renamed from: cu */
    private long f16325cu;

    /* renamed from: cv */
    private long f16326cv;

    /* renamed from: cw */
    private int f16327cw;

    /* renamed from: cx */
    private int f16328cx;

    /* renamed from: cy */
    private int[] f16329cy;

    /* renamed from: cz */
    private int f16330cz;

    /* renamed from: d */
    public static final ExtractorsFactory f16257d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new MatroskaExtractor()};
        }
    };

    /* renamed from: bA */
    private static final byte[] f16216bA = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: bC */
    private static final byte[] f16218bC = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    /* renamed from: bF */
    private static final byte[] f16221bF = C2855ab.m22918c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: bG */
    private static final byte[] f16222bG = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: bJ */
    private static final byte[] f16225bJ = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    /* renamed from: bO */
    private static final UUID f16230bO = new UUID(72057594037932032L, -9223371306706625679L);

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    public MatroskaExtractor() {
        this(0);
    }

    public MatroskaExtractor(int i) {
        this(new DefaultEbmlReader(), i);
    }

    MatroskaExtractor(EbmlReader bVar, int i) {
        this.f16309ce = -1L;
        this.f16310cf = C2423C.f15137b;
        this.f16311cg = C2423C.f15137b;
        this.f16312ch = C2423C.f15137b;
        this.f16318cn = -1L;
        this.f16319co = -1L;
        this.f16320cp = C2423C.f15137b;
        this.f16280bP = bVar;
        this.f16280bP.mo25631a(new C2523a());
        this.f16283bS = (i & 1) != 0 ? false : true;
        this.f16281bQ = new VarintReader();
        this.f16282bR = new SparseArray<>();
        this.f16286bV = new ParsableByteArray(4);
        this.f16287bW = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.f16288bX = new ParsableByteArray(4);
        this.f16284bT = new ParsableByteArray(NalUnitUtil.f20482a);
        this.f16285bU = new ParsableByteArray(4);
        this.f16289bY = new ParsableByteArray();
        this.f16290bZ = new ParsableByteArray();
        this.f16305ca = new ParsableByteArray(8);
        this.f16306cb = new ParsableByteArray();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        return new Sniffer().m25630a(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f16304cN = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f16320cp = C2423C.f15137b;
        this.f16324ct = 0;
        this.f16280bP.mo25633a();
        this.f16281bQ.m25628a();
        m25661d();
        for (int i = 0; i < this.f16282bR.size(); i++) {
            this.f16282bR.valueAt(i).m25646b();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        this.f16302cL = false;
        boolean z = true;
        while (z && !this.f16302cL) {
            z = this.f16280bP.mo25632a(fVar);
            if (z && m25668a(lVar, fVar.mo25713c())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.f16282bR.size(); i++) {
            this.f16282bR.valueAt(i).m25651a();
        }
        return -1;
    }

    /* renamed from: a */
    void m25676a(int i, long j, long j2) throws ParserException {
        if (i == f16199aj) {
            this.f16303cM = false;
        } else if (i == f16204ao) {
            this.f16313ci = new C2524b();
        } else if (i == f16185aV) {
            this.f16323cs = false;
        } else if (i == f16190aa) {
            this.f16315ck = -1;
            this.f16316cl = -1L;
        } else if (i == f16179aP) {
            this.f16313ci.f16357e = true;
        } else if (i == f16240bj) {
            this.f16313ci.f16369q = true;
        } else if (i == f16173aJ) {
        } else {
            if (i == f16161X) {
                long j3 = this.f16309ce;
                if (j3 == -1 || j3 == j) {
                    this.f16309ce = j;
                    this.f16308cd = j2;
                    return;
                }
                throw new ParserException("Multiple Segment elements not supported");
            } else if (i == f16184aU) {
                this.f16321cq = new LongArray();
                this.f16322cr = new LongArray();
            } else if (i != f16196ag || this.f16314cj) {
            } else {
                if (!this.f16283bS || this.f16318cn == -1) {
                    this.f16304cN.mo24197a(new SeekMap.C2521b(this.f16312ch));
                    this.f16314cj = true;
                    return;
                }
                this.f16317cm = true;
            }
        }
    }

    /* renamed from: a */
    void m25680a(int i) throws ParserException {
        if (i != f16199aj) {
            if (i == f16204ao) {
                if (m25665a(this.f16313ci.f16353a)) {
                    C2524b bVar = this.f16313ci;
                    bVar.m25650a(this.f16304cN, bVar.f16354b);
                    this.f16282bR.put(this.f16313ci.f16354b, this.f16313ci);
                }
                this.f16313ci = null;
            } else if (i == f16190aa) {
                int i2 = this.f16315ck;
                if (i2 != -1) {
                    long j = this.f16316cl;
                    if (j != -1) {
                        if (i2 == f16184aU) {
                            this.f16318cn = j;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i != f16173aJ) {
                if (i != f16172aI) {
                    if (i == 357149030) {
                        if (this.f16310cf == C2423C.f15137b) {
                            this.f16310cf = 1000000L;
                        }
                        long j2 = this.f16311cg;
                        if (j2 != C2423C.f15137b) {
                            this.f16312ch = m25674a(j2);
                        }
                    } else if (i != f16203an) {
                        if (i == f16184aU && !this.f16314cj) {
                            this.f16304cN.mo24197a(m25660e());
                            this.f16314cj = true;
                        }
                    } else if (this.f16282bR.size() != 0) {
                        this.f16304cN.mo24202a();
                    } else {
                        throw new ParserException("No valid tracks were found");
                    }
                } else if (this.f16313ci.f16357e && this.f16313ci.f16358f != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
            } else if (!this.f16313ci.f16357e) {
            } else {
                if (this.f16313ci.f16359g != null) {
                    this.f16313ci.f16361i = new DrmInitData(new DrmInitData.SchemeData(C2423C.f15150bh, MimeTypes.f20458f, this.f16313ci.f16359g.f16780b));
                    return;
                }
                throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
            }
        } else if (this.f16324ct == 2) {
            if (!this.f16303cM) {
                this.f16292cB |= 1;
            }
            m25667a(this.f16282bR.get(this.f16330cz), this.f16325cu);
            this.f16324ct = 0;
        }
    }

    /* renamed from: a */
    void m25677a(int i, long j) throws ParserException {
        boolean z = false;
        switch (i) {
            case f16206aq /* 131 */:
                this.f16313ci.f16355c = (int) j;
                return;
            case f16207ar /* 136 */:
                C2524b bVar = this.f16313ci;
                if (j == 1) {
                    z = true;
                }
                bVar.f16349N = z;
                return;
            case f16201al /* 155 */:
                this.f16326cv = m25674a(j);
                return;
            case f16169aF /* 159 */:
                this.f16313ci.f16342G = (int) j;
                return;
            case f16215az /* 176 */:
                this.f16313ci.f16362j = (int) j;
                return;
            case f16186aW /* 179 */:
                this.f16321cq.m22836a(m25674a(j));
                return;
            case f16164aA /* 186 */:
                this.f16313ci.f16363k = (int) j;
                return;
            case f16205ap /* 215 */:
                this.f16313ci.f16354b = (int) j;
                return;
            case f16197ah /* 231 */:
                this.f16320cp = m25674a(j);
                return;
            case f16188aY /* 241 */:
                if (!this.f16323cs) {
                    this.f16322cr.m22836a(j);
                    this.f16323cs = true;
                    return;
                }
                return;
            case f16202am /* 251 */:
                this.f16303cM = true;
                return;
            case f16177aN /* 16980 */:
                if (j != 3) {
                    throw new ParserException("ContentCompAlgo " + j + " not supported");
                }
                return;
            case f16160W /* 17029 */:
                if (j < 1 || j > 2) {
                    throw new ParserException("DocTypeReadVersion " + j + " not supported");
                }
                return;
            case f16158U /* 17143 */:
                if (j != 1) {
                    throw new ParserException("EBMLReadVersion " + j + " not supported");
                }
                return;
            case f16180aQ /* 18401 */:
                if (j != 5) {
                    throw new ParserException("ContentEncAlgo " + j + " not supported");
                }
                return;
            case f16183aT /* 18408 */:
                if (j != 1) {
                    throw new ParserException("AESSettingsCipherMode " + j + " not supported");
                }
                return;
            case f16174aK /* 20529 */:
                if (j != 0) {
                    throw new ParserException("ContentEncodingOrder " + j + " not supported");
                }
                return;
            case f16175aL /* 20530 */:
                if (j != 1) {
                    throw new ParserException("ContentEncodingScope " + j + " not supported");
                }
                return;
            case f16192ac /* 21420 */:
                this.f16316cl = j + this.f16309ce;
                return;
            case f16233bc /* 21432 */:
                int i2 = (int) j;
                if (i2 == 3) {
                    this.f16313ci.f16368p = 1;
                    return;
                } else if (i2 != 15) {
                    switch (i2) {
                        case 0:
                            this.f16313ci.f16368p = 0;
                            return;
                        case 1:
                            this.f16313ci.f16368p = 2;
                            return;
                        default:
                            return;
                    }
                } else {
                    this.f16313ci.f16368p = 3;
                    return;
                }
            case f16165aB /* 21680 */:
                this.f16313ci.f16364l = (int) j;
                return;
            case f16167aD /* 21682 */:
                this.f16313ci.f16366n = (int) j;
                return;
            case f16166aC /* 21690 */:
                this.f16313ci.f16365m = (int) j;
                return;
            case f16208as /* 21930 */:
                C2524b bVar2 = this.f16313ci;
                if (j == 1) {
                    z = true;
                }
                bVar2.f16348M = z;
                return;
            case f16235be /* 21945 */:
                switch ((int) j) {
                    case 1:
                        this.f16313ci.f16372t = 2;
                        return;
                    case 2:
                        this.f16313ci.f16372t = 1;
                        return;
                    default:
                        return;
                }
            case f16236bf /* 21946 */:
                int i3 = (int) j;
                if (i3 != 1) {
                    if (i3 == 16) {
                        this.f16313ci.f16371s = 6;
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
                        this.f16313ci.f16371s = 7;
                        return;
                    }
                }
                this.f16313ci.f16371s = 3;
                return;
            case f16237bg /* 21947 */:
                C2524b bVar3 = this.f16313ci;
                bVar3.f16369q = true;
                int i4 = (int) j;
                if (i4 == 1) {
                    bVar3.f16370r = 1;
                    return;
                } else if (i4 != 9) {
                    switch (i4) {
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            bVar3.f16370r = 2;
                            return;
                        default:
                            return;
                    }
                } else {
                    bVar3.f16370r = 6;
                    return;
                }
            case f16238bh /* 21948 */:
                this.f16313ci.f16373u = (int) j;
                return;
            case f16239bi /* 21949 */:
                this.f16313ci.f16374v = (int) j;
                return;
            case f16212aw /* 22186 */:
                this.f16313ci.f16345J = j;
                return;
            case f16213ax /* 22203 */:
                this.f16313ci.f16346K = j;
                return;
            case f16170aG /* 25188 */:
                this.f16313ci.f16343H = (int) j;
                return;
            case f16209at /* 2352003 */:
                this.f16313ci.f16356d = (int) j;
                return;
            case f16194ae /* 2807729 */:
                this.f16310cf = j;
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    void m25679a(int i, double d) {
        if (i == f16171aH) {
            this.f16313ci.f16344I = (int) d;
        } else if (i != f16195af) {
            switch (i) {
                case f16241bk /* 21969 */:
                    this.f16313ci.f16375w = (float) d;
                    return;
                case f16242bl /* 21970 */:
                    this.f16313ci.f16376x = (float) d;
                    return;
                case f16243bm /* 21971 */:
                    this.f16313ci.f16377y = (float) d;
                    return;
                case f16244bn /* 21972 */:
                    this.f16313ci.f16378z = (float) d;
                    return;
                case f16245bo /* 21973 */:
                    this.f16313ci.f16336A = (float) d;
                    return;
                case f16246bp /* 21974 */:
                    this.f16313ci.f16337B = (float) d;
                    return;
                case f16247bq /* 21975 */:
                    this.f16313ci.f16338C = (float) d;
                    return;
                case f16248br /* 21976 */:
                    this.f16313ci.f16339D = (float) d;
                    return;
                case f16249bs /* 21977 */:
                    this.f16313ci.f16340E = (float) d;
                    return;
                case f16250bt /* 21978 */:
                    this.f16313ci.f16341F = (float) d;
                    return;
                default:
                    return;
            }
        } else {
            this.f16311cg = (long) d;
        }
    }

    /* renamed from: a */
    void m25675a(int i, String str) throws ParserException {
        if (i == 134) {
            this.f16313ci.f16353a = str;
        } else if (i != 17026) {
            if (i == f16189aZ) {
                this.f16313ci.f16352U = str;
            }
        } else if (!f16265l.equals(str) && !f16264k.equals(str)) {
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
    void m25678a(int r20, int r21, com.google.android.exoplayer2.extractor.ExtractorInput r22) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.m25678a(int, int, com.google.android.exoplayer2.extractor.f):void");
    }

    /* renamed from: a */
    private void m25667a(C2524b bVar, long j) {
        if (bVar.f16347L != null) {
            bVar.f16347L.m25640a(bVar, j);
        } else {
            if (f16148K.equals(bVar.f16353a)) {
                m25666a(bVar, f16220bE, 19, 1000L, f16218bC);
            } else if (f16149L.equals(bVar.f16353a)) {
                m25666a(bVar, f16226bK, 21, 10000L, f16225bJ);
            }
            bVar.f16350O.mo23972a(j, this.f16292cB, this.f16301cK, 0, bVar.f16359g);
        }
        this.f16302cL = true;
        m25661d();
    }

    /* renamed from: d */
    private void m25661d() {
        this.f16293cC = 0;
        this.f16301cK = 0;
        this.f16300cJ = 0;
        this.f16294cD = false;
        this.f16295cE = false;
        this.f16297cG = false;
        this.f16299cI = 0;
        this.f16298cH = (byte) 0;
        this.f16296cF = false;
        this.f16289bY.m22785a();
    }

    /* renamed from: a */
    private void m25673a(ExtractorInput fVar, int i) throws IOException, InterruptedException {
        if (this.f16286bV.m22776c() < i) {
            if (this.f16286bV.m22772e() < i) {
                ParsableByteArray qVar = this.f16286bV;
                qVar.m22780a(Arrays.copyOf(qVar.f20508a, Math.max(this.f16286bV.f20508a.length * 2, i)), this.f16286bV.m22776c());
            }
            fVar.mo25715b(this.f16286bV.f20508a, this.f16286bV.m22776c(), i - this.f16286bV.m22776c());
            this.f16286bV.m22777b(i);
        }
    }

    /* renamed from: a */
    private void m25672a(ExtractorInput fVar, C2524b bVar, int i) throws IOException, InterruptedException {
        int i2;
        if (f16148K.equals(bVar.f16353a)) {
            m25670a(fVar, f16216bA, i);
        } else if (f16149L.equals(bVar.f16353a)) {
            m25670a(fVar, f16222bG, i);
        } else {
            TrackOutput oVar = bVar.f16350O;
            boolean z = true;
            if (!this.f16294cD) {
                if (bVar.f16357e) {
                    this.f16292cB &= -1073741825;
                    int i3 = 128;
                    if (!this.f16295cE) {
                        fVar.mo25715b(this.f16286bV.f20508a, 0, 1);
                        this.f16293cC++;
                        if ((this.f16286bV.f20508a[0] & ByteCompanionObject.MIN_VALUE) != 128) {
                            this.f16298cH = this.f16286bV.f20508a[0];
                            this.f16295cE = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    if ((this.f16298cH & 1) == 1) {
                        boolean z2 = (this.f16298cH & 2) == 2;
                        this.f16292cB |= 1073741824;
                        if (!this.f16296cF) {
                            fVar.mo25715b(this.f16305ca.f20508a, 0, 8);
                            this.f16293cC += 8;
                            this.f16296cF = true;
                            byte[] bArr = this.f16286bV.f20508a;
                            if (!z2) {
                                i3 = 0;
                            }
                            bArr[0] = (byte) (i3 | 8);
                            this.f16286bV.m22775c(0);
                            oVar.mo23961a(this.f16286bV, 1);
                            this.f16301cK++;
                            this.f16305ca.m22775c(0);
                            oVar.mo23961a(this.f16305ca, 8);
                            this.f16301cK += 8;
                        }
                        if (z2) {
                            if (!this.f16297cG) {
                                fVar.mo25715b(this.f16286bV.f20508a, 0, 1);
                                this.f16293cC++;
                                this.f16286bV.m22775c(0);
                                this.f16299cI = this.f16286bV.m22767h();
                                this.f16297cG = true;
                            }
                            int i4 = this.f16299cI * 4;
                            this.f16286bV.m22784a(i4);
                            fVar.mo25715b(this.f16286bV.f20508a, 0, i4);
                            this.f16293cC += i4;
                            short s = (short) ((this.f16299cI / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.f16307cc;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.f16307cc = ByteBuffer.allocate(i5);
                            }
                            this.f16307cc.position(0);
                            this.f16307cc.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.f16299cI;
                                if (i6 >= i2) {
                                    break;
                                }
                                int y = this.f16286bV.m22750y();
                                if (i6 % 2 == 0) {
                                    this.f16307cc.putShort((short) (y - i7));
                                } else {
                                    this.f16307cc.putInt(y - i7);
                                }
                                i6++;
                                i7 = y;
                            }
                            int i8 = (i - this.f16293cC) - i7;
                            if (i2 % 2 == 1) {
                                this.f16307cc.putInt(i8);
                            } else {
                                this.f16307cc.putShort((short) i8);
                                this.f16307cc.putInt(0);
                            }
                            this.f16306cb.m22780a(this.f16307cc.array(), i5);
                            oVar.mo23961a(this.f16306cb, i5);
                            this.f16301cK += i5;
                        }
                    }
                } else if (bVar.f16358f != null) {
                    this.f16289bY.m22780a(bVar.f16358f, bVar.f16358f.length);
                }
                this.f16294cD = true;
            }
            int c = i + this.f16289bY.m22776c();
            if (!f16272s.equals(bVar.f16353a) && !f16273t.equals(bVar.f16353a)) {
                if (bVar.f16347L != null) {
                    if (this.f16289bY.m22776c() != 0) {
                        z = false;
                    }
                    Assertions.m22985b(z);
                    bVar.f16347L.m25642a(fVar, this.f16292cB, c);
                }
                while (true) {
                    int i9 = this.f16293cC;
                    if (i9 >= c) {
                        break;
                    }
                    m25671a(fVar, oVar, c - i9);
                }
            } else {
                byte[] bArr2 = this.f16285bU.f20508a;
                bArr2[0] = 0;
                bArr2[1] = 0;
                bArr2[2] = 0;
                int i10 = bVar.f16351P;
                int i11 = 4 - bVar.f16351P;
                while (this.f16293cC < c) {
                    int i12 = this.f16300cJ;
                    if (i12 == 0) {
                        m25669a(fVar, bArr2, i11, i10);
                        this.f16285bU.m22775c(0);
                        this.f16300cJ = this.f16285bU.m22750y();
                        this.f16284bT.m22775c(0);
                        oVar.mo23961a(this.f16284bT, 4);
                        this.f16301cK += 4;
                    } else {
                        this.f16300cJ = i12 - m25671a(fVar, oVar, i12);
                    }
                }
            }
            if (f16276w.equals(bVar.f16353a)) {
                this.f16287bW.m22775c(0);
                oVar.mo23961a(this.f16287bW, 4);
                this.f16301cK += 4;
            }
        }
    }

    /* renamed from: a */
    private void m25670a(ExtractorInput fVar, byte[] bArr, int i) throws IOException, InterruptedException {
        int length = bArr.length + i;
        if (this.f16290bZ.m22772e() < length) {
            this.f16290bZ.f20508a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.f16290bZ.f20508a, 0, bArr.length);
        }
        fVar.mo25715b(this.f16290bZ.f20508a, bArr.length, i);
        this.f16290bZ.m22784a(length);
    }

    /* renamed from: a */
    private void m25666a(C2524b bVar, String str, int i, long j, byte[] bArr) {
        m25664a(this.f16290bZ.f20508a, this.f16326cv, str, i, j, bArr);
        TrackOutput oVar = bVar.f16350O;
        ParsableByteArray qVar = this.f16290bZ;
        oVar.mo23961a(qVar, qVar.m22776c());
        this.f16301cK += this.f16290bZ.m22776c();
    }

    /* renamed from: a */
    private static void m25664a(byte[] bArr, long j, String str, int i, long j2, byte[] bArr2) {
        byte[] bArr3;
        byte[] bArr4;
        if (j == C2423C.f15137b) {
            bArr4 = bArr2;
            bArr3 = bArr4;
        } else {
            int i2 = (int) (j / 3600000000L);
            long j3 = j - ((i2 * CacheConstants.f12259c) * 1000000);
            int i3 = (int) (j3 / 60000000);
            long j4 = j3 - ((i3 * 60) * 1000000);
            int i4 = (int) (j4 / 1000000);
            bArr3 = C2855ab.m22918c(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (i4 * 1000000)) / j2))));
            bArr4 = bArr2;
        }
        System.arraycopy(bArr3, 0, bArr, i, bArr4.length);
    }

    /* renamed from: a */
    private void m25669a(ExtractorInput fVar, byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int min = Math.min(i2, this.f16289bY.m22778b());
        fVar.mo25715b(bArr, i + min, i2 - min);
        if (min > 0) {
            this.f16289bY.m22779a(bArr, i, min);
        }
        this.f16293cC += i2;
    }

    /* renamed from: a */
    private int m25671a(ExtractorInput fVar, TrackOutput oVar, int i) throws IOException, InterruptedException {
        int i2;
        int b = this.f16289bY.m22778b();
        if (b > 0) {
            i2 = Math.min(i, b);
            oVar.mo23961a(this.f16289bY, i2);
        } else {
            i2 = oVar.mo23965a(fVar, i, false);
        }
        this.f16293cC += i2;
        this.f16301cK += i2;
        return i2;
    }

    /* renamed from: e */
    private SeekMap m25660e() {
        LongArray lVar;
        LongArray lVar2;
        if (this.f16309ce == -1 || this.f16312ch == C2423C.f15137b || (lVar = this.f16321cq) == null || lVar.m22838a() == 0 || (lVar2 = this.f16322cr) == null || lVar2.m22838a() != this.f16321cq.m22838a()) {
            this.f16321cq = null;
            this.f16322cr = null;
            return new SeekMap.C2521b(this.f16312ch);
        }
        int a = this.f16321cq.m22838a();
        int[] iArr = new int[a];
        long[] jArr = new long[a];
        long[] jArr2 = new long[a];
        long[] jArr3 = new long[a];
        int i = 0;
        for (int i2 = 0; i2 < a; i2++) {
            jArr3[i2] = this.f16321cq.m22837a(i2);
            jArr[i2] = this.f16309ce + this.f16322cr.m22837a(i2);
        }
        while (true) {
            int i3 = a - 1;
            if (i < i3) {
                int i4 = i + 1;
                iArr[i] = (int) (jArr[i4] - jArr[i]);
                jArr2[i] = jArr3[i4] - jArr3[i];
                i = i4;
            } else {
                iArr[i3] = (int) ((this.f16309ce + this.f16308cd) - jArr[i3]);
                jArr2[i3] = this.f16312ch - jArr3[i3];
                this.f16321cq = null;
                this.f16322cr = null;
                return new ChunkIndex(iArr, jArr, jArr2, jArr3);
            }
        }
    }

    /* renamed from: a */
    private boolean m25668a(PositionHolder lVar, long j) {
        if (this.f16317cm) {
            this.f16319co = j;
            lVar.f16127a = this.f16318cn;
            this.f16317cm = false;
            return true;
        }
        if (this.f16314cj) {
            long j2 = this.f16319co;
            if (j2 != -1) {
                lVar.f16127a = j2;
                this.f16319co = -1L;
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private long m25674a(long j) throws ParserException {
        long j2 = this.f16310cf;
        if (j2 != C2423C.f15137b) {
            return C2855ab.m22916d(j, j2, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    /* renamed from: a */
    private static boolean m25665a(String str) {
        return f16266m.equals(str) || f16267n.equals(str) || f16268o.equals(str) || f16269p.equals(str) || f16270q.equals(str) || f16271r.equals(str) || f16272s.equals(str) || f16273t.equals(str) || f16274u.equals(str) || f16275v.equals(str) || f16277x.equals(str) || f16276w.equals(str) || f16278y.equals(str) || f16279z.equals(str) || f16138A.equals(str) || f16139B.equals(str) || f16140C.equals(str) || f16141D.equals(str) || f16142E.equals(str) || f16143F.equals(str) || f16144G.equals(str) || f16145H.equals(str) || f16146I.equals(str) || f16147J.equals(str) || f16148K.equals(str) || f16149L.equals(str) || f16150M.equals(str) || f16151N.equals(str) || f16152O.equals(str);
    }

    /* renamed from: a */
    private static int[] m25663a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$a */
    /* loaded from: classes.dex */
    private final class C2523a implements EbmlReaderOutput {
        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public int mo25659a(int i) {
            switch (i) {
                case MatroskaExtractor.f16206aq /* 131 */:
                case MatroskaExtractor.f16207ar /* 136 */:
                case MatroskaExtractor.f16201al /* 155 */:
                case MatroskaExtractor.f16169aF /* 159 */:
                case MatroskaExtractor.f16215az /* 176 */:
                case MatroskaExtractor.f16186aW /* 179 */:
                case MatroskaExtractor.f16164aA /* 186 */:
                case MatroskaExtractor.f16205ap /* 215 */:
                case MatroskaExtractor.f16197ah /* 231 */:
                case MatroskaExtractor.f16188aY /* 241 */:
                case MatroskaExtractor.f16202am /* 251 */:
                case MatroskaExtractor.f16177aN /* 16980 */:
                case MatroskaExtractor.f16160W /* 17029 */:
                case MatroskaExtractor.f16158U /* 17143 */:
                case MatroskaExtractor.f16180aQ /* 18401 */:
                case MatroskaExtractor.f16183aT /* 18408 */:
                case MatroskaExtractor.f16174aK /* 20529 */:
                case MatroskaExtractor.f16175aL /* 20530 */:
                case MatroskaExtractor.f16192ac /* 21420 */:
                case MatroskaExtractor.f16233bc /* 21432 */:
                case MatroskaExtractor.f16165aB /* 21680 */:
                case MatroskaExtractor.f16167aD /* 21682 */:
                case MatroskaExtractor.f16166aC /* 21690 */:
                case MatroskaExtractor.f16208as /* 21930 */:
                case MatroskaExtractor.f16235be /* 21945 */:
                case MatroskaExtractor.f16236bf /* 21946 */:
                case MatroskaExtractor.f16237bg /* 21947 */:
                case MatroskaExtractor.f16238bh /* 21948 */:
                case MatroskaExtractor.f16239bi /* 21949 */:
                case MatroskaExtractor.f16212aw /* 22186 */:
                case MatroskaExtractor.f16213ax /* 22203 */:
                case MatroskaExtractor.f16170aG /* 25188 */:
                case MatroskaExtractor.f16209at /* 2352003 */:
                case MatroskaExtractor.f16194ae /* 2807729 */:
                    return 2;
                case 134:
                case 17026:
                case MatroskaExtractor.f16189aZ /* 2274716 */:
                    return 3;
                case MatroskaExtractor.f16199aj /* 160 */:
                case MatroskaExtractor.f16204ao /* 174 */:
                case MatroskaExtractor.f16187aX /* 183 */:
                case MatroskaExtractor.f16185aV /* 187 */:
                case 224:
                case MatroskaExtractor.f16168aE /* 225 */:
                case MatroskaExtractor.f16182aS /* 18407 */:
                case MatroskaExtractor.f16190aa /* 19899 */:
                case MatroskaExtractor.f16176aM /* 20532 */:
                case MatroskaExtractor.f16179aP /* 20533 */:
                case MatroskaExtractor.f16234bd /* 21936 */:
                case MatroskaExtractor.f16240bj /* 21968 */:
                case MatroskaExtractor.f16173aJ /* 25152 */:
                case MatroskaExtractor.f16172aI /* 28032 */:
                case MatroskaExtractor.f16231ba /* 30320 */:
                case MatroskaExtractor.f16163Z /* 290298740 */:
                case 357149030:
                case MatroskaExtractor.f16203an /* 374648427 */:
                case MatroskaExtractor.f16161X /* 408125543 */:
                case MatroskaExtractor.f16157T /* 440786851 */:
                case MatroskaExtractor.f16184aU /* 475249515 */:
                case MatroskaExtractor.f16196ag /* 524531317 */:
                    return 1;
                case MatroskaExtractor.f16200ak /* 161 */:
                case MatroskaExtractor.f16198ai /* 163 */:
                case MatroskaExtractor.f16178aO /* 16981 */:
                case MatroskaExtractor.f16181aR /* 18402 */:
                case MatroskaExtractor.f16191ab /* 21419 */:
                case MatroskaExtractor.f16211av /* 25506 */:
                case MatroskaExtractor.f16232bb /* 30322 */:
                    return 4;
                case MatroskaExtractor.f16171aH /* 181 */:
                case MatroskaExtractor.f16195af /* 17545 */:
                case MatroskaExtractor.f16241bk /* 21969 */:
                case MatroskaExtractor.f16242bl /* 21970 */:
                case MatroskaExtractor.f16243bm /* 21971 */:
                case MatroskaExtractor.f16244bn /* 21972 */:
                case MatroskaExtractor.f16245bo /* 21973 */:
                case MatroskaExtractor.f16246bp /* 21974 */:
                case MatroskaExtractor.f16247bq /* 21975 */:
                case MatroskaExtractor.f16248br /* 21976 */:
                case MatroskaExtractor.f16249bs /* 21977 */:
                case MatroskaExtractor.f16250bt /* 21978 */:
                    return 5;
                default:
                    return 0;
            }
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: b */
        public boolean mo25653b(int i) {
            return i == 357149030 || i == MatroskaExtractor.f16196ag || i == MatroskaExtractor.f16184aU || i == MatroskaExtractor.f16203an;
        }

        private C2523a() {
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo25655a(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.m25676a(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: c */
        public void mo25652c(int i) throws ParserException {
            MatroskaExtractor.this.m25680a(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo25656a(int i, long j) throws ParserException {
            MatroskaExtractor.this.m25677a(i, j);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo25658a(int i, double d) throws ParserException {
            MatroskaExtractor.this.m25679a(i, d);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo25654a(int i, String str) throws ParserException {
            MatroskaExtractor.this.m25675a(i, str);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        /* renamed from: a */
        public void mo25657a(int i, int i2, ExtractorInput fVar) throws IOException, InterruptedException {
            MatroskaExtractor.this.m25678a(i, i2, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$c */
    /* loaded from: classes.dex */
    public static final class C2525c {

        /* renamed from: a */
        private final byte[] f16379a = new byte[10];

        /* renamed from: b */
        private boolean f16380b;

        /* renamed from: c */
        private int f16381c;

        /* renamed from: d */
        private int f16382d;

        /* renamed from: e */
        private long f16383e;

        /* renamed from: f */
        private int f16384f;

        /* renamed from: a */
        public void m25643a() {
            this.f16380b = false;
        }

        /* renamed from: a */
        public void m25642a(ExtractorInput fVar, int i, int i2) throws IOException, InterruptedException {
            if (!this.f16380b) {
                fVar.mo25711c(this.f16379a, 0, 10);
                fVar.mo25724a();
                if (Ac3Util.m26209b(this.f16379a) != -1) {
                    this.f16380b = true;
                    this.f16381c = 0;
                } else {
                    return;
                }
            }
            if (this.f16381c == 0) {
                this.f16384f = i;
                this.f16382d = 0;
            }
            this.f16382d += i2;
        }

        /* renamed from: a */
        public void m25640a(C2524b bVar, long j) {
            if (this.f16380b) {
                int i = this.f16381c;
                this.f16381c = i + 1;
                if (i == 0) {
                    this.f16383e = j;
                }
                if (this.f16381c >= 16) {
                    bVar.f16350O.mo23972a(this.f16383e, this.f16384f, this.f16382d, 0, bVar.f16359g);
                    this.f16381c = 0;
                }
            }
        }

        /* renamed from: a */
        public void m25641a(C2524b bVar) {
            if (this.f16380b && this.f16381c > 0) {
                bVar.f16350O.mo23972a(this.f16383e, this.f16384f, this.f16382d, 0, bVar.f16359g);
                this.f16381c = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$b */
    /* loaded from: classes.dex */
    public static final class C2524b {

        /* renamed from: Q */
        private static final int f16332Q = 0;

        /* renamed from: R */
        private static final int f16333R = 50000;

        /* renamed from: S */
        private static final int f16334S = 1000;

        /* renamed from: T */
        private static final int f16335T = 200;

        /* renamed from: A */
        public float f16336A;

        /* renamed from: B */
        public float f16337B;

        /* renamed from: C */
        public float f16338C;

        /* renamed from: D */
        public float f16339D;

        /* renamed from: E */
        public float f16340E;

        /* renamed from: F */
        public float f16341F;

        /* renamed from: G */
        public int f16342G;

        /* renamed from: H */
        public int f16343H;

        /* renamed from: I */
        public int f16344I;

        /* renamed from: J */
        public long f16345J;

        /* renamed from: K */
        public long f16346K;
        @Nullable

        /* renamed from: L */
        public C2525c f16347L;

        /* renamed from: M */
        public boolean f16348M;

        /* renamed from: N */
        public boolean f16349N;

        /* renamed from: O */
        public TrackOutput f16350O;

        /* renamed from: P */
        public int f16351P;

        /* renamed from: U */
        private String f16352U;

        /* renamed from: a */
        public String f16353a;

        /* renamed from: b */
        public int f16354b;

        /* renamed from: c */
        public int f16355c;

        /* renamed from: d */
        public int f16356d;

        /* renamed from: e */
        public boolean f16357e;

        /* renamed from: f */
        public byte[] f16358f;

        /* renamed from: g */
        public TrackOutput.C2547a f16359g;

        /* renamed from: h */
        public byte[] f16360h;

        /* renamed from: i */
        public DrmInitData f16361i;

        /* renamed from: j */
        public int f16362j;

        /* renamed from: k */
        public int f16363k;

        /* renamed from: l */
        public int f16364l;

        /* renamed from: m */
        public int f16365m;

        /* renamed from: n */
        public int f16366n;

        /* renamed from: o */
        public byte[] f16367o;

        /* renamed from: p */
        public int f16368p;

        /* renamed from: q */
        public boolean f16369q;

        /* renamed from: r */
        public int f16370r;

        /* renamed from: s */
        public int f16371s;

        /* renamed from: t */
        public int f16372t;

        /* renamed from: u */
        public int f16373u;

        /* renamed from: v */
        public int f16374v;

        /* renamed from: w */
        public float f16375w;

        /* renamed from: x */
        public float f16376x;

        /* renamed from: y */
        public float f16377y;

        /* renamed from: z */
        public float f16378z;

        private C2524b() {
            this.f16362j = -1;
            this.f16363k = -1;
            this.f16364l = -1;
            this.f16365m = -1;
            this.f16366n = 0;
            this.f16367o = null;
            this.f16368p = -1;
            this.f16369q = false;
            this.f16370r = -1;
            this.f16371s = -1;
            this.f16372t = -1;
            this.f16373u = 1000;
            this.f16374v = 200;
            this.f16375w = -1.0f;
            this.f16376x = -1.0f;
            this.f16377y = -1.0f;
            this.f16378z = -1.0f;
            this.f16336A = -1.0f;
            this.f16337B = -1.0f;
            this.f16338C = -1.0f;
            this.f16339D = -1.0f;
            this.f16340E = -1.0f;
            this.f16341F = -1.0f;
            this.f16342G = 1;
            this.f16343H = -1;
            this.f16344I = 8000;
            this.f16345J = 0L;
            this.f16346K = 0L;
            this.f16349N = true;
            this.f16352U = "eng";
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        public void m25650a(ExtractorOutput gVar, int i) throws ParserException {
            char c;
            int i2;
            int i3;
            String str;
            List<byte[]> list;
            Format format;
            int i4;
            int i5;
            String str2 = this.f16353a;
            int i6 = 0;
            int i7 = 3;
            switch (str2.hashCode()) {
                case -2095576542:
                    if (str2.equals(MatroskaExtractor.f16271r)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -2095575984:
                    if (str2.equals(MatroskaExtractor.f16269p)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1985379776:
                    if (str2.equals(MatroskaExtractor.f16146I)) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case -1784763192:
                    if (str2.equals(MatroskaExtractor.f16141D)) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case -1730367663:
                    if (str2.equals(MatroskaExtractor.f16276w)) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641358:
                    if (str2.equals(MatroskaExtractor.f16279z)) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641357:
                    if (str2.equals(MatroskaExtractor.f16138A)) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case -1373388978:
                    if (str2.equals(MatroskaExtractor.f16274u)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -933872740:
                    if (str2.equals(MatroskaExtractor.f16152O)) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363189:
                    if (str2.equals(MatroskaExtractor.f16270q)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363109:
                    if (str2.equals(MatroskaExtractor.f16272s)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -425012669:
                    if (str2.equals(MatroskaExtractor.f16150M)) {
                        c = JSONLexer.f10722a;
                        break;
                    }
                    c = 65535;
                    break;
                case -356037306:
                    if (str2.equals(MatroskaExtractor.f16144G)) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 62923557:
                    if (str2.equals(MatroskaExtractor.f16278y)) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 62923603:
                    if (str2.equals(MatroskaExtractor.f16139B)) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 62927045:
                    if (str2.equals(MatroskaExtractor.f16142E)) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338133:
                    if (str2.equals(MatroskaExtractor.f16266m)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338134:
                    if (str2.equals(MatroskaExtractor.f16267n)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 99146302:
                    if (str2.equals(MatroskaExtractor.f16151N)) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 444813526:
                    if (str2.equals(MatroskaExtractor.f16275v)) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 542569478:
                    if (str2.equals(MatroskaExtractor.f16143F)) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 725957860:
                    if (str2.equals(MatroskaExtractor.f16147J)) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case 738597099:
                    if (str2.equals(MatroskaExtractor.f16149L)) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 855502857:
                    if (str2.equals(MatroskaExtractor.f16273t)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1422270023:
                    if (str2.equals(MatroskaExtractor.f16148K)) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 1809237540:
                    if (str2.equals(MatroskaExtractor.f16268o)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950749482:
                    if (str2.equals(MatroskaExtractor.f16140C)) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950789798:
                    if (str2.equals(MatroskaExtractor.f16145H)) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951062397:
                    if (str2.equals(MatroskaExtractor.f16277x)) {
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
                    str = MimeTypes.f20462j;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 1:
                    str = MimeTypes.f20463k;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 2:
                    str = MimeTypes.f20466n;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 3:
                case 4:
                case 5:
                    str = MimeTypes.f20464l;
                    byte[] bArr = this.f16360h;
                    list = bArr == null ? null : Collections.singletonList(bArr);
                    i3 = -1;
                    i2 = -1;
                    break;
                case 6:
                    str = MimeTypes.f20460h;
                    AvcConfig a = AvcConfig.m22682a(new ParsableByteArray(this.f16360h));
                    List<byte[]> list2 = a.f20563a;
                    this.f16351P = a.f20564b;
                    list = list2;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 7:
                    str = MimeTypes.f20461i;
                    HevcConfig a2 = HevcConfig.m22680a(new ParsableByteArray(this.f16360h));
                    List<byte[]> list3 = a2.f20568a;
                    this.f16351P = a2.f20569b;
                    list = list3;
                    i3 = -1;
                    i2 = -1;
                    break;
                case '\b':
                    Pair<String, List<byte[]>> a3 = m25648a(new ParsableByteArray(this.f16360h));
                    str = (String) a3.first;
                    list = (List) a3.second;
                    i3 = -1;
                    i2 = -1;
                    break;
                case '\t':
                    str = MimeTypes.f20468p;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case '\n':
                    str = MimeTypes.f20421G;
                    list = m25647a(this.f16360h);
                    i3 = 8192;
                    i2 = -1;
                    break;
                case 11:
                    str = MimeTypes.f20422H;
                    ArrayList arrayList = new ArrayList(3);
                    arrayList.add(this.f16360h);
                    arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.f16345J).array());
                    arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.f16346K).array());
                    list = arrayList;
                    i3 = MatroskaExtractor.f16154Q;
                    i2 = -1;
                    break;
                case '\f':
                    str = MimeTypes.f20470r;
                    list = Collections.singletonList(this.f16360h);
                    i3 = -1;
                    i2 = -1;
                    break;
                case '\r':
                    str = MimeTypes.f20474v;
                    list = null;
                    i3 = 4096;
                    i2 = -1;
                    break;
                case 14:
                    str = MimeTypes.f20472t;
                    list = null;
                    i3 = 4096;
                    i2 = -1;
                    break;
                case 15:
                    str = MimeTypes.f20478z;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 16:
                    str = MimeTypes.f20415A;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 17:
                    str = MimeTypes.f20417C;
                    this.f16347L = new C2525c();
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 18:
                case 19:
                    str = MimeTypes.f20418D;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 20:
                    str = MimeTypes.f20419E;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 21:
                    str = MimeTypes.f20425K;
                    list = Collections.singletonList(this.f16360h);
                    i3 = -1;
                    i2 = -1;
                    break;
                case 22:
                    str = MimeTypes.f20475w;
                    if (!m25645b(new ParsableByteArray(this.f16360h))) {
                        Log.w(MatroskaExtractor.f16259f, "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.f20428N);
                        str = MimeTypes.f20428N;
                        list = null;
                        i3 = -1;
                        i2 = -1;
                        break;
                    } else {
                        int b = C2855ab.m22935b(this.f16343H);
                        if (b != 0) {
                            i2 = b;
                            list = null;
                            i3 = -1;
                            break;
                        } else {
                            Log.w(MatroskaExtractor.f16259f, "Unsupported PCM bit depth: " + this.f16343H + ". Setting mimeType to " + MimeTypes.f20428N);
                            str = MimeTypes.f20428N;
                            list = null;
                            i3 = -1;
                            i2 = -1;
                            break;
                        }
                    }
                case 23:
                    str = MimeTypes.f20475w;
                    int b2 = C2855ab.m22935b(this.f16343H);
                    if (b2 != 0) {
                        i2 = b2;
                        list = null;
                        i3 = -1;
                        break;
                    } else {
                        Log.w(MatroskaExtractor.f16259f, "Unsupported PCM bit depth: " + this.f16343H + ". Setting mimeType to " + MimeTypes.f20428N);
                        str = MimeTypes.f20428N;
                        list = null;
                        i3 = -1;
                        i2 = -1;
                        break;
                    }
                case 24:
                    str = MimeTypes.f20439Y;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 25:
                    str = MimeTypes.f20430P;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 26:
                    str = MimeTypes.f20446ae;
                    list = Collections.singletonList(this.f16360h);
                    i3 = -1;
                    i2 = -1;
                    break;
                case 27:
                    str = MimeTypes.f20447af;
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    break;
                case 28:
                    str = MimeTypes.f20451aj;
                    byte[] bArr2 = this.f16360h;
                    list = Collections.singletonList(new byte[]{bArr2[0], bArr2[1], bArr2[2], bArr2[3]});
                    i3 = -1;
                    i2 = -1;
                    break;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
            int i8 = (this.f16349N ? 1 : 0) | 0;
            if (this.f16348M) {
                i6 = 2;
            }
            int i9 = i8 | i6;
            if (MimeTypes.m22833a(str)) {
                format = Format.m26367a(Integer.toString(i), str, (String) null, -1, i3, this.f16342G, this.f16344I, i2, list, this.f16361i, i9, this.f16352U);
                i7 = 1;
            } else if (MimeTypes.m22831b(str)) {
                if (this.f16366n == 0) {
                    int i10 = this.f16364l;
                    if (i10 == -1) {
                        i10 = this.f16362j;
                    }
                    this.f16364l = i10;
                    int i11 = this.f16365m;
                    if (i11 == -1) {
                        i11 = this.f16363k;
                    }
                    this.f16365m = i11;
                }
                format = Format.m26370a(Integer.toString(i), str, (String) null, -1, i3, this.f16362j, this.f16363k, -1.0f, list, -1, (this.f16364l == -1 || (i5 = this.f16365m) == -1) ? -1.0f : (this.f16363k * i4) / (this.f16362j * i5), this.f16367o, this.f16368p, this.f16369q ? new ColorInfo(this.f16370r, this.f16372t, this.f16371s, m25644c()) : null, this.f16361i);
                i7 = 2;
            } else if (MimeTypes.f20439Y.equals(str)) {
                format = Format.m26373a(Integer.toString(i), str, i9, this.f16352U, this.f16361i);
            } else if (MimeTypes.f20430P.equals(str)) {
                ArrayList arrayList2 = new ArrayList(2);
                arrayList2.add(MatroskaExtractor.f16221bF);
                arrayList2.add(this.f16360h);
                format = Format.m26363a(Integer.toString(i), str, (String) null, -1, i9, this.f16352U, -1, this.f16361i, Long.MAX_VALUE, arrayList2);
            } else if (MimeTypes.f20446ae.equals(str) || MimeTypes.f20447af.equals(str) || MimeTypes.f20451aj.equals(str)) {
                format = Format.m26361a(Integer.toString(i), str, (String) null, -1, i9, list, this.f16352U, this.f16361i);
            } else {
                throw new ParserException("Unexpected MIME type.");
            }
            this.f16350O = gVar.mo24200a(this.f16354b, i7);
            this.f16350O.mo23968a(format);
        }

        /* renamed from: a */
        public void m25651a() {
            C2525c cVar = this.f16347L;
            if (cVar != null) {
                cVar.m25641a(this);
            }
        }

        /* renamed from: b */
        public void m25646b() {
            C2525c cVar = this.f16347L;
            if (cVar != null) {
                cVar.m25643a();
            }
        }

        /* renamed from: c */
        private byte[] m25644c() {
            if (this.f16375w == -1.0f || this.f16376x == -1.0f || this.f16377y == -1.0f || this.f16378z == -1.0f || this.f16336A == -1.0f || this.f16337B == -1.0f || this.f16338C == -1.0f || this.f16339D == -1.0f || this.f16340E == -1.0f || this.f16341F == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((this.f16375w * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f16376x * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f16377y * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f16378z * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f16336A * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f16337B * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f16338C * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f16339D * 50000.0f) + 0.5f));
            wrap.putShort((short) (this.f16340E + 0.5f));
            wrap.putShort((short) (this.f16341F + 0.5f));
            wrap.putShort((short) this.f16373u);
            wrap.putShort((short) this.f16374v);
            return bArr;
        }

        /* renamed from: a */
        private static Pair<String, List<byte[]>> m25648a(ParsableByteArray qVar) throws ParserException {
            try {
                qVar.m22773d(16);
                long r = qVar.m22757r();
                if (r == 1482049860) {
                    return new Pair<>(MimeTypes.f20459g, null);
                }
                if (r == 826496599) {
                    byte[] bArr = qVar.f20508a;
                    for (int d = qVar.m22774d() + 20; d < bArr.length - 4; d++) {
                        if (bArr[d] == 0 && bArr[d + 1] == 0 && bArr[d + 2] == 1 && bArr[d + 3] == 15) {
                            return new Pair<>(MimeTypes.f20467o, Collections.singletonList(Arrays.copyOfRange(bArr, d, bArr.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                Log.w(MatroskaExtractor.f16259f, "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(MimeTypes.f20468p, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        /* renamed from: a */
        private static List<byte[]> m25647a(byte[] bArr) throws ParserException {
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
        private static boolean m25645b(ParsableByteArray qVar) throws ParserException {
            try {
                int j = qVar.m22765j();
                if (j == 1) {
                    return true;
                }
                if (j != MatroskaExtractor.f16228bM) {
                    return false;
                }
                qVar.m22775c(24);
                if (qVar.m22754u() == MatroskaExtractor.f16230bO.getMostSignificantBits()) {
                    if (qVar.m22754u() == MatroskaExtractor.f16230bO.getLeastSignificantBits()) {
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
