package tencent.p130df;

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

/* renamed from: tencent.df.b */
/* loaded from: classes.dex */
public final class FGCustomHlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.AbstractC1861e {

    /* renamed from: g */
    public final HlsExtractorFactory f7812g;

    /* renamed from: h */
    public final MediaItem.C5725g f7813h;

    /* renamed from: i */
    public final HlsDataSourceFactory f7814i;

    /* renamed from: j */
    public final DefaultCompositeSequenceableLoaderFactory f7815j;

    /* renamed from: k */
    public final DrmSessionManager f7816k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f7817l;

    /* renamed from: m */
    public final boolean f7818m;

    /* renamed from: n */
    public final int f7819n;

    /* renamed from: o */
    public final boolean f7820o;

    /* renamed from: p */
    public final HlsPlaylistTracker f7821p;

    /* renamed from: q */
    public final long f7822q;

    /* renamed from: r */
    public final MediaItem f7823r;

    /* renamed from: s */
    public MediaItem.C5724f f7824s;

    /* renamed from: t */
    public TransferListener f7825t;

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.hls");
    }

    public FGCustomHlsMediaSource(MediaItem d1Var, HlsDataSourceFactory jVar, HlsExtractorFactory kVar, DefaultCompositeSequenceableLoaderFactory sVar, DrmSessionManager xVar, LoadErrorHandlingPolicy wVar, HlsPlaylistTracker kVar2, long j, boolean z, int i, boolean z2, C1574a aVar) {
        MediaItem.C5725g gVar = d1Var.f21719b;
        Objects.requireNonNull(gVar);
        this.f7813h = gVar;
        this.f7823r = d1Var;
        this.f7824s = d1Var.f21720c;
        this.f7814i = jVar;
        this.f7812g = kVar;
        this.f7815j = sVar;
        this.f7816k = xVar;
        this.f7817l = wVar;
        this.f7821p = kVar2;
        this.f7822q = j;
        this.f7818m = z;
        this.f7819n = i;
        this.f7820o = z2;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: a */
    public MediaItem mo202a() {
        return this.f7823r;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: d */
    public void mo201d() {
        ((DefaultHlsPlaylistTracker) this.f7821p).m8717g();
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
        if (((DefaultHlsPlaylistTracker) this.f7821p).f8808n) {
            long b = gVar.f8854p ? C.m2788b(C6958m0.m607v(this.f7822q)) - gVar.m8707b() : 0L;
            long j6 = this.f7824s.f21766a;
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
            if (c2 != this.f7824s.f21766a) {
                MediaItem.C5721c a = this.f7823r.m2846a();
                a.f21748w = c2;
                this.f7824s = a.m2844a().f21720c;
            }
            long j9 = gVar.f8846h - ((DefaultHlsPlaylistTracker) this.f7821p).f8809o;
            long j10 = gVar.f8853o ? j9 + gVar.f8859u : -9223372036854775807L;
            if (!gVar.f8856r.isEmpty()) {
                List<HlsMediaPlaylist.C1852d> list = gVar.f8856r;
                int size = list.size() - 1;
                long b2 = (gVar.f8859u + b) - C.m2788b(this.f7824s.f21766a);
                while (size > 0 && list.get(size).f8871e > b2) {
                    size--;
                }
                j2 = list.get(size).f8871e;
            } else {
                j2 = j5 == -9223372036854775807L ? 0L : j5;
            }
            o0Var = new SinglePeriodTimeline(j4, c, -9223372036854775807L, j10, gVar.f8859u, j9, j2, true, !gVar.f8853o, null, this.f7823r, this.f7824s);
        } else {
            long j11 = j5 == -9223372036854775807L ? 0L : j5;
            long j12 = gVar.f8859u;
            o0Var = new SinglePeriodTimeline(j4, c, -9223372036854775807L, j12, j12, 0L, j11, true, false, null, this.f7823r, null);
        }
        m264x(o0Var);
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: o */
    public MediaPeriod mo199o(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        MediaSourceEventListener.C7138a r = this.f27162c.m339r(0, aVar, 0L);
        return new HlsMediaPeriod(this.f7812g, this.f7821p, this.f7814i, this.f7825t, this.f7816k, this.f27163d.m9752g(0, aVar), this.f7817l, r, nVar, this.f7815j, this.f7818m, this.f7819n, this.f7820o);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: w */
    public void mo198w(TransferListener d0Var) {
        this.f7825t = d0Var;
        this.f7816k.mo9750e();
        MediaSourceEventListener.C7138a t = m265t(null);
        ((DefaultHlsPlaylistTracker) this.f7821p).m8716h(this.f7813h.f21771a, t, this);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: y */
    public void mo197y() {
        ((DefaultHlsPlaylistTracker) this.f7821p).m8715i();
        this.f7816k.release();
    }
}
