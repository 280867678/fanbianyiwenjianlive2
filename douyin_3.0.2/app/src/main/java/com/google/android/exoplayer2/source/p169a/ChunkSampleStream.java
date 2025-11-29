package com.google.android.exoplayer2.source.p169a;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.p169a.ChunkSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.a.f */
/* loaded from: classes.dex */
public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader.AbstractC2474a<Chunk>, Loader.AbstractC2477d {

    /* renamed from: d */
    private static final String f15790d = "ChunkSampleStream";

    /* renamed from: a */
    public final int f15791a;

    /* renamed from: b */
    long f15792b;

    /* renamed from: c */
    boolean f15793c;

    /* renamed from: e */
    private final int[] f15794e;

    /* renamed from: f */
    private final Format[] f15795f;

    /* renamed from: g */
    private final boolean[] f15796g;

    /* renamed from: h */
    private final T f15797h;

    /* renamed from: i */
    private final SequenceableLoader.AbstractC2399a<ChunkSampleStream<T>> f15798i;

    /* renamed from: j */
    private final MediaSourceEventListener.C2383a f15799j;

    /* renamed from: k */
    private final int f15800k;

    /* renamed from: l */
    private final Loader f15801l = new Loader("Loader:ChunkSampleStream");

    /* renamed from: m */
    private final ChunkHolder f15802m = new ChunkHolder();

    /* renamed from: n */
    private final ArrayList<BaseMediaChunk> f15803n = new ArrayList<>();

    /* renamed from: o */
    private final List<BaseMediaChunk> f15804o = Collections.unmodifiableList(this.f15803n);

    /* renamed from: p */
    private final SampleQueue f15805p;

    /* renamed from: q */
    private final SampleQueue[] f15806q;

    /* renamed from: r */
    private final BaseMediaChunkOutput f15807r;

    /* renamed from: s */
    private Format f15808s;
    @Nullable

    /* renamed from: t */
    private AbstractC2275b<T> f15809t;

    /* renamed from: u */
    private long f15810u;

    /* renamed from: v */
    private long f15811v;

    /* compiled from: ChunkSampleStream.java */
    /* renamed from: com.google.android.exoplayer2.source.a.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC2275b<T extends ChunkSource> {
        /* renamed from: a */
        void mo22080a(ChunkSampleStream<T> fVar);
    }

    public ChunkSampleStream(int i, int[] iArr, Format[] formatArr, T t, SequenceableLoader.AbstractC2399a<ChunkSampleStream<T>> aVar, Allocator bVar, long j, int i2, MediaSourceEventListener.C2383a aVar2) {
        this.f15791a = i;
        this.f15794e = iArr;
        this.f15795f = formatArr;
        this.f15797h = t;
        this.f15798i = aVar;
        this.f15799j = aVar2;
        this.f15800k = i2;
        int i3 = 0;
        int length = iArr == null ? 0 : iArr.length;
        this.f15806q = new SampleQueue[length];
        this.f15796g = new boolean[length];
        int i4 = length + 1;
        int[] iArr2 = new int[i4];
        SampleQueue[] wVarArr = new SampleQueue[i4];
        this.f15805p = new SampleQueue(bVar);
        iArr2[0] = i;
        wVarArr[0] = this.f15805p;
        while (i3 < length) {
            SampleQueue wVar = new SampleQueue(bVar);
            this.f15806q[i3] = wVar;
            int i5 = i3 + 1;
            wVarArr[i5] = wVar;
            iArr2[i5] = iArr[i3];
            i3 = i5;
        }
        this.f15807r = new BaseMediaChunkOutput(iArr2, wVarArr);
        this.f15810u = j;
        this.f15811v = j;
    }

    /* renamed from: a */
    public void m22187a(long j, boolean z) {
        int e = this.f15805p.m21365e();
        this.f15805p.m21385a(j, z, true);
        int e2 = this.f15805p.m21365e();
        if (e2 > e) {
            long j2 = this.f15805p.m21359j();
            int i = 0;
            while (true) {
                SampleQueue[] wVarArr = this.f15806q;
                if (i < wVarArr.length) {
                    wVarArr[i].m21385a(j2, z, this.f15796g[i]);
                    i++;
                } else {
                    m22180b(e2);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public ChunkSampleStream<T>.C2274a m22189a(long j, int i) {
        for (int i2 = 0; i2 < this.f15806q.length; i2++) {
            if (this.f15794e[i2] == i) {
                Assertions.m20400b(!this.f15796g[i2]);
                this.f15796g[i2] = true;
                this.f15806q[i2].m21358k();
                this.f15806q[i2].m21371b(j, true, true);
                return new C2274a(this, this.f15806q[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public T m22192a() {
        return this.f15797h;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        if (this.f15793c) {
            return Long.MIN_VALUE;
        }
        if (m22170h()) {
            return this.f15810u;
        }
        long j = this.f15811v;
        BaseMediaChunk i = m22169i();
        if (!i.mo21772g()) {
            if (this.f15803n.size() > 1) {
                ArrayList<BaseMediaChunk> arrayList = this.f15803n;
                i = arrayList.get(arrayList.size() - 2);
            } else {
                i = null;
            }
        }
        if (i != null) {
            j = Math.max(j, i.f15773h);
        }
        return Math.max(j, this.f15805p.m21360i());
    }

    /* renamed from: a */
    public long m22188a(long j, SeekParameters aaVar) {
        return this.f15797h.mo21522a(j, aaVar);
    }

    /* renamed from: b */
    public void m22178b(long j) {
        boolean z;
        SampleQueue[] wVarArr;
        this.f15811v = j;
        this.f15805p.m21358k();
        if (m22170h()) {
            z = false;
        } else {
            BaseMediaChunk aVar = null;
            int i = 0;
            while (true) {
                if (i >= this.f15803n.size()) {
                    break;
                }
                BaseMediaChunk aVar2 = this.f15803n.get(i);
                int i2 = (aVar2.f15772g > j ? 1 : (aVar2.f15772g == j ? 0 : -1));
                if (i2 == 0 && aVar2.f15761a == C2061C.f13111b) {
                    aVar = aVar2;
                    break;
                } else if (i2 > 0) {
                    break;
                } else {
                    i++;
                }
            }
            if (aVar != null) {
                z = this.f15805p.m21369c(aVar.m22204a(0));
                this.f15792b = Long.MIN_VALUE;
            } else {
                z = this.f15805p.m21371b(j, true, (j > mo21343e() ? 1 : (j == mo21343e() ? 0 : -1)) < 0) != -1;
                this.f15792b = this.f15811v;
            }
        }
        if (z) {
            for (SampleQueue wVar : this.f15806q) {
                wVar.m21358k();
                wVar.m21371b(j, true, false);
            }
            return;
        }
        this.f15810u = j;
        this.f15793c = false;
        this.f15803n.clear();
        if (this.f15801l.m20642b()) {
            this.f15801l.m20640c();
            return;
        }
        this.f15805p.m21390a();
        for (SampleQueue wVar2 : this.f15806q) {
            wVar2.m21390a();
        }
    }

    /* renamed from: f */
    public void m22171f() {
        m22182a((AbstractC2275b) null);
    }

    /* renamed from: a */
    public void m22182a(@Nullable AbstractC2275b<T> bVar) {
        this.f15809t = bVar;
        this.f15805p.m21356m();
        for (SampleQueue wVar : this.f15806q) {
            wVar.m21356m();
        }
        this.f15801l.m20646a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2477d
    /* renamed from: g */
    public void mo20629g() {
        this.f15805p.m21390a();
        for (SampleQueue wVar : this.f15806q) {
            wVar.m21390a();
        }
        AbstractC2275b<T> bVar = this.f15809t;
        if (bVar != null) {
            bVar.mo22080a(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo21348b() {
        return this.f15793c || (!m22170h() && this.f15805p.m21367d());
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: c */
    public void mo21347c() throws IOException {
        this.f15801l.mo20438a();
        if (!this.f15801l.m20642b()) {
            this.f15797h.mo21524a();
        }
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo21350a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (m22170h()) {
            return -3;
        }
        int a = this.f15805p.m21379a(mVar, decoderInputBuffer, z, this.f15793c, this.f15792b);
        if (a == -4) {
            m22190a(this.f15805p.m21363f(), 1);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a_ */
    public int mo21349a_(long j) {
        int i = 0;
        if (m22170h()) {
            return 0;
        }
        if (!this.f15793c || j <= this.f15805p.m21360i()) {
            int b = this.f15805p.m21371b(j, true, true);
            if (b != -1) {
                i = b;
            }
        } else {
            i = this.f15805p.m21355n();
        }
        if (i > 0) {
            m22190a(this.f15805p.m21363f(), i);
        }
        return i;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20638a(Chunk cVar, long j, long j2) {
        this.f15797h.mo21519a(cVar);
        this.f15799j.m21439a(cVar.f15767b, cVar.f15768c, this.f15791a, cVar.f15769d, cVar.f15770e, cVar.f15771f, cVar.f15772g, cVar.f15773h, j, j2, cVar.mo21773e());
        this.f15798i.mo21342a(this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20636a(Chunk cVar, long j, long j2, boolean z) {
        this.f15799j.m21431b(cVar.f15767b, cVar.f15768c, this.f15791a, cVar.f15769d, cVar.f15770e, cVar.f15771f, cVar.f15772g, cVar.f15773h, j, j2, cVar.mo21773e());
        if (!z) {
            this.f15805p.m21390a();
            for (SampleQueue wVar : this.f15806q) {
                wVar.m21390a();
            }
            this.f15798i.mo21342a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[RETURN] */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo20637a(com.google.android.exoplayer2.source.p169a.Chunk r24, long r25, long r27, java.io.IOException r29) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            long r17 = r24.mo21773e()
            boolean r2 = r23.m22186a(r24)
            java.util.ArrayList<com.google.android.exoplayer2.source.a.a> r3 = r0.f15803n
            int r3 = r3.size()
            r4 = 1
            int r3 = r3 - r4
            r21 = 0
            r5 = 0
            int r7 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x0027
            if (r2 == 0) goto L_0x0027
            boolean r5 = r0.m22191a(r3)
            if (r5 != 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r5 = 0
            goto L_0x0028
        L_0x0027:
            r5 = 1
        L_0x0028:
            T extends com.google.android.exoplayer2.source.a.g r6 = r0.f15797h
            r15 = r29
            boolean r6 = r6.mo21518a(r1, r5, r15)
            if (r6 == 0) goto L_0x0059
            if (r5 != 0) goto L_0x003c
            java.lang.String r2 = "ChunkSampleStream"
            java.lang.String r3 = "Ignoring attempt to cancel non-cancelable load."
            android.util.Log.w(r2, r3)
            goto L_0x0059
        L_0x003c:
            if (r2 == 0) goto L_0x0056
            com.google.android.exoplayer2.source.a.a r2 = r0.m22174d(r3)
            if (r2 != r1) goto L_0x0046
            r2 = 1
            goto L_0x0047
        L_0x0046:
            r2 = 0
        L_0x0047:
            com.google.android.exoplayer2.util.Assertions.m20400b(r2)
            java.util.ArrayList<com.google.android.exoplayer2.source.a.a> r2 = r0.f15803n
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0056
            long r2 = r0.f15811v
            r0.f15810u = r2
        L_0x0056:
            r22 = 1
            goto L_0x005b
        L_0x0059:
            r22 = 0
        L_0x005b:
            com.google.android.exoplayer2.source.t$a r2 = r0.f15799j
            com.google.android.exoplayer2.upstream.DataSpec r3 = r1.f15767b
            int r4 = r1.f15768c
            int r5 = r0.f15791a
            com.google.android.exoplayer2.Format r6 = r1.f15769d
            int r7 = r1.f15770e
            java.lang.Object r8 = r1.f15771f
            long r9 = r1.f15772g
            long r11 = r1.f15773h
            r13 = r25
            r15 = r27
            r19 = r29
            r20 = r22
            r2.m21438a(r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17, r19, r20)
            if (r22 == 0) goto L_0x0081
            com.google.android.exoplayer2.source.y$a<com.google.android.exoplayer2.source.a.f<T extends com.google.android.exoplayer2.source.a.g>> r1 = r0.f15798i
            r1.mo21342a(r0)
            r1 = 2
            return r1
        L_0x0081:
            return r21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.p169a.ChunkSampleStream.mo20637a(com.google.android.exoplayer2.source.a.c, long, long, java.io.IOException):int");
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        long j2;
        BaseMediaChunk aVar;
        boolean z = false;
        if (this.f15793c || this.f15801l.m20642b()) {
            return false;
        }
        boolean h = m22170h();
        if (h) {
            aVar = null;
            j2 = this.f15810u;
        } else {
            BaseMediaChunk i = m22169i();
            aVar = i;
            j2 = i.f15773h;
        }
        this.f15797h.mo21517a(aVar, j, j2, this.f15802m);
        boolean z2 = this.f15802m.f15789b;
        Chunk cVar = this.f15802m.f15788a;
        this.f15802m.m22193a();
        if (z2) {
            this.f15810u = C2061C.f13111b;
            this.f15793c = true;
            return true;
        } else if (cVar == null) {
            return false;
        } else {
            if (m22186a(cVar)) {
                BaseMediaChunk aVar2 = (BaseMediaChunk) cVar;
                if (h) {
                    if (aVar2.f15772g == this.f15810u) {
                        z = true;
                    }
                    this.f15792b = z ? Long.MIN_VALUE : this.f15810u;
                    this.f15810u = C2061C.f13111b;
                }
                aVar2.m22203a(this.f15807r);
                this.f15803n.add(aVar2);
            }
            this.f15799j.m21440a(cVar.f15767b, cVar.f15768c, this.f15791a, cVar.f15769d, cVar.f15770e, cVar.f15771f, cVar.f15772g, cVar.f15773h, this.f15801l.m20647a(cVar, this, this.f15800k));
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        if (m22170h()) {
            return this.f15810u;
        }
        if (this.f15793c) {
            return Long.MIN_VALUE;
        }
        return m22169i().f15773h;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
        int size;
        int a;
        if (!this.f15801l.m20642b() && !m22170h() && (size = this.f15803n.size()) > (a = this.f15797h.mo21521a(j, this.f15804o))) {
            while (true) {
                if (a >= size) {
                    a = size;
                    break;
                } else if (!m22191a(a)) {
                    break;
                } else {
                    a++;
                }
            }
            if (a != size) {
                long j2 = m22169i().f15773h;
                BaseMediaChunk d = m22174d(a);
                if (this.f15803n.isEmpty()) {
                    this.f15810u = this.f15811v;
                }
                this.f15793c = false;
                this.f15799j.m21450a(this.f15791a, d.f15772g, j2);
            }
        }
    }

    /* renamed from: a */
    private boolean m22186a(Chunk cVar) {
        return cVar instanceof BaseMediaChunk;
    }

    /* renamed from: a */
    private boolean m22191a(int i) {
        int f;
        BaseMediaChunk aVar = this.f15803n.get(i);
        if (this.f15805p.m21363f() > aVar.m22204a(0)) {
            return true;
        }
        int i2 = 0;
        do {
            SampleQueue[] wVarArr = this.f15806q;
            if (i2 >= wVarArr.length) {
                return false;
            }
            f = wVarArr[i2].m21363f();
            i2++;
        } while (f <= aVar.m22204a(i2));
        return true;
    }

    /* renamed from: h */
    boolean m22170h() {
        return this.f15810u != C2061C.f13111b;
    }

    /* renamed from: b */
    private void m22180b(int i) {
        int b = m22179b(i, 0);
        if (b > 0) {
            C2493ab.m20362a((List) this.f15803n, 0, b);
        }
    }

    /* renamed from: a */
    private void m22190a(int i, int i2) {
        int b = m22179b(i - i2, 0);
        int b2 = i2 == 1 ? b : m22179b(i - 1, b);
        while (b <= b2) {
            m22176c(b);
            b++;
        }
    }

    /* renamed from: c */
    private void m22176c(int i) {
        BaseMediaChunk aVar = this.f15803n.get(i);
        Format format = aVar.f15769d;
        if (!format.equals(this.f15808s)) {
            this.f15799j.m21449a(this.f15791a, format, aVar.f15770e, aVar.f15771f, aVar.f15772g);
        }
        this.f15808s = format;
    }

    /* renamed from: b */
    private int m22179b(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f15803n.size()) {
                return this.f15803n.size() - 1;
            }
        } while (this.f15803n.get(i2).m22204a(0) <= i);
        return i2 - 1;
    }

    /* renamed from: i */
    private BaseMediaChunk m22169i() {
        ArrayList<BaseMediaChunk> arrayList = this.f15803n;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: d */
    private BaseMediaChunk m22174d(int i) {
        BaseMediaChunk aVar = this.f15803n.get(i);
        ArrayList<BaseMediaChunk> arrayList = this.f15803n;
        C2493ab.m20362a((List) arrayList, i, arrayList.size());
        int i2 = 0;
        this.f15805p.m21373b(aVar.m22204a(0));
        while (true) {
            SampleQueue[] wVarArr = this.f15806q;
            if (i2 >= wVarArr.length) {
                return aVar;
            }
            SampleQueue wVar = wVarArr[i2];
            i2++;
            wVar.m21373b(aVar.m22204a(i2));
        }
    }

    /* compiled from: ChunkSampleStream.java */
    /* renamed from: com.google.android.exoplayer2.source.a.f$a */
    /* loaded from: classes.dex */
    public final class C2274a implements SampleStream {

        /* renamed from: a */
        public final ChunkSampleStream<T> f15812a;

        /* renamed from: c */
        private final SampleQueue f15814c;

        /* renamed from: d */
        private final int f15815d;

        /* renamed from: e */
        private boolean f15816e;

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: c */
        public void mo21347c() throws IOException {
        }

        public C2274a(ChunkSampleStream<T> fVar, SampleQueue wVar, int i) {
            this.f15812a = fVar;
            this.f15814c = wVar;
            this.f15815d = i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo21348b() {
            return ChunkSampleStream.this.f15793c || (!ChunkSampleStream.this.m22170h() && this.f15814c.m21367d());
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a_ */
        public int mo21349a_(long j) {
            int i;
            if (!ChunkSampleStream.this.f15793c || j <= this.f15814c.m21360i()) {
                i = this.f15814c.m21371b(j, true, true);
                if (i == -1) {
                    i = 0;
                }
            } else {
                i = this.f15814c.m21355n();
            }
            if (i > 0) {
                m22167d();
            }
            return i;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo21350a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            if (ChunkSampleStream.this.m22170h()) {
                return -3;
            }
            int a = this.f15814c.m21379a(mVar, decoderInputBuffer, z, ChunkSampleStream.this.f15793c, ChunkSampleStream.this.f15792b);
            if (a == -4) {
                m22167d();
            }
            return a;
        }

        /* renamed from: a */
        public void m22168a() {
            Assertions.m20400b(ChunkSampleStream.this.f15796g[this.f15815d]);
            ChunkSampleStream.this.f15796g[this.f15815d] = false;
        }

        /* renamed from: d */
        private void m22167d() {
            if (!this.f15816e) {
                ChunkSampleStream.this.f15799j.m21449a(ChunkSampleStream.this.f15794e[this.f15815d], ChunkSampleStream.this.f15795f[this.f15815d], 0, (Object) null, ChunkSampleStream.this.f15811v);
                this.f15816e = true;
            }
        }
    }
}
