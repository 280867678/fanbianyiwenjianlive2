package e.j.a.a.m0.v;

import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.k;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.p;
import e.j.a.a.m0.q;
import e.j.a.a.m0.v.c;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.s;
import e.j.a.a.w0.v;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* compiled from: Mp4Extractor.java */
/* loaded from: classes.dex */
public final class i implements g, o {
    public static final int t = i0.b("qt  ");

    /* renamed from: a  reason: collision with root package name */
    public final int f9428a;

    /* renamed from: b  reason: collision with root package name */
    public final v f9429b;

    /* renamed from: c  reason: collision with root package name */
    public final v f9430c;

    /* renamed from: d  reason: collision with root package name */
    public final v f9431d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayDeque<c.a> f9432e;

    /* renamed from: f  reason: collision with root package name */
    public int f9433f;

    /* renamed from: g  reason: collision with root package name */
    public int f9434g;

    /* renamed from: h  reason: collision with root package name */
    public long f9435h;

    /* renamed from: i  reason: collision with root package name */
    public int f9436i;
    public v j;
    public int k;
    public int l;
    public int m;
    public e.j.a.a.m0.i n;
    public a[] o;
    public long[][] p;
    public int q;
    public long r;
    public boolean s;

    /* compiled from: Mp4Extractor.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final l f9437a;

        /* renamed from: b  reason: collision with root package name */
        public final o f9438b;

        /* renamed from: c  reason: collision with root package name */
        public final q f9439c;

        /* renamed from: d  reason: collision with root package name */
        public int f9440d;

