package com.google.android.exoplayer2.source.hls;

import android.os.Handler;
import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.e0.d;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.e;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.source.y;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HlsSampleStreamWrapper.java */
/* loaded from: classes.dex */
public final class m implements Loader.a<com.google.android.exoplayer2.source.d0.c>, Loader.d, y, g, w.b {
    private static final String c1 = "HlsSampleStreamWrapper";
    public static final int d1 = -1;
    public static final int e1 = -2;
    public static final int f1 = -3;
    private static final int g1 = 0;
    private static final int h1 = 1;
    private static final int i1 = 2;
    private static final int j1 = 3;
    private boolean E0;
    private boolean G0;
    private boolean I0;
    private boolean J0;
    private int K0;
    private Format L0;
    private boolean M0;
    private TrackGroupArray N0;
    private TrackGroupArray O0;
    private int[] P0;
    private int Q0;
    private boolean R0;
    private long U0;
    private long V0;
    private boolean W0;
    private boolean X0;
    private boolean Y0;
    private boolean Z0;
    private long a1;
    private int b1;
    private final int o0;
    private final c p0;
    private final e q0;
    private final com.google.android.exoplayer2.upstream.b r0;
    private final Format s0;
    private final int t0;
    private final t.a v0;
    private final Loader u0 = new Loader("Loader:HlsSampleStreamWrapper");
    private final e.b w0 = new e.b();
    private int[] D0 = new int[0];
    private int F0 = -1;
    private int H0 = -1;
    private w[] C0 = new w[0];
    private boolean[] T0 = new boolean[0];
    private boolean[] S0 = new boolean[0];
    private final ArrayList<i> x0 = new ArrayList<>();
    private final ArrayList<l> B0 = new ArrayList<>();
    private final Runnable y0 = new a();
    private final Runnable z0 = new b();
    private final Handler A0 = new Handler();

    /* compiled from: HlsSampleStreamWrapper.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.o();
        }
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.p();
        }
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* loaded from: classes.dex */
    public interface c extends y.a<m> {
        void a();

        void a(b.a aVar);
    }

    public m(int i, c cVar, e eVar, com.google.android.exoplayer2.upstream.b bVar, long j, Format format, int i2, t.a aVar) {
        this.o0 = i;
        this.p0 = cVar;
        this.q0 = eVar;
        this.r0 = bVar;
        this.s0 = format;
        this.t0 = i2;
        this.v0 = aVar;
        this.U0 = j;
        this.V0 = j;
    }

