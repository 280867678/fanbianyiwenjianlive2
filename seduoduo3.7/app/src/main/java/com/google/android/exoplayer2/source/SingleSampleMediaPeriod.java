package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class SingleSampleMediaPeriod implements MediaPeriod, Loader.Callback<SourceLoadable> {

    /* renamed from: a */
    public final DataSpec f16840a;

    /* renamed from: b */
    public final DataSource.Factory f16841b;
    @Nullable

    /* renamed from: c */
    public final TransferListener f16842c;

    /* renamed from: d */
    public final LoadErrorHandlingPolicy f16843d;

    /* renamed from: e */
    public final MediaSourceEventListener.EventDispatcher f16844e;

    /* renamed from: f */
    public final TrackGroupArray f16845f;

    /* renamed from: h */
    public final long f16847h;

    /* renamed from: j */
    public final Format f16849j;

    /* renamed from: k */
    public final boolean f16850k;

    /* renamed from: l */
    public boolean f16851l;

    /* renamed from: m */
    public byte[] f16852m;

    /* renamed from: n */
    public int f16853n;

    /* renamed from: g */
    public final ArrayList<SampleStreamImpl> f16846g = new ArrayList<>();

    /* renamed from: i */
    public final Loader f16848i = new Loader("SingleSampleMediaPeriod");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class SourceLoadable implements Loader.Loadable {

        /* renamed from: a */
        public final long f16856a = LoadEventInfo.m28208a();

        /* renamed from: b */
        public final DataSpec f16857b;

        /* renamed from: c */
        public final StatsDataSource f16858c;
        @Nullable

        /* renamed from: d */
        public byte[] f16859d;

        public SourceLoadable(DataSpec dataSpec, DataSource dataSource) {
            this.f16857b = dataSpec;
            this.f16858c = new StatsDataSource(dataSource);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        /* renamed from: b */
        public void mo25425b() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        /* renamed from: a */
        public void mo25426a() throws IOException {
            this.f16858c.m25906h();
            try {
                this.f16858c.mo12514a(this.f16857b);
                int i = 0;
                while (i != -1) {
                    int e = (int) this.f16858c.m25909e();
                    if (this.f16859d == null) {
                        this.f16859d = new byte[1024];
                    } else if (e == this.f16859d.length) {
                        this.f16859d = Arrays.copyOf(this.f16859d, this.f16859d.length * 2);
                    }
                    i = this.f16858c.read(this.f16859d, e, this.f16859d.length - e);
                }
            } finally {
                Util.m25341a((DataSource) this.f16858c);
            }
        }
    }

    public SingleSampleMediaPeriod(DataSpec dataSpec, DataSource.Factory factory, @Nullable TransferListener transferListener, Format format, long j, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher, boolean z) {
        this.f16840a = dataSpec;
        this.f16841b = factory;
        this.f16842c = transferListener;
        this.f16849j = format;
        this.f16847h = j;
        this.f16843d = loadErrorHandlingPolicy;
        this.f16844e = eventDispatcher;
        this.f16850k = z;
        this.f16845f = new TrackGroupArray(new TrackGroup(format));
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27032a(long j, SeekParameters seekParameters) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27031a(long j, boolean z) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        if (this.f16851l || this.f16848i.m25929e() || this.f16848i.m25930d()) {
            return false;
        }
        DataSource createDataSource = this.f16841b.createDataSource();
        TransferListener transferListener = this.f16842c;
        if (transferListener != null) {
            createDataSource.mo25724a(transferListener);
        }
        SourceLoadable sourceLoadable = new SourceLoadable(this.f16840a, createDataSource);
        this.f16844e.m28141c(new LoadEventInfo(sourceLoadable.f16856a, this.f16840a, this.f16848i.m25939a(sourceLoadable, this, this.f16843d.mo25944a(1))), 1, -1, this.f16849j, 0, null, 0L, this.f16847h);
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        return (this.f16851l || this.f16848i.m25929e()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: d */
    public long mo27020d() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: e */
    public void mo27019e() {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: f */
    public TrackGroupArray mo27018f() {
        return this.f16845f;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        return this.f16851l ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f16848i.m25929e();
    }

    /* loaded from: classes.dex */
    private final class SampleStreamImpl implements SampleStream {

        /* renamed from: a */
        public int f16854a;

        /* renamed from: b */
        public boolean f16855b;

        public SampleStreamImpl() {
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public void mo27158a() throws IOException {
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            if (!singleSampleMediaPeriod.f16850k) {
                singleSampleMediaPeriod.f16848i.mo25917a();
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo27156b() {
            return SingleSampleMediaPeriod.this.f16851l;
        }

        /* renamed from: c */
        public final void m27981c() {
            if (!this.f16855b) {
                SingleSampleMediaPeriod.this.f16844e.m28163a(MimeTypes.m25571g(SingleSampleMediaPeriod.this.f16849j.f13932l), SingleSampleMediaPeriod.this.f16849j, 0, (Object) null, 0L);
                this.f16855b = true;
            }
        }

        /* renamed from: d */
        public void m27980d() {
            if (this.f16854a == 2) {
                this.f16854a = 1;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            m27981c();
            int i2 = this.f16854a;
            if (i2 == 2) {
                decoderInputBuffer.m29599b(4);
                return -4;
            } else if ((i & 2) != 0 || i2 == 0) {
                formatHolder.f13978b = SingleSampleMediaPeriod.this.f16849j;
                this.f16854a = 1;
                return -5;
            } else {
                SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
                if (!singleSampleMediaPeriod.f16851l) {
                    return -3;
                }
                if (singleSampleMediaPeriod.f16852m == null) {
                    decoderInputBuffer.m29599b(4);
                    this.f16854a = 2;
                    return -4;
                }
                decoderInputBuffer.m29599b(1);
                decoderInputBuffer.f14853e = 0L;
                if ((i & 4) == 0) {
                    decoderInputBuffer.m29582g(SingleSampleMediaPeriod.this.f16853n);
                    ByteBuffer byteBuffer = decoderInputBuffer.f14851c;
                    SingleSampleMediaPeriod singleSampleMediaPeriod2 = SingleSampleMediaPeriod.this;
                    byteBuffer.put(singleSampleMediaPeriod2.f16852m, 0, singleSampleMediaPeriod2.f16853n);
                }
                if ((i & 1) == 0) {
                    this.f16854a = 2;
                }
                return -4;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: d */
        public int mo27155d(long j) {
            m27981c();
            if (j <= 0 || this.f16854a == 2) {
                return 0;
            }
            this.f16854a = 2;
            return 1;
        }
    }

    /* renamed from: a */
    public void m27986a() {
        this.f16848i.m25928f();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27030a(MediaPeriod.Callback callback, long j) {
        callback.mo28136a((MediaPeriod) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if (sampleStreamArr[i] != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                this.f16846g.remove(sampleStreamArr[i]);
                sampleStreamArr[i] = null;
            }
            if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                SampleStreamImpl sampleStreamImpl = new SampleStreamImpl();
                this.f16846g.add(sampleStreamImpl);
                sampleStreamArr[i] = sampleStreamImpl;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27033a(long j) {
        for (int i = 0; i < this.f16846g.size(); i++) {
            this.f16846g.get(i).m27980d();
        }
        return j;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25429a(SourceLoadable sourceLoadable, long j, long j2) {
        this.f16853n = (int) sourceLoadable.f16858c.m25909e();
        byte[] bArr = sourceLoadable.f16859d;
        Assertions.m25717a(bArr);
        this.f16852m = bArr;
        this.f16851l = true;
        StatsDataSource statsDataSource = sourceLoadable.f16858c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f16856a, sourceLoadable.f16857b, statsDataSource.m25908f(), statsDataSource.m25907g(), j, j2, this.f16853n);
        this.f16843d.mo25943a(sourceLoadable.f16856a);
        this.f16844e.m28146b(loadEventInfo, 1, -1, this.f16849j, 0, null, 0L, this.f16847h);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25427a(SourceLoadable sourceLoadable, long j, long j2, boolean z) {
        StatsDataSource statsDataSource = sourceLoadable.f16858c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f16856a, sourceLoadable.f16857b, statsDataSource.m25908f(), statsDataSource.m25907g(), j, j2, statsDataSource.m25909e());
        this.f16843d.mo25943a(sourceLoadable.f16856a);
        this.f16844e.m28158a(loadEventInfo, 1, -1, null, 0, null, 0L, this.f16847h);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.LoadErrorAction mo25428a(SourceLoadable sourceLoadable, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorAction;
        StatsDataSource statsDataSource = sourceLoadable.f16858c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(sourceLoadable.f16856a, sourceLoadable.f16857b, statsDataSource.m25908f(), statsDataSource.m25907g(), j, j2, statsDataSource.m25909e());
        long a = this.f16843d.mo25942a(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, this.f16849j, 0, null, 0L, C2980C.m30773b(this.f16847h)), iOException, i));
        int i2 = (a > (-9223372036854775807L) ? 1 : (a == (-9223372036854775807L) ? 0 : -1));
        boolean z = i2 == 0 || i >= this.f16843d.mo25944a(1);
        if (this.f16850k && z) {
            Log.m25595b("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f16851l = true;
            loadErrorAction = Loader.f19231c;
        } else if (i2 != 0) {
            loadErrorAction = Loader.m25934a(false, a);
        } else {
            loadErrorAction = Loader.f19232d;
        }
        Loader.LoadErrorAction loadErrorAction2 = loadErrorAction;
        boolean z2 = !loadErrorAction2.m25927a();
        this.f16844e.m28157a(loadEventInfo, 1, -1, this.f16849j, 0, null, 0L, this.f16847h, iOException, z2);
        if (z2) {
            this.f16843d.mo25943a(sourceLoadable.f16856a);
        }
        return loadErrorAction2;
    }
}
