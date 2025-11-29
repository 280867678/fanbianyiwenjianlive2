package com.google.android.exoplayer2.extractor.ts;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.d;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import java.util.Collections;

/* compiled from: LatmReader.java */
/* loaded from: classes.dex */
public final class l implements g {
    private static final int A = 224;
    private static final int u = 0;
    private static final int v = 1;
    private static final int w = 2;
    private static final int x = 3;
    private static final int y = 1024;
    private static final int z = 86;

    /* renamed from: a  reason: collision with root package name */
    private final String f4880a;

    /* renamed from: b  reason: collision with root package name */
    private final q f4881b = new q(1024);

    /* renamed from: c  reason: collision with root package name */
    private final p f4882c = new p(this.f4881b.f5683a);

    /* renamed from: d  reason: collision with root package name */
    private o f4883d;
    private Format e;
    private String f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private long q;
    private int r;
    private long s;
    private int t;

    public l(@Nullable String str) {
        this.f4880a = str;
    }

    private void b(p pVar) throws ParserException {
        if (!pVar.e()) {
            this.l = true;
            f(pVar);
        } else if (!this.l) {
            return;
        }
        if (this.m != 0) {
            throw new ParserException();
        } else if (this.n == 0) {
            a(pVar, e(pVar));
            if (this.p) {
                pVar.c((int) this.q);
            }
        } else {
            throw new ParserException();
        }
    }

    private int c(p pVar) throws ParserException {
        int a2 = pVar.a();
        Pair<Integer, Integer> a3 = d.a(pVar, true);
        this.r = ((Integer) a3.first).intValue();
        this.t = ((Integer) a3.second).intValue();
        return a2 - pVar.a();
    }

    private void d(p pVar) {
        this.o = pVar.a(3);
        int i = this.o;
        if (i == 0) {
            pVar.c(8);
        } else if (i == 1) {
            pVar.c(9);
        } else if (i == 3 || i == 4 || i == 5) {
            pVar.c(6);
        } else if (i == 6 || i == 7) {
            pVar.c(1);
        }
    }

    private int e(p pVar) throws ParserException {
        int a2;
        if (this.o == 0) {
            int i = 0;
            do {
                a2 = pVar.a(8);
                i += a2;
            } while (a2 == 255);
            return i;
        }
        throw new ParserException();
    }

    private void f(p pVar) throws ParserException {
        boolean e;
        int a2 = pVar.a(1);
        this.m = a2 == 1 ? pVar.a(1) : 0;
        if (this.m == 0) {
            if (a2 == 1) {
                a(pVar);
            }
            if (pVar.e()) {
                this.n = pVar.a(6);
                int a3 = pVar.a(4);
                int a4 = pVar.a(3);
                if (a3 == 0 && a4 == 0) {
                    if (a2 == 0) {
                        int d2 = pVar.d();
                        int c2 = c(pVar);
                        pVar.b(d2);
                        byte[] bArr = new byte[(c2 + 7) / 8];
                        pVar.a(bArr, 0, c2);
                        Format a5 = Format.a(this.f, n.r, null, -1, -1, this.t, this.r, Collections.singletonList(bArr), null, 0, this.f4880a);
                        if (!a5.equals(this.e)) {
                            this.e = a5;
                            this.s = 1024000000 / a5.H0;
                            this.f4883d.a(a5);
                        }
                    } else {
                        pVar.c(((int) a(pVar)) - c(pVar));
                    }
                    d(pVar);
                    this.p = pVar.e();
                    this.q = 0L;
                    if (this.p) {
                        if (a2 == 1) {
                            this.q = a(pVar);
                        } else {
                            do {
                                e = pVar.e();
                                this.q = (this.q << 8) + pVar.a(8);
                            } while (e);
                        }
                    }
                    if (pVar.e()) {
                        pVar.c(8);
                        return;
                    }
                    return;
                }
                throw new ParserException();
            }
            throw new ParserException();
        }
        throw new ParserException();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        this.g = 0;
        this.l = false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        dVar.a();
        this.f4883d = gVar.a(dVar.c(), 1);
        this.f = dVar.b();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(long j, boolean z2) {
        this.k = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(q qVar) throws ParserException {
        while (qVar.a() > 0) {
            int i = this.g;
            if (i != 0) {
                if (i == 1) {
                    int x2 = qVar.x();
                    if ((x2 & 224) == 224) {
                        this.j = x2;
                        this.g = 2;
                    } else if (x2 != 86) {
                        this.g = 0;
                    }
                } else if (i == 2) {
                    this.i = ((this.j & (-225)) << 8) | qVar.x();
                    int i2 = this.i;
                    if (i2 > this.f4881b.f5683a.length) {
                        a(i2);
                    }
                    this.h = 0;
                    this.g = 3;
                } else if (i == 3) {
                    int min = Math.min(qVar.a(), this.i - this.h);
                    qVar.a(this.f4882c.f5679a, this.h, min);
                    this.h += min;
                    if (this.h == this.i) {
                        this.f4882c.b(0);
                        b(this.f4882c);
                        this.g = 0;
                    }
                }
            } else if (qVar.x() == 86) {
                this.g = 1;
            }
        }
    }

    private void a(p pVar, int i) {
        int d2 = pVar.d();
        if ((d2 & 7) == 0) {
            this.f4881b.e(d2 >> 3);
        } else {
            pVar.a(this.f4881b.f5683a, 0, i * 8);
            this.f4881b.e(0);
        }
        this.f4883d.a(this.f4881b, i);
        this.f4883d.a(this.k, 1, i, 0, null);
        this.k += this.s;
    }

    private void a(int i) {
        this.f4881b.c(i);
        this.f4882c.a(this.f4881b.f5683a);
    }

    private static long a(p pVar) {
        return pVar.a((pVar.a(2) + 1) * 8);
    }
}
