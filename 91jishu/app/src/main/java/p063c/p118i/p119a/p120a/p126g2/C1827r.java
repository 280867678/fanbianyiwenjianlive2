package p063c.p118i.p119a.p120a.p126g2;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.C4594y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1841v;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p126g2.C1820q;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import p063c.p118i.p182b.p184b.AbstractC2750u;
import p063c.p118i.p182b.p184b.C2732p0;

/* renamed from: c.i.a.a.g2.r */
/* loaded from: classes.dex */
public class C1827r implements AbstractC1847y {

    /* renamed from: c */
    private final UUID f7876c;

    /* renamed from: d */
    private final AbstractC1794d0.AbstractC1797c f7877d;

    /* renamed from: e */
    private final AbstractC1808i0 f7878e;

    /* renamed from: f */
    private final HashMap<String, String> f7879f;

    /* renamed from: g */
    private final boolean f7880g;

    /* renamed from: h */
    private final int[] f7881h;

    /* renamed from: i */
    private final boolean f7882i;

    /* renamed from: j */
    private final C1833f f7883j;

    /* renamed from: k */
    private final AbstractC4509e0 f7884k;

    /* renamed from: l */
    private final C1834g f7885l;

    /* renamed from: m */
    private final long f7886m;

    /* renamed from: n */
    private final List<C1820q> f7887n;

    /* renamed from: o */
    private final List<C1820q> f7888o;

    /* renamed from: p */
    private final Set<C1820q> f7889p;

    /* renamed from: q */
    private int f7890q;

    /* renamed from: r */
    private AbstractC1794d0 f7891r;

    /* renamed from: s */
    private C1820q f7892s;

    /* renamed from: t */
    private C1820q f7893t;

    /* renamed from: u */
    private Looper f7894u;

    /* renamed from: v */
    private Handler f7895v;

    /* renamed from: w */
    private int f7896w;

    /* renamed from: x */
    private byte[] f7897x;

    /* renamed from: y */
    volatile HandlerC1831d f7898y;

    /* renamed from: c.i.a.a.g2.r$b */
    /* loaded from: classes.dex */
    public static final class C1829b {

        /* renamed from: d */
        private boolean f7902d;

        /* renamed from: f */
        private boolean f7904f;

        /* renamed from: a */
        private final HashMap<String, String> f7899a = new HashMap<>();

        /* renamed from: b */
        private UUID f7900b = C1856i0.f7952d;

        /* renamed from: c */
        private AbstractC1794d0.AbstractC1797c f7901c = C1802f0.f7817a;

        /* renamed from: g */
        private AbstractC4509e0 f7905g = new C4594y();

        /* renamed from: e */
        private int[] f7903e = new int[0];

        /* renamed from: h */
        private long f7906h = 300000;

        /* renamed from: a */
        public C1827r m19672a(AbstractC1808i0 abstractC1808i0) {
            return new C1827r(this.f7900b, this.f7901c, abstractC1808i0, this.f7899a, this.f7902d, this.f7903e, this.f7904f, this.f7905g, this.f7906h);
        }

        /* renamed from: b */
        public C1829b m19671b(boolean z) {
            this.f7902d = z;
            return this;
        }

        /* renamed from: c */
        public C1829b m19670c(boolean z) {
            this.f7904f = z;
            return this;
        }

        /* renamed from: d */
        public C1829b m19669d(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                C2445f.m17564a(z);
            }
            this.f7903e = (int[]) iArr.clone();
            return this;
        }

