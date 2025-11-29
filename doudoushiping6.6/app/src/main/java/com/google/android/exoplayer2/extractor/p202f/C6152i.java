package com.google.android.exoplayer2.extractor.p202f;

import android.util.Pair;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6830o;
import com.google.android.exoplayer2.util.C6836r;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.f.i */
/* loaded from: classes4.dex */
public final class C6152i implements AbstractC6151h {

    /* renamed from: a */
    private static final int f18559a = 0;

    /* renamed from: b */
    private static final int f18560b = 179;

    /* renamed from: c */
    private static final int f18561c = 181;

    /* renamed from: d */
    private static final int f18562d = 184;

    /* renamed from: g */
    private static final double[] f18563g = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: e */
    private String f18564e;

    /* renamed from: f */
    private AbstractC6234o f18565f;

    /* renamed from: h */
    private boolean f18566h;

    /* renamed from: i */
    private long f18567i;

    /* renamed from: j */
    private final boolean[] f18568j = new boolean[4];

    /* renamed from: k */
    private final C6153a f18569k = new C6153a(128);

    /* renamed from: l */
    private long f18570l;

    /* renamed from: m */
    private boolean f18571m;

    /* renamed from: n */
    private long f18572n;

    /* renamed from: o */
    private long f18573o;

    /* renamed from: p */
    private long f18574p;

    /* renamed from: q */
    private boolean f18575q;

