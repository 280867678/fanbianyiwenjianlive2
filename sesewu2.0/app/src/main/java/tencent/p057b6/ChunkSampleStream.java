package tencent.p057b6;

import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.DrmSessionManager;
import tencent.p057b6.ChunkSource;
import tencent.p089c6.DashMediaPeriod;
import tencent.p089c6.PlayerEmsgHandler;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p681v6.C5817h0;
import tencent.p712w6.DataSpec;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.Loader;
import tencent.p712w6.StatsDataSource;
import tencent.p774y6.C6958m0;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.SampleQueue;
import tencent.p804z5.SampleStream;
import tencent.p804z5.SequenceableLoader;

/* renamed from: tencent.b6.i */
/* loaded from: classes.dex */
public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader.AbstractC6143b<Chunk>, Loader.AbstractC6147f {

    /* renamed from: a */
    public final int f5895a;

    /* renamed from: b */
    public final int[] f5896b;

    /* renamed from: c */
    public final Format[] f5897c;

    /* renamed from: d */
    public final boolean[] f5898d;

    /* renamed from: e */
    public final T f5899e;

    /* renamed from: f */
    public final SequenceableLoader.AbstractC7160a<ChunkSampleStream<T>> f5900f;

    /* renamed from: g */
    public final MediaSourceEventListener.C7138a f5901g;

    /* renamed from: h */
    public final LoadErrorHandlingPolicy f5902h;

    /* renamed from: i */
    public final Loader f5903i;

    /* renamed from: j */
    public final ChunkHolder f5904j;

    /* renamed from: k */
    public final ArrayList<BaseMediaChunk> f5905k;

    /* renamed from: l */
    public final List<BaseMediaChunk> f5906l;

    /* renamed from: m */
    public final SampleQueue f5907m;

    /* renamed from: n */
    public final SampleQueue[] f5908n;

    /* renamed from: o */
    public final BaseMediaChunkOutput f5909o;

    /* renamed from: p */
    public Chunk f5910p;

    /* renamed from: q */
    public Format f5911q;

    /* renamed from: r */
    public AbstractC1039b<T> f5912r;

    /* renamed from: s */
    public long f5913s;

    /* renamed from: t */
    public long f5914t;

    /* renamed from: u */
    public int f5915u;

    /* renamed from: v */
    public BaseMediaChunk f5916v;

    /* renamed from: w */
    public boolean f5917w;

    /* compiled from: ChunkSampleStream.java */
    /* renamed from: tencent.b6.i$a */
    /* loaded from: classes.dex */
    public final class C1038a implements SampleStream {

        /* renamed from: a */
        public final ChunkSampleStream<T> f5918a;

        /* renamed from: b */
        public final SampleQueue f5919b;

        /* renamed from: c */
        public final int f5920c;

        /* renamed from: d */
        public boolean f5921d;

        public C1038a(ChunkSampleStream<T> iVar, SampleQueue k0Var, int i) {
            this.f5918a = iVar;
            this.f5919b = k0Var;
            this.f5920c = i;
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: a */
        public void mo234a() {
        }

        /* renamed from: b */
        public final void m9719b() {
            if (!this.f5921d) {
                ChunkSampleStream iVar = ChunkSampleStream.this;
                MediaSourceEventListener.C7138a aVar = iVar.f5901g;
                int[] iArr = iVar.f5896b;
                int i = this.f5920c;
                aVar.m355b(iArr[i], iVar.f5897c[i], 0, null, iVar.f5914t);
                this.f5921d = true;
            }
        }

        /* renamed from: c */
        public void m9718c() {
            C5817h0.m2426r(ChunkSampleStream.this.f5898d[this.f5920c]);
            ChunkSampleStream.this.f5898d[this.f5920c] = false;
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: g */
        public boolean mo233g() {
            return !ChunkSampleStream.this.m9721y() && this.f5919b.m279w(ChunkSampleStream.this.f5917w);
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: i */
        public int mo232i(FormatHolder z0Var, DecoderInputBuffer fVar, int i) {
            if (ChunkSampleStream.this.m9721y()) {
                return -3;
            }
            BaseMediaChunk bVar = ChunkSampleStream.this.f5916v;
            if (bVar != null && bVar.m9736e(this.f5920c + 1) <= this.f5919b.m285q()) {
                return -3;
            }
            m9719b();
            return this.f5919b.m306C(z0Var, fVar, i, ChunkSampleStream.this.f5917w);
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: q */
        public int mo231q(long j) {
            if (ChunkSampleStream.this.m9721y()) {
                return 0;
            }
            int s = this.f5919b.m283s(j, ChunkSampleStream.this.f5917w);
            BaseMediaChunk bVar = ChunkSampleStream.this.f5916v;
            if (bVar != null) {
                s = Math.min(s, bVar.m9736e(this.f5920c + 1) - this.f5919b.m285q());
            }
            this.f5919b.m300I(s);
            if (s > 0) {
                m9719b();
            }
            return s;
        }
    }

    /* compiled from: ChunkSampleStream.java */
    /* renamed from: tencent.b6.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC1039b<T extends ChunkSource> {
    }

    public ChunkSampleStream(int i, int[] iArr, Format[] y0VarArr, T t, SequenceableLoader.AbstractC7160a<ChunkSampleStream<T>> aVar, DefaultAllocator nVar, long j, DrmSessionManager xVar, DrmSessionEventListener.C1030a aVar2, LoadErrorHandlingPolicy wVar, MediaSourceEventListener.C7138a aVar3) {
        this.f5895a = i;
        int i2 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f5896b = iArr;
        this.f5897c = y0VarArr == null ? new Format[0] : y0VarArr;
        this.f5899e = t;
        this.f5900f = aVar;
        this.f5901g = aVar3;
        this.f5902h = wVar;
        this.f5903i = new Loader("ChunkSampleStream");
        this.f5904j = new ChunkHolder();
        ArrayList<BaseMediaChunk> arrayList = new ArrayList<>();
        this.f5905k = arrayList;
        this.f5906l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f5908n = new SampleQueue[length];
        this.f5898d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        SampleQueue[] k0VarArr = new SampleQueue[i3];
        Looper myLooper = Looper.myLooper();
        Objects.requireNonNull(myLooper);
        Objects.requireNonNull(xVar);
        Objects.requireNonNull(aVar2);
        SampleQueue k0Var = new SampleQueue(nVar, myLooper, xVar, aVar2);
        this.f5907m = k0Var;
        iArr2[0] = i;
        k0VarArr[0] = k0Var;
        while (i2 < length) {
            SampleQueue g = SampleQueue.m295g(nVar);
            this.f5908n[i2] = g;
            int i4 = i2 + 1;
            k0VarArr[i4] = g;
            iArr2[i4] = this.f5896b[i2];
            i2 = i4;
        }
        this.f5909o = new BaseMediaChunkOutput(iArr2, k0VarArr);
        this.f5913s = j;
        this.f5914t = j;
    }

    /* renamed from: A */
    public final int m9729A(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f5905k.size()) {
                return this.f5905k.size() - 1;
            }
        } while (this.f5905k.get(i2).m9736e(0) <= i);
        return i2 - 1;
    }

    /* renamed from: B */
    public void m9728B(AbstractC1039b<T> bVar) {
        this.f5912r = bVar;
        this.f5907m.m307B();
        for (SampleQueue k0Var : this.f5908n) {
            k0Var.m307B();
        }
        this.f5903i.m1848g(this);
    }

    /* renamed from: C */
    public final void m9727C() {
        this.f5907m.m304E(false);
        for (SampleQueue k0Var : this.f5908n) {
            k0Var.m304E(false);
        }
    }

    /* renamed from: D */
    public void m9726D(long j) {
        BaseMediaChunk bVar;
        boolean z;
        this.f5914t = j;
        if (m9721y()) {
            this.f5913s = j;
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f5905k.size(); i2++) {
            bVar = this.f5905k.get(i2);
            int i3 = (bVar.f5890g > j ? 1 : (bVar.f5890g == j ? 0 : -1));
            if (i3 == 0 && bVar.f5858k == -9223372036854775807L) {
                break;
            } else if (i3 > 0) {
                break;
            }
        }
        bVar = null;
        if (bVar != null) {
            SampleQueue k0Var = this.f5907m;
            int e = bVar.m9736e(0);
            synchronized (k0Var) {
                k0Var.m303F();
                int i4 = k0Var.f27145r;
                if (e >= i4 && e <= k0Var.f27144q + i4) {
                    k0Var.f27148u = Long.MIN_VALUE;
                    k0Var.f27147t = e - i4;
                    z = true;
                }
                z = false;
            }
        } else {
            z = this.f5907m.m302G(j, j < mo217d());
        }
        if (z) {
            this.f5915u = m9729A(this.f5907m.m285q(), 0);
            SampleQueue[] k0VarArr = this.f5908n;
            int length = k0VarArr.length;
            while (i < length) {
                k0VarArr[i].m302G(j, true);
                i++;
            }
            return;
        }
        this.f5913s = j;
        this.f5917w = false;
        this.f5905k.clear();
        this.f5915u = 0;
        if (this.f5903i.m1850e()) {
            this.f5907m.m292j();
            SampleQueue[] k0VarArr2 = this.f5908n;
            int length2 = k0VarArr2.length;
            while (i < length2) {
                k0VarArr2[i].m292j();
                i++;
            }
            this.f5903i.m1853b();
            return;
        }
        this.f5903i.f23556c = null;
        m9727C();
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: a */
    public void mo234a() {
        this.f5903i.m1849f(Integer.MIN_VALUE);
        this.f5907m.m277y();
        if (!this.f5903i.m1850e()) {
            this.f5899e.mo8145a();
        }
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        return this.f5903i.m1850e();
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public long mo217d() {
        if (m9721y()) {
            return this.f5913s;
        }
        if (this.f5917w) {
            return Long.MIN_VALUE;
        }
        return m9723w().f5891h;
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public long mo216e() {
        if (this.f5917w) {
            return Long.MIN_VALUE;
        }
        if (m9721y()) {
            return this.f5913s;
        }
        long j = this.f5914t;
        BaseMediaChunk w = m9723w();
        if (!w.mo8929d()) {
            if (this.f5905k.size() > 1) {
                ArrayList<BaseMediaChunk> arrayList = this.f5905k;
                w = arrayList.get(arrayList.size() - 2);
            } else {
                w = null;
            }
        }
        if (w != null) {
            j = Math.max(j, w.f5891h);
        }
        return Math.max(j, this.f5907m.m287o());
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    public boolean mo215f(long j) {
        long j2;
        List<BaseMediaChunk> list;
        int i = 0;
        if (this.f5917w || this.f5903i.m1850e() || this.f5903i.m1851d()) {
            return false;
        }
        boolean y = m9721y();
        if (y) {
            list = Collections.emptyList();
            j2 = this.f5913s;
        } else {
            list = this.f5906l;
            j2 = m9723w().f5891h;
        }
        this.f5899e.mo8140i(j, j2, list, this.f5904j);
        ChunkHolder hVar = this.f5904j;
        boolean z = hVar.f5894b;
        Chunk fVar = hVar.f5893a;
        hVar.f5893a = null;
        hVar.f5894b = false;
        if (z) {
            this.f5913s = -9223372036854775807L;
            this.f5917w = true;
            return true;
        } else if (fVar == null) {
            return false;
        } else {
            this.f5910p = fVar;
            if (fVar instanceof BaseMediaChunk) {
                BaseMediaChunk bVar = (BaseMediaChunk) fVar;
                if (y) {
                    long j3 = bVar.f5890g;
                    long j4 = this.f5913s;
                    if (j3 != j4) {
                        this.f5907m.f27148u = j4;
                        for (SampleQueue k0Var : this.f5908n) {
                            k0Var.f27148u = this.f5913s;
                        }
                    }
                    this.f5913s = -9223372036854775807L;
                }
                BaseMediaChunkOutput dVar = this.f5909o;
                bVar.f5860m = dVar;
                int[] iArr = new int[dVar.f5866b.length];
                while (true) {
                    SampleQueue[] k0VarArr = dVar.f5866b;
                    if (i >= k0VarArr.length) {
                        break;
                    }
                    iArr[i] = k0VarArr[i].m281u();
                    i++;
                }
                bVar.f5861n = iArr;
                this.f5905k.add(bVar);
            } else if (fVar instanceof InitializationChunk) {
                ((InitializationChunk) fVar).f5931k = this.f5909o;
            }
            this.f5901g.m343n(new LoadEventInfo(fVar.f5884a, fVar.f5885b, this.f5903i.m1847h(fVar, this, ((DefaultLoadErrorHandlingPolicy) this.f5902h).m1860a(fVar.f5886c))), fVar.f5886c, this.f5895a, fVar.f5887d, fVar.f5888e, fVar.f5889f, fVar.f5890g, fVar.f5891h);
            return true;
        }
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: g */
    public boolean mo233g() {
        return !m9721y() && this.f5907m.m279w(this.f5917w);
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public void mo214h(long j) {
        if (!this.f5903i.m1851d() && !m9721y()) {
            if (this.f5903i.m1850e()) {
                Chunk fVar = this.f5910p;
                Objects.requireNonNull(fVar);
                boolean z = fVar instanceof BaseMediaChunk;
                if ((!z || !m9722x(this.f5905k.size() - 1)) && this.f5899e.mo8143e(j, fVar, this.f5906l)) {
                    this.f5903i.m1853b();
                    if (z) {
                        this.f5916v = (BaseMediaChunk) fVar;
                        return;
                    }
                    return;
                }
                return;
            }
            int f = this.f5899e.mo8142f(j, this.f5906l);
            if (f < this.f5905k.size()) {
                C5817h0.m2426r(!this.f5903i.m1850e());
                int size = this.f5905k.size();
                while (true) {
                    if (f >= size) {
                        f = -1;
                        break;
                    } else if (!m9722x(f)) {
                        break;
                    } else {
                        f++;
                    }
                }
                if (f != -1) {
                    long j2 = m9723w().f5891h;
                    BaseMediaChunk v = m9724v(f);
                    if (this.f5905k.isEmpty()) {
                        this.f5913s = this.f5914t;
                    }
                    this.f5917w = false;
                    this.f5901g.m341p(this.f5895a, v.f5890g, j2);
                }
            }
        }
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: i */
    public int mo232i(FormatHolder z0Var, DecoderInputBuffer fVar, int i) {
        if (m9721y()) {
            return -3;
        }
        BaseMediaChunk bVar = this.f5916v;
        if (bVar != null && bVar.m9736e(0) <= this.f5907m.m285q()) {
            return -3;
        }
        m9720z();
        return this.f5907m.m306C(z0Var, fVar, i, this.f5917w);
    }

    @Override // tencent.p712w6.Loader.AbstractC6147f
    /* renamed from: j */
    public void mo331j() {
        this.f5907m.m305D();
        for (SampleQueue k0Var : this.f5908n) {
            k0Var.m305D();
        }
        this.f5899e.release();
        AbstractC1039b<T> bVar = this.f5912r;
        if (bVar != null) {
            DashMediaPeriod eVar = (DashMediaPeriod) bVar;
            synchronized (eVar) {
                PlayerEmsgHandler.C1252c remove = eVar.f6523m.remove(this);
                if (remove != null) {
                    remove.f6584a.m305D();
                }
            }
        }
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: k */
    public void mo330k(Chunk fVar, long j, long j2, boolean z) {
        Chunk fVar2 = fVar;
        this.f5910p = null;
        this.f5916v = null;
        long j3 = fVar2.f5884a;
        DataSpec mVar = fVar2.f5885b;
        StatsDataSource b0Var = fVar2.f5892i;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f5902h);
        this.f5901g.m352e(xVar, fVar2.f5886c, this.f5895a, fVar2.f5887d, fVar2.f5888e, fVar2.f5889f, fVar2.f5890g, fVar2.f5891h);
        if (!z) {
            if (m9721y()) {
                m9727C();
            } else if (fVar2 instanceof BaseMediaChunk) {
                m9724v(this.f5905k.size() - 1);
                if (this.f5905k.isEmpty()) {
                    this.f5913s = this.f5914t;
                }
            }
            this.f5900f.mo212j(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0110  */
    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p712w6.Loader.C6144c mo329p(tencent.p057b6.Chunk r28, long r29, long r31, java.io.IOException r33, int r34) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p057b6.ChunkSampleStream.mo329p(tencent.w6.x$e, long, long, java.io.IOException, int):tencent.w6.x$c");
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: q */
    public int mo231q(long j) {
        if (m9721y()) {
            return 0;
        }
        int s = this.f5907m.m283s(j, this.f5917w);
        BaseMediaChunk bVar = this.f5916v;
        if (bVar != null) {
            s = Math.min(s, bVar.m9736e(0) - this.f5907m.m285q());
        }
        this.f5907m.m300I(s);
        m9720z();
        return s;
    }

    @Override // tencent.p712w6.Loader.AbstractC6143b
    /* renamed from: r */
    public void mo327r(Chunk fVar, long j, long j2) {
        Chunk fVar2 = fVar;
        this.f5910p = null;
        this.f5899e.mo8141g(fVar2);
        long j3 = fVar2.f5884a;
        DataSpec mVar = fVar2.f5885b;
        StatsDataSource b0Var = fVar2.f5892i;
        LoadEventInfo xVar = new LoadEventInfo(j3, mVar, b0Var.f23433c, b0Var.f23434d, j, j2, b0Var.f23432b);
        Objects.requireNonNull(this.f5902h);
        this.f5901g.m349h(xVar, fVar2.f5886c, this.f5895a, fVar2.f5887d, fVar2.f5888e, fVar2.f5889f, fVar2.f5890g, fVar2.f5891h);
        this.f5900f.mo212j(this);
    }

    /* renamed from: t */
    public void m9725t(long j, boolean z) {
        long j2;
        if (!m9721y()) {
            SampleQueue k0Var = this.f5907m;
            int i = k0Var.f27145r;
            k0Var.m293i(j, z, true);
            SampleQueue k0Var2 = this.f5907m;
            int i2 = k0Var2.f27145r;
            if (i2 > i) {
                synchronized (k0Var2) {
                    j2 = k0Var2.f27144q == 0 ? Long.MIN_VALUE : k0Var2.f27142o[k0Var2.f27146s];
                }
                int i3 = 0;
                while (true) {
                    SampleQueue[] k0VarArr = this.f5908n;
                    if (i3 >= k0VarArr.length) {
                        break;
                    }
                    k0VarArr[i3].m293i(j2, z, this.f5898d[i3]);
                    i3++;
                }
            }
            int min = Math.min(m9729A(i2, 0), this.f5915u);
            if (min > 0) {
                C6958m0.m638O(this.f5905k, 0, min);
                this.f5915u -= min;
            }
        }
    }

    /* renamed from: v */
    public final BaseMediaChunk m9724v(int i) {
        BaseMediaChunk bVar = this.f5905k.get(i);
        ArrayList<BaseMediaChunk> arrayList = this.f5905k;
        C6958m0.m638O(arrayList, i, arrayList.size());
        this.f5915u = Math.max(this.f5915u, this.f5905k.size());
        int i2 = 0;
        this.f5907m.m290l(bVar.m9736e(0));
        while (true) {
            SampleQueue[] k0VarArr = this.f5908n;
            if (i2 >= k0VarArr.length) {
                return bVar;
            }
            SampleQueue k0Var = k0VarArr[i2];
            i2++;
            k0Var.m290l(bVar.m9736e(i2));
        }
    }

    /* renamed from: w */
    public final BaseMediaChunk m9723w() {
        ArrayList<BaseMediaChunk> arrayList = this.f5905k;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: x */
    public final boolean m9722x(int i) {
        int q;
        BaseMediaChunk bVar = this.f5905k.get(i);
        if (this.f5907m.m285q() > bVar.m9736e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            SampleQueue[] k0VarArr = this.f5908n;
            if (i2 >= k0VarArr.length) {
                return false;
            }
            q = k0VarArr[i2].m285q();
            i2++;
        } while (q <= bVar.m9736e(i2));
        return true;
    }

    /* renamed from: y */
    public boolean m9721y() {
        return this.f5913s != -9223372036854775807L;
    }

    /* renamed from: z */
    public final void m9720z() {
        int A = m9729A(this.f5907m.m285q(), this.f5915u - 1);
        while (true) {
            int i = this.f5915u;
            if (i <= A) {
                this.f5915u = i + 1;
                BaseMediaChunk bVar = this.f5905k.get(i);
                Format y0Var = bVar.f5887d;
                if (!y0Var.equals(this.f5911q)) {
                    this.f5901g.m355b(this.f5895a, y0Var, bVar.f5888e, bVar.f5889f, bVar.f5890g);
                }
                this.f5911q = y0Var;
            } else {
                return;
            }
        }
    }
}
