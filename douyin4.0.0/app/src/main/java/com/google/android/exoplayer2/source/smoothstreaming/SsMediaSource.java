package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsUtil;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.f */
/* loaded from: classes.dex */
public final class SsMediaSource extends BaseMediaSource implements Loader.AbstractC2836a<ParsingLoadable<SsManifest>> {

    /* renamed from: a */
    public static final int f18728a = 3;

    /* renamed from: b */
    public static final long f18729b = 30000;

    /* renamed from: c */
    private static final int f18730c = 5000;

    /* renamed from: d */
    private static final long f18731d = 5000000;

    /* renamed from: e */
    private final boolean f18732e;

    /* renamed from: f */
    private final Uri f18733f;

    /* renamed from: g */
    private final DataSource.AbstractC2848a f18734g;

    /* renamed from: h */
    private final SsChunkSource.AbstractC2735a f18735h;

    /* renamed from: i */
    private final CompositeSequenceableLoaderFactory f18736i;

    /* renamed from: j */
    private final int f18737j;

    /* renamed from: k */
    private final long f18738k;

    /* renamed from: l */
    private final MediaSourceEventListener.C2745a f18739l;

    /* renamed from: m */
    private final ParsingLoadable.AbstractC2853a<? extends SsManifest> f18740m;

    /* renamed from: n */
    private final ArrayList<SsMediaPeriod> f18741n;
    @Nullable

    /* renamed from: o */
    private final Object f18742o;

    /* renamed from: p */
    private DataSource f18743p;

    /* renamed from: q */
    private Loader f18744q;

    /* renamed from: r */
    private LoaderErrorThrower f18745r;

    /* renamed from: s */
    private long f18746s;

    /* renamed from: t */
    private SsManifest f18747t;

    /* renamed from: u */
    private Handler f18748u;

    static {
        ExoPlayerLibraryInfo.m25207a("goog.exo.smoothstreaming");
    }

    /* compiled from: SsMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.f$a */
    /* loaded from: classes.dex */
    public static final class C2737a implements AdsMediaSource.AbstractC2656d {

        /* renamed from: a */
        private final SsChunkSource.AbstractC2735a f18750a;
        @Nullable

        /* renamed from: b */
        private final DataSource.AbstractC2848a f18751b;
        @Nullable

        /* renamed from: c */
        private ParsingLoadable.AbstractC2853a<? extends SsManifest> f18752c;

        /* renamed from: g */
        private boolean f18756g;
        @Nullable

        /* renamed from: h */
        private Object f18757h;

        /* renamed from: e */
        private int f18754e = 3;

        /* renamed from: f */
        private long f18755f = 30000;

        /* renamed from: d */
        private CompositeSequenceableLoaderFactory f18753d = new DefaultCompositeSequenceableLoaderFactory();

        public C2737a(SsChunkSource.AbstractC2735a aVar, @Nullable DataSource.AbstractC2848a aVar2) {
            this.f18750a = (SsChunkSource.AbstractC2735a) Assertions.m22991a(aVar);
            this.f18751b = aVar2;
        }

        /* renamed from: a */
        public C2737a m24070a(Object obj) {
            Assertions.m22985b(!this.f18756g);
            this.f18757h = obj;
            return this;
        }

        /* renamed from: a */
        public C2737a m24078a(int i) {
            Assertions.m22985b(!this.f18756g);
            this.f18754e = i;
            return this;
        }

        /* renamed from: a */
        public C2737a m24077a(long j) {
            Assertions.m22985b(!this.f18756g);
            this.f18755f = j;
            return this;
        }

        /* renamed from: a */
        public C2737a m24071a(ParsingLoadable.AbstractC2853a<? extends SsManifest> aVar) {
            Assertions.m22985b(!this.f18756g);
            this.f18752c = (ParsingLoadable.AbstractC2853a) Assertions.m22991a(aVar);
            return this;
        }

        /* renamed from: a */
        public C2737a m24074a(CompositeSequenceableLoaderFactory gVar) {
            Assertions.m22985b(!this.f18756g);
            this.f18753d = (CompositeSequenceableLoaderFactory) Assertions.m22991a(gVar);
            return this;
        }

