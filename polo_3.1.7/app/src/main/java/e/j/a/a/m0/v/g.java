package e.j.a.a.m0.v;

import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import android.util.SparseArray;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.d;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.m0.v.c;
import e.j.a.a.w0.e;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.s;
import e.j.a.a.w0.v;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* compiled from: FragmentedMp4Extractor.java */
/* loaded from: classes.dex */
public final class g implements e.j.a.a.m0.g {
    public static final int H = i0.b("seig");
    public static final byte[] I = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final Format J = Format.a(null, "application/x-emsg", RecyclerView.FOREVER_NS);
    public int A;
    public int B;
    public boolean C;
    public i D;
    public q[] E;
    public q[] F;
    public boolean G;

    /* renamed from: a  reason: collision with root package name */
    public final int f9399a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final l f9400b;

    /* renamed from: c  reason: collision with root package name */
    public final List<Format> f9401c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final DrmInitData f9402d;

    /* renamed from: e  reason: collision with root package name */
    public final SparseArray<b> f9403e;

    /* renamed from: f  reason: collision with root package name */
    public final v f9404f;

    /* renamed from: g  reason: collision with root package name */
    public final v f9405g;

    /* renamed from: h  reason: collision with root package name */
    public final v f9406h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public final f0 f9407i;
    public final v j;
    public final byte[] k;
    public final ArrayDeque<c.a> l;
    public final ArrayDeque<a> m;
    @Nullable
    public final q n;
    public int o;
    public int p;
    public long q;
    public int r;
    public v s;
    public long t;
    public int u;
    public long v;
    public long w;
    public long x;
    public b y;
    public int z;

    /* compiled from: FragmentedMp4Extractor.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f9408a;

        /* renamed from: b  reason: collision with root package name */
        public final int f9409b;

