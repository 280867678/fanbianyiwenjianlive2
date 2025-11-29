package p067e.p170j.p171a.p172a.p179m0.p182t;

import android.support.annotation.Nullable;
import android.support.p001v4.util.TimeUtils;
import android.support.p004v7.widget.RecyclerView;
import android.util.Pair;
import android.util.SparseArray;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.video.ColorInfo;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p174i0.Ac3Util;
import p067e.p170j.p171a.p172a.p179m0.ChunkIndex;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.LongArray;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p220x0.AvcConfig;
import p067e.p170j.p171a.p172a.p220x0.HevcConfig;

/* renamed from: e.j.a.a.m0.t.e */
/* loaded from: classes.dex */
public final class MatroskaExtractor implements Extractor {

    /* renamed from: Z */
    public static final byte[] f13943Z = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: a0 */
    public static final byte[] f13944a0 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    /* renamed from: b0 */
    public static final byte[] f13945b0 = C4643i0.m6231c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: c0 */
    public static final byte[] f13946c0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: d0 */
    public static final byte[] f13947d0 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    /* renamed from: e0 */
    public static final UUID f13948e0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: A */
    public long f13949A;

    /* renamed from: B */
    public LongArray f13950B;

    /* renamed from: C */
    public LongArray f13951C;

    /* renamed from: D */
    public boolean f13952D;

    /* renamed from: E */
    public int f13953E;

    /* renamed from: F */
    public long f13954F;

    /* renamed from: G */
    public long f13955G;

    /* renamed from: H */
    public int f13956H;

    /* renamed from: I */
    public int f13957I;

    /* renamed from: J */
    public int[] f13958J;

    /* renamed from: K */
    public int f13959K;

    /* renamed from: L */
    public int f13960L;

    /* renamed from: M */
    public int f13961M;

    /* renamed from: N */
    public int f13962N;

    /* renamed from: O */
    public boolean f13963O;

    /* renamed from: P */
    public boolean f13964P;

    /* renamed from: Q */
    public boolean f13965Q;

    /* renamed from: R */
    public boolean f13966R;

    /* renamed from: S */
    public byte f13967S;

    /* renamed from: T */
    public int f13968T;

    /* renamed from: U */
    public int f13969U;

    /* renamed from: V */
    public int f13970V;

    /* renamed from: W */
    public boolean f13971W;

    /* renamed from: X */
    public boolean f13972X;

    /* renamed from: Y */
    public ExtractorOutput f13973Y;

    /* renamed from: a */
    public final EbmlReader f13974a;

    /* renamed from: b */
    public final VarintReader f13975b;

    /* renamed from: c */
    public final SparseArray<C4419c> f13976c;

    /* renamed from: d */
    public final boolean f13977d;

    /* renamed from: e */
    public final ParsableByteArray f13978e;

    /* renamed from: f */
    public final ParsableByteArray f13979f;

    /* renamed from: g */
    public final ParsableByteArray f13980g;

    /* renamed from: h */
    public final ParsableByteArray f13981h;

    /* renamed from: i */
    public final ParsableByteArray f13982i;

    /* renamed from: j */
    public final ParsableByteArray f13983j;

    /* renamed from: k */
    public final ParsableByteArray f13984k;

    /* renamed from: l */
    public final ParsableByteArray f13985l;

    /* renamed from: m */
    public final ParsableByteArray f13986m;

    /* renamed from: n */
    public ByteBuffer f13987n;

    /* renamed from: o */
    public long f13988o;

    /* renamed from: p */
    public long f13989p;

    /* renamed from: q */
    public long f13990q;

    /* renamed from: r */
    public long f13991r;

    /* renamed from: s */
    public long f13992s;

    /* renamed from: t */
    public C4419c f13993t;

    /* renamed from: u */
    public boolean f13994u;

    /* renamed from: v */
    public int f13995v;

    /* renamed from: w */
    public long f13996w;

    /* renamed from: x */
    public boolean f13997x;

    /* renamed from: y */
    public long f13998y;

    /* renamed from: z */
    public long f13999z;

