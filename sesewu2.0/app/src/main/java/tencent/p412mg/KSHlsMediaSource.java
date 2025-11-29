package tencent.p412mg;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p056b5.DefaultDrmSessionManagerProvider;
import tencent.p056b5.DrmSessionManager;
import tencent.p056b5.DrmSessionManagerProvider;
import tencent.p153e6.DefaultHlsDataSourceFactory;
import tencent.p153e6.HlsDataSourceFactory;
import tencent.p153e6.HlsExtractorFactory;
import tencent.p153e6.HlsMediaPeriod;
import tencent.p185f6.C1845b;
import tencent.p185f6.DefaultHlsPlaylistTracker;
import tencent.p185f6.FilteringHlsPlaylistParserFactory;
import tencent.p185f6.HlsMediaPlaylist;
import tencent.p185f6.HlsPlaylistParserFactory;
import tencent.p185f6.HlsPlaylistTracker;
import tencent.p583s1.outline;
import tencent.p679v4.C;
import tencent.p679v4.ExoPlayerLibraryInfo;
import tencent.p679v4.MediaItem;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.TransferListener;
import tencent.p773y5.StreamKey;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.BaseMediaSource;
import tencent.p804z5.DefaultCompositeSequenceableLoaderFactory;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.MediaSourceFactory;
import tencent.p804z5.SinglePeriodTimeline;

/* renamed from: tencent.mg.a */
/* loaded from: classes.dex */
public final class KSHlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.AbstractC1861e {

    /* renamed from: g */
    public final HlsExtractorFactory f13759g;

    /* renamed from: h */
    public final MediaItem.C5725g f13760h;

    /* renamed from: i */
    public final HlsDataSourceFactory f13761i;

    /* renamed from: j */
    public final DefaultCompositeSequenceableLoaderFactory f13762j;

    /* renamed from: k */
    public final DrmSessionManager f13763k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f13764l;

    /* renamed from: m */
    public final boolean f13765m;

    /* renamed from: n */
    public final int f13766n;

    /* renamed from: o */
    public final boolean f13767o;

    /* renamed from: p */
    public final HlsPlaylistTracker f13768p;

    /* renamed from: q */
    public final long f13769q;

    /* renamed from: r */
    public final MediaItem f13770r;

    /* renamed from: s */
    public MediaItem.C5724f f13771s;

    /* renamed from: t */
    public TransferListener f13772t;

    /* compiled from: KSHlsMediaSource.java */
    /* renamed from: tencent.mg.a$b */
    /* loaded from: classes.dex */
    public static final class C3239b implements MediaSourceFactory {

        /* renamed from: a */
        public final HlsDataSourceFactory f13773a;

        /* renamed from: f */
        public DrmSessionManagerProvider f13778f = new DefaultDrmSessionManagerProvider();

        /* renamed from: c */
        public HlsPlaylistParserFactory f13775c = new KSHlsPlaylistParserFactory();

        /* renamed from: d */
        public HlsPlaylistTracker.AbstractC1857a f13776d = C1845b.f8793a;

        /* renamed from: b */
        public HlsExtractorFactory f13774b = HlsExtractorFactory.f8301a;

        /* renamed from: g */
        public LoadErrorHandlingPolicy f13779g = new DefaultLoadErrorHandlingPolicy();

        /* renamed from: e */
        public DefaultCompositeSequenceableLoaderFactory f13777e = new DefaultCompositeSequenceableLoaderFactory();

        /* renamed from: h */
        public int f13780h = 1;

        /* renamed from: i */
        public List<StreamKey> f13781i = Collections.emptyList();

        /* renamed from: j */
        public long f13782j = -9223372036854775807L;

        public C3239b(AbstractC6127k.AbstractC6128a aVar) {
            this.f13773a = new DefaultHlsDataSourceFactory(aVar);
            int i = DefaultHlsPlaylistTracker.f8794p;
        }

