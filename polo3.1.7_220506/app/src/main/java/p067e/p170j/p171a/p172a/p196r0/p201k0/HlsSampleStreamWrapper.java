package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.os.Handler;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.upstream.Loader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p179m0.DummyTrackOutput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.SampleQueue;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p196r0.SequenceableLoader;
import p067e.p170j.p171a.p172a.p196r0.p198i0.Chunk;
import p067e.p170j.p171a.p172a.p196r0.p201k0.HlsChunkSource;
import p067e.p170j.p171a.p172a.p196r0.p201k0.p202q.HlsMasterPlaylist;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

/* renamed from: e.j.a.a.r0.k0.n */
/* loaded from: classes.dex */
public final class HlsSampleStreamWrapper implements Loader.AbstractC1510b<Chunk>, Loader.AbstractC1514f, SequenceableLoader, ExtractorOutput, SampleQueue.AbstractC4491b {

    /* renamed from: A */
    public int f15369A;

    /* renamed from: B */
    public Format f15370B;

    /* renamed from: C */
    public Format f15371C;

    /* renamed from: D */
    public boolean f15372D;

    /* renamed from: E */
    public TrackGroupArray f15373E;

    /* renamed from: F */
    public TrackGroupArray f15374F;

    /* renamed from: G */
    public int[] f15375G;

    /* renamed from: H */
    public int f15376H;

    /* renamed from: I */
    public boolean f15377I;

    /* renamed from: L */
    public long f15380L;

    /* renamed from: M */
    public long f15381M;

    /* renamed from: N */
    public boolean f15382N;

    /* renamed from: O */
    public boolean f15383O;

    /* renamed from: P */
    public boolean f15384P;

    /* renamed from: Q */
    public boolean f15385Q;

    /* renamed from: R */
    public long f15386R;

    /* renamed from: S */
    public int f15387S;

    /* renamed from: b */
    public final int f15388b;

    /* renamed from: c */
    public final AbstractC4545a f15389c;

    /* renamed from: d */
    public final HlsChunkSource f15390d;

    /* renamed from: e */
    public final Allocator f15391e;

    /* renamed from: f */
    public final Format f15392f;

    /* renamed from: g */
    public final LoadErrorHandlingPolicy f15393g;

    /* renamed from: i */
    public final MediaSourceEventListener.C4483a f15395i;

    /* renamed from: s */
    public boolean f15405s;

    /* renamed from: u */
    public boolean f15407u;

    /* renamed from: w */
    public int f15409w;

    /* renamed from: x */
    public int f15410x;

    /* renamed from: y */
    public boolean f15411y;

    /* renamed from: z */
    public boolean f15412z;

    /* renamed from: h */
    public final Loader f15394h = new Loader("Loader:HlsSampleStreamWrapper");

    /* renamed from: j */
    public final HlsChunkSource.C4540b f15396j = new HlsChunkSource.C4540b();

    /* renamed from: r */
    public int[] f15404r = new int[0];

    /* renamed from: t */
    public int f15406t = -1;

    /* renamed from: v */
    public int f15408v = -1;

    /* renamed from: q */
    public SampleQueue[] f15403q = new SampleQueue[0];

    /* renamed from: K */
    public boolean[] f15379K = new boolean[0];

    /* renamed from: J */
    public boolean[] f15378J = new boolean[0];

    /* renamed from: k */
    public final ArrayList<HlsMediaChunk> f15397k = new ArrayList<>();

    /* renamed from: l */
    public final List<HlsMediaChunk> f15398l = Collections.unmodifiableList(this.f15397k);

    /* renamed from: p */
    public final ArrayList<HlsSampleStream> f15402p = new ArrayList<>();

    /* renamed from: m */
    public final Runnable f15399m = new Runnable() { // from class: e.j.a.a.r0.k0.b
        @Override // java.lang.Runnable
        public final void run() {
            HlsSampleStreamWrapper.this.m7248m();
        }
    };

