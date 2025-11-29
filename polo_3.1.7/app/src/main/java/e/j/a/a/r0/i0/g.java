package e.j.a.a.r0.i0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.Loader;
import e.j.a.a.j0.e;
import e.j.a.a.o;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.c0;
import e.j.a.a.r0.d0;
import e.j.a.a.r0.e0;
import e.j.a.a.r0.i0.h;
import e.j.a.a.v0.d;
import e.j.a.a.v0.v;
import e.j.a.a.w0.i0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ChunkSampleStream.java */
/* loaded from: classes.dex */
public class g<T extends h> implements d0, e0, Loader.b<d>, Loader.f {

    /* renamed from: b  reason: collision with root package name */
    public final int f9947b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f9948c;

    /* renamed from: d  reason: collision with root package name */
    public final Format[] f9949d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean[] f9950e;

    /* renamed from: f  reason: collision with root package name */
    public final T f9951f;

    /* renamed from: g  reason: collision with root package name */
    public final e0.a<g<T>> f9952g;

    /* renamed from: h  reason: collision with root package name */
    public final a0.a f9953h;

    /* renamed from: i  reason: collision with root package name */
    public final v f9954i;
    public final Loader j = new Loader("Loader:ChunkSampleStream");
    public final f k = new f();
    public final ArrayList<e.j.a.a.r0.i0.a> l = new ArrayList<>();
    public final List<e.j.a.a.r0.i0.a> m = Collections.unmodifiableList(this.l);
    public final c0 n;
    public final c0[] o;
    public final c p;
    public Format q;
    @Nullable
    public b<T> r;
    public long s;
    public long t;
    public int u;
    public long v;
    public boolean w;

    /* compiled from: ChunkSampleStream.java */
    /* loaded from: classes.dex */
    public final class a implements d0 {

        /* renamed from: b  reason: collision with root package name */
        public final g<T> f9955b;

        /* renamed from: c  reason: collision with root package name */
        public final c0 f9956c;

        /* renamed from: d  reason: collision with root package name */
        public final int f9957d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f9958e;

        public a(g<T> gVar, c0 c0Var, int i2) {
            this.f9955b = gVar;
            this.f9956c = c0Var;
            this.f9957d = i2;
        }

        @Override // e.j.a.a.r0.d0
        public int a(o oVar, e eVar, boolean z) {
            if (g.this.j()) {
                return -3;
            }
            b();
            c0 c0Var = this.f9956c;
            g gVar = g.this;
            return c0Var.a(oVar, eVar, z, gVar.w, gVar.v);
        }

        @Override // e.j.a.a.r0.d0
        public void a() throws IOException {
        }

        public final void b() {
            if (!this.f9958e) {
                g.this.f9953h.a(g.this.f9948c[this.f9957d], g.this.f9949d[this.f9957d], 0, (Object) null, g.this.t);
                this.f9958e = true;
            }
        }

        public void c() {
            e.j.a.a.w0.e.b(g.this.f9950e[this.f9957d]);
            g.this.f9950e[this.f9957d] = false;
        }

        @Override // e.j.a.a.r0.d0
        public int d(long j) {
            if (g.this.j()) {
                return 0;
            }
            b();
            if (g.this.w && j > this.f9956c.f()) {
                return this.f9956c.a();
            }
            int a2 = this.f9956c.a(j, true, true);
            if (a2 == -1) {
                return 0;
            }
            return a2;
        }

        @Override // e.j.a.a.r0.d0
        public boolean isReady() {
            g gVar = g.this;
            return gVar.w || (!gVar.j() && this.f9956c.j());
        }
    }

    /* compiled from: ChunkSampleStream.java */
    /* loaded from: classes.dex */
    public interface b<T extends h> {
        void a(g<T> gVar);
    }

