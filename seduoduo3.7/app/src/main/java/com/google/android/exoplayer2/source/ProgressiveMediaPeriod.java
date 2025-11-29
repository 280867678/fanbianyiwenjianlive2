package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.IcyDataSource;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.ProgressiveMediaPeriod;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ProgressiveMediaPeriod implements MediaPeriod, ExtractorOutput, Loader.Callback<ExtractingLoadable>, Loader.ReleaseCallback, SampleQueue.UpstreamFormatChangedListener {

    /* renamed from: a */
    public static final Map<String, String> f16679a = m28097k();

    /* renamed from: b */
    public static final Format f16680b = new Format.Builder().m30513c("icy").m30504f("application/x-icy").m30531a();

    /* renamed from: A */
    public SeekMap f16681A;

    /* renamed from: C */
    public boolean f16683C;

    /* renamed from: E */
    public boolean f16685E;

    /* renamed from: F */
    public boolean f16686F;

    /* renamed from: G */
    public int f16687G;

    /* renamed from: I */
    public long f16689I;

    /* renamed from: K */
    public boolean f16691K;

    /* renamed from: L */
    public int f16692L;

    /* renamed from: M */
    public boolean f16693M;

    /* renamed from: N */
    public boolean f16694N;

    /* renamed from: c */
    public final Uri f16695c;

    /* renamed from: d */
    public final DataSource f16696d;

    /* renamed from: e */
    public final DrmSessionManager f16697e;

    /* renamed from: f */
    public final LoadErrorHandlingPolicy f16698f;

    /* renamed from: g */
    public final MediaSourceEventListener.EventDispatcher f16699g;

    /* renamed from: h */
    public final DrmSessionEventListener.EventDispatcher f16700h;

    /* renamed from: i */
    public final Listener f16701i;

    /* renamed from: j */
    public final Allocator f16702j;
    @Nullable

    /* renamed from: k */
    public final String f16703k;

    /* renamed from: l */
    public final long f16704l;

    /* renamed from: n */
    public final ProgressiveMediaExtractor f16706n;
    @Nullable

    /* renamed from: s */
    public MediaPeriod.Callback f16711s;
    @Nullable

    /* renamed from: t */
    public IcyHeaders f16712t;

    /* renamed from: w */
    public boolean f16715w;

    /* renamed from: x */
    public boolean f16716x;

    /* renamed from: y */
    public boolean f16717y;

    /* renamed from: z */
    public TrackState f16718z;

    /* renamed from: m */
    public final Loader f16705m = new Loader("ProgressiveMediaPeriod");

    /* renamed from: o */
    public final ConditionVariable f16707o = new ConditionVariable();

    /* renamed from: p */
    public final Runnable f16708p = new Runnable() { // from class: c.b.a.a.j.b
        @Override // java.lang.Runnable
        public final void run() {
            ProgressiveMediaPeriod.this.m28091q();
        }
    };

    /* renamed from: q */
    public final Runnable f16709q = new Runnable() { // from class: c.b.a.a.j.j
        @Override // java.lang.Runnable
        public final void run() {
            ProgressiveMediaPeriod.this.m28092p();
        }
    };

    /* renamed from: r */
    public final Handler f16710r = Util.m25365a();

    /* renamed from: v */
    public TrackId[] f16714v = new TrackId[0];

    /* renamed from: u */
    public SampleQueue[] f16713u = new SampleQueue[0];

    /* renamed from: J */
    public long f16690J = -9223372036854775807L;

    /* renamed from: H */
    public long f16688H = -1;

    /* renamed from: B */
    public long f16682B = -9223372036854775807L;

    /* renamed from: D */
    public int f16684D = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class ExtractingLoadable implements Loader.Loadable, IcyDataSource.Listener {

        /* renamed from: b */
        public final Uri f16720b;

        /* renamed from: c */
        public final StatsDataSource f16721c;

        /* renamed from: d */
        public final ProgressiveMediaExtractor f16722d;

        /* renamed from: e */
        public final ExtractorOutput f16723e;

        /* renamed from: f */
        public final ConditionVariable f16724f;

        /* renamed from: h */
        public volatile boolean f16726h;

        /* renamed from: j */
        public long f16728j;
        @Nullable

        /* renamed from: m */
        public TrackOutput f16731m;

        /* renamed from: n */
        public boolean f16732n;

        /* renamed from: g */
        public final PositionHolder f16725g = new PositionHolder();

        /* renamed from: i */
        public boolean f16727i = true;

        /* renamed from: l */
        public long f16730l = -1;

        /* renamed from: a */
        public final long f16719a = LoadEventInfo.m28208a();

        /* renamed from: k */
        public DataSpec f16729k = m28086a(0);

        public ExtractingLoadable(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, ExtractorOutput extractorOutput, ConditionVariable conditionVariable) {
            this.f16720b = uri;
            this.f16721c = new StatsDataSource(dataSource);
            this.f16722d = progressiveMediaExtractor;
            this.f16723e = extractorOutput;
            this.f16724f = conditionVariable;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        /* renamed from: b */
        public void mo25425b() {
            this.f16726h = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
        /* renamed from: a */
        public void mo25426a() throws IOException {
            int i = 0;
            while (i == 0 && !this.f16726h) {
                try {
                    long j = this.f16725g.f15088a;
                    this.f16729k = m28086a(j);
                    this.f16730l = this.f16721c.mo12514a(this.f16729k);
                    if (this.f16730l != -1) {
                        this.f16730l += j;
                    }
                    ProgressiveMediaPeriod.this.f16712t = IcyHeaders.m28487a(this.f16721c.mo12515a());
                    DataReader dataReader = this.f16721c;
                    if (!(ProgressiveMediaPeriod.this.f16712t == null || ProgressiveMediaPeriod.this.f16712t.f16240f == -1)) {
                        dataReader = new IcyDataSource(this.f16721c, ProgressiveMediaPeriod.this.f16712t.f16240f, this);
                        this.f16731m = ProgressiveMediaPeriod.this.m28094n();
                        this.f16731m.mo27492a(ProgressiveMediaPeriod.f16680b);
                    }
                    long j2 = j;
                    this.f16722d.mo28125a(dataReader, this.f16720b, this.f16721c.mo12515a(), j, this.f16730l, this.f16723e);
                    if (ProgressiveMediaPeriod.this.f16712t != null) {
                        this.f16722d.mo28128a();
                    }
                    if (this.f16727i) {
                        this.f16722d.mo28127a(j2, this.f16728j);
                        this.f16727i = false;
                    }
                    while (i == 0 && !this.f16726h) {
                        try {
                            this.f16724f.m25690a();
                            i = this.f16722d.mo28126a(this.f16725g);
                            long b = this.f16722d.mo28124b();
                            if (b > ProgressiveMediaPeriod.this.f16704l + j2) {
                                this.f16724f.m25687c();
                                ProgressiveMediaPeriod.this.f16710r.post(ProgressiveMediaPeriod.this.f16709q);
                                j2 = b;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (i == 1) {
                        i = 0;
                    } else if (this.f16722d.mo28124b() != -1) {
                        this.f16725g.f15088a = this.f16722d.mo28124b();
                    }
                    Util.m25341a((DataSource) this.f16721c);
                } catch (Throwable th) {
                    if (!(i == 1 || this.f16722d.mo28124b() == -1)) {
                        this.f16725g.f15088a = this.f16722d.mo28124b();
                    }
                    Util.m25341a((DataSource) this.f16721c);
                    throw th;
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.IcyDataSource.Listener
        /* renamed from: a */
        public void mo28082a(ParsableByteArray parsableByteArray) {
            long max = !this.f16732n ? this.f16728j : Math.max(ProgressiveMediaPeriod.this.m28095m(), this.f16728j);
            int a = parsableByteArray.m25516a();
            TrackOutput trackOutput = this.f16731m;
            Assertions.m25717a(trackOutput);
            TrackOutput trackOutput2 = trackOutput;
            trackOutput2.mo27488a(parsableByteArray, a);
            trackOutput2.mo27486a(max, 1, a, 0, null);
            this.f16732n = true;
        }

        /* renamed from: a */
        public final DataSpec m28086a(long j) {
            return new DataSpec.Builder().m26005a(this.f16720b).m26000b(j).m26004a(ProgressiveMediaPeriod.this.f16703k).m26007a(6).m26003a(ProgressiveMediaPeriod.f16679a).m26008a();
        }

        /* renamed from: a */
        public final void m28085a(long j, long j2) {
            this.f16725g.f15088a = j;
            this.f16728j = j2;
            this.f16727i = true;
            this.f16732n = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo28076a(long j, boolean z, boolean z2);
    }

    /* loaded from: classes.dex */
    private final class SampleStreamImpl implements SampleStream {

        /* renamed from: a */
        public final int f16733a;

        public SampleStreamImpl(int i) {
            this.f16733a = i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo27156b() {
            return ProgressiveMediaPeriod.this.m28122a(this.f16733a);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: d */
        public int mo27155d(long j) {
            return ProgressiveMediaPeriod.this.m28121a(this.f16733a, j);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public void mo27158a() throws IOException {
            ProgressiveMediaPeriod.this.m28103d(this.f16733a);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            return ProgressiveMediaPeriod.this.m28120a(this.f16733a, formatHolder, decoderInputBuffer, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TrackId {

        /* renamed from: a */
        public final int f16734a;

        /* renamed from: b */
        public final boolean f16735b;

        public TrackId(int i, boolean z) {
            this.f16734a = i;
            this.f16735b = z;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || TrackId.class != obj.getClass()) {
                return false;
            }
            TrackId trackId = (TrackId) obj;
            return this.f16734a == trackId.f16734a && this.f16735b == trackId.f16735b;
        }

        public int hashCode() {
            return (this.f16734a * 31) + (this.f16735b ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TrackState {

        /* renamed from: a */
        public final TrackGroupArray f16736a;

        /* renamed from: b */
        public final boolean[] f16737b;

        /* renamed from: c */
        public final boolean[] f16738c;

        /* renamed from: d */
        public final boolean[] f16739d;

        public TrackState(TrackGroupArray trackGroupArray, boolean[] zArr) {
            this.f16736a = trackGroupArray;
            this.f16737b = zArr;
            int i = trackGroupArray.f16881b;
            this.f16738c = new boolean[i];
            this.f16739d = new boolean[i];
        }
    }

    public ProgressiveMediaPeriod(Uri uri, DataSource dataSource, ProgressiveMediaExtractor progressiveMediaExtractor, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, Listener listener, Allocator allocator, @Nullable String str, int i) {
        this.f16695c = uri;
        this.f16696d = dataSource;
        this.f16697e = drmSessionManager;
        this.f16700h = eventDispatcher;
        this.f16698f = loadErrorHandlingPolicy;
        this.f16699g = eventDispatcher2;
        this.f16701i = listener;
        this.f16702j = allocator;
        this.f16703k = str;
        this.f16704l = i;
        this.f16706n = progressiveMediaExtractor;
    }

    /* renamed from: k */
    public static Map<String, String> m28097k() {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        long j;
        m28098j();
        boolean[] zArr = this.f16718z.f16737b;
        if (this.f16693M) {
            return Long.MIN_VALUE;
        }
        if (m28093o()) {
            return this.f16690J;
        }
        if (this.f16717y) {
            int length = this.f16713u.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (zArr[i] && !this.f16713u[i].m28011n()) {
                    j = Math.min(j, this.f16713u[i].m28021g());
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = m28095m();
        }
        return j == Long.MIN_VALUE ? this.f16689I : j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    /* renamed from: h */
    public void mo25918h() {
        for (SampleQueue sampleQueue : this.f16713u) {
            sampleQueue.m28007r();
        }
        this.f16706n.release();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f16705m.m25929e() && this.f16707o.m25686d();
    }

    /* renamed from: j */
    public final void m28098j() {
        Assertions.m25710b(this.f16716x);
        Assertions.m25717a(this.f16718z);
        Assertions.m25717a(this.f16681A);
    }

    /* renamed from: l */
    public final int m28096l() {
        int i = 0;
        for (SampleQueue sampleQueue : this.f16713u) {
            i += sampleQueue.m28014k();
        }
        return i;
    }

    /* renamed from: m */
    public final long m28095m() {
        long j = Long.MIN_VALUE;
        for (SampleQueue sampleQueue : this.f16713u) {
            j = Math.max(j, sampleQueue.m28021g());
        }
        return j;
    }

    /* renamed from: n */
    public TrackOutput m28094n() {
        return m28114a(new TrackId(0, true));
    }

    /* renamed from: o */
    public final boolean m28093o() {
        return this.f16690J != -9223372036854775807L;
    }

    /* renamed from: p */
    public /* synthetic */ void m28092p() {
        if (!this.f16694N) {
            MediaPeriod.Callback callback = this.f16711s;
            Assertions.m25717a(callback);
            callback.mo27029a((MediaPeriod.Callback) this);
        }
    }

    /* renamed from: q */
    public final void m28091q() {
        if (!(this.f16694N || this.f16716x || !this.f16715w || this.f16681A == null)) {
            for (SampleQueue sampleQueue : this.f16713u) {
                if (sampleQueue.m28015j() == null) {
                    return;
                }
            }
            this.f16707o.m25687c();
            int length = this.f16713u.length;
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            boolean[] zArr = new boolean[length];
            for (int i = 0; i < length; i++) {
                Format j = this.f16713u[i].m28015j();
                Assertions.m25717a(j);
                Format format = j;
                String str = format.f13932l;
                boolean k = MimeTypes.m25567k(str);
                boolean z = k || MimeTypes.m25564n(str);
                zArr[i] = z;
                this.f16717y = z | this.f16717y;
                IcyHeaders icyHeaders = this.f16712t;
                if (icyHeaders != null) {
                    if (k || this.f16714v[i].f16735b) {
                        Metadata metadata = format.f13930j;
                        format = format.m30541a().m30525a(metadata == null ? new Metadata(icyHeaders) : metadata.m28501a(icyHeaders)).m30531a();
                    }
                    if (k && format.f13926f == -1 && format.f13927g == -1 && icyHeaders.f16235a != -1) {
                        format = format.m30541a().m30518b(icyHeaders.f16235a).m30531a();
                    }
                }
                trackGroupArr[i] = new TrackGroup(format.m30539a(this.f16697e.mo29467a(format)));
            }
            this.f16718z = new TrackState(new TrackGroupArray(trackGroupArr), zArr);
            this.f16716x = true;
            MediaPeriod.Callback callback = this.f16711s;
            Assertions.m25717a(callback);
            callback.mo28136a((MediaPeriod) this);
        }
    }

    /* renamed from: r */
    public void m28090r() throws IOException {
        this.f16705m.m25940a(this.f16698f.mo25944a(this.f16684D));
    }

    /* renamed from: s */
    public void m28089s() {
        if (this.f16716x) {
            for (SampleQueue sampleQueue : this.f16713u) {
                sampleQueue.m28008q();
            }
        }
        this.f16705m.m25938a(this);
        this.f16710r.removeCallbacksAndMessages(null);
        this.f16711s = null;
        this.f16694N = true;
    }

    /* renamed from: t */
    public final void m28088t() {
        ExtractingLoadable extractingLoadable = new ExtractingLoadable(this.f16695c, this.f16696d, this.f16706n, this, this.f16707o);
        if (this.f16716x) {
            Assertions.m25710b(m28093o());
            long j = this.f16682B;
            if (j == -9223372036854775807L || this.f16690J <= j) {
                SeekMap seekMap = this.f16681A;
                Assertions.m25717a(seekMap);
                extractingLoadable.m28085a(seekMap.mo27344b(this.f16690J).f15089a.f15095c, this.f16690J);
                for (SampleQueue sampleQueue : this.f16713u) {
                    sampleQueue.m28026d(this.f16690J);
                }
                this.f16690J = -9223372036854775807L;
            } else {
                this.f16693M = true;
                this.f16690J = -9223372036854775807L;
                return;
            }
        }
        this.f16692L = m28096l();
        this.f16699g.m28141c(new LoadEventInfo(extractingLoadable.f16719a, extractingLoadable.f16729k, this.f16705m.m25939a(extractingLoadable, this, this.f16698f.mo25944a(this.f16684D))), 1, -1, null, 0, null, extractingLoadable.f16728j, this.f16682B);
    }

    /* renamed from: u */
    public final boolean m28087u() {
        return this.f16686F || m28093o();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        if (this.f16687G == 0) {
            return Long.MIN_VALUE;
        }
        return mo27017g();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: d */
    public long mo27020d() {
        if (!this.f16686F) {
            return -9223372036854775807L;
        }
        if (!this.f16693M && m28096l() <= this.f16692L) {
            return -9223372036854775807L;
        }
        this.f16686F = false;
        return this.f16689I;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: e */
    public void mo27019e() throws IOException {
        m28090r();
        if (this.f16693M && !this.f16716x) {
            throw new ParserException("Loading finished before preparation is complete.");
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: f */
    public TrackGroupArray mo27018f() {
        m28098j();
        return this.f16718z.f16736a;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        if (this.f16693M || this.f16705m.m25930d() || this.f16691K) {
            return false;
        }
        if (this.f16716x && this.f16687G == 0) {
            return false;
        }
        boolean e = this.f16707o.m25685e();
        if (this.f16705m.m25929e()) {
            return e;
        }
        m28088t();
        return true;
    }

    /* renamed from: c */
    public final void m28106c(int i) {
        m28098j();
        boolean[] zArr = this.f16718z.f16737b;
        if (this.f16691K && zArr[i]) {
            if (!this.f16713u[i].m28039a(false)) {
                this.f16690J = 0L;
                this.f16691K = false;
                this.f16686F = true;
                this.f16689I = 0L;
                this.f16692L = 0;
                for (SampleQueue sampleQueue : this.f16713u) {
                    sampleQueue.m28005t();
                }
                MediaPeriod.Callback callback = this.f16711s;
                Assertions.m25717a(callback);
                callback.mo27029a((MediaPeriod.Callback) this);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27030a(MediaPeriod.Callback callback, long j) {
        this.f16711s = callback;
        this.f16707o.m25685e();
        m28088t();
    }

    /* renamed from: d */
    public void m28103d(int i) throws IOException {
        this.f16713u[i].m28010o();
        m28090r();
    }

    /* renamed from: b */
    public final void m28109b(int i) {
        m28098j();
        TrackState trackState = this.f16718z;
        boolean[] zArr = trackState.f16739d;
        if (!zArr[i]) {
            Format a = trackState.f16736a.m27960a(i).m27966a(0);
            this.f16699g.m28163a(MimeTypes.m25571g(a.f13932l), a, 0, (Object) null, this.f16689I);
            zArr[i] = true;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        m28098j();
        TrackState trackState = this.f16718z;
        TrackGroupArray trackGroupArray = trackState.f16736a;
        boolean[] zArr3 = trackState.f16738c;
        int i = this.f16687G;
        int i2 = 0;
        for (int i3 = 0; i3 < exoTrackSelectionArr.length; i3++) {
            if (sampleStreamArr[i3] != null && (exoTrackSelectionArr[i3] == null || !zArr[i3])) {
                int i4 = ((SampleStreamImpl) sampleStreamArr[i3]).f16733a;
                Assertions.m25710b(zArr3[i4]);
                this.f16687G--;
                zArr3[i4] = false;
                sampleStreamArr[i3] = null;
            }
        }
        boolean z = !this.f16685E ? j != 0 : i == 0;
        for (int i5 = 0; i5 < exoTrackSelectionArr.length; i5++) {
            if (sampleStreamArr[i5] == null && exoTrackSelectionArr[i5] != null) {
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i5];
                Assertions.m25710b(exoTrackSelection.length() == 1);
                Assertions.m25710b(exoTrackSelection.mo26510b(0) == 0);
                int a = trackGroupArray.m27959a(exoTrackSelection.mo26508e());
                Assertions.m25710b(!zArr3[a]);
                this.f16687G++;
                zArr3[a] = true;
                sampleStreamArr[i5] = new SampleStreamImpl(a);
                zArr2[i5] = true;
                if (!z) {
                    SampleQueue sampleQueue = this.f16713u[a];
                    z = !sampleQueue.m28035b(j, true) && sampleQueue.m28017i() != 0;
                }
            }
        }
        if (this.f16687G == 0) {
            this.f16691K = false;
            this.f16686F = false;
            if (this.f16705m.m25929e()) {
                SampleQueue[] sampleQueueArr = this.f16713u;
                int length = sampleQueueArr.length;
                while (i2 < length) {
                    sampleQueueArr[i2].m28032c();
                    i2++;
                }
                this.f16705m.m25933b();
            } else {
                SampleQueue[] sampleQueueArr2 = this.f16713u;
                int length2 = sampleQueueArr2.length;
                while (i2 < length2) {
                    sampleQueueArr2[i2].m28005t();
                    i2++;
                }
            }
        } else if (z) {
            j = mo27033a(j);
            while (i2 < sampleStreamArr.length) {
                if (sampleStreamArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f16685E = true;
        return j;
    }

    /* renamed from: c */
    public final void m28108b(SeekMap seekMap) {
        this.f16681A = this.f16712t == null ? seekMap : new SeekMap.Unseekable(-9223372036854775807L);
        this.f16682B = seekMap.mo27343c();
        int i = 1;
        this.f16683C = this.f16688H == -1 && seekMap.mo27343c() == -9223372036854775807L;
        if (this.f16683C) {
            i = 7;
        }
        this.f16684D = i;
        this.f16701i.mo28076a(this.f16682B, seekMap.mo27345b(), this.f16683C);
        if (!this.f16716x) {
            m28091q();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27031a(long j, boolean z) {
        m28098j();
        if (!m28093o()) {
            boolean[] zArr = this.f16718z.f16738c;
            int length = this.f16713u.length;
            for (int i = 0; i < length; i++) {
                this.f16713u[i].m28034b(j, z, zArr[i]);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27033a(long j) {
        m28098j();
        boolean[] zArr = this.f16718z.f16737b;
        if (!this.f16681A.mo27345b()) {
            j = 0;
        }
        int i = 0;
        this.f16686F = false;
        this.f16689I = j;
        if (m28093o()) {
            this.f16690J = j;
            return j;
        } else if (this.f16684D != 7 && m28111a(zArr, j)) {
            return j;
        } else {
            this.f16691K = false;
            this.f16690J = j;
            this.f16693M = false;
            if (this.f16705m.m25929e()) {
                SampleQueue[] sampleQueueArr = this.f16713u;
                int length = sampleQueueArr.length;
                while (i < length) {
                    sampleQueueArr[i].m28032c();
                    i++;
                }
                this.f16705m.m25933b();
            } else {
                this.f16705m.m25931c();
                SampleQueue[] sampleQueueArr2 = this.f16713u;
                int length2 = sampleQueueArr2.length;
                while (i < length2) {
                    sampleQueueArr2[i].m28005t();
                    i++;
                }
            }
            return j;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27032a(long j, SeekParameters seekParameters) {
        m28098j();
        if (!this.f16681A.mo27345b()) {
            return 0L;
        }
        SeekMap.SeekPoints b = this.f16681A.mo27344b(j);
        return seekParameters.m30240a(j, b.f15089a.f15094b, b.f15090b.f15094b);
    }

    /* renamed from: a */
    public boolean m28122a(int i) {
        return !m28087u() && this.f16713u[i].m28039a(this.f16693M);
    }

    /* renamed from: a */
    public int m28120a(int i, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i2) {
        if (m28087u()) {
            return -3;
        }
        m28109b(i);
        int a = this.f16713u[i].m28045a(formatHolder, decoderInputBuffer, i2, this.f16693M);
        if (a == -3) {
            m28106c(i);
        }
        return a;
    }

    /* renamed from: a */
    public int m28121a(int i, long j) {
        if (m28087u()) {
            return 0;
        }
        m28109b(i);
        SampleQueue sampleQueue = this.f16713u[i];
        int a = sampleQueue.m28048a(j, this.f16693M);
        sampleQueue.m28018h(a);
        if (a == 0) {
            m28106c(i);
        }
        return a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25429a(ExtractingLoadable extractingLoadable, long j, long j2) {
        SeekMap seekMap;
        if (this.f16682B == -9223372036854775807L && (seekMap = this.f16681A) != null) {
            boolean b = seekMap.mo27345b();
            long m = m28095m();
            this.f16682B = m == Long.MIN_VALUE ? 0L : m + 10000;
            this.f16701i.mo28076a(this.f16682B, b, this.f16683C);
        }
        StatsDataSource statsDataSource = extractingLoadable.f16721c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f16719a, extractingLoadable.f16729k, statsDataSource.m25908f(), statsDataSource.m25907g(), j, j2, statsDataSource.m25909e());
        this.f16698f.mo25943a(extractingLoadable.f16719a);
        this.f16699g.m28146b(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f16728j, this.f16682B);
        m28119a(extractingLoadable);
        this.f16693M = true;
        MediaPeriod.Callback callback = this.f16711s;
        Assertions.m25717a(callback);
        callback.mo27029a((MediaPeriod.Callback) this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25427a(ExtractingLoadable extractingLoadable, long j, long j2, boolean z) {
        StatsDataSource statsDataSource = extractingLoadable.f16721c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f16719a, extractingLoadable.f16729k, statsDataSource.m25908f(), statsDataSource.m25907g(), j, j2, statsDataSource.m25909e());
        this.f16698f.mo25943a(extractingLoadable.f16719a);
        this.f16699g.m28158a(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f16728j, this.f16682B);
        if (!z) {
            m28119a(extractingLoadable);
            for (SampleQueue sampleQueue : this.f16713u) {
                sampleQueue.m28005t();
            }
            if (this.f16687G > 0) {
                MediaPeriod.Callback callback = this.f16711s;
                Assertions.m25717a(callback);
                callback.mo27029a((MediaPeriod.Callback) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.LoadErrorAction mo25428a(ExtractingLoadable extractingLoadable, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorAction;
        ExtractingLoadable extractingLoadable2;
        boolean z;
        m28119a(extractingLoadable);
        StatsDataSource statsDataSource = extractingLoadable.f16721c;
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.f16719a, extractingLoadable.f16729k, statsDataSource.m25908f(), statsDataSource.m25907g(), j, j2, statsDataSource.m25909e());
        long a = this.f16698f.mo25942a(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(1, -1, null, 0, null, C2980C.m30773b(extractingLoadable.f16728j), C2980C.m30773b(this.f16682B)), iOException, i));
        if (a == -9223372036854775807L) {
            loadErrorAction = Loader.f19232d;
        } else {
            int l = m28096l();
            if (l > this.f16692L) {
                extractingLoadable2 = extractingLoadable;
                z = true;
            } else {
                z = false;
                extractingLoadable2 = extractingLoadable;
            }
            if (m28118a(extractingLoadable2, l)) {
                loadErrorAction = Loader.m25934a(z, a);
            } else {
                loadErrorAction = Loader.f19231c;
            }
        }
        boolean z2 = !loadErrorAction.m25927a();
        this.f16699g.m28157a(loadEventInfo, 1, -1, null, 0, null, extractingLoadable.f16728j, this.f16682B, iOException, z2);
        if (z2) {
            this.f16698f.mo25943a(extractingLoadable.f16719a);
        }
        return loadErrorAction;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo27185a(int i, int i2) {
        return m28114a(new TrackId(i, false));
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo27186a() {
        this.f16715w = true;
        this.f16710r.post(this.f16708p);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo27182a(final SeekMap seekMap) {
        this.f16710r.post(new Runnable() { // from class: c.b.a.a.j.k
            @Override // java.lang.Runnable
            public final void run() {
                ProgressiveMediaPeriod.this.m28108b(seekMap);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
    /* renamed from: a */
    public void mo27183a(Format format) {
        this.f16710r.post(this.f16708p);
    }

    /* renamed from: a */
    public final TrackOutput m28114a(TrackId trackId) {
        int length = this.f16713u.length;
        for (int i = 0; i < length; i++) {
            if (trackId.equals(this.f16714v[i])) {
                return this.f16713u[i];
            }
        }
        SampleQueue a = SampleQueue.m28040a(this.f16702j, this.f16710r.getLooper(), this.f16697e, this.f16700h);
        a.m28042a(this);
        int i2 = length + 1;
        TrackId[] trackIdArr = (TrackId[]) Arrays.copyOf(this.f16714v, i2);
        trackIdArr[length] = trackId;
        Util.m25313a((Object[]) trackIdArr);
        this.f16714v = trackIdArr;
        SampleQueue[] sampleQueueArr = (SampleQueue[]) Arrays.copyOf(this.f16713u, i2);
        sampleQueueArr[length] = a;
        Util.m25313a((Object[]) sampleQueueArr);
        this.f16713u = sampleQueueArr;
        return a;
    }

    /* renamed from: a */
    public final void m28119a(ExtractingLoadable extractingLoadable) {
        if (this.f16688H == -1) {
            this.f16688H = extractingLoadable.f16730l;
        }
    }

    /* renamed from: a */
    public final boolean m28118a(ExtractingLoadable extractingLoadable, int i) {
        SeekMap seekMap;
        if (this.f16688H == -1 && ((seekMap = this.f16681A) == null || seekMap.mo27343c() == -9223372036854775807L)) {
            if (!this.f16716x || m28087u()) {
                this.f16686F = this.f16716x;
                this.f16689I = 0L;
                this.f16692L = 0;
                for (SampleQueue sampleQueue : this.f16713u) {
                    sampleQueue.m28005t();
                }
                extractingLoadable.m28085a(0L, 0L);
                return true;
            }
            this.f16691K = true;
            return false;
        }
        this.f16692L = i;
        return true;
    }

    /* renamed from: a */
    public final boolean m28111a(boolean[] zArr, long j) {
        int length = this.f16713u.length;
        for (int i = 0; i < length; i++) {
            if (!this.f16713u[i].m28035b(j, false) && (zArr[i] || !this.f16717y)) {
                return false;
            }
        }
        return true;
    }
}
