package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.o;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.r;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: H264Reader.java */
/* loaded from: classes.dex */
public final class i implements g {
    private static final int o = 6;
    private static final int p = 7;
    private static final int q = 8;

    /* renamed from: a  reason: collision with root package name */
    private final s f4856a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4857b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f4858c;
    private long g;
    private String i;
    private o j;
    private b k;
    private boolean l;
    private long m;
    private final boolean[] h = new boolean[3];

    /* renamed from: d  reason: collision with root package name */
    private final n f4859d = new n(7, 128);
    private final n e = new n(8, 128);
    private final n f = new n(6, 128);
    private final q n = new q();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: H264Reader.java */
    /* loaded from: classes.dex */
    public static final class b {
        private static final int s = 128;
        private static final int t = 1;
        private static final int u = 2;
        private static final int v = 5;
        private static final int w = 9;

        /* renamed from: a  reason: collision with root package name */
        private final o f4860a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f4861b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f4862c;
        private int h;
        private int i;
        private long j;
        private boolean k;
        private long l;
        private boolean o;
        private long p;
        private long q;
        private boolean r;

        /* renamed from: d  reason: collision with root package name */
        private final SparseArray<o.b> f4863d = new SparseArray<>();
        private final SparseArray<o.a> e = new SparseArray<>();
        private a m = new a();
        private a n = new a();
        private byte[] g = new byte[128];
        private final r f = new r(this.g, 0, 0);

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: H264Reader.java */
        /* loaded from: classes.dex */
        public static final class a {
            private static final int q = 2;
            private static final int r = 7;

            /* renamed from: a  reason: collision with root package name */
            private boolean f4864a;

            /* renamed from: b  reason: collision with root package name */
            private boolean f4865b;

            /* renamed from: c  reason: collision with root package name */
            private o.b f4866c;

            /* renamed from: d  reason: collision with root package name */
            private int f4867d;
            private int e;
            private int f;
            private int g;
            private boolean h;
            private boolean i;
            private boolean j;
            private boolean k;
            private int l;
            private int m;
            private int n;
            private int o;
            private int p;

            private a() {
            }

            public boolean b() {
                int i;
                return this.f4865b && ((i = this.e) == 7 || i == 2);
            }

            public void a() {
                this.f4865b = false;
                this.f4864a = false;
            }

            public void a(int i) {
                this.e = i;
                this.f4865b = true;
            }

            public void a(o.b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f4866c = bVar;
                this.f4867d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = z;
                this.i = z2;
                this.j = z3;
                this.k = z4;
                this.l = i5;
                this.m = i6;
                this.n = i7;
                this.o = i8;
                this.p = i9;
                this.f4864a = true;
                this.f4865b = true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean a(a aVar) {
                boolean z;
                boolean z2;
                if (this.f4864a) {
                    if (!aVar.f4864a || this.f != aVar.f || this.g != aVar.g || this.h != aVar.h) {
                        return true;
                    }
                    if (this.i && aVar.i && this.j != aVar.j) {
                        return true;
                    }
                    int i = this.f4867d;
                    int i2 = aVar.f4867d;
                    if (i != i2 && (i == 0 || i2 == 0)) {
                        return true;
                    }
                    if (this.f4866c.h == 0 && aVar.f4866c.h == 0 && (this.m != aVar.m || this.n != aVar.n)) {
                        return true;
                    }
                    if ((this.f4866c.h == 1 && aVar.f4866c.h == 1 && (this.o != aVar.o || this.p != aVar.p)) || (z = this.k) != (z2 = aVar.k)) {
                        return true;
                    }
                    if (z && z2 && this.l != aVar.l) {
                        return true;
                    }
                }
                return false;
            }
        }

        public b(com.google.android.exoplayer2.e0.o oVar, boolean z, boolean z2) {
            this.f4860a = oVar;
            this.f4861b = z;
            this.f4862c = z2;
            b();
        }

        public boolean a() {
            return this.f4862c;
        }

        public void b() {
            this.k = false;
            this.o = false;
            this.n.a();
        }

        public void a(o.b bVar) {
            this.f4863d.append(bVar.f5675a, bVar);
        }

        public void a(o.a aVar) {
            this.e.append(aVar.f5672a, aVar);
        }

