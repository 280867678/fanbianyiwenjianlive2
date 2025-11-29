package com.google.android.exoplayer2.extractor.ts;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.q;
import java.util.Arrays;

/* compiled from: H262Reader.java */
/* loaded from: classes.dex */
public final class h implements g {
    private static final int n = 0;
    private static final int o = 179;
    private static final int p = 181;
    private static final int q = 184;
    private static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a  reason: collision with root package name */
    private String f4848a;

    /* renamed from: b  reason: collision with root package name */
    private o f4849b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4850c;

    /* renamed from: d  reason: collision with root package name */
    private long f4851d;
    private final boolean[] e = new boolean[4];
    private final a f = new a(128);
    private long g;
    private boolean h;
    private long i;
    private long j;
    private long k;
    private boolean l;
    private boolean m;

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        com.google.android.exoplayer2.util.o.a(this.e);
        this.f.a();
        this.g = 0L;
        this.h = false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: H262Reader.java */
    /* loaded from: classes.dex */
    public static final class a {
        private static final byte[] e = {0, 0, 1};

        /* renamed from: a  reason: collision with root package name */
        private boolean f4852a;

        /* renamed from: b  reason: collision with root package name */
        public int f4853b;

        /* renamed from: c  reason: collision with root package name */
        public int f4854c;

        /* renamed from: d  reason: collision with root package name */
        public byte[] f4855d;

        public a(int i) {
            this.f4855d = new byte[i];
        }

        public void a() {
            this.f4852a = false;
            this.f4853b = 0;
            this.f4854c = 0;
        }

        public boolean a(int i, int i2) {
            if (this.f4852a) {
                this.f4853b -= i2;
                if (this.f4854c == 0 && i == h.p) {
                    this.f4854c = this.f4853b;
                } else {
                    this.f4852a = false;
                    return true;
                }
            } else if (i == h.o) {
                this.f4852a = true;
            }
            byte[] bArr = e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.f4852a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f4855d;
                int length = bArr2.length;
                int i4 = this.f4853b;
                if (length < i4 + i3) {
                    this.f4855d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f4855d, this.f4853b, i3);
                this.f4853b += i3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        dVar.a();
        this.f4848a = dVar.b();
        this.f4849b = gVar.a(dVar.c(), 2);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(long j, boolean z) {
        this.i = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(q qVar) {
        boolean z;
        int c2 = qVar.c();
        int d2 = qVar.d();
        byte[] bArr = qVar.f5683a;
        this.g += qVar.a();
        this.f4849b.a(qVar, qVar.a());
        while (true) {
            int a2 = com.google.android.exoplayer2.util.o.a(bArr, c2, d2, this.e);
            if (a2 == d2) {
                break;
            }
            int i = a2 + 3;
            int i2 = qVar.f5683a[i] & 255;
            if (!this.f4850c) {
                int i3 = a2 - c2;
                if (i3 > 0) {
                    this.f.a(bArr, c2, a2);
                }
                if (this.f.a(i2, i3 < 0 ? -i3 : 0)) {
                    Pair<Format, Long> a3 = a(this.f, this.f4848a);
                    this.f4849b.a((Format) a3.first);
                    this.f4851d = ((Long) a3.second).longValue();
                    this.f4850c = true;
                }
            }
            if (i2 == 0 || i2 == o) {
                int i4 = d2 - a2;
                if (this.h && this.m && this.f4850c) {
                    this.f4849b.a(this.k, this.l ? 1 : 0, ((int) (this.g - this.j)) - i4, i4, null);
                }
                if (!this.h || this.m) {
                    this.j = this.g - i4;
                    long j = this.i;
                    if (j == C.f4435b) {
                        j = this.h ? this.k + this.f4851d : 0L;
                    }
                    this.k = j;
                    z = false;
                    this.l = false;
                    this.i = C.f4435b;
                    this.h = true;
                } else {
                    z = false;
                }
                if (i2 == 0) {
                    z = true;
                }
                this.m = z;
            } else if (i2 == q) {
                this.l = true;
            }
            c2 = i;
        }
        if (!this.f4850c) {
            this.f.a(bArr, c2, d2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.util.Pair<com.google.android.exoplayer2.Format, java.lang.Long> a(com.google.android.exoplayer2.extractor.ts.h.a r20, java.lang.String r21) {
        /*
            r0 = r20
            byte[] r1 = r0.f4855d
            int r2 = r0.f4853b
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
            if (r3 < 0) goto L_0x0092
            double[] r7 = com.google.android.exoplayer2.extractor.ts.h.r
            int r8 = r7.length
            if (r3 >= r8) goto L_0x0092
            r5 = r7[r3]
            int r0 = r0.f4854c
            int r0 = r0 + 9
            r3 = r1[r0]
            r3 = r3 & 96
            int r3 = r3 >> r4
            r0 = r1[r0]
            r0 = r0 & 31
            if (r3 == r0) goto L_0x008b
            double r3 = (double) r3
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r7
            int r0 = r0 + 1
            double r0 = (double) r0
            double r3 = r3 / r0
            double r5 = r5 * r3
        L_0x008b:
            r0 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r0 = r0 / r5
            long r5 = (long) r0
        L_0x0092:
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            android.util.Pair r0 = android.util.Pair.create(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.h.a(com.google.android.exoplayer2.extractor.ts.h$a, java.lang.String):android.util.Pair");
    }
}
