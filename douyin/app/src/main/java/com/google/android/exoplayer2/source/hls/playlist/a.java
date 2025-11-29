package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.d0.h;
import com.google.android.exoplayer2.source.hls.f;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.s;
import com.google.android.exoplayer2.util.a0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: DefaultHlsPlaylistTracker.java */
/* loaded from: classes.dex */
public final class a implements HlsPlaylistTracker, Loader.a<s<c>> {
    private static final double C0 = 3.5d;
    private boolean A0;
    private final f o0;
    private final s.a<c> p0;
    private final int q0;
    private t.a t0;
    private Loader u0;
    private Handler v0;
    private HlsPlaylistTracker.b w0;
    private b x0;
    private b.a y0;
    private HlsMediaPlaylist z0;
    private final List<HlsPlaylistTracker.a> s0 = new ArrayList();
    private final IdentityHashMap<b.a, RunnableC0199a> r0 = new IdentityHashMap<>();
    private long B0 = C.f4435b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class RunnableC0199a implements Loader.a<s<c>>, Runnable {
        private final b.a o0;
        private final Loader p0 = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");
        private final s<c> q0;
        private HlsMediaPlaylist r0;
        private long s0;
        private long t0;
        private long u0;
        private long v0;
        private boolean w0;
        private IOException x0;

        public RunnableC0199a(b.a aVar) {
            this.o0 = aVar;
            this.q0 = new s<>(a.this.o0.a(4), a0.b(a.this.x0.f5256a, aVar.f5254a), 4, a.this.p0);
        }

        private boolean f() {
            this.v0 = SystemClock.elapsedRealtime() + 60000;
            return a.this.y0 == this.o0 && !a.this.e();
        }

        private void g() {
            long a2 = this.p0.a(this.q0, this, a.this.q0);
            t.a aVar = a.this.t0;
            s<c> sVar = this.q0;
            aVar.a(sVar.f5596a, sVar.f5597b, a2);
        }

        public void c() {
            this.v0 = 0L;
            if (!this.w0 && !this.p0.c()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime < this.u0) {
                    this.w0 = true;
                    a.this.v0.postDelayed(this, this.u0 - elapsedRealtime);
                    return;
                }
                g();
            }
        }

        public void d() throws IOException {
            this.p0.a();
            IOException iOException = this.x0;
            if (iOException != null) {
                throw iOException;
            }
        }

        public void e() {
            this.p0.d();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.w0 = false;
            g();
        }

