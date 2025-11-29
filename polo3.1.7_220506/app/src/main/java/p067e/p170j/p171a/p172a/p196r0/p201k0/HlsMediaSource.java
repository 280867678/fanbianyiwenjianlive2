package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import java.io.IOException;
import java.util.List;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.ExoPlayer;
import p067e.p170j.p171a.p172a.ExoPlayerLibraryInfo;
import p067e.p170j.p171a.p172a.p196r0.BaseMediaSource;
import p067e.p170j.p171a.p172a.p196r0.CompositeSequenceableLoaderFactory;
import p067e.p170j.p171a.p172a.p196r0.DefaultCompositeSequenceableLoaderFactory;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.SinglePeriodTimeline;
import p067e.p170j.p171a.p172a.p196r0.p197h0.AdsMediaSource;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.DefaultHlsPlaylistParserFactory;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.DefaultHlsPlaylistTracker;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMediaPlaylist;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsPlaylistParserFactory;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.DefaultLoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.k0.l */
/* loaded from: classes.dex */
public final class HlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.AbstractC1480c {

    /* renamed from: g */
    public final HlsExtractorFactory f15349g;

    /* renamed from: h */
    public final Uri f15350h;

    /* renamed from: i */
    public final HlsDataSourceFactory f15351i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f15352j;

    /* renamed from: k */
    public final LoadErrorHandlingPolicy f15353k;

    /* renamed from: l */
    public final boolean f15354l;

    /* renamed from: m */
    public final HlsPlaylistTracker f15355m;
    @Nullable

    /* renamed from: n */
    public final Object f15356n;
    @Nullable

    /* renamed from: o */
    public AbstractC4617a0 f15357o;

    /* compiled from: HlsMediaSource.java */
    /* renamed from: e.j.a.a.r0.k0.l$b */
    /* loaded from: classes.dex */
    public static final class C4544b implements AdsMediaSource {

        /* renamed from: a */
        public final HlsDataSourceFactory f15358a;

        /* renamed from: b */
        public HlsExtractorFactory f15359b;

        /* renamed from: c */
        public HlsPlaylistParserFactory f15360c;

        /* renamed from: d */
        public HlsPlaylistTracker.AbstractC1478a f15361d;

        /* renamed from: e */
        public CompositeSequenceableLoaderFactory f15362e;

        /* renamed from: f */
        public LoadErrorHandlingPolicy f15363f;

        /* renamed from: g */
        public boolean f15364g;
        @Nullable

        /* renamed from: h */
        public Object f15365h;

        public C4544b(AbstractC4625j.AbstractC4626a aVar) {
            this(new DefaultHlsDataSourceFactory(aVar));
        }

        /* renamed from: a */
        public HlsMediaSource m7283a(Uri uri) {
            HlsDataSourceFactory gVar = this.f15358a;
            HlsExtractorFactory hVar = this.f15359b;
            CompositeSequenceableLoaderFactory rVar = this.f15362e;
            LoadErrorHandlingPolicy vVar = this.f15363f;
            return new HlsMediaSource(uri, gVar, hVar, rVar, vVar, this.f15361d.mo7232a(gVar, vVar, this.f15360c), this.f15364g, this.f15365h);
        }

        public C4544b(HlsDataSourceFactory gVar) {
            Assertions.m6345a(gVar);
            this.f15358a = gVar;
            this.f15360c = new DefaultHlsPlaylistParserFactory();
            this.f15361d = DefaultHlsPlaylistTracker.f15424q;
            this.f15359b = HlsExtractorFactory.f15306a;
            this.f15363f = new DefaultLoadErrorHandlingPolicy();
            this.f15362e = new DefaultCompositeSequenceableLoaderFactory();
        }
    }

    static {
        ExoPlayerLibraryInfo.m7788a("goog.exo.hls");
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    /* renamed from: a */
    public void mo7044a(ExoPlayer jVar, boolean z, @Nullable AbstractC4617a0 a0Var) {
        this.f15357o = a0Var;
        this.f15355m.mo7230a(this.f15350h, m7115a((MediaSource.C4574a) null), this);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    /* renamed from: b */
    public void mo7054b() {
        this.f15355m.stop();
    }

    public HlsMediaSource(Uri uri, HlsDataSourceFactory gVar, HlsExtractorFactory hVar, CompositeSequenceableLoaderFactory rVar, LoadErrorHandlingPolicy vVar, HlsPlaylistTracker hlsPlaylistTracker, boolean z, @Nullable Object obj) {
        this.f15350h = uri;
        this.f15351i = gVar;
        this.f15349g = hVar;
        this.f15352j = rVar;
        this.f15353k = vVar;
        this.f15355m = hlsPlaylistTracker;
        this.f15354l = z;
        this.f15356n = obj;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public void mo7015a() throws IOException {
        this.f15355m.mo7206d();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public MediaPeriod mo7010a(MediaSource.C4574a aVar, Allocator dVar) {
        return new HlsMediaPeriod(this.f15349g, this.f15355m, this.f15351i, this.f15357o, this.f15353k, m7115a(aVar), dVar, this.f15352j, this.f15354l);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public void mo7011a(MediaPeriod yVar) {
        ((HlsMediaPeriod) yVar).m7285g();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC1480c
    /* renamed from: a */
    public void mo7284a(HlsMediaPlaylist eVar) {
        SinglePeriodTimeline g0Var;
        long j;
        long b = eVar.f15469m ? C.m8806b(eVar.f15462f) : -9223372036854775807L;
        int i = eVar.f15460d;
        long j2 = (i == 2 || i == 1) ? b : -9223372036854775807L;
        long j3 = eVar.f15461e;
        if (this.f15355m.mo7215b()) {
            long a = eVar.f15462f - this.f15355m.mo7231a();
            long j4 = eVar.f15468l ? a + eVar.f15472p : -9223372036854775807L;
            List<HlsMediaPlaylist.C4550a> list = eVar.f15471o;
            if (j3 == -9223372036854775807L) {
                j = list.isEmpty() ? 0L : list.get(Math.max(0, list.size() - 3)).f15477f;
            } else {
                j = j3;
            }
            g0Var = new SinglePeriodTimeline(j2, b, j4, eVar.f15472p, a, j, true, !eVar.f15468l, this.f15356n);
        } else {
            long j5 = j3 == -9223372036854775807L ? 0L : j3;
            long j6 = eVar.f15472p;
            g0Var = new SinglePeriodTimeline(j2, b, j6, j6, 0L, j5, true, false, this.f15356n);
        }
        m7116a(g0Var, new HlsManifest(this.f15355m.mo7210c(), eVar));
    }
}
