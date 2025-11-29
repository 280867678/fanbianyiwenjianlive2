package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.k */
/* loaded from: classes.dex */
public final class HlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.AbstractC2711b {

    /* renamed from: a */
    public static final int f18383a = 3;

    /* renamed from: b */
    private final HlsExtractorFactory f18384b;

    /* renamed from: c */
    private final Uri f18385c;

    /* renamed from: d */
    private final HlsDataSourceFactory f18386d;

    /* renamed from: e */
    private final CompositeSequenceableLoaderFactory f18387e;

    /* renamed from: f */
    private final int f18388f;

    /* renamed from: g */
    private final boolean f18389g;

    /* renamed from: h */
    private final HlsPlaylistTracker f18390h;
    @Nullable

    /* renamed from: i */
    private final Object f18391i;

    static {
        ExoPlayerLibraryInfo.m25207a("goog.exo.hls");
    }

    /* compiled from: HlsMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.k$a */
    /* loaded from: classes.dex */
    public static final class C2704a implements AdsMediaSource.AbstractC2656d {

        /* renamed from: a */
        private final HlsDataSourceFactory f18392a;

        /* renamed from: b */
        private HlsExtractorFactory f18393b;
        @Nullable

        /* renamed from: c */
        private ParsingLoadable.AbstractC2853a<HlsPlaylist> f18394c;
        @Nullable

        /* renamed from: d */
        private HlsPlaylistTracker f18395d;

        /* renamed from: e */
        private CompositeSequenceableLoaderFactory f18396e;

        /* renamed from: f */
        private int f18397f;

        /* renamed from: g */
        private boolean f18398g;

        /* renamed from: h */
        private boolean f18399h;
        @Nullable

        /* renamed from: i */
        private Object f18400i;

        public C2704a(DataSource.AbstractC2848a aVar) {
            this(new DefaultHlsDataSourceFactory(aVar));
        }

        public C2704a(HlsDataSourceFactory fVar) {
            this.f18392a = (HlsDataSourceFactory) Assertions.m22991a(fVar);
            this.f18393b = HlsExtractorFactory.f18339j;
            this.f18397f = 3;
            this.f18396e = new DefaultCompositeSequenceableLoaderFactory();
        }

        /* renamed from: a */
        public C2704a m24341a(Object obj) {
            Assertions.m22985b(!this.f18399h);
            this.f18400i = obj;
            return this;
        }

        /* renamed from: a */
        public C2704a m24344a(HlsExtractorFactory gVar) {
            Assertions.m22985b(!this.f18399h);
            this.f18393b = (HlsExtractorFactory) Assertions.m22991a(gVar);
            return this;
        }

        /* renamed from: a */
        public C2704a m24348a(int i) {
            Assertions.m22985b(!this.f18399h);
            this.f18397f = i;
            return this;
        }

        /* renamed from: a */
        public C2704a m24342a(ParsingLoadable.AbstractC2853a<HlsPlaylist> aVar) {
            boolean z = true;
            Assertions.m22985b(!this.f18399h);
            if (this.f18395d != null) {
                z = false;
            }
            Assertions.m22984b(z, "A playlist tracker has already been set.");
            this.f18394c = (ParsingLoadable.AbstractC2853a) Assertions.m22991a(aVar);
            return this;
        }

        /* renamed from: a */
        public C2704a m24343a(HlsPlaylistTracker hlsPlaylistTracker) {
            boolean z = true;
            Assertions.m22985b(!this.f18399h);
            if (this.f18394c != null) {
                z = false;
            }
            Assertions.m22984b(z, "A playlist parser has already been set.");
            this.f18395d = (HlsPlaylistTracker) Assertions.m22991a(hlsPlaylistTracker);
            return this;
        }

        /* renamed from: a */
        public C2704a m24345a(CompositeSequenceableLoaderFactory gVar) {
            Assertions.m22985b(!this.f18399h);
            this.f18396e = (CompositeSequenceableLoaderFactory) Assertions.m22991a(gVar);
            return this;
        }

        /* renamed from: a */
        public C2704a m24340a(boolean z) {
            Assertions.m22985b(!this.f18399h);
            this.f18398g = z;
            return this;
        }

        /* renamed from: a */
        public HlsMediaSource mo24069b(Uri uri) {
            this.f18399h = true;
            if (this.f18395d == null) {
                HlsDataSourceFactory fVar = this.f18392a;
                int i = this.f18397f;
                ParsingLoadable.AbstractC2853a aVar = this.f18394c;
                if (aVar == null) {
                    aVar = new HlsPlaylistParser();
                }
                this.f18395d = new DefaultHlsPlaylistTracker(fVar, i, aVar);
            }
            return new HlsMediaSource(uri, this.f18392a, this.f18393b, this.f18396e, this.f18397f, this.f18395d, this.f18398g, this.f18400i);
        }