        /* renamed from: e */
        public C1829b m19668e(UUID uuid, AbstractC1794d0.AbstractC1797c abstractC1797c) {
            this.f7900b = (UUID) C2445f.m17560e(uuid);
            this.f7901c = (AbstractC1794d0.AbstractC1797c) C2445f.m17560e(abstractC1797c);
            return this;
        }
    }

    /* renamed from: c.i.a.a.g2.r$c */
    /* loaded from: classes.dex */
    private class C1830c implements AbstractC1794d0.AbstractC1796b {
        private C1830c() {
            C1827r.this = r1;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0.AbstractC1796b
        /* renamed from: a */
        public void mo19667a(AbstractC1794d0 abstractC1794d0, byte[] bArr, int i, int i2, byte[] bArr2) {
            ((HandlerC1831d) C2445f.m17560e(C1827r.this.f7898y)).obtainMessage(i, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: c.i.a.a.g2.r$d */
    /* loaded from: classes.dex */
    public class HandlerC1831d extends Handler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC1831d(Looper looper) {
            super(looper);
            C1827r.this = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C1820q c1820q : C1827r.this.f7887n) {
                if (c1820q.m19705n(bArr)) {
                    c1820q.m19698u(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: c.i.a.a.g2.r$e */
    /* loaded from: classes.dex */
    public static final class C1832e extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private C1832e(UUID uuid) {
            super(r1.toString());
            String valueOf = String.valueOf(uuid);
            StringBuilder sb = new StringBuilder(valueOf.length() + 29);
            sb.append("Media does not support uuid: ");
            sb.append(valueOf);
        }
    }

    /* renamed from: c.i.a.a.g2.r$f */
    /* loaded from: classes.dex */
    public class C1833f implements C1820q.AbstractC1821a {
        private C1833f() {
            C1827r.this = r1;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1820q.AbstractC1821a
        /* renamed from: a */
        public void mo19666a(C1820q c1820q) {
            if (C1827r.this.f7888o.contains(c1820q)) {
                return;
            }
            C1827r.this.f7888o.add(c1820q);
            if (C1827r.this.f7888o.size() != 1) {
                return;
            }
            c1820q.m19713A();
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1820q.AbstractC1821a
        /* renamed from: b */
        public void mo19665b(Exception exc) {
            for (C1820q c1820q : C1827r.this.f7888o) {
                c1820q.m19696w(exc);
            }
            C1827r.this.f7888o.clear();
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1820q.AbstractC1821a
        /* renamed from: c */
        public void mo19664c() {
            for (C1820q c1820q : C1827r.this.f7888o) {
                c1820q.m19697v();
            }
            C1827r.this.f7888o.clear();
        }
    }

    /* renamed from: c.i.a.a.g2.r$g */
    /* loaded from: classes.dex */
    public class C1834g implements C1820q.AbstractC1822b {
        private C1834g() {
            C1827r.this = r1;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1820q.AbstractC1822b
        /* renamed from: a */
        public void mo19663a(C1820q c1820q, int i) {
            if (C1827r.this.f7886m != -9223372036854775807L) {
                C1827r.this.f7889p.remove(c1820q);
                ((Handler) C2445f.m17560e(C1827r.this.f7895v)).removeCallbacksAndMessages(c1820q);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1820q.AbstractC1822b
        /* renamed from: b */
        public void mo19662b(final C1820q c1820q, int i) {
            if (i == 1 && C1827r.this.f7886m != -9223372036854775807L) {
                C1827r.this.f7889p.add(c1820q);
                ((Handler) C2445f.m17560e(C1827r.this.f7895v)).postAtTime(new Runnable() { // from class: c.i.a.a.g2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        c1820q.mo19643b(null);
                    }
                }, c1820q, SystemClock.uptimeMillis() + C1827r.this.f7886m);
            } else if (i != 0) {
            } else {
                C1827r.this.f7887n.remove(c1820q);
                if (C1827r.this.f7892s == c1820q) {
                    C1827r.this.f7892s = null;
                }
                if (C1827r.this.f7893t == c1820q) {
                    C1827r.this.f7893t = null;
                }
                if (C1827r.this.f7888o.size() > 1 && C1827r.this.f7888o.get(0) == c1820q) {
                    ((C1820q) C1827r.this.f7888o.get(1)).m19713A();
                }
                C1827r.this.f7888o.remove(c1820q);
                if (C1827r.this.f7886m == -9223372036854775807L) {
                    return;
                }
                ((Handler) C2445f.m17560e(C1827r.this.f7895v)).removeCallbacksAndMessages(c1820q);
                C1827r.this.f7889p.remove(c1820q);
            }
        }
    }

    private C1827r(UUID uuid, AbstractC1794d0.AbstractC1797c abstractC1797c, AbstractC1808i0 abstractC1808i0, HashMap<String, String> hashMap, boolean z, int[] iArr, boolean z2, AbstractC4509e0 abstractC4509e0, long j) {
        C2445f.m17560e(uuid);
        C2445f.m17563b(!C1856i0.f7950b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f7876c = uuid;
        this.f7877d = abstractC1797c;
        this.f7878e = abstractC1808i0;
        this.f7879f = hashMap;
        this.f7880g = z;
        this.f7881h = iArr;
        this.f7882i = z2;
        this.f7884k = abstractC4509e0;
        this.f7883j = new C1833f();
        this.f7885l = new C1834g();
        this.f7896w = 0;
        this.f7887n = new ArrayList();
        this.f7888o = new ArrayList();
        this.f7889p = C2732p0.m16209e();
        this.f7886m = j;
    }

    /* renamed from: m */
    private boolean m19680m(C1836t c1836t) {
        if (this.f7897x != null) {
            return true;
        }
        if (m19677p(c1836t, this.f7876c, true).isEmpty()) {
            if (c1836t.f7919d != 1 || !c1836t.m19656F(0).m19649E(C1856i0.f7950b)) {
                return false;
            }
            String valueOf = String.valueOf(this.f7876c);
            StringBuilder sb = new StringBuilder(valueOf.length() + 72);
            sb.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
            sb.append(valueOf);
            C2485u.m17296h("DefaultDrmSessionMgr", sb.toString());
        }
        String str = c1836t.f7918c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? C2476p0.f10472a >= 25 : !"cbc1".equals(str) && !"cens".equals(str);
    }

    /* renamed from: n */
    private C1820q m19679n(List<C1836t.C1838b> list, boolean z, AbstractC1843w.C1844a c1844a) {
        C2445f.m17560e(this.f7891r);
        C1820q c1820q = new C1820q(this.f7876c, this.f7891r, this.f7883j, this.f7885l, list, this.f7896w, this.f7882i | z, z, this.f7897x, this.f7879f, this.f7878e, (Looper) C2445f.m17560e(this.f7894u), this.f7884k);
        c1820q.mo19644a(c1844a);
        if (this.f7886m != -9223372036854775807L) {
            c1820q.mo19644a(null);
        }
        return c1820q;
    }

    /* renamed from: o */
    private C1820q m19678o(List<C1836t.C1838b> list, boolean z, AbstractC1843w.C1844a c1844a) {
        C1820q m19679n = m19679n(list, z, c1844a);
        if (m19679n.getState() == 1) {
            if ((C2476p0.f10472a >= 19 && !(((AbstractC1841v.C1842a) C2445f.m17560e(m19679n.mo19638g())).getCause() instanceof ResourceBusyException)) || this.f7889p.isEmpty()) {
                return m19679n;
            }
            Iterator it = AbstractC2750u.m16142k(this.f7889p).iterator();
            while (it.hasNext()) {
                ((AbstractC1841v) it.next()).mo19643b(null);
            }
            m19679n.mo19643b(c1844a);
            if (this.f7886m != -9223372036854775807L) {
                m19679n.mo19643b(null);
            }
            return m19679n(list, z, c1844a);
        }
        return m19679n;
    }

    /* renamed from: p */
    private static List<C1836t.C1838b> m19677p(C1836t c1836t, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(c1836t.f7919d);
        for (int i = 0; i < c1836t.f7919d; i++) {
            C1836t.C1838b m19656F = c1836t.m19656F(i);
            if ((m19656F.m19649E(uuid) || (C1856i0.f7951c.equals(uuid) && m19656F.m19649E(C1856i0.f7950b))) && (m19656F.f7924e != null || z)) {
                arrayList.add(m19656F);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    private void m19676q(Looper looper) {
        Looper looper2 = this.f7894u;
        if (looper2 != null) {
            C2445f.m17559f(looper2 == looper);
            return;
        }
        this.f7894u = looper;
        this.f7895v = new Handler(looper);
    }

    /* renamed from: r */
    private AbstractC1841v m19675r(int i) {
        AbstractC1794d0 abstractC1794d0 = (AbstractC1794d0) C2445f.m17560e(this.f7891r);
        if ((C1800e0.class.equals(abstractC1794d0.mo19750a()) && C1800e0.f7811a) || C2476p0.m17362u0(this.f7881h, i) == -1 || C1814l0.class.equals(abstractC1794d0.mo19750a())) {
            return null;
        }
        C1820q c1820q = this.f7892s;
        if (c1820q == null) {
            C1820q m19678o = m19678o(AbstractC2734q.m16199p(), true, null);
            this.f7887n.add(m19678o);
            this.f7892s = m19678o;
        } else {
            c1820q.mo19644a(null);
        }
        return this.f7892s;
    }

    /* renamed from: s */
    private void m19674s(Looper looper) {
        if (this.f7898y == null) {
            this.f7898y = new HandlerC1831d(looper);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1847y
    /* renamed from: a */
    public AbstractC1841v mo19615a(Looper looper, AbstractC1843w.C1844a c1844a, C2521v0 c2521v0) {
        List<C1836t.C1838b> list;
        m19676q(looper);
        m19674s(looper);
        C1836t c1836t = c2521v0.f10671o;
        if (c1836t == null) {
            return m19675r(C2488x.m17276l(c2521v0.f10668l));
        }
        C1820q c1820q = null;
        if (this.f7897x == null) {
            list = m19677p((C1836t) C2445f.m17560e(c1836t), this.f7876c, false);
            if (list.isEmpty()) {
                C1832e c1832e = new C1832e(this.f7876c);
                if (c1844a != null) {
                    c1844a.m19632f(c1832e);
                }
                return new C1790b0(new AbstractC1841v.C1842a(c1832e));
            }
        } else {
            list = null;
        }
        if (this.f7880g) {
            Iterator<C1820q> it = this.f7887n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1820q next = it.next();
                if (C2476p0.m17401b(next.f7845a, list)) {
                    c1820q = next;
                    break;
                }
            }
        } else {
            c1820q = this.f7893t;
        }
        if (c1820q == null) {
            c1820q = m19678o(list, false, c1844a);
            if (!this.f7880g) {
                this.f7893t = c1820q;
            }
            this.f7887n.add(c1820q);
        } else {
            c1820q.mo19644a(c1844a);
        }
        return c1820q;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1847y
    /* renamed from: b */
    public Class<? extends AbstractC1792c0> mo19614b(C2521v0 c2521v0) {
        Class<? extends AbstractC1792c0> mo19750a = ((AbstractC1794d0) C2445f.m17560e(this.f7891r)).mo19750a();
        C1836t c1836t = c2521v0.f10671o;
        if (c1836t != null) {
            return m19680m(c1836t) ? mo19750a : C1814l0.class;
        }
        if (C2476p0.m17362u0(this.f7881h, C2488x.m17276l(c2521v0.f10668l)) == -1) {
            return null;
        }
        return mo19750a;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1847y
    /* renamed from: e */
    public final void mo19613e() {
        int i = this.f7890q;
        this.f7890q = i + 1;
        if (i != 0) {
            return;
        }
        C2445f.m17559f(this.f7891r == null);
        AbstractC1794d0 mo19720a = this.f7877d.mo19720a(this.f7876c);
        this.f7891r = mo19720a;
        mo19720a.mo19743h(new C1830c());
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1847y
    public final void release() {
        int i = this.f7890q - 1;
        this.f7890q = i;
        if (i != 0) {
            return;
        }
        if (this.f7886m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f7887n);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((C1820q) arrayList.get(i2)).mo19643b(null);
            }
        }
        ((AbstractC1794d0) C2445f.m17560e(this.f7891r)).release();
        this.f7891r = null;
    }

    /* renamed from: t */
    public void m19673t(int i, byte[] bArr) {
        C2445f.m17559f(this.f7887n.isEmpty());
        if (i == 1 || i == 3) {
            C2445f.m17560e(bArr);
        }
        this.f7896w = i;
        this.f7897x = bArr;
    }
}
