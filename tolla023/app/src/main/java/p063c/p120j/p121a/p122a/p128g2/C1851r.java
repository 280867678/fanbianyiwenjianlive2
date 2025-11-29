package p063c.p120j.p121a.p122a.p128g2;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.C4667y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1865v;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p128g2.C1844q;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import p063c.p120j.p184b.p186b.AbstractC2774u;
import p063c.p120j.p184b.p186b.C2756p0;

/* renamed from: c.j.a.a.g2.r */
/* loaded from: classes.dex */
public class C1851r implements AbstractC1871y {

    /* renamed from: c */
    private final UUID f7904c;

    /* renamed from: d */
    private final AbstractC1818d0.AbstractC1821c f7905d;

    /* renamed from: e */
    private final AbstractC1832i0 f7906e;

    /* renamed from: f */
    private final HashMap<String, String> f7907f;

    /* renamed from: g */
    private final boolean f7908g;

    /* renamed from: h */
    private final int[] f7909h;

    /* renamed from: i */
    private final boolean f7910i;

    /* renamed from: j */
    private final C1857f f7911j;

    /* renamed from: k */
    private final AbstractC4582e0 f7912k;

    /* renamed from: l */
    private final C1858g f7913l;

    /* renamed from: m */
    private final long f7914m;

    /* renamed from: n */
    private final List<C1844q> f7915n;

    /* renamed from: o */
    private final List<C1844q> f7916o;

    /* renamed from: p */
    private final Set<C1844q> f7917p;

    /* renamed from: q */
    private int f7918q;

    /* renamed from: r */
    private AbstractC1818d0 f7919r;

    /* renamed from: s */
    private C1844q f7920s;

    /* renamed from: t */
    private C1844q f7921t;

    /* renamed from: u */
    private Looper f7922u;

    /* renamed from: v */
    private Handler f7923v;

    /* renamed from: w */
    private int f7924w;

    /* renamed from: x */
    private byte[] f7925x;

    /* renamed from: y */
    volatile HandlerC1855d f7926y;

    /* renamed from: c.j.a.a.g2.r$b */
    /* loaded from: classes.dex */
    public static final class C1853b {

        /* renamed from: d */
        private boolean f7930d;

        /* renamed from: f */
        private boolean f7932f;

        /* renamed from: a */
        private final HashMap<String, String> f7927a = new HashMap<>();

        /* renamed from: b */
        private UUID f7928b = C1880i0.f7980d;

        /* renamed from: c */
        private AbstractC1818d0.AbstractC1821c f7929c = C1826f0.f7845a;

        /* renamed from: g */
        private AbstractC4582e0 f7933g = new C4667y();

        /* renamed from: e */
        private int[] f7931e = new int[0];

        /* renamed from: h */
        private long f7934h = 300000;

        /* renamed from: a */
        public C1851r m20679a(AbstractC1832i0 abstractC1832i0) {
            return new C1851r(this.f7928b, this.f7929c, abstractC1832i0, this.f7927a, this.f7930d, this.f7931e, this.f7932f, this.f7933g, this.f7934h);
        }

        /* renamed from: b */
        public C1853b m20678b(boolean z) {
            this.f7930d = z;
            return this;
        }

        /* renamed from: c */
        public C1853b m20677c(boolean z) {
            this.f7932f = z;
            return this;
        }

        /* renamed from: d */
        public C1853b m20676d(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                C2469f.m18571a(z);
            }
            this.f7931e = (int[]) iArr.clone();
            return this;
        }

