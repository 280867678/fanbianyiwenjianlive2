package p063c.p120j.p121a.p122a.p128g2;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1865v;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2488l;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2490m;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.g2.q */
/* loaded from: classes.dex */
public class C1844q implements AbstractC1865v {

    /* renamed from: a */
    public final List<C1860t.C1862b> f7873a;

    /* renamed from: b */
    private final AbstractC1818d0 f7874b;

    /* renamed from: c */
    private final AbstractC1845a f7875c;

    /* renamed from: d */
    private final AbstractC1846b f7876d;

    /* renamed from: e */
    private final int f7877e;

    /* renamed from: f */
    private final boolean f7878f;

    /* renamed from: g */
    private final boolean f7879g;

    /* renamed from: h */
    private final HashMap<String, String> f7880h;

    /* renamed from: i */
    private final C2490m<AbstractC1867w.C1868a> f7881i;

    /* renamed from: j */
    private final AbstractC4582e0 f7882j;

    /* renamed from: k */
    final AbstractC1832i0 f7883k;

    /* renamed from: l */
    final UUID f7884l;

    /* renamed from: m */
    final HandlerC1849e f7885m;

    /* renamed from: n */
    private int f7886n;

    /* renamed from: o */
    private int f7887o;

    /* renamed from: p */
    private HandlerThread f7888p;

    /* renamed from: q */
    private HandlerC1847c f7889q;

    /* renamed from: r */
    private AbstractC1816c0 f7890r;

    /* renamed from: s */
    private AbstractC1865v.C1866a f7891s;

    /* renamed from: t */
    private byte[] f7892t;

    /* renamed from: u */
    private byte[] f7893u;

    /* renamed from: v */
    private AbstractC1818d0.C1819a f7894v;

    /* renamed from: w */
    private AbstractC1818d0.C1822d f7895w;

    /* renamed from: c.j.a.a.g2.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC1845a {
        /* renamed from: a */
        void mo20673a(C1844q c1844q);

        /* renamed from: b */
        void mo20672b(Exception exc);

