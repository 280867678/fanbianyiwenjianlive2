package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.p169a.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.a */
/* loaded from: classes.dex */
public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader.AbstractC2474a<ParsingLoadable<HlsPlaylist>> {

    /* renamed from: a */
    private static final double f16469a = 3.5d;

    /* renamed from: b */
    private final HlsDataSourceFactory f16470b;

    /* renamed from: c */
    private final ParsingLoadable.AbstractC2491a<HlsPlaylist> f16471c;

    /* renamed from: d */
    private final int f16472d;

    /* renamed from: g */
    private MediaSourceEventListener.C2383a f16475g;

    /* renamed from: h */
    private Loader f16476h;

    /* renamed from: i */
    private Handler f16477i;

    /* renamed from: j */
    private HlsPlaylistTracker.AbstractC2349b f16478j;

    /* renamed from: k */
    private HlsMasterPlaylist f16479k;

    /* renamed from: l */
    private HlsMasterPlaylist.C2351a f16480l;

    /* renamed from: m */
    private HlsMediaPlaylist f16481m;

    /* renamed from: n */
    private boolean f16482n;

    /* renamed from: f */
    private final List<HlsPlaylistTracker.AbstractC2348a> f16474f = new ArrayList();

    /* renamed from: e */
    private final IdentityHashMap<HlsMasterPlaylist.C2351a, RunnableC2350a> f16473e = new IdentityHashMap<>();

    /* renamed from: o */
    private long f16483o = C2061C.f13111b;

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory fVar, int i, ParsingLoadable.AbstractC2491a<HlsPlaylist> aVar) {
        this.f16470b = fVar;
        this.f16472d = i;
        this.f16471c = aVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo21692a(Uri uri, MediaSourceEventListener.C2383a aVar, HlsPlaylistTracker.AbstractC2349b bVar) {
        this.f16477i = new Handler();
        this.f16475g = aVar;
        this.f16478j = bVar;
        ParsingLoadable sVar = new ParsingLoadable(this.f16470b.mo21779a(4), uri, 4, this.f16471c);
        Assertions.m20400b(this.f16476h == null);
        this.f16476h = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        aVar.m21437a(sVar.f18290a, sVar.f18291b, this.f16476h.m20647a(sVar, this, this.f16472d));
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo21693a() {
        this.f16480l = null;
        this.f16481m = null;
        this.f16479k = null;
        this.f16483o = C2061C.f13111b;
        this.f16476h.m20639d();
        this.f16476h = null;
        for (RunnableC2350a aVar : this.f16473e.values()) {
            aVar.m21649c();
        }
        this.f16477i.removeCallbacksAndMessages(null);
        this.f16477i = null;
        this.f16473e.clear();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo21690a(HlsPlaylistTracker.AbstractC2348a aVar) {
        this.f16474f.add(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public void mo21676b(HlsPlaylistTracker.AbstractC2348a aVar) {
        this.f16474f.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public HlsMasterPlaylist mo21678b() {
        return this.f16479k;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public HlsMediaPlaylist mo21685a(HlsMasterPlaylist.C2351a aVar) {
        HlsMediaPlaylist a = this.f16473e.get(aVar).m21658a();
        if (a != null) {
            m21663e(aVar);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public long mo21673c() {
        return this.f16483o;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public boolean mo21674b(HlsMasterPlaylist.C2351a aVar) {
        return this.f16473e.get(aVar).m21651b();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: d */
    public void mo21669d() throws IOException {
        Loader loader = this.f16476h;
        if (loader != null) {
            loader.mo20438a();
        }
        HlsMasterPlaylist.C2351a aVar = this.f16480l;
        if (aVar != null) {
            mo21670c(aVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public void mo21670c(HlsMasterPlaylist.C2351a aVar) throws IOException {
        this.f16473e.get(aVar).m21647e();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: d */
    public void mo21666d(HlsMasterPlaylist.C2351a aVar) {
        this.f16473e.get(aVar).m21648d();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: e */
    public boolean mo21665e() {
        return this.f16482n;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20638a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2) {
        HlsMasterPlaylist bVar;
        HlsPlaylist c = sVar.m20433c();
        boolean z = c instanceof HlsMediaPlaylist;
        if (z) {
            bVar = HlsMasterPlaylist.m21644a(c.f16502r);
        } else {
            bVar = (HlsMasterPlaylist) c;
        }
        this.f16479k = bVar;
        this.f16480l = bVar.f16495a.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(bVar.f16495a);
        arrayList.addAll(bVar.f16496b);
        arrayList.addAll(bVar.f16497c);
        m21679a(arrayList);
        RunnableC2350a aVar = this.f16473e.get(this.f16480l);
        if (z) {
            aVar.m21657a((HlsMediaPlaylist) c);
        } else {
            aVar.m21648d();
        }
        this.f16475g.m21436a(sVar.f18290a, 4, j, j2, sVar.m20432d());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20636a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2, boolean z) {
        this.f16475g.m21430b(sVar.f18290a, 4, j, j2, sVar.m20432d());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo20637a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f16475g.m21435a(sVar.f18290a, 4, j, j2, sVar.m20432d(), iOException, z);
        return z ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m21662f() {
        List<HlsMasterPlaylist.C2351a> list = this.f16479k.f16495a;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            RunnableC2350a aVar = this.f16473e.get(list.get(i));
            if (elapsedRealtime > aVar.f16492i) {
                this.f16480l = aVar.f16485b;
                aVar.m21648d();
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    private void m21663e(HlsMasterPlaylist.C2351a aVar) {
        if (aVar != this.f16480l && this.f16479k.f16495a.contains(aVar)) {
            HlsMediaPlaylist hlsMediaPlaylist = this.f16481m;
            if (hlsMediaPlaylist == null || !hlsMediaPlaylist.f16449m) {
                this.f16480l = aVar;
                this.f16473e.get(this.f16480l).m21648d();
            }
        }
    }

    /* renamed from: a */
    private void m21679a(List<HlsMasterPlaylist.C2351a> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            HlsMasterPlaylist.C2351a aVar = list.get(i);
            this.f16473e.put(aVar, new RunnableC2350a(aVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21684a(HlsMasterPlaylist.C2351a aVar, HlsMediaPlaylist hlsMediaPlaylist) {
        if (aVar == this.f16480l) {
            if (this.f16481m == null) {
                this.f16482n = !hlsMediaPlaylist.f16449m;
                this.f16483o = hlsMediaPlaylist.f16442f;
            }
            this.f16481m = hlsMediaPlaylist;
            this.f16478j.mo21695a(hlsMediaPlaylist);
        }
        int size = this.f16474f.size();
        for (int i = 0; i < size; i++) {
            this.f16474f.get(i).mo21696h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m21683a(HlsMasterPlaylist.C2351a aVar, boolean z) {
        int size = this.f16474f.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            z2 |= !this.f16474f.get(i).mo21697a(aVar, z);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public HlsMediaPlaylist m21691a(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (!hlsMediaPlaylist2.m21701a(hlsMediaPlaylist)) {
            return hlsMediaPlaylist2.f16449m ? hlsMediaPlaylist.m21700b() : hlsMediaPlaylist;
        }
        return hlsMediaPlaylist2.m21702a(m21677b(hlsMediaPlaylist, hlsMediaPlaylist2), m21672c(hlsMediaPlaylist, hlsMediaPlaylist2));
    }

    /* renamed from: b */
    private long m21677b(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.f16450n) {
            return hlsMediaPlaylist2.f16442f;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f16481m;
        long j = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f16442f : 0L;
        if (hlsMediaPlaylist == null) {
            return j;
        }
        int size = hlsMediaPlaylist.f16452p.size();
        HlsMediaPlaylist.C2347a d = m21668d(hlsMediaPlaylist, hlsMediaPlaylist2);
        if (d != null) {
            return hlsMediaPlaylist.f16442f + d.f16458e;
        }
        return ((long) size) == hlsMediaPlaylist2.f16445i - hlsMediaPlaylist.f16445i ? hlsMediaPlaylist.m21703a() : j;
    }

    /* renamed from: c */
    private int m21672c(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        HlsMediaPlaylist.C2347a d;
        if (hlsMediaPlaylist2.f16443g) {
            return hlsMediaPlaylist2.f16444h;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f16481m;
        int i = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f16444h : 0;
        return (hlsMediaPlaylist == null || (d = m21668d(hlsMediaPlaylist, hlsMediaPlaylist2)) == null) ? i : (hlsMediaPlaylist.f16444h + d.f16457d) - hlsMediaPlaylist2.f16452p.get(0).f16457d;
    }

    /* renamed from: d */
    private static HlsMediaPlaylist.C2347a m21668d(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        int i = (int) (hlsMediaPlaylist2.f16445i - hlsMediaPlaylist.f16445i);
        List<HlsMediaPlaylist.C2347a> list = hlsMediaPlaylist.f16452p;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.a$a */
    /* loaded from: classes.dex */
    public final class RunnableC2350a implements Loader.AbstractC2474a<ParsingLoadable<HlsPlaylist>>, Runnable {

        /* renamed from: b */
        private final HlsMasterPlaylist.C2351a f16485b;

        /* renamed from: c */
        private final Loader f16486c = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: d */
        private final ParsingLoadable<HlsPlaylist> f16487d;

        /* renamed from: e */
        private HlsMediaPlaylist f16488e;

        /* renamed from: f */
        private long f16489f;

        /* renamed from: g */
        private long f16490g;

        /* renamed from: h */
        private long f16491h;

        /* renamed from: i */
        private long f16492i;

        /* renamed from: j */
        private boolean f16493j;

        /* renamed from: k */
        private IOException f16494k;

        public RunnableC2350a(HlsMasterPlaylist.C2351a aVar) {
            this.f16485b = aVar;
            this.f16487d = new ParsingLoadable<>(DefaultHlsPlaylistTracker.this.f16470b.mo21779a(4), UriUtil.m20396a(DefaultHlsPlaylistTracker.this.f16479k.f16502r, aVar.f16500a), 4, DefaultHlsPlaylistTracker.this.f16471c);
        }

        /* renamed from: a */
        public HlsMediaPlaylist m21658a() {
            return this.f16488e;
        }

        /* renamed from: b */
        public boolean m21651b() {
            if (this.f16488e == null) {
                return false;
            }
            return this.f16488e.f16449m || this.f16488e.f16440d == 2 || this.f16488e.f16440d == 1 || this.f16489f + Math.max(30000L, C2061C.m23806a(this.f16488e.f16453q)) > SystemClock.elapsedRealtime();
        }

        /* renamed from: c */
        public void m21649c() {
            this.f16486c.m20639d();
        }

        /* renamed from: d */
        public void m21648d() {
            this.f16492i = 0L;
            if (!this.f16493j && !this.f16486c.m20642b()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime < this.f16491h) {
                    this.f16493j = true;
                    DefaultHlsPlaylistTracker.this.f16477i.postDelayed(this, this.f16491h - elapsedRealtime);
                    return;
                }
                m21646f();
            }
        }

        /* renamed from: e */
        public void m21647e() throws IOException {
            this.f16486c.mo20438a();
            IOException iOException = this.f16494k;
            if (iOException != null) {
                throw iOException;
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20638a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2) {
            HlsPlaylist c = sVar.m20433c();
            if (c instanceof HlsMediaPlaylist) {
                m21657a((HlsMediaPlaylist) c);
                DefaultHlsPlaylistTracker.this.f16475g.m21436a(sVar.f18290a, 4, j, j2, sVar.m20432d());
                return;
            }
            this.f16494k = new ParserException("Loaded playlist has unexpected type.");
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo20636a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2, boolean z) {
            DefaultHlsPlaylistTracker.this.f16475g.m21430b(sVar.f18290a, 4, j, j2, sVar.m20432d());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo20637a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2, IOException iOException) {
            boolean z = iOException instanceof ParserException;
            DefaultHlsPlaylistTracker.this.f16475g.m21435a(sVar.f18290a, 4, j, j2, sVar.m20432d(), iOException, z);
            boolean a = ChunkedTrackBlacklistUtil.m22164a(iOException);
            boolean z2 = DefaultHlsPlaylistTracker.this.m21683a(this.f16485b, a) || !a;
            if (z) {
                return 3;
            }
            if (a) {
                z2 |= m21645g();
            }
            return z2 ? 0 : 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16493j = false;
            m21646f();
        }

        /* renamed from: f */
        private void m21646f() {
            DefaultHlsPlaylistTracker.this.f16475g.m21437a(this.f16487d.f18290a, this.f16487d.f18291b, this.f16486c.m20647a(this.f16487d, this, DefaultHlsPlaylistTracker.this.f16472d));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m21657a(HlsMediaPlaylist hlsMediaPlaylist) {
            HlsMediaPlaylist hlsMediaPlaylist2 = this.f16488e;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f16489f = elapsedRealtime;
            this.f16488e = DefaultHlsPlaylistTracker.this.m21691a(hlsMediaPlaylist2, hlsMediaPlaylist);
            HlsMediaPlaylist hlsMediaPlaylist3 = this.f16488e;
            if (hlsMediaPlaylist3 != hlsMediaPlaylist2) {
                this.f16494k = null;
                this.f16490g = elapsedRealtime;
                DefaultHlsPlaylistTracker.this.m21684a(this.f16485b, hlsMediaPlaylist3);
            } else if (!hlsMediaPlaylist3.f16449m) {
                if (hlsMediaPlaylist.f16445i + hlsMediaPlaylist.f16452p.size() < this.f16488e.f16445i) {
                    this.f16494k = new HlsPlaylistTracker.PlaylistResetException(this.f16485b.f16500a);
                    DefaultHlsPlaylistTracker.this.m21683a(this.f16485b, false);
                } else if (elapsedRealtime - this.f16490g > C2061C.m23806a(this.f16488e.f16447k) * DefaultHlsPlaylistTracker.f16469a) {
                    this.f16494k = new HlsPlaylistTracker.PlaylistStuckException(this.f16485b.f16500a);
                    DefaultHlsPlaylistTracker.this.m21683a(this.f16485b, true);
                    m21645g();
                }
            }
            HlsMediaPlaylist hlsMediaPlaylist4 = this.f16488e;
            this.f16491h = elapsedRealtime + C2061C.m23806a(hlsMediaPlaylist4 != hlsMediaPlaylist2 ? hlsMediaPlaylist4.f16447k : hlsMediaPlaylist4.f16447k / 2);
            if (this.f16485b == DefaultHlsPlaylistTracker.this.f16480l && !this.f16488e.f16449m) {
                m21648d();
            }
        }

        /* renamed from: g */
        private boolean m21645g() {
            this.f16492i = SystemClock.elapsedRealtime() + 60000;
            return DefaultHlsPlaylistTracker.this.f16480l == this.f16485b && !DefaultHlsPlaylistTracker.this.m21662f();
        }
    }
}
