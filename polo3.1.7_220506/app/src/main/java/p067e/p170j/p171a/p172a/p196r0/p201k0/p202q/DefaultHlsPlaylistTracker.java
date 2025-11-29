package p067e.p170j.p171a.p172a.p196r0.p201k0.p202q;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.Loader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.p201k0.HlsDataSourceFactory;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMasterPlaylist;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMediaPlaylist;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.ParsingLoadable;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.UriUtil;

/* renamed from: e.j.a.a.r0.k0.q.c */
/* loaded from: classes.dex */
public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader.AbstractC1510b<ParsingLoadable<HlsPlaylist>> {

    /* renamed from: q */
    public static final HlsPlaylistTracker.AbstractC1478a f15424q = C4547a.f15422a;

    /* renamed from: b */
    public final HlsDataSourceFactory f15425b;

    /* renamed from: c */
    public final HlsPlaylistParserFactory f15426c;

    /* renamed from: d */
    public final LoadErrorHandlingPolicy f15427d;
    @Nullable

    /* renamed from: g */
    public ParsingLoadable.AbstractC4630a<HlsPlaylist> f15430g;
    @Nullable

    /* renamed from: h */
    public MediaSourceEventListener.C4483a f15431h;
    @Nullable

    /* renamed from: i */
    public Loader f15432i;
    @Nullable

    /* renamed from: j */
    public Handler f15433j;
    @Nullable

    /* renamed from: k */
    public HlsPlaylistTracker.AbstractC1480c f15434k;
    @Nullable

    /* renamed from: l */
    public HlsMasterPlaylist f15435l;
    @Nullable

    /* renamed from: m */
    public HlsMasterPlaylist.C4549a f15436m;
    @Nullable

    /* renamed from: n */
    public HlsMediaPlaylist f15437n;

    /* renamed from: o */
    public boolean f15438o;

    /* renamed from: f */
    public final List<HlsPlaylistTracker.AbstractC1479b> f15429f = new ArrayList();

    /* renamed from: e */
    public final IdentityHashMap<HlsMasterPlaylist.C4549a, RunnableC4548a> f15428e = new IdentityHashMap<>();

    /* renamed from: p */
    public long f15439p = -9223372036854775807L;

    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* renamed from: e.j.a.a.r0.k0.q.c$a */
    /* loaded from: classes.dex */
    public final class RunnableC4548a implements Loader.AbstractC1510b<ParsingLoadable<HlsPlaylist>>, Runnable {

        /* renamed from: b */
        public final HlsMasterPlaylist.C4549a f15440b;

        /* renamed from: c */
        public final Loader f15441c = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: d */
        public final ParsingLoadable<HlsPlaylist> f15442d;

        /* renamed from: e */
        public HlsMediaPlaylist f15443e;

        /* renamed from: f */
        public long f15444f;

        /* renamed from: g */
        public long f15445g;

        /* renamed from: h */
        public long f15446h;

        /* renamed from: i */
        public long f15447i;

        /* renamed from: j */
        public boolean f15448j;

        /* renamed from: k */
        public IOException f15449k;

        public RunnableC4548a(HlsMasterPlaylist.C4549a aVar) {
            this.f15440b = aVar;
            this.f15442d = new ParsingLoadable<>(DefaultHlsPlaylistTracker.this.f15425b.mo7302a(4), UriUtil.m6293b(DefaultHlsPlaylistTracker.this.f15435l.f15484a, aVar.f15458a), 4, DefaultHlsPlaylistTracker.this.f15430g);
        }

        /* renamed from: c */
        public void m7187c() {
            this.f15447i = 0L;
            if (!this.f15448j && !this.f15441c.m18888c()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime < this.f15446h) {
                    this.f15448j = true;
                    DefaultHlsPlaylistTracker.this.f15433j.postDelayed(this, this.f15446h - elapsedRealtime);
                    return;
                }
                m7186d();
            }
        }

        /* renamed from: d */
        public final void m7186d() {
            long a = this.f15441c.m18896a(this.f15442d, this, DefaultHlsPlaylistTracker.this.f15427d.mo6415a(this.f15442d.f16369b));
            MediaSourceEventListener.C4483a aVar = DefaultHlsPlaylistTracker.this.f15431h;
            ParsingLoadable<HlsPlaylist> xVar = this.f15442d;
            aVar.m7659a(xVar.f16368a, xVar.f16369b, a);
        }

        /* renamed from: e */
        public void m7185e() throws IOException {
            this.f15441c.mo6412a();
            IOException iOException = this.f15449k;
            if (iOException != null) {
                throw iOException;
            }
        }

        /* renamed from: f */
        public void m7184f() {
            this.f15441c.m18887d();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15448j = false;
            m7186d();
        }

        /* renamed from: b */
        public boolean m7189b() {
            int i;
            if (this.f15443e == null) {
                return false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long max = Math.max(30000L, C.m8806b(this.f15443e.f15472p));
            HlsMediaPlaylist eVar = this.f15443e;
            return eVar.f15468l || (i = eVar.f15460d) == 2 || i == 1 || this.f15444f + max > elapsedRealtime;
        }

        /* renamed from: a */
        public HlsMediaPlaylist m7197a() {
            return this.f15443e;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo7094a(ParsingLoadable<HlsPlaylist> xVar, long j, long j2) {
            HlsPlaylist e = xVar.m6407e();
            if (e instanceof HlsMediaPlaylist) {
                m7193a((HlsMediaPlaylist) e, j2);
                DefaultHlsPlaylistTracker.this.f15431h.m7648b(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), 4, j, j2, xVar.m6409c());
                return;
            }
            this.f15449k = new ParserException("Loaded playlist has unexpected type.");
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo7092a(ParsingLoadable<HlsPlaylist> xVar, long j, long j2, boolean z) {
            DefaultHlsPlaylistTracker.this.f15431h.m7656a(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), 4, j, j2, xVar.m6409c());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Loader.C1511c mo7093a(ParsingLoadable<HlsPlaylist> xVar, long j, long j2, IOException iOException, int i) {
            Loader.C1511c cVar;
            long b = DefaultHlsPlaylistTracker.this.f15427d.mo6413b(xVar.f16369b, j2, iOException, i);
            boolean z = b != -9223372036854775807L;
            boolean z2 = DefaultHlsPlaylistTracker.this.m7223a(this.f15440b, b) || !z;
            if (z) {
                z2 |= m7196a(b);
            }
            if (z2) {
                long a = DefaultHlsPlaylistTracker.this.f15427d.mo6414a(xVar.f16369b, j2, iOException, i);
                cVar = a != -9223372036854775807L ? Loader.m18891a(false, a) : Loader.f3772f;
            } else {
                cVar = Loader.f3771e;
            }
            DefaultHlsPlaylistTracker.this.f15431h.m7655a(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), 4, j, j2, xVar.m6409c(), iOException, !cVar.m18886a());
            return cVar;
        }

        /* renamed from: a */
        public final void m7193a(HlsMediaPlaylist eVar, long j) {
            HlsMediaPlaylist eVar2 = this.f15443e;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f15444f = elapsedRealtime;
            this.f15443e = DefaultHlsPlaylistTracker.this.m7220a(eVar2, eVar);
            HlsMediaPlaylist eVar3 = this.f15443e;
            if (eVar3 != eVar2) {
                this.f15449k = null;
                this.f15445g = elapsedRealtime;
                DefaultHlsPlaylistTracker.this.m7222a(this.f15440b, eVar3);
            } else if (!eVar3.f15468l) {
                HlsMediaPlaylist eVar4 = this.f15443e;
                if (eVar.f15465i + eVar.f15471o.size() < eVar4.f15465i) {
                    this.f15449k = new HlsPlaylistTracker.PlaylistResetException(this.f15440b.f15458a);
                    DefaultHlsPlaylistTracker.this.m7223a(this.f15440b, -9223372036854775807L);
                } else {
                    double b = C.m8806b(eVar4.f15467k);
                    Double.isNaN(b);
                    if (elapsedRealtime - this.f15445g > b * 3.5d) {
                        this.f15449k = new HlsPlaylistTracker.PlaylistStuckException(this.f15440b.f15458a);
                        long b2 = DefaultHlsPlaylistTracker.this.f15427d.mo6413b(4, j, this.f15449k, 1);
                        DefaultHlsPlaylistTracker.this.m7223a(this.f15440b, b2);
                        if (b2 != -9223372036854775807L) {
                            m7196a(b2);
                        }
                    }
                }
            }
            HlsMediaPlaylist eVar5 = this.f15443e;
            this.f15446h = elapsedRealtime + C.m8806b(eVar5 != eVar2 ? eVar5.f15467k : eVar5.f15467k / 2);
            if (this.f15440b == DefaultHlsPlaylistTracker.this.f15436m && !this.f15443e.f15468l) {
                m7187c();
            }
        }

        /* renamed from: a */
        public final boolean m7196a(long j) {
            this.f15447i = SystemClock.elapsedRealtime() + j;
            return DefaultHlsPlaylistTracker.this.f15436m == this.f15440b && !DefaultHlsPlaylistTracker.this.m7202e();
        }
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory gVar, LoadErrorHandlingPolicy vVar, HlsPlaylistParserFactory hVar) {
        this.f15425b = gVar;
        this.f15426c = hVar;
        this.f15427d = vVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.f15436m = null;
        this.f15437n = null;
        this.f15435l = null;
        this.f15439p = -9223372036854775807L;
        this.f15432i.m18887d();
        this.f15432i = null;
        for (RunnableC4548a aVar : this.f15428e.values()) {
            aVar.m7184f();
        }
        this.f15433j.removeCallbacksAndMessages(null);
        this.f15433j = null;
        this.f15428e.clear();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public void mo7214b(HlsPlaylistTracker.AbstractC1479b bVar) {
        this.f15429f.add(bVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    @Nullable
    /* renamed from: c */
    public HlsMasterPlaylist mo7210c() {
        return this.f15435l;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: d */
    public void mo7206d() throws IOException {
        Loader loader = this.f15432i;
        if (loader != null) {
            loader.mo6412a();
        }
        HlsMasterPlaylist.C4549a aVar = this.f15436m;
        if (aVar != null) {
            mo7208c(aVar);
        }
    }

    /* renamed from: e */
    public final boolean m7202e() {
        List<HlsMasterPlaylist.C4549a> list = this.f15435l.f15452d;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            RunnableC4548a aVar = this.f15428e.get(list.get(i));
            if (elapsedRealtime > aVar.f15447i) {
                this.f15436m = aVar.f15440b;
                aVar.m7187c();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public boolean mo7212b(HlsMasterPlaylist.C4549a aVar) {
        return this.f15428e.get(aVar).m7189b();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public void mo7208c(HlsMasterPlaylist.C4549a aVar) throws IOException {
        this.f15428e.get(aVar).m7185e();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public boolean mo7215b() {
        return this.f15438o;
    }

    /* renamed from: c */
    public final long m7207c(HlsMediaPlaylist eVar, HlsMediaPlaylist eVar2) {
        if (eVar2.f15469m) {
            return eVar2.f15462f;
        }
        HlsMediaPlaylist eVar3 = this.f15437n;
        long j = eVar3 != null ? eVar3.f15462f : 0L;
        if (eVar == null) {
            return j;
        }
        int size = eVar.f15471o.size();
        HlsMediaPlaylist.C4550a d = m7203d(eVar, eVar2);
        if (d != null) {
            return eVar.f15462f + d.f15477f;
        }
        return ((long) size) == eVar2.f15465i - eVar.f15465i ? eVar.m7177b() : j;
    }

    /* renamed from: b */
    public final int m7211b(HlsMediaPlaylist eVar, HlsMediaPlaylist eVar2) {
        HlsMediaPlaylist.C4550a d;
        if (eVar2.f15463g) {
            return eVar2.f15464h;
        }
        HlsMediaPlaylist eVar3 = this.f15437n;
        int i = eVar3 != null ? eVar3.f15464h : 0;
        return (eVar == null || (d = m7203d(eVar, eVar2)) == null) ? i : (eVar.f15464h + d.f15476e) - eVar2.f15471o.get(0).f15476e;
    }

    /* renamed from: d */
    public final void m7204d(HlsMasterPlaylist.C4549a aVar) {
        if (aVar != this.f15436m && this.f15435l.f15452d.contains(aVar)) {
            HlsMediaPlaylist eVar = this.f15437n;
            if (eVar == null || !eVar.f15468l) {
                this.f15436m = aVar;
                this.f15428e.get(this.f15436m).m7187c();
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo7230a(Uri uri, MediaSourceEventListener.C4483a aVar, HlsPlaylistTracker.AbstractC1480c cVar) {
        this.f15433j = new Handler();
        this.f15431h = aVar;
        this.f15434k = cVar;
        ParsingLoadable xVar = new ParsingLoadable(this.f15425b.mo7302a(4), uri, 4, this.f15426c.mo7157a());
        Assertions.m6341b(this.f15432i == null);
        this.f15432i = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        aVar.m7659a(xVar.f16368a, xVar.f16369b, this.f15432i.m18896a(xVar, this, this.f15427d.mo6415a(xVar.f16369b)));
    }

    /* renamed from: d */
    public static HlsMediaPlaylist.C4550a m7203d(HlsMediaPlaylist eVar, HlsMediaPlaylist eVar2) {
        int i = (int) (eVar2.f15465i - eVar.f15465i);
        List<HlsMediaPlaylist.C4550a> list = eVar.f15471o;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo7229a(HlsPlaylistTracker.AbstractC1479b bVar) {
        this.f15429f.remove(bVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public HlsMediaPlaylist mo7221a(HlsMasterPlaylist.C4549a aVar, boolean z) {
        HlsMediaPlaylist a = this.f15428e.get(aVar).m7197a();
        if (a != null && z) {
            m7204d(aVar);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public long mo7231a() {
        return this.f15439p;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo7224a(HlsMasterPlaylist.C4549a aVar) {
        this.f15428e.get(aVar).m7187c();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7094a(ParsingLoadable<HlsPlaylist> xVar, long j, long j2) {
        HlsMasterPlaylist dVar;
        HlsPlaylist e = xVar.m6407e();
        boolean z = e instanceof HlsMediaPlaylist;
        if (z) {
            dVar = HlsMasterPlaylist.m7183a(e.f15484a);
        } else {
            dVar = (HlsMasterPlaylist) e;
        }
        this.f15435l = dVar;
        this.f15430g = this.f15426c.mo7156a(dVar);
        this.f15436m = dVar.f15452d.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(dVar.f15452d);
        arrayList.addAll(dVar.f15453e);
        arrayList.addAll(dVar.f15454f);
        m7216a(arrayList);
        RunnableC4548a aVar = this.f15428e.get(this.f15436m);
        if (z) {
            aVar.m7193a((HlsMediaPlaylist) e, j2);
        } else {
            aVar.m7187c();
        }
        this.f15431h.m7648b(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), 4, j, j2, xVar.m6409c());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7092a(ParsingLoadable<HlsPlaylist> xVar, long j, long j2, boolean z) {
        this.f15431h.m7656a(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), 4, j, j2, xVar.m6409c());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.C1511c mo7093a(ParsingLoadable<HlsPlaylist> xVar, long j, long j2, IOException iOException, int i) {
        long a = this.f15427d.mo6414a(xVar.f16369b, j2, iOException, i);
        boolean z = a == -9223372036854775807L;
        this.f15431h.m7655a(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), 4, j, j2, xVar.m6409c(), iOException, z);
        if (z) {
            return Loader.f3772f;
        }
        return Loader.m18891a(false, a);
    }

    /* renamed from: a */
    public final void m7216a(List<HlsMasterPlaylist.C4549a> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            HlsMasterPlaylist.C4549a aVar = list.get(i);
            this.f15428e.put(aVar, new RunnableC4548a(aVar));
        }
    }

    /* renamed from: a */
    public final void m7222a(HlsMasterPlaylist.C4549a aVar, HlsMediaPlaylist eVar) {
        if (aVar == this.f15436m) {
            if (this.f15437n == null) {
                this.f15438o = !eVar.f15468l;
                this.f15439p = eVar.f15462f;
            }
            this.f15437n = eVar;
            this.f15434k.mo7284a(eVar);
        }
        int size = this.f15429f.size();
        for (int i = 0; i < size; i++) {
            this.f15429f.get(i).mo7293a();
        }
    }

    /* renamed from: a */
    public final boolean m7223a(HlsMasterPlaylist.C4549a aVar, long j) {
        int size = this.f15429f.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z |= !this.f15429f.get(i).mo7288a(aVar, j);
        }
        return z;
    }

    /* renamed from: a */
    public final HlsMediaPlaylist m7220a(HlsMediaPlaylist eVar, HlsMediaPlaylist eVar2) {
        if (!eVar2.m7178a(eVar)) {
            return eVar2.f15468l ? eVar.m7180a() : eVar;
        }
        return eVar2.m7179a(m7207c(eVar, eVar2), m7211b(eVar, eVar2));
    }
}
