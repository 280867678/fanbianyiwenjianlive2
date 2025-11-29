package com.google.android.exoplayer2.extractor.flv;

import androidx.recyclerview.widget.m;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* compiled from: FlvExtractor.java */
/* loaded from: classes.dex */
public final class b implements e {
    private static final int A = 9;
    private static final int B = 18;
    private static final int t = 1;
    private static final int u = 2;
    private static final int v = 3;
    private static final int w = 4;
    private static final int x = 9;
    private static final int y = 11;
    private static final int z = 8;
    private g i;
    private int l;
    private int m;
    private int n;
    private long o;
    private boolean p;
    private com.google.android.exoplayer2.extractor.flv.a q;
    private d r;
    public static final h s = new a();
    private static final int C = b0.d("FLV");

    /* renamed from: d  reason: collision with root package name */
    private final q f4708d = new q(4);
    private final q e = new q(9);
    private final q f = new q(11);
    private final q g = new q();
    private final c h = new c();
    private int j = 1;
    private long k = C.f4435b;

    /* compiled from: FlvExtractor.java */
    /* loaded from: classes.dex */
    static class a implements h {
        a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new b()};
        }
    }

    private q b(f fVar) throws IOException, InterruptedException {
        if (this.n > this.g.b()) {
            q qVar = this.g;
            qVar.a(new byte[Math.max(qVar.b() * 2, this.n)], 0);
        } else {
            this.g.e(0);
        }
        this.g.d(this.n);
        fVar.readFully(this.g.f5683a, 0, this.n);
        return this.g;
    }

    private boolean c(f fVar) throws IOException, InterruptedException {
        boolean z2 = false;
        if (!fVar.a(this.e.f5683a, 0, 9, true)) {
            return false;
        }
        this.e.e(0);
        this.e.f(4);
        int x2 = this.e.x();
        boolean z3 = (x2 & 4) != 0;
        if ((x2 & 1) != 0) {
            z2 = true;
        }
        if (z3 && this.q == null) {
            this.q = new com.google.android.exoplayer2.extractor.flv.a(this.i.a(8, 1));
        }
        if (z2 && this.r == null) {
            this.r = new d(this.i.a(9, 2));
        }
        this.i.a();
        this.l = (this.e.i() - 9) + 4;
        this.j = 2;
        return true;
    }

    private boolean d(f fVar) throws IOException, InterruptedException {
        boolean z2 = true;
        if (this.m == 8 && this.q != null) {
            a();
            this.q.a(b(fVar), this.k + this.o);
        } else if (this.m == 9 && this.r != null) {
            a();
            this.r.a(b(fVar), this.k + this.o);
        } else if (this.m != 18 || this.p) {
            fVar.c(this.n);
            z2 = false;
        } else {
            this.h.a(b(fVar), this.o);
            long b2 = this.h.b();
            if (b2 != C.f4435b) {
                this.i.a(new m.b(b2));
                this.p = true;
            }
        }
        this.l = 4;
        this.j = 2;
        return z2;
    }

    private boolean e(f fVar) throws IOException, InterruptedException {
        if (!fVar.a(this.f.f5683a, 0, 11, true)) {
            return false;
        }
        this.f.e(0);
        this.m = this.f.x();
        this.n = this.f.A();
        this.o = this.f.A();
        this.o = ((this.f.x() << 24) | this.o) * 1000;
        this.f.f(3);
        this.j = 4;
        return true;
    }

    private void f(f fVar) throws IOException, InterruptedException {
        fVar.c(this.l);
        this.l = 0;
        this.j = 3;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        fVar.a(this.f4708d.f5683a, 0, 3);
        this.f4708d.e(0);
        if (this.f4708d.A() != C) {
            return false;
        }
        fVar.a(this.f4708d.f5683a, 0, 2);
        this.f4708d.e(0);
        if ((this.f4708d.D() & m.f.f1745c) != 0) {
            return false;
        }
        fVar.a(this.f4708d.f5683a, 0, 4);
        this.f4708d.e(0);
        int i = this.f4708d.i();
        fVar.c();
        fVar.a(i);
        fVar.a(this.f4708d.f5683a, 0, 4);
        this.f4708d.e(0);
        return this.f4708d.i() == 0;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.i = gVar;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j2) {
        this.j = 1;
        this.k = C.f4435b;
        this.l = 0;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.j;
            if (i != 1) {
                if (i == 2) {
                    f(fVar);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    } else if (d(fVar)) {
                        return 0;
                    }
                } else if (!e(fVar)) {
                    return -1;
                }
            } else if (!c(fVar)) {
                return -1;
            }
        }
    }

    private void a() {
        if (!this.p) {
            this.i.a(new m.b(C.f4435b));
            this.p = true;
        }
        if (this.k == C.f4435b) {
            this.k = this.h.b() == C.f4435b ? -this.o : 0L;
        }
    }
}
