package e.j.a.a.r0.j0;

import android.os.SystemClock;
import android.support.annotation.CheckResult;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import e.j.a.a.d;
import e.j.a.a.e0;
import e.j.a.a.m0.g;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.r0.i0.e;
import e.j.a.a.r0.i0.k;
import e.j.a.a.r0.i0.l;
import e.j.a.a.r0.i0.m;
import e.j.a.a.r0.i0.n;
import e.j.a.a.r0.j0.c;
import e.j.a.a.r0.j0.j;
import e.j.a.a.r0.j0.k.i;
import e.j.a.a.t0.f;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.j;
import e.j.a.a.v0.w;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: DefaultDashChunkSource.java */
/* loaded from: classes.dex */
public class h implements e.j.a.a.r0.j0.c {

    /* renamed from: a  reason: collision with root package name */
    public final w f10014a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f10015b;

    /* renamed from: c  reason: collision with root package name */
    public final f f10016c;

    /* renamed from: d  reason: collision with root package name */
    public final int f10017d;

    /* renamed from: e  reason: collision with root package name */
    public final j f10018e;

    /* renamed from: f  reason: collision with root package name */
    public final long f10019f;

    /* renamed from: g  reason: collision with root package name */
    public final int f10020g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final j.c f10021h;

    /* renamed from: i  reason: collision with root package name */
    public final b[] f10022i;
    public e.j.a.a.r0.j0.k.b j;
    public int k;
    public IOException l;
    public boolean m;
    public long n = -9223372036854775807L;

    /* compiled from: DefaultDashChunkSource.java */
    /* loaded from: classes.dex */
    public static final class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        public final j.a f10023a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10024b;

        public a(j.a aVar) {
            this(aVar, 1);
        }

        @Override // e.j.a.a.r0.j0.c.a
        public e.j.a.a.r0.j0.c a(w wVar, e.j.a.a.r0.j0.k.b bVar, int i2, int[] iArr, f fVar, int i3, long j, boolean z, boolean z2, @Nullable j.c cVar, @Nullable a0 a0Var) {
            e.j.a.a.v0.j a2 = this.f10023a.a();
            if (a0Var != null) {
                a2.a(a0Var);
            }
            return new h(wVar, bVar, i2, iArr, fVar, i3, a2, j, this.f10024b, z, z2, cVar);
        }

