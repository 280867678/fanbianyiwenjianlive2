package p063c.p118i.p119a.p120a;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p063c.p118i.p119a.p120a.p121b2.C1628d1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p151m2.C2301y;
import p063c.p118i.p119a.p120a.p151m2.C2303z;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.g1 */
/* loaded from: classes.dex */
public final class C1782g1 {

    /* renamed from: d */
    private final AbstractC1786d f7779d;

    /* renamed from: e */
    private final AbstractC2222g0.C2223a f7780e;

    /* renamed from: f */
    private final AbstractC1843w.C1844a f7781f;

    /* renamed from: j */
    private boolean f7785j;

    /* renamed from: k */
    private AbstractC4539l0 f7786k;

    /* renamed from: i */
    private AbstractC2256p0 f7784i = new AbstractC2256p0.C2257a(0);

    /* renamed from: b */
    private final IdentityHashMap<AbstractC2209b0, C1785c> f7777b = new IdentityHashMap<>();

    /* renamed from: c */
    private final Map<Object, C1785c> f7778c = new HashMap();

    /* renamed from: a */
    private final List<C1785c> f7776a = new ArrayList();

    /* renamed from: g */
    private final HashMap<C1785c, C1784b> f7782g = new HashMap<>();

    /* renamed from: h */
    private final Set<C1785c> f7783h = new HashSet();

    /* renamed from: c.i.a.a.g1$a */
    /* loaded from: classes.dex */
    public final class C1783a implements AbstractC2222g0, AbstractC1843w {

        /* renamed from: a */
        private final C1785c f7787a;

        /* renamed from: b */
        private AbstractC2222g0.C2223a f7788b;

        /* renamed from: c */
        private AbstractC1843w.C1844a f7789c;

        public C1783a(C1785c c1785c) {
            C1782g1.this = r2;
            this.f7788b = r2.f7780e;
            this.f7789c = r2.f7781f;
            this.f7787a = c1785c;
        }