    /* compiled from: MatroskaExtractor.java */
    /* renamed from: e.j.a.a.m0.t.e$b */
    /* loaded from: classes.dex */
    public final class C4418b implements EbmlReaderOutput {
        public C4418b() {
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReaderOutput
        /* renamed from: a */
        public void mo8213a(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.m8235a(i, j, j2);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReaderOutput
        /* renamed from: b */
        public int mo8211b(int i) {
            switch (i) {
                case 131:
                case 136:
                case Constants.ERR_PUBLISH_STREAM_NOT_FOUND /* 155 */:
                case Opcodes.IF_ICMPEQ /* 159 */:
                case 176:
                case 179:
                case 186:
                case TbsListener.ErrorCode.COPY_EXCEPTION /* 215 */:
                case TbsListener.ErrorCode.RENAME_FAIL /* 231 */:
                case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                case 251:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 22186:
                case 22203:
                case 25188:
                case 2352003:
                case 2807729:
                    return 2;
                case 134:
                case 17026:
                case 21358:
                case 2274716:
                    return 3;
                case 160:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4 /* 174 */:
                case Opcodes.INVOKESPECIAL /* 183 */:
                case Opcodes.NEW /* 187 */:
                case TbsListener.ErrorCode.EXCEED_INCR_UPDATE /* 224 */:
                case 225:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30320:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    return 1;
                case 161:
                case 163:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    return 4;
                case Opcodes.PUTFIELD /* 181 */:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                    return 5;
                default:
                    return 0;
            }
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReaderOutput
        /* renamed from: c */
        public boolean mo8210c(int i) {
            return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReaderOutput
        /* renamed from: a */
        public void mo8217a(int i) throws ParserException {
            MatroskaExtractor.this.m8239a(i);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReaderOutput
        /* renamed from: a */
        public void mo8214a(int i, long j) throws ParserException {
            MatroskaExtractor.this.m8236a(i, j);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReaderOutput
        /* renamed from: a */
        public void mo8216a(int i, double d) throws ParserException {
            MatroskaExtractor.this.m8238a(i, d);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReaderOutput
        /* renamed from: a */
        public void mo8212a(int i, String str) throws ParserException {
            MatroskaExtractor.this.m8234a(i, str);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReaderOutput
        /* renamed from: a */
        public void mo8215a(int i, int i2, ExtractorInput hVar) throws IOException, InterruptedException {
            MatroskaExtractor.this.m8237a(i, i2, hVar);
        }
    }

    /* compiled from: MatroskaExtractor.java */
    /* renamed from: e.j.a.a.m0.t.e$c */
    /* loaded from: classes.dex */
    public static final class C4419c {

        /* renamed from: A */
        public float f14001A;

        /* renamed from: B */
        public float f14002B;

        /* renamed from: C */
        public float f14003C;

        /* renamed from: D */
        public float f14004D;

        /* renamed from: E */
        public float f14005E;

        /* renamed from: F */
        public float f14006F;

        /* renamed from: G */
        public float f14007G;

        /* renamed from: H */
        public int f14008H;

        /* renamed from: I */
        public int f14009I;

        /* renamed from: J */
        public int f14010J;

        /* renamed from: K */
        public long f14011K;

        /* renamed from: L */
        public long f14012L;
        @Nullable

        /* renamed from: M */
        public C4420d f14013M;

        /* renamed from: N */
        public boolean f14014N;

        /* renamed from: O */
        public boolean f14015O;

        /* renamed from: P */
        public String f14016P;

        /* renamed from: Q */
        public TrackOutput f14017Q;

        /* renamed from: R */
        public int f14018R;

        /* renamed from: a */
        public String f14019a;

        /* renamed from: b */
        public String f14020b;

        /* renamed from: c */
        public int f14021c;

        /* renamed from: d */
        public int f14022d;

        /* renamed from: e */
        public int f14023e;

        /* renamed from: f */
        public boolean f14024f;

        /* renamed from: g */
        public byte[] f14025g;

        /* renamed from: h */
        public TrackOutput.C4411a f14026h;

        /* renamed from: i */
        public byte[] f14027i;

        /* renamed from: j */
        public DrmInitData f14028j;

        /* renamed from: k */
        public int f14029k;

        /* renamed from: l */
        public int f14030l;

        /* renamed from: m */
        public int f14031m;

        /* renamed from: n */
        public int f14032n;

        /* renamed from: o */
        public int f14033o;

        /* renamed from: p */
        public byte[] f14034p;

        /* renamed from: q */
        public int f14035q;

        /* renamed from: r */
        public boolean f14036r;

        /* renamed from: s */
        public int f14037s;

        /* renamed from: t */
        public int f14038t;

        /* renamed from: u */
        public int f14039u;

        /* renamed from: v */
        public int f14040v;

        /* renamed from: w */
        public int f14041w;

        /* renamed from: x */
        public float f14042x;

        /* renamed from: y */
        public float f14043y;

        /* renamed from: z */
        public float f14044z;

        public C4419c() {
            this.f14029k = -1;
            this.f14030l = -1;
            this.f14031m = -1;
            this.f14032n = -1;
            this.f14033o = 0;
            this.f14034p = null;
            this.f14035q = -1;
            this.f14036r = false;
            this.f14037s = -1;
            this.f14038t = -1;
            this.f14039u = -1;
            this.f14040v = 1000;
            this.f14041w = 200;
            this.f14042x = -1.0f;
            this.f14043y = -1.0f;
            this.f14044z = -1.0f;
            this.f14001A = -1.0f;
            this.f14002B = -1.0f;
            this.f14003C = -1.0f;
            this.f14004D = -1.0f;
            this.f14005E = -1.0f;
            this.f14006F = -1.0f;
            this.f14007G = -1.0f;
            this.f14008H = 1;
            this.f14009I = -1;
            this.f14010J = 8000;
            this.f14011K = 0L;
            this.f14012L = 0L;
            this.f14015O = true;
            this.f14016P = "eng";
        }

        /* renamed from: b */
        public void m8204b() {
            C4420d dVar = this.f14013M;
            if (dVar != null) {
                dVar.m8199a(this);
            }
        }

        /* renamed from: c */
        public void m8202c() {
            C4420d dVar = this.f14013M;
            if (dVar != null) {
                dVar.m8201a();
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0320  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x0322  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x032a  */
        /* JADX WARN: Removed duplicated region for block: B:147:0x034f  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m8208a(ExtractorOutput iVar, int i) throws ParserException {
            char c;
            int i2;
            int i3;
            List<byte[]> list;
            Format format;
            int i4;
            int i5;
            int i6;
            String str = this.f14020b;
            int i7 = 3;
            switch (str.hashCode()) {
                case -2095576542:
                    if (str.equals("V_MPEG4/ISO/AP")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -2095575984:
                    if (str.equals("V_MPEG4/ISO/SP")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1985379776:
                    if (str.equals("A_MS/ACM")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case -1784763192:
                    if (str.equals("A_TRUEHD")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case -1730367663:
                    if (str.equals("A_VORBIS")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641358:
                    if (str.equals("A_MPEG/L2")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641357:
                    if (str.equals("A_MPEG/L3")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case -1373388978:
                    if (str.equals("V_MS/VFW/FOURCC")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -933872740:
                    if (str.equals("S_DVBSUB")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363189:
                    if (str.equals("V_MPEG4/ISO/ASP")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363109:
                    if (str.equals("V_MPEG4/ISO/AVC")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -425012669:
                    if (str.equals("S_VOBSUB")) {
                        c = JSONLexer.EOI;
                        break;
                    }
                    c = 65535;
                    break;
                case -356037306:
                    if (str.equals("A_DTS/LOSSLESS")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 62923557:
                    if (str.equals("A_AAC")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 62923603:
                    if (str.equals("A_AC3")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 62927045:
                    if (str.equals("A_DTS")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338133:
                    if (str.equals("V_VP8")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338134:
                    if (str.equals("V_VP9")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 99146302:
                    if (str.equals("S_HDMV/PGS")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 444813526:
                    if (str.equals("V_THEORA")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 542569478:
                    if (str.equals("A_DTS/EXPRESS")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 725957860:
                    if (str.equals("A_PCM/INT/LIT")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case 738597099:
                    if (str.equals("S_TEXT/ASS")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 855502857:
                    if (str.equals("V_MPEGH/ISO/HEVC")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1422270023:
                    if (str.equals("S_TEXT/UTF8")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 1809237540:
                    if (str.equals("V_MPEG2")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950749482:
                    if (str.equals("A_EAC3")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950789798:
                    if (str.equals("A_FLAC")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951062397:
                    if (str.equals("A_OPUS")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            String str2 = "audio/raw";
            switch (c) {
                case 0:
                    str2 = "video/x-vnd.on2.vp8";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i8 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                        format = Format.m19262a(Integer.toString(i), str2, (String) null, -1, i3, this.f14008H, this.f14010J, i2, list, this.f14028j, i8, this.f14016P);
                        i7 = 1;
                    } else if (MimeTypes.m6162l(str2)) {
                        if (this.f14033o == 0) {
                            int i9 = this.f14031m;
                            if (i9 == -1) {
                                i9 = this.f14029k;
                            }
                            this.f14031m = i9;
                            int i10 = this.f14032n;
                            if (i10 == -1) {
                                i10 = this.f14030l;
                            }
                            this.f14032n = i10;
                        }
                        float f = (this.f14031m == -1 || (i6 = this.f14032n) == -1) ? -1.0f : (this.f14030l * i4) / (this.f14029k * i6);
                        ColorInfo colorInfo = this.f14036r ? new ColorInfo(this.f14037s, this.f14039u, this.f14038t, m8209a()) : null;
                        if ("htc_video_rotA-000".equals(this.f14019a)) {
                            i5 = 0;
                        } else if ("htc_video_rotA-090".equals(this.f14019a)) {
                            i5 = 90;
                        } else if ("htc_video_rotA-180".equals(this.f14019a)) {
                            i5 = 180;
                        } else {
                            i5 = "htc_video_rotA-270".equals(this.f14019a) ? 270 : -1;
                        }
                        format = Format.m19264a(Integer.toString(i), str2, (String) null, -1, i3, this.f14029k, this.f14030l, -1.0f, list, i5, f, this.f14034p, this.f14035q, colorInfo, this.f14028j);
                        i7 = 2;
                    } else if ("application/x-subrip".equals(str2)) {
                        format = Format.m19267a(Integer.toString(i), str2, i8, this.f14016P, this.f14028j);
                    } else if ("text/x-ssa".equals(str2)) {
                        ArrayList arrayList = new ArrayList(2);
                        arrayList.add(MatroskaExtractor.f13945b0);
                        arrayList.add(this.f14027i);
                        format = Format.m19260a(Integer.toString(i), str2, null, -1, i8, this.f14016P, -1, this.f14028j, RecyclerView.FOREVER_NS, arrayList);
                    } else if ("application/vobsub".equals(str2) || "application/pgs".equals(str2) || "application/dvbsubs".equals(str2)) {
                        format = Format.m19258a(Integer.toString(i), str2, (String) null, -1, i8, list, this.f14016P, this.f14028j);
                    } else {
                        throw new ParserException("Unexpected MIME type.");
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 1:
                    str2 = "video/x-vnd.on2.vp9";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i82 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 2:
                    str2 = "video/mpeg2";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 3:
                case 4:
                case 5:
                    byte[] bArr = this.f14027i;
                    list = bArr == null ? null : Collections.singletonList(bArr);
                    str2 = "video/mp4v-es";
                    i3 = -1;
                    i2 = -1;
                    int i8222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 6:
                    AvcConfig b = AvcConfig.m6067b(new ParsableByteArray(this.f14027i));
                    list = b.f16502a;
                    this.f14018R = b.f16503b;
                    str2 = "video/avc";
                    i3 = -1;
                    i2 = -1;
                    int i82222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 7:
                    HevcConfig a = HevcConfig.m6066a(new ParsableByteArray(this.f14027i));
                    list = a.f16507a;
                    this.f14018R = a.f16508b;
                    str2 = "video/hevc";
                    i3 = -1;
                    i2 = -1;
                    int i822222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case '\b':
                    Pair<String, List<byte[]>> a2 = m8206a(new ParsableByteArray(this.f14027i));
                    str2 = (String) a2.first;
                    list = (List) a2.second;
                    i3 = -1;
                    i2 = -1;
                    int i8222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case '\t':
                    str2 = "video/x-unknown";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i82222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case '\n':
                    list = m8205a(this.f14027i);
                    str2 = "audio/vorbis";
                    i3 = 8192;
                    i2 = -1;
                    int i822222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 11:
                    ArrayList arrayList2 = new ArrayList(3);
                    arrayList2.add(this.f14027i);
                    arrayList2.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.f14011K).array());
                    arrayList2.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.f14012L).array());
                    str2 = "audio/opus";
                    list = arrayList2;
                    i3 = 5760;
                    i2 = -1;
                    int i8222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case '\f':
                    list = Collections.singletonList(this.f14027i);
                    str2 = "audio/mp4a-latm";
                    i3 = -1;
                    i2 = -1;
                    int i82222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case '\r':
                    str2 = "audio/mpeg-L2";
                    list = null;
                    i3 = 4096;
                    i2 = -1;
                    int i822222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 14:
                    str2 = "audio/mpeg";
                    list = null;
                    i3 = 4096;
                    i2 = -1;
                    int i8222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 15:
                    str2 = "audio/ac3";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i82222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 16:
                    str2 = "audio/eac3";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 17:
                    this.f14013M = new C4420d();
                    str2 = "audio/true-hd";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i8222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 18:
                case 19:
                    str2 = "audio/vnd.dts";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i82222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 20:
                    str2 = "audio/vnd.dts.hd";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 21:
                    list = Collections.singletonList(this.f14027i);
                    str2 = "audio/flac";
                    i3 = -1;
                    i2 = -1;
                    int i8222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 22:
                    if (m8203b(new ParsableByteArray(this.f14027i))) {
                        i2 = C4643i0.m6233c(this.f14009I);
                        if (i2 == 0) {
                            C4646o.m6182d("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f14009I + ". Setting mimeType to audio/x-unknown");
                        }
                        list = null;
                        i3 = -1;
                        int i82222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                        if (!MimeTypes.m6164j(str2)) {
                        }
                        this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                        this.f14017Q.mo7242a(format);
                        return;
                    }
                    C4646o.m6182d("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    str2 = "audio/x-unknown";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 23:
                    i2 = C4643i0.m6233c(this.f14009I);
                    if (i2 == 0) {
                        C4646o.m6182d("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f14009I + ". Setting mimeType to audio/x-unknown");
                        str2 = "audio/x-unknown";
                        list = null;
                        i3 = -1;
                        i2 = -1;
                        int i8222222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                        if (!MimeTypes.m6164j(str2)) {
                        }
                        this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                        this.f14017Q.mo7242a(format);
                        return;
                    }
                    list = null;
                    i3 = -1;
                    int i82222222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 24:
                    str2 = "application/x-subrip";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 25:
                    str2 = "text/x-ssa";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i8222222222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 26:
                    list = Collections.singletonList(this.f14027i);
                    str2 = "application/vobsub";
                    i3 = -1;
                    i2 = -1;
                    int i82222222222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 27:
                    str2 = "application/pgs";
                    list = null;
                    i3 = -1;
                    i2 = -1;
                    int i822222222222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                case 28:
                    byte[] bArr2 = this.f14027i;
                    list = Collections.singletonList(new byte[]{bArr2[0], bArr2[1], bArr2[2], bArr2[3]});
                    str2 = "application/dvbsubs";
                    i3 = -1;
                    i2 = -1;
                    int i8222222222222222222222222222 = (this.f14015O ? 1 : 0) | 0 | (!this.f14014N ? 2 : 0);
                    if (!MimeTypes.m6164j(str2)) {
                    }
                    this.f14017Q = iVar.mo7098a(this.f14021c, i7);
                    this.f14017Q.mo7242a(format);
                    return;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
        }

        /* renamed from: b */
        public static boolean m8203b(ParsableByteArray vVar) throws ParserException {
            try {
                int p = vVar.m6103p();
                if (p == 1) {
                    return true;
                }
                if (p != 65534) {
                    return false;
                }
                vVar.m6115e(24);
                if (vVar.m6102q() == MatroskaExtractor.f13948e0.getMostSignificantBits()) {
                    if (vVar.m6102q() == MatroskaExtractor.f13948e0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }

        /* renamed from: a */
        public final byte[] m8209a() {
            if (this.f14042x == -1.0f || this.f14043y == -1.0f || this.f14044z == -1.0f || this.f14001A == -1.0f || this.f14002B == -1.0f || this.f14003C == -1.0f || this.f14004D == -1.0f || this.f14005E == -1.0f || this.f14006F == -1.0f || this.f14007G == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((this.f14042x * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14043y * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14044z * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14001A * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14002B * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14003C * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14004D * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.f14005E * 50000.0f) + 0.5f));
            wrap.putShort((short) (this.f14006F + 0.5f));
            wrap.putShort((short) (this.f14007G + 0.5f));
            wrap.putShort((short) this.f14040v);
            wrap.putShort((short) this.f14041w);
            return bArr;
        }

        /* renamed from: a */
        public static Pair<String, List<byte[]>> m8206a(ParsableByteArray vVar) throws ParserException {
            try {
                vVar.m6113f(16);
                long n = vVar.m6105n();
                if (n == 1482049860) {
                    return new Pair<>("video/3gpp", null);
                }
                if (n == 826496599) {
                    byte[] bArr = vVar.f16474a;
                    for (int c = vVar.m6120c() + 20; c < bArr.length - 4; c++) {
                        if (bArr[c] == 0 && bArr[c + 1] == 0 && bArr[c + 2] == 1 && bArr[c + 3] == 15) {
                            return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr, c, bArr.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                C4646o.m6182d("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>("video/x-unknown", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        /* renamed from: a */
        public static List<byte[]> m8205a(byte[] bArr) throws ParserException {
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
    }

    /* compiled from: MatroskaExtractor.java */
    /* renamed from: e.j.a.a.m0.t.e$d */
    /* loaded from: classes.dex */
    public static final class C4420d {

        /* renamed from: a */
        public final byte[] f14045a = new byte[10];

        /* renamed from: b */
        public boolean f14046b;

        /* renamed from: c */
        public int f14047c;

        /* renamed from: d */
        public int f14048d;

        /* renamed from: e */
        public long f14049e;

        /* renamed from: f */
        public int f14050f;

        /* renamed from: a */
        public void m8201a() {
            this.f14046b = false;
        }

        /* renamed from: a */
        public void m8200a(ExtractorInput hVar, int i, int i2) throws IOException, InterruptedException {
            if (!this.f14046b) {
                hVar.mo8295a(this.f14045a, 0, 10);
                hVar.mo8290c();
                if (Ac3Util.m8677b(this.f14045a) != 0) {
                    this.f14046b = true;
                    this.f14047c = 0;
                } else {
                    return;
                }
            }
            if (this.f14047c == 0) {
                this.f14050f = i;
                this.f14048d = 0;
            }
            this.f14048d += i2;
        }

        /* renamed from: a */
        public void m8198a(C4419c cVar, long j) {
            if (this.f14046b) {
                int i = this.f14047c;
                this.f14047c = i + 1;
                if (i == 0) {
                    this.f14049e = j;
                }
                if (this.f14047c >= 16) {
                    cVar.f14017Q.mo7426a(this.f14049e, this.f14050f, this.f14048d, 0, cVar.f14026h);
                    this.f14047c = 0;
                }
            }
        }

        /* renamed from: a */
        public void m8199a(C4419c cVar) {
            if (this.f14046b && this.f14047c > 0) {
                cVar.f14017Q.mo7426a(this.f14049e, this.f14050f, this.f14048d, 0, cVar.f14026h);
                this.f14047c = 0;
            }
        }
    }

    static {
        C4414a aVar = C4414a.f13933a;
    }

    public MatroskaExtractor() {
        this(0);
    }

    /* renamed from: e */
    public static /* synthetic */ Extractor[] m8218e() {
        return new Extractor[]{new MatroskaExtractor()};
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        return new Sniffer().m8196b(hVar);
    }

    /* renamed from: b */
    public final void m8221b() {
        this.f13962N = 0;
        this.f13970V = 0;
        this.f13969U = 0;
        this.f13963O = false;
        this.f13964P = false;
        this.f13966R = false;
        this.f13968T = 0;
        this.f13967S = (byte) 0;
        this.f13965Q = false;
        this.f13983j.m6130C();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public MatroskaExtractor(int i) {
        this(new DefaultEbmlReader(), i);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f13973Y = iVar;
    }

    public MatroskaExtractor(EbmlReader cVar, int i) {
        this.f13989p = -1L;
        this.f13990q = -9223372036854775807L;
        this.f13991r = -9223372036854775807L;
        this.f13992s = -9223372036854775807L;
        this.f13998y = -1L;
        this.f13999z = -1L;
        this.f13949A = -9223372036854775807L;
        this.f13974a = cVar;
        this.f13974a.mo8241a(new C4418b());
        this.f13977d = (i & 1) != 0 ? false : true;
        this.f13975b = new VarintReader();
        this.f13976c = new SparseArray<>();
        this.f13980g = new ParsableByteArray(4);
        this.f13981h = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.f13982i = new ParsableByteArray(4);
        this.f13978e = new ParsableByteArray(NalUnitUtil.f16450a);
        this.f13979f = new ParsableByteArray(4);
        this.f13983j = new ParsableByteArray();
        this.f13984k = new ParsableByteArray();
        this.f13985l = new ParsableByteArray(8);
        this.f13986m = new ParsableByteArray();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f13949A = -9223372036854775807L;
        this.f13953E = 0;
        this.f13974a.reset();
        this.f13975b.m8191b();
        m8221b();
        for (int i = 0; i < this.f13976c.size(); i++) {
            this.f13976c.valueAt(i).m8202c();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        this.f13971W = false;
        boolean z = true;
        while (z && !this.f13971W) {
            z = this.f13974a.mo8242a(hVar);
            if (z && m8227a(nVar, hVar.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.f13976c.size(); i++) {
            this.f13976c.valueAt(i).m8204b();
        }
        return -1;
    }

    /* renamed from: a */
    public void m8235a(int i, long j, long j2) throws ParserException {
        if (i == 160) {
            this.f13972X = false;
        } else if (i == 174) {
            this.f13993t = new C4419c();
        } else if (i == 187) {
            this.f13952D = false;
        } else if (i == 19899) {
            this.f13995v = -1;
            this.f13996w = -1L;
        } else if (i == 20533) {
            this.f13993t.f14024f = true;
        } else if (i == 21968) {
            this.f13993t.f14036r = true;
        } else if (i == 25152) {
        } else {
            if (i == 408125543) {
                long j3 = this.f13989p;
                if (j3 == -1 || j3 == j) {
                    this.f13989p = j;
                    this.f13988o = j2;
                    return;
                }
                throw new ParserException("Multiple Segment elements not supported");
            } else if (i == 475249515) {
                this.f13950B = new LongArray();
                this.f13951C = new LongArray();
            } else if (i != 524531317 || this.f13994u) {
            } else {
                if (!this.f13977d || this.f13998y == -1) {
                    this.f13973Y.mo7091a(new SeekMap.C4410b(this.f13992s));
                    this.f13994u = true;
                    return;
                }
                this.f13997x = true;
            }
        }
    }

    /* renamed from: a */
    public void m8239a(int i) throws ParserException {
        if (i != 160) {
            if (i == 174) {
                if (m8224a(this.f13993t.f14020b)) {
                    C4419c cVar = this.f13993t;
                    cVar.m8208a(this.f13973Y, cVar.f14021c);
                    SparseArray<C4419c> sparseArray = this.f13976c;
                    C4419c cVar2 = this.f13993t;
                    sparseArray.put(cVar2.f14021c, cVar2);
                }
                this.f13993t = null;
            } else if (i == 19899) {
                int i2 = this.f13995v;
                if (i2 != -1) {
                    long j = this.f13996w;
                    if (j != -1) {
                        if (i2 == 475249515) {
                            this.f13998y = j;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i == 25152) {
                C4419c cVar3 = this.f13993t;
                if (cVar3.f14024f) {
                    TrackOutput.C4411a aVar = cVar3.f14026h;
                    if (aVar != null) {
                        cVar3.f14028j = new DrmInitData(new DrmInitData.SchemeData(C.f13360a, "video/webm", aVar.f13882b));
                        return;
                    }
                    throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                }
            } else if (i == 28032) {
                C4419c cVar4 = this.f13993t;
                if (cVar4.f14024f && cVar4.f14025g != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
            } else if (i == 357149030) {
                if (this.f13990q == -9223372036854775807L) {
                    this.f13990q = 1000000L;
                }
                long j2 = this.f13991r;
                if (j2 != -9223372036854775807L) {
                    this.f13992s = m8233a(j2);
                }
            } else if (i != 374648427) {
                if (i == 475249515 && !this.f13994u) {
                    this.f13973Y.mo7091a(m8240a());
                    this.f13994u = true;
                }
            } else if (this.f13976c.size() != 0) {
                this.f13973Y.mo7100a();
            } else {
                throw new ParserException("No valid tracks were found");
            }
        } else if (this.f13953E == 2) {
            if (!this.f13972X) {
                this.f13961M |= 1;
            }
            m8226a(this.f13976c.get(this.f13959K), this.f13954F);
            this.f13953E = 0;
        }
    }

    /* renamed from: a */
    public void m8236a(int i, long j) throws ParserException {
        if (i != 20529) {
            if (i != 20530) {
                boolean z = false;
                switch (i) {
                    case 131:
                        this.f13993t.f14022d = (int) j;
                        return;
                    case 136:
                        C4419c cVar = this.f13993t;
                        if (j == 1) {
                            z = true;
                        }
                        cVar.f14015O = z;
                        return;
                    case Constants.ERR_PUBLISH_STREAM_NOT_FOUND /* 155 */:
                        this.f13955G = m8233a(j);
                        return;
                    case Opcodes.IF_ICMPEQ /* 159 */:
                        this.f13993t.f14008H = (int) j;
                        return;
                    case 176:
                        this.f13993t.f14029k = (int) j;
                        return;
                    case 179:
                        this.f13950B.m6179a(m8233a(j));
                        return;
                    case 186:
                        this.f13993t.f14030l = (int) j;
                        return;
                    case TbsListener.ErrorCode.COPY_EXCEPTION /* 215 */:
                        this.f13993t.f14021c = (int) j;
                        return;
                    case TbsListener.ErrorCode.RENAME_FAIL /* 231 */:
                        this.f13949A = m8233a(j);
                        return;
                    case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                        if (!this.f13952D) {
                            this.f13951C.m6179a(j);
                            this.f13952D = true;
                            return;
                        }
                        return;
                    case 251:
                        this.f13972X = true;
                        return;
                    case 16980:
                        if (j != 3) {
                            throw new ParserException("ContentCompAlgo " + j + " not supported");
                        }
                        return;
                    case 17029:
                        if (j < 1 || j > 2) {
                            throw new ParserException("DocTypeReadVersion " + j + " not supported");
                        }
                        return;
                    case 17143:
                        if (j != 1) {
                            throw new ParserException("EBMLReadVersion " + j + " not supported");
                        }
                        return;
                    case 18401:
                        if (j != 5) {
                            throw new ParserException("ContentEncAlgo " + j + " not supported");
                        }
                        return;
                    case 18408:
                        if (j != 1) {
                            throw new ParserException("AESSettingsCipherMode " + j + " not supported");
                        }
                        return;
                    case 21420:
                        this.f13996w = j + this.f13989p;
                        return;
                    case 21432:
                        int i2 = (int) j;
                        if (i2 == 0) {
                            this.f13993t.f14035q = 0;
                            return;
                        } else if (i2 == 1) {
                            this.f13993t.f14035q = 2;
                            return;
                        } else if (i2 == 3) {
                            this.f13993t.f14035q = 1;
                            return;
                        } else if (i2 == 15) {
                            this.f13993t.f14035q = 3;
                            return;
                        } else {
                            return;
                        }
                    case 21680:
                        this.f13993t.f14031m = (int) j;
                        return;
                    case 21682:
                        this.f13993t.f14033o = (int) j;
                        return;
                    case 21690:
                        this.f13993t.f14032n = (int) j;
                        return;
                    case 21930:
                        C4419c cVar2 = this.f13993t;
                        if (j == 1) {
                            z = true;
                        }
                        cVar2.f14014N = z;
                        return;
                    case 22186:
                        this.f13993t.f14011K = j;
                        return;
                    case 22203:
                        this.f13993t.f14012L = j;
                        return;
                    case 25188:
                        this.f13993t.f14009I = (int) j;
                        return;
                    case 2352003:
                        this.f13993t.f14023e = (int) j;
                        return;
                    case 2807729:
                        this.f13990q = j;
                        return;
                    default:
                        switch (i) {
                            case 21945:
                                int i3 = (int) j;
                                if (i3 == 1) {
                                    this.f13993t.f14039u = 2;
                                    return;
                                } else if (i3 == 2) {
                                    this.f13993t.f14039u = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case 21946:
                                int i4 = (int) j;
                                if (i4 != 1) {
                                    if (i4 == 16) {
                                        this.f13993t.f14038t = 6;
                                        return;
                                    } else if (i4 == 18) {
                                        this.f13993t.f14038t = 7;
                                        return;
                                    } else if (!(i4 == 6 || i4 == 7)) {
                                        return;
                                    }
                                }
                                this.f13993t.f14038t = 3;
                                return;
                            case 21947:
                                C4419c cVar3 = this.f13993t;
                                cVar3.f14036r = true;
                                int i5 = (int) j;
                                if (i5 == 1) {
                                    cVar3.f14037s = 1;
                                    return;
                                } else if (i5 == 9) {
                                    cVar3.f14037s = 6;
                                    return;
                                } else if (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) {
                                    this.f13993t.f14037s = 2;
                                    return;
                                } else {
                                    return;
                                }
                            case 21948:
                                this.f13993t.f14040v = (int) j;
                                return;
                            case 21949:
                                this.f13993t.f14041w = (int) j;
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
    public void m8238a(int i, double d) {
        if (i == 181) {
            this.f13993t.f14010J = (int) d;
        } else if (i != 17545) {
            switch (i) {
                case 21969:
                    this.f13993t.f14042x = (float) d;
                    return;
                case 21970:
                    this.f13993t.f14043y = (float) d;
                    return;
                case 21971:
                    this.f13993t.f14044z = (float) d;
                    return;
                case 21972:
                    this.f13993t.f14001A = (float) d;
                    return;
                case 21973:
                    this.f13993t.f14002B = (float) d;
                    return;
                case 21974:
                    this.f13993t.f14003C = (float) d;
                    return;
                case 21975:
                    this.f13993t.f14004D = (float) d;
                    return;
                case 21976:
                    this.f13993t.f14005E = (float) d;
                    return;
                case 21977:
                    this.f13993t.f14006F = (float) d;
                    return;
                case 21978:
                    this.f13993t.f14007G = (float) d;
                    return;
                default:
                    return;
            }
        } else {
            this.f13991r = (long) d;
        }
    }

    /* renamed from: a */
    public void m8234a(int i, String str) throws ParserException {
        if (i == 134) {
            this.f13993t.f14020b = str;
        } else if (i != 17026) {
            if (i == 21358) {
                this.f13993t.f14019a = str;
            } else if (i == 2274716) {
                this.f13993t.f14016P = str;
            }
        } else if (!"webm".equals(str) && !"matroska".equals(str)) {
            throw new ParserException("DocType " + str + " not supported");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0200, code lost:
        throw new com.google.android.exoplayer2.ParserException("EBML lacing sample size out of range.");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m8237a(int i, int i2, ExtractorInput hVar) throws IOException, InterruptedException {
        char c;
        int i3;
        int i4;
        int[] iArr;
        int i5 = 0;
        int i6 = 1;
        if (i == 161 || i == 163) {
            if (this.f13953E == 0) {
                this.f13959K = (int) this.f13975b.m8193a(hVar, false, true, 8);
                this.f13960L = this.f13975b.m8195a();
                this.f13955G = -9223372036854775807L;
                this.f13953E = 1;
                this.f13980g.m6130C();
            }
            C4419c cVar = this.f13976c.get(this.f13959K);
            if (cVar == null) {
                hVar.mo8289c(i2 - this.f13960L);
                this.f13953E = 0;
                return;
            }
            if (this.f13953E == 1) {
                m8232a(hVar, 3);
                int i7 = (this.f13980g.f16474a[2] & 6) >> 1;
                byte b = com.flurry.android.Constants.UNKNOWN;
                if (i7 == 0) {
                    this.f13957I = 1;
                    this.f13958J = m8222a(this.f13958J, 1);
                    this.f13958J[0] = (i2 - this.f13960L) - 3;
                } else if (i == 163) {
                    m8232a(hVar, 4);
                    this.f13957I = (this.f13980g.f16474a[3] & com.flurry.android.Constants.UNKNOWN) + 1;
                    this.f13958J = m8222a(this.f13958J, this.f13957I);
                    if (i7 == 2) {
                        int i8 = this.f13957I;
                        Arrays.fill(this.f13958J, 0, i8, ((i2 - this.f13960L) - 4) / i8);
                    } else if (i7 == 1) {
                        int i9 = 0;
                        int i10 = 4;
                        int i11 = 0;
                        while (true) {
                            i3 = this.f13957I;
                            if (i9 >= i3 - 1) {
                                break;
                            }
                            this.f13958J[i9] = 0;
                            do {
                                i10++;
                                m8232a(hVar, i10);
                                i4 = this.f13980g.f16474a[i10 - 1] & com.flurry.android.Constants.UNKNOWN;
                                iArr = this.f13958J;
                                iArr[i9] = iArr[i9] + i4;
                            } while (i4 == 255);
                            i11 += iArr[i9];
                            i9++;
                        }
                        this.f13958J[i3 - 1] = ((i2 - this.f13960L) - i10) - i11;
                    } else if (i7 == 3) {
                        int i12 = 0;
                        int i13 = 4;
                        int i14 = 0;
                        while (true) {
                            int i15 = this.f13957I;
                            if (i12 >= i15 - 1) {
                                c = 1;
                                this.f13958J[i15 - 1] = ((i2 - this.f13960L) - i13) - i14;
                                break;
                            }
                            this.f13958J[i12] = i5;
                            i13++;
                            m8232a(hVar, i13);
                            int i16 = i13 - 1;
                            if (this.f13980g.f16474a[i16] != 0) {
                                long j = 0;
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= 8) {
                                        break;
                                    }
                                    int i18 = i6 << (7 - i17);
                                    if ((this.f13980g.f16474a[i16] & i18) != 0) {
                                        i13 += i17;
                                        m8232a(hVar, i13);
                                        int i19 = i16 + 1;
                                        j = this.f13980g.f16474a[i16] & b & (i18 ^ (-1));
                                        while (i19 < i13) {
                                            i19++;
                                            j = (j << 8) | (this.f13980g.f16474a[i19] & b);
                                            b = com.flurry.android.Constants.UNKNOWN;
                                        }
                                        if (i12 > 0) {
                                            j -= (1 << ((i17 * 7) + 6)) - 1;
                                        }
                                    } else {
                                        i17++;
                                        i6 = 1;
                                        b = com.flurry.android.Constants.UNKNOWN;
                                    }
                                }
                                if (j < -2147483648L || j > 2147483647L) {
                                    break;
                                }
                                int i20 = (int) j;
                                int[] iArr2 = this.f13958J;
                                if (i12 != 0) {
                                    i20 += iArr2[i12 - 1];
                                }
                                iArr2[i12] = i20;
                                i14 += this.f13958J[i12];
                                i12++;
                                i5 = 0;
                                i6 = 1;
                                b = com.flurry.android.Constants.UNKNOWN;
                            } else {
                                throw new ParserException("No valid varint length mask found");
                            }
                        }
                    } else {
                        throw new ParserException("Unexpected lacing value: " + i7);
                    }
                } else {
                    throw new ParserException("Lacing only supported in SimpleBlocks.");
                }
                c = 1;
                byte[] bArr = this.f13980g.f16474a;
                this.f13954F = this.f13949A + m8233a((bArr[c] & com.flurry.android.Constants.UNKNOWN) | (bArr[0] << 8));
                this.f13961M = ((cVar.f14022d == 2 || (i == 163 && (this.f13980g.f16474a[2] & 128) == 128)) ? 1 : 0) | ((this.f13980g.f16474a[2] & 8) == 8 ? Integer.MIN_VALUE : 0);
                this.f13953E = 2;
                this.f13956H = 0;
            }
            if (i == 163) {
                while (true) {
                    int i21 = this.f13956H;
                    if (i21 < this.f13957I) {
                        m8230a(hVar, cVar, this.f13958J[i21]);
                        m8226a(cVar, this.f13954F + ((this.f13956H * cVar.f14023e) / 1000));
                        this.f13956H++;
                    } else {
                        this.f13953E = 0;
                        return;
                    }
                }
            } else {
                m8230a(hVar, cVar, this.f13958J[0]);
            }
        } else if (i == 16981) {
            C4419c cVar2 = this.f13993t;
            cVar2.f14025g = new byte[i2];
            hVar.readFully(cVar2.f14025g, 0, i2);
        } else if (i == 18402) {
            byte[] bArr2 = new byte[i2];
            hVar.readFully(bArr2, 0, i2);
            this.f13993t.f14026h = new TrackOutput.C4411a(1, bArr2, 0, 0);
        } else if (i == 21419) {
            Arrays.fill(this.f13982i.f16474a, (byte) 0);
            hVar.readFully(this.f13982i.f16474a, 4 - i2, i2);
            this.f13982i.m6115e(0);
            this.f13995v = (int) this.f13982i.m6096w();
        } else if (i == 25506) {
            C4419c cVar3 = this.f13993t;
            cVar3.f14027i = new byte[i2];
            hVar.readFully(cVar3.f14027i, 0, i2);
        } else if (i == 30322) {
            C4419c cVar4 = this.f13993t;
            cVar4.f14034p = new byte[i2];
            hVar.readFully(cVar4.f14034p, 0, i2);
        } else {
            throw new ParserException("Unexpected id: " + i);
        }
    }

    /* renamed from: a */
    public final void m8226a(C4419c cVar, long j) {
        C4420d dVar = cVar.f14013M;
        if (dVar != null) {
            dVar.m8198a(cVar, j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f14020b)) {
                m8225a(cVar, "%02d:%02d:%02d,%03d", 19, 1000L, f13944a0);
            } else if ("S_TEXT/ASS".equals(cVar.f14020b)) {
                m8225a(cVar, "%01d:%02d:%02d:%02d", 21, 10000L, f13947d0);
            }
            cVar.f14017Q.mo7426a(j, this.f13961M, this.f13970V, 0, cVar.f14026h);
        }
        this.f13971W = true;
        m8221b();
    }

    /* renamed from: a */
    public final void m8232a(ExtractorInput hVar, int i) throws IOException, InterruptedException {
        if (this.f13980g.m6118d() < i) {
            if (this.f13980g.m6122b() < i) {
                ParsableByteArray vVar = this.f13980g;
                byte[] bArr = vVar.f16474a;
                vVar.m6124a(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i)), this.f13980g.m6118d());
            }
            ParsableByteArray vVar2 = this.f13980g;
            hVar.readFully(vVar2.f16474a, vVar2.m6118d(), i - this.f13980g.m6118d());
            this.f13980g.m6117d(i);
        }
    }

    /* renamed from: a */
    public final void m8230a(ExtractorInput hVar, C4419c cVar, int i) throws IOException, InterruptedException {
        int i2;
        if ("S_TEXT/UTF8".equals(cVar.f14020b)) {
            m8229a(hVar, f13943Z, i);
        } else if ("S_TEXT/ASS".equals(cVar.f14020b)) {
            m8229a(hVar, f13946c0, i);
        } else {
            TrackOutput qVar = cVar.f14017Q;
            boolean z = true;
            if (!this.f13963O) {
                if (cVar.f14024f) {
                    this.f13961M &= -1073741825;
                    int i3 = 128;
                    if (!this.f13964P) {
                        hVar.readFully(this.f13980g.f16474a, 0, 1);
                        this.f13962N++;
                        byte[] bArr = this.f13980g.f16474a;
                        if ((bArr[0] & 128) != 128) {
                            this.f13967S = bArr[0];
                            this.f13964P = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    if ((this.f13967S & 1) == 1) {
                        boolean z2 = (this.f13967S & 2) == 2;
                        this.f13961M |= AntiCollisionHashMap.MAXIMUM_CAPACITY;
                        if (!this.f13965Q) {
                            hVar.readFully(this.f13985l.f16474a, 0, 8);
                            this.f13962N += 8;
                            this.f13965Q = true;
                            byte[] bArr2 = this.f13980g.f16474a;
                            if (!z2) {
                                i3 = 0;
                            }
                            bArr2[0] = (byte) (i3 | 8);
                            this.f13980g.m6115e(0);
                            qVar.mo7421a(this.f13980g, 1);
                            this.f13970V++;
                            this.f13985l.m6115e(0);
                            qVar.mo7421a(this.f13985l, 8);
                            this.f13970V += 8;
                        }
                        if (z2) {
                            if (!this.f13966R) {
                                hVar.readFully(this.f13980g.f16474a, 0, 1);
                                this.f13962N++;
                                this.f13980g.m6115e(0);
                                this.f13968T = this.f13980g.m6098u();
                                this.f13966R = true;
                            }
                            int i4 = this.f13968T * 4;
                            this.f13980g.m6119c(i4);
                            hVar.readFully(this.f13980g.f16474a, 0, i4);
                            this.f13962N += i4;
                            short s = (short) ((this.f13968T / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.f13987n;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.f13987n = ByteBuffer.allocate(i5);
                            }
                            this.f13987n.position(0);
                            this.f13987n.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.f13968T;
                                if (i6 >= i2) {
                                    break;
                                }
                                int y = this.f13980g.m6094y();
                                if (i6 % 2 == 0) {
                                    this.f13987n.putShort((short) (y - i7));
                                } else {
                                    this.f13987n.putInt(y - i7);
                                }
                                i6++;
                                i7 = y;
                            }
                            int i8 = (i - this.f13962N) - i7;
                            if (i2 % 2 == 1) {
                                this.f13987n.putInt(i8);
                            } else {
                                this.f13987n.putShort((short) i8);
                                this.f13987n.putInt(0);
                            }
                            this.f13986m.m6124a(this.f13987n.array(), i5);
                            qVar.mo7421a(this.f13986m, i5);
                            this.f13970V += i5;
                        }
                    }
                } else {
                    byte[] bArr3 = cVar.f14025g;
                    if (bArr3 != null) {
                        this.f13983j.m6124a(bArr3, bArr3.length);
                    }
                }
                this.f13963O = true;
            }
            int d = i + this.f13983j.m6118d();
            if (!"V_MPEG4/ISO/AVC".equals(cVar.f14020b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f14020b)) {
                if (cVar.f14013M != null) {
                    if (this.f13983j.m6118d() != 0) {
                        z = false;
                    }
                    Assertions.m6341b(z);
                    cVar.f14013M.m8200a(hVar, this.f13961M, d);
                }
                while (true) {
                    int i9 = this.f13962N;
                    if (i9 >= d) {
                        break;
                    }
                    m8231a(hVar, qVar, d - i9);
                }
            } else {
                byte[] bArr4 = this.f13979f.f16474a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i10 = cVar.f14018R;
                int i11 = 4 - i10;
                while (this.f13962N < d) {
                    int i12 = this.f13969U;
                    if (i12 == 0) {
                        m8228a(hVar, bArr4, i11, i10);
                        this.f13979f.m6115e(0);
                        this.f13969U = this.f13979f.m6094y();
                        this.f13978e.m6115e(0);
                        qVar.mo7421a(this.f13978e, 4);
                        this.f13970V += 4;
                    } else {
                        this.f13969U = i12 - m8231a(hVar, qVar, i12);
                    }
                }
            }
            if ("A_VORBIS".equals(cVar.f14020b)) {
                this.f13981h.m6115e(0);
                qVar.mo7421a(this.f13981h, 4);
                this.f13970V += 4;
            }
        }
    }

    /* renamed from: a */
    public final void m8229a(ExtractorInput hVar, byte[] bArr, int i) throws IOException, InterruptedException {
        int length = bArr.length + i;
        if (this.f13984k.m6122b() < length) {
            this.f13984k.f16474a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.f13984k.f16474a, 0, bArr.length);
        }
        hVar.readFully(this.f13984k.f16474a, bArr.length, i);
        this.f13984k.m6119c(length);
    }

    /* renamed from: a */
    public final void m8225a(C4419c cVar, String str, int i, long j, byte[] bArr) {
        m8223a(this.f13984k.f16474a, this.f13955G, str, i, j, bArr);
        TrackOutput qVar = cVar.f14017Q;
        ParsableByteArray vVar = this.f13984k;
        qVar.mo7421a(vVar, vVar.m6118d());
        this.f13970V += this.f13984k.m6118d();
    }

    /* renamed from: a */
    public static void m8223a(byte[] bArr, long j, String str, int i, long j2, byte[] bArr2) {
        byte[] bArr3;
        byte[] bArr4;
        if (j == -9223372036854775807L) {
            bArr4 = bArr2;
            bArr3 = bArr4;
        } else {
            int i2 = (int) (j / 3600000000L);
            long j3 = j - ((i2 * TimeUtils.SECONDS_PER_HOUR) * 1000000);
            int i3 = (int) (j3 / 60000000);
            long j4 = j3 - ((i3 * 60) * 1000000);
            int i4 = (int) (j4 / 1000000);
            bArr3 = C4643i0.m6231c(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (i4 * 1000000)) / j2))));
            bArr4 = bArr2;
        }
        System.arraycopy(bArr3, 0, bArr, i, bArr4.length);
    }

    /* renamed from: a */
    public final void m8228a(ExtractorInput hVar, byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int min = Math.min(i2, this.f13983j.m6129a());
        hVar.readFully(bArr, i + min, i2 - min);
        if (min > 0) {
            this.f13983j.m6123a(bArr, i, min);
        }
        this.f13962N += i2;
    }

    /* renamed from: a */
    public final int m8231a(ExtractorInput hVar, TrackOutput qVar, int i) throws IOException, InterruptedException {
        int i2;
        int a = this.f13983j.m6129a();
        if (a > 0) {
            i2 = Math.min(i, a);
            qVar.mo7421a(this.f13983j, i2);
        } else {
            i2 = qVar.mo7423a(hVar, i, false);
        }
        this.f13962N += i2;
        this.f13970V += i2;
        return i2;
    }

    /* renamed from: a */
    public final SeekMap m8240a() {
        LongArray pVar;
        LongArray pVar2;
        if (this.f13989p == -1 || this.f13992s == -9223372036854775807L || (pVar = this.f13950B) == null || pVar.m6181a() == 0 || (pVar2 = this.f13951C) == null || pVar2.m6181a() != this.f13950B.m6181a()) {
            this.f13950B = null;
            this.f13951C = null;
            return new SeekMap.C4410b(this.f13992s);
        }
        int a = this.f13950B.m6181a();
        int[] iArr = new int[a];
        long[] jArr = new long[a];
        long[] jArr2 = new long[a];
        long[] jArr3 = new long[a];
        int i = 0;
        for (int i2 = 0; i2 < a; i2++) {
            jArr3[i2] = this.f13950B.m6180a(i2);
            jArr[i2] = this.f13989p + this.f13951C.m6180a(i2);
        }
        while (true) {
            int i3 = a - 1;
            if (i < i3) {
                int i4 = i + 1;
                iArr[i] = (int) (jArr[i4] - jArr[i]);
                jArr2[i] = jArr3[i4] - jArr3[i];
                i = i4;
            } else {
                iArr[i3] = (int) ((this.f13989p + this.f13988o) - jArr[i3]);
                jArr2[i3] = this.f13992s - jArr3[i3];
                this.f13950B = null;
                this.f13951C = null;
                return new ChunkIndex(iArr, jArr, jArr2, jArr3);
            }
        }
    }

    /* renamed from: a */
    public final boolean m8227a(PositionHolder nVar, long j) {
        if (this.f13997x) {
            this.f13999z = j;
            nVar.f13873a = this.f13998y;
            this.f13997x = false;
            return true;
        }
        if (this.f13994u) {
            long j2 = this.f13999z;
            if (j2 != -1) {
                nVar.f13873a = j2;
                this.f13999z = -1L;
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final long m8233a(long j) throws ParserException {
        long j2 = this.f13990q;
        if (j2 != -9223372036854775807L) {
            return C4643i0.m6232c(j, j2, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    /* renamed from: a */
    public static boolean m8224a(String str) {
        return "V_VP8".equals(str) || "V_VP9".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "V_THEORA".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L2".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str) || "S_DVBSUB".equals(str);
    }

    /* renamed from: a */
    public static int[] m8222a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }
}
