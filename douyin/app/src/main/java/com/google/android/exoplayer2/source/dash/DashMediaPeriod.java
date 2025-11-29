package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.d0.f;
import com.google.android.exoplayer2.source.dash.b;
import com.google.android.exoplayer2.source.dash.i;
import com.google.android.exoplayer2.source.dash.k.a;
import com.google.android.exoplayer2.source.dash.k.b;
import com.google.android.exoplayer2.source.dash.k.d;
import com.google.android.exoplayer2.source.dash.k.e;
import com.google.android.exoplayer2.source.dash.k.h;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.m;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.source.y;
import com.google.android.exoplayer2.util.n;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class DashMediaPeriod implements r, y.a<f<b>>, f.b<b> {
    @Nullable
    private r.a A0;
    private y D0;
    private b E0;
    private int F0;
    private List<e> G0;
    private boolean H0;
    final int o0;
    private final b.a p0;
    private final int q0;
    private final long r0;
    private final com.google.android.exoplayer2.upstream.r s0;
    private final com.google.android.exoplayer2.upstream.b t0;
    private final TrackGroupArray u0;
    private final TrackGroupInfo[] v0;
    private final g w0;
    private final i x0;
    private t.a z0;
    private f<b>[] B0 = a(0);
    private h[] C0 = new h[0];
    private final IdentityHashMap<f<b>, i.c> y0 = new IdentityHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TrackGroupInfo {
        private static final int h = 0;
        private static final int i = 1;
        private static final int j = 2;

        /* renamed from: a  reason: collision with root package name */
        public final int[] f5106a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5107b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5108c;

        /* renamed from: d  reason: collision with root package name */
        public final int f5109d;
        public final int e;
        public final int f;
        public final int g;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface TrackGroupCategory {
        }

        private TrackGroupInfo(int i2, int i3, int[] iArr, int i4, int i5, int i6, int i7) {
            this.f5107b = i2;
            this.f5106a = iArr;
            this.f5108c = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.f5109d = i7;
        }

        public static TrackGroupInfo a(int i2, int[] iArr, int i3, int i4, int i5) {
            return new TrackGroupInfo(i2, 0, iArr, i3, i4, i5, -1);
        }

        public static TrackGroupInfo b(int[] iArr, int i2) {
            return new TrackGroupInfo(4, 1, iArr, i2, -1, -1, -1);
        }

        public static TrackGroupInfo a(int[] iArr, int i2) {
            return new TrackGroupInfo(3, 1, iArr, i2, -1, -1, -1);
        }

        public static TrackGroupInfo a(int i2) {
            return new TrackGroupInfo(4, 2, null, -1, -1, -1, i2);
        }
    }

    public DashMediaPeriod(int i, com.google.android.exoplayer2.source.dash.k.b bVar, int i2, b.a aVar, int i3, t.a aVar2, long j, com.google.android.exoplayer2.upstream.r rVar, com.google.android.exoplayer2.upstream.b bVar2, g gVar, i.b bVar3) {
        this.o0 = i;
        this.E0 = bVar;
        this.F0 = i2;
        this.p0 = aVar;
        this.q0 = i3;
        this.z0 = aVar2;
        this.r0 = j;
        this.s0 = rVar;
        this.t0 = bVar2;
        this.w0 = gVar;
        this.x0 = new i(bVar, bVar3, bVar2);
        this.D0 = gVar.a(this.B0);
        com.google.android.exoplayer2.source.dash.k.f a2 = bVar.a(i2);
        this.G0 = a2.f5172d;
        Pair<TrackGroupArray, TrackGroupInfo[]> a3 = a(a2.f5171c, this.G0);
        this.u0 = (TrackGroupArray) a3.first;
        this.v0 = (TrackGroupInfo[]) a3.second;
        aVar2.a();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        return this.D0.b(j);
    }

    @Override // com.google.android.exoplayer2.source.r
    public void c() throws IOException {
        this.s0.a();
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        if (this.H0) {
            return C.f4435b;
        }
        this.z0.c();
        this.H0 = true;
        return C.f4435b;
    }

    @Override // com.google.android.exoplayer2.source.r
    public TrackGroupArray e() {
        return this.u0;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long f() {
        return this.D0.f();
    }

    public void g() {
        this.x0.b();
        for (f<b> fVar : this.B0) {
            fVar.a(this);
        }
        this.A0 = null;
        this.z0.b();
    }

    public void a(com.google.android.exoplayer2.source.dash.k.b bVar, int i) {
        h[] hVarArr;
        this.E0 = bVar;
        if (this.F0 != i) {
            t.a aVar = this.z0;
            this.z0 = aVar.a(0, aVar.f5301b.a(i), bVar.a(i).f5170b);
        }
        this.F0 = i;
        this.x0.a(bVar);
        f<b>[] fVarArr = this.B0;
        if (fVarArr != null) {
            for (f<b> fVar : fVarArr) {
                fVar.h().a(bVar, i);
            }
            this.A0.a((r.a) this);
        }
        this.G0 = bVar.a(i).f5172d;
        for (h hVar : this.C0) {
            Iterator<e> it = this.G0.iterator();
            while (true) {
                if (it.hasNext()) {
                    e next = it.next();
                    if (next.a().equals(hVar.b())) {
                        boolean z = true;
                        int a2 = bVar.a() - 1;
                        if (!bVar.f5153d || i != a2) {
                            z = false;
                        }
                        hVar.a(next, z);
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long b() {
        return this.D0.b();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public void c(long j) {
        this.D0.c(j);
    }

    /* renamed from: b */
    public void a(f<b> fVar) {
        this.A0.a((r.a) this);
    }

    private static int[][] b(List<a> list) {
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(list.get(i).f5146a, i);
        }
        int[][] iArr = new int[size];
        boolean[] zArr = new boolean[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (!zArr[i3]) {
                zArr[i3] = true;
                d a2 = a(list.get(i3).e);
                if (a2 == null) {
                    i2++;
                    int[] iArr2 = new int[1];
                    iArr2[0] = i3;
                    iArr[i2] = iArr2;
                } else {
                    String[] split = a2.f5163b.split(",");
                    int[] iArr3 = new int[split.length + 1];
                    iArr3[0] = i3;
                    int i4 = 0;
                    while (i4 < split.length) {
                        int i5 = sparseIntArray.get(Integer.parseInt(split[i4]));
                        zArr[i5] = true;
                        i4++;
                        iArr3[i4] = i5;
                    }
                    i2++;
                    iArr[i2] = iArr3;
                }
            }
        }
        return i2 < size ? (int[][]) Arrays.copyOf(iArr, i2) : iArr;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.d0.f.b
    public synchronized void a(f<b> fVar) {
        i.c remove = this.y0.remove(fVar);
        if (remove != null) {
            remove.a();
        }
    }

    private static boolean b(List<a> list, int[] iArr) {
        for (int i : iArr) {
            List<h> list2 = list.get(i).f5148c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).g.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(r.a aVar, long j) {
        this.A0 = aVar;
        aVar.a((r) this);
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(com.google.android.exoplayer2.trackselection.f[] fVarArr, boolean[] zArr, x[] xVarArr, boolean[] zArr2, long j) {
        int[] a2 = a(fVarArr);
        a(fVarArr, zArr, xVarArr);
        a(fVarArr, xVarArr, a2);
        a(fVarArr, xVarArr, zArr2, j, a2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (x xVar : xVarArr) {
            if (xVar instanceof f) {
                arrayList.add((f) xVar);
            } else if (xVar instanceof h) {
                arrayList2.add((h) xVar);
            }
        }
        this.B0 = a(arrayList.size());
        arrayList.toArray(this.B0);
        this.C0 = new h[arrayList2.size()];
        arrayList2.toArray(this.C0);
        this.D0 = this.w0.a(this.B0);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, boolean z) {
        for (f<b> fVar : this.B0) {
            fVar.a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j) {
        for (f<b> fVar : this.B0) {
            fVar.a(j);
        }
        for (h hVar : this.C0) {
            hVar.a(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j, com.google.android.exoplayer2.y yVar) {
        f<b>[] fVarArr;
        for (f<b> fVar : this.B0) {
            if (fVar.o0 == 2) {
                return fVar.a(j, yVar);
            }
        }
        return j;
    }

    private int[] a(com.google.android.exoplayer2.trackselection.f[] fVarArr) {
        int[] iArr = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] != null) {
                iArr[i] = this.u0.a(fVarArr[i].a());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    private void a(com.google.android.exoplayer2.trackselection.f[] fVarArr, boolean[] zArr, x[] xVarArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (fVarArr[i] == null || !zArr[i]) {
                if (xVarArr[i] instanceof f) {
                    ((f) xVarArr[i]).a(this);
                } else if (xVarArr[i] instanceof f.a) {
                    ((f.a) xVarArr[i]).b();
                }
                xVarArr[i] = null;
            }
        }
    }

    private void a(com.google.android.exoplayer2.trackselection.f[] fVarArr, x[] xVarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < fVarArr.length; i++) {
            if ((xVarArr[i] instanceof m) || (xVarArr[i] instanceof f.a)) {
                int a2 = a(i, iArr);
                if (a2 == -1) {
                    z = xVarArr[i] instanceof m;
                } else {
                    z = (xVarArr[i] instanceof f.a) && ((f.a) xVarArr[i]).o0 == xVarArr[a2];
                }
                if (!z) {
                    if (xVarArr[i] instanceof f.a) {
                        ((f.a) xVarArr[i]).b();
                    }
                    xVarArr[i] = null;
                }
            }
        }
    }

    private void a(com.google.android.exoplayer2.trackselection.f[] fVarArr, x[] xVarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] == null && fVarArr[i] != null) {
                zArr[i] = true;
                TrackGroupInfo trackGroupInfo = this.v0[iArr[i]];
                int i2 = trackGroupInfo.f5108c;
                if (i2 == 0) {
                    xVarArr[i] = a(trackGroupInfo, fVarArr[i], j);
                } else if (i2 == 2) {
                    xVarArr[i] = new h(this.G0.get(trackGroupInfo.f5109d), fVarArr[i].a().a(0), this.E0.f5153d);
                }
            }
        }
        for (int i3 = 0; i3 < fVarArr.length; i3++) {
            if (xVarArr[i3] == null && fVarArr[i3] != null) {
                TrackGroupInfo trackGroupInfo2 = this.v0[iArr[i3]];
                if (trackGroupInfo2.f5108c == 1) {
                    int a2 = a(i3, iArr);
                    if (a2 == -1) {
                        xVarArr[i3] = new m();
                    } else {
                        xVarArr[i3] = ((f) xVarArr[a2]).a(j, trackGroupInfo2.f5107b);
                    }
                }
            }
        }
    }

    private int a(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.v0[i2].e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.v0[i5].f5108c == 0) {
                return i4;
            }
        }
        return -1;
    }

    private static Pair<TrackGroupArray, TrackGroupInfo[]> a(List<a> list, List<e> list2) {
        int[][] b2 = b(list);
        int length = b2.length;
        boolean[] zArr = new boolean[length];
        boolean[] zArr2 = new boolean[length];
        int a2 = a(length, list, b2, zArr, zArr2) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[a2];
        TrackGroupInfo[] trackGroupInfoArr = new TrackGroupInfo[a2];
        a(list2, trackGroupArr, trackGroupInfoArr, a(list, b2, length, zArr, zArr2, trackGroupArr, trackGroupInfoArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), trackGroupInfoArr);
    }

    private static int a(int i, List<a> list, int[][] iArr, boolean[] zArr, boolean[] zArr2) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (b(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            if (a(list, iArr[i3])) {
                zArr2[i3] = true;
                i2++;
            }
        }
        return i2;
    }

    private static int a(List<a> list, int[][] iArr, int i, boolean[] zArr, boolean[] zArr2, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr) {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i5 : iArr2) {
                arrayList.addAll(list.get(i5).f5148c);
            }
            Format[] formatArr = new Format[arrayList.size()];
            for (int i6 = 0; i6 < formatArr.length; i6++) {
                formatArr[i6] = ((h) arrayList.get(i6)).f5179d;
            }
            a aVar = list.get(iArr2[0]);
            int i7 = i3 + 1;
            if (zArr[i4]) {
                i2 = i7 + 1;
            } else {
                i2 = i7;
                i7 = -1;
            }
            if (zArr2[i4]) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            trackGroupArr[i3] = new TrackGroup(formatArr);
            trackGroupInfoArr[i3] = TrackGroupInfo.a(aVar.f5147b, iArr2, i3, i7, i2);
            if (i7 != -1) {
                trackGroupArr[i7] = new TrackGroup(Format.a(aVar.f5146a + ":emsg", n.i0, (String) null, -1, (DrmInitData) null));
                trackGroupInfoArr[i7] = TrackGroupInfo.b(iArr2, i3);
            }
            if (i2 != -1) {
                trackGroupArr[i2] = new TrackGroup(Format.a(aVar.f5146a + ":cea608", n.W, 0, null));
                trackGroupInfoArr[i2] = TrackGroupInfo.a(iArr2, i3);
            }
        }
        return i3;
    }

    private static void a(List<e> list, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr, int i) {
        int i2 = i;
        for (int i3 = 0; i3 < list.size(); i3++) {
            trackGroupArr[i2] = new TrackGroup(Format.a(list.get(i3).a(), n.i0, (String) null, -1, (DrmInitData) null));
            i2++;
            trackGroupInfoArr[i2] = TrackGroupInfo.a(i3);
        }
    }

    private f<b> a(TrackGroupInfo trackGroupInfo, com.google.android.exoplayer2.trackselection.f fVar, long j) {
        int i;
        int[] iArr = new int[2];
        Format[] formatArr = new Format[2];
        boolean z = trackGroupInfo.f != -1;
        if (z) {
            formatArr[0] = this.u0.a(trackGroupInfo.f).a(0);
            iArr[0] = 4;
            i = 1;
        } else {
            i = 0;
        }
        boolean z2 = trackGroupInfo.g != -1;
        if (z2) {
            formatArr[i] = this.u0.a(trackGroupInfo.g).a(0);
            i++;
            iArr[i] = 3;
        }
        if (i < iArr.length) {
            formatArr = (Format[]) Arrays.copyOf(formatArr, i);
            iArr = Arrays.copyOf(iArr, i);
        }
        i.c a2 = (!this.E0.f5153d || !z) ? null : this.x0.a();
        f<b> fVar2 = new f<>(trackGroupInfo.f5107b, iArr, formatArr, this.p0.a(this.s0, this.E0, this.F0, trackGroupInfo.f5106a, fVar, trackGroupInfo.f5107b, this.r0, z, z2, a2), this, this.t0, j, this.q0, this.z0);
        synchronized (this) {
            this.y0.put(fVar2, a2);
        }
        return fVar2;
    }

    private static d a(List<d> list) {
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            if ("urn:mpeg:dash:adaptation-set-switching:2016".equals(dVar.f5162a)) {
                return dVar;
            }
        }
        return null;
    }

    private static boolean a(List<a> list, int[] iArr) {
        for (int i : iArr) {
            List<d> list2 = list.get(i).f5149d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if ("urn:scte:dash:cc:cea-608:2015".equals(list2.get(i2).f5162a)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static f<b>[] a(int i) {
        return new f[i];
    }
}
