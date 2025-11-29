package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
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
public final class SsMediaSource extends BaseMediaSource implements Loader.AbstractC2474a<ParsingLoadable<SsManifest>> {

    /* renamed from: a */
    public static final int f16702a = 3;

    /* renamed from: b */
    public static final long f16703b = 30000;

    /* renamed from: c */
    private static final int f16704c = 5000;

    /* renamed from: d */
    private static final long f16705d = 5000000;

    /* renamed from: e */
    private final boolean f16706e;

    /* renamed from: f */
    private final Uri f16707f;

    /* renamed from: g */
    private final DataSource.AbstractC2486a f16708g;

    /* renamed from: h */
    private final SsChunkSource.AbstractC2373a f16709h;

    /* renamed from: i */
    private final CompositeSequenceableLoaderFactory f16710i;

    /* renamed from: j */
    private final int f16711j;

    /* renamed from: k */
    private final long f16712k;

    /* renamed from: l */
    private final MediaSourceEventListener.C2383a f16713l;

    /* renamed from: m */
    private final ParsingLoadable.AbstractC2491a<? extends SsManifest> f16714m;

    /* renamed from: n */
    private final ArrayList<SsMediaPeriod> f16715n;
    @Nullable

    /* renamed from: o */
    private final Object f16716o;

    /* renamed from: p */
    private DataSource f16717p;

    /* renamed from: q */
    private Loader f16718q;

    /* renamed from: r */
    private LoaderErrorThrower f16719r;

    /* renamed from: s */
    private long f16720s;

    /* renamed from: t */
    private SsManifest f16721t;

    /* renamed from: u */
    private Handler f16722u;

    static {
        ExoPlayerLibraryInfo.m22622a("goog.exo.smoothstreaming");
    }

    /* compiled from: SsMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.f$a */
    /* loaded from: classes.dex */
    public static final class C2375a implements AdsMediaSource.AbstractC2294d {

        /* renamed from: a */
        private final SsChunkSource.AbstractC2373a f16724a;
        @Nullable

        /* renamed from: b */
        private final DataSource.AbstractC2486a f16725b;
        @Nullable

        /* renamed from: c */
        private ParsingLoadable.AbstractC2491a<? extends SsManifest> f16726c;

        /* renamed from: g */
        private boolean f16730g;
        @Nullable

        /* renamed from: h */
        private Object f16731h;

        /* renamed from: e */
        private int f16728e = 3;

        /* renamed from: f */
        private long f16729f = 30000;

        /* renamed from: d */
        private CompositeSequenceableLoaderFactory f16727d = new DefaultCompositeSequenceableLoaderFactory();

        public C2375a(SsChunkSource.AbstractC2373a aVar, @Nullable DataSource.AbstractC2486a aVar2) {
            this.f16724a = (SsChunkSource.AbstractC2373a) Assertions.m20406a(aVar);
            this.f16725b = aVar2;
        }

        /* renamed from: a */
        public C2375a m21485a(Object obj) {
            Assertions.m20400b(!this.f16730g);
            this.f16731h = obj;
            return this;
        }

        /* renamed from: a */
        public C2375a m21493a(int i) {
            Assertions.m20400b(!this.f16730g);
            this.f16728e = i;
            return this;
        }

        /* renamed from: a */
        public C2375a m21492a(long j) {
            Assertions.m20400b(!this.f16730g);
            this.f16729f = j;
            return this;
        }

        /* renamed from: a */
        public C2375a m21486a(ParsingLoadable.AbstractC2491a<? extends SsManifest> aVar) {
            Assertions.m20400b(!this.f16730g);
            this.f16726c = (ParsingLoadable.AbstractC2491a) Assertions.m20406a(aVar);
            return this;
        }

        /* renamed from: a */
        public C2375a m21489a(CompositeSequenceableLoaderFactory gVar) {
            Assertions.m20400b(!this.f16730g);
            this.f16727d = (CompositeSequenceableLoaderFactory) Assertions.m20406a(gVar);
            return this;
        }

