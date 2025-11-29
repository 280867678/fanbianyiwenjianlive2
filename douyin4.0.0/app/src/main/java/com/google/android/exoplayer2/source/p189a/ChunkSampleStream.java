package com.google.android.exoplayer2.source.p189a;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.p189a.ChunkSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.a.f */
/* loaded from: classes.dex */
public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader.AbstractC2836a<Chunk>, Loader.AbstractC2839d {

    /* renamed from: d */
    private static final String f17816d = "ChunkSampleStream";

    /* renamed from: a */
    public final int f17817a;

    /* renamed from: b */
    long f17818b;

    /* renamed from: c */
    boolean f17819c;

    /* renamed from: e */
    private final int[] f17820e;

    /* renamed from: f */
    private final Format[] f17821f;

    /* renamed from: g */
    private final boolean[] f17822g;

    /* renamed from: h */
    private final T f17823h;

    /* renamed from: i */
    private final SequenceableLoader.AbstractC2761a<ChunkSampleStream<T>> f17824i;

    /* renamed from: j */
    private final MediaSourceEventListener.C2745a f17825j;

    /* renamed from: k */
    private final int f17826k;

    /* renamed from: l */
    private final Loader f17827l = new Loader("Loader:ChunkSampleStream");

    /* renamed from: m */
    private final ChunkHolder f17828m = new ChunkHolder();

    /* renamed from: n */
    private final ArrayList<BaseMediaChunk> f17829n = new ArrayList<>();

    /* renamed from: o */
    private final List<BaseMediaChunk> f17830o = Collections.unmodifiableList(this.f17829n);

    /* renamed from: p */
    private final SampleQueue f17831p;

    /* renamed from: q */
    private final SampleQueue[] f17832q;

    /* renamed from: r */
    private final BaseMediaChunkOutput f17833r;

    /* renamed from: s */
    private Format f17834s;
    @Nullable

    /* renamed from: t */
    private AbstractC2637b<T> f17835t;

    /* renamed from: u */
    private long f17836u;

    /* renamed from: v */
    private long f17837v;

    /* compiled from: ChunkSampleStream.java */
    /* renamed from: com.google.android.exoplayer2.source.a.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC2637b<T extends ChunkSource> {
        /* renamed from: a */
        void mo24665a(ChunkSampleStream<T> fVar);
    }

    public ChunkSampleStream(int i, int[] iArr, Format[] formatArr, T t, SequenceableLoader.AbstractC2761a<ChunkSampleStream<T>> aVar, Allocator bVar, long j, int i2, MediaSourceEventListener.C2745a aVar2) {
        this.f17817a = i;
        this.f17820e = iArr;
        this.f17821f = formatArr;
        this.f17823h = t;
        this.f17824i = aVar;
        this.f17825j = aVar2;
        this.f17826k = i2;
        int i3 = 0;
        int length = iArr == null ? 0 : iArr.length;
        this.f17832q = new SampleQueue[length];
        this.f17822g = new boolean[length];
        int i4 = length + 1;
        int[] iArr2 = new int[i4];
        SampleQueue[] wVarArr = new SampleQueue[i4];
        this.f17831p = new SampleQueue(bVar);
        iArr2[0] = i;
        wVarArr[0] = this.f17831p;
        while (i3 < length) {
            SampleQueue wVar = new SampleQueue(bVar);
            this.f17832q[i3] = wVar;
            int i5 = i3 + 1;
            wVarArr[i5] = wVar;
            iArr2[i5] = iArr[i3];
            i3 = i5;
        }
        this.f17833r = new BaseMediaChunkOutput(iArr2, wVarArr);
        this.f17836u = j;
        this.f17837v = j;
    }

    /* renamed from: a */
    public void m24772a(long j, boolean z) {
        int e = this.f17831p.m23950e();
        this.f17831p.m23970a(j, z, true);
        int e2 = this.f17831p.m23950e();
        if (e2 > e) {
            long j2 = this.f17831p.m23944j();
            int i = 0;
            while (true) {
                SampleQueue[] wVarArr = this.f17832q;
                if (i < wVarArr.length) {
                    wVarArr[i].m23970a(j2, z, this.f17822g[i]);
                    i++;
                } else {
                    m24765b(e2);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public ChunkSampleStream<T>.C2636a m24774a(long j, int i) {
        for (int i2 = 0; i2 < this.f17832q.length; i2++) {
            if (this.f17820e[i2] == i) {
                Assertions.m22985b(!this.f17822g[i2]);
                this.f17822g[i2] = true;
                this.f17832q[i2].m23943k();
                this.f17832q[i2].m23956b(j, true, true);
                return new C2636a(this, this.f17832q[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public T m24777a() {
        return this.f17823h;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        if (this.f17819c) {
            return Long.MIN_VALUE;
        }
        if (m24755h()) {
            return this.f17836u;
        }
        long j = this.f17837v;
        BaseMediaChunk i = m24754i();
        if (!i.mo24357g()) {
            if (this.f17829n.size() > 1) {
                ArrayList<BaseMediaChunk> arrayList = this.f17829n;
                i = arrayList.get(arrayList.size() - 2);
            } else {
                i = null;
            }
        }
        if (i != null) {
            j = Math.max(j, i.f17799h);
        }
        return Math.max(j, this.f17831p.m23945i());
    }

    /* renamed from: a */
    public long m24773a(long j, SeekParameters aaVar) {
        return this.f17823h.mo24107a(j, aaVar);
    }

    /* renamed from: b */
    public void m24763b(long j) {
        boolean z;
        SampleQueue[] wVarArr;
        this.f17837v = j;
        this.f17831p.m23943k();
        if (m24755h()) {
            z = false;
        } else {
            BaseMediaChunk aVar = null;
            int i = 0;
            while (true) {
                if (i >= this.f17829n.size()) {
                    break;
                }
                BaseMediaChunk aVar2 = this.f17829n.get(i);
                int i2 = (aVar2.f17798g > j ? 1 : (aVar2.f17798g == j ? 0 : -1));
                if (i2 == 0 && aVar2.f17787a == C2423C.f15137b) {
                    aVar = aVar2;
                    break;
                } else if (i2 > 0) {
                    break;
                } else {
                    i++;
                }
            }
            if (aVar != null) {
                z = this.f17831p.m23954c(aVar.m24789a(0));
                this.f17818b = Long.MIN_VALUE;
            } else {
                z = this.f17831p.m23956b(j, true, (j > mo23928e() ? 1 : (j == mo23928e() ? 0 : -1)) < 0) != -1;
                this.f17818b = this.f17837v;
            }
        }
        if (z) {
            for (SampleQueue wVar : this.f17832q) {
                wVar.m23943k();
                wVar.m23956b(j, true, false);
            }
            return;
        }
        this.f17836u = j;
        this.f17819c = false;
        this.f17829n.clear();
        if (this.f17827l.m23227b()) {
            this.f17827l.m23225c();
            return;
        }
        this.f17831p.m23975a();
        for (SampleQueue wVar2 : this.f17832q) {
            wVar2.m23975a();
        }
    }

    /* renamed from: f */
    public void m24756f() {
        m24767a((AbstractC2637b) null);
    }

    /* renamed from: a */
    public void m24767a(@Nullable AbstractC2637b<T> bVar) {
        this.f17835t = bVar;
        this.f17831p.m23941m();
        for (SampleQueue wVar : this.f17832q) {
            wVar.m23941m();
        }
        this.f17827l.m23231a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2839d
    /* renamed from: g */
    public void mo23214g() {
        this.f17831p.m23975a();
        for (SampleQueue wVar : this.f17832q) {
            wVar.m23975a();
        }
        AbstractC2637b<T> bVar = this.f17835t;
        if (bVar != null) {
            bVar.mo24665a(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo23933b() {
        return this.f17819c || (!m24755h() && this.f17831p.m23952d());
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: c */
    public void mo23932c() throws IOException {
        this.f17827l.mo23023a();
        if (!this.f17827l.m23227b()) {
            this.f17823h.mo24109a();
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo23935a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (m24755h()) {
            return -3;
        }
        int a = this.f17831p.m23964a(mVar, decoderInputBuffer, z, this.f17819c, this.f17818b);
        if (a == -4) {
            m24775a(this.f17831p.m23948f(), 1);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a_ */
    public int mo23934a_(long j) {
        int i = 0;
        if (m24755h()) {
            return 0;
        }
        if (!this.f17819c || j <= this.f17831p.m23945i()) {
            int b = this.f17831p.m23956b(j, true, true);
            if (b != -1) {
                i = b;
            }
        } else {
            i = this.f17831p.m23940n();
        }
        if (i > 0) {
            m24775a(this.f17831p.m23948f(), i);
        }
        return i;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23223a(Chunk cVar, long j, long j2) {
        this.f17823h.mo24104a(cVar);
        this.f17825j.m24024a(cVar.f17793b, cVar.f17794c, this.f17817a, cVar.f17795d, cVar.f17796e, cVar.f17797f, cVar.f17798g, cVar.f17799h, j, j2, cVar.mo24358e());
        this.f17824i.mo23927a(this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23221a(Chunk cVar, long j, long j2, boolean z) {
        this.f17825j.m24016b(cVar.f17793b, cVar.f17794c, this.f17817a, cVar.f17795d, cVar.f17796e, cVar.f17797f, cVar.f17798g, cVar.f17799h, j, j2, cVar.mo24358e());
        if (!z) {
            this.f17831p.m23975a();
            for (SampleQueue wVar : this.f17832q) {
                wVar.m23975a();
            }
            this.f17824i.mo23927a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[RETURN] */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo23222a(com.google.android.exoplayer2.source.p189a.Chunk r24, long r25, long r27, java.io.IOException r29) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            long r17 = r24.mo24358e()
            boolean r2 = r23.m24771a(r24)
            java.util.ArrayList<com.google.android.exoplayer2.source.a.a> r3 = r0.f17829n
            int r3 = r3.size()
            r4 = 1
            int r3 = r3 - r4
            r21 = 0
            r5 = 0
            int r7 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x0027
            if (r2 == 0) goto L_0x0027
            boolean r5 = r0.m24776a(r3)
            if (r5 != 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r5 = 0
            goto L_0x0028
        L_0x0027:
            r5 = 1
        L_0x0028:
            T extends com.google.android.exoplayer2.source.a.g r6 = r0.f17823h
            r15 = r29
            boolean r6 = r6.mo24103a(r1, r5, r15)
            if (r6 == 0) goto L_0x0059
            if (r5 != 0) goto L_0x003c
            java.lang.String r2 = "ChunkSampleStream"
            java.lang.String r3 = "Ignoring attempt to cancel non-cancelable load."
            android.util.Log.w(r2, r3)
            goto L_0x0059
        L_0x003c:
            if (r2 == 0) goto L_0x0056
            com.google.android.exoplayer2.source.a.a r2 = r0.m24759d(r3)
            if (r2 != r1) goto L_0x0046
            r2 = 1
            goto L_0x0047
        L_0x0046:
            r2 = 0
        L_0x0047:
            com.google.android.exoplayer2.util.Assertions.m22985b(r2)
            java.util.ArrayList<com.google.android.exoplayer2.source.a.a> r2 = r0.f17829n
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0056
            long r2 = r0.f17837v
            r0.f17836u = r2
        L_0x0056:
            r22 = 1
            goto L_0x005b
        L_0x0059:
            r22 = 0
        L_0x005b:
            com.google.android.exoplayer2.source.t$a r2 = r0.f17825j
            com.google.android.exoplayer2.upstream.DataSpec r3 = r1.f17793b
            int r4 = r1.f17794c
            int r5 = r0.f17817a
            com.google.android.exoplayer2.Format r6 = r1.f17795d
            int r7 = r1.f17796e
            java.lang.Object r8 = r1.f17797f
            long r9 = r1.f17798g
            long r11 = r1.f17799h
            r13 = r25
            r15 = r27
            r19 = r29
            r20 = r22
            r2.m24023a(r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17, r19, r20)
            if (r22 == 0) goto L_0x0081
            com.google.android.exoplayer2.source.y$a<com.google.android.exoplayer2.source.a.f<T extends com.google.android.exoplayer2.source.a.g>> r1 = r0.f17824i
            r1.mo23927a(r0)
            r1 = 2
            return r1
        L_0x0081:
            return r21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.p189a.ChunkSampleStream.mo23222a(com.google.android.exoplayer2.source.a.c, long, long, java.io.IOException):int");
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        long j2;
        BaseMediaChunk aVar;
        boolean z = false;
        if (this.f17819c || this.f17827l.m23227b()) {
            return false;
        }
        boolean h = m24755h();
        if (h) {
            aVar = null;
            j2 = this.f17836u;
        } else {
            BaseMediaChunk i = m24754i();
            aVar = i;
            j2 = i.f17799h;
        }
        this.f17823h.mo24102a(aVar, j, j2, this.f17828m);
        boolean z2 = this.f17828m.f17815b;
        Chunk cVar = this.f17828m.f17814a;
        this.f17828m.m24778a();
        if (z2) {
            this.f17836u = C2423C.f15137b;
            this.f17819c = true;
            return true;
        } else if (cVar == null) {
            return false;
        } else {
            if (m24771a(cVar)) {
                BaseMediaChunk aVar2 = (BaseMediaChunk) cVar;
                if (h) {
                    if (aVar2.f17798g == this.f17836u) {
                        z = true;
                    }
                    this.f17818b = z ? Long.MIN_VALUE : this.f17836u;
                    this.f17836u = C2423C.f15137b;
                }
                aVar2.m24788a(this.f17833r);
                this.f17829n.add(aVar2);
            }
            this.f17825j.m24025a(cVar.f17793b, cVar.f17794c, this.f17817a, cVar.f17795d, cVar.f17796e, cVar.f17797f, cVar.f17798g, cVar.f17799h, this.f17827l.m23232a(cVar, this, this.f17826k));
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        if (m24755h()) {
            return this.f17836u;
        }
        if (this.f17819c) {
            return Long.MIN_VALUE;
        }
        return m24754i().f17799h;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
        int size;
        int a;
        if (!this.f17827l.m23227b() && !m24755h() && (size = this.f17829n.size()) > (a = this.f17823h.mo24106a(j, this.f17830o))) {
            while (true) {
                if (a >= size) {
                    a = size;
                    break;
                } else if (!m24776a(a)) {
                    break;
                } else {
                    a++;
                }
            }
            if (a != size) {
                long j2 = m24754i().f17799h;
                BaseMediaChunk d = m24759d(a);
                if (this.f17829n.isEmpty()) {
                    this.f17836u = this.f17837v;
                }
                this.f17819c = false;
                this.f17825j.m24035a(this.f17817a, d.f17798g, j2);
            }
        }
    }

    /* renamed from: a */
    private boolean m24771a(Chunk cVar) {
        return cVar instanceof BaseMediaChunk;
    }

    /* renamed from: a */
    private boolean m24776a(int i) {
        int f;
        BaseMediaChunk aVar = this.f17829n.get(i);
        if (this.f17831p.m23948f() > aVar.m24789a(0)) {
            return true;
        }
        int i2 = 0;
        do {
            SampleQueue[] wVarArr = this.f17832q;
            if (i2 >= wVarArr.length) {
                return false;
            }
            f = wVarArr[i2].m23948f();
            i2++;
        } while (f <= aVar.m24789a(i2));
        return true;
    }

    /* renamed from: h */
    boolean m24755h() {
        return this.f17836u != C2423C.f15137b;
    }

    /* renamed from: b */
    private void m24765b(int i) {
        int b = m24764b(i, 0);
        if (b > 0) {
            C2855ab.m22947a((List) this.f17829n, 0, b);
        }
    }

    /* renamed from: a */
    private void m24775a(int i, int i2) {
        int b = m24764b(i - i2, 0);
        int b2 = i2 == 1 ? b : m24764b(i - 1, b);
        while (b <= b2) {
            m24761c(b);
            b++;
        }
    }

    /* renamed from: c */
    private void m24761c(int i) {
        BaseMediaChunk aVar = this.f17829n.get(i);
        Format format = aVar.f17795d;
        if (!format.equals(this.f17834s)) {
            this.f17825j.m24034a(this.f17817a, format, aVar.f17796e, aVar.f17797f, aVar.f17798g);
        }
        this.f17834s = format;
    }

    /* renamed from: b */
    private int m24764b(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f17829n.size()) {
                return this.f17829n.size() - 1;
            }
        } while (this.f17829n.get(i2).m24789a(0) <= i);
        return i2 - 1;
    }

    /* renamed from: i */
    private BaseMediaChunk m24754i() {
        ArrayList<BaseMediaChunk> arrayList = this.f17829n;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: d */
    private BaseMediaChunk m24759d(int i) {
        BaseMediaChunk aVar = this.f17829n.get(i);
        ArrayList<BaseMediaChunk> arrayList = this.f17829n;
        C2855ab.m22947a((List) arrayList, i, arrayList.size());
        int i2 = 0;
        this.f17831p.m23958b(aVar.m24789a(0));
        while (true) {
            SampleQueue[] wVarArr = this.f17832q;
            if (i2 >= wVarArr.length) {
                return aVar;
            }
            SampleQueue wVar = wVarArr[i2];
            i2++;
            wVar.m23958b(aVar.m24789a(i2));
        }
    }

    /* compiled from: ChunkSampleStream.java */
    /* renamed from: com.google.android.exoplayer2.source.a.f$a */
    /* loaded from: classes.dex */
    public final class C2636a implements SampleStream {

        /* renamed from: a */
        public final ChunkSampleStream<T> f17838a;

        /* renamed from: c */
        private final SampleQueue f17840c;

        /* renamed from: d */
        private final int f17841d;

        /* renamed from: e */
        private boolean f17842e;

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: c */
        public void mo23932c() throws IOException {
        }

        public C2636a(ChunkSampleStream<T> fVar, SampleQueue wVar, int i) {
            this.f17838a = fVar;
            this.f17840c = wVar;
            this.f17841d = i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo23933b() {
            return ChunkSampleStream.this.f17819c || (!ChunkSampleStream.this.m24755h() && this.f17840c.m23952d());
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a_ */
        public int mo23934a_(long j) {
            int i;
            if (!ChunkSampleStream.this.f17819c || j <= this.f17840c.m23945i()) {
                i = this.f17840c.m23956b(j, true, true);
                if (i == -1) {
                    i = 0;
                }
            } else {
                i = this.f17840c.m23940n();
            }
            if (i > 0) {
                m24752d();
            }
            return i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo23935a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            if (ChunkSampleStream.this.m24755h()) {
                return -3;
            }
            int a = this.f17840c.m23964a(mVar, decoderInputBuffer, z, ChunkSampleStream.this.f17819c, ChunkSampleStream.this.f17818b);
            if (a == -4) {
                m24752d();
            }
            return a;
        }

        /* renamed from: a */
        public void m24753a() {
            Assertions.m22985b(ChunkSampleStream.this.f17822g[this.f17841d]);
            ChunkSampleStream.this.f17822g[this.f17841d] = false;
        }

        /* renamed from: d */
        private void m24752d() {
            if (!this.f17842e) {
                ChunkSampleStream.this.f17825j.m24034a(ChunkSampleStream.this.f17820e[this.f17841d], ChunkSampleStream.this.f17821f[this.f17841d], 0, (Object) null, ChunkSampleStream.this.f17837v);
                this.f17842e = true;
            }
        }
    }
}
