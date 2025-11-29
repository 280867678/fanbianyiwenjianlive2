package p063c.p118i.p119a.p120a.p151m2.p153v0;

import android.os.Looper;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.C4490f0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2226m0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2271i;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.m2.v0.h */
/* loaded from: classes.dex */
public class C2268h<T extends AbstractC2271i> implements AbstractC2231n0, AbstractC2235o0, C4490f0.AbstractC4492b<AbstractC2264e>, C4490f0.AbstractC4496f {

    /* renamed from: a */
    public final int f9695a;

    /* renamed from: b */
    private final int[] f9696b;

    /* renamed from: c */
    private final C2503v0[] f9697c;

    /* renamed from: d */
    private final boolean[] f9698d;

    /* renamed from: e */
    private final T f9699e;

    /* renamed from: f */
    private final AbstractC2235o0.AbstractC2236a<C2268h<T>> f9700f;

    /* renamed from: g */
    private final AbstractC2204g0.C2205a f9701g;

    /* renamed from: h */
    private final AbstractC4487e0 f9702h;

    /* renamed from: i */
    private final C4490f0 f9703i;

    /* renamed from: j */
    private final C2267g f9704j;

    /* renamed from: k */
    private final ArrayList<AbstractC2259a> f9705k;

    /* renamed from: l */
    private final List<AbstractC2259a> f9706l;

    /* renamed from: m */
    private final C2226m0 f9707m;

    /* renamed from: n */
    private final C2226m0[] f9708n;

    /* renamed from: o */
    private final C2261c f9709o;

    /* renamed from: p */
    private AbstractC2264e f9710p;

    /* renamed from: q */
    private C2503v0 f9711q;

    /* renamed from: r */
    private AbstractC2270b<T> f9712r;

    /* renamed from: s */
    private long f9713s;

    /* renamed from: t */
    private long f9714t;

    /* renamed from: u */
    private int f9715u;

    /* renamed from: v */
    private AbstractC2259a f9716v;

    /* renamed from: w */
    boolean f9717w;

    /* renamed from: c.i.a.a.m2.v0.h$a */
    /* loaded from: classes.dex */
    public final class C2269a implements AbstractC2231n0 {

        /* renamed from: a */
        public final C2268h<T> f9718a;

        /* renamed from: b */
        private final C2226m0 f9719b;

        /* renamed from: c */
        private final int f9720c;

        /* renamed from: d */
        private boolean f9721d;

        public C2269a(C2268h<T> c2268h, C2226m0 c2226m0, int i) {
            C2268h.this = r1;
            this.f9718a = c2268h;
            this.f9719b = c2226m0;
            this.f9720c = i;
        }