        /* renamed from: a */
        public SsMediaSource m24073a(SsManifest aVar) {
            Assertions.m22987a(!aVar.f18834e);
            this.f18756g = true;
            return new SsMediaSource(aVar, null, null, null, this.f18750a, this.f18753d, this.f18754e, this.f18755f, this.f18757h);
        }

        @Deprecated
        /* renamed from: a */
        public SsMediaSource m24072a(SsManifest aVar, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            SsMediaSource a = m24073a(aVar);
            if (!(handler == null || tVar == null)) {
                a.mo24136a(handler, tVar);
            }
            return a;
        }

        /* renamed from: a */
        public SsMediaSource mo24069b(Uri uri) {
            this.f18756g = true;
            if (this.f18752c == null) {
                this.f18752c = new SsManifestParser();
            }
            return new SsMediaSource(null, (Uri) Assertions.m22991a(uri), this.f18751b, this.f18752c, this.f18750a, this.f18753d, this.f18754e, this.f18755f, this.f18757h);
        }

        @Deprecated
        /* renamed from: a */
        public SsMediaSource m24075a(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            SsMediaSource a = mo24069b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo24136a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC2656d
        /* renamed from: a */
        public int[] mo24079a() {
            return new int[]{1};
        }
    }

    @Deprecated
    public SsMediaSource(SsManifest aVar, SsChunkSource.AbstractC2735a aVar2, Handler handler, MediaSourceEventListener tVar) {
        this(aVar, aVar2, 3, handler, tVar);
    }

    @Deprecated
    public SsMediaSource(SsManifest aVar, SsChunkSource.AbstractC2735a aVar2, int i, Handler handler, MediaSourceEventListener tVar) {
        this(aVar, null, null, null, aVar2, new DefaultCompositeSequenceableLoaderFactory(), i, 30000L, null);
        if (handler != null && tVar != null) {
            mo24136a(handler, tVar);
        }
    }

    @Deprecated
    public SsMediaSource(Uri uri, DataSource.AbstractC2848a aVar, SsChunkSource.AbstractC2735a aVar2, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, aVar2, 3, 30000L, handler, tVar);
    }

