package com.google.android.exoplayer2.source.d0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.source.d0.g;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.source.y;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.b0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ChunkSampleStream.java */
/* loaded from: classes.dex */
public class f<T extends g> implements x, y, Loader.a<c>, Loader.d {
    private static final String J0 = "ChunkSampleStream";
    private final w A0;
    private final w[] B0;
    private final com.google.android.exoplayer2.source.d0.b C0;
    private Format D0;
    @Nullable
    private b<T> E0;
    private long F0;
    private long G0;
    long H0;
    boolean I0;
    public final int o0;
    private final int[] p0;
    private final Format[] q0;
    private final boolean[] r0;
    private final T s0;
    private final y.a<f<T>> t0;
    private final t.a u0;
    private final int v0;
    private final Loader w0 = new Loader("Loader:ChunkSampleStream");
    private final e x0 = new e();
    private final ArrayList<com.google.android.exoplayer2.source.d0.a> y0 = new ArrayList<>();
    private final List<com.google.android.exoplayer2.source.d0.a> z0 = Collections.unmodifiableList(this.y0);

    /* compiled from: ChunkSampleStream.java */
    /* loaded from: classes.dex */
    public final class a implements x {
        public final f<T> o0;
        private final w p0;
        private final int q0;
        private boolean r0;

        public a(f<T> fVar, w wVar, int i) {
            this.o0 = fVar;
            this.p0 = wVar;
            this.q0 = i;
        }

        private void c() {
            if (!this.r0) {
                f.this.u0.a(f.this.p0[this.q0], f.this.q0[this.q0], 0, (Object) null, f.this.G0);
                this.r0 = true;
            }
        }

        @Override // com.google.android.exoplayer2.source.x
        public int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            if (f.this.i()) {
                return -3;
            }
            w wVar = this.p0;
            f fVar = f.this;
            int a2 = wVar.a(lVar, decoderInputBuffer, z, fVar.I0, fVar.H0);
            if (a2 == -4) {
                c();
            }
            return a2;
        }

        @Override // com.google.android.exoplayer2.source.x
        public void a() throws IOException {
        }

        public void b() {
            com.google.android.exoplayer2.util.a.b(f.this.r0[this.q0]);
            f.this.r0[this.q0] = false;
        }

        @Override // com.google.android.exoplayer2.source.x
        public int d(long j) {
            int i;
            if (!f.this.I0 || j <= this.p0.f()) {
                i = this.p0.a(j, true, true);
                if (i == -1) {
                    i = 0;
                }
            } else {
                i = this.p0.a();
            }
            if (i > 0) {
                c();
            }
            return i;
        }

