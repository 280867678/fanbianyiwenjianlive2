package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import tencent.p056b5.DefaultDrmSessionManagerProvider;
import tencent.p056b5.DrmSessionManager;
import tencent.p056b5.DrmSessionManagerProvider;
import tencent.p057b6.ChunkSampleStream;
import tencent.p278i6.DefaultSsChunkSource;
import tencent.p278i6.SsChunkSource;
import tencent.p278i6.SsMediaPeriod;
import tencent.p309j6.SsManifest;
import tencent.p583s1.outline;
import tencent.p679v4.C;
import tencent.p679v4.ExoPlayerLibraryInfo;
import tencent.p679v4.MediaItem;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.HttpDataSource;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.Loader;
import tencent.p712w6.LoaderErrorThrower;
import tencent.p712w6.ParsingLoadable;
import tencent.p712w6.StatsDataSource;
import tencent.p712w6.TransferListener;
import tencent.p773y5.StreamKey;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.BaseMediaSource;
import tencent.p804z5.DefaultCompositeSequenceableLoaderFactory;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.MediaSourceFactory;
import tencent.p804z5.SinglePeriodTimeline;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public final class SsMediaSource extends BaseMediaSource implements Loader.AbstractC6143b<ParsingLoadable<SsManifest>> {

    /* renamed from: g */
    public final boolean f1550g;

    /* renamed from: h */
    public final Uri f1551h;

    /* renamed from: i */
    public final MediaItem.C5725g f1552i;

    /* renamed from: j */
    public final MediaItem f1553j;

    /* renamed from: k */
    public final AbstractC6127k.AbstractC6128a f1554k;

    /* renamed from: l */
    public final SsChunkSource.AbstractC2381a f1555l;

    /* renamed from: m */
    public final DefaultCompositeSequenceableLoaderFactory f1556m;

    /* renamed from: n */
    public final DrmSessionManager f1557n;

    /* renamed from: o */
    public final LoadErrorHandlingPolicy f1558o;

    /* renamed from: p */
    public final long f1559p;

    /* renamed from: q */
    public final MediaSourceEventListener.C7138a f1560q;

    /* renamed from: r */
    public final ParsingLoadable.AbstractC6151a<? extends SsManifest> f1561r;

    /* renamed from: s */
    public final ArrayList<SsMediaPeriod> f1562s;

    /* renamed from: t */
    public AbstractC6127k f1563t;

    /* renamed from: u */
    public Loader f1564u;

    /* renamed from: v */
    public LoaderErrorThrower f1565v;

    /* renamed from: w */
    public TransferListener f1566w;

    /* renamed from: x */
    public long f1567x;

    /* renamed from: y */
    public SsManifest f1568y = null;

    /* renamed from: z */
    public Handler f1569z;

    /* loaded from: classes.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final SsChunkSource.AbstractC2381a f1570a;

        /* renamed from: b */
        public final AbstractC6127k.AbstractC6128a f1571b;

        /* renamed from: c */
        public DefaultCompositeSequenceableLoaderFactory f1572c;

        /* renamed from: d */
        public DrmSessionManagerProvider f1573d;

        /* renamed from: e */
        public LoadErrorHandlingPolicy f1574e;

        /* renamed from: f */
        public long f1575f;

        /* renamed from: g */
        public List<StreamKey> f1576g;

        public Factory(AbstractC6127k.AbstractC6128a aVar) {
            this(new DefaultSsChunkSource.C2379a(aVar), aVar);
        }

        public Factory(SsChunkSource.AbstractC2381a aVar, AbstractC6127k.AbstractC6128a aVar2) {
            this.f1570a = aVar;
            this.f1571b = aVar2;
            this.f1573d = new DefaultDrmSessionManagerProvider();
            this.f1574e = new DefaultLoadErrorHandlingPolicy();
            this.f1575f = UMSysLocationCache.f4302d;
            this.f1572c = new DefaultCompositeSequenceableLoaderFactory();
            this.f1576g = Collections.emptyList();
        }
    }

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.smoothstreaming");
    }

    public SsMediaSource(MediaItem d1Var, SsManifest aVar, AbstractC6127k.AbstractC6128a aVar2, ParsingLoadable.AbstractC6151a aVar3, SsChunkSource.AbstractC2381a aVar4, DefaultCompositeSequenceableLoaderFactory sVar, DrmSessionManager xVar, LoadErrorHandlingPolicy wVar, long j, C0303a aVar5) {
        Uri uri;
        C5817h0.m2426r(true);
        this.f1553j = d1Var;
        MediaItem.C5725g gVar = d1Var.f21719b;
        Objects.requireNonNull(gVar);
        this.f1552i = gVar;
        if (gVar.f21771a.equals(Uri.EMPTY)) {
            uri = null;
        } else {
            uri = gVar.f21771a;
            int i = C6958m0.f26345a;
            String path = uri.getPath();
            if (path != null) {
                Matcher matcher = C6958m0.f26354j.matcher(AnimatorSetCompat.m2309w0(path));
                if (matcher.matches() && matcher.group(1) == null) {
                    uri = Uri.withAppendedPath(uri, "Manifest");
                }
            }
        }
        this.f1551h = uri;
        this.f1554k = aVar2;
        this.f1561r = aVar3;
        this.f1555l = aVar4;
        this.f1556m = sVar;
        this.f1557n = xVar;
        this.f1558o = wVar;
        this.f1559p = j;
        this.f1560q = m265t(null);
        this.f1550g = false;
        this.f1562s = new ArrayList<>();
    }

    /* renamed from: A */
    public final void m12010A() {
        if (!this.f1564u.m1851d()) {
            ParsingLoadable zVar = new ParsingLoadable(this.f1563t, this.f1551h, 4, this.f1561r);
            this.f1560q.m344m(new LoadEventInfo(zVar.f23569a, zVar.f23570b, this.f1564u.m1847h(zVar, this, ((DefaultLoadErrorHandlingPolicy) this.f1558o).m1860a(zVar.f23571c))), zVar.f23571c);
        }
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: a */
    public MediaItem mo202a() {
        return this.f1553j;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: d */
    public void mo201d() {
        this.f1565v.mo1843a();
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: f */
    public void mo200f(MediaPeriod b0Var) {
        SsMediaPeriod dVar = (SsMediaPeriod) b0Var;
        for (ChunkSampleStream<SsChunkSource> iVar : dVar.f10797m) {
            iVar.m9728B(null);
        }
        dVar.f10795k = null;
        this.f1562s.remove(b0Var);
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: k */
    public void mo330k(ParsingLoadable<SsManifest> zVar, long j, long j2, boolean z) {
        ParsingLoadable<SsManifest> zVar2 = zVar;
        long j3 = zVar2.f23569a;
        DataSpec mVar = zVar2.f23570b;
        StatsDataSource b0Var = zVar2.f23572d;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f1558o);
        this.f1560q.m353d(xVar, zVar2.f23571c);
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: o */
    public MediaPeriod mo199o(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        MediaSourceEventListener.C7138a r = this.f27162c.m339r(0, aVar, 0L);
        SsMediaPeriod dVar = new SsMediaPeriod(this.f1568y, this.f1555l, this.f1566w, this.f1556m, this.f1557n, this.f27163d.m9752g(0, aVar), this.f1558o, r, this.f1565v, nVar);
        this.f1562s.add(dVar);
        return dVar;
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: p */
    public Loader.C6144c mo329p(ParsingLoadable<SsManifest> zVar, long j, long j2, IOException iOException, int i) {
        Loader.C6144c cVar;
        ParsingLoadable<SsManifest> zVar2 = zVar;
        long j3 = zVar2.f23569a;
        DataSpec mVar = zVar2.f23570b;
        StatsDataSource b0Var = zVar2.f23572d;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        DefaultLoadErrorHandlingPolicy rVar = (DefaultLoadErrorHandlingPolicy) this.f1558o;
        long m = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource.C6136b) || (iOException instanceof Loader.C6149h)) ? -9223372036854775807L : outline.m3615m(i, -1, IjkMediaCodecInfo.RANK_MAX, 5000);
        if (m == -9223372036854775807L) {
            cVar = Loader.f23553f;
        } else {
            cVar = Loader.m1852c(false, m);
        }
        boolean z = !cVar.m1846a();
        this.f1560q.m346k(xVar, zVar2.f23571c, iOException, z);
        if (z) {
            Objects.requireNonNull(this.f1558o);
        }
        return cVar;
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: r */
    public void mo327r(ParsingLoadable<SsManifest> zVar, long j, long j2) {
        ParsingLoadable<SsManifest> zVar2 = zVar;
        long j3 = zVar2.f23569a;
        DataSpec mVar = zVar2.f23570b;
        StatsDataSource b0Var = zVar2.f23572d;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f1558o);
        this.f1560q.m350g(xVar, zVar2.f23571c);
        this.f1568y = zVar2.f23574f;
        this.f1567x = j - j2;
        m12009z();
        if (this.f1568y.f11540d) {
            this.f1569z.postDelayed(new Runnable() { // from class: tencent.i6.a
                @Override // java.lang.Runnable
                public final void run() {
                    SsMediaSource.this.m12010A();
                }
            }, Math.max(0L, (this.f1567x + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: w */
    public void mo198w(TransferListener d0Var) {
        this.f1566w = d0Var;
        this.f1557n.mo9750e();
        if (this.f1550g) {
            this.f1565v = new LoaderErrorThrower.C6150a();
            m12009z();
            return;
        }
        this.f1563t = this.f1554k.createDataSource();
        Loader xVar = new Loader("SsMediaSource");
        this.f1564u = xVar;
        this.f1565v = xVar;
        this.f1569z = C6958m0.m617l();
        m12010A();
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: y */
    public void mo197y() {
        this.f1568y = this.f1550g ? this.f1568y : null;
        this.f1563t = null;
        this.f1567x = 0L;
        Loader xVar = this.f1564u;
        if (xVar != null) {
            xVar.m1848g(null);
            this.f1564u = null;
        }
        Handler handler = this.f1569z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f1569z = null;
        }
        this.f1557n.release();
    }

    /* renamed from: z */
    public final void m12009z() {
        SsManifest.C2593b[] bVarArr;
        SinglePeriodTimeline o0Var;
        for (int i = 0; i < this.f1562s.size(); i++) {
            SsMediaPeriod dVar = this.f1562s.get(i);
            SsManifest aVar = this.f1568y;
            dVar.f10796l = aVar;
            for (ChunkSampleStream<SsChunkSource> iVar : dVar.f10797m) {
                iVar.f5899e.mo8135h(aVar);
            }
            dVar.f10795k.mo212j(dVar);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (SsManifest.C2593b bVar : this.f1568y.f11542f) {
            if (bVar.f11558k > 0) {
                j2 = Math.min(j2, bVar.f11562o[0]);
                int i2 = bVar.f11558k;
                j = Math.max(j, bVar.m7820b(i2 - 1) + bVar.f11562o[i2 - 1]);
            }
        }
        if (j2 == RecyclerView.FOREVER_NS) {
            long j3 = this.f1568y.f11540d ? -9223372036854775807L : 0L;
            SsManifest aVar2 = this.f1568y;
            boolean z = aVar2.f11540d;
            o0Var = new SinglePeriodTimeline(j3, 0L, 0L, 0L, true, z, z, aVar2, this.f1553j);
        } else {
            SsManifest aVar3 = this.f1568y;
            if (aVar3.f11540d) {
                long j4 = aVar3.f11544h;
                if (j4 != -9223372036854775807L && j4 > 0) {
                    j2 = Math.max(j2, j - j4);
                }
                long j5 = j2;
                long j6 = j - j5;
                long b = j6 - C.m2788b(this.f1559p);
                if (b < 5000000) {
                    b = Math.min(5000000L, j6 / 2);
                }
                o0Var = new SinglePeriodTimeline(-9223372036854775807L, j6, j5, b, true, true, true, this.f1568y, this.f1553j);
            } else {
                long j7 = aVar3.f11543g;
                long j8 = j7 != -9223372036854775807L ? j7 : j - j2;
                o0Var = new SinglePeriodTimeline(j2 + j8, j8, j2, 0L, true, false, false, this.f1568y, this.f1553j);
            }
        }
        m264x(o0Var);
    }
}
