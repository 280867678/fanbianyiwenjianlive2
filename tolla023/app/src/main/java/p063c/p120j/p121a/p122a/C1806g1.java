package p063c.p120j.p121a.p122a;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p063c.p120j.p121a.p122a.p123b2.C1652d1;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p153m2.C2325y;
import p063c.p120j.p121a.p122a.p153m2.C2327z;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.g1 */
/* loaded from: classes.dex */
public final class C1806g1 {

    /* renamed from: d */
    private final AbstractC1810d f7807d;

    /* renamed from: e */
    private final AbstractC2246g0.C2247a f7808e;

    /* renamed from: f */
    private final AbstractC1867w.C1868a f7809f;

    /* renamed from: j */
    private boolean f7813j;

    /* renamed from: k */
    private AbstractC4612l0 f7814k;

    /* renamed from: i */
    private AbstractC2280p0 f7812i = new AbstractC2280p0.C2281a(0);

    /* renamed from: b */
    private final IdentityHashMap<AbstractC2233b0, C1809c> f7805b = new IdentityHashMap<>();

    /* renamed from: c */
    private final Map<Object, C1809c> f7806c = new HashMap();

    /* renamed from: a */
    private final List<C1809c> f7804a = new ArrayList();

    /* renamed from: g */
    private final HashMap<C1809c, C1808b> f7810g = new HashMap<>();

    /* renamed from: h */
    private final Set<C1809c> f7811h = new HashSet();

    /* renamed from: c.j.a.a.g1$a */
    /* loaded from: classes.dex */
    public final class C1807a implements AbstractC2246g0, AbstractC1867w {

        /* renamed from: a */
        private final C1809c f7815a;

        /* renamed from: b */
        private AbstractC2246g0.C2247a f7816b;

        /* renamed from: c */
        private AbstractC1867w.C1868a f7817c;

        public C1807a(C1809c c1809c) {
            C1806g1.this = r2;
            this.f7816b = r2.f7808e;
            this.f7817c = r2.f7809f;
            this.f7815a = c1809c;
        }

