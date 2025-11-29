package com.google.android.exoplayer2.text.j;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.f;
import com.google.android.exoplayer2.text.g;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;
import kotlinx.coroutines.scheduling.m;

/* compiled from: Cea708Decoder.java */
/* loaded from: classes.dex */
public final class c extends d {
    private static final int A = 31;
    private static final int A0 = 51;
    private static final int B = 127;
    private static final int B0 = 52;
    private static final int C = 159;
    private static final int C0 = 53;
    private static final int D = 255;
    private static final int D0 = 57;
    private static final int E = 0;
    private static final int E0 = 58;
    private static final int F = 3;
    private static final int F0 = 60;
    private static final int G = 8;
    private static final int G0 = 61;
    private static final int H = 12;
    private static final int H0 = 63;
    private static final int I = 13;
    private static final int I0 = 118;
    private static final int J = 14;
    private static final int J0 = 119;
    private static final int K = 16;
    private static final int K0 = 120;
    private static final int L = 17;
    private static final int L0 = 121;
    private static final int M = 23;
    private static final int M0 = 122;
    private static final int N = 24;
    private static final int N0 = 123;
    private static final int O = 31;
    private static final int O0 = 124;
    private static final int P = 128;
    private static final int P0 = 125;
    private static final int Q = 129;
    private static final int Q0 = 126;
    private static final int R = 130;
    private static final int R0 = 127;
    private static final int S = 131;
    private static final int T = 132;
    private static final int U = 133;
    private static final int V = 134;
    private static final int W = 135;
    private static final int X = 136;
    private static final int Y = 137;
    private static final int Z = 138;
    private static final int a0 = 139;
    private static final int b0 = 140;
    private static final int c0 = 141;
    private static final int d0 = 142;
    private static final int e0 = 143;
    private static final int f0 = 144;
    private static final int g0 = 145;
    private static final int h0 = 146;
    private static final int i0 = 151;
    private static final int j0 = 152;
    private static final int k0 = 153;
    private static final int l0 = 154;
    private static final int m0 = 155;
    private static final int n0 = 156;
    private static final int o0 = 157;
    private static final int p0 = 158;
    private static final int q0 = 159;
    private static final String r = "Cea708Decoder";
    private static final int r0 = 127;
    private static final int s = 8;
    private static final int s0 = 32;
    private static final int t = 2;
    private static final int t0 = 33;
    private static final int u = 3;
    private static final int u0 = 37;
    private static final int v = 4;
    private static final int v0 = 42;
    private static final int w = 31;
    private static final int w0 = 44;
    private static final int x = 127;
    private static final int x0 = 48;
    private static final int y = 159;
    private static final int y0 = 49;
    private static final int z = 255;
    private static final int z0 = 50;
    private final q i = new q();
    private final p j = new p();
    private final int k;
    private final a[] l;
    private a m;
    private List<Cue> n;
    private List<Cue> o;
    private b p;
    private int q;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cea708Decoder.java */
    /* loaded from: classes.dex */
    public static final class a {
        private static final int A = 15;
        private static final int B = 0;
        private static final int C = 1;
        private static final int D = 2;
        private static final int E = 3;
        private static final int F = 0;
        private static final int G = 1;
        private static final int H = 2;
        private static final int I = 3;
        private static final int J = 0;
        private static final int K = 3;
        private static final int O = 1;
        private static final int P = 0;
        private static final int Q = 1;
        private static final int R = 2;
        private static final int S = 3;
        private static final int T = 4;
        private static final int U = 1;
        private static final int[] Z;
        private static final int[] c0;
        private static final int w = 99;
        private static final int x = 74;
        private static final int y = 209;
        private static final int z = 4;

        /* renamed from: a  reason: collision with root package name */
        private final List<SpannableString> f5345a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private final SpannableStringBuilder f5346b = new SpannableStringBuilder();

