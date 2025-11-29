package com.google.android.exoplayer2.extractor.ts;

import android.util.Log;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.r;
import java.util.Collections;
import kotlin.jvm.internal.ByteCompanionObject;

/* compiled from: H265Reader.java */
/* loaded from: classes.dex */
public final class j implements g {
    private static final String o = "H265Reader";
    private static final int p = 9;
    private static final int q = 16;
    private static final int r = 21;
    private static final int s = 32;
    private static final int t = 33;
    private static final int u = 34;
    private static final int v = 39;
    private static final int w = 40;

    /* renamed from: a  reason: collision with root package name */
    private final s f4868a;

    /* renamed from: b  reason: collision with root package name */
    private String f4869b;

    /* renamed from: c  reason: collision with root package name */
    private o f4870c;

    /* renamed from: d  reason: collision with root package name */
    private a f4871d;
    private boolean e;
    private long l;
    private long m;
    private final boolean[] f = new boolean[3];
    private final n g = new n(32, 128);
    private final n h = new n(33, 128);
    private final n i = new n(34, 128);
    private final n j = new n(39, 128);
    private final n k = new n(40, 128);
    private final q n = new q();

    public j(s sVar) {
        this.f4868a = sVar;
    }

    private void b(long j, int i, int i2, long j2) {
        if (this.e) {
            this.f4871d.a(j, i, i2, j2);
        } else {
            this.g.b(i2);
            this.h.b(i2);
            this.i.b(i2);
        }
        this.j.b(i2);
        this.k.b(i2);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        com.google.android.exoplayer2.util.o.a(this.f);
        this.g.b();
        this.h.b();
        this.i.b();
        this.j.b();
        this.k.b();
        this.f4871d.a();
        this.l = 0L;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: H265Reader.java */
    /* loaded from: classes.dex */
    public static final class a {
        private static final int n = 2;

        /* renamed from: a  reason: collision with root package name */
        private final o f4872a;

        /* renamed from: b  reason: collision with root package name */
        private long f4873b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f4874c;

        /* renamed from: d  reason: collision with root package name */
        private int f4875d;
        private long e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private long k;
        private long l;
        private boolean m;

        public a(o oVar) {
            this.f4872a = oVar;
        }

        public void a() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public void a(long j, int i, int i2, long j2) {
            this.g = false;
            this.h = false;
            this.e = j2;
            this.f4875d = 0;
            this.f4873b = j;
            boolean z = true;
            if (i2 >= 32) {
                if (!this.j && this.i) {
                    a(i);
                    this.i = false;
                }
                if (i2 <= 34) {
                    this.h = !this.j;
                    this.j = true;
                }
            }
            this.f4874c = i2 >= 16 && i2 <= 21;
            if (!this.f4874c && i2 > 9) {
                z = false;
            }
            this.f = z;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.f) {
                int i3 = this.f4875d;
                int i4 = (i + 2) - i3;
                if (i4 < i2) {
                    this.g = (bArr[i4] & ByteCompanionObject.MIN_VALUE) != 0;
                    this.f = false;
                    return;
                }
                this.f4875d = i3 + (i2 - i);
            }
        }

        public void a(long j, int i) {
            if (this.j && this.g) {
                this.m = this.f4874c;
                this.j = false;
            } else if (this.h || this.g) {
                if (this.i) {
                    a(i + ((int) (j - this.f4873b)));
                }
                this.k = this.f4873b;
                this.l = this.e;
                this.i = true;
                this.m = this.f4874c;
            }
        }

        private void a(int i) {
            boolean z = this.m;
            this.f4872a.a(this.l, z ? 1 : 0, (int) (this.f4873b - this.k), i, null);
        }
    }

