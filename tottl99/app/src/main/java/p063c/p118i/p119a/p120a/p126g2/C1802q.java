package p063c.p118i.p119a.p120a.p126g2;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1823v;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2446l;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2448m;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.g2.q */
/* loaded from: classes.dex */
public class C1802q implements AbstractC1823v {

    /* renamed from: a */
    public final List<C1818t.C1820b> f7839a;

    /* renamed from: b */
    private final AbstractC1776d0 f7840b;

    /* renamed from: c */
    private final AbstractC1803a f7841c;

    /* renamed from: d */
    private final AbstractC1804b f7842d;

    /* renamed from: e */
    private final int f7843e;

    /* renamed from: f */
    private final boolean f7844f;

    /* renamed from: g */
    private final boolean f7845g;

    /* renamed from: h */
    private final HashMap<String, String> f7846h;

    /* renamed from: i */
    private final C2448m<AbstractC1825w.C1826a> f7847i;

    /* renamed from: j */
    private final AbstractC4487e0 f7848j;

    /* renamed from: k */
    final AbstractC1790i0 f7849k;

    /* renamed from: l */
    final UUID f7850l;

    /* renamed from: m */
    final HandlerC1807e f7851m;

    /* renamed from: n */
    private int f7852n;

    /* renamed from: o */
    private int f7853o;

    /* renamed from: p */
    private HandlerThread f7854p;

    /* renamed from: q */
    private HandlerC1805c f7855q;

    /* renamed from: r */
    private AbstractC1774c0 f7856r;

    /* renamed from: s */
    private AbstractC1823v.C1824a f7857s;

    /* renamed from: t */
    private byte[] f7858t;

    /* renamed from: u */
    private byte[] f7859u;

    /* renamed from: v */
    private AbstractC1776d0.C1777a f7860v;

    /* renamed from: w */
    private AbstractC1776d0.C1780d f7861w;

    /* renamed from: c.i.a.a.g2.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC1803a {
        /* renamed from: a */
        void mo7499a(C1802q c1802q);

        /* renamed from: b */
        void mo7500b(Exception exc);

