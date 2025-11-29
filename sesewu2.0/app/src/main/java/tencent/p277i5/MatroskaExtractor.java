package tencent.p277i5;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import tencent.p056b5.DrmInitData;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.LongArray;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.i5.e */
/* loaded from: classes.dex */
public class MatroskaExtractor implements Extractor {

    /* renamed from: b0 */
    public static final byte[] f10652b0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: c0 */
    public static final byte[] f10653c0 = C6958m0.m649D("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: d0 */
    public static final byte[] f10654d0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: e0 */
    public static final UUID f10655e0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: f0 */
    public static final Map<String, Integer> f10656f0;

    /* renamed from: C */
    public LongArray f10659C;

    /* renamed from: D */
    public LongArray f10660D;

    /* renamed from: E */
    public boolean f10661E;

    /* renamed from: F */
    public boolean f10662F;

    /* renamed from: G */
    public int f10663G;

    /* renamed from: H */
    public long f10664H;

    /* renamed from: I */
    public long f10665I;

    /* renamed from: J */
    public int f10666J;

    /* renamed from: K */
    public int f10667K;

    /* renamed from: L */
    public int[] f10668L;

    /* renamed from: M */
    public int f10669M;

    /* renamed from: N */
    public int f10670N;

    /* renamed from: O */
    public int f10671O;

    /* renamed from: P */
    public int f10672P;

    /* renamed from: Q */
    public boolean f10673Q;

    /* renamed from: R */
    public int f10674R;

    /* renamed from: S */
    public int f10675S;

    /* renamed from: T */
    public int f10676T;

    /* renamed from: U */
    public boolean f10677U;

    /* renamed from: V */
    public boolean f10678V;

    /* renamed from: W */
    public boolean f10679W;

    /* renamed from: X */
    public int f10680X;

    /* renamed from: Y */
    public byte f10681Y;

    /* renamed from: Z */
    public boolean f10682Z;

    /* renamed from: a */
    public final EbmlReader f10683a;

    /* renamed from: a0 */
    public ExtractorOutput f10684a0;

    /* renamed from: b */
    public final VarintReader f10685b;

    /* renamed from: c */
    public final SparseArray<C2376c> f10686c;

    /* renamed from: d */
    public final boolean f10687d;

    /* renamed from: e */
    public final ParsableByteArray f10688e;

    /* renamed from: f */
    public final ParsableByteArray f10689f;

    /* renamed from: g */
    public final ParsableByteArray f10690g;

    /* renamed from: h */
    public final ParsableByteArray f10691h;

    /* renamed from: i */
    public final ParsableByteArray f10692i;

    /* renamed from: j */
    public final ParsableByteArray f10693j;

    /* renamed from: k */
    public final ParsableByteArray f10694k;

    /* renamed from: l */
    public final ParsableByteArray f10695l;

    /* renamed from: m */
    public final ParsableByteArray f10696m;

    /* renamed from: n */
    public final ParsableByteArray f10697n;

    /* renamed from: o */
    public ByteBuffer f10698o;

    /* renamed from: p */
    public long f10699p;

    /* renamed from: u */
    public C2376c f10704u;

    /* renamed from: v */
    public boolean f10705v;

    /* renamed from: w */
    public int f10706w;

    /* renamed from: x */
    public long f10707x;

    /* renamed from: y */
    public boolean f10708y;

    /* renamed from: q */
    public long f10700q = -1;

    /* renamed from: r */
    public long f10701r = -9223372036854775807L;

    /* renamed from: s */
    public long f10702s = -9223372036854775807L;

    /* renamed from: t */
    public long f10703t = -9223372036854775807L;

    /* renamed from: z */
    public long f10709z = -1;

    /* renamed from: A */
    public long f10657A = -1;

    /* renamed from: B */
    public long f10658B = -9223372036854775807L;

    /* compiled from: MatroskaExtractor.java */
    /* renamed from: tencent.i5.e$b */
    /* loaded from: classes.dex */
    public final class C2375b implements EbmlProcessor {
        public C2375b(C2374a aVar) {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:402:0x0888, code lost:
            if (r0.m718m() == r1.getLeastSignificantBits()) goto L403;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:406:0x088f  */
        /* JADX WARN: Removed duplicated region for block: B:410:0x08bc  */
        /* JADX WARN: Removed duplicated region for block: B:424:0x08ef  */
        /* JADX WARN: Removed duplicated region for block: B:429:0x0906  */
        /* JADX WARN: Removed duplicated region for block: B:430:0x0908  */
        /* JADX WARN: Removed duplicated region for block: B:433:0x0915  */
        /* JADX WARN: Removed duplicated region for block: B:434:0x0921  */
        /* JADX WARN: Removed duplicated region for block: B:518:0x0ad5  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m8152a(int r31) {
            /*
                Method dump skipped, instructions count: 3328
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p277i5.MatroskaExtractor.C2375b.m8152a(int):void");
        }
    }

    /* compiled from: MatroskaExtractor.java */
    /* renamed from: tencent.i5.e$d */
    /* loaded from: classes.dex */
    public static final class C2377d {

        /* renamed from: a */
        public final byte[] f10761a = new byte[10];

        /* renamed from: b */
        public boolean f10762b;

        /* renamed from: c */
        public int f10763c;

        /* renamed from: d */
        public long f10764d;

        /* renamed from: e */
        public int f10765e;

        /* renamed from: f */
        public int f10766f;

        /* renamed from: g */
        public int f10767g;

        @RequiresNonNull({"#1.output"})
        /* renamed from: a */
        public void m8150a(C2376c cVar) {
            if (this.f10763c > 0) {
                cVar.f10733X.mo298c(this.f10764d, this.f10765e, this.f10766f, this.f10767g, cVar.f10744j);
                this.f10763c = 0;
            }
        }
    }

    static {
        C2371a aVar = C2371a.f10642a;
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", 180);
        hashMap.put("htc_video_rotA-270", 270);
        f10656f0 = Collections.unmodifiableMap(hashMap);
    }

    public MatroskaExtractor(int i) {
        DefaultEbmlReader bVar = new DefaultEbmlReader();
        this.f10683a = bVar;
        bVar.f10646d = new C2375b(null);
        this.f10687d = (i & 1) == 0;
        this.f10685b = new VarintReader();
        this.f10686c = new SparseArray<>();
        this.f10690g = new ParsableByteArray(4);
        this.f10691h = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.f10692i = new ParsableByteArray(4);
        this.f10688e = new ParsableByteArray(NalUnitUtil.f26397a);
        this.f10689f = new ParsableByteArray(4);
        this.f10693j = new ParsableByteArray();
        this.f10694k = new ParsableByteArray();
        this.f10695l = new ParsableByteArray(8);
        this.f10696m = new ParsableByteArray();
        this.f10697n = new ParsableByteArray();
        this.f10668L = new int[1];
    }

    /* renamed from: g */
    public static int[] m8160g(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    /* renamed from: i */
    public static byte[] m8159i(long j, String str, long j2) {
        C5817h0.m2460f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - ((i * 3600) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - ((i2 * 60) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return C6958m0.m649D(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2))));
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        this.f10658B = -9223372036854775807L;
        this.f10663G = 0;
        DefaultEbmlReader bVar = (DefaultEbmlReader) this.f10683a;
        bVar.f10647e = 0;
        bVar.f10644b.clear();
        VarintReader gVar = bVar.f10645c;
        gVar.f10772b = 0;
        gVar.f10773c = 0;
        VarintReader gVar2 = this.f10685b;
        gVar2.f10772b = 0;
        gVar2.f10773c = 0;
        m8157k();
        for (int i = 0; i < this.f10686c.size(); i++) {
            C2377d dVar = this.f10686c.valueAt(i).f10729T;
            if (dVar != null) {
                dVar.f10762b = false;
                dVar.f10763c = 0;
            }
        }
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    /* renamed from: b */
    public final void m8163b(int i) {
        if (this.f10659C == null || this.f10660D == null) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Element ");
            sb.append(i);
            sb.append(" must be in a Cues");
            throw new ParserException(sb.toString());
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public final void mo6424c(ExtractorOutput iVar) {
        this.f10684a0 = iVar;
    }

    @EnsuresNonNull({"currentTrack"})
    /* renamed from: d */
    public final void m8162d(int i) {
        if (this.f10704u == null) {
            StringBuilder sb = new StringBuilder(43);
            sb.append("Element ");
            sb.append(i);
            sb.append(" must be in a TrackEntry");
            throw new ParserException(sb.toString());
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public final boolean mo6423e(ExtractorInput hVar) {
        long a;
        int i;
        Sniffer fVar = new Sniffer();
        long b = hVar.mo8343b();
        int i2 = (b > (-1L) ? 1 : (b == (-1L) ? 0 : -1));
        long j = IjkMediaMeta.AV_CH_SIDE_RIGHT;
        if (i2 != 0 && b <= IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            j = b;
        }
        int i3 = (int) j;
        hVar.mo8335r(fVar.f10768a.f26283a, 0, 4);
        fVar.f10769b = 4;
        for (long u = fVar.f10768a.m710u(); u != 440786851; u = ((u << 8) & (-256)) | (fVar.f10768a.f26283a[0] & 255)) {
            int i4 = fVar.f10769b + 1;
            fVar.f10769b = i4;
            if (i4 == i3) {
                return false;
            }
            hVar.mo8335r(fVar.f10768a.f26283a, 0, 1);
        }
        long a2 = fVar.m8149a(hVar);
        long j2 = fVar.f10769b;
        if (a2 == Long.MIN_VALUE) {
            return false;
        }
        if (i2 != 0 && j2 + a2 >= b) {
            return false;
        }
        while (true) {
            int i5 = (fVar.f10769b > (j2 + a2) ? 1 : (fVar.f10769b == (j2 + a2) ? 0 : -1));
            if (i5 >= 0) {
                return i5 == 0;
            }
            if (fVar.m8149a(hVar) == Long.MIN_VALUE || (a = fVar.m8149a(hVar)) < 0 || a > 2147483647L) {
                return false;
            }
            if (i != 0) {
                int i6 = (int) a;
                hVar.mo8334s(i6);
                fVar.f10769b += i6;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"#1.output"})
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8161f(tencent.p277i5.MatroskaExtractor.C2376c r17, long r18, int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p277i5.MatroskaExtractor.m8161f(tencent.i5.e$c, long, int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x0429, code lost:
        throw new tencent.p679v4.ParserException("EBML lacing sample size out of range.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x079d, code lost:
        if (r5 != 7) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
        r4 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:447:0x08fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:462:0x08fe A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v28, types: [tencent.i5.g] */
    /* JADX WARN: Type inference failed for: r27v0, types: [tencent.d5.h] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v135 */
    /* JADX WARN: Type inference failed for: r3v136 */
    /* JADX WARN: Type inference failed for: r3v149 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v108, types: [tencent.i5.g] */
    /* JADX WARN: Type inference failed for: r4v110, types: [tencent.i5.g] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v66, types: [tencent.y6.b0] */
    /* JADX WARN: Type inference failed for: r8v21, types: [tencent.y6.b0] */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int mo6422h(tencent.p120d5.ExtractorInput r27, tencent.p120d5.PositionHolder r28) {
        /*
            Method dump skipped, instructions count: 2894
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p277i5.MatroskaExtractor.mo6422h(tencent.d5.h, tencent.d5.q):int");
    }

    /* renamed from: j */
    public final void m8158j(ExtractorInput hVar, int i) {
        ParsableByteArray b0Var = this.f10690g;
        if (b0Var.f26285c < i) {
            byte[] bArr = b0Var.f26283a;
            if (bArr.length < i) {
                b0Var.m729b(Math.max(bArr.length * 2, i));
            }
            ParsableByteArray b0Var2 = this.f10690g;
            byte[] bArr2 = b0Var2.f26283a;
            int i2 = b0Var2.f26285c;
            hVar.readFully(bArr2, i2, i - i2);
            this.f10690g.m733D(i);
        }
    }

    /* renamed from: k */
    public final void m8157k() {
        this.f10674R = 0;
        this.f10675S = 0;
        this.f10676T = 0;
        this.f10677U = false;
        this.f10678V = false;
        this.f10679W = false;
        this.f10680X = 0;
        this.f10681Y = (byte) 0;
        this.f10682Z = false;
        this.f10693j.m736A(0);
    }

    /* renamed from: l */
    public final long m8156l(long j) {
        long j2 = this.f10701r;
        if (j2 != -9223372036854775807L) {
            return C6958m0.m637P(j, j2, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    @RequiresNonNull({"#2.output"})
    /* renamed from: m */
    public final int m8155m(ExtractorInput hVar, C2376c cVar, int i) {
        int i2;
        int i3;
        if ("S_TEXT/UTF8".equals(cVar.f10736b)) {
            m8154n(hVar, f10652b0, i);
            int i4 = this.f10675S;
            m8157k();
            return i4;
        } else if ("S_TEXT/ASS".equals(cVar.f10736b)) {
            m8154n(hVar, f10654d0, i);
            int i5 = this.f10675S;
            m8157k();
            return i5;
        } else {
            TrackOutput tVar = cVar.f10733X;
            char c = '\b';
            if (!this.f10677U) {
                if (cVar.f10742h) {
                    this.f10671O &= -1073741825;
                    boolean z = this.f10678V;
                    int i6 = RecyclerView.AbstractC0155d0.FLAG_IGNORE;
                    if (!z) {
                        hVar.readFully(this.f10690g.f26283a, 0, 1);
                        this.f10674R++;
                        byte[] bArr = this.f10690g.f26283a;
                        if ((bArr[0] & 128) != 128) {
                            this.f10681Y = bArr[0];
                            this.f10678V = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    byte b = this.f10681Y;
                    if ((b & 1) == 1) {
                        boolean z2 = (b & 2) == 2;
                        this.f10671O |= 1073741824;
                        if (!this.f10682Z) {
                            hVar.readFully(this.f10695l.f26283a, 0, 8);
                            this.f10674R += 8;
                            this.f10682Z = true;
                            ParsableByteArray b0Var = this.f10690g;
                            byte[] bArr2 = b0Var.f26283a;
                            if (!z2) {
                                i6 = 0;
                            }
                            bArr2[0] = (byte) (i6 | 8);
                            b0Var.m732E(0);
                            tVar.mo296e(this.f10690g, 1, 1);
                            this.f10675S++;
                            this.f10695l.m732E(0);
                            tVar.mo296e(this.f10695l, 8, 1);
                            this.f10675S += 8;
                        }
                        if (z2) {
                            if (!this.f10679W) {
                                hVar.readFully(this.f10690g.f26283a, 0, 1);
                                this.f10674R++;
                                this.f10690g.m732E(0);
                                this.f10680X = this.f10690g.m711t();
                                this.f10679W = true;
                            }
                            int i7 = this.f10680X * 4;
                            this.f10690g.m736A(i7);
                            hVar.readFully(this.f10690g.f26283a, 0, i7);
                            this.f10674R += i7;
                            short s = (short) ((this.f10680X / 2) + 1);
                            int i8 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.f10698o;
                            if (byteBuffer == null || byteBuffer.capacity() < i8) {
                                this.f10698o = ByteBuffer.allocate(i8);
                            }
                            this.f10698o.position(0);
                            this.f10698o.putShort(s);
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                i3 = this.f10680X;
                                if (i9 >= i3) {
                                    break;
                                }
                                int w = this.f10690g.m708w();
                                if (i9 % 2 == 0) {
                                    this.f10698o.putShort((short) (w - i10));
                                } else {
                                    this.f10698o.putInt(w - i10);
                                }
                                i9++;
                                i10 = w;
                            }
                            int i11 = (i - this.f10674R) - i10;
                            if (i3 % 2 == 1) {
                                this.f10698o.putInt(i11);
                            } else {
                                this.f10698o.putShort((short) i11);
                                this.f10698o.putInt(0);
                            }
                            this.f10696m.m734C(this.f10698o.array(), i8);
                            tVar.mo296e(this.f10696m, i8, 1);
                            this.f10675S += i8;
                        }
                    }
                } else {
                    byte[] bArr3 = cVar.f10743i;
                    if (bArr3 != null) {
                        ParsableByteArray b0Var2 = this.f10693j;
                        int length = bArr3.length;
                        b0Var2.f26283a = bArr3;
                        b0Var2.f26285c = length;
                        b0Var2.f26284b = 0;
                    }
                }
                if (cVar.f10740f > 0) {
                    this.f10671O |= 268435456;
                    this.f10697n.m736A(0);
                    this.f10690g.m736A(4);
                    ParsableByteArray b0Var3 = this.f10690g;
                    byte[] bArr4 = b0Var3.f26283a;
                    bArr4[0] = (byte) ((i >> 24) & NeuQuant.maxnetpos);
                    bArr4[1] = (byte) ((i >> 16) & NeuQuant.maxnetpos);
                    bArr4[2] = (byte) ((i >> 8) & NeuQuant.maxnetpos);
                    bArr4[3] = (byte) (i & NeuQuant.maxnetpos);
                    tVar.mo296e(b0Var3, 4, 2);
                    this.f10675S += 4;
                }
                this.f10677U = true;
            }
            int i12 = i + this.f10693j.f26285c;
            if (!"V_MPEG4/ISO/AVC".equals(cVar.f10736b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f10736b)) {
                if (cVar.f10729T != null) {
                    C5817h0.m2426r(this.f10693j.f26285c == 0);
                    C2377d dVar = cVar.f10729T;
                    if (!dVar.f10762b) {
                        hVar.mo8335r(dVar.f10761a, 0, 10);
                        hVar.mo8339j();
                        byte[] bArr5 = dVar.f10761a;
                        if (bArr5[4] == -8 && bArr5[5] == 114 && bArr5[6] == 111 && (bArr5[7] & 254) == 186) {
                            if ((bArr5[7] & 255) == 187) {
                                c = '\t';
                            }
                            i2 = 40 << ((bArr5[c] >> 4) & 7);
                        } else {
                            i2 = 0;
                        }
                        if (i2 != 0) {
                            dVar.f10762b = true;
                        }
                    }
                }
                while (true) {
                    int i13 = this.f10674R;
                    if (i13 >= i12) {
                        break;
                    }
                    int o = m8153o(hVar, tVar, i12 - i13);
                    this.f10674R += o;
                    this.f10675S += o;
                }
            } else {
                byte[] bArr6 = this.f10689f.f26283a;
                bArr6[0] = 0;
                bArr6[1] = 0;
                bArr6[2] = 0;
                int i14 = cVar.f10734Y;
                int i15 = 4 - i14;
                while (this.f10674R < i12) {
                    int i16 = this.f10676T;
                    if (i16 == 0) {
                        int min = Math.min(i14, this.f10693j.m730a());
                        hVar.readFully(bArr6, i15 + min, i14 - min);
                        if (min > 0) {
                            ParsableByteArray b0Var4 = this.f10693j;
                            System.arraycopy(b0Var4.f26283a, b0Var4.f26284b, bArr6, i15, min);
                            b0Var4.f26284b += min;
                        }
                        this.f10674R += i14;
                        this.f10689f.m732E(0);
                        this.f10676T = this.f10689f.m708w();
                        this.f10688e.m732E(0);
                        tVar.m9212a(this.f10688e, 4);
                        this.f10675S += 4;
                    } else {
                        int o2 = m8153o(hVar, tVar, i16);
                        this.f10674R += o2;
                        this.f10675S += o2;
                        this.f10676T -= o2;
                    }
                }
            }
            if ("A_VORBIS".equals(cVar.f10736b)) {
                this.f10691h.m732E(0);
                tVar.m9212a(this.f10691h, 4);
                this.f10675S += 4;
            }
            int i17 = this.f10675S;
            m8157k();
            return i17;
        }
    }

    /* renamed from: n */
    public final void m8154n(ExtractorInput hVar, byte[] bArr, int i) {
        int length = bArr.length + i;
        ParsableByteArray b0Var = this.f10694k;
        byte[] bArr2 = b0Var.f26283a;
        if (bArr2.length < length) {
            b0Var.m735B(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        hVar.readFully(this.f10694k.f26283a, bArr.length, i);
        this.f10694k.m732E(0);
        this.f10694k.m733D(length);
    }

    /* renamed from: o */
    public final int m8153o(ExtractorInput hVar, TrackOutput tVar, int i) {
        int a = this.f10693j.m730a();
        if (a <= 0) {
            return tVar.m9211f(hVar, i, false);
        }
        int min = Math.min(i, a);
        tVar.m9212a(this.f10693j, min);
        return min;
    }

    @Override // tencent.p120d5.Extractor
    public final void release() {
    }

    /* compiled from: MatroskaExtractor.java */
    /* renamed from: tencent.i5.e$c */
    /* loaded from: classes.dex */
    public static final class C2376c {

        /* renamed from: N */
        public byte[] f10723N;

        /* renamed from: T */
        public C2377d f10729T;

        /* renamed from: U */
        public boolean f10730U;

        /* renamed from: X */
        public TrackOutput f10733X;

        /* renamed from: Y */
        public int f10734Y;

        /* renamed from: a */
        public String f10735a;

        /* renamed from: b */
        public String f10736b;

        /* renamed from: c */
        public int f10737c;

        /* renamed from: d */
        public int f10738d;

        /* renamed from: e */
        public int f10739e;

        /* renamed from: f */
        public int f10740f;

        /* renamed from: g */
        public int f10741g;

        /* renamed from: h */
        public boolean f10742h;

        /* renamed from: i */
        public byte[] f10743i;

        /* renamed from: j */
        public TrackOutput.C1492a f10744j;

        /* renamed from: k */
        public byte[] f10745k;

        /* renamed from: l */
        public DrmInitData f10746l;

        /* renamed from: m */
        public int f10747m = -1;

        /* renamed from: n */
        public int f10748n = -1;

        /* renamed from: o */
        public int f10749o = -1;

        /* renamed from: p */
        public int f10750p = -1;

        /* renamed from: q */
        public int f10751q = 0;

        /* renamed from: r */
        public int f10752r = -1;

        /* renamed from: s */
        public float f10753s = 0.0f;

        /* renamed from: t */
        public float f10754t = 0.0f;

        /* renamed from: u */
        public float f10755u = 0.0f;

        /* renamed from: v */
        public byte[] f10756v = null;

        /* renamed from: w */
        public int f10757w = -1;

        /* renamed from: x */
        public boolean f10758x = false;

        /* renamed from: y */
        public int f10759y = -1;

        /* renamed from: z */
        public int f10760z = -1;

        /* renamed from: A */
        public int f10710A = -1;

        /* renamed from: B */
        public int f10711B = IjkMediaCodecInfo.RANK_MAX;

        /* renamed from: C */
        public int f10712C = 200;

        /* renamed from: D */
        public float f10713D = -1.0f;

        /* renamed from: E */
        public float f10714E = -1.0f;

        /* renamed from: F */
        public float f10715F = -1.0f;

        /* renamed from: G */
        public float f10716G = -1.0f;

        /* renamed from: H */
        public float f10717H = -1.0f;

        /* renamed from: I */
        public float f10718I = -1.0f;

        /* renamed from: J */
        public float f10719J = -1.0f;

        /* renamed from: K */
        public float f10720K = -1.0f;

        /* renamed from: L */
        public float f10721L = -1.0f;

        /* renamed from: M */
        public float f10722M = -1.0f;

        /* renamed from: O */
        public int f10724O = 1;

        /* renamed from: P */
        public int f10725P = -1;

        /* renamed from: Q */
        public int f10726Q = 8000;

        /* renamed from: R */
        public long f10727R = 0;

        /* renamed from: S */
        public long f10728S = 0;

        /* renamed from: V */
        public boolean f10731V = true;

        /* renamed from: W */
        public String f10732W = "eng";

        public C2376c() {
        }

        @EnsuresNonNull({"codecPrivate"})
        /* renamed from: a */
        public final byte[] m8151a(String str) {
            byte[] bArr = this.f10745k;
            if (bArr != null) {
                return bArr;
            }
            String valueOf = String.valueOf(str);
            throw new ParserException(valueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(valueOf) : new String("Missing CodecPrivate for codec "));
        }

        public C2376c(C2374a aVar) {
        }
    }
}
