package p063c.p118i.p119a.p120a.p126g2;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1841v;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2464l;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2466m;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.g2.q */
/* loaded from: classes.dex */
public class C1820q implements AbstractC1841v {

    /* renamed from: a */
    public final List<C1836t.C1838b> f7845a;

    /* renamed from: b */
    private final AbstractC1794d0 f7846b;

    /* renamed from: c */
    private final AbstractC1821a f7847c;

    /* renamed from: d */
    private final AbstractC1822b f7848d;

    /* renamed from: e */
    private final int f7849e;

    /* renamed from: f */
    private final boolean f7850f;

    /* renamed from: g */
    private final boolean f7851g;

    /* renamed from: h */
    private final HashMap<String, String> f7852h;

    /* renamed from: i */
    private final C2466m<AbstractC1843w.C1844a> f7853i;

    /* renamed from: j */
    private final AbstractC4509e0 f7854j;

    /* renamed from: k */
    final AbstractC1808i0 f7855k;

    /* renamed from: l */
    final UUID f7856l;

    /* renamed from: m */
    final HandlerC1825e f7857m;

    /* renamed from: n */
    private int f7858n;

    /* renamed from: o */
    private int f7859o;

    /* renamed from: p */
    private HandlerThread f7860p;

    /* renamed from: q */
    private HandlerC1823c f7861q;

    /* renamed from: r */
    private AbstractC1792c0 f7862r;

    /* renamed from: s */
    private AbstractC1841v.C1842a f7863s;

    /* renamed from: t */
    private byte[] f7864t;

    /* renamed from: u */
    private byte[] f7865u;

    /* renamed from: v */
    private AbstractC1794d0.C1795a f7866v;

    /* renamed from: w */
    private AbstractC1794d0.C1798d f7867w;

    /* renamed from: c.i.a.a.g2.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC1821a {
        /* renamed from: a */
        void mo19666a(C1820q c1820q);

        /* renamed from: b */
        void mo19665b(Exception exc);