        @Deprecated
        /* renamed from: a */
        public HlsMediaSource m24346a(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            HlsMediaSource a = mo24069b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo24136a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC2656d
        /* renamed from: a */
        public int[] mo24079a() {
            return new int[]{2};
        }
    }

    @Deprecated
    public HlsMediaSource(Uri uri, DataSource.AbstractC2848a aVar, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, 3, handler, tVar);
    }

    @Deprecated
    public HlsMediaSource(Uri uri, DataSource.AbstractC2848a aVar, int i, Handler handler, MediaSourceEventListener tVar) {
        this(uri, new DefaultHlsDataSourceFactory(aVar), HlsExtractorFactory.f18339j, i, handler, tVar, new HlsPlaylistParser());
    }

    @Deprecated
    public HlsMediaSource(Uri uri, HlsDataSourceFactory fVar, HlsExtractorFactory gVar, int i, Handler handler, MediaSourceEventListener tVar, ParsingLoadable.AbstractC2853a<HlsPlaylist> aVar) {
        this(uri, fVar, gVar, new DefaultCompositeSequenceableLoaderFactory(), i, new DefaultHlsPlaylistTracker(fVar, i, new HlsPlaylistParser()), false, null);
        if (handler != null && tVar != null) {
            mo24136a(handler, tVar);
        }
    }

    private HlsMediaSource(Uri uri, HlsDataSourceFactory fVar, HlsExtractorFactory gVar, CompositeSequenceableLoaderFactory gVar2, int i, HlsPlaylistTracker hlsPlaylistTracker, boolean z, @Nullable Object obj) {
        this.f18385c = uri;
        this.f18386d = fVar;
        this.f18384b = gVar;
        this.f18387e = gVar2;
        this.f18388f = i;
        this.f18390h = hlsPlaylistTracker;
        this.f18389g = z;
        this.f18391i = obj;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24090a(ExoPlayer hVar, boolean z) {
        this.f18390h.mo24277a(this.f18385c, m24676a((MediaSource.C2729a) null), this);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo24083b() throws IOException {
        this.f18390h.mo24254d();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        Assertions.m22987a(aVar.f18689a == 0);
        return new HlsMediaPeriod(this.f18384b, this.f18390h, this.f18386d, this.f18388f, m24676a(aVar), bVar, this.f18387e, this.f18389g);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo24089a(MediaPeriod rVar) {
        ((HlsMediaPeriod) rVar).m24349f();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24091a() {
        HlsPlaylistTracker hlsPlaylistTracker = this.f18390h;
        if (hlsPlaylistTracker != null) {
            hlsPlaylistTracker.mo24278a();
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC2711b
    /* renamed from: a */
    public void mo24280a(HlsMediaPlaylist hlsMediaPlaylist) {
        SinglePeriodTimeline aaVar;
        long j;
        long a = hlsMediaPlaylist.f18476n ? C2423C.m26391a(hlsMediaPlaylist.f18468f) : -9223372036854775807L;
        long j2 = (hlsMediaPlaylist.f18466d == 2 || hlsMediaPlaylist.f18466d == 1) ? a : -9223372036854775807L;
        long j3 = hlsMediaPlaylist.f18467e;
        if (this.f18390h.mo24250e()) {
            long c = hlsMediaPlaylist.f18468f - this.f18390h.mo24258c();
            long j4 = hlsMediaPlaylist.f18475m ? c + hlsMediaPlaylist.f18479q : -9223372036854775807L;
            List<HlsMediaPlaylist.C2709a> list = hlsMediaPlaylist.f18478p;
            if (j3 == C2423C.f15137b) {
                j = list.isEmpty() ? 0L : list.get(Math.max(0, list.size() - 3)).f18484e;
            } else {
                j = j3;
            }
            aaVar = new SinglePeriodTimeline(j2, a, j4, hlsMediaPlaylist.f18479q, c, j, true, !hlsMediaPlaylist.f18475m, this.f18391i);
        } else {
            aaVar = new SinglePeriodTimeline(j2, a, hlsMediaPlaylist.f18479q, hlsMediaPlaylist.f18479q, 0L, j3 == C2423C.f15137b ? 0L : j3, true, false, this.f18391i);
        }
        m24677a(aaVar, new HlsManifest(this.f18390h.mo24263b(), hlsMediaPlaylist));
    }
}