        public void a(long j, int i, long j2) {
            this.i = i;
            this.l = j2;
            this.j = j;
            if (!this.f4861b || this.i != 1) {
                if (this.f4862c) {
                    int i2 = this.i;
                    if (!(i2 == 5 || i2 == 1 || i2 == 2)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            a aVar = this.m;
            this.m = this.n;
            this.n = aVar;
            this.n.a();
            this.h = 0;
            this.k = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x011a  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 410
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.i.b.a(byte[], int, int):void");
        }

        public void a(long j, int i) {
            boolean z = false;
            if (this.i == 9 || (this.f4862c && this.n.a(this.m))) {
                if (this.o) {
                    a(i + ((int) (j - this.j)));
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.o = true;
            }
            boolean z2 = this.r;
            int i2 = this.i;
            if (i2 == 5 || (this.f4861b && i2 == 1 && this.n.b())) {
                z = true;
            }
            this.r = z2 | z;
        }

        private void a(int i) {
            boolean z = this.r;
            this.f4860a.a(this.q, z ? 1 : 0, (int) (this.j - this.p), i, null);
        }
    }

    public i(s sVar, boolean z, boolean z2) {
        this.f4856a = sVar;
        this.f4857b = z;
        this.f4858c = z2;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        com.google.android.exoplayer2.util.o.a(this.h);
        this.f4859d.b();
        this.e.b();
        this.f.b();
        this.k.b();
        this.g = 0L;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        dVar.a();
        this.i = dVar.b();
        this.j = gVar.a(dVar.c(), 2);
        this.k = new b(this.j, this.f4857b, this.f4858c);
        this.f4856a.a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(long j, boolean z) {
        this.m = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(q qVar) {
        int c2 = qVar.c();
        int d2 = qVar.d();
        byte[] bArr = qVar.f5683a;
        this.g += qVar.a();
        this.j.a(qVar, qVar.a());
        while (true) {
            int a2 = com.google.android.exoplayer2.util.o.a(bArr, c2, d2, this.h);
            if (a2 == d2) {
                a(bArr, c2, d2);
                return;
            }
            int b2 = com.google.android.exoplayer2.util.o.b(bArr, a2);
            int i = a2 - c2;
            if (i > 0) {
                a(bArr, c2, a2);
            }
            int i2 = d2 - a2;
            long j = this.g - i2;
            a(j, i2, i < 0 ? -i : 0, this.m);
            a(j, b2, this.m);
            c2 = a2 + 3;
        }
    }

    private void a(long j, int i, long j2) {
        if (!this.l || this.k.a()) {
            this.f4859d.b(i);
            this.e.b(i);
        }
        this.f.b(i);
        this.k.a(j, i, j2);
    }

    private void a(byte[] bArr, int i, int i2) {
        if (!this.l || this.k.a()) {
            this.f4859d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    private void a(long j, int i, int i2, long j2) {
        if (!this.l || this.k.a()) {
            this.f4859d.a(i2);
            this.e.a(i2);
            if (!this.l) {
                if (this.f4859d.a() && this.e.a()) {
                    ArrayList arrayList = new ArrayList();
                    n nVar = this.f4859d;
                    arrayList.add(Arrays.copyOf(nVar.f4891d, nVar.e));
                    n nVar2 = this.e;
                    arrayList.add(Arrays.copyOf(nVar2.f4891d, nVar2.e));
                    n nVar3 = this.f4859d;
                    o.b c2 = com.google.android.exoplayer2.util.o.c(nVar3.f4891d, 3, nVar3.e);
                    n nVar4 = this.e;
                    o.a b2 = com.google.android.exoplayer2.util.o.b(nVar4.f4891d, 3, nVar4.e);
                    this.j.a(Format.a(this.i, n.h, (String) null, -1, -1, c2.f5676b, c2.f5677c, -1.0f, arrayList, -1, c2.f5678d, (DrmInitData) null));
                    this.l = true;
                    this.k.a(c2);
                    this.k.a(b2);
                    this.f4859d.b();
                    this.e.b();
                }
            } else if (this.f4859d.a()) {
                n nVar5 = this.f4859d;
                this.k.a(com.google.android.exoplayer2.util.o.c(nVar5.f4891d, 3, nVar5.e));
                this.f4859d.b();
            } else if (this.e.a()) {
                n nVar6 = this.e;
                this.k.a(com.google.android.exoplayer2.util.o.b(nVar6.f4891d, 3, nVar6.e));
                this.e.b();
            }
        }
        if (this.f.a(i2)) {
            n nVar7 = this.f;
            this.n.a(this.f.f4891d, com.google.android.exoplayer2.util.o.c(nVar7.f4891d, nVar7.e));
            this.n.e(4);
            this.f4856a.a(j2, this.n);
        }
        this.k.a(j, i);
    }
}