    private void k() {
        int length = this.C0.length;
        boolean z = false;
        int i = 0;
        char c2 = 0;
        int i2 = -1;
        while (true) {
            char c3 = 3;
            if (i >= length) {
                break;
            }
            String str = this.C0[i].h().t0;
            if (!n.m(str)) {
                if (n.k(str)) {
                    c3 = 2;
                } else {
                    c3 = n.l(str) ? (char) 1 : (char) 0;
                }
            }
            if (c3 > c2) {
                i2 = i;
                c2 = c3;
            } else if (c3 == c2 && i2 != -1) {
                i2 = -1;
            }
            i++;
        }
        TrackGroup a2 = this.q0.a();
        int i3 = a2.o0;
        this.Q0 = -1;
        this.P0 = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            this.P0[i4] = i4;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i5 = 0; i5 < length; i5++) {
            Format h = this.C0[i5].h();
            if (i5 == i2) {
                Format[] formatArr = new Format[i3];
                for (int i6 = 0; i6 < i3; i6++) {
                    formatArr[i6] = a(a2.a(i6), h, true);
                }
                trackGroupArr[i5] = new TrackGroup(formatArr);
                this.Q0 = i5;
            } else {
                trackGroupArr[i5] = new TrackGroup(a((c2 != 3 || !n.k(h.t0)) ? null : this.s0, h, false));
            }
        }
        this.N0 = new TrackGroupArray(trackGroupArr);
        if (this.O0 == null) {
            z = true;
        }
        com.google.android.exoplayer2.util.a.b(z);
        this.O0 = TrackGroupArray.r0;
    }

    private i l() {
        ArrayList<i> arrayList = this.x0;
        return arrayList.get(arrayList.size() - 1);
    }

    private boolean m() {
        return this.V0 != C.f4435b;
    }

    private void n() {
        int i = this.N0.o0;
        this.P0 = new int[i];
        Arrays.fill(this.P0, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                w[] wVarArr = this.C0;
                if (i3 >= wVarArr.length) {
                    break;
                } else if (a(wVarArr[i3].h(), this.N0.a(i2).a(0))) {
                    this.P0[i2] = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        Iterator<l> it = this.B0.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!this.M0 && this.P0 == null && this.I0) {
            for (w wVar : this.C0) {
                if (wVar.h() == null) {
                    return;
                }
            }
            if (this.N0 != null) {
                n();
                return;
            }
            k();
            this.J0 = true;
            this.p0.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.I0 = true;
        o();
    }

    private void q() {
        for (w wVar : this.C0) {
            wVar.a(this.W0);
        }
        this.W0 = false;
    }

    @Override // com.google.android.exoplayer2.e0.g
    public void a(com.google.android.exoplayer2.e0.m mVar) {
    }

    public void c() throws IOException {
        i();
    }

    @Override // com.google.android.exoplayer2.source.y
    public void c(long j) {
    }

    public void d(long j) {
        this.a1 = j;
        for (w wVar : this.C0) {
            wVar.a(j);
        }
    }

    public TrackGroupArray e() {
        return this.N0;
    }

    @Override // com.google.android.exoplayer2.source.y
    public long f() {
        ArrayList<i> arrayList;
        if (this.Y0) {
            return Long.MIN_VALUE;
        }
        if (m()) {
            return this.V0;
        }
        long j = this.U0;
        i l = l();
        if (!l.f()) {
            l = this.x0.size() > 1 ? this.x0.get(arrayList.size() - 2) : null;
        }
        if (l != null) {
            j = Math.max(j, l.g);
        }
        if (this.I0) {
            for (w wVar : this.C0) {
                j = Math.max(j, wVar.f());
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.d
    public void g() {
        q();
    }

    public void h() {
        if (!this.J0) {
            b(this.U0);
        }
    }

    public void i() throws IOException {
        this.u0.a();
        this.q0.c();
    }

    public void j() {
        if (this.J0) {
            for (w wVar : this.C0) {
                wVar.b();
            }
        }
        this.u0.a(this);
        this.A0.removeCallbacksAndMessages(null);
        this.M0 = true;
        this.B0.clear();
    }

    private boolean e(long j) {
        int length = this.C0.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            w wVar = this.C0[i];
            wVar.m();
            if (wVar.a(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.T0[i] && this.R0)) {
                i++;
            }
        }
        return false;
    }

    public boolean b(long j, boolean z) {
        this.U0 = j;
        if (this.I0 && !z && !m() && e(j)) {
            return false;
        }
        this.V0 = j;
        this.Y0 = false;
        this.x0.clear();
        if (this.u0.c()) {
            this.u0.b();
            return true;
        }
        q();
        return true;
    }

    public void c(int i) {
        int i2 = this.P0[i];
        com.google.android.exoplayer2.util.a.b(this.S0[i2]);
        this.S0[i2] = false;
    }

    public void a(TrackGroupArray trackGroupArray, int i, TrackGroupArray trackGroupArray2) {
        this.J0 = true;
        this.N0 = trackGroupArray;
        this.O0 = trackGroupArray2;
        this.Q0 = i;
        this.p0.a();
    }

    public int a(int i) {
        int i2 = this.P0[i];
        if (i2 == -1) {
            return this.O0.a(this.N0.a(i)) == -1 ? -2 : -3;
        }
        boolean[] zArr = this.S0;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    public boolean b(int i) {
        return this.Y0 || (!m() && this.C0[i].j());
    }

    @Override // com.google.android.exoplayer2.source.y
    public long b() {
        if (m()) {
            return this.V0;
        }
        if (this.Y0) {
            return Long.MIN_VALUE;
        }
        return l().g;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.google.android.exoplayer2.trackselection.f[] r17, boolean[] r18, com.google.android.exoplayer2.source.x[] r19, boolean[] r20, long r21, boolean r23) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.m.a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long, boolean):boolean");
    }

    @Override // com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        long j2;
        i iVar;
        if (this.Y0 || this.u0.c()) {
            return false;
        }
        if (m()) {
            iVar = null;
            j2 = this.V0;
        } else {
            iVar = l();
            j2 = iVar.g;
        }
        this.q0.a(iVar, j, j2, this.w0);
        e.b bVar = this.w0;
        boolean z = bVar.f5239b;
        com.google.android.exoplayer2.source.d0.c cVar = bVar.f5238a;
        b.a aVar = bVar.f5240c;
        bVar.a();
        if (z) {
            this.V0 = C.f4435b;
            this.Y0 = true;
            return true;
        } else if (cVar == null) {
            if (aVar != null) {
                this.p0.a(aVar);
            }
            return false;
        } else {
            if (a(cVar)) {
                this.V0 = C.f4435b;
                i iVar2 = (i) cVar;
                iVar2.a(this);
                this.x0.add(iVar2);
            }
            this.v0.a(cVar.f5094a, cVar.f5095b, this.o0, cVar.f5096c, cVar.f5097d, cVar.e, cVar.f, cVar.g, this.u0.a(cVar, this, this.t0));
            return true;
        }
    }

    private static d b(int i, int i2) {
        Log.w(c1, "Unmapped track with id " + i + " of type " + i2);
        return new d();
    }

    public void a(long j, boolean z) {
        if (this.I0) {
            int length = this.C0.length;
            for (int i = 0; i < length; i++) {
                this.C0[i].b(j, z, this.S0[i]);
            }
        }
    }

    public void a(boolean z) {
        this.q0.a(z);
    }

    public boolean a(b.a aVar, boolean z) {
        return this.q0.a(aVar, z);
    }

    public int a(int i, l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (m()) {
            return -3;
        }
        if (!this.x0.isEmpty()) {
            int i2 = 0;
            while (i2 < this.x0.size() - 1 && a(this.x0.get(i2))) {
                i2++;
            }
            if (i2 > 0) {
                b0.a((List) this.x0, 0, i2);
            }
            i iVar = this.x0.get(0);
            Format format = iVar.f5096c;
            if (!format.equals(this.L0)) {
                this.v0.a(this.o0, format, iVar.f5097d, iVar.e, iVar.f);
            }
            this.L0 = format;
        }
        return this.C0[i].a(lVar, decoderInputBuffer, z, this.Y0, this.U0);
    }

    public int a(int i, long j) {
        if (m()) {
            return 0;
        }
        w wVar = this.C0[i];
        if (this.Y0 && j > wVar.f()) {
            return wVar.a();
        }
        int a2 = wVar.a(j, true, true);
        if (a2 == -1) {
            return 0;
        }
        return a2;
    }

    public void a(com.google.android.exoplayer2.source.d0.c cVar, long j, long j2) {
        this.q0.a(cVar);
        this.v0.b(cVar.f5094a, cVar.f5095b, this.o0, cVar.f5096c, cVar.f5097d, cVar.e, cVar.f, cVar.g, j, j2, cVar.c());
        if (!this.J0) {
            b(this.U0);
        } else {
            this.p0.a((c) this);
        }
    }

    public void a(com.google.android.exoplayer2.source.d0.c cVar, long j, long j2, boolean z) {
        this.v0.a(cVar.f5094a, cVar.f5095b, this.o0, cVar.f5096c, cVar.f5097d, cVar.e, cVar.f, cVar.g, j, j2, cVar.c());
        if (!z) {
            q();
            if (this.K0 > 0) {
                this.p0.a((c) this);
            }
        }
    }

    public int a(com.google.android.exoplayer2.source.d0.c cVar, long j, long j2, IOException iOException) {
        boolean z;
        long c2 = cVar.c();
        boolean a2 = a(cVar);
        if (this.q0.a(cVar, !a2 || c2 == 0, iOException)) {
            if (a2) {
                ArrayList<i> arrayList = this.x0;
                com.google.android.exoplayer2.util.a.b(arrayList.remove(arrayList.size() - 1) == cVar);
                if (this.x0.isEmpty()) {
                    this.V0 = this.U0;
                }
            }
            z = true;
        } else {
            z = false;
        }
        this.v0.a(cVar.f5094a, cVar.f5095b, this.o0, cVar.f5096c, cVar.f5097d, cVar.e, cVar.f, cVar.g, j, j2, cVar.c(), iOException, z);
        if (!z) {
            return iOException instanceof ParserException ? 3 : 0;
        }
        if (!this.J0) {
            b(this.U0);
            return 2;
        }
        this.p0.a((c) this);
        return 2;
    }

    public void a(int i, boolean z, boolean z2) {
        if (!z2) {
            this.E0 = false;
            this.G0 = false;
        }
        this.b1 = i;
        for (w wVar : this.C0) {
            wVar.c(i);
        }
        if (z) {
            for (w wVar2 : this.C0) {
                wVar2.n();
            }
        }
    }

    @Override // com.google.android.exoplayer2.e0.g
    public o a(int i, int i2) {
        w[] wVarArr = this.C0;
        int length = wVarArr.length;
        boolean z = false;
        if (i2 == 1) {
            int i3 = this.F0;
            if (i3 != -1) {
                if (this.E0) {
                    return this.D0[i3] == i ? wVarArr[i3] : b(i, i2);
                }
                this.E0 = true;
                this.D0[i3] = i;
                return wVarArr[i3];
            } else if (this.Z0) {
                return b(i, i2);
            }
        } else if (i2 == 2) {
            int i4 = this.H0;
            if (i4 != -1) {
                if (this.G0) {
                    return this.D0[i4] == i ? wVarArr[i4] : b(i, i2);
                }
                this.G0 = true;
                this.D0[i4] = i;
                return wVarArr[i4];
            } else if (this.Z0) {
                return b(i, i2);
            }
        } else {
            for (int i5 = 0; i5 < length; i5++) {
                if (this.D0[i5] == i) {
                    return this.C0[i5];
                }
            }
            if (this.Z0) {
                return b(i, i2);
            }
        }
        w wVar = new w(this.r0);
        wVar.c(this.b1);
        wVar.a(this.a1);
        wVar.a(this);
        int i6 = length + 1;
        this.D0 = Arrays.copyOf(this.D0, i6);
        this.D0[length] = i;
        this.C0 = (w[]) Arrays.copyOf(this.C0, i6);
        this.C0[length] = wVar;
        this.T0 = Arrays.copyOf(this.T0, i6);
        boolean[] zArr = this.T0;
        if (i2 == 1 || i2 == 2) {
            z = true;
        }
        zArr[length] = z;
        this.R0 |= this.T0[length];
        if (i2 == 1) {
            this.E0 = true;
            this.F0 = length;
        } else if (i2 == 2) {
            this.G0 = true;
            this.H0 = length;
        }
        this.S0 = Arrays.copyOf(this.S0, i6);
        return wVar;
    }

    @Override // com.google.android.exoplayer2.e0.g
    public void a() {
        this.Z0 = true;
        this.A0.post(this.z0);
    }

    @Override // com.google.android.exoplayer2.source.w.b
    public void a(Format format) {
        this.A0.post(this.y0);
    }

    private void a(x[] xVarArr) {
        this.B0.clear();
        for (x xVar : xVarArr) {
            if (xVar != null) {
                this.B0.add((l) xVar);
            }
        }
    }

    private boolean a(i iVar) {
        int i = iVar.j;
        int length = this.C0.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.S0[i2] && this.C0[i2].k() == i) {
                return false;
            }
        }
        return true;
    }

    private static Format a(Format format, Format format2, boolean z) {
        if (format == null) {
            return format2;
        }
        int i = z ? format.p0 : -1;
        String a2 = b0.a(format.q0, n.f(format2.t0));
        String d2 = n.d(a2);
        if (d2 == null) {
            d2 = format2.t0;
        }
        return format2.a(format.o0, d2, a2, i, format.y0, format.z0, format.L0, format.M0);
    }

    private static boolean a(com.google.android.exoplayer2.source.d0.c cVar) {
        return cVar instanceof i;
    }

    private static boolean a(Format format, Format format2) {
        String str = format.t0;
        String str2 = format2.t0;
        int f = n.f(str);
        if (f != 3) {
            return f == n.f(str2);
        }
        if (!b0.a((Object) str, (Object) str2)) {
            return false;
        }
        return (!n.W.equals(str) && !n.X.equals(str)) || format.N0 == format2.N0;
    }
}
