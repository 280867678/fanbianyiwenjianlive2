package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.p189a.ChunkedTrackBlacklistUtil;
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
public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader.AbstractC2836a<ParsingLoadable<HlsPlaylist>> {

    /* renamed from: a */
    private static final double f18495a = 3.5d;

    /* renamed from: b */
    private final HlsDataSourceFactory f18496b;

    /* renamed from: c */
    private final ParsingLoadable.AbstractC2853a<HlsPlaylist> f18497c;

    /* renamed from: d */
    private final int f18498d;

    /* renamed from: g */
    private MediaSourceEventListener.C2745a f18501g;

    /* renamed from: h */
    private Loader f18502h;

    /* renamed from: i */
    private Handler f18503i;

    /* renamed from: j */
    private HlsPlaylistTracker.AbstractC2711b f18504j;

    /* renamed from: k */
    private HlsMasterPlaylist f18505k;

    /* renamed from: l */
    private HlsMasterPlaylist.C2713a f18506l;

    /* renamed from: m */
    private HlsMediaPlaylist f18507m;

    /* renamed from: n */
    private boolean f18508n;

    /* renamed from: f */
    private final List<HlsPlaylistTracker.AbstractC2710a> f18500f = new ArrayList();

    /* renamed from: e */
    private final IdentityHashMap<HlsMasterPlaylist.C2713a, RunnableC2712a> f18499e = new IdentityHashMap<>();

    /* renamed from: o */
    private long f18509o = C2423C.f15137b;

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory fVar, int i, ParsingLoadable.AbstractC2853a<HlsPlaylist> aVar) {
        this.f18496b = fVar;
        this.f18498d = i;
        this.f18497c = aVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo24277a(Uri uri, MediaSourceEventListener.C2745a aVar, HlsPlaylistTracker.AbstractC2711b bVar) {
        this.f18503i = new Handler();
        this.f18501g = aVar;
        this.f18504j = bVar;
        ParsingLoadable sVar = new ParsingLoadable(this.f18496b.mo24364a(4), uri, 4, this.f18497c);
        Assertions.m22985b(this.f18502h == null);
        this.f18502h = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        aVar.m24022a(sVar.f20316a, sVar.f20317b, this.f18502h.m23232a(sVar, this, this.f18498d));
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo24278a() {
        this.f18506l = null;
        this.f18507m = null;
        this.f18505k = null;
        this.f18509o = C2423C.f15137b;
        this.f18502h.m23224d();
        this.f18502h = null;
        for (RunnableC2712a aVar : this.f18499e.values()) {
            aVar.m24234c();
        }
        this.f18503i.removeCallbacksAndMessages(null);
        this.f18503i = null;
        this.f18499e.clear();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public void mo24275a(HlsPlaylistTracker.AbstractC2710a aVar) {
        this.f18500f.add(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public void mo24261b(HlsPlaylistTracker.AbstractC2710a aVar) {
        this.f18500f.remove(aVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public HlsMasterPlaylist mo24263b() {
        return this.f18505k;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: a */
    public HlsMediaPlaylist mo24270a(HlsMasterPlaylist.C2713a aVar) {
        HlsMediaPlaylist a = this.f18499e.get(aVar).m24243a();
        if (a != null) {
            m24248e(aVar);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public long mo24258c() {
        return this.f18509o;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: b */
    public boolean mo24259b(HlsMasterPlaylist.C2713a aVar) {
        return this.f18499e.get(aVar).m24236b();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: d */
    public void mo24254d() throws IOException {
        Loader loader = this.f18502h;
        if (loader != null) {
            loader.mo23023a();
        }
        HlsMasterPlaylist.C2713a aVar = this.f18506l;
        if (aVar != null) {
            mo24255c(aVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: c */
    public void mo24255c(HlsMasterPlaylist.C2713a aVar) throws IOException {
        this.f18499e.get(aVar).m24232e();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: d */
    public void mo24251d(HlsMasterPlaylist.C2713a aVar) {
        this.f18499e.get(aVar).m24233d();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* renamed from: e */
    public boolean mo24250e() {
        return this.f18508n;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23223a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2) {
        HlsMasterPlaylist bVar;
        HlsPlaylist c = sVar.m23018c();
        boolean z = c instanceof HlsMediaPlaylist;
        if (z) {
            bVar = HlsMasterPlaylist.m24229a(c.f18528r);
        } else {
            bVar = (HlsMasterPlaylist) c;
        }
        this.f18505k = bVar;
        this.f18506l = bVar.f18521a.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(bVar.f18521a);
        arrayList.addAll(bVar.f18522b);
        arrayList.addAll(bVar.f18523c);
        m24264a(arrayList);
        RunnableC2712a aVar = this.f18499e.get(this.f18506l);
        if (z) {
            aVar.m24242a((HlsMediaPlaylist) c);
        } else {
            aVar.m24233d();
        }
        this.f18501g.m24021a(sVar.f20316a, 4, j, j2, sVar.m23017d());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23221a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2, boolean z) {
        this.f18501g.m24015b(sVar.f20316a, 4, j, j2, sVar.m23017d());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo23222a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f18501g.m24020a(sVar.f20316a, 4, j, j2, sVar.m23017d(), iOException, z);
        return z ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m24247f() {
        List<HlsMasterPlaylist.C2713a> list = this.f18505k.f18521a;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            RunnableC2712a aVar = this.f18499e.get(list.get(i));
            if (elapsedRealtime > aVar.f18518i) {
                this.f18506l = aVar.f18511b;
                aVar.m24233d();
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    private void m24248e(HlsMasterPlaylist.C2713a aVar) {
        if (aVar != this.f18506l && this.f18505k.f18521a.contains(aVar)) {
            HlsMediaPlaylist hlsMediaPlaylist = this.f18507m;
            if (hlsMediaPlaylist == null || !hlsMediaPlaylist.f18475m) {
                this.f18506l = aVar;
                this.f18499e.get(this.f18506l).m24233d();
            }
        }
    }

    /* renamed from: a */
    private void m24264a(List<HlsMasterPlaylist.C2713a> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            HlsMasterPlaylist.C2713a aVar = list.get(i);
            this.f18499e.put(aVar, new RunnableC2712a(aVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24269a(HlsMasterPlaylist.C2713a aVar, HlsMediaPlaylist hlsMediaPlaylist) {
        if (aVar == this.f18506l) {
            if (this.f18507m == null) {
                this.f18508n = !hlsMediaPlaylist.f18475m;
                this.f18509o = hlsMediaPlaylist.f18468f;
            }
            this.f18507m = hlsMediaPlaylist;
            this.f18504j.mo24280a(hlsMediaPlaylist);
        }
        int size = this.f18500f.size();
        for (int i = 0; i < size; i++) {
            this.f18500f.get(i).mo24281h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m24268a(HlsMasterPlaylist.C2713a aVar, boolean z) {
        int size = this.f18500f.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            z2 |= !this.f18500f.get(i).mo24282a(aVar, z);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public HlsMediaPlaylist m24276a(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (!hlsMediaPlaylist2.m24286a(hlsMediaPlaylist)) {
            return hlsMediaPlaylist2.f18475m ? hlsMediaPlaylist.m24285b() : hlsMediaPlaylist;
        }
        return hlsMediaPlaylist2.m24287a(m24262b(hlsMediaPlaylist, hlsMediaPlaylist2), m24257c(hlsMediaPlaylist, hlsMediaPlaylist2));
    }

    /* renamed from: b */
    private long m24262b(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.f18476n) {
            return hlsMediaPlaylist2.f18468f;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f18507m;
        long j = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f18468f : 0L;
        if (hlsMediaPlaylist == null) {
            return j;
        }
        int size = hlsMediaPlaylist.f18478p.size();
        HlsMediaPlaylist.C2709a d = m24253d(hlsMediaPlaylist, hlsMediaPlaylist2);
        if (d != null) {
            return hlsMediaPlaylist.f18468f + d.f18484e;
        }
        return ((long) size) == hlsMediaPlaylist2.f18471i - hlsMediaPlaylist.f18471i ? hlsMediaPlaylist.m24288a() : j;
    }

    /* renamed from: c */
    private int m24257c(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        HlsMediaPlaylist.C2709a d;
        if (hlsMediaPlaylist2.f18469g) {
            return hlsMediaPlaylist2.f18470h;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f18507m;
        int i = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f18470h : 0;
        return (hlsMediaPlaylist == null || (d = m24253d(hlsMediaPlaylist, hlsMediaPlaylist2)) == null) ? i : (hlsMediaPlaylist.f18470h + d.f18483d) - hlsMediaPlaylist2.f18478p.get(0).f18483d;
    }

    /* renamed from: d */
    private static HlsMediaPlaylist.C2709a m24253d(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        int i = (int) (hlsMediaPlaylist2.f18471i - hlsMediaPlaylist.f18471i);
        List<HlsMediaPlaylist.C2709a> list = hlsMediaPlaylist.f18478p;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.a$a */
    /* loaded from: classes.dex */
    public final class RunnableC2712a implements Loader.AbstractC2836a<ParsingLoadable<HlsPlaylist>>, Runnable {

        /* renamed from: b */
        private final HlsMasterPlaylist.C2713a f18511b;

        /* renamed from: c */
        private final Loader f18512c = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: d */
        private final ParsingLoadable<HlsPlaylist> f18513d;

        /* renamed from: e */
        private HlsMediaPlaylist f18514e;

        /* renamed from: f */
        private long f18515f;

        /* renamed from: g */
        private long f18516g;

        /* renamed from: h */
        private long f18517h;

        /* renamed from: i */
        private long f18518i;

        /* renamed from: j */
        private boolean f18519j;

        /* renamed from: k */
        private IOException f18520k;

        public RunnableC2712a(HlsMasterPlaylist.C2713a aVar) {
            this.f18511b = aVar;
            this.f18513d = new ParsingLoadable<>(DefaultHlsPlaylistTracker.this.f18496b.mo24364a(4), UriUtil.m22981a(DefaultHlsPlaylistTracker.this.f18505k.f18528r, aVar.f18526a), 4, DefaultHlsPlaylistTracker.this.f18497c);
        }

        /* renamed from: a */
        public HlsMediaPlaylist m24243a() {
            return this.f18514e;
        }

        /* renamed from: b */
        public boolean m24236b() {
            if (this.f18514e == null) {
                return false;
            }
            return this.f18514e.f18475m || this.f18514e.f18466d == 2 || this.f18514e.f18466d == 1 || this.f18515f + Math.max(30000L, C2423C.m26391a(this.f18514e.f18479q)) > SystemClock.elapsedRealtime();
        }

        /* renamed from: c */
        public void m24234c() {
            this.f18512c.m23224d();
        }

        /* renamed from: d */
        public void m24233d() {
            this.f18518i = 0L;
            if (!this.f18519j && !this.f18512c.m23227b()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime < this.f18517h) {
                    this.f18519j = true;
                    DefaultHlsPlaylistTracker.this.f18503i.postDelayed(this, this.f18517h - elapsedRealtime);
                    return;
                }
                m24231f();
            }
        }

        /* renamed from: e */
        public void m24232e() throws IOException {
            this.f18512c.mo23023a();
            IOException iOException = this.f18520k;
            if (iOException != null) {
                throw iOException;
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo23223a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2) {
            HlsPlaylist c = sVar.m23018c();
            if (c instanceof HlsMediaPlaylist) {
                m24242a((HlsMediaPlaylist) c);
                DefaultHlsPlaylistTracker.this.f18501g.m24021a(sVar.f20316a, 4, j, j2, sVar.m23017d());
                return;
            }
            this.f18520k = new ParserException("Loaded playlist has unexpected type.");
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo23221a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2, boolean z) {
            DefaultHlsPlaylistTracker.this.f18501g.m24015b(sVar.f20316a, 4, j, j2, sVar.m23017d());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo23222a(ParsingLoadable<HlsPlaylist> sVar, long j, long j2, IOException iOException) {
            boolean z = iOException instanceof ParserException;
            DefaultHlsPlaylistTracker.this.f18501g.m24020a(sVar.f20316a, 4, j, j2, sVar.m23017d(), iOException, z);
            boolean a = ChunkedTrackBlacklistUtil.m24749a(iOException);
            boolean z2 = DefaultHlsPlaylistTracker.this.m24268a(this.f18511b, a) || !a;
            if (z) {
                return 3;
            }
            if (a) {
                z2 |= m24230g();
            }
            return z2 ? 0 : 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18519j = false;
            m24231f();
        }

        /* renamed from: f */
        private void m24231f() {
            DefaultHlsPlaylistTracker.this.f18501g.m24022a(this.f18513d.f20316a, this.f18513d.f20317b, this.f18512c.m23232a(this.f18513d, this, DefaultHlsPlaylistTracker.this.f18498d));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m24242a(HlsMediaPlaylist hlsMediaPlaylist) {
            HlsMediaPlaylist hlsMediaPlaylist2 = this.f18514e;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f18515f = elapsedRealtime;
            this.f18514e = DefaultHlsPlaylistTracker.this.m24276a(hlsMediaPlaylist2, hlsMediaPlaylist);
            HlsMediaPlaylist hlsMediaPlaylist3 = this.f18514e;
            if (hlsMediaPlaylist3 != hlsMediaPlaylist2) {
                this.f18520k = null;
                this.f18516g = elapsedRealtime;
                DefaultHlsPlaylistTracker.this.m24269a(this.f18511b, hlsMediaPlaylist3);
            } else if (!hlsMediaPlaylist3.f18475m) {
                if (hlsMediaPlaylist.f18471i + hlsMediaPlaylist.f18478p.size() < this.f18514e.f18471i) {
                    this.f18520k = new HlsPlaylistTracker.PlaylistResetException(this.f18511b.f18526a);
                    DefaultHlsPlaylistTracker.this.m24268a(this.f18511b, false);
                } else if (elapsedRealtime - this.f18516g > C2423C.m26391a(this.f18514e.f18473k) * DefaultHlsPlaylistTracker.f18495a) {
                    this.f18520k = new HlsPlaylistTracker.PlaylistStuckException(this.f18511b.f18526a);
                    DefaultHlsPlaylistTracker.this.m24268a(this.f18511b, true);
                    m24230g();
                }
            }
            HlsMediaPlaylist hlsMediaPlaylist4 = this.f18514e;
            this.f18517h = elapsedRealtime + C2423C.m26391a(hlsMediaPlaylist4 != hlsMediaPlaylist2 ? hlsMediaPlaylist4.f18473k : hlsMediaPlaylist4.f18473k / 2);
            if (this.f18511b == DefaultHlsPlaylistTracker.this.f18506l && !this.f18514e.f18475m) {
                m24233d();
            }
        }

        /* renamed from: g */
        private boolean m24230g() {
            this.f18518i = SystemClock.elapsedRealtime() + 60000;
            return DefaultHlsPlaylistTracker.this.f18506l == this.f18511b && !DefaultHlsPlaylistTracker.this.m24247f();
        }
    }
}
