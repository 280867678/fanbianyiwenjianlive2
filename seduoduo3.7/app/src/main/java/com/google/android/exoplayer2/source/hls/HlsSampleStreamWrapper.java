package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.hls.HlsChunkSource;
import com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class HlsSampleStreamWrapper implements Loader.Callback<Chunk>, Loader.ReleaseCallback, SequenceableLoader, ExtractorOutput, SampleQueue.UpstreamFormatChangedListener {

    /* renamed from: a */
    public static final Set<Integer> f17372a = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A */
    public int f17373A;

    /* renamed from: B */
    public int f17374B;

    /* renamed from: C */
    public boolean f17375C;

    /* renamed from: D */
    public boolean f17376D;

    /* renamed from: E */
    public int f17377E;

    /* renamed from: F */
    public Format f17378F;
    @Nullable

    /* renamed from: G */
    public Format f17379G;

    /* renamed from: H */
    public boolean f17380H;

    /* renamed from: I */
    public TrackGroupArray f17381I;

    /* renamed from: J */
    public Set<TrackGroup> f17382J;

    /* renamed from: K */
    public int[] f17383K;

    /* renamed from: L */
    public int f17384L;

    /* renamed from: M */
    public boolean f17385M;

    /* renamed from: P */
    public long f17388P;

    /* renamed from: Q */
    public long f17389Q;

    /* renamed from: R */
    public boolean f17390R;

    /* renamed from: S */
    public boolean f17391S;

    /* renamed from: T */
    public boolean f17392T;

    /* renamed from: U */
    public boolean f17393U;

    /* renamed from: V */
    public long f17394V;
    @Nullable

    /* renamed from: W */
    public DrmInitData f17395W;
    @Nullable

    /* renamed from: X */
    public HlsMediaChunk f17396X;

    /* renamed from: b */
    public final int f17397b;

    /* renamed from: c */
    public final Callback f17398c;

    /* renamed from: d */
    public final HlsChunkSource f17399d;

    /* renamed from: e */
    public final Allocator f17400e;
    @Nullable

    /* renamed from: f */
    public final Format f17401f;

    /* renamed from: g */
    public final DrmSessionManager f17402g;

    /* renamed from: h */
    public final DrmSessionEventListener.EventDispatcher f17403h;

    /* renamed from: i */
    public final LoadErrorHandlingPolicy f17404i;

    /* renamed from: k */
    public final MediaSourceEventListener.EventDispatcher f17406k;

    /* renamed from: l */
    public final int f17407l;

    /* renamed from: t */
    public final Map<String, DrmInitData> f17415t;
    @Nullable

    /* renamed from: u */
    public Chunk f17416u;

    /* renamed from: z */
    public TrackOutput f17421z;

    /* renamed from: j */
    public final Loader f17405j = new Loader("Loader:HlsSampleStreamWrapper");

    /* renamed from: m */
    public final HlsChunkSource.HlsChunkHolder f17408m = new HlsChunkSource.HlsChunkHolder();

    /* renamed from: w */
    public int[] f17418w = new int[0];

    /* renamed from: x */
    public Set<Integer> f17419x = new HashSet(f17372a.size());

    /* renamed from: y */
    public SparseIntArray f17420y = new SparseIntArray(f17372a.size());

    /* renamed from: v */
    public HlsSampleQueue[] f17417v = new HlsSampleQueue[0];

    /* renamed from: O */
    public boolean[] f17387O = new boolean[0];

    /* renamed from: N */
    public boolean[] f17386N = new boolean[0];

    /* renamed from: n */
    public final ArrayList<HlsMediaChunk> f17409n = new ArrayList<>();

    /* renamed from: o */
    public final List<HlsMediaChunk> f17410o = Collections.unmodifiableList(this.f17409n);

    /* renamed from: s */
    public final ArrayList<HlsSampleStream> f17414s = new ArrayList<>();

    /* renamed from: p */
    public final Runnable f17411p = new Runnable() { // from class: c.b.a.a.j.d.d
        @Override // java.lang.Runnable
        public final void run() {
            HlsSampleStreamWrapper.this.m27503n();
        }
    };

    /* renamed from: q */
    public final Runnable f17412q = new Runnable() { // from class: c.b.a.a.j.d.c
        @Override // java.lang.Runnable
        public final void run() {
            HlsSampleStreamWrapper.this.m27499r();
        }
    };

    /* renamed from: r */
    public final Handler f17413r = Util.m25365a();

    /* loaded from: classes.dex */
    public interface Callback extends SequenceableLoader.Callback<HlsSampleStreamWrapper> {
        /* renamed from: a */
        void mo27495a(Uri uri);

        void onPrepared();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class HlsSampleQueue extends SampleQueue {

        /* renamed from: I */
        public final Map<String, DrmInitData> f17430I;
        @Nullable

        /* renamed from: J */
        public DrmInitData f17431J;

        /* renamed from: a */
        public void m27483a(HlsMediaChunk hlsMediaChunk) {
            m28016i(hlsMediaChunk.f17304l);
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue
        /* renamed from: b */
        public Format mo27482b(Format format) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.f17431J;
            if (drmInitData2 == null) {
                drmInitData2 = format.f13935o;
            }
            if (!(drmInitData2 == null || (drmInitData = this.f17430I.get(drmInitData2.f14958c)) == null)) {
                drmInitData2 = drmInitData;
            }
            Metadata a = m27484a(format.f13930j);
            if (!(drmInitData2 == format.f13935o && a == format.f13930j)) {
                format = format.m30541a().m30526a(drmInitData2).m30525a(a).m30531a();
            }
            return super.mo27482b(format);
        }

        public HlsSampleQueue(Allocator allocator, Looper looper, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, Map<String, DrmInitData> map) {
            super(allocator, looper, drmSessionManager, eventDispatcher);
            this.f17430I = map;
        }

        /* renamed from: a */
        public void m27485a(@Nullable DrmInitData drmInitData) {
            this.f17431J = drmInitData;
            m28012m();
        }

        @Nullable
        /* renamed from: a */
        public final Metadata m27484a(@Nullable Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int a = metadata.m28504a();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= a) {
                    i2 = -1;
                    break;
                }
                Metadata.Entry a2 = metadata.m28503a(i2);
                if ((a2 instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) a2).f16281b)) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return metadata;
            }
            if (a == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[a - 1];
            while (i < a) {
                if (i != i2) {
                    entryArr[i < i2 ? i : i - 1] = metadata.m28503a(i);
                }
                i++;
            }
            return new Metadata(entryArr);
        }

        @Override // com.google.android.exoplayer2.source.SampleQueue, com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27486a(long j, int i, int i2, int i3, @Nullable TrackOutput.CryptoData cryptoData) {
            super.mo27486a(j, i, i2, i3, cryptoData);
        }
    }

    public HlsSampleStreamWrapper(int i, Callback callback, HlsChunkSource hlsChunkSource, Map<String, DrmInitData> map, Allocator allocator, long j, @Nullable Format format, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, int i2) {
        this.f17397b = i;
        this.f17398c = callback;
        this.f17399d = hlsChunkSource;
        this.f17415t = map;
        this.f17400e = allocator;
        this.f17401f = format;
        this.f17402g = drmSessionManager;
        this.f17403h = eventDispatcher;
        this.f17404i = loadErrorHandlingPolicy;
        this.f17406k = eventDispatcher2;
        this.f17407l = i2;
        this.f17388P = j;
        this.f17389Q = j;
    }

    /* renamed from: e */
    public static int m27514e(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo27182a(SeekMap seekMap) {
    }

    /* renamed from: b */
    public boolean m27522b(long j, boolean z) {
        this.f17388P = j;
        if (m27505l()) {
            this.f17389Q = j;
            return true;
        }
        if (this.f17375C && !z && m27516d(j)) {
            return false;
        }
        this.f17389Q = j;
        this.f17392T = false;
        this.f17409n.clear();
        if (this.f17405j.m25929e()) {
            if (this.f17375C) {
                for (HlsSampleQueue hlsSampleQueue : this.f17417v) {
                    hlsSampleQueue.m28032c();
                }
            }
            this.f17405j.m25933b();
        } else {
            this.f17405j.m25931c();
            m27497t();
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        if (m27505l()) {
            return this.f17389Q;
        }
        if (this.f17392T) {
            return Long.MIN_VALUE;
        }
        return m27506k().f16955h;
    }

    @Nullable
    /* renamed from: d */
    public final TrackOutput m27517d(int i, int i2) {
        Assertions.m25714a(f17372a.contains(Integer.valueOf(i2)));
        int i3 = this.f17420y.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.f17419x.add(Integer.valueOf(i2))) {
            this.f17418w[i3] = i;
        }
        if (this.f17418w[i3] == i) {
            return this.f17417v[i3];
        }
        return m27523b(i, i2);
    }

    /* renamed from: e */
    public void m27515e() throws IOException {
        m27502o();
        if (this.f17392T && !this.f17376D) {
            throw new ParserException("Loading finished before preparation is complete.");
        }
    }

    /* renamed from: f */
    public TrackGroupArray m27512f() {
        m27525b();
        return this.f17381I;
    }

    /* renamed from: g */
    public void m27510g(int i) throws IOException {
        m27502o();
        this.f17417v[i].m28010o();
    }

    /* renamed from: h */
    public void m27509h(int i) {
        m27525b();
        Assertions.m25717a(this.f17383K);
        int i2 = this.f17383K[i];
        Assertions.m25710b(this.f17386N[i2]);
        this.f17386N[i2] = false;
    }

    /* renamed from: i */
    public final void m27508i() {
        int length = this.f17417v.length;
        boolean z = false;
        int i = 0;
        int i2 = 7;
        int i3 = -1;
        while (true) {
            int i4 = 2;
            if (i >= length) {
                break;
            }
            Format j = this.f17417v[i].m28015j();
            Assertions.m25712b(j);
            String str = j.f13932l;
            if (!MimeTypes.m25564n(str)) {
                if (MimeTypes.m25567k(str)) {
                    i4 = 1;
                } else {
                    i4 = MimeTypes.m25565m(str) ? 3 : 7;
                }
            }
            if (m27514e(i4) > m27514e(i2)) {
                i3 = i;
                i2 = i4;
            } else if (i4 == i2 && i3 != -1) {
                i3 = -1;
            }
            i++;
        }
        TrackGroup a = this.f17399d.m27606a();
        int i5 = a.f16877a;
        this.f17384L = -1;
        this.f17383K = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.f17383K[i6] = i6;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i7 = 0; i7 < length; i7++) {
            Format j2 = this.f17417v[i7].m28015j();
            Assertions.m25712b(j2);
            Format format = j2;
            if (i7 == i3) {
                Format[] formatArr = new Format[i5];
                if (i5 == 1) {
                    formatArr[0] = format.m30536c(a.m27966a(0));
                } else {
                    for (int i8 = 0; i8 < i5; i8++) {
                        formatArr[i8] = m27537a(a.m27966a(i8), format, true);
                    }
                }
                trackGroupArr[i7] = new TrackGroup(formatArr);
                this.f17384L = i7;
            } else {
                trackGroupArr[i7] = new TrackGroup(m27537a((i2 != 2 || !MimeTypes.m25567k(format.f13932l)) ? null : this.f17401f, format, false));
            }
        }
        this.f17381I = m27528a(trackGroupArr);
        if (this.f17382J == null) {
            z = true;
        }
        Assertions.m25710b(z);
        this.f17382J = Collections.emptySet();
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f17405j.m25929e();
    }

    /* renamed from: j */
    public void m27507j() {
        if (!this.f17376D) {
            mo27023b(this.f17388P);
        }
    }

    /* renamed from: k */
    public final HlsMediaChunk m27506k() {
        ArrayList<HlsMediaChunk> arrayList = this.f17409n;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: l */
    public final boolean m27505l() {
        return this.f17389Q != -9223372036854775807L;
    }

    /* renamed from: m */
    public final void m27504m() {
        int i = this.f17381I.f16881b;
        this.f17383K = new int[i];
        Arrays.fill(this.f17383K, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                HlsSampleQueue[] hlsSampleQueueArr = this.f17417v;
                if (i3 < hlsSampleQueueArr.length) {
                    Format j = hlsSampleQueueArr[i3].m28015j();
                    Assertions.m25712b(j);
                    if (m27538a(j, this.f17381I.m27960a(i2).m27966a(0))) {
                        this.f17383K[i2] = i3;
                        break;
                    }
                    i3++;
                }
            }
        }
        Iterator<HlsSampleStream> it = this.f17414s.iterator();
        while (it.hasNext()) {
            it.next().m27546c();
        }
    }

    /* renamed from: n */
    public final void m27503n() {
        if (!this.f17380H && this.f17383K == null && this.f17375C) {
            for (HlsSampleQueue hlsSampleQueue : this.f17417v) {
                if (hlsSampleQueue.m28015j() == null) {
                    return;
                }
            }
            if (this.f17381I != null) {
                m27504m();
                return;
            }
            m27508i();
            m27496u();
            this.f17398c.onPrepared();
        }
    }

    /* renamed from: o */
    public void m27502o() throws IOException {
        this.f17405j.mo25917a();
        this.f17399d.m27587c();
    }

    /* renamed from: p */
    public void m27501p() {
        this.f17419x.clear();
    }

    /* renamed from: q */
    public void m27500q() {
        if (!this.f17409n.isEmpty()) {
            HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.m18298b(this.f17409n);
            int a = this.f17399d.m27597a(hlsMediaChunk);
            if (a == 1) {
                hlsMediaChunk.m27565m();
            } else if (a == 2 && !this.f17392T && this.f17405j.m25929e()) {
                this.f17405j.m25933b();
            }
        }
    }

    /* renamed from: r */
    public final void m27499r() {
        this.f17375C = true;
        m27503n();
    }

    /* renamed from: s */
    public void m27498s() {
        if (this.f17376D) {
            for (HlsSampleQueue hlsSampleQueue : this.f17417v) {
                hlsSampleQueue.m28008q();
            }
        }
        this.f17405j.m25938a(this);
        this.f17413r.removeCallbacksAndMessages(null);
        this.f17380H = true;
        this.f17414s.clear();
    }

    /* renamed from: t */
    public final void m27497t() {
        for (HlsSampleQueue hlsSampleQueue : this.f17417v) {
            hlsSampleQueue.m28033b(this.f17390R);
        }
        this.f17390R = false;
    }

    /* renamed from: u */
    public final void m27496u() {
        this.f17376D = true;
    }

    /* loaded from: classes.dex */
    private static class EmsgUnwrappingTrackOutput implements TrackOutput {

        /* renamed from: a */
        public static final Format f17422a = new Format.Builder().m30504f("application/id3").m30531a();

        /* renamed from: b */
        public static final Format f17423b = new Format.Builder().m30504f("application/x-emsg").m30531a();

        /* renamed from: c */
        public final EventMessageDecoder f17424c = new EventMessageDecoder();

        /* renamed from: d */
        public final TrackOutput f17425d;

        /* renamed from: e */
        public final Format f17426e;

        /* renamed from: f */
        public Format f17427f;

        /* renamed from: g */
        public byte[] f17428g;

        /* renamed from: h */
        public int f17429h;

        public EmsgUnwrappingTrackOutput(TrackOutput trackOutput, int i) {
            this.f17425d = trackOutput;
            if (i == 1) {
                this.f17426e = f17422a;
            } else if (i == 3) {
                this.f17426e = f17423b;
            } else {
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unknown metadataType: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            }
            this.f17428g = new byte[0];
            this.f17429h = 0;
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public /* synthetic */ int mo27490a(DataReader dataReader, int i, boolean z) throws IOException {
            return p013c.p017b.p018a.p019a.p024e.TrackOutput.m35958a(this, dataReader, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27492a(Format format) {
            this.f17427f = format;
            this.f17425d.mo27492a(this.f17426e);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public /* synthetic */ void mo27488a(ParsableByteArray parsableByteArray, int i) {
            p013c.p017b.p018a.p019a.p024e.TrackOutput.m35957a(this, parsableByteArray, i);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public int mo27489a(DataReader dataReader, int i, boolean z, int i2) throws IOException {
            m27494a(this.f17429h + i);
            int read = dataReader.read(this.f17428g, this.f17429h, i);
            if (read != -1) {
                this.f17429h += read;
                return read;
            } else if (z) {
                return -1;
            } else {
                throw new EOFException();
            }
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27487a(ParsableByteArray parsableByteArray, int i, int i2) {
            m27494a(this.f17429h + i);
            parsableByteArray.m25509a(this.f17428g, this.f17429h, i);
            this.f17429h += i;
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27486a(long j, int i, int i2, int i3, @Nullable TrackOutput.CryptoData cryptoData) {
            Assertions.m25717a(this.f17427f);
            ParsableByteArray a = m27493a(i2, i3);
            if (!Util.m25334a((Object) this.f17427f.f13932l, (Object) this.f17426e.f13932l)) {
                if ("application/x-emsg".equals(this.f17427f.f13932l)) {
                    EventMessage a2 = this.f17424c.m28491a(a);
                    if (!m27491a(a2)) {
                        Log.m25592d("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f17426e.f13932l, a2.mo27480c()));
                        return;
                    }
                    byte[] d = a2.mo27479d();
                    Assertions.m25717a(d);
                    a = new ParsableByteArray(d);
                } else {
                    String valueOf = String.valueOf(this.f17427f.f13932l);
                    Log.m25592d("EmsgUnwrappingTrackOutput", valueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(valueOf) : new String("Ignoring sample for unsupported format: "));
                    return;
                }
            }
            int a3 = a.m25516a();
            this.f17425d.mo27488a(a, a3);
            this.f17425d.mo27486a(j, i, a3, i3, cryptoData);
        }

        /* renamed from: a */
        public final boolean m27491a(EventMessage eventMessage) {
            Format c = eventMessage.mo27480c();
            return c != null && Util.m25334a((Object) this.f17426e.f13932l, (Object) c.f13932l);
        }

        /* renamed from: a */
        public final void m27494a(int i) {
            byte[] bArr = this.f17428g;
            if (bArr.length < i) {
                this.f17428g = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        /* renamed from: a */
        public final ParsableByteArray m27493a(int i, int i2) {
            int i3 = this.f17429h - i2;
            ParsableByteArray parsableByteArray = new ParsableByteArray(Arrays.copyOfRange(this.f17428g, i3 - i, i3));
            byte[] bArr = this.f17428g;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f17429h = i2;
            return parsableByteArray;
        }
    }

    /* renamed from: f */
    public boolean m27511f(int i) {
        return !m27505l() && this.f17417v[i].m28039a(this.f17392T);
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        ArrayList<HlsMediaChunk> arrayList;
        if (this.f17392T) {
            return Long.MIN_VALUE;
        }
        if (m27505l()) {
            return this.f17389Q;
        }
        long j = this.f17388P;
        HlsMediaChunk k = m27506k();
        if (!k.mo27570h()) {
            k = this.f17409n.size() > 1 ? this.f17409n.get(arrayList.size() - 2) : null;
        }
        if (k != null) {
            j = Math.max(j, k.f16955h);
        }
        if (this.f17375C) {
            for (HlsSampleQueue hlsSampleQueue : this.f17417v) {
                j = Math.max(j, hlsSampleQueue.m28021g());
            }
        }
        return j;
    }

    /* renamed from: a */
    public void m27527a(TrackGroup[] trackGroupArr, int i, int... iArr) {
        this.f17381I = m27528a(trackGroupArr);
        this.f17382J = new HashSet();
        for (int i2 : iArr) {
            this.f17382J.add(this.f17381I.m27960a(i2));
        }
        this.f17384L = i;
        Handler handler = this.f17413r;
        final Callback callback = this.f17398c;
        Objects.requireNonNull(callback);
        handler.post(new Runnable() { // from class: c.b.a.a.j.d.a
            @Override // java.lang.Runnable
            public final void run() {
                HlsSampleStreamWrapper.Callback.this.onPrepared();
            }
        });
        m27496u();
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
        if (!this.f17405j.m25930d() && !m27505l()) {
            if (this.f17405j.m25929e()) {
                Assertions.m25717a(this.f17416u);
                if (this.f17399d.m27603a(j, this.f17416u, this.f17410o)) {
                    this.f17405j.m25933b();
                    return;
                }
                return;
            }
            int size = this.f17410o.size();
            while (size > 0 && this.f17399d.m27597a(this.f17410o.get(size - 1)) == 2) {
                size--;
            }
            if (size < this.f17410o.size()) {
                m27520c(size);
            }
            int a = this.f17399d.m27602a(j, this.f17410o);
            if (a < this.f17409n.size()) {
                m27520c(a);
            }
        }
    }

    /* renamed from: e */
    public void m27513e(long j) {
        if (this.f17394V != j) {
            this.f17394V = j;
            for (HlsSampleQueue hlsSampleQueue : this.f17417v) {
                hlsSampleQueue.m28030c(j);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.ReleaseCallback
    /* renamed from: h */
    public void mo25918h() {
        for (HlsSampleQueue hlsSampleQueue : this.f17417v) {
            hlsSampleQueue.m28007r();
        }
    }

    /* renamed from: d */
    public final HlsMediaChunk m27518d(int i) {
        HlsMediaChunk hlsMediaChunk = this.f17409n.get(i);
        ArrayList<HlsMediaChunk> arrayList = this.f17409n;
        Util.m25325a((List) arrayList, i, arrayList.size());
        for (int i2 = 0; i2 < this.f17417v.length; i2++) {
            this.f17417v[i2].m28031c(hlsMediaChunk.m27580a(i2));
        }
        return hlsMediaChunk;
    }

    /* renamed from: a */
    public int m27543a(int i) {
        m27525b();
        Assertions.m25717a(this.f17383K);
        int i2 = this.f17383K[i];
        if (i2 == -1) {
            return this.f17382J.contains(this.f17381I.m27960a(i)) ? -3 : -2;
        }
        boolean[] zArr = this.f17386N;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* renamed from: d */
    public final boolean m27516d(long j) {
        int length = this.f17417v.length;
        for (int i = 0; i < length; i++) {
            if (!this.f17417v[i].m28035b(j, false) && (this.f17387O[i] || !this.f17385M)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        long j2;
        List<HlsMediaChunk> list;
        if (this.f17392T || this.f17405j.m25929e() || this.f17405j.m25930d()) {
            return false;
        }
        if (m27505l()) {
            list = Collections.emptyList();
            j2 = this.f17389Q;
            for (HlsSampleQueue hlsSampleQueue : this.f17417v) {
                hlsSampleQueue.m28026d(this.f17389Q);
            }
        } else {
            list = this.f17410o;
            HlsMediaChunk k = m27506k();
            if (k.mo27570h()) {
                j2 = k.f16955h;
            } else {
                j2 = Math.max(this.f17388P, k.f16954g);
            }
        }
        List<HlsMediaChunk> list2 = list;
        long j3 = j2;
        this.f17408m.m27583a();
        this.f17399d.m27604a(j, j3, list2, this.f17376D || !list2.isEmpty(), this.f17408m);
        HlsChunkSource.HlsChunkHolder hlsChunkHolder = this.f17408m;
        boolean z = hlsChunkHolder.f17278b;
        Chunk chunk = hlsChunkHolder.f17277a;
        Uri uri = hlsChunkHolder.f17279c;
        if (z) {
            this.f17389Q = -9223372036854775807L;
            this.f17392T = true;
            return true;
        } else if (chunk == null) {
            if (uri != null) {
                this.f17398c.mo27495a(uri);
            }
            return false;
        } else {
            if (m27535a(chunk)) {
                m27521b((HlsMediaChunk) chunk);
            }
            this.f17416u = chunk;
            this.f17406k.m28141c(new LoadEventInfo(chunk.f16948a, chunk.f16949b, this.f17405j.m25939a(chunk, this, this.f17404i.mo25944a(chunk.f16950c))), chunk.f16950c, this.f17397b, chunk.f16951d, chunk.f16952e, chunk.f16953f, chunk.f16954g, chunk.f16955h);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0131  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m27526a(com.google.android.exoplayer2.trackselection.ExoTrackSelection[] r20, boolean[] r21, com.google.android.exoplayer2.source.SampleStream[] r22, boolean[] r23, long r24, boolean r26) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.m27526a(com.google.android.exoplayer2.trackselection.ExoTrackSelection[], boolean[], com.google.android.exoplayer2.source.SampleStream[], boolean[], long, boolean):boolean");
    }

    /* renamed from: c */
    public final void m27520c(int i) {
        Assertions.m25710b(!this.f17405j.m25929e());
        while (true) {
            if (i >= this.f17409n.size()) {
                i = -1;
                break;
            } else if (m27524b(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            long j = m27506k().f16955h;
            HlsMediaChunk d = m27518d(i);
            if (this.f17409n.isEmpty()) {
                this.f17389Q = this.f17388P;
            } else {
                ((HlsMediaChunk) Iterables.m18298b(this.f17409n)).m27569i();
            }
            this.f17392T = false;
            this.f17406k.m28164a(this.f17373A, d.f16954g, j);
        }
    }

    /* renamed from: c */
    public final SampleQueue m27519c(int i, int i2) {
        int length = this.f17417v.length;
        boolean z = true;
        if (!(i2 == 1 || i2 == 2)) {
            z = false;
        }
        HlsSampleQueue hlsSampleQueue = new HlsSampleQueue(this.f17400e, this.f17413r.getLooper(), this.f17402g, this.f17403h, this.f17415t);
        hlsSampleQueue.m28026d(this.f17388P);
        if (z) {
            hlsSampleQueue.m27485a(this.f17395W);
        }
        hlsSampleQueue.m28030c(this.f17394V);
        HlsMediaChunk hlsMediaChunk = this.f17396X;
        if (hlsMediaChunk != null) {
            hlsSampleQueue.m27483a(hlsMediaChunk);
        }
        hlsSampleQueue.m28042a(this);
        int i3 = length + 1;
        this.f17418w = Arrays.copyOf(this.f17418w, i3);
        this.f17418w[length] = i;
        this.f17417v = (HlsSampleQueue[]) Util.m25286b(this.f17417v, hlsSampleQueue);
        this.f17387O = Arrays.copyOf(this.f17387O, i3);
        boolean[] zArr = this.f17387O;
        zArr[length] = z;
        this.f17385M = zArr[length] | this.f17385M;
        this.f17419x.add(Integer.valueOf(i2));
        this.f17420y.append(i2, length);
        if (m27514e(i2) > m27514e(this.f17373A)) {
            this.f17374B = length;
            this.f17373A = i2;
        }
        this.f17386N = Arrays.copyOf(this.f17386N, i3);
        return hlsSampleQueue;
    }

    /* renamed from: b */
    public final void m27521b(HlsMediaChunk hlsMediaChunk) {
        HlsSampleQueue[] hlsSampleQueueArr;
        this.f17396X = hlsMediaChunk;
        this.f17378F = hlsMediaChunk.f16951d;
        this.f17389Q = -9223372036854775807L;
        this.f17409n.add(hlsMediaChunk);
        ImmutableList.Builder n = ImmutableList.m18413n();
        for (HlsSampleQueue hlsSampleQueue : this.f17417v) {
            n.mo18319a((ImmutableList.Builder) Integer.valueOf(hlsSampleQueue.m28014k()));
        }
        hlsMediaChunk.m27575a(this, n.m18411a());
        for (HlsSampleQueue hlsSampleQueue2 : this.f17417v) {
            hlsSampleQueue2.m27483a(hlsMediaChunk);
            if (hlsMediaChunk.f17307o) {
                hlsSampleQueue2.m28003v();
            }
        }
    }

    /* renamed from: b */
    public final boolean m27524b(int i) {
        for (int i2 = i; i2 < this.f17409n.size(); i2++) {
            if (this.f17409n.get(i2).f17307o) {
                return false;
            }
        }
        HlsMediaChunk hlsMediaChunk = this.f17409n.get(i);
        for (int i3 = 0; i3 < this.f17417v.length; i3++) {
            if (this.f17417v[i3].m28017i() > hlsMediaChunk.m27580a(i3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final void m27525b() {
        Assertions.m25710b(this.f17376D);
        Assertions.m25717a(this.f17381I);
        Assertions.m25717a(this.f17382J);
    }

    /* renamed from: b */
    public static DummyTrackOutput m27523b(int i, int i2) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unmapped track with id ");
        sb.append(i);
        sb.append(" of type ");
        sb.append(i2);
        Log.m25592d("HlsSampleStreamWrapper", sb.toString());
        return new DummyTrackOutput();
    }

    /* renamed from: a */
    public void m27540a(long j, boolean z) {
        if (this.f17375C && !m27505l()) {
            int length = this.f17417v.length;
            for (int i = 0; i < length; i++) {
                this.f17417v[i].m28034b(j, z, this.f17386N[i]);
            }
        }
    }

    /* renamed from: a */
    public void m27530a(boolean z) {
        this.f17399d.m27590a(z);
    }

    /* renamed from: a */
    public boolean m27539a(Uri uri, long j) {
        return this.f17399d.m27600a(uri, j);
    }

    /* renamed from: a */
    public int m27541a(int i, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i2) {
        Format format;
        if (m27505l()) {
            return -3;
        }
        int i3 = 0;
        if (!this.f17409n.isEmpty()) {
            int i4 = 0;
            while (i4 < this.f17409n.size() - 1 && m27531a(this.f17409n.get(i4))) {
                i4++;
            }
            Util.m25325a((List) this.f17409n, 0, i4);
            HlsMediaChunk hlsMediaChunk = this.f17409n.get(0);
            Format format2 = hlsMediaChunk.f16951d;
            if (!format2.equals(this.f17379G)) {
                this.f17406k.m28163a(this.f17397b, format2, hlsMediaChunk.f16952e, hlsMediaChunk.f16953f, hlsMediaChunk.f16954g);
            }
            this.f17379G = format2;
        }
        if (!this.f17409n.isEmpty() && !this.f17409n.get(0).m27568j()) {
            return -3;
        }
        int a = this.f17417v[i].m28045a(formatHolder, decoderInputBuffer, i2, this.f17392T);
        if (a == -5) {
            Format format3 = formatHolder.f13978b;
            Assertions.m25717a(format3);
            Format format4 = format3;
            if (i == this.f17374B) {
                int p = this.f17417v[i].m28009p();
                while (i3 < this.f17409n.size() && this.f17409n.get(i3).f17304l != p) {
                    i3++;
                }
                if (i3 < this.f17409n.size()) {
                    format = this.f17409n.get(i3).f16951d;
                } else {
                    Format format5 = this.f17378F;
                    Assertions.m25717a(format5);
                    format = format5;
                }
                format4 = format4.m30536c(format);
            }
            formatHolder.f13978b = format4;
        }
        return a;
    }

    /* renamed from: a */
    public int m27542a(int i, long j) {
        if (m27505l()) {
            return 0;
        }
        HlsSampleQueue hlsSampleQueue = this.f17417v[i];
        int a = hlsSampleQueue.m28048a(j, this.f17392T);
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.m18295b(this.f17409n, (Object) null);
        if (hlsMediaChunk != null && !hlsMediaChunk.m27568j()) {
            a = Math.min(a, hlsMediaChunk.m27580a(i) - hlsSampleQueue.m28017i());
        }
        hlsSampleQueue.m28018h(a);
        return a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25429a(Chunk chunk, long j, long j2) {
        this.f17416u = null;
        this.f17399d.m27599a(chunk);
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f16948a, chunk.f16949b, chunk.m27901f(), chunk.m27902e(), j, j2, chunk.m27904c());
        this.f17404i.mo25943a(chunk.f16948a);
        this.f17406k.m28146b(loadEventInfo, chunk.f16950c, this.f17397b, chunk.f16951d, chunk.f16952e, chunk.f16953f, chunk.f16954g, chunk.f16955h);
        if (!this.f17376D) {
            mo27023b(this.f17388P);
        } else {
            this.f17398c.mo27029a((Callback) this);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25427a(Chunk chunk, long j, long j2, boolean z) {
        this.f17416u = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f16948a, chunk.f16949b, chunk.m27901f(), chunk.m27902e(), j, j2, chunk.m27904c());
        this.f17404i.mo25943a(chunk.f16948a);
        this.f17406k.m28158a(loadEventInfo, chunk.f16950c, this.f17397b, chunk.f16951d, chunk.f16952e, chunk.f16953f, chunk.f16954g, chunk.f16955h);
        if (!z) {
            if (m27505l() || this.f17377E == 0) {
                m27497t();
            }
            if (this.f17377E > 0) {
                this.f17398c.mo27029a((Callback) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.LoadErrorAction mo25428a(Chunk chunk, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorAction;
        int i2;
        boolean a = m27535a(chunk);
        if (a && !((HlsMediaChunk) chunk).m27568j() && (iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((i2 = ((HttpDataSource.InvalidResponseCodeException) iOException).f19217c) == 410 || i2 == 404)) {
            return Loader.f19229a;
        }
        long c = chunk.m27904c();
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.f16948a, chunk.f16949b, chunk.m27901f(), chunk.m27902e(), j, j2, c);
        LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(chunk.f16950c, this.f17397b, chunk.f16951d, chunk.f16952e, chunk.f16953f, C2980C.m30773b(chunk.f16954g), C2980C.m30773b(chunk.f16955h)), iOException, i);
        long b = this.f17404i.mo25941b(loadErrorInfo);
        boolean z = false;
        boolean a2 = b != -9223372036854775807L ? this.f17399d.m27598a(chunk, b) : false;
        if (a2) {
            if (a && c == 0) {
                ArrayList<HlsMediaChunk> arrayList = this.f17409n;
                if (arrayList.remove(arrayList.size() - 1) == chunk) {
                    z = true;
                }
                Assertions.m25710b(z);
                if (this.f17409n.isEmpty()) {
                    this.f17389Q = this.f17388P;
                } else {
                    ((HlsMediaChunk) Iterables.m18298b(this.f17409n)).m27569i();
                }
            }
            loadErrorAction = Loader.f19231c;
        } else {
            long a3 = this.f17404i.mo25942a(loadErrorInfo);
            if (a3 != -9223372036854775807L) {
                loadErrorAction = Loader.m25934a(false, a3);
            } else {
                loadErrorAction = Loader.f19232d;
            }
        }
        Loader.LoadErrorAction loadErrorAction2 = loadErrorAction;
        boolean z2 = !loadErrorAction2.m25927a();
        this.f17406k.m28157a(loadEventInfo, chunk.f16950c, this.f17397b, chunk.f16951d, chunk.f16952e, chunk.f16953f, chunk.f16954g, chunk.f16955h, iOException, z2);
        if (z2) {
            this.f17416u = null;
            this.f17404i.mo25943a(chunk.f16948a);
        }
        if (a2) {
            if (!this.f17376D) {
                mo27023b(this.f17388P);
            } else {
                this.f17398c.mo27029a((Callback) this);
            }
        }
        return loadErrorAction2;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo27185a(int i, int i2) {
        TrackOutput trackOutput;
        if (!f17372a.contains(Integer.valueOf(i2))) {
            int i3 = 0;
            while (true) {
                TrackOutput[] trackOutputArr = this.f17417v;
                if (i3 >= trackOutputArr.length) {
                    trackOutput = null;
                    break;
                } else if (this.f17418w[i3] == i) {
                    trackOutput = trackOutputArr[i3];
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            trackOutput = m27517d(i, i2);
        }
        if (trackOutput == null) {
            if (this.f17393U) {
                return m27523b(i, i2);
            }
            trackOutput = m27519c(i, i2);
        }
        if (i2 != 5) {
            return trackOutput;
        }
        if (this.f17421z == null) {
            this.f17421z = new EmsgUnwrappingTrackOutput(trackOutput, this.f17407l);
        }
        return this.f17421z;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo27186a() {
        this.f17393U = true;
        this.f17413r.post(this.f17412q);
    }

    @Override // com.google.android.exoplayer2.source.SampleQueue.UpstreamFormatChangedListener
    /* renamed from: a */
    public void mo27183a(Format format) {
        this.f17413r.post(this.f17411p);
    }

    /* renamed from: a */
    public void m27536a(@Nullable DrmInitData drmInitData) {
        if (!Util.m25334a(this.f17395W, drmInitData)) {
            this.f17395W = drmInitData;
            int i = 0;
            while (true) {
                HlsSampleQueue[] hlsSampleQueueArr = this.f17417v;
                if (i < hlsSampleQueueArr.length) {
                    if (this.f17387O[i]) {
                        hlsSampleQueueArr[i].m27485a(drmInitData);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m27529a(SampleStream[] sampleStreamArr) {
        this.f17414s.clear();
        for (SampleStream sampleStream : sampleStreamArr) {
            if (sampleStream != null) {
                this.f17414s.add((HlsSampleStream) sampleStream);
            }
        }
    }

    /* renamed from: a */
    public final boolean m27531a(HlsMediaChunk hlsMediaChunk) {
        int i = hlsMediaChunk.f17304l;
        int length = this.f17417v.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f17386N[i2] && this.f17417v[i2].m28009p() == i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public final TrackGroupArray m27528a(TrackGroup[] trackGroupArr) {
        for (int i = 0; i < trackGroupArr.length; i++) {
            TrackGroup trackGroup = trackGroupArr[i];
            Format[] formatArr = new Format[trackGroup.f16877a];
            for (int i2 = 0; i2 < trackGroup.f16877a; i2++) {
                Format a = trackGroup.m27966a(i2);
                formatArr[i2] = a.m30539a(this.f17402g.mo29467a(a));
            }
            trackGroupArr[i] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    /* renamed from: a */
    public static Format m27537a(@Nullable Format format, Format format2, boolean z) {
        String str;
        String str2;
        if (format == null) {
            return format2;
        }
        int g = MimeTypes.m25571g(format2.f13932l);
        if (Util.m25332a(format.f13929i, g) == 1) {
            str2 = Util.m25295b(format.f13929i, g);
            str = MimeTypes.m25577c(str2);
        } else {
            str2 = MimeTypes.m25576c(format.f13929i, format2.f13932l);
            str = format2.f13932l;
        }
        Format.Builder a = format2.m30541a().m30513c(format.f13921a).m30510d(format.f13922b).m30507e(format.f13923c).m30489n(format.f13924d).m30495k(format.f13925e).m30518b(z ? format.f13926f : -1).m30497j(z ? format.f13927g : -1).m30522a(str2);
        if (g == 2) {
            a.m30485p(format.f13937q).m30506f(format.f13938r).m30530a(format.f13939s);
        }
        if (str != null) {
            a.m30504f(str);
        }
        int i = format.f13945y;
        if (i != -1 && g == 1) {
            a.m30515c(i);
        }
        Metadata metadata = format.f13930j;
        if (metadata != null) {
            Metadata metadata2 = format2.f13930j;
            if (metadata2 != null) {
                metadata = metadata2.m28502a(metadata);
            }
            a.m30525a(metadata);
        }
        return a.m30531a();
    }

    /* renamed from: a */
    public static boolean m27535a(Chunk chunk) {
        return chunk instanceof HlsMediaChunk;
    }

    /* renamed from: a */
    public static boolean m27538a(Format format, Format format2) {
        String str = format.f13932l;
        String str2 = format2.f13932l;
        int g = MimeTypes.m25571g(str);
        if (g != 3) {
            return g == MimeTypes.m25571g(str2);
        }
        if (!Util.m25334a((Object) str, (Object) str2)) {
            return false;
        }
        return (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || format.f13918D == format2.f13918D;
    }
}
