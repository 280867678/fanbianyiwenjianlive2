package com.google.android.exoplayer2.extractor.mkv;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.l;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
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
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes.dex */
public final class MatroskaExtractor implements e {
    private static final String A0 = "A_AC3";
    private static final int A1 = 21680;
    private static final int A2 = 19;
    private static final String B0 = "A_EAC3";
    private static final int B1 = 21690;
    private static final String C0 = "A_TRUEHD";
    private static final int C1 = 21682;
    private static final long C2 = 1000;
    private static final String D0 = "A_DTS";
    private static final int D1 = 225;
    private static final String D2 = "%02d:%02d:%02d,%03d";
    private static final String E0 = "A_DTS/EXPRESS";
    private static final int E1 = 159;
    private static final String F0 = "A_DTS/LOSSLESS";
    private static final int F1 = 25188;
    private static final String G0 = "A_FLAC";
    private static final int G1 = 181;
    private static final int G2 = 21;
    private static final String H0 = "A_MS/ACM";
    private static final int H1 = 28032;
    private static final long H2 = 10000;
    private static final String I0 = "A_PCM/INT/LIT";
    private static final int I1 = 25152;
    private static final String J0 = "S_TEXT/UTF8";
    private static final int J1 = 20529;
    private static final String J2 = "%01d:%02d:%02d:%02d";
    private static final String K0 = "S_TEXT/ASS";
    private static final int K1 = 20530;
    private static final int K2 = 18;
    private static final String L0 = "S_VOBSUB";
    private static final int L1 = 20532;
    private static final int L2 = 65534;
    private static final String M0 = "S_HDMV/PGS";
    private static final int M1 = 16980;
    private static final int M2 = 1;
    private static final String N0 = "S_DVBSUB";
    private static final int N1 = 16981;
    private static final int O0 = 8192;
    private static final int O1 = 20533;
    private static final int P0 = 5760;
    private static final int P1 = 18401;
    private static final int Q0 = 8;
    private static final int Q1 = 18402;
    private static final int R0 = 2;
    private static final int R1 = 18407;
    private static final int S0 = 440786851;
    private static final int S1 = 18408;
    private static final int T0 = 17143;
    private static final int T1 = 475249515;
    private static final int U0 = 17026;
    private static final int U1 = 187;
    private static final int V0 = 17029;
    private static final int V1 = 179;
    private static final int W0 = 408125543;
    private static final int W1 = 183;
    private static final int X0 = 357149030;
    private static final int X1 = 241;
    private static final int Y0 = 290298740;
    private static final int Y1 = 2274716;
    private static final int Z0 = 19899;
    private static final int Z1 = 30320;
    private static final int a1 = 21419;
    private static final int a2 = 30322;
    private static final int b1 = 21420;
    private static final int b2 = 21432;
    private static final int c1 = 357149030;
    private static final int c2 = 21936;
    public static final int d0 = 1;
    private static final int d1 = 2807729;
    private static final int d2 = 21945;
    private static final String e0 = "MatroskaExtractor";
    private static final int e1 = 17545;
    private static final int e2 = 21946;
    private static final int f0 = -1;
    private static final int f1 = 524531317;
    private static final int f2 = 21947;
    private static final int g0 = 0;
    private static final int g1 = 231;
    private static final int g2 = 21948;
    private static final int h0 = 1;
    private static final int h1 = 163;
    private static final int h2 = 21949;
    private static final int i0 = 2;
    private static final int i1 = 160;
    private static final int i2 = 21968;
    private static final String j0 = "matroska";
    private static final int j1 = 161;
    private static final int j2 = 21969;
    private static final String k0 = "webm";
    private static final int k1 = 155;
    private static final int k2 = 21970;
    private static final String l0 = "V_VP8";
    private static final int l1 = 251;
    private static final int l2 = 21971;
    private static final String m0 = "V_VP9";
    private static final int m1 = 374648427;
    private static final int m2 = 21972;
    private static final String n0 = "V_MPEG2";
    private static final int n1 = 174;
    private static final int n2 = 21973;
    private static final String o0 = "V_MPEG4/ISO/SP";
    private static final int o1 = 215;
    private static final int o2 = 21974;
    private static final String p0 = "V_MPEG4/ISO/ASP";
    private static final int p1 = 131;
    private static final int p2 = 21975;
    private static final String q0 = "V_MPEG4/ISO/AP";
    private static final int q1 = 136;
    private static final int q2 = 21976;
    private static final String r0 = "V_MPEG4/ISO/AVC";
    private static final int r1 = 21930;
    private static final int r2 = 21977;
    private static final String s0 = "V_MPEGH/ISO/HEVC";
    private static final int s1 = 2352003;
    private static final int s2 = 21978;
    private static final String t0 = "V_MS/VFW/FOURCC";
    private static final int t1 = 134;
    private static final int t2 = 0;
    private static final String u0 = "V_THEORA";
    private static final int u1 = 25506;
    private static final int u2 = 1;
    private static final String v0 = "A_VORBIS";
    private static final int v1 = 22186;
    private static final int v2 = 2;
    private static final String w0 = "A_OPUS";
    private static final int w1 = 22203;
    private static final int w2 = 3;
    private static final String x0 = "A_AAC";
    private static final int x1 = 224;
    private static final int x2 = 826496599;
    private static final String y0 = "A_MPEG/L2";
    private static final int y1 = 176;
    private static final int y2 = 1482049860;
    private static final String z0 = "A_MPEG/L3";
    private static final int z1 = 186;
    private boolean A;
    private long B;
    private long C;
    private long D;
    private l E;
    private l F;
    private boolean G;
    private int H;
    private long I;
    private long J;
    private int K;
    private int L;
    private int[] M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private byte V;
    private int W;
    private int X;
    private int Y;
    private boolean Z;
    private boolean a0;
    private g b0;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.android.exoplayer2.extractor.mkv.b f4719d;
    private final com.google.android.exoplayer2.extractor.mkv.d e;
    private final SparseArray<c> f;
    private final boolean g;
    private final q h;
    private final q i;
    private final q j;
    private final q k;
    private final q l;
    private final q m;
    private final q n;
    private final q o;
    private final q p;
    private ByteBuffer q;
    private long r;
    private long s;
    private long t;
    private long u;
    private long v;
    private c w;
    private boolean x;
    private int y;
    private long z;
    public static final h c0 = new a();
    private static final byte[] z2 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] B2 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final byte[] E2 = b0.e("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] F2 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] I2 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final UUID N2 = new UUID(72057594037932032L, -9223371306706625679L);

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements h {
        a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new MatroskaExtractor()};
        }
    }

    /* loaded from: classes.dex */
    private final class b implements EbmlReaderOutput {
        private b() {
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void a(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.a(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public int b(int i) {
            switch (i) {
                case MatroskaExtractor.p1 /* 131 */:
                case MatroskaExtractor.q1 /* 136 */:
                case MatroskaExtractor.k1 /* 155 */:
                case MatroskaExtractor.E1 /* 159 */:
                case MatroskaExtractor.y1 /* 176 */:
                case MatroskaExtractor.V1 /* 179 */:
                case MatroskaExtractor.z1 /* 186 */:
                case MatroskaExtractor.o1 /* 215 */:
                case MatroskaExtractor.g1 /* 231 */:
                case MatroskaExtractor.X1 /* 241 */:
                case MatroskaExtractor.l1 /* 251 */:
                case MatroskaExtractor.M1 /* 16980 */:
                case MatroskaExtractor.V0 /* 17029 */:
                case MatroskaExtractor.T0 /* 17143 */:
                case MatroskaExtractor.P1 /* 18401 */:
                case MatroskaExtractor.S1 /* 18408 */:
                case MatroskaExtractor.J1 /* 20529 */:
                case MatroskaExtractor.K1 /* 20530 */:
                case MatroskaExtractor.b1 /* 21420 */:
                case MatroskaExtractor.b2 /* 21432 */:
                case MatroskaExtractor.A1 /* 21680 */:
                case MatroskaExtractor.C1 /* 21682 */:
                case MatroskaExtractor.B1 /* 21690 */:
                case MatroskaExtractor.r1 /* 21930 */:
                case MatroskaExtractor.d2 /* 21945 */:
                case MatroskaExtractor.e2 /* 21946 */:
                case MatroskaExtractor.f2 /* 21947 */:
                case MatroskaExtractor.g2 /* 21948 */:
                case MatroskaExtractor.h2 /* 21949 */:
                case MatroskaExtractor.v1 /* 22186 */:
                case MatroskaExtractor.w1 /* 22203 */:
                case MatroskaExtractor.F1 /* 25188 */:
                case MatroskaExtractor.s1 /* 2352003 */:
                case MatroskaExtractor.d1 /* 2807729 */:
                    return 2;
                case 134:
                case 17026:
                case MatroskaExtractor.Y1 /* 2274716 */:
                    return 3;
                case MatroskaExtractor.i1 /* 160 */:
                case MatroskaExtractor.n1 /* 174 */:
                case MatroskaExtractor.W1 /* 183 */:
                case MatroskaExtractor.U1 /* 187 */:
                case 224:
                case MatroskaExtractor.D1 /* 225 */:
                case MatroskaExtractor.R1 /* 18407 */:
                case MatroskaExtractor.Z0 /* 19899 */:
                case MatroskaExtractor.L1 /* 20532 */:
                case MatroskaExtractor.O1 /* 20533 */:
                case MatroskaExtractor.c2 /* 21936 */:
                case MatroskaExtractor.i2 /* 21968 */:
                case MatroskaExtractor.I1 /* 25152 */:
                case MatroskaExtractor.H1 /* 28032 */:
                case MatroskaExtractor.Z1 /* 30320 */:
                case MatroskaExtractor.Y0 /* 290298740 */:
                case 357149030:
                case MatroskaExtractor.m1 /* 374648427 */:
                case MatroskaExtractor.W0 /* 408125543 */:
                case MatroskaExtractor.S0 /* 440786851 */:
                case MatroskaExtractor.T1 /* 475249515 */:
                case MatroskaExtractor.f1 /* 524531317 */:
                    return 1;
                case MatroskaExtractor.j1 /* 161 */:
                case MatroskaExtractor.h1 /* 163 */:
                case MatroskaExtractor.N1 /* 16981 */:
                case MatroskaExtractor.Q1 /* 18402 */:
                case MatroskaExtractor.a1 /* 21419 */:
                case MatroskaExtractor.u1 /* 25506 */:
                case MatroskaExtractor.a2 /* 30322 */:
                    return 4;
                case MatroskaExtractor.G1 /* 181 */:
                case MatroskaExtractor.e1 /* 17545 */:
                case MatroskaExtractor.j2 /* 21969 */:
                case MatroskaExtractor.k2 /* 21970 */:
                case MatroskaExtractor.l2 /* 21971 */:
                case MatroskaExtractor.m2 /* 21972 */:
                case MatroskaExtractor.n2 /* 21973 */:
                case MatroskaExtractor.o2 /* 21974 */:
                case MatroskaExtractor.p2 /* 21975 */:
                case MatroskaExtractor.q2 /* 21976 */:
                case MatroskaExtractor.r2 /* 21977 */:
                case MatroskaExtractor.s2 /* 21978 */:
                    return 5;
                default:
                    return 0;
            }
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public boolean c(int i) {
            return i == 357149030 || i == MatroskaExtractor.f1 || i == MatroskaExtractor.T1 || i == MatroskaExtractor.m1;
        }

        /* synthetic */ b(MatroskaExtractor matroskaExtractor, a aVar) {
            this();
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void a(int i) throws ParserException {
            MatroskaExtractor.this.a(i);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void a(int i, long j) throws ParserException {
            MatroskaExtractor.this.a(i, j);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void a(int i, double d2) throws ParserException {
            MatroskaExtractor.this.a(i, d2);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void a(int i, String str) throws ParserException {
            MatroskaExtractor.this.a(i, str);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReaderOutput
        public void a(int i, int i2, f fVar) throws IOException, InterruptedException {
            MatroskaExtractor.this.a(i, i2, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {
        private static final int R = 0;
        private static final int S = 50000;
        private static final int T = 1000;
        private static final int U = 200;
        public float A;
        public float B;
        public float C;
        public float D;
        public float E;
        public float F;
        public int G;
        public int H;
        public int I;
        public long J;
        public long K;
        @Nullable
        public d L;
        public boolean M;
        public boolean N;
        private String O;
        public o P;
        public int Q;

        /* renamed from: a  reason: collision with root package name */
        public String f4720a;

        /* renamed from: b  reason: collision with root package name */
        public int f4721b;

        /* renamed from: c  reason: collision with root package name */
        public int f4722c;

        /* renamed from: d  reason: collision with root package name */
        public int f4723d;
        public boolean e;
        public byte[] f;
        public o.a g;
        public byte[] h;
        public DrmInitData i;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public byte[] o;
        public int p;
        public boolean q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;
        public float w;
        public float x;
        public float y;
        public float z;

        private c() {
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = null;
            this.p = -1;
            this.q = false;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = 1000;
            this.v = 200;
            this.w = -1.0f;
            this.x = -1.0f;
            this.y = -1.0f;
            this.z = -1.0f;
            this.A = -1.0f;
            this.B = -1.0f;
            this.C = -1.0f;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 1;
            this.H = -1;
            this.I = 8000;
            this.J = 0L;
            this.K = 0L;
            this.N = true;
            this.O = "eng";
        }

        private byte[] c() {
            if (this.w == -1.0f || this.x == -1.0f || this.y == -1.0f || this.z == -1.0f || this.A == -1.0f || this.B == -1.0f || this.C == -1.0f || this.D == -1.0f || this.E == -1.0f || this.F == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((this.w * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.x * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.y * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.z * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.A * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.B * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.C * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.D * 50000.0f) + 0.5f));
            wrap.putShort((short) (this.E + 0.5f));
            wrap.putShort((short) (this.F + 0.5f));
            wrap.putShort((short) this.u);
            wrap.putShort((short) this.v);
            return bArr;
        }

        public void b() {
            d dVar = this.L;
            if (dVar != null) {
                dVar.a();
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0320  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x0328  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x034d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(com.google.android.exoplayer2.e0.g r34, int r35) throws com.google.android.exoplayer2.ParserException {
            /*
                Method dump skipped, instructions count: 1292
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.c.a(com.google.android.exoplayer2.e0.g, int):void");
        }

        private static boolean b(q qVar) throws ParserException {
            try {
                int s = qVar.s();
                if (s == 1) {
                    return true;
                }
                if (s != MatroskaExtractor.L2) {
                    return false;
                }
                qVar.e(24);
                if (qVar.t() == MatroskaExtractor.N2.getMostSignificantBits()) {
                    if (qVar.t() == MatroskaExtractor.N2.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        public void a() {
            d dVar = this.L;
            if (dVar != null) {
                dVar.a(this);
            }
        }

        private static Pair<String, List<byte[]>> a(q qVar) throws ParserException {
            try {
                qVar.f(16);
                long p = qVar.p();
                if (p == 1482049860) {
                    return new Pair<>(n.g, null);
                }
                if (p == 826496599) {
                    byte[] bArr = qVar.f5683a;
                    for (int c2 = qVar.c() + 20; c2 < bArr.length - 4; c2++) {
                        if (bArr[c2] == 0 && bArr[c2 + 1] == 0 && bArr[c2 + 2] == 1 && bArr[c2 + 3] == 15) {
                            return new Pair<>(n.o, Collections.singletonList(Arrays.copyOfRange(bArr, c2, bArr.length)));
                        }
                    }
                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                }
                Log.w(MatroskaExtractor.e0, "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>(n.p, null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        private static List<byte[]> a(byte[] bArr) throws ParserException {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f4724a = new byte[10];

        /* renamed from: b  reason: collision with root package name */
        private boolean f4725b;

        /* renamed from: c  reason: collision with root package name */
        private int f4726c;

        /* renamed from: d  reason: collision with root package name */
        private int f4727d;
        private long e;
        private int f;

        public void a() {
            this.f4725b = false;
        }

        public void a(f fVar, int i, int i2) throws IOException, InterruptedException {
            if (!this.f4725b) {
                fVar.a(this.f4724a, 0, 10);
                fVar.c();
                if (Ac3Util.b(this.f4724a) != -1) {
                    this.f4725b = true;
                    this.f4726c = 0;
                } else {
                    return;
                }
            }
            if (this.f4726c == 0) {
                this.f = i;
                this.f4727d = 0;
            }
            this.f4727d += i2;
        }

        public void a(c cVar, long j) {
            if (this.f4725b) {
                int i = this.f4726c;
                this.f4726c = i + 1;
                if (i == 0) {
                    this.e = j;
                }
                if (this.f4726c >= 16) {
                    cVar.P.a(this.e, this.f, this.f4727d, 0, cVar.g);
                    this.f4726c = 0;
                }
            }
        }

        public void a(c cVar) {
            if (this.f4725b && this.f4726c > 0) {
                cVar.P.a(this.e, this.f, this.f4727d, 0, cVar.g);
                this.f4726c = 0;
            }
        }
    }

    public MatroskaExtractor() {
        this(0);
    }

    private m c() {
        l lVar;
        l lVar2;
        if (this.s == -1 || this.v == C.f4435b || (lVar = this.E) == null || lVar.a() == 0 || (lVar2 = this.F) == null || lVar2.a() != this.E.a()) {
            this.E = null;
            this.F = null;
            return new m.b(this.v);
        }
        int a3 = this.E.a();
        int[] iArr = new int[a3];
        long[] jArr = new long[a3];
        long[] jArr2 = new long[a3];
        long[] jArr3 = new long[a3];
        int i = 0;
        for (int i3 = 0; i3 < a3; i3++) {
            jArr3[i3] = this.E.a(i3);
            jArr[i3] = this.s + this.F.a(i3);
        }
        while (true) {
            int i4 = a3 - 1;
            if (i < i4) {
                int i5 = i + 1;
                iArr[i] = (int) (jArr[i5] - jArr[i]);
                jArr2[i] = jArr3[i5] - jArr3[i];
                i = i5;
            } else {
                iArr[i4] = (int) ((this.s + this.r) - jArr[i4]);
                jArr2[i4] = this.v - jArr3[i4];
                this.E = null;
                this.F = null;
                return new com.google.android.exoplayer2.e0.a(iArr, jArr, jArr2, jArr3);
            }
        }
    }

    private void d() {
        this.Q = 0;
        this.Y = 0;
        this.X = 0;
        this.R = false;
        this.S = false;
        this.U = false;
        this.W = 0;
        this.V = (byte) 0;
        this.T = false;
        this.m.F();
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    public MatroskaExtractor(int i) {
        this(new com.google.android.exoplayer2.extractor.mkv.a(), i);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        return new com.google.android.exoplayer2.extractor.mkv.c().a(fVar);
    }

    MatroskaExtractor(com.google.android.exoplayer2.extractor.mkv.b bVar, int i) {
        this.s = -1L;
        this.t = C.f4435b;
        this.u = C.f4435b;
        this.v = C.f4435b;
        this.B = -1L;
        this.C = -1L;
        this.D = C.f4435b;
        this.f4719d = bVar;
        this.f4719d.a(new b(this, null));
        this.g = (i & 1) != 0 ? false : true;
        this.e = new com.google.android.exoplayer2.extractor.mkv.d();
        this.f = new SparseArray<>();
        this.j = new q(4);
        this.k = new q(ByteBuffer.allocate(4).putInt(-1).array());
        this.l = new q(4);
        this.h = new q(com.google.android.exoplayer2.util.o.f5669b);
        this.i = new q(4);
        this.m = new q();
        this.n = new q();
        this.o = new q(8);
        this.p = new q();
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.b0 = gVar;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j3) {
        this.D = C.f4435b;
        this.H = 0;
        this.f4719d.a();
        this.e.b();
        d();
        for (int i = 0; i < this.f.size(); i++) {
            this.f.valueAt(i).b();
        }
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, com.google.android.exoplayer2.e0.l lVar) throws IOException, InterruptedException {
        this.Z = false;
        boolean z = true;
        while (z && !this.Z) {
            z = this.f4719d.a(fVar);
            if (z && a(lVar, fVar.getPosition())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.f.size(); i++) {
            this.f.valueAt(i).a();
        }
        return -1;
    }

    void a(int i, long j, long j3) throws ParserException {
        if (i == i1) {
            this.a0 = false;
        } else if (i == n1) {
            this.w = new c(null);
        } else if (i == U1) {
            this.G = false;
        } else if (i == Z0) {
            this.y = -1;
            this.z = -1L;
        } else if (i == O1) {
            this.w.e = true;
        } else if (i == i2) {
            this.w.q = true;
        } else if (i == I1) {
        } else {
            if (i == W0) {
                long j4 = this.s;
                if (j4 == -1 || j4 == j) {
                    this.s = j;
                    this.r = j3;
                    return;
                }
                throw new ParserException("Multiple Segment elements not supported");
            } else if (i == T1) {
                this.E = new l();
                this.F = new l();
            } else if (i != f1 || this.x) {
            } else {
                if (!this.g || this.B == -1) {
                    this.b0.a(new m.b(this.v));
                    this.x = true;
                    return;
                }
                this.A = true;
            }
        }
    }

    void a(int i) throws ParserException {
        if (i != i1) {
            if (i == n1) {
                if (a(this.w.f4720a)) {
                    c cVar = this.w;
                    cVar.a(this.b0, cVar.f4721b);
                    SparseArray<c> sparseArray = this.f;
                    c cVar2 = this.w;
                    sparseArray.put(cVar2.f4721b, cVar2);
                }
                this.w = null;
            } else if (i == Z0) {
                int i3 = this.y;
                if (i3 != -1) {
                    long j = this.z;
                    if (j != -1) {
                        if (i3 == T1) {
                            this.B = j;
                            return;
                        }
                        return;
                    }
                }
                throw new ParserException("Mandatory element SeekID or SeekPosition not found");
            } else if (i == I1) {
                c cVar3 = this.w;
                if (cVar3.e) {
                    o.a aVar = cVar3.g;
                    if (aVar != null) {
                        cVar3.i = new DrmInitData(new DrmInitData.SchemeData(C.h1, n.f, aVar.f4648b));
                        return;
                    }
                    throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                }
            } else if (i == H1) {
                c cVar4 = this.w;
                if (cVar4.e && cVar4.f != null) {
                    throw new ParserException("Combining encryption and compression is not supported");
                }
            } else if (i == 357149030) {
                if (this.t == C.f4435b) {
                    this.t = 1000000L;
                }
                long j3 = this.u;
                if (j3 != C.f4435b) {
                    this.v = a(j3);
                }
            } else if (i != m1) {
                if (i == T1 && !this.x) {
                    this.b0.a(c());
                    this.x = true;
                }
            } else if (this.f.size() != 0) {
                this.b0.a();
            } else {
                throw new ParserException("No valid tracks were found");
            }
        } else if (this.H == 2) {
            if (!this.a0) {
                this.P |= 1;
            }
            a(this.f.get(this.N), this.I);
            this.H = 0;
        }
    }

    void a(int i, long j) throws ParserException {
        if (i != J1) {
            if (i != K1) {
                boolean z = false;
                switch (i) {
                    case p1 /* 131 */:
                        this.w.f4722c = (int) j;
                        return;
                    case q1 /* 136 */:
                        c cVar = this.w;
                        if (j == 1) {
                            z = true;
                        }
                        cVar.N = z;
                        return;
                    case k1 /* 155 */:
                        this.J = a(j);
                        return;
                    case E1 /* 159 */:
                        this.w.G = (int) j;
                        return;
                    case y1 /* 176 */:
                        this.w.j = (int) j;
                        return;
                    case V1 /* 179 */:
                        this.E.a(a(j));
                        return;
                    case z1 /* 186 */:
                        this.w.k = (int) j;
                        return;
                    case o1 /* 215 */:
                        this.w.f4721b = (int) j;
                        return;
                    case g1 /* 231 */:
                        this.D = a(j);
                        return;
                    case X1 /* 241 */:
                        if (!this.G) {
                            this.F.a(j);
                            this.G = true;
                            return;
                        }
                        return;
                    case l1 /* 251 */:
                        this.a0 = true;
                        return;
                    case M1 /* 16980 */:
                        if (j != 3) {
                            throw new ParserException("ContentCompAlgo " + j + " not supported");
                        }
                        return;
                    case V0 /* 17029 */:
                        if (j < 1 || j > 2) {
                            throw new ParserException("DocTypeReadVersion " + j + " not supported");
                        }
                        return;
                    case T0 /* 17143 */:
                        if (j != 1) {
                            throw new ParserException("EBMLReadVersion " + j + " not supported");
                        }
                        return;
                    case P1 /* 18401 */:
                        if (j != 5) {
                            throw new ParserException("ContentEncAlgo " + j + " not supported");
                        }
                        return;
                    case S1 /* 18408 */:
                        if (j != 1) {
                            throw new ParserException("AESSettingsCipherMode " + j + " not supported");
                        }
                        return;
                    case b1 /* 21420 */:
                        this.z = j + this.s;
                        return;
                    case b2 /* 21432 */:
                        int i3 = (int) j;
                        if (i3 == 0) {
                            this.w.p = 0;
                            return;
                        } else if (i3 == 1) {
                            this.w.p = 2;
                            return;
                        } else if (i3 == 3) {
                            this.w.p = 1;
                            return;
                        } else if (i3 == 15) {
                            this.w.p = 3;
                            return;
                        } else {
                            return;
                        }
                    case A1 /* 21680 */:
                        this.w.l = (int) j;
                        return;
                    case C1 /* 21682 */:
                        this.w.n = (int) j;
                        return;
                    case B1 /* 21690 */:
                        this.w.m = (int) j;
                        return;
                    case r1 /* 21930 */:
                        c cVar2 = this.w;
                        if (j == 1) {
                            z = true;
                        }
                        cVar2.M = z;
                        return;
                    case v1 /* 22186 */:
                        this.w.J = j;
                        return;
                    case w1 /* 22203 */:
                        this.w.K = j;
                        return;
                    case F1 /* 25188 */:
                        this.w.H = (int) j;
                        return;
                    case s1 /* 2352003 */:
                        this.w.f4723d = (int) j;
                        return;
                    case d1 /* 2807729 */:
                        this.t = j;
                        return;
                    default:
                        switch (i) {
                            case d2 /* 21945 */:
                                int i4 = (int) j;
                                if (i4 == 1) {
                                    this.w.t = 2;
                                    return;
                                } else if (i4 == 2) {
                                    this.w.t = 1;
                                    return;
                                } else {
                                    return;
                                }
                            case e2 /* 21946 */:
                                int i5 = (int) j;
                                if (i5 != 1) {
                                    if (i5 == 16) {
                                        this.w.s = 6;
                                        return;
                                    } else if (i5 == 18) {
                                        this.w.s = 7;
                                        return;
                                    } else if (!(i5 == 6 || i5 == 7)) {
                                        return;
                                    }
                                }
                                this.w.s = 3;
                                return;
                            case f2 /* 21947 */:
                                c cVar3 = this.w;
                                cVar3.q = true;
                                int i6 = (int) j;
                                if (i6 == 1) {
                                    cVar3.r = 1;
                                    return;
                                } else if (i6 == 9) {
                                    cVar3.r = 6;
                                    return;
                                } else if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                    this.w.r = 2;
                                    return;
                                } else {
                                    return;
                                }
                            case g2 /* 21948 */:
                                this.w.u = (int) j;
                                return;
                            case h2 /* 21949 */:
                                this.w.v = (int) j;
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

    void a(int i, double d3) {
        if (i == G1) {
            this.w.I = (int) d3;
        } else if (i != e1) {
            switch (i) {
                case j2 /* 21969 */:
                    this.w.w = (float) d3;
                    return;
                case k2 /* 21970 */:
                    this.w.x = (float) d3;
                    return;
                case l2 /* 21971 */:
                    this.w.y = (float) d3;
                    return;
                case m2 /* 21972 */:
                    this.w.z = (float) d3;
                    return;
                case n2 /* 21973 */:
                    this.w.A = (float) d3;
                    return;
                case o2 /* 21974 */:
                    this.w.B = (float) d3;
                    return;
                case p2 /* 21975 */:
                    this.w.C = (float) d3;
                    return;
                case q2 /* 21976 */:
                    this.w.D = (float) d3;
                    return;
                case r2 /* 21977 */:
                    this.w.E = (float) d3;
                    return;
                case s2 /* 21978 */:
                    this.w.F = (float) d3;
                    return;
                default:
                    return;
            }
        } else {
            this.u = (long) d3;
        }
    }

    void a(int i, String str) throws ParserException {
        if (i == 134) {
            this.w.f4720a = str;
        } else if (i != 17026) {
            if (i == Y1) {
                this.w.O = str;
            }
        } else if (!k0.equals(str) && !j0.equals(str)) {
            throw new ParserException("DocType " + str + " not supported");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x01fd, code lost:
        throw new com.google.android.exoplayer2.ParserException("EBML lacing sample size out of range.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(int r20, int r21, com.google.android.exoplayer2.e0.f r22) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 690
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.a(int, int, com.google.android.exoplayer2.e0.f):void");
    }

    private void a(c cVar, long j) {
        d dVar = cVar.L;
        if (dVar != null) {
            dVar.a(cVar, j);
        } else {
            if (J0.equals(cVar.f4720a)) {
                a(cVar, D2, 19, 1000L, B2);
            } else if (K0.equals(cVar.f4720a)) {
                a(cVar, J2, 21, 10000L, I2);
            }
            cVar.P.a(j, this.P, this.Y, 0, cVar.g);
        }
        this.Z = true;
        d();
    }

    private void a(f fVar, int i) throws IOException, InterruptedException {
        if (this.j.d() < i) {
            if (this.j.b() < i) {
                q qVar = this.j;
                byte[] bArr = qVar.f5683a;
                qVar.a(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i)), this.j.d());
            }
            q qVar2 = this.j;
            fVar.readFully(qVar2.f5683a, qVar2.d(), i - this.j.d());
            this.j.d(i);
        }
    }

    private void a(f fVar, c cVar, int i) throws IOException, InterruptedException {
        int i3;
        if (J0.equals(cVar.f4720a)) {
            a(fVar, z2, i);
        } else if (K0.equals(cVar.f4720a)) {
            a(fVar, F2, i);
        } else {
            o oVar = cVar.P;
            boolean z = true;
            if (!this.R) {
                if (cVar.e) {
                    this.P &= -1073741825;
                    int i4 = 128;
                    if (!this.S) {
                        fVar.readFully(this.j.f5683a, 0, 1);
                        this.Q++;
                        byte[] bArr = this.j.f5683a;
                        if ((bArr[0] & ByteCompanionObject.MIN_VALUE) != 128) {
                            this.V = bArr[0];
                            this.S = true;
                        } else {
                            throw new ParserException("Extension bit is set in signal byte");
                        }
                    }
                    if ((this.V & 1) == 1) {
                        boolean z3 = (this.V & 2) == 2;
                        this.P |= 1073741824;
                        if (!this.T) {
                            fVar.readFully(this.o.f5683a, 0, 8);
                            this.Q += 8;
                            this.T = true;
                            byte[] bArr2 = this.j.f5683a;
                            if (!z3) {
                                i4 = 0;
                            }
                            bArr2[0] = (byte) (i4 | 8);
                            this.j.e(0);
                            oVar.a(this.j, 1);
                            this.Y++;
                            this.o.e(0);
                            oVar.a(this.o, 8);
                            this.Y += 8;
                        }
                        if (z3) {
                            if (!this.U) {
                                fVar.readFully(this.j.f5683a, 0, 1);
                                this.Q++;
                                this.j.e(0);
                                this.W = this.j.x();
                                this.U = true;
                            }
                            int i5 = this.W * 4;
                            this.j.c(i5);
                            fVar.readFully(this.j.f5683a, 0, i5);
                            this.Q += i5;
                            short s = (short) ((this.W / 2) + 1);
                            int i6 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.q;
                            if (byteBuffer == null || byteBuffer.capacity() < i6) {
                                this.q = ByteBuffer.allocate(i6);
                            }
                            this.q.position(0);
                            this.q.putShort(s);
                            int i7 = 0;
                            int i8 = 0;
                            while (true) {
                                i3 = this.W;
                                if (i7 >= i3) {
                                    break;
                                }
                                int B = this.j.B();
                                if (i7 % 2 == 0) {
                                    this.q.putShort((short) (B - i8));
                                } else {
                                    this.q.putInt(B - i8);
                                }
                                i7++;
                                i8 = B;
                            }
                            int i9 = (i - this.Q) - i8;
                            if (i3 % 2 == 1) {
                                this.q.putInt(i9);
                            } else {
                                this.q.putShort((short) i9);
                                this.q.putInt(0);
                            }
                            this.p.a(this.q.array(), i6);
                            oVar.a(this.p, i6);
                            this.Y += i6;
                        }
                    }
                } else {
                    byte[] bArr3 = cVar.f;
                    if (bArr3 != null) {
                        this.m.a(bArr3, bArr3.length);
                    }
                }
                this.R = true;
            }
            int d3 = i + this.m.d();
            if (!r0.equals(cVar.f4720a) && !s0.equals(cVar.f4720a)) {
                if (cVar.L != null) {
                    if (this.m.d() != 0) {
                        z = false;
                    }
                    com.google.android.exoplayer2.util.a.b(z);
                    cVar.L.a(fVar, this.P, d3);
                }
                while (true) {
                    int i10 = this.Q;
                    if (i10 >= d3) {
                        break;
                    }
                    a(fVar, oVar, d3 - i10);
                }
            } else {
                byte[] bArr4 = this.i.f5683a;
                bArr4[0] = 0;
                bArr4[1] = 0;
                bArr4[2] = 0;
                int i11 = cVar.Q;
                int i12 = 4 - i11;
                while (this.Q < d3) {
                    int i13 = this.X;
                    if (i13 == 0) {
                        a(fVar, bArr4, i12, i11);
                        this.i.e(0);
                        this.X = this.i.B();
                        this.h.e(0);
                        oVar.a(this.h, 4);
                        this.Y += 4;
                    } else {
                        this.X = i13 - a(fVar, oVar, i13);
                    }
                }
            }
            if (v0.equals(cVar.f4720a)) {
                this.k.e(0);
                oVar.a(this.k, 4);
                this.Y += 4;
            }
        }
    }

    private void a(f fVar, byte[] bArr, int i) throws IOException, InterruptedException {
        int length = bArr.length + i;
        if (this.n.b() < length) {
            this.n.f5683a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.n.f5683a, 0, bArr.length);
        }
        fVar.readFully(this.n.f5683a, bArr.length, i);
        this.n.c(length);
    }

    private void a(c cVar, String str, int i, long j, byte[] bArr) {
        a(this.n.f5683a, this.J, str, i, j, bArr);
        o oVar = cVar.P;
        q qVar = this.n;
        oVar.a(qVar, qVar.d());
        this.Y += this.n.d();
    }

    private static void a(byte[] bArr, long j, String str, int i, long j3, byte[] bArr2) {
        byte[] bArr3;
        byte[] bArr4;
        if (j == C.f4435b) {
            bArr4 = bArr2;
            bArr3 = bArr4;
        } else {
            int i3 = (int) (j / 3600000000L);
            long j4 = j - ((i3 * com.blankj.utilcode.constant.a.f3447c) * 1000000);
            int i4 = (int) (j4 / 60000000);
            long j5 = j4 - ((i4 * 60) * 1000000);
            int i5 = (int) (j5 / 1000000);
            bArr3 = b0.e(String.format(Locale.US, str, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf((int) ((j5 - (i5 * 1000000)) / j3))));
            bArr4 = bArr2;
        }
        System.arraycopy(bArr3, 0, bArr, i, bArr4.length);
    }

    private void a(f fVar, byte[] bArr, int i, int i3) throws IOException, InterruptedException {
        int min = Math.min(i3, this.m.a());
        fVar.readFully(bArr, i + min, i3 - min);
        if (min > 0) {
            this.m.a(bArr, i, min);
        }
        this.Q += i3;
    }

    private int a(f fVar, o oVar, int i) throws IOException, InterruptedException {
        int i3;
        int a3 = this.m.a();
        if (a3 > 0) {
            i3 = Math.min(i, a3);
            oVar.a(this.m, i3);
        } else {
            i3 = oVar.a(fVar, i, false);
        }
        this.Q += i3;
        this.Y += i3;
        return i3;
    }

    private boolean a(com.google.android.exoplayer2.e0.l lVar, long j) {
        if (this.A) {
            this.C = j;
            lVar.f4640a = this.B;
            this.A = false;
            return true;
        }
        if (this.x) {
            long j3 = this.C;
            if (j3 != -1) {
                lVar.f4640a = j3;
                this.C = -1L;
                return true;
            }
        }
        return false;
    }

    private long a(long j) throws ParserException {
        long j3 = this.t;
        if (j3 != C.f4435b) {
            return b0.c(j, j3, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    private static boolean a(String str) {
        return l0.equals(str) || m0.equals(str) || n0.equals(str) || o0.equals(str) || p0.equals(str) || q0.equals(str) || r0.equals(str) || s0.equals(str) || t0.equals(str) || u0.equals(str) || w0.equals(str) || v0.equals(str) || x0.equals(str) || y0.equals(str) || z0.equals(str) || A0.equals(str) || B0.equals(str) || C0.equals(str) || D0.equals(str) || E0.equals(str) || F0.equals(str) || G0.equals(str) || H0.equals(str) || I0.equals(str) || J0.equals(str) || K0.equals(str) || L0.equals(str) || M0.equals(str) || N0.equals(str);
    }

    private static int[] a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }
}
