package e.j.a.a.r0.j0;

import android.support.annotation.Nullable;
import android.util.Pair;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.d0;
import e.j.a.a.r0.e0;
import e.j.a.a.r0.i0.g;
import e.j.a.a.r0.j0.c;
import e.j.a.a.r0.j0.j;
import e.j.a.a.r0.j0.k.b;
import e.j.a.a.r0.j0.k.e;
import e.j.a.a.r0.j0.k.f;
import e.j.a.a.r0.j0.k.i;
import e.j.a.a.r0.r;
import e.j.a.a.r0.t;
import e.j.a.a.r0.y;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.v;
import e.j.a.a.v0.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: DashMediaPeriod.java */
/* loaded from: classes.dex */
public final class d implements y, e0.a<g<c>>, g.b<c> {

    /* renamed from: b  reason: collision with root package name */
    public final int f9970b;

    /* renamed from: c  reason: collision with root package name */
    public final c.a f9971c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final a0 f9972d;

    /* renamed from: e  reason: collision with root package name */
    public final v f9973e;

    /* renamed from: f  reason: collision with root package name */
    public final long f9974f;

    /* renamed from: g  reason: collision with root package name */
    public final w f9975g;

    /* renamed from: h  reason: collision with root package name */
    public final e.j.a.a.v0.d f9976h;

    /* renamed from: i  reason: collision with root package name */
    public final TrackGroupArray f9977i;
    public final a[] j;
    public final r k;
    public final j l;
    public final a0.a n;
    @Nullable
    public y.a o;
    public e0 r;
    public b s;
    public int t;
    public List<e> u;
    public boolean v;
    public g<c>[] p = a(0);
    public i[] q = new i[0];
    public final IdentityHashMap<g<c>, j.c> m = new IdentityHashMap<>();

    /* compiled from: DashMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int[] f9978a;

        /* renamed from: b  reason: collision with root package name */
        public final int f9979b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9980c;

        /* renamed from: d  reason: collision with root package name */
        public final int f9981d;

        /* renamed from: e  reason: collision with root package name */
        public final int f9982e;

        /* renamed from: f  reason: collision with root package name */
        public final int f9983f;

        /* renamed from: g  reason: collision with root package name */
        public final int f9984g;

        public a(int i2, int i3, int[] iArr, int i4, int i5, int i6, int i7) {
            this.f9979b = i2;
            this.f9978a = iArr;
            this.f9980c = i3;
            this.f9982e = i4;
            this.f9983f = i5;
            this.f9984g = i6;
            this.f9981d = i7;
        }

        public static a a(int i2, int[] iArr, int i3, int i4, int i5) {
            return new a(i2, 0, iArr, i3, i4, i5, -1);
        }

        public static a b(int[] iArr, int i2) {
            return new a(4, 1, iArr, i2, -1, -1, -1);
        }

        public static a a(int[] iArr, int i2) {
            return new a(3, 1, iArr, i2, -1, -1, -1);
        }

