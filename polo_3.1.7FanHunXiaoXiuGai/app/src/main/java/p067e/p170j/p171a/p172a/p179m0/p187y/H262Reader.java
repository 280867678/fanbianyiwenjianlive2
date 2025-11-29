package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.util.Pair;
import com.alibaba.fastjson.asm.Opcodes;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.m */
/* loaded from: classes.dex */
public final class H262Reader implements ElementaryStreamReader {

    /* renamed from: q */
    public static final double[] f14600q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a */
    public String f14601a;

    /* renamed from: b */
    public TrackOutput f14602b;

    /* renamed from: c */
    public boolean f14603c;

    /* renamed from: d */
    public long f14604d;

    /* renamed from: e */
    public final UserDataReader f14605e;

    /* renamed from: f */
    public final ParsableByteArray f14606f;

    /* renamed from: g */
    public final boolean[] f14607g;

    /* renamed from: h */
    public final C4464a f14608h;

    /* renamed from: i */
    public final NalUnitTargetBuffer f14609i;

    /* renamed from: j */
    public long f14610j;

    /* renamed from: k */
    public boolean f14611k;

    /* renamed from: l */
    public long f14612l;

    /* renamed from: m */
    public long f14613m;

    /* renamed from: n */
    public long f14614n;

    /* renamed from: o */
    public boolean f14615o;

    /* renamed from: p */
    public boolean f14616p;

    public H262Reader() {
        this(null);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        NalUnitUtil.m6155a(this.f14607g);
        this.f14608h.m7894a();
        if (this.f14605e != null) {
            this.f14609i.m7844b();
        }
        this.f14610j = 0L;
        this.f14611k = false;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
    }

    public H262Reader(UserDataReader g0Var) {
        this.f14605e = g0Var;
        this.f14607g = new boolean[4];
        this.f14608h = new C4464a(128);
        if (g0Var != null) {
            this.f14609i = new NalUnitTargetBuffer(Opcodes.GETSTATIC, 128);
            this.f14606f = new ParsableByteArray();
            return;
        }
        this.f14609i = null;
        this.f14606f = null;
    }

    /* compiled from: H262Reader.java */
    /* renamed from: e.j.a.a.m0.y.m$a */
    /* loaded from: classes.dex */
    public static final class C4464a {

        /* renamed from: e */
        public static final byte[] f14617e = {0, 0, 1};

        /* renamed from: a */
        public boolean f14618a;

        /* renamed from: b */
        public int f14619b;

        /* renamed from: c */
        public int f14620c;

        /* renamed from: d */
        public byte[] f14621d;

        public C4464a(int i) {
            this.f14621d = new byte[i];
        }

        /* renamed from: a */
        public void m7894a() {
            this.f14618a = false;
            this.f14619b = 0;
            this.f14620c = 0;
        }

        /* renamed from: a */
        public boolean m7893a(int i, int i2) {
            if (this.f14618a) {
                this.f14619b -= i2;
                if (this.f14620c == 0 && i == 181) {
                    this.f14620c = this.f14619b;
                } else {
                    this.f14618a = false;
                    return true;
                }
            } else if (i == 179) {
                this.f14618a = true;
            }
            byte[] bArr = f14617e;
            m7892a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: a */
        public void m7892a(byte[] bArr, int i, int i2) {
            if (this.f14618a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f14621d;
                int length = bArr2.length;
                int i4 = this.f14619b;
                if (length < i4 + i3) {
                    this.f14621d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f14621d, this.f14619b, i3);
                this.f14619b += i3;
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14601a = dVar.m7939b();
        this.f14602b = iVar.mo7098a(dVar.m7938c(), 2);
        UserDataReader g0Var = this.f14605e;
        if (g0Var != null) {
            g0Var.m7923a(iVar, dVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        this.f14612l = j;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) {
        int i;
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        byte[] bArr = vVar.f16474a;
        this.f14610j += vVar.m6129a();
        this.f14602b.mo7421a(vVar, vVar.m6129a());
        while (true) {
            int a = NalUnitUtil.m6156a(bArr, c, d, this.f14607g);
            if (a == d) {
                break;
            }
            int i2 = a + 3;
            int i3 = vVar.f16474a[i2] & Constants.UNKNOWN;
            int i4 = a - c;
            boolean z = false;
            if (!this.f14603c) {
                if (i4 > 0) {
                    this.f14608h.m7892a(bArr, c, a);
                }
                if (this.f14608h.m7893a(i3, i4 < 0 ? -i4 : 0)) {
                    Pair<Format, Long> a2 = m7895a(this.f14608h, this.f14601a);
                    this.f14602b.mo7242a((Format) a2.first);
                    this.f14604d = ((Long) a2.second).longValue();
                    this.f14603c = true;
                }
            }
            if (this.f14605e != null) {
                if (i4 > 0) {
                    this.f14609i.m7845a(bArr, c, a);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f14609i.m7846a(i)) {
                    NalUnitTargetBuffer sVar = this.f14609i;
                    this.f14606f.m6124a(this.f14609i.f14739d, NalUnitUtil.m6152c(sVar.f14739d, sVar.f14740e));
                    this.f14605e.m7924a(this.f14614n, this.f14606f);
                }
                if (i3 == 178 && vVar.f16474a[a + 2] == 1) {
                    this.f14609i.m7843b(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = d - a;
                if (this.f14611k && this.f14616p && this.f14603c) {
                    this.f14602b.mo7426a(this.f14614n, this.f14615o ? 1 : 0, ((int) (this.f14610j - this.f14613m)) - i5, i5, null);
                }
                if (!this.f14611k || this.f14616p) {
                    this.f14613m = this.f14610j - i5;
                    long j = this.f14612l;
                    if (j == -9223372036854775807L) {
                        j = this.f14611k ? this.f14614n + this.f14604d : 0L;
                    }
                    this.f14614n = j;
                    this.f14615o = false;
                    this.f14612l = -9223372036854775807L;
                    this.f14611k = true;
                }
                if (i3 == 0) {
                    z = true;
                }
                this.f14616p = z;
            } else if (i3 == 184) {
                this.f14615o = true;
            }
            c = i2;
        }
        if (!this.f14603c) {
            this.f14608h.m7892a(bArr, c, d);
        }
        if (this.f14605e != null) {
            this.f14609i.m7845a(bArr, c, d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<com.google.android.exoplayer2.Format, java.lang.Long> m7895a(p067e.p170j.p171a.p172a.p179m0.p187y.H262Reader.C4464a r20, java.lang.String r21) {
        /*
            r0 = r20
            byte[] r1 = r0.f14621d
            int r2 = r0.f14619b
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
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.Format.m19265a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r5 = 0
            r3 = r1[r3]
            r3 = r3 & 15
            int r3 = r3 + (-1)
            if (r3 < 0) goto L_0x0098
            double[] r7 = p067e.p170j.p171a.p172a.p179m0.p187y.H262Reader.f14600q
            int r8 = r7.length
            if (r3 >= r8) goto L_0x0098
            r5 = r7[r3]
            int r0 = r0.f14620c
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p179m0.p187y.H262Reader.m7895a(e.j.a.a.m0.y.m$a, java.lang.String):android.util.Pair");
    }
}
