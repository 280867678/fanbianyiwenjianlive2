package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.h;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.mp4.a;
import com.google.android.exoplayer2.extractor.ts.p;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class FragmentedMp4Extractor implements e {
    public static final int L = 1;
    public static final int M = 2;
    public static final int N = 4;
    private static final int O = 8;
    public static final int P = 16;
    private static final String Q = "FragmentedMp4Extractor";
    private static final int U = 0;
    private static final int V = 1;
    private static final int W = 2;
    private static final int X = 3;
    private static final int Y = 4;
    private long A;
    private c B;
    private int C;
    private int D;
    private int E;
    private boolean F;
    private g G;
    private o[] H;
    private o[] I;
    private boolean J;

    /* renamed from: d  reason: collision with root package name */
    private final int f4768d;
    @Nullable
    private final Track e;
    private final List<Format> f;
    @Nullable
    private final DrmInitData g;
    private final SparseArray<c> h;
    private final q i;
    private final q j;
    private final q k;
    @Nullable
    private final y l;
    private final q m;
    private final byte[] n;
    private final ArrayDeque<a.C0189a> o;
    private final ArrayDeque<b> p;
    @Nullable
    private final o q;
    private int r;
    private int s;
    private long t;
    private int u;
    private q v;
    private long w;
    private int x;
    private long y;
    private long z;
    public static final h K = new a();
    private static final int R = b0.d("seig");
    private static final byte[] S = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final Format T = Format.a(null, n.i0, Long.MAX_VALUE);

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
            return new e[]{new FragmentedMp4Extractor()};
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final long f4769a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4770b;

        public b(long j, int i) {
            this.f4769a = j;
            this.f4770b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final o f4771a;

        /* renamed from: c  reason: collision with root package name */
        public Track f4773c;

        /* renamed from: d  reason: collision with root package name */
        public com.google.android.exoplayer2.extractor.mp4.b f4774d;
        public int e;
        public int f;
        public int g;
        public int h;

        /* renamed from: b  reason: collision with root package name */
        public final h f4772b = new h();
        private final q i = new q(1);
        private final q j = new q();

        public c(o oVar) {
            this.f4771a = oVar;
        }

        private g d() {
            h hVar = this.f4772b;
            int i = hVar.f4811a.f4788a;
            g gVar = hVar.o;
            return gVar != null ? gVar : this.f4773c.a(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            h hVar = this.f4772b;
            if (hVar.m) {
                q qVar = hVar.q;
                int i = d().f4810d;
                if (i != 0) {
                    qVar.f(i);
                }
                if (this.f4772b.n[this.e]) {
                    qVar.f(qVar.D() * 6);
                }
            }
        }

        public int b() {
            q qVar;
            int i;
            if (!this.f4772b.m) {
                return 0;
            }
            g d2 = d();
            int i2 = d2.f4810d;
            if (i2 != 0) {
                qVar = this.f4772b.q;
                i = i2;
            } else {
                byte[] bArr = d2.e;
                this.j.a(bArr, bArr.length);
                qVar = this.j;
                i = bArr.length;
            }
            boolean z = this.f4772b.n[this.e];
            this.i.f5683a[0] = (byte) ((z ? 128 : 0) | i);
            this.i.e(0);
            this.f4771a.a(this.i, 1);
            this.f4771a.a(qVar, i);
            if (!z) {
                return i + 1;
            }
            q qVar2 = this.f4772b.q;
            int D = qVar2.D();
            qVar2.f(-2);
            int i3 = (D * 6) + 2;
            this.f4771a.a(qVar2, i3);
            return i + 1 + i3;
        }

        public void c() {
            this.f4772b.a();
            this.e = 0;
            this.g = 0;
            this.f = 0;
            this.h = 0;
        }

        public void a(Track track, com.google.android.exoplayer2.extractor.mp4.b bVar) {
            this.f4773c = (Track) com.google.android.exoplayer2.util.a.a(track);
            this.f4774d = (com.google.android.exoplayer2.extractor.mp4.b) com.google.android.exoplayer2.util.a.a(bVar);
            this.f4771a.a(track.f);
            c();
        }

        public void a(DrmInitData drmInitData) {
            g a2 = this.f4773c.a(this.f4772b.f4811a.f4788a);
            this.f4771a.a(this.f4773c.f.a(drmInitData.a(a2 != null ? a2.f4808b : null)));
        }

        public void a(long j) {
            long b2 = C.b(j);
            int i = this.e;
            while (true) {
                h hVar = this.f4772b;
                if (i < hVar.f && hVar.a(i) < b2) {
                    if (this.f4772b.l[i]) {
                        this.h = i;
                    }
                    i++;
                } else {
                    return;
                }
            }
        }

        public boolean a() {
            this.e++;
            this.f++;
            int i = this.f;
            int[] iArr = this.f4772b.h;
            int i2 = this.g;
            if (i != iArr[i2]) {
                return true;
            }
            this.g = i2 + 1;
            this.f = 0;
            return false;
        }
    }

    public FragmentedMp4Extractor() {
        this(0);
    }

    private boolean b(f fVar) throws IOException, InterruptedException {
        if (this.u == 0) {
            if (!fVar.a(this.m.f5683a, 0, 8, true)) {
                return false;
            }
            this.u = 8;
            this.m.e(0);
            this.t = this.m.z();
            this.s = this.m.i();
        }
        long j = this.t;
        if (j == 1) {
            fVar.readFully(this.m.f5683a, 8, 8);
            this.u += 8;
            this.t = this.m.C();
        } else if (j == 0) {
            long a2 = fVar.a();
            if (a2 == -1 && !this.o.isEmpty()) {
                a2 = this.o.peek().V0;
            }
            if (a2 != -1) {
                this.t = (a2 - fVar.getPosition()) + this.u;
            }
        }
        if (this.t >= this.u) {
            long position = fVar.getPosition() - this.u;
            if (this.s == com.google.android.exoplayer2.extractor.mp4.a.Q) {
                int size = this.h.size();
                for (int i = 0; i < size; i++) {
                    h hVar = this.h.valueAt(i).f4772b;
                    hVar.f4812b = position;
                    hVar.f4814d = position;
                    hVar.f4813c = position;
                }
            }
            int i2 = this.s;
            if (i2 == com.google.android.exoplayer2.extractor.mp4.a.n) {
                this.B = null;
                this.w = this.t + position;
                if (!this.J) {
                    this.G.a(new m.b(this.z, position));
                    this.J = true;
                }
                this.r = 2;
                return true;
            }
            if (a(i2)) {
                long position2 = (fVar.getPosition() + this.t) - 8;
                this.o.push(new a.C0189a(this.s, position2));
                if (this.t == this.u) {
                    b(position2);
                } else {
                    a();
                }
            } else if (b(this.s)) {
                if (this.u == 8) {
                    long j2 = this.t;
                    if (j2 <= 2147483647L) {
                        this.v = new q((int) j2);
                        System.arraycopy(this.m.f5683a, 0, this.v.f5683a, 0, 8);
                        this.r = 1;
                    } else {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw new ParserException("Leaf atom defines extended atom size (unsupported).");
                }
            } else if (this.t <= 2147483647L) {
                this.v = null;
                this.r = 1;
            } else {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    private void c(f fVar) throws IOException, InterruptedException {
        int i = ((int) this.t) - this.u;
        q qVar = this.v;
        if (qVar != null) {
            fVar.readFully(qVar.f5683a, 8, i);
            a(new a.b(this.s, this.v), fVar.getPosition());
        } else {
            fVar.c(i);
        }
        b(fVar.getPosition());
    }

    private static Pair<Integer, com.google.android.exoplayer2.extractor.mp4.b> d(q qVar) {
        qVar.e(12);
        return Pair.create(Integer.valueOf(qVar.i()), new com.google.android.exoplayer2.extractor.mp4.b(qVar.B() - 1, qVar.B(), qVar.B(), qVar.i()));
    }

    private boolean e(f fVar) throws IOException, InterruptedException {
        o.a aVar;
        int i;
        int i2;
        int i3 = 4;
        int i4 = 1;
        int i5 = 0;
        if (this.r == 3) {
            if (this.B == null) {
                c a2 = a(this.h);
                if (a2 == null) {
                    int position = (int) (this.w - fVar.getPosition());
                    if (position >= 0) {
                        fVar.c(position);
                        a();
                        return false;
                    }
                    throw new ParserException("Offset to end of mdat was negative.");
                }
                int position2 = (int) (a2.f4772b.g[a2.g] - fVar.getPosition());
                if (position2 < 0) {
                    Log.w(Q, "Ignoring negative offset to sample data.");
                    position2 = 0;
                }
                fVar.c(position2);
                this.B = a2;
            }
            c cVar = this.B;
            int[] iArr = cVar.f4772b.i;
            int i6 = cVar.e;
            this.C = iArr[i6];
            if (i6 < cVar.h) {
                fVar.c(this.C);
                this.B.e();
                if (!this.B.a()) {
                    this.B = null;
                }
                this.r = 3;
                return true;
            }
            if (cVar.f4773c.g == 1) {
                this.C -= 8;
                fVar.c(8);
            }
            this.D = this.B.b();
            this.C += this.D;
            this.r = 4;
            this.E = 0;
        }
        c cVar2 = this.B;
        h hVar = cVar2.f4772b;
        Track track = cVar2.f4773c;
        o oVar = cVar2.f4771a;
        int i7 = cVar2.e;
        long a3 = hVar.a(i7) * 1000;
        y yVar = this.l;
        if (yVar != null) {
            a3 = yVar.a(a3);
        }
        int i8 = track.j;
        if (i8 == 0) {
            while (true) {
                int i9 = this.D;
                int i10 = this.C;
                if (i9 >= i10) {
                    break;
                }
                this.D += oVar.a(fVar, i10 - i9, false);
            }
        } else {
            byte[] bArr = this.j.f5683a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i11 = i8 + 1;
            int i12 = 4 - i8;
            while (this.D < this.C) {
                int i13 = this.E;
                if (i13 == 0) {
                    fVar.readFully(bArr, i12, i11);
                    this.j.e(i5);
                    this.E = this.j.B() - i4;
                    this.i.e(i5);
                    oVar.a(this.i, i3);
                    oVar.a(this.j, i4);
                    this.F = this.I.length > 0 && com.google.android.exoplayer2.util.o.a(track.f.t0, bArr[i3]);
                    this.D += 5;
                    this.C += i12;
                } else {
                    if (this.F) {
                        this.k.c(i13);
                        fVar.readFully(this.k.f5683a, i5, this.E);
                        oVar.a(this.k, this.E);
                        i2 = this.E;
                        q qVar = this.k;
                        int c2 = com.google.android.exoplayer2.util.o.c(qVar.f5683a, qVar.d());
                        this.k.e(n.i.equals(track.f.t0) ? 1 : 0);
                        this.k.d(c2);
                        com.google.android.exoplayer2.text.j.f.a(a3, this.k, this.I);
                    } else {
                        i2 = oVar.a(fVar, i13, false);
                    }
                    this.D += i2;
                    this.E -= i2;
                    i3 = 4;
                    i4 = 1;
                    i5 = 0;
                }
            }
        }
        boolean z = hVar.l[i7];
        if (hVar.m) {
            i = (z ? 1 : 0) | 1073741824;
            g gVar = hVar.o;
            if (gVar == null) {
                gVar = track.a(hVar.f4811a.f4788a);
            }
            aVar = gVar.f4809c;
        } else {
            i = z ? 1 : 0;
            aVar = null;
        }
        oVar.a(a3, i, this.C, 0, aVar);
        a(a3);
        if (!this.B.a()) {
            this.B = null;
        }
        this.r = 3;
        return true;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        return f.a(fVar);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    public FragmentedMp4Extractor(int i) {
        this(i, null);
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.G = gVar;
        Track track = this.e;
        if (track != null) {
            c cVar = new c(gVar.a(0, track.f4781b));
            cVar.a(this.e, new com.google.android.exoplayer2.extractor.mp4.b(0, 0, 0, 0));
            this.h.put(0, cVar);
            b();
            this.G.a();
        }
    }

    public FragmentedMp4Extractor(int i, @Nullable y yVar) {
        this(i, yVar, null, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable y yVar, @Nullable Track track, @Nullable DrmInitData drmInitData) {
        this(i, yVar, track, drmInitData, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i, @Nullable y yVar, @Nullable Track track, @Nullable DrmInitData drmInitData, List<Format> list) {
        this(i, yVar, track, drmInitData, list, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable y yVar, @Nullable Track track, @Nullable DrmInitData drmInitData, List<Format> list, @Nullable o oVar) {
        this.f4768d = i | (track != null ? 8 : 0);
        this.l = yVar;
        this.e = track;
        this.g = drmInitData;
        this.f = Collections.unmodifiableList(list);
        this.q = oVar;
        this.m = new q(16);
        this.i = new q(com.google.android.exoplayer2.util.o.f5669b);
        this.j = new q(5);
        this.k = new q();
        this.n = new byte[16];
        this.o = new ArrayDeque<>();
        this.p = new ArrayDeque<>();
        this.h = new SparseArray<>();
        this.z = C.f4435b;
        this.y = C.f4435b;
        this.A = C.f4435b;
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(a.C0189a aVar) throws ParserException {
        int i;
        boolean z = true;
        int i2 = 0;
        com.google.android.exoplayer2.util.a.b(this.e == null, "Unexpected moov box.");
        DrmInitData drmInitData = this.g;
        if (drmInitData == null) {
            drmInitData = a(aVar.W0);
        }
        a.C0189a e = aVar.e(com.google.android.exoplayer2.extractor.mp4.a.S);
        SparseArray sparseArray = new SparseArray();
        long j = C.f4435b;
        int size = e.W0.size();
        for (int i3 = 0; i3 < size; i3++) {
            a.b bVar = e.W0.get(i3);
            int i4 = bVar.f4787a;
            if (i4 == com.google.android.exoplayer2.extractor.mp4.a.E) {
                Pair<Integer, com.google.android.exoplayer2.extractor.mp4.b> d2 = d(bVar.V0);
                sparseArray.put(((Integer) d2.first).intValue(), d2.second);
            } else if (i4 == com.google.android.exoplayer2.extractor.mp4.a.T) {
                j = b(bVar.V0);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = aVar.X0.size();
        int i5 = 0;
        while (i5 < size2) {
            a.C0189a aVar2 = aVar.X0.get(i5);
            if (aVar2.f4787a == com.google.android.exoplayer2.extractor.mp4.a.J) {
                i = i5;
                size2 = size2;
                Track a2 = AtomParsers.a(aVar2, aVar.f(com.google.android.exoplayer2.extractor.mp4.a.I), j, drmInitData, (this.f4768d & 16) != 0, false);
                if (a2 != null) {
                    sparseArray2.put(a2.f4780a, a2);
                }
            } else {
                i = i5;
                size2 = size2;
            }
            i5 = i + 1;
        }
        int size3 = sparseArray2.size();
        if (this.h.size() == 0) {
            while (i2 < size3) {
                Track track = (Track) sparseArray2.valueAt(i2);
                c cVar = new c(this.G.a(i2, track.f4781b));
                cVar.a(track, a(sparseArray, track.f4780a));
                this.h.put(track.f4780a, cVar);
                this.z = Math.max(this.z, track.e);
                i2++;
            }
            b();
            this.G.a();
            return;
        }
        if (this.h.size() != size3) {
            z = false;
        }
        com.google.android.exoplayer2.util.a.b(z);
        while (i2 < size3) {
            Track track2 = (Track) sparseArray2.valueAt(i2);
            this.h.get(track2.f4780a).a(track2, a(sparseArray, track2.f4780a));
            i2++;
        }
    }

    private void d(f fVar) throws IOException, InterruptedException {
        int size = this.h.size();
        c cVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            h hVar = this.h.valueAt(i).f4772b;
            if (hVar.r) {
                long j2 = hVar.f4814d;
                if (j2 < j) {
                    cVar = this.h.valueAt(i);
                    j = j2;
                }
            }
        }
        if (cVar == null) {
            this.r = 3;
            return;
        }
        int position = (int) (j - fVar.getPosition());
        if (position >= 0) {
            fVar.c(position);
            cVar.f4772b.a(fVar);
            return;
        }
        throw new ParserException("Offset to encryption data was negative.");
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j, long j2) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            this.h.valueAt(i).c();
        }
        this.p.clear();
        this.x = 0;
        this.y = j2;
        this.o.clear();
        a();
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.r;
            if (i != 0) {
                if (i == 1) {
                    c(fVar);
                } else if (i == 2) {
                    d(fVar);
                } else if (e(fVar)) {
                    return 0;
                }
            } else if (!b(fVar)) {
                return -1;
            }
        }
    }

    private void a() {
        this.r = 0;
        this.u = 0;
    }

    private void a(a.b bVar, long j) throws ParserException {
        if (!this.o.isEmpty()) {
            this.o.peek().a(bVar);
            return;
        }
        int i = bVar.f4787a;
        if (i == com.google.android.exoplayer2.extractor.mp4.a.G) {
            Pair<Long, com.google.android.exoplayer2.e0.a> a2 = a(bVar.V0, j);
            this.A = ((Long) a2.first).longValue();
            this.G.a((m) a2.second);
            this.J = true;
        } else if (i == com.google.android.exoplayer2.extractor.mp4.a.M0) {
            a(bVar.V0);
        }
    }

    private void a(a.C0189a aVar) throws ParserException {
        int i = aVar.f4787a;
        if (i == com.google.android.exoplayer2.extractor.mp4.a.H) {
            c(aVar);
        } else if (i == com.google.android.exoplayer2.extractor.mp4.a.Q) {
            b(aVar);
        } else if (!this.o.isEmpty()) {
            this.o.peek().a(aVar);
        }
    }

    private com.google.android.exoplayer2.extractor.mp4.b a(SparseArray<com.google.android.exoplayer2.extractor.mp4.b> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (com.google.android.exoplayer2.extractor.mp4.b) com.google.android.exoplayer2.util.a.a(sparseArray.get(i));
    }

    private static long c(q qVar) {
        qVar.e(8);
        return com.google.android.exoplayer2.extractor.mp4.a.c(qVar.i()) == 1 ? qVar.C() : qVar.z();
    }

    private void a(q qVar) {
        o[] oVarArr;
        o[] oVarArr2 = this.H;
        if (!(oVarArr2 == null || oVarArr2.length == 0)) {
            qVar.e(12);
            int a2 = qVar.a();
            qVar.u();
            qVar.u();
            long c2 = b0.c(qVar.z(), 1000000L, qVar.z());
            for (o oVar : this.H) {
                qVar.e(12);
                oVar.a(qVar, a2);
            }
            long j = this.A;
            if (j != C.f4435b) {
                long j2 = j + c2;
                y yVar = this.l;
                long a3 = yVar != null ? yVar.a(j2) : j2;
                for (o oVar2 : this.H) {
                    oVar2.a(a3, 1, a2, 0, null);
                }
                return;
            }
            this.p.addLast(new b(c2, a2));
            this.x += a2;
        }
    }

    private void b(long j) throws ParserException {
        while (!this.o.isEmpty() && this.o.peek().V0 == j) {
            a(this.o.pop());
        }
        a();
    }

    private void b(a.C0189a aVar) throws ParserException {
        a(aVar, this.h, this.f4768d, this.n);
        DrmInitData a2 = this.g != null ? null : a(aVar.W0);
        if (a2 != null) {
            int size = this.h.size();
            for (int i = 0; i < size; i++) {
                this.h.valueAt(i).a(a2);
            }
        }
        if (this.y != C.f4435b) {
            int size2 = this.h.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.h.valueAt(i2).a(this.y);
            }
            this.y = C.f4435b;
        }
    }

    private static void a(a.C0189a aVar, SparseArray<c> sparseArray, int i, byte[] bArr) throws ParserException {
        int size = aVar.X0.size();
        for (int i2 = 0; i2 < size; i2++) {
            a.C0189a aVar2 = aVar.X0.get(i2);
            if (aVar2.f4787a == com.google.android.exoplayer2.extractor.mp4.a.R) {
                b(aVar2, sparseArray, i, bArr);
            }
        }
    }

    private void b() {
        int i;
        if (this.H == null) {
            this.H = new o[2];
            o oVar = this.q;
            if (oVar != null) {
                this.H[0] = oVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.f4768d & 4) != 0) {
                i++;
                this.H[i] = this.G.a(this.h.size(), 4);
            }
            this.H = (o[]) Arrays.copyOf(this.H, i);
            for (o oVar2 : this.H) {
                oVar2.a(T);
            }
        }
        if (this.I == null) {
            this.I = new o[this.f.size()];
            for (int i2 = 0; i2 < this.I.length; i2++) {
                o a2 = this.G.a(this.h.size() + 1 + i2, 3);
                a2.a(this.f.get(i2));
                this.I[i2] = a2;
            }
        }
    }

    private static void a(a.C0189a aVar, c cVar, long j, int i) {
        List<a.b> list = aVar.W0;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            a.b bVar = list.get(i4);
            if (bVar.f4787a == com.google.android.exoplayer2.extractor.mp4.a.F) {
                q qVar = bVar.V0;
                qVar.e(12);
                int B = qVar.B();
                if (B > 0) {
                    i3 += B;
                    i2++;
                }
            }
        }
        cVar.g = 0;
        cVar.f = 0;
        cVar.e = 0;
        cVar.f4772b.a(i2, i3);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            a.b bVar2 = list.get(i7);
            if (bVar2.f4787a == com.google.android.exoplayer2.extractor.mp4.a.F) {
                i5++;
                i6 = a(cVar, i5, j, i, bVar2.V0, i6);
            }
        }
    }

    private static void a(g gVar, q qVar, h hVar) throws ParserException {
        int i;
        int i2 = gVar.f4810d;
        qVar.e(8);
        boolean z = true;
        if ((com.google.android.exoplayer2.extractor.mp4.a.b(qVar.i()) & 1) == 1) {
            qVar.f(8);
        }
        int x = qVar.x();
        int B = qVar.B();
        if (B == hVar.f) {
            if (x == 0) {
                boolean[] zArr = hVar.n;
                i = 0;
                for (int i3 = 0; i3 < B; i3++) {
                    int x2 = qVar.x();
                    i += x2;
                    zArr[i3] = x2 > i2;
                }
            } else {
                if (x <= i2) {
                    z = false;
                }
                i = (x * B) + 0;
                Arrays.fill(hVar.n, 0, B, z);
            }
            hVar.b(i);
            return;
        }
        throw new ParserException("Length mismatch: " + B + ", " + hVar.f);
    }

    private static long b(q qVar) {
        qVar.e(8);
        return com.google.android.exoplayer2.extractor.mp4.a.c(qVar.i()) == 0 ? qVar.z() : qVar.C();
    }

    private static void b(a.C0189a aVar, SparseArray<c> sparseArray, int i, byte[] bArr) throws ParserException {
        c a2 = a(aVar.f(com.google.android.exoplayer2.extractor.mp4.a.D).V0, sparseArray);
        if (a2 != null) {
            h hVar = a2.f4772b;
            long j = hVar.s;
            a2.c();
            if (aVar.f(com.google.android.exoplayer2.extractor.mp4.a.C) != null && (i & 2) == 0) {
                j = c(aVar.f(com.google.android.exoplayer2.extractor.mp4.a.C).V0);
            }
            a(aVar, a2, j, i);
            g a3 = a2.f4773c.a(hVar.f4811a.f4788a);
            a.b f = aVar.f(com.google.android.exoplayer2.extractor.mp4.a.i0);
            if (f != null) {
                a(a3, f.V0, hVar);
            }
            a.b f2 = aVar.f(com.google.android.exoplayer2.extractor.mp4.a.j0);
            if (f2 != null) {
                a(f2.V0, hVar);
            }
            a.b f3 = aVar.f(com.google.android.exoplayer2.extractor.mp4.a.n0);
            if (f3 != null) {
                b(f3.V0, hVar);
            }
            a.b f4 = aVar.f(com.google.android.exoplayer2.extractor.mp4.a.k0);
            a.b f5 = aVar.f(com.google.android.exoplayer2.extractor.mp4.a.l0);
            if (!(f4 == null || f5 == null)) {
                a(f4.V0, f5.V0, a3 != null ? a3.f4808b : null, hVar);
            }
            int size = aVar.W0.size();
            for (int i2 = 0; i2 < size; i2++) {
                a.b bVar = aVar.W0.get(i2);
                if (bVar.f4787a == com.google.android.exoplayer2.extractor.mp4.a.m0) {
                    a(bVar.V0, hVar, bArr);
                }
            }
        }
    }

    private static void a(q qVar, h hVar) throws ParserException {
        qVar.e(8);
        int i = qVar.i();
        if ((com.google.android.exoplayer2.extractor.mp4.a.b(i) & 1) == 1) {
            qVar.f(8);
        }
        int B = qVar.B();
        if (B == 1) {
            hVar.f4814d += com.google.android.exoplayer2.extractor.mp4.a.c(i) == 0 ? qVar.z() : qVar.C();
            return;
        }
        throw new ParserException("Unexpected saio entry count: " + B);
    }

    private static c a(q qVar, SparseArray<c> sparseArray) {
        qVar.e(8);
        int b2 = com.google.android.exoplayer2.extractor.mp4.a.b(qVar.i());
        c b3 = b(sparseArray, qVar.i());
        if (b3 == null) {
            return null;
        }
        if ((b2 & 1) != 0) {
            long C = qVar.C();
            h hVar = b3.f4772b;
            hVar.f4813c = C;
            hVar.f4814d = C;
        }
        com.google.android.exoplayer2.extractor.mp4.b bVar = b3.f4774d;
        b3.f4772b.f4811a = new com.google.android.exoplayer2.extractor.mp4.b((b2 & 2) != 0 ? qVar.B() - 1 : bVar.f4788a, (b2 & 8) != 0 ? qVar.B() : bVar.f4789b, (b2 & 16) != 0 ? qVar.B() : bVar.f4790c, (b2 & 32) != 0 ? qVar.B() : bVar.f4791d);
        return b3;
    }

    @Nullable
    private static c b(SparseArray<c> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    private static void b(q qVar, h hVar) throws ParserException {
        a(qVar, 0, hVar);
    }

    private static boolean b(int i) {
        return i == com.google.android.exoplayer2.extractor.mp4.a.Y || i == com.google.android.exoplayer2.extractor.mp4.a.X || i == com.google.android.exoplayer2.extractor.mp4.a.I || i == com.google.android.exoplayer2.extractor.mp4.a.G || i == com.google.android.exoplayer2.extractor.mp4.a.Z || i == com.google.android.exoplayer2.extractor.mp4.a.C || i == com.google.android.exoplayer2.extractor.mp4.a.D || i == com.google.android.exoplayer2.extractor.mp4.a.U || i == com.google.android.exoplayer2.extractor.mp4.a.E || i == com.google.android.exoplayer2.extractor.mp4.a.F || i == com.google.android.exoplayer2.extractor.mp4.a.a0 || i == com.google.android.exoplayer2.extractor.mp4.a.i0 || i == com.google.android.exoplayer2.extractor.mp4.a.j0 || i == com.google.android.exoplayer2.extractor.mp4.a.n0 || i == com.google.android.exoplayer2.extractor.mp4.a.m0 || i == com.google.android.exoplayer2.extractor.mp4.a.k0 || i == com.google.android.exoplayer2.extractor.mp4.a.l0 || i == com.google.android.exoplayer2.extractor.mp4.a.W || i == com.google.android.exoplayer2.extractor.mp4.a.T || i == com.google.android.exoplayer2.extractor.mp4.a.M0;
    }

    private static int a(c cVar, int i, long j, int i2, q qVar, int i3) {
        int i4;
        qVar.e(8);
        int b2 = com.google.android.exoplayer2.extractor.mp4.a.b(qVar.i());
        Track track = cVar.f4773c;
        h hVar = cVar.f4772b;
        com.google.android.exoplayer2.extractor.mp4.b bVar = hVar.f4811a;
        hVar.h[i] = qVar.B();
        long[] jArr = hVar.g;
        jArr[i] = hVar.f4813c;
        if ((b2 & 1) != 0) {
            jArr[i] = jArr[i] + qVar.i();
        }
        boolean z = (b2 & 4) != 0;
        int i5 = bVar.f4791d;
        if (z) {
            i5 = qVar.B();
        }
        boolean z2 = (b2 & 256) != 0;
        boolean z3 = (b2 & 512) != 0;
        boolean z4 = (b2 & 1024) != 0;
        boolean z5 = (b2 & 2048) != 0;
        long[] jArr2 = track.h;
        long j2 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            j2 = b0.c(track.i[0], 1000L, track.f4782c);
        }
        int[] iArr = hVar.i;
        int[] iArr2 = hVar.j;
        long[] jArr3 = hVar.k;
        boolean[] zArr = hVar.l;
        boolean z6 = track.f4781b == 2 && (i2 & 1) != 0;
        int i6 = i3 + hVar.h[i];
        long j3 = track.f4782c;
        long j4 = i > 0 ? hVar.s : j;
        int i7 = i3;
        while (i7 < i6) {
            int B = z2 ? qVar.B() : bVar.f4789b;
            if (z3) {
                z2 = z2;
                i4 = qVar.B();
            } else {
                z2 = z2;
                i4 = bVar.f4790c;
            }
            if (i7 == 0 && z) {
                z = z;
            } else if (z4) {
                z = z;
                i5 = qVar.i();
            } else {
                z = z;
                i5 = bVar.f4791d;
            }
            if (z5) {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i7] = (int) ((qVar.i() * 1000) / j3);
            } else {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i7] = 0;
            }
            jArr3[i7] = b0.c(j4, 1000L, j3) - j2;
            iArr[i7] = i4;
            zArr[i7] = ((i5 >> 16) & 1) == 0 && (!z6 || i7 == 0);
            j4 += B;
            i7++;
            i6 = i6;
        }
        hVar.s = j4;
        return i6;
    }

    private static void a(q qVar, h hVar, byte[] bArr) throws ParserException {
        qVar.e(8);
        qVar.a(bArr, 0, 16);
        if (Arrays.equals(bArr, S)) {
            a(qVar, 16, hVar);
        }
    }

    private static void a(q qVar, int i, h hVar) throws ParserException {
        qVar.e(i + 8);
        int b2 = com.google.android.exoplayer2.extractor.mp4.a.b(qVar.i());
        if ((b2 & 1) == 0) {
            boolean z = (b2 & 2) != 0;
            int B = qVar.B();
            if (B == hVar.f) {
                Arrays.fill(hVar.n, 0, B, z);
                hVar.b(qVar.a());
                hVar.a(qVar);
                return;
            }
            throw new ParserException("Length mismatch: " + B + ", " + hVar.f);
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    private static void a(q qVar, q qVar2, String str, h hVar) throws ParserException {
        qVar.e(8);
        int i = qVar.i();
        if (qVar.i() == R) {
            if (com.google.android.exoplayer2.extractor.mp4.a.c(i) == 1) {
                qVar.f(4);
            }
            if (qVar.i() == 1) {
                qVar2.e(8);
                int i2 = qVar2.i();
                if (qVar2.i() == R) {
                    int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(i2);
                    if (c2 == 1) {
                        if (qVar2.z() == 0) {
                            throw new ParserException("Variable length description in sgpd found (unsupported)");
                        }
                    } else if (c2 >= 2) {
                        qVar2.f(4);
                    }
                    if (qVar2.z() == 1) {
                        qVar2.f(1);
                        int x = qVar2.x();
                        int i3 = (x & p.x) >> 4;
                        int i4 = x & 15;
                        boolean z = qVar2.x() == 1;
                        if (z) {
                            int x2 = qVar2.x();
                            byte[] bArr = new byte[16];
                            qVar2.a(bArr, 0, bArr.length);
                            byte[] bArr2 = null;
                            if (z && x2 == 0) {
                                int x3 = qVar2.x();
                                byte[] bArr3 = new byte[x3];
                                qVar2.a(bArr3, 0, x3);
                                bArr2 = bArr3;
                            }
                            hVar.m = true;
                            hVar.o = new g(z, str, x2, bArr, i3, i4, bArr2);
                            return;
                        }
                        return;
                    }
                    throw new ParserException("Entry count in sgpd != 1 (unsupported).");
                }
                return;
            }
            throw new ParserException("Entry count in sbgp != 1 (unsupported).");
        }
    }

    private static Pair<Long, com.google.android.exoplayer2.e0.a> a(q qVar, long j) throws ParserException {
        long j2;
        long j3;
        qVar.e(8);
        int c2 = com.google.android.exoplayer2.extractor.mp4.a.c(qVar.i());
        qVar.f(4);
        long z = qVar.z();
        if (c2 == 0) {
            j3 = qVar.z();
            j2 = qVar.z();
        } else {
            j3 = qVar.C();
            j2 = qVar.C();
        }
        long j4 = j + j2;
        long c3 = b0.c(j3, 1000000L, z);
        qVar.f(2);
        int D = qVar.D();
        int[] iArr = new int[D];
        long[] jArr = new long[D];
        long[] jArr2 = new long[D];
        long[] jArr3 = new long[D];
        long j5 = j3;
        long j6 = c3;
        int i = 0;
        while (i < D) {
            int i2 = qVar.i();
            if ((i2 & Integer.MIN_VALUE) == 0) {
                long z2 = qVar.z();
                iArr[i] = i2 & Integer.MAX_VALUE;
                jArr[i] = j4;
                jArr3[i] = j6;
                j5 += z2;
                j6 = b0.c(j5, 1000000L, z);
                jArr2[i] = j6 - jArr3[i];
                qVar.f(4);
                j4 += iArr[i];
                i++;
                iArr = iArr;
                jArr3 = jArr3;
                jArr2 = jArr2;
                jArr = jArr;
                D = D;
            } else {
                throw new ParserException("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(c3), new com.google.android.exoplayer2.e0.a(iArr, jArr, jArr2, jArr3));
    }

    private void a(long j) {
        while (!this.p.isEmpty()) {
            b removeFirst = this.p.removeFirst();
            this.x -= removeFirst.f4770b;
            long j2 = removeFirst.f4769a + j;
            y yVar = this.l;
            if (yVar != null) {
                j2 = yVar.a(j2);
            }
            for (o oVar : this.H) {
                oVar.a(j2, 1, removeFirst.f4770b, this.x, null);
            }
        }
    }

    private static c a(SparseArray<c> sparseArray) {
        int size = sparseArray.size();
        c cVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            c valueAt = sparseArray.valueAt(i);
            int i2 = valueAt.g;
            h hVar = valueAt.f4772b;
            if (i2 != hVar.e) {
                long j2 = hVar.g[i2];
                if (j2 < j) {
                    cVar = valueAt;
                    j = j2;
                }
            }
        }
        return cVar;
    }

    private static DrmInitData a(List<a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            a.b bVar = list.get(i);
            if (bVar.f4787a == com.google.android.exoplayer2.extractor.mp4.a.a0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.V0.f5683a;
                UUID b2 = e.b(bArr);
                if (b2 == null) {
                    Log.w(Q, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(b2, n.e, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private static boolean a(int i) {
        return i == com.google.android.exoplayer2.extractor.mp4.a.H || i == com.google.android.exoplayer2.extractor.mp4.a.J || i == com.google.android.exoplayer2.extractor.mp4.a.K || i == com.google.android.exoplayer2.extractor.mp4.a.L || i == com.google.android.exoplayer2.extractor.mp4.a.M || i == com.google.android.exoplayer2.extractor.mp4.a.Q || i == com.google.android.exoplayer2.extractor.mp4.a.R || i == com.google.android.exoplayer2.extractor.mp4.a.S || i == com.google.android.exoplayer2.extractor.mp4.a.V;
    }
}