    @Deprecated
    public SsMediaSource(Uri uri, DataSource.AbstractC2848a aVar, SsChunkSource.AbstractC2735a aVar2, int i, long j, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, new SsManifestParser(), aVar2, i, j, handler, tVar);
    }

    @Deprecated
    public SsMediaSource(Uri uri, DataSource.AbstractC2848a aVar, ParsingLoadable.AbstractC2853a<? extends SsManifest> aVar2, SsChunkSource.AbstractC2735a aVar3, int i, long j, Handler handler, MediaSourceEventListener tVar) {
        this(null, uri, aVar, aVar2, aVar3, new DefaultCompositeSequenceableLoaderFactory(), i, j, null);
        if (handler != null && tVar != null) {
            mo24136a(handler, tVar);
        }
    }

    private SsMediaSource(SsManifest aVar, Uri uri, DataSource.AbstractC2848a aVar2, ParsingLoadable.AbstractC2853a<? extends SsManifest> aVar3, SsChunkSource.AbstractC2735a aVar4, CompositeSequenceableLoaderFactory gVar, int i, long j, @Nullable Object obj) {
        boolean z = false;
        Assertions.m22985b(aVar == null || !aVar.f18834e);
        this.f18747t = aVar;
        this.f18733f = uri == null ? null : SsUtil.m24038a(uri);
        this.f18734g = aVar2;
        this.f18740m = aVar3;
        this.f18735h = aVar4;
        this.f18736i = gVar;
        this.f18737j = i;
        this.f18738k = j;
        this.f18739l = m24676a((MediaSource.C2729a) null);
        this.f18742o = obj;
        this.f18732e = aVar != null ? true : z;
        this.f18741n = new ArrayList<>();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24090a(ExoPlayer hVar, boolean z) {
        if (this.f18732e) {
            this.f18745r = new LoaderErrorThrower.C2852a();
            m24082c();
            return;
        }
        this.f18743p = this.f18734g.mo23015a();
        this.f18744q = new Loader("Loader:Manifest");
        this.f18745r = this.f18744q;
        this.f18748u = new Handler();
        m24080e();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo24083b() throws IOException {
        this.f18745r.mo23023a();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        Assertions.m22987a(aVar.f18689a == 0);
        SsMediaPeriod eVar = new SsMediaPeriod(this.f18747t, this.f18735h, this.f18736i, this.f18737j, m24676a(aVar), this.f18745r, bVar);
        this.f18741n.add(eVar);
        return eVar;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo24089a(MediaPeriod rVar) {
        ((SsMediaPeriod) rVar).m24092f();
        this.f18741n.remove(rVar);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24091a() {
        this.f18747t = this.f18732e ? this.f18747t : null;
        this.f18743p = null;
        this.f18746s = 0L;
        Loader loader = this.f18744q;
        if (loader != null) {
            loader.m23224d();
            this.f18744q = null;
        }
        Handler handler = this.f18748u;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f18748u = null;
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23223a(ParsingLoadable<SsManifest> sVar, long j, long j2) {
        this.f18739l.m24021a(sVar.f20316a, sVar.f20317b, j, j2, sVar.m23017d());
        this.f18747t = sVar.m23018c();
        this.f18746s = j - j2;
        m24082c();
        m24081d();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23221a(ParsingLoadable<SsManifest> sVar, long j, long j2, boolean z) {
        this.f18739l.m24015b(sVar.f20316a, sVar.f20317b, j, j2, sVar.m23017d());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo23222a(ParsingLoadable<SsManifest> sVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f18739l.m24020a(sVar.f20316a, sVar.f20317b, j, j2, sVar.m23017d(), iOException, z);
        return z ? 3 : 0;
    }

    /* renamed from: c */
    private void m24082c() {
        SsManifest.C2744b[] bVarArr;
        SinglePeriodTimeline aaVar;
        for (int i = 0; i < this.f18741n.size(); i++) {
            this.f18741n.get(i).m24097a(this.f18747t);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (SsManifest.C2744b bVar : this.f18747t.f18836g) {
            if (bVar.f18855k > 0) {
                j2 = Math.min(j2, bVar.m24043a(0));
                j = Math.max(j, bVar.m24043a(bVar.f18855k - 1) + bVar.m24039b(bVar.f18855k - 1));
            }
        }
        if (j2 == Long.MAX_VALUE) {
            aaVar = new SinglePeriodTimeline(this.f18747t.f18834e ? -9223372036854775807L : 0L, 0L, 0L, 0L, true, this.f18747t.f18834e, this.f18742o);
        } else if (this.f18747t.f18834e) {
            long max = (this.f18747t.f18838i == C2423C.f15137b || this.f18747t.f18838i <= 0) ? j2 : Math.max(j2, j - this.f18747t.f18838i);
            long j3 = j - max;
            long b = j3 - C2423C.m26389b(this.f18738k);
            aaVar = new SinglePeriodTimeline(C2423C.f15137b, j3, max, b < f18731d ? Math.min((long) f18731d, j3 / 2) : b, true, true, this.f18742o);
        } else {
            long j4 = this.f18747t.f18837h != C2423C.f15137b ? this.f18747t.f18837h : j - j2;
            aaVar = new SinglePeriodTimeline(j2 + j4, j4, j2, 0L, true, false, this.f18742o);
        }
        m24677a(aaVar, this.f18747t);
    }

    /* renamed from: d */
    private void m24081d() {
        if (this.f18747t.f18834e) {
            this.f18748u.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.smoothstreaming.f.1
                @Override // java.lang.Runnable
                public void run() {
                    SsMediaSource.this.m24080e();
                }
            }, Math.max(0L, (this.f18746s + DefaultRenderersFactory.f15193a) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m24080e() {
        ParsingLoadable sVar = new ParsingLoadable(this.f18743p, this.f18733f, 4, this.f18740m);
        this.f18739l.m24022a(sVar.f20316a, sVar.f20317b, this.f18744q.m23232a(sVar, this, this.f18737j));
    }
}