        public a(l lVar, o oVar, q qVar) {
            this.f9437a = lVar;
            this.f9438b = oVar;
            this.f9439c = qVar;
        }
    }

    static {
        b bVar = b.f9347a;
    }

    public i() {
        this(0);
    }

    public static /* synthetic */ g[] e() {
        return new g[]{new i()};
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        return k.b(hVar);
    }

    @Override // e.j.a.a.m0.o
    public o.a b(long j) {
        long j2;
        long j3;
        long j4;
        int b2;
        a[] aVarArr = this.o;
        if (aVarArr.length == 0) {
            return new o.a(p.f9244c);
        }
        int i2 = this.q;
        if (i2 != -1) {
            o oVar = aVarArr[i2].f9438b;
            int a2 = a(oVar, j);
            if (a2 == -1) {
                return new o.a(p.f9244c);
            }
            long j5 = oVar.f9471f[a2];
            j2 = oVar.f9468c[a2];
            if (j5 >= j || a2 >= oVar.f9467b - 1 || (b2 = oVar.b(j)) == -1 || b2 == a2) {
                j3 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = oVar.f9471f[b2];
                j3 = oVar.f9468c[b2];
            }
            j = j5;
        } else {
            j2 = RecyclerView.FOREVER_NS;
            j3 = -1;
            j4 = -9223372036854775807L;
        }
        int i3 = 0;
        while (true) {
            a[] aVarArr2 = this.o;
            if (i3 >= aVarArr2.length) {
                break;
            }
            if (i3 != this.q) {
                o oVar2 = aVarArr2[i3].f9438b;
                long a3 = a(oVar2, j, j2);
                if (j4 != -9223372036854775807L) {
                    j3 = a(oVar2, j4, j3);
                }
                j2 = a3;
            }
            i3++;
        }
        p pVar = new p(j, j2);
        if (j4 == -9223372036854775807L) {
            return new o.a(pVar);
        }
        return new o.a(pVar, new p(j4, j3));
    }

    @Override // e.j.a.a.m0.o
    public boolean b() {
        return true;
    }

    @Override // e.j.a.a.m0.o
    public long c() {
        return this.r;
    }

    public final void d() {
        this.f9433f = 0;
        this.f9436i = 0;
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public i(int i2) {
        this.f9428a = i2;
        this.f9431d = new v(16);
        this.f9432e = new ArrayDeque<>();
        this.f9429b = new v(s.f10886a);
        this.f9430c = new v(4);
        this.k = -1;
    }

    @Override // e.j.a.a.m0.g
    public void a(e.j.a.a.m0.i iVar) {
        this.n = iVar;
    }

    public final int c(h hVar, n nVar) throws IOException, InterruptedException {
        long position = hVar.getPosition();
        if (this.k == -1) {
            this.k = c(position);
            if (this.k == -1) {
                return -1;
            }
        }
        a aVar = this.o[this.k];
        q qVar = aVar.f9439c;
        int i2 = aVar.f9440d;
        o oVar = aVar.f9438b;
        long j = oVar.f9468c[i2];
        int i3 = oVar.f9469d[i2];
        long j2 = (j - position) + this.l;
        if (j2 < 0 || j2 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            nVar.f9239a = j;
            return 1;
        }
        if (aVar.f9437a.f9449g == 1) {
            j2 += 8;
            i3 -= 8;
        }
        hVar.c((int) j2);
        int i4 = aVar.f9437a.j;
        if (i4 == 0) {
            while (true) {
                int i5 = this.l;
                if (i5 >= i3) {
                    break;
                }
                int a2 = qVar.a(hVar, i3 - i5, false);
                this.l += a2;
                this.m -= a2;
            }
        } else {
            byte[] bArr = this.f9430c.f10906a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i6 = 4 - i4;
            while (this.l < i3) {
                int i7 = this.m;
                if (i7 == 0) {
                    hVar.readFully(this.f9430c.f10906a, i6, i4);
                    this.f9430c.e(0);
                    this.m = this.f9430c.y();
                    this.f9429b.e(0);
                    qVar.a(this.f9429b, 4);
                    this.l += 4;
                    i3 += i6;
                } else {
                    int a3 = qVar.a(hVar, i7, false);
                    this.l += a3;
                    this.m -= a3;
                }
            }
        }
        o oVar2 = aVar.f9438b;
        qVar.a(oVar2.f9471f[i2], oVar2.f9472g[i2], i3, 0, null);
        aVar.f9440d++;
        this.k = -1;
        this.l = 0;
        this.m = 0;
        return 0;
    }

    public final void e(long j) {
        a[] aVarArr;
        for (a aVar : this.o) {
            o oVar = aVar.f9438b;
            int a2 = oVar.a(j);
            if (a2 == -1) {
                a2 = oVar.b(j);
            }
            aVar.f9440d = a2;
        }
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        this.f9432e.clear();
        this.f9436i = 0;
        this.k = -1;
        this.l = 0;
        this.m = 0;
        if (j == 0) {
            d();
        } else if (this.o != null) {
            e(j2);
        }
    }

    public final void d(long j) throws ParserException {
        while (!this.f9432e.isEmpty() && this.f9432e.peek().V0 == j) {
            c.a pop = this.f9432e.pop();
            if (pop.f9356a == c.C) {
                a(pop);
                this.f9432e.clear();
                this.f9433f = 2;
            } else if (!this.f9432e.isEmpty()) {
                this.f9432e.peek().a(pop);
            }
        }
        if (this.f9433f != 2) {
            d();
        }
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        while (true) {
            int i2 = this.f9433f;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        return c(hVar, nVar);
                    }
                    throw new IllegalStateException();
                } else if (b(hVar, nVar)) {
                    return 1;
                }
            } else if (!b(hVar)) {
                return -1;
            }
        }
    }

    public final void a(c.a aVar) throws ParserException {
        Metadata metadata;
        ArrayList arrayList = new ArrayList();
        k kVar = new k();
        c.b e2 = aVar.e(c.A0);
        if (e2 != null) {
            metadata = d.a(e2, this.s);
            if (metadata != null) {
                kVar.a(metadata);
            }
        } else {
            metadata = null;
        }
        int i2 = 1;
        int i3 = 0;
        ArrayList<o> a2 = a(aVar, kVar, (this.f9428a & 1) != 0);
        int size = a2.size();
        int i4 = -1;
        long j = -9223372036854775807L;
        while (i3 < size) {
            o oVar = a2.get(i3);
            l lVar = oVar.f9466a;
            a aVar2 = new a(lVar, oVar, this.n.a(i3, lVar.f9444b));
            Format a3 = lVar.f9448f.a(oVar.f9470e + 30);
            if (lVar.f9444b == i2) {
                if (kVar.a()) {
                    a3 = a3.a(kVar.f9227a, kVar.f9228b);
                }
                if (metadata != null) {
                    a3 = a3.a(metadata);
                }
            }
            aVar2.f9439c.a(a3);
            long j2 = lVar.f9447e;
            if (j2 == -9223372036854775807L) {
                j2 = oVar.f9473h;
            }
            j = Math.max(j, j2);
            if (lVar.f9444b == 2 && i4 == -1) {
                i4 = arrayList.size();
            }
            arrayList.add(aVar2);
            i3++;
            i2 = 1;
        }
        this.q = i4;
        this.r = j;
        this.o = (a[]) arrayList.toArray(new a[arrayList.size()]);
        this.p = a(this.o);
        this.n.a();
        this.n.a(this);
    }

    public final boolean b(h hVar) throws IOException, InterruptedException {
        if (this.f9436i == 0) {
            if (!hVar.a(this.f9431d.f10906a, 0, 8, true)) {
                return false;
            }
            this.f9436i = 8;
            this.f9431d.e(0);
            this.f9435h = this.f9431d.w();
            this.f9434g = this.f9431d.i();
        }
        long j = this.f9435h;
        if (j == 1) {
            hVar.readFully(this.f9431d.f10906a, 8, 8);
            this.f9436i += 8;
            this.f9435h = this.f9431d.z();
        } else if (j == 0) {
            long a2 = hVar.a();
            if (a2 == -1 && !this.f9432e.isEmpty()) {
                a2 = this.f9432e.peek().V0;
            }
            if (a2 != -1) {
                this.f9435h = (a2 - hVar.getPosition()) + this.f9436i;
            }
        }
        if (this.f9435h >= this.f9436i) {
            if (a(this.f9434g)) {
                long position = (hVar.getPosition() + this.f9435h) - this.f9436i;
                this.f9432e.push(new c.a(this.f9434g, position));
                if (this.f9435h == this.f9436i) {
                    d(position);
                } else {
                    d();
                }
            } else if (b(this.f9434g)) {
                e.b(this.f9436i == 8);
                e.b(this.f9435h <= 2147483647L);
                this.j = new v((int) this.f9435h);
                System.arraycopy(this.f9431d.f10906a, 0, this.j.f10906a, 0, 8);
                this.f9433f = 1;
            } else {
                this.j = null;
                this.f9433f = 1;
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    public final int c(long j) {
        int i2 = 0;
        long j2 = RecyclerView.FOREVER_NS;
        boolean z = true;
        long j3 = RecyclerView.FOREVER_NS;
        int i3 = -1;
        int i4 = -1;
        boolean z2 = true;
        long j4 = RecyclerView.FOREVER_NS;
        while (true) {
            a[] aVarArr = this.o;
            if (i2 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i2];
            int i5 = aVar.f9440d;
            o oVar = aVar.f9438b;
            if (i5 != oVar.f9467b) {
                long j5 = oVar.f9468c[i5];
                long j6 = this.p[i2][i5];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    i4 = i2;
                    j4 = j7;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z = z3;
                    i3 = i2;
                    j2 = j6;
                }
            }
            i2++;
        }
        return (j2 == RecyclerView.FOREVER_NS || !z || j3 < j2 + 10485760) ? i4 : i3;
    }

    public final ArrayList<o> a(c.a aVar, k kVar, boolean z) throws ParserException {
        l a2;
        ArrayList<o> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < aVar.X0.size(); i2++) {
            c.a aVar2 = aVar.X0.get(i2);
            if (aVar2.f9356a == c.E && (a2 = d.a(aVar2, aVar.e(c.D), -9223372036854775807L, (DrmInitData) null, z, this.s)) != null) {
                o a3 = d.a(a2, aVar2.d(c.F).d(c.G).d(c.H), kVar);
                if (a3.f9467b != 0) {
                    arrayList.add(a3);
                }
            }
        }
        return arrayList;
    }

    public final boolean b(h hVar, n nVar) throws IOException, InterruptedException {
        boolean z;
        long j = this.f9435h - this.f9436i;
        long position = hVar.getPosition() + j;
        v vVar = this.j;
        if (vVar != null) {
            hVar.readFully(vVar.f10906a, this.f9436i, (int) j);
            if (this.f9434g == c.f9348b) {
                this.s = a(this.j);
            } else if (!this.f9432e.isEmpty()) {
                this.f9432e.peek().a(new c.b(this.f9434g, this.j));
            }
        } else if (j < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            hVar.c((int) j);
        } else {
            nVar.f9239a = hVar.getPosition() + j;
            z = true;
            d(position);
            return !z && this.f9433f != 2;
        }
        z = false;
        d(position);
        if (!z) {
        }
    }

    public static long[][] a(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i2 = 0; i2 < aVarArr.length; i2++) {
            jArr[i2] = new long[aVarArr[i2].f9438b.f9467b];
            jArr2[i2] = aVarArr[i2].f9438b.f9471f[0];
        }
        long j = 0;
        int i3 = 0;
        while (i3 < aVarArr.length) {
            long j2 = RecyclerView.FOREVER_NS;
            int i4 = -1;
            for (int i5 = 0; i5 < aVarArr.length; i5++) {
                if (!zArr[i5] && jArr2[i5] <= j2) {
                    j2 = jArr2[i5];
                    i4 = i5;
                }
            }
            int i6 = iArr[i4];
            jArr[i4][i6] = j;
            j += aVarArr[i4].f9438b.f9469d[i6];
            int i7 = i6 + 1;
            iArr[i4] = i7;
            if (i7 < jArr[i4].length) {
                jArr2[i4] = aVarArr[i4].f9438b.f9471f[i7];
            } else {
                zArr[i4] = true;
                i3++;
            }
        }
        return jArr;
    }

    public static boolean b(int i2) {
        return i2 == c.S || i2 == c.D || i2 == c.T || i2 == c.U || i2 == c.m0 || i2 == c.n0 || i2 == c.o0 || i2 == c.R || i2 == c.p0 || i2 == c.q0 || i2 == c.r0 || i2 == c.s0 || i2 == c.t0 || i2 == c.P || i2 == c.f9348b || i2 == c.A0;
    }

    public static long a(o oVar, long j, long j2) {
        int a2 = a(oVar, j);
        return a2 == -1 ? j2 : Math.min(oVar.f9468c[a2], j2);
    }

    public static int a(o oVar, long j) {
        int a2 = oVar.a(j);
        return a2 == -1 ? oVar.b(j) : a2;
    }

    public static boolean a(v vVar) {
        vVar.e(8);
        if (vVar.i() == t) {
            return true;
        }
        vVar.f(4);
        while (vVar.a() > 0) {
            if (vVar.i() == t) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(int i2) {
        return i2 == c.C || i2 == c.E || i2 == c.F || i2 == c.G || i2 == c.H || i2 == c.Q;
    }
}