        /* renamed from: c  reason: collision with root package name */
        private boolean f5347c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f5348d;
        private int e;
        private boolean f;
        private int g;
        private int h;
        private int i;
        private int j;
        private boolean k;
        private int l;
        private int m;
        private int n;
        private int o;
        private int p;
        private int q;
        private int r;
        private int s;
        private int t;
        private int u;
        private int v;
        public static final int L = a(2, 2, 2, 0);
        public static final int M = a(0, 0, 0, 0);
        public static final int N = a(0, 0, 0, 3);
        private static final int[] V = {0, 0, 0, 0, 0, 2, 0};
        private static final int[] W = {0, 0, 0, 0, 0, 0, 2};
        private static final int[] X = {3, 3, 3, 3, 3, 3, 1};
        private static final boolean[] Y = {false, false, false, true, true, true, false};
        private static final int[] a0 = {0, 1, 2, 3, 4, 3, 4};
        private static final int[] b0 = {0, 0, 0, 0, 0, 3, 3};

        static {
            int i = M;
            int i2 = N;
            Z = new int[]{i, i2, i, i, i2, i, i};
            c0 = new int[]{i, i, i, i, i, i2, i2};
        }

        public a() {
            h();
        }

        public void a(boolean z2) {
            this.f5348d = z2;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.android.exoplayer2.text.j.b b() {
            /*
                Method dump skipped, instructions count: 196
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.j.c.a.b():com.google.android.exoplayer2.text.j.b");
        }

        public SpannableString c() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f5346b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.p, length, 33);
                }
                if (this.q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.q, length, 33);
                }
                if (this.r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.s), this.r, length, 33);
                }
                if (this.t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.u), this.t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void d() {
            this.f5345a.clear();
            this.f5346b.clear();
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.t = -1;
            this.v = 0;
        }

        public boolean e() {
            return this.f5347c;
        }

        public boolean f() {
            return !e() || (this.f5345a.isEmpty() && this.f5346b.length() == 0);
        }

        public boolean g() {
            return this.f5348d;
        }

        public void h() {
            d();
            this.f5347c = false;
            this.f5348d = false;
            this.e = 4;
            this.f = false;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 15;
            this.k = true;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            int i = M;
            this.o = i;
            this.s = L;
            this.u = i;
        }

        public void a(boolean z2, boolean z3, boolean z4, int i, boolean z5, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f5347c = true;
            this.f5348d = z2;
            this.k = z3;
            this.e = i;
            this.f = z5;
            this.g = i2;
            this.h = i3;
            this.i = i6;
            int i9 = i4 + 1;
            if (this.j != i9) {
                this.j = i9;
                while (true) {
                    if ((!z3 || this.f5345a.size() < this.j) && this.f5345a.size() < 15) {
                        break;
                    }
                    this.f5345a.remove(0);
                }
            }
            if (!(i7 == 0 || this.m == i7)) {
                this.m = i7;
                int i10 = i7 - 1;
                a(Z[i10], N, Y[i10], 0, W[i10], X[i10], V[i10]);
            }
            if (i8 != 0 && this.n != i8) {
                this.n = i8;
                int i11 = i8 - 1;
                a(0, 1, 1, false, false, b0[i11], a0[i11]);
                a(L, c0[i11], M);
            }
        }

        public void a(int i, int i2, boolean z2, int i3, int i4, int i5, int i6) {
            this.o = i;
            this.l = i6;
        }

        public static int b(int i, int i2, int i3) {
            return a(i, i2, i3, 0);
        }

        public void a(int i, int i2, int i3, boolean z2, boolean z3, int i4, int i5) {
            if (this.p != -1) {
                if (!z2) {
                    this.f5346b.setSpan(new StyleSpan(2), this.p, this.f5346b.length(), 33);
                    this.p = -1;
                }
            } else if (z2) {
                this.p = this.f5346b.length();
            }
            if (this.q != -1) {
                if (!z3) {
                    this.f5346b.setSpan(new UnderlineSpan(), this.q, this.f5346b.length(), 33);
                    this.q = -1;
                }
            } else if (z3) {
                this.q = this.f5346b.length();
            }
        }

        public void a(int i, int i2, int i3) {
            int i4;
            int i5;
            if (!(this.r == -1 || (i5 = this.s) == i)) {
                this.f5346b.setSpan(new ForegroundColorSpan(i5), this.r, this.f5346b.length(), 33);
            }
            if (i != L) {
                this.r = this.f5346b.length();
                this.s = i;
            }
            if (!(this.t == -1 || (i4 = this.u) == i2)) {
                this.f5346b.setSpan(new BackgroundColorSpan(i4), this.t, this.f5346b.length(), 33);
            }
            if (i2 != M) {
                this.t = this.f5346b.length();
                this.u = i2;
            }
        }

        public void a(int i, int i2) {
            if (this.v != i) {
                a('\n');
            }
            this.v = i;
        }

        public void a() {
            int length = this.f5346b.length();
            if (length > 0) {
                this.f5346b.delete(length - 1, length);
            }
        }

        public void a(char c2) {
            if (c2 == '\n') {
                this.f5345a.add(c());
                this.f5346b.clear();
                if (this.p != -1) {
                    this.p = 0;
                }
                if (this.q != -1) {
                    this.q = 0;
                }
                if (this.r != -1) {
                    this.r = 0;
                }
                if (this.t != -1) {
                    this.t = 0;
                }
                while (true) {
                    if ((this.k && this.f5345a.size() >= this.j) || this.f5345a.size() >= 15) {
                        this.f5345a.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                this.f5346b.append(c2);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int a(int r4, int r5, int r6, int r7) {
            /*
                r0 = 4
                r1 = 0
                com.google.android.exoplayer2.util.a.a(r4, r1, r0)
                com.google.android.exoplayer2.util.a.a(r5, r1, r0)
                com.google.android.exoplayer2.util.a.a(r6, r1, r0)
                com.google.android.exoplayer2.util.a.a(r7, r1, r0)
                r0 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L_0x001b
                if (r7 == r0) goto L_0x001b
                r3 = 2
                if (r7 == r3) goto L_0x0020
                r3 = 3
                if (r7 == r3) goto L_0x001e
            L_0x001b:
                r7 = 255(0xff, float:3.57E-43)
                goto L_0x0022
            L_0x001e:
                r7 = 0
                goto L_0x0022
            L_0x0020:
                r7 = 127(0x7f, float:1.78E-43)
            L_0x0022:
                if (r4 <= r0) goto L_0x0027
                r4 = 255(0xff, float:3.57E-43)
                goto L_0x0028
            L_0x0027:
                r4 = 0
            L_0x0028:
                if (r5 <= r0) goto L_0x002d
                r5 = 255(0xff, float:3.57E-43)
                goto L_0x002e
            L_0x002d:
                r5 = 0
            L_0x002e:
                if (r6 <= r0) goto L_0x0032
                r1 = 255(0xff, float:3.57E-43)
            L_0x0032:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r1)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.j.c.a.a(int, int, int, int):int");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cea708Decoder.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f5349a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5350b;

        /* renamed from: c  reason: collision with root package name */
        public final byte[] f5351c;

        /* renamed from: d  reason: collision with root package name */
        int f5352d = 0;

        public b(int i, int i2) {
            this.f5349a = i;
            this.f5350b = i2;
            this.f5351c = new byte[(i2 * 2) - 1];
        }
    }

    public c(int i) {
        this.k = i == -1 ? 1 : i;
        this.l = new a[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.l[i2] = new a();
        }
        this.m = this.l[0];
        l();
    }

    private void e() {
        if (this.p != null) {
            k();
            this.p = null;
        }
    }

    private void f(int i) {
        if (i == 127) {
            this.m.a((char) 9835);
        } else {
            this.m.a((char) (i & 255));
        }
    }

    private void g(int i) {
        this.m.a((char) (i & 255));
    }

    private void h(int i) {
        if (i == 32) {
            this.m.a(' ');
        } else if (i == 33) {
            this.m.a(Typography.nbsp);
        } else if (i == 37) {
            this.m.a(Typography.ellipsis);
        } else if (i == 42) {
            this.m.a((char) 352);
        } else if (i == 44) {
            this.m.a((char) 338);
        } else if (i == 63) {
            this.m.a((char) 376);
        } else if (i == 57) {
            this.m.a(Typography.tm);
        } else if (i == 58) {
            this.m.a((char) 353);
        } else if (i == 60) {
            this.m.a((char) 339);
        } else if (i != 61) {
            switch (i) {
                case 48:
                    this.m.a((char) 9608);
                    return;
                case 49:
                    this.m.a(Typography.leftSingleQuote);
                    return;
                case 50:
                    this.m.a(Typography.rightSingleQuote);
                    return;
                case 51:
                    this.m.a(Typography.leftDoubleQuote);
                    return;
                case 52:
                    this.m.a(Typography.rightDoubleQuote);
                    return;
                case 53:
                    this.m.a(Typography.bullet);
                    return;
                default:
                    switch (i) {
                        case 118:
                            this.m.a((char) 8539);
                            return;
                        case 119:
                            this.m.a((char) 8540);
                            return;
                        case 120:
                            this.m.a((char) 8541);
                            return;
                        case 121:
                            this.m.a((char) 8542);
                            return;
                        case 122:
                            this.m.a((char) 9474);
                            return;
                        case 123:
                            this.m.a((char) 9488);
                            return;
                        case 124:
                            this.m.a((char) 9492);
                            return;
                        case P0 /* 125 */:
                            this.m.a((char) 9472);
                            return;
                        case Q0 /* 126 */:
                            this.m.a((char) 9496);
                            return;
                        case m.f10251c /* 127 */:
                            this.m.a((char) 9484);
                            return;
                        default:
                            Log.w(r, "Invalid G2 character: " + i);
                            return;
                    }
            }
        } else {
            this.m.a((char) 8480);
        }
    }

    private void i(int i) {
        if (i == 160) {
            this.m.a((char) 13252);
            return;
        }
        Log.w(r, "Invalid G3 character: " + i);
        this.m.a('_');
    }

    private void j() {
        int a2 = a.a(this.j.a(2), this.j.a(2), this.j.a(2), this.j.a(2));
        int a3 = this.j.a(2);
        int b2 = a.b(this.j.a(2), this.j.a(2), this.j.a(2));
        if (this.j.e()) {
            a3 |= 4;
        }
        boolean e = this.j.e();
        int a4 = this.j.a(2);
        int a5 = this.j.a(2);
        int a6 = this.j.a(2);
        this.j.c(8);
        this.m.a(a2, b2, e, a3, a4, a5, a6);
    }

    private void k() {
        b bVar = this.p;
        int i = bVar.f5352d;
        if (i != (bVar.f5350b * 2) - 1) {
            Log.w(r, "DtvCcPacket ended prematurely; size is " + ((this.p.f5350b * 2) - 1) + ", but current index is " + this.p.f5352d + " (sequence number " + this.p.f5349a + "); ignoring packet");
            return;
        }
        this.j.a(bVar.f5351c, i);
        int a2 = this.j.a(3);
        int a3 = this.j.a(5);
        if (a2 == 7) {
            this.j.c(2);
            a2 += this.j.a(6);
        }
        if (a3 == 0) {
            if (a2 != 0) {
                Log.w(r, "serviceNumber is non-zero (" + a2 + ") when blockSize is 0");
            }
        } else if (a2 == this.k) {
            boolean z2 = false;
            while (this.j.a() > 0) {
                int a4 = this.j.a(8);
                if (a4 == 16) {
                    int a5 = this.j.a(8);
                    if (a5 <= 31) {
                        c(a5);
                    } else {
                        if (a5 <= 127) {
                            h(a5);
                        } else if (a5 <= 159) {
                            d(a5);
                        } else if (a5 <= 255) {
                            i(a5);
                        } else {
                            Log.w(r, "Invalid extended command: " + a5);
                        }
                        z2 = true;
                    }
                } else if (a4 <= 31) {
                    a(a4);
                } else {
                    if (a4 <= 127) {
                        f(a4);
                    } else if (a4 <= 159) {
                        b(a4);
                    } else if (a4 <= 255) {
                        g(a4);
                    } else {
                        Log.w(r, "Invalid base command: " + a4);
                    }
                    z2 = true;
                }
            }
            if (z2) {
                this.n = f();
            }
        }
    }

    private void l() {
        for (int i = 0; i < 8; i++) {
            this.l[i].h();
        }
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public /* bridge */ /* synthetic */ g a() throws SubtitleDecoderException {
        return super.a();
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public /* bridge */ /* synthetic */ f b() throws SubtitleDecoderException {
        return super.b();
    }

    @Override // com.google.android.exoplayer2.text.j.d
    protected com.google.android.exoplayer2.text.c c() {
        List<Cue> list = this.n;
        this.o = list;
        return new e(list);
    }

    @Override // com.google.android.exoplayer2.text.j.d
    protected boolean d() {
        return this.n != this.o;
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[this.q];
        l();
        this.p = null;
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public String getName() {
        return r;
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.decoder.c
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    private void d(int i) {
        if (i <= 135) {
            this.j.c(32);
        } else if (i <= e0) {
            this.j.c(40);
        } else if (i <= 159) {
            this.j.c(2);
            this.j.c(this.j.a(6) * 8);
        }
    }

    private void g() {
        this.m.a(this.j.a(4), this.j.a(2), this.j.a(2), this.j.e(), this.j.e(), this.j.a(3), this.j.a(3));
    }

    @Override // com.google.android.exoplayer2.text.j.d, com.google.android.exoplayer2.text.d
    public /* bridge */ /* synthetic */ void a(long j) {
        super.a(j);
    }

    @Override // com.google.android.exoplayer2.text.j.d
    public /* bridge */ /* synthetic */ void b(f fVar) throws SubtitleDecoderException {
        super.a(fVar);
    }

    private void b(int i) {
        a aVar;
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case S /* 131 */:
            case T /* 132 */:
            case U /* 133 */:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.q != i3) {
                    this.q = i3;
                    this.m = this.l[i3];
                    return;
                }
                return;
            case X /* 136 */:
                while (i2 <= 8) {
                    if (this.j.e()) {
                        this.l[8 - i2].d();
                    }
                    i2++;
                }
                return;
            case Y /* 137 */:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.j.e()) {
                        this.l[8 - i4].a(true);
                    }
                }
                return;
            case 138:
                while (i2 <= 8) {
                    if (this.j.e()) {
                        this.l[8 - i2].a(false);
                    }
                    i2++;
                }
                return;
            case a0 /* 139 */:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.j.e()) {
                        this.l[8 - i5].a(!aVar.g());
                    }
                }
                return;
            case b0 /* 140 */:
                while (i2 <= 8) {
                    if (this.j.e()) {
                        this.l[8 - i2].h();
                    }
                    i2++;
                }
                return;
            case c0 /* 141 */:
                this.j.c(8);
                return;
            case d0 /* 142 */:
                return;
            case e0 /* 143 */:
                l();
                return;
            case 144:
                if (!this.m.e()) {
                    this.j.c(16);
                    return;
                } else {
                    g();
                    return;
                }
            case g0 /* 145 */:
                if (!this.m.e()) {
                    this.j.c(24);
                    return;
                } else {
                    h();
                    return;
                }
            case h0 /* 146 */:
                if (!this.m.e()) {
                    this.j.c(16);
                    return;
                } else {
                    i();
                    return;
                }
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                Log.w(r, "Invalid C1 command: " + i);
                return;
            case i0 /* 151 */:
                if (!this.m.e()) {
                    this.j.c(32);
                    return;
                } else {
                    j();
                    return;
                }
            case j0 /* 152 */:
            case k0 /* 153 */:
            case l0 /* 154 */:
            case m0 /* 155 */:
            case n0 /* 156 */:
            case o0 /* 157 */:
            case p0 /* 158 */:
            case 159:
                int i6 = i - 152;
                e(i6);
                if (this.q != i6) {
                    this.q = i6;
                    this.m = this.l[i6];
                    return;
                }
                return;
        }
    }

