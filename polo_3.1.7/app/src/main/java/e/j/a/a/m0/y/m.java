package e.j.a.a.m0.y;

import android.util.Pair;
import com.alibaba.fastjson.asm.Opcodes;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.s;
import e.j.a.a.w0.v;
import java.util.Arrays;

/* compiled from: H262Reader.java */
/* loaded from: classes.dex */
public final class m implements l {
    public static final double[] q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a  reason: collision with root package name */
    public String f9638a;

    /* renamed from: b  reason: collision with root package name */
    public q f9639b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9640c;

    /* renamed from: d  reason: collision with root package name */
    public long f9641d;

    /* renamed from: e  reason: collision with root package name */
    public final g0 f9642e;

    /* renamed from: f  reason: collision with root package name */
    public final v f9643f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean[] f9644g;

    /* renamed from: h  reason: collision with root package name */
    public final a f9645h;

    /* renamed from: i  reason: collision with root package name */
    public final s f9646i;
    public long j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;

    public m() {
        this(null);
    }

    @Override // e.j.a.a.m0.y.l
    public void a() {
        s.a(this.f9644g);
        this.f9645h.a();
        if (this.f9642e != null) {
            this.f9646i.b();
        }
        this.j = 0L;
        this.k = false;
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
    }

    public m(g0 g0Var) {
        this.f9642e = g0Var;
        this.f9644g = new boolean[4];
        this.f9645h = new a(128);
        if (g0Var != null) {
            this.f9646i = new s(Opcodes.GETSTATIC, 128);
            this.f9643f = new v();
            return;
        }
        this.f9646i = null;
        this.f9643f = null;
    }

    /* compiled from: H262Reader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: e  reason: collision with root package name */
        public static final byte[] f9647e = {0, 0, 1};

        /* renamed from: a  reason: collision with root package name */
        public boolean f9648a;

        /* renamed from: b  reason: collision with root package name */
        public int f9649b;

        /* renamed from: c  reason: collision with root package name */
        public int f9650c;

        /* renamed from: d  reason: collision with root package name */
        public byte[] f9651d;

        public a(int i2) {
            this.f9651d = new byte[i2];
        }

        public void a() {
            this.f9648a = false;
            this.f9649b = 0;
            this.f9650c = 0;
        }

