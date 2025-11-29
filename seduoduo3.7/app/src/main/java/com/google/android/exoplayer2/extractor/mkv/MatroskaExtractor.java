package com.google.android.exoplayer2.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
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
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.collect.ImmutableList;
import com.lody.virtual.remote.InstalledAppInfo;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import p013c.p017b.p018a.p019a.p024e.p028d.C0877a;

/* loaded from: classes.dex */
public class MatroskaExtractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15228a = C0877a.f6760a;

    /* renamed from: b */
    public static final byte[] f15229b = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: c */
    public static final byte[] f15230c = Util.m25278c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: d */
    public static final byte[] f15231d = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: e */
    public static final UUID f15232e = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: f */
    public static final Map<String, Integer> f15233f;
    @Nullable

    /* renamed from: A */
    public Track f15234A;

    /* renamed from: B */
    public boolean f15235B;

    /* renamed from: C */
    public int f15236C;

    /* renamed from: D */
    public long f15237D;

    /* renamed from: E */
    public boolean f15238E;

    /* renamed from: F */
    public long f15239F;

    /* renamed from: G */
    public long f15240G;

    /* renamed from: H */
    public long f15241H;
    @Nullable

    /* renamed from: I */
    public LongArray f15242I;
    @Nullable

    /* renamed from: J */
    public LongArray f15243J;

    /* renamed from: K */
    public boolean f15244K;

    /* renamed from: L */
    public boolean f15245L;

    /* renamed from: M */
    public int f15246M;

    /* renamed from: N */
    public long f15247N;

    /* renamed from: O */
    public long f15248O;

    /* renamed from: P */
    public int f15249P;

    /* renamed from: Q */
    public int f15250Q;

    /* renamed from: R */
    public int[] f15251R;

    /* renamed from: S */
    public int f15252S;

    /* renamed from: T */
    public int f15253T;

    /* renamed from: U */
    public int f15254U;

    /* renamed from: V */
    public int f15255V;

    /* renamed from: W */
    public boolean f15256W;

    /* renamed from: X */
    public int f15257X;

    /* renamed from: Y */
    public int f15258Y;

    /* renamed from: Z */
    public int f15259Z;

    /* renamed from: aa */
    public boolean f15260aa;

    /* renamed from: ba */
    public boolean f15261ba;

    /* renamed from: ca */
    public boolean f15262ca;

    /* renamed from: da */
    public int f15263da;

    /* renamed from: ea */
    public byte f15264ea;

    /* renamed from: fa */
    public boolean f15265fa;

    /* renamed from: g */
    public final EbmlReader f15266g;

    /* renamed from: ga */
    public ExtractorOutput f15267ga;

    /* renamed from: h */
    public final VarintReader f15268h;

    /* renamed from: i */
    public final SparseArray<Track> f15269i;

    /* renamed from: j */
    public final boolean f15270j;

    /* renamed from: k */
    public final ParsableByteArray f15271k;

    /* renamed from: l */
    public final ParsableByteArray f15272l;

    /* renamed from: m */
    public final ParsableByteArray f15273m;

    /* renamed from: n */
    public final ParsableByteArray f15274n;

    /* renamed from: o */
    public final ParsableByteArray f15275o;

    /* renamed from: p */
    public final ParsableByteArray f15276p;

    /* renamed from: q */
    public final ParsableByteArray f15277q;

    /* renamed from: r */
    public final ParsableByteArray f15278r;

    /* renamed from: s */
    public final ParsableByteArray f15279s;

    /* renamed from: t */
    public final ParsableByteArray f15280t;

    /* renamed from: u */
    public ByteBuffer f15281u;

    /* renamed from: v */
    public long f15282v;

    /* renamed from: w */
    public long f15283w;

    /* renamed from: x */
    public long f15284x;

    /* renamed from: y */
    public long f15285y;

    /* renamed from: z */
    public long f15286z;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* loaded from: classes.dex */
    private final class InnerEbmlProcessor implements EbmlProcessor {
        public InnerEbmlProcessor() {
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        /* renamed from: a */
        public void mo29184a(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.m29216a(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        /* renamed from: b */
        public int mo29182b(int i) {
            return MatroskaExtractor.this.m29192e(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        /* renamed from: c */
        public boolean mo29181c(int i) {
            return MatroskaExtractor.this.m29190f(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        /* renamed from: a */
        public void mo29188a(int i) throws ParserException {
            MatroskaExtractor.this.m29196c(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        /* renamed from: a */
        public void mo29185a(int i, long j) throws ParserException {
            MatroskaExtractor.this.m29217a(i, j);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        /* renamed from: a */
        public void mo29187a(int i, double d) throws ParserException {
            MatroskaExtractor.this.m29219a(i, d);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        /* renamed from: a */
        public void mo29183a(int i, String str) throws ParserException {
            MatroskaExtractor.this.m29215a(i, str);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        /* renamed from: a */
        public void mo29186a(int i, int i2, ExtractorInput extractorInput) throws IOException {
            MatroskaExtractor.this.m29218a(i, i2, extractorInput);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Track {

        /* renamed from: A */
        public int f15287A;

        /* renamed from: B */
        public int f15288B;

        /* renamed from: C */
        public int f15289C;

        /* renamed from: D */
        public float f15290D;

        /* renamed from: E */
        public float f15291E;

        /* renamed from: F */
        public float f15292F;

        /* renamed from: G */
        public float f15293G;

        /* renamed from: H */
        public float f15294H;

        /* renamed from: I */
        public float f15295I;

        /* renamed from: J */
        public float f15296J;

        /* renamed from: K */
        public float f15297K;

        /* renamed from: L */
        public float f15298L;

        /* renamed from: M */
        public float f15299M;

        /* renamed from: N */
        public byte[] f15300N;

        /* renamed from: O */
        public int f15301O;

        /* renamed from: P */
        public int f15302P;

        /* renamed from: Q */
        public int f15303Q;

        /* renamed from: R */
        public long f15304R;

        /* renamed from: S */
        public long f15305S;

        /* renamed from: T */
        public TrueHdSampleRechunker f15306T;

        /* renamed from: U */
        public boolean f15307U;

        /* renamed from: V */
        public boolean f15308V;

        /* renamed from: W */
        public String f15309W;

        /* renamed from: X */
        public TrackOutput f15310X;

        /* renamed from: Y */
        public int f15311Y;

        /* renamed from: a */
        public String f15312a;

        /* renamed from: b */
        public String f15313b;

        /* renamed from: c */
        public int f15314c;

        /* renamed from: d */
        public int f15315d;

        /* renamed from: e */
        public int f15316e;

        /* renamed from: f */
        public int f15317f;

        /* renamed from: g */
        public int f15318g;

        /* renamed from: h */
        public boolean f15319h;

        /* renamed from: i */
        public byte[] f15320i;

        /* renamed from: j */
        public TrackOutput.CryptoData f15321j;

        /* renamed from: k */
        public byte[] f15322k;

        /* renamed from: l */
        public DrmInitData f15323l;

        /* renamed from: m */
        public int f15324m;

        /* renamed from: n */
        public int f15325n;

        /* renamed from: o */
        public int f15326o;

        /* renamed from: p */
        public int f15327p;

        /* renamed from: q */
        public int f15328q;

        /* renamed from: r */
        public int f15329r;

        /* renamed from: s */
        public float f15330s;

        /* renamed from: t */
        public float f15331t;

        /* renamed from: u */
        public float f15332u;

        /* renamed from: v */
        public byte[] f15333v;

        /* renamed from: w */
        public int f15334w;

        /* renamed from: x */
        public boolean f15335x;

        /* renamed from: y */
        public int f15336y;

        /* renamed from: z */
        public int f15337z;

        public Track() {
            this.f15324m = -1;
            this.f15325n = -1;
            this.f15326o = -1;
            this.f15327p = -1;
            this.f15328q = 0;
            this.f15329r = -1;
            this.f15330s = 0.0f;
            this.f15331t = 0.0f;
            this.f15332u = 0.0f;
            this.f15333v = null;
            this.f15334w = -1;
            this.f15335x = false;
            this.f15336y = -1;
            this.f15337z = -1;
            this.f15287A = -1;
            this.f15288B = 1000;
            this.f15289C = 200;
            this.f15290D = -1.0f;
            this.f15291E = -1.0f;
            this.f15292F = -1.0f;
            this.f15293G = -1.0f;
            this.f15294H = -1.0f;
            this.f15295I = -1.0f;
            this.f15296J = -1.0f;
            this.f15297K = -1.0f;
            this.f15298L = -1.0f;
            this.f15299M = -1.0f;
            this.f15301O = 1;
            this.f15302P = -1;
            this.f15303Q = 8000;
            this.f15304R = 0L;
            this.f15305S = 0L;
            this.f15308V = true;
            this.f15309W = "eng";
        }

        /* renamed from: c */
        public void m29169c() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.f15306T;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m29165a(this);
            }
        }

        /* renamed from: d */
        public void m29168d() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.f15306T;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m29167a();
            }
        }

        @Nullable
        /* renamed from: b */
        public final byte[] m29172b() {
            if (this.f15290D == -1.0f || this.f15291E == -1.0f || this.f15292F == -1.0f || this.f15293G == -1.0f || this.f15294H == -1.0f || this.f15295I == -1.0f || this.f15296J == -1.0f || this.f15297K == -1.0f || this.f15298L == -1.0f || this.f15299M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            order.put((byte) 0);
            order.putShort((short) ((this.f15290D * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f15291E * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f15292F * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f15293G * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f15294H * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f15295I * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f15296J * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f15297K * 50000.0f) + 0.5f));
            order.putShort((short) (this.f15298L + 0.5f));
            order.putShort((short) (this.f15299M + 0.5f));
            order.putShort((short) this.f15288B);
            order.putShort((short) this.f15289C);
            return bArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        public void m29179a(ExtractorOutput extractorOutput, int i) throws ParserException {
            char c;
            String str;
            List<byte[]> list;
            String str2;
            int i2;
            int i3;
            DolbyVisionConfig a;
            List<byte[]> singletonList;
            String str3;
            List<byte[]> list2;
            String str4;
            String str5;
            String str6 = this.f15313b;
            int i4 = 2;
            int i5 = 4;
            int i6 = 0;
            switch (str6.hashCode()) {
                case -2095576542:
                    if (str6.equals("V_MPEG4/ISO/AP")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -2095575984:
                    if (str6.equals("V_MPEG4/ISO/SP")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -1985379776:
                    if (str6.equals("A_MS/ACM")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case -1784763192:
                    if (str6.equals("A_TRUEHD")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case -1730367663:
                    if (str6.equals("A_VORBIS")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641358:
                    if (str6.equals("A_MPEG/L2")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641357:
                    if (str6.equals("A_MPEG/L3")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case -1373388978:
                    if (str6.equals("V_MS/VFW/FOURCC")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -933872740:
                    if (str6.equals("S_DVBSUB")) {
                        c = 31;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363189:
                    if (str6.equals("V_MPEG4/ISO/ASP")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363109:
                    if (str6.equals("V_MPEG4/ISO/AVC")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -425012669:
                    if (str6.equals("S_VOBSUB")) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                case -356037306:
                    if (str6.equals("A_DTS/LOSSLESS")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 62923557:
                    if (str6.equals("A_AAC")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 62923603:
                    if (str6.equals("A_AC3")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 62927045:
                    if (str6.equals("A_DTS")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 82318131:
                    if (str6.equals("V_AV1")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338133:
                    if (str6.equals("V_VP8")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338134:
                    if (str6.equals("V_VP9")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 99146302:
                    if (str6.equals("S_HDMV/PGS")) {
                        c = 30;
                        break;
                    }
                    c = 65535;
                    break;
                case 444813526:
                    if (str6.equals("V_THEORA")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 542569478:
                    if (str6.equals("A_DTS/EXPRESS")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 635596514:
                    if (str6.equals("A_PCM/FLOAT/IEEE")) {
                        c = 26;
                        break;
                    }
                    c = 65535;
                    break;
                case 725948237:
                    if (str6.equals("A_PCM/INT/BIG")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 725957860:
                    if (str6.equals("A_PCM/INT/LIT")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 738597099:
                    if (str6.equals("S_TEXT/ASS")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case 855502857:
                    if (str6.equals("V_MPEGH/ISO/HEVC")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1422270023:
                    if (str6.equals("S_TEXT/UTF8")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 1809237540:
                    if (str6.equals("V_MPEG2")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950749482:
                    if (str6.equals("A_EAC3")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950789798:
                    if (str6.equals("A_FLAC")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951062397:
                    if (str6.equals("A_OPUS")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            int i7 = 4096;
            ColorInfo colorInfo = null;
            switch (c) {
                case 0:
                    str2 = "video/x-vnd.on2.vp8";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 1:
                    str2 = "video/x-vnd.on2.vp9";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 2:
                    str2 = "video/av01";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 3:
                    str2 = "video/mpeg2";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 4:
                case 5:
                case 6:
                    byte[] bArr = this.f15322k;
                    singletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str3 = "video/mp4v-es";
                    list = singletonList;
                    str2 = str3;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 7:
                    AvcConfig b = AvcConfig.m25252b(new ParsableByteArray(m29174a(this.f15313b)));
                    list2 = b.f19592a;
                    this.f15311Y = b.f19593b;
                    str5 = b.f19597f;
                    str4 = "video/avc";
                    str = str5;
                    str2 = str4;
                    i7 = -1;
                    list = list2;
                    i5 = -1;
                    break;
                case '\b':
                    HevcConfig a2 = HevcConfig.m25191a(new ParsableByteArray(m29174a(this.f15313b)));
                    list2 = a2.f19665a;
                    this.f15311Y = a2.f19666b;
                    str5 = a2.f19667c;
                    str4 = "video/hevc";
                    str = str5;
                    str2 = str4;
                    i7 = -1;
                    list = list2;
                    i5 = -1;
                    break;
                case '\t':
                    Pair<String, List<byte[]>> a3 = m29175a(new ParsableByteArray(m29174a(this.f15313b)));
                    str3 = (String) a3.first;
                    singletonList = (List) a3.second;
                    list = singletonList;
                    str2 = str3;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case '\n':
                    str2 = "video/x-unknown";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 11:
                    list2 = m29173a(m29174a(this.f15313b));
                    str2 = "audio/vorbis";
                    str = null;
                    i7 = 8192;
                    list = list2;
                    i5 = -1;
                    break;
                case '\f':
                    list2 = new ArrayList<>(3);
                    list2.add(m29174a(this.f15313b));
                    list2.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f15304R).array());
                    list2.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f15305S).array());
                    str2 = "audio/opus";
                    str = null;
                    i7 = 5760;
                    list = list2;
                    i5 = -1;
                    break;
                case '\r':
                    list = Collections.singletonList(m29174a(this.f15313b));
                    AacUtil.Config a4 = AacUtil.m29906a(this.f15322k);
                    this.f15303Q = a4.f14520a;
                    this.f15301O = a4.f14521b;
                    str2 = "audio/mp4a-latm";
                    str = a4.f14522c;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 14:
                    str2 = "audio/mpeg-L2";
                    list = null;
                    str = null;
                    i5 = -1;
                    break;
                case 15:
                    str2 = "audio/mpeg";
                    list = null;
                    str = null;
                    i5 = -1;
                    break;
                case 16:
                    str2 = "audio/ac3";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 17:
                    str2 = "audio/eac3";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 18:
                    this.f15306T = new TrueHdSampleRechunker();
                    str2 = "audio/true-hd";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 19:
                case 20:
                    str2 = "audio/vnd.dts";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 21:
                    str2 = "audio/vnd.dts.hd";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 22:
                    singletonList = Collections.singletonList(m29174a(this.f15313b));
                    str3 = "audio/flac";
                    list = singletonList;
                    str2 = str3;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 23:
                    if (m29170b(new ParsableByteArray(m29174a(this.f15313b)))) {
                        i5 = Util.m25307b(this.f15302P);
                        if (i5 == 0) {
                            int i8 = this.f15302P;
                            StringBuilder sb = new StringBuilder("audio/x-unknown".length() + 60);
                            sb.append("Unsupported PCM bit depth: ");
                            sb.append(i8);
                            sb.append(". Setting mimeType to ");
                            sb.append("audio/x-unknown");
                            Log.m25592d("MatroskaExtractor", sb.toString());
                        }
                        str2 = "audio/raw";
                        list = null;
                        str = null;
                        i7 = -1;
                        break;
                    } else {
                        Log.m25592d("MatroskaExtractor", "audio/x-unknown".length() != 0 ? "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown") : new String("Non-PCM MS/ACM is unsupported. Setting mimeType to "));
                    }
                    list = null;
                    str = null;
                    str2 = "audio/x-unknown";
                    i5 = -1;
                    i7 = -1;
                case 24:
                    i5 = Util.m25307b(this.f15302P);
                    if (i5 == 0) {
                        int i9 = this.f15302P;
                        StringBuilder sb2 = new StringBuilder("audio/x-unknown".length() + 74);
                        sb2.append("Unsupported little endian PCM bit depth: ");
                        sb2.append(i9);
                        sb2.append(". Setting mimeType to ");
                        sb2.append("audio/x-unknown");
                        Log.m25592d("MatroskaExtractor", sb2.toString());
                        list = null;
                        str = null;
                        str2 = "audio/x-unknown";
                        i5 = -1;
                        i7 = -1;
                        break;
                    }
                    str2 = "audio/raw";
                    list = null;
                    str = null;
                    i7 = -1;
                case 25:
                    int i10 = this.f15302P;
                    if (i10 == 8) {
                        str2 = "audio/raw";
                        list = null;
                        str = null;
                        i5 = 3;
                        i7 = -1;
                        break;
                    } else if (i10 == 16) {
                        i5 = InstalledAppInfo.FLAG_XPOSED_MODULE;
                        str2 = "audio/raw";
                        list = null;
                        str = null;
                        i7 = -1;
                    } else {
                        StringBuilder sb3 = new StringBuilder("audio/x-unknown".length() + 71);
                        sb3.append("Unsupported big endian PCM bit depth: ");
                        sb3.append(i10);
                        sb3.append(". Setting mimeType to ");
                        sb3.append("audio/x-unknown");
                        Log.m25592d("MatroskaExtractor", sb3.toString());
                        list = null;
                        str = null;
                        str2 = "audio/x-unknown";
                        i5 = -1;
                        i7 = -1;
                    }
                case 26:
                    int i11 = this.f15302P;
                    if (i11 != 32) {
                        StringBuilder sb4 = new StringBuilder("audio/x-unknown".length() + 75);
                        sb4.append("Unsupported floating point PCM bit depth: ");
                        sb4.append(i11);
                        sb4.append(". Setting mimeType to ");
                        sb4.append("audio/x-unknown");
                        Log.m25592d("MatroskaExtractor", sb4.toString());
                        list = null;
                        str = null;
                        str2 = "audio/x-unknown";
                        i5 = -1;
                        i7 = -1;
                        break;
                    }
                    str2 = "audio/raw";
                    list = null;
                    str = null;
                    i7 = -1;
                case 27:
                    str2 = "application/x-subrip";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 28:
                    list = ImmutableList.m18425a(MatroskaExtractor.f15230c, m29174a(this.f15313b));
                    str2 = "text/x-ssa";
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 29:
                    singletonList = ImmutableList.m18417b(m29174a(this.f15313b));
                    str3 = "application/vobsub";
                    list = singletonList;
                    str2 = str3;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 30:
                    str2 = "application/pgs";
                    list = null;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                case 31:
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(m29174a(this.f15313b), 0, bArr2, 0, 4);
                    singletonList = ImmutableList.m18417b(bArr2);
                    str3 = "application/dvbsubs";
                    list = singletonList;
                    str2 = str3;
                    str = null;
                    i5 = -1;
                    i7 = -1;
                    break;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
            byte[] bArr3 = this.f15300N;
            if (!(bArr3 == null || (a = DolbyVisionConfig.m25213a(new ParsableByteArray(bArr3))) == null)) {
                str = a.f19640c;
                str2 = "video/dolby-vision";
            }
            int i12 = (this.f15308V ? 1 : 0) | 0 | (this.f15307U ? 2 : 0);
            Format.Builder builder = new Format.Builder();
            if (MimeTypes.m25567k(str2)) {
                i4 = 1;
                builder.m30515c(this.f15301O).m30491m(this.f15303Q).m30499i(i5);
            } else if (MimeTypes.m25564n(str2)) {
                if (this.f15328q == 0) {
                    int i13 = this.f15326o;
                    if (i13 == -1) {
                        i13 = this.f15324m;
                    }
                    this.f15326o = i13;
                    int i14 = this.f15327p;
                    if (i14 == -1) {
                        i14 = this.f15325n;
                    }
                    this.f15327p = i14;
                }
                float f = -1.0f;
                if (!(this.f15326o == -1 || (i3 = this.f15327p) == -1)) {
                    f = (this.f15325n * i2) / (this.f15324m * i3);
                }
                if (this.f15335x) {
                    colorInfo = new ColorInfo(this.f15336y, this.f15287A, this.f15337z, m29172b());
                }
                int intValue = (this.f15312a == null || !MatroskaExtractor.f15233f.containsKey(this.f15312a)) ? -1 : ((Integer) MatroskaExtractor.f15233f.get(this.f15312a)).intValue();
                if (this.f15329r == 0 && Float.compare(this.f15330s, 0.0f) == 0 && Float.compare(this.f15331t, 0.0f) == 0) {
                    if (Float.compare(this.f15332u, 0.0f) != 0) {
                        if (Float.compare(this.f15331t, 90.0f) == 0) {
                            i6 = 90;
                        } else if (Float.compare(this.f15331t, -180.0f) == 0 || Float.compare(this.f15331t, 180.0f) == 0) {
                            i6 = 180;
                        } else if (Float.compare(this.f15331t, -90.0f) == 0) {
                            i6 = 270;
                        }
                    }
                    builder.m30485p(this.f15324m).m30506f(this.f15325n).m30519b(f).m30493l(i6).m30520a(this.f15333v).m30487o(this.f15334w).m30524a(colorInfo);
                }
                i6 = intValue;
                builder.m30485p(this.f15324m).m30506f(this.f15325n).m30519b(f).m30493l(i6).m30520a(this.f15333v).m30487o(this.f15334w).m30524a(colorInfo);
            } else if ("application/x-subrip".equals(str2) || "text/x-ssa".equals(str2) || "application/vobsub".equals(str2) || "application/pgs".equals(str2) || "application/dvbsubs".equals(str2)) {
                i4 = 3;
            } else {
                throw new ParserException("Unexpected MIME type.");
            }
            if (this.f15312a != null && !MatroskaExtractor.f15233f.containsKey(this.f15312a)) {
                builder.m30510d(this.f15312a);
            }
            Format a5 = builder.m30503g(i).m30504f(str2).m30501h(i7).m30507e(this.f15309W).m30489n(i12).m30521a(list).m30522a(str).m30526a(this.f15323l).m30531a();
            this.f15310X = extractorOutput.mo27185a(this.f15314c, i4);
            this.f15310X.mo27492a(a5);
        }

        /* renamed from: b */
        public static boolean m29170b(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int r = parsableByteArray.m25486r();
                if (r == 1) {
                    return true;
                }
                if (r != 65534) {
                    return false;
                }
                parsableByteArray.m25499f(24);
                if (parsableByteArray.m25485s() == MatroskaExtractor.f15232e.getMostSignificantBits()) {
                    if (parsableByteArray.m25485s() == MatroskaExtractor.f15232e.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }

        /* renamed from: a */
        public static Pair<String, List<byte[]>> m29175a(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.m25497g(16);
                long p = parsableByteArray.m25488p();
                if (p == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (p == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (p == 826496599) {
                    byte[] c = parsableByteArray.m25506c();
                    for (int d = parsableByteArray.m25504d() + 20; d < c.length - 4; d++) {
                        if (c[d] == 0 && c[d + 1] == 0 && c[d + 2] == 1 && c[d + 3] == 15) {
                            return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(c, d, c.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                Log.m25592d("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>("video/x-unknown", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        /* renamed from: a */
        public static List<byte[]> m29173a(byte[] bArr) throws ParserException {
            try {
                if (bArr[0] == 2) {
                    int i = 1;
                    int i2 = 0;
                    while ((bArr[i] & 255) == 255) {
                        i2 += 255;
                        i++;
                    }
                    int i3 = i + 1;
                    int i4 = i2 + (bArr[i] & 255);
                    int i5 = 0;
                    while ((bArr[i3] & 255) == 255) {
                        i5 += 255;
                        i3++;
                    }
                    int i6 = i3 + 1;
                    int i7 = i5 + (bArr[i3] & 255);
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

        /* renamed from: a */
        public final void m29180a() {
            Assertions.m25717a(this.f15310X);
        }

        /* renamed from: a */
        public final byte[] m29174a(String str) throws ParserException {
            byte[] bArr = this.f15322k;
            if (bArr != null) {
                return bArr;
            }
            String valueOf = String.valueOf(str);
            throw new ParserException(valueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(valueOf) : new String("Missing CodecPrivate for codec "));
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", 180);
        hashMap.put("htc_video_rotA-270", 270);
        f15233f = Collections.unmodifiableMap(hashMap);
    }

    public MatroskaExtractor() {
        this(0);
    }

    /* renamed from: f */
    public static /* synthetic */ Extractor[] m29191f() {
        return new Extractor[]{new MatroskaExtractor()};
    }

    /* renamed from: d */
    public final Track m29194d(int i) throws ParserException {
        m29198b(i);
        return this.f15234A;
    }

    /* renamed from: e */
    public final int m29193e() {
        int i = this.f15258Y;
        m29189g();
        return i;
    }

    @CallSuper
    /* renamed from: e */
    public int m29192e(int i) {
        switch (i) {
            case 131:
            case 136:
            case 155:
            case 159:
            case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6 /* 176 */:
            case 179:
            case 186:
            case TbsListener.ErrorCode.COPY_EXCEPTION /* 215 */:
            case TbsListener.ErrorCode.RENAME_FAIL /* 231 */:
            case TbsListener.ErrorCode.TPATCH_FAIL /* 238 */:
            case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
            case 251:
            case 16871:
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
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case TbsListener.ErrorCode.STARTDOWNLOAD_1 /* 160 */:
            case TbsListener.ErrorCode.STARTDOWNLOAD_7 /* 166 */:
            case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4 /* 174 */:
            case 183:
            case 187:
            case TbsListener.ErrorCode.EXCEED_INCR_UPDATE /* 224 */:
            case TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR /* 225 */:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case TbsListener.ErrorCode.STARTDOWNLOAD_2 /* 161 */:
            case TbsListener.ErrorCode.STARTDOWNLOAD_4 /* 163 */:
            case TbsListener.ErrorCode.STARTDOWNLOAD_6 /* 165 */:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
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
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    @CallSuper
    /* renamed from: f */
    public boolean m29190f(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    /* renamed from: g */
    public final void m29189g() {
        this.f15257X = 0;
        this.f15258Y = 0;
        this.f15259Z = 0;
        this.f15260aa = false;
        this.f15261ba = false;
        this.f15262ca = false;
        this.f15263da = 0;
        this.f15264ea = (byte) 0;
        this.f15265fa = false;
        this.f15276p.m25503d(0);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TrueHdSampleRechunker {

        /* renamed from: a */
        public final byte[] f15338a = new byte[10];

        /* renamed from: b */
        public boolean f15339b;

        /* renamed from: c */
        public int f15340c;

        /* renamed from: d */
        public long f15341d;

        /* renamed from: e */
        public int f15342e;

        /* renamed from: f */
        public int f15343f;

        /* renamed from: g */
        public int f15344g;

        /* renamed from: a */
        public void m29167a() {
            this.f15339b = false;
            this.f15340c = 0;
        }

        /* renamed from: a */
        public void m29166a(ExtractorInput extractorInput) throws IOException {
            if (!this.f15339b) {
                extractorInput.mo29322b(this.f15338a, 0, 10);
                extractorInput.mo29319e();
                if (Ac3Util.m29896b(this.f15338a) != 0) {
                    this.f15339b = true;
                }
            }
        }

        /* renamed from: a */
        public void m29164a(Track track, long j, int i, int i2, int i3) {
            if (this.f15339b) {
                int i4 = this.f15340c;
                this.f15340c = i4 + 1;
                if (i4 == 0) {
                    this.f15341d = j;
                    this.f15342e = i;
                    this.f15343f = 0;
                }
                this.f15343f += i2;
                this.f15344g = i3;
                if (this.f15340c >= 16) {
                    m29165a(track);
                }
            }
        }

        /* renamed from: a */
        public void m29165a(Track track) {
            if (this.f15340c > 0) {
                track.f15310X.mo27486a(this.f15341d, this.f15342e, this.f15343f, this.f15344g, track.f15321j);
                this.f15340c = 0;
            }
        }
    }

    public MatroskaExtractor(int i) {
        this(new DefaultEbmlReader(), i);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public final boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        return new Sniffer().m29162b(extractorInput);
    }

    /* renamed from: b */
    public final void m29198b(int i) throws ParserException {
        if (this.f15234A == null) {
            StringBuilder sb = new StringBuilder(43);
            sb.append("Element ");
            sb.append(i);
            sb.append(" must be in a TrackEntry");
            throw new ParserException(sb.toString());
        }
    }

    @CallSuper
    /* renamed from: c */
    public void m29196c(int i) throws ParserException {
        m29195d();
        if (i != 160) {
            if (i == 174) {
                Track track = this.f15234A;
                Assertions.m25712b(track);
                Track track2 = track;
                String str = track2.f15313b;
                if (str != null) {
                    if (m29202a(str)) {
                        track2.m29179a(this.f15267ga, track2.f15314c);
                        this.f15269i.put(track2.f15314c, track2);
                    }
                    this.f15234A = null;
                    return;
                }
                throw new ParserException("CodecId is missing in TrackEntry element");
            } else if (i == 19899) {
                int i2 = this.f15236C;
                if (i2 != -1) {
                    long j = this.f15237D;
                    if (j != -1) {
                        if (i2 == 475249515) {
                            this.f15239F = j;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i == 25152) {
                m29198b(i);
                Track track3 = this.f15234A;
                if (track3.f15319h) {
                    TrackOutput.CryptoData cryptoData = track3.f15321j;
                    if (cryptoData != null) {
                        track3.f15323l = new DrmInitData(new DrmInitData.SchemeData(C2980C.f13728a, "video/webm", cryptoData.f15097b));
                        return;
                    }
                    throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                }
            } else if (i == 28032) {
                m29198b(i);
                Track track4 = this.f15234A;
                if (track4.f15319h && track4.f15320i != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
            } else if (i == 357149030) {
                if (this.f15284x == -9223372036854775807L) {
                    this.f15284x = 1000000L;
                }
                long j2 = this.f15285y;
                if (j2 != -9223372036854775807L) {
                    this.f15286z = m29214a(j2);
                }
            } else if (i != 374648427) {
                if (i == 475249515) {
                    if (!this.f15235B) {
                        this.f15267ga.mo27182a(m29203a(this.f15242I, this.f15243J));
                        this.f15235B = true;
                    }
                    this.f15242I = null;
                    this.f15243J = null;
                }
            } else if (this.f15269i.size() != 0) {
                this.f15267ga.mo27186a();
            } else {
                throw new ParserException("No valid tracks were found");
            }
        } else if (this.f15246M == 2) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f15250Q; i4++) {
                i3 += this.f15251R[i4];
            }
            Track track5 = this.f15269i.get(this.f15252S);
            track5.m29180a();
            int i5 = i3;
            int i6 = 0;
            while (i6 < this.f15250Q) {
                long j3 = this.f15247N + ((track5.f15316e * i6) / 1000);
                int i7 = this.f15254U;
                if (i6 == 0 && !this.f15256W) {
                    i7 |= 1;
                }
                int i8 = this.f15251R[i6];
                int i9 = i5 - i8;
                m29205a(track5, j3, i7, i8, i9);
                i6++;
                i5 = i9;
            }
            this.f15246M = 0;
        }
    }

    public MatroskaExtractor(EbmlReader ebmlReader, int i) {
        this.f15283w = -1L;
        this.f15284x = -9223372036854775807L;
        this.f15285y = -9223372036854775807L;
        this.f15286z = -9223372036854775807L;
        this.f15239F = -1L;
        this.f15240G = -1L;
        this.f15241H = -9223372036854775807L;
        this.f15266g = ebmlReader;
        this.f15266g.mo29222a(new InnerEbmlProcessor());
        this.f15270j = (i & 1) == 0;
        this.f15268h = new VarintReader();
        this.f15269i = new SparseArray<>();
        this.f15273m = new ParsableByteArray(4);
        this.f15274n = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.f15275o = new ParsableByteArray(4);
        this.f15271k = new ParsableByteArray(NalUnitUtil.f19495a);
        this.f15272l = new ParsableByteArray(4);
        this.f15276p = new ParsableByteArray();
        this.f15277q = new ParsableByteArray();
        this.f15278r = new ParsableByteArray(8);
        this.f15279s = new ParsableByteArray();
        this.f15280t = new ParsableByteArray();
        this.f15251R = new int[1];
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public final void mo27314a(ExtractorOutput extractorOutput) {
        this.f15267ga = extractorOutput;
    }

    /* renamed from: d */
    public final void m29195d() {
        Assertions.m25712b(this.f15267ga);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    @CallSuper
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        this.f15241H = -9223372036854775807L;
        this.f15246M = 0;
        this.f15266g.reset();
        this.f15268h.m29157b();
        m29189g();
        for (int i = 0; i < this.f15269i.size(); i++) {
            this.f15269i.valueAt(i).m29168d();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public final int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        this.f15245L = false;
        boolean z = true;
        while (z && !this.f15245L) {
            z = this.f15266g.mo29223a(extractorInput);
            if (z && m29207a(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.f15269i.size(); i++) {
            Track valueAt = this.f15269i.valueAt(i);
            valueAt.m29180a();
            valueAt.m29169c();
        }
        return -1;
    }

    @CallSuper
    /* renamed from: a */
    public void m29216a(int i, long j, long j2) throws ParserException {
        m29195d();
        if (i == 160) {
            this.f15256W = false;
        } else if (i == 174) {
            this.f15234A = new Track();
        } else if (i == 187) {
            this.f15244K = false;
        } else if (i == 19899) {
            this.f15236C = -1;
            this.f15237D = -1L;
        } else if (i == 20533) {
            m29194d(i).f15319h = true;
        } else if (i == 21968) {
            m29194d(i).f15335x = true;
        } else if (i == 25152) {
        } else {
            if (i == 408125543) {
                long j3 = this.f15283w;
                if (j3 == -1 || j3 == j) {
                    this.f15283w = j;
                    this.f15282v = j2;
                    return;
                }
                throw new ParserException("Multiple Segment elements not supported");
            } else if (i == 475249515) {
                this.f15242I = new LongArray();
                this.f15243J = new LongArray();
            } else if (i != 524531317 || this.f15235B) {
            } else {
                if (!this.f15270j || this.f15239F == -1) {
                    this.f15267ga.mo27182a(new SeekMap.Unseekable(this.f15286z));
                    this.f15235B = true;
                    return;
                }
                this.f15238E = true;
            }
        }
    }

    @CallSuper
    /* renamed from: a */
    public void m29217a(int i, long j) throws ParserException {
        if (i != 20529) {
            if (i != 20530) {
                boolean z = false;
                switch (i) {
                    case 131:
                        m29194d(i).f15315d = (int) j;
                        return;
                    case 136:
                        Track d = m29194d(i);
                        if (j == 1) {
                            z = true;
                        }
                        d.f15308V = z;
                        return;
                    case 155:
                        this.f15248O = m29214a(j);
                        return;
                    case 159:
                        m29194d(i).f15301O = (int) j;
                        return;
                    case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6 /* 176 */:
                        m29194d(i).f15324m = (int) j;
                        return;
                    case 179:
                        m29220a(i);
                        this.f15242I.m25589a(m29214a(j));
                        return;
                    case 186:
                        m29194d(i).f15325n = (int) j;
                        return;
                    case TbsListener.ErrorCode.COPY_EXCEPTION /* 215 */:
                        m29194d(i).f15314c = (int) j;
                        return;
                    case TbsListener.ErrorCode.RENAME_FAIL /* 231 */:
                        this.f15241H = m29214a(j);
                        return;
                    case TbsListener.ErrorCode.TPATCH_FAIL /* 238 */:
                        this.f15255V = (int) j;
                        return;
                    case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                        if (!this.f15244K) {
                            m29220a(i);
                            this.f15243J.m25589a(j);
                            this.f15244K = true;
                            return;
                        }
                        return;
                    case 251:
                        this.f15256W = true;
                        return;
                    case 16871:
                        m29194d(i).f15318g = (int) j;
                        return;
                    case 16980:
                        if (j != 3) {
                            StringBuilder sb = new StringBuilder(50);
                            sb.append("ContentCompAlgo ");
                            sb.append(j);
                            sb.append(" not supported");
                            throw new ParserException(sb.toString());
                        }
                        return;
                    case 17029:
                        if (j < 1 || j > 2) {
                            StringBuilder sb2 = new StringBuilder(53);
                            sb2.append("DocTypeReadVersion ");
                            sb2.append(j);
                            sb2.append(" not supported");
                            throw new ParserException(sb2.toString());
                        }
                        return;
                    case 17143:
                        if (j != 1) {
                            StringBuilder sb3 = new StringBuilder(50);
                            sb3.append("EBMLReadVersion ");
                            sb3.append(j);
                            sb3.append(" not supported");
                            throw new ParserException(sb3.toString());
                        }
                        return;
                    case 18401:
                        if (j != 5) {
                            StringBuilder sb4 = new StringBuilder(49);
                            sb4.append("ContentEncAlgo ");
                            sb4.append(j);
                            sb4.append(" not supported");
                            throw new ParserException(sb4.toString());
                        }
                        return;
                    case 18408:
                        if (j != 1) {
                            StringBuilder sb5 = new StringBuilder(56);
                            sb5.append("AESSettingsCipherMode ");
                            sb5.append(j);
                            sb5.append(" not supported");
                            throw new ParserException(sb5.toString());
                        }
                        return;
                    case 21420:
                        this.f15237D = j + this.f15283w;
                        return;
                    case 21432:
                        int i2 = (int) j;
                        m29198b(i);
                        if (i2 == 0) {
                            this.f15234A.f15334w = 0;
                            return;
                        } else if (i2 == 1) {
                            this.f15234A.f15334w = 2;
                            return;
                        } else if (i2 == 3) {
                            this.f15234A.f15334w = 1;
                            return;
                        } else if (i2 == 15) {
                            this.f15234A.f15334w = 3;
                            return;
                        } else {
                            return;
                        }
                    case 21680:
                        m29194d(i).f15326o = (int) j;
                        return;
                    case 21682:
                        m29194d(i).f15328q = (int) j;
                        return;
                    case 21690:
                        m29194d(i).f15327p = (int) j;
                        return;
                    case 21930:
                        Track d2 = m29194d(i);
                        if (j == 1) {
                            z = true;
                        }
                        d2.f15307U = z;
                        return;
                    case 21998:
                        m29194d(i).f15317f = (int) j;
                        return;
                    case 22186:
                        m29194d(i).f15304R = j;
                        return;
                    case 22203:
                        m29194d(i).f15305S = j;
                        return;
                    case 25188:
                        m29194d(i).f15302P = (int) j;
                        return;
                    case 30321:
                        m29198b(i);
                        int i3 = (int) j;
                        if (i3 == 0) {
                            this.f15234A.f15329r = 0;
                            return;
                        } else if (i3 == 1) {
                            this.f15234A.f15329r = 1;
                            return;
                        } else if (i3 == 2) {
                            this.f15234A.f15329r = 2;
                            return;
                        } else if (i3 == 3) {
                            this.f15234A.f15329r = 3;
                            return;
                        } else {
                            return;
                        }
                    case 2352003:
                        m29194d(i).f15316e = (int) j;
                        return;
                    case 2807729:
                        this.f15284x = j;
                        return;
                    default:
                        switch (i) {
                            case 21945:
                                m29198b(i);
                                int i4 = (int) j;
                                if (i4 == 1) {
                                    this.f15234A.f15287A = 2;
                                    return;
                                } else if (i4 == 2) {
                                    this.f15234A.f15287A = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case 21946:
                                m29198b(i);
                                int i5 = (int) j;
                                if (i5 != 1) {
                                    if (i5 == 16) {
                                        this.f15234A.f15337z = 6;
                                        return;
                                    } else if (i5 == 18) {
                                        this.f15234A.f15337z = 7;
                                        return;
                                    } else if (!(i5 == 6 || i5 == 7)) {
                                        return;
                                    }
                                }
                                this.f15234A.f15337z = 3;
                                return;
                            case 21947:
                                m29198b(i);
                                Track track = this.f15234A;
                                track.f15335x = true;
                                int i6 = (int) j;
                                if (i6 == 1) {
                                    track.f15336y = 1;
                                    return;
                                } else if (i6 == 9) {
                                    track.f15336y = 6;
                                    return;
                                } else if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                    this.f15234A.f15336y = 2;
                                    return;
                                } else {
                                    return;
                                }
                            case 21948:
                                m29194d(i).f15288B = (int) j;
                                return;
                            case 21949:
                                m29194d(i).f15289C = (int) j;
                                return;
                            default:
                                return;
                        }
                }
            } else if (j != 1) {
                StringBuilder sb6 = new StringBuilder(55);
                sb6.append("ContentEncodingScope ");
                sb6.append(j);
                sb6.append(" not supported");
                throw new ParserException(sb6.toString());
            }
        } else if (j != 0) {
            StringBuilder sb7 = new StringBuilder(55);
            sb7.append("ContentEncodingOrder ");
            sb7.append(j);
            sb7.append(" not supported");
            throw new ParserException(sb7.toString());
        }
    }

    @CallSuper
    /* renamed from: a */
    public void m29219a(int i, double d) throws ParserException {
        if (i == 181) {
            m29194d(i).f15303Q = (int) d;
        } else if (i != 17545) {
            switch (i) {
                case 21969:
                    m29194d(i).f15290D = (float) d;
                    return;
                case 21970:
                    m29194d(i).f15291E = (float) d;
                    return;
                case 21971:
                    m29194d(i).f15292F = (float) d;
                    return;
                case 21972:
                    m29194d(i).f15293G = (float) d;
                    return;
                case 21973:
                    m29194d(i).f15294H = (float) d;
                    return;
                case 21974:
                    m29194d(i).f15295I = (float) d;
                    return;
                case 21975:
                    m29194d(i).f15296J = (float) d;
                    return;
                case 21976:
                    m29194d(i).f15297K = (float) d;
                    return;
                case 21977:
                    m29194d(i).f15298L = (float) d;
                    return;
                case 21978:
                    m29194d(i).f15299M = (float) d;
                    return;
                default:
                    switch (i) {
                        case 30323:
                            m29194d(i).f15330s = (float) d;
                            return;
                        case 30324:
                            m29194d(i).f15331t = (float) d;
                            return;
                        case 30325:
                            m29194d(i).f15332u = (float) d;
                            return;
                        default:
                            return;
                    }
            }
        } else {
            this.f15285y = (long) d;
        }
    }

    @CallSuper
    /* renamed from: a */
    public void m29215a(int i, String str) throws ParserException {
        if (i == 134) {
            m29194d(i).f15313b = str;
        } else if (i != 17026) {
            if (i == 21358) {
                m29194d(i).f15312a = str;
            } else if (i == 2274716) {
                m29194d(i).f15309W = str;
            }
        } else if (!"webm".equals(str) && !"matroska".equals(str)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw new ParserException(sb.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x024e, code lost:
        throw new com.google.android.exoplayer2.ParserException("EBML lacing sample size out of range.");
     */
    @androidx.annotation.CallSuper
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m29218a(int r20, int r21, com.google.android.exoplayer2.extractor.ExtractorInput r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.m29218a(int, int, com.google.android.exoplayer2.extractor.ExtractorInput):void");
    }

    /* renamed from: a */
    public void m29204a(Track track, ExtractorInput extractorInput, int i) throws IOException {
        if (track.f15318g == 1685485123 || track.f15318g == 1685480259) {
            track.f15300N = new byte[i];
            extractorInput.readFully(track.f15300N, 0, i);
            return;
        }
        extractorInput.mo29320c(i);
    }

    /* renamed from: a */
    public void m29206a(Track track, int i, ExtractorInput extractorInput, int i2) throws IOException {
        if (i != 4 || !"V_VP9".equals(track.f15313b)) {
            extractorInput.mo29320c(i2);
            return;
        }
        this.f15280t.m25503d(i2);
        extractorInput.readFully(this.f15280t.m25506c(), 0, i2);
    }

    /* renamed from: a */
    public final void m29220a(int i) throws ParserException {
        if (this.f15242I == null || this.f15243J == null) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Element ");
            sb.append(i);
            sb.append(" must be in a Cues");
            throw new ParserException(sb.toString());
        }
    }

    /* renamed from: a */
    public final void m29205a(Track track, long j, int i, int i2, int i3) {
        TrueHdSampleRechunker trueHdSampleRechunker = track.f15306T;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.m29164a(track, j, i, i2, i3);
        } else {
            if ("S_TEXT/UTF8".equals(track.f15313b) || "S_TEXT/ASS".equals(track.f15313b)) {
                if (this.f15250Q > 1) {
                    Log.m25592d("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.f15248O;
                    if (j2 == -9223372036854775807L) {
                        Log.m25592d("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        m29201a(track.f15313b, j2, this.f15277q.m25506c());
                        int d = this.f15277q.m25504d();
                        while (true) {
                            if (d >= this.f15277q.m25502e()) {
                                break;
                            } else if (this.f15277q.m25506c()[d] == 0) {
                                this.f15277q.m25501e(d);
                                break;
                            } else {
                                d++;
                            }
                        }
                        TrackOutput trackOutput = track.f15310X;
                        ParsableByteArray parsableByteArray = this.f15277q;
                        trackOutput.mo27488a(parsableByteArray, parsableByteArray.m25502e());
                        i2 += this.f15277q.m25502e();
                    }
                }
            }
            if ((268435456 & i) != 0) {
                if (this.f15250Q > 1) {
                    i &= -268435457;
                } else {
                    int e = this.f15280t.m25502e();
                    track.f15310X.mo27487a(this.f15280t, e, 2);
                    i2 += e;
                }
            }
            track.f15310X.mo27486a(j, i, i2, i3, track.f15321j);
        }
        this.f15245L = true;
    }

    /* renamed from: a */
    public final void m29212a(ExtractorInput extractorInput, int i) throws IOException {
        if (this.f15273m.m25502e() < i) {
            if (this.f15273m.m25508b() < i) {
                ParsableByteArray parsableByteArray = this.f15273m;
                parsableByteArray.m25514a(Math.max(parsableByteArray.m25508b() * 2, i));
            }
            extractorInput.readFully(this.f15273m.m25506c(), this.f15273m.m25502e(), i - this.f15273m.m25502e());
            this.f15273m.m25501e(i);
        }
    }

    /* renamed from: a */
    public final int m29210a(ExtractorInput extractorInput, Track track, int i) throws IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(track.f15313b)) {
            m29209a(extractorInput, f15229b, i);
            return m29193e();
        } else if ("S_TEXT/ASS".equals(track.f15313b)) {
            m29209a(extractorInput, f15231d, i);
            return m29193e();
        } else {
            TrackOutput trackOutput = track.f15310X;
            boolean z = true;
            if (!this.f15260aa) {
                if (track.f15319h) {
                    this.f15254U &= -1073741825;
                    int i3 = 128;
                    if (!this.f15261ba) {
                        extractorInput.readFully(this.f15273m.m25506c(), 0, 1);
                        this.f15257X++;
                        if ((this.f15273m.m25506c()[0] & 128) != 128) {
                            this.f15264ea = this.f15273m.m25506c()[0];
                            this.f15261ba = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    if ((this.f15264ea & 1) == 1) {
                        boolean z2 = (this.f15264ea & 2) == 2;
                        this.f15254U |= InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
                        if (!this.f15265fa) {
                            extractorInput.readFully(this.f15278r.m25506c(), 0, 8);
                            this.f15257X += 8;
                            this.f15265fa = true;
                            byte[] c = this.f15273m.m25506c();
                            if (!z2) {
                                i3 = 0;
                            }
                            c[0] = (byte) (i3 | 8);
                            this.f15273m.m25499f(0);
                            trackOutput.mo27487a(this.f15273m, 1, 1);
                            this.f15258Y++;
                            this.f15278r.m25499f(0);
                            trackOutput.mo27487a(this.f15278r, 8, 1);
                            this.f15258Y += 8;
                        }
                        if (z2) {
                            if (!this.f15262ca) {
                                extractorInput.readFully(this.f15273m.m25506c(), 0, 1);
                                this.f15257X++;
                                this.f15273m.m25499f(0);
                                this.f15263da = this.f15273m.m25481w();
                                this.f15262ca = true;
                            }
                            int i4 = this.f15263da * 4;
                            this.f15273m.m25503d(i4);
                            extractorInput.readFully(this.f15273m.m25506c(), 0, i4);
                            this.f15257X += i4;
                            short s = (short) ((this.f15263da / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.f15281u;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.f15281u = ByteBuffer.allocate(i5);
                            }
                            this.f15281u.position(0);
                            this.f15281u.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.f15263da;
                                if (i6 >= i2) {
                                    break;
                                }
                                int A = this.f15273m.m25520A();
                                if (i6 % 2 == 0) {
                                    this.f15281u.putShort((short) (A - i7));
                                } else {
                                    this.f15281u.putInt(A - i7);
                                }
                                i6++;
                                i7 = A;
                            }
                            int i8 = (i - this.f15257X) - i7;
                            if (i2 % 2 == 1) {
                                this.f15281u.putInt(i8);
                            } else {
                                this.f15281u.putShort((short) i8);
                                this.f15281u.putInt(0);
                            }
                            this.f15279s.m25510a(this.f15281u.array(), i5);
                            trackOutput.mo27487a(this.f15279s, i5, 1);
                            this.f15258Y += i5;
                        }
                    }
                } else {
                    byte[] bArr = track.f15320i;
                    if (bArr != null) {
                        this.f15276p.m25510a(bArr, bArr.length);
                    }
                }
                if (track.f15317f > 0) {
                    this.f15254U |= InstalledAppInfo.FLAG_XPOSED_MODULE;
                    this.f15280t.m25503d(0);
                    this.f15273m.m25503d(4);
                    this.f15273m.m25506c()[0] = (byte) ((i >> 24) & 255);
                    this.f15273m.m25506c()[1] = (byte) ((i >> 16) & 255);
                    this.f15273m.m25506c()[2] = (byte) ((i >> 8) & 255);
                    this.f15273m.m25506c()[3] = (byte) (i & 255);
                    trackOutput.mo27487a(this.f15273m, 4, 2);
                    this.f15258Y += 4;
                }
                this.f15260aa = true;
            }
            int e = i + this.f15276p.m25502e();
            if (!"V_MPEG4/ISO/AVC".equals(track.f15313b) && !"V_MPEGH/ISO/HEVC".equals(track.f15313b)) {
                if (track.f15306T != null) {
                    if (this.f15276p.m25502e() != 0) {
                        z = false;
                    }
                    Assertions.m25710b(z);
                    track.f15306T.m29166a(extractorInput);
                }
                while (true) {
                    int i9 = this.f15257X;
                    if (i9 >= e) {
                        break;
                    }
                    int a = m29211a(extractorInput, trackOutput, e - i9);
                    this.f15257X += a;
                    this.f15258Y += a;
                }
            } else {
                byte[] c2 = this.f15272l.m25506c();
                c2[0] = 0;
                c2[1] = 0;
                c2[2] = 0;
                int i10 = track.f15311Y;
                int i11 = 4 - i10;
                while (this.f15257X < e) {
                    int i12 = this.f15259Z;
                    if (i12 == 0) {
                        m29208a(extractorInput, c2, i11, i10);
                        this.f15257X += i10;
                        this.f15272l.m25499f(0);
                        this.f15259Z = this.f15272l.m25520A();
                        this.f15271k.m25499f(0);
                        trackOutput.mo27488a(this.f15271k, 4);
                        this.f15258Y += 4;
                    } else {
                        int a2 = m29211a(extractorInput, trackOutput, i12);
                        this.f15257X += a2;
                        this.f15258Y += a2;
                        this.f15259Z -= a2;
                    }
                }
            }
            if ("A_VORBIS".equals(track.f15313b)) {
                this.f15274n.m25499f(0);
                trackOutput.mo27488a(this.f15274n, 4);
                this.f15258Y += 4;
            }
            return m29193e();
        }
    }

    /* renamed from: a */
    public final void m29209a(ExtractorInput extractorInput, byte[] bArr, int i) throws IOException {
        int length = bArr.length + i;
        if (this.f15277q.m25508b() < length) {
            this.f15277q.m25511a(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, this.f15277q.m25506c(), 0, bArr.length);
        }
        extractorInput.readFully(this.f15277q.m25506c(), bArr.length, i);
        this.f15277q.m25499f(0);
        this.f15277q.m25501e(length);
    }

    /* renamed from: a */
    public static void m29201a(String str, long j, byte[] bArr) {
        char c;
        int i;
        byte[] bArr2;
        int hashCode = str.hashCode();
        if (hashCode != 738597099) {
            if (hashCode == 1422270023 && str.equals("S_TEXT/UTF8")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("S_TEXT/ASS")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            bArr2 = m29213a(j, "%02d:%02d:%02d,%03d", 1000L);
            i = 19;
        } else if (c == 1) {
            bArr2 = m29213a(j, "%01d:%02d:%02d:%02d", 10000L);
            i = 21;
        } else {
            throw new IllegalArgumentException();
        }
        System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
    }

    /* renamed from: a */
    public static byte[] m29213a(long j, String str, long j2) {
        Assertions.m25714a(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - ((i * 3600) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - ((i2 * 60) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return Util.m25278c(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2))));
    }

    /* renamed from: a */
    public final void m29208a(ExtractorInput extractorInput, byte[] bArr, int i, int i2) throws IOException {
        int min = Math.min(i2, this.f15276p.m25516a());
        extractorInput.readFully(bArr, i + min, i2 - min);
        if (min > 0) {
            this.f15276p.m25509a(bArr, i, min);
        }
    }

    /* renamed from: a */
    public final int m29211a(ExtractorInput extractorInput, TrackOutput trackOutput, int i) throws IOException {
        int a = this.f15276p.m25516a();
        if (a <= 0) {
            return trackOutput.mo27490a((DataReader) extractorInput, i, false);
        }
        int min = Math.min(i, a);
        trackOutput.mo27488a(this.f15276p, min);
        return min;
    }

    /* renamed from: a */
    public final SeekMap m29203a(@Nullable LongArray longArray, @Nullable LongArray longArray2) {
        int i;
        if (this.f15283w == -1 || this.f15286z == -9223372036854775807L || longArray == null || longArray.m25591a() == 0 || longArray2 == null || longArray2.m25591a() != longArray.m25591a()) {
            return new SeekMap.Unseekable(this.f15286z);
        }
        int a = longArray.m25591a();
        int[] iArr = new int[a];
        long[] jArr = new long[a];
        long[] jArr2 = new long[a];
        long[] jArr3 = new long[a];
        int i2 = 0;
        for (int i3 = 0; i3 < a; i3++) {
            jArr3[i3] = longArray.m25590a(i3);
            jArr[i3] = this.f15283w + longArray2.m25590a(i3);
        }
        while (true) {
            i = a - 1;
            if (i2 >= i) {
                break;
            }
            int i4 = i2 + 1;
            iArr[i2] = (int) (jArr[i4] - jArr[i2]);
            jArr2[i2] = jArr3[i4] - jArr3[i2];
            i2 = i4;
        }
        iArr[i] = (int) ((this.f15283w + this.f15282v) - jArr[i]);
        jArr2[i] = this.f15286z - jArr3[i];
        long j = jArr2[i];
        if (j <= 0) {
            StringBuilder sb = new StringBuilder(72);
            sb.append("Discarding last cue point with unexpected duration: ");
            sb.append(j);
            Log.m25592d("MatroskaExtractor", sb.toString());
            iArr = Arrays.copyOf(iArr, iArr.length - 1);
            jArr = Arrays.copyOf(jArr, jArr.length - 1);
            jArr2 = Arrays.copyOf(jArr2, jArr2.length - 1);
            jArr3 = Arrays.copyOf(jArr3, jArr3.length - 1);
        }
        return new ChunkIndex(iArr, jArr, jArr2, jArr3);
    }

    /* renamed from: a */
    public final boolean m29207a(PositionHolder positionHolder, long j) {
        if (this.f15238E) {
            this.f15240G = j;
            positionHolder.f15088a = this.f15239F;
            this.f15238E = false;
            return true;
        }
        if (this.f15235B) {
            long j2 = this.f15240G;
            if (j2 != -1) {
                positionHolder.f15088a = j2;
                this.f15240G = -1L;
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final long m29214a(long j) throws ParserException {
        long j2 = this.f15284x;
        if (j2 != -9223372036854775807L) {
            return Util.m25282c(j, j2, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static boolean m29202a(String str) {
        char c;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    c = 2;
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
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    c = 22;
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
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case '\r':
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: a */
    public static int[] m29200a(@Nullable int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }
}