        /* renamed from: b */
        private void m10926b() {
            if (!this.f9721d) {
                C2268h.this.f9701g.mo8323c(C2268h.this.f9696b[this.f9720c], C2268h.this.f9697c[this.f9720c], 0, null, C2268h.this.f9714t);
                this.f9721d = true;
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        /* renamed from: a */
        public void mo8371a() {
        }

        /* renamed from: c */
        public void mo8515c() {
            C2427f.m11767f(C2268h.this.f9698d[this.f9720c]);
            C2268h.this.f9698d[this.f9720c] = false;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        /* renamed from: f */
        public int mo8372f(C2508w0 c2508w0, C1748f c1748f, boolean z) {
            if (C2268h.this.mo8505H()) {
                return -3;
            }
            if (C2268h.this.f9716v != null && C2268h.this.f9716v.mo8486i(this.f9720c + 1) <= this.f9719b.mo8400B()) {
                return -3;
            }
            m10926b();
            return this.f9719b.mo8410Q(c2508w0, c1748f, z, C2268h.this.f9717w);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        /* renamed from: i */
        public int mo8373i(long j) {
            if (C2268h.this.mo8505H()) {
                return 0;
            }
            int mo8401D = this.f9719b.mo8401D(j, C2268h.this.f9717w);
            if (C2268h.this.f9716v != null) {
                mo8401D = Math.min(mo8401D, C2268h.this.f9716v.mo8486i(this.f9720c + 1) - this.f9719b.mo8400B());
            }
            this.f9719b.mo8419c0(mo8401D);
            if (mo8401D > 0) {
                m10926b();
            }
            return mo8401D;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
        public boolean isReady() {
            return !C2268h.this.mo8505H() && this.f9719b.mo8406J(C2268h.this.f9717w);
        }
    }

    /* renamed from: c.i.a.a.m2.v0.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC2270b<T extends AbstractC2271i> {
        /* renamed from: a */
        void mo8516a(C2268h<T> c2268h);
    }

    public C2268h(int i, int[] iArr, C2503v0[] c2503v0Arr, T t, AbstractC2235o0.AbstractC2236a<C2268h<T>> abstractC2236a, AbstractC4489f abstractC4489f, long j, AbstractC1829y abstractC1829y, AbstractC1825w.C1826a c1826a, AbstractC4487e0 abstractC4487e0, AbstractC2204g0.C2205a c2205a) {
        this.f9695a = i;
        int i2 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f9696b = iArr;
        this.f9697c = c2503v0Arr == null ? new C2503v0[0] : c2503v0Arr;
        this.f9699e = t;
        this.f9700f = abstractC2236a;
        this.f9701g = c2205a;
        this.f9702h = abstractC4487e0;
        this.f9703i = new C4490f0("Loader:ChunkSampleStream");
        this.f9704j = new C2267g();
        ArrayList<AbstractC2259a> arrayList = new ArrayList<>();
        this.f9705k = arrayList;
        this.f9706l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f9708n = new C2226m0[length];
        this.f9698d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        C2226m0[] c2226m0Arr = new C2226m0[i3];
        C2226m0 m10684j = C2226m0.m10684j(abstractC4489f, (Looper) C2427f.m11766e(Looper.myLooper()), abstractC1829y, c1826a);
        this.f9707m = m10684j;
        iArr2[0] = i;
        c2226m0Arr[0] = m10684j;
        while (i2 < length) {
            C2226m0 m10685k = C2226m0.m10685k(abstractC4489f);
            this.f9708n[i2] = m10685k;
            int i4 = i2 + 1;
            c2226m0Arr[i4] = m10685k;
            iArr2[i4] = this.f9696b[i2];
            i2 = i4;
        }
        this.f9709o = new C2261c(iArr2, c2226m0Arr);
        this.f9713s = j;
        this.f9714t = j;
    }

    /* renamed from: A */
    private void m10887A(int i) {
        int min = Math.min(m10895N(i, 0), this.f9715u);
        if (min > 0) {
            C2458p0.m11909H0(this.f9705k, 0, min);
            this.f9715u -= min;
        }
    }

    /* renamed from: B */
    private void m10888B(int i) {
        C2427f.m11767f(!this.f9703i.mo15729j());
        int size = this.f9705k.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (!m10891F(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = m10890E().f9691h;
        AbstractC2259a m10889C = m10889C(i);
        if (this.f9705k.isEmpty()) {
            this.f9713s = this.f9714t;
        }
        this.f9717w = false;
        this.f9701g.mo8319D(this.f9695a, m10889C.f9690g, j);
    }

    /* renamed from: C */
    private AbstractC2259a m10889C(int i) {
        AbstractC2259a abstractC2259a = this.f9705k.get(i);
        ArrayList<AbstractC2259a> arrayList = this.f9705k;
        C2458p0.m11909H0(arrayList, i, arrayList.size());
        this.f9715u = Math.max(this.f9715u, this.f9705k.size());
        C2226m0 c2226m0 = this.f9707m;
        int i2 = 0;
        while (true) {
            c2226m0.mo8426t(abstractC2259a.mo8486i(i2));
            C2226m0[] c2226m0Arr = this.f9708n;
            if (i2 < c2226m0Arr.length) {
                c2226m0 = c2226m0Arr[i2];
                i2++;
            } else {
                return abstractC2259a;
            }
        }
    }

    /* renamed from: E */
    private AbstractC2259a m10890E() {
        ArrayList<AbstractC2259a> arrayList = this.f9705k;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: F */
    private boolean m10891F(int i) {
        int mo8400B;
        AbstractC2259a abstractC2259a = this.f9705k.get(i);
        if (this.f9707m.mo8400B() > abstractC2259a.mo8486i(0)) {
            return true;
        }
        int i2 = 0;
        do {
            C2226m0[] c2226m0Arr = this.f9708n;
            if (i2 >= c2226m0Arr.length) {
                return false;
            }
            mo8400B = c2226m0Arr[i2].mo8400B();
            i2++;
        } while (mo8400B <= abstractC2259a.mo8486i(i2));
        return true;
    }

    /* renamed from: G */
    private boolean m10892G(AbstractC2264e abstractC2264e) {
        return abstractC2264e instanceof AbstractC2259a;
    }

    /* renamed from: I */
    private void m10893I() {
        int m10895N = m10895N(this.f9707m.mo8400B(), this.f9715u - 1);
        while (true) {
            int i = this.f9715u;
            if (i <= m10895N) {
                this.f9715u = i + 1;
                m10894J(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: J */
    private void m10894J(int i) {
        AbstractC2259a abstractC2259a = this.f9705k.get(i);
        C2503v0 c2503v0 = abstractC2259a.f9687d;
        if (!c2503v0.equals(this.f9711q)) {
            this.f9701g.mo8323c(this.f9695a, c2503v0, abstractC2259a.f9688e, abstractC2259a.f9689f, abstractC2259a.f9690g);
        }
        this.f9711q = c2503v0;
    }

    /* renamed from: N */
    private int m10895N(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.f9705k.size()) {
                return this.f9705k.size() - 1;
            }
        } while (this.f9705k.get(i2).mo8486i(0) <= i);
        return i2 - 1;
    }

    /* renamed from: Q */
    private void m10896Q() {
        this.f9707m.mo8412T();
        for (C2226m0 c2226m0 : this.f9708n) {
            c2226m0.mo8412T();
        }
    }

    /* renamed from: D */
    public T mo8504D() {
        return this.f9699e;
    }

    /* renamed from: H */
    boolean mo8505H() {
        return this.f9713s != -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: K */
    public void mo8364k(AbstractC2264e abstractC2264e, long j, long j2, boolean z) {
        this.f9710p = null;
        this.f9716v = null;
        C2279w c2279w = new C2279w(abstractC2264e.f9684a, abstractC2264e.f9685b, abstractC2264e.mo8502f(), abstractC2264e.mo8501e(), j, j2, abstractC2264e.mo8499b());
        this.f9702h.mo15718b(abstractC2264e.f9684a);
        this.f9701g.mo8332r(c2279w, abstractC2264e.f9686c, this.f9695a, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, abstractC2264e.f9690g, abstractC2264e.f9691h);
        if (!z) {
            if (mo8505H()) {
                m10896Q();
            } else if (m10892G(abstractC2264e)) {
                m10889C(this.f9705k.size() - 1);
                if (this.f9705k.isEmpty()) {
                    this.f9713s = this.f9714t;
                }
            }
            this.f9700f.mo8433i(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: L */
    public void mo8365l(AbstractC2264e abstractC2264e, long j, long j2) {
        this.f9710p = null;
        this.f9699e.mo8522i(abstractC2264e);
        C2279w c2279w = new C2279w(abstractC2264e.f9684a, abstractC2264e.f9685b, abstractC2264e.mo8502f(), abstractC2264e.mo8501e(), j, j2, abstractC2264e.mo8499b());
        this.f9702h.mo15718b(abstractC2264e.f9684a);
        this.f9701g.mo8335u(c2279w, abstractC2264e.f9686c, this.f9695a, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, abstractC2264e.f9690g, abstractC2264e.f9691h);
        this.f9700f.mo8433i(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0100  */
    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4490f0.C4493c mo8366t(AbstractC2264e abstractC2264e, long j, long j2, IOException iOException, int i) {
        C4490f0.C4493c c4493c;
        boolean z;
        long mo8499b = abstractC2264e.mo8499b();
        boolean m10892G = m10892G(abstractC2264e);
        int size = this.f9705k.size() - 1;
        boolean z2 = mo8499b == 0 || !m10892G || !m10891F(size);
        C2279w c2279w = new C2279w(abstractC2264e.f9684a, abstractC2264e.f9685b, abstractC2264e.mo8502f(), abstractC2264e.mo8501e(), j, j2, mo8499b);
        AbstractC4487e0.C4488a c4488a = new AbstractC4487e0.C4488a(c2279w, new C2189a0(abstractC2264e.f9686c, this.f9695a, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, C1838i0.m8818d(abstractC2264e.f9690g), C1838i0.m8818d(abstractC2264e.f9691h)), iOException, i);
        if (this.f9699e.mo8520f(abstractC2264e, z2, iOException, z2 ? this.f9702h.mo15719c(c4488a) : -9223372036854775807L)) {
            if (z2) {
                c4493c = C4490f0.f17349c;
                if (m10892G) {
                    C2427f.m11767f(m10889C(size) == abstractC2264e);
                    if (this.f9705k.isEmpty()) {
                        this.f9713s = this.f9714t;
                    }
                }
                if (c4493c == null) {
                    long mo15717a = this.f9702h.mo15717a(c4488a);
                    c4493c = mo15717a != -9223372036854775807L ? C4490f0.m19458h(false, mo15717a) : C4490f0.f17350d;
                }
                z = !c4493c.mo15734c();
                this.f9701g.mo8337w(c2279w, abstractC2264e.f9686c, this.f9695a, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, abstractC2264e.f9690g, abstractC2264e.f9691h, iOException, z);
                if (z) {
                    this.f9710p = null;
                    this.f9702h.mo15718b(abstractC2264e.f9684a);
                    this.f9700f.mo8433i(this);
                }
                return c4493c;
            }
            C2467u.m12054h("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
        }
        c4493c = null;
        if (c4493c == null) {
        }
        z = !c4493c.mo15734c();
        this.f9701g.mo8337w(c2279w, abstractC2264e.f9686c, this.f9695a, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, abstractC2264e.f9690g, abstractC2264e.f9691h, iOException, z);
        if (z) {
        }
        return c4493c;
    }

    /* renamed from: O */
    public void mo8509O() {
        mo8510P(null);
    }

    /* renamed from: P */
    public void mo8510P(AbstractC2270b<T> abstractC2270b) {
        this.f9712r = abstractC2270b;
        this.f9707m.mo8409P();
        for (C2226m0 c2226m0 : this.f9708n) {
            c2226m0.mo8409P();
        }
        this.f9703i.mo15732m(this);
    }

    /* renamed from: R */
    public void mo8511R(long j) {
        boolean mo8415X;
        this.f9714t = j;
        if (mo8505H()) {
            this.f9713s = j;
            return;
        }
        AbstractC2259a abstractC2259a = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= this.f9705k.size()) {
                break;
            }
            AbstractC2259a abstractC2259a2 = this.f9705k.get(i2);
            int i3 = (abstractC2259a2.f9690g > j ? 1 : (abstractC2259a2.f9690g == j ? 0 : -1));
            if (i3 == 0 && abstractC2259a2.f9658k == -9223372036854775807L) {
                abstractC2259a = abstractC2259a2;
                break;
            } else if (i3 > 0) {
                break;
            } else {
                i2++;
            }
        }
        if (abstractC2259a != null) {
            mo8415X = this.f9707m.mo8414W(abstractC2259a.mo8486i(0));
        } else {
            mo8415X = this.f9707m.mo8415X(j, j < mo8279b());
        }
        if (mo8415X) {
            this.f9715u = m10895N(this.f9707m.mo8400B(), 0);
            C2226m0[] c2226m0Arr = this.f9708n;
            int length = c2226m0Arr.length;
            while (i < length) {
                c2226m0Arr[i].mo8415X(j, true);
                i++;
            }
            return;
        }
        this.f9713s = j;
        this.f9717w = false;
        this.f9705k.clear();
        this.f9715u = 0;
        if (!this.f9703i.mo15729j()) {
            this.f9703i.mo15727g();
            m10896Q();
            return;
        }
        this.f9707m.mo8424q();
        C2226m0[] c2226m0Arr2 = this.f9708n;
        int length2 = c2226m0Arr2.length;
        while (i < length2) {
            c2226m0Arr2[i].mo8424q();
            i++;
        }
        this.f9703i.mo15726f();
    }

    /* renamed from: S */
    public C2268h<T>.C2269a mo8512S(long j, int i) {
        for (int i2 = 0; i2 < this.f9708n.length; i2++) {
            if (this.f9696b[i2] == i) {
                C2427f.m11767f(!this.f9698d[i2]);
                this.f9698d[i2] = true;
                this.f9708n[i2].mo8415X(j, true);
                return new C2269a(this, this.f9708n[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    /* renamed from: a */
    public void mo8371a() {
        this.f9703i.mo15042a();
        this.f9707m.mo8407L();
        if (!this.f9703i.mo15729j()) {
            this.f9699e.mo8517a();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: b */
    public long mo8279b() {
        if (mo8505H()) {
            return this.f9713s;
        }
        if (!this.f9717w) {
            return m10890E().f9691h;
        }
        return Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: c */
    public boolean mo8280c(long j) {
        List<AbstractC2259a> list;
        long j2;
        if (this.f9717w || this.f9703i.mo15729j() || this.f9703i.mo15728i()) {
            return false;
        }
        boolean mo8505H = mo8505H();
        if (mo8505H) {
            list = Collections.emptyList();
            j2 = this.f9713s;
        } else {
            list = this.f9706l;
            j2 = m10890E().f9691h;
        }
        this.f9699e.mo8523j(j, j2, list, this.f9704j);
        C2267g c2267g = this.f9704j;
        boolean z = c2267g.f9694b;
        AbstractC2264e abstractC2264e = c2267g.f9693a;
        c2267g.mo8503a();
        if (z) {
            this.f9713s = -9223372036854775807L;
            this.f9717w = true;
            return true;
        } else if (abstractC2264e == null) {
            return false;
        } else {
            this.f9710p = abstractC2264e;
            if (m10892G(abstractC2264e)) {
                AbstractC2259a abstractC2259a = (AbstractC2259a) abstractC2264e;
                if (mo8505H) {
                    long j3 = abstractC2259a.f9690g;
                    long j4 = this.f9713s;
                    if (j3 != j4) {
                        this.f9707m.mo8417Z(j4);
                        for (C2226m0 c2226m0 : this.f9708n) {
                            c2226m0.mo8417Z(this.f9713s);
                        }
                    }
                    this.f9713s = -9223372036854775807L;
                }
                abstractC2259a.mo8488k(this.f9709o);
                this.f9705k.add(abstractC2259a);
            } else if (abstractC2264e instanceof C2274l) {
                ((C2274l) abstractC2264e).mo8530g(this.f9709o);
            }
            this.f9701g.mo8316A(new C2279w(abstractC2264e.f9684a, abstractC2264e.f9685b, this.f9703i.mo15733n(abstractC2264e, this, this.f9702h.mo15720d(abstractC2264e.f9686c))), abstractC2264e.f9686c, this.f9695a, abstractC2264e.f9687d, abstractC2264e.f9688e, abstractC2264e.f9689f, abstractC2264e.f9690g, abstractC2264e.f9691h);
            return true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: d */
    public boolean mo8281d() {
        return this.f9703i.mo15729j();
    }

    /* renamed from: e */
    public long mo8513e(long j, C2506v1 c2506v1) {
        return this.f9699e.mo8519e(j, c2506v1);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    /* renamed from: f */
    public int mo8372f(C2508w0 c2508w0, C1748f c1748f, boolean z) {
        if (mo8505H()) {
            return -3;
        }
        AbstractC2259a abstractC2259a = this.f9716v;
        if (abstractC2259a != null && abstractC2259a.mo8486i(0) <= this.f9707m.mo8400B()) {
            return -3;
        }
        m10893I();
        return this.f9707m.mo8410Q(c2508w0, c1748f, z, this.f9717w);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: g */
    public long mo8283g() {
        if (this.f9717w) {
            return Long.MIN_VALUE;
        }
        if (mo8505H()) {
            return this.f9713s;
        }
        long j = this.f9714t;
        AbstractC2259a m10890E = m10890E();
        if (!m10890E.mo8526h()) {
            if (this.f9705k.size() > 1) {
                ArrayList<AbstractC2259a> arrayList = this.f9705k;
                m10890E = arrayList.get(arrayList.size() - 2);
            } else {
                m10890E = null;
            }
        }
        if (m10890E != null) {
            j = Math.max(j, m10890E.f9691h);
        }
        return Math.max(j, this.f9707m.mo8430y());
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: h */
    public void mo8284h(long j) {
        if (this.f9703i.mo15728i() || mo8505H()) {
            return;
        }
        if (!this.f9703i.mo15729j()) {
            int mo8521h = this.f9699e.mo8521h(j, this.f9706l);
            if (mo8521h >= this.f9705k.size()) {
                return;
            }
            m10888B(mo8521h);
            return;
        }
        AbstractC2264e abstractC2264e = (AbstractC2264e) C2427f.m11766e(this.f9710p);
        if ((m10892G(abstractC2264e) && m10891F(this.f9705k.size() - 1)) || !this.f9699e.mo8518c(j, abstractC2264e, this.f9706l)) {
            return;
        }
        this.f9703i.mo15726f();
        if (!m10892G(abstractC2264e)) {
            return;
        }
        this.f9716v = (AbstractC2259a) abstractC2264e;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    /* renamed from: i */
    public int mo8373i(long j) {
        if (mo8505H()) {
            return 0;
        }
        int mo8401D = this.f9707m.mo8401D(j, this.f9717w);
        AbstractC2259a abstractC2259a = this.f9716v;
        if (abstractC2259a != null) {
            mo8401D = Math.min(mo8401D, abstractC2259a.mo8486i(0) - this.f9707m.mo8400B());
        }
        this.f9707m.mo8419c0(mo8401D);
        m10893I();
        return mo8401D;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    public boolean isReady() {
        return !mo8505H() && this.f9707m.mo8406J(this.f9717w);
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4496f
    /* renamed from: j */
    public void mo8363j() {
        this.f9707m.mo8411R();
        for (C2226m0 c2226m0 : this.f9708n) {
            c2226m0.mo8411R();
        }
        this.f9699e.release();
        AbstractC2270b<T> abstractC2270b = this.f9712r;
        if (abstractC2270b != null) {
            abstractC2270b.mo8516a(this);
        }
    }

    /* renamed from: u */
    public void mo8514u(long j, boolean z) {
        if (mo8505H()) {
            return;
        }
        int mo8428w = this.f9707m.mo8428w();
        this.f9707m.mo8423p(j, z, true);
        int mo8428w2 = this.f9707m.mo8428w();
        if (mo8428w2 > mo8428w) {
            long mo8429x = this.f9707m.mo8429x();
            int i = 0;
            while (true) {
                C2226m0[] c2226m0Arr = this.f9708n;
                if (i >= c2226m0Arr.length) {
                    break;
                }
                c2226m0Arr[i].mo8423p(mo8429x, z, this.f9698d[i]);
                i++;
            }
        }
        m10887A(mo8428w2);
    }
}