    private static void b(r rVar) {
        int d2 = rVar.d();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < d2; i2++) {
            if (i2 != 0) {
                z = rVar.b();
            }
            if (z) {
                rVar.e();
                rVar.d();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (rVar.b()) {
                        rVar.e();
                    }
                }
            } else {
                int d3 = rVar.d();
                int d4 = rVar.d();
                i = d3 + d4;
                for (int i4 = 0; i4 < d3; i4++) {
                    rVar.d();
                    rVar.e();
                }
                for (int i5 = 0; i5 < d4; i5++) {
                    rVar.d();
                    rVar.e();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        dVar.a();
        this.f4869b = dVar.b();
        this.f4870c = gVar.a(dVar.c(), 2);
        this.f4871d = new a(this.f4870c);
        this.f4868a.a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(long j, boolean z) {
        this.m = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(q qVar) {
        while (qVar.a() > 0) {
            int c2 = qVar.c();
            int d2 = qVar.d();
            byte[] bArr = qVar.f5683a;
            this.l += qVar.a();
            this.f4870c.a(qVar, qVar.a());
            while (c2 < d2) {
                int a2 = com.google.android.exoplayer2.util.o.a(bArr, c2, d2, this.f);
                if (a2 == d2) {
                    a(bArr, c2, d2);
                    return;
                }
                int a3 = com.google.android.exoplayer2.util.o.a(bArr, a2);
                int i = a2 - c2;
                if (i > 0) {
                    a(bArr, c2, a2);
                }
                int i2 = d2 - a2;
                long j = this.l - i2;
                a(j, i2, i < 0 ? -i : 0, this.m);
                b(j, i2, a3, this.m);
                c2 = a2 + 3;
            }
        }
    }

    private void a(byte[] bArr, int i, int i2) {
        if (this.e) {
            this.f4871d.a(bArr, i, i2);
        } else {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    private void a(long j, int i, int i2, long j2) {
        if (this.e) {
            this.f4871d.a(j, i);
        } else {
            this.g.a(i2);
            this.h.a(i2);
            this.i.a(i2);
            if (this.g.a() && this.h.a() && this.i.a()) {
                this.f4870c.a(a(this.f4869b, this.g, this.h, this.i));
                this.e = true;
            }
        }
        if (this.j.a(i2)) {
            n nVar = this.j;
            this.n.a(this.j.f4891d, com.google.android.exoplayer2.util.o.c(nVar.f4891d, nVar.e));
            this.n.f(5);
            this.f4868a.a(j2, this.n);
        }
        if (this.k.a(i2)) {
            n nVar2 = this.k;
            this.n.a(this.k.f4891d, com.google.android.exoplayer2.util.o.c(nVar2.f4891d, nVar2.e));
            this.n.f(5);
            this.f4868a.a(j2, this.n);
        }
    }

    private static Format a(String str, n nVar, n nVar2, n nVar3) {
        int i = nVar.e;
        byte[] bArr = new byte[nVar2.e + i + nVar3.e];
        System.arraycopy(nVar.f4891d, 0, bArr, 0, i);
        System.arraycopy(nVar2.f4891d, 0, bArr, nVar.e, nVar2.e);
        System.arraycopy(nVar3.f4891d, 0, bArr, nVar.e + nVar2.e, nVar3.e);
        r rVar = new r(nVar2.f4891d, 0, nVar2.e);
        rVar.c(44);
        int b2 = rVar.b(3);
        rVar.e();
        rVar.c(88);
        rVar.c(8);
        int i2 = 0;
        for (int i3 = 0; i3 < b2; i3++) {
            if (rVar.b()) {
                i2 += 89;
            }
            if (rVar.b()) {
                i2 += 8;
            }
        }
        rVar.c(i2);
        if (b2 > 0) {
            rVar.c((8 - b2) * 2);
        }
        rVar.d();
        int d2 = rVar.d();
        if (d2 == 3) {
            rVar.e();
        }
        int d3 = rVar.d();
        int d4 = rVar.d();
        if (rVar.b()) {
            int d5 = rVar.d();
            int d6 = rVar.d();
            int d7 = rVar.d();
            int d8 = rVar.d();
            d3 -= ((d2 == 1 || d2 == 2) ? 2 : 1) * (d5 + d6);
            d4 -= (d2 == 1 ? 2 : 1) * (d7 + d8);
        }
        rVar.d();
        rVar.d();
        int d9 = rVar.d();
        for (int i4 = rVar.b() ? 0 : b2; i4 <= b2; i4++) {
            rVar.d();
            rVar.d();
            rVar.d();
        }
        rVar.d();
        rVar.d();
        rVar.d();
        rVar.d();
        rVar.d();
        rVar.d();
        if (rVar.b() && rVar.b()) {
            a(rVar);
        }
        rVar.c(2);
        if (rVar.b()) {
            rVar.c(8);
            rVar.d();
            rVar.d();
            rVar.e();
        }
        b(rVar);
        if (rVar.b()) {
            for (int i5 = 0; i5 < rVar.d(); i5++) {
                rVar.c(d9 + 4 + 1);
            }
        }
        rVar.c(2);
        float f = 1.0f;
        if (rVar.b() && rVar.b()) {
            int b3 = rVar.b(8);
            if (b3 == 255) {
                int b4 = rVar.b(16);
                int b5 = rVar.b(16);
                if (!(b4 == 0 || b5 == 0)) {
                    f = b4 / b5;
                }
            } else {
                float[] fArr = com.google.android.exoplayer2.util.o.f5671d;
                if (b3 < fArr.length) {
                    f = fArr[b3];
                } else {
                    Log.w(o, "Unexpected aspect_ratio_idc value: " + b3);
                }
            }
            return Format.a(str, n.i, (String) null, -1, -1, d3, d4, -1.0f, Collections.singletonList(bArr), -1, f, (DrmInitData) null);
        }
        f = 1.0f;
        return Format.a(str, n.i, (String) null, -1, -1, d3, d4, -1.0f, Collections.singletonList(bArr), -1, f, (DrmInitData) null);
    }

    private static void a(r rVar) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                if (!rVar.b()) {
                    rVar.d();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        rVar.c();
                    }
                    for (int i3 = 0; i3 < min; i3++) {
                        rVar.c();
                    }
                }
                int i4 = 3;
                if (i != 3) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
    }
}
