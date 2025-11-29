package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.a0;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.c;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.source.i;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.s;
import java.io.IOException;
import java.util.List;

/* compiled from: HlsMediaSource.java */
/* loaded from: classes.dex */
public final class k extends c implements HlsPlaylistTracker.b {
    public static final int B0 = 3;
    @Nullable
    private final Object A0;
    private final g t0;
    private final Uri u0;
    private final f v0;
    private final g w0;
    private final int x0;
    private final boolean y0;
    private final HlsPlaylistTracker z0;

    /* compiled from: HlsMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b implements AdsMediaSource.f {

        /* renamed from: a  reason: collision with root package name */
        private final f f5244a;

        /* renamed from: b  reason: collision with root package name */
        private g f5245b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private s.a<com.google.android.exoplayer2.source.hls.playlist.c> f5246c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private HlsPlaylistTracker f5247d;
        private g e;
        private int f;
        private boolean g;
        private boolean h;
        @Nullable
        private Object i;

        public b(h.a aVar) {
            this(new c(aVar));
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.f
        public int[] a() {
            return new int[]{2};
        }

        public b(f fVar) {
            this.f5244a = (f) com.google.android.exoplayer2.util.a.a(fVar);
            this.f5245b = g.f5241a;
            this.f = 3;
            this.e = new i();
        }

        public b a(Object obj) {
            com.google.android.exoplayer2.util.a.b(!this.h);
            this.i = obj;
            return this;
        }

        public b a(g gVar) {
            com.google.android.exoplayer2.util.a.b(!this.h);
            this.f5245b = (g) com.google.android.exoplayer2.util.a.a(gVar);
            return this;
        }

        public b a(int i) {
            com.google.android.exoplayer2.util.a.b(!this.h);
            this.f = i;
            return this;
        }

        public b a(s.a<com.google.android.exoplayer2.source.hls.playlist.c> aVar) {
            boolean z = true;
            com.google.android.exoplayer2.util.a.b(!this.h);
            if (this.f5247d != null) {
                z = false;
            }
            com.google.android.exoplayer2.util.a.b(z, "A playlist tracker has already been set.");
            this.f5246c = (s.a) com.google.android.exoplayer2.util.a.a(aVar);
            return this;
        }

        public b a(HlsPlaylistTracker hlsPlaylistTracker) {
            boolean z = true;
            com.google.android.exoplayer2.util.a.b(!this.h);
            if (this.f5246c != null) {
                z = false;
            }
            com.google.android.exoplayer2.util.a.b(z, "A playlist parser has already been set.");
            this.f5247d = (HlsPlaylistTracker) com.google.android.exoplayer2.util.a.a(hlsPlaylistTracker);
            return this;
        }

        public b a(g gVar) {
            com.google.android.exoplayer2.util.a.b(!this.h);
            this.e = (g) com.google.android.exoplayer2.util.a.a(gVar);
            return this;
        }

        public b a(boolean z) {
            com.google.android.exoplayer2.util.a.b(!this.h);
            this.g = z;
            return this;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.f
        public k a(Uri uri) {
            this.h = true;
            if (this.f5247d == null) {
                f fVar = this.f5244a;
                int i = this.f;
                s.a aVar = this.f5246c;
                if (aVar == null) {
                    aVar = new d();
                }
                this.f5247d = new com.google.android.exoplayer2.source.hls.playlist.a(fVar, i, aVar);
            }
            return new k(uri, this.f5244a, this.f5245b, this.e, this.f, this.f5247d, this.g, this.i);
        }

        @Deprecated
        public k a(Uri uri, @Nullable Handler handler, @Nullable t tVar) {
            k a2 = a(uri);
            if (!(handler == null || tVar == null)) {
                a2.a(handler, tVar);
            }
            return a2;
        }
    }

    static {
        com.google.android.exoplayer2.k.a("goog.exo.hls");
    }

    @Override // com.google.android.exoplayer2.source.c
    public void a(com.google.android.exoplayer2.g gVar, boolean z) {
        this.z0.a(this.u0, a((s.a) null), this);
    }

    @Override // com.google.android.exoplayer2.source.c
    public void c() {
        HlsPlaylistTracker hlsPlaylistTracker = this.z0;
        if (hlsPlaylistTracker != null) {
            hlsPlaylistTracker.stop();
        }
    }

    @Deprecated
    public k(Uri uri, h.a aVar, Handler handler, t tVar) {
        this(uri, aVar, 3, handler, tVar);
    }

    @Deprecated
    public k(Uri uri, h.a aVar, int i, Handler handler, t tVar) {
        this(uri, new c(aVar), g.f5241a, i, handler, tVar, new d());
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a() throws IOException {
        this.z0.d();
    }

    @Deprecated
    public k(Uri uri, f fVar, g gVar, int i, Handler handler, t tVar, s.a<com.google.android.exoplayer2.source.hls.playlist.c> aVar) {
        this(uri, fVar, gVar, new i(), i, new com.google.android.exoplayer2.source.hls.playlist.a(fVar, i, new d()), false, null);
        if (handler != null && tVar != null) {
            a(handler, tVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.s
    public r a(s.a aVar, com.google.android.exoplayer2.upstream.b bVar) {
        com.google.android.exoplayer2.util.a.a(aVar.f5281a == 0);
        return new j(this.t0, this.z0, this.v0, this.x0, a(aVar), bVar, this.w0, this.y0);
    }

    private k(Uri uri, f fVar, g gVar, g gVar2, int i, HlsPlaylistTracker hlsPlaylistTracker, boolean z, @Nullable Object obj) {
        this.u0 = uri;
        this.v0 = fVar;
        this.t0 = gVar;
        this.w0 = gVar2;
        this.x0 = i;
        this.z0 = hlsPlaylistTracker;
        this.y0 = z;
        this.A0 = obj;
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a(r rVar) {
        ((j) rVar).h();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public void a(HlsMediaPlaylist hlsMediaPlaylist) {
        a0 a0Var;
        long j;
        long b2 = hlsMediaPlaylist.m ? C.b(hlsMediaPlaylist.e) : -9223372036854775807L;
        int i = hlsMediaPlaylist.f5250c;
        long j2 = (i == 2 || i == 1) ? b2 : -9223372036854775807L;
        long j3 = hlsMediaPlaylist.f5251d;
        if (this.z0.b()) {
            long a2 = hlsMediaPlaylist.e - this.z0.a();
            long j4 = hlsMediaPlaylist.l ? a2 + hlsMediaPlaylist.p : -9223372036854775807L;
            List<HlsMediaPlaylist.a> list = hlsMediaPlaylist.o;
            if (j3 == C.f4435b) {
                j = list.isEmpty() ? 0L : list.get(Math.max(0, list.size() - 3)).s0;
            } else {
                j = j3;
            }
            a0Var = new a0(j2, b2, j4, hlsMediaPlaylist.p, a2, j, true, !hlsMediaPlaylist.l, this.A0);
        } else {
            long j5 = j3 == C.f4435b ? 0L : j3;
            long j6 = hlsMediaPlaylist.p;
            a0Var = new a0(j2, b2, j6, j6, 0L, j5, true, false, this.A0);
        }
        a(a0Var, new h(this.z0.c(), hlsMediaPlaylist));
    }
}
