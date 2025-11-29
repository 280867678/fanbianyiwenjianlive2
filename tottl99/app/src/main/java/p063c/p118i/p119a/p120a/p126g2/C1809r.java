package p063c.p118i.p119a.p120a.p126g2;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.C4572y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1823v;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p126g2.C1802q;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p063c.p118i.p182b.p184b.AbstractC2716q;
import p063c.p118i.p182b.p184b.AbstractC2732u;
import p063c.p118i.p182b.p184b.C2714p0;

/* renamed from: c.i.a.a.g2.r */
/* loaded from: classes.dex */
public class C1809r implements AbstractC1829y {

    /* renamed from: c */
    private final UUID f7870c;

    /* renamed from: d */
    private final AbstractC1776d0.AbstractC1779c f7871d;

    /* renamed from: e */
    private final AbstractC1790i0 f7872e;

    /* renamed from: f */
    private final HashMap<String, String> f7873f;

    /* renamed from: g */
    private final boolean f7874g;

    /* renamed from: h */
    private final int[] f7875h;

    /* renamed from: i */
    private final boolean f7876i;

    /* renamed from: j */
    private final C1815f f7877j;

    /* renamed from: k */
    private final AbstractC4487e0 f7878k;

    /* renamed from: l */
    private final C1816g f7879l;

    /* renamed from: m */
    private final long f7880m;

    /* renamed from: n */
    private final List<C1802q> f7881n;

    /* renamed from: o */
    private final List<C1802q> f7882o;

    /* renamed from: p */
    private final Set<C1802q> f7883p;

    /* renamed from: q */
    private int f7884q;

    /* renamed from: r */
    private AbstractC1776d0 f7885r;

    /* renamed from: s */
    private C1802q f7886s;

    /* renamed from: t */
    private C1802q f7887t;

    /* renamed from: u */
    private Looper f7888u;

    /* renamed from: v */
    private Handler f7889v;

    /* renamed from: w */
    private int f7890w;

    /* renamed from: x */
    private byte[] f7891x;

    /* renamed from: y */
    volatile HandlerC1813d f7892y;

    /* renamed from: c.i.a.a.g2.r$b */
    /* loaded from: classes.dex */
    public static final class C1811b {

        /* renamed from: d */
        private boolean f7896d;

        /* renamed from: f */
        private boolean f7898f;

        /* renamed from: a */
        private final HashMap<String, String> f7893a = new HashMap<>();

        /* renamed from: b */
        private UUID f7894b = C1838i0.f7946d;

        /* renamed from: c */
        private AbstractC1776d0.AbstractC1779c f7895c = C1784f0.f7811a;

        /* renamed from: g */
        private AbstractC4487e0 f7899g = new C4572y();

        /* renamed from: e */
        private int[] f7897e = new int[0];

        /* renamed from: h */
        private long f7900h = 300000;

        /* renamed from: a */
        public C1809r mo7513a(AbstractC1790i0 abstractC1790i0) {
            return new C1809r(this.f7894b, this.f7895c, abstractC1790i0, this.f7893a, this.f7896d, this.f7897e, this.f7898f, this.f7899g, this.f7900h);
        }

        /* renamed from: b */
        public C1811b mo7514b(boolean z) {
            this.f7896d = z;
            return this;
        }

        /* renamed from: c */
        public C1811b mo7515c(boolean z) {
            this.f7898f = z;
            return this;
        }

        /* renamed from: d */
        public C1811b mo7516d(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                C2427f.m11762a(z);
            }
            this.f7897e = (int[]) iArr.clone();
            return this;
        }

