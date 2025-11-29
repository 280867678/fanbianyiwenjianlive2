package e.j.a.a.m0.y;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import e.j.a.a.m0.a;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.e;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import io.agora.rtc.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: TsExtractor.java */
/* loaded from: classes.dex */
public final class d0 implements g {
    public static final long s = i0.b("AC-3");
    public static final long t = i0.b("EAC3");
    public static final long u = i0.b("HEVC");

    /* renamed from: a  reason: collision with root package name */
    public final int f9560a;

    /* renamed from: b  reason: collision with root package name */
    public final List<f0> f9561b;

    /* renamed from: c  reason: collision with root package name */
    public final v f9562c;

    /* renamed from: d  reason: collision with root package name */
    public final SparseIntArray f9563d;

    /* renamed from: e  reason: collision with root package name */
    public final e0.c f9564e;

    /* renamed from: f  reason: collision with root package name */
    public final SparseArray<e0> f9565f;

    /* renamed from: g  reason: collision with root package name */
    public final SparseBooleanArray f9566g;

    /* renamed from: h  reason: collision with root package name */
    public final SparseBooleanArray f9567h;

    /* renamed from: i  reason: collision with root package name */
    public final c0 f9568i;
    public b0 j;
    public i k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public e0 p;
    public int q;
    public int r;

    /* compiled from: TsExtractor.java */
    /* loaded from: classes.dex */
    public class a implements x {

        /* renamed from: a  reason: collision with root package name */
        public final u f9569a = new u(new byte[4]);

        public a() {
        }

        @Override // e.j.a.a.m0.y.x
        public void a(f0 f0Var, i iVar, e0.d dVar) {
        }

        @Override // e.j.a.a.m0.y.x
        public void a(v vVar) {
            if (vVar.u() == 0) {
                vVar.f(7);
                int a2 = vVar.a() / 4;
                for (int i2 = 0; i2 < a2; i2++) {
                    vVar.a(this.f9569a, 4);
                    int a3 = this.f9569a.a(16);
                    this.f9569a.c(3);
                    if (a3 == 0) {
                        this.f9569a.c(13);
                    } else {
                        int a4 = this.f9569a.a(13);
                        d0.this.f9565f.put(a4, new y(new b(a4)));
                        d0.d(d0.this);
                    }
                }
                if (d0.this.f9560a != 2) {
                    d0.this.f9565f.remove(0);
                }
            }
        }
    }

    static {
        d dVar = d.f9559a;
    }

    public d0() {
        this(0);
    }