        public a(long j, int i2) {
            this.f9408a = j;
            this.f9409b = i2;
        }
    }

    /* compiled from: FragmentedMp4Extractor.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final q f9410a;

        /* renamed from: c  reason: collision with root package name */
        public l f9412c;

        /* renamed from: d  reason: collision with root package name */
        public e f9413d;

        /* renamed from: e  reason: collision with root package name */
        public int f9414e;

        /* renamed from: f  reason: collision with root package name */
        public int f9415f;

        /* renamed from: g  reason: collision with root package name */
        public int f9416g;

        /* renamed from: h  reason: collision with root package name */
        public int f9417h;

        /* renamed from: b  reason: collision with root package name */
        public final n f9411b = new n();

        /* renamed from: i  reason: collision with root package name */
        public final v f9418i = new v(1);
        public final v j = new v();

        public b(q qVar) {
            this.f9410a = qVar;
        }

        public int c() {
            v vVar;
            int i2;
            m a2 = a();
            if (a2 == null) {
                return 0;
            }
            int i3 = a2.f9455d;
            if (i3 != 0) {
                vVar = this.f9411b.q;
                i2 = i3;
            } else {
                byte[] bArr = a2.f9456e;
                this.j.a(bArr, bArr.length);
                vVar = this.j;
                i2 = bArr.length;
            }
            boolean c2 = this.f9411b.c(this.f9414e);
            this.f9418i.f10906a[0] = (byte) ((c2 ? 128 : 0) | i2);
            this.f9418i.e(0);
            this.f9410a.a(this.f9418i, 1);
            this.f9410a.a(vVar, i2);
            if (!c2) {
                return i2 + 1;
            }
            v vVar2 = this.f9411b.q;
            int A = vVar2.A();
            vVar2.f(-2);
            int i4 = (A * 6) + 2;
            this.f9410a.a(vVar2, i4);
            return i2 + 1 + i4;
        }

        public void d() {
            this.f9411b.a();
            this.f9414e = 0;
            this.f9416g = 0;
            this.f9415f = 0;
            this.f9417h = 0;
        }

        public final void e() {
            m a2 = a();
            if (a2 != null) {
                v vVar = this.f9411b.q;
                int i2 = a2.f9455d;
                if (i2 != 0) {
                    vVar.f(i2);
                }
                if (this.f9411b.c(this.f9414e)) {
                    vVar.f(vVar.A() * 6);
                }
            }
        }

        public void a(l lVar, e eVar) {
            e.a(lVar);
            this.f9412c = lVar;
            e.a(eVar);
            this.f9413d = eVar;
            this.f9410a.a(lVar.f9448f);
            d();
        }

        public boolean b() {
            this.f9414e++;
            this.f9415f++;
            int i2 = this.f9415f;
            int[] iArr = this.f9411b.f9464h;
            int i3 = this.f9416g;
            if (i2 != iArr[i3]) {
                return true;
            }
            this.f9416g = i3 + 1;
            this.f9415f = 0;
            return false;
        }

        public void a(DrmInitData drmInitData) {
            m a2 = this.f9412c.a(this.f9411b.f9457a.f9389a);
            this.f9410a.a(this.f9412c.f9448f.a(drmInitData.a(a2 != null ? a2.f9453b : null)));
        }

        public void a(long j) {
            long b2 = d.b(j);
            int i2 = this.f9414e;
            while (true) {
                n nVar = this.f9411b;
                if (i2 < nVar.f9462f && nVar.a(i2) < b2) {
                    if (this.f9411b.l[i2]) {
                        this.f9417h = i2;
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }

        public final m a() {
            n nVar = this.f9411b;
            int i2 = nVar.f9457a.f9389a;
            m mVar = nVar.o;
            if (mVar == null) {
                mVar = this.f9412c.a(i2);
            }
            if (mVar == null || !mVar.f9452a) {
                return null;
            }
            return mVar;
        }
    }

    static {
        e.j.a.a.m0.v.a aVar = e.j.a.a.m0.v.a.f9346a;
    }

    public g() {
        this(0);
    }

    public static /* synthetic */ e.j.a.a.m0.g[] c() {
        return new e.j.a.a.m0.g[]{new g()};
    }

    public static Pair<Integer, e> d(v vVar) {
        vVar.e(12);
        return Pair.create(Integer.valueOf(vVar.i()), new e(vVar.y() - 1, vVar.y(), vVar.y(), vVar.i()));
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        return k.a(hVar);
    }

    public final boolean b(h hVar) throws IOException, InterruptedException {
        if (this.r == 0) {
            if (!hVar.a(this.j.f10906a, 0, 8, true)) {
                return false;
            }
            this.r = 8;
            this.j.e(0);
            this.q = this.j.w();
            this.p = this.j.i();
        }
        long j = this.q;
        if (j == 1) {
            hVar.readFully(this.j.f10906a, 8, 8);
            this.r += 8;
            this.q = this.j.z();
        } else if (j == 0) {
            long a2 = hVar.a();
            if (a2 == -1 && !this.l.isEmpty()) {
                a2 = this.l.peek().V0;
            }
            if (a2 != -1) {
                this.q = (a2 - hVar.getPosition()) + this.r;
            }
        }
        if (this.q >= this.r) {
            long position = hVar.getPosition() - this.r;
            if (this.p == c.L) {
                int size = this.f9403e.size();
                for (int i2 = 0; i2 < size; i2++) {
                    n nVar = this.f9403e.valueAt(i2).f9411b;
                    nVar.f9458b = position;
                    nVar.f9460d = position;
                    nVar.f9459c = position;
                }
            }
            int i3 = this.p;
            if (i3 == c.f9355i) {
                this.y = null;
                this.t = this.q + position;
                if (!this.G) {
                    this.D.a(new o.b(this.w, position));
                    this.G = true;
                }
                this.o = 2;
                return true;
            }
            if (a(i3)) {
                long position2 = (hVar.getPosition() + this.q) - 8;
                this.l.push(new c.a(this.p, position2));
                if (this.q == this.r) {
                    b(position2);
                } else {
                    a();
                }
            } else if (b(this.p)) {
                if (this.r == 8) {
                    long j2 = this.q;
                    if (j2 <= 2147483647L) {
                        this.s = new v((int) j2);
                        System.arraycopy(this.j.f10906a, 0, this.s.f10906a, 0, 8);
                        this.o = 1;
                    } else {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw new ParserException("Leaf atom defines extended atom size (unsupported).");
                }
            } else if (this.q <= 2147483647L) {
                this.s = null;
                this.o = 1;
            } else {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    public final boolean e(h hVar) throws IOException, InterruptedException {
        q.a aVar;
        int i2;
        int i3;
        int i4 = 4;
        int i5 = 1;
        int i6 = 0;
        if (this.o == 3) {
            if (this.y == null) {
                b a2 = a(this.f9403e);
                if (a2 == null) {
                    int position = (int) (this.t - hVar.getPosition());
                    if (position >= 0) {
                        hVar.c(position);
                        a();
                        return false;
                    }
                    throw new ParserException("Offset to end of mdat was negative.");
                }
                int position2 = (int) (a2.f9411b.f9463g[a2.f9416g] - hVar.getPosition());
                if (position2 < 0) {
                    e.j.a.a.w0.o.d("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                    position2 = 0;
                }
                hVar.c(position2);
                this.y = a2;
            }
            b bVar = this.y;
            int[] iArr = bVar.f9411b.f9465i;
            int i7 = bVar.f9414e;
            this.z = iArr[i7];
            if (i7 < bVar.f9417h) {
                hVar.c(this.z);
                this.y.e();
                if (!this.y.b()) {
                    this.y = null;
                }
                this.o = 3;
                return true;
            }
            if (bVar.f9412c.f9449g == 1) {
                this.z -= 8;
                hVar.c(8);
            }
            this.A = this.y.c();
            this.z += this.A;
            this.o = 4;
            this.B = 0;
        }
        b bVar2 = this.y;
        n nVar = bVar2.f9411b;
        l lVar = bVar2.f9412c;
        q qVar = bVar2.f9410a;
        int i8 = bVar2.f9414e;
        long a3 = nVar.a(i8) * 1000;
        f0 f0Var = this.f9407i;
        if (f0Var != null) {
            a3 = f0Var.a(a3);
        }
        int i9 = lVar.j;
        if (i9 == 0) {
            while (true) {
                int i10 = this.A;
                int i11 = this.z;
                if (i10 >= i11) {
                    break;
                }
                this.A += qVar.a(hVar, i11 - i10, false);
            }
        } else {
            byte[] bArr = this.f9405g.f10906a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i12 = i9 + 1;
            int i13 = 4 - i9;
            while (this.A < this.z) {
                int i14 = this.B;
                if (i14 == 0) {
                    hVar.readFully(bArr, i13, i12);
                    this.f9405g.e(i6);
                    this.B = this.f9405g.y() - i5;
                    this.f9404f.e(i6);
                    qVar.a(this.f9404f, i4);
                    qVar.a(this.f9405g, i5);
                    this.C = this.F.length > 0 && s.a(lVar.f9448f.f2379h, bArr[i4]);
                    this.A += 5;
                    this.z += i13;
                } else {
                    if (this.C) {
                        this.f9406h.c(i14);
                        hVar.readFully(this.f9406h.f10906a, i6, this.B);
                        qVar.a(this.f9406h, this.B);
                        i3 = this.B;
                        v vVar = this.f9406h;
                        int c2 = s.c(vVar.f10906a, vVar.d());
                        this.f9406h.e("video/hevc".equals(lVar.f9448f.f2379h) ? 1 : 0);
                        this.f9406h.d(c2);
                        e.j.a.a.s0.l.g.a(a3, this.f9406h, this.F);
                    } else {
                        i3 = qVar.a(hVar, i14, false);
                    }
                    this.A += i3;
                    this.B -= i3;
                    i4 = 4;
                    i5 = 1;
                    i6 = 0;
                }
            }
        }
        boolean z = nVar.l[i8];
        m a4 = this.y.a();
        if (a4 != null) {
            i2 = (z ? 1 : 0) | AntiCollisionHashMap.MAXIMUM_CAPACITY;
            aVar = a4.f9454c;
        } else {
            i2 = z ? 1 : 0;
            aVar = null;
        }
        qVar.a(a3, i2, this.z, 0, aVar);
        a(a3);
        if (!this.y.b()) {
            this.y = null;
        }
        this.o = 3;
        return true;
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public g(int i2) {
        this(i2, null);
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.D = iVar;
        l lVar = this.f9400b;
        if (lVar != null) {
            b bVar = new b(iVar.a(0, lVar.f9444b));
            bVar.a(this.f9400b, new e(0, 0, 0, 0));
            this.f9403e.put(0, bVar);
            b();
            this.D.a();
        }
    }

    public final void c(h hVar) throws IOException, InterruptedException {
        int i2 = ((int) this.q) - this.r;
        v vVar = this.s;
        if (vVar != null) {
            hVar.readFully(vVar.f10906a, 8, i2);
            a(new c.b(this.p, this.s), hVar.getPosition());
        } else {
            hVar.c(i2);
        }
        b(hVar.getPosition());
    }

    public g(int i2, @Nullable f0 f0Var) {
        this(i2, f0Var, null, null);
    }

    public g(int i2, @Nullable f0 f0Var, @Nullable l lVar, @Nullable DrmInitData drmInitData) {
        this(i2, f0Var, lVar, drmInitData, Collections.emptyList());
    }

    public g(int i2, @Nullable f0 f0Var, @Nullable l lVar, @Nullable DrmInitData drmInitData, List<Format> list) {
        this(i2, f0Var, lVar, drmInitData, list, null);
    }

    public g(int i2, @Nullable f0 f0Var, @Nullable l lVar, @Nullable DrmInitData drmInitData, List<Format> list, @Nullable q qVar) {
        this.f9399a = i2 | (lVar != null ? 8 : 0);
        this.f9407i = f0Var;
        this.f9400b = lVar;
        this.f9402d = drmInitData;
        this.f9401c = Collections.unmodifiableList(list);
        this.n = qVar;
        this.j = new v(16);
        this.f9404f = new v(s.f10886a);
        this.f9405g = new v(5);
        this.f9406h = new v();
        this.k = new byte[16];
        this.l = new ArrayDeque<>();
        this.m = new ArrayDeque<>();
        this.f9403e = new SparseArray<>();
        this.w = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.x = -9223372036854775807L;
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(c.a aVar) throws ParserException {
        int i2;
        boolean z = true;
        int i3 = 0;
        e.b(this.f9400b == null, "Unexpected moov box.");
        DrmInitData drmInitData = this.f9402d;
        if (drmInitData == null) {
            drmInitData = a(aVar.W0);
        }
        c.a d2 = aVar.d(c.N);
        SparseArray sparseArray = new SparseArray();
        long j = -9223372036854775807L;
        int size = d2.W0.size();
        for (int i4 = 0; i4 < size; i4++) {
            c.b bVar = d2.W0.get(i4);
            int i5 = bVar.f9356a;
            if (i5 == c.z) {
                Pair<Integer, e> d3 = d(bVar.V0);
                sparseArray.put(((Integer) d3.first).intValue(), d3.second);
            } else if (i5 == c.O) {
                j = b(bVar.V0);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = aVar.X0.size();
        int i6 = 0;
        while (i6 < size2) {
            c.a aVar2 = aVar.X0.get(i6);
            if (aVar2.f9356a == c.E) {
                i2 = i6;
                size2 = size2;
                l a2 = d.a(aVar2, aVar.e(c.D), j, drmInitData, (this.f9399a & 16) != 0, false);
                if (a2 != null) {
                    sparseArray2.put(a2.f9443a, a2);
                }
            } else {
                i2 = i6;
                size2 = size2;
            }
            i6 = i2 + 1;
        }
        int size3 = sparseArray2.size();
        if (this.f9403e.size() == 0) {
            while (i3 < size3) {
                l lVar = (l) sparseArray2.valueAt(i3);
                b bVar2 = new b(this.D.a(i3, lVar.f9444b));
                bVar2.a(lVar, a(sparseArray, lVar.f9443a));
                this.f9403e.put(lVar.f9443a, bVar2);
                this.w = Math.max(this.w, lVar.f9447e);
                i3++;
            }
            b();
            this.D.a();
            return;
        }
        if (this.f9403e.size() != size3) {
            z = false;
        }
        e.b(z);
        while (i3 < size3) {
            l lVar2 = (l) sparseArray2.valueAt(i3);
            this.f9403e.get(lVar2.f9443a).a(lVar2, a(sparseArray, lVar2.f9443a));
            i3++;
        }
    }

    public final void d(h hVar) throws IOException, InterruptedException {
        int size = this.f9403e.size();
        b bVar = null;
        long j = RecyclerView.FOREVER_NS;
        for (int i2 = 0; i2 < size; i2++) {
            n nVar = this.f9403e.valueAt(i2).f9411b;
            if (nVar.r) {
                long j2 = nVar.f9460d;
                if (j2 < j) {
                    bVar = this.f9403e.valueAt(i2);
                    j = j2;
                }
            }
        }
        if (bVar == null) {
            this.o = 3;
            return;
        }
        int position = (int) (j - hVar.getPosition());
        if (position >= 0) {
            hVar.c(position);
            bVar.f9411b.a(hVar);
            return;
        }
        throw new ParserException("Offset to encryption data was negative.");
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        int size = this.f9403e.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f9403e.valueAt(i2).d();
        }
        this.m.clear();
        this.u = 0;
        this.v = j2;
        this.l.clear();
        a();
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        while (true) {
            int i2 = this.o;
            if (i2 != 0) {
                if (i2 == 1) {
                    c(hVar);
                } else if (i2 == 2) {
                    d(hVar);
                } else if (e(hVar)) {
                    return 0;
                }
            } else if (!b(hVar)) {
                return -1;
            }
        }
    }

    public final void a() {
        this.o = 0;
        this.r = 0;
    }

    public final void a(c.b bVar, long j) throws ParserException {
        if (!this.l.isEmpty()) {
            this.l.peek().a(bVar);
            return;
        }
        int i2 = bVar.f9356a;
        if (i2 == c.B) {
            Pair<Long, e.j.a.a.m0.b> a2 = a(bVar.V0, j);
            this.x = ((Long) a2.first).longValue();
            this.D.a((o) a2.second);
            this.G = true;
        } else if (i2 == c.G0) {
            a(bVar.V0);
        }
    }

    public final void a(c.a aVar) throws ParserException {
        int i2 = aVar.f9356a;
        if (i2 == c.C) {
            c(aVar);
        } else if (i2 == c.L) {
            b(aVar);
        } else if (!this.l.isEmpty()) {
            this.l.peek().a(aVar);
        }
    }

    public final e a(SparseArray<e> sparseArray, int i2) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        e eVar = sparseArray.get(i2);
        e.a(eVar);
        return eVar;
    }

    public static long c(v vVar) {
        vVar.e(8);
        return c.c(vVar.i()) == 1 ? vVar.z() : vVar.w();
    }

    public final void a(v vVar) {
        q[] qVarArr;
        q[] qVarArr2 = this.E;
        if (!(qVarArr2 == null || qVarArr2.length == 0)) {
            vVar.e(12);
            int a2 = vVar.a();
            vVar.r();
            vVar.r();
            long c2 = i0.c(vVar.w(), 1000000L, vVar.w());
            for (q qVar : this.E) {
                vVar.e(12);
                qVar.a(vVar, a2);
            }
            long j = this.x;
            if (j != -9223372036854775807L) {
                long j2 = j + c2;
                f0 f0Var = this.f9407i;
                long a3 = f0Var != null ? f0Var.a(j2) : j2;
                for (q qVar2 : this.E) {
                    qVar2.a(a3, 1, a2, 0, null);
                }
                return;
            }
            this.m.addLast(new a(c2, a2));
            this.u += a2;
        }
    }

    public final void b(long j) throws ParserException {
        while (!this.l.isEmpty() && this.l.peek().V0 == j) {
            a(this.l.pop());
        }
        a();
    }

    public final void b(c.a aVar) throws ParserException {
        a(aVar, this.f9403e, this.f9399a, this.k);
        DrmInitData a2 = this.f9402d != null ? null : a(aVar.W0);
        if (a2 != null) {
            int size = this.f9403e.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f9403e.valueAt(i2).a(a2);
            }
        }
        if (this.v != -9223372036854775807L) {
            int size2 = this.f9403e.size();
            for (int i3 = 0; i3 < size2; i3++) {
                this.f9403e.valueAt(i3).a(this.v);
            }
            this.v = -9223372036854775807L;
        }
    }

    public static void a(c.a aVar, SparseArray<b> sparseArray, int i2, byte[] bArr) throws ParserException {
        int size = aVar.X0.size();
        for (int i3 = 0; i3 < size; i3++) {
            c.a aVar2 = aVar.X0.get(i3);
            if (aVar2.f9356a == c.M) {
                b(aVar2, sparseArray, i2, bArr);
            }
        }
    }

    public final void b() {
        int i2;
        if (this.E == null) {
            this.E = new q[2];
            q qVar = this.n;
            if (qVar != null) {
                this.E[0] = qVar;
                i2 = 1;
            } else {
                i2 = 0;
            }
            if ((this.f9399a & 4) != 0) {
                i2++;
                this.E[i2] = this.D.a(this.f9403e.size(), 4);
            }
            this.E = (q[]) Arrays.copyOf(this.E, i2);
            for (q qVar2 : this.E) {
                qVar2.a(J);
            }
        }
        if (this.F == null) {
            this.F = new q[this.f9401c.size()];
            for (int i3 = 0; i3 < this.F.length; i3++) {
                q a2 = this.D.a(this.f9403e.size() + 1 + i3, 3);
                a2.a(this.f9401c.get(i3));
                this.F[i3] = a2;
            }
        }
    }

    public static void a(c.a aVar, b bVar, long j, int i2) {
        List<c.b> list = aVar.W0;
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            c.b bVar2 = list.get(i5);
            if (bVar2.f9356a == c.A) {
                v vVar = bVar2.V0;
                vVar.e(12);
                int y = vVar.y();
                if (y > 0) {
                    i4 += y;
                    i3++;
                }
            }
        }
        bVar.f9416g = 0;
        bVar.f9415f = 0;
        bVar.f9414e = 0;
        bVar.f9411b.a(i3, i4);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            c.b bVar3 = list.get(i8);
            if (bVar3.f9356a == c.A) {
                i6++;
                i7 = a(bVar, i6, j, i2, bVar3.V0, i7);
            }
        }
    }

    public static void a(m mVar, v vVar, n nVar) throws ParserException {
        int i2;
        int i3 = mVar.f9455d;
        vVar.e(8);
        boolean z = true;
        if ((c.b(vVar.i()) & 1) == 1) {
            vVar.f(8);
        }
        int u = vVar.u();
        int y = vVar.y();
        if (y == nVar.f9462f) {
            if (u == 0) {
                boolean[] zArr = nVar.n;
                i2 = 0;
                for (int i4 = 0; i4 < y; i4++) {
                    int u2 = vVar.u();
                    i2 += u2;
                    zArr[i4] = u2 > i3;
                }
            } else {
                if (u <= i3) {
                    z = false;
                }
                i2 = (u * y) + 0;
                Arrays.fill(nVar.n, 0, y, z);
            }
            nVar.b(i2);
            return;
        }
        throw new ParserException("Length mismatch: " + y + ", " + nVar.f9462f);
    }

    public static long b(v vVar) {
        vVar.e(8);
        return c.c(vVar.i()) == 0 ? vVar.w() : vVar.z();
    }

    public static void b(c.a aVar, SparseArray<b> sparseArray, int i2, byte[] bArr) throws ParserException {
        b a2 = a(aVar.e(c.y).V0, sparseArray);
        if (a2 != null) {
            n nVar = a2.f9411b;
            long j = nVar.s;
            a2.d();
            if (aVar.e(c.x) != null && (i2 & 2) == 0) {
                j = c(aVar.e(c.x).V0);
            }
            a(aVar, a2, j, i2);
            m a3 = a2.f9412c.a(nVar.f9457a.f9389a);
            c.b e2 = aVar.e(c.d0);
            if (e2 != null) {
                a(a3, e2.V0, nVar);
            }
            c.b e3 = aVar.e(c.e0);
            if (e3 != null) {
                a(e3.V0, nVar);
            }
            c.b e4 = aVar.e(c.i0);
            if (e4 != null) {
                b(e4.V0, nVar);
            }
            c.b e5 = aVar.e(c.f0);
            c.b e6 = aVar.e(c.g0);
            if (!(e5 == null || e6 == null)) {
                a(e5.V0, e6.V0, a3 != null ? a3.f9453b : null, nVar);
            }
            int size = aVar.W0.size();
            for (int i3 = 0; i3 < size; i3++) {
                c.b bVar = aVar.W0.get(i3);
                if (bVar.f9356a == c.h0) {
                    a(bVar.V0, nVar, bArr);
                }
            }
        }
    }

    public static void a(v vVar, n nVar) throws ParserException {
        vVar.e(8);
        int i2 = vVar.i();
        if ((c.b(i2) & 1) == 1) {
            vVar.f(8);
        }
        int y = vVar.y();
        if (y == 1) {
            nVar.f9460d += c.c(i2) == 0 ? vVar.w() : vVar.z();
            return;
        }
        throw new ParserException("Unexpected saio entry count: " + y);
    }

    public static b a(v vVar, SparseArray<b> sparseArray) {
        vVar.e(8);
        int b2 = c.b(vVar.i());
        b b3 = b(sparseArray, vVar.i());
        if (b3 == null) {
            return null;
        }
        if ((b2 & 1) != 0) {
            long z = vVar.z();
            n nVar = b3.f9411b;
            nVar.f9459c = z;
            nVar.f9460d = z;
        }
        e eVar = b3.f9413d;
        b3.f9411b.f9457a = new e((b2 & 2) != 0 ? vVar.y() - 1 : eVar.f9389a, (b2 & 8) != 0 ? vVar.y() : eVar.f9390b, (b2 & 16) != 0 ? vVar.y() : eVar.f9391c, (b2 & 32) != 0 ? vVar.y() : eVar.f9392d);
        return b3;
    }

    @Nullable
    public static b b(SparseArray<b> sparseArray, int i2) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i2);
    }

    public static void b(v vVar, n nVar) throws ParserException {
        a(vVar, 0, nVar);
    }

    public static boolean b(int i2) {
        return i2 == c.T || i2 == c.S || i2 == c.D || i2 == c.B || i2 == c.U || i2 == c.x || i2 == c.y || i2 == c.P || i2 == c.z || i2 == c.A || i2 == c.V || i2 == c.d0 || i2 == c.e0 || i2 == c.i0 || i2 == c.h0 || i2 == c.f0 || i2 == c.g0 || i2 == c.R || i2 == c.O || i2 == c.G0;
    }

    public static int a(b bVar, int i2, long j, int i3, v vVar, int i4) {
        int i5;
        vVar.e(8);
        int b2 = c.b(vVar.i());
        l lVar = bVar.f9412c;
        n nVar = bVar.f9411b;
        e eVar = nVar.f9457a;
        nVar.f9464h[i2] = vVar.y();
        long[] jArr = nVar.f9463g;
        jArr[i2] = nVar.f9459c;
        if ((b2 & 1) != 0) {
            jArr[i2] = jArr[i2] + vVar.i();
        }
        boolean z = (b2 & 4) != 0;
        int i6 = eVar.f9392d;
        if (z) {
            i6 = vVar.y();
        }
        boolean z2 = (b2 & 256) != 0;
        boolean z3 = (b2 & 512) != 0;
        boolean z4 = (b2 & 1024) != 0;
        boolean z5 = (b2 & 2048) != 0;
        long[] jArr2 = lVar.f9450h;
        long j2 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            j2 = i0.c(lVar.f9451i[0], 1000L, lVar.f9445c);
        }
        int[] iArr = nVar.f9465i;
        int[] iArr2 = nVar.j;
        long[] jArr3 = nVar.k;
        boolean[] zArr = nVar.l;
        boolean z6 = lVar.f9444b == 2 && (i3 & 1) != 0;
        int i7 = i4 + nVar.f9464h[i2];
        long j3 = lVar.f9445c;
        long j4 = i2 > 0 ? nVar.s : j;
        int i8 = i4;
        while (i8 < i7) {
            int y = z2 ? vVar.y() : eVar.f9390b;
            if (z3) {
                z2 = z2;
                i5 = vVar.y();
            } else {
                z2 = z2;
                i5 = eVar.f9391c;
            }
            if (i8 == 0 && z) {
                z = z;
            } else if (z4) {
                z = z;
                i6 = vVar.i();
            } else {
                z = z;
                i6 = eVar.f9392d;
            }
            if (z5) {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i8] = (int) ((vVar.i() * 1000) / j3);
            } else {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i8] = 0;
            }
            jArr3[i8] = i0.c(j4, 1000L, j3) - j2;
            iArr[i8] = i5;
            zArr[i8] = ((i6 >> 16) & 1) == 0 && (!z6 || i8 == 0);
            j4 += y;
            i8++;
            i7 = i7;
        }
        nVar.s = j4;
        return i7;
    }

    public static void a(v vVar, n nVar, byte[] bArr) throws ParserException {
        vVar.e(8);
        vVar.a(bArr, 0, 16);
        if (Arrays.equals(bArr, I)) {
            a(vVar, 16, nVar);
        }
    }

    public static void a(v vVar, int i2, n nVar) throws ParserException {
        vVar.e(i2 + 8);
        int b2 = c.b(vVar.i());
        if ((b2 & 1) == 0) {
            boolean z = (b2 & 2) != 0;
            int y = vVar.y();
            if (y == nVar.f9462f) {
                Arrays.fill(nVar.n, 0, y, z);
                nVar.b(vVar.a());
                nVar.a(vVar);
                return;
            }
            throw new ParserException("Length mismatch: " + y + ", " + nVar.f9462f);
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static void a(v vVar, v vVar2, String str, n nVar) throws ParserException {
        vVar.e(8);
        int i2 = vVar.i();
        if (vVar.i() == H) {
            if (c.c(i2) == 1) {
                vVar.f(4);
            }
            if (vVar.i() == 1) {
                vVar2.e(8);
                int i3 = vVar2.i();
                if (vVar2.i() == H) {
                    int c2 = c.c(i3);
                    if (c2 == 1) {
                        if (vVar2.w() == 0) {
                            throw new ParserException("Variable length description in sgpd found (unsupported)");
                        }
                    } else if (c2 >= 2) {
                        vVar2.f(4);
                    }
                    if (vVar2.w() == 1) {
                        vVar2.f(1);
                        int u = vVar2.u();
                        int i4 = (u & 240) >> 4;
                        int i5 = u & 15;
                        boolean z = vVar2.u() == 1;
                        if (z) {
                            int u2 = vVar2.u();
                            byte[] bArr = new byte[16];
                            vVar2.a(bArr, 0, bArr.length);
                            byte[] bArr2 = null;
                            if (z && u2 == 0) {
                                int u3 = vVar2.u();
                                byte[] bArr3 = new byte[u3];
                                vVar2.a(bArr3, 0, u3);
                                bArr2 = bArr3;
                            }
                            nVar.m = true;
                            nVar.o = new m(z, str, u2, bArr, i4, i5, bArr2);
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

    public static Pair<Long, e.j.a.a.m0.b> a(v vVar, long j) throws ParserException {
        long j2;
        long j3;
        vVar.e(8);
        int c2 = c.c(vVar.i());
        vVar.f(4);
        long w = vVar.w();
        if (c2 == 0) {
            j3 = vVar.w();
            j2 = vVar.w();
        } else {
            j3 = vVar.z();
            j2 = vVar.z();
        }
        long j4 = j + j2;
        long c3 = i0.c(j3, 1000000L, w);
        vVar.f(2);
        int A = vVar.A();
        int[] iArr = new int[A];
        long[] jArr = new long[A];
        long[] jArr2 = new long[A];
        long[] jArr3 = new long[A];
        long j5 = j3;
        long j6 = c3;
        int i2 = 0;
        while (i2 < A) {
            int i3 = vVar.i();
            if ((i3 & Integer.MIN_VALUE) == 0) {
                long w2 = vVar.w();
                iArr[i2] = i3 & Integer.MAX_VALUE;
                jArr[i2] = j4;
                jArr3[i2] = j6;
                j5 += w2;
                j6 = i0.c(j5, 1000000L, w);
                jArr2[i2] = j6 - jArr3[i2];
                vVar.f(4);
                j4 += iArr[i2];
                i2++;
                iArr = iArr;
                jArr3 = jArr3;
                jArr2 = jArr2;
                jArr = jArr;
                A = A;
            } else {
                throw new ParserException("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(c3), new e.j.a.a.m0.b(iArr, jArr, jArr2, jArr3));
    }

    public final void a(long j) {
        while (!this.m.isEmpty()) {
            a removeFirst = this.m.removeFirst();
            this.u -= removeFirst.f9409b;
            long j2 = removeFirst.f9408a + j;
            f0 f0Var = this.f9407i;
            if (f0Var != null) {
                j2 = f0Var.a(j2);
            }
            for (q qVar : this.E) {
                qVar.a(j2, 1, removeFirst.f9409b, this.u, null);
            }
        }
    }

    public static b a(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j = RecyclerView.FOREVER_NS;
        for (int i2 = 0; i2 < size; i2++) {
            b valueAt = sparseArray.valueAt(i2);
            int i3 = valueAt.f9416g;
            n nVar = valueAt.f9411b;
            if (i3 != nVar.f9461e) {
                long j2 = nVar.f9463g[i3];
                if (j2 < j) {
                    bVar = valueAt;
                    j = j2;
                }
            }
        }
        return bVar;
    }

    public static DrmInitData a(List<c.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            c.b bVar = list.get(i2);
            if (bVar.f9356a == c.V) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.V0.f10906a;
                UUID b2 = j.b(bArr);
                if (b2 == null) {
                    e.j.a.a.w0.o.d("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(b2, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    public static boolean a(int i2) {
        return i2 == c.C || i2 == c.E || i2 == c.F || i2 == c.G || i2 == c.H || i2 == c.L || i2 == c.M || i2 == c.N || i2 == c.Q;
    }
}