        /* renamed from: e */
        public C1811b mo7517e(UUID uuid, AbstractC1776d0.AbstractC1779c abstractC1779c) {
            this.f7894b = (UUID) C2427f.m11766e(uuid);
            this.f7895c = (AbstractC1776d0.AbstractC1779c) C2427f.m11766e(abstractC1779c);
            return this;
        }
    }

    /* renamed from: c.i.a.a.g2.r$c */
    /* loaded from: classes.dex */
    private class C1812c implements AbstractC1776d0.AbstractC1778b {
        private C1812c() {
            C1809r.this = r1;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0.AbstractC1778b
        /* renamed from: a */
        public void mo7477a(AbstractC1776d0 abstractC1776d0, byte[] bArr, int i, int i2, byte[] bArr2) {
            ((HandlerC1813d) C2427f.m11766e(C1809r.this.f7892y)).obtainMessage(i, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: c.i.a.a.g2.r$d */
    /* loaded from: classes.dex */
    public class HandlerC1813d extends Handler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC1813d(Looper looper) {
            super(looper);
            C1809r.this = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C1802q c1802q : C1809r.this.f7881n) {
                if (c1802q.mo7495n(bArr)) {
                    c1802q.mo7496u(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: c.i.a.a.g2.r$e */
    /* loaded from: classes.dex */
    public static final class C1814e extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private C1814e(UUID uuid) {
            super(r1.toString());
            String valueOf = String.valueOf(uuid);
            StringBuilder sb = new StringBuilder(valueOf.length() + 29);
            sb.append("Media does not support uuid: ");
            sb.append(valueOf);
        }
    }

    /* renamed from: c.i.a.a.g2.r$f */
    /* loaded from: classes.dex */
    public class C1815f implements C1802q.AbstractC1803a {
        private C1815f() {
            C1809r.this = r1;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1802q.AbstractC1803a
        /* renamed from: a */
        public void mo7499a(C1802q c1802q) {
            if (C1809r.this.f7882o.contains(c1802q)) {
                return;
            }
            C1809r.this.f7882o.add(c1802q);
            if (C1809r.this.f7882o.size() != 1) {
                return;
            }
            c1802q.mo7494A();
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1802q.AbstractC1803a
        /* renamed from: b */
        public void mo7500b(Exception exc) {
            for (C1802q c1802q : C1809r.this.f7882o) {
                c1802q.mo7498w(exc);
            }
            C1809r.this.f7882o.clear();
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1802q.AbstractC1803a
        /* renamed from: c */
        public void mo7501c() {
            for (C1802q c1802q : C1809r.this.f7882o) {
                c1802q.mo7497v();
            }
            C1809r.this.f7882o.clear();
        }
    }

    /* renamed from: c.i.a.a.g2.r$g */
    /* loaded from: classes.dex */
    public class C1816g implements C1802q.AbstractC1804b {
        private C1816g() {
            C1809r.this = r1;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1802q.AbstractC1804b
        /* renamed from: a */
        public void mo7502a(C1802q c1802q, int i) {
            if (C1809r.this.f7880m != -9223372036854775807L) {
                C1809r.this.f7883p.remove(c1802q);
                ((Handler) C2427f.m11766e(C1809r.this.f7889v)).removeCallbacksAndMessages(c1802q);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.C1802q.AbstractC1804b
        /* renamed from: b */
        public void mo7503b(final C1802q c1802q, int i) {
            if (i == 1 && C1809r.this.f7880m != -9223372036854775807L) {
                C1809r.this.f7883p.add(c1802q);
                ((Handler) C2427f.m11766e(C1809r.this.f7889v)).postAtTime(new Runnable() { // from class: c.i.a.a.g2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        c1802q.mo7467b(null);
                    }
                }, c1802q, SystemClock.uptimeMillis() + C1809r.this.f7880m);
            } else if (i != 0) {
            } else {
                C1809r.this.f7881n.remove(c1802q);
                if (C1809r.this.f7886s == c1802q) {
                    C1809r.this.f7886s = null;
                }
                if (C1809r.this.f7887t == c1802q) {
                    C1809r.this.f7887t = null;
                }
                if (C1809r.this.f7882o.size() > 1 && C1809r.this.f7882o.get(0) == c1802q) {
                    ((C1802q) C1809r.this.f7882o.get(1)).mo7494A();
                }
                C1809r.this.f7882o.remove(c1802q);
                if (C1809r.this.f7880m == -9223372036854775807L) {
                    return;
                }
                ((Handler) C2427f.m11766e(C1809r.this.f7889v)).removeCallbacksAndMessages(c1802q);
                C1809r.this.f7883p.remove(c1802q);
            }
        }
    }

    private C1809r(UUID uuid, AbstractC1776d0.AbstractC1779c abstractC1779c, AbstractC1790i0 abstractC1790i0, HashMap<String, String> hashMap, boolean z, int[] iArr, boolean z2, AbstractC4487e0 abstractC4487e0, long j) {
        C2427f.m11766e(uuid);
        C2427f.m11763b(!C1838i0.f7944b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f7870c = uuid;
        this.f7871d = abstractC1779c;
        this.f7872e = abstractC1790i0;
        this.f7873f = hashMap;
        this.f7874g = z;
        this.f7875h = iArr;
        this.f7876i = z2;
        this.f7878k = abstractC4487e0;
        this.f7877j = new C1815f();
        this.f7879l = new C1816g();
        this.f7890w = 0;
        this.f7881n = new ArrayList();
        this.f7882o = new ArrayList();
        this.f7883p = C2714p0.m13320e();
        this.f7880m = j;
    }

    /* renamed from: m */
    private boolean m8696m(C1818t c1818t) {
        if (this.f7891x != null) {
            return true;
        }
        if (m8699p(c1818t, this.f7870c, true).isEmpty()) {
            if (c1818t.f7913d != 1 || !c1818t.mo7521F(0).mo7535E(C1838i0.f7944b)) {
                return false;
            }
            String valueOf = String.valueOf(this.f7870c);
            StringBuilder sb = new StringBuilder(valueOf.length() + 72);
            sb.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
            sb.append(valueOf);
            C2467u.m12054h("DefaultDrmSessionMgr", sb.toString());
        }
        String str = c1818t.f7912c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? C2458p0.f10466a >= 25 : !"cbc1".equals(str) && !"cens".equals(str);
    }

    /* renamed from: n */
    private C1802q m8697n(List<C1818t.C1820b> list, boolean z, AbstractC1825w.C1826a c1826a) {
        C2427f.m11766e(this.f7885r);
        C1802q c1802q = new C1802q(this.f7870c, this.f7885r, this.f7877j, this.f7879l, list, this.f7890w, this.f7876i | z, z, this.f7891x, this.f7873f, this.f7872e, (Looper) C2427f.m11766e(this.f7888u), this.f7878k);
        c1802q.mo7466a(c1826a);
        if (this.f7880m != -9223372036854775807L) {
            c1802q.mo7466a(null);
        }
        return c1802q;
    }

    /* renamed from: o */
    private C1802q m8698o(List<C1818t.C1820b> list, boolean z, AbstractC1825w.C1826a c1826a) {
        C1802q m8697n = m8697n(list, z, c1826a);
        if (m8697n.getState() == 1) {
            if ((C2458p0.f10466a >= 19 && !(((AbstractC1823v.C1824a) C2427f.m11766e(m8697n.mo7472g())).getCause() instanceof ResourceBusyException)) || this.f7883p.isEmpty()) {
                return m8697n;
            }
            Iterator it = AbstractC2732u.m13397k(this.f7883p).iterator();
            while (it.hasNext()) {
                ((AbstractC1823v) it.next()).mo7467b(null);
            }
            m8697n.mo7467b(c1826a);
            if (this.f7880m != -9223372036854775807L) {
                m8697n.mo7467b(null);
            }
            return m8697n(list, z, c1826a);
        }
        return m8697n;
    }

    /* renamed from: p */
    private static List<C1818t.C1820b> m8699p(C1818t c1818t, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(c1818t.f7913d);
        for (int i = 0; i < c1818t.f7913d; i++) {
            C1818t.C1820b mo7521F = c1818t.mo7521F(i);
            if ((mo7521F.mo7535E(uuid) || (C1838i0.f7945c.equals(uuid) && mo7521F.mo7535E(C1838i0.f7944b))) && (mo7521F.f7918e != null || z)) {
                arrayList.add(mo7521F);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    private void m8700q(Looper looper) {
        Looper looper2 = this.f7888u;
        if (looper2 != null) {
            C2427f.m11767f(looper2 == looper);
            return;
        }
        this.f7888u = looper;
        this.f7889v = new Handler(looper);
    }

    /* renamed from: r */
    private AbstractC1823v m8701r(int i) {
        AbstractC1776d0 abstractC1776d0 = (AbstractC1776d0) C2427f.m11766e(this.f7885r);
        if ((C1782e0.class.equals(abstractC1776d0.mo7454a()) && C1782e0.f7805a) || C2458p0.m11987u0(this.f7875h, i) == -1 || C1796l0.class.equals(abstractC1776d0.mo7454a())) {
            return null;
        }
        C1802q c1802q = this.f7886s;
        if (c1802q == null) {
            C1802q m8698o = m8698o(AbstractC2716q.m13328p(), true, null);
            this.f7881n.add(m8698o);
            this.f7886s = m8698o;
        } else {
            c1802q.mo7466a(null);
        }
        return this.f7886s;
    }

    /* renamed from: s */
    private void m8702s(Looper looper) {
        if (this.f7892y == null) {
            this.f7892y = new HandlerC1813d(looper);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1829y
    /* renamed from: a */
    public AbstractC1823v mo7508a(Looper looper, AbstractC1825w.C1826a c1826a, C2503v0 c2503v0) {
        List<C1818t.C1820b> list;
        m8700q(looper);
        m8702s(looper);
        C1818t c1818t = c2503v0.f10665o;
        if (c1818t == null) {
            return m8701r(C2470x.m12074l(c2503v0.f10662l));
        }
        C1802q c1802q = null;
        if (this.f7891x == null) {
            list = m8699p((C1818t) C2427f.m11766e(c1818t), this.f7870c, false);
            if (list.isEmpty()) {
                C1814e c1814e = new C1814e(this.f7870c);
                if (c1826a != null) {
                    c1826a.mo7550f(c1814e);
                }
                return new C1772b0(new AbstractC1823v.C1824a(c1814e));
            }
        } else {
            list = null;
        }
        if (this.f7874g) {
            Iterator<C1802q> it = this.f7881n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1802q next = it.next();
                if (C2458p0.m11948b(next.f7839a, list)) {
                    c1802q = next;
                    break;
                }
            }
        } else {
            c1802q = this.f7887t;
        }
        if (c1802q == null) {
            c1802q = m8698o(list, false, c1826a);
            if (!this.f7874g) {
                this.f7887t = c1802q;
            }
            this.f7881n.add(c1802q);
        } else {
            c1802q.mo7466a(c1826a);
        }
        return c1802q;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1829y
    /* renamed from: b */
    public Class<? extends AbstractC1774c0> mo7509b(C2503v0 c2503v0) {
        Class<? extends AbstractC1774c0> mo7454a = ((AbstractC1776d0) C2427f.m11766e(this.f7885r)).mo7454a();
        C1818t c1818t = c2503v0.f10665o;
        if (c1818t != null) {
            return m8696m(c1818t) ? mo7454a : C1796l0.class;
        }
        if (C2458p0.m11987u0(this.f7875h, C2470x.m12074l(c2503v0.f10662l)) == -1) {
            return null;
        }
        return mo7454a;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1829y
    /* renamed from: e */
    public final void mo7510e() {
        int i = this.f7884q;
        this.f7884q = i + 1;
        if (i != 0) {
            return;
        }
        C2427f.m11767f(this.f7885r == null);
        AbstractC1776d0 mo7478a = this.f7871d.mo7478a(this.f7870c);
        this.f7885r = mo7478a;
        mo7478a.mo7461h(new C1812c());
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1829y
    public final void release() {
        int i = this.f7884q - 1;
        this.f7884q = i;
        if (i != 0) {
            return;
        }
        if (this.f7880m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f7881n);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((C1802q) arrayList.get(i2)).mo7467b(null);
            }
        }
        ((AbstractC1776d0) C2427f.m11766e(this.f7885r)).release();
        this.f7885r = null;
    }

    /* renamed from: t */
    public void mo7512t(int i, byte[] bArr) {
        C2427f.m11767f(this.f7881n.isEmpty());
        if (i == 1 || i == 3) {
            C2427f.m11766e(bArr);
        }
        this.f7890w = i;
        this.f7891x = bArr;
    }
}
