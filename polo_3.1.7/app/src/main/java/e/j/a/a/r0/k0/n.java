package e.j.a.a.r0.k0;

import android.os.Handler;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.upstream.Loader;
import e.j.a.a.m0.i;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.c0;
import e.j.a.a.r0.d0;
import e.j.a.a.r0.e0;
import e.j.a.a.r0.i0.d;
import e.j.a.a.r0.k0.f;
import e.j.a.a.r0.k0.q.d;
import e.j.a.a.v0.v;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: HlsSampleStreamWrapper.java */
/* loaded from: classes.dex */
public final class n implements Loader.b<d>, Loader.f, e0, i, c0.b {
    public int A;
    public Format B;
    public Format C;
    public boolean D;
    public TrackGroupArray E;
    public TrackGroupArray F;
    public int[] G;
    public int H;
    public boolean I;
    public long L;
    public long M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public int S;

    /* renamed from: b  reason: collision with root package name */
    public final int f10175b;

    /* renamed from: c  reason: collision with root package name */
    public final a f10176c;

    /* renamed from: d  reason: collision with root package name */
    public final f f10177d;

    /* renamed from: e  reason: collision with root package name */
    public final e.j.a.a.v0.d f10178e;

    /* renamed from: f  reason: collision with root package name */
    public final Format f10179f;

    /* renamed from: g  reason: collision with root package name */
    public final v f10180g;

    /* renamed from: i  reason: collision with root package name */
    public final a0.a f10182i;
    public boolean s;
    public boolean u;
    public int w;
    public int x;
    public boolean y;
    public boolean z;

    /* renamed from: h  reason: collision with root package name */
    public final Loader f10181h = new Loader("Loader:HlsSampleStreamWrapper");
    public final f.b j = new f.b();
    public int[] r = new int[0];
    public int t = -1;
    public int v = -1;
    public c0[] q = new c0[0];
    public boolean[] K = new boolean[0];
    public boolean[] J = new boolean[0];
    public final ArrayList<j> k = new ArrayList<>();
    public final List<j> l = Collections.unmodifiableList(this.k);
    public final ArrayList<m> p = new ArrayList<>();
    public final Runnable m = new Runnable() { // from class: e.j.a.a.r0.k0.b
        @Override // java.lang.Runnable
        public final void run() {
            n.this.m();
        }
    };
    public final Runnable n = new Runnable() { // from class: e.j.a.a.r0.k0.a
        @Override // java.lang.Runnable
        public final void run() {
            n.this.o();
        }
    };
    public final Handler o = new Handler();

    /* compiled from: HlsSampleStreamWrapper.java */
    /* loaded from: classes.dex */
    public interface a extends e0.a<n> {
        void a(d.a aVar);

        void onPrepared();
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* loaded from: classes.dex */
    public static final class b extends c0 {
        public b(e.j.a.a.v0.d dVar) {
            super(dVar);
        }

        @Override // e.j.a.a.r0.c0, e.j.a.a.m0.q
        public void a(Format format) {
            super.a(format.a(a(format.f2377f)));
        }