        public static a a(int i2) {
            return new a(4, 2, null, -1, -1, -1, i2);
        }
    }

    public d(int i2, b bVar, int i3, c.a aVar, @Nullable e.j.a.a.v0.a0 a0Var, v vVar, a0.a aVar2, long j, w wVar, e.j.a.a.v0.d dVar, r rVar, j.b bVar2) {
        this.f9970b = i2;
        this.s = bVar;
        this.t = i3;
        this.f9971c = aVar;
        this.f9972d = a0Var;
        this.f9973e = vVar;
        this.n = aVar2;
        this.f9974f = j;
        this.f9975g = wVar;
        this.f9976h = dVar;
        this.k = rVar;
        this.l = new j(bVar, bVar2, dVar);
        this.r = rVar.a(this.p);
        f a2 = bVar.a(i3);
        this.u = a2.f10089d;
        Pair<TrackGroupArray, a[]> a3 = a(a2.f10088c, this.u);
        this.f9977i = (TrackGroupArray) a3.first;
        this.j = (a[]) a3.second;
        aVar2.a();
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public boolean b(long j) {
        return this.r.b(j);
    }

    @Override // e.j.a.a.r0.y
    public void c() throws IOException {
        this.f9975g.a();
    }

    @Override // e.j.a.a.r0.y
    public long d() {
        if (this.v) {
            return -9223372036854775807L;
        }
        this.n.c();
        this.v = true;
        return -9223372036854775807L;
    }

    @Override // e.j.a.a.r0.y
    public TrackGroupArray e() {
        return this.f9977i;
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long f() {
        return this.r.f();
    }

    public void a(b bVar, int i2) {
        i[] iVarArr;
        this.s = bVar;
        this.t = i2;
        this.l.a(bVar);
        g<c>[] gVarArr = this.p;
        if (gVarArr != null) {
            for (g<c> gVar : gVarArr) {
                gVar.h().a(bVar, i2);
            }
            this.o.a((y.a) this);
        }
        this.u = bVar.a(i2).f10089d;
        for (i iVar : this.q) {
            Iterator<e> it = this.u.iterator();
            while (true) {
                if (it.hasNext()) {
                    e next = it.next();
                    if (next.a().equals(iVar.b())) {
                        boolean z = true;
                        int a2 = bVar.a() - 1;
                        if (!bVar.f10060d || i2 != a2) {
                            z = false;
                        }
                        iVar.a(next, z);
                    }
                }
            }
        }
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long b() {
        return this.r.b();
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public void c(long j) {
        this.r.c(j);
    }

    /* renamed from: b */
    public void a(g<c> gVar) {
        this.o.a((y.a) this);
    }

    public static int[][] b(List<e.j.a.a.r0.j0.k.a> list) {
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        for (int i2 = 0; i2 < size; i2++) {
            sparseIntArray.put(list.get(i2).f10052a, i2);
        }
        int[][] iArr = new int[size];
        boolean[] zArr = new boolean[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            if (!zArr[i4]) {
                zArr[i4] = true;
                e.j.a.a.r0.j0.k.d a2 = a(list.get(i4).f10056e);
                if (a2 == null) {
                    i3++;
                    int[] iArr2 = new int[1];
                    iArr2[0] = i4;
                    iArr[i3] = iArr2;
                } else {
                    String[] split = a2.f10079b.split(",");
                    int[] iArr3 = new int[split.length + 1];
                    iArr3[0] = i4;
                    int i5 = 0;
                    while (i5 < split.length) {
                        int i6 = sparseIntArray.get(Integer.parseInt(split[i5]));
                        zArr[i6] = true;
                        i5++;
                        iArr3[i5] = i6;
                    }
                    i3++;
                    iArr[i3] = iArr3;
                }
            }
        }
        return i3 < size ? (int[][]) Arrays.copyOf(iArr, i3) : iArr;
    }

    public void a() {
        this.l.d();
        for (g<c> gVar : this.p) {
            gVar.a(this);
        }
        this.o = null;
        this.n.b();
    }

    @Override // e.j.a.a.r0.i0.g.b
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void a2(g<c> gVar) {
        j.c remove = this.m.remove(gVar);
        if (remove != null) {
            remove.c();
        }
    }

    public static boolean b(List<e.j.a.a.r0.j0.k.a> list, int[] iArr) {
        for (int i2 : iArr) {
            List<i> list2 = list.get(i2).f10054c;
            for (int i3 = 0; i3 < list2.size(); i3++) {
                if (!list2.get(i3).f10102d.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // e.j.a.a.r0.y
    public void a(y.a aVar, long j) {
        this.o = aVar;
        aVar.a((y) this);
    }

    @Override // e.j.a.a.r0.y
    public long a(e.j.a.a.t0.f[] fVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j) {
        int[] a2 = a(fVarArr);
        a(fVarArr, zArr, d0VarArr);
        a(fVarArr, d0VarArr, a2);
        a(fVarArr, d0VarArr, zArr2, j, a2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (d0 d0Var : d0VarArr) {
            if (d0Var instanceof g) {
                arrayList.add((g) d0Var);
            } else if (d0Var instanceof i) {
                arrayList2.add((i) d0Var);
            }
        }
        this.p = a(arrayList.size());
        arrayList.toArray(this.p);
        this.q = new i[arrayList2.size()];
        arrayList2.toArray(this.q);
        this.r = this.k.a(this.p);
        return j;
    }

    @Override // e.j.a.a.r0.y
    public void a(long j, boolean z) {
        for (g<c> gVar : this.p) {
            gVar.a(j, z);
        }
    }

    @Override // e.j.a.a.r0.y
    public long a(long j) {
        for (g<c> gVar : this.p) {
            gVar.a(j);
        }
        for (i iVar : this.q) {
            iVar.a(j);
        }
        return j;
    }

    @Override // e.j.a.a.r0.y
    public long a(long j, e.j.a.a.e0 e0Var) {
        g<c>[] gVarArr;
        for (g<c> gVar : this.p) {
            if (gVar.f9947b == 2) {
                return gVar.a(j, e0Var);
            }
        }
        return j;
    }

    public final int[] a(e.j.a.a.t0.f[] fVarArr) {
        int[] iArr = new int[fVarArr.length];
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            if (fVarArr[i2] != null) {
                iArr[i2] = this.f9977i.a(fVarArr[i2].a());
            } else {
                iArr[i2] = -1;
            }
        }
        return iArr;
    }

    public final void a(e.j.a.a.t0.f[] fVarArr, boolean[] zArr, d0[] d0VarArr) {
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            if (fVarArr[i2] == null || !zArr[i2]) {
                if (d0VarArr[i2] instanceof g) {
                    ((g) d0VarArr[i2]).a(this);
                } else if (d0VarArr[i2] instanceof g.a) {
                    ((g.a) d0VarArr[i2]).c();
                }
                d0VarArr[i2] = null;
            }
        }
    }

    public final void a(e.j.a.a.t0.f[] fVarArr, d0[] d0VarArr, int[] iArr) {
        boolean z;
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            if ((d0VarArr[i2] instanceof t) || (d0VarArr[i2] instanceof g.a)) {
                int a2 = a(i2, iArr);
                if (a2 == -1) {
                    z = d0VarArr[i2] instanceof t;
                } else {
                    z = (d0VarArr[i2] instanceof g.a) && ((g.a) d0VarArr[i2]).f9955b == d0VarArr[a2];
                }
                if (!z) {
                    if (d0VarArr[i2] instanceof g.a) {
                        ((g.a) d0VarArr[i2]).c();
                    }
                    d0VarArr[i2] = null;
                }
            }
        }
    }

    public final void a(e.j.a.a.t0.f[] fVarArr, d0[] d0VarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i2 = 0; i2 < fVarArr.length; i2++) {
            if (d0VarArr[i2] == null && fVarArr[i2] != null) {
                zArr[i2] = true;
                a aVar = this.j[iArr[i2]];
                int i3 = aVar.f9980c;
                if (i3 == 0) {
                    d0VarArr[i2] = a(aVar, fVarArr[i2], j);
                } else if (i3 == 2) {
                    d0VarArr[i2] = new i(this.u.get(aVar.f9981d), fVarArr[i2].a().a(0), this.s.f10060d);
                }
            }
        }
        for (int i4 = 0; i4 < fVarArr.length; i4++) {
            if (d0VarArr[i4] == null && fVarArr[i4] != null) {
                a aVar2 = this.j[iArr[i4]];
                if (aVar2.f9980c == 1) {
                    int a2 = a(i4, iArr);
                    if (a2 == -1) {
                        d0VarArr[i4] = new t();
                    } else {
                        d0VarArr[i4] = ((g) d0VarArr[a2]).a(j, aVar2.f9979b);
                    }
                }
            }
        }
    }

    public final int a(int i2, int[] iArr) {
        int i3 = iArr[i2];
        if (i3 == -1) {
            return -1;
        }
        int i4 = this.j[i3].f9982e;
        for (int i5 = 0; i5 < iArr.length; i5++) {
            int i6 = iArr[i5];
            if (i6 == i4 && this.j[i6].f9980c == 0) {
                return i5;
            }
        }
        return -1;
    }

    public static Pair<TrackGroupArray, a[]> a(List<e.j.a.a.r0.j0.k.a> list, List<e> list2) {
        int[][] b2 = b(list);
        int length = b2.length;
        boolean[] zArr = new boolean[length];
        boolean[] zArr2 = new boolean[length];
        int a2 = a(length, list, b2, zArr, zArr2) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[a2];
        a[] aVarArr = new a[a2];
        a(list2, trackGroupArr, aVarArr, a(list, b2, length, zArr, zArr2, trackGroupArr, aVarArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), aVarArr);
    }

    public static int a(int i2, List<e.j.a.a.r0.j0.k.a> list, int[][] iArr, boolean[] zArr, boolean[] zArr2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (b(list, iArr[i4])) {
                zArr[i4] = true;
                i3++;
            }
            if (a(list, iArr[i4])) {
                zArr2[i4] = true;
                i3++;
            }
        }
        return i3;
    }

    public static int a(List<e.j.a.a.r0.j0.k.a> list, int[][] iArr, int i2, boolean[] zArr, boolean[] zArr2, TrackGroup[] trackGroupArr, a[] aVarArr) {
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int[] iArr2 = iArr[i5];
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr2) {
                arrayList.addAll(list.get(i6).f10054c);
            }
            Format[] formatArr = new Format[arrayList.size()];
            for (int i7 = 0; i7 < formatArr.length; i7++) {
                formatArr[i7] = ((i) arrayList.get(i7)).f10099a;
            }
            e.j.a.a.r0.j0.k.a aVar = list.get(iArr2[0]);
            int i8 = i4 + 1;
            if (zArr[i5]) {
                i3 = i8 + 1;
            } else {
                i3 = i8;
                i8 = -1;
            }
            if (zArr2[i5]) {
                i4 = i3 + 1;
            } else {
                i4 = i3;
                i3 = -1;
            }
            trackGroupArr[i4] = new TrackGroup(formatArr);
            aVarArr[i4] = a.a(aVar.f10053b, iArr2, i4, i8, i3);
            if (i8 != -1) {
                trackGroupArr[i8] = new TrackGroup(Format.a(aVar.f10052a + ":emsg", "application/x-emsg", (String) null, -1, (DrmInitData) null));
                aVarArr[i8] = a.b(iArr2, i4);
            }
            if (i3 != -1) {
                trackGroupArr[i3] = new TrackGroup(Format.a(aVar.f10052a + ":cea608", "application/cea-608", 0, null));
                aVarArr[i3] = a.a(iArr2, i4);
            }
        }
        return i4;
    }

    public static void a(List<e> list, TrackGroup[] trackGroupArr, a[] aVarArr, int i2) {
        int i3 = i2;
        for (int i4 = 0; i4 < list.size(); i4++) {
            trackGroupArr[i3] = new TrackGroup(Format.a(list.get(i4).a(), "application/x-emsg", (String) null, -1, (DrmInitData) null));
            i3++;
            aVarArr[i3] = a.a(i4);
        }
    }

    public final g<c> a(a aVar, e.j.a.a.t0.f fVar, long j) {
        int i2;
        int[] iArr = new int[2];
        Format[] formatArr = new Format[2];
        boolean z = aVar.f9983f != -1;
        if (z) {
            formatArr[0] = this.f9977i.a(aVar.f9983f).a(0);
            iArr[0] = 4;
            i2 = 1;
        } else {
            i2 = 0;
        }
        boolean z2 = aVar.f9984g != -1;
        if (z2) {
            formatArr[i2] = this.f9977i.a(aVar.f9984g).a(0);
            i2++;
            iArr[i2] = 3;
        }
        if (i2 < iArr.length) {
            formatArr = (Format[]) Arrays.copyOf(formatArr, i2);
            iArr = Arrays.copyOf(iArr, i2);
        }
        j.c b2 = (!this.s.f10060d || !z) ? null : this.l.b();
        g<c> gVar = new g<>(aVar.f9979b, iArr, formatArr, this.f9971c.a(this.f9975g, this.s, this.t, aVar.f9978a, fVar, aVar.f9979b, this.f9974f, z, z2, b2, this.f9972d), this, this.f9976h, j, this.f9973e, this.n);
        synchronized (this) {
            this.m.put(gVar, b2);
        }
        return gVar;
    }

    public static e.j.a.a.r0.j0.k.d a(List<e.j.a.a.r0.j0.k.d> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            e.j.a.a.r0.j0.k.d dVar = list.get(i2);
            if ("urn:mpeg:dash:adaptation-set-switching:2016".equals(dVar.f10078a)) {
                return dVar;
            }
        }
        return null;
    }

    public static boolean a(List<e.j.a.a.r0.j0.k.a> list, int[] iArr) {
        for (int i2 : iArr) {
            List<e.j.a.a.r0.j0.k.d> list2 = list.get(i2).f10055d;
            for (int i3 = 0; i3 < list2.size(); i3++) {
                if ("urn:scte:dash:cc:cea-608:2015".equals(list2.get(i3).f10078a)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static g<c>[] a(int i2) {
        return new g[i2];
    }
}
