package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.hls.AbstractC6487f;
import com.google.android.exoplayer2.source.hls.playlist.C6507b;
import com.google.android.exoplayer2.source.hls.playlist.C6509c;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.p204a.C6367h;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6811ac;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.a */
/* loaded from: classes4.dex */
public final class C6505a implements HlsPlaylistTracker, Loader.AbstractC6739a<C6800t<AbstractC6512d>> {

    /* renamed from: a */
    private static final double f20586a = 3.5d;

    /* renamed from: b */
    private final AbstractC6487f f20587b;

    /* renamed from: c */
    private final C6800t.AbstractC6801a<AbstractC6512d> f20588c;

    /* renamed from: d */
    private final int f20589d;

    /* renamed from: g */
    private AbstractC6568t.C6569a f20592g;

    /* renamed from: h */
    private Loader f20593h;

    /* renamed from: i */
    private Handler f20594i;

    /* renamed from: j */
    private HlsPlaylistTracker.AbstractC6504b f20595j;

    /* renamed from: k */
    private C6507b f20596k;

    /* renamed from: l */
    private C6507b.C6508a f20597l;

    /* renamed from: m */
    private C6509c f20598m;

    /* renamed from: n */
    private boolean f20599n;

    /* renamed from: f */
    private final List<HlsPlaylistTracker.AbstractC6503a> f20591f = new ArrayList();

    /* renamed from: e */
    private final IdentityHashMap<C6507b.C6508a, RunnableC6506a> f20590e = new IdentityHashMap<>();

    /* renamed from: o */
    private long f20600o = C6011c.f17743b;