        /* renamed from: c */
        void mo20671c();
    }

    /* renamed from: c.j.a.a.g2.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC1846b {
        /* renamed from: a */
        void mo20670a(C1844q c1844q, int i);

        /* renamed from: b */
        void mo20669b(C1844q c1844q, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: c.j.a.a.g2.q$c */
    /* loaded from: classes.dex */
    public class HandlerC1847c extends Handler {

        /* renamed from: a */
        private boolean f7896a;

        public HandlerC1847c(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        private boolean m20699a(Message message, C1834j0 c1834j0) {
            C1848d c1848d = (C1848d) message.obj;
            if (!c1848d.f7899b) {
                return false;
            }
            int i = c1848d.f7902e + 1;
            c1848d.f7902e = i;
            if (i > C1844q.this.f7882j.mo11858d(3)) {
                return false;
            }
            long mo11861a = C1844q.this.f7882j.mo11861a(new AbstractC4582e0.C4583a(new C2321w(c1848d.f7898a, c1834j0.f7862a, c1834j0.f7863b, c1834j0.f7864c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - c1848d.f7900c, c1834j0.f7865d), new C2231a0(3), c1834j0.getCause() instanceof IOException ? (IOException) c1834j0.getCause() : new C1850f(c1834j0.getCause()), c1848d.f7902e));
            if (mo11861a == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                if (this.f7896a) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), mo11861a);
                return true;
            }
        }

        /* renamed from: b */
        void m20698b(int i, Object obj, boolean z) {
            obtainMessage(i, new C1848d(C2321w.m19202a(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* renamed from: c */
        public synchronized void m20697c() {
            removeCallbacksAndMessages(null);
            this.f7896a = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.lang.Exception] */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr;
            C1848d c1848d = (C1848d) message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    C1844q c1844q = C1844q.this;
                    bArr = c1844q.f7883k.mo20728b(c1844q.f7884l, (AbstractC1818d0.C1822d) c1848d.f7901d);
                } else if (i != 1) {
                    throw new RuntimeException();
                } else {
                    C1844q c1844q2 = C1844q.this;
                    bArr = c1844q2.f7883k.mo20729a(c1844q2.f7884l, (AbstractC1818d0.C1819a) c1848d.f7901d);
                }
            } catch (C1834j0 e) {
                boolean m20699a = m20699a(message, e);
                bArr = e;
                if (m20699a) {
                    return;
                }
            } catch (Exception e2) {
                C2509u.m18302i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                bArr = e2;
            }
            C1844q.this.f7882j.mo11860b(c1848d.f7898a);
            synchronized (this) {
                if (!this.f7896a) {
                    C1844q.this.f7885m.obtainMessage(message.what, Pair.create(c1848d.f7901d, bArr)).sendToTarget();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.g2.q$d */
    /* loaded from: classes.dex */
    public static final class C1848d {

        /* renamed from: a */
        public final long f7898a;

        /* renamed from: b */
        public final boolean f7899b;

        /* renamed from: c */
        public final long f7900c;

        /* renamed from: d */
        public final Object f7901d;

        /* renamed from: e */
        public int f7902e;

        public C1848d(long j, boolean z, long j2, Object obj) {
            this.f7898a = j;
            this.f7899b = z;
            this.f7900c = j2;
            this.f7901d = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: c.j.a.a.g2.q$e */
    /* loaded from: classes.dex */
    public class HandlerC1849e extends Handler {
        public HandlerC1849e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                C1844q.this.m20702x(obj, obj2);
            } else if (i != 1) {
            } else {
                C1844q.this.m20708r(obj, obj2);
            }
        }
    }

    /* renamed from: c.j.a.a.g2.q$f */
    /* loaded from: classes.dex */
    public static final class C1850f extends IOException {
        public C1850f(Throwable th) {
            super(th);
        }
    }

    public C1844q(UUID uuid, AbstractC1818d0 abstractC1818d0, AbstractC1845a abstractC1845a, AbstractC1846b abstractC1846b, List<C1860t.C1862b> list, int i, boolean z, boolean z2, byte[] bArr, HashMap<String, String> hashMap, AbstractC1832i0 abstractC1832i0, Looper looper, AbstractC4582e0 abstractC4582e0) {
        List<C1860t.C1862b> unmodifiableList;
        if (i == 1 || i == 3) {
            C2469f.m18567e(bArr);
        }
        this.f7884l = uuid;
        this.f7875c = abstractC1845a;
        this.f7876d = abstractC1846b;
        this.f7874b = abstractC1818d0;
        this.f7877e = i;
        this.f7878f = z;
        this.f7879g = z2;
        if (bArr != null) {
            this.f7893u = bArr;
            unmodifiableList = null;
        } else {
            unmodifiableList = Collections.unmodifiableList((List) C2469f.m18567e(list));
        }
        this.f7873a = unmodifiableList;
        this.f7880h = hashMap;
        this.f7883k = abstractC1832i0;
        this.f7881i = new C2490m<>();
        this.f7882j = abstractC4582e0;
        this.f7886n = 2;
        this.f7885m = new HandlerC1849e(looper);
    }

    @RequiresNonNull({"sessionId", "offlineLicenseKeySetId"})
    /* renamed from: B */
    private boolean m20719B() {
        try {
            this.f7874b.mo20752f(this.f7892t, this.f7893u);
            return true;
        } catch (Exception e) {
            C2509u.m18307d("DefaultDrmSession", "Error trying to restore keys.", e);
            m20709q(e);
            return false;
        }
    }

    /* renamed from: k */
    private void m20715k(AbstractC2488l<AbstractC1867w.C1868a> abstractC2488l) {
        for (AbstractC1867w.C1868a c1868a : this.f7881i.m18498a()) {
            abstractC2488l.mo18511a(c1868a);
        }
    }

    @RequiresNonNull({"sessionId"})
    /* renamed from: l */
    private void m20714l(boolean z) {
        if (this.f7879g) {
            return;
        }
        byte[] bArr = (byte[]) C2500p0.m18394i(this.f7892t);
        int i = this.f7877e;
        if (i == 0 || i == 1) {
            if (this.f7893u == null) {
                m20700z(bArr, 1, z);
                return;
            } else if (this.f7886n != 4 && !m20719B()) {
                return;
            } else {
                long m20713m = m20713m();
                if (this.f7877e != 0 || m20713m > 60) {
                    if (m20713m <= 0) {
                        m20709q(new C1830h0());
                        return;
                    }
                    this.f7886n = 4;
                    m20715k(C1842o.f7872a);
                    return;
                }
                StringBuilder sb = new StringBuilder(88);
                sb.append("Offline license has expired or will expire soon. Remaining seconds: ");
                sb.append(m20713m);
                C2509u.m18309b("DefaultDrmSession", sb.toString());
            }
        } else if (i != 2) {
            if (i != 3) {
                return;
            }
            C2469f.m18567e(this.f7893u);
            C2469f.m18567e(this.f7892t);
            if (!m20719B()) {
                return;
            }
            m20700z(this.f7893u, 3, z);
            return;
        } else if (this.f7893u != null && !m20719B()) {
            return;
        }
        m20700z(bArr, 2, z);
    }

    /* renamed from: m */
    private long m20713m() {
        if (!C1880i0.f7980d.equals(this.f7884l)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C2469f.m18567e(C1840m0.m20725b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    /* renamed from: o */
    private boolean m20711o() {
        int i = this.f7886n;
        return i == 3 || i == 4;
    }

    /* renamed from: q */
    private void m20709q(final Exception exc) {
        this.f7891s = new AbstractC1865v.C1866a(exc);
        m20715k(new AbstractC2488l() { // from class: c.j.a.a.g2.c
            @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2488l
            /* renamed from: a */
            public final void mo18511a(Object obj) {
                ((AbstractC1867w.C1868a) obj).m20639f(exc);
            }
        });
        if (this.f7886n != 4) {
            this.f7886n = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m20708r(Object obj, Object obj2) {
        AbstractC2488l<AbstractC1867w.C1868a> abstractC2488l;
        if (obj != this.f7894v || !m20711o()) {
            return;
        }
        this.f7894v = null;
        if (obj2 instanceof Exception) {
            m20707s((Exception) obj2);
            return;
        }
        try {
            byte[] bArr = (byte[]) obj2;
            if (this.f7877e == 3) {
                this.f7874b.mo20749i((byte[]) C2500p0.m18394i(this.f7893u), bArr);
                abstractC2488l = C1813b.f7828a;
            } else {
                byte[] mo20749i = this.f7874b.mo20749i(this.f7892t, bArr);
                int i = this.f7877e;
                if ((i == 2 || (i == 0 && this.f7893u != null)) && mo20749i != null && mo20749i.length != 0) {
                    this.f7893u = mo20749i;
                }
                this.f7886n = 4;
                abstractC2488l = C1841n.f7871a;
            }
            m20715k(abstractC2488l);
        } catch (Exception e) {
            m20707s(e);
        }
    }

    /* renamed from: s */
    private void m20707s(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f7875c.mo20673a(this);
        } else {
            m20709q(exc);
        }
    }

    /* renamed from: t */
    private void m20706t() {
        if (this.f7877e == 0 && this.f7886n == 4) {
            C2500p0.m18394i(this.f7892t);
            m20714l(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m20702x(Object obj, Object obj2) {
        if (obj == this.f7895w) {
            if (this.f7886n != 2 && !m20711o()) {
                return;
            }
            this.f7895w = null;
            if (obj2 instanceof Exception) {
                this.f7875c.mo20672b((Exception) obj2);
                return;
            }
            try {
                this.f7874b.mo20748j((byte[]) obj2);
                this.f7875c.mo20671c();
            } catch (Exception e) {
                this.f7875c.mo20672b(e);
            }
        }
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    /* renamed from: y */
    private boolean m20701y(boolean z) {
        if (m20711o()) {
            return true;
        }
        try {
            byte[] mo20753e = this.f7874b.mo20753e();
            this.f7892t = mo20753e;
            this.f7890r = this.f7874b.mo20755c(mo20753e);
            m20715k(C1835k.f7866a);
            this.f7886n = 3;
            C2469f.m18567e(this.f7892t);
            return true;
        } catch (NotProvisionedException e) {
            if (z) {
                this.f7875c.mo20673a(this);
                return false;
            }
            m20709q(e);
            return false;
        } catch (Exception e2) {
            m20709q(e2);
            return false;
        }
    }

    /* renamed from: z */
    private void m20700z(byte[] bArr, int i, boolean z) {
        try {
            this.f7894v = this.f7874b.mo20747k(bArr, this.f7873a, i, this.f7880h);
            ((HandlerC1847c) C2500p0.m18394i(this.f7889q)).m20698b(1, C2469f.m18567e(this.f7894v), z);
        } catch (Exception e) {
            m20707s(e);
        }
    }

    /* renamed from: A */
    public void m20720A() {
        this.f7895w = this.f7874b.mo20754d();
        ((HandlerC1847c) C2500p0.m18394i(this.f7889q)).m20698b(0, C2469f.m18567e(this.f7895w), true);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1865v
    /* renamed from: a */
    public void mo20651a(AbstractC1867w.C1868a c1868a) {
        boolean z = false;
        C2469f.m18566f(this.f7887o >= 0);
        if (c1868a != null) {
            this.f7881i.m18497b(c1868a);
        }
        int i = this.f7887o + 1;
        this.f7887o = i;
        if (i == 1) {
            if (this.f7886n == 2) {
                z = true;
            }
            C2469f.m18566f(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f7888p = handlerThread;
            handlerThread.start();
            this.f7889q = new HandlerC1847c(this.f7888p.getLooper());
            if (m20701y(true)) {
                m20714l(true);
            }
        } else if (c1868a != null && m20711o()) {
            c1868a.m20640e();
        }
        this.f7876d.mo20670a(this, this.f7887o);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1865v
    /* renamed from: b */
    public void mo20650b(AbstractC1867w.C1868a c1868a) {
        C2469f.m18566f(this.f7887o > 0);
        int i = this.f7887o - 1;
        this.f7887o = i;
        if (i == 0) {
            this.f7886n = 0;
            ((HandlerC1849e) C2500p0.m18394i(this.f7885m)).removeCallbacksAndMessages(null);
            ((HandlerC1847c) C2500p0.m18394i(this.f7889q)).m20697c();
            this.f7889q = null;
            ((HandlerThread) C2500p0.m18394i(this.f7888p)).quit();
            this.f7888p = null;
            this.f7890r = null;
            this.f7891s = null;
            this.f7894v = null;
            this.f7895w = null;
            byte[] bArr = this.f7892t;
            if (bArr != null) {
                this.f7874b.mo20751g(bArr);
                this.f7892t = null;
            }
            m20715k(C1811a.f7827a);
        }
        if (c1868a != null) {
            if (m20711o()) {
                c1868a.m20638g();
            }
            this.f7881i.m18496c(c1868a);
        }
        this.f7876d.mo20669b(this, this.f7887o);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1865v
    /* renamed from: c */
    public final UUID mo20649c() {
        return this.f7884l;
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1865v
    /* renamed from: d */
    public boolean mo20648d() {
        return this.f7878f;
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1865v
    /* renamed from: e */
    public Map<String, String> mo20647e() {
        byte[] bArr = this.f7892t;
        if (bArr == null) {
            return null;
        }
        return this.f7874b.mo20756b(bArr);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1865v
    /* renamed from: f */
    public final AbstractC1816c0 mo20646f() {
        return this.f7890r;
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1865v
    /* renamed from: g */
    public final AbstractC1865v.C1866a mo20645g() {
        if (this.f7886n == 1) {
            return this.f7891s;
        }
        return null;
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1865v
    public final int getState() {
        return this.f7886n;
    }

    /* renamed from: n */
    public boolean m20712n(byte[] bArr) {
        return Arrays.equals(this.f7892t, bArr);
    }

    /* renamed from: u */
    public void m20705u(int i) {
        if (i != 2) {
            return;
        }
        m20706t();
    }

    /* renamed from: v */
    public void m20704v() {
        if (m20701y(false)) {
            m20714l(true);
        }
    }

    /* renamed from: w */
    public void m20703w(Exception exc) {
        m20709q(exc);
    }
}