        public boolean b() {
            int i;
            if (this.r0 == null) {
                return false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long max = Math.max(30000L, C.b(this.r0.p));
            HlsMediaPlaylist hlsMediaPlaylist = this.r0;
            return hlsMediaPlaylist.l || (i = hlsMediaPlaylist.f5250c) == 2 || i == 1 || this.s0 + max > elapsedRealtime;
        }

        public HlsMediaPlaylist a() {
            return this.r0;
        }

        public void a(s<c> sVar, long j, long j2) {
            c d2 = sVar.d();
            if (d2 instanceof HlsMediaPlaylist) {
                a((HlsMediaPlaylist) d2);
                a.this.t0.b(sVar.f5596a, 4, j, j2, sVar.c());
                return;
            }
            this.x0 = new ParserException("Loaded playlist has unexpected type.");
        }

        public void a(s<c> sVar, long j, long j2, boolean z) {
            a.this.t0.a(sVar.f5596a, 4, j, j2, sVar.c());
        }

        public int a(s<c> sVar, long j, long j2, IOException iOException) {
            boolean z = iOException instanceof ParserException;
            a.this.t0.a(sVar.f5596a, 4, j, j2, sVar.c(), iOException, z);
            boolean a2 = h.a(iOException);
            boolean z2 = a.this.a(this.o0, a2) || !a2;
            if (z) {
                return 3;
            }
            if (a2) {
                z2 |= f();
            }
            return z2 ? 0 : 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(HlsMediaPlaylist hlsMediaPlaylist) {
            HlsMediaPlaylist hlsMediaPlaylist2 = this.r0;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.s0 = elapsedRealtime;
            this.r0 = a.this.b(hlsMediaPlaylist2, hlsMediaPlaylist);
            HlsMediaPlaylist hlsMediaPlaylist3 = this.r0;
            if (hlsMediaPlaylist3 != hlsMediaPlaylist2) {
                this.x0 = null;
                this.t0 = elapsedRealtime;
                a.this.a(this.o0, hlsMediaPlaylist3);
            } else if (!hlsMediaPlaylist3.l) {
                HlsMediaPlaylist hlsMediaPlaylist4 = this.r0;
                if (hlsMediaPlaylist.h + hlsMediaPlaylist.o.size() < hlsMediaPlaylist4.h) {
                    this.x0 = new HlsPlaylistTracker.PlaylistResetException(this.o0.f5254a);
                    a.this.a(this.o0, false);
                } else if (elapsedRealtime - this.t0 > C.b(hlsMediaPlaylist4.j) * a.C0) {
                    this.x0 = new HlsPlaylistTracker.PlaylistStuckException(this.o0.f5254a);
                    a.this.a(this.o0, true);
                    f();
                }
            }
            HlsMediaPlaylist hlsMediaPlaylist5 = this.r0;
            long j = hlsMediaPlaylist5.j;
            if (hlsMediaPlaylist5 == hlsMediaPlaylist2) {
                j /= 2;
            }
            this.u0 = elapsedRealtime + C.b(j);
            if (this.o0 == a.this.y0 && !this.r0.l) {
                c();
            }
        }
    }

    public a(f fVar, int i, s.a<c> aVar) {
        this.o0 = fVar;
        this.q0 = i;
        this.p0 = aVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.y0 = null;
        this.z0 = null;
        this.x0 = null;
        this.B0 = C.f4435b;
        this.u0.d();
        this.u0 = null;
        for (RunnableC0199a aVar : this.r0.values()) {
            aVar.e();
        }
        this.v0.removeCallbacksAndMessages(null);
        this.v0 = null;
        this.r0.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        List<b.a> list = this.x0.f5252c;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            RunnableC0199a aVar = this.r0.get(list.get(i));
            if (elapsedRealtime > aVar.v0) {
                this.y0 = aVar.o0;
                aVar.c();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void b(HlsPlaylistTracker.a aVar) {
        this.s0.add(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public b c() {
        return this.x0;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void d() throws IOException {
        Loader loader = this.u0;
        if (loader != null) {
            loader.a();
        }
        b.a aVar = this.y0;
        if (aVar != null) {
            d(aVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void b(b.a aVar) {
        this.r0.get(aVar).c();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean c(b.a aVar) {
        return this.r0.get(aVar).b();
    }

    private int c(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        HlsMediaPlaylist.a a2;
        if (hlsMediaPlaylist2.f) {
            return hlsMediaPlaylist2.g;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.z0;
        int i = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.g : 0;
        return (hlsMediaPlaylist == null || (a2 = a(hlsMediaPlaylist, hlsMediaPlaylist2)) == null) ? i : (hlsMediaPlaylist.g + a2.r0) - hlsMediaPlaylist2.o.get(0).r0;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean b() {
        return this.A0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HlsMediaPlaylist b(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (!hlsMediaPlaylist2.a(hlsMediaPlaylist)) {
            return hlsMediaPlaylist2.l ? hlsMediaPlaylist.a() : hlsMediaPlaylist;
        }
        return hlsMediaPlaylist2.a(d(hlsMediaPlaylist, hlsMediaPlaylist2), c(hlsMediaPlaylist, hlsMediaPlaylist2));
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void d(b.a aVar) throws IOException {
        this.r0.get(aVar).d();
    }

    private long d(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.m) {
            return hlsMediaPlaylist2.e;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.z0;
        long j = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.e : 0L;
        if (hlsMediaPlaylist == null) {
            return j;
        }
        int size = hlsMediaPlaylist.o.size();
        HlsMediaPlaylist.a a2 = a(hlsMediaPlaylist, hlsMediaPlaylist2);
        if (a2 != null) {
            return hlsMediaPlaylist.e + a2.s0;
        }
        return ((long) size) == hlsMediaPlaylist2.h - hlsMediaPlaylist.h ? hlsMediaPlaylist.b() : j;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void a(Uri uri, t.a aVar, HlsPlaylistTracker.b bVar) {
        this.v0 = new Handler();
        this.t0 = aVar;
        this.w0 = bVar;
        s sVar = new s(this.o0.a(4), uri, 4, this.p0);
        com.google.android.exoplayer2.util.a.b(this.u0 == null);
        this.u0 = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        aVar.a(sVar.f5596a, sVar.f5597b, this.u0.a(sVar, this, this.q0));
    }

    private void e(b.a aVar) {
        if (aVar != this.y0 && this.x0.f5252c.contains(aVar)) {
            HlsMediaPlaylist hlsMediaPlaylist = this.z0;
            if (hlsMediaPlaylist == null || !hlsMediaPlaylist.l) {
                this.y0 = aVar;
                this.r0.get(this.y0).c();
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void a(HlsPlaylistTracker.a aVar) {
        this.s0.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public HlsMediaPlaylist a(b.a aVar) {
        HlsMediaPlaylist a2 = this.r0.get(aVar).a();
        if (a2 != null) {
            e(aVar);
        }
        return a2;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public long a() {
        return this.B0;
    }

    public void a(s<c> sVar, long j, long j2) {
        b bVar;
        c d2 = sVar.d();
        boolean z = d2 instanceof HlsMediaPlaylist;
        if (z) {
            bVar = b.a(d2.f5256a);
        } else {
            bVar = (b) d2;
        }
        this.x0 = bVar;
        this.y0 = bVar.f5252c.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(bVar.f5252c);
        arrayList.addAll(bVar.f5253d);
        arrayList.addAll(bVar.e);
        a(arrayList);
        RunnableC0199a aVar = this.r0.get(this.y0);
        if (z) {
            aVar.a((HlsMediaPlaylist) d2);
        } else {
            aVar.c();
        }
        this.t0.b(sVar.f5596a, 4, j, j2, sVar.c());
    }

    public void a(s<c> sVar, long j, long j2, boolean z) {
        this.t0.a(sVar.f5596a, 4, j, j2, sVar.c());
    }

    public int a(s<c> sVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.t0.a(sVar.f5596a, 4, j, j2, sVar.c(), iOException, z);
        return z ? 3 : 0;
    }

    private void a(List<b.a> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            b.a aVar = list.get(i);
            this.r0.put(aVar, new RunnableC0199a(aVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b.a aVar, HlsMediaPlaylist hlsMediaPlaylist) {
        if (aVar == this.y0) {
            if (this.z0 == null) {
                this.A0 = !hlsMediaPlaylist.l;
                this.B0 = hlsMediaPlaylist.e;
            }
            this.z0 = hlsMediaPlaylist;
            this.w0.a(hlsMediaPlaylist);
        }
        int size = this.s0.size();
        for (int i = 0; i < size; i++) {
            this.s0.get(i).g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(b.a aVar, boolean z) {
        int size = this.s0.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            z2 |= !this.s0.get(i).a(aVar, z);
        }
        return z2;
    }

    private static HlsMediaPlaylist.a a(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        int i = (int) (hlsMediaPlaylist2.h - hlsMediaPlaylist.h);
        List<HlsMediaPlaylist.a> list = hlsMediaPlaylist.o;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }
}
