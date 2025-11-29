package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.i;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.n;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.mp4.AtomParsers;
import com.google.android.exoplayer2.extractor.mp4.a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Mp4Extractor implements e, m {
    private static final int A = 2;
    private static final long C = 262144;
    private static final long D = 10485760;
    public static final int x = 1;
    private static final int y = 0;
    private static final int z = 1;

    /* renamed from: d  reason: collision with root package name */
    private final int f4775d;
    private final q e;
    private final q f;
    private final q g;
    private final ArrayDeque<a.C0189a> h;
    private int i;
    private int j;
    private long k;
    private int l;
    private q m;
    private int n;
    private int o;
    private int p;
    private g q;
    private b[] r;
    private long[][] s;
    private int t;
    private long u;
    private boolean v;
    public static final h w = new a();
    private static final int B = b0.d("qt  ");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* loaded from: classes.dex */
    static class a implements h {
        a() {
        }

        @Override // com.google.android.exoplayer2.e0.h
        public e[] a() {
            return new e[]{new Mp4Extractor()};
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Track f4776a;

        /* renamed from: b  reason: collision with root package name */
        public final i f4777b;

        /* renamed from: c  reason: collision with root package name */
        public final o f4778c;

        /* renamed from: d  reason: collision with root package name */
        public int f4779d;

        public b(Track track, i iVar, o oVar) {
            this.f4776a = track;
            this.f4777b = iVar;
            this.f4778c = oVar;
        }
    }

    public Mp4Extractor() {
        this(0);
    }

    private void c() {
        this.i = 0;
        this.l = 0;
    }

    private void d(long j) throws ParserException {
        while (!this.h.isEmpty() && this.h.peek().V0 == j) {
            a.C0189a pop = this.h.pop();
            if (pop.f4787a == com.google.android.exoplayer2.extractor.mp4.a.H) {
                a(pop);
                this.h.clear();
                this.i = 2;
            } else if (!this.h.isEmpty()) {
                this.h.peek().a(pop);
            }
        }
        if (this.i != 2) {
            c();
        }
    }

    private void e(long j) {
        b[] bVarArr;
        for (b bVar : this.r) {
            i iVar = bVar.f4777b;
            int a2 = iVar.a(j);
            if (a2 == -1) {
                a2 = iVar.b(j);
            }
            bVar.f4779d = a2;
        }
    }

    @Override // com.google.android.exoplayer2.e0.m
    public boolean a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        return f.b(fVar);
    }

    @Override // com.google.android.exoplayer2.e0.m
    public long b() {
        return this.u;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    public Mp4Extractor(int i) {
        this.f4775d = i;
        this.g = new q(16);
        this.h = new ArrayDeque<>();
        this.e = new q(com.google.android.exoplayer2.util.o.f5669b);
        this.f = new q(4);
        this.n = -1;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.q = gVar;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public m.a b(long j) {
        long j2;
        long j3;
        long j4;
        int b2;
        b[] bVarArr = this.r;
        if (bVarArr.length == 0) {
            return new m.a(n.f4644c);
        }
        int i = this.t;
        if (i != -1) {
            i iVar = bVarArr[i].f4777b;
            int a2 = a(iVar, j);
            if (a2 == -1) {
                return new m.a(n.f4644c);
            }
            long j5 = iVar.f[a2];
            j2 = iVar.f4817c[a2];
            if (j5 >= j || a2 >= iVar.f4816b - 1 || (b2 = iVar.b(j)) == -1 || b2 == a2) {
                j3 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = iVar.f[b2];
                j3 = iVar.f4817c[b2];
            }
            j = j5;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -1;
            j4 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            b[] bVarArr2 = this.r;
            if (i2 >= bVarArr2.length) {
                break;
            }
            if (i2 != this.t) {
                i iVar2 = bVarArr2[i2].f4777b;
                long a3 = a(iVar2, j, j2);
                if (j4 != C.f4435b) {
                    j3 = a(iVar2, j4, j3);
                }
                j2 = a3;
            }
            i2++;
        }
        n nVar = new n(j, j2);
        if (j4 == C.f4435b) {
            return new m.a(nVar);
        }
        return new m.a(nVar, new n(j4, j3));
    }

    private int c(f fVar, l lVar) throws IOException, InterruptedException {
        long position = fVar.getPosition();
        if (this.n == -1) {
            this.n = c(position);
            if (this.n == -1) {
                return -1;
            }
        }
        b bVar = this.r[this.n];
        o oVar = bVar.f4778c;
        int i = bVar.f4779d;
        i iVar = bVar.f4777b;
        long j = iVar.f4817c[i];
        int i2 = iVar.f4818d[i];
        long j2 = (j - position) + this.o;
        if (j2 < 0 || j2 >= 262144) {
            lVar.f4640a = j;
            return 1;
        }
        if (bVar.f4776a.g == 1) {
            j2 += 8;
            i2 -= 8;
        }
        fVar.c((int) j2);
        int i3 = bVar.f4776a.j;
        if (i3 == 0) {
            while (true) {
                int i4 = this.o;
                if (i4 >= i2) {
                    break;
                }
                int a2 = oVar.a(fVar, i2 - i4, false);
                this.o += a2;
                this.p -= a2;
            }
        } else {
            byte[] bArr = this.f.f5683a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i5 = 4 - i3;
            while (this.o < i2) {
                int i6 = this.p;
                if (i6 == 0) {
                    fVar.readFully(this.f.f5683a, i5, i3);
                    this.f.e(0);
                    this.p = this.f.B();
                    this.e.e(0);
                    oVar.a(this.e, 4);
                    this.o += 4;
                    i2 += i5;
                } else {
                    int a3 = oVar.a(fVar, i6, false);
                    this.o += a3;
                    this.p -= a3;
                }
            }
        }
        i iVar2 = bVar.f4777b;
        oVar.a(iVar2.f[i], iVar2.g[i], i2, 0, null);
        bVar.f4779d++;
        this.n = -1;
        this.o = 0;
        this.p = 0;
        return 0;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j2) {
        this.h.clear();
        this.l = 0;
        this.n = -1;
        this.o = 0;
        this.p = 0;
        if (j == 0) {
            c();
        } else if (this.r != null) {
            e(j2);
        }
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.i;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return c(fVar, lVar);
                    }
                    throw new IllegalStateException();
                } else if (b(fVar, lVar)) {
                    return 1;
                }
            } else if (!b(fVar)) {
                return -1;
            }
        }
    }

    private void a(a.C0189a aVar) throws ParserException {
        Metadata metadata;
        ArrayList<i> arrayList;
        ArrayList arrayList2 = new ArrayList();
        i iVar = new i();
        a.b f = aVar.f(com.google.android.exoplayer2.extractor.mp4.a.G0);
        if (f != null) {
            metadata = AtomParsers.a(f, this.v);
            if (metadata != null) {
                iVar.a(metadata);
            }
        } else {
            metadata = null;
        }
        int i = 1;
        int i2 = 0;
        try {
            arrayList = a(aVar, iVar, (this.f4775d & 1) != 0);
        } catch (AtomParsers.UnhandledEditListException unused) {
            iVar = new i();
            arrayList = a(aVar, iVar, true);
        }
        int size = arrayList.size();
        int i3 = -1;
        long j = C.f4435b;
        while (i2 < size) {
            i iVar2 = arrayList.get(i2);
            Track track = iVar2.f4815a;
            b bVar = new b(track, iVar2, this.q.a(i2, track.f4781b));
            Format a2 = track.f.a(iVar2.e + 30);
            if (track.f4781b == i) {
                if (iVar.a()) {
                    a2 = a2.a(iVar.f4633a, iVar.f4634b);
                }
                if (metadata != null) {
                    a2 = a2.a(metadata);
                }
            }
            bVar.f4778c.a(a2);
            long j2 = track.e;
            if (j2 == C.f4435b) {
                j2 = iVar2.h;
            }
            j = Math.max(j, j2);
            if (track.f4781b == 2 && i3 == -1) {
                i3 = arrayList2.size();
            }
            arrayList2.add(bVar);
            i2++;
            i = 1;
        }
        this.t = i3;
        this.u = j;
        this.r = (b[]) arrayList2.toArray(new b[arrayList2.size()]);
        this.s = a(this.r);
        this.q.a();
        this.q.a(this);
    }

    private boolean b(f fVar) throws IOException, InterruptedException {
        if (this.l == 0) {
            if (!fVar.a(this.g.f5683a, 0, 8, true)) {
                return false;
            }
            this.l = 8;
            this.g.e(0);
            this.k = this.g.z();
            this.j = this.g.i();
        }
        long j = this.k;
        if (j == 1) {
            fVar.readFully(this.g.f5683a, 8, 8);
            this.l += 8;
            this.k = this.g.C();
        } else if (j == 0) {
            long a2 = fVar.a();
            if (a2 == -1 && !this.h.isEmpty()) {
                a2 = this.h.peek().V0;
            }
            if (a2 != -1) {
                this.k = (a2 - fVar.getPosition()) + this.l;
            }
        }
        if (this.k >= this.l) {
            if (a(this.j)) {
                long position = (fVar.getPosition() + this.k) - this.l;
                this.h.push(new a.C0189a(this.j, position));
                if (this.k == this.l) {
                    d(position);
                } else {
                    c();
                }
            } else if (b(this.j)) {
                com.google.android.exoplayer2.util.a.b(this.l == 8);
                com.google.android.exoplayer2.util.a.b(this.k <= 2147483647L);
                this.m = new q((int) this.k);
                System.arraycopy(this.g.f5683a, 0, this.m.f5683a, 0, 8);
                this.i = 1;
            } else {
                this.m = null;
                this.i = 1;
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    private int c(long j) {
        int i = 0;
        long j2 = Long.MAX_VALUE;
        boolean z2 = true;
        long j3 = Long.MAX_VALUE;
        int i2 = -1;
        int i3 = -1;
        boolean z3 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            b[] bVarArr = this.r;
            if (i >= bVarArr.length) {
                break;
            }
            b bVar = bVarArr[i];
            int i4 = bVar.f4779d;
            i iVar = bVar.f4777b;
            if (i4 != iVar.f4816b) {
                long j5 = iVar.f4817c[i4];
                long j6 = this.s[i][i4];
                long j7 = j5 - j;
                boolean z4 = j7 < 0 || j7 >= 262144;
                if ((!z4 && z3) || (z4 == z3 && j7 < j4)) {
                    z3 = z4;
                    i3 = i;
                    j4 = j7;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z2 = z4;
                    i2 = i;
                    j2 = j6;
                }
            }
            i++;
        }
        return (j2 == Long.MAX_VALUE || !z2 || j3 < j2 + D) ? i3 : i2;
    }

    private ArrayList<i> a(a.C0189a aVar, i iVar, boolean z2) throws ParserException {
        Track a2;
        ArrayList<i> arrayList = new ArrayList<>();
        for (int i = 0; i < aVar.X0.size(); i++) {
            a.C0189a aVar2 = aVar.X0.get(i);
            if (aVar2.f4787a == com.google.android.exoplayer2.extractor.mp4.a.J && (a2 = AtomParsers.a(aVar2, aVar.f(com.google.android.exoplayer2.extractor.mp4.a.I), (long) C.f4435b, (DrmInitData) null, z2, this.v)) != null) {
                i a3 = AtomParsers.a(a2, aVar2.e(com.google.android.exoplayer2.extractor.mp4.a.K).e(com.google.android.exoplayer2.extractor.mp4.a.L).e(com.google.android.exoplayer2.extractor.mp4.a.M), iVar);
                if (a3.f4816b != 0) {
                    arrayList.add(a3);
                }
            }
        }
        return arrayList;
    }

    private boolean b(f fVar, l lVar) throws IOException, InterruptedException {
        boolean z2;
        long j = this.k - this.l;
        long position = fVar.getPosition() + j;
        q qVar = this.m;
        if (qVar != null) {
            fVar.readFully(qVar.f5683a, this.l, (int) j);
            if (this.j == com.google.android.exoplayer2.extractor.mp4.a.g) {
                this.v = a(this.m);
            } else if (!this.h.isEmpty()) {
                this.h.peek().a(new a.b(this.j, this.m));
            }
        } else if (j < 262144) {
            fVar.c((int) j);
        } else {
            lVar.f4640a = fVar.getPosition() + j;
            z2 = true;
            d(position);
            return !z2 && this.i != 2;
        }
        z2 = false;
        d(position);
        if (!z2) {
        }
    }

    private static long[][] a(b[] bVarArr) {
        long[][] jArr = new long[bVarArr.length];
        int[] iArr = new int[bVarArr.length];
        long[] jArr2 = new long[bVarArr.length];
        boolean[] zArr = new boolean[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            jArr[i] = new long[bVarArr[i].f4777b.f4816b];
            jArr2[i] = bVarArr[i].f4777b.f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < bVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < bVarArr.length; i4++) {
                if (!zArr[i4] && jArr2[i4] <= j2) {
                    j2 = jArr2[i4];
                    i3 = i4;
                }
            }
            int i5 = iArr[i3];
            jArr[i3][i5] = j;
            j += bVarArr[i3].f4777b.f4818d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = bVarArr[i3].f4777b.f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    private static boolean b(int i) {
        return i == com.google.android.exoplayer2.extractor.mp4.a.X || i == com.google.android.exoplayer2.extractor.mp4.a.I || i == com.google.android.exoplayer2.extractor.mp4.a.Y || i == com.google.android.exoplayer2.extractor.mp4.a.Z || i == com.google.android.exoplayer2.extractor.mp4.a.s0 || i == com.google.android.exoplayer2.extractor.mp4.a.t0 || i == com.google.android.exoplayer2.extractor.mp4.a.u0 || i == com.google.android.exoplayer2.extractor.mp4.a.W || i == com.google.android.exoplayer2.extractor.mp4.a.v0 || i == com.google.android.exoplayer2.extractor.mp4.a.w0 || i == com.google.android.exoplayer2.extractor.mp4.a.x0 || i == com.google.android.exoplayer2.extractor.mp4.a.y0 || i == com.google.android.exoplayer2.extractor.mp4.a.z0 || i == com.google.android.exoplayer2.extractor.mp4.a.U || i == com.google.android.exoplayer2.extractor.mp4.a.g || i == com.google.android.exoplayer2.extractor.mp4.a.G0;
    }

    private static long a(i iVar, long j, long j2) {
        int a2 = a(iVar, j);
        return a2 == -1 ? j2 : Math.min(iVar.f4817c[a2], j2);
    }

    private static int a(i iVar, long j) {
        int a2 = iVar.a(j);
        return a2 == -1 ? iVar.b(j) : a2;
    }

    private static boolean a(q qVar) {
        qVar.e(8);
        if (qVar.i() == B) {
            return true;
        }
        qVar.f(4);
        while (qVar.a() > 0) {
            if (qVar.i() == B) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(int i) {
        return i == com.google.android.exoplayer2.extractor.mp4.a.H || i == com.google.android.exoplayer2.extractor.mp4.a.J || i == com.google.android.exoplayer2.extractor.mp4.a.K || i == com.google.android.exoplayer2.extractor.mp4.a.L || i == com.google.android.exoplayer2.extractor.mp4.a.M || i == com.google.android.exoplayer2.extractor.mp4.a.V;
    }
}
