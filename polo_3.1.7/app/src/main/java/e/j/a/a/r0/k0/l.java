package e.j.a.a.r0.k0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import e.j.a.a.r0.g0;
import e.j.a.a.r0.k0.q.c;
import e.j.a.a.r0.k0.q.e;
import e.j.a.a.r0.k0.q.h;
import e.j.a.a.r0.n;
import e.j.a.a.r0.r;
import e.j.a.a.r0.y;
import e.j.a.a.r0.z;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.d;
import e.j.a.a.v0.j;
import e.j.a.a.v0.s;
import e.j.a.a.v0.v;
import e.j.a.a.w0.e;
import java.io.IOException;
import java.util.List;

/* compiled from: HlsMediaSource.java */
/* loaded from: classes.dex */
public final class l extends n implements HlsPlaylistTracker.c {

    /* renamed from: g  reason: collision with root package name */
    public final h f10161g;

    /* renamed from: h  reason: collision with root package name */
    public final Uri f10162h;

    /* renamed from: i  reason: collision with root package name */
    public final g f10163i;
    public final r j;
    public final v k;
    public final boolean l;
    public final HlsPlaylistTracker m;
    @Nullable
    public final Object n;
    @Nullable
    public a0 o;

    /* compiled from: HlsMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b implements e.j.a.a.r0.h0.b {

        /* renamed from: a  reason: collision with root package name */
        public final g f10164a;

        /* renamed from: b  reason: collision with root package name */
        public h f10165b;

        /* renamed from: c  reason: collision with root package name */
        public h f10166c;

        /* renamed from: d  reason: collision with root package name */
        public HlsPlaylistTracker.a f10167d;

        /* renamed from: e  reason: collision with root package name */
        public r f10168e;

        /* renamed from: f  reason: collision with root package name */
        public v f10169f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f10170g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        public Object f10171h;

        public b(j.a aVar) {
            this(new d(aVar));
        }

        public l a(Uri uri) {
            g gVar = this.f10164a;
            h hVar = this.f10165b;
            r rVar = this.f10168e;
            v vVar = this.f10169f;
            return new l(uri, gVar, hVar, rVar, vVar, this.f10167d.a(gVar, vVar, this.f10166c), this.f10170g, this.f10171h);
        }

        public b(g gVar) {
            e.a(gVar);
            this.f10164a = gVar;
            this.f10166c = new e.j.a.a.r0.k0.q.b();
            this.f10167d = c.q;
            this.f10165b = h.f10152a;
            this.f10169f = new s();
            this.f10168e = new e.j.a.a.r0.s();
        }
    }

    static {
        e.j.a.a.n.a("goog.exo.hls");
    }

    @Override // e.j.a.a.r0.n
    public void a(e.j.a.a.j jVar, boolean z, @Nullable a0 a0Var) {
        this.o = a0Var;
        this.m.a(this.f10162h, a((z.a) null), this);
    }

    @Override // e.j.a.a.r0.n
    public void b() {
        this.m.stop();
    }

    public l(Uri uri, g gVar, h hVar, r rVar, v vVar, HlsPlaylistTracker hlsPlaylistTracker, boolean z, @Nullable Object obj) {
        this.f10162h = uri;
        this.f10163i = gVar;
        this.f10161g = hVar;
        this.j = rVar;
        this.k = vVar;
        this.m = hlsPlaylistTracker;
        this.l = z;
        this.n = obj;
    }

    @Override // e.j.a.a.r0.z
    public void a() throws IOException {
        this.m.d();
    }

    @Override // e.j.a.a.r0.z
    public y a(z.a aVar, d dVar) {
        return new k(this.f10161g, this.m, this.f10163i, this.o, this.k, a(aVar), dVar, this.j, this.l);
    }

    @Override // e.j.a.a.r0.z
    public void a(y yVar) {
        ((k) yVar).g();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.c
    public void a(e.j.a.a.r0.k0.q.e eVar) {
        g0 g0Var;
        long j;
        long b2 = eVar.m ? e.j.a.a.d.b(eVar.f10220f) : -9223372036854775807L;
        int i2 = eVar.f10218d;
        long j2 = (i2 == 2 || i2 == 1) ? b2 : -9223372036854775807L;
        long j3 = eVar.f10219e;
        if (this.m.b()) {
            long a2 = eVar.f10220f - this.m.a();
            long j4 = eVar.l ? a2 + eVar.p : -9223372036854775807L;
            List<e.a> list = eVar.o;
            if (j3 == -9223372036854775807L) {
                j = list.isEmpty() ? 0L : list.get(Math.max(0, list.size() - 3)).f10228f;
            } else {
                j = j3;
            }
            g0Var = new g0(j2, b2, j4, eVar.p, a2, j, true, !eVar.l, this.n);
        } else {
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            long j6 = eVar.p;
            g0Var = new g0(j2, b2, j6, j6, 0L, j5, true, false, this.n);
        }
        a(g0Var, new i(this.m.c(), eVar));
    }
}