    /* renamed from: n */
    public final Runnable f15400n = new Runnable() { // from class: e.j.a.a.r0.k0.a
        @Override // java.lang.Runnable
        public final void run() {
            HlsSampleStreamWrapper.this.m7246o();
        }
    };

    /* renamed from: o */
    public final Handler f15401o = new Handler();

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: e.j.a.a.r0.k0.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC4545a extends SequenceableLoader.AbstractC4494a<HlsSampleStreamWrapper> {
        /* renamed from: a */
        void mo7243a(HlsMasterPlaylist.C4549a aVar);

        void onPrepared();
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: e.j.a.a.r0.k0.n$b */
    /* loaded from: classes.dex */
    public static final class C4546b extends SampleQueue {
        public C4546b(Allocator dVar) {
            super(dVar);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleQueue, p067e.p170j.p171a.p172a.p179m0.TrackOutput
        /* renamed from: a */
        public void mo7242a(Format format) {
            super.mo7242a(format.m19269a(m7241a(format.f3248f)));
        }

        @Nullable
        /* renamed from: a */
        public final Metadata m7241a(@Nullable Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int n = metadata.m19121n();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= n) {
                    i2 = -1;
                    break;
                }
                Metadata.Entry a = metadata.m19122a(i2);
                if ((a instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) a).f3461c)) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return metadata;
            }
            if (n == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[n - 1];
            while (i < n) {
                if (i != i2) {
                    entryArr[i < i2 ? i : i - 1] = metadata.m19122a(i);
                }
                i++;
            }
            return new Metadata(entryArr);
        }
    }

    public HlsSampleStreamWrapper(int i, AbstractC4545a aVar, HlsChunkSource fVar, Allocator dVar, long j, Format format, LoadErrorHandlingPolicy vVar, MediaSourceEventListener.C4483a aVar2) {
        this.f15388b = i;
        this.f15389c = aVar;
        this.f15390d = fVar;
        this.f15391e = dVar;
        this.f15392f = format;
        this.f15393g = vVar;
        this.f15395i = aVar2;
        this.f15380L = j;
        this.f15381M = j;
    }

    /* renamed from: d */
    public static int m7257d(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorOutput
    /* renamed from: a */
    public void mo7091a(SeekMap oVar) {
    }

    /* renamed from: b */
    public boolean m7260b(long j, boolean z) {
        this.f15380L = j;
        if (m7250k()) {
            this.f15381M = j;
            return true;
        } else if (this.f15411y && !z && m7256d(j)) {
            return false;
        } else {
            this.f15381M = j;
            this.f15384P = false;
            this.f15397k.clear();
            if (this.f15394h.m18888c()) {
                this.f15394h.m18890b();
            } else {
                m7244q();
            }
            return true;
        }
    }

    /* renamed from: c */
    public void m7259c() throws IOException {
        m7247n();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: c */
    public void mo7020c(long j) {
    }

    /* renamed from: d */
    public final boolean m7256d(long j) {
        int length = this.f15403q.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            SampleQueue c0Var = this.f15403q[i];
            c0Var.m7586m();
            if (c0Var.m7612a(j, true, false) == -1) {
                z = false;
            }
            if (z || (!this.f15379K[i] && this.f15377I)) {
                i++;
            }
        }
        return false;
    }

    /* renamed from: e */
    public TrackGroupArray m7255e() {
        return this.f15373E;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: f */
    public long mo7017f() {
        ArrayList<HlsMediaChunk> arrayList;
        if (this.f15384P) {
            return Long.MIN_VALUE;
        }
        if (m7250k()) {
            return this.f15381M;
        }
        long j = this.f15380L;
        HlsMediaChunk j2 = m7251j();
        if (!j2.mo7296h()) {
            j2 = this.f15397k.size() > 1 ? this.f15397k.get(arrayList.size() - 2) : null;
        }
        if (j2 != null) {
            j = Math.max(j, j2.f14986g);
        }
        if (this.f15411y) {
            for (SampleQueue c0Var : this.f15403q) {
                j = Math.max(j, c0Var.m7593f());
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1514f
    /* renamed from: g */
    public void mo7078g() {
        m7244q();
    }

    /* renamed from: h */
    public final void m7253h() {
        int length = this.f15403q.length;
        boolean z = false;
        int i = 0;
        int i2 = 6;
        int i3 = -1;
        while (true) {
            int i4 = 2;
            if (i >= length) {
                break;
            }
            String str = this.f15403q[i].m7591h().f3250h;
            if (!MimeTypes.m6162l(str)) {
                if (MimeTypes.m6164j(str)) {
                    i4 = 1;
                } else {
                    i4 = MimeTypes.m6163k(str) ? 3 : 6;
                }
            }
            if (m7257d(i4) > m7257d(i2)) {
                i3 = i;
                i2 = i4;
            } else if (i4 == i2 && i3 != -1) {
                i3 = -1;
            }
            i++;
        }
        TrackGroup b = this.f15390d.m7309b();
        int i5 = b.f3514b;
        this.f15376H = -1;
        this.f15375G = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.f15375G[i6] = i6;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i7 = 0; i7 < length; i7++) {
            Format h = this.f15403q[i7].m7591h();
            if (i7 == i3) {
                Format[] formatArr = new Format[i5];
                if (i5 == 1) {
                    formatArr[0] = h.m19271a(b.m19095a(0));
                } else {
                    for (int i8 = 0; i8 < i5; i8++) {
                        formatArr[i8] = m7273a(b.m19095a(i8), h, true);
                    }
                }
                trackGroupArr[i7] = new TrackGroup(formatArr);
                this.f15376H = i7;
            } else {
                trackGroupArr[i7] = new TrackGroup(m7273a((i2 != 2 || !MimeTypes.m6164j(h.f3250h)) ? null : this.f15392f, h, false));
            }
        }
        this.f15373E = new TrackGroupArray(trackGroupArr);
        if (this.f15374F == null) {
            z = true;
        }
        Assertions.m6341b(z);
        this.f15374F = TrackGroupArray.f3517e;
    }

    /* renamed from: i */
    public void m7252i() {
        if (!this.f15412z) {
            mo7022b(this.f15380L);
        }
    }

    /* renamed from: j */
    public final HlsMediaChunk m7251j() {
        ArrayList<HlsMediaChunk> arrayList = this.f15397k;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: k */
    public final boolean m7250k() {
        return this.f15381M != -9223372036854775807L;
    }

    /* renamed from: l */
    public final void m7249l() {
        int i = this.f15373E.f3518b;
        this.f15375G = new int[i];
        Arrays.fill(this.f15375G, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                SampleQueue[] c0VarArr = this.f15403q;
                if (i3 >= c0VarArr.length) {
                    break;
                } else if (m7274a(c0VarArr[i3].m7591h(), this.f15373E.m19093a(i2).m19095a(0))) {
                    this.f15375G[i2] = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        Iterator<HlsSampleStream> it = this.f15402p.iterator();
        while (it.hasNext()) {
            it.next().m7282b();
        }
    }

    /* renamed from: m */
    public final void m7248m() {
        if (!this.f15372D && this.f15375G == null && this.f15411y) {
            for (SampleQueue c0Var : this.f15403q) {
                if (c0Var.m7591h() == null) {
                    return;
                }
            }
            if (this.f15373E != null) {
                m7249l();
                return;
            }
            m7253h();
            this.f15412z = true;
            this.f15389c.onPrepared();
        }
    }

    /* renamed from: n */
    public void m7247n() throws IOException {
        this.f15394h.mo6412a();
        this.f15390d.m7307d();
    }

    /* renamed from: o */
    public final void m7246o() {
        this.f15411y = true;
        m7248m();
    }

    /* renamed from: p */
    public void m7245p() {
        if (this.f15412z) {
            for (SampleQueue c0Var : this.f15403q) {
                c0Var.m7604b();
            }
        }
        this.f15394h.m18895a(this);
        this.f15401o.removeCallbacksAndMessages(null);
        this.f15372D = true;
        this.f15402p.clear();
    }

    /* renamed from: q */
    public final void m7244q() {
        for (SampleQueue c0Var : this.f15403q) {
            c0Var.m7605a(this.f15382N);
        }
        this.f15382N = false;
    }

    /* renamed from: c */
    public void m7258c(int i) {
        int i2 = this.f15375G[i];
        Assertions.m6341b(this.f15378J[i2]);
        this.f15378J[i2] = false;
    }

    /* renamed from: e */
    public void m7254e(long j) {
        this.f15386R = j;
        for (SampleQueue c0Var : this.f15403q) {
            c0Var.m7598c(j);
        }
    }

    /* renamed from: a */
    public void m7272a(TrackGroupArray trackGroupArray, int i, TrackGroupArray trackGroupArray2) {
        this.f15412z = true;
        this.f15373E = trackGroupArray;
        this.f15374F = trackGroupArray2;
        this.f15376H = i;
        this.f15389c.onPrepared();
    }

    /* renamed from: a */
    public int m7279a(int i) {
        int i2 = this.f15375G[i];
        if (i2 == -1) {
            return this.f15374F.m19092a(this.f15373E.m19093a(i)) == -1 ? -2 : -3;
        }
        boolean[] zArr = this.f15378J;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    /* renamed from: b */
    public boolean m7262b(int i) {
        return this.f15384P || (!m7250k() && this.f15403q[i].m7589j());
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public long mo7023b() {
        if (m7250k()) {
            return this.f15381M;
        }
        if (this.f15384P) {
            return Long.MIN_VALUE;
        }
        return m7251j().f14986g;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m7263a(AbstractC4604f[] fVarArr, boolean[] zArr, SampleStream[] d0VarArr, boolean[] zArr2, long j, boolean z) {
        boolean z2;
        boolean z3;
        Assertions.m6341b(this.f15412z);
        int i = this.f15369A;
        int i2 = 0;
        for (int i3 = 0; i3 < fVarArr.length; i3++) {
            if (d0VarArr[i3] != null && (fVarArr[i3] == null || !zArr[i3])) {
                this.f15369A--;
                ((HlsSampleStream) d0VarArr[i3]).m7280d();
                d0VarArr[i3] = null;
            }
        }
        boolean z4 = z || (!this.f15383O ? j != this.f15380L : i == 0);
        AbstractC4604f c = this.f15390d.m7308c();
        AbstractC4604f fVar = c;
        for (int i4 = 0; i4 < fVarArr.length; i4++) {
            if (d0VarArr[i4] == null && fVarArr[i4] != null) {
                this.f15369A++;
                AbstractC4604f fVar2 = fVarArr[i4];
                int a = this.f15373E.m19092a(fVar2.mo6654a());
                if (a == this.f15376H) {
                    this.f15390d.m7311a(fVar2);
                    fVar = fVar2;
                }
                d0VarArr[i4] = new HlsSampleStream(this, a);
                zArr2[i4] = true;
                if (this.f15375G != null) {
                    ((HlsSampleStream) d0VarArr[i4]).m7282b();
                }
                if (this.f15411y && !z4) {
                    SampleQueue c0Var = this.f15403q[this.f15375G[a]];
                    c0Var.m7586m();
                    z4 = c0Var.m7612a(j, true, true) == -1 && c0Var.m7592g() != 0;
                }
            }
        }
        if (this.f15369A == 0) {
            this.f15390d.m7306e();
            this.f15371C = null;
            this.f15397k.clear();
            if (this.f15394h.m18888c()) {
                if (this.f15411y) {
                    SampleQueue[] c0VarArr = this.f15403q;
                    int length = c0VarArr.length;
                    while (i2 < length) {
                        c0VarArr[i2].m7604b();
                        i2++;
                    }
                }
                this.f15394h.m18890b();
            } else {
                m7244q();
            }
        } else {
            if (!this.f15397k.isEmpty() && !C4643i0.m6264a(fVar, c)) {
                if (!this.f15383O) {
                    long j2 = 0;
                    if (j < 0) {
                        j2 = -j;
                    }
                    HlsMediaChunk j3 = m7251j();
                    fVar.mo6649a(j, j2, -9223372036854775807L, this.f15398l, this.f15390d.m7315a(j3, j));
                    if (fVar.mo6641e() == this.f15390d.m7309b().m19094a(j3.f14982c)) {
                        z3 = false;
                        if (z3) {
                            this.f15382N = true;
                            z2 = true;
                            z4 = true;
                            if (z4) {
                                m7260b(j, z2);
                                while (i2 < d0VarArr.length) {
                                    if (d0VarArr[i2] != null) {
                                        zArr2[i2] = true;
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                }
                z3 = true;
                if (z3) {
                }
            }
            z2 = z;
            if (z4) {
            }
        }
        m7264a(d0VarArr);
        this.f15383O = true;
        return z4;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public boolean mo7022b(long j) {
        List<HlsMediaChunk> list;
        long max;
        if (this.f15384P || this.f15394h.m18888c()) {
            return false;
        }
        if (m7250k()) {
            list = Collections.emptyList();
            max = this.f15381M;
        } else {
            list = this.f15398l;
            HlsMediaChunk j2 = m7251j();
            max = j2.mo7296h() ? j2.f14986g : Math.max(this.f15380L, j2.f14985f);
        }
        this.f15390d.m7320a(j, max, list, this.f15396j);
        HlsChunkSource.C4540b bVar = this.f15396j;
        boolean z = bVar.f15303b;
        Chunk dVar = bVar.f15302a;
        HlsMasterPlaylist.C4549a aVar = bVar.f15304c;
        bVar.m7303a();
        if (z) {
            this.f15381M = -9223372036854775807L;
            this.f15384P = true;
            return true;
        } else if (dVar == null) {
            if (aVar != null) {
                this.f15389c.mo7243a(aVar);
            }
            return false;
        } else {
            if (m7271a(dVar)) {
                this.f15381M = -9223372036854775807L;
                HlsMediaChunk jVar = (HlsMediaChunk) dVar;
                jVar.m7299a(this);
                this.f15397k.add(jVar);
                this.f15370B = jVar.f14982c;
            }
            this.f15395i.m7660a(dVar.f14980a, dVar.f14981b, this.f15388b, dVar.f14982c, dVar.f14983d, dVar.f14984e, dVar.f14985f, dVar.f14986g, this.f15394h.m18896a(dVar, this, this.f15393g.mo6415a(dVar.f14981b)));
            return true;
        }
    }

    /* renamed from: b */
    public static DummyTrackOutput m7261b(int i, int i2) {
        C4646o.m6182d("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new DummyTrackOutput();
    }

    /* renamed from: a */
    public void m7275a(long j, boolean z) {
        if (this.f15411y && !m7250k()) {
            int length = this.f15403q.length;
            for (int i = 0; i < length; i++) {
                this.f15403q[i].m7601b(j, z, this.f15378J[i]);
            }
        }
    }

    /* renamed from: a */
    public void m7265a(boolean z) {
        this.f15390d.m7310a(z);
    }

    /* renamed from: a */
    public boolean m7266a(HlsMasterPlaylist.C4549a aVar, long j) {
        return this.f15390d.m7313a(aVar, j);
    }

    /* renamed from: a */
    public int m7277a(int i, FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
        if (m7250k()) {
            return -3;
        }
        int i2 = 0;
        if (!this.f15397k.isEmpty()) {
            int i3 = 0;
            while (i3 < this.f15397k.size() - 1 && m7267a(this.f15397k.get(i3))) {
                i3++;
            }
            C4643i0.m6255a((List) this.f15397k, 0, i3);
            HlsMediaChunk jVar = this.f15397k.get(0);
            Format format = jVar.f14982c;
            if (!format.equals(this.f15371C)) {
                this.f15395i.m7674a(this.f15388b, format, jVar.f14983d, jVar.f14984e, jVar.f14985f);
            }
            this.f15371C = format;
        }
        int a = this.f15403q[i].m7608a(oVar, eVar, z, this.f15384P, this.f15380L);
        if (a == -5 && i == this.f15410x) {
            int k = this.f15403q[i].m7588k();
            while (i2 < this.f15397k.size() && this.f15397k.get(i2).f15314j != k) {
                i2++;
            }
            oVar.f14817a = oVar.f14817a.m19271a(i2 < this.f15397k.size() ? this.f15397k.get(i2).f14982c : this.f15370B);
        }
        return a;
    }

    /* renamed from: a */
    public int m7278a(int i, long j) {
        if (m7250k()) {
            return 0;
        }
        SampleQueue c0Var = this.f15403q[i];
        if (this.f15384P && j > c0Var.m7593f()) {
            return c0Var.m7616a();
        }
        int a = c0Var.m7612a(j, true, true);
        if (a == -1) {
            return 0;
        }
        return a;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7094a(Chunk dVar, long j, long j2) {
        this.f15390d.m7317a(dVar);
        this.f15395i.m7649b(dVar.f14980a, dVar.m7562f(), dVar.m7563e(), dVar.f14981b, this.f15388b, dVar.f14982c, dVar.f14983d, dVar.f14984e, dVar.f14985f, dVar.f14986g, j, j2, dVar.m7565c());
        if (!this.f15412z) {
            mo7022b(this.f15380L);
        } else {
            this.f15389c.mo7111a((AbstractC4545a) this);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7092a(Chunk dVar, long j, long j2, boolean z) {
        this.f15395i.m7658a(dVar.f14980a, dVar.m7562f(), dVar.m7563e(), dVar.f14981b, this.f15388b, dVar.f14982c, dVar.f14983d, dVar.f14984e, dVar.f14985f, dVar.f14986g, j, j2, dVar.m7565c());
        if (!z) {
            m7244q();
            if (this.f15369A > 0) {
                this.f15389c.mo7111a((AbstractC4545a) this);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.C1511c mo7093a(Chunk dVar, long j, long j2, IOException iOException, int i) {
        Loader.C1511c a;
        long c = dVar.m7565c();
        boolean a2 = m7271a(dVar);
        long b = this.f15393g.mo6413b(dVar.f14981b, j2, iOException, i);
        boolean z = false;
        boolean a3 = b != -9223372036854775807L ? this.f15390d.m7316a(dVar, b) : false;
        if (a3) {
            if (a2 && c == 0) {
                ArrayList<HlsMediaChunk> arrayList = this.f15397k;
                if (arrayList.remove(arrayList.size() - 1) == dVar) {
                    z = true;
                }
                Assertions.m6341b(z);
                if (this.f15397k.isEmpty()) {
                    this.f15381M = this.f15380L;
                }
            }
            a = Loader.f3771e;
        } else {
            long a4 = this.f15393g.mo6414a(dVar.f14981b, j2, iOException, i);
            a = a4 != -9223372036854775807L ? Loader.m18891a(false, a4) : Loader.f3772f;
        }
        this.f15395i.m7657a(dVar.f14980a, dVar.m7562f(), dVar.m7563e(), dVar.f14981b, this.f15388b, dVar.f14982c, dVar.f14983d, dVar.f14984e, dVar.f14985f, dVar.f14986g, j, j2, c, iOException, !a.m18886a());
        if (a3) {
            if (!this.f15412z) {
                mo7022b(this.f15380L);
            } else {
                this.f15389c.mo7111a((AbstractC4545a) this);
            }
        }
        return a;
    }

    /* renamed from: a */
    public void m7276a(int i, boolean z, boolean z2) {
        if (!z2) {
            this.f15405s = false;
            this.f15407u = false;
        }
        this.f15387S = i;
        for (SampleQueue c0Var : this.f15403q) {
            c0Var.m7594e(i);
        }
        if (z) {
            for (SampleQueue c0Var2 : this.f15403q) {
                c0Var2.m7585n();
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo7098a(int i, int i2) {
        SampleQueue[] c0VarArr = this.f15403q;
        int length = c0VarArr.length;
        boolean z = false;
        if (i2 == 1) {
            int i3 = this.f15406t;
            if (i3 != -1) {
                if (this.f15405s) {
                    return this.f15404r[i3] == i ? c0VarArr[i3] : m7261b(i, i2);
                }
                this.f15405s = true;
                this.f15404r[i3] = i;
                return c0VarArr[i3];
            } else if (this.f15385Q) {
                return m7261b(i, i2);
            }
        } else if (i2 == 2) {
            int i4 = this.f15408v;
            if (i4 != -1) {
                if (this.f15407u) {
                    return this.f15404r[i4] == i ? c0VarArr[i4] : m7261b(i, i2);
                }
                this.f15407u = true;
                this.f15404r[i4] = i;
                return c0VarArr[i4];
            } else if (this.f15385Q) {
                return m7261b(i, i2);
            }
        } else {
            for (int i5 = 0; i5 < length; i5++) {
                if (this.f15404r[i5] == i) {
                    return this.f15403q[i5];
                }
            }
            if (this.f15385Q) {
                return m7261b(i, i2);
            }
        }
        C4546b bVar = new C4546b(this.f15391e);
        bVar.m7598c(this.f15386R);
        bVar.m7594e(this.f15387S);
        bVar.m7606a(this);
        int i6 = length + 1;
        this.f15404r = Arrays.copyOf(this.f15404r, i6);
        this.f15404r[length] = i;
        this.f15403q = (SampleQueue[]) Arrays.copyOf(this.f15403q, i6);
        this.f15403q[length] = bVar;
        this.f15379K = Arrays.copyOf(this.f15379K, i6);
        boolean[] zArr = this.f15379K;
        if (i2 == 1 || i2 == 2) {
            z = true;
        }
        zArr[length] = z;
        this.f15377I |= this.f15379K[length];
        if (i2 == 1) {
            this.f15405s = true;
            this.f15406t = length;
        } else if (i2 == 2) {
            this.f15407u = true;
            this.f15408v = length;
        }
        if (m7257d(i2) > m7257d(this.f15409w)) {
            this.f15410x = length;
            this.f15409w = i2;
        }
        this.f15378J = Arrays.copyOf(this.f15378J, i6);
        return bVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorOutput
    /* renamed from: a */
    public void mo7100a() {
        this.f15385Q = true;
        this.f15401o.post(this.f15400n);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleQueue.AbstractC4491b
    /* renamed from: a */
    public void mo7095a(Format format) {
        this.f15401o.post(this.f15399m);
    }

    /* renamed from: a */
    public final void m7264a(SampleStream[] d0VarArr) {
        this.f15402p.clear();
        for (SampleStream d0Var : d0VarArr) {
            if (d0Var != null) {
                this.f15402p.add((HlsSampleStream) d0Var);
            }
        }
    }

    /* renamed from: a */
    public final boolean m7267a(HlsMediaChunk jVar) {
        int i = jVar.f15314j;
        int length = this.f15403q.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f15378J[i2] && this.f15403q[i2].m7588k() == i) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static Format m7273a(Format format, Format format2, boolean z) {
        if (format == null) {
            return format2;
        }
        int i = z ? format.f3246d : -1;
        String a = C4643i0.m6262a(format.f3247e, MimeTypes.m6168f(format2.f3250h));
        String d = MimeTypes.m6170d(a);
        if (d == null) {
            d = format2.f3250h;
        }
        return format2.m19256a(format.f3244b, format.f3245c, d, a, i, format.f3255m, format.f3256n, format.f3268z, format.f3241A);
    }

    /* renamed from: a */
    public static boolean m7271a(Chunk dVar) {
        return dVar instanceof HlsMediaChunk;
    }

    /* renamed from: a */
    public static boolean m7274a(Format format, Format format2) {
        String str = format.f3250h;
        String str2 = format2.f3250h;
        int f = MimeTypes.m6168f(str);
        if (f != 3) {
            return f == MimeTypes.m6168f(str2);
        }
        if (!C4643i0.m6264a((Object) str, (Object) str2)) {
            return false;
        }
        return (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || format.f3242B == format2.f3242B;
    }
}
