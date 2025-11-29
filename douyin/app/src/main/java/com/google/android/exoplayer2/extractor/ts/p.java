package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import androidx.core.view.i;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;
import java.io.IOException;

/* compiled from: PsExtractor.java */
/* loaded from: classes.dex */
public final class p implements e {
    public static final h l = new a();
    private static final int m = 442;
    private static final int n = 443;
    private static final int o = 1;
    private static final int p = 441;
    private static final int q = 256;
    private static final long r = 1048576;
    private static final long s = 8192;
    public static final int t = 189;
    public static final int u = 192;
    public static final int v = 224;
    public static final int w = 224;
    public static final int x = 240;

    /* renamed from: d  reason: collision with root package name */
    private final y f4896d;
    private final SparseArray<b> e;
    private final q f;
    private boolean g;
    private boolean h;
    private boolean i;
    private long j;
    private g k;

    /* compiled from: PsExtractor.java */
    /* loaded from: classes.dex */
    static class a implements h {
        a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new p()};
        }
    }

    public p() {
        this(new y(0L));
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        byte[] bArr = new byte[14];
        fVar.a(bArr, 0, 14);
        if (m != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        fVar.a(bArr[13] & 7);
        fVar.a(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    /* compiled from: PsExtractor.java */
    /* loaded from: classes.dex */
    private static final class b {
        private static final int i = 64;

        /* renamed from: a  reason: collision with root package name */
        private final g f4897a;

        /* renamed from: b  reason: collision with root package name */
        private final y f4898b;

        /* renamed from: c  reason: collision with root package name */
        private final com.google.android.exoplayer2.util.p f4899c = new com.google.android.exoplayer2.util.p(new byte[64]);

        /* renamed from: d  reason: collision with root package name */
        private boolean f4900d;
        private boolean e;
        private boolean f;
        private int g;
        private long h;

        public b(g gVar, y yVar) {
            this.f4897a = gVar;
            this.f4898b = yVar;
        }

        private void b() {
            this.f4899c.c(8);
            this.f4900d = this.f4899c.e();
            this.e = this.f4899c.e();
            this.f4899c.c(6);
            this.g = this.f4899c.a(8);
        }

        private void c() {
            this.h = 0L;
            if (this.f4900d) {
                this.f4899c.c(4);
                this.f4899c.c(1);
                this.f4899c.c(1);
                long a2 = (this.f4899c.a(3) << 30) | (this.f4899c.a(15) << 15) | this.f4899c.a(15);
                this.f4899c.c(1);
                if (!this.f && this.e) {
                    this.f4899c.c(4);
                    this.f4899c.c(1);
                    this.f4899c.c(1);
                    this.f4899c.c(1);
                    this.f4898b.b((this.f4899c.a(3) << 30) | (this.f4899c.a(15) << 15) | this.f4899c.a(15));
                    this.f = true;
                }
                this.h = this.f4898b.b(a2);
            }
        }

        public void a() {
            this.f = false;
            this.f4897a.a();
        }

        public void a(q qVar) throws ParserException {
            qVar.a(this.f4899c.f5679a, 0, 3);
            this.f4899c.b(0);
            b();
            qVar.a(this.f4899c.f5679a, 0, this.g);
            this.f4899c.b(0);
            c();
            this.f4897a.a(this.h, true);
            this.f4897a.a(qVar);
            this.f4897a.b();
        }
    }

    public p(y yVar) {
        this.f4896d = yVar;
        this.f = new q(4096);
        this.e = new SparseArray<>();
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.k = gVar;
        gVar.a(new m.b(C.f4435b));
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j2) {
        this.f4896d.d();
        for (int i = 0; i < this.e.size(); i++) {
            this.e.valueAt(i).a();
        }
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        if (!fVar.b(this.f.f5683a, 0, 4, true)) {
            return -1;
        }
        this.f.e(0);
        int i = this.f.i();
        if (i == p) {
            return -1;
        }
        if (i == m) {
            fVar.a(this.f.f5683a, 0, 10);
            this.f.e(9);
            fVar.c((this.f.x() & 7) + 14);
            return 0;
        } else if (i == n) {
            fVar.a(this.f.f5683a, 0, 2);
            this.f.e(0);
            fVar.c(this.f.D() + 6);
            return 0;
        } else if (((i & i.u) >> 8) != 1) {
            fVar.c(1);
            return 0;
        } else {
            int i2 = i & 255;
            b bVar = this.e.get(i2);
            if (!this.g) {
                if (bVar == null) {
                    g gVar = null;
                    if (i2 == 189) {
                        gVar = new com.google.android.exoplayer2.extractor.ts.b();
                        this.h = true;
                        this.j = fVar.getPosition();
                    } else if ((i2 & 224) == 192) {
                        gVar = new m();
                        this.h = true;
                        this.j = fVar.getPosition();
                    } else if ((i2 & x) == 224) {
                        gVar = new h();
                        this.i = true;
                        this.j = fVar.getPosition();
                    }
                    if (gVar != null) {
                        gVar.a(this.k, new u.d(i2, 256));
                        bVar = new b(gVar, this.f4896d);
                        this.e.put(i2, bVar);
                    }
                }
                if (fVar.getPosition() > ((!this.h || !this.i) ? 1048576L : this.j + 8192)) {
                    this.g = true;
                    this.k.a();
                }
            }
            fVar.a(this.f.f5683a, 0, 2);
            this.f.e(0);
            int D = this.f.D() + 6;
            if (bVar == null) {
                fVar.c(D);
            } else {
                this.f.c(D);
                fVar.readFully(this.f.f5683a, 0, D);
                this.f.e(6);
                bVar.a(this.f);
                q qVar = this.f;
                qVar.d(qVar.b());
            }
            return 0;
        }
    }
}
