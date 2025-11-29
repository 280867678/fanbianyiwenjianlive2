package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.rtsp.RtpDataChannel;
import com.google.android.exoplayer2.source.rtsp.RtpDataLoadable;
import com.google.android.exoplayer2.source.rtsp.RtspClient;
import com.google.android.exoplayer2.source.rtsp.RtspMediaPeriod;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.io.Closeable;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class RtspMediaPeriod implements MediaPeriod {

    /* renamed from: a */
    public final Allocator f17744a;

    /* renamed from: d */
    public final RtspClient f17747d;

    /* renamed from: g */
    public final Listener f17750g;

    /* renamed from: h */
    public final RtpDataChannel.Factory f17751h;

    /* renamed from: i */
    public MediaPeriod.Callback f17752i;

    /* renamed from: j */
    public ImmutableList<TrackGroup> f17753j;
    @Nullable

    /* renamed from: k */
    public IOException f17754k;
    @Nullable

    /* renamed from: l */
    public RtspMediaSource.RtspPlaybackException f17755l;

    /* renamed from: m */
    public long f17756m;

    /* renamed from: o */
    public boolean f17758o;

    /* renamed from: p */
    public boolean f17759p;

    /* renamed from: q */
    public boolean f17760q;

    /* renamed from: r */
    public boolean f17761r;

    /* renamed from: s */
    public int f17762s;

    /* renamed from: t */
    public boolean f17763t;

    /* renamed from: b */
    public final Handler f17745b = Util.m25365a();

    /* renamed from: c */
    public final InternalListener f17746c = new InternalListener();

    /* renamed from: e */
    public final List<RtspLoaderWrapper> f17748e = new ArrayList();

    /* renamed from: f */
    public final List<RtpLoadInfo> f17749f = new ArrayList();

    /* renamed from: n */
    public long f17757n = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo27173a(RtspSessionTiming rtspSessionTiming);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class RtpLoadInfo {

        /* renamed from: a */
        public final RtspMediaTrack f17764a;

        /* renamed from: b */
        public final RtpDataLoadable f17765b;
        @Nullable

        /* renamed from: c */
        public String f17766c;

        public RtpLoadInfo(RtspMediaTrack rtspMediaTrack, int i, RtpDataChannel.Factory factory) {
            this.f17764a = rtspMediaTrack;
            this.f17765b = new RtpDataLoadable(i, rtspMediaTrack, new RtpDataLoadable.EventListener() { // from class: c.b.a.a.j.e.e
                @Override // com.google.android.exoplayer2.source.rtsp.RtpDataLoadable.EventListener
                /* renamed from: a */
                public final void mo27321a(String str, RtpDataChannel rtpDataChannel) {
                    RtspMediaPeriod.RtpLoadInfo.this.m27170a(str, rtpDataChannel);
                }
            }, RtspMediaPeriod.this.f17746c, factory);
        }

        /* renamed from: b */
        public String m27169b() {
            Assertions.m25712b(this.f17766c);
            return this.f17766c;
        }

        /* renamed from: c */
        public boolean m27168c() {
            return this.f17766c != null;
        }

        /* renamed from: a */
        public /* synthetic */ void m27170a(String str, RtpDataChannel rtpDataChannel) {
            this.f17766c = str;
            RtspMessageChannel.InterleavedBinaryDataListener d = rtpDataChannel.mo27071d();
            if (d != null) {
                RtspMediaPeriod.this.f17747d.m27277a(rtpDataChannel.mo27072c(), d);
                RtspMediaPeriod.this.f17763t = true;
            }
            RtspMediaPeriod.this.m27200h();
        }

        /* renamed from: a */
        public Uri m27172a() {
            return this.f17765b.f17663b.f17785b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class RtspLoaderWrapper {

        /* renamed from: a */
        public final RtpLoadInfo f17767a;

        /* renamed from: b */
        public final Loader f17768b;

        /* renamed from: c */
        public final SampleQueue f17769c;

        /* renamed from: d */
        public boolean f17770d;

        /* renamed from: e */
        public boolean f17771e;

        public RtspLoaderWrapper(RtspMediaTrack rtspMediaTrack, int i, RtpDataChannel.Factory factory) {
            this.f17767a = new RtpLoadInfo(rtspMediaTrack, i, factory);
            StringBuilder sb = new StringBuilder(55);
            sb.append("ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper ");
            sb.append(i);
            this.f17768b = new Loader(sb.toString());
            this.f17769c = SampleQueue.m28041a(RtspMediaPeriod.this.f17744a);
            this.f17769c.m28042a(RtspMediaPeriod.this.f17746c);
        }

        /* renamed from: c */
        public boolean m27161c() {
            return this.f17769c.m28039a(this.f17770d);
        }

        /* renamed from: d */
        public void m27160d() {
            if (!this.f17771e) {
                this.f17768b.m25928f();
                this.f17769c.m28007r();
                this.f17771e = true;
            }
        }

        /* renamed from: e */
        public void m27159e() {
            this.f17768b.m25939a(this.f17767a.f17765b, RtspMediaPeriod.this.f17746c, 0);
        }

        /* renamed from: a */
        public int m27165a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            return this.f17769c.m28045a(formatHolder, decoderInputBuffer, i, this.f17770d);
        }

        /* renamed from: b */
        public long m27163b() {
            return this.f17769c.m28021g();
        }

        /* renamed from: a */
        public void m27167a() {
            if (!this.f17770d) {
                this.f17767a.f17765b.mo25425b();
                this.f17770d = true;
                RtspMediaPeriod.this.m27194k();
            }
        }

        /* renamed from: a */
        public void m27166a(long j) {
            if (!this.f17770d) {
                this.f17767a.f17765b.m27322c();
                this.f17769c.m28005t();
                this.f17769c.m28026d(j);
            }
        }
    }

    public RtspMediaPeriod(Allocator allocator, RtpDataChannel.Factory factory, Uri uri, Listener listener, String str) {
        this.f17744a = allocator;
        this.f17751h = factory;
        this.f17750g = listener;
        InternalListener internalListener = this.f17746c;
        this.f17747d = new RtspClient(internalListener, internalListener, str, uri);
    }

    /* renamed from: q */
    public static /* synthetic */ int m27187q(RtspMediaPeriod rtspMediaPeriod) {
        int i = rtspMediaPeriod.f17762s;
        rtspMediaPeriod.f17762s = i + 1;
        return i;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27032a(long j, SeekParameters seekParameters) {
        return j;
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

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return !this.f17758o;
    }

    /* loaded from: classes.dex */
    private final class SampleStreamImpl implements SampleStream {

        /* renamed from: a */
        public final int f17772a;

        public SampleStreamImpl(int i) {
            this.f17772a = i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public void mo27158a() throws RtspMediaSource.RtspPlaybackException {
            if (RtspMediaPeriod.this.f17755l != null) {
                throw RtspMediaPeriod.this.f17755l;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo27156b() {
            return RtspMediaPeriod.this.m27218a(this.f17772a);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: d */
        public int mo27155d(long j) {
            return 0;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            return RtspMediaPeriod.this.m27217a(this.f17772a, formatHolder, decoderInputBuffer, i);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        return isLoading();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        return mo27017g();
    }

    /* renamed from: d */
    public final boolean m27205d(long j) {
        for (int i = 0; i < this.f17748e.size(); i++) {
            if (!this.f17748e.get(i).f17769c.m28035b(j, false)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: e */
    public void mo27019e() throws IOException {
        IOException iOException = this.f17754k;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: f */
    public TrackGroupArray mo27018f() {
        Assertions.m25710b(this.f17760q);
        ImmutableList<TrackGroup> immutableList = this.f17753j;
        Assertions.m25717a(immutableList);
        return new TrackGroupArray((TrackGroup[]) immutableList.toArray(new TrackGroup[0]));
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        if (this.f17758o || this.f17748e.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (m27219a()) {
            return this.f17757n;
        }
        long j = Long.MAX_VALUE;
        boolean z = true;
        for (int i = 0; i < this.f17748e.size(); i++) {
            RtspLoaderWrapper rtspLoaderWrapper = this.f17748e.get(i);
            if (!rtspLoaderWrapper.f17770d) {
                j = Math.min(j, rtspLoaderWrapper.m27163b());
                z = false;
            }
        }
        return (z || j == Long.MIN_VALUE) ? this.f17756m : j;
    }

    /* renamed from: h */
    public final void m27200h() {
        boolean z = true;
        for (int i = 0; i < this.f17749f.size(); i++) {
            z &= this.f17749f.get(i).m27168c();
        }
        if (z && this.f17761r) {
            this.f17747d.m27256c(this.f17749f);
        }
    }

    /* renamed from: i */
    public void m27198i() {
        for (int i = 0; i < this.f17748e.size(); i++) {
            this.f17748e.get(i).m27160d();
        }
        Util.m25338a((Closeable) this.f17747d);
        this.f17759p = true;
    }

    /* renamed from: j */
    public final void m27196j() {
        this.f17747d.m27264b();
        RtpDataChannel.Factory a = this.f17751h.mo27070a();
        if (a == null) {
            this.f17755l = new RtspMediaSource.RtspPlaybackException("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList = new ArrayList(this.f17748e.size());
        ArrayList arrayList2 = new ArrayList(this.f17749f.size());
        for (int i = 0; i < this.f17748e.size(); i++) {
            RtspLoaderWrapper rtspLoaderWrapper = this.f17748e.get(i);
            if (!rtspLoaderWrapper.f17770d) {
                RtspLoaderWrapper rtspLoaderWrapper2 = new RtspLoaderWrapper(rtspLoaderWrapper.f17767a.f17764a, i, a);
                arrayList.add(rtspLoaderWrapper2);
                rtspLoaderWrapper2.m27159e();
                if (this.f17749f.contains(rtspLoaderWrapper.f17767a)) {
                    arrayList2.add(rtspLoaderWrapper2.f17767a);
                }
            } else {
                arrayList.add(rtspLoaderWrapper);
            }
        }
        ImmutableList a2 = ImmutableList.m18421a((Collection) this.f17748e);
        this.f17748e.clear();
        this.f17748e.addAll(arrayList);
        this.f17749f.clear();
        this.f17749f.addAll(arrayList2);
        for (int i2 = 0; i2 < a2.size(); i2++) {
            ((RtspLoaderWrapper) a2.get(i2)).m27167a();
        }
    }

    /* renamed from: k */
    public final void m27194k() {
        this.f17758o = true;
        for (int i = 0; i < this.f17748e.size(); i++) {
            this.f17758o &= this.f17748e.get(i).f17770d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class InternalListener implements ExtractorOutput, Loader.Callback<RtpDataLoadable>, SampleQueue.UpstreamFormatChangedListener, RtspClient.SessionInfoListener, RtspClient.PlaybackEventListener {
        public InternalListener() {
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* renamed from: a */
        public void mo27186a() {
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* renamed from: a */
        public void mo27182a(SeekMap seekMap) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25427a(RtpDataLoadable rtpDataLoadable, long j, long j2, boolean z) {
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.PlaybackEventListener
        /* renamed from: b */
        public void mo27174b() {
            RtspMediaPeriod.this.f17747d.m27263b(0L);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* renamed from: a */
        public TrackOutput mo27185a(int i, int i2) {
            RtspLoaderWrapper rtspLoaderWrapper = (RtspLoaderWrapper) RtspMediaPeriod.this.f17748e.get(i);
            Assertions.m25717a(rtspLoaderWrapper);
            return rtspLoaderWrapper.f17769c;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25429a(RtpDataLoadable rtpDataLoadable, long j, long j2) {
            if (RtspMediaPeriod.this.mo27017g() != 0) {
                for (int i = 0; i < RtspMediaPeriod.this.f17748e.size(); i++) {
                    RtspLoaderWrapper rtspLoaderWrapper = (RtspLoaderWrapper) RtspMediaPeriod.this.f17748e.get(i);
                    if (rtspLoaderWrapper.f17767a.f17765b == rtpDataLoadable) {
                        rtspLoaderWrapper.m27167a();
                        return;
                    }
                }
            } else if (!RtspMediaPeriod.this.f17763t) {
                RtspMediaPeriod.this.m27196j();
                RtspMediaPeriod.this.f17763t = true;
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Loader.LoadErrorAction mo25428a(RtpDataLoadable rtpDataLoadable, long j, long j2, IOException iOException, int i) {
            if (!RtspMediaPeriod.this.f17760q) {
                RtspMediaPeriod.this.f17754k = iOException;
            } else if (!(iOException.getCause() instanceof BindException)) {
                RtspMediaPeriod.this.f17755l = new RtspMediaSource.RtspPlaybackException(rtpDataLoadable.f17663b.f17785b.toString(), iOException);
            } else if (RtspMediaPeriod.m27187q(RtspMediaPeriod.this) < 3) {
                return Loader.f19229a;
            }
            return Loader.f19231c;
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
        /* renamed from: a */
        public void mo27183a(Format format) {
            Handler handler = RtspMediaPeriod.this.f17745b;
            final RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
            handler.post(new Runnable() { // from class: c.b.a.a.j.e.d
                @Override // java.lang.Runnable
                public final void run() {
                    RtspMediaPeriod.this.m27208b();
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.PlaybackEventListener
        /* renamed from: a */
        public void mo27184a(long j, ImmutableList<RtspTrackTiming> immutableList) {
            ArrayList arrayList = new ArrayList(immutableList.size());
            for (int i = 0; i < immutableList.size(); i++) {
                arrayList.add(immutableList.get(i).f17835c);
            }
            for (int i2 = 0; i2 < RtspMediaPeriod.this.f17749f.size(); i2++) {
                RtpLoadInfo rtpLoadInfo = (RtpLoadInfo) RtspMediaPeriod.this.f17749f.get(i2);
                if (!arrayList.contains(rtpLoadInfo.m27172a())) {
                    RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
                    String valueOf = String.valueOf(rtpLoadInfo.m27172a());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40);
                    sb.append("Server did not provide timing for track ");
                    sb.append(valueOf);
                    rtspMediaPeriod.f17755l = new RtspMediaSource.RtspPlaybackException(sb.toString());
                    return;
                }
            }
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                RtspTrackTiming rtspTrackTiming = immutableList.get(i3);
                RtpDataLoadable a = RtspMediaPeriod.this.m27216a(rtspTrackTiming.f17835c);
                if (a != null) {
                    a.m27325a(rtspTrackTiming.f17833a);
                    a.m27326a(rtspTrackTiming.f17834b);
                    if (RtspMediaPeriod.this.m27219a()) {
                        a.m27324a(j, rtspTrackTiming.f17833a);
                    }
                }
            }
            if (RtspMediaPeriod.this.m27219a()) {
                RtspMediaPeriod.this.f17757n = -9223372036854775807L;
            }
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.PlaybackEventListener
        /* renamed from: a */
        public void mo27177a(RtspMediaSource.RtspPlaybackException rtspPlaybackException) {
            RtspMediaPeriod.this.f17755l = rtspPlaybackException;
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.SessionInfoListener
        /* renamed from: a */
        public void mo27176a(RtspSessionTiming rtspSessionTiming, ImmutableList<RtspMediaTrack> immutableList) {
            for (int i = 0; i < immutableList.size(); i++) {
                RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
                RtspLoaderWrapper rtspLoaderWrapper = new RtspLoaderWrapper(immutableList.get(i), i, rtspMediaPeriod.f17751h);
                rtspLoaderWrapper.m27159e();
                RtspMediaPeriod.this.f17748e.add(rtspLoaderWrapper);
            }
            RtspMediaPeriod.this.f17750g.mo27173a(rtspSessionTiming);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.RtspClient.SessionInfoListener
        /* renamed from: a */
        public void mo27175a(String str, @Nullable Throwable th) {
            RtspMediaPeriod.this.f17754k = th == null ? new IOException(str) : new IOException(str, th);
        }
    }

    /* renamed from: b */
    public final void m27208b() {
        if (!(this.f17759p || this.f17760q)) {
            for (int i = 0; i < this.f17748e.size(); i++) {
                if (this.f17748e.get(i).f17769c.m28015j() == null) {
                    return;
                }
            }
            this.f17760q = true;
            this.f17753j = m27209a(ImmutableList.m18421a((Collection) this.f17748e));
            MediaPeriod.Callback callback = this.f17752i;
            Assertions.m25717a(callback);
            callback.mo28136a((MediaPeriod) this);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27030a(MediaPeriod.Callback callback, long j) {
        this.f17752i = callback;
        try {
            this.f17747d.m27258c();
        } catch (IOException e) {
            this.f17754k = e;
            Util.m25338a((Closeable) this.f17747d);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if (sampleStreamArr[i] != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                sampleStreamArr[i] = null;
            }
        }
        this.f17749f.clear();
        for (int i2 = 0; i2 < exoTrackSelectionArr.length; i2++) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i2];
            if (exoTrackSelection != null) {
                TrackGroup e = exoTrackSelection.mo26508e();
                ImmutableList<TrackGroup> immutableList = this.f17753j;
                Assertions.m25717a(immutableList);
                int indexOf = immutableList.indexOf(e);
                List<RtpLoadInfo> list = this.f17749f;
                RtspLoaderWrapper rtspLoaderWrapper = this.f17748e.get(indexOf);
                Assertions.m25717a(rtspLoaderWrapper);
                list.add(rtspLoaderWrapper.f17767a);
                if (this.f17753j.contains(e) && sampleStreamArr[i2] == null) {
                    sampleStreamArr[i2] = new SampleStreamImpl(indexOf);
                    zArr2[i2] = true;
                }
            }
        }
        for (int i3 = 0; i3 < this.f17748e.size(); i3++) {
            RtspLoaderWrapper rtspLoaderWrapper2 = this.f17748e.get(i3);
            if (!this.f17749f.contains(rtspLoaderWrapper2.f17767a)) {
                rtspLoaderWrapper2.m27167a();
            }
        }
        this.f17761r = true;
        m27200h();
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27031a(long j, boolean z) {
        if (!m27219a()) {
            for (int i = 0; i < this.f17748e.size(); i++) {
                RtspLoaderWrapper rtspLoaderWrapper = this.f17748e.get(i);
                if (!rtspLoaderWrapper.f17770d) {
                    rtspLoaderWrapper.f17769c.m28034b(j, z, true);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27033a(long j) {
        if (m27219a()) {
            return this.f17757n;
        }
        if (m27205d(j)) {
            return j;
        }
        this.f17756m = j;
        this.f17757n = j;
        this.f17747d.m27276a(j);
        for (int i = 0; i < this.f17748e.size(); i++) {
            this.f17748e.get(i).m27166a(j);
        }
        return j;
    }

    /* renamed from: a */
    public boolean m27218a(int i) {
        return this.f17748e.get(i).m27161c();
    }

    /* renamed from: a */
    public int m27217a(int i, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i2) {
        return this.f17748e.get(i).m27165a(formatHolder, decoderInputBuffer, i2);
    }

    @Nullable
    /* renamed from: a */
    public final RtpDataLoadable m27216a(Uri uri) {
        for (int i = 0; i < this.f17748e.size(); i++) {
            if (!this.f17748e.get(i).f17770d) {
                RtpLoadInfo rtpLoadInfo = this.f17748e.get(i).f17767a;
                if (rtpLoadInfo.m27172a().equals(uri)) {
                    return rtpLoadInfo.f17765b;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m27219a() {
        return this.f17757n != -9223372036854775807L;
    }

    /* renamed from: a */
    public static ImmutableList<TrackGroup> m27209a(ImmutableList<RtspLoaderWrapper> immutableList) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i = 0; i < immutableList.size(); i++) {
            Format j = immutableList.get(i).f17769c.m28015j();
            Assertions.m25717a(j);
            builder.mo18319a((ImmutableList.Builder) new TrackGroup(j));
        }
        return builder.m18411a();
    }
}