    public static /* synthetic */ int d(d0 d0Var) {
        int i2 = d0Var.l;
        d0Var.l = i2 + 1;
        return i2;
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public d0(int i2) {
        this(1, i2);
    }

    public static /* synthetic */ g[] f() {
        return new g[]{new d0()};
    }

    public d0(int i2, int i3) {
        this(i2, new f0(0L), new i(i3));
    }

    public final boolean b(h hVar) throws IOException, InterruptedException {
        v vVar = this.f9562c;
        byte[] bArr = vVar.f10906a;
        if (9400 - vVar.c() < 188) {
            int a2 = this.f9562c.a();
            if (a2 > 0) {
                System.arraycopy(bArr, this.f9562c.c(), bArr, 0, a2);
            }
            this.f9562c.a(bArr, a2);
        }
        while (this.f9562c.a() < 188) {
            int d2 = this.f9562c.d();
            int read = hVar.read(bArr, d2, 9400 - d2);
            if (read == -1) {
                return false;
            }
            this.f9562c.d(d2 + read);
        }
        return true;
    }

    public d0(int i2, f0 f0Var, e0.c cVar) {
        e.a(cVar);
        this.f9564e = cVar;
        this.f9560a = i2;
        if (i2 == 1 || i2 == 2) {
            this.f9561b = Collections.singletonList(f0Var);
        } else {
            this.f9561b = new ArrayList();
            this.f9561b.add(f0Var);
        }
        this.f9562c = new v(new byte[9400], 0);
        this.f9566g = new SparseBooleanArray();
        this.f9567h = new SparseBooleanArray();
        this.f9565f = new SparseArray<>();
        this.f9563d = new SparseIntArray();
        this.f9568i = new c0();
        this.r = -1;
        b();
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        boolean z;
        byte[] bArr = this.f9562c.f10906a;
        hVar.a(bArr, 0, 940);
        for (int i2 = 0; i2 < 188; i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 5) {
                    z = true;
                    break;
                } else if (bArr[(i3 * 188) + i2] != 71) {
                    z = false;
                    break;
                } else {
                    i3++;
                }
            }
            if (z) {
                hVar.c(i2);
                return true;
            }
        }
        return false;
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.k = iVar;
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        b0 b0Var;
        e.b(this.f9560a != 2);
        int size = this.f9561b.size();
        for (int i2 = 0; i2 < size; i2++) {
            f0 f0Var = this.f9561b.get(i2);
            if ((f0Var.c() == -9223372036854775807L) || !(f0Var.c() == 0 || f0Var.a() == j2)) {
                f0Var.d();
                f0Var.c(j2);
            }
        }
        if (!(j2 == 0 || (b0Var = this.j) == null)) {
            b0Var.b(j2);
        }
        this.f9562c.C();
        this.f9563d.clear();
        for (int i3 = 0; i3 < this.f9565f.size(); i3++) {
            this.f9565f.valueAt(i3).a();
        }
        this.q = 0;
    }

    public final void b() {
        this.f9566g.clear();
        this.f9565f.clear();
        SparseArray<e0> a2 = this.f9564e.a();
        int size = a2.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f9565f.put(a2.keyAt(i2), a2.valueAt(i2));
        }
        this.f9565f.put(0, new y(new a()));
        this.p = null;
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        long a2 = hVar.a();
        e0 e0Var = null;
        if (this.m) {
            if (((a2 == -1 || this.f9560a == 2) ? false : true) && !this.f9568i.c()) {
                return this.f9568i.a(hVar, nVar, this.r);
            }
            a(a2);
            if (this.o) {
                this.o = false;
                a(0L, 0L);
                if (hVar.getPosition() != 0) {
                    nVar.f9239a = 0L;
                    return 1;
                }
            }
            b0 b0Var = this.j;
            if (b0Var != null && b0Var.b()) {
                return this.j.a(hVar, nVar, (a.c) null);
            }
        }
        if (!b(hVar)) {
            return -1;
        }
        int a3 = a();
        int d2 = this.f9562c.d();
        if (a3 > d2) {
            return 0;
        }
        int i2 = this.f9562c.i();
        if ((8388608 & i2) != 0) {
            this.f9562c.e(a3);
            return 0;
        }
        int i3 = ((4194304 & i2) != 0 ? 1 : 0) | 0;
        int i4 = (2096896 & i2) >> 8;
        boolean z = (i2 & 32) != 0;
        if ((i2 & 16) != 0) {
            e0Var = this.f9565f.get(i4);
        }
        if (e0Var == null) {
            this.f9562c.e(a3);
            return 0;
        }
        if (this.f9560a != 2) {
            int i5 = i2 & 15;
            int i6 = this.f9563d.get(i4, i5 - 1);
            this.f9563d.put(i4, i5);
            if (i6 == i5) {
                this.f9562c.e(a3);
                return 0;
            } else if (i5 != ((i6 + 1) & 15)) {
                e0Var.a();
            }
        }
        if (z) {
            int u2 = this.f9562c.u();
            i3 |= (this.f9562c.u() & 64) != 0 ? 2 : 0;
            this.f9562c.f(u2 - 1);
        }
        boolean z2 = this.m;
        if (a(i4)) {
            this.f9562c.d(a3);
            e0Var.a(this.f9562c, i3);
            this.f9562c.d(d2);
        }
        if (this.f9560a != 2 && !z2 && this.m && a2 != -1) {
            this.o = true;
        }
        this.f9562c.e(a3);
        return 0;
    }

    /* compiled from: TsExtractor.java */
    /* loaded from: classes.dex */
    public class b implements x {

        /* renamed from: a  reason: collision with root package name */
        public final u f9571a = new u(new byte[5]);

        /* renamed from: b  reason: collision with root package name */
        public final SparseArray<e0> f9572b = new SparseArray<>();

        /* renamed from: c  reason: collision with root package name */
        public final SparseIntArray f9573c = new SparseIntArray();

        /* renamed from: d  reason: collision with root package name */
        public final int f9574d;

        public b(int i2) {
            this.f9574d = i2;
        }

        @Override // e.j.a.a.m0.y.x
        public void a(f0 f0Var, i iVar, e0.d dVar) {
        }

        @Override // e.j.a.a.m0.y.x
        public void a(v vVar) {
            f0 f0Var;
            if (vVar.u() == 2) {
                int i2 = 0;
                if (d0.this.f9560a == 1 || d0.this.f9560a == 2 || d0.this.l == 1) {
                    f0Var = (f0) d0.this.f9561b.get(0);
                } else {
                    f0Var = new f0(((f0) d0.this.f9561b.get(0)).a());
                    d0.this.f9561b.add(f0Var);
                }
                vVar.f(2);
                int A = vVar.A();
                int i3 = 3;
                vVar.f(3);
                vVar.a(this.f9571a, 2);
                this.f9571a.c(3);
                int i4 = 13;
                d0.this.r = this.f9571a.a(13);
                vVar.a(this.f9571a, 2);
                int i5 = 4;
                this.f9571a.c(4);
                vVar.f(this.f9571a.a(12));
                if (d0.this.f9560a == 2 && d0.this.p == null) {
                    e0.b bVar = new e0.b(21, null, null, i0.f10865f);
                    d0 d0Var = d0.this;
                    d0Var.p = d0Var.f9564e.a(21, bVar);
                    d0.this.p.a(f0Var, d0.this.k, new e0.d(A, 21, 8192));
                }
                this.f9572b.clear();
                this.f9573c.clear();
                int a2 = vVar.a();
                while (a2 > 0) {
                    vVar.a(this.f9571a, 5);
                    int a3 = this.f9571a.a(8);
                    this.f9571a.c(i3);
                    int a4 = this.f9571a.a(i4);
                    this.f9571a.c(i5);
                    int a5 = this.f9571a.a(12);
                    e0.b a6 = a(vVar, a5);
                    if (a3 == 6) {
                        a3 = a6.f9583a;
                    }
                    a2 -= a5 + 5;
                    int i6 = d0.this.f9560a == 2 ? a3 : a4;
                    if (!d0.this.f9566g.get(i6)) {
                        e0 a7 = (d0.this.f9560a == 2 && a3 == 21) ? d0.this.p : d0.this.f9564e.a(a3, a6);
                        if (d0.this.f9560a != 2 || a4 < this.f9573c.get(i6, 8192)) {
                            this.f9573c.put(i6, a4);
                            this.f9572b.put(i6, a7);
                        }
                    }
                    i3 = 3;
                    i5 = 4;
                    i4 = 13;
                }
                int size = this.f9573c.size();
                for (int i7 = 0; i7 < size; i7++) {
                    int keyAt = this.f9573c.keyAt(i7);
                    int valueAt = this.f9573c.valueAt(i7);
                    d0.this.f9566g.put(keyAt, true);
                    d0.this.f9567h.put(valueAt, true);
                    e0 valueAt2 = this.f9572b.valueAt(i7);
                    if (valueAt2 != null) {
                        if (valueAt2 != d0.this.p) {
                            valueAt2.a(f0Var, d0.this.k, new e0.d(A, keyAt, 8192));
                        }
                        d0.this.f9565f.put(valueAt, valueAt2);
                    }
                }
                if (d0.this.f9560a != 2) {
                    d0.this.f9565f.remove(this.f9574d);
                    d0 d0Var2 = d0.this;
                    if (d0Var2.f9560a != 1) {
                        i2 = d0.this.l - 1;
                    }
                    d0Var2.l = i2;
                    if (d0.this.l == 0) {
                        d0.this.k.a();
                        d0.this.m = true;
                    }
                } else if (!d0.this.m) {
                    d0.this.k.a();
                    d0.this.l = 0;
                    d0.this.m = true;
                }
            }
        }

        public final e0.b a(v vVar, int i2) {
            int c2 = vVar.c();
            int i3 = i2 + c2;
            String str = null;
            int i4 = -1;
            ArrayList arrayList = null;
            while (vVar.c() < i3) {
                int u = vVar.u();
                int c3 = vVar.c() + vVar.u();
                if (u == 5) {
                    long w = vVar.w();
                    if (w != d0.s) {
                        if (w != d0.t) {
                            if (w == d0.u) {
                                i4 = 36;
                            }
                            vVar.f(c3 - vVar.c());
                        }
                        i4 = 135;
                        vVar.f(c3 - vVar.c());
                    }
                    i4 = Constants.ERR_WATERMARK_READ;
                    vVar.f(c3 - vVar.c());
                } else {
                    if (u != 106) {
                        if (u != 122) {
                            if (u == 123) {
                                i4 = 138;
                            } else if (u == 10) {
                                str = vVar.b(3).trim();
                            } else if (u == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (vVar.c() < c3) {
                                    String trim = vVar.b(3).trim();
                                    int u2 = vVar.u();
                                    byte[] bArr = new byte[4];
                                    vVar.a(bArr, 0, 4);
                                    arrayList2.add(new e0.a(trim, u2, bArr));
                                }
                                arrayList = arrayList2;
                                i4 = 89;
                            }
                            vVar.f(c3 - vVar.c());
                        }
                        i4 = 135;
                        vVar.f(c3 - vVar.c());
                    }
                    i4 = Constants.ERR_WATERMARK_READ;
                    vVar.f(c3 - vVar.c());
                }
            }
            vVar.e(i3);
            return new e0.b(i4, str, arrayList, Arrays.copyOfRange(vVar.f10906a, c2, i3));
        }
    }

    public final void a(long j) {
        if (!this.n) {
            this.n = true;
            if (this.f9568i.a() != -9223372036854775807L) {
                this.j = new b0(this.f9568i.b(), this.f9568i.a(), j, this.r);
                this.k.a(this.j.a());
                return;
            }
            this.k.a(new o.b(this.f9568i.a()));
        }
    }

    public final int a() throws ParserException {
        int c2 = this.f9562c.c();
        int d2 = this.f9562c.d();
        int a2 = f0.a(this.f9562c.f10906a, c2, d2);
        this.f9562c.e(a2);
        int i2 = a2 + 188;
        if (i2 > d2) {
            this.q += a2 - c2;
            if (this.f9560a == 2 && this.q > 376) {
                throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.q = 0;
        }
        return i2;
    }

    public final boolean a(int i2) {
        return this.f9560a == 2 || this.m || !this.f9567h.get(i2, false);
    }
}
