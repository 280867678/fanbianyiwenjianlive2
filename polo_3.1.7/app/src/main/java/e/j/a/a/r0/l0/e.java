package e.j.a.a.r0.l0;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.Loader;
import e.j.a.a.d;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.g0;
import e.j.a.a.r0.l0.c;
import e.j.a.a.r0.l0.f.a;
import e.j.a.a.r0.n;
import e.j.a.a.r0.r;
import e.j.a.a.r0.y;
import e.j.a.a.r0.z;
import e.j.a.a.v0.j;
import e.j.a.a.v0.s;
import e.j.a.a.v0.v;
import e.j.a.a.v0.w;
import e.j.a.a.v0.x;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: SsMediaSource.java */
/* loaded from: classes.dex */
public final class e extends n implements Loader.b<x<e.j.a.a.r0.l0.f.a>> {

    /* renamed from: g  reason: collision with root package name */
    public final boolean f10265g;

    /* renamed from: h  reason: collision with root package name */
    public final Uri f10266h;

    /* renamed from: i  reason: collision with root package name */
    public final j.a f10267i;
    public final c.a j;
    public final r k;
    public final v l;
    public final long m;
    public final a0.a n;
    public final x.a<? extends e.j.a.a.r0.l0.f.a> o;
    public final ArrayList<d> p;
    @Nullable
    public final Object q;
    public j r;
    public Loader s;
    public w t;
    @Nullable
    public e.j.a.a.v0.a0 u;
    public long v;
    public e.j.a.a.r0.l0.f.a w;
    public Handler x;

    /* compiled from: SsMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b implements e.j.a.a.r0.h0.b {

        /* renamed from: a  reason: collision with root package name */
        public final c.a f10268a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final j.a f10269b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public x.a<? extends e.j.a.a.r0.l0.f.a> f10270c;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        public Object f10274g;

        /* renamed from: e  reason: collision with root package name */
        public v f10272e = new s();

        /* renamed from: f  reason: collision with root package name */
        public long f10273f = 30000;

        /* renamed from: d  reason: collision with root package name */
        public r f10271d = new e.j.a.a.r0.s();

        public b(c.a aVar, @Nullable j.a aVar2) {
            e.j.a.a.w0.e.a(aVar);
            this.f10268a = aVar;
            this.f10269b = aVar2;
        }

        public e a(Uri uri) {
            if (this.f10270c == null) {
                this.f10270c = new SsManifestParser();
            }
            e.j.a.a.w0.e.a(uri);
            return new e(null, uri, this.f10269b, this.f10270c, this.f10268a, this.f10271d, this.f10272e, this.f10273f, this.f10274g);
        }
    }

    static {
        e.j.a.a.n.a("goog.exo.smoothstreaming");
    }

    @Override // e.j.a.a.r0.n
    public void b() {
        this.w = this.f10265g ? this.w : null;
        this.r = null;
        this.v = 0L;
        Loader loader = this.s;
        if (loader != null) {
            loader.d();
            this.s = null;
        }
        Handler handler = this.x;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.x = null;
        }
    }

    public final void c() {
        a.b[] bVarArr;
        g0 g0Var;
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            this.p.get(i2).a(this.w);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (a.b bVar : this.w.f10280f) {
            if (bVar.k > 0) {
                j2 = Math.min(j2, bVar.b(0));
                j = Math.max(j, bVar.b(bVar.k - 1) + bVar.a(bVar.k - 1));
            }
        }
        if (j2 == RecyclerView.FOREVER_NS) {
            g0Var = new g0(this.w.f10278d ? -9223372036854775807L : 0L, 0L, 0L, 0L, true, this.w.f10278d, this.q);
        } else {
            e.j.a.a.r0.l0.f.a aVar = this.w;
            if (aVar.f10278d) {
                long j3 = aVar.f10282h;
                if (j3 != -9223372036854775807L && j3 > 0) {
                    j2 = Math.max(j2, j - j3);
                }
                long j4 = j - j2;
                long a2 = j4 - d.a(this.m);
                if (a2 < 5000000) {
                    a2 = Math.min(5000000L, j4 / 2);
                }
                g0Var = new g0(-9223372036854775807L, j4, j2, a2, true, true, this.q);
            } else {
                long j5 = aVar.f10281g;
                long j6 = j5 != -9223372036854775807L ? j5 : j - j2;
                g0Var = new g0(j2 + j6, j6, j2, 0L, true, false, this.q);
            }
        }
        a(g0Var, this.w);
    }

    public final void d() {
        if (this.w.f10278d) {
            this.x.postDelayed(new Runnable() { // from class: e.j.a.a.r0.l0.a
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.e();
                }
            }, Math.max(0L, (this.v + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    public final void e() {
        x xVar = new x(this.r, this.f10266h, 4, this.o);
        this.n.a(xVar.f10805a, xVar.f10806b, this.s.a(xVar, this, this.l.a(xVar.f10806b)));
    }

    public e(e.j.a.a.r0.l0.f.a aVar, Uri uri, j.a aVar2, x.a<? extends e.j.a.a.r0.l0.f.a> aVar3, c.a aVar4, r rVar, v vVar, long j, @Nullable Object obj) {
        boolean z = false;
        e.j.a.a.w0.e.b(aVar == null || !aVar.f10278d);
        this.w = aVar;
        this.f10266h = uri == null ? null : e.j.a.a.r0.l0.f.b.a(uri);
        this.f10267i = aVar2;
        this.o = aVar3;
        this.j = aVar4;
        this.k = rVar;
        this.l = vVar;
        this.m = j;
        this.n = a((z.a) null);
        this.q = obj;
        this.f10265g = aVar != null ? true : z;
        this.p = new ArrayList<>();
    }

    @Override // e.j.a.a.r0.n
    public void a(e.j.a.a.j jVar, boolean z, @Nullable e.j.a.a.v0.a0 a0Var) {
        this.u = a0Var;
        if (this.f10265g) {
            this.t = new w.a();
            c();
            return;
        }
        this.r = this.f10267i.a();
        this.s = new Loader("Loader:Manifest");
        this.t = this.s;
        this.x = new Handler();
        e();
    }

    @Override // e.j.a.a.r0.z
    public void a() throws IOException {
        this.t.a();
    }

    @Override // e.j.a.a.r0.z
    public y a(z.a aVar, e.j.a.a.v0.d dVar) {
        d dVar2 = new d(this.w, this.j, this.u, this.k, this.l, a(aVar), this.t, dVar);
        this.p.add(dVar2);
        return dVar2;
    }

    @Override // e.j.a.a.r0.z
    public void a(y yVar) {
        ((d) yVar).a();
        this.p.remove(yVar);
    }

    public void a(x<e.j.a.a.r0.l0.f.a> xVar, long j, long j2) {
        this.n.b(xVar.f10805a, xVar.f(), xVar.d(), xVar.f10806b, j, j2, xVar.c());
        this.w = xVar.e();
        this.v = j - j2;
        c();
        d();
    }

    public void a(x<e.j.a.a.r0.l0.f.a> xVar, long j, long j2, boolean z) {
        this.n.a(xVar.f10805a, xVar.f(), xVar.d(), xVar.f10806b, j, j2, xVar.c());
    }

    public Loader.c a(x<e.j.a.a.r0.l0.f.a> xVar, long j, long j2, IOException iOException, int i2) {
        boolean z = iOException instanceof ParserException;
        this.n.a(xVar.f10805a, xVar.f(), xVar.d(), xVar.f10806b, j, j2, xVar.c(), iOException, z);
        return z ? Loader.f2661f : Loader.f2659d;
    }
}
