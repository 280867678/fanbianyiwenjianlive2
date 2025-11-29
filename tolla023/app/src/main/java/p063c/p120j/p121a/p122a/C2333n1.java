package p063c.p120j.p121a.p122a;

import android.os.Looper;
import java.util.concurrent.TimeoutException;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2476h;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.n1 */
/* loaded from: classes.dex */
public final class C2333n1 {

    /* renamed from: a */
    private final AbstractC2335b f9820a;

    /* renamed from: b */
    private final AbstractC2334a f9821b;

    /* renamed from: c */
    private final AbstractC2476h f9822c;

    /* renamed from: d */
    private final AbstractC2563y1 f9823d;

    /* renamed from: e */
    private int f9824e;

    /* renamed from: f */
    private Object f9825f;

    /* renamed from: g */
    private Looper f9826g;

    /* renamed from: h */
    private int f9827h;

    /* renamed from: i */
    private long f9828i = -9223372036854775807L;

    /* renamed from: j */
    private boolean f9829j = true;

    /* renamed from: k */
    private boolean f9830k;

    /* renamed from: l */
    private boolean f9831l;

    /* renamed from: m */
    private boolean f9832m;

    /* renamed from: n */
    private boolean f9833n;

    /* renamed from: c.j.a.a.n1$a */
    /* loaded from: classes.dex */
    public interface AbstractC2334a {
        /* renamed from: b */
        void mo18135b(C2333n1 c2333n1);
    }

    /* renamed from: c.j.a.a.n1$b */
    /* loaded from: classes.dex */
    public interface AbstractC2335b {
        /* renamed from: p */
        void mo11752p(int i, Object obj);
    }

    public C2333n1(AbstractC2334a abstractC2334a, AbstractC2335b abstractC2335b, AbstractC2563y1 abstractC2563y1, int i, AbstractC2476h abstractC2476h, Looper looper) {
        this.f9821b = abstractC2334a;
        this.f9820a = abstractC2335b;
        this.f9823d = abstractC2563y1;
        this.f9826g = looper;
        this.f9822c = abstractC2476h;
        this.f9827h = i;
    }

    /* renamed from: a */
    public synchronized boolean m19166a(long j) {
        boolean z;
        C2469f.m18566f(this.f9830k);
        C2469f.m18566f(this.f9826g.getThread() != Thread.currentThread());
        long mo18516c = this.f9822c.mo18516c() + j;
        while (true) {
            z = this.f9832m;
            if (z || j <= 0) {
                break;
            }
            wait(j);
            j = mo18516c - this.f9822c.mo18516c();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
        return this.f9831l;
    }

    /* renamed from: b */
    public boolean m19165b() {
        return this.f9829j;
    }

    /* renamed from: c */
    public Looper m19164c() {
        return this.f9826g;
    }

    /* renamed from: d */
    public Object m19163d() {
        return this.f9825f;
    }

    /* renamed from: e */
    public long m19162e() {
        return this.f9828i;
    }

    /* renamed from: f */
    public AbstractC2335b m19161f() {
        return this.f9820a;
    }

    /* renamed from: g */
    public AbstractC2563y1 m19160g() {
        return this.f9823d;
    }

    /* renamed from: h */
    public int m19159h() {
        return this.f9824e;
    }

    /* renamed from: i */
    public int m19158i() {
        return this.f9827h;
    }

    /* renamed from: j */
    public synchronized boolean m19157j() {
        return this.f9833n;
    }

    /* renamed from: k */
    public synchronized void m19156k(boolean z) {
        this.f9831l = z | this.f9831l;
        this.f9832m = true;
        notifyAll();
    }

    /* renamed from: l */
    public C2333n1 m19155l() {
        C2469f.m18566f(!this.f9830k);
        if (this.f9828i == -9223372036854775807L) {
            C2469f.m18571a(this.f9829j);
        }
        this.f9830k = true;
        this.f9821b.mo18135b(this);
        return this;
    }

    /* renamed from: m */
    public C2333n1 m19154m(Object obj) {
        C2469f.m18566f(!this.f9830k);
        this.f9825f = obj;
        return this;
    }

    /* renamed from: n */
    public C2333n1 m19153n(int i) {
        C2469f.m18566f(!this.f9830k);
        this.f9824e = i;
        return this;
    }
}
