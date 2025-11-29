package com.google.android.exoplayer2.source.chunk;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.chunk.ChunkSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader.Callback<Chunk>, Loader.ReleaseCallback {

    /* renamed from: a */
    public final int f16959a;

    /* renamed from: b */
    public final int[] f16960b;

    /* renamed from: c */
    public final Format[] f16961c;

    /* renamed from: d */
    public final boolean[] f16962d;

    /* renamed from: e */
    public final T f16963e;

    /* renamed from: f */
    public final SequenceableLoader.Callback<ChunkSampleStream<T>> f16964f;

    /* renamed from: g */
    public final MediaSourceEventListener.EventDispatcher f16965g;

    /* renamed from: h */
    public final LoadErrorHandlingPolicy f16966h;

    /* renamed from: i */
    public final Loader f16967i;

    /* renamed from: j */
    public final ChunkHolder f16968j;

    /* renamed from: k */
    public final ArrayList<BaseMediaChunk> f16969k;

    /* renamed from: l */
    public final List<BaseMediaChunk> f16970l;

    /* renamed from: m */
    public final SampleQueue f16971m;

    /* renamed from: n */
    public final SampleQueue[] f16972n;

    /* renamed from: o */
    public final BaseMediaChunkOutput f16973o;
    @Nullable

    /* renamed from: p */
    public Chunk f16974p;

    /* renamed from: q */
    public Format f16975q;
    @Nullable

    /* renamed from: r */
    public ReleaseCallback<T> f16976r;

    /* renamed from: s */
    public long f16977s;

    /* renamed from: t */
    public long f16978t;

    /* renamed from: u */
    public int f16979u;
    @Nullable

    /* renamed from: v */
    public BaseMediaChunk f16980v;

    /* renamed from: w */
    public boolean f16981w;

    /* loaded from: classes.dex */
    public interface ReleaseCallback<T extends ChunkSource> {
        /* renamed from: a */
        void mo27847a(ChunkSampleStream<T> chunkSampleStream);
    }

    public ChunkSampleStream(int i, @Nullable int[] iArr, @Nullable Format[] formatArr, T t, SequenceableLoader.Callback<ChunkSampleStream<T>> callback, Allocator allocator, long j, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2) {
        this.f16959a = i;
        int i2 = 0;
        this.f16960b = iArr == null ? new int[0] : iArr;
        this.f16961c = formatArr == null ? new Format[0] : formatArr;
        this.f16963e = t;
        this.f16964f = callback;
        this.f16965g = eventDispatcher2;
        this.f16966h = loadErrorHandlingPolicy;
        this.f16967i = new Loader("ChunkSampleStream");
        this.f16968j = new ChunkHolder();
        this.f16969k = new ArrayList<>();
        this.f16970l = Collections.unmodifiableList(this.f16969k);
        int length = this.f16960b.length;
        this.f16972n = new SampleQueue[length];
        this.f16962d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        SampleQueue[] sampleQueueArr = new SampleQueue[i3];
        Looper myLooper = Looper.myLooper();
        Assertions.m25717a(myLooper);
        this.f16971m = SampleQueue.m28040a(allocator, myLooper, drmSessionManager, eventDispatcher);
        iArr2[0] = i;
        sampleQueueArr[0] = this.f16971m;
        while (i2 < length) {
            SampleQueue a = SampleQueue.m28041a(allocator);
            this.f16972n[i2] = a;
            int i4 = i2 + 1;
            sampleQueueArr[i4] = a;
            iArr2[i4] = this.f16960b[i2];
            i2 = i4;
        }
        this.f16973o = new BaseMediaChunkOutput(iArr2, sampleQueueArr);
        this.f16977s = j;
        this.f16978t = j;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        if (this.f16981w) {
            return Long.MIN_VALUE;
        }
        if (m27874k()) {
            return this.f16977s;
        }
        long j = this.f16978t;
        BaseMediaChunk j2 = m27875j();
        if (!j2.mo27570h()) {
            if (this.f16969k.size() > 1) {
                ArrayList<BaseMediaChunk> arrayList = this.f16969k;
                j2 = arrayList.get(arrayList.size() - 2);
            } else {
                j2 = null;
            }
        }
        if (j2 != null) {
            j = Math.max(j, j2.f16955h);
        }
        return Math.max(j, this.f16971m.m28021g());
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    /* renamed from: h */
    public void mo25918h() {
        this.f16971m.m28007r();
        for (SampleQueue sampleQueue : this.f16972n) {
            sampleQueue.m28007r();
        }
        this.f16963e.release();
        ReleaseCallback<T> releaseCallback = this.f16976r;
        if (releaseCallback != null) {
            releaseCallback.mo27847a(this);
        }
    }

    /* renamed from: i */
    public T m27876i() {
        return this.f16963e;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f16967i.m25929e();
    }

    /* renamed from: j */
    public final BaseMediaChunk m27875j() {
        ArrayList<BaseMediaChunk> arrayList = this.f16969k;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: k */
    public boolean m27874k() {
        return this.f16977s != -9223372036854775807L;
    }

    /* renamed from: l */
    public final void m27873l() {
        int a = m27896a(this.f16971m.m28017i(), this.f16979u - 1);
        while (true) {
            int i = this.f16979u;
            if (i <= a) {
                this.f16979u = i + 1;
                m27879e(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: m */
    public void m27872m() {
        m27887a((ReleaseCallback) null);
    }

    /* renamed from: n */
    public final void m27871n() {
        this.f16971m.m28005t();
        for (SampleQueue sampleQueue : this.f16972n) {
            sampleQueue.m28005t();
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo27156b() {
        return !m27874k() && this.f16971m.m28039a(this.f16981w);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        if (m27874k()) {
            return this.f16977s;
        }
        if (this.f16981w) {
            return Long.MIN_VALUE;
        }
        return m27875j().f16955h;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: d */
    public int mo27155d(long j) {
        if (m27874k()) {
            return 0;
        }
        int a = this.f16971m.m28048a(j, this.f16981w);
        BaseMediaChunk baseMediaChunk = this.f16980v;
        if (baseMediaChunk != null) {
            a = Math.min(a, baseMediaChunk.m27915a(0) - this.f16971m.m28017i());
        }
        this.f16971m.m28018h(a);
        m27873l();
        return a;
    }

    /* renamed from: e */
    public final void m27879e(int i) {
        BaseMediaChunk baseMediaChunk = this.f16969k.get(i);
        Format format = baseMediaChunk.f16951d;
        if (!format.equals(this.f16975q)) {
            this.f16965g.m28163a(this.f16959a, format, baseMediaChunk.f16952e, baseMediaChunk.f16953f, baseMediaChunk.f16954g);
        }
        this.f16975q = format;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        long j2;
        List<BaseMediaChunk> list;
        if (this.f16981w || this.f16967i.m25929e() || this.f16967i.m25930d()) {
            return false;
        }
        boolean k = m27874k();
        if (k) {
            list = Collections.emptyList();
            j2 = this.f16977s;
        } else {
            list = this.f16970l;
            j2 = m27875j().f16955h;
        }
        this.f16963e.mo27047a(j, j2, list, this.f16968j);
        ChunkHolder chunkHolder = this.f16968j;
        boolean z = chunkHolder.f16958b;
        Chunk chunk = chunkHolder.f16957a;
        chunkHolder.m27898a();
        if (z) {
            this.f16977s = -9223372036854775807L;
            this.f16981w = true;
            return true;
        } else if (chunk == null) {
            return false;
        } else {
            this.f16974p = chunk;
            if (m27891a(chunk)) {
                BaseMediaChunk baseMediaChunk = (BaseMediaChunk) chunk;
                if (k) {
                    long j3 = baseMediaChunk.f16954g;
                    long j4 = this.f16977s;
                    if (j3 != j4) {
                        this.f16971m.m28026d(j4);
                        for (SampleQueue sampleQueue : this.f16972n) {
                            sampleQueue.m28026d(this.f16977s);
                        }
                    }
                    this.f16977s = -9223372036854775807L;
                }
                baseMediaChunk.m27914a(this.f16973o);
                this.f16969k.add(baseMediaChunk);
            } else if (chunk instanceof InitializationChunk) {
                ((InitializationChunk) chunk).m27865a(this.f16973o);
            }
            this.f16965g.m28141c(new LoadEventInfo(chunk.f16948a, chunk.f16949b, this.f16967i.m25939a(chunk, this, this.f16966h.mo25944a(chunk.f16950c))), chunk.f16950c, this.f16959a, chunk.f16951d, chunk.f16952e, chunk.f16953f, chunk.f16954g, chunk.f16955h);
            return true;
        }
    }

    /* renamed from: a */
    public void m27892a(long j, boolean z) {
        if (!m27874k()) {
            int e = this.f16971m.m28025e();
            this.f16971m.m28034b(j, z, true);
            int e2 = this.f16971m.m28025e();
            if (e2 > e) {
                long f = this.f16971m.m28023f();
                int i = 0;
                while (true) {
                    SampleQueue[] sampleQueueArr = this.f16972n;
                    if (i >= sampleQueueArr.length) {
                        break;
                    }
                    sampleQueueArr[i].m28034b(f, z, this.f16962d[i]);
                    i++;
                }
            }
            m27897a(e2);
        }
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
        if (!this.f16967i.m25930d() && !m27874k()) {
            if (this.f16967i.m25929e()) {
                Chunk chunk = this.f16974p;
                Assertions.m25717a(chunk);
                Chunk chunk2 = chunk;
                if ((!m27891a(chunk2) || !m27881d(this.f16969k.size() - 1)) && this.f16963e.mo27045a(j, chunk2, this.f16970l)) {
                    this.f16967i.m25933b();
                    if (m27891a(chunk2)) {
                        this.f16980v = (BaseMediaChunk) chunk2;
                        return;
                    }
                    return;
                }
                return;
            }
            int a = this.f16963e.mo27044a(j, this.f16970l);
            if (a < this.f16969k.size()) {
                m27885b(a);
            }
        }
    }

    /* loaded from: classes.dex */
    public final class EmbeddedSampleStream implements SampleStream {

        /* renamed from: a */
        public final ChunkSampleStream<T> f16982a;

        /* renamed from: b */
        public final SampleQueue f16983b;

        /* renamed from: c */
        public final int f16984c;

        /* renamed from: d */
        public boolean f16985d;

        public EmbeddedSampleStream(ChunkSampleStream<T> chunkSampleStream, SampleQueue sampleQueue, int i) {
            this.f16982a = chunkSampleStream;
            this.f16983b = sampleQueue;
            this.f16984c = i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            if (ChunkSampleStream.this.m27874k()) {
                return -3;
            }
            if (ChunkSampleStream.this.f16980v != null && ChunkSampleStream.this.f16980v.m27915a(this.f16984c + 1) <= this.f16983b.m28017i()) {
                return -3;
            }
            m27870c();
            return this.f16983b.m28045a(formatHolder, decoderInputBuffer, i, ChunkSampleStream.this.f16981w);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public void mo27158a() {
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo27156b() {
            return !ChunkSampleStream.this.m27874k() && this.f16983b.m28039a(ChunkSampleStream.this.f16981w);
        }

        /* renamed from: c */
        public final void m27870c() {
            if (!this.f16985d) {
                ChunkSampleStream.this.f16965g.m28163a(ChunkSampleStream.this.f16960b[this.f16984c], ChunkSampleStream.this.f16961c[this.f16984c], 0, (Object) null, ChunkSampleStream.this.f16978t);
                this.f16985d = true;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: d */
        public int mo27155d(long j) {
            if (ChunkSampleStream.this.m27874k()) {
                return 0;
            }
            int a = this.f16983b.m28048a(j, ChunkSampleStream.this.f16981w);
            if (ChunkSampleStream.this.f16980v != null) {
                a = Math.min(a, ChunkSampleStream.this.f16980v.m27915a(this.f16984c + 1) - this.f16983b.m28017i());
            }
            this.f16983b.m28018h(a);
            if (a > 0) {
                m27870c();
            }
            return a;
        }

        /* renamed from: d */
        public void m27869d() {
            Assertions.m25710b(ChunkSampleStream.this.f16962d[this.f16984c]);
            ChunkSampleStream.this.f16962d[this.f16984c] = false;
        }
    }

    /* renamed from: d */
    public final boolean m27881d(int i) {
        int i2;
        BaseMediaChunk baseMediaChunk = this.f16969k.get(i);
        if (this.f16971m.m28017i() > baseMediaChunk.m27915a(0)) {
            return true;
        }
        int i3 = 0;
        do {
            SampleQueue[] sampleQueueArr = this.f16972n;
            if (i3 >= sampleQueueArr.length) {
                return false;
            }
            i2 = sampleQueueArr[i3].m28017i();
            i3++;
        } while (i2 <= baseMediaChunk.m27915a(i3));
        return true;
    }

    /* renamed from: a */
    public ChunkSampleStream<T>.EmbeddedSampleStream m27894a(long j, int i) {
        for (int i2 = 0; i2 < this.f16972n.length; i2++) {
            if (this.f16960b[i2] == i) {
                Assertions.m25710b(!this.f16962d[i2]);
                this.f16962d[i2] = true;
                this.f16972n[i2].m28035b(j, true);
                return new EmbeddedSampleStream(this, this.f16972n[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: c */
    public final BaseMediaChunk m27883c(int i) {
        BaseMediaChunk baseMediaChunk = this.f16969k.get(i);
        ArrayList<BaseMediaChunk> arrayList = this.f16969k;
        Util.m25325a((List) arrayList, i, arrayList.size());
        this.f16979u = Math.max(this.f16979u, this.f16969k.size());
        int i2 = 0;
        this.f16971m.m28031c(baseMediaChunk.m27915a(0));
        while (true) {
            SampleQueue[] sampleQueueArr = this.f16972n;
            if (i2 >= sampleQueueArr.length) {
                return baseMediaChunk;
            }
            SampleQueue sampleQueue = sampleQueueArr[i2];
            i2++;
            sampleQueue.m28031c(baseMediaChunk.m27915a(i2));
        }
    }

    /* renamed from: a */
    public long m27893a(long j, SeekParameters seekParameters) {
        return this.f16963e.mo27046a(j, seekParameters);
    }

    /* renamed from: a */
    public void m27895a(long j) {
        boolean z;
        this.f16978t = j;
        if (m27874k()) {
            this.f16977s = j;
            return;
        }
        BaseMediaChunk baseMediaChunk = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.f16969k.size()) {
                break;
            }
            BaseMediaChunk baseMediaChunk2 = this.f16969k.get(i2);
            int i3 = (baseMediaChunk2.f16954g > j ? 1 : (baseMediaChunk2.f16954g == j ? 0 : -1));
            if (i3 == 0 && baseMediaChunk2.f16921k == -9223372036854775807L) {
                baseMediaChunk = baseMediaChunk2;
                break;
            } else if (i3 > 0) {
                break;
            } else {
                i2++;
            }
        }
        if (baseMediaChunk != null) {
            z = this.f16971m.m28020g(baseMediaChunk.m27915a(0));
        } else {
            z = this.f16971m.m28035b(j, j < mo27022c());
        }
        if (z) {
            this.f16979u = m27896a(this.f16971m.m28017i(), 0);
            SampleQueue[] sampleQueueArr = this.f16972n;
            int length = sampleQueueArr.length;
            while (i < length) {
                sampleQueueArr[i].m28035b(j, true);
                i++;
            }
            return;
        }
        this.f16977s = j;
        this.f16981w = false;
        this.f16969k.clear();
        this.f16979u = 0;
        if (this.f16967i.m25929e()) {
            this.f16971m.m28032c();
            SampleQueue[] sampleQueueArr2 = this.f16972n;
            int length2 = sampleQueueArr2.length;
            while (i < length2) {
                sampleQueueArr2[i].m28032c();
                i++;
            }
            this.f16967i.m25933b();
            return;
        }
        this.f16967i.m25931c();
        m27871n();
    }

    /* renamed from: b */
    public final void m27885b(int i) {
        Assertions.m25710b(!this.f16967i.m25929e());
        int size = this.f16969k.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (!m27881d(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            long j = m27875j().f16955h;
            BaseMediaChunk c = m27883c(i);
            if (this.f16969k.isEmpty()) {
                this.f16977s = this.f16978t;
            }
            this.f16981w = false;
            this.f16965g.m28164a(this.f16959a, c.f16954g, j);
        }
    }

    /* renamed from: a */
    public void m27887a(@Nullable ReleaseCallback<T> releaseCallback) {
        this.f16976r = releaseCallback;
        this.f16971m.m28008q();
        for (SampleQueue sampleQueue : this.f16972n) {
            sampleQueue.m28008q();
        }
        this.f16967i.m25938a(this);
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public void mo27158a() throws IOException {
        this.f16967i.mo25917a();
        this.f16971m.m28010o();
        if (!this.f16967i.m25929e()) {
            this.f16963e.mo27049a();
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        if (m27874k()) {
            return -3;
        }
        BaseMediaChunk baseMediaChunk = this.f16980v;
        if (baseMediaChunk != null && baseMediaChunk.m27915a(0) <= this.f16971m.m28017i()) {
            return -3;
        }
        m27873l();
        return this.f16971m.m28045a(formatHolder, decoderInputBuffer, i, this.f16981w);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25429a(Chunk chunk, long j, long j2) {
        this.f16974p = null;
        this.f16963e.mo27042a(chunk);
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f16948a, chunk.f16949b, chunk.m27901f(), chunk.m27902e(), j, j2, chunk.m27904c());
        this.f16966h.mo25943a(chunk.f16948a);
        this.f16965g.m28146b(loadEventInfo, chunk.f16950c, this.f16959a, chunk.f16951d, chunk.f16952e, chunk.f16953f, chunk.f16954g, chunk.f16955h);
        this.f16964f.mo27029a(this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25427a(Chunk chunk, long j, long j2, boolean z) {
        this.f16974p = null;
        this.f16980v = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f16948a, chunk.f16949b, chunk.m27901f(), chunk.m27902e(), j, j2, chunk.m27904c());
        this.f16966h.mo25943a(chunk.f16948a);
        this.f16965g.m28158a(loadEventInfo, chunk.f16950c, this.f16959a, chunk.f16951d, chunk.f16952e, chunk.f16953f, chunk.f16954g, chunk.f16955h);
        if (!z) {
            if (m27874k()) {
                m27871n();
            } else if (m27891a(chunk)) {
                m27883c(this.f16969k.size() - 1);
                if (this.f16969k.isEmpty()) {
                    this.f16977s = this.f16978t;
                }
            }
            this.f16964f.mo27029a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.upstream.Loader.LoadErrorAction mo25428a(com.google.android.exoplayer2.source.chunk.Chunk r37, long r38, long r40, java.io.IOException r42, int r43) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.chunk.ChunkSampleStream.mo25428a(com.google.android.exoplayer2.source.chunk.Chunk, long, long, java.io.IOException, int):com.google.android.exoplayer2.upstream.Loader$LoadErrorAction");
    }

    /* renamed from: a */
    public final boolean m27891a(Chunk chunk) {
        return chunk instanceof BaseMediaChunk;
    }

    /* renamed from: a */
    public final void m27897a(int i) {
        int min = Math.min(m27896a(i, 0), this.f16979u);
        if (min > 0) {
            Util.m25325a((List) this.f16969k, 0, min);
            this.f16979u -= min;
        }
    }

    /* renamed from: a */
    public final int m27896a(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f16969k.size()) {
                return this.f16969k.size() - 1;
            }
        } while (this.f16969k.get(i2).m27915a(0) <= i);
        return i2 - 1;
    }
}
