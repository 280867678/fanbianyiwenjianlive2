package e.j.a.a.r0.k0.q;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.Loader;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.k0.g;
import e.j.a.a.r0.k0.q.d;
import e.j.a.a.r0.k0.q.e;
import e.j.a.a.v0.v;
import e.j.a.a.v0.x;
import e.j.a.a.w0.h0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: DefaultHlsPlaylistTracker.java */
/* loaded from: classes.dex */
public final class c implements HlsPlaylistTracker, Loader.b<x<f>> {
    public static final HlsPlaylistTracker.a q = e.j.a.a.r0.k0.q.a.f10192a;

    /* renamed from: b  reason: collision with root package name */
    public final g f10194b;

    /* renamed from: c  reason: collision with root package name */
    public final h f10195c;

    /* renamed from: d  reason: collision with root package name */
    public final v f10196d;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public x.a<f> f10199g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public a0.a f10200h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public Loader f10201i;
    @Nullable
    public Handler j;
    @Nullable
    public HlsPlaylistTracker.c k;
    @Nullable
    public d l;
    @Nullable
    public d.a m;
    @Nullable
    public e n;
    public boolean o;

    /* renamed from: f  reason: collision with root package name */
    public final List<HlsPlaylistTracker.b> f10198f = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final IdentityHashMap<d.a, a> f10197e = new IdentityHashMap<>();
    public long p = -9223372036854775807L;

    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* loaded from: classes.dex */
    public final class a implements Loader.b<x<f>>, Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final d.a f10202b;

        /* renamed from: c  reason: collision with root package name */
        public final Loader f10203c = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: d  reason: collision with root package name */
        public final x<f> f10204d;

        /* renamed from: e  reason: collision with root package name */
        public e f10205e;

        /* renamed from: f  reason: collision with root package name */
        public long f10206f;

        /* renamed from: g  reason: collision with root package name */
        public long f10207g;

        /* renamed from: h  reason: collision with root package name */
        public long f10208h;

        /* renamed from: i  reason: collision with root package name */
        public long f10209i;
        public boolean j;
        public IOException k;

        public a(d.a aVar) {
            this.f10202b = aVar;
            this.f10204d = new x<>(c.this.f10194b.a(4), h0.b(c.this.l.f10232a, aVar.f10216a), 4, c.this.f10199g);
        }