    public C6505a(AbstractC6487f fVar, int i, C6800t.AbstractC6801a<AbstractC6512d> aVar) {
        this.f20587b = fVar;
        this.f20589d = i;
        this.f20588c = aVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo49123a(Uri uri, AbstractC6568t.C6569a aVar, HlsPlaylistTracker.AbstractC6504b bVar) {
        this.f20594i = new Handler();
        this.f20592g = aVar;
        this.f20595j = bVar;
        C6800t tVar = new C6800t(this.f20587b.mo49203a(4), uri, 4, this.f20588c);
        C6808a.m47822b(this.f20593h == null);
        this.f20593h = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        aVar.m48862a(tVar.f22439a, tVar.f22440b, this.f20593h.m48078a(tVar, this, this.f20589d));
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo49124a() {
        this.f20597l = null;
        this.f20598m = null;
        this.f20596k = null;
        this.f20600o = C6011c.f17743b;
        this.f20593h.m48070d();
        this.f20593h = null;
        for (RunnableC6506a aVar : this.f20590e.values()) {
            aVar.m49080c();
        }
        this.f20594i.removeCallbacksAndMessages(null);
        this.f20594i = null;
        this.f20590e.clear();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo49122a(HlsPlaylistTracker.AbstractC6503a aVar) {
        this.f20591f.add(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public void mo49108b(HlsPlaylistTracker.AbstractC6503a aVar) {
        this.f20591f.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public C6507b mo49109b() {
        return this.f20596k;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public C6509c mo49117a(C6507b.C6508a aVar) {
        C6509c a = this.f20590e.get(aVar).m49089a();
        if (a != null) {
            m49094e(aVar);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public long mo49104c() {
        return this.f20600o;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public boolean mo49106b(C6507b.C6508a aVar) {
        return this.f20590e.get(aVar).m49082b();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: d */
    public void mo49100d() throws IOException {
        Loader loader = this.f20593h;
        if (loader != null) {
            loader.mo47860a();
        }
        C6507b.C6508a aVar = this.f20597l;
        if (aVar != null) {
            mo49102c(aVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public void mo49102c(C6507b.C6508a aVar) throws IOException {
        this.f20590e.get(aVar).m49078e();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: d */
    public void mo49098d(C6507b.C6508a aVar) {
        this.f20590e.get(aVar).m49079d();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: e */
    public boolean mo49096e() {
        return this.f20599n;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48069a(C6800t<AbstractC6512d> tVar, long j, long j2) {
        C6507b bVar;
        AbstractC6512d c = tVar.m47855c();
        boolean z = c instanceof C6509c;
        if (z) {
            bVar = C6507b.m49075a(c.f20646r);
        } else {
            bVar = (C6507b) c;
        }
        this.f20596k = bVar;
        this.f20597l = bVar.f20612a.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(bVar.f20612a);
        arrayList.addAll(bVar.f20613b);
        arrayList.addAll(bVar.f20614c);
        m49110a(arrayList);
        RunnableC6506a aVar = this.f20590e.get(this.f20597l);
        if (z) {
            aVar.m49086a((C6509c) c);
        } else {
            aVar.m49079d();
        }
        this.f20592g.m48861a(tVar.f22439a, 4, j, j2, tVar.m47854d());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48067a(C6800t<AbstractC6512d> tVar, long j, long j2, boolean z) {
        this.f20592g.m48855b(tVar.f22439a, 4, j, j2, tVar.m47854d());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo48068a(C6800t<AbstractC6512d> tVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f20592g.m48860a(tVar.f22439a, 4, j, j2, tVar.m47854d(), iOException, z);
        return z ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m49093f() {
        List<C6507b.C6508a> list = this.f20596k.f20612a;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            RunnableC6506a aVar = this.f20590e.get(list.get(i));
            if (elapsedRealtime > aVar.f20609i) {
                this.f20597l = aVar.f20602b;
                aVar.m49079d();
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    private void m49094e(C6507b.C6508a aVar) {
        if (aVar != this.f20597l && this.f20596k.f20612a.contains(aVar)) {
            C6509c cVar = this.f20598m;
            if (cVar == null || !cVar.f20631m) {
                this.f20597l = aVar;
                this.f20590e.get(this.f20597l).m49079d();
            }
        }
    }

    /* renamed from: a */
    private void m49110a(List<C6507b.C6508a> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C6507b.C6508a aVar = list.get(i);
            this.f20590e.put(aVar, new RunnableC6506a(aVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m49116a(C6507b.C6508a aVar, C6509c cVar) {
        if (aVar == this.f20597l) {
            if (this.f20598m == null) {
                this.f20599n = !cVar.f20631m;
                this.f20600o = cVar.f20624f;
            }
            this.f20598m = cVar;
            this.f20595j.mo49125a(cVar);
        }
        int size = this.f20591f.size();
        for (int i = 0; i < size; i++) {
            this.f20591f.get(i).mo49126h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m49115a(C6507b.C6508a aVar, boolean z) {
        int size = this.f20591f.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            z2 |= !this.f20591f.get(i).mo49127a(aVar, z);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C6509c m49114a(C6509c cVar, C6509c cVar2) {
        if (!cVar2.m49069a(cVar)) {
            return cVar2.f20631m ? cVar.m49068b() : cVar;
        }
        return cVar2.m49070a(m49105b(cVar, cVar2), m49101c(cVar, cVar2));
    }

    /* renamed from: b */
    private long m49105b(C6509c cVar, C6509c cVar2) {
        if (cVar2.f20632n) {
            return cVar2.f20624f;
        }
        C6509c cVar3 = this.f20598m;
        long j = cVar3 != null ? cVar3.f20624f : 0L;
        if (cVar == null) {
            return j;
        }
        int size = cVar.f20634p.size();
        C6509c.C6511b d = m49097d(cVar, cVar2);
        if (d != null) {
            return cVar.f20624f + d.f20640e;
        }
        return ((long) size) == cVar2.f20627i - cVar.f20627i ? cVar.m49071a() : j;
    }

    /* renamed from: c */
    private int m49101c(C6509c cVar, C6509c cVar2) {
        C6509c.C6511b d;
        if (cVar2.f20625g) {
            return cVar2.f20626h;
        }
        C6509c cVar3 = this.f20598m;
        int i = cVar3 != null ? cVar3.f20626h : 0;
        return (cVar == null || (d = m49097d(cVar, cVar2)) == null) ? i : (cVar.f20626h + d.f20639d) - cVar2.f20634p.get(0).f20639d;
    }

    /* renamed from: d */
    private static C6509c.C6511b m49097d(C6509c cVar, C6509c cVar2) {
        int i = (int) (cVar2.f20627i - cVar.f20627i);
        List<C6509c.C6511b> list = cVar.f20634p;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.a$a */
    /* loaded from: classes4.dex */
    public final class RunnableC6506a implements Loader.AbstractC6739a<C6800t<AbstractC6512d>>, Runnable {

        /* renamed from: b */
        private final C6507b.C6508a f20602b;

        /* renamed from: c */
        private final Loader f20603c = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: d */
        private final C6800t<AbstractC6512d> f20604d;

        /* renamed from: e */
        private C6509c f20605e;

        /* renamed from: f */
        private long f20606f;

        /* renamed from: g */
        private long f20607g;

        /* renamed from: h */
        private long f20608h;

        /* renamed from: i */
        private long f20609i;

        /* renamed from: j */
        private boolean f20610j;

        /* renamed from: k */
        private IOException f20611k;

        public RunnableC6506a(C6507b.C6508a aVar) {
            this.f20602b = aVar;
            this.f20604d = new C6800t<>(C6505a.this.f20587b.mo49203a(4), C6811ac.m47804a(C6505a.this.f20596k.f20646r, aVar.f20617a), 4, C6505a.this.f20588c);
        }

        /* renamed from: a */
        public C6509c m49089a() {
            return this.f20605e;
        }

        /* renamed from: b */
        public boolean m49082b() {
            if (this.f20605e == null) {
                return false;
            }
            return this.f20605e.f20631m || this.f20605e.f20622d == 2 || this.f20605e.f20622d == 1 || this.f20606f + Math.max(30000L, C6011c.m50783a(this.f20605e.f20635q)) > SystemClock.elapsedRealtime();
        }

        /* renamed from: c */
        public void m49080c() {
            this.f20603c.m48070d();
        }

        /* renamed from: d */
        public void m49079d() {
            this.f20609i = 0L;
            if (!this.f20610j && !this.f20603c.m48073b()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime < this.f20608h) {
                    this.f20610j = true;
                    C6505a.this.f20594i.postDelayed(this, this.f20608h - elapsedRealtime);
                    return;
                }
                m49077f();
            }
        }

        /* renamed from: e */
        public void m49078e() throws IOException {
            this.f20603c.mo47860a();
            IOException iOException = this.f20611k;
            if (iOException != null) {
                throw iOException;
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo48069a(C6800t<AbstractC6512d> tVar, long j, long j2) {
            AbstractC6512d c = tVar.m47855c();
            if (c instanceof C6509c) {
                m49086a((C6509c) c);
                C6505a.this.f20592g.m48861a(tVar.f22439a, 4, j, j2, tVar.m47854d());
                return;
            }
            this.f20611k = new ParserException("Loaded playlist has unexpected type.");
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo48067a(C6800t<AbstractC6512d> tVar, long j, long j2, boolean z) {
            C6505a.this.f20592g.m48855b(tVar.f22439a, 4, j, j2, tVar.m47854d());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo48068a(C6800t<AbstractC6512d> tVar, long j, long j2, IOException iOException) {
            boolean z = iOException instanceof ParserException;
            C6505a.this.f20592g.m48860a(tVar.f22439a, 4, j, j2, tVar.m47854d(), iOException, z);
            boolean a = C6367h.m49588a(iOException);
            boolean z2 = C6505a.this.m49115a(this.f20602b, a) || !a;
            if (z) {
                return 3;
            }
            if (a) {
                z2 |= m49076g();
            }
            return z2 ? 0 : 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20610j = false;
            m49077f();
        }

        /* renamed from: f */
        private void m49077f() {
            C6505a.this.f20592g.m48862a(this.f20604d.f22439a, this.f20604d.f22440b, this.f20603c.m48078a(this.f20604d, this, C6505a.this.f20589d));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m49086a(C6509c cVar) {
            C6509c cVar2 = this.f20605e;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f20606f = elapsedRealtime;
            this.f20605e = C6505a.this.m49114a(cVar2, cVar);
            C6509c cVar3 = this.f20605e;
            if (cVar3 != cVar2) {
                this.f20611k = null;
                this.f20607g = elapsedRealtime;
                C6505a.this.m49116a(this.f20602b, cVar3);
            } else if (!cVar3.f20631m) {
                if (cVar.f20627i + cVar.f20634p.size() < this.f20605e.f20627i) {
                    this.f20611k = new HlsPlaylistTracker.PlaylistResetException(this.f20602b.f20617a);
                    C6505a.this.m49115a(this.f20602b, false);
                } else {
                    double a = C6011c.m50783a(this.f20605e.f20629k);
                    Double.isNaN(a);
                    if (elapsedRealtime - this.f20607g > a * C6505a.f20586a) {
                        this.f20611k = new HlsPlaylistTracker.PlaylistStuckException(this.f20602b.f20617a);
                        C6505a.this.m49115a(this.f20602b, true);
                        m49076g();
                    }
                }
            }
            C6509c cVar4 = this.f20605e;
            this.f20608h = elapsedRealtime + C6011c.m50783a(cVar4 != cVar2 ? cVar4.f20629k : cVar4.f20629k / 2);
            if (this.f20602b == C6505a.this.f20597l && !this.f20605e.f20631m) {
                m49079d();
            }
        }

        /* renamed from: g */
        private boolean m49076g() {
            this.f20609i = SystemClock.elapsedRealtime() + 60000;
            return C6505a.this.f20597l == this.f20602b && !C6505a.this.m49093f();
        }
    }
}
