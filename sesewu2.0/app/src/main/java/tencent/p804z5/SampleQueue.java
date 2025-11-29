package tencent.p804z5;

import android.os.Looper;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.util.Objects;
import tencent.p056b5.C1008m;
import tencent.p056b5.DrmInitData;
import tencent.p056b5.DrmSession;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.DrmSessionManager;
import tencent.p120d5.TrackOutput;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p681v6.C5817h0;
import tencent.p712w6.DataReader;
import tencent.p712w6.DefaultAllocator;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p774y6.ParsableByteArray;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p804z5.SampleDataQueue;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.z5.k0 */
/* loaded from: classes.dex */
public class SampleQueue implements TrackOutput {

    /* renamed from: A */
    public boolean f27120A;

    /* renamed from: B */
    public Format f27121B;

    /* renamed from: C */
    public Format f27122C;

    /* renamed from: D */
    public int f27123D;

    /* renamed from: E */
    public boolean f27124E;

    /* renamed from: F */
    public boolean f27125F;

    /* renamed from: G */
    public long f27126G;

    /* renamed from: H */
    public boolean f27127H;

    /* renamed from: a */
    public final SampleDataQueue f27128a;

    /* renamed from: d */
    public final DrmSessionManager f27131d;

    /* renamed from: e */
    public final DrmSessionEventListener.C1030a f27132e;

    /* renamed from: f */
    public final Looper f27133f;

    /* renamed from: g */
    public AbstractC7158d f27134g;

    /* renamed from: h */
    public Format f27135h;

    /* renamed from: i */
    public DrmSession f27136i;

    /* renamed from: q */
    public int f27144q;

    /* renamed from: r */
    public int f27145r;

    /* renamed from: s */
    public int f27146s;

    /* renamed from: t */
    public int f27147t;

    /* renamed from: x */
    public boolean f27151x;

    /* renamed from: b */
    public final C7156b f27129b = new C7156b();