        public void c() {
            this.f10209i = 0L;
            if (!this.j && !this.f10203c.c()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime < this.f10208h) {
                    this.j = true;
                    c.this.j.postDelayed(this, this.f10208h - elapsedRealtime);
                    return;
                }
                d();
            }
        }

        public final void d() {
            long a2 = this.f10203c.a(this.f10204d, this, c.this.f10196d.a(this.f10204d.f10806b));
            a0.a aVar = c.this.f10200h;
            x<f> xVar = this.f10204d;
            aVar.a(xVar.f10805a, xVar.f10806b, a2);
        }

        public void e() throws IOException {
            this.f10203c.a();
            IOException iOException = this.k;
            if (iOException != null) {
                throw iOException;
            }
        }

        public void f() {
            this.f10203c.d();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.j = false;
            d();
        }

        public boolean b() {
            int i2;
            if (this.f10205e == null) {
                return false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long max = Math.max(30000L, e.j.a.a.d.b(this.f10205e.p));
            e eVar = this.f10205e;
            return eVar.l || (i2 = eVar.f10218d) == 2 || i2 == 1 || this.f10206f + max > elapsedRealtime;
        }

        public e a() {
            return this.f10205e;
        }

        public void a(x<f> xVar, long j, long j2) {
            f e2 = xVar.e();
            if (e2 instanceof e) {
                a((e) e2, j2);
                c.this.f10200h.b(xVar.f10805a, xVar.f(), xVar.d(), 4, j, j2, xVar.c());
                return;
            }
            this.k = new ParserException("Loaded playlist has unexpected type.");
        }

        public void a(x<f> xVar, long j, long j2, boolean z) {
            c.this.f10200h.a(xVar.f10805a, xVar.f(), xVar.d(), 4, j, j2, xVar.c());
        }

        public Loader.c a(x<f> xVar, long j, long j2, IOException iOException, int i2) {
            Loader.c cVar;
            long b2 = c.this.f10196d.b(xVar.f10806b, j2, iOException, i2);
            boolean z = b2 != -9223372036854775807L;
            boolean z2 = c.this.a(this.f10202b, b2) || !z;
            if (z) {
                z2 |= a(b2);
            }
            if (z2) {
                long a2 = c.this.f10196d.a(xVar.f10806b, j2, iOException, i2);
                cVar = a2 != -9223372036854775807L ? Loader.a(false, a2) : Loader.f2661f;
            } else {
                cVar = Loader.f2660e;
            }
            c.this.f10200h.a(xVar.f10805a, xVar.f(), xVar.d(), 4, j, j2, xVar.c(), iOException, !cVar.a());
            return cVar;
        }

        public final void a(e eVar, long j) {
            e eVar2 = this.f10205e;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f10206f = elapsedRealtime;
            this.f10205e = c.this.a(eVar2, eVar);
            e eVar3 = this.f10205e;
            if (eVar3 != eVar2) {
                this.k = null;
                this.f10207g = elapsedRealtime;
                c.this.a(this.f10202b, eVar3);
            } else if (!eVar3.l) {
                e eVar4 = this.f10205e;
                if (eVar.f10223i + eVar.o.size() < eVar4.f10223i) {
                    this.k = new HlsPlaylistTracker.PlaylistResetException(this.f10202b.f10216a);
                    c.this.a(this.f10202b, -9223372036854775807L);
                } else {
                    double b2 = e.j.a.a.d.b(eVar4.k);
                    Double.isNaN(b2);
                    if (elapsedRealtime - this.f10207g > b2 * 3.5d) {
                        this.k = new HlsPlaylistTracker.PlaylistStuckException(this.f10202b.f10216a);
                        long b3 = c.this.f10196d.b(4, j, this.k, 1);
                        c.this.a(this.f10202b, b3);
                        if (b3 != -9223372036854775807L) {
                            a(b3);
                        }
                    }
                }
            }
            e eVar5 = this.f10205e;
            this.f10208h = elapsedRealtime + e.j.a.a.d.b(eVar5 != eVar2 ? eVar5.k : eVar5.k / 2);
            if (this.f10202b == c.this.m && !this.f10205e.l) {
                c();
            }
        }

        public final boolean a(long j) {
            this.f10209i = SystemClock.elapsedRealtime() + j;
            return c.this.m == this.f10202b && !c.this.e();
        }
    }

    public c(g gVar, v vVar, h hVar) {
        this.f10194b = gVar;
        this.f10195c = hVar;
        this.f10196d = vVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.m = null;
        this.n = null;
        this.l = null;
        this.p = -9223372036854775807L;
        this.f10201i.d();
        this.f10201i = null;
        for (a aVar : this.f10197e.values()) {
            aVar.f();
        }
        this.j.removeCallbacksAndMessages(null);
        this.j = null;
        this.f10197e.clear();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void b(HlsPlaylistTracker.b bVar) {
        this.f10198f.add(bVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    @Nullable
    public d c() {
        return this.l;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void d() throws IOException {
        Loader loader = this.f10201i;
        if (loader != null) {
            loader.a();
        }
        d.a aVar = this.m;
        if (aVar != null) {
            c(aVar);
        }
    }

    public final boolean e() {
        List<d.a> list = this.l.f10210d;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = this.f10197e.get(list.get(i2));
            if (elapsedRealtime > aVar.f10209i) {
                this.m = aVar.f10202b;
                aVar.c();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean b(d.a aVar) {
        return this.f10197e.get(aVar).b();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void c(d.a aVar) throws IOException {
        this.f10197e.get(aVar).e();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean b() {
        return this.o;
    }

    public final long c(e eVar, e eVar2) {
        if (eVar2.m) {
            return eVar2.f10220f;
        }
        e eVar3 = this.n;
        long j = eVar3 != null ? eVar3.f10220f : 0L;
        if (eVar == null) {
            return j;
        }
        int size = eVar.o.size();
        e.a d2 = d(eVar, eVar2);
        if (d2 != null) {
            return eVar.f10220f + d2.f10228f;
        }
        return ((long) size) == eVar2.f10223i - eVar.f10223i ? eVar.b() : j;
    }

    public final int b(e eVar, e eVar2) {
        e.a d2;
        if (eVar2.f10221g) {
            return eVar2.f10222h;
        }
        e eVar3 = this.n;
        int i2 = eVar3 != null ? eVar3.f10222h : 0;
        return (eVar == null || (d2 = d(eVar, eVar2)) == null) ? i2 : (eVar.f10222h + d2.f10227e) - eVar2.o.get(0).f10227e;
    }

    public final void d(d.a aVar) {
        if (aVar != this.m && this.l.f10210d.contains(aVar)) {
            e eVar = this.n;
            if (eVar == null || !eVar.l) {
                this.m = aVar;
                this.f10197e.get(this.m).c();
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void a(Uri uri, a0.a aVar, HlsPlaylistTracker.c cVar) {
        this.j = new Handler();
        this.f10200h = aVar;
        this.k = cVar;
        x xVar = new x(this.f10194b.a(4), uri, 4, this.f10195c.a());
        e.j.a.a.w0.e.b(this.f10201i == null);
        this.f10201i = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        aVar.a(xVar.f10805a, xVar.f10806b, this.f10201i.a(xVar, this, this.f10196d.a(xVar.f10806b)));
    }

    public static e.a d(e eVar, e eVar2) {
        int i2 = (int) (eVar2.f10223i - eVar.f10223i);
        List<e.a> list = eVar.o;
        if (i2 < list.size()) {
            return list.get(i2);
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void a(HlsPlaylistTracker.b bVar) {
        this.f10198f.remove(bVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public e a(d.a aVar, boolean z) {
        e a2 = this.f10197e.get(aVar).a();
        if (a2 != null && z) {
            d(aVar);
        }
        return a2;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public long a() {
        return this.p;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void a(d.a aVar) {
        this.f10197e.get(aVar).c();
    }

    public void a(x<f> xVar, long j, long j2) {
        d dVar;
        f e2 = xVar.e();
        boolean z = e2 instanceof e;
        if (z) {
            dVar = d.a(e2.f10232a);
        } else {
            dVar = (d) e2;
        }
        this.l = dVar;
        this.f10199g = this.f10195c.a(dVar);
        this.m = dVar.f10210d.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(dVar.f10210d);
        arrayList.addAll(dVar.f10211e);
        arrayList.addAll(dVar.f10212f);
        a(arrayList);
        a aVar = this.f10197e.get(this.m);
        if (z) {
            aVar.a((e) e2, j2);
        } else {
            aVar.c();
        }
        this.f10200h.b(xVar.f10805a, xVar.f(), xVar.d(), 4, j, j2, xVar.c());
    }

    public void a(x<f> xVar, long j, long j2, boolean z) {
        this.f10200h.a(xVar.f10805a, xVar.f(), xVar.d(), 4, j, j2, xVar.c());
    }

    public Loader.c a(x<f> xVar, long j, long j2, IOException iOException, int i2) {
        long a2 = this.f10196d.a(xVar.f10806b, j2, iOException, i2);
        boolean z = a2 == -9223372036854775807L;
        this.f10200h.a(xVar.f10805a, xVar.f(), xVar.d(), 4, j, j2, xVar.c(), iOException, z);
        if (z) {
            return Loader.f2661f;
        }
        return Loader.a(false, a2);
    }

    public final void a(List<d.a> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            d.a aVar = list.get(i2);
            this.f10197e.put(aVar, new a(aVar));
        }
    }

    public final void a(d.a aVar, e eVar) {
        if (aVar == this.m) {
            if (this.n == null) {
                this.o = !eVar.l;
                this.p = eVar.f10220f;
            }
            this.n = eVar;
            this.k.a(eVar);
        }
        int size = this.f10198f.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f10198f.get(i2).a();
        }
    }

    public final boolean a(d.a aVar, long j) {
        int size = this.f10198f.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            z |= !this.f10198f.get(i2).a(aVar, j);
        }
        return z;
    }

    public final e a(e eVar, e eVar2) {
        if (!eVar2.a(eVar)) {
            return eVar2.l ? eVar.a() : eVar;
        }
        return eVar2.a(c(eVar, eVar2), b(eVar, eVar2));
    }
}
