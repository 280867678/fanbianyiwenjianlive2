package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.y;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: ExtractorMediaPeriod.java */
/* loaded from: classes.dex */
final class n implements r, g, Loader.a<c>, Loader.d, w.b {
    private static final long a1 = 10000;
    @Nullable
    private r.a C0;
    private m D0;
    private boolean G0;
    private boolean H0;
    private int I0;
    private boolean J0;
    private boolean K0;
    private boolean L0;
    private int M0;
    private TrackGroupArray N0;
    private boolean[] P0;
    private boolean[] Q0;
    private boolean[] R0;
    private boolean S0;
    private long U0;
    private boolean W0;
    private int X0;
    private boolean Y0;
    private boolean Z0;
    private final Uri o0;
    private final h p0;
    private final int q0;
    private final t.a r0;
    private final e s0;
    private final com.google.android.exoplayer2.upstream.b t0;
    @Nullable
    private final String u0;
    private final long v0;
    private final d x0;
    private final Loader w0 = new Loader("Loader:ExtractorMediaPeriod");
    private final com.google.android.exoplayer2.util.f y0 = new com.google.android.exoplayer2.util.f();
    private final Runnable z0 = new a();
    private final Runnable A0 = new b();
    private final Handler B0 = new Handler();
    private int[] F0 = new int[0];
    private w[] E0 = new w[0];
    private long V0 = C.f4435b;
    private long T0 = -1;
    private long O0 = C.f4435b;

    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.m();
        }
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!n.this.Z0) {
                n.this.C0.a((r.a) n.this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    public final class c implements Loader.c {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f5269a;

        /* renamed from: b  reason: collision with root package name */
        private final h f5270b;

        /* renamed from: c  reason: collision with root package name */
        private final d f5271c;

        /* renamed from: d  reason: collision with root package name */
        private final com.google.android.exoplayer2.util.f f5272d;
        private volatile boolean f;
        private long h;
        private DataSpec i;
        private long k;
        private final l e = new l();
        private boolean g = true;
        private long j = -1;

        public c(Uri uri, h hVar, d dVar, com.google.android.exoplayer2.util.f fVar) {
            this.f5269a = (Uri) com.google.android.exoplayer2.util.a.a(uri);
            this.f5270b = (h) com.google.android.exoplayer2.util.a.a(hVar);
            this.f5271c = (d) com.google.android.exoplayer2.util.a.a(dVar);
            this.f5272d = fVar;
        }

        public void a(long j, long j2) {
            this.e.f4640a = j;
            this.h = j2;
            this.g = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.c
        public void b() {
            this.f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.c
        public void a() throws IOException, InterruptedException {
            Throwable th;
            int i = 0;
            while (i == 0 && !this.f) {
                com.google.android.exoplayer2.e0.b bVar = null;
                try {
                    long j = this.e.f4640a;
                    this.i = new DataSpec(this.f5269a, j, -1L, n.this.u0);
                    this.j = this.f5270b.a(this.i);
                    if (this.j != -1) {
                        this.j += j;
                    }
                    bVar = new com.google.android.exoplayer2.e0.b(this.f5270b, j, this.j);
                    try {
                        com.google.android.exoplayer2.e0.e a2 = this.f5271c.a(bVar, this.f5270b.c());
                        if (this.g) {
                            a2.a(j, this.h);
                            this.g = false;
                        }
                        while (i == 0 && !this.f) {
                            this.f5272d.a();
                            i = a2.a(bVar, this.e);
                            if (bVar.getPosition() > n.this.v0 + j) {
                                j = bVar.getPosition();
                                this.f5272d.b();
                                n.this.B0.post(n.this.A0);
                            }
                        }
                        if (i == 1) {
                            i = 0;
                        } else {
                            this.e.f4640a = bVar.getPosition();
                            this.k = this.e.f4640a - this.i.f5502c;
                        }
                        b0.a(this.f5270b);
                    } catch (Throwable th2) {
                        th = th2;
                        if (!(i == 1 || bVar == null)) {
                            this.e.f4640a = bVar.getPosition();
                            this.k = this.e.f4640a - this.i.f5502c;
                        }
                        b0.a(this.f5270b);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    public interface e {
        void a(long j, boolean z);
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    private final class f implements x {
        private final int o0;

        public f(int i) {
            this.o0 = i;
        }

        @Override // com.google.android.exoplayer2.source.x
        public int d(long j) {
            return n.this.a(this.o0, j);
        }

        @Override // com.google.android.exoplayer2.source.x
        public boolean isReady() {
            return n.this.a(this.o0);
        }

        @Override // com.google.android.exoplayer2.source.x
        public void a() throws IOException {
            n.this.h();
        }

        @Override // com.google.android.exoplayer2.source.x
        public int a(com.google.android.exoplayer2.l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            return n.this.a(this.o0, lVar, decoderInputBuffer, z);
        }
    }

    public n(Uri uri, h hVar, com.google.android.exoplayer2.e0.e[] eVarArr, int i, t.a aVar, e eVar, com.google.android.exoplayer2.upstream.b bVar, @Nullable String str, int i2) {
        this.o0 = uri;
        this.p0 = hVar;
        this.q0 = i;
        this.r0 = aVar;
        this.s0 = eVar;
        this.t0 = bVar;
        this.u0 = str;
        this.v0 = i2;
        this.x0 = new d(eVarArr, this);
        this.I0 = i == -1 ? 3 : i;
        aVar.a();
    }

    private int j() {
        int i = 0;
        for (w wVar : this.E0) {
            i += wVar.i();
        }
        return i;
    }

    private long k() {
        long j = Long.MIN_VALUE;
        for (w wVar : this.E0) {
            j = Math.max(j, wVar.f());
        }
        return j;
    }

    private boolean l() {
        return this.V0 != C.f4435b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (!(this.Z0 || this.H0 || this.D0 == null || !this.G0)) {
            for (w wVar : this.E0) {
                if (wVar.h() == null) {
                    return;
                }
            }
            this.y0.b();
            int length = this.E0.length;
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            this.Q0 = new boolean[length];
            this.P0 = new boolean[length];
            this.R0 = new boolean[length];
            this.O0 = this.D0.b();
            int i = 0;
            while (true) {
                boolean z = true;
                if (i >= length) {
                    break;
                }
                Format h = this.E0[i].h();
                trackGroupArr[i] = new TrackGroup(h);
                String str = h.t0;
                if (!com.google.android.exoplayer2.util.n.m(str) && !com.google.android.exoplayer2.util.n.k(str)) {
                    z = false;
                }
                this.Q0[i] = z;
                this.S0 = z | this.S0;
                i++;
            }
            this.N0 = new TrackGroupArray(trackGroupArr);
            if (this.q0 == -1 && this.T0 == -1 && this.D0.b() == C.f4435b) {
                this.I0 = 6;
            }
            this.H0 = true;
            this.s0.a(this.O0, this.D0.a());
            this.C0.a((r) this);
        }
    }

    private void n() {
        c cVar = new c(this.o0, this.p0, this.x0, this.y0);
        if (this.H0) {
            com.google.android.exoplayer2.util.a.b(l());
            long j = this.O0;
            if (j == C.f4435b || this.V0 < j) {
                cVar.a(this.D0.b(this.V0).f4641a.f4646b, this.V0);
                this.V0 = C.f4435b;
            } else {
                this.Y0 = true;
                this.V0 = C.f4435b;
                return;
            }
        }
        this.X0 = j();
        this.r0.a(cVar.i, 1, -1, null, 0, null, cVar.h, this.O0, this.w0.a(cVar, this, this.I0));
    }

    private boolean o() {
        return this.K0 || l();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public void c(long j) {
    }

    void h() throws IOException {
        this.w0.a(this.I0);
    }

    public void i() {
        if (this.H0) {
            for (w wVar : this.E0) {
                wVar.b();
            }
        }
        this.w0.a(this);
        this.B0.removeCallbacksAndMessages(null);
        this.C0 = null;
        this.Z0 = true;
        this.r0.b();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        if (this.Y0 || this.W0) {
            return false;
        }
        if (this.H0 && this.M0 == 0) {
            return false;
        }
        boolean c2 = this.y0.c();
        if (this.w0.c()) {
            return c2;
        }
        n();
        return true;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void c() throws IOException {
        h();
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        if (!this.L0) {
            this.r0.c();
            this.L0 = true;
        }
        if (!this.K0) {
            return C.f4435b;
        }
        if (!this.Y0 && j() <= this.X0) {
            return C.f4435b;
        }
        this.K0 = false;
        return this.U0;
    }

    @Override // com.google.android.exoplayer2.source.r
    public TrackGroupArray e() {
        return this.N0;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long f() {
        long j;
        if (this.Y0) {
            return Long.MIN_VALUE;
        }
        if (l()) {
            return this.V0;
        }
        if (this.S0) {
            j = Long.MAX_VALUE;
            int length = this.E0.length;
            for (int i = 0; i < length; i++) {
                if (this.Q0[i]) {
                    j = Math.min(j, this.E0[i].f());
                }
            }
        } else {
            j = k();
        }
        return j == Long.MIN_VALUE ? this.U0 : j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.d
    public void g() {
        for (w wVar : this.E0) {
            wVar.l();
        }
        this.x0.a();
    }

    private void c(int i) {
        if (this.W0 && this.Q0[i] && !this.E0[i].j()) {
            this.V0 = 0L;
            this.W0 = false;
            this.K0 = true;
            this.U0 = 0L;
            this.X0 = 0;
            for (w wVar : this.E0) {
                wVar.l();
            }
            this.C0.a((r.a) this);
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(r.a aVar, long j) {
        this.C0 = aVar;
        this.y0.c();
        n();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long b() {
        if (this.M0 == 0) {
            return Long.MIN_VALUE;
        }
        return f();
    }

    private void b(int i) {
        if (!this.R0[i]) {
            Format a2 = this.N0.a(i).a(0);
            this.r0.a(com.google.android.exoplayer2.util.n.f(a2.t0), a2, 0, (Object) null, this.U0);
            this.R0[i] = true;
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(com.google.android.exoplayer2.trackselection.f[] fVarArr, boolean[] zArr, x[] xVarArr, boolean[] zArr2, long j) {
        com.google.android.exoplayer2.util.a.b(this.H0);
        int i = this.M0;
        int i2 = 0;
        for (int i3 = 0; i3 < fVarArr.length; i3++) {
            if (xVarArr[i3] != null && (fVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((f) xVarArr[i3]).o0;
                com.google.android.exoplayer2.util.a.b(this.P0[i4]);
                this.M0--;
                this.P0[i4] = false;
                xVarArr[i3] = null;
            }
        }
        boolean z = !this.J0 ? j != 0 : i == 0;
        for (int i5 = 0; i5 < fVarArr.length; i5++) {
            if (xVarArr[i5] == null && fVarArr[i5] != null) {
                com.google.android.exoplayer2.trackselection.f fVar = fVarArr[i5];
                com.google.android.exoplayer2.util.a.b(fVar.length() == 1);
                com.google.android.exoplayer2.util.a.b(fVar.b(0) == 0);
                int a2 = this.N0.a(fVar.a());
                com.google.android.exoplayer2.util.a.b(!this.P0[a2]);
                this.M0++;
                this.P0[a2] = true;
                xVarArr[i5] = new f(a2);
                zArr2[i5] = true;
                if (!z) {
                    w wVar = this.E0[a2];
                    wVar.m();
                    z = wVar.a(j, true, true) == -1 && wVar.g() != 0;
                }
            }
        }
        if (this.M0 == 0) {
            this.W0 = false;
            this.K0 = false;
            if (this.w0.c()) {
                w[] wVarArr = this.E0;
                int length = wVarArr.length;
                while (i2 < length) {
                    wVarArr[i2].b();
                    i2++;
                }
                this.w0.b();
            } else {
                w[] wVarArr2 = this.E0;
                int length2 = wVarArr2.length;
                while (i2 < length2) {
                    wVarArr2[i2].l();
                    i2++;
                }
            }
        } else if (z) {
            j = a(j);
            while (i2 < xVarArr.length) {
                if (xVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.J0 = true;
        return j;
    }

    private boolean d(long j) {
        int length = this.E0.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            w wVar = this.E0[i];
            wVar.m();
            if (wVar.a(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.Q0[i] && this.S0)) {
                i++;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final com.google.android.exoplayer2.e0.e[] f5273a;

        /* renamed from: b  reason: collision with root package name */
        private final g f5274b;

        /* renamed from: c  reason: collision with root package name */
        private com.google.android.exoplayer2.e0.e f5275c;

        public d(com.google.android.exoplayer2.e0.e[] eVarArr, g gVar) {
            this.f5273a = eVarArr;
            this.f5274b = gVar;
        }

        public com.google.android.exoplayer2.e0.e a(com.google.android.exoplayer2.e0.f fVar, Uri uri) throws IOException, InterruptedException {
            com.google.android.exoplayer2.e0.e eVar = this.f5275c;
            if (eVar != null) {
                return eVar;
            }
            com.google.android.exoplayer2.e0.e[] eVarArr = this.f5273a;
            int length = eVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                com.google.android.exoplayer2.e0.e eVar2 = eVarArr[i];
                try {
                } catch (EOFException unused) {
                } catch (Throwable th) {
                    fVar.c();
                    throw th;
                }
                if (eVar2.a(fVar)) {
                    this.f5275c = eVar2;
                    fVar.c();
                    break;
                }
                continue;
                fVar.c();
                i++;
            }
            com.google.android.exoplayer2.e0.e eVar3 = this.f5275c;
            if (eVar3 != null) {
                eVar3.a(this.f5274b);
                return this.f5275c;
            }
            throw new UnrecognizedInputFormatException("None of the available extractors (" + b0.a(this.f5273a) + ") could read the stream.", uri);
        }

        public void a() {
            com.google.android.exoplayer2.e0.e eVar = this.f5275c;
            if (eVar != null) {
                eVar.release();
                this.f5275c = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, boolean z) {
        int length = this.E0.length;
        for (int i = 0; i < length; i++) {
            this.E0[i].b(j, z, this.P0[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j) {
        if (!this.D0.a()) {
            j = 0;
        }
        this.U0 = j;
        this.K0 = false;
        if (!l() && d(j)) {
            return j;
        }
        this.W0 = false;
        this.V0 = j;
        this.Y0 = false;
        if (this.w0.c()) {
            this.w0.b();
        } else {
            for (w wVar : this.E0) {
                wVar.l();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j, y yVar) {
        if (!this.D0.a()) {
            return 0L;
        }
        m.a b2 = this.D0.b(j);
        return b0.a(j, yVar, b2.f4641a.f4645a, b2.f4642b.f4645a);
    }

    boolean a(int i) {
        return !o() && (this.Y0 || this.E0[i].j());
    }

    int a(int i, com.google.android.exoplayer2.l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (o()) {
            return -3;
        }
        int a2 = this.E0[i].a(lVar, decoderInputBuffer, z, this.Y0, this.U0);
        if (a2 == -4) {
            b(i);
        } else if (a2 == -3) {
            c(i);
        }
        return a2;
    }

    int a(int i, long j) {
        int i2 = 0;
        if (o()) {
            return 0;
        }
        w wVar = this.E0[i];
        if (!this.Y0 || j <= wVar.f()) {
            int a2 = wVar.a(j, true, true);
            if (a2 != -1) {
                i2 = a2;
            }
        } else {
            i2 = wVar.a();
        }
        if (i2 > 0) {
            b(i);
        } else {
            c(i);
        }
        return i2;
    }

    public void a(c cVar, long j, long j2) {
        if (this.O0 == C.f4435b) {
            long k = k();
            this.O0 = k == Long.MIN_VALUE ? 0L : k + 10000;
            this.s0.a(this.O0, this.D0.a());
        }
        this.r0.b(cVar.i, 1, -1, null, 0, null, cVar.h, this.O0, j, j2, cVar.k);
        a(cVar);
        this.Y0 = true;
        this.C0.a((r.a) this);
    }

    public void a(c cVar, long j, long j2, boolean z) {
        this.r0.a(cVar.i, 1, -1, null, 0, null, cVar.h, this.O0, j, j2, cVar.k);
        if (!z) {
            a(cVar);
            for (w wVar : this.E0) {
                wVar.l();
            }
            if (this.M0 > 0) {
                this.C0.a((r.a) this);
            }
        }
    }

    public int a(c cVar, long j, long j2, IOException iOException) {
        boolean z;
        c cVar2;
        boolean a2 = a(iOException);
        this.r0.a(cVar.i, 1, -1, null, 0, null, cVar.h, this.O0, j, j2, cVar.k, iOException, a2);
        a(cVar);
        if (a2) {
            return 3;
        }
        int j3 = j();
        if (j3 > this.X0) {
            cVar2 = cVar;
            z = true;
        } else {
            cVar2 = cVar;
            z = false;
        }
        if (a(cVar2, j3)) {
            return z ? 1 : 0;
        }
        return 2;
    }

    @Override // com.google.android.exoplayer2.e0.g
    public o a(int i, int i2) {
        int length = this.E0.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (this.F0[i3] == i) {
                return this.E0[i3];
            }
        }
        w wVar = new w(this.t0);
        wVar.a(this);
        int i4 = length + 1;
        this.F0 = Arrays.copyOf(this.F0, i4);
        this.F0[length] = i;
        this.E0 = (w[]) Arrays.copyOf(this.E0, i4);
        this.E0[length] = wVar;
        return wVar;
    }

    @Override // com.google.android.exoplayer2.e0.g
    public void a() {
        this.G0 = true;
        this.B0.post(this.z0);
    }

    @Override // com.google.android.exoplayer2.e0.g
    public void a(m mVar) {
        this.D0 = mVar;
        this.B0.post(this.z0);
    }

    @Override // com.google.android.exoplayer2.source.w.b
    public void a(Format format) {
        this.B0.post(this.z0);
    }

    private void a(c cVar) {
        if (this.T0 == -1) {
            this.T0 = cVar.j;
        }
    }

    private boolean a(c cVar, int i) {
        m mVar;
        if (this.T0 == -1 && ((mVar = this.D0) == null || mVar.b() == C.f4435b)) {
            if (!this.H0 || o()) {
                this.K0 = this.H0;
                this.U0 = 0L;
                this.X0 = 0;
                for (w wVar : this.E0) {
                    wVar.l();
                }
                cVar.a(0L, 0L);
                return true;
            }
            this.W0 = true;
            return false;
        }
        this.X0 = i;
        return true;
    }

    private static boolean a(IOException iOException) {
        return iOException instanceof UnrecognizedInputFormatException;
    }
}
