package p067e.p170j.p171a.p172a.p196r0.p203l0;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.Loader;
import java.io.IOException;
import java.util.ArrayList;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.ExoPlayer;
import p067e.p170j.p171a.p172a.ExoPlayerLibraryInfo;
import p067e.p170j.p171a.p172a.p196r0.BaseMediaSource;
import p067e.p170j.p171a.p172a.p196r0.CompositeSequenceableLoaderFactory;
import p067e.p170j.p171a.p172a.p196r0.DefaultCompositeSequenceableLoaderFactory;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.SinglePeriodTimeline;
import p067e.p170j.p171a.p172a.p196r0.p197h0.AdsMediaSource;
import p067e.p170j.p171a.p172a.p196r0.p203l0.SsChunkSource;
import p067e.p170j.p171a.p172a.p196r0.p203l0.p204f.SsManifest;
import p067e.p170j.p171a.p172a.p196r0.p203l0.p204f.SsUtil;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.DefaultLoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.LoaderErrorThrower;
import p067e.p170j.p171a.p172a.p217v0.ParsingLoadable;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.l0.e */
/* loaded from: classes.dex */
public final class SsMediaSource extends BaseMediaSource implements Loader.AbstractC1510b<ParsingLoadable<SsManifest>> {

    /* renamed from: g */
    public final boolean f15547g;

    /* renamed from: h */
    public final Uri f15548h;

    /* renamed from: i */
    public final AbstractC4625j.AbstractC4626a f15549i;

    /* renamed from: j */
    public final SsChunkSource.AbstractC4556a f15550j;

    /* renamed from: k */
    public final CompositeSequenceableLoaderFactory f15551k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f15552l;

    /* renamed from: m */
    public final long f15553m;

    /* renamed from: n */
    public final MediaSourceEventListener.C4483a f15554n;

    /* renamed from: o */
    public final ParsingLoadable.AbstractC4630a<? extends SsManifest> f15555o;

    /* renamed from: p */
    public final ArrayList<SsMediaPeriod> f15556p;
    @Nullable

    /* renamed from: q */
    public final Object f15557q;

    /* renamed from: r */
    public AbstractC4625j f15558r;

    /* renamed from: s */
    public Loader f15559s;

    /* renamed from: t */
    public LoaderErrorThrower f15560t;
    @Nullable

    /* renamed from: u */
    public AbstractC4617a0 f15561u;

    /* renamed from: v */
    public long f15562v;

    /* renamed from: w */
    public SsManifest f15563w;

    /* renamed from: x */
    public Handler f15564x;

    /* compiled from: SsMediaSource.java */
    /* renamed from: e.j.a.a.r0.l0.e$b */
    /* loaded from: classes.dex */
    public static final class C4558b implements AdsMediaSource {

        /* renamed from: a */
        public final SsChunkSource.AbstractC4556a f15565a;
        @Nullable

        /* renamed from: b */
        public final AbstractC4625j.AbstractC4626a f15566b;
        @Nullable

        /* renamed from: c */
        public ParsingLoadable.AbstractC4630a<? extends SsManifest> f15567c;
        @Nullable

        /* renamed from: g */
        public Object f15571g;

        /* renamed from: e */
        public LoadErrorHandlingPolicy f15569e = new DefaultLoadErrorHandlingPolicy();

        /* renamed from: f */
        public long f15570f = 30000;

        /* renamed from: d */
        public CompositeSequenceableLoaderFactory f15568d = new DefaultCompositeSequenceableLoaderFactory();

        public C4558b(SsChunkSource.AbstractC4556a aVar, @Nullable AbstractC4625j.AbstractC4626a aVar2) {
            Assertions.m6345a(aVar);
            this.f15565a = aVar;
            this.f15566b = aVar2;
        }

        /* renamed from: a */
        public SsMediaSource m7131a(Uri uri) {
            if (this.f15567c == null) {
                this.f15567c = new SsManifestParser();
            }
            Assertions.m6345a(uri);
            return new SsMediaSource(null, uri, this.f15566b, this.f15567c, this.f15565a, this.f15568d, this.f15569e, this.f15570f, this.f15571g);
        }
    }

    static {
        ExoPlayerLibraryInfo.m7788a("goog.exo.smoothstreaming");
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    /* renamed from: b */
    public void mo7054b() {
        this.f15563w = this.f15547g ? this.f15563w : null;
        this.f15558r = null;
        this.f15562v = 0L;
        Loader loader = this.f15559s;
        if (loader != null) {
            loader.m18887d();
            this.f15559s = null;
        }
        Handler handler = this.f15564x;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f15564x = null;
        }
    }