        @Deprecated
        /* renamed from: a */
        public KSHlsMediaSource m7050a(Uri uri) {
            List<StreamKey> list;
            MediaItem.C5721c cVar = new MediaItem.C5721c();
            cVar.f21727b = uri;
            cVar.f21728c = "application/x-mpegURL";
            MediaItem a = cVar.m2844a();
            Objects.requireNonNull(a.f21719b);
            HlsPlaylistParserFactory jVar = this.f13775c;
            if (a.f21719b.f21775e.isEmpty()) {
                list = this.f13781i;
            } else {
                list = a.f21719b.f21775e;
            }
            if (!list.isEmpty()) {
                jVar = new FilteringHlsPlaylistParserFactory(jVar, list);
            }
            MediaItem.C5725g gVar = a.f21719b;
            Object obj = gVar.f21778h;
            if (gVar.f21775e.isEmpty() && !list.isEmpty()) {
                a = outline.m3621j(a, list);
            }
            MediaItem d1Var = a;
            HlsDataSourceFactory jVar2 = this.f13773a;
            HlsExtractorFactory kVar = this.f13774b;
            DefaultCompositeSequenceableLoaderFactory sVar = this.f13777e;
            DrmSessionManager b = ((DefaultDrmSessionManagerProvider) this.f13778f).m9769b(d1Var);
            LoadErrorHandlingPolicy wVar = this.f13779g;
            HlsPlaylistTracker.AbstractC1857a aVar = this.f13776d;
            HlsDataSourceFactory jVar3 = this.f13773a;
            Objects.requireNonNull((C1845b) aVar);
            return new KSHlsMediaSource(d1Var, jVar2, kVar, sVar, b, wVar, new DefaultHlsPlaylistTracker(jVar3, wVar, jVar), this.f13782j, false, this.f13780h, false, null);
        }
    }

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.hls");
    }

    public KSHlsMediaSource(MediaItem d1Var, HlsDataSourceFactory jVar, HlsExtractorFactory kVar, DefaultCompositeSequenceableLoaderFactory sVar, DrmSessionManager xVar, LoadErrorHandlingPolicy wVar, HlsPlaylistTracker kVar2, long j, boolean z, int i, boolean z2, C3238a aVar) {
        MediaItem.C5725g gVar = d1Var.f21719b;
        Objects.requireNonNull(gVar);
        this.f13760h = gVar;
        this.f13770r = d1Var;
        this.f13771s = d1Var.f21720c;
        this.f13761i = jVar;
        this.f13759g = kVar;
        this.f13762j = sVar;
        this.f13763k = xVar;
        this.f13764l = wVar;
        this.f13768p = kVar2;
        this.f13769q = j;
        this.f13765m = z;
        this.f13766n = i;
        this.f13767o = z2;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: a */
    public MediaItem mo202a() {
        return this.f13770r;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: d */
    public void mo201d() {
        ((DefaultHlsPlaylistTracker) this.f13768p).m8717g();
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
        if (((DefaultHlsPlaylistTracker) this.f13768p).f8808n) {
            long b = gVar.f8854p ? C.m2788b(C6958m0.m607v(this.f13769q)) - gVar.m8707b() : 0L;
            long j6 = this.f13771s.f21766a;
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
            if (c2 != this.f13771s.f21766a) {
                MediaItem.C5721c a = this.f13770r.m2846a();
                a.f21748w = c2;
                this.f13771s = a.m2844a().f21720c;
            }
            long j9 = gVar.f8846h - ((DefaultHlsPlaylistTracker) this.f13768p).f8809o;
            long j10 = gVar.f8853o ? j9 + gVar.f8859u : -9223372036854775807L;
            if (!gVar.f8856r.isEmpty()) {
                List<HlsMediaPlaylist.C1852d> list = gVar.f8856r;
                int size = list.size() - 1;
                long b2 = (gVar.f8859u + b) - C.m2788b(this.f13771s.f21766a);
                while (size > 0 && list.get(size).f8871e > b2) {
                    size--;
                }
                j2 = list.get(size).f8871e;
            } else {
                j2 = j5 == -9223372036854775807L ? 0L : j5;
            }
            o0Var = new SinglePeriodTimeline(j4, c, -9223372036854775807L, j10, gVar.f8859u, j9, j2, true, !gVar.f8853o, null, this.f13770r, this.f13771s);
        } else {
            long j11 = j5 == -9223372036854775807L ? 0L : j5;
            long j12 = gVar.f8859u;
            o0Var = new SinglePeriodTimeline(j4, c, -9223372036854775807L, j12, j12, 0L, j11, true, false, null, this.f13770r, null);
        }
        m264x(o0Var);
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: o */
    public MediaPeriod mo199o(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        MediaSourceEventListener.C7138a r = this.f27162c.m339r(0, aVar, 0L);
        return new HlsMediaPeriod(this.f13759g, this.f13768p, this.f13761i, this.f13772t, this.f13763k, this.f27163d.m9752g(0, aVar), this.f13764l, r, nVar, this.f13762j, this.f13765m, this.f13766n, this.f13767o);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: w */
    public void mo198w(TransferListener d0Var) {
        this.f13772t = d0Var;
        this.f13763k.mo9750e();
        MediaSourceEventListener.C7138a t = m265t(null);
        ((DefaultHlsPlaylistTracker) this.f13768p).m8716h(this.f13760h.f21771a, t, this);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: y */
    public void mo197y() {
        ((DefaultHlsPlaylistTracker) this.f13768p).m8715i();
        this.f13763k.release();
    }
}
