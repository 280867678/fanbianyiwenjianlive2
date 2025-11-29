package tencent.p382lh;

import java.util.List;
import java.util.Objects;
import tencent.p056b5.DrmSessionManager;
import tencent.p153e6.HlsDataSourceFactory;
import tencent.p153e6.HlsExtractorFactory;
import tencent.p153e6.HlsMediaPeriod;
import tencent.p185f6.DefaultHlsPlaylistTracker;
import tencent.p185f6.HlsMediaPlaylist;
import tencent.p185f6.HlsPlaylistTracker;
import tencent.p679v4.C;
import tencent.p679v4.ExoPlayerLibraryInfo;
import tencent.p679v4.MediaItem;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.BaseMediaSource;
import tencent.p804z5.DefaultCompositeSequenceableLoaderFactory;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.SinglePeriodTimeline;

/* renamed from: tencent.lh.b */
/* loaded from: classes.dex */
public final class LSJHlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.AbstractC1861e {

    /* renamed from: g */
    public final HlsExtractorFactory f13324g;

    /* renamed from: h */
    public final MediaItem.C5725g f13325h;

    /* renamed from: i */
    public final HlsDataSourceFactory f13326i;

    /* renamed from: j */
    public final DefaultCompositeSequenceableLoaderFactory f13327j;

    /* renamed from: k */
    public final DrmSessionManager f13328k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f13329l;

    /* renamed from: m */
    public final boolean f13330m;

    /* renamed from: n */
    public final int f13331n;

    /* renamed from: o */
    public final boolean f13332o;

    /* renamed from: p */
    public final HlsPlaylistTracker f13333p;

    /* renamed from: q */
    public final long f13334q;

    /* renamed from: r */
    public final MediaItem f13335r;

    /* renamed from: s */
    public MediaItem.C5724f f13336s;

    /* renamed from: t */
    public TransferListener f13337t;

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.hls");
    }

    public LSJHlsMediaSource(MediaItem d1Var, HlsDataSourceFactory jVar, HlsExtractorFactory kVar, DefaultCompositeSequenceableLoaderFactory sVar, DrmSessionManager xVar, LoadErrorHandlingPolicy wVar, HlsPlaylistTracker kVar2, long j, boolean z, int i, boolean z2, C3108a aVar) {
        MediaItem.C5725g gVar = d1Var.f21719b;
        Objects.requireNonNull(gVar);
        this.f13325h = gVar;
        this.f13335r = d1Var;
        this.f13336s = d1Var.f21720c;
        this.f13326i = jVar;
        this.f13324g = kVar;
        this.f13327j = sVar;
        this.f13328k = xVar;
        this.f13329l = wVar;
        this.f13333p = kVar2;
        this.f13334q = j;
        this.f13330m = z;
        this.f13331n = i;
        this.f13332o = z2;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: a */
    public MediaItem mo202a() {
        return this.f13335r;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: d */
    public void mo201d() {
        ((DefaultHlsPlaylistTracker) this.f13333p).m8717g();
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: f */
    public void mo200f(MediaPeriod b0Var) {
        ((HlsMediaPeriod) b0Var).m8921r();
    }

    @Override // tencent.p185f6.HlsPlaylistTracker.AbstractC1861e
    /* renamed from: l */
    public void mo3039l(HlsMediaPlaylist gVar) {
        SinglePeriodTimeline o0Var;
        long j;
        long j2;
        long j3;
        long c = gVar.f8854p ? C.m2787c(gVar.f8846h) : -9223372036854775807L;
        int i = gVar.f8842d;
        long j4 = (i == 2 || i == 1) ? c : -9223372036854775807L;
        long j5 = gVar.f8843e;
        if (((DefaultHlsPlaylistTracker) this.f13333p).f8808n) {
            long b = gVar.f8854p ? C.m2788b(C6958m0.m607v(this.f13334q)) - gVar.m8707b() : 0L;
            long j6 = this.f13336s.f21766a;
            if (j6 != -9223372036854775807L) {
                j = C.m2788b(j6);
            } else {
                HlsMediaPlaylist.C1854f fVar = gVar.f8860v;
                long j7 = gVar.f8843e;
                if (j7 != -9223372036854775807L) {
                    j3 = gVar.f8859u - j7;
                } else {
                    long j8 = fVar.f8881d;
                    if (j8 == -9223372036854775807L || gVar.f8852n == -9223372036854775807L) {
                        j3 = fVar.f8880c;
                        if (j3 == -9223372036854775807L) {
                            j3 = gVar.f8851m * 3;
                        }
                    } else {
                        j3 = j8;
                    }
                }
                j = j3 + b;
            }
            long c2 = C.m2787c(C6958m0.m619j(j, b, gVar.f8859u + b));
            if (c2 != this.f13336s.f21766a) {
                MediaItem.C5721c a = this.f13335r.m2846a();
                a.f21748w = c2;
                this.f13336s = a.m2844a().f21720c;
            }
            long j9 = gVar.f8846h - ((DefaultHlsPlaylistTracker) this.f13333p).f8809o;
            long j10 = gVar.f8853o ? j9 + gVar.f8859u : -9223372036854775807L;
            if (!gVar.f8856r.isEmpty()) {
                List<HlsMediaPlaylist.C1852d> list = gVar.f8856r;
                int size = list.size() - 1;
                long b2 = (gVar.f8859u + b) - C.m2788b(this.f13336s.f21766a);
                while (size > 0 && list.get(size).f8871e > b2) {
                    size--;
                }
                j2 = list.get(size).f8871e;
            } else {
                j2 = j5 == -9223372036854775807L ? 0L : j5;
            }
            o0Var = new SinglePeriodTimeline(j4, c, -9223372036854775807L, j10, gVar.f8859u, j9, j2, true, !gVar.f8853o, null, this.f13335r, this.f13336s);
        } else {
            long j11 = j5 == -9223372036854775807L ? 0L : j5;
            long j12 = gVar.f8859u;
            o0Var = new SinglePeriodTimeline(j4, c, -9223372036854775807L, j12, j12, 0L, j11, true, false, null, this.f13335r, null);
        }
        m264x(o0Var);
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: o */
    public MediaPeriod mo199o(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        MediaSourceEventListener.C7138a r = this.f27162c.m339r(0, aVar, 0L);
        return new HlsMediaPeriod(this.f13324g, this.f13333p, this.f13326i, this.f13337t, this.f13328k, this.f27163d.m9752g(0, aVar), this.f13329l, r, nVar, this.f13327j, this.f13330m, this.f13331n, this.f13332o);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: w */
    public void mo198w(TransferListener d0Var) {
        this.f13337t = d0Var;
        this.f13328k.mo9750e();
        MediaSourceEventListener.C7138a t = m265t(null);
        ((DefaultHlsPlaylistTracker) this.f13333p).m8716h(this.f13325h.f21771a, t, this);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: y */
    public void mo197y() {
        ((DefaultHlsPlaylistTracker) this.f13333p).m8715i();
        this.f13328k.release();
    }
}
