package p063c.p120j.p121a.p122a.p153m2.p155v0;

import android.os.Looper;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.C4585f0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2548v1;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2268m0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2313i;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.m2.v0.h */
/* loaded from: classes.dex */
public class C2310h<T extends AbstractC2313i> implements AbstractC2273n0, AbstractC2277o0, C4585f0.AbstractC4587b<AbstractC2306e>, C4585f0.AbstractC4591f {

    /* renamed from: a */
    public final int f9729a;

    /* renamed from: b */
    private final int[] f9730b;

    /* renamed from: c */
    private final C2545v0[] f9731c;

    /* renamed from: d */
    private final boolean[] f9732d;

    /* renamed from: e */
    private final T f9733e;

    /* renamed from: f */
    private final AbstractC2277o0.AbstractC2278a<C2310h<T>> f9734f;

    /* renamed from: g */
    private final AbstractC2246g0.C2247a f9735g;

    /* renamed from: h */
    private final AbstractC4582e0 f9736h;

    /* renamed from: i */
    private final C4585f0 f9737i;

    /* renamed from: j */
    private final C2309g f9738j;

    /* renamed from: k */
    private final ArrayList<AbstractC2301a> f9739k;

    /* renamed from: l */
    private final List<AbstractC2301a> f9740l;

    /* renamed from: m */
    private final C2268m0 f9741m;

    /* renamed from: n */
    private final C2268m0[] f9742n;

    /* renamed from: o */
    private final C2303c f9743o;

    /* renamed from: p */
    private AbstractC2306e f9744p;

    /* renamed from: q */
    private C2545v0 f9745q;

    /* renamed from: r */
    private AbstractC2312b<T> f9746r;

    /* renamed from: s */
    private long f9747s;

    /* renamed from: t */
    private long f9748t;

    /* renamed from: u */
    private int f9749u;

    /* renamed from: v */
    private AbstractC2301a f9750v;

    /* renamed from: w */
    boolean f9751w;

    /* renamed from: c.j.a.a.m2.v0.h$a */
    /* loaded from: classes.dex */
    public final class C2311a implements AbstractC2273n0 {

        /* renamed from: a */
        public final C2310h<T> f9752a;

        /* renamed from: b */
        private final C2268m0 f9753b;

        /* renamed from: c */
        private final int f9754c;

        /* renamed from: d */
        private boolean f9755d;

        public C2311a(C2310h<T> c2310h, C2268m0 c2268m0, int i) {
            C2310h.this = r1;
            this.f9752a = c2310h;
            this.f9753b = c2268m0;
            this.f9754c = i;
        }