        /* renamed from: g */
        private boolean m19756g(int i, AbstractC2216e0.C2217a c2217a) {
            AbstractC2216e0.C2217a c2217a2;
            if (c2217a != null) {
                c2217a2 = C1782g1.m19770m(this.f7787a, c2217a);
                if (c2217a2 == null) {
                    return false;
                }
            } else {
                c2217a2 = null;
            }
            int m19766q = C1782g1.m19766q(this.f7787a, i);
            AbstractC2222g0.C2223a c2223a = this.f7788b;
            if (c2223a.f9439a != m19766q || !C2476p0.m17401b(c2223a.f9440b, c2217a2)) {
                this.f7788b = C1782g1.this.f7780e.m18461F(m19766q, c2217a2, 0L);
            }
            AbstractC1843w.C1844a c1844a = this.f7789c;
            if (c1844a.f7925a != m19766q || !C2476p0.m17401b(c1844a.f7926b, c2217a2)) {
                this.f7789c = C1782g1.this.f7781f.m19618t(m19766q, c2217a2);
                return true;
            }
            return true;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: a */
        public void mo18283a(int i, AbstractC2216e0.C2217a c2217a, Exception exc) {
            if (m19756g(i, c2217a)) {
                this.f7789c.m19632f(exc);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: b */
        public void mo18282b(int i, AbstractC2216e0.C2217a c2217a) {
            if (m19756g(i, c2217a)) {
                this.f7789c.m19635c();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: c */
        public void mo18281c(int i, AbstractC2216e0.C2217a c2217a) {
            if (m19756g(i, c2217a)) {
                this.f7789c.m19633e();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: d */
        public void mo18280d(int i, AbstractC2216e0.C2217a c2217a) {
            if (m19756g(i, c2217a)) {
                this.f7789c.m19636b();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: e */
        public void mo18279e(int i, AbstractC2216e0.C2217a c2217a) {
            if (m19756g(i, c2217a)) {
                this.f7789c.m19631g();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: f */
        public void mo18278f(int i, AbstractC2216e0.C2217a c2217a) {
            if (m19756g(i, c2217a)) {
                this.f7789c.m19634d();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onDownstreamFormatChanged(int i, AbstractC2216e0.C2217a c2217a, C2207a0 c2207a0) {
            if (m19756g(i, c2217a)) {
                this.f7788b.m18457d(c2207a0);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onLoadCanceled(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0) {
            if (m19756g(i, c2217a)) {
                this.f7788b.m18442s(c2297w, c2207a0);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onLoadCompleted(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0) {
            if (m19756g(i, c2217a)) {
                this.f7788b.m18439v(c2297w, c2207a0);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onLoadError(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0, IOException iOException, boolean z) {
            if (m19756g(i, c2217a)) {
                this.f7788b.m18436y(c2297w, c2207a0, iOException, z);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onLoadStarted(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0) {
            if (m19756g(i, c2217a)) {
                this.f7788b.m18465B(c2297w, c2207a0);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onUpstreamDiscarded(int i, AbstractC2216e0.C2217a c2217a, C2207a0 c2207a0) {
            if (m19756g(i, c2217a)) {
                this.f7788b.m18462E(c2207a0);
            }
        }
    }

    /* renamed from: c.i.a.a.g1$b */
    /* loaded from: classes.dex */
    public static final class C1784b {

        /* renamed from: a */
        public final AbstractC2216e0 f7791a;

        /* renamed from: b */
        public final AbstractC2216e0.AbstractC2218b f7792b;

        /* renamed from: c */
        public final AbstractC2222g0 f7793c;

        public C1784b(AbstractC2216e0 abstractC2216e0, AbstractC2216e0.AbstractC2218b abstractC2218b, AbstractC2222g0 abstractC2222g0) {
            this.f7791a = abstractC2216e0;
            this.f7792b = abstractC2218b;
            this.f7793c = abstractC2222g0;
        }
    }

    /* renamed from: c.i.a.a.g1$c */
    /* loaded from: classes.dex */
    public static final class C1785c implements AbstractC1777f1 {

        /* renamed from: a */
        public final C2303z f7794a;

        /* renamed from: d */
        public int f7797d;

        /* renamed from: e */
        public boolean f7798e;

        /* renamed from: c */
        public final List<AbstractC2216e0.C2217a> f7796c = new ArrayList();

        /* renamed from: b */
        public final Object f7795b = new Object();

        public C1785c(AbstractC2216e0 abstractC2216e0, boolean z) {
            this.f7794a = new C2303z(abstractC2216e0, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1777f1
        /* renamed from: a */
        public Object mo17191a() {
            return this.f7795b;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1777f1
        /* renamed from: b */
        public AbstractC2539y1 mo17190b() {
            return this.f7794a.m18174O();
        }

        /* renamed from: c */
        public void m19755c(int i) {
            this.f7797d = i;
            this.f7798e = false;
            this.f7796c.clear();
        }
    }

    /* renamed from: c.i.a.a.g1$d */
    /* loaded from: classes.dex */
    public interface AbstractC1786d {
        /* renamed from: c */
        void mo17125c();
    }

    public C1782g1(AbstractC1786d abstractC1786d, C1628d1 c1628d1, Handler handler) {
        this.f7779d = abstractC1786d;
        AbstractC2222g0.C2223a c2223a = new AbstractC2222g0.C2223a();
        this.f7780e = c2223a;
        AbstractC1843w.C1844a c1844a = new AbstractC1843w.C1844a();
        this.f7781f = c1844a;
        if (c1628d1 != null) {
            c2223a.m18460a(handler, c1628d1);
            c1844a.m19637a(handler, c1628d1);
        }
    }

    /* renamed from: B */
    private void m19785B(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            C1785c remove = this.f7776a.remove(i3);
            this.f7778c.remove(remove.f7795b);
            m19777f(i3, -remove.f7794a.m18174O().mo12221p());
            remove.f7798e = true;
            if (this.f7785j) {
                m19762u(remove);
            }
        }
    }

    /* renamed from: f */
    private void m19777f(int i, int i2) {
        while (i < this.f7776a.size()) {
            this.f7776a.get(i).f7797d += i2;
            i++;
        }
    }

    /* renamed from: i */
    private void m19774i(C1785c c1785c) {
        C1784b c1784b = this.f7782g.get(c1785c);
        if (c1784b != null) {
            c1784b.f7791a.mo18382f(c1784b.f7792b);
        }
    }

    /* renamed from: j */
    private void m19773j() {
        Iterator<C1785c> it = this.f7783h.iterator();
        while (it.hasNext()) {
            C1785c next = it.next();
            if (next.f7796c.isEmpty()) {
                m19774i(next);
                it.remove();
            }
        }
    }

    /* renamed from: k */
    private void m19772k(C1785c c1785c) {
        this.f7783h.add(c1785c);
        C1784b c1784b = this.f7782g.get(c1785c);
        if (c1784b != null) {
            c1784b.f7791a.mo18379q(c1784b.f7792b);
        }
    }

    /* renamed from: l */
    private static Object m19771l(Object obj) {
        return AbstractC1749d0.m19894v(obj);
    }

    /* renamed from: m */
    public static AbstractC2216e0.C2217a m19770m(C1785c c1785c, AbstractC2216e0.C2217a c2217a) {
        for (int i = 0; i < c1785c.f7796c.size(); i++) {
            if (c1785c.f7796c.get(i).f9422d == c2217a.f9422d) {
                return c2217a.m18474c(m19768o(c1785c, c2217a.f9419a));
            }
        }
        return null;
    }

    /* renamed from: n */
    private static Object m19769n(Object obj) {
        return AbstractC1749d0.m19893w(obj);
    }

    /* renamed from: o */
    private static Object m19768o(C1785c c1785c, Object obj) {
        return AbstractC1749d0.m19892y(c1785c.f7795b, obj);
    }

    /* renamed from: q */
    public static int m19766q(C1785c c1785c, int i) {
        return i + c1785c.f7797d;
    }

    /* renamed from: s */
    public /* synthetic */ void m19763t(AbstractC2216e0 abstractC2216e0, AbstractC2539y1 abstractC2539y1) {
        this.f7779d.mo17125c();
    }

    /* renamed from: u */
    private void m19762u(C1785c c1785c) {
        if (!c1785c.f7798e || !c1785c.f7796c.isEmpty()) {
            return;
        }
        C1784b c1784b = (C1784b) C2445f.m17560e(this.f7782g.remove(c1785c));
        c1784b.f7791a.mo18385b(c1784b.f7792b);
        c1784b.f7791a.mo18383e(c1784b.f7793c);
        this.f7783h.remove(c1785c);
    }

    /* renamed from: x */
    private void m19759x(C1785c c1785c) {
        C2303z c2303z = c1785c.f7794a;
        AbstractC2216e0.AbstractC2218b abstractC2218b = new AbstractC2216e0.AbstractC2218b() { // from class: c.i.a.a.a0
            {
                C1782g1.this = this;
            }

            @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0.AbstractC2218b
            /* renamed from: a */
            public final void mo18473a(AbstractC2216e0 abstractC2216e0, AbstractC2539y1 abstractC2539y1) {
                C1782g1.this.m19763t(abstractC2216e0, abstractC2539y1);
            }
        };
        C1783a c1783a = new C1783a(c1785c);
        this.f7782g.put(c1785c, new C1784b(c2303z, abstractC2218b, c1783a));
        c2303z.mo18384d(C2476p0.m17355y(), c1783a);
        c2303z.mo18381i(C2476p0.m17355y(), c1783a);
        c2303z.mo18380p(abstractC2218b, this.f7786k);
    }

    /* renamed from: A */
    public AbstractC2539y1 m19786A(int i, int i2, AbstractC2256p0 abstractC2256p0) {
        C2445f.m17564a(i >= 0 && i <= i2 && i2 <= m19767p());
        this.f7784i = abstractC2256p0;
        m19785B(i, i2);
        return m19775h();
    }

    /* renamed from: C */
    public AbstractC2539y1 m19784C(List<C1785c> list, AbstractC2256p0 abstractC2256p0) {
        m19785B(0, this.f7776a.size());
        return m19778e(this.f7776a.size(), list, abstractC2256p0);
    }

    /* renamed from: D */
    public AbstractC2539y1 m19783D(AbstractC2256p0 abstractC2256p0) {
        int m19767p = m19767p();
        if (abstractC2256p0.mo18273b() != m19767p) {
            abstractC2256p0 = abstractC2256p0.mo18267h().mo18269f(0, m19767p);
        }
        this.f7784i = abstractC2256p0;
        return m19775h();
    }

    /* renamed from: e */
    public AbstractC2539y1 m19778e(int i, List<C1785c> list, AbstractC2256p0 abstractC2256p0) {
        int i2;
        if (!list.isEmpty()) {
            this.f7784i = abstractC2256p0;
            for (int i3 = i; i3 < list.size() + i; i3++) {
                C1785c c1785c = list.get(i3 - i);
                if (i3 > 0) {
                    C1785c c1785c2 = this.f7776a.get(i3 - 1);
                    i2 = c1785c2.f7797d + c1785c2.f7794a.m18174O().mo12221p();
                } else {
                    i2 = 0;
                }
                c1785c.m19755c(i2);
                m19777f(i3, c1785c.f7794a.m18174O().mo12221p());
                this.f7776a.add(i3, c1785c);
                this.f7778c.put(c1785c.f7795b, c1785c);
                if (this.f7785j) {
                    m19759x(c1785c);
                    if (this.f7777b.isEmpty()) {
                        this.f7783h.add(c1785c);
                    } else {
                        m19774i(c1785c);
                    }
                }
            }
        }
        return m19775h();
    }

    /* renamed from: g */
    public AbstractC2209b0 m19776g(AbstractC2216e0.C2217a c2217a, AbstractC4511f abstractC4511f, long j) {
        Object m19769n = m19769n(c2217a.f9419a);
        AbstractC2216e0.C2217a m18474c = c2217a.m18474c(m19771l(c2217a.f9419a));
        C1785c c1785c = (C1785c) C2445f.m17560e(this.f7778c.get(m19769n));
        m19772k(c1785c);
        c1785c.f7796c.add(m18474c);
        C2301y mo11742a = c1785c.f7794a.mo11742a(m18474c, abstractC4511f, j);
        this.f7777b.put(mo11742a, c1785c);
        m19773j();
        return mo11742a;
    }

    /* renamed from: h */
    public AbstractC2539y1 m19775h() {
        if (this.f7776a.isEmpty()) {
            return AbstractC2539y1.f10803a;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f7776a.size(); i2++) {
            C1785c c1785c = this.f7776a.get(i2);
            c1785c.f7797d = i;
            i += c1785c.f7794a.m18174O().mo12221p();
        }
        return new C2397o1(this.f7776a, this.f7784i);
    }

    /* renamed from: p */
    public int m19767p() {
        return this.f7776a.size();
    }

    /* renamed from: r */
    public boolean m19765r() {
        return this.f7785j;
    }

    /* renamed from: v */
    public AbstractC2539y1 m19761v(int i, int i2, int i3, AbstractC2256p0 abstractC2256p0) {
        C2445f.m17564a(i >= 0 && i <= i2 && i2 <= m19767p() && i3 >= 0);
        this.f7784i = abstractC2256p0;
        if (i == i2 || i == i3) {
            return m19775h();
        }
        int min = Math.min(i, i3);
        int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
        int i4 = this.f7776a.get(min).f7797d;
        C2476p0.m17358w0(this.f7776a, i, i2, i3);
        while (min <= max) {
            C1785c c1785c = this.f7776a.get(min);
            c1785c.f7797d = i4;
            i4 += c1785c.f7794a.m18174O().mo12221p();
            min++;
        }
        return m19775h();
    }

    /* renamed from: w */
    public void m19760w(AbstractC4539l0 abstractC4539l0) {
        C2445f.m17559f(!this.f7785j);
        this.f7786k = abstractC4539l0;
        for (int i = 0; i < this.f7776a.size(); i++) {
            C1785c c1785c = this.f7776a.get(i);
            m19759x(c1785c);
            this.f7783h.add(c1785c);
        }
        this.f7785j = true;
    }

    /* renamed from: y */
    public void m19758y() {
        for (C1784b c1784b : this.f7782g.values()) {
            try {
                c1784b.f7791a.mo18385b(c1784b.f7792b);
            } catch (RuntimeException e) {
                C2485u.m17300d("MediaSourceList", "Failed to release child source.", e);
            }
            c1784b.f7791a.mo18383e(c1784b.f7793c);
        }
        this.f7782g.clear();
        this.f7783h.clear();
        this.f7785j = false;
    }

    /* renamed from: z */
    public void m19757z(AbstractC2209b0 abstractC2209b0) {
        C1785c c1785c = (C1785c) C2445f.m17560e(this.f7777b.remove(abstractC2209b0));
        c1785c.f7794a.mo11739n(abstractC2209b0);
        c1785c.f7796c.remove(((C2301y) abstractC2209b0).f9763a);
        if (!this.f7777b.isEmpty()) {
            m19773j();
        }
        m19762u(c1785c);
    }
}