        /* renamed from: c */
        void mo19664c();
    }

    /* renamed from: c.i.a.a.g2.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC1822b {
        /* renamed from: a */
        void mo19663a(C1820q c1820q, int i);

        /* renamed from: b */
        void mo19662b(C1820q c1820q, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: c.i.a.a.g2.q$c */
    /* loaded from: classes.dex */
    public class HandlerC1823c extends Handler {

        /* renamed from: a */
        private boolean f7868a;

        public HandlerC1823c(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        private boolean m19692a(Message message, C1810j0 c1810j0) {
            C1824d c1824d = (C1824d) message.obj;
            if (!c1824d.f7871b) {
                return false;
            }
            int i = c1824d.f7874e + 1;
            c1824d.f7874e = i;
            if (i > C1820q.this.f7854j.mo10948d(3)) {
                return false;
            }
            long mo10951a = C1820q.this.f7854j.mo10951a(new AbstractC4509e0.C4510a(new C2297w(c1824d.f7870a, c1810j0.f7834a, c1810j0.f7835b, c1810j0.f7836c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - c1824d.f7872c, c1810j0.f7837d), new C2207a0(3), c1810j0.getCause() instanceof IOException ? (IOException) c1810j0.getCause() : new C1826f(c1810j0.getCause()), c1824d.f7874e));
            if (mo10951a == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                if (this.f7868a) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), mo10951a);
                return true;
            }
        }

        /* renamed from: b */
        void m19691b(int i, Object obj, boolean z) {
            obtainMessage(i, new C1824d(C2297w.m18195a(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* renamed from: c */
        public synchronized void m19690c() {
            removeCallbacksAndMessages(null);
            this.f7868a = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.lang.Exception] */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr;
            C1824d c1824d = (C1824d) message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    C1820q c1820q = C1820q.this;
                    bArr = c1820q.f7855k.mo19721b(c1820q.f7856l, (AbstractC1794d0.C1798d) c1824d.f7873d);
                } else if (i != 1) {
                    throw new RuntimeException();
                } else {
                    C1820q c1820q2 = C1820q.this;
                    bArr = c1820q2.f7855k.mo19722a(c1820q2.f7856l, (AbstractC1794d0.C1795a) c1824d.f7873d);
                }
            } catch (C1810j0 e) {
                boolean m19692a = m19692a(message, e);
                bArr = e;
                if (m19692a) {
                    return;
                }
            } catch (Exception e2) {
                C2485u.m17295i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                bArr = e2;
            }
            C1820q.this.f7854j.mo10950b(c1824d.f7870a);
            synchronized (this) {
                if (!this.f7868a) {
                    C1820q.this.f7857m.obtainMessage(message.what, Pair.create(c1824d.f7873d, bArr)).sendToTarget();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.g2.q$d */
    /* loaded from: classes.dex */
    public static final class C1824d {

        /* renamed from: a */
        public final long f7870a;

        /* renamed from: b */
        public final boolean f7871b;

        /* renamed from: c */
        public final long f7872c;

        /* renamed from: d */
        public final Object f7873d;

        /* renamed from: e */
        public int f7874e;

        public C1824d(long j, boolean z, long j2, Object obj) {
            this.f7870a = j;
            this.f7871b = z;
            this.f7872c = j2;
            this.f7873d = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: c.i.a.a.g2.q$e */
    /* loaded from: classes.dex */
    public class HandlerC1825e extends Handler {
        public HandlerC1825e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                C1820q.this.m19695x(obj, obj2);
            } else if (i != 1) {
            } else {
                C1820q.this.m19701r(obj, obj2);
            }
        }
    }

    /* renamed from: c.i.a.a.g2.q$f */
    /* loaded from: classes.dex */
    public static final class C1826f extends IOException {
        public C1826f(Throwable th) {
            super(th);
        }
    }

    public C1820q(UUID uuid, AbstractC1794d0 abstractC1794d0, AbstractC1821a abstractC1821a, AbstractC1822b abstractC1822b, List<C1836t.C1838b> list, int i, boolean z, boolean z2, byte[] bArr, HashMap<String, String> hashMap, AbstractC1808i0 abstractC1808i0, Looper looper, AbstractC4509e0 abstractC4509e0) {
        List<C1836t.C1838b> unmodifiableList;
        if (i == 1 || i == 3) {
            C2445f.m17560e(bArr);
        }
        this.f7856l = uuid;
        this.f7847c = abstractC1821a;
        this.f7848d = abstractC1822b;
        this.f7846b = abstractC1794d0;
        this.f7849e = i;
        this.f7850f = z;
        this.f7851g = z2;
        if (bArr != null) {
            this.f7865u = bArr;
            unmodifiableList = null;
        } else {
            unmodifiableList = Collections.unmodifiableList((List) C2445f.m17560e(list));
        }
        this.f7845a = unmodifiableList;
        this.f7852h = hashMap;
        this.f7855k = abstractC1808i0;
        this.f7853i = new C2466m<>();
        this.f7854j = abstractC4509e0;
        this.f7858n = 2;
        this.f7857m = new HandlerC1825e(looper);
    }

    @RequiresNonNull({"sessionId", "offlineLicenseKeySetId"})
    /* renamed from: B */
    private boolean m19712B() {
        try {
            this.f7846b.mo19745f(this.f7864t, this.f7865u);
            return true;
        } catch (Exception e) {
            C2485u.m17300d("DefaultDrmSession", "Error trying to restore keys.", e);
            m19702q(e);
            return false;
        }
    }

    /* renamed from: k */
    private void m19708k(AbstractC2464l<AbstractC1843w.C1844a> abstractC2464l) {
        for (AbstractC1843w.C1844a c1844a : this.f7853i.m17491a()) {
            abstractC2464l.mo17504a(c1844a);
        }
    }

    @RequiresNonNull({"sessionId"})
    /* renamed from: l */
    private void m19707l(boolean z) {
        if (this.f7851g) {
            return;
        }
        byte[] bArr = (byte[]) C2476p0.m17387i(this.f7864t);
        int i = this.f7849e;
        if (i == 0 || i == 1) {
            if (this.f7865u == null) {
                m19693z(bArr, 1, z);
                return;
            } else if (this.f7858n != 4 && !m19712B()) {
                return;
            } else {
                long m19706m = m19706m();
                if (this.f7849e != 0 || m19706m > 60) {
                    if (m19706m <= 0) {
                        m19702q(new C1806h0());
                        return;
                    }
                    this.f7858n = 4;
                    m19708k(C1818o.f7844a);
                    return;
                }
                StringBuilder sb = new StringBuilder(88);
                sb.append("Offline license has expired or will expire soon. Remaining seconds: ");
                sb.append(m19706m);
                C2485u.m17302b("DefaultDrmSession", sb.toString());
            }
        } else if (i != 2) {
            if (i != 3) {
                return;
            }
            C2445f.m17560e(this.f7865u);
            C2445f.m17560e(this.f7864t);
            if (!m19712B()) {
                return;
            }
            m19693z(this.f7865u, 3, z);
            return;
        } else if (this.f7865u != null && !m19712B()) {
            return;
        }
        m19693z(bArr, 2, z);
    }

    /* renamed from: m */
    private long m19706m() {
        if (!C1856i0.f7952d.equals(this.f7856l)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C2445f.m17560e(C1816m0.m19718b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    /* renamed from: o */
    private boolean m19704o() {
        int i = this.f7858n;
        return i == 3 || i == 4;
    }

    /* renamed from: q */
    private void m19702q(final Exception exc) {
        this.f7863s = new AbstractC1841v.C1842a(exc);
        m19708k(new AbstractC2464l() { // from class: c.i.a.a.g2.c
            @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2464l
            /* renamed from: a */
            public final void mo17504a(Object obj) {
                ((AbstractC1843w.C1844a) obj).m19632f(exc);
            }
        });
        if (this.f7858n != 4) {
            this.f7858n = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m19701r(Object obj, Object obj2) {
        AbstractC2464l<AbstractC1843w.C1844a> abstractC2464l;
        if (obj != this.f7866v || !m19704o()) {
            return;
        }
        this.f7866v = null;
        if (obj2 instanceof Exception) {
            m19700s((Exception) obj2);
            return;
        }
        try {
            byte[] bArr = (byte[]) obj2;
            if (this.f7849e == 3) {
                this.f7846b.mo19742i((byte[]) C2476p0.m17387i(this.f7865u), bArr);
                abstractC2464l = C1789b.f7800a;
            } else {
                byte[] mo19742i = this.f7846b.mo19742i(this.f7864t, bArr);
                int i = this.f7849e;
                if ((i == 2 || (i == 0 && this.f7865u != null)) && mo19742i != null && mo19742i.length != 0) {
                    this.f7865u = mo19742i;
                }
                this.f7858n = 4;
                abstractC2464l = C1817n.f7843a;
            }
            m19708k(abstractC2464l);
        } catch (Exception e) {
            m19700s(e);
        }
    }

    /* renamed from: s */
    private void m19700s(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f7847c.mo19666a(this);
        } else {
            m19702q(exc);
        }
    }

    /* renamed from: t */
    private void m19699t() {
        if (this.f7849e == 0 && this.f7858n == 4) {
            C2476p0.m17387i(this.f7864t);
            m19707l(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m19695x(Object obj, Object obj2) {
        if (obj == this.f7867w) {
            if (this.f7858n != 2 && !m19704o()) {
                return;
            }
            this.f7867w = null;
            if (obj2 instanceof Exception) {
                this.f7847c.mo19665b((Exception) obj2);
                return;
            }
            try {
                this.f7846b.mo19741j((byte[]) obj2);
                this.f7847c.mo19664c();
            } catch (Exception e) {
                this.f7847c.mo19665b(e);
            }
        }
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    /* renamed from: y */
    private boolean m19694y(boolean z) {
        if (m19704o()) {
            return true;
        }
        try {
            byte[] mo19746e = this.f7846b.mo19746e();
            this.f7864t = mo19746e;
            this.f7862r = this.f7846b.mo19748c(mo19746e);
            m19708k(C1811k.f7838a);
            this.f7858n = 3;
            C2445f.m17560e(this.f7864t);
            return true;
        } catch (NotProvisionedException e) {
            if (z) {
                this.f7847c.mo19666a(this);
                return false;
            }
            m19702q(e);
            return false;
        } catch (Exception e2) {
            m19702q(e2);
            return false;
        }
    }

    /* renamed from: z */
    private void m19693z(byte[] bArr, int i, boolean z) {
        try {
            this.f7866v = this.f7846b.mo19740k(bArr, this.f7845a, i, this.f7852h);
            ((HandlerC1823c) C2476p0.m17387i(this.f7861q)).m19691b(1, C2445f.m17560e(this.f7866v), z);
        } catch (Exception e) {
            m19700s(e);
        }
    }

    /* renamed from: A */
    public void m19713A() {
        this.f7867w = this.f7846b.mo19747d();
        ((HandlerC1823c) C2476p0.m17387i(this.f7861q)).m19691b(0, C2445f.m17560e(this.f7867w), true);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1841v
    /* renamed from: a */
    public void mo19644a(AbstractC1843w.C1844a c1844a) {
        boolean z = false;
        C2445f.m17559f(this.f7859o >= 0);
        if (c1844a != null) {
            this.f7853i.m17490b(c1844a);
        }
        int i = this.f7859o + 1;
        this.f7859o = i;
        if (i == 1) {
            if (this.f7858n == 2) {
                z = true;
            }
            C2445f.m17559f(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f7860p = handlerThread;
            handlerThread.start();
            this.f7861q = new HandlerC1823c(this.f7860p.getLooper());
            if (m19694y(true)) {
                m19707l(true);
            }
        } else if (c1844a != null && m19704o()) {
            c1844a.m19633e();
        }
        this.f7848d.mo19663a(this, this.f7859o);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1841v
    /* renamed from: b */
    public void mo19643b(AbstractC1843w.C1844a c1844a) {
        C2445f.m17559f(this.f7859o > 0);
        int i = this.f7859o - 1;
        this.f7859o = i;
        if (i == 0) {
            this.f7858n = 0;
            ((HandlerC1825e) C2476p0.m17387i(this.f7857m)).removeCallbacksAndMessages(null);
            ((HandlerC1823c) C2476p0.m17387i(this.f7861q)).m19690c();
            this.f7861q = null;
            ((HandlerThread) C2476p0.m17387i(this.f7860p)).quit();
            this.f7860p = null;
            this.f7862r = null;
            this.f7863s = null;
            this.f7866v = null;
            this.f7867w = null;
            byte[] bArr = this.f7864t;
            if (bArr != null) {
                this.f7846b.mo19744g(bArr);
                this.f7864t = null;
            }
            m19708k(C1787a.f7799a);
        }
        if (c1844a != null) {
            if (m19704o()) {
                c1844a.m19631g();
            }
            this.f7853i.m17489c(c1844a);
        }
        this.f7848d.mo19662b(this, this.f7859o);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1841v
    /* renamed from: c */
    public final UUID mo19642c() {
        return this.f7856l;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1841v
    /* renamed from: d */
    public boolean mo19641d() {
        return this.f7850f;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1841v
    /* renamed from: e */
    public Map<String, String> mo19640e() {
        byte[] bArr = this.f7864t;
        if (bArr == null) {
            return null;
        }
        return this.f7846b.mo19749b(bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1841v
    /* renamed from: f */
    public final AbstractC1792c0 mo19639f() {
        return this.f7862r;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1841v
    /* renamed from: g */
    public final AbstractC1841v.C1842a mo19638g() {
        if (this.f7858n == 1) {
            return this.f7863s;
        }
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1841v
    public final int getState() {
        return this.f7858n;
    }

    /* renamed from: n */
    public boolean m19705n(byte[] bArr) {
        return Arrays.equals(this.f7864t, bArr);
    }

    /* renamed from: u */
    public void m19698u(int i) {
        if (i != 2) {
            return;
        }
        m19699t();
    }

    /* renamed from: v */
    public void m19697v() {
        if (m19694y(false)) {
            m19707l(true);
        }
    }

    /* renamed from: w */
    public void m19696w(Exception exc) {
        m19702q(exc);
    }
}
