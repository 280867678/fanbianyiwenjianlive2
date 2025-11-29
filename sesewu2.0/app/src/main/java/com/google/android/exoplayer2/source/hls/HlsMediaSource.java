package com.google.android.exoplayer2.source.hls;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p056b5.DefaultDrmSessionManagerProvider;
import tencent.p056b5.DrmSessionManager;
import tencent.p056b5.DrmSessionManagerProvider;
import tencent.p153e6.DefaultHlsDataSourceFactory;
import tencent.p153e6.HlsDataSourceFactory;
import tencent.p153e6.HlsExtractorFactory;
import tencent.p153e6.HlsManifest;
import tencent.p153e6.HlsMediaPeriod;
import tencent.p185f6.C1845b;
import tencent.p185f6.DefaultHlsPlaylistParserFactory;
import tencent.p185f6.DefaultHlsPlaylistTracker;
import tencent.p185f6.FilteringHlsPlaylistParserFactory;
import tencent.p185f6.HlsMasterPlaylist;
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

/* loaded from: classes.dex */
public final class HlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.AbstractC1861e {

    /* renamed from: g */
    public final HlsExtractorFactory f1515g;

    /* renamed from: h */
    public final MediaItem.C5725g f1516h;

    /* renamed from: i */
    public final HlsDataSourceFactory f1517i;

    /* renamed from: j */
    public final DefaultCompositeSequenceableLoaderFactory f1518j;

    /* renamed from: k */
    public final DrmSessionManager f1519k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f1520l;

    /* renamed from: m */
    public final boolean f1521m;

    /* renamed from: n */
    public final int f1522n;

    /* renamed from: o */
    public final boolean f1523o;

    /* renamed from: p */
    public final HlsPlaylistTracker f1524p;

    /* renamed from: q */
    public final long f1525q;

    /* renamed from: r */
    public final MediaItem f1526r;

    /* renamed from: s */
    public MediaItem.C5724f f1527s;

    /* renamed from: t */
    public TransferListener f1528t;

    /* loaded from: classes.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final HlsDataSourceFactory f1529a;

        /* renamed from: h */
        public boolean f1536h;

        /* renamed from: f */
        public DrmSessionManagerProvider f1534f = new DefaultDrmSessionManagerProvider();

        /* renamed from: c */
        public HlsPlaylistParserFactory f1531c = new DefaultHlsPlaylistParserFactory();

        /* renamed from: d */
        public HlsPlaylistTracker.AbstractC1857a f1532d = C1845b.f8793a;

        /* renamed from: b */
        public HlsExtractorFactory f1530b = HlsExtractorFactory.f8301a;

        /* renamed from: g */
        public LoadErrorHandlingPolicy f1535g = new DefaultLoadErrorHandlingPolicy();

        /* renamed from: e */
        public DefaultCompositeSequenceableLoaderFactory f1533e = new DefaultCompositeSequenceableLoaderFactory();

        /* renamed from: i */
        public int f1537i = 1;

        /* renamed from: j */
        public List<StreamKey> f1538j = Collections.emptyList();

        /* renamed from: k */
        public long f1539k = -9223372036854775807L;

        public Factory(AbstractC6127k.AbstractC6128a aVar) {
            this.f1529a = new DefaultHlsDataSourceFactory(aVar);
            int i = DefaultHlsPlaylistTracker.f8794p;
        }