        /* renamed from: a */
        public SsMediaSource m21488a(SsManifest aVar) {
            Assertions.m20402a(!aVar.f16808e);
            this.f16730g = true;
            return new SsMediaSource(aVar, null, null, null, this.f16724a, this.f16727d, this.f16728e, this.f16729f, this.f16731h);
        }

        @Deprecated
        /* renamed from: a */
        public SsMediaSource m21487a(SsManifest aVar, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            SsMediaSource a = m21488a(aVar);
            if (!(handler == null || tVar == null)) {
                a.mo21551a(handler, tVar);
            }
            return a;
        }

        /* renamed from: a */
        public SsMediaSource mo21484b(Uri uri) {
            this.f16730g = true;
            if (this.f16726c == null) {
                this.f16726c = new SsManifestParser();
            }
            return new SsMediaSource(null, (Uri) Assertions.m20406a(uri), this.f16725b, this.f16726c, this.f16724a, this.f16727d, this.f16728e, this.f16729f, this.f16731h);
        }

        @Deprecated
        /* renamed from: a */
        public SsMediaSource m21490a(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            SsMediaSource a = mo21484b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo21551a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC2294d
        /* renamed from: a */
        public int[] mo21494a() {
            return new int[]{1};
        }
    }

    @Deprecated
    public SsMediaSource(SsManifest aVar, SsChunkSource.AbstractC2373a aVar2, Handler handler, MediaSourceEventListener tVar) {
        this(aVar, aVar2, 3, handler, tVar);
    }

    @Deprecated
    public SsMediaSource(SsManifest aVar, SsChunkSource.AbstractC2373a aVar2, int i, Handler handler, MediaSourceEventListener tVar) {
        this(aVar, null, null, null, aVar2, new DefaultCompositeSequenceableLoaderFactory(), i, 30000L, null);
        if (handler != null && tVar != null) {
            mo21551a(handler, tVar);
        }
    }

    @Deprecated
    public SsMediaSource(Uri uri, DataSource.AbstractC2486a aVar, SsChunkSource.AbstractC2373a aVar2, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, aVar2, 3, 30000L, handler, tVar);
    }