        /* renamed from: e */
        public C1853b m20675e(UUID uuid, AbstractC1818d0.AbstractC1821c abstractC1821c) {
            this.f7928b = (UUID) C2469f.m18567e(uuid);
            this.f7929c = (AbstractC1818d0.AbstractC1821c) C2469f.m18567e(abstractC1821c);
            return this;
        }
    }

    /* renamed from: c.j.a.a.g2.r$c */
    /* loaded from: classes.dex */
    private class C1854c implements AbstractC1818d0.AbstractC1820b {
        private C1854c() {
            C1851r.this = r1;
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0.AbstractC1820b
        /* renamed from: a */
        public void mo20674a(AbstractC1818d0 abstractC1818d0, byte[] bArr, int i, int i2, byte[] bArr2) {
            ((HandlerC1855d) C2469f.m18567e(C1851r.this.f7926y)).obtainMessage(i, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: c.j.a.a.g2.r$d */
    /* loaded from: classes.dex */
    public class HandlerC1855d extends Handler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC1855d(Looper looper) {
            super(looper);
            C1851r.this = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C1844q c1844q : C1851r.this.f7915n) {
                if (c1844q.m20712n(bArr)) {
                    c1844q.m20705u(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: c.j.a.a.g2.r$e */
    /* loaded from: classes.dex */
    public static final class C1856e extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private C1856e(UUID uuid) {
            super(r1.toString());
            String valueOf = String.valueOf(uuid);
            StringBuilder sb = new StringBuilder(valueOf.length() + 29);
            sb.append("Media does not support uuid: ");
            sb.append(valueOf);
        }
    }

    /* renamed from: c.j.a.a.g2.r$f */
    /* loaded from: classes.dex */
    public class C1857f implements C1844q.AbstractC1845a {
        private C1857f() {
            C1851r.this = r1;
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.C1844q.AbstractC1845a
        /* renamed from: a */
        public void mo20673a(C1844q c1844q) {
            if (C1851r.this.f7916o.contains(c1844q)) {
                return;
            }
            C1851r.this.f7916o.add(c1844q);
            if (C1851r.this.f7916o.size() != 1) {
                return;
            }
            c1844q.m20720A();
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.C1844q.AbstractC1845a
        /* renamed from: b */
        public void mo20672b(Exception exc) {
            for (C1844q c1844q : C1851r.this.f7916o) {
                c1844q.m20703w(exc);
            }
            C1851r.this.f7916o.clear();
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.C1844q.AbstractC1845a
        /* renamed from: c */
        public void mo20671c() {
            for (C1844q c1844q : C1851r.this.f7916o) {
                c1844q.m20704v();
            }
            C1851r.this.f7916o.clear();
        }
    }

    /* renamed from: c.j.a.a.g2.r$g */
    /* loaded from: classes.dex */
    public class C1858g implements C1844q.AbstractC1846b {
        private C1858g() {
            C1851r.this = r1;
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.C1844q.AbstractC1846b
        /* renamed from: a */
        public void mo20670a(C1844q c1844q, int i) {
            if (C1851r.this.f7914m != -9223372036854775807L) {
                C1851r.this.f7917p.remove(c1844q);
                ((Handler) C2469f.m18567e(C1851r.this.f7923v)).removeCallbacksAndMessages(c1844q);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.C1844q.AbstractC1846b
        /* renamed from: b */
        public void mo20669b(final C1844q c1844q, int i) {
            if (i == 1 && C1851r.this.f7914m != -9223372036854775807L) {
                C1851r.this.f7917p.add(c1844q);
                ((Handler) C2469f.m18567e(C1851r.this.f7923v)).postAtTime(new Runnable() { // from class: c.j.a.a.g2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        c1844q.mo20650b(null);
                    }
                }, c1844q, SystemClock.uptimeMillis() + C1851r.this.f7914m);
            } else if (i != 0) {
            } else {
                C1851r.this.f7915n.remove(c1844q);
                if (C1851r.this.f7920s == c1844q) {
                    C1851r.this.f7920s = null;
                }
                if (C1851r.this.f7921t == c1844q) {
                    C1851r.this.f7921t = null;
                }
                if (C1851r.this.f7916o.size() > 1 && C1851r.this.f7916o.get(0) == c1844q) {
                    ((C1844q) C1851r.this.f7916o.get(1)).m20720A();
                }
                C1851r.this.f7916o.remove(c1844q);
                if (C1851r.this.f7914m == -9223372036854775807L) {
                    return;
                }
                ((Handler) C2469f.m18567e(C1851r.this.f7923v)).removeCallbacksAndMessages(c1844q);
                C1851r.this.f7917p.remove(c1844q);
            }
        }
    }

    private C1851r(UUID uuid, AbstractC1818d0.AbstractC1821c abstractC1821c, AbstractC1832i0 abstractC1832i0, HashMap<String, String> hashMap, boolean z, int[] iArr, boolean z2, AbstractC4582e0 abstractC4582e0, long j) {
        C2469f.m18567e(uuid);
        C2469f.m18570b(!C1880i0.f7978b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f7904c = uuid;
        this.f7905d = abstractC1821c;
        this.f7906e = abstractC1832i0;
        this.f7907f = hashMap;
        this.f7908g = z;
        this.f7909h = iArr;
        this.f7910i = z2;
        this.f7912k = abstractC4582e0;
        this.f7911j = new C1857f();
        this.f7913l = new C1858g();
        this.f7924w = 0;
        this.f7915n = new ArrayList();
        this.f7916o = new ArrayList();
        this.f7917p = C2756p0.m17216e();
        this.f7914m = j;
    }

    /* renamed from: m */
    private boolean m20687m(C1860t c1860t) {
        if (this.f7925x != null) {
            return true;
        }
        if (m20684p(c1860t, this.f7904c, true).isEmpty()) {
            if (c1860t.f7947d != 1 || !c1860t.m20663F(0).m20656E(C1880i0.f7978b)) {
                return false;
            }
            String valueOf = String.valueOf(this.f7904c);
            StringBuilder sb = new StringBuilder(valueOf.length() + 72);
            sb.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
            sb.append(valueOf);
            C2509u.m18303h("DefaultDrmSessionMgr", sb.toString());
        }
        String str = c1860t.f7946c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? C2500p0.f10500a >= 25 : !"cbc1".equals(str) && !"cens".equals(str);
    }

    /* renamed from: n */
    private C1844q m20686n(List<C1860t.C1862b> list, boolean z, AbstractC1867w.C1868a c1868a) {
        C2469f.m18567e(this.f7919r);
        C1844q c1844q = new C1844q(this.f7904c, this.f7919r, this.f7911j, this.f7913l, list, this.f7924w, this.f7910i | z, z, this.f7925x, this.f7907f, this.f7906e, (Looper) C2469f.m18567e(this.f7922u), this.f7912k);
        c1844q.mo20651a(c1868a);
        if (this.f7914m != -9223372036854775807L) {
            c1844q.mo20651a(null);
        }
        return c1844q;
    }

    /* renamed from: o */
    private C1844q m20685o(List<C1860t.C1862b> list, boolean z, AbstractC1867w.C1868a c1868a) {
        C1844q m20686n = m20686n(list, z, c1868a);
        if (m20686n.getState() == 1) {
            if ((C2500p0.f10500a >= 19 && !(((AbstractC1865v.C1866a) C2469f.m18567e(m20686n.mo20645g())).getCause() instanceof ResourceBusyException)) || this.f7917p.isEmpty()) {
                return m20686n;
            }
            Iterator it = AbstractC2774u.m17149k(this.f7917p).iterator();
            while (it.hasNext()) {
                ((AbstractC1865v) it.next()).mo20650b(null);
            }
            m20686n.mo20650b(c1868a);
            if (this.f7914m != -9223372036854775807L) {
                m20686n.mo20650b(null);
            }
            return m20686n(list, z, c1868a);
        }
        return m20686n;
    }

    /* renamed from: p */
    private static List<C1860t.C1862b> m20684p(C1860t c1860t, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(c1860t.f7947d);
        for (int i = 0; i < c1860t.f7947d; i++) {
            C1860t.C1862b m20663F = c1860t.m20663F(i);
            if ((m20663F.m20656E(uuid) || (C1880i0.f7979c.equals(uuid) && m20663F.m20656E(C1880i0.f7978b))) && (m20663F.f7952e != null || z)) {
                arrayList.add(m20663F);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    private void m20683q(Looper looper) {
        Looper looper2 = this.f7922u;
        if (looper2 != null) {
            C2469f.m18566f(looper2 == looper);
            return;
        }
        this.f7922u = looper;
        this.f7923v = new Handler(looper);
    }

    /* renamed from: r */
    private AbstractC1865v m20682r(int i) {
        AbstractC1818d0 abstractC1818d0 = (AbstractC1818d0) C2469f.m18567e(this.f7919r);
        if ((C1824e0.class.equals(abstractC1818d0.mo20757a()) && C1824e0.f7839a) || C2500p0.m18369u0(this.f7909h, i) == -1 || C1838l0.class.equals(abstractC1818d0.mo20757a())) {
            return null;
        }
        C1844q c1844q = this.f7920s;
        if (c1844q == null) {
            C1844q m20685o = m20685o(AbstractC2758q.m17206p(), true, null);
            this.f7915n.add(m20685o);
            this.f7920s = m20685o;
        } else {
            c1844q.mo20651a(null);
        }
        return this.f7920s;
    }

    /* renamed from: s */
    private void m20681s(Looper looper) {
        if (this.f7926y == null) {
            this.f7926y = new HandlerC1855d(looper);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1871y
    /* renamed from: a */
    public AbstractC1865v mo20622a(Looper looper, AbstractC1867w.C1868a c1868a, C2545v0 c2545v0) {
        List<C1860t.C1862b> list;
        m20683q(looper);
        m20681s(looper);
        C1860t c1860t = c2545v0.f10699o;
        if (c1860t == null) {
            return m20682r(C2512x.m18283l(c2545v0.f10696l));
        }
        C1844q c1844q = null;
        if (this.f7925x == null) {
            list = m20684p((C1860t) C2469f.m18567e(c1860t), this.f7904c, false);
            if (list.isEmpty()) {
                C1856e c1856e = new C1856e(this.f7904c);
                if (c1868a != null) {
                    c1868a.m20639f(c1856e);
                }
                return new C1814b0(new AbstractC1865v.C1866a(c1856e));
            }
        } else {
            list = null;
        }
        if (this.f7908g) {
            Iterator<C1844q> it = this.f7915n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1844q next = it.next();
                if (C2500p0.m18408b(next.f7873a, list)) {
                    c1844q = next;
                    break;
                }
            }
        } else {
            c1844q = this.f7921t;
        }
        if (c1844q == null) {
            c1844q = m20685o(list, false, c1868a);
            if (!this.f7908g) {
                this.f7921t = c1844q;
            }
            this.f7915n.add(c1844q);
        } else {
            c1844q.mo20651a(c1868a);
        }
        return c1844q;
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1871y
    /* renamed from: b */
    public Class<? extends AbstractC1816c0> mo20621b(C2545v0 c2545v0) {
        Class<? extends AbstractC1816c0> mo20757a = ((AbstractC1818d0) C2469f.m18567e(this.f7919r)).mo20757a();
        C1860t c1860t = c2545v0.f10699o;
        if (c1860t != null) {
            return m20687m(c1860t) ? mo20757a : C1838l0.class;
        }
        if (C2500p0.m18369u0(this.f7909h, C2512x.m18283l(c2545v0.f10696l)) == -1) {
            return null;
        }
        return mo20757a;
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1871y
    /* renamed from: e */
    public final void mo20620e() {
        int i = this.f7918q;
        this.f7918q = i + 1;
        if (i != 0) {
            return;
        }
        C2469f.m18566f(this.f7919r == null);
        AbstractC1818d0 mo20727a = this.f7905d.mo20727a(this.f7904c);
        this.f7919r = mo20727a;
        mo20727a.mo20750h(new C1854c());
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1871y
    public final void release() {
        int i = this.f7918q - 1;
        this.f7918q = i;
        if (i != 0) {
            return;
        }
        if (this.f7914m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f7915n);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((C1844q) arrayList.get(i2)).mo20650b(null);
            }
        }
        ((AbstractC1818d0) C2469f.m18567e(this.f7919r)).release();
        this.f7919r = null;
    }

    /* renamed from: t */
    public void m20680t(int i, byte[] bArr) {
        C2469f.m18566f(this.f7915n.isEmpty());
        if (i == 1 || i == 3) {
            C2469f.m18567e(bArr);
        }
        this.f7924w = i;
        this.f7925x = bArr;
    }
}