    private void c(int i) {
        if (i > 7) {
            if (i <= 15) {
                this.j.c(8);
            } else if (i <= 23) {
                this.j.c(16);
            } else if (i <= 31) {
                this.j.c(24);
            }
        }
    }

    private List<Cue> f() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.l[i].f() && this.l[i].g()) {
                arrayList.add(this.l[i].b());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.android.exoplayer2.text.j.d
    protected void a(f fVar) {
        this.i.a(fVar.q0.array(), fVar.q0.limit());
        while (this.i.a() >= 3) {
            int x2 = this.i.x() & 7;
            int i = x2 & 3;
            boolean z2 = false;
            boolean z3 = (x2 & 4) == 4;
            byte x3 = (byte) this.i.x();
            byte x4 = (byte) this.i.x();
            if (i == 2 || i == 3) {
                if (z3) {
                    if (i == 3) {
                        e();
                        int i2 = (x3 & 192) >> 6;
                        int i3 = x3 & 63;
                        if (i3 == 0) {
                            i3 = 64;
                        }
                        this.p = new b(i2, i3);
                        b bVar = this.p;
                        byte[] bArr = bVar.f5351c;
                        int i4 = bVar.f5352d;
                        bVar.f5352d = i4 + 1;
                        bArr[i4] = x4;
                    } else {
                        if (i == 2) {
                            z2 = true;
                        }
                        com.google.android.exoplayer2.util.a.a(z2);
                        b bVar2 = this.p;
                        if (bVar2 == null) {
                            Log.e(r, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.f5351c;
                            int i5 = bVar2.f5352d;
                            bVar2.f5352d = i5 + 1;
                            bArr2[i5] = x3;
                            int i6 = bVar2.f5352d;
                            bVar2.f5352d = i6 + 1;
                            bArr2[i6] = x4;
                        }
                    }
                    b bVar3 = this.p;
                    if (bVar3.f5352d == (bVar3.f5350b * 2) - 1) {
                        e();
                    }
                }
            }
        }
    }

    private void e(int i) {
        a aVar = this.l[i];
        this.j.c(2);
        boolean e = this.j.e();
        boolean e2 = this.j.e();
        boolean e3 = this.j.e();
        int a2 = this.j.a(3);
        boolean e4 = this.j.e();
        int a3 = this.j.a(7);
        int a4 = this.j.a(8);
        int a5 = this.j.a(4);
        int a6 = this.j.a(4);
        this.j.c(2);
        int a7 = this.j.a(6);
        this.j.c(2);
        aVar.a(e, e2, e3, a2, e4, a3, a4, a6, a7, a5, this.j.a(3), this.j.a(3));
    }

    private void i() {
        this.j.c(4);
        int a2 = this.j.a(4);
        this.j.c(2);
        this.m.a(a2, this.j.a(6));
    }

    private void a(int i) {
        if (i == 0) {
            return;
        }
        if (i == 3) {
            this.n = f();
        } else if (i != 8) {
            switch (i) {
                case 12:
                    l();
                    return;
                case 13:
                    this.m.a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i >= 17 && i <= 23) {
                        Log.w(r, "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.j.c(8);
                        return;
                    } else if (i < 24 || i > 31) {
                        Log.w(r, "Invalid C0 command: " + i);
                        return;
                    } else {
                        Log.w(r, "Currently unsupported COMMAND_P16 Command: " + i);
                        this.j.c(16);
                        return;
                    }
            }
        } else {
            this.m.a();
        }
    }

    private void h() {
        int a2 = a.a(this.j.a(2), this.j.a(2), this.j.a(2), this.j.a(2));
        int a3 = a.a(this.j.a(2), this.j.a(2), this.j.a(2), this.j.a(2));
        this.j.c(2);
        this.m.a(a2, a3, a.b(this.j.a(2), this.j.a(2), this.j.a(2)));
    }
}