    @Deprecated
    public SsMediaSource(Uri uri, DataSource.AbstractC2486a aVar, SsChunkSource.AbstractC2373a aVar2, int i, long j, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, new SsManifestParser(), aVar2, i, j, handler, tVar);
    }

    @Deprecated
    public SsMediaSource(Uri uri, DataSource.AbstractC2486a aVar, ParsingLoadable.AbstractC2491a<? extends SsManifest> aVar2, SsChunkSource.AbstractC2373a aVar3, int i, long j, Handler handler, MediaSourceEventListener tVar) {
        this(null, uri, aVar, aVar2, aVar3, new DefaultCompositeSequenceableLoaderFactory(), i, j, null);
        if (handler != null && tVar != null) {
            mo21551a(handler, tVar);
        }
    }

    private SsMediaSource(SsManifest aVar, Uri uri, DataSource.AbstractC2486a aVar2, ParsingLoadable.AbstractC2491a<? extends SsManifest> aVar3, SsChunkSource.AbstractC2373a aVar4, CompositeSequenceableLoaderFactory gVar, int i, long j, @Nullable Object obj) {
        boolean z = false;
        Assertions.m20400b(aVar == null || !aVar.f16808e);
        this.f16721t = aVar;
        this.f16707f = uri == null ? null : SsUtil.m21453a(uri);
        this.f16708g = aVar2;
        this.f16714m = aVar3;
        this.f16709h = aVar4;
        this.f16710i = gVar;
        this.f16711j = i;
        this.f16712k = j;
        this.f16713l = m22091a((MediaSource.C2367a) null);
        this.f16716o = obj;
        this.f16706e = aVar != null ? true : z;
        this.f16715n = new ArrayList<>();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21505a(ExoPlayer hVar, boolean z) {
        if (this.f16706e) {
            this.f16719r = new LoaderErrorThrower.C2490a();
            m21497c();
            return;
        }
        this.f16717p = this.f16708g.mo20430a();
        this.f16718q = new Loader("Loader:Manifest");
        this.f16719r = this.f16718q;
        this.f16722u = new Handler();
        m21495e();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo21498b() throws IOException {
        this.f16719r.mo20438a();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        Assertions.m20402a(aVar.f16663a == 0);
        SsMediaPeriod eVar = new SsMediaPeriod(this.f16721t, this.f16709h, this.f16710i, this.f16711j, m22091a(aVar), this.f16719r, bVar);
        this.f16715n.add(eVar);
        return eVar;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo21504a(MediaPeriod rVar) {
        ((SsMediaPeriod) rVar).m21507f();
        this.f16715n.remove(rVar);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21506a() {
        this.f16721t = this.f16706e ? this.f16721t : null;
        this.f16717p = null;
        this.f16720s = 0L;
        Loader loader = this.f16718q;
        if (loader != null) {
            loader.m20639d();
            this.f16718q = null;
        }
        Handler handler = this.f16722u;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f16722u = null;
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20638a(ParsingLoadable<SsManifest> sVar, long j, long j2) {
        this.f16713l.m21436a(sVar.f18290a, sVar.f18291b, j, j2, sVar.m20432d());
        this.f16721t = sVar.m20433c();
        this.f16720s = j - j2;
        m21497c();
        m21496d();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20636a(ParsingLoadable<SsManifest> sVar, long j, long j2, boolean z) {
        this.f16713l.m21430b(sVar.f18290a, sVar.f18291b, j, j2, sVar.m20432d());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo20637a(ParsingLoadable<SsManifest> sVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f16713l.m21435a(sVar.f18290a, sVar.f18291b, j, j2, sVar.m20432d(), iOException, z);
        return z ? 3 : 0;
    }

    /* renamed from: c */
    private void m21497c() {
        SsManifest.C2382b[] bVarArr;
        SinglePeriodTimeline aaVar;
        for (int i = 0; i < this.f16715n.size(); i++) {
            this.f16715n.get(i).m21512a(this.f16721t);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (SsManifest.C2382b bVar : this.f16721t.f16810g) {
            if (bVar.f16829k > 0) {
                j2 = Math.min(j2, bVar.m21458a(0));
                j = Math.max(j, bVar.m21458a(bVar.f16829k - 1) + bVar.m21454b(bVar.f16829k - 1));
            }
        }
        if (j2 == Long.MAX_VALUE) {
            aaVar = new SinglePeriodTimeline(this.f16721t.f16808e ? -9223372036854775807L : 0L, 0L, 0L, 0L, true, this.f16721t.f16808e, this.f16716o);
        } else if (this.f16721t.f16808e) {
            long max = (this.f16721t.f16812i == C2061C.f13111b || this.f16721t.f16812i <= 0) ? j2 : Math.max(j2, j - this.f16721t.f16812i);
            long j3 = j - max;
            long b = j3 - C2061C.m23804b(this.f16712k);
            aaVar = new SinglePeriodTimeline(C2061C.f13111b, j3, max, b < f16705d ? Math.min((long) f16705d, j3 / 2) : b, true, true, this.f16716o);
        } else {
            long j4 = this.f16721t.f16811h != C2061C.f13111b ? this.f16721t.f16811h : j - j2;
            aaVar = new SinglePeriodTimeline(j2 + j4, j4, j2, 0L, true, false, this.f16716o);
        }
        m22092a(aaVar, this.f16721t);
    }

    /* renamed from: d */
    private void m21496d() {
        if (this.f16721t.f16808e) {
            this.f16722u.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.smoothstreaming.f.1
                @Override // java.lang.Runnable
                public void run() {
                    SsMediaSource.this.m21495e();
                }
            }, Math.max(0L, (this.f16720s + DefaultRenderersFactory.f13167a) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m21495e() {
        ParsingLoadable sVar = new ParsingLoadable(this.f16717p, this.f16707f, 4, this.f16714m);
        this.f16713l.m21437a(sVar.f18290a, sVar.f18291b, this.f16718q.m20647a(sVar, this, this.f16711j));
    }
}