    public g(int i2, int[] iArr, Format[] formatArr, T t, e0.a<g<T>> aVar, d dVar, long j, v vVar, a0.a aVar2) {
        this.f9947b = i2;
        this.f9948c = iArr;
        this.f9949d = formatArr;
        this.f9951f = t;
        this.f9952g = aVar;
        this.f9953h = aVar2;
        this.f9954i = vVar;
        int i3 = 0;
        int length = iArr == null ? 0 : iArr.length;
        this.o = new c0[length];
        this.f9950e = new boolean[length];
        int i4 = length + 1;
        int[] iArr2 = new int[i4];
        c0[] c0VarArr = new c0[i4];
        this.n = new c0(dVar);
        iArr2[0] = i2;
        c0VarArr[0] = this.n;
        while (i3 < length) {
            c0 c0Var = new c0(dVar);
            this.o[i3] = c0Var;
            int i5 = i3 + 1;
            c0VarArr[i5] = c0Var;
            iArr2[i5] = iArr[i3];
            i3 = i5;
        }
        this.p = new c(iArr2, c0VarArr);
        this.s = j;
        this.t = j;
    }

    @Override // e.j.a.a.r0.e0
    public long f() {
        if (this.w) {
            return Long.MIN_VALUE;
        }
        if (j()) {
            return this.s;
        }
        long j = this.t;
        e.j.a.a.r0.i0.a i2 = i();
        if (!i2.h()) {
            if (this.l.size() > 1) {
                ArrayList<e.j.a.a.r0.i0.a> arrayList = this.l;
                i2 = arrayList.get(arrayList.size() - 2);
            } else {
                i2 = null;
            }
        }
        if (i2 != null) {
            j = Math.max(j, i2.f9928g);
        }
        return Math.max(j, this.n.f());
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void g() {
        this.n.l();
        for (c0 c0Var : this.o) {
            c0Var.l();
        }
        b<T> bVar = this.r;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public T h() {
        return this.f9951f;
    }

    public final e.j.a.a.r0.i0.a i() {
        ArrayList<e.j.a.a.r0.i0.a> arrayList = this.l;
        return arrayList.get(arrayList.size() - 1);
    }

    @Override // e.j.a.a.r0.d0
    public boolean isReady() {
        return this.w || (!j() && this.n.j());
    }

    public boolean j() {
        return this.s != -9223372036854775807L;
    }

    public final void k() {
        int a2 = a(this.n.g(), this.u - 1);
        while (true) {
            int i2 = this.u;
            if (i2 <= a2) {
                this.u = i2 + 1;
                d(i2);
            } else {
                return;
            }
        }
    }

    public void l() {
        a((b) null);
    }

    @Override // e.j.a.a.r0.e0
    public boolean b(long j) {
        long j2;
        List<e.j.a.a.r0.i0.a> list;
        boolean z = false;
        if (this.w || this.j.c()) {
            return false;
        }
        boolean j3 = j();
        if (j3) {
            list = Collections.emptyList();
            j2 = this.s;
        } else {
            list = this.m;
            j2 = i().f9928g;
        }
        this.f9951f.a(j, j2, list, this.k);
        f fVar = this.k;
        boolean z2 = fVar.f9946b;
        d dVar = fVar.f9945a;
        fVar.a();
        if (z2) {
            this.s = -9223372036854775807L;
            this.w = true;
            return true;
        } else if (dVar == null) {
            return false;
        } else {
            if (a(dVar)) {
                e.j.a.a.r0.i0.a aVar = (e.j.a.a.r0.i0.a) dVar;
                if (j3) {
                    if (aVar.f9927f == this.s) {
                        z = true;
                    }
                    this.v = z ? 0L : this.s;
                    this.s = -9223372036854775807L;
                }
                aVar.a(this.p);
                this.l.add(aVar);
            }
            this.f9953h.a(dVar.f9922a, dVar.f9923b, this.f9947b, dVar.f9924c, dVar.f9925d, dVar.f9926e, dVar.f9927f, dVar.f9928g, this.j.a(dVar, this, this.f9954i.a(dVar.f9923b)));
            return true;
        }
    }

    @Override // e.j.a.a.r0.e0
    public void c(long j) {
        int size;
        int a2;
        if (!this.j.c() && !j() && (size = this.l.size()) > (a2 = this.f9951f.a(j, this.m))) {
            while (true) {
                if (a2 >= size) {
                    a2 = size;
                    break;
                } else if (!c(a2)) {
                    break;
                } else {
                    a2++;
                }
            }
            if (a2 != size) {
                long j2 = i().f9928g;
                e.j.a.a.r0.i0.a b2 = b(a2);
                if (this.l.isEmpty()) {
                    this.s = this.t;
                }
                this.w = false;
                this.f9953h.a(this.f9947b, b2.f9927f, j2);
            }
        }
    }

    @Override // e.j.a.a.r0.d0
    public int d(long j) {
        int i2 = 0;
        if (j()) {
            return 0;
        }
        if (!this.w || j <= this.n.f()) {
            int a2 = this.n.a(j, true, true);
            if (a2 != -1) {
                i2 = a2;
            }
        } else {
            i2 = this.n.a();
        }
        k();
        return i2;
    }

    public void a(long j, boolean z) {
        if (!j()) {
            int d2 = this.n.d();
            this.n.b(j, z, true);
            int d3 = this.n.d();
            if (d3 > d2) {
                long e2 = this.n.e();
                int i2 = 0;
                while (true) {
                    c0[] c0VarArr = this.o;
                    if (i2 >= c0VarArr.length) {
                        break;
                    }
                    c0VarArr[i2].b(e2, z, this.f9950e[i2]);
                    i2++;
                }
            }
            a(d3);
        }
    }

    public final void d(int i2) {
        e.j.a.a.r0.i0.a aVar = this.l.get(i2);
        Format format = aVar.f9924c;
        if (!format.equals(this.q)) {
            this.f9953h.a(this.f9947b, format, aVar.f9925d, aVar.f9926e, aVar.f9927f);
        }
        this.q = format;
    }

    public final boolean c(int i2) {
        int g2;
        e.j.a.a.r0.i0.a aVar = this.l.get(i2);
        if (this.n.g() > aVar.a(0)) {
            return true;
        }
        int i3 = 0;
        do {
            c0[] c0VarArr = this.o;
            if (i3 >= c0VarArr.length) {
                return false;
            }
            g2 = c0VarArr[i3].g();
            i3++;
        } while (g2 <= aVar.a(i3));
        return true;
    }

    public g<T>.a a(long j, int i2) {
        for (int i3 = 0; i3 < this.o.length; i3++) {
            if (this.f9948c[i3] == i2) {
                e.j.a.a.w0.e.b(!this.f9950e[i3]);
                this.f9950e[i3] = true;
                this.o[i3].m();
                this.o[i3].a(j, true, true);
                return new a(this, this.o[i3], i3);
            }
        }
        throw new IllegalStateException();
    }

    public long a(long j, e.j.a.a.e0 e0Var) {
        return this.f9951f.a(j, e0Var);
    }

    public void a(long j) {
        boolean z;
        c0[] c0VarArr;
        this.t = j;
        if (j()) {
            this.s = j;
            return;
        }
        e.j.a.a.r0.i0.a aVar = null;
        int i2 = 0;
        while (true) {
            if (i2 >= this.l.size()) {
                break;
            }
            e.j.a.a.r0.i0.a aVar2 = this.l.get(i2);
            long j2 = aVar2.f9927f;
            if (j2 == j && aVar2.j == -9223372036854775807L) {
                aVar = aVar2;
                break;
            } else if (j2 > j) {
                break;
            } else {
                i2++;
            }
        }
        this.n.m();
        if (aVar != null) {
            z = this.n.d(aVar.a(0));
            this.v = 0L;
        } else {
            z = this.n.a(j, true, (j > b() ? 1 : (j == b() ? 0 : -1)) < 0) != -1;
            this.v = this.t;
        }
        if (z) {
            this.u = a(this.n.g(), 0);
            for (c0 c0Var : this.o) {
                c0Var.m();
                c0Var.a(j, true, false);
            }
            return;
        }
        this.s = j;
        this.w = false;
        this.l.clear();
        this.u = 0;
        if (this.j.c()) {
            this.j.b();
            return;
        }
        this.n.l();
        for (c0 c0Var2 : this.o) {
            c0Var2.l();
        }
    }

    @Override // e.j.a.a.r0.e0
    public long b() {
        if (j()) {
            return this.s;
        }
        if (this.w) {
            return Long.MIN_VALUE;
        }
        return i().f9928g;
    }

    public final e.j.a.a.r0.i0.a b(int i2) {
        e.j.a.a.r0.i0.a aVar = this.l.get(i2);
        ArrayList<e.j.a.a.r0.i0.a> arrayList = this.l;
        i0.a((List) arrayList, i2, arrayList.size());
        this.u = Math.max(this.u, this.l.size());
        int i3 = 0;
        this.n.a(aVar.a(0));
        while (true) {
            c0[] c0VarArr = this.o;
            if (i3 >= c0VarArr.length) {
                return aVar;
            }
            c0 c0Var = c0VarArr[i3];
            i3++;
            c0Var.a(aVar.a(i3));
        }
    }

    public void a(@Nullable b<T> bVar) {
        this.r = bVar;
        this.n.b();
        for (c0 c0Var : this.o) {
            c0Var.b();
        }
        this.j.a(this);
    }

    @Override // e.j.a.a.r0.d0
    public void a() throws IOException {
        this.j.a();
        if (!this.j.c()) {
            this.f9951f.a();
        }
    }

    @Override // e.j.a.a.r0.d0
    public int a(o oVar, e eVar, boolean z) {
        if (j()) {
            return -3;
        }
        k();
        return this.n.a(oVar, eVar, z, this.w, this.v);
    }

    public void a(d dVar, long j, long j2) {
        this.f9951f.a(dVar);
        this.f9953h.b(dVar.f9922a, dVar.f(), dVar.e(), dVar.f9923b, this.f9947b, dVar.f9924c, dVar.f9925d, dVar.f9926e, dVar.f9927f, dVar.f9928g, j, j2, dVar.c());
        this.f9952g.a(this);
    }

    public void a(d dVar, long j, long j2, boolean z) {
        this.f9953h.a(dVar.f9922a, dVar.f(), dVar.e(), dVar.f9923b, this.f9947b, dVar.f9924c, dVar.f9925d, dVar.f9926e, dVar.f9927f, dVar.f9928g, j, j2, dVar.c());
        if (!z) {
            this.n.l();
            for (c0 c0Var : this.o) {
                c0Var.l();
            }
            this.f9952g.a(this);
        }
    }

    public Loader.c a(d dVar, long j, long j2, IOException iOException, int i2) {
        long c2 = dVar.c();
        boolean a2 = a(dVar);
        int size = this.l.size() - 1;
        boolean z = c2 == 0 || !a2 || !c(size);
        Loader.c cVar = null;
        if (this.f9951f.a(dVar, z, iOException, z ? this.f9954i.b(dVar.f9923b, j2, iOException, i2) : -9223372036854775807L)) {
            if (z) {
                cVar = Loader.f2660e;
                if (a2) {
                    e.j.a.a.w0.e.b(b(size) == dVar);
                    if (this.l.isEmpty()) {
                        this.s = this.t;
                    }
                }
            } else {
                e.j.a.a.w0.o.d("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            }
        }
        if (cVar == null) {
            long a3 = this.f9954i.a(dVar.f9923b, j2, iOException, i2);
            cVar = a3 != -9223372036854775807L ? Loader.a(false, a3) : Loader.f2661f;
        }
        boolean z2 = !cVar.a();
        this.f9953h.a(dVar.f9922a, dVar.f(), dVar.e(), dVar.f9923b, this.f9947b, dVar.f9924c, dVar.f9925d, dVar.f9926e, dVar.f9927f, dVar.f9928g, j, j2, c2, iOException, z2);
        if (z2) {
            this.f9952g.a(this);
        }
        return cVar;
    }

    public final boolean a(d dVar) {
        return dVar instanceof e.j.a.a.r0.i0.a;
    }

    public final void a(int i2) {
        int min = Math.min(a(i2, 0), this.u);
        if (min > 0) {
            i0.a((List) this.l, 0, min);
            this.u -= min;
        }
    }

    public final int a(int i2, int i3) {
        do {
            i3++;
            if (i3 >= this.l.size()) {
                return this.l.size() - 1;
            }
        } while (this.l.get(i3).a(0) <= i2);
        return i3 - 1;
    }
}