        public boolean a(int i2, int i3) {
            if (this.f9648a) {
                this.f9649b -= i3;
                if (this.f9650c == 0 && i2 == 181) {
                    this.f9650c = this.f9649b;
                } else {
                    this.f9648a = false;
                    return true;
                }
            } else if (i2 == 179) {
                this.f9648a = true;
            }
            byte[] bArr = f9647e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void a(byte[] bArr, int i2, int i3) {
            if (this.f9648a) {
                int i4 = i3 - i2;
                byte[] bArr2 = this.f9651d;
                int length = bArr2.length;
                int i5 = this.f9649b;
                if (length < i5 + i4) {
                    this.f9651d = Arrays.copyOf(bArr2, (i5 + i4) * 2);
                }
                System.arraycopy(bArr, i2, this.f9651d, this.f9649b, i4);
                this.f9649b += i4;
            }
        }
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        dVar.a();
        this.f9638a = dVar.b();
        this.f9639b = iVar.a(dVar.c(), 2);
        g0 g0Var = this.f9642e;
        if (g0Var != null) {
            g0Var.a(iVar, dVar);
        }
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        this.l = j;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) {
        int i2;
        int c2 = vVar.c();
        int d2 = vVar.d();
        byte[] bArr = vVar.f10906a;
        this.j += vVar.a();
        this.f9639b.a(vVar, vVar.a());
        while (true) {
            int a2 = s.a(bArr, c2, d2, this.f9644g);
            if (a2 == d2) {
                break;
            }
            int i3 = a2 + 3;
            int i4 = vVar.f10906a[i3] & Constants.UNKNOWN;
            int i5 = a2 - c2;
            boolean z = false;
            if (!this.f9640c) {
                if (i5 > 0) {
                    this.f9645h.a(bArr, c2, a2);
                }
                if (this.f9645h.a(i4, i5 < 0 ? -i5 : 0)) {
                    Pair<Format, Long> a3 = a(this.f9645h, this.f9638a);
                    this.f9639b.a((Format) a3.first);
                    this.f9641d = ((Long) a3.second).longValue();
                    this.f9640c = true;
                }
            }
            if (this.f9642e != null) {
                if (i5 > 0) {
                    this.f9646i.a(bArr, c2, a2);
                    i2 = 0;
                } else {
                    i2 = -i5;
                }
                if (this.f9646i.a(i2)) {
                    s sVar = this.f9646i;
                    this.f9643f.a(this.f9646i.f9724d, s.c(sVar.f9724d, sVar.f9725e));
                    this.f9642e.a(this.n, this.f9643f);
                }
                if (i4 == 178 && vVar.f10906a[a2 + 2] == 1) {
                    this.f9646i.b(i4);
                }
            }
            if (i4 == 0 || i4 == 179) {
                int i6 = d2 - a2;
                if (this.k && this.p && this.f9640c) {
                    this.f9639b.a(this.n, this.o ? 1 : 0, ((int) (this.j - this.m)) - i6, i6, null);
                }
                if (!this.k || this.p) {
                    this.m = this.j - i6;
                    long j = this.l;
                    if (j == -9223372036854775807L) {
                        j = this.k ? this.n + this.f9641d : 0L;
                    }
                    this.n = j;
                    this.o = false;
                    this.l = -9223372036854775807L;
                    this.k = true;
                }
                if (i4 == 0) {
                    z = true;
                }
                this.p = z;
            } else if (i4 == 184) {
                this.o = true;
            }
            c2 = i3;
        }
        if (!this.f9640c) {
            this.f9645h.a(bArr, c2, d2);
        }
        if (this.f9642e != null) {
            this.f9646i.a(bArr, c2, d2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<com.google.android.exoplayer2.Format, java.lang.Long> a(e.j.a.a.m0.y.m.a r20, java.lang.String r21) {
        /*
            r0 = r20
            byte[] r1 = r0.f9651d
            int r2 = r0.f9649b
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            r2 = 4
            r3 = r1[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = 5
            r5 = r1[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r6 = 6
            r6 = r1[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r3 = r3 << r2
            int r7 = r5 >> 4
            r13 = r3 | r7
            r3 = r5 & 15
            int r3 = r3 << 8
            r14 = r3 | r6
            r3 = 7
            r5 = r1[r3]
            r5 = r5 & 240(0xf0, float:3.36E-43)
            int r5 = r5 >> r2
            r6 = 2
            if (r5 == r6) goto L_0x0043
            r6 = 3
            if (r5 == r6) goto L_0x003d
            if (r5 == r2) goto L_0x0037
            r2 = 1065353216(0x3f800000, float:1.0)
            r18 = 1065353216(0x3f800000, float:1.0)
            goto L_0x004c
        L_0x0037:
            int r2 = r14 * 121
            float r2 = (float) r2
            int r5 = r13 * 100
            goto L_0x0048
        L_0x003d:
            int r2 = r14 * 16
            float r2 = (float) r2
            int r5 = r13 * 9
            goto L_0x0048
        L_0x0043:
            int r2 = r14 * 4
            float r2 = (float) r2
            int r5 = r13 * 3
        L_0x0048:
            float r5 = (float) r5
            float r2 = r2 / r5
            r18 = r2
        L_0x004c:
            r10 = 0
            r11 = -1
            r12 = -1
            r15 = -1082130432(0xffffffffbf800000, float:-1.0)
            java.util.List r16 = java.util.Collections.singletonList(r1)
            r17 = -1
            r19 = 0
            java.lang.String r9 = "video/mpeg2"
            r8 = r21
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.Format.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r5 = 0
            r3 = r1[r3]
            r3 = r3 & 15
            int r3 = r3 + (-1)
            if (r3 < 0) goto L_0x0098
            double[] r7 = e.j.a.a.m0.y.m.q
            int r8 = r7.length
            if (r3 >= r8) goto L_0x0098
            r5 = r7[r3]
            int r0 = r0.f9650c
            int r0 = r0 + 9
            r3 = r1[r0]
            r3 = r3 & 96
            int r3 = r3 >> r4
            r0 = r1[r0]
            r0 = r0 & 31
            if (r3 == r0) goto L_0x0091
            double r3 = (double) r3
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            java.lang.Double.isNaN(r3)
            double r3 = r3 + r7
            int r0 = r0 + 1
            double r0 = (double) r0
            java.lang.Double.isNaN(r0)
            double r3 = r3 / r0
            double r5 = r5 * r3
        L_0x0091:
            r0 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r0 = r0 / r5
            long r5 = (long) r0
        L_0x0098:
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            android.util.Pair r0 = android.util.Pair.create(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m0.y.m.a(e.j.a.a.m0.y.m$a, java.lang.String):android.util.Pair");
    }
}