    /* renamed from: r */
    private boolean f18576r;

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        C6830o.m47636a(this.f18568j);
        this.f18569k.m50413a();
        this.f18570l = 0L;
        this.f18571m = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        dVar.m50326a();
        this.f18564e = dVar.m50324c();
        this.f18565f = gVar.mo49039a(dVar.m50325b(), 2);
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        this.f18572n = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) {
        boolean z;
        int d = rVar.m47595d();
        int c = rVar.m47597c();
        byte[] bArr = rVar.f22633a;
        this.f18570l += rVar.m47599b();
        this.f18565f.mo48801a(rVar, rVar.m47599b());
        while (true) {
            int a = C6830o.m47637a(bArr, d, c, this.f18568j);
            if (a == c) {
                break;
            }
            int i = a + 3;
            int i2 = rVar.f22633a[i] & 255;
            if (!this.f18566h) {
                int i3 = a - d;
                if (i3 > 0) {
                    this.f18569k.m50411a(bArr, d, a);
                }
                if (this.f18569k.m50412a(i2, i3 < 0 ? -i3 : 0)) {
                    Pair<Format, Long> a2 = m50414a(this.f18569k, this.f18564e);
                    this.f18565f.mo48808a((Format) a2.first);
                    this.f18567i = ((Long) a2.second).longValue();
                    this.f18566h = true;
                }
            }
            if (i2 == 0 || i2 == 179) {
                int i4 = c - a;
                if (this.f18571m && this.f18576r && this.f18566h) {
                    this.f18565f.mo48812a(this.f18574p, this.f18575q ? 1 : 0, ((int) (this.f18570l - this.f18573o)) - i4, i4, null);
                }
                if (!this.f18571m || this.f18576r) {
                    this.f18573o = this.f18570l - i4;
                    long j = this.f18572n;
                    if (j == C6011c.f17743b) {
                        j = this.f18571m ? this.f18574p + this.f18567i : 0L;
                    }
                    this.f18574p = j;
                    z = false;
                    this.f18575q = false;
                    this.f18572n = C6011c.f17743b;
                    this.f18571m = true;
                } else {
                    z = false;
                }
                if (i2 == 0) {
                    z = true;
                }
                this.f18576r = z;
            } else if (i2 == 184) {
                this.f18575q = true;
            }
            d = i;
        }
        if (!this.f18566h) {
            this.f18569k.m50411a(bArr, d, c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.util.Pair<com.google.android.exoplayer2.Format, java.lang.Long> m50414a(com.google.android.exoplayer2.extractor.p202f.C6152i.C6153a r20, java.lang.String r21) {
        /*
            r0 = r20
            byte[] r1 = r0.f18580c
            int r2 = r0.f18578a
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
            if (r5 == r6) goto L43
            r6 = 3
            if (r5 == r6) goto L3d
            if (r5 == r2) goto L37
            r2 = 1065353216(0x3f800000, float:1.0)
            r18 = 1065353216(0x3f800000, float:1.0)
            goto L4c
        L37:
            int r2 = r14 * 121
            float r2 = (float) r2
            int r5 = r13 * 100
            goto L48
        L3d:
            int r2 = r14 * 16
            float r2 = (float) r2
            int r5 = r13 * 9
            goto L48
        L43:
            int r2 = r14 * 4
            float r2 = (float) r2
            int r5 = r13 * 3
        L48:
            float r5 = (float) r5
            float r2 = r2 / r5
            r18 = r2
        L4c:
            r10 = 0
            r11 = -1
            r12 = -1
            r15 = -1082130432(0xffffffffbf800000, float:-1.0)
            java.util.List r16 = java.util.Collections.singletonList(r1)
            r17 = -1
            r19 = 0
            java.lang.String r9 = "video/mpeg2"
            r8 = r21
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.Format.m51136a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r5 = 0
            r3 = r1[r3]
            r3 = r3 & 15
            int r3 = r3 + (-1)
            if (r3 < 0) goto L98
            double[] r7 = com.google.android.exoplayer2.extractor.p202f.C6152i.f18563g
            int r8 = r7.length
            if (r3 >= r8) goto L98
            r5 = r7[r3]
            int r0 = r0.f18579b
            int r0 = r0 + 9
            r3 = r1[r0]
            r3 = r3 & 96
            int r3 = r3 >> r4
            r0 = r1[r0]
            r0 = r0 & 31
            if (r3 == r0) goto L91
            double r3 = (double) r3
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            java.lang.Double.isNaN(r3)
            double r3 = r3 + r7
            int r0 = r0 + 1
            double r0 = (double) r0
            java.lang.Double.isNaN(r0)
            double r3 = r3 / r0
            double r5 = r5 * r3
        L91:
            r0 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r0 = r0 / r5
            long r5 = (long) r0
        L98:
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            android.util.Pair r0 = android.util.Pair.create(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p202f.C6152i.m50414a(com.google.android.exoplayer2.extractor.f.i$a, java.lang.String):android.util.Pair");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.f.i$a */
    /* loaded from: classes4.dex */
    public static final class C6153a {

        /* renamed from: d */
        private static final byte[] f18577d = {0, 0, 1};

        /* renamed from: a */
        public int f18578a;

        /* renamed from: b */
        public int f18579b;

        /* renamed from: c */
        public byte[] f18580c;

        /* renamed from: e */
        private boolean f18581e;

        public C6153a(int i) {
            this.f18580c = new byte[i];
        }

        /* renamed from: a */
        public void m50413a() {
            this.f18581e = false;
            this.f18578a = 0;
            this.f18579b = 0;
        }

        /* renamed from: a */
        public boolean m50412a(int i, int i2) {
            if (this.f18581e) {
                this.f18578a -= i2;
                if (this.f18579b == 0 && i == 181) {
                    this.f18579b = this.f18578a;
                } else {
                    this.f18581e = false;
                    return true;
                }
            } else if (i == 179) {
                this.f18581e = true;
            }
            byte[] bArr = f18577d;
            m50411a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: a */
        public void m50411a(byte[] bArr, int i, int i2) {
            if (this.f18581e) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f18580c;
                int length = bArr2.length;
                int i4 = this.f18578a;
                if (length < i4 + i3) {
                    this.f18580c = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f18580c, this.f18578a, i3);
                this.f18578a += i3;
            }
        }
    }
}
