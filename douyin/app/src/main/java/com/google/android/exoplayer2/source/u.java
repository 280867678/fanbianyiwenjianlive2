package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;

/* compiled from: MergingMediaPeriod.java */
/* loaded from: classes.dex */
final class u implements r, r.a {
    public final r[] o0;
    private final g q0;
    private r.a s0;
    private TrackGroupArray t0;
    private r[] u0;
    private y v0;
    private final ArrayList<r> r0 = new ArrayList<>();
    private final IdentityHashMap<x, Integer> p0 = new IdentityHashMap<>();

    public u(g gVar, r... rVarArr) {
        this.q0 = gVar;
        this.o0 = rVarArr;
        this.v0 = gVar.a(new y[0]);
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        if (this.r0.isEmpty()) {
            return this.v0.b(j);
        }
        int size = this.r0.size();
        for (int i = 0; i < size; i++) {
            this.r0.get(i).b(j);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void c() throws IOException {
        for (r rVar : this.o0) {
            rVar.c();
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        r[] rVarArr;
        long d2 = this.o0[0].d();
        int i = 1;
        while (true) {
            r[] rVarArr2 = this.o0;
            if (i >= rVarArr2.length) {
                if (d2 != C.f4435b) {
                    for (r rVar : this.u0) {
                        if (rVar != this.o0[0] && rVar.a(d2) != d2) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                }
                return d2;
            } else if (rVarArr2[i].d() == C.f4435b) {
                i++;
            } else {
                throw new IllegalStateException("Child reported discontinuity.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public TrackGroupArray e() {
        return this.t0;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long f() {
        return this.v0.f();
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(r.a aVar, long j) {
        this.s0 = aVar;
        Collections.addAll(this.r0, this.o0);
        for (r rVar : this.o0) {
            rVar.a(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public void c(long j) {
        this.v0.c(j);
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long b() {
        return this.v0.b();
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(f[] fVarArr, boolean[] zArr, x[] xVarArr, boolean[] zArr2, long j) {
        int[] iArr = new int[fVarArr.length];
        int[] iArr2 = new int[fVarArr.length];
        for (int i = 0; i < fVarArr.length; i++) {
            iArr[i] = xVarArr[i] == null ? -1 : this.p0.get(xVarArr[i]).intValue();
            iArr2[i] = -1;
            if (fVarArr[i] != null) {
                TrackGroup a2 = fVarArr[i].a();
                int i2 = 0;
                while (true) {
                    r[] rVarArr = this.o0;
                    if (i2 >= rVarArr.length) {
                        break;
                    } else if (rVarArr[i2].e().a(a2) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.p0.clear();
        x[] xVarArr2 = new x[fVarArr.length];
        x[] xVarArr3 = new x[fVarArr.length];
        f[] fVarArr2 = new f[fVarArr.length];
        ArrayList arrayList = new ArrayList(this.o0.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.o0.length) {
            for (int i4 = 0; i4 < fVarArr.length; i4++) {
                f fVar = null;
                xVarArr3[i4] = iArr[i4] == i3 ? xVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    fVar = fVarArr[i4];
                }
                fVarArr2[i4] = fVar;
            }
            long a3 = this.o0[i3].a(fVarArr2, zArr, xVarArr3, zArr2, j2);
            if (i3 == 0) {
                j2 = a3;
            } else if (a3 != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i5 = 0; i5 < fVarArr.length; i5++) {
                boolean z2 = true;
                if (iArr2[i5] == i3) {
                    a.b(xVarArr3[i5] != null);
                    xVarArr2[i5] = xVarArr3[i5];
                    this.p0.put(xVarArr3[i5], Integer.valueOf(i3));
                    z = true;
                } else if (iArr[i5] == i3) {
                    if (xVarArr3[i5] != null) {
                        z2 = false;
                    }
                    a.b(z2);
                }
            }
            if (z) {
                arrayList.add(this.o0[i3]);
            }
            i3++;
            arrayList = arrayList;
            fVarArr2 = fVarArr2;
        }
        System.arraycopy(xVarArr2, 0, xVarArr, 0, xVarArr2.length);
        this.u0 = new r[arrayList.size()];
        arrayList.toArray(this.u0);
        this.v0 = this.q0.a(this.u0);
        return j2;
    }

    /* renamed from: b */
    public void a(r rVar) {
        this.s0.a((r.a) this);
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, boolean z) {
        for (r rVar : this.u0) {
            rVar.a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j) {
        long a2 = this.u0[0].a(j);
        int i = 1;
        while (true) {
            r[] rVarArr = this.u0;
            if (i >= rVarArr.length) {
                return a2;
            }
            if (rVarArr[i].a(a2) == a2) {
                i++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j, y yVar) {
        return this.u0[0].a(j, yVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.r.a
    public void a(r rVar) {
        this.r0.remove(rVar);
        if (this.r0.isEmpty()) {
            int i = 0;
            for (r rVar2 : this.o0) {
                i += rVar2.e().o0;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i];
            r[] rVarArr = this.o0;
            int length = rVarArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                TrackGroupArray e = rVarArr[i2].e();
                int i4 = e.o0;
                for (int i5 = 0; i5 < i4; i5++) {
                    i3++;
                    trackGroupArr[i3] = e.a(i5);
                }
                i2++;
                i3 = i3;
            }
            this.t0 = new TrackGroupArray(trackGroupArr);
            this.s0.a((r) this);
        }
    }
}