        /* renamed from: c */
        void mo7501c();
    }

    /* renamed from: c.i.a.a.g2.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC1804b {
        /* renamed from: a */
        void mo7502a(C1802q c1802q, int i);

        /* renamed from: b */
        void mo7503b(C1802q c1802q, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: c.i.a.a.g2.q$c */
    /* loaded from: classes.dex */
    public class HandlerC1805c extends Handler {

        /* renamed from: a */
        private boolean f7862a;

        public HandlerC1805c(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        private boolean m8684a(Message message, C1792j0 c1792j0) {
            C1806d c1806d = (C1806d) message.obj;
            if (!c1806d.f7865b) {
                return false;
            }
            int i = c1806d.f7868e + 1;
            c1806d.f7868e = i;
            if (i > C1802q.this.f7848j.mo15720d(3)) {
                return false;
            }
            long mo15717a = C1802q.this.f7848j.mo15717a(new AbstractC4487e0.C4488a(new C2279w(c1806d.f7864a, c1792j0.f7828a, c1792j0.f7829b, c1792j0.f7830c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - c1806d.f7866c, c1792j0.f7831d), new C2189a0(3), c1792j0.getCause() instanceof IOException ? (IOException) c1792j0.getCause() : new C1808f(c1792j0.getCause()), c1806d.f7868e));
            if (mo15717a == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                if (this.f7862a) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), mo15717a);
                return true;
            }
        }

        /* renamed from: b */
        void mo7504b(int i, Object obj, boolean z) {
            obtainMessage(i, new C1806d(C2279w.m10957a(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* renamed from: c */
        public synchronized void mo7505c() {
            removeCallbacksAndMessages(null);
            this.f7862a = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.lang.Exception] */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr;
            C1806d c1806d = (C1806d) message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    C1802q c1802q = C1802q.this;
                    bArr = c1802q.f7849k.mo7488b(c1802q.f7850l, (AbstractC1776d0.C1780d) c1806d.f7867d);
                } else if (i != 1) {
                    throw new RuntimeException();
                } else {
                    C1802q c1802q2 = C1802q.this;
                    bArr = c1802q2.f7849k.mo7487a(c1802q2.f7850l, (AbstractC1776d0.C1777a) c1806d.f7867d);
                }
            } catch (C1792j0 e) {
                boolean m8684a = m8684a(message, e);
                bArr = e;
                if (m8684a) {
                    return;
                }
            } catch (Exception e2) {
                C2467u.m12055i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                bArr = e2;
            }
            C1802q.this.f7848j.mo15718b(c1806d.f7864a);
            synchronized (this) {
                if (!this.f7862a) {
                    C1802q.this.f7851m.obtainMessage(message.what, Pair.create(c1806d.f7867d, bArr)).sendToTarget();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.g2.q$d */
    /* loaded from: classes.dex */
    public static final class C1806d {

        /* renamed from: a */
        public final long f7864a;

        /* renamed from: b */
        public final boolean f7865b;

        /* renamed from: c */
        public final long f7866c;

        /* renamed from: d */
        public final Object f7867d;

        /* renamed from: e */
        public int f7868e;

        public C1806d(long j, boolean z, long j2, Object obj) {
            this.f7864a = j;
            this.f7865b = z;
            this.f7866c = j2;
            this.f7867d = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: c.i.a.a.g2.q$e */
    /* loaded from: classes.dex */
    public class HandlerC1807e extends Handler {
        public HandlerC1807e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                C1802q.this.m8664x(obj, obj2);
            } else if (i != 1) {
            } else {
                C1802q.this.m8661r(obj, obj2);
            }
        }
    }

    /* renamed from: c.i.a.a.g2.q$f */
    /* loaded from: classes.dex */
    public static final class C1808f extends IOException {
        public C1808f(Throwable th) {
            super(th);
        }
    }

    public C1802q(UUID uuid, AbstractC1776d0 abstractC1776d0, AbstractC1803a abstractC1803a, AbstractC1804b abstractC1804b, List<C1818t.C1820b> list, int i, boolean z, boolean z2, byte[] bArr, HashMap<String, String> hashMap, AbstractC1790i0 abstractC1790i0, Looper looper, AbstractC4487e0 abstractC4487e0) {
        List<C1818t.C1820b> unmodifiableList;
        if (i == 1 || i == 3) {
            C2427f.m11766e(bArr);
        }
        this.f7850l = uuid;
        this.f7841c = abstractC1803a;
        this.f7842d = abstractC1804b;
        this.f7840b = abstractC1776d0;
        this.f7843e = i;
        this.f7844f = z;
        this.f7845g = z2;
        if (bArr != null) {
            this.f7859u = bArr;
            unmodifiableList = null;
        } else {
            unmodifiableList = Collections.unmodifiableList((List) C2427f.m11766e(list));
        }
        this.f7839a = unmodifiableList;
        this.f7846h = hashMap;
        this.f7849k = abstractC1790i0;
        this.f7847i = new C2448m<>();
        this.f7848j = abstractC4487e0;
        this.f7852n = 2;
        this.f7851m = new HandlerC1807e(looper);
    }

    @RequiresNonNull({"sessionId", "offlineLicenseKeySetId"})
    /* renamed from: B */
    private boolean m8651B() {
        try {
            this.f7840b.mo7459f(this.f7858t, this.f7859u);
            return true;
        } catch (Exception e) {
            C2467u.m12050d("DefaultDrmSession", "Error trying to restore keys.", e);
            m8660q(e);
            return false;
        }
    }

    /* renamed from: k */
    private void m8655k(AbstractC2446l<AbstractC1825w.C1826a> abstractC2446l) {
        for (AbstractC1825w.C1826a c1826a : this.f7847i.mo8951a()) {
            abstractC2446l.mo7453a(c1826a);
        }
    }

    @RequiresNonNull({"sessionId"})
    /* renamed from: l */
    private void m8656l(boolean z) {
        if (this.f7845g) {
            return;
        }
        byte[] bArr = (byte[]) C2458p0.m11962i(this.f7858t);
        int i = this.f7843e;
        if (i == 0 || i == 1) {
            if (this.f7859u == null) {
                m8666z(bArr, 1, z);
                return;
            } else if (this.f7852n != 4 && !m8651B()) {
                return;
            } else {
                long m8657m = m8657m();
                if (this.f7843e != 0 || m8657m > 60) {
                    if (m8657m <= 0) {
                        m8660q(new C1788h0());
                        return;
                    }
                    this.f7852n = 4;
                    m8655k(C1800o.f7838a);
                    return;
                }
                StringBuilder sb = new StringBuilder(88);
                sb.append("Offline license has expired or will expire soon. Remaining seconds: ");
                sb.append(m8657m);
                C2467u.m12048b("DefaultDrmSession", sb.toString());
            }
        } else if (i != 2) {
            if (i != 3) {
                return;
            }
            C2427f.m11766e(this.f7859u);
            C2427f.m11766e(this.f7858t);
            if (!m8651B()) {
                return;
            }
            m8666z(this.f7859u, 3, z);
            return;
        } else if (this.f7859u != null && !m8651B()) {
            return;
        }
        m8666z(bArr, 2, z);
    }

    /* renamed from: m */
    private long m8657m() {
        if (!C1838i0.f7946d.equals(this.f7850l)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C2427f.m11766e(C1798m0.m8644b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    /* renamed from: o */
    private boolean m8658o() {
        int i = this.f7852n;
        return i == 3 || i == 4;
    }

    /* renamed from: q */
    private void m8660q(final Exception exc) {
        this.f7857s = new AbstractC1823v.C1824a(exc);
        m8655k(new AbstractC2446l() { // from class: c.i.a.a.g2.c
            @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2446l
            /* renamed from: a */
            public final void mo7453a(Object obj) {
                ((AbstractC1825w.C1826a) obj).mo7550f(exc);
            }
        });
        if (this.f7852n != 4) {
            this.f7852n = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m8661r(Object obj, Object obj2) {
        AbstractC2446l<AbstractC1825w.C1826a> abstractC2446l;
        if (obj != this.f7860v || !m8658o()) {
            return;
        }
        this.f7860v = null;
        if (obj2 instanceof Exception) {
            m8662s((Exception) obj2);
            return;
        }
        try {
            byte[] bArr = (byte[]) obj2;
            if (this.f7843e == 3) {
                this.f7840b.mo7462i((byte[]) C2458p0.m11962i(this.f7859u), bArr);
                abstractC2446l = C1771b.f7794a;
            } else {
                byte[] mo7462i = this.f7840b.mo7462i(this.f7858t, bArr);
                int i = this.f7843e;
                if ((i == 2 || (i == 0 && this.f7859u != null)) && mo7462i != null && mo7462i.length != 0) {
                    this.f7859u = mo7462i;
                }
                this.f7852n = 4;
                abstractC2446l = C1799n.f7837a;
            }
            m8655k(abstractC2446l);
        } catch (Exception e) {
            m8662s(e);
        }
    }

    /* renamed from: s */
    private void m8662s(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f7841c.mo7499a(this);
        } else {
            m8660q(exc);
        }
    }

    /* renamed from: t */
    private void m8663t() {
        if (this.f7843e == 0 && this.f7852n == 4) {
            C2458p0.m11962i(this.f7858t);
            m8656l(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m8664x(Object obj, Object obj2) {
        if (obj == this.f7861w) {
            if (this.f7852n != 2 && !m8658o()) {
                return;
            }
            this.f7861w = null;
            if (obj2 instanceof Exception) {
                this.f7841c.mo7500b((Exception) obj2);
                return;
            }
            try {
                this.f7840b.mo7463j((byte[]) obj2);
                this.f7841c.mo7501c();
            } catch (Exception e) {
                this.f7841c.mo7500b(e);
            }
        }
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    /* renamed from: y */
    private boolean m8665y(boolean z) {
        if (m8658o()) {
            return true;
        }
        try {
            byte[] mo7458e = this.f7840b.mo7458e();
            this.f7858t = mo7458e;
            this.f7856r = this.f7840b.mo7456c(mo7458e);
            m8655k(C1793k.f7832a);
            this.f7852n = 3;
            C2427f.m11766e(this.f7858t);
            return true;
        } catch (NotProvisionedException e) {
            if (z) {
                this.f7841c.mo7499a(this);
                return false;
            }
            m8660q(e);
            return false;
        } catch (Exception e2) {
            m8660q(e2);
            return false;
        }
    }

    /* renamed from: z */
    private void m8666z(byte[] bArr, int i, boolean z) {
        try {
            this.f7860v = this.f7840b.mo7464k(bArr, this.f7839a, i, this.f7846h);
            ((HandlerC1805c) C2458p0.m11962i(this.f7855q)).mo7504b(1, C2427f.m11766e(this.f7860v), z);
        } catch (Exception e) {
            m8662s(e);
        }
    }

    /* renamed from: A */
    public void mo7494A() {
        this.f7861w = this.f7840b.mo7457d();
        ((HandlerC1805c) C2458p0.m11962i(this.f7855q)).mo7504b(0, C2427f.m11766e(this.f7861w), true);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1823v
    /* renamed from: a */
    public void mo7466a(AbstractC1825w.C1826a c1826a) {
        boolean z = false;
        C2427f.m11767f(this.f7853o >= 0);
        if (c1826a != null) {
            this.f7847i.mo8952b(c1826a);
        }
        int i = this.f7853o + 1;
        this.f7853o = i;
        if (i == 1) {
            if (this.f7852n == 2) {
                z = true;
            }
            C2427f.m11767f(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f7854p = handlerThread;
            handlerThread.start();
            this.f7855q = new HandlerC1805c(this.f7854p.getLooper());
            if (m8665y(true)) {
                m8656l(true);
            }
        } else if (c1826a != null && m8658o()) {
            c1826a.mo7549e();
        }
        this.f7842d.mo7502a(this, this.f7853o);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1823v
    /* renamed from: b */
    public void mo7467b(AbstractC1825w.C1826a c1826a) {
        C2427f.m11767f(this.f7853o > 0);
        int i = this.f7853o - 1;
        this.f7853o = i;
        if (i == 0) {
            this.f7852n = 0;
            ((HandlerC1807e) C2458p0.m11962i(this.f7851m)).removeCallbacksAndMessages(null);
            ((HandlerC1805c) C2458p0.m11962i(this.f7855q)).mo7505c();
            this.f7855q = null;
            ((HandlerThread) C2458p0.m11962i(this.f7854p)).quit();
            this.f7854p = null;
            this.f7856r = null;
            this.f7857s = null;
            this.f7860v = null;
            this.f7861w = null;
            byte[] bArr = this.f7858t;
            if (bArr != null) {
                this.f7840b.mo7460g(bArr);
                this.f7858t = null;
            }
            m8655k(C1769a.f7793a);
        }
        if (c1826a != null) {
            if (m8658o()) {
                c1826a.mo7551g();
            }
            this.f7847i.mo8953c(c1826a);
        }
        this.f7842d.mo7503b(this, this.f7853o);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1823v
    /* renamed from: c */
    public final UUID mo7468c() {
        return this.f7850l;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1823v
    /* renamed from: d */
    public boolean mo7469d() {
        return this.f7844f;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1823v
    /* renamed from: e */
    public Map<String, String> mo7470e() {
        byte[] bArr = this.f7858t;
        if (bArr == null) {
            return null;
        }
        return this.f7840b.mo7455b(bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1823v
    /* renamed from: f */
    public final AbstractC1774c0 mo7471f() {
        return this.f7856r;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1823v
    /* renamed from: g */
    public final AbstractC1823v.C1824a mo7472g() {
        if (this.f7852n == 1) {
            return this.f7857s;
        }
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1823v
    public final int getState() {
        return this.f7852n;
    }

    /* renamed from: n */
    public boolean mo7495n(byte[] bArr) {
        return Arrays.equals(this.f7858t, bArr);
    }

    /* renamed from: u */
    public void mo7496u(int i) {
        if (i != 2) {
            return;
        }
        m8663t();
    }

    /* renamed from: v */
    public void mo7497v() {
        if (m8665y(false)) {
            m8656l(true);
        }
    }

    /* renamed from: w */
    public void mo7498w(Exception exc) {
        m8660q(exc);
    }
}