        /* renamed from: b */
        private void m19209b() {
            if (!this.f9755d) {
                C2310h.this.f9735g.m19465c(C2310h.this.f9730b[this.f9754c], C2310h.this.f9731c[this.f9754c], 0, null, C2310h.this.f9748t);
                this.f9755d = true;
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
        /* renamed from: a */
        public void mo12854a() {
        }

        /* renamed from: c */
        public void m19208c() {
            C2469f.m18566f(C2310h.this.f9732d[this.f9754c]);
            C2310h.this.f9732d[this.f9754c] = false;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
        /* renamed from: f */
        public int mo12850f(C2550w0 c2550w0, C1790f c1790f, boolean z) {
            if (C2310h.this.m19229H()) {
                return -3;
            }
            if (C2310h.this.f9750v != null && C2310h.this.f9750v.m19253i(this.f9754c + 1) <= this.f9753b.m19351B()) {
                return -3;
            }
            m19209b();
            return this.f9753b.m19336Q(c2550w0, c1790f, z, C2310h.this.f9751w);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
        /* renamed from: i */
        public int mo12849i(long j) {
            if (C2310h.this.m19229H()) {
                return 0;
            }
            int m19349D = this.f9753b.m19349D(j, C2310h.this.f9751w);
            if (C2310h.this.f9750v != null) {
                m19349D = Math.min(m19349D, C2310h.this.f9750v.m19253i(this.f9754c + 1) - this.f9753b.m19351B());
            }
            this.f9753b.m19324c0(m19349D);
            if (m19349D > 0) {
                m19209b();
            }
            return m19349D;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
        public boolean isReady() {
            return !C2310h.this.m19229H() && this.f9753b.m19343J(C2310h.this.f9751w);
        }
    }

    /* renamed from: c.j.a.a.m2.v0.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC2312b<T extends AbstractC2313i> {
        /* renamed from: a */
        void mo13107a(C2310h<T> c2310h);
    }

    public C2310h(int i, int[] iArr, C2545v0[] c2545v0Arr, T t, AbstractC2277o0.AbstractC2278a<C2310h<T>> abstractC2278a, AbstractC4584f abstractC4584f, long j, AbstractC1871y abstractC1871y, AbstractC1867w.C1868a c1868a, AbstractC4582e0 abstractC4582e0, AbstractC2246g0.C2247a c2247a) {
        this.f9729a = i;
        int i2 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f9730b = iArr;
        this.f9731c = c2545v0Arr == null ? new C2545v0[0] : c2545v0Arr;
        this.f9733e = t;
        this.f9734f = abstractC2278a;
        this.f9735g = c2247a;
        this.f9736h = abstractC4582e0;
        this.f9737i = new C4585f0("Loader:ChunkSampleStream");
        this.f9738j = new C2309g();
        ArrayList<AbstractC2301a> arrayList = new ArrayList<>();
        this.f9739k = arrayList;
        this.f9740l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f9742n = new C2268m0[length];
        this.f9732d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        C2268m0[] c2268m0Arr = new C2268m0[i3];
        C2268m0 m19318j = C2268m0.m19318j(abstractC4584f, (Looper) C2469f.m18567e(Looper.myLooper()), abstractC1871y, c1868a);
        this.f9741m = m19318j;
        iArr2[0] = i;
        c2268m0Arr[0] = m19318j;
        while (i2 < length) {
            C2268m0 m19317k = C2268m0.m19317k(abstractC4584f);
            this.f9742n[i2] = m19317k;
            int i4 = i2 + 1;
            c2268m0Arr[i4] = m19317k;
            iArr2[i4] = this.f9730b[i2];
            i2 = i4;
        }
        this.f9743o = new C2303c(iArr2, c2268m0Arr);
        this.f9747s = j;
        this.f9748t = j;
    }

    /* renamed from: A */
    private void m19236A(int i) {
        int min = Math.min(m19223N(i, 0), this.f9749u);
        if (min > 0) {
            C2500p0.m18447H0(this.f9739k, 0, min);
            this.f9749u -= min;
        }
    }

    /* renamed from: B */
    private void m19235B(int i) {
        C2469f.m18566f(!this.f9737i.m12136j());
        int size = this.f9739k.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (!m19231F(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = m19232E().f9725h;
        AbstractC2301a m19234C = m19234C(i);
        if (this.f9739k.isEmpty()) {
            this.f9747s = this.f9748t;
        }
        this.f9751w = false;
        this.f9735g.m19470D(this.f9729a, m19234C.f9724g, j);
    }

    /* renamed from: C */
    private AbstractC2301a m19234C(int i) {
        AbstractC2301a abstractC2301a = this.f9739k.get(i);
        ArrayList<AbstractC2301a> arrayList = this.f9739k;
        C2500p0.m18447H0(arrayList, i, arrayList.size());
        this.f9749u = Math.max(this.f9749u, this.f9739k.size());
        C2268m0 c2268m0 = this.f9741m;
        int i2 = 0;
        while (true) {
            c2268m0.m19308t(abstractC2301a.m19253i(i2));
            C2268m0[] c2268m0Arr = this.f9742n;
            if (i2 < c2268m0Arr.length) {
                c2268m0 = c2268m0Arr[i2];
                i2++;
            } else {
                return abstractC2301a;
            }
        }
    }

    /* renamed from: E */
    private AbstractC2301a m19232E() {
        ArrayList<AbstractC2301a> arrayList = this.f9739k;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: F */
    private boolean m19231F(int i) {
        int m19351B;
        AbstractC2301a abstractC2301a = this.f9739k.get(i);
        if (this.f9741m.m19351B() > abstractC2301a.m19253i(0)) {
            return true;
        }
        int i2 = 0;
        do {
            C2268m0[] c2268m0Arr = this.f9742n;
            if (i2 >= c2268m0Arr.length) {
                return false;
            }
            m19351B = c2268m0Arr[i2].m19351B();
            i2++;
        } while (m19351B <= abstractC2301a.m19253i(i2));
        return true;
    }

    /* renamed from: G */
    private boolean m19230G(AbstractC2306e abstractC2306e) {
        return abstractC2306e instanceof AbstractC2301a;
    }

    /* renamed from: I */
    private void m19228I() {
        int m19223N = m19223N(this.f9741m.m19351B(), this.f9749u - 1);
        while (true) {
            int i = this.f9749u;
            if (i <= m19223N) {
                this.f9749u = i + 1;
                m19227J(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: J */
    private void m19227J(int i) {
        AbstractC2301a abstractC2301a = this.f9739k.get(i);
        C2545v0 c2545v0 = abstractC2301a.f9721d;
        if (!c2545v0.equals(this.f9745q)) {
            this.f9735g.m19465c(this.f9729a, c2545v0, abstractC2301a.f9722e, abstractC2301a.f9723f, abstractC2301a.f9724g);
        }
        this.f9745q = c2545v0;
    }

    /* renamed from: N */
    private int m19223N(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f9739k.size()) {
                return this.f9739k.size() - 1;
            }
        } while (this.f9739k.get(i2).m19253i(0) <= i);
        return i2 - 1;
    }

    /* renamed from: Q */
    private void m19220Q() {
        this.f9741m.m19333T();
        for (C2268m0 c2268m0 : this.f9742n) {
            c2268m0.m19333T();
        }
    }

    /* renamed from: D */
    public T m19233D() {
        return this.f9733e;
    }

    /* renamed from: H */
    boolean m19229H() {
        return this.f9747s != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: K */
    public void mo12131k(AbstractC2306e abstractC2306e, long j, long j2, boolean z) {
        this.f9744p = null;
        this.f9750v = null;
        C2321w c2321w = new C2321w(abstractC2306e.f9718a, abstractC2306e.f9719b, abstractC2306e.m19243f(), abstractC2306e.m19244e(), j, j2, abstractC2306e.m19246b());
        this.f9736h.mo11860b(abstractC2306e.f9718a);
        this.f9735g.m19450r(c2321w, abstractC2306e.f9720c, this.f9729a, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, abstractC2306e.f9724g, abstractC2306e.f9725h);
        if (!z) {
            if (m19229H()) {
                m19220Q();
            } else if (m19230G(abstractC2306e)) {
                m19234C(this.f9739k.size() - 1);
                if (this.f9739k.isEmpty()) {
                    this.f9747s = this.f9748t;
                }
            }
            this.f9734f.mo12627i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: L */
    public void mo12130l(AbstractC2306e abstractC2306e, long j, long j2) {
        this.f9744p = null;
        this.f9733e.mo12642i(abstractC2306e);
        C2321w c2321w = new C2321w(abstractC2306e.f9718a, abstractC2306e.f9719b, abstractC2306e.m19243f(), abstractC2306e.m19244e(), j, j2, abstractC2306e.m19246b());
        this.f9736h.mo11860b(abstractC2306e.f9718a);
        this.f9735g.m19447u(c2321w, abstractC2306e.f9720c, this.f9729a, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, abstractC2306e.f9724g, abstractC2306e.f9725h);
        this.f9734f.mo12627i(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0100  */
    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4585f0.C4588c mo12129t(AbstractC2306e abstractC2306e, long j, long j2, IOException iOException, int i) {
        C4585f0.C4588c c4588c;
        boolean z;
        long m19246b = abstractC2306e.m19246b();
        boolean m19230G = m19230G(abstractC2306e);
        int size = this.f9739k.size() - 1;
        boolean z2 = m19246b == 0 || !m19230G || !m19231F(size);
        C2321w c2321w = new C2321w(abstractC2306e.f9718a, abstractC2306e.f9719b, abstractC2306e.m19243f(), abstractC2306e.m19244e(), j, j2, m19246b);
        AbstractC4582e0.C4583a c4583a = new AbstractC4582e0.C4583a(c2321w, new C2231a0(abstractC2306e.f9720c, this.f9729a, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, C1880i0.m20605d(abstractC2306e.f9724g), C1880i0.m20605d(abstractC2306e.f9725h)), iOException, i);
        if (this.f9733e.mo12644f(abstractC2306e, z2, iOException, z2 ? this.f9736h.mo11859c(c4583a) : -9223372036854775807L)) {
            if (z2) {
                c4588c = C4585f0.f17535c;
                if (m19230G) {
                    C2469f.m18566f(m19234C(size) == abstractC2306e);
                    if (this.f9739k.isEmpty()) {
                        this.f9747s = this.f9748t;
                    }
                }
                if (c4588c == null) {
                    long mo11861a = this.f9736h.mo11861a(c4583a);
                    c4588c = mo11861a != -9223372036854775807L ? C4585f0.m12138h(false, mo11861a) : C4585f0.f17536d;
                }
                z = !c4588c.m12126c();
                this.f9735g.m19445w(c2321w, abstractC2306e.f9720c, this.f9729a, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, abstractC2306e.f9724g, abstractC2306e.f9725h, iOException, z);
                if (z) {
                    this.f9744p = null;
                    this.f9736h.mo11860b(abstractC2306e.f9718a);
                    this.f9734f.mo12627i(this);
                }
                return c4588c;
            }
            C2509u.m18303h("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
        }
        c4588c = null;
        if (c4588c == null) {
        }
        z = !c4588c.m12126c();
        this.f9735g.m19445w(c2321w, abstractC2306e.f9720c, this.f9729a, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, abstractC2306e.f9724g, abstractC2306e.f9725h, iOException, z);
        if (z) {
        }
        return c4588c;
    }

    /* renamed from: O */
    public void m19222O() {
        m19221P(null);
    }

    /* renamed from: P */
    public void m19221P(AbstractC2312b<T> abstractC2312b) {
        this.f9746r = abstractC2312b;
        this.f9741m.m19337P();
        for (C2268m0 c2268m0 : this.f9742n) {
            c2268m0.m19337P();
        }
        this.f9737i.m12133m(this);
    }

    /* renamed from: R */
    public void m19219R(long j) {
        boolean m19329X;
        this.f9748t = j;
        if (m19229H()) {
            this.f9747s = j;
            return;
        }
        AbstractC2301a abstractC2301a = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.f9739k.size()) {
                break;
            }
            AbstractC2301a abstractC2301a2 = this.f9739k.get(i2);
            int i3 = (abstractC2301a2.f9724g > j ? 1 : (abstractC2301a2.f9724g == j ? 0 : -1));
            if (i3 == 0 && abstractC2301a2.f9692k == -9223372036854775807L) {
                abstractC2301a = abstractC2301a2;
                break;
            } else if (i3 > 0) {
                break;
            } else {
                i2++;
            }
        }
        if (abstractC2301a != null) {
            m19329X = this.f9741m.m19330W(abstractC2301a.m19253i(0));
        } else {
            m19329X = this.f9741m.m19329X(j, j < mo12634b());
        }
        if (m19329X) {
            this.f9749u = m19223N(this.f9741m.m19351B(), 0);
            C2268m0[] c2268m0Arr = this.f9742n;
            int length = c2268m0Arr.length;
            while (i < length) {
                c2268m0Arr[i].m19329X(j, true);
                i++;
            }
            return;
        }
        this.f9747s = j;
        this.f9751w = false;
        this.f9739k.clear();
        this.f9749u = 0;
        if (!this.f9737i.m12136j()) {
            this.f9737i.m12139g();
            m19220Q();
            return;
        }
        this.f9741m.m19311q();
        C2268m0[] c2268m0Arr2 = this.f9742n;
        int length2 = c2268m0Arr2.length;
        while (i < length2) {
            c2268m0Arr2[i].m19311q();
            i++;
        }
        this.f9737i.m12140f();
    }

    /* renamed from: S */
    public C2310h<T>.C2311a m19218S(long j, int i) {
        for (int i2 = 0; i2 < this.f9742n.length; i2++) {
            if (this.f9730b[i2] == i) {
                C2469f.m18566f(!this.f9732d[i2]);
                this.f9732d[i2] = true;
                this.f9742n[i2].m19329X(j, true);
                return new C2311a(this, this.f9742n[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    /* renamed from: a */
    public void mo12854a() {
        this.f9737i.mo12118a();
        this.f9741m.m19341L();
        if (!this.f9737i.m12136j()) {
            this.f9733e.mo12647a();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: b */
    public long mo12634b() {
        if (m19229H()) {
            return this.f9747s;
        }
        if (!this.f9751w) {
            return m19232E().f9725h;
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: c */
    public boolean mo12633c(long j) {
        List<AbstractC2301a> list;
        long j2;
        if (this.f9751w || this.f9737i.m12136j() || this.f9737i.m12137i()) {
            return false;
        }
        boolean m19229H = m19229H();
        if (m19229H) {
            list = Collections.emptyList();
            j2 = this.f9747s;
        } else {
            list = this.f9740l;
            j2 = m19232E().f9725h;
        }
        this.f9733e.mo12641j(j, j2, list, this.f9738j);
        C2309g c2309g = this.f9738j;
        boolean z = c2309g.f9728b;
        AbstractC2306e abstractC2306e = c2309g.f9727a;
        c2309g.m19237a();
        if (z) {
            this.f9747s = -9223372036854775807L;
            this.f9751w = true;
            return true;
        } else if (abstractC2306e == null) {
            return false;
        } else {
            this.f9744p = abstractC2306e;
            if (m19230G(abstractC2306e)) {
                AbstractC2301a abstractC2301a = (AbstractC2301a) abstractC2306e;
                if (m19229H) {
                    long j3 = abstractC2301a.f9724g;
                    long j4 = this.f9747s;
                    if (j3 != j4) {
                        this.f9741m.m19327Z(j4);
                        for (C2268m0 c2268m0 : this.f9742n) {
                            c2268m0.m19327Z(this.f9747s);
                        }
                    }
                    this.f9747s = -9223372036854775807L;
                }
                abstractC2301a.m19251k(this.f9743o);
                this.f9739k.add(abstractC2301a);
            } else if (abstractC2306e instanceof C2316l) {
                ((C2316l) abstractC2306e).m19204g(this.f9743o);
            }
            this.f9735g.m19473A(new C2321w(abstractC2306e.f9718a, abstractC2306e.f9719b, this.f9737i.m12132n(abstractC2306e, this, this.f9736h.mo11858d(abstractC2306e.f9720c))), abstractC2306e.f9720c, this.f9729a, abstractC2306e.f9721d, abstractC2306e.f9722e, abstractC2306e.f9723f, abstractC2306e.f9724g, abstractC2306e.f9725h);
            return true;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: d */
    public boolean mo12632d() {
        return this.f9737i.m12136j();
    }

    /* renamed from: e */
    public long m19217e(long j, C2548v1 c2548v1) {
        return this.f9733e.mo12645e(j, c2548v1);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    /* renamed from: f */
    public int mo12850f(C2550w0 c2550w0, C1790f c1790f, boolean z) {
        if (m19229H()) {
            return -3;
        }
        AbstractC2301a abstractC2301a = this.f9750v;
        if (abstractC2301a != null && abstractC2301a.m19253i(0) <= this.f9741m.m19351B()) {
            return -3;
        }
        m19228I();
        return this.f9741m.m19336Q(c2550w0, c1790f, z, this.f9751w);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: g */
    public long mo12629g() {
        if (this.f9751w) {
            return Long.MIN_VALUE;
        }
        if (m19229H()) {
            return this.f9747s;
        }
        long j = this.f9748t;
        AbstractC2301a m19232E = m19232E();
        if (!m19232E.mo12884h()) {
            if (this.f9739k.size() > 1) {
                ArrayList<AbstractC2301a> arrayList = this.f9739k;
                m19232E = arrayList.get(arrayList.size() - 2);
            } else {
                m19232E = null;
            }
        }
        if (m19232E != null) {
            j = Math.max(j, m19232E.f9725h);
        }
        return Math.max(j, this.f9741m.m19304y());
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: h */
    public void mo12628h(long j) {
        if (this.f9737i.m12137i() || m19229H()) {
            return;
        }
        if (!this.f9737i.m12136j()) {
            int mo12643h = this.f9733e.mo12643h(j, this.f9740l);
            if (mo12643h >= this.f9739k.size()) {
                return;
            }
            m19235B(mo12643h);
            return;
        }
        AbstractC2306e abstractC2306e = (AbstractC2306e) C2469f.m18567e(this.f9744p);
        if ((m19230G(abstractC2306e) && m19231F(this.f9739k.size() - 1)) || !this.f9733e.mo12646c(j, abstractC2306e, this.f9740l)) {
            return;
        }
        this.f9737i.m12140f();
        if (!m19230G(abstractC2306e)) {
            return;
        }
        this.f9750v = (AbstractC2301a) abstractC2306e;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    /* renamed from: i */
    public int mo12849i(long j) {
        if (m19229H()) {
            return 0;
        }
        int m19349D = this.f9741m.m19349D(j, this.f9751w);
        AbstractC2301a abstractC2301a = this.f9750v;
        if (abstractC2301a != null) {
            m19349D = Math.min(m19349D, abstractC2301a.m19253i(0) - this.f9741m.m19351B());
        }
        this.f9741m.m19324c0(m19349D);
        m19228I();
        return m19349D;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0
    public boolean isReady() {
        return !m19229H() && this.f9741m.m19343J(this.f9751w);
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4591f
    /* renamed from: j */
    public void mo12119j() {
        this.f9741m.m19335R();
        for (C2268m0 c2268m0 : this.f9742n) {
            c2268m0.m19335R();
        }
        this.f9733e.release();
        AbstractC2312b<T> abstractC2312b = this.f9746r;
        if (abstractC2312b != null) {
            abstractC2312b.mo13107a(this);
        }
    }

    /* renamed from: u */
    public void m19215u(long j, boolean z) {
        if (m19229H()) {
            return;
        }
        int m19306w = this.f9741m.m19306w();
        this.f9741m.m19312p(j, z, true);
        int m19306w2 = this.f9741m.m19306w();
        if (m19306w2 > m19306w) {
            long m19305x = this.f9741m.m19305x();
            int i = 0;
            while (true) {
                C2268m0[] c2268m0Arr = this.f9742n;
                if (i >= c2268m0Arr.length) {
                    break;
                }
                c2268m0Arr[i].m19312p(m19305x, z, this.f9732d[i]);
                i++;
            }
        }
        m19236A(m19306w2);
    }
}
