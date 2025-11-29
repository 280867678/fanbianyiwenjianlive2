package p063c.p118i.p119a.p120a;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p063c.p118i.p119a.p120a.p121b2.C1610d1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2238p0;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p151m2.C2283y;
import p063c.p118i.p119a.p120a.p151m2.C2285z;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.g1 */
/* loaded from: classes.dex */
public final class C1764g1 {

    /* renamed from: d */
    private final AbstractC1768d f7773d;

    /* renamed from: e */
    private final AbstractC2204g0.C2205a f7774e;

    /* renamed from: f */
    private final AbstractC1825w.C1826a f7775f;

    /* renamed from: j */
    private boolean f7779j;

    /* renamed from: k */
    private AbstractC4517l0 f7780k;

    /* renamed from: i */
    private AbstractC2238p0 f7778i = new AbstractC2238p0.C2239a(0);

    /* renamed from: b */
    private final IdentityHashMap<AbstractC2191b0, C1767c> f7771b = new IdentityHashMap<>();

    /* renamed from: c */
    private final Map<Object, C1767c> f7772c = new HashMap();

    /* renamed from: a */
    private final List<C1767c> f7770a = new ArrayList();

    /* renamed from: g */
    private final HashMap<C1767c, C1766b> f7776g = new HashMap<>();

    /* renamed from: h */
    private final Set<C1767c> f7777h = new HashSet();

    /* renamed from: c.i.a.a.g1$a */
    /* loaded from: classes.dex */
    public final class C1765a implements AbstractC2204g0, AbstractC1825w {

        /* renamed from: a */
        private final C1767c f7781a;

        /* renamed from: b */
        private AbstractC2204g0.C2205a f7782b;

        /* renamed from: c */
        private AbstractC1825w.C1826a f7783c;

        public C1765a(C1767c c1767c) {
            C1764g1.this = r2;
            this.f7782b = r2.f7774e;
            this.f7783c = r2.f7775f;
            this.f7781a = c1767c;
        }

