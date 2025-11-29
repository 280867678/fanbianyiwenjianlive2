package com.google.android.exoplayer2.extractor.ts;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: AdtsReader.java */
/* loaded from: classes.dex */
public final class d implements g {
    private static final int A = 512;
    private static final int B = 768;
    private static final int C = 1024;
    private static final int D = 10;
    private static final int E = 6;
    private static final byte[] F = {73, 68, 51};
    private static final String r = "AdtsReader";
    private static final int s = 0;
    private static final int t = 1;
    private static final int u = 2;
    private static final int v = 3;
    private static final int w = 5;
    private static final int x = 2;
    private static final int y = 8;
    private static final int z = 256;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4836a;

    /* renamed from: b  reason: collision with root package name */
    private final p f4837b;

    /* renamed from: c  reason: collision with root package name */
    private final q f4838c;

    /* renamed from: d  reason: collision with root package name */
    private final String f4839d;
    private String e;
    private o f;
    private o g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private long m;
    private int n;
    private long o;
    private o p;
    private long q;

    public d(boolean z2) {
        this(z2, null);
    }

    private void b(q qVar) {
        byte[] bArr = qVar.f5683a;
        int c2 = qVar.c();
        int d2 = qVar.d();
        while (c2 < d2) {
            c2++;
            int i = bArr[c2] & 255;
            if (this.j != 512 || i < 240 || i == 255) {
                int i2 = this.j;
                int i3 = i | i2;
                if (i3 == 329) {
                    this.j = B;
                } else if (i3 == 511) {
                    this.j = 512;
                } else if (i3 == 836) {
                    this.j = 1024;
                } else if (i3 == 1075) {
                    g();
                    qVar.e(c2);
                    return;
                } else if (i2 != 256) {
                    this.j = 256;
                    c2--;
                }
            } else {
                boolean z2 = true;
                if ((i & 1) != 0) {
                    z2 = false;
                }
                this.k = z2;
                f();
                qVar.e(c2);
                return;
            }
        }
        qVar.e(c2);
    }

    private void c() throws ParserException {
        this.f4837b.b(0);
        if (!this.l) {
            int a2 = this.f4837b.a(2) + 1;
            if (a2 != 2) {
                Log.w(r, "Detected audio object type: " + a2 + ", but assuming AAC LC.");
                a2 = 2;
            }
            int a3 = this.f4837b.a(4);
            this.f4837b.c(1);
            byte[] a4 = com.google.android.exoplayer2.util.d.a(a2, a3, this.f4837b.a(3));
            Pair<Integer, Integer> a5 = com.google.android.exoplayer2.util.d.a(a4);
            Format a6 = Format.a(this.e, n.r, null, -1, -1, ((Integer) a5.second).intValue(), ((Integer) a5.first).intValue(), Collections.singletonList(a4), null, 0, this.f4839d);
            this.m = 1024000000 / a6.H0;
            this.f.a(a6);
            this.l = true;
        } else {
            this.f4837b.c(10);
        }
        this.f4837b.c(4);
        int a7 = (this.f4837b.a(13) - 2) - 5;
        if (this.k) {
            a7 -= 2;
        }
        a(this.f, this.m, 0, a7);
    }

    private void d() {
        this.g.a(this.f4838c, 10);
        this.f4838c.e(6);
        a(this.g, 0L, 10, this.f4838c.w() + 10);
    }

    private void e() {
        this.h = 0;
        this.i = 0;
        this.j = 256;
    }

    private void f() {
        this.h = 2;
        this.i = 0;
    }

    private void g() {
        this.h = 1;
        this.i = F.length;
        this.n = 0;
        this.f4838c.e(0);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        e();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
    }

    public d(boolean z2, String str) {
        this.f4837b = new p(new byte[7]);
        this.f4838c = new q(Arrays.copyOf(F, 10));
        e();
        this.f4836a = z2;
        this.f4839d = str;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        dVar.a();
        this.e = dVar.b();
        this.f = gVar.a(dVar.c(), 1);
        if (this.f4836a) {
            dVar.a();
            this.g = gVar.a(dVar.c(), 4);
            this.g.a(Format.a(dVar.b(), n.V, (String) null, -1, (DrmInitData) null));
            return;
        }
        this.g = new com.google.android.exoplayer2.e0.d();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(long j, boolean z2) {
        this.o = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(q qVar) throws ParserException {
        while (qVar.a() > 0) {
            int i = this.h;
            if (i == 0) {
                b(qVar);
            } else if (i != 1) {
                if (i == 2) {
                    if (a(qVar, this.f4837b.f5679a, this.k ? 7 : 5)) {
                        c();
                    }
                } else if (i == 3) {
                    c(qVar);
                }
            } else if (a(qVar, this.f4838c.f5683a, 10)) {
                d();
            }
        }
    }

    private boolean a(q qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.a(), i - this.i);
        qVar.a(bArr, this.i, min);
        this.i += min;
        return this.i == i;
    }

    private void c(q qVar) {
        int min = Math.min(qVar.a(), this.n - this.i);
        this.p.a(qVar, min);
        this.i += min;
        int i = this.i;
        int i2 = this.n;
        if (i == i2) {
            this.p.a(this.o, 1, i2, 0, null);
            this.o += this.q;
            e();
        }
    }

    private void a(o oVar, long j, int i, int i2) {
        this.h = 3;
        this.i = i;
        this.p = oVar;
        this.q = j;
        this.n = i2;
    }
}
