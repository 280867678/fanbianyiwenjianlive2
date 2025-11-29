package p063c.p118i.p119a.p120a.p151m2.p153v0;

import android.os.Looper;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.C4512f0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2244m0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2289i;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.m2.v0.h */
/* loaded from: classes.dex */
public class C2286h<T extends AbstractC2289i> implements AbstractC2249n0, AbstractC2253o0, C4512f0.AbstractC4514b<AbstractC2282e>, C4512f0.AbstractC4518f {

    /* renamed from: a */
    public final int f9701a;

    /* renamed from: b */
    private final int[] f9702b;

    /* renamed from: c */
    private final C2521v0[] f9703c;

    /* renamed from: d */
    private final boolean[] f9704d;

    /* renamed from: e */
    private final T f9705e;

    /* renamed from: f */
    private final AbstractC2253o0.AbstractC2254a<C2286h<T>> f9706f;

    /* renamed from: g */
    private final AbstractC2222g0.C2223a f9707g;

    /* renamed from: h */
    private final AbstractC4509e0 f9708h;

    /* renamed from: i */
    private final C4512f0 f9709i;

    /* renamed from: j */
    private final C2285g f9710j;

    /* renamed from: k */
    private final ArrayList<AbstractC2277a> f9711k;

    /* renamed from: l */
    private final List<AbstractC2277a> f9712l;

    /* renamed from: m */
    private final C2244m0 f9713m;

    /* renamed from: n */
    private final C2244m0[] f9714n;

    /* renamed from: o */
    private final C2279c f9715o;

    /* renamed from: p */
    private AbstractC2282e f9716p;

    /* renamed from: q */
    private C2521v0 f9717q;

    /* renamed from: r */
    private AbstractC2288b<T> f9718r;

    /* renamed from: s */
    private long f9719s;

    /* renamed from: t */
    private long f9720t;

    /* renamed from: u */
    private int f9721u;

    /* renamed from: v */
    private AbstractC2277a f9722v;

    /* renamed from: w */
    boolean f9723w;

    /* renamed from: c.i.a.a.m2.v0.h$a */
    /* loaded from: classes.dex */
    public final class C2287a implements AbstractC2249n0 {

        /* renamed from: a */
        public final C2286h<T> f9724a;

        /* renamed from: b */
        private final C2244m0 f9725b;

        /* renamed from: c */
        private final int f9726c;

        /* renamed from: d */
        private boolean f9727d;

        public C2287a(C2286h<T> c2286h, C2244m0 c2244m0, int i) {
            C2286h.this = r1;
            this.f9724a = c2286h;
            this.f9725b = c2244m0;
            this.f9726c = i;
        }