        public a(j.a aVar, int i2) {
            this.f10023a = aVar;
            this.f10024b = i2;
        }
    }

    /* compiled from: DefaultDashChunkSource.java */
    /* loaded from: classes.dex */
    public static final class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public final e f10025a;

        /* renamed from: b  reason: collision with root package name */
        public final i f10026b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public final f f10027c;

        /* renamed from: d  reason: collision with root package name */
        public final long f10028d;

        /* renamed from: e  reason: collision with root package name */
        public final long f10029e;

        public b(long j, int i2, i iVar, boolean z, boolean z2, q qVar) {
            this(j, iVar, a(i2, iVar, z, z2, qVar), 0L, iVar.d());
        }

        public int b() {
            return this.f10027c.c(this.f10028d);
        }

        public long c(long j) {
            return this.f10027c.a(j - this.f10029e);
        }

        public e.j.a.a.r0.j0.k.h d(long j) {
            return this.f10027c.b(j - this.f10029e);
        }

        @CheckResult
        public b a(long j, i iVar) throws BehindLiveWindowException {
            long b2;
            f d2 = this.f10026b.d();
            f d3 = iVar.d();
            if (d2 == null) {
                return new b(j, iVar, this.f10025a, this.f10029e, d2);
            }
            if (!d2.a()) {
                return new b(j, iVar, this.f10025a, this.f10029e, d3);
            }
            int c2 = d2.c(j);
            if (c2 == 0) {
                return new b(j, iVar, this.f10025a, this.f10029e, d3);
            }
            long b3 = (d2.b() + c2) - 1;
            long a2 = d2.a(b3) + d2.a(b3, j);
            long b4 = d3.b();
            long a3 = d3.a(b4);
            long j2 = this.f10029e;
            if (a2 == a3) {
                b2 = b3 + 1;
            } else if (a2 >= a3) {
                b2 = d2.b(a3, j);
            } else {
                throw new BehindLiveWindowException();
            }
            return new b(j, iVar, this.f10025a, j2 + (b2 - b4), d3);
        }

        public long b(long j) {
            return this.f10027c.b(j, this.f10028d) + this.f10029e;
        }

        public long b(e.j.a.a.r0.j0.k.b bVar, int i2, long j) {
            long a2;
            int b2 = b();
            if (b2 == -1) {
                a2 = b((j - d.a(bVar.f10057a)) - d.a(bVar.a(i2).f10087b));
            } else {
                a2 = a() + b2;
            }
            return a2 - 1;
        }

        public b(long j, i iVar, @Nullable e eVar, long j2, @Nullable f fVar) {
            this.f10028d = j;
            this.f10026b = iVar;
            this.f10029e = j2;
            this.f10025a = eVar;
            this.f10027c = fVar;
        }

        public static boolean b(String str) {
            return str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm");
        }

        @CheckResult
        public b a(f fVar) {
            return new b(this.f10028d, this.f10026b, this.f10025a, this.f10029e, fVar);
        }

        public long a() {
            return this.f10027c.b() + this.f10029e;
        }

        public long a(long j) {
            return c(j) + this.f10027c.a(j - this.f10029e, this.f10028d);
        }

        public long a(e.j.a.a.r0.j0.k.b bVar, int i2, long j) {
            if (b() != -1 || bVar.f10062f == -9223372036854775807L) {
                return a();
            }
            return Math.max(a(), b(((j - d.a(bVar.f10057a)) - d.a(bVar.a(i2).f10087b)) - d.a(bVar.f10062f)));
        }

        public static boolean a(String str) {
            return r.k(str) || "application/ttml+xml".equals(str);
        }

        @Nullable
        public static e a(int i2, i iVar, boolean z, boolean z2, q qVar) {
            g gVar;
            List list;
            String str = iVar.f10099a.f2378g;
            if (a(str)) {
                return null;
            }
            if ("application/x-rawcc".equals(str)) {
                gVar = new e.j.a.a.m0.x.a(iVar.f10099a);
            } else if (b(str)) {
                gVar = new e.j.a.a.m0.t.e(1);
            } else {
                int i3 = z ? 4 : 0;
                if (z2) {
                    list = Collections.singletonList(Format.a(null, "application/cea-608", 0, null));
                } else {
                    list = Collections.emptyList();
                }
                gVar = new e.j.a.a.m0.v.g(i3, null, null, null, list, qVar);
            }
            return new e(gVar, i2, iVar.f10099a);
        }
    }

    /* compiled from: DefaultDashChunkSource.java */
    /* loaded from: classes.dex */
    public static final class c extends e.j.a.a.r0.i0.b {
        public c(b bVar, long j, long j2) {
            super(j, j2);
        }
    }

    public h(w wVar, e.j.a.a.r0.j0.k.b bVar, int i2, int[] iArr, f fVar, int i3, e.j.a.a.v0.j jVar, long j, int i4, boolean z, boolean z2, @Nullable j.c cVar) {
        this.f10014a = wVar;
        this.j = bVar;
        this.f10015b = iArr;
        this.f10016c = fVar;
        this.f10017d = i3;
        this.f10018e = jVar;
        this.k = i2;
        this.f10019f = j;
        this.f10020g = i4;
        this.f10021h = cVar;
        long c2 = bVar.c(i2);
        ArrayList<i> c3 = c();
        this.f10022i = new b[fVar.length()];
        for (int i5 = 0; i5 < this.f10022i.length; i5++) {
            this.f10022i[i5] = new b(c2, i3, c3.get(fVar.b(i5)), z, z2, cVar);
        }
    }

    @Override // e.j.a.a.r0.i0.h
    public long a(long j, e0 e0Var) {
        b[] bVarArr;
        for (b bVar : this.f10022i) {
            if (bVar.f10027c != null) {
                long b2 = bVar.b(j);
                long c2 = bVar.c(b2);
                return i0.a(j, e0Var, c2, (c2 >= j || b2 >= ((long) (bVar.b() + (-1)))) ? c2 : bVar.c(b2 + 1));
            }
        }
        return j;
    }

    public final long b() {
        long currentTimeMillis;
        if (this.f10019f != 0) {
            currentTimeMillis = SystemClock.elapsedRealtime() + this.f10019f;
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        return currentTimeMillis * 1000;
    }

    public final ArrayList<i> c() {
        List<e.j.a.a.r0.j0.k.a> list = this.j.a(this.k).f10088c;
        ArrayList<i> arrayList = new ArrayList<>();
        for (int i2 : this.f10015b) {
            arrayList.addAll(list.get(i2).f10054c);
        }
        return arrayList;
    }

    @Override // e.j.a.a.r0.j0.c
    public void a(e.j.a.a.r0.j0.k.b bVar, int i2) {
        try {
            this.j = bVar;
            this.k = i2;
            long c2 = this.j.c(this.k);
            ArrayList<i> c3 = c();
            for (int i3 = 0; i3 < this.f10022i.length; i3++) {
                this.f10022i[i3] = this.f10022i[i3].a(c2, c3.get(this.f10016c.b(i3)));
            }
        } catch (BehindLiveWindowException e2) {
            this.l = e2;
        }
    }

    @Override // e.j.a.a.r0.i0.h
    public void a() throws IOException {
        IOException iOException = this.l;
        if (iOException == null) {
            this.f10014a.a();
            return;
        }
        throw iOException;
    }

    @Override // e.j.a.a.r0.i0.h
    public int a(long j, List<? extends l> list) {
        if (this.l != null || this.f10016c.length() < 2) {
            return list.size();
        }
        return this.f10016c.a(j, list);
    }

    @Override // e.j.a.a.r0.i0.h
    public void a(long j, long j2, List<? extends l> list, e.j.a.a.r0.i0.f fVar) {
        int i2;
        if (this.l == null) {
            long j3 = j2 - j;
            long a2 = a(j);
            long a3 = d.a(this.j.f10057a) + d.a(this.j.a(this.k).f10087b) + j2;
            j.c cVar = this.f10021h;
            if (cVar == null || !cVar.a(a3)) {
                long b2 = b();
                l lVar = list.isEmpty() ? null : (l) list.get(list.size() - 1);
                m[] mVarArr = new m[this.f10016c.length()];
                int i3 = 0;
                while (i3 < mVarArr.length) {
                    b bVar = this.f10022i[i3];
                    if (bVar.f10027c == null) {
                        mVarArr[i3] = m.f9963a;
                        mVarArr = mVarArr;
                        i2 = i3;
                        b2 = b2;
                    } else {
                        long a4 = bVar.a(this.j, this.k, b2);
                        long b3 = bVar.b(this.j, this.k, b2);
                        mVarArr = mVarArr;
                        i2 = i3;
                        b2 = b2;
                        long a5 = a(bVar, lVar, j2, a4, b3);
                        if (a5 < a4) {
                            mVarArr[i2] = m.f9963a;
                        } else {
                            mVarArr[i2] = new c(bVar, a5, b3);
                        }
                    }
                    i3 = i2 + 1;
                }
                this.f10016c.a(j, j3, a2, list, mVarArr);
                b bVar2 = this.f10022i[this.f10016c.b()];
                e eVar = bVar2.f10025a;
                if (eVar != null) {
                    i iVar = bVar2.f10026b;
                    e.j.a.a.r0.j0.k.h f2 = eVar.b() == null ? iVar.f() : null;
                    e.j.a.a.r0.j0.k.h e2 = bVar2.f10027c == null ? iVar.e() : null;
                    if (!(f2 == null && e2 == null)) {
                        fVar.f9945a = a(bVar2, this.f10018e, this.f10016c.f(), this.f10016c.g(), this.f10016c.h(), f2, e2);
                        return;
                    }
                }
                long j4 = bVar2.f10028d;
                long j5 = -9223372036854775807L;
                boolean z = j4 != -9223372036854775807L;
                if (bVar2.b() == 0) {
                    fVar.f9946b = z;
                    return;
                }
                long a6 = bVar2.a(this.j, this.k, b2);
                long b4 = bVar2.b(this.j, this.k, b2);
                a(bVar2, b4);
                long a7 = a(bVar2, lVar, j2, a6, b4);
                if (a7 < a6) {
                    this.l = new BehindLiveWindowException();
                } else if (a7 > b4 || (this.m && a7 >= b4)) {
                    fVar.f9946b = z;
                } else if (!z || bVar2.c(a7) < j4) {
                    int min = (int) Math.min(this.f10020g, (b4 - a7) + 1);
                    if (j4 != -9223372036854775807L) {
                        while (min > 1 && bVar2.c((min + a7) - 1) >= j4) {
                            min--;
                        }
                    }
                    if (list.isEmpty()) {
                        j5 = j2;
                    }
                    fVar.f9945a = a(bVar2, this.f10018e, this.f10017d, this.f10016c.f(), this.f10016c.g(), this.f10016c.h(), a7, min, j5);
                } else {
                    fVar.f9946b = true;
                }
            }
        }
    }

    @Override // e.j.a.a.r0.i0.h
    public void a(e.j.a.a.r0.i0.d dVar) {
        o c2;
        if (dVar instanceof k) {
            int a2 = this.f10016c.a(((k) dVar).f9924c);
            b bVar = this.f10022i[a2];
            if (bVar.f10027c == null && (c2 = bVar.f10025a.c()) != null) {
                this.f10022i[a2] = bVar.a(new g((e.j.a.a.m0.b) c2, bVar.f10026b.f10101c));
            }
        }
        j.c cVar = this.f10021h;
        if (cVar != null) {
            cVar.b(dVar);
        }
    }

    @Override // e.j.a.a.r0.i0.h
    public boolean a(e.j.a.a.r0.i0.d dVar, boolean z, Exception exc, long j) {
        b bVar;
        int b2;
        if (!z) {
            return false;
        }
        j.c cVar = this.f10021h;
        if (cVar != null && cVar.a(dVar)) {
            return true;
        }
        if (!this.j.f10060d && (dVar instanceof l) && (exc instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) exc).responseCode == 404 && (b2 = (bVar = this.f10022i[this.f10016c.a(dVar.f9924c)]).b()) != -1 && b2 != 0) {
            if (((l) dVar).g() > (bVar.a() + b2) - 1) {
                this.m = true;
                return true;
            }
        }
        if (j == -9223372036854775807L) {
            return false;
        }
        f fVar = this.f10016c;
        return fVar.a(fVar.a(dVar.f9924c), j);
    }

    public final long a(b bVar, @Nullable l lVar, long j, long j2, long j3) {
        if (lVar != null) {
            return lVar.g();
        }
        return i0.b(bVar.b(j), j2, j3);
    }

    public final void a(b bVar, long j) {
        this.n = this.j.f10060d ? bVar.a(j) : -9223372036854775807L;
    }

    public final long a(long j) {
        if (this.j.f10060d && this.n != -9223372036854775807L) {
            return this.n - j;
        }
        return -9223372036854775807L;
    }

    public e.j.a.a.r0.i0.d a(b bVar, e.j.a.a.v0.j jVar, Format format, int i2, Object obj, e.j.a.a.r0.j0.k.h hVar, e.j.a.a.r0.j0.k.h hVar2) {
        String str = bVar.f10026b.f10100b;
        if (hVar != null && (hVar2 = hVar.a(hVar2, str)) == null) {
            hVar2 = hVar;
        }
        return new k(jVar, new e.j.a.a.v0.l(hVar2.a(str), hVar2.f10095a, hVar2.f10096b, bVar.f10026b.c()), format, i2, obj, bVar.f10025a);
    }

    public e.j.a.a.r0.i0.d a(b bVar, e.j.a.a.v0.j jVar, int i2, Format format, int i3, Object obj, long j, int i4, long j2) {
        i iVar = bVar.f10026b;
        long c2 = bVar.c(j);
        e.j.a.a.r0.j0.k.h d2 = bVar.d(j);
        String str = iVar.f10100b;
        if (bVar.f10025a == null) {
            return new n(jVar, new e.j.a.a.v0.l(d2.a(str), d2.f10095a, d2.f10096b, iVar.c()), format, i3, obj, c2, bVar.a(j), j, i2, format);
        }
        int i5 = 1;
        e.j.a.a.r0.j0.k.h hVar = d2;
        int i6 = 1;
        while (i5 < i4) {
            e.j.a.a.r0.j0.k.h a2 = hVar.a(bVar.d(i5 + j), str);
            if (a2 == null) {
                break;
            }
            i6++;
            i5++;
            hVar = a2;
        }
        long a3 = bVar.a((i6 + j) - 1);
        long j3 = bVar.f10028d;
        return new e.j.a.a.r0.i0.i(jVar, new e.j.a.a.v0.l(hVar.a(str), hVar.f10095a, hVar.f10096b, iVar.c()), format, i3, obj, c2, a3, j2, (j3 == -9223372036854775807L || j3 > a3) ? -9223372036854775807L : j3, j, i6, -iVar.f10101c, bVar.f10025a);
    }
}
