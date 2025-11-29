package p063c.p118i.p119a.p120a;

import android.os.Looper;
import java.util.concurrent.TimeoutException;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2434h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.n1 */
/* loaded from: classes.dex */
public final class C2291n1 {

    /* renamed from: a */
    private final AbstractC2293b f9786a;

    /* renamed from: b */
    private final AbstractC2292a f9787b;

    /* renamed from: c */
    private final AbstractC2434h f9788c;

    /* renamed from: d */
    private final AbstractC2521y1 f9789d;

    /* renamed from: e */
    private int f9790e;

    /* renamed from: f */
    private Object f9791f;

    /* renamed from: g */
    private Looper f9792g;

    /* renamed from: h */
    private int f9793h;

    /* renamed from: i */
    private long f9794i = -9223372036854775807L;

    /* renamed from: j */
    private boolean f9795j = true;

    /* renamed from: k */
    private boolean f9796k;

    /* renamed from: l */
    private boolean f9797l;

    /* renamed from: m */
    private boolean f9798m;

    /* renamed from: n */
    private boolean f9799n;

    /* renamed from: c.i.a.a.n1$a */
    /* loaded from: classes.dex */
    public interface AbstractC2292a {
        /* renamed from: b */
        void mo8568b(C2291n1 c2291n1);
    }

    /* renamed from: c.i.a.a.n1$b */
    /* loaded from: classes.dex */
    public interface AbstractC2293b {
        /* renamed from: p */
        void mo7180p(int i, Object obj);
    }

    public C2291n1(AbstractC2292a abstractC2292a, AbstractC2293b abstractC2293b, AbstractC2521y1 abstractC2521y1, int i, AbstractC2434h abstractC2434h, Looper looper) {
        this.f9787b = abstractC2292a;
        this.f9786a = abstractC2293b;
        this.f9789d = abstractC2521y1;
        this.f9792g = looper;
        this.f9788c = abstractC2434h;
        this.f9793h = i;
    }

    /* renamed from: a */
    public synchronized boolean mo8554a(long j) {
        boolean z;
        C2427f.m11767f(this.f9796k);
        C2427f.m11767f(this.f9792g.getThread() != Thread.currentThread());
        long mo8925c = this.f9788c.mo8925c() + j;
        while (true) {
            z = this.f9798m;
            if (z || j <= 0) {
                break;
            }
            wait(j);
            j = mo8925c - this.f9788c.mo8925c();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
        return this.f9797l;
    }

    /* renamed from: b */
    public boolean mo8555b() {
        return this.f9795j;
    }

    /* renamed from: c */
    public Looper mo8556c() {
        return this.f9792g;
    }

    /* renamed from: d */
    public Object mo8557d() {
        return this.f9791f;
    }

    /* renamed from: e */
    public long mo8558e() {
        return this.f9794i;
    }

    /* renamed from: f */
    public AbstractC2293b mo8559f() {
        return this.f9786a;
    }

    /* renamed from: g */
    public AbstractC2521y1 mo8560g() {
        return this.f9789d;
    }

    /* renamed from: h */
    public int mo8561h() {
        return this.f9790e;
    }

    /* renamed from: i */
    public int mo8562i() {
        return this.f9793h;
    }

    /* renamed from: j */
    public synchronized boolean mo8563j() {
        return this.f9799n;
    }

    /* renamed from: k */
    public synchronized void mo8564k(boolean z) {
        this.f9797l = z | this.f9797l;
        this.f9798m = true;
        notifyAll();
    }

    /* renamed from: l */
    public C2291n1 mo8565l() {
        C2427f.m11767f(!this.f9796k);
        if (this.f9794i == -9223372036854775807L) {
            C2427f.m11762a(this.f9795j);
        }
        this.f9796k = true;
        this.f9787b.mo8568b(this);
        return this;
    }

    /* renamed from: m */
    public C2291n1 mo8566m(Object obj) {
        C2427f.m11767f(!this.f9796k);
        this.f9791f = obj;
        return this;
    }

    /* renamed from: n */
    public C2291n1 mo8567n(int i) {
        C2427f.m11767f(!this.f9796k);
        this.f9790e = i;
        return this;
    }
}
