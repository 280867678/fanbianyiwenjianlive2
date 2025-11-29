package e.j.a.a.r0;

import android.net.Uri;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.upstream.Loader;
import e.j.a.a.e0;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.c0;
import e.j.a.a.r0.y;
import e.j.a.a.t0.f;
import e.j.a.a.v0.j;
import e.j.a.a.v0.l;
import e.j.a.a.v0.v;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.r;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: ExtractorMediaPeriod.java */
/* loaded from: classes.dex */
public final class u implements y, i, Loader.b<a>, Loader.f, c0.b {
    public boolean A;
    public int B;
    public long E;
    public boolean G;
    public int H;
    public boolean I;
    public boolean J;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f10321b;

    /* renamed from: c  reason: collision with root package name */
    public final j f10322c;

    /* renamed from: d  reason: collision with root package name */
    public final v f10323d;

    /* renamed from: e  reason: collision with root package name */
    public final a0.a f10324e;

    /* renamed from: f  reason: collision with root package name */
    public final c f10325f;

    /* renamed from: g  reason: collision with root package name */
    public final e.j.a.a.v0.d f10326g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final String f10327h;

    /* renamed from: i  reason: collision with root package name */
    public final long f10328i;
    public final b k;
    @Nullable
    public y.a p;
    @Nullable
    public o q;
    public boolean t;
    public boolean u;
    @Nullable
    public d v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final Loader j = new Loader("Loader:ExtractorMediaPeriod");
    public final e.j.a.a.w0.j l = new e.j.a.a.w0.j();
    public final Runnable m = new Runnable() { // from class: e.j.a.a.r0.l
        @Override // java.lang.Runnable
        public final void run() {
            u.this.m();
        }
    };
    public final Runnable n = new Runnable() { // from class: e.j.a.a.r0.b
        @Override // java.lang.Runnable
        public final void run() {
            u.this.l();
        }
    };
    public final Handler o = new Handler();
    public int[] s = new int[0];
    public c0[] r = new c0[0];
    public long F = -9223372036854775807L;
    public long D = -1;
    public long C = -9223372036854775807L;
    public int x = 1;

    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    public final class a implements Loader.e {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f10329a;

        /* renamed from: b  reason: collision with root package name */
        public final e.j.a.a.v0.y f10330b;

        /* renamed from: c  reason: collision with root package name */
        public final b f10331c;

        /* renamed from: d  reason: collision with root package name */
        public final i f10332d;

        /* renamed from: e  reason: collision with root package name */
        public final e.j.a.a.w0.j f10333e;

        /* renamed from: g  reason: collision with root package name */
        public volatile boolean f10335g;

        /* renamed from: i  reason: collision with root package name */
        public long f10337i;
        public l j;

        /* renamed from: f  reason: collision with root package name */
        public final n f10334f = new n();

        /* renamed from: h  reason: collision with root package name */
        public boolean f10336h = true;
        public long k = -1;

        public a(Uri uri, j jVar, b bVar, i iVar, e.j.a.a.w0.j jVar2) {
            this.f10329a = uri;
            this.f10330b = new e.j.a.a.v0.y(jVar);
            this.f10331c = bVar;
            this.f10332d = iVar;
            this.f10333e = jVar2;
            this.j = new l(uri, this.f10334f.f9239a, -1L, u.this.f10327h);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void b() {
            this.f10335g = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void a() throws IOException, InterruptedException {
            Throwable th;
            long j;
            Uri uri;
            e.j.a.a.m0.d dVar;
            int i2 = 0;
            while (i2 == 0 && !this.f10335g) {
                e.j.a.a.m0.d dVar2 = null;
                try {
                    j = this.f10334f.f9239a;
                    this.j = new l(this.f10329a, j, -1L, u.this.f10327h);
                    this.k = this.f10330b.a(this.j);
                    if (this.k != -1) {
                        this.k += j;
                    }
                    Uri b2 = this.f10330b.b();
                    e.j.a.a.w0.e.a(b2);
                    uri = b2;
                    dVar = new e.j.a.a.m0.d(this.f10330b, j, this.k);
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    g a2 = this.f10331c.a(dVar, this.f10332d, uri);
                    if (this.f10336h) {
                        a2.a(j, this.f10337i);
                        this.f10336h = false;
                    }
                    while (i2 == 0 && !this.f10335g) {
                        this.f10333e.a();
                        i2 = a2.a(dVar, this.f10334f);
                        if (dVar.getPosition() > u.this.f10328i + j) {
                            j = dVar.getPosition();
                            this.f10333e.b();
                            u.this.o.post(u.this.n);
                        }
                    }
                    if (i2 == 1) {
                        i2 = 0;
                    } else {
                        this.f10334f.f9239a = dVar.getPosition();
                    }
                    i0.a((j) this.f10330b);
                } catch (Throwable th3) {
                    th = th3;
                    dVar2 = dVar;
                    if (!(i2 == 1 || dVar2 == null)) {
                        this.f10334f.f9239a = dVar2.getPosition();
                    }
                    i0.a((j) this.f10330b);
                    throw th;
                }
            }
        }

        public final void a(long j, long j2) {
            this.f10334f.f9239a = j;
            this.f10337i = j2;
            this.f10336h = true;
        }
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(long j, boolean z);
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final o f10340a;

        /* renamed from: b  reason: collision with root package name */
        public final TrackGroupArray f10341b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean[] f10342c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean[] f10343d;

        /* renamed from: e  reason: collision with root package name */
        public final boolean[] f10344e;

        public d(o oVar, TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.f10340a = oVar;
            this.f10341b = trackGroupArray;
            this.f10342c = zArr;
            int i2 = trackGroupArray.f2522b;
            this.f10343d = new boolean[i2];
            this.f10344e = new boolean[i2];
        }
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    public final class e implements d0 {

        /* renamed from: b  reason: collision with root package name */
        public final int f10345b;

        public e(int i2) {
            this.f10345b = i2;
        }

        @Override // e.j.a.a.r0.d0
        public int d(long j) {
            return u.this.a(this.f10345b, j);
        }

        @Override // e.j.a.a.r0.d0
        public boolean isReady() {
            return u.this.a(this.f10345b);
        }

        @Override // e.j.a.a.r0.d0
        public void a() throws IOException {
            u.this.n();
        }

        @Override // e.j.a.a.r0.d0
        public int a(e.j.a.a.o oVar, e.j.a.a.j0.e eVar, boolean z) {
            return u.this.a(this.f10345b, oVar, eVar, z);
        }
    }

    public u(Uri uri, j jVar, g[] gVarArr, v vVar, a0.a aVar, c cVar, e.j.a.a.v0.d dVar, @Nullable String str, int i2) {
        this.f10321b = uri;
        this.f10322c = jVar;
        this.f10323d = vVar;
        this.f10324e = aVar;
        this.f10325f = cVar;
        this.f10326g = dVar;
        this.f10327h = str;
        this.f10328i = i2;
        this.k = new b(gVarArr);
        aVar.a();
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public void c(long j) {
    }

    @Override // e.j.a.a.r0.y
    public TrackGroupArray e() {
        return j().f10341b;
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long f() {
        long j;
        boolean[] zArr = j().f10342c;
        if (this.I) {
            return Long.MIN_VALUE;
        }
        if (k()) {
            return this.F;
        }
        if (this.w) {
            j = RecyclerView.FOREVER_NS;
            int length = this.r.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (zArr[i2]) {
                    j = Math.min(j, this.r[i2].f());
                }
            }
        } else {
            j = i();
        }
        return j == Long.MIN_VALUE ? this.E : j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void g() {
        for (c0 c0Var : this.r) {
            c0Var.l();
        }
        this.k.a();
    }

    public final int h() {
        int i2 = 0;
        for (c0 c0Var : this.r) {
            i2 += c0Var.i();
        }
        return i2;
    }

    public final long i() {
        long j = Long.MIN_VALUE;
        for (c0 c0Var : this.r) {
            j = Math.max(j, c0Var.f());
        }
        return j;
    }

    public final d j() {
        d dVar = this.v;
        e.j.a.a.w0.e.a(dVar);
        return dVar;
    }

    public final boolean k() {
        return this.F != -9223372036854775807L;
    }

    public /* synthetic */ void l() {
        if (!this.J) {
            y.a aVar = this.p;
            e.j.a.a.w0.e.a(aVar);
            aVar.a((y.a) this);
        }
    }

    public final void m() {
        o oVar = this.q;
        if (!(this.J || this.u || !this.t || oVar == null)) {
            for (c0 c0Var : this.r) {
                if (c0Var.h() == null) {
                    return;
                }
            }
            this.l.b();
            int length = this.r.length;
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            boolean[] zArr = new boolean[length];
            this.C = oVar.c();
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (i2 >= length) {
                    break;
                }
                Format h2 = this.r[i2].h();
                trackGroupArr[i2] = new TrackGroup(h2);
                String str = h2.f2379h;
                if (!r.l(str) && !r.j(str)) {
                    z = false;
                }
                zArr[i2] = z;
                this.w = z | this.w;
                i2++;
            }
            this.x = (this.D == -1 && oVar.c() == -9223372036854775807L) ? 7 : 1;
            this.v = new d(oVar, new TrackGroupArray(trackGroupArr), zArr);
            this.u = true;
            this.f10325f.a(this.C, oVar.b());
            y.a aVar = this.p;
            e.j.a.a.w0.e.a(aVar);
            aVar.a((y) this);
        }
    }

    public void n() throws IOException {
        this.j.a(this.f10323d.a(this.x));
    }

    public void o() {
        if (this.u) {
            for (c0 c0Var : this.r) {
                c0Var.b();
            }
        }
        this.j.a(this);
        this.o.removeCallbacksAndMessages(null);
        this.p = null;
        this.J = true;
        this.f10324e.b();
    }

    public final void p() {
        a aVar = new a(this.f10321b, this.f10322c, this.k, this, this.l);
        if (this.u) {
            o oVar = j().f10340a;
            e.j.a.a.w0.e.b(k());
            long j = this.C;
            if (j == -9223372036854775807L || this.F < j) {
                aVar.a(oVar.b(this.F).f9240a.f9246b, this.F);
                this.F = -9223372036854775807L;
            } else {
                this.I = true;
                this.F = -9223372036854775807L;
                return;
            }
        }
        this.H = h();
        this.f10324e.a(aVar.j, 1, -1, (Format) null, 0, (Object) null, aVar.f10337i, this.C, this.j.a(aVar, this, this.f10323d.a(this.x)));
    }

    public final boolean q() {
        return this.z || k();
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public boolean b(long j) {
        if (this.I || this.G) {
            return false;
        }
        if (this.u && this.B == 0) {
            return false;
        }
        boolean c2 = this.l.c();
        if (this.j.c()) {
            return c2;
        }
        p();
        return true;
    }

    @Override // e.j.a.a.r0.y
    public void c() throws IOException {
        n();
    }

    @Override // e.j.a.a.r0.y
    public long d() {
        if (!this.A) {
            this.f10324e.c();
            this.A = true;
        }
        if (!this.z) {
            return -9223372036854775807L;
        }
        if (!this.I && h() <= this.H) {
            return -9223372036854775807L;
        }
        this.z = false;
        return this.E;
    }

    public final void c(int i2) {
        boolean[] zArr = j().f10342c;
        if (this.G && zArr[i2] && !this.r[i2].j()) {
            this.F = 0L;
            this.G = false;
            this.z = true;
            this.E = 0L;
            this.H = 0;
            for (c0 c0Var : this.r) {
                c0Var.l();
            }
            y.a aVar = this.p;
            e.j.a.a.w0.e.a(aVar);
            aVar.a((y.a) this);
        }
    }

    @Override // e.j.a.a.r0.y
    public void a(y.a aVar, long j) {
        this.p = aVar;
        this.l.c();
        p();
    }

    @Override // e.j.a.a.r0.y, e.j.a.a.r0.e0
    public long b() {
        if (this.B == 0) {
            return Long.MIN_VALUE;
        }
        return f();
    }

    public final void b(int i2) {
        d j = j();
        boolean[] zArr = j.f10344e;
        if (!zArr[i2]) {
            Format a2 = j.f10341b.a(i2).a(0);
            this.f10324e.a(r.f(a2.f2379h), a2, 0, (Object) null, this.E);
            zArr[i2] = true;
        }
    }

    @Override // e.j.a.a.r0.y
    public long a(f[] fVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j) {
        d j2 = j();
        TrackGroupArray trackGroupArray = j2.f10341b;
        boolean[] zArr3 = j2.f10343d;
        int i2 = this.B;
        int i3 = 0;
        for (int i4 = 0; i4 < fVarArr.length; i4++) {
            if (d0VarArr[i4] != null && (fVarArr[i4] == null || !zArr[i4])) {
                int i5 = ((e) d0VarArr[i4]).f10345b;
                e.j.a.a.w0.e.b(zArr3[i5]);
                this.B--;
                zArr3[i5] = false;
                d0VarArr[i4] = null;
            }
        }
        boolean z = !this.y ? j != 0 : i2 == 0;
        for (int i6 = 0; i6 < fVarArr.length; i6++) {
            if (d0VarArr[i6] == null && fVarArr[i6] != null) {
                f fVar = fVarArr[i6];
                e.j.a.a.w0.e.b(fVar.length() == 1);
                e.j.a.a.w0.e.b(fVar.b(0) == 0);
                int a2 = trackGroupArray.a(fVar.a());
                e.j.a.a.w0.e.b(!zArr3[a2]);
                this.B++;
                zArr3[a2] = true;
                d0VarArr[i6] = new e(a2);
                zArr2[i6] = true;
                if (!z) {
                    c0 c0Var = this.r[a2];
                    c0Var.m();
                    z = c0Var.a(j, true, true) == -1 && c0Var.g() != 0;
                }
            }
        }
        if (this.B == 0) {
            this.G = false;
            this.z = false;
            if (this.j.c()) {
                c0[] c0VarArr = this.r;
                int length = c0VarArr.length;
                while (i3 < length) {
                    c0VarArr[i3].b();
                    i3++;
                }
                this.j.b();
            } else {
                c0[] c0VarArr2 = this.r;
                int length2 = c0VarArr2.length;
                while (i3 < length2) {
                    c0VarArr2[i3].l();
                    i3++;
                }
            }
        } else if (z) {
            j = a(j);
            while (i3 < d0VarArr.length) {
                if (d0VarArr[i3] != null) {
                    zArr2[i3] = true;
                }
                i3++;
            }
        }
        this.y = true;
        return j;
    }

    /* compiled from: ExtractorMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final g[] f10338a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public g f10339b;

        public b(g[] gVarArr) {
            this.f10338a = gVarArr;
        }

        public g a(h hVar, i iVar, Uri uri) throws IOException, InterruptedException {
            g gVar = this.f10339b;
            if (gVar != null) {
                return gVar;
            }
            g[] gVarArr = this.f10338a;
            int length = gVarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                g gVar2 = gVarArr[i2];
                try {
                } catch (EOFException unused) {
                } catch (Throwable th) {
                    hVar.c();
                    throw th;
                }
                if (gVar2.a(hVar)) {
                    this.f10339b = gVar2;
                    hVar.c();
                    break;
                }
                continue;
                hVar.c();
                i2++;
            }
            g gVar3 = this.f10339b;
            if (gVar3 != null) {
                gVar3.a(iVar);
                return this.f10339b;
            }
            throw new UnrecognizedInputFormatException("None of the available extractors (" + i0.b(this.f10338a) + ") could read the stream.", uri);
        }

        public void a() {
            g gVar = this.f10339b;
            if (gVar != null) {
                gVar.release();
                this.f10339b = null;
            }
        }
    }

    @Override // e.j.a.a.r0.y
    public void a(long j, boolean z) {
        if (!k()) {
            boolean[] zArr = j().f10343d;
            int length = this.r.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.r[i2].b(j, z, zArr[i2]);
            }
        }
    }

    @Override // e.j.a.a.r0.y
    public long a(long j) {
        d j2 = j();
        o oVar = j2.f10340a;
        boolean[] zArr = j2.f10342c;
        if (!oVar.b()) {
            j = 0;
        }
        this.z = false;
        this.E = j;
        if (k()) {
            this.F = j;
            return j;
        } else if (this.x != 7 && a(zArr, j)) {
            return j;
        } else {
            this.G = false;
            this.F = j;
            this.I = false;
            if (this.j.c()) {
                this.j.b();
            } else {
                for (c0 c0Var : this.r) {
                    c0Var.l();
                }
            }
            return j;
        }
    }

    @Override // e.j.a.a.r0.y
    public long a(long j, e0 e0Var) {
        o oVar = j().f10340a;
        if (!oVar.b()) {
            return 0L;
        }
        o.a b2 = oVar.b(j);
        return i0.a(j, e0Var, b2.f9240a.f9245a, b2.f9241b.f9245a);
    }

    public boolean a(int i2) {
        return !q() && (this.I || this.r[i2].j());
    }

    public int a(int i2, e.j.a.a.o oVar, e.j.a.a.j0.e eVar, boolean z) {
        if (q()) {
            return -3;
        }
        b(i2);
        int a2 = this.r[i2].a(oVar, eVar, z, this.I, this.E);
        if (a2 == -3) {
            c(i2);
        }
        return a2;
    }

    public int a(int i2, long j) {
        int i3 = 0;
        if (q()) {
            return 0;
        }
        b(i2);
        c0 c0Var = this.r[i2];
        if (!this.I || j <= c0Var.f()) {
            int a2 = c0Var.a(j, true, true);
            if (a2 != -1) {
                i3 = a2;
            }
        } else {
            i3 = c0Var.a();
        }
        if (i3 == 0) {
            c(i2);
        }
        return i3;
    }

    public void a(a aVar, long j, long j2) {
        if (this.C == -9223372036854775807L) {
            o oVar = this.q;
            e.j.a.a.w0.e.a(oVar);
            o oVar2 = oVar;
            long i2 = i();
            this.C = i2 == Long.MIN_VALUE ? 0L : i2 + 10000;
            this.f10325f.a(this.C, oVar2.b());
        }
        this.f10324e.b(aVar.j, aVar.f10330b.d(), aVar.f10330b.e(), 1, -1, null, 0, null, aVar.f10337i, this.C, j, j2, aVar.f10330b.c());
        a(aVar);
        this.I = true;
        y.a aVar2 = this.p;
        e.j.a.a.w0.e.a(aVar2);
        aVar2.a((y.a) this);
    }

    public void a(a aVar, long j, long j2, boolean z) {
        this.f10324e.a(aVar.j, aVar.f10330b.d(), aVar.f10330b.e(), 1, -1, null, 0, null, aVar.f10337i, this.C, j, j2, aVar.f10330b.c());
        if (!z) {
            a(aVar);
            for (c0 c0Var : this.r) {
                c0Var.l();
            }
            if (this.B > 0) {
                y.a aVar2 = this.p;
                e.j.a.a.w0.e.a(aVar2);
                aVar2.a((y.a) this);
            }
        }
    }

    public Loader.c a(a aVar, long j, long j2, IOException iOException, int i2) {
        Loader.c cVar;
        boolean z;
        a aVar2;
        a(aVar);
        long a2 = this.f10323d.a(this.x, this.C, iOException, i2);
        if (a2 == -9223372036854775807L) {
            cVar = Loader.f2661f;
        } else {
            int h2 = h();
            if (h2 > this.H) {
                aVar2 = aVar;
                z = true;
            } else {
                aVar2 = aVar;
                z = false;
            }
            cVar = a(aVar2, h2) ? Loader.a(z, a2) : Loader.f2660e;
        }
        this.f10324e.a(aVar.j, aVar.f10330b.d(), aVar.f10330b.e(), 1, -1, null, 0, null, aVar.f10337i, this.C, j, j2, aVar.f10330b.c(), iOException, !cVar.a());
        return cVar;
    }

    @Override // e.j.a.a.m0.i
    public q a(int i2, int i3) {
        int length = this.r.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (this.s[i4] == i2) {
                return this.r[i4];
            }
        }
        c0 c0Var = new c0(this.f10326g);
        c0Var.a(this);
        int i5 = length + 1;
        this.s = Arrays.copyOf(this.s, i5);
        this.s[length] = i2;
        c0[] c0VarArr = (c0[]) Arrays.copyOf(this.r, i5);
        c0VarArr[length] = c0Var;
        i0.a((Object[]) c0VarArr);
        this.r = c0VarArr;
        return c0Var;
    }

    @Override // e.j.a.a.m0.i
    public void a() {
        this.t = true;
        this.o.post(this.m);
    }

    @Override // e.j.a.a.m0.i
    public void a(o oVar) {
        this.q = oVar;
        this.o.post(this.m);
    }

    @Override // e.j.a.a.r0.c0.b
    public void a(Format format) {
        this.o.post(this.m);
    }

    public final void a(a aVar) {
        if (this.D == -1) {
            this.D = aVar.k;
        }
    }

    public final boolean a(a aVar, int i2) {
        o oVar;
        if (this.D == -1 && ((oVar = this.q) == null || oVar.c() == -9223372036854775807L)) {
            if (!this.u || q()) {
                this.z = this.u;
                this.E = 0L;
                this.H = 0;
                for (c0 c0Var : this.r) {
                    c0Var.l();
                }
                aVar.a(0L, 0L);
                return true;
            }
            this.G = true;
            return false;
        }
        this.H = i2;
        return true;
    }

    public final boolean a(boolean[] zArr, long j) {
        int length = this.r.length;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= length) {
                return true;
            }
            c0 c0Var = this.r[i2];
            c0Var.m();
            if (c0Var.a(j, true, false) == -1) {
                z = false;
            }
            if (z || (!zArr[i2] && this.w)) {
                i2++;
            }
        }
        return false;
    }
}