    /* renamed from: j */
    public int f27137j = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: k */
    public int[] f27138k = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: l */
    public long[] f27139l = new long[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: o */
    public long[] f27142o = new long[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: n */
    public int[] f27141n = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: m */
    public int[] f27140m = new int[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: p */
    public TrackOutput.C1492a[] f27143p = new TrackOutput.C1492a[IjkMediaCodecInfo.RANK_MAX];

    /* renamed from: c */
    public final SpannedData<C7157c> f27130c = new SpannedData<>(C7159l.f27159a);

    /* renamed from: u */
    public long f27148u = Long.MIN_VALUE;

    /* renamed from: v */
    public long f27149v = Long.MIN_VALUE;

    /* renamed from: w */
    public long f27150w = Long.MIN_VALUE;

    /* renamed from: z */
    public boolean f27153z = true;

    /* renamed from: y */
    public boolean f27152y = true;

    /* compiled from: SampleQueue.java */
    /* renamed from: tencent.z5.k0$b */
    /* loaded from: classes.dex */
    public static final class C7156b {

        /* renamed from: a */
        public int f27154a;

        /* renamed from: b */
        public long f27155b;

        /* renamed from: c */
        public TrackOutput.C1492a f27156c;
    }

    /* compiled from: SampleQueue.java */
    /* renamed from: tencent.z5.k0$c */
    /* loaded from: classes.dex */
    public static final class C7157c {

        /* renamed from: a */
        public final Format f27157a;

        /* renamed from: b */
        public final DrmSessionManager.AbstractC1033b f27158b;

        public C7157c(Format y0Var, DrmSessionManager.AbstractC1033b bVar, C7155a aVar) {
            this.f27157a = y0Var;
            this.f27158b = bVar;
        }
    }

    /* compiled from: SampleQueue.java */
    /* renamed from: tencent.z5.k0$d */
    /* loaded from: classes.dex */
    public interface AbstractC7158d {
        /* renamed from: i */
        void mo275i(Format y0Var);
    }

    public SampleQueue(DefaultAllocator nVar, Looper looper, DrmSessionManager xVar, DrmSessionEventListener.C1030a aVar) {
        this.f27133f = looper;
        this.f27131d = xVar;
        this.f27132e = aVar;
        this.f27128a = new SampleDataQueue(nVar);
    }

    /* renamed from: g */
    public static SampleQueue m295g(DefaultAllocator nVar) {
        return new SampleQueue(nVar, null, null, null);
    }

    /* renamed from: A */
    public final synchronized int m308A() {
        return m280v() ? this.f27138k[m284r(this.f27147t)] : this.f27123D;
    }

    /* renamed from: B */
    public void m307B() {
        m292j();
        DrmSession vVar = this.f27136i;
        if (vVar != null) {
            vVar.mo9762c(this.f27132e);
            this.f27136i = null;
            this.f27135h = null;
        }
    }

    /* renamed from: C */
    public int m306C(FormatHolder z0Var, DecoderInputBuffer fVar, int i, boolean z) {
        int i2;
        boolean z2 = false;
        boolean z3 = (i & 2) != 0;
        C7156b bVar = this.f27129b;
        synchronized (this) {
            fVar.f26956d = false;
            i2 = -5;
            i2 = -3;
            if (!m280v()) {
                if (!z && !this.f27151x) {
                    Format y0Var = this.f27122C;
                    if (y0Var != null && (z3 || y0Var != this.f27135h)) {
                        m276z(y0Var, z0Var);
                    }
                }
                fVar.f26930a = 4;
                i2 = -4;
            } else {
                Format y0Var2 = this.f27130c.m251b(m285q()).f27157a;
                if (!z3 && y0Var2 == this.f27135h) {
                    int r = m284r(this.f27147t);
                    if (!m278x(r)) {
                        fVar.f26956d = true;
                    } else {
                        fVar.f26930a = this.f27141n[r];
                        long j = this.f27142o[r];
                        fVar.f26957e = j;
                        if (j < this.f27148u) {
                            fVar.m381h(Integer.MIN_VALUE);
                        }
                        bVar.f27154a = this.f27140m[r];
                        bVar.f27155b = this.f27139l[r];
                        bVar.f27156c = this.f27143p[r];
                        i2 = -4;
                    }
                }
                m276z(y0Var2, z0Var);
            }
        }
        if (i2 == -4 && !fVar.m377l()) {
            if ((i & 1) != 0) {
                z2 = true;
            }
            if ((i & 4) == 0) {
                if (z2) {
                    SampleDataQueue j0Var = this.f27128a;
                    SampleDataQueue.m310g(j0Var.f27111e, fVar, this.f27129b, j0Var.f27109c);
                } else {
                    SampleDataQueue j0Var2 = this.f27128a;
                    j0Var2.f27111e = SampleDataQueue.m310g(j0Var2.f27111e, fVar, this.f27129b, j0Var2.f27109c);
                }
            }
            if (!z2) {
                this.f27147t++;
            }
        }
        return i2;
    }

    /* renamed from: D */
    public void m305D() {
        m304E(true);
        DrmSession vVar = this.f27136i;
        if (vVar != null) {
            vVar.mo9762c(this.f27132e);
            this.f27136i = null;
            this.f27135h = null;
        }
    }

    /* renamed from: E */
    public void m304E(boolean z) {
        SampleDataQueue j0Var = this.f27128a;
        j0Var.m316a(j0Var.f27110d);
        SampleDataQueue.C7153a aVar = new SampleDataQueue.C7153a(0L, j0Var.f27108b);
        j0Var.f27110d = aVar;
        j0Var.f27111e = aVar;
        j0Var.f27112f = aVar;
        j0Var.f27113g = 0L;
        j0Var.f27107a.m1876c();
        this.f27144q = 0;
        this.f27145r = 0;
        this.f27146s = 0;
        this.f27147t = 0;
        this.f27152y = true;
        this.f27148u = Long.MIN_VALUE;
        this.f27149v = Long.MIN_VALUE;
        this.f27150w = Long.MIN_VALUE;
        this.f27151x = false;
        SpannedData<C7157c> p0Var = this.f27130c;
        for (int i = 0; i < p0Var.f27194b.size(); i++) {
            p0Var.f27195c.accept(p0Var.f27194b.valueAt(i));
        }
        p0Var.f27193a = -1;
        p0Var.f27194b.clear();
        if (z) {
            this.f27121B = null;
            this.f27122C = null;
            this.f27153z = true;
        }
    }

    /* renamed from: F */
    public final synchronized void m303F() {
        this.f27147t = 0;
        SampleDataQueue j0Var = this.f27128a;
        j0Var.f27111e = j0Var.f27110d;
    }

    /* renamed from: G */
    public final synchronized boolean m302G(long j, boolean z) {
        m303F();
        int r = m284r(this.f27147t);
        if (m280v() && j >= this.f27142o[r] && (j <= this.f27150w || z)) {
            int m = m289m(r, this.f27144q - this.f27147t, j, true);
            if (m == -1) {
                return false;
            }
            this.f27148u = j;
            this.f27147t += m;
            return true;
        }
        return false;
    }

    /* renamed from: H */
    public final void m301H(long j) {
        if (this.f27126G != j) {
            this.f27126G = j;
            this.f27120A = true;
        }
    }

    /* renamed from: I */
    public final synchronized void m300I(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.f27147t + i <= this.f27144q) {
                    z = true;
                    C5817h0.m2460f(z);
                    this.f27147t += i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        C5817h0.m2460f(z);
        this.f27147t += i;
    }

    @Override // tencent.p120d5.TrackOutput
    /* renamed from: b */
    public final int mo299b(DataReader hVar, int i, boolean z, int i2) {
        SampleDataQueue j0Var = this.f27128a;
        int d = j0Var.m313d(i);
        SampleDataQueue.C7153a aVar = j0Var.f27112f;
        int c = hVar.mo225c(aVar.f27117d.f23435a, aVar.m309a(j0Var.f27113g), d);
        if (c != -1) {
            j0Var.m314c(c);
            return c;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    @Override // tencent.p120d5.TrackOutput
    /* renamed from: c */
    public void mo298c(long j, int i, int i2, int i3, TrackOutput.C1492a aVar) {
        DrmSessionManager.AbstractC1033b bVar;
        boolean z;
        if (this.f27120A) {
            Format y0Var = this.f27121B;
            C5817h0.m2418v(y0Var);
            mo297d(y0Var);
        }
        int i4 = i & 1;
        boolean z2 = i4 != 0;
        if (this.f27152y) {
            if (z2) {
                this.f27152y = false;
            } else {
                return;
            }
        }
        long j2 = j + this.f27126G;
        if (this.f27124E) {
            if (j2 >= this.f27148u) {
                if (i4 == 0) {
                    if (!this.f27125F) {
                        String valueOf = String.valueOf(this.f27122C);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 50);
                        sb.append("Overriding unexpected non-sync sample for format: ");
                        sb.append(valueOf);
                        Log.w("SampleQueue", sb.toString());
                        this.f27125F = true;
                    }
                    i |= 1;
                }
            } else {
                return;
            }
        }
        if (this.f27127H) {
            if (z2) {
                synchronized (this) {
                    if (this.f27144q == 0) {
                        z = j2 > this.f27149v;
                    } else {
                        synchronized (this) {
                            long max = Math.max(this.f27149v, m286p(this.f27147t));
                            if (max >= j2) {
                                z = false;
                            } else {
                                int i5 = this.f27144q;
                                int r = m284r(i5 - 1);
                                while (i5 > this.f27147t && this.f27142o[r] >= j2) {
                                    i5--;
                                    r--;
                                    if (r == -1) {
                                        r = this.f27137j - 1;
                                    }
                                }
                                m291k(this.f27145r + i5);
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    this.f27127H = false;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        long j3 = (this.f27128a.f27113g - i2) - i3;
        synchronized (this) {
            int i6 = this.f27144q;
            if (i6 > 0) {
                int r2 = m284r(i6 - 1);
                C5817h0.m2460f(this.f27139l[r2] + ((long) this.f27140m[r2]) <= j3);
            }
            this.f27151x = (536870912 & i) != 0;
            this.f27150w = Math.max(this.f27150w, j2);
            int r3 = m284r(this.f27144q);
            this.f27142o[r3] = j2;
            this.f27139l[r3] = j3;
            this.f27140m[r3] = i2;
            this.f27141n[r3] = i;
            this.f27143p[r3] = aVar;
            this.f27138k[r3] = this.f27123D;
            if ((this.f27130c.f27194b.size() == 0) || !this.f27130c.m250c().f27157a.equals(this.f27122C)) {
                DrmSessionManager xVar = this.f27131d;
                if (xVar != null) {
                    Looper looper = this.f27133f;
                    Objects.requireNonNull(looper);
                    bVar = xVar.mo9751a(looper, this.f27132e, this.f27122C);
                } else {
                    bVar = C1008m.f5775b;
                }
                SpannedData<C7157c> p0Var = this.f27130c;
                int u = m281u();
                Format y0Var2 = this.f27122C;
                Objects.requireNonNull(y0Var2);
                p0Var.m252a(u, new C7157c(y0Var2, bVar, null));
            }
            int i7 = this.f27144q + 1;
            this.f27144q = i7;
            int i8 = this.f27137j;
            if (i7 == i8) {
                int i9 = i8 + IjkMediaCodecInfo.RANK_MAX;
                int[] iArr = new int[i9];
                long[] jArr = new long[i9];
                long[] jArr2 = new long[i9];
                int[] iArr2 = new int[i9];
                int[] iArr3 = new int[i9];
                TrackOutput.C1492a[] aVarArr = new TrackOutput.C1492a[i9];
                int i10 = this.f27146s;
                int i11 = i8 - i10;
                System.arraycopy(this.f27139l, i10, jArr, 0, i11);
                System.arraycopy(this.f27142o, this.f27146s, jArr2, 0, i11);
                System.arraycopy(this.f27141n, this.f27146s, iArr2, 0, i11);
                System.arraycopy(this.f27140m, this.f27146s, iArr3, 0, i11);
                System.arraycopy(this.f27143p, this.f27146s, aVarArr, 0, i11);
                System.arraycopy(this.f27138k, this.f27146s, iArr, 0, i11);
                int i12 = this.f27146s;
                System.arraycopy(this.f27139l, 0, jArr, i11, i12);
                System.arraycopy(this.f27142o, 0, jArr2, i11, i12);
                System.arraycopy(this.f27141n, 0, iArr2, i11, i12);
                System.arraycopy(this.f27140m, 0, iArr3, i11, i12);
                System.arraycopy(this.f27143p, 0, aVarArr, i11, i12);
                System.arraycopy(this.f27138k, 0, iArr, i11, i12);
                this.f27139l = jArr;
                this.f27142o = jArr2;
                this.f27141n = iArr2;
                this.f27140m = iArr3;
                this.f27143p = aVarArr;
                this.f27138k = iArr;
                this.f27146s = 0;
                this.f27137j = i9;
            }
        }
    }

    @Override // tencent.p120d5.TrackOutput
    /* renamed from: d */
    public final void mo297d(Format y0Var) {
        Format n = mo288n(y0Var);
        boolean z = false;
        this.f27120A = false;
        this.f27121B = y0Var;
        synchronized (this) {
            this.f27153z = false;
            if (!C6958m0.m628a(n, this.f27122C)) {
                if ((this.f27130c.f27194b.size() == 0) || !this.f27130c.m250c().f27157a.equals(n)) {
                    this.f27122C = n;
                } else {
                    this.f27122C = this.f27130c.m250c().f27157a;
                }
                Format y0Var2 = this.f27122C;
                this.f27124E = MimeTypes.m577a(y0Var2.f22205l, y0Var2.f22202i);
                this.f27125F = false;
                z = true;
            }
        }
        AbstractC7158d dVar = this.f27134g;
        if (dVar != null && z) {
            dVar.mo275i(n);
        }
    }

    @Override // tencent.p120d5.TrackOutput
    /* renamed from: e */
    public final void mo296e(ParsableByteArray b0Var, int i, int i2) {
        SampleDataQueue j0Var = this.f27128a;
        Objects.requireNonNull(j0Var);
        while (i > 0) {
            int d = j0Var.m313d(i);
            SampleDataQueue.C7153a aVar = j0Var.f27112f;
            b0Var.m726e(aVar.f27117d.f23435a, aVar.m309a(j0Var.f27113g), d);
            i -= d;
            j0Var.m314c(d);
        }
    }

    /* renamed from: h */
    public final long m294h(int i) {
        int i2;
        this.f27149v = Math.max(this.f27149v, m286p(i));
        this.f27144q -= i;
        int i3 = this.f27145r + i;
        this.f27145r = i3;
        int i4 = this.f27146s + i;
        this.f27146s = i4;
        int i5 = this.f27137j;
        if (i4 >= i5) {
            this.f27146s = i4 - i5;
        }
        int i6 = this.f27147t - i;
        this.f27147t = i6;
        int i7 = 0;
        if (i6 < 0) {
            this.f27147t = 0;
        }
        SpannedData<C7157c> p0Var = this.f27130c;
        while (i7 < p0Var.f27194b.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < p0Var.f27194b.keyAt(i8)) {
                break;
            }
            p0Var.f27195c.accept(p0Var.f27194b.valueAt(i7));
            p0Var.f27194b.removeAt(i7);
            int i9 = p0Var.f27193a;
            if (i9 > 0) {
                p0Var.f27193a = i9 - 1;
            }
            i7 = i8;
        }
        if (this.f27144q != 0) {
            return this.f27139l[this.f27146s];
        }
        int i10 = this.f27146s;
        if (i10 == 0) {
            i10 = this.f27137j;
        }
        return this.f27139l[i10 - 1] + this.f27140m[i2];
    }

    /* renamed from: i */
    public final void m293i(long j, boolean z, boolean z2) {
        long j2;
        int i;
        SampleDataQueue j0Var = this.f27128a;
        synchronized (this) {
            int i2 = this.f27144q;
            j2 = -1;
            if (i2 != 0) {
                long[] jArr = this.f27142o;
                int i3 = this.f27146s;
                if (j >= jArr[i3]) {
                    if (z2 && (i = this.f27147t) != i2) {
                        i2 = i + 1;
                    }
                    int m = m289m(i3, i2, j, z);
                    if (m != -1) {
                        j2 = m294h(m);
                    }
                }
            }
        }
        j0Var.m315b(j2);
    }

    /* renamed from: j */
    public final void m292j() {
        long h;
        SampleDataQueue j0Var = this.f27128a;
        synchronized (this) {
            int i = this.f27144q;
            h = i == 0 ? -1L : m294h(i);
        }
        j0Var.m315b(h);
    }

    /* renamed from: k */
    public final long m291k(int i) {
        int r;
        int u = m281u() - i;
        boolean z = false;
        C5817h0.m2460f(u >= 0 && u <= this.f27144q - this.f27147t);
        int i2 = this.f27144q - u;
        this.f27144q = i2;
        this.f27150w = Math.max(this.f27149v, m286p(i2));
        if (u == 0 && this.f27151x) {
            z = true;
        }
        this.f27151x = z;
        SpannedData<C7157c> p0Var = this.f27130c;
        int i3 = -1;
        for (int size = p0Var.f27194b.size() - 1; size >= 0 && i < p0Var.f27194b.keyAt(size); size--) {
            p0Var.f27195c.accept(p0Var.f27194b.valueAt(size));
            p0Var.f27194b.removeAt(size);
        }
        if (p0Var.f27194b.size() > 0) {
            i3 = Math.min(p0Var.f27193a, p0Var.f27194b.size() - 1);
        }
        p0Var.f27193a = i3;
        int i4 = this.f27144q;
        if (i4 == 0) {
            return 0L;
        }
        return this.f27139l[m284r(i4 - 1)] + this.f27140m[r];
    }

    /* renamed from: l */
    public final void m290l(int i) {
        SampleDataQueue j0Var = this.f27128a;
        long k = m291k(i);
        j0Var.f27113g = k;
        if (k != 0) {
            SampleDataQueue.C7153a aVar = j0Var.f27110d;
            if (k != aVar.f27114a) {
                while (j0Var.f27113g > aVar.f27115b) {
                    aVar = aVar.f27118e;
                }
                SampleDataQueue.C7153a aVar2 = aVar.f27118e;
                j0Var.m316a(aVar2);
                SampleDataQueue.C7153a aVar3 = new SampleDataQueue.C7153a(aVar.f27115b, j0Var.f27108b);
                aVar.f27118e = aVar3;
                if (j0Var.f27113g == aVar.f27115b) {
                    aVar = aVar3;
                }
                j0Var.f27112f = aVar;
                if (j0Var.f27111e == aVar2) {
                    j0Var.f27111e = aVar3;
                    return;
                }
                return;
            }
        }
        j0Var.m316a(j0Var.f27110d);
        SampleDataQueue.C7153a aVar4 = new SampleDataQueue.C7153a(j0Var.f27113g, j0Var.f27108b);
        j0Var.f27110d = aVar4;
        j0Var.f27111e = aVar4;
        j0Var.f27112f = aVar4;
    }

    /* renamed from: m */
    public final int m289m(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long[] jArr = this.f27142o;
            if (jArr[i] > j) {
                return i3;
            }
            if (!z || (this.f27141n[i] & 1) != 0) {
                if (jArr[i] == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.f27137j) {
                i = 0;
            }
        }
        return i3;
    }

    /* renamed from: n */
    public Format mo288n(Format y0Var) {
        if (this.f27126G == 0 || y0Var.f22209p == RecyclerView.FOREVER_NS) {
            return y0Var;
        }
        Format.C5784b a = y0Var.m2584a();
        a.f22238o = y0Var.f22209p + this.f27126G;
        return a.m2579a();
    }

    /* renamed from: o */
    public final synchronized long m287o() {
        return this.f27150w;
    }

    /* renamed from: p */
    public final long m286p(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int r = m284r(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f27142o[r]);
            if ((this.f27141n[r] & 1) != 0) {
                break;
            }
            r--;
            if (r == -1) {
                r = this.f27137j - 1;
            }
        }
        return j;
    }

    /* renamed from: q */
    public final int m285q() {
        return this.f27145r + this.f27147t;
    }

    /* renamed from: r */
    public final int m284r(int i) {
        int i2 = this.f27146s + i;
        int i3 = this.f27137j;
        return i2 < i3 ? i2 : i2 - i3;
    }

    /* renamed from: s */
    public final synchronized int m283s(long j, boolean z) {
        int r = m284r(this.f27147t);
        if (m280v() && j >= this.f27142o[r]) {
            if (j <= this.f27150w || !z) {
                int m = m289m(r, this.f27144q - this.f27147t, j, true);
                if (m == -1) {
                    return 0;
                }
                return m;
            }
            return this.f27144q - this.f27147t;
        }
        return 0;
    }

    /* renamed from: t */
    public final synchronized Format m282t() {
        return this.f27153z ? null : this.f27122C;
    }

    /* renamed from: u */
    public final int m281u() {
        return this.f27145r + this.f27144q;
    }

    /* renamed from: v */
    public final boolean m280v() {
        return this.f27147t != this.f27144q;
    }

    /* renamed from: w */
    public synchronized boolean m279w(boolean z) {
        Format y0Var;
        boolean z2 = true;
        if (!m280v()) {
            if (!z && !this.f27151x && ((y0Var = this.f27122C) == null || y0Var == this.f27135h)) {
                z2 = false;
            }
            return z2;
        } else if (this.f27130c.m251b(m285q()).f27157a != this.f27135h) {
            return true;
        } else {
            return m278x(m284r(this.f27147t));
        }
    }

    /* renamed from: x */
    public final boolean m278x(int i) {
        DrmSession vVar = this.f27136i;
        return vVar == null || vVar.getState() == 4 || ((this.f27141n[i] & 1073741824) == 0 && this.f27136i.mo9764a());
    }

    /* renamed from: y */
    public void m277y() {
        DrmSession vVar = this.f27136i;
        if (vVar != null && vVar.getState() == 1) {
            DrmSession.C1029a f = this.f27136i.mo9759f();
            Objects.requireNonNull(f);
            throw f;
        }
    }

    /* renamed from: z */
    public final void m276z(Format y0Var, FormatHolder z0Var) {
        Format y0Var2 = this.f27135h;
        boolean z = y0Var2 == null;
        DrmInitData uVar = z ? null : y0Var2.f22208o;
        this.f27135h = y0Var;
        DrmInitData uVar2 = y0Var.f22208o;
        DrmSessionManager xVar = this.f27131d;
        z0Var.f22260b = xVar != null ? y0Var.m2583b(xVar.mo9748c(y0Var)) : y0Var;
        z0Var.f22259a = this.f27136i;
        if (this.f27131d != null) {
            if (z || !C6958m0.m628a(uVar, uVar2)) {
                DrmSession vVar = this.f27136i;
                DrmSessionManager xVar2 = this.f27131d;
                Looper looper = this.f27133f;
                Objects.requireNonNull(looper);
                DrmSession b = xVar2.mo9749b(looper, this.f27132e, y0Var);
                this.f27136i = b;
                z0Var.f22259a = b;
                if (vVar != null) {
                    vVar.mo9762c(this.f27132e);
                }
            }
        }
    }
}