        /* renamed from: g */
        private boolean m20763g(int i, AbstractC2240e0.C2241a c2241a) {
            AbstractC2240e0.C2241a c2241a2;
            if (c2241a != null) {
                c2241a2 = C1806g1.m20777m(this.f7815a, c2241a);
                if (c2241a2 == null) {
                    return false;
                }
            } else {
                c2241a2 = null;
            }
            int m20773q = C1806g1.m20773q(this.f7815a, i);
            AbstractC2246g0.C2247a c2247a = this.f7816b;
            if (c2247a.f9467a != m20773q || !C2500p0.m18408b(c2247a.f9468b, c2241a2)) {
                this.f7816b = C1806g1.this.f7808e.m19468F(m20773q, c2241a2, 0L);
            }
            AbstractC1867w.C1868a c1868a = this.f7817c;
            if (c1868a.f7953a != m20773q || !C2500p0.m18408b(c1868a.f7954b, c2241a2)) {
                this.f7817c = C1806g1.this.f7809f.m20625t(m20773q, c2241a2);
                return true;
            }
            return true;
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: a */
        public void mo19290a(int i, AbstractC2240e0.C2241a c2241a, Exception exc) {
            if (m20763g(i, c2241a)) {
                this.f7817c.m20639f(exc);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: b */
        public void mo19289b(int i, AbstractC2240e0.C2241a c2241a) {
            if (m20763g(i, c2241a)) {
                this.f7817c.m20642c();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: c */
        public void mo19288c(int i, AbstractC2240e0.C2241a c2241a) {
            if (m20763g(i, c2241a)) {
                this.f7817c.m20640e();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: d */
        public void mo19287d(int i, AbstractC2240e0.C2241a c2241a) {
            if (m20763g(i, c2241a)) {
                this.f7817c.m20643b();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: e */
        public void mo19286e(int i, AbstractC2240e0.C2241a c2241a) {
            if (m20763g(i, c2241a)) {
                this.f7817c.m20638g();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: f */
        public void mo19285f(int i, AbstractC2240e0.C2241a c2241a) {
            if (m20763g(i, c2241a)) {
                this.f7817c.m20641d();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onDownstreamFormatChanged(int i, AbstractC2240e0.C2241a c2241a, C2231a0 c2231a0) {
            if (m20763g(i, c2241a)) {
                this.f7816b.m19464d(c2231a0);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onLoadCanceled(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0) {
            if (m20763g(i, c2241a)) {
                this.f7816b.m19449s(c2321w, c2231a0);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onLoadCompleted(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0) {
            if (m20763g(i, c2241a)) {
                this.f7816b.m19446v(c2321w, c2231a0);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onLoadError(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0, IOException iOException, boolean z) {
            if (m20763g(i, c2241a)) {
                this.f7816b.m19443y(c2321w, c2231a0, iOException, z);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onLoadStarted(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0) {
            if (m20763g(i, c2241a)) {
                this.f7816b.m19472B(c2321w, c2231a0);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onUpstreamDiscarded(int i, AbstractC2240e0.C2241a c2241a, C2231a0 c2231a0) {
            if (m20763g(i, c2241a)) {
                this.f7816b.m19469E(c2231a0);
            }
        }
    }

    /* renamed from: c.j.a.a.g1$b */
    /* loaded from: classes.dex */
    public static final class C1808b {

        /* renamed from: a */
        public final AbstractC2240e0 f7819a;

        /* renamed from: b */
        public final AbstractC2240e0.AbstractC2242b f7820b;

        /* renamed from: c */
        public final AbstractC2246g0 f7821c;

        public C1808b(AbstractC2240e0 abstractC2240e0, AbstractC2240e0.AbstractC2242b abstractC2242b, AbstractC2246g0 abstractC2246g0) {
            this.f7819a = abstractC2240e0;
            this.f7820b = abstractC2242b;
            this.f7821c = abstractC2246g0;
        }
    }

    /* renamed from: c.j.a.a.g1$c */
    /* loaded from: classes.dex */
    public static final class C1809c implements AbstractC1801f1 {

        /* renamed from: a */
        public final C2327z f7822a;

        /* renamed from: d */
        public int f7825d;

        /* renamed from: e */
        public boolean f7826e;

        /* renamed from: c */
        public final List<AbstractC2240e0.C2241a> f7824c = new ArrayList();

        /* renamed from: b */
        public final Object f7823b = new Object();

        public C1809c(AbstractC2240e0 abstractC2240e0, boolean z) {
            this.f7822a = new C2327z(abstractC2240e0, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1801f1
        /* renamed from: a */
        public Object mo18198a() {
            return this.f7823b;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1801f1
        /* renamed from: b */
        public AbstractC2563y1 mo18197b() {
            return this.f7822a.m19181O();
        }

        /* renamed from: c */
        public void m20762c(int i) {
            this.f7825d = i;
            this.f7826e = false;
            this.f7824c.clear();
        }
    }

    /* renamed from: c.j.a.a.g1$d */
    /* loaded from: classes.dex */
    public interface AbstractC1810d {
        /* renamed from: c */
        void mo18132c();
    }

    public C1806g1(AbstractC1810d abstractC1810d, C1652d1 c1652d1, Handler handler) {
        this.f7807d = abstractC1810d;
        AbstractC2246g0.C2247a c2247a = new AbstractC2246g0.C2247a();
        this.f7808e = c2247a;
        AbstractC1867w.C1868a c1868a = new AbstractC1867w.C1868a();
        this.f7809f = c1868a;
        if (c1652d1 != null) {
            c2247a.m19467a(handler, c1652d1);
            c1868a.m20644a(handler, c1652d1);
        }
    }

    /* renamed from: B */
    private void m20792B(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            C1809c remove = this.f7804a.remove(i3);
            this.f7806c.remove(remove.f7823b);
            m20784f(i3, -remove.f7822a.m19181O().mo13131p());
            remove.f7826e = true;
            if (this.f7813j) {
                m20769u(remove);
            }
        }
    }

    /* renamed from: f */
    private void m20784f(int i, int i2) {
        while (i < this.f7804a.size()) {
            this.f7804a.get(i).f7825d += i2;
            i++;
        }
    }

    /* renamed from: i */
    private void m20781i(C1809c c1809c) {
        C1808b c1808b = this.f7810g.get(c1809c);
        if (c1808b != null) {
            c1808b.f7819a.mo19389f(c1808b.f7820b);
        }
    }

    /* renamed from: j */
    private void m20780j() {
        Iterator<C1809c> it = this.f7811h.iterator();
        while (it.hasNext()) {
            C1809c next = it.next();
            if (next.f7824c.isEmpty()) {
                m20781i(next);
                it.remove();
            }
        }
    }

    /* renamed from: k */
    private void m20779k(C1809c c1809c) {
        this.f7811h.add(c1809c);
        C1808b c1808b = this.f7810g.get(c1809c);
        if (c1808b != null) {
            c1808b.f7819a.mo19386q(c1808b.f7820b);
        }
    }

    /* renamed from: l */
    private static Object m20778l(Object obj) {
        return AbstractC1773d0.m20901v(obj);
    }

    /* renamed from: m */
    public static AbstractC2240e0.C2241a m20777m(C1809c c1809c, AbstractC2240e0.C2241a c2241a) {
        for (int i = 0; i < c1809c.f7824c.size(); i++) {
            if (c1809c.f7824c.get(i).f9450d == c2241a.f9450d) {
                return c2241a.m19481c(m20775o(c1809c, c2241a.f9447a));
            }
        }
        return null;
    }

    /* renamed from: n */
    private static Object m20776n(Object obj) {
        return AbstractC1773d0.m20900w(obj);
    }

    /* renamed from: o */
    private static Object m20775o(C1809c c1809c, Object obj) {
        return AbstractC1773d0.m20899y(c1809c.f7823b, obj);
    }

    /* renamed from: q */
    public static int m20773q(C1809c c1809c, int i) {
        return i + c1809c.f7825d;
    }

    /* renamed from: s */
    public /* synthetic */ void m20770t(AbstractC2240e0 abstractC2240e0, AbstractC2563y1 abstractC2563y1) {
        this.f7807d.mo18132c();
    }

    /* renamed from: u */
    private void m20769u(C1809c c1809c) {
        if (!c1809c.f7826e || !c1809c.f7824c.isEmpty()) {
            return;
        }
        C1808b c1808b = (C1808b) C2469f.m18567e(this.f7810g.remove(c1809c));
        c1808b.f7819a.mo19392b(c1808b.f7820b);
        c1808b.f7819a.mo19390e(c1808b.f7821c);
        this.f7811h.remove(c1809c);
    }

    /* renamed from: x */
    private void m20766x(C1809c c1809c) {
        C2327z c2327z = c1809c.f7822a;
        AbstractC2240e0.AbstractC2242b abstractC2242b = new AbstractC2240e0.AbstractC2242b() { // from class: c.j.a.a.a0
            {
                C1806g1.this = this;
            }

            @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0.AbstractC2242b
            /* renamed from: a */
            public final void mo19480a(AbstractC2240e0 abstractC2240e0, AbstractC2563y1 abstractC2563y1) {
                C1806g1.this.m20770t(abstractC2240e0, abstractC2563y1);
            }
        };
        C1807a c1807a = new C1807a(c1809c);
        this.f7810g.put(c1809c, new C1808b(c2327z, abstractC2242b, c1807a));
        c2327z.mo19391d(C2500p0.m18362y(), c1807a);
        c2327z.mo19388i(C2500p0.m18362y(), c1807a);
        c2327z.mo19387p(abstractC2242b, this.f7814k);
    }

    /* renamed from: A */
    public AbstractC2563y1 m20793A(int i, int i2, AbstractC2280p0 abstractC2280p0) {
        C2469f.m18571a(i >= 0 && i <= i2 && i2 <= m20774p());
        this.f7812i = abstractC2280p0;
        m20792B(i, i2);
        return m20782h();
    }

    /* renamed from: C */
    public AbstractC2563y1 m20791C(List<C1809c> list, AbstractC2280p0 abstractC2280p0) {
        m20792B(0, this.f7804a.size());
        return m20785e(this.f7804a.size(), list, abstractC2280p0);
    }

    /* renamed from: D */
    public AbstractC2563y1 m20790D(AbstractC2280p0 abstractC2280p0) {
        int m20774p = m20774p();
        if (abstractC2280p0.mo19280b() != m20774p) {
            abstractC2280p0 = abstractC2280p0.mo19274h().mo19276f(0, m20774p);
        }
        this.f7812i = abstractC2280p0;
        return m20782h();
    }

    /* renamed from: e */
    public AbstractC2563y1 m20785e(int i, List<C1809c> list, AbstractC2280p0 abstractC2280p0) {
        int i2;
        if (!list.isEmpty()) {
            this.f7812i = abstractC2280p0;
            for (int i3 = i; i3 < list.size() + i; i3++) {
                C1809c c1809c = list.get(i3 - i);
                if (i3 > 0) {
                    C1809c c1809c2 = this.f7804a.get(i3 - 1);
                    i2 = c1809c2.f7825d + c1809c2.f7822a.m19181O().mo13131p();
                } else {
                    i2 = 0;
                }
                c1809c.m20762c(i2);
                m20784f(i3, c1809c.f7822a.m19181O().mo13131p());
                this.f7804a.add(i3, c1809c);
                this.f7806c.put(c1809c.f7823b, c1809c);
                if (this.f7813j) {
                    m20766x(c1809c);
                    if (this.f7805b.isEmpty()) {
                        this.f7811h.add(c1809c);
                    } else {
                        m20781i(c1809c);
                    }
                }
            }
        }
        return m20782h();
    }

    /* renamed from: g */
    public AbstractC2233b0 m20783g(AbstractC2240e0.C2241a c2241a, AbstractC4584f abstractC4584f, long j) {
        Object m20776n = m20776n(c2241a.f9447a);
        AbstractC2240e0.C2241a m19481c = c2241a.m19481c(m20778l(c2241a.f9447a));
        C1809c c1809c = (C1809c) C2469f.m18567e(this.f7806c.get(m20776n));
        m20779k(c1809c);
        c1809c.f7824c.add(m19481c);
        C2325y mo12652a = c1809c.f7822a.mo12652a(m19481c, abstractC4584f, j);
        this.f7805b.put(mo12652a, c1809c);
        m20780j();
        return mo12652a;
    }

    /* renamed from: h */
    public AbstractC2563y1 m20782h() {
        if (this.f7804a.isEmpty()) {
            return AbstractC2563y1.f10831a;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f7804a.size(); i2++) {
            C1809c c1809c = this.f7804a.get(i2);
            c1809c.f7825d = i;
            i += c1809c.f7822a.m19181O().mo13131p();
        }
        return new C2421o1(this.f7804a, this.f7812i);
    }

    /* renamed from: p */
    public int m20774p() {
        return this.f7804a.size();
    }

    /* renamed from: r */
    public boolean m20772r() {
        return this.f7813j;
    }

    /* renamed from: v */
    public AbstractC2563y1 m20768v(int i, int i2, int i3, AbstractC2280p0 abstractC2280p0) {
        C2469f.m18571a(i >= 0 && i <= i2 && i2 <= m20774p() && i3 >= 0);
        this.f7812i = abstractC2280p0;
        if (i == i2 || i == i3) {
            return m20782h();
        }
        int min = Math.min(i, i3);
        int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
        int i4 = this.f7804a.get(min).f7825d;
        C2500p0.m18365w0(this.f7804a, i, i2, i3);
        while (min <= max) {
            C1809c c1809c = this.f7804a.get(min);
            c1809c.f7825d = i4;
            i4 += c1809c.f7822a.m19181O().mo13131p();
            min++;
        }
        return m20782h();
    }

    /* renamed from: w */
    public void m20767w(AbstractC4612l0 abstractC4612l0) {
        C2469f.m18566f(!this.f7813j);
        this.f7814k = abstractC4612l0;
        for (int i = 0; i < this.f7804a.size(); i++) {
            C1809c c1809c = this.f7804a.get(i);
            m20766x(c1809c);
            this.f7811h.add(c1809c);
        }
        this.f7813j = true;
    }

    /* renamed from: y */
    public void m20765y() {
        for (C1808b c1808b : this.f7810g.values()) {
            try {
                c1808b.f7819a.mo19392b(c1808b.f7820b);
            } catch (RuntimeException e) {
                C2509u.m18307d("MediaSourceList", "Failed to release child source.", e);
            }
            c1808b.f7819a.mo19390e(c1808b.f7821c);
        }
        this.f7810g.clear();
        this.f7811h.clear();
        this.f7813j = false;
    }

    /* renamed from: z */
    public void m20764z(AbstractC2233b0 abstractC2233b0) {
        C1809c c1809c = (C1809c) C2469f.m18567e(this.f7805b.remove(abstractC2233b0));
        c1809c.f7822a.mo12649n(abstractC2233b0);
        c1809c.f7824c.remove(((C2325y) abstractC2233b0).f9791a);
        if (!this.f7805b.isEmpty()) {
            m20780j();
        }
        m20769u(c1809c);
    }
}