        /* renamed from: a */
        public HlsMediaSource m12012a(MediaItem d1Var) {
            List<StreamKey> list;
            MediaItem d1Var2 = d1Var;
            Objects.requireNonNull(d1Var2.f21719b);
            HlsPlaylistParserFactory jVar = this.f1531c;
            if (d1Var2.f21719b.f21775e.isEmpty()) {
                list = this.f1538j;
            } else {
                list = d1Var2.f21719b.f21775e;
            }
            if (!list.isEmpty()) {
                jVar = new FilteringHlsPlaylistParserFactory(jVar, list);
            }
            MediaItem.C5725g gVar = d1Var2.f21719b;
            Object obj = gVar.f21778h;
            if (gVar.f21775e.isEmpty() && !list.isEmpty()) {
                d1Var2 = outline.m3621j(d1Var2, list);
            }
            MediaItem d1Var3 = d1Var2;
            HlsDataSourceFactory jVar2 = this.f1529a;
            HlsExtractorFactory kVar = this.f1530b;
            DefaultCompositeSequenceableLoaderFactory sVar = this.f1533e;
            DrmSessionManager b = ((DefaultDrmSessionManagerProvider) this.f1534f).m9769b(d1Var3);
            LoadErrorHandlingPolicy wVar = this.f1535g;
            HlsPlaylistTracker.AbstractC1857a aVar = this.f1532d;
            HlsDataSourceFactory jVar3 = this.f1529a;
            Objects.requireNonNull((C1845b) aVar);
            return new HlsMediaSource(d1Var3, jVar2, kVar, sVar, b, wVar, new DefaultHlsPlaylistTracker(jVar3, wVar, jVar), this.f1539k, this.f1536h, this.f1537i, false, null);
        }
    }

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.hls");
    }

    public HlsMediaSource(MediaItem d1Var, HlsDataSourceFactory jVar, HlsExtractorFactory kVar, DefaultCompositeSequenceableLoaderFactory sVar, DrmSessionManager xVar, LoadErrorHandlingPolicy wVar, HlsPlaylistTracker kVar2, long j, boolean z, int i, boolean z2, C0300a aVar) {
        MediaItem.C5725g gVar = d1Var.f21719b;
        Objects.requireNonNull(gVar);
        this.f1516h = gVar;
        this.f1526r = d1Var;
        this.f1527s = d1Var.f21720c;
        this.f1517i = jVar;
        this.f1515g = kVar;
        this.f1518j = sVar;
        this.f1519k = xVar;
        this.f1520l = wVar;
        this.f1524p = kVar2;
        this.f1525q = j;
        this.f1521m = z;
        this.f1522n = i;
        this.f1523o = z2;
    }

    /* renamed from: z */
    public static HlsMediaPlaylist.C1850b m12013z(List<HlsMediaPlaylist.C1850b> list, long j) {
        HlsMediaPlaylist.C1850b bVar = null;
        for (int i = 0; i < list.size(); i++) {
            HlsMediaPlaylist.C1850b bVar2 = list.get(i);
            long j2 = bVar2.f8871e;
            if (j2 <= j && bVar2.f8861l) {
                bVar = bVar2;
            } else if (j2 > j) {
                break;
            }
        }
        return bVar;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: a */
    public MediaItem mo202a() {
        return this.f1526r;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: d */
    public void mo201d() {
        ((DefaultHlsPlaylistTracker) this.f1524p).m8717g();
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
        long j4;
        long c = gVar.f8854p ? C.m2787c(gVar.f8846h) : -9223372036854775807L;
        int i = gVar.f8842d;
        long j5 = (i == 2 || i == 1) ? c : -9223372036854775807L;
        HlsMasterPlaylist fVar = ((DefaultHlsPlaylistTracker) this.f1524p).f8805k;
        Objects.requireNonNull(fVar);
        HlsManifest lVar = new HlsManifest(fVar, gVar);
        DefaultHlsPlaylistTracker dVar = (DefaultHlsPlaylistTracker) this.f1524p;
        if (dVar.f8808n) {
            long j6 = gVar.f8846h - dVar.f8809o;
            long j7 = gVar.f8853o ? gVar.f8859u + j6 : -9223372036854775807L;
            long b = gVar.f8854p ? C.m2788b(C6958m0.m607v(this.f1525q)) - gVar.m8707b() : 0L;
            long j8 = this.f1527s.f21766a;
            if (j8 != -9223372036854775807L) {
                j3 = C.m2788b(j8);
            } else {
                HlsMediaPlaylist.C1854f fVar2 = gVar.f8860v;
                long j9 = gVar.f8843e;
                if (j9 != -9223372036854775807L) {
                    j4 = gVar.f8859u - j9;
                } else {
                    long j10 = fVar2.f8881d;
                    if (j10 == -9223372036854775807L || gVar.f8852n == -9223372036854775807L) {
                        j4 = fVar2.f8880c;
                        if (j4 == -9223372036854775807L) {
                            j4 = 3 * gVar.f8851m;
                        }
                    } else {
                        j4 = j10;
                    }
                }
                j3 = j4 + b;
            }
            long c2 = C.m2787c(C6958m0.m619j(j3, b, gVar.f8859u + b));
            if (c2 != this.f1527s.f21766a) {
                MediaItem.C5721c a = this.f1526r.m2846a();
                a.f21748w = c2;
                this.f1527s = a.m2844a().f21720c;
            }
            long j11 = gVar.f8843e;
            if (j11 == -9223372036854775807L) {
                j11 = (gVar.f8859u + b) - C.m2788b(this.f1527s.f21766a);
            }
            if (!gVar.f8845g) {
                HlsMediaPlaylist.C1850b z = m12013z(gVar.f8857s, j11);
                if (z != null) {
                    j11 = z.f8871e;
                } else if (gVar.f8856r.isEmpty()) {
                    j11 = 0;
                } else {
                    List<HlsMediaPlaylist.C1852d> list = gVar.f8856r;
                    HlsMediaPlaylist.C1852d dVar2 = list.get(C6958m0.m625d(list, Long.valueOf(j11), true, true));
                    HlsMediaPlaylist.C1850b z2 = m12013z(dVar2.f8866m, j11);
                    if (z2 != null) {
                        j11 = z2.f8871e;
                    } else {
                        j11 = dVar2.f8871e;
                    }
                }
            }
            o0Var = new SinglePeriodTimeline(j5, c, -9223372036854775807L, j7, gVar.f8859u, j6, j11, true, !gVar.f8853o, gVar.f8842d == 2 && gVar.f8844f, lVar, this.f1526r, this.f1527s);
        } else {
            if (gVar.f8843e == -9223372036854775807L || gVar.f8856r.isEmpty()) {
                j = 0;
            } else {
                if (!gVar.f8845g) {
                    long j12 = gVar.f8843e;
                    if (j12 != gVar.f8859u) {
                        List<HlsMediaPlaylist.C1852d> list2 = gVar.f8856r;
                        j2 = list2.get(C6958m0.m625d(list2, Long.valueOf(j12), true, true)).f8871e;
                        j = j2;
                    }
                }
                j2 = gVar.f8843e;
                j = j2;
            }
            long j13 = gVar.f8859u;
            o0Var = new SinglePeriodTimeline(j5, c, -9223372036854775807L, j13, j13, 0L, j, true, false, true, lVar, this.f1526r, null);
        }
        m264x(o0Var);
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: o */
    public MediaPeriod mo199o(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        MediaSourceEventListener.C7138a r = this.f27162c.m339r(0, aVar, 0L);
        return new HlsMediaPeriod(this.f1515g, this.f1524p, this.f1517i, this.f1528t, this.f1519k, this.f27163d.m9752g(0, aVar), this.f1520l, r, nVar, this.f1518j, this.f1521m, this.f1522n, this.f1523o);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: w */
    public void mo198w(TransferListener d0Var) {
        this.f1528t = d0Var;
        this.f1519k.mo9750e();
        MediaSourceEventListener.C7138a t = m265t(null);
        ((DefaultHlsPlaylistTracker) this.f1524p).m8716h(this.f1516h.f21771a, t, this);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: y */
    public void mo197y() {
        ((DefaultHlsPlaylistTracker) this.f1524p).m8715i();
        this.f1519k.release();
    }
}