        /* renamed from: b */
        private void m18202b() {
            if (!this.f9727d) {
                C2286h.this.f9707g.m18458c(C2286h.this.f9702b[this.f9726c], C2286h.this.f9703c[this.f9726c], 0, null, C2286h.this.f9720t);
                this.f9727d = true;
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        /* renamed from: a */
        public void mo11944a() {
        }

        /* renamed from: c */
        public void m18201c() {
            C2445f.m17559f(C2286h.this.f9704d[this.f9726c]);
            C2286h.this.f9704d[this.f9726c] = false;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        /* renamed from: f */
        public int mo11940f(C2526w0 c2526w0, C1766f c1766f, boolean z) {
            if (C2286h.this.m18222H()) {
                return -3;
            }
            if (C2286h.this.f9722v != null && C2286h.this.f9722v.m18246i(this.f9726c + 1) <= this.f9725b.m18344B()) {
                return -3;
            }
            m18202b();
            return this.f9725b.m18329Q(c2526w0, c1766f, z, C2286h.this.f9723w);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        /* renamed from: i */
        public int mo11939i(long j) {
            if (C2286h.this.m18222H()) {
                return 0;
            }
            int m18342D = this.f9725b.m18342D(j, C2286h.this.f9723w);
            if (C2286h.this.f9722v != null) {
                m18342D = Math.min(m18342D, C2286h.this.f9722v.m18246i(this.f9726c + 1) - this.f9725b.m18344B());
            }
            this.f9725b.m18317c0(m18342D);
            if (m18342D > 0) {
                m18202b();
            }
            return m18342D;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
        public boolean isReady() {
            return !C2286h.this.m18222H() && this.f9725b.m18336J(C2286h.this.f9723w);
        }
    }

    /* renamed from: c.i.a.a.m2.v0.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC2288b<T extends AbstractC2289i> {
        /* renamed from: a */
        void mo12197a(C2286h<T> c2286h);
    }

    public C2286h(int i, int[] iArr, C2521v0[] c2521v0Arr, T t, AbstractC2253o0.AbstractC2254a<C2286h<T>> abstractC2254a, AbstractC4511f abstractC4511f, long j, AbstractC1847y abstractC1847y, AbstractC1843w.C1844a c1844a, AbstractC4509e0 abstractC4509e0, AbstractC2222g0.C2223a c2223a) {
        this.f9701a = i;
        int i2 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f9702b = iArr;
        this.f9703c = c2521v0Arr == null ? new C2521v0[0] : c2521v0Arr;
        this.f9705e = t;
        this.f9706f = abstractC2254a;
        this.f9707g = c2223a;
        this.f9708h = abstractC4509e0;
        this.f9709i = new C4512f0("Loader:ChunkSampleStream");
        this.f9710j = new C2285g();
        ArrayList<AbstractC2277a> arrayList = new ArrayList<>();
        this.f9711k = arrayList;
        this.f9712l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f9714n = new C2244m0[length];
        this.f9704d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        C2244m0[] c2244m0Arr = new C2244m0[i3];
        C2244m0 m18311j = C2244m0.m18311j(abstractC4511f, (Looper) C2445f.m17560e(Looper.myLooper()), abstractC1847y, c1844a);
        this.f9713m = m18311j;
        iArr2[0] = i;
        c2244m0Arr[0] = m18311j;
        while (i2 < length) {
            C2244m0 m18310k = C2244m0.m18310k(abstractC4511f);
            this.f9714n[i2] = m18310k;
            int i4 = i2 + 1;
            c2244m0Arr[i4] = m18310k;
            iArr2[i4] = this.f9702b[i2];
            i2 = i4;
        }
        this.f9715o = new C2279c(iArr2, c2244m0Arr);
        this.f9719s = j;
        this.f9720t = j;
    }

    /* renamed from: A */
    private void m18229A(int i) {
        int min = Math.min(m18216N(i, 0), this.f9721u);
        if (min > 0) {
            C2476p0.m17440H0(this.f9711k, 0, min);
            this.f9721u -= min;
        }
    }

    /* renamed from: B */
    private void m18228B(int i) {
        C2445f.m17559f(!this.f9709i.m11226j());
        int size = this.f9711k.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (!m18224F(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = m18225E().f9697h;
        AbstractC2277a m18227C = m18227C(i);
        if (this.f9711k.isEmpty()) {
            this.f9719s = this.f9720t;
        }
        this.f9723w = false;
        this.f9707g.m18463D(this.f9701a, m18227C.f9696g, j);
    }

    /* renamed from: C */
    private AbstractC2277a m18227C(int i) {
        AbstractC2277a abstractC2277a = this.f9711k.get(i);
        ArrayList<AbstractC2277a> arrayList = this.f9711k;
        C2476p0.m17440H0(arrayList, i, arrayList.size());
        this.f9721u = Math.max(this.f9721u, this.f9711k.size());
        C2244m0 c2244m0 = this.f9713m;
        int i2 = 0;
        while (true) {
            c2244m0.m18301t(abstractC2277a.m18246i(i2));
            C2244m0[] c2244m0Arr = this.f9714n;
            if (i2 < c2244m0Arr.length) {
                c2244m0 = c2244m0Arr[i2];
                i2++;
            } else {
                return abstractC2277a;
            }
        }
    }

    /* renamed from: E */
    private AbstractC2277a m18225E() {
        ArrayList<AbstractC2277a> arrayList = this.f9711k;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: F */
    private boolean m18224F(int i) {
        int m18344B;
        AbstractC2277a abstractC2277a = this.f9711k.get(i);
        if (this.f9713m.m18344B() > abstractC2277a.m18246i(0)) {
            return true;
        }
        int i2 = 0;
        do {
            C2244m0[] c2244m0Arr = this.f9714n;
            if (i2 >= c2244m0Arr.length) {
                return false;
            }
            m18344B = c2244m0Arr[i2].m18344B();
            i2++;
        } while (m18344B <= abstractC2277a.m18246i(i2));
        return true;
    }

    /* renamed from: G */
    private boolean m18223G(AbstractC2282e abstractC2282e) {
        return abstractC2282e instanceof AbstractC2277a;
    }

    /* renamed from: I */
    private void m18221I() {
        int m18216N = m18216N(this.f9713m.m18344B(), this.f9721u - 1);
        while (true) {
            int i = this.f9721u;
            if (i <= m18216N) {
                this.f9721u = i + 1;
                m18220J(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: J */
    private void m18220J(int i) {
        AbstractC2277a abstractC2277a = this.f9711k.get(i);
        C2521v0 c2521v0 = abstractC2277a.f9693d;
        if (!c2521v0.equals(this.f9717q)) {
            this.f9707g.m18458c(this.f9701a, c2521v0, abstractC2277a.f9694e, abstractC2277a.f9695f, abstractC2277a.f9696g);
        }
        this.f9717q = c2521v0;
    }

    /* renamed from: N */
    private int m18216N(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f9711k.size()) {
                return this.f9711k.size() - 1;
            }
        } while (this.f9711k.get(i2).m18246i(0) <= i);
        return i2 - 1;
    }

    /* renamed from: Q */
    private void m18213Q() {
        this.f9713m.m18326T();
        for (C2244m0 c2244m0 : this.f9714n) {
            c2244m0.m18326T();
        }
    }

    /* renamed from: D */
    public T m18226D() {
        return this.f9705e;
    }

    /* renamed from: H */
    boolean m18222H() {
        return this.f9719s != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: K */
    public void mo11221k(AbstractC2282e abstractC2282e, long j, long j2, boolean z) {
        this.f9716p = null;
        this.f9722v = null;
        C2297w c2297w = new C2297w(abstractC2282e.f9690a, abstractC2282e.f9691b, abstractC2282e.m18236f(), abstractC2282e.m18237e(), j, j2, abstractC2282e.m18239b());
        this.f9708h.mo10950b(abstractC2282e.f9690a);
        this.f9707g.m18443r(c2297w, abstractC2282e.f9692c, this.f9701a, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, abstractC2282e.f9696g, abstractC2282e.f9697h);
        if (!z) {
            if (m18222H()) {
                m18213Q();
            } else if (m18223G(abstractC2282e)) {
                m18227C(this.f9711k.size() - 1);
                if (this.f9711k.isEmpty()) {
                    this.f9719s = this.f9720t;
                }
            }
            this.f9706f.mo11717i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: L */
    public void mo11220l(AbstractC2282e abstractC2282e, long j, long j2) {
        this.f9716p = null;
        this.f9705e.mo11732i(abstractC2282e);
        C2297w c2297w = new C2297w(abstractC2282e.f9690a, abstractC2282e.f9691b, abstractC2282e.m18236f(), abstractC2282e.m18237e(), j, j2, abstractC2282e.m18239b());
        this.f9708h.mo10950b(abstractC2282e.f9690a);
        this.f9707g.m18440u(c2297w, abstractC2282e.f9692c, this.f9701a, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, abstractC2282e.f9696g, abstractC2282e.f9697h);
        this.f9706f.mo11717i(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0100  */
    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4512f0.C4515c mo11219t(AbstractC2282e abstractC2282e, long j, long j2, IOException iOException, int i) {
        C4512f0.C4515c c4515c;
        boolean z;
        long m18239b = abstractC2282e.m18239b();
        boolean m18223G = m18223G(abstractC2282e);
        int size = this.f9711k.size() - 1;
        boolean z2 = m18239b == 0 || !m18223G || !m18224F(size);
        C2297w c2297w = new C2297w(abstractC2282e.f9690a, abstractC2282e.f9691b, abstractC2282e.m18236f(), abstractC2282e.m18237e(), j, j2, m18239b);
        AbstractC4509e0.C4510a c4510a = new AbstractC4509e0.C4510a(c2297w, new C2207a0(abstractC2282e.f9692c, this.f9701a, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, C1856i0.m19598d(abstractC2282e.f9696g), C1856i0.m19598d(abstractC2282e.f9697h)), iOException, i);
        if (this.f9705e.mo11734f(abstractC2282e, z2, iOException, z2 ? this.f9708h.mo10949c(c4510a) : -9223372036854775807L)) {
            if (z2) {
                c4515c = C4512f0.f17362c;
                if (m18223G) {
                    C2445f.m17559f(m18227C(size) == abstractC2282e);
                    if (this.f9711k.isEmpty()) {
                        this.f9719s = this.f9720t;
                    }
                }
                if (c4515c == null) {
                    long mo10951a = this.f9708h.mo10951a(c4510a);
                    c4515c = mo10951a != -9223372036854775807L ? C4512f0.m11228h(false, mo10951a) : C4512f0.f17363d;
                }
                z = !c4515c.m11216c();
                this.f9707g.m18438w(c2297w, abstractC2282e.f9692c, this.f9701a, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, abstractC2282e.f9696g, abstractC2282e.f9697h, iOException, z);
                if (z) {
                    this.f9716p = null;
                    this.f9708h.mo10950b(abstractC2282e.f9690a);
                    this.f9706f.mo11717i(this);
                }
                return c4515c;
            }
            C2485u.m17296h("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
        }
        c4515c = null;
        if (c4515c == null) {
        }
        z = !c4515c.m11216c();
        this.f9707g.m18438w(c2297w, abstractC2282e.f9692c, this.f9701a, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, abstractC2282e.f9696g, abstractC2282e.f9697h, iOException, z);
        if (z) {
        }
        return c4515c;
    }

    /* renamed from: O */
    public void m18215O() {
        m18214P(null);
    }

    /* renamed from: P */
    public void m18214P(AbstractC2288b<T> abstractC2288b) {
        this.f9718r = abstractC2288b;
        this.f9713m.m18330P();
        for (C2244m0 c2244m0 : this.f9714n) {
            c2244m0.m18330P();
        }
        this.f9709i.m11223m(this);
    }

    /* renamed from: R */
    public void m18212R(long j) {
        boolean m18322X;
        this.f9720t = j;
        if (m18222H()) {
            this.f9719s = j;
            return;
        }
        AbstractC2277a abstractC2277a = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.f9711k.size()) {
                break;
            }
            AbstractC2277a abstractC2277a2 = this.f9711k.get(i2);
            int i3 = (abstractC2277a2.f9696g > j ? 1 : (abstractC2277a2.f9696g == j ? 0 : -1));
            if (i3 == 0 && abstractC2277a2.f9664k == -9223372036854775807L) {
                abstractC2277a = abstractC2277a2;
                break;
            } else if (i3 > 0) {
                break;
            } else {
                i2++;
            }
        }
        if (abstractC2277a != null) {
            m18322X = this.f9713m.m18323W(abstractC2277a.m18246i(0));
        } else {
            m18322X = this.f9713m.m18322X(j, j < mo11724b());
        }
        if (m18322X) {
            this.f9721u = m18216N(this.f9713m.m18344B(), 0);
            C2244m0[] c2244m0Arr = this.f9714n;
            int length = c2244m0Arr.length;
            while (i < length) {
                c2244m0Arr[i].m18322X(j, true);
                i++;
            }
            return;
        }
        this.f9719s = j;
        this.f9723w = false;
        this.f9711k.clear();
        this.f9721u = 0;
        if (!this.f9709i.m11226j()) {
            this.f9709i.m11229g();
            m18213Q();
            return;
        }
        this.f9713m.m18304q();
        C2244m0[] c2244m0Arr2 = this.f9714n;
        int length2 = c2244m0Arr2.length;
        while (i < length2) {
            c2244m0Arr2[i].m18304q();
            i++;
        }
        this.f9709i.m11230f();
    }

    /* renamed from: S */
    public C2286h<T>.C2287a m18211S(long j, int i) {
        for (int i2 = 0; i2 < this.f9714n.length; i2++) {
            if (this.f9702b[i2] == i) {
                C2445f.m17559f(!this.f9704d[i2]);
                this.f9704d[i2] = true;
                this.f9714n[i2].m18322X(j, true);
                return new C2287a(this, this.f9714n[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    /* renamed from: a */
    public void mo11944a() {
        this.f9709i.mo11208a();
        this.f9713m.m18334L();
        if (!this.f9709i.m11226j()) {
            this.f9705e.mo11737a();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: b */
    public long mo11724b() {
        if (m18222H()) {
            return this.f9719s;
        }
        if (!this.f9723w) {
            return m18225E().f9697h;
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: c */
    public boolean mo11723c(long j) {
        List<AbstractC2277a> list;
        long j2;
        if (this.f9723w || this.f9709i.m11226j() || this.f9709i.m11227i()) {
            return false;
        }
        boolean m18222H = m18222H();
        if (m18222H) {
            list = Collections.emptyList();
            j2 = this.f9719s;
        } else {
            list = this.f9712l;
            j2 = m18225E().f9697h;
        }
        this.f9705e.mo11731j(j, j2, list, this.f9710j);
        C2285g c2285g = this.f9710j;
        boolean z = c2285g.f9700b;
        AbstractC2282e abstractC2282e = c2285g.f9699a;
        c2285g.m18230a();
        if (z) {
            this.f9719s = -9223372036854775807L;
            this.f9723w = true;
            return true;
        } else if (abstractC2282e == null) {
            return false;
        } else {
            this.f9716p = abstractC2282e;
            if (m18223G(abstractC2282e)) {
                AbstractC2277a abstractC2277a = (AbstractC2277a) abstractC2282e;
                if (m18222H) {
                    long j3 = abstractC2277a.f9696g;
                    long j4 = this.f9719s;
                    if (j3 != j4) {
                        this.f9713m.m18320Z(j4);
                        for (C2244m0 c2244m0 : this.f9714n) {
                            c2244m0.m18320Z(this.f9719s);
                        }
                    }
                    this.f9719s = -9223372036854775807L;
                }
                abstractC2277a.m18244k(this.f9715o);
                this.f9711k.add(abstractC2277a);
            } else if (abstractC2282e instanceof C2292l) {
                ((C2292l) abstractC2282e).m18197g(this.f9715o);
            }
            this.f9707g.m18466A(new C2297w(abstractC2282e.f9690a, abstractC2282e.f9691b, this.f9709i.m11222n(abstractC2282e, this, this.f9708h.mo10948d(abstractC2282e.f9692c))), abstractC2282e.f9692c, this.f9701a, abstractC2282e.f9693d, abstractC2282e.f9694e, abstractC2282e.f9695f, abstractC2282e.f9696g, abstractC2282e.f9697h);
            return true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: d */
    public boolean mo11722d() {
        return this.f9709i.m11226j();
    }

    /* renamed from: e */
    public long m18210e(long j, C2524v1 c2524v1) {
        return this.f9705e.mo11735e(j, c2524v1);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    /* renamed from: f */
    public int mo11940f(C2526w0 c2526w0, C1766f c1766f, boolean z) {
        if (m18222H()) {
            return -3;
        }
        AbstractC2277a abstractC2277a = this.f9722v;
        if (abstractC2277a != null && abstractC2277a.m18246i(0) <= this.f9713m.m18344B()) {
            return -3;
        }
        m18221I();
        return this.f9713m.m18329Q(c2526w0, c1766f, z, this.f9723w);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: g */
    public long mo11719g() {
        if (this.f9723w) {
            return Long.MIN_VALUE;
        }
        if (m18222H()) {
            return this.f9719s;
        }
        long j = this.f9720t;
        AbstractC2277a m18225E = m18225E();
        if (!m18225E.mo11974h()) {
            if (this.f9711k.size() > 1) {
                ArrayList<AbstractC2277a> arrayList = this.f9711k;
                m18225E = arrayList.get(arrayList.size() - 2);
            } else {
                m18225E = null;
            }
        }
        if (m18225E != null) {
            j = Math.max(j, m18225E.f9697h);
        }
        return Math.max(j, this.f9713m.m18297y());
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: h */
    public void mo11718h(long j) {
        if (this.f9709i.m11227i() || m18222H()) {
            return;
        }
        if (!this.f9709i.m11226j()) {
            int mo11733h = this.f9705e.mo11733h(j, this.f9712l);
            if (mo11733h >= this.f9711k.size()) {
                return;
            }
            m18228B(mo11733h);
            return;
        }
        AbstractC2282e abstractC2282e = (AbstractC2282e) C2445f.m17560e(this.f9716p);
        if ((m18223G(abstractC2282e) && m18224F(this.f9711k.size() - 1)) || !this.f9705e.mo11736c(j, abstractC2282e, this.f9712l)) {
            return;
        }
        this.f9709i.m11230f();
        if (!m18223G(abstractC2282e)) {
            return;
        }
        this.f9722v = (AbstractC2277a) abstractC2282e;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    /* renamed from: i */
    public int mo11939i(long j) {
        if (m18222H()) {
            return 0;
        }
        int m18342D = this.f9713m.m18342D(j, this.f9723w);
        AbstractC2277a abstractC2277a = this.f9722v;
        if (abstractC2277a != null) {
            m18342D = Math.min(m18342D, abstractC2277a.m18246i(0) - this.f9713m.m18344B());
        }
        this.f9713m.m18317c0(m18342D);
        m18221I();
        return m18342D;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0
    public boolean isReady() {
        return !m18222H() && this.f9713m.m18336J(this.f9723w);
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4518f
    /* renamed from: j */
    public void mo11209j() {
        this.f9713m.m18328R();
        for (C2244m0 c2244m0 : this.f9714n) {
            c2244m0.m18328R();
        }
        this.f9705e.release();
        AbstractC2288b<T> abstractC2288b = this.f9718r;
        if (abstractC2288b != null) {
            abstractC2288b.mo12197a(this);
        }
    }

    /* renamed from: u */
    public void m18208u(long j, boolean z) {
        if (m18222H()) {
            return;
        }
        int m18299w = this.f9713m.m18299w();
        this.f9713m.m18305p(j, z, true);
        int m18299w2 = this.f9713m.m18299w();
        if (m18299w2 > m18299w) {
            long m18298x = this.f9713m.m18298x();
            int i = 0;
            while (true) {
                C2244m0[] c2244m0Arr = this.f9714n;
                if (i >= c2244m0Arr.length) {
                    break;
                }
                c2244m0Arr[i].m18305p(m18298x, z, this.f9704d[i]);
                i++;
            }
        }
        m18229A(m18299w2);
    }
}