    /* renamed from: c */
    public final void m7134c() {
        SsManifest.C4560b[] bVarArr;
        SinglePeriodTimeline g0Var;
        for (int i = 0; i < this.f15556p.size(); i++) {
            this.f15556p.get(i).m7142a(this.f15563w);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (SsManifest.C4560b bVar : this.f15563w.f15577f) {
            if (bVar.f15592k > 0) {
                j2 = Math.min(j2, bVar.m7125b(0));
                j = Math.max(j, bVar.m7125b(bVar.f15592k - 1) + bVar.m7129a(bVar.f15592k - 1));
            }
        }
        if (j2 == RecyclerView.FOREVER_NS) {
            g0Var = new SinglePeriodTimeline(this.f15563w.f15575d ? -9223372036854775807L : 0L, 0L, 0L, 0L, true, this.f15563w.f15575d, this.f15557q);
        } else {
            SsManifest aVar = this.f15563w;
            if (aVar.f15575d) {
                long j3 = aVar.f15579h;
                if (j3 != -9223372036854775807L && j3 > 0) {
                    j2 = Math.max(j2, j - j3);
                }
                long j4 = j - j2;
                long a = j4 - C.m8807a(this.f15553m);
                if (a < 5000000) {
                    a = Math.min(5000000L, j4 / 2);
                }
                g0Var = new SinglePeriodTimeline(-9223372036854775807L, j4, j2, a, true, true, this.f15557q);
            } else {
                long j5 = aVar.f15578g;
                long j6 = j5 != -9223372036854775807L ? j5 : j - j2;
                g0Var = new SinglePeriodTimeline(j2 + j6, j6, j2, 0L, true, false, this.f15557q);
            }
        }
        m7116a(g0Var, this.f15563w);
    }

    /* renamed from: d */
    public final void m7133d() {
        if (this.f15563w.f15575d) {
            this.f15564x.postDelayed(new Runnable() { // from class: e.j.a.a.r0.l0.a
                @Override // java.lang.Runnable
                public final void run() {
                    SsMediaSource.this.m7132e();
                }
            }, Math.max(0L, (this.f15562v + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    /* renamed from: e */
    public final void m7132e() {
        ParsingLoadable xVar = new ParsingLoadable(this.f15558r, this.f15548h, 4, this.f15555o);
        this.f15554n.m7659a(xVar.f16368a, xVar.f16369b, this.f15559s.m18896a(xVar, this, this.f15552l.mo6415a(xVar.f16369b)));
    }

    public SsMediaSource(SsManifest aVar, Uri uri, AbstractC4625j.AbstractC4626a aVar2, ParsingLoadable.AbstractC4630a<? extends SsManifest> aVar3, SsChunkSource.AbstractC4556a aVar4, CompositeSequenceableLoaderFactory rVar, LoadErrorHandlingPolicy vVar, long j, @Nullable Object obj) {
        boolean z = false;
        Assertions.m6341b(aVar == null || !aVar.f15575d);
        this.f15563w = aVar;
        this.f15548h = uri == null ? null : SsUtil.m7124a(uri);
        this.f15549i = aVar2;
        this.f15555o = aVar3;
        this.f15550j = aVar4;
        this.f15551k = rVar;
        this.f15552l = vVar;
        this.f15553m = j;
        this.f15554n = m7115a((MediaSource.C4574a) null);
        this.f15557q = obj;
        this.f15547g = aVar != null ? true : z;
        this.f15556p = new ArrayList<>();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    /* renamed from: a */
    public void mo7044a(ExoPlayer jVar, boolean z, @Nullable AbstractC4617a0 a0Var) {
        this.f15561u = a0Var;
        if (this.f15547g) {
            this.f15560t = new LoaderErrorThrower.C4629a();
            m7134c();
            return;
        }
        this.f15558r = this.f15549i.mo6417a();
        this.f15559s = new Loader("Loader:Manifest");
        this.f15560t = this.f15559s;
        this.f15564x = new Handler();
        m7132e();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public void mo7015a() throws IOException {
        this.f15560t.mo6412a();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public MediaPeriod mo7010a(MediaSource.C4574a aVar, Allocator dVar) {
        SsMediaPeriod dVar2 = new SsMediaPeriod(this.f15563w, this.f15550j, this.f15561u, this.f15551k, this.f15552l, m7115a(aVar), this.f15560t, dVar);
        this.f15556p.add(dVar2);
        return dVar2;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public void mo7011a(MediaPeriod yVar) {
        ((SsMediaPeriod) yVar).m7145a();
        this.f15556p.remove(yVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7094a(ParsingLoadable<SsManifest> xVar, long j, long j2) {
        this.f15554n.m7648b(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), xVar.f16369b, j, j2, xVar.m6409c());
        this.f15563w = xVar.m6407e();
        this.f15562v = j - j2;
        m7134c();
        m7133d();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7092a(ParsingLoadable<SsManifest> xVar, long j, long j2, boolean z) {
        this.f15554n.m7656a(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), xVar.f16369b, j, j2, xVar.m6409c());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.C1511c mo7093a(ParsingLoadable<SsManifest> xVar, long j, long j2, IOException iOException, int i) {
        boolean z = iOException instanceof ParserException;
        this.f15554n.m7655a(xVar.f16368a, xVar.m6406f(), xVar.m6408d(), xVar.f16369b, j, j2, xVar.m6409c(), iOException, z);
        return z ? Loader.f3772f : Loader.f3770d;
    }
}
