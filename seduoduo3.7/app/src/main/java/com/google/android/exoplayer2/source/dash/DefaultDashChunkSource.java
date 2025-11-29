package com.google.android.exoplayer2.source.dash;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkHolder;
import com.google.android.exoplayer2.source.chunk.ContainerMediaChunk;
import com.google.android.exoplayer2.source.chunk.InitializationChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.SingleSampleMediaChunk;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DefaultDashChunkSource implements DashChunkSource {

    /* renamed from: a */
    public final LoaderErrorThrower f17100a;

    /* renamed from: b */
    public final int[] f17101b;

    /* renamed from: c */
    public final int f17102c;

    /* renamed from: d */
    public final DataSource f17103d;

    /* renamed from: e */
    public final long f17104e;

    /* renamed from: f */
    public final int f17105f;
    @Nullable

    /* renamed from: g */
    public final PlayerEmsgHandler.PlayerTrackEmsgHandler f17106g;

    /* renamed from: h */
    public final RepresentationHolder[] f17107h;

    /* renamed from: i */
    public ExoTrackSelection f17108i;

    /* renamed from: j */
    public DashManifest f17109j;

    /* renamed from: k */
    public int f17110k;
    @Nullable

    /* renamed from: l */
    public IOException f17111l;

    /* renamed from: m */
    public boolean f17112m;

    /* loaded from: classes.dex */
    public static final class Factory implements DashChunkSource.Factory {

        /* renamed from: a */
        public final DataSource.Factory f17113a;

        /* renamed from: b */
        public final int f17114b;

        /* renamed from: c */
        public final ChunkExtractor.Factory f17115c;

        public Factory(DataSource.Factory factory) {
            this(factory, 1);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashChunkSource.Factory
        /* renamed from: a */
        public DashChunkSource mo27772a(LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, int i, int[] iArr, ExoTrackSelection exoTrackSelection, int i2, long j, boolean z, List<Format> list, @Nullable PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler, @Nullable TransferListener transferListener) {
            DataSource createDataSource = this.f17113a.createDataSource();
            if (transferListener != null) {
                createDataSource.mo25724a(transferListener);
            }
            return new DefaultDashChunkSource(this.f17115c, loaderErrorThrower, dashManifest, i, iArr, exoTrackSelection, i2, createDataSource, j, this.f17114b, z, list, playerTrackEmsgHandler);
        }

        public Factory(DataSource.Factory factory, int i) {
            this(BundledChunkExtractor.f16930a, factory, i);
        }

        public Factory(ChunkExtractor.Factory factory, DataSource.Factory factory2, int i) {
            this.f17115c = factory;
            this.f17113a = factory2;
            this.f17114b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class RepresentationHolder {
        @Nullable

        /* renamed from: a */
        public final ChunkExtractor f17116a;

        /* renamed from: b */
        public final Representation f17117b;
        @Nullable

        /* renamed from: c */
        public final DashSegmentIndex f17118c;

        /* renamed from: d */
        public final long f17119d;

        /* renamed from: e */
        public final long f17120e;

        public RepresentationHolder(long j, Representation representation, @Nullable ChunkExtractor chunkExtractor, long j2, @Nullable DashSegmentIndex dashSegmentIndex) {
            this.f17119d = j;
            this.f17117b = representation;
            this.f17120e = j2;
            this.f17116a = chunkExtractor;
            this.f17118c = dashSegmentIndex;
        }

        /* renamed from: b */
        public long m27765b() {
            return this.f17118c.mo27627c(this.f17119d);
        }

        /* renamed from: c */
        public long m27763c(long j) {
            return m27761e(j) + this.f17118c.mo27631a(j - this.f17120e, this.f17119d);
        }

        /* renamed from: d */
        public long m27762d(long j) {
            return this.f17118c.mo27625d(j, this.f17119d) + this.f17120e;
        }

        /* renamed from: e */
        public long m27761e(long j) {
            return this.f17118c.mo27632a(j - this.f17120e);
        }

        /* renamed from: f */
        public RangedUri m27760f(long j) {
            return this.f17118c.mo27629b(j - this.f17120e);
        }

        @CheckResult
        /* renamed from: a */
        public RepresentationHolder m27768a(long j, Representation representation) throws BehindLiveWindowException {
            long j2;
            long j3;
            DashSegmentIndex d = this.f17117b.mo27648d();
            DashSegmentIndex d2 = representation.mo27648d();
            if (d == null) {
                return new RepresentationHolder(j, representation, this.f17116a, this.f17120e, d);
            }
            if (!d.mo27633a()) {
                return new RepresentationHolder(j, representation, this.f17116a, this.f17120e, d2);
            }
            long c = d.mo27627c(j);
            if (c == 0) {
                return new RepresentationHolder(j, representation, this.f17116a, this.f17120e, d2);
            }
            long b = d.mo27630b();
            long a = d.mo27632a(b);
            long j4 = (c + b) - 1;
            long b2 = d2.mo27630b();
            long a2 = d2.mo27632a(b2);
            long j5 = this.f17120e;
            int i = ((d.mo27632a(j4) + d.mo27631a(j4, j)) > a2 ? 1 : ((d.mo27632a(j4) + d.mo27631a(j4, j)) == a2 ? 0 : -1));
            if (i == 0) {
                j2 = j5 + ((j4 + 1) - b2);
            } else if (i >= 0) {
                if (a2 < a) {
                    j3 = j5 - (d2.mo27625d(a, j) - b);
                } else {
                    j3 = j5 + (d.mo27625d(a2, j) - b2);
                }
                j2 = j3;
            } else {
                throw new BehindLiveWindowException();
            }
            return new RepresentationHolder(j, representation, this.f17116a, j2, d2);
        }

        /* renamed from: b */
        public long m27764b(long j) {
            return (m27770a(j) + this.f17118c.mo27624e(this.f17119d, j)) - 1;
        }

        @CheckResult
        /* renamed from: a */
        public RepresentationHolder m27767a(DashSegmentIndex dashSegmentIndex) {
            return new RepresentationHolder(this.f17119d, this.f17117b, this.f17116a, this.f17120e, dashSegmentIndex);
        }

        /* renamed from: a */
        public long m27771a() {
            return this.f17118c.mo27630b() + this.f17120e;
        }

        /* renamed from: a */
        public long m27770a(long j) {
            return this.f17118c.mo27628b(this.f17119d, j) + this.f17120e;
        }

        /* renamed from: a */
        public boolean m27769a(long j, long j2) {
            return this.f17118c.mo27633a() || j2 == -9223372036854775807L || m27763c(j) <= j2;
        }
    }

    /* loaded from: classes.dex */
    protected static final class RepresentationSegmentIterator extends BaseMediaChunkIterator {

        /* renamed from: d */
        public final RepresentationHolder f17121d;

        /* renamed from: e */
        public final long f17122e;

        public RepresentationSegmentIterator(RepresentationHolder representationHolder, long j, long j2, long j3) {
            super(j, j2);
            this.f17121d = representationHolder;
            this.f17122e = j3;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* renamed from: a */
        public long mo27040a() {
            m27912c();
            return this.f17121d.m27761e(m27911d());
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* renamed from: b */
        public long mo27039b() {
            m27912c();
            return this.f17121d.m27763c(m27911d());
        }
    }

    public DefaultDashChunkSource(ChunkExtractor.Factory factory, LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, int i, int[] iArr, ExoTrackSelection exoTrackSelection, int i2, DataSource dataSource, long j, int i3, boolean z, List<Format> list, @Nullable PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler) {
        this.f17100a = loaderErrorThrower;
        this.f17109j = dashManifest;
        this.f17101b = iArr;
        this.f17108i = exoTrackSelection;
        this.f17102c = i2;
        this.f17103d = dataSource;
        this.f17110k = i;
        this.f17104e = j;
        this.f17105f = i3;
        this.f17106g = playerTrackEmsgHandler;
        long c = dashManifest.m27725c(i);
        ArrayList<Representation> b = m27773b();
        this.f17107h = new RepresentationHolder[exoTrackSelection.length()];
        int i4 = 0;
        while (i4 < this.f17107h.length) {
            Representation representation = b.get(exoTrackSelection.mo26510b(i4));
            int i5 = i4;
            b = b;
            this.f17107h[i5] = new RepresentationHolder(c, representation, BundledChunkExtractor.f16930a.mo27900a(i2, representation.f17201b, z, list, playerTrackEmsgHandler), 0L, representation.mo27648d());
            i4 = i5 + 1;
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public long mo27046a(long j, SeekParameters seekParameters) {
        RepresentationHolder[] representationHolderArr;
        for (RepresentationHolder representationHolder : this.f17107h) {
            if (representationHolder.f17118c != null) {
                long d = representationHolder.m27762d(j);
                long e = representationHolder.m27761e(d);
                long b = representationHolder.m27765b();
                return seekParameters.m30240a(j, e, (e >= j || (b != -1 && d >= (representationHolder.m27771a() + b) - 1)) ? e : representationHolder.m27761e(d + 1));
            }
        }
        return j;
    }

    /* renamed from: b */
    public final ArrayList<Representation> m27773b() {
        List<AdaptationSet> list = this.f17109j.m27728a(this.f17110k).f17188c;
        ArrayList<Representation> arrayList = new ArrayList<>();
        for (int i : this.f17101b) {
            arrayList.addAll(list.get(i).f17149c);
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    public void release() {
        for (RepresentationHolder representationHolder : this.f17107h) {
            ChunkExtractor chunkExtractor = representationHolder.f17116a;
            if (chunkExtractor != null) {
                chunkExtractor.release();
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.dash.DashChunkSource
    /* renamed from: a */
    public void mo27775a(DashManifest dashManifest, int i) {
        try {
            this.f17109j = dashManifest;
            this.f17110k = i;
            long c = this.f17109j.m27725c(this.f17110k);
            ArrayList<Representation> b = m27773b();
            for (int i2 = 0; i2 < this.f17107h.length; i2++) {
                this.f17107h[i2] = this.f17107h[i2].m27768a(c, b.get(this.f17108i.mo26510b(i2)));
            }
        } catch (BehindLiveWindowException e) {
            this.f17111l = e;
        }
    }

    @Override // com.google.android.exoplayer2.source.dash.DashChunkSource
    /* renamed from: a */
    public void mo27774a(ExoTrackSelection exoTrackSelection) {
        this.f17108i = exoTrackSelection;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public void mo27049a() throws IOException {
        IOException iOException = this.f17111l;
        if (iOException == null) {
            this.f17100a.mo25917a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public int mo27044a(long j, List<? extends MediaChunk> list) {
        if (this.f17111l != null || this.f17108i.length() < 2) {
            return list.size();
        }
        return this.f17108i.mo26539a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public boolean mo27045a(long j, Chunk chunk, List<? extends MediaChunk> list) {
        if (this.f17111l != null) {
            return false;
        }
        return this.f17108i.mo26540a(j, chunk, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public void mo27047a(long j, long j2, List<? extends MediaChunk> list, ChunkHolder chunkHolder) {
        int i;
        MediaChunkIterator[] mediaChunkIteratorArr;
        long j3;
        DefaultDashChunkSource defaultDashChunkSource = this;
        if (defaultDashChunkSource.f17111l == null) {
            long j4 = j2 - j;
            long a = C2980C.m30775a(defaultDashChunkSource.f17109j.f17153a) + C2980C.m30775a(defaultDashChunkSource.f17109j.m27728a(defaultDashChunkSource.f17110k).f17187b) + j2;
            PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = defaultDashChunkSource.f17106g;
            if (playerTrackEmsgHandler == null || !playerTrackEmsgHandler.m27736a(a)) {
                long a2 = C2980C.m30775a(Util.m25360a(defaultDashChunkSource.f17104e));
                long a3 = defaultDashChunkSource.m27780a(a2);
                MediaChunk mediaChunk = list.isEmpty() ? null : list.get(list.size() - 1);
                MediaChunkIterator[] mediaChunkIteratorArr2 = new MediaChunkIterator[defaultDashChunkSource.f17108i.length()];
                int i2 = 0;
                while (i2 < mediaChunkIteratorArr2.length) {
                    RepresentationHolder representationHolder = defaultDashChunkSource.f17107h[i2];
                    if (representationHolder.f17118c == null) {
                        mediaChunkIteratorArr2[i2] = MediaChunkIterator.f16999a;
                        mediaChunkIteratorArr = mediaChunkIteratorArr2;
                        i = i2;
                        j3 = a2;
                    } else {
                        long a4 = representationHolder.m27770a(a2);
                        long b = representationHolder.m27764b(a2);
                        mediaChunkIteratorArr = mediaChunkIteratorArr2;
                        i = i2;
                        j3 = a2;
                        long a5 = m27778a(representationHolder, mediaChunk, j2, a4, b);
                        if (a5 < a4) {
                            mediaChunkIteratorArr[i] = MediaChunkIterator.f16999a;
                        } else {
                            mediaChunkIteratorArr[i] = new RepresentationSegmentIterator(representationHolder, a5, b, a3);
                        }
                    }
                    i2 = i + 1;
                    a2 = j3;
                    mediaChunkIteratorArr2 = mediaChunkIteratorArr;
                    defaultDashChunkSource = this;
                }
                long j5 = a2;
                defaultDashChunkSource.f17108i.mo26517a(j, j4, defaultDashChunkSource.m27779a(a2, j), list, mediaChunkIteratorArr2);
                RepresentationHolder representationHolder2 = defaultDashChunkSource.f17107h[defaultDashChunkSource.f17108i.mo26518a()];
                ChunkExtractor chunkExtractor = representationHolder2.f17116a;
                if (chunkExtractor != null) {
                    Representation representation = representationHolder2.f17117b;
                    RangedUri f = chunkExtractor.mo27855c() == null ? representation.m27650f() : null;
                    RangedUri e = representationHolder2.f17118c == null ? representation.mo27647e() : null;
                    if (!(f == null && e == null)) {
                        chunkHolder.f16957a = m27776a(representationHolder2, defaultDashChunkSource.f17103d, defaultDashChunkSource.f17108i.mo26533h(), defaultDashChunkSource.f17108i.mo26515i(), defaultDashChunkSource.f17108i.mo26516b(), f, e);
                        return;
                    }
                }
                long j6 = representationHolder2.f17119d;
                long j7 = -9223372036854775807L;
                int i3 = (j6 > (-9223372036854775807L) ? 1 : (j6 == (-9223372036854775807L) ? 0 : -1));
                boolean z = i3 != 0;
                if (representationHolder2.m27765b() == 0) {
                    chunkHolder.f16958b = z;
                    return;
                }
                long a6 = representationHolder2.m27770a(j5);
                long b2 = representationHolder2.m27764b(j5);
                boolean z2 = z;
                long a7 = m27778a(representationHolder2, mediaChunk, j2, a6, b2);
                if (a7 < a6) {
                    defaultDashChunkSource.f17111l = new BehindLiveWindowException();
                    return;
                }
                int i4 = (a7 > b2 ? 1 : (a7 == b2 ? 0 : -1));
                if (i4 > 0 || (defaultDashChunkSource.f17112m && i4 >= 0)) {
                    chunkHolder.f16958b = z2;
                } else if (!z2 || representationHolder2.m27761e(a7) < j6) {
                    int min = (int) Math.min(defaultDashChunkSource.f17105f, (b2 - a7) + 1);
                    if (i3 != 0) {
                        while (min > 1 && representationHolder2.m27761e((min + a7) - 1) >= j6) {
                            min--;
                        }
                    }
                    int i5 = min;
                    if (list.isEmpty()) {
                        j7 = j2;
                    }
                    chunkHolder.f16957a = m27777a(representationHolder2, defaultDashChunkSource.f17103d, defaultDashChunkSource.f17102c, defaultDashChunkSource.f17108i.mo26533h(), defaultDashChunkSource.f17108i.mo26515i(), defaultDashChunkSource.f17108i.mo26516b(), a7, i5, j7, a3);
                } else {
                    chunkHolder.f16958b = true;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public void mo27042a(Chunk chunk) {
        ChunkIndex b;
        if (chunk instanceof InitializationChunk) {
            int a = this.f17108i.mo26511a(((InitializationChunk) chunk).f16951d);
            RepresentationHolder representationHolder = this.f17107h[a];
            if (representationHolder.f17118c == null && (b = representationHolder.f17116a.mo27857b()) != null) {
                this.f17107h[a] = representationHolder.m27767a(new DashWrappingSegmentIndex(b, representationHolder.f17117b.f17203d));
            }
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = this.f17106g;
        if (playerTrackEmsgHandler != null) {
            playerTrackEmsgHandler.m27733a(chunk);
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public boolean mo27041a(Chunk chunk, boolean z, Exception exc, long j) {
        if (!z) {
            return false;
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = this.f17106g;
        if (playerTrackEmsgHandler != null && playerTrackEmsgHandler.m27731b(chunk)) {
            return true;
        }
        if (!this.f17109j.f17156d && (chunk instanceof MediaChunk) && (exc instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) exc).f19217c == 404) {
            RepresentationHolder representationHolder = this.f17107h[this.f17108i.mo26511a(chunk.f16951d)];
            long b = representationHolder.m27765b();
            if (!(b == -1 || b == 0)) {
                if (((MediaChunk) chunk).mo27864g() > (representationHolder.m27771a() + b) - 1) {
                    this.f17112m = true;
                    return true;
                }
            }
        }
        if (j == -9223372036854775807L) {
            return false;
        }
        ExoTrackSelection exoTrackSelection = this.f17108i;
        return exoTrackSelection.mo26541a(exoTrackSelection.mo26511a(chunk.f16951d), j);
    }

    /* renamed from: a */
    public final long m27778a(RepresentationHolder representationHolder, @Nullable MediaChunk mediaChunk, long j, long j2, long j3) {
        if (mediaChunk != null) {
            return mediaChunk.mo27864g();
        }
        return Util.m25302b(representationHolder.m27762d(j), j2, j3);
    }

    /* renamed from: a */
    public final long m27779a(long j, long j2) {
        if (!this.f17109j.f17156d) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(m27780a(j), this.f17107h[0].m27763c(this.f17107h[0].m27764b(j))) - j2);
    }

    /* renamed from: a */
    public final long m27780a(long j) {
        DashManifest dashManifest = this.f17109j;
        long j2 = dashManifest.f17153a;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j - C2980C.m30775a(j2 + dashManifest.m27728a(this.f17110k).f17187b);
    }

    /* renamed from: a */
    public Chunk m27776a(RepresentationHolder representationHolder, DataSource dataSource, Format format, int i, Object obj, RangedUri rangedUri, RangedUri rangedUri2) {
        Representation representation = representationHolder.f17117b;
        if (rangedUri != null && (rangedUri2 = rangedUri.m27655a(rangedUri2, representation.f17202c)) == null) {
            rangedUri2 = rangedUri;
        }
        return new InitializationChunk(dataSource, DashUtil.m27783a(representation, rangedUri2, 0), format, i, obj, representationHolder.f17116a);
    }

    /* renamed from: a */
    public Chunk m27777a(RepresentationHolder representationHolder, DataSource dataSource, int i, Format format, int i2, Object obj, long j, int i3, long j2, long j3) {
        Representation representation = representationHolder.f17117b;
        long e = representationHolder.m27761e(j);
        RangedUri f = representationHolder.m27760f(j);
        String str = representation.f17202c;
        if (representationHolder.f17116a == null) {
            return new SingleSampleMediaChunk(dataSource, DashUtil.m27783a(representation, f, representationHolder.m27769a(j, j3) ? 0 : 8), format, i2, obj, e, representationHolder.m27763c(j), j, i, format);
        }
        int i4 = 1;
        RangedUri rangedUri = f;
        int i5 = 1;
        while (i4 < i3) {
            RangedUri a = rangedUri.m27655a(representationHolder.m27760f(i4 + j), str);
            if (a == null) {
                break;
            }
            i5++;
            i4++;
            rangedUri = a;
        }
        long j4 = (i5 + j) - 1;
        long c = representationHolder.m27763c(j4);
        long j5 = representationHolder.f17119d;
        return new ContainerMediaChunk(dataSource, DashUtil.m27783a(representation, rangedUri, representationHolder.m27769a(j4, j3) ? 0 : 8), format, i2, obj, e, c, j2, (j5 == -9223372036854775807L || j5 > c) ? -9223372036854775807L : j5, j, i5, -representation.f17203d, representationHolder.f17116a);
    }
}