        @Override // com.google.android.exoplayer2.source.x
        public boolean isReady() {
            f fVar = f.this;
            return fVar.I0 || (!fVar.i() && this.p0.j());
        }
    }

    /* compiled from: ChunkSampleStream.java */
    /* loaded from: classes.dex */
    public interface b<T extends g> {
        void a(f<T> fVar);
    }

    public f(int i, int[] iArr, Format[] formatArr, T t, y.a<f<T>> aVar, com.google.android.exoplayer2.upstream.b bVar, long j, int i2, t.a aVar2) {
        this.o0 = i;
        this.p0 = iArr;
        this.q0 = formatArr;
        this.s0 = t;
        this.t0 = aVar;
        this.u0 = aVar2;
        this.v0 = i2;
        int i3 = 0;
        int length = iArr == null ? 0 : iArr.length;
        this.B0 = new w[length];
        this.r0 = new boolean[length];
        int i4 = length + 1;
        int[] iArr2 = new int[i4];
        w[] wVarArr = new w[i4];
        this.A0 = new w(bVar);
        iArr2[0] = i;
        wVarArr[0] = this.A0;
        while (i3 < length) {
            w wVar = new w(bVar);
            this.B0[i3] = wVar;
            int i5 = i3 + 1;
            wVarArr[i5] = wVar;
            iArr2[i5] = iArr[i3];
            i3 = i5;
        }
        this.C0 = new com.google.android.exoplayer2.source.d0.b(iArr2, wVarArr);
        this.F0 = j;
        this.G0 = j;
    }

    private com.google.android.exoplayer2.source.d0.a k() {
        ArrayList<com.google.android.exoplayer2.source.d0.a> arrayList = this.y0;
        return arrayList.get(arrayList.size() - 1);
    }

    @Override // com.google.android.exoplayer2.source.y
    public long f() {
        if (this.I0) {
            return Long.MIN_VALUE;
        }
        if (i()) {
            return this.F0;
        }
        long j = this.G0;
        com.google.android.exoplayer2.source.d0.a k = k();
        if (!k.f()) {
            if (this.y0.size() > 1) {
                ArrayList<com.google.android.exoplayer2.source.d0.a> arrayList = this.y0;
                k = arrayList.get(arrayList.size() - 2);
            } else {
                k = null;
            }
        }
        if (k != null) {
            j = Math.max(j, k.g);
        }
        return Math.max(j, this.A0.f());
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.d
    public void g() {
        this.A0.l();
        for (w wVar : this.B0) {
            wVar.l();
        }
        b<T> bVar = this.E0;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public T h() {
        return this.s0;
    }

    boolean i() {
        return this.F0 != C.f4435b;
    }

    @Override // com.google.android.exoplayer2.source.x
    public boolean isReady() {
        return this.I0 || (!i() && this.A0.j());
    }

    public void j() {
        a((b) null);
    }

    @Override // com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        long j2;
        com.google.android.exoplayer2.source.d0.a aVar;
        boolean z = false;
        if (this.I0 || this.w0.c()) {
            return false;
        }
        boolean i = i();
        if (i) {
            aVar = null;
            j2 = this.F0;
        } else {
            aVar = k();
            j2 = aVar.g;
        }
        this.s0.a(aVar, j, j2, this.x0);
        e eVar = this.x0;
        boolean z2 = eVar.f5103b;
        c cVar = eVar.f5102a;
        eVar.a();
        if (z2) {
            this.F0 = C.f4435b;
            this.I0 = true;
            return true;
        } else if (cVar == null) {
            return false;
        } else {
            if (a(cVar)) {
                com.google.android.exoplayer2.source.d0.a aVar2 = (com.google.android.exoplayer2.source.d0.a) cVar;
                if (i) {
                    if (aVar2.f == this.F0) {
                        z = true;
                    }
                    this.H0 = z ? Long.MIN_VALUE : this.F0;
                    this.F0 = C.f4435b;
                }
                aVar2.a(this.C0);
                this.y0.add(aVar2);
            }
            this.u0.a(cVar.f5094a, cVar.f5095b, this.o0, cVar.f5096c, cVar.f5097d, cVar.e, cVar.f, cVar.g, this.w0.a(cVar, this, this.v0));
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.source.y
    public void c(long j) {
        int size;
        int a2;
        if (!this.w0.c() && !i() && (size = this.y0.size()) > (a2 = this.s0.a(j, this.z0))) {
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
                long j2 = k().g;
                com.google.android.exoplayer2.source.d0.a b2 = b(a2);
                if (this.y0.isEmpty()) {
                    this.F0 = this.G0;
                }
                this.I0 = false;
                this.u0.a(this.o0, b2.f, j2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.x
    public int d(long j) {
        int i = 0;
        if (i()) {
            return 0;
        }
        if (!this.I0 || j <= this.A0.f()) {
            int a2 = this.A0.a(j, true, true);
            if (a2 != -1) {
                i = a2;
            }
        } else {
            i = this.A0.a();
        }
        if (i > 0) {
            a(this.A0.g(), i);
        }
        return i;
    }

    public void a(long j, boolean z) {
        int d2 = this.A0.d();
        this.A0.b(j, z, true);
        int d3 = this.A0.d();
        if (d3 > d2) {
            long e = this.A0.e();
            int i = 0;
            while (true) {
                w[] wVarArr = this.B0;
                if (i < wVarArr.length) {
                    wVarArr[i].b(e, z, this.r0[i]);
                    i++;
                } else {
                    a(d3);
                    return;
                }
            }
        }
    }

    private void d(int i) {
        com.google.android.exoplayer2.source.d0.a aVar = this.y0.get(i);
        Format format = aVar.f5096c;
        if (!format.equals(this.D0)) {
            this.u0.a(this.o0, format, aVar.f5097d, aVar.e, aVar.f);
        }
        this.D0 = format;
    }

    private boolean c(int i) {
        int g;
        com.google.android.exoplayer2.source.d0.a aVar = this.y0.get(i);
        if (this.A0.g() > aVar.a(0)) {
            return true;
        }
        int i2 = 0;
        do {
            w[] wVarArr = this.B0;
            if (i2 >= wVarArr.length) {
                return false;
            }
            g = wVarArr[i2].g();
            i2++;
        } while (g <= aVar.a(i2));
        return true;
    }

    public f<T>.a a(long j, int i) {
        for (int i2 = 0; i2 < this.B0.length; i2++) {
            if (this.p0[i2] == i) {
                com.google.android.exoplayer2.util.a.b(!this.r0[i2]);
                this.r0[i2] = true;
                this.B0[i2].m();
                this.B0[i2].a(j, true, true);
                return new a(this, this.B0[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    public long a(long j, com.google.android.exoplayer2.y yVar) {
        return this.s0.a(j, yVar);
    }

    public void a(long j) {
        boolean z;
        w[] wVarArr;
        this.G0 = j;
        this.A0.m();
        if (i()) {
            z = false;
        } else {
            com.google.android.exoplayer2.source.d0.a aVar = null;
            int i = 0;
            while (true) {
                if (i >= this.y0.size()) {
                    break;
                }
                com.google.android.exoplayer2.source.d0.a aVar2 = this.y0.get(i);
                int i2 = (aVar2.f > j ? 1 : (aVar2.f == j ? 0 : -1));
                if (i2 == 0 && aVar2.j == C.f4435b) {
                    aVar = aVar2;
                    break;
                } else if (i2 > 0) {
                    break;
                } else {
                    i++;
                }
            }
            if (aVar != null) {
                z = this.A0.b(aVar.a(0));
                this.H0 = Long.MIN_VALUE;
            } else {
                z = this.A0.a(j, true, (j > b() ? 1 : (j == b() ? 0 : -1)) < 0) != -1;
                this.H0 = this.G0;
            }
        }
        if (z) {
            for (w wVar : this.B0) {
                wVar.m();
                wVar.a(j, true, false);
            }
            return;
        }
        this.F0 = j;
        this.I0 = false;
        this.y0.clear();
        if (this.w0.c()) {
            this.w0.b();
            return;
        }
        this.A0.l();
        for (w wVar2 : this.B0) {
            wVar2.l();
        }
    }

    @Override // com.google.android.exoplayer2.source.y
    public long b() {
        if (i()) {
            return this.F0;
        }
        if (this.I0) {
            return Long.MIN_VALUE;
        }
        return k().g;
    }

    private int b(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.y0.size()) {
                return this.y0.size() - 1;
            }
        } while (this.y0.get(i2).a(0) <= i);
        return i2 - 1;
    }

    private com.google.android.exoplayer2.source.d0.a b(int i) {
        com.google.android.exoplayer2.source.d0.a aVar = this.y0.get(i);
        ArrayList<com.google.android.exoplayer2.source.d0.a> arrayList = this.y0;
        b0.a((List) arrayList, i, arrayList.size());
        int i2 = 0;
        this.A0.a(aVar.a(0));
        while (true) {
            w[] wVarArr = this.B0;
            if (i2 >= wVarArr.length) {
                return aVar;
            }
            w wVar = wVarArr[i2];
            i2++;
            wVar.a(aVar.a(i2));
        }
    }

    public void a(@Nullable b<T> bVar) {
        this.E0 = bVar;
        this.A0.b();
        for (w wVar : this.B0) {
            wVar.b();
        }
        this.w0.a(this);
    }

    @Override // com.google.android.exoplayer2.source.x
    public void a() throws IOException {
        this.w0.a();
        if (!this.w0.c()) {
            this.s0.a();
        }
    }

    @Override // com.google.android.exoplayer2.source.x
    public int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (i()) {
            return -3;
        }
        int a2 = this.A0.a(lVar, decoderInputBuffer, z, this.I0, this.H0);
        if (a2 == -4) {
            a(this.A0.g(), 1);
        }
        return a2;
    }

    public void a(c cVar, long j, long j2) {
        this.s0.a(cVar);
        this.u0.b(cVar.f5094a, cVar.f5095b, this.o0, cVar.f5096c, cVar.f5097d, cVar.e, cVar.f, cVar.g, j, j2, cVar.c());
        this.t0.a(this);
    }

    public void a(c cVar, long j, long j2, boolean z) {
        this.u0.a(cVar.f5094a, cVar.f5095b, this.o0, cVar.f5096c, cVar.f5097d, cVar.e, cVar.f, cVar.g, j, j2, cVar.c());
        if (!z) {
            this.A0.l();
            for (w wVar : this.B0) {
                wVar.l();
            }
            this.t0.a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(com.google.android.exoplayer2.source.d0.c r24, long r25, long r27, java.io.IOException r29) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            long r17 = r24.c()
            boolean r2 = r23.a(r24)
            java.util.ArrayList<com.google.android.exoplayer2.source.d0.a> r3 = r0.y0
            int r3 = r3.size()
            r4 = 1
            int r3 = r3 - r4
            r21 = 0
            r5 = 0
            int r7 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x0027
            if (r2 == 0) goto L_0x0027
            boolean r5 = r0.c(r3)
            if (r5 != 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r5 = 0
            goto L_0x0028
        L_0x0027:
            r5 = 1
        L_0x0028:
            T extends com.google.android.exoplayer2.source.d0.g r6 = r0.s0
            r15 = r29
            boolean r6 = r6.a(r1, r5, r15)
            if (r6 == 0) goto L_0x0059
            if (r5 != 0) goto L_0x003c
            java.lang.String r2 = "ChunkSampleStream"
            java.lang.String r3 = "Ignoring attempt to cancel non-cancelable load."
            android.util.Log.w(r2, r3)
            goto L_0x0059
        L_0x003c:
            if (r2 == 0) goto L_0x0056
            com.google.android.exoplayer2.source.d0.a r2 = r0.b(r3)
            if (r2 != r1) goto L_0x0046
            r2 = 1
            goto L_0x0047
        L_0x0046:
            r2 = 0
        L_0x0047:
            com.google.android.exoplayer2.util.a.b(r2)
            java.util.ArrayList<com.google.android.exoplayer2.source.d0.a> r2 = r0.y0
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0056
            long r2 = r0.G0
            r0.F0 = r2
        L_0x0056:
            r22 = 1
            goto L_0x005b
        L_0x0059:
            r22 = 0
        L_0x005b:
            com.google.android.exoplayer2.source.t$a r2 = r0.u0
            com.google.android.exoplayer2.upstream.DataSpec r3 = r1.f5094a
            int r4 = r1.f5095b
            int r5 = r0.o0
            com.google.android.exoplayer2.Format r6 = r1.f5096c
            int r7 = r1.f5097d
            java.lang.Object r8 = r1.e
            long r9 = r1.f
            long r11 = r1.g
            r13 = r25
            r15 = r27
            r19 = r29
            r20 = r22
            r2.a(r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17, r19, r20)
            if (r22 == 0) goto L_0x0081
            com.google.android.exoplayer2.source.y$a<com.google.android.exoplayer2.source.d0.f<T extends com.google.android.exoplayer2.source.d0.g>> r1 = r0.t0
            r1.a(r0)
            r1 = 2
            return r1
        L_0x0081:
            return r21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.d0.f.a(com.google.android.exoplayer2.source.d0.c, long, long, java.io.IOException):int");
    }

    private boolean a(c cVar) {
        return cVar instanceof com.google.android.exoplayer2.source.d0.a;
    }

    private void a(int i) {
        int b2 = b(i, 0);
        if (b2 > 0) {
            b0.a((List) this.y0, 0, b2);
        }
    }

    private void a(int i, int i2) {
        int b2 = b(i - i2, 0);
        int b3 = i2 == 1 ? b2 : b(i - 1, b2);
        while (b2 <= b3) {
            d(b2);
            b2++;
        }
    }
}
