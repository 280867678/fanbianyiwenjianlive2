package p067e.p170j.p171a.p172a.p196r0.p198i0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.Loader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p196r0.SampleQueue;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p196r0.SequenceableLoader;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.r0.i0.g */
/* loaded from: classes.dex */
public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader.AbstractC1510b<Chunk>, Loader.AbstractC1514f {

    /* renamed from: b */
    public final int f15006b;

    /* renamed from: c */
    public final int[] f15007c;

    /* renamed from: d */
    public final Format[] f15008d;

    /* renamed from: e */
    public final boolean[] f15009e;

    /* renamed from: f */
    public final T f15010f;

    /* renamed from: g */
    public final SequenceableLoader.AbstractC4494a<ChunkSampleStream<T>> f15011g;

    /* renamed from: h */
    public final MediaSourceEventListener.C4483a f15012h;

    /* renamed from: i */
    public final LoadErrorHandlingPolicy f15013i;

    /* renamed from: j */
    public final Loader f15014j = new Loader("Loader:ChunkSampleStream");

    /* renamed from: k */
    public final ChunkHolder f15015k = new ChunkHolder();

    /* renamed from: l */
    public final ArrayList<BaseMediaChunk> f15016l = new ArrayList<>();

    /* renamed from: m */
    public final List<BaseMediaChunk> f15017m = Collections.unmodifiableList(this.f15016l);

    /* renamed from: n */
    public final SampleQueue f15018n;

    /* renamed from: o */
    public final SampleQueue[] f15019o;

    /* renamed from: p */
    public final BaseMediaChunkOutput f15020p;

    /* renamed from: q */
    public Format f15021q;
    @Nullable

    /* renamed from: r */
    public AbstractC4504b<T> f15022r;

    /* renamed from: s */
    public long f15023s;

    /* renamed from: t */
    public long f15024t;

    /* renamed from: u */
    public int f15025u;

    /* renamed from: v */
    public long f15026v;

    /* renamed from: w */
    public boolean f15027w;

    /* compiled from: ChunkSampleStream.java */
    /* renamed from: e.j.a.a.r0.i0.g$a */
    /* loaded from: classes.dex */
    public final class C4503a implements SampleStream {

        /* renamed from: b */
        public final ChunkSampleStream<T> f15028b;

        /* renamed from: c */
        public final SampleQueue f15029c;

        /* renamed from: d */
        public final int f15030d;

        /* renamed from: e */
        public boolean f15031e;

        public C4503a(ChunkSampleStream<T> gVar, SampleQueue c0Var, int i) {
            this.f15028b = gVar;
            this.f15029c = c0Var;
            this.f15030d = i;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        /* renamed from: a */
        public int mo7058a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
            if (ChunkSampleStream.this.m7534j()) {
                return -3;
            }
            m7531b();
            SampleQueue c0Var = this.f15029c;
            ChunkSampleStream gVar = ChunkSampleStream.this;
            return c0Var.m7608a(oVar, eVar, z, gVar.f15027w, gVar.f15026v);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        /* renamed from: a */
        public void mo7059a() throws IOException {
        }

        /* renamed from: b */
        public final void m7531b() {
            if (!this.f15031e) {
                ChunkSampleStream.this.f15012h.m7674a(ChunkSampleStream.this.f15007c[this.f15030d], ChunkSampleStream.this.f15008d[this.f15030d], 0, (Object) null, ChunkSampleStream.this.f15024t);
                this.f15031e = true;
            }
        }

        /* renamed from: c */
        public void m7530c() {
            Assertions.m6341b(ChunkSampleStream.this.f15009e[this.f15030d]);
            ChunkSampleStream.this.f15009e[this.f15030d] = false;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        /* renamed from: d */
        public int mo7056d(long j) {
            if (ChunkSampleStream.this.m7534j()) {
                return 0;
            }
            m7531b();
            if (ChunkSampleStream.this.f15027w && j > this.f15029c.m7593f()) {
                return this.f15029c.m7616a();
            }
            int a = this.f15029c.m7612a(j, true, true);
            if (a == -1) {
                return 0;
            }
            return a;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        public boolean isReady() {
            ChunkSampleStream gVar = ChunkSampleStream.this;
            return gVar.f15027w || (!gVar.m7534j() && this.f15029c.m7589j());
        }
    }

    /* compiled from: ChunkSampleStream.java */
    /* renamed from: e.j.a.a.r0.i0.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC4504b<T extends ChunkSource> {
        /* renamed from: a */
        void mo7522a(ChunkSampleStream<T> gVar);
    }

    public ChunkSampleStream(int i, int[] iArr, Format[] formatArr, T t, SequenceableLoader.AbstractC4494a<ChunkSampleStream<T>> aVar, Allocator dVar, long j, LoadErrorHandlingPolicy vVar, MediaSourceEventListener.C4483a aVar2) {
        this.f15006b = i;
        this.f15007c = iArr;
        this.f15008d = formatArr;
        this.f15010f = t;
        this.f15011g = aVar;
        this.f15012h = aVar2;
        this.f15013i = vVar;
        int i2 = 0;
        int length = iArr == null ? 0 : iArr.length;
        this.f15019o = new SampleQueue[length];
        this.f15009e = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        SampleQueue[] c0VarArr = new SampleQueue[i3];
        this.f15018n = new SampleQueue(dVar);
        iArr2[0] = i;
        c0VarArr[0] = this.f15018n;
        while (i2 < length) {
            SampleQueue c0Var = new SampleQueue(dVar);
            this.f15019o[i2] = c0Var;
            int i4 = i2 + 1;
            c0VarArr[i4] = c0Var;
            iArr2[i4] = iArr[i2];
            i2 = i4;
        }
        this.f15020p = new BaseMediaChunkOutput(iArr2, c0VarArr);
        this.f15023s = j;
        this.f15024t = j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: f */
    public long mo7017f() {
        if (this.f15027w) {
            return Long.MIN_VALUE;
        }
        if (m7534j()) {
            return this.f15023s;
        }
        long j = this.f15024t;
        BaseMediaChunk i = m7535i();
        if (!i.mo7296h()) {
            if (this.f15016l.size() > 1) {
                ArrayList<BaseMediaChunk> arrayList = this.f15016l;
                i = arrayList.get(arrayList.size() - 2);
            } else {
                i = null;
            }
        }
        if (i != null) {
            j = Math.max(j, i.f14986g);
        }
        return Math.max(j, this.f15018n.m7593f());
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1514f
    /* renamed from: g */
    public void mo7078g() {
        this.f15018n.m7587l();
        for (SampleQueue c0Var : this.f15019o) {
            c0Var.m7587l();
        }
        AbstractC4504b<T> bVar = this.f15022r;
        if (bVar != null) {
            bVar.mo7522a(this);
        }
    }

    /* renamed from: h */
    public T m7536h() {
        return this.f15010f;
    }

    /* renamed from: i */
    public final BaseMediaChunk m7535i() {
        ArrayList<BaseMediaChunk> arrayList = this.f15016l;
        return arrayList.get(arrayList.size() - 1);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    public boolean isReady() {
        return this.f15027w || (!m7534j() && this.f15018n.m7589j());
    }

    /* renamed from: j */
    public boolean m7534j() {
        return this.f15023s != -9223372036854775807L;
    }

    /* renamed from: k */
    public final void m7533k() {
        int a = m7554a(this.f15018n.m7592g(), this.f15025u - 1);
        while (true) {
            int i = this.f15025u;
            if (i <= a) {
                this.f15025u = i + 1;
                m7539d(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: l */
    public void m7532l() {
        m7545a((AbstractC4504b) null);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public boolean mo7022b(long j) {
        long j2;
        List<BaseMediaChunk> list;
        boolean z = false;
        if (this.f15027w || this.f15014j.m18888c()) {
            return false;
        }
        boolean j3 = m7534j();
        if (j3) {
            list = Collections.emptyList();
            j2 = this.f15023s;
        } else {
            list = this.f15017m;
            j2 = m7535i().f14986g;
        }
        this.f15010f.mo7153a(j, j2, list, this.f15015k);
        ChunkHolder fVar = this.f15015k;
        boolean z2 = fVar.f15005b;
        Chunk dVar = fVar.f15004a;
        fVar.m7556a();
        if (z2) {
            this.f15023s = -9223372036854775807L;
            this.f15027w = true;
            return true;
        } else if (dVar == null) {
            return false;
        } else {
            if (m7549a(dVar)) {
                BaseMediaChunk aVar = (BaseMediaChunk) dVar;
                if (j3) {
                    if (aVar.f14985f == this.f15023s) {
                        z = true;
                    }
                    this.f15026v = z ? 0L : this.f15023s;
                    this.f15023s = -9223372036854775807L;
                }
                aVar.m7569a(this.f15020p);
                this.f15016l.add(aVar);
            }
            this.f15012h.m7660a(dVar.f14980a, dVar.f14981b, this.f15006b, dVar.f14982c, dVar.f14983d, dVar.f14984e, dVar.f14985f, dVar.f14986g, this.f15014j.m18896a(dVar, this, this.f15013i.mo6415a(dVar.f14981b)));
            return true;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: c */
    public void mo7020c(long j) {
        int size;
        int a;
        if (!this.f15014j.m18888c() && !m7534j() && (size = this.f15016l.size()) > (a = this.f15010f.mo7151a(j, this.f15017m))) {
            while (true) {
                if (a >= size) {
                    a = size;
                    break;
                } else if (!m7541c(a)) {
                    break;
                } else {
                    a++;
                }
            }
            if (a != size) {
                long j2 = m7535i().f14986g;
                BaseMediaChunk b = m7543b(a);
                if (this.f15016l.isEmpty()) {
                    this.f15023s = this.f15024t;
                }
                this.f15027w = false;
                this.f15012h.m7675a(this.f15006b, b.f14985f, j2);
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: d */
    public int mo7056d(long j) {
        int i = 0;
        if (m7534j()) {
            return 0;
        }
        if (!this.f15027w || j <= this.f15018n.m7593f()) {
            int a = this.f15018n.m7612a(j, true, true);
            if (a != -1) {
                i = a;
            }
        } else {
            i = this.f15018n.m7616a();
        }
        m7533k();
        return i;
    }

    /* renamed from: a */
    public void m7550a(long j, boolean z) {
        if (!m7534j()) {
            int d = this.f15018n.m7597d();
            this.f15018n.m7601b(j, z, true);
            int d2 = this.f15018n.m7597d();
            if (d2 > d) {
                long e = this.f15018n.m7595e();
                int i = 0;
                while (true) {
                    SampleQueue[] c0VarArr = this.f15019o;
                    if (i >= c0VarArr.length) {
                        break;
                    }
                    c0VarArr[i].m7601b(e, z, this.f15009e[i]);
                    i++;
                }
            }
            m7555a(d2);
        }
    }

    /* renamed from: d */
    public final void m7539d(int i) {
        BaseMediaChunk aVar = this.f15016l.get(i);
        Format format = aVar.f14982c;
        if (!format.equals(this.f15021q)) {
            this.f15012h.m7674a(this.f15006b, format, aVar.f14983d, aVar.f14984e, aVar.f14985f);
        }
        this.f15021q = format;
    }

    /* renamed from: c */
    public final boolean m7541c(int i) {
        int g;
        BaseMediaChunk aVar = this.f15016l.get(i);
        if (this.f15018n.m7592g() > aVar.m7570a(0)) {
            return true;
        }
        int i2 = 0;
        do {
            SampleQueue[] c0VarArr = this.f15019o;
            if (i2 >= c0VarArr.length) {
                return false;
            }
            g = c0VarArr[i2].m7592g();
            i2++;
        } while (g <= aVar.m7570a(i2));
        return true;
    }

    /* renamed from: a */
    public ChunkSampleStream<T>.C4503a m7552a(long j, int i) {
        for (int i2 = 0; i2 < this.f15019o.length; i2++) {
            if (this.f15007c[i2] == i) {
                Assertions.m6341b(!this.f15009e[i2]);
                this.f15009e[i2] = true;
                this.f15019o[i2].m7586m();
                this.f15019o[i2].m7612a(j, true, true);
                return new C4503a(this, this.f15019o[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public long m7551a(long j, SeekParameters e0Var) {
        return this.f15010f.mo7152a(j, e0Var);
    }

    /* renamed from: a */
    public void m7553a(long j) {
        boolean z;
        SampleQueue[] c0VarArr;
        this.f15024t = j;
        if (m7534j()) {
            this.f15023s = j;
            return;
        }
        BaseMediaChunk aVar = null;
        int i = 0;
        while (true) {
            if (i >= this.f15016l.size()) {
                break;
            }
            BaseMediaChunk aVar2 = this.f15016l.get(i);
            long j2 = aVar2.f14985f;
            if (j2 == j && aVar2.f14974j == -9223372036854775807L) {
                aVar = aVar2;
                break;
            } else if (j2 > j) {
                break;
            } else {
                i++;
            }
        }
        this.f15018n.m7586m();
        if (aVar != null) {
            z = this.f15018n.m7596d(aVar.m7570a(0));
            this.f15026v = 0L;
        } else {
            z = this.f15018n.m7612a(j, true, (j > mo7023b() ? 1 : (j == mo7023b() ? 0 : -1)) < 0) != -1;
            this.f15026v = this.f15024t;
        }
        if (z) {
            this.f15025u = m7554a(this.f15018n.m7592g(), 0);
            for (SampleQueue c0Var : this.f15019o) {
                c0Var.m7586m();
                c0Var.m7612a(j, true, false);
            }
            return;
        }
        this.f15023s = j;
        this.f15027w = false;
        this.f15016l.clear();
        this.f15025u = 0;
        if (this.f15014j.m18888c()) {
            this.f15014j.m18890b();
            return;
        }
        this.f15018n.m7587l();
        for (SampleQueue c0Var2 : this.f15019o) {
            c0Var2.m7587l();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public long mo7023b() {
        if (m7534j()) {
            return this.f15023s;
        }
        if (this.f15027w) {
            return Long.MIN_VALUE;
        }
        return m7535i().f14986g;
    }

    /* renamed from: b */
    public final BaseMediaChunk m7543b(int i) {
        BaseMediaChunk aVar = this.f15016l.get(i);
        ArrayList<BaseMediaChunk> arrayList = this.f15016l;
        C4643i0.m6255a((List) arrayList, i, arrayList.size());
        this.f15025u = Math.max(this.f15025u, this.f15016l.size());
        int i2 = 0;
        this.f15018n.m7615a(aVar.m7570a(0));
        while (true) {
            SampleQueue[] c0VarArr = this.f15019o;
            if (i2 >= c0VarArr.length) {
                return aVar;
            }
            SampleQueue c0Var = c0VarArr[i2];
            i2++;
            c0Var.m7615a(aVar.m7570a(i2));
        }
    }

    /* renamed from: a */
    public void m7545a(@Nullable AbstractC4504b<T> bVar) {
        this.f15022r = bVar;
        this.f15018n.m7604b();
        for (SampleQueue c0Var : this.f15019o) {
            c0Var.m7604b();
        }
        this.f15014j.m18895a(this);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: a */
    public void mo7059a() throws IOException {
        this.f15014j.mo6412a();
        if (!this.f15014j.m18888c()) {
            this.f15010f.mo7155a();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: a */
    public int mo7058a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
        if (m7534j()) {
            return -3;
        }
        m7533k();
        return this.f15018n.m7608a(oVar, eVar, z, this.f15027w, this.f15026v);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7094a(Chunk dVar, long j, long j2) {
        this.f15010f.mo7149a(dVar);
        this.f15012h.m7649b(dVar.f14980a, dVar.m7562f(), dVar.m7563e(), dVar.f14981b, this.f15006b, dVar.f14982c, dVar.f14983d, dVar.f14984e, dVar.f14985f, dVar.f14986g, j, j2, dVar.m7565c());
        this.f15011g.mo7111a(this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7092a(Chunk dVar, long j, long j2, boolean z) {
        this.f15012h.m7658a(dVar.f14980a, dVar.m7562f(), dVar.m7563e(), dVar.f14981b, this.f15006b, dVar.f14982c, dVar.f14983d, dVar.f14984e, dVar.f14985f, dVar.f14986g, j, j2, dVar.m7565c());
        if (!z) {
            this.f15018n.m7587l();
            for (SampleQueue c0Var : this.f15019o) {
                c0Var.m7587l();
            }
            this.f15011g.mo7111a(this);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.C1511c mo7093a(Chunk dVar, long j, long j2, IOException iOException, int i) {
        long c = dVar.m7565c();
        boolean a = m7549a(dVar);
        int size = this.f15016l.size() - 1;
        boolean z = c == 0 || !a || !m7541c(size);
        Loader.C1511c cVar = null;
        if (this.f15010f.mo7148a(dVar, z, iOException, z ? this.f15013i.mo6413b(dVar.f14981b, j2, iOException, i) : -9223372036854775807L)) {
            if (z) {
                cVar = Loader.f3771e;
                if (a) {
                    Assertions.m6341b(m7543b(size) == dVar);
                    if (this.f15016l.isEmpty()) {
                        this.f15023s = this.f15024t;
                    }
                }
            } else {
                C4646o.m6182d("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            }
        }
        if (cVar == null) {
            long a2 = this.f15013i.mo6414a(dVar.f14981b, j2, iOException, i);
            cVar = a2 != -9223372036854775807L ? Loader.m18891a(false, a2) : Loader.f3772f;
        }
        boolean z2 = !cVar.m18886a();
        this.f15012h.m7657a(dVar.f14980a, dVar.m7562f(), dVar.m7563e(), dVar.f14981b, this.f15006b, dVar.f14982c, dVar.f14983d, dVar.f14984e, dVar.f14985f, dVar.f14986g, j, j2, c, iOException, z2);
        if (z2) {
            this.f15011g.mo7111a(this);
        }
        return cVar;
    }

    /* renamed from: a */
    public final boolean m7549a(Chunk dVar) {
        return dVar instanceof BaseMediaChunk;
    }

    /* renamed from: a */
    public final void m7555a(int i) {
        int min = Math.min(m7554a(i, 0), this.f15025u);
        if (min > 0) {
            C4643i0.m6255a((List) this.f15016l, 0, min);
            this.f15025u -= min;
        }
    }

    /* renamed from: a */
    public final int m7554a(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f15016l.size()) {
                return this.f15016l.size() - 1;
            }
        } while (this.f15016l.get(i2).m7570a(0) <= i);
        return i2 - 1;
    }
}