        /* renamed from: g */
        private boolean m8560g(int i, AbstractC2198e0.C2199a c2199a) {
            AbstractC2198e0.C2199a c2199a2;
            if (c2199a != null) {
                c2199a2 = C1764g1.m8540m(this.f7781a, c2199a);
                if (c2199a2 == null) {
                    return false;
                }
            } else {
                c2199a2 = null;
            }
            int m8543q = C1764g1.m8543q(this.f7781a, i);
            AbstractC2204g0.C2205a c2205a = this.f7782b;
            if (c2205a.f9433a != m8543q || !C2458p0.m11948b(c2205a.f9434b, c2199a2)) {
                this.f7782b = C1764g1.this.f7774e.mo8321F(m8543q, c2199a2, 0L);
            }
            AbstractC1825w.C1826a c1826a = this.f7783c;
            if (c1826a.f7919a != m8543q || !C2458p0.m11948b(c1826a.f7920b, c2199a2)) {
                this.f7783c = C1764g1.this.f7775f.mo7558t(m8543q, c2199a2);
                return true;
            }
            return true;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: a */
        public void mo6991a(int i, AbstractC2198e0.C2199a c2199a, Exception exc) {
            if (m8560g(i, c2199a)) {
                this.f7783c.mo7550f(exc);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: b */
        public void mo6992b(int i, AbstractC2198e0.C2199a c2199a) {
            if (m8560g(i, c2199a)) {
                this.f7783c.mo7547c();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: c */
        public void mo6993c(int i, AbstractC2198e0.C2199a c2199a) {
            if (m8560g(i, c2199a)) {
                this.f7783c.mo7549e();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: d */
        public void mo6994d(int i, AbstractC2198e0.C2199a c2199a) {
            if (m8560g(i, c2199a)) {
                this.f7783c.mo7546b();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: e */
        public void mo6995e(int i, AbstractC2198e0.C2199a c2199a) {
            if (m8560g(i, c2199a)) {
                this.f7783c.mo7551g();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: f */
        public void mo6996f(int i, AbstractC2198e0.C2199a c2199a) {
            if (m8560g(i, c2199a)) {
                this.f7783c.mo7548d();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onDownstreamFormatChanged(int i, AbstractC2198e0.C2199a c2199a, C2189a0 c2189a0) {
            if (m8560g(i, c2199a)) {
                this.f7782b.mo8324d(c2189a0);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onLoadCanceled(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0) {
            if (m8560g(i, c2199a)) {
                this.f7782b.mo8333s(c2279w, c2189a0);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onLoadCompleted(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0) {
            if (m8560g(i, c2199a)) {
                this.f7782b.mo8336v(c2279w, c2189a0);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onLoadError(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0, IOException iOException, boolean z) {
            if (m8560g(i, c2199a)) {
                this.f7782b.mo8339y(c2279w, c2189a0, iOException, z);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onLoadStarted(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0) {
            if (m8560g(i, c2199a)) {
                this.f7782b.mo8317B(c2279w, c2189a0);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onUpstreamDiscarded(int i, AbstractC2198e0.C2199a c2199a, C2189a0 c2189a0) {
            if (m8560g(i, c2199a)) {
                this.f7782b.mo8320E(c2189a0);
            }
        }
    }

    /* renamed from: c.i.a.a.g1$b */
    /* loaded from: classes.dex */
    public static final class C1766b {

        /* renamed from: a */
        public final AbstractC2198e0 f7785a;

        /* renamed from: b */
        public final AbstractC2198e0.AbstractC2200b f7786b;

        /* renamed from: c */
        public final AbstractC2204g0 f7787c;

        public C1766b(AbstractC2198e0 abstractC2198e0, AbstractC2198e0.AbstractC2200b abstractC2200b, AbstractC2204g0 abstractC2204g0) {
            this.f7785a = abstractC2198e0;
            this.f7786b = abstractC2200b;
            this.f7787c = abstractC2204g0;
        }
    }

    /* renamed from: c.i.a.a.g1$c */
    /* loaded from: classes.dex */
    public static final class C1767c implements AbstractC1759f1 {

        /* renamed from: a */
        public final C2285z f7788a;

        /* renamed from: d */
        public int f7791d;

        /* renamed from: e */
        public boolean f7792e;

        /* renamed from: c */
        public final List<AbstractC2198e0.C2199a> f7790c = new ArrayList();

        /* renamed from: b */
        public final Object f7789b = new Object();

        public C1767c(AbstractC2198e0 abstractC2198e0, boolean z) {
            this.f7788a = new C2285z(abstractC2198e0, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1759f1
        /* renamed from: a */
        public Object mo7422a() {
            return this.f7789b;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1759f1
        /* renamed from: b */
        public AbstractC2521y1 mo7423b() {
            return this.f7788a.mo8544O();
        }

        /* renamed from: c */
        public void mo7451c(int i) {
            this.f7791d = i;
            this.f7792e = false;
            this.f7790c.clear();
        }
    }

    /* renamed from: c.i.a.a.g1$d */
    /* loaded from: classes.dex */
    public interface AbstractC1768d {
        /* renamed from: c */
        void mo7452c();
    }

    public C1764g1(AbstractC1768d abstractC1768d, C1610d1 c1610d1, Handler handler) {
        this.f7773d = abstractC1768d;
        AbstractC2204g0.C2205a c2205a = new AbstractC2204g0.C2205a();
        this.f7774e = c2205a;
        AbstractC1825w.C1826a c1826a = new AbstractC1825w.C1826a();
        this.f7775f = c1826a;
        if (c1610d1 != null) {
            c2205a.mo8322a(handler, c1610d1);
            c1826a.mo7545a(handler, c1610d1);
        }
    }

    /* renamed from: B */
    private void m8530B(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            C1767c remove = this.f7770a.remove(i3);
            this.f7772c.remove(remove.f7789b);
            m8535f(i3, -remove.f7788a.mo8544O().mo8452p());
            remove.f7792e = true;
            if (this.f7779j) {
                m8545u(remove);
            }
        }
    }

    /* renamed from: f */
    private void m8535f(int i, int i2) {
        while (i < this.f7770a.size()) {
            this.f7770a.get(i).f7791d += i2;
            i++;
        }
    }

    /* renamed from: i */
    private void m8536i(C1767c c1767c) {
        C1766b c1766b = this.f7776g.get(c1767c);
        if (c1766b != null) {
            c1766b.f7785a.mo8304f(c1766b.f7786b);
        }
    }

    /* renamed from: j */
    private void m8537j() {
        Iterator<C1767c> it = this.f7777h.iterator();
        while (it.hasNext()) {
            C1767c next = it.next();
            if (next.f7790c.isEmpty()) {
                m8536i(next);
                it.remove();
            }
        }
    }

    /* renamed from: k */
    private void m8538k(C1767c c1767c) {
        this.f7777h.add(c1767c);
        C1766b c1766b = this.f7776g.get(c1767c);
        if (c1766b != null) {
            c1766b.f7785a.mo8312q(c1766b.f7786b);
        }
    }

    /* renamed from: l */
    private static Object m8539l(Object obj) {
        return AbstractC1731d0.m8381v(obj);
    }

    /* renamed from: m */
    public static AbstractC2198e0.C2199a m8540m(C1767c c1767c, AbstractC2198e0.C2199a c2199a) {
        for (int i = 0; i < c1767c.f7790c.size(); i++) {
            if (c1767c.f7790c.get(i).f9416d == c2199a.f9416d) {
                return c2199a.mo8313c(m8542o(c1767c, c2199a.f9413a));
            }
        }
        return null;
    }

    /* renamed from: n */
    private static Object m8541n(Object obj) {
        return AbstractC1731d0.m8382w(obj);
    }

    /* renamed from: o */
    private static Object m8542o(C1767c c1767c, Object obj) {
        return AbstractC1731d0.m8383y(c1767c.f7789b, obj);
    }

    /* renamed from: q */
    public static int m8543q(C1767c c1767c, int i) {
        return i + c1767c.f7791d;
    }

    /* renamed from: s */
    public /* synthetic */ void mo7446t(AbstractC2198e0 abstractC2198e0, AbstractC2521y1 abstractC2521y1) {
        this.f7773d.mo7452c();
    }

    /* renamed from: u */
    private void m8545u(C1767c c1767c) {
        if (!c1767c.f7792e || !c1767c.f7790c.isEmpty()) {
            return;
        }
        C1766b c1766b = (C1766b) C2427f.m11766e(this.f7776g.remove(c1767c));
        c1766b.f7785a.mo8301b(c1766b.f7786b);
        c1766b.f7785a.mo8303e(c1766b.f7787c);
        this.f7777h.remove(c1767c);
    }

    /* renamed from: x */
    private void m8546x(C1767c c1767c) {
        C2285z c2285z = c1767c.f7788a;
        AbstractC2198e0.AbstractC2200b abstractC2200b = new AbstractC2198e0.AbstractC2200b() { // from class: c.i.a.a.a0
            {
                C1764g1.this = this;
            }

            @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0.AbstractC2200b
            /* renamed from: a */
            public final void mo6961a(AbstractC2198e0 abstractC2198e0, AbstractC2521y1 abstractC2521y1) {
                C1764g1.this.mo7446t(abstractC2198e0, abstractC2521y1);
            }
        };
        C1765a c1765a = new C1765a(c1767c);
        this.f7776g.put(c1767c, new C1766b(c2285z, abstractC2200b, c1765a));
        c2285z.mo8302d(C2458p0.m11994y(), c1765a);
        c2285z.mo8306i(C2458p0.m11994y(), c1765a);
        c2285z.mo8311p(abstractC2200b, this.f7780k);
    }

    /* renamed from: A */
    public AbstractC2521y1 mo7438A(int i, int i2, AbstractC2238p0 abstractC2238p0) {
        C2427f.m11762a(i >= 0 && i <= i2 && i2 <= mo7444p());
        this.f7778i = abstractC2238p0;
        m8530B(i, i2);
        return mo7443h();
    }

    /* renamed from: C */
    public AbstractC2521y1 mo7439C(List<C1767c> list, AbstractC2238p0 abstractC2238p0) {
        m8530B(0, this.f7770a.size());
        return mo7441e(this.f7770a.size(), list, abstractC2238p0);
    }

    /* renamed from: D */
    public AbstractC2521y1 mo7440D(AbstractC2238p0 abstractC2238p0) {
        int mo7444p = mo7444p();
        if (abstractC2238p0.mo8443b() != mo7444p) {
            abstractC2238p0 = abstractC2238p0.mo8449h().mo8447f(0, mo7444p);
        }
        this.f7778i = abstractC2238p0;
        return mo7443h();
    }

    /* renamed from: e */
    public AbstractC2521y1 mo7441e(int i, List<C1767c> list, AbstractC2238p0 abstractC2238p0) {
        int i2;
        if (!list.isEmpty()) {
            this.f7778i = abstractC2238p0;
            for (int i3 = i; i3 < list.size() + i; i3++) {
                C1767c c1767c = list.get(i3 - i);
                if (i3 > 0) {
                    C1767c c1767c2 = this.f7770a.get(i3 - 1);
                    i2 = c1767c2.f7791d + c1767c2.f7788a.mo8544O().mo8452p();
                } else {
                    i2 = 0;
                }
                c1767c.mo7451c(i2);
                m8535f(i3, c1767c.f7788a.mo8544O().mo8452p());
                this.f7770a.add(i3, c1767c);
                this.f7772c.put(c1767c.f7789b, c1767c);
                if (this.f7779j) {
                    m8546x(c1767c);
                    if (this.f7771b.isEmpty()) {
                        this.f7777h.add(c1767c);
                    } else {
                        m8536i(c1767c);
                    }
                }
            }
        }
        return mo7443h();
    }

    /* renamed from: g */
    public AbstractC2191b0 mo7442g(AbstractC2198e0.C2199a c2199a, AbstractC4489f abstractC4489f, long j) {
        Object m8541n = m8541n(c2199a.f9413a);
        AbstractC2198e0.C2199a mo8313c = c2199a.mo8313c(m8539l(c2199a.f9413a));
        C1767c c1767c = (C1767c) C2427f.m11766e(this.f7772c.get(m8541n));
        m8538k(c1767c);
        c1767c.f7790c.add(mo8313c);
        C2283y mo8300a = c1767c.f7788a.mo8300a(mo8313c, abstractC4489f, j);
        this.f7771b.put(mo8300a, c1767c);
        m8537j();
        return mo8300a;
    }

    /* renamed from: h */
    public AbstractC2521y1 mo7443h() {
        if (this.f7770a.isEmpty()) {
            return AbstractC2521y1.f10797a;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f7770a.size(); i2++) {
            C1767c c1767c = this.f7770a.get(i2);
            c1767c.f7791d = i;
            i += c1767c.f7788a.mo8544O().mo8452p();
        }
        return new C2379o1(this.f7770a, this.f7778i);
    }

    /* renamed from: p */
    public int mo7444p() {
        return this.f7770a.size();
    }

    /* renamed from: r */
    public boolean mo7445r() {
        return this.f7779j;
    }

    /* renamed from: v */
    public AbstractC2521y1 mo7447v(int i, int i2, int i3, AbstractC2238p0 abstractC2238p0) {
        C2427f.m11762a(i >= 0 && i <= i2 && i2 <= mo7444p() && i3 >= 0);
        this.f7778i = abstractC2238p0;
        if (i == i2 || i == i3) {
            return mo7443h();
        }
        int min = Math.min(i, i3);
        int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
        int i4 = this.f7770a.get(min).f7791d;
        C2458p0.m11991w0(this.f7770a, i, i2, i3);
        while (min <= max) {
            C1767c c1767c = this.f7770a.get(min);
            c1767c.f7791d = i4;
            i4 += c1767c.f7788a.mo8544O().mo8452p();
            min++;
        }
        return mo7443h();
    }

    /* renamed from: w */
    public void mo7448w(AbstractC4517l0 abstractC4517l0) {
        C2427f.m11767f(!this.f7779j);
        this.f7780k = abstractC4517l0;
        for (int i = 0; i < this.f7770a.size(); i++) {
            C1767c c1767c = this.f7770a.get(i);
            m8546x(c1767c);
            this.f7777h.add(c1767c);
        }
        this.f7779j = true;
    }

    /* renamed from: y */
    public void mo7449y() {
        for (C1766b c1766b : this.f7776g.values()) {
            try {
                c1766b.f7785a.mo8301b(c1766b.f7786b);
            } catch (RuntimeException e) {
                C2467u.m12050d("MediaSourceList", "Failed to release child source.", e);
            }
            c1766b.f7785a.mo8303e(c1766b.f7787c);
        }
        this.f7776g.clear();
        this.f7777h.clear();
        this.f7779j = false;
    }

    /* renamed from: z */
    public void mo7450z(AbstractC2191b0 abstractC2191b0) {
        C1767c c1767c = (C1767c) C2427f.m11766e(this.f7771b.remove(abstractC2191b0));
        c1767c.f7788a.mo8309n(abstractC2191b0);
        c1767c.f7790c.remove(((C2283y) abstractC2191b0).f9757a);
        if (!this.f7771b.isEmpty()) {
            m8537j();
        }
        m8545u(c1767c);
    }
}