        @Nullable
        public final Metadata a(@Nullable Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int n = metadata.n();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= n) {
                    i3 = -1;
                    break;
                }
                Metadata.Entry a2 = metadata.a(i3);
                if ((a2 instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) a2).f2474c)) {
                    break;
                }
                i3++;
            }
            if (i3 == -1) {
                return metadata;
            }
            if (n == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[n - 1];
            while (i2 < n) {
                if (i2 != i3) {
                    entryArr[i2 < i3 ? i2 : i2 - 1] = metadata.a(i2);
                }
                i2++;
            }
            return new Metadata(entryArr);
        }
    }

    public n(int i2, a aVar, f fVar, e.j.a.a.v0.d dVar, long j, Format format, v vVar, a0.a aVar2) {
        this.f10175b = i2;
        this.f10176c = aVar;
        this.f10177d = fVar;
        this.f10178e = dVar;
        this.f10179f = format;
        this.f10180g = vVar;
        this.f10182i = aVar2;
        this.L = j;
        this.M = j;
    }

    public static int d(int i2) {
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 1;
        }
        return 3;
    }

    @Override // e.j.a.a.m0.i
    public void a(o oVar) {
    }

    public boolean b(long j, boolean z) {
        this.L = j;
        if (k()) {
            this.M = j;
            return true;
        } else if (this.y && !z && d(j)) {
            return false;
        } else {
            this.M = j;
            this.P = false;
            this.k.clear();
            if (this.f10181h.c()) {
                this.f10181h.b();
            } else {
                q();
            }
            return true;
        }
    }

    public void c() throws IOException {
        n();
    }

    @Override // e.j.a.a.r0.e0
    public void c(long j) {
    }

    public final boolean d(long j) {
        int length = this.q.length;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= length) {
                return true;
            }
            c0 c0Var = this.q[i2];
            c0Var.m();
            if (c0Var.a(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.K[i2] && this.I)) {
                i2++;
            }
        }
        return false;
    }

    public TrackGroupArray e() {
        return this.E;
    }

    @Override // e.j.a.a.r0.e0
    public long f() {
        ArrayList<j> arrayList;
        if (this.P) {
            return Long.MIN_VALUE;
        }
        if (k()) {
            return this.M;
        }
        long j = this.L;
        j j2 = j();
        if (!j2.h()) {
            j2 = this.k.size() > 1 ? this.k.get(arrayList.size() - 2) : null;
        }
        if (j2 != null) {
            j = Math.max(j, j2.f9928g);
        }
        if (this.y) {
            for (c0 c0Var : this.q) {
                j = Math.max(j, c0Var.f());
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void g() {
        q();
    }

    public final void h() {
        int length = this.q.length;
        boolean z = false;
        int i2 = 0;
        int i3 = 6;
        int i4 = -1;
        while (true) {
            int i5 = 2;
            if (i2 >= length) {
                break;
            }
            String str = this.q[i2].h().f2379h;
            if (!r.l(str)) {
                if (r.j(str)) {
                    i5 = 1;
                } else {
                    i5 = r.k(str) ? 3 : 6;
                }
            }
            if (d(i5) > d(i3)) {
                i4 = i2;
                i3 = i5;
            } else if (i5 == i3 && i4 != -1) {
                i4 = -1;
            }
            i2++;
        }
        TrackGroup b2 = this.f10177d.b();
        int i6 = b2.f2518b;
        this.H = -1;
        this.G = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            this.G[i7] = i7;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i8 = 0; i8 < length; i8++) {
            Format h2 = this.q[i8].h();
            if (i8 == i4) {
                Format[] formatArr = new Format[i6];
                if (i6 == 1) {
                    formatArr[0] = h2.a(b2.a(0));
                } else {
                    for (int i9 = 0; i9 < i6; i9++) {
                        formatArr[i9] = a(b2.a(i9), h2, true);
                    }
                }
                trackGroupArr[i8] = new TrackGroup(formatArr);
                this.H = i8;
            } else {
                trackGroupArr[i8] = new TrackGroup(a((i3 != 2 || !r.j(h2.f2379h)) ? null : this.f10179f, h2, false));
            }
        }
        this.E = new TrackGroupArray(trackGroupArr);
        if (this.F == null) {
            z = true;
        }
        e.b(z);
        this.F = TrackGroupArray.f2521e;
    }

    public void i() {
        if (!this.z) {
            b(this.L);
        }
    }

    public final j j() {
        ArrayList<j> arrayList = this.k;
        return arrayList.get(arrayList.size() - 1);
    }

    public final boolean k() {
        return this.M != -9223372036854775807L;
    }

    public final void l() {
        int i2 = this.E.f2522b;
        this.G = new int[i2];
        Arrays.fill(this.G, -1);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = 0;
            while (true) {
                c0[] c0VarArr = this.q;
                if (i4 >= c0VarArr.length) {
                    break;
                } else if (a(c0VarArr[i4].h(), this.E.a(i3).a(0))) {
                    this.G[i3] = i4;
                    break;
                } else {
                    i4++;
                }
            }
        }
        Iterator<m> it = this.p.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public final void m() {
        if (!this.D && this.G == null && this.y) {
            for (c0 c0Var : this.q) {
                if (c0Var.h() == null) {
                    return;
                }
            }
            if (this.E != null) {
                l();
                return;
            }
            h();
            this.z = true;
            this.f10176c.onPrepared();
        }
    }

    public void n() throws IOException {
        this.f10181h.a();
        this.f10177d.d();
    }

    public final void o() {
        this.y = true;
        m();
    }

    public void p() {
        if (this.z) {
            for (c0 c0Var : this.q) {
                c0Var.b();
            }
        }
        this.f10181h.a(this);
        this.o.removeCallbacksAndMessages(null);
        this.D = true;
        this.p.clear();
    }

    public final void q() {
        for (c0 c0Var : this.q) {
            c0Var.a(this.N);
        }
        this.N = false;
    }

    public void c(int i2) {
        int i3 = this.G[i2];
        e.b(this.J[i3]);
        this.J[i3] = false;
    }

    public void e(long j) {
        this.R = j;
        for (c0 c0Var : this.q) {
            c0Var.c(j);
        }
    }

    public void a(TrackGroupArray trackGroupArray, int i2, TrackGroupArray trackGroupArray2) {
        this.z = true;
        this.E = trackGroupArray;
        this.F = trackGroupArray2;
        this.H = i2;
        this.f10176c.onPrepared();
    }

    public int a(int i2) {
        int i3 = this.G[i2];
        if (i3 == -1) {
            return this.F.a(this.E.a(i2)) == -1 ? -2 : -3;
        }
        boolean[] zArr = this.J;
        if (zArr[i3]) {
            return -2;
        }
        zArr[i3] = true;
        return i3;
    }

    public boolean b(int i2) {
        return this.P || (!k() && this.q[i2].j());
    }

    @Override // e.j.a.a.r0.e0
    public long b() {
        if (k()) {
            return this.M;
        }
        if (this.P) {
            return Long.MIN_VALUE;
        }
        return j().f9928g;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(e.j.a.a.t0.f[] r20, boolean[] r21, e.j.a.a.r0.d0[] r22, boolean[] r23, long r24, boolean r26) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.k0.n.a(e.j.a.a.t0.f[], boolean[], e.j.a.a.r0.d0[], boolean[], long, boolean):boolean");
    }

    @Override // e.j.a.a.r0.e0
    public boolean b(long j) {
        List<j> list;
        long max;
        if (this.P || this.f10181h.c()) {
            return false;
        }
        if (k()) {
            list = Collections.emptyList();
            max = this.M;
        } else {
            list = this.l;
            j j2 = j();
            max = j2.h() ? j2.f9928g : Math.max(this.L, j2.f9927f);
        }
        this.f10177d.a(j, max, list, this.j);
        f.b bVar = this.j;
        boolean z = bVar.f10149b;
        e.j.a.a.r0.i0.d dVar = bVar.f10148a;
        d.a aVar = bVar.f10150c;
        bVar.a();
        if (z) {
            this.M = -9223372036854775807L;
            this.P = true;
            return true;
        } else if (dVar == null) {
            if (aVar != null) {
                this.f10176c.a(aVar);
            }
            return false;
        } else {
            if (a(dVar)) {
                this.M = -9223372036854775807L;
                j jVar = (j) dVar;
                jVar.a(this);
                this.k.add(jVar);
                this.B = jVar.f9924c;
            }
            this.f10182i.a(dVar.f9922a, dVar.f9923b, this.f10175b, dVar.f9924c, dVar.f9925d, dVar.f9926e, dVar.f9927f, dVar.f9928g, this.f10181h.a(dVar, this, this.f10180g.a(dVar.f9923b)));
            return true;
        }
    }

    public static e.j.a.a.m0.f b(int i2, int i3) {
        e.j.a.a.w0.o.d("HlsSampleStreamWrapper", "Unmapped track with id " + i2 + " of type " + i3);
        return new e.j.a.a.m0.f();
    }

    public void a(long j, boolean z) {
        if (this.y && !k()) {
            int length = this.q.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.q[i2].b(j, z, this.J[i2]);
            }
        }
    }

    public void a(boolean z) {
        this.f10177d.a(z);
    }

    public boolean a(d.a aVar, long j) {
        return this.f10177d.a(aVar, j);
    }

    public int a(int i2, e.j.a.a.o oVar, e.j.a.a.j0.e eVar, boolean z) {
        if (k()) {
            return -3;
        }
        int i3 = 0;
        if (!this.k.isEmpty()) {
            int i4 = 0;
            while (i4 < this.k.size() - 1 && a(this.k.get(i4))) {
                i4++;
            }
            i0.a((List) this.k, 0, i4);
            j jVar = this.k.get(0);
            Format format = jVar.f9924c;
            if (!format.equals(this.C)) {
                this.f10182i.a(this.f10175b, format, jVar.f9925d, jVar.f9926e, jVar.f9927f);
            }
            this.C = format;
        }
        int a2 = this.q[i2].a(oVar, eVar, z, this.P, this.L);
        if (a2 == -5 && i2 == this.x) {
            int k = this.q[i2].k();
            while (i3 < this.k.size() && this.k.get(i3).j != k) {
                i3++;
            }
            oVar.f9797a = oVar.f9797a.a(i3 < this.k.size() ? this.k.get(i3).f9924c : this.B);
        }
        return a2;
    }

    public int a(int i2, long j) {
        if (k()) {
            return 0;
        }
        c0 c0Var = this.q[i2];
        if (this.P && j > c0Var.f()) {
            return c0Var.a();
        }
        int a2 = c0Var.a(j, true, true);
        if (a2 == -1) {
            return 0;
        }
        return a2;
    }

    public void a(e.j.a.a.r0.i0.d dVar, long j, long j2) {
        this.f10177d.a(dVar);
        this.f10182i.b(dVar.f9922a, dVar.f(), dVar.e(), dVar.f9923b, this.f10175b, dVar.f9924c, dVar.f9925d, dVar.f9926e, dVar.f9927f, dVar.f9928g, j, j2, dVar.c());
        if (!this.z) {
            b(this.L);
        } else {
            this.f10176c.a((a) this);
        }
    }

    public void a(e.j.a.a.r0.i0.d dVar, long j, long j2, boolean z) {
        this.f10182i.a(dVar.f9922a, dVar.f(), dVar.e(), dVar.f9923b, this.f10175b, dVar.f9924c, dVar.f9925d, dVar.f9926e, dVar.f9927f, dVar.f9928g, j, j2, dVar.c());
        if (!z) {
            q();
            if (this.A > 0) {
                this.f10176c.a((a) this);
            }
        }
    }

    public Loader.c a(e.j.a.a.r0.i0.d dVar, long j, long j2, IOException iOException, int i2) {
        Loader.c a2;
        long c2 = dVar.c();
        boolean a3 = a(dVar);
        long b2 = this.f10180g.b(dVar.f9923b, j2, iOException, i2);
        boolean z = false;
        boolean a4 = b2 != -9223372036854775807L ? this.f10177d.a(dVar, b2) : false;
        if (a4) {
            if (a3 && c2 == 0) {
                ArrayList<j> arrayList = this.k;
                if (arrayList.remove(arrayList.size() - 1) == dVar) {
                    z = true;
                }
                e.b(z);
                if (this.k.isEmpty()) {
                    this.M = this.L;
                }
            }
            a2 = Loader.f2660e;
        } else {
            long a5 = this.f10180g.a(dVar.f9923b, j2, iOException, i2);
            a2 = a5 != -9223372036854775807L ? Loader.a(false, a5) : Loader.f2661f;
        }
        this.f10182i.a(dVar.f9922a, dVar.f(), dVar.e(), dVar.f9923b, this.f10175b, dVar.f9924c, dVar.f9925d, dVar.f9926e, dVar.f9927f, dVar.f9928g, j, j2, c2, iOException, !a2.a());
        if (a4) {
            if (!this.z) {
                b(this.L);
            } else {
                this.f10176c.a((a) this);
            }
        }
        return a2;
    }

    public void a(int i2, boolean z, boolean z2) {
        if (!z2) {
            this.s = false;
            this.u = false;
        }
        this.S = i2;
        for (c0 c0Var : this.q) {
            c0Var.e(i2);
        }
        if (z) {
            for (c0 c0Var2 : this.q) {
                c0Var2.n();
            }
        }
    }

    @Override // e.j.a.a.m0.i
    public q a(int i2, int i3) {
        c0[] c0VarArr = this.q;
        int length = c0VarArr.length;
        boolean z = false;
        if (i3 == 1) {
            int i4 = this.t;
            if (i4 != -1) {
                if (this.s) {
                    return this.r[i4] == i2 ? c0VarArr[i4] : b(i2, i3);
                }
                this.s = true;
                this.r[i4] = i2;
                return c0VarArr[i4];
            } else if (this.Q) {
                return b(i2, i3);
            }
        } else if (i3 == 2) {
            int i5 = this.v;
            if (i5 != -1) {
                if (this.u) {
                    return this.r[i5] == i2 ? c0VarArr[i5] : b(i2, i3);
                }
                this.u = true;
                this.r[i5] = i2;
                return c0VarArr[i5];
            } else if (this.Q) {
                return b(i2, i3);
            }
        } else {
            for (int i6 = 0; i6 < length; i6++) {
                if (this.r[i6] == i2) {
                    return this.q[i6];
                }
            }
            if (this.Q) {
                return b(i2, i3);
            }
        }
        b bVar = new b(this.f10178e);
        bVar.c(this.R);
        bVar.e(this.S);
        bVar.a(this);
        int i7 = length + 1;
        this.r = Arrays.copyOf(this.r, i7);
        this.r[length] = i2;
        this.q = (c0[]) Arrays.copyOf(this.q, i7);
        this.q[length] = bVar;
        this.K = Arrays.copyOf(this.K, i7);
        boolean[] zArr = this.K;
        if (i3 == 1 || i3 == 2) {
            z = true;
        }
        zArr[length] = z;
        this.I |= this.K[length];
        if (i3 == 1) {
            this.s = true;
            this.t = length;
        } else if (i3 == 2) {
            this.u = true;
            this.v = length;
        }
        if (d(i3) > d(this.w)) {
            this.x = length;
            this.w = i3;
        }
        this.J = Arrays.copyOf(this.J, i7);
        return bVar;
    }

    @Override // e.j.a.a.m0.i
    public void a() {
        this.Q = true;
        this.o.post(this.n);
    }

    @Override // e.j.a.a.r0.c0.b
    public void a(Format format) {
        this.o.post(this.m);
    }

    public final void a(d0[] d0VarArr) {
        this.p.clear();
        for (d0 d0Var : d0VarArr) {
            if (d0Var != null) {
                this.p.add((m) d0Var);
            }
        }
    }

    public final boolean a(j jVar) {
        int i2 = jVar.j;
        int length = this.q.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.J[i3] && this.q[i3].k() == i2) {
                return false;
            }
        }
        return true;
    }

    public static Format a(Format format, Format format2, boolean z) {
        if (format == null) {
            return format2;
        }
        int i2 = z ? format.f2375d : -1;
        String a2 = i0.a(format.f2376e, r.f(format2.f2379h));
        String d2 = r.d(a2);
        if (d2 == null) {
            d2 = format2.f2379h;
        }
        return format2.a(format.f2373b, format.f2374c, d2, a2, i2, format.m, format.n, format.z, format.A);
    }

    public static boolean a(e.j.a.a.r0.i0.d dVar) {
        return dVar instanceof j;
    }

    public static boolean a(Format format, Format format2) {
        String str = format.f2379h;
        String str2 = format2.f2379h;
        int f2 = r.f(str);
        if (f2 != 3) {
            return f2 == r.f(str2);
        }
        if (!i0.a((Object) str, (Object) str2)) {
            return false;
        }
        return (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || format.B == format2.B;
    }
}
