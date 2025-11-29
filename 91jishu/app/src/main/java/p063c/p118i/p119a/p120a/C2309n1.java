package p063c.p118i.p119a.p120a;

import android.os.Looper;
import java.util.concurrent.TimeoutException;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2452h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.n1 */
/* loaded from: classes.dex */
public final class C2309n1 {

    /* renamed from: a */
    private final AbstractC2311b f9792a;

    /* renamed from: b */
    private final AbstractC2310a f9793b;

    /* renamed from: c */
    private final AbstractC2452h f9794c;

    /* renamed from: d */
    private final AbstractC2539y1 f9795d;

    /* renamed from: e */
    private int f9796e;

    /* renamed from: f */
    private Object f9797f;

    /* renamed from: g */
    private Looper f9798g;

    /* renamed from: h */
    private int f9799h;

    /* renamed from: i */
    private long f9800i = -9223372036854775807L;

    /* renamed from: j */
    private boolean f9801j = true;

    /* renamed from: k */
    private boolean f9802k;

    /* renamed from: l */
    private boolean f9803l;

    /* renamed from: m */
    private boolean f9804m;

    /* renamed from: n */
    private boolean f9805n;

    /* renamed from: c.i.a.a.n1$a */
    /* loaded from: classes.dex */
    public interface AbstractC2310a {
        /* renamed from: b */
        void mo17128b(C2309n1 c2309n1);
    }

    /* renamed from: c.i.a.a.n1$b */
    /* loaded from: classes.dex */
    public interface AbstractC2311b {
        /* renamed from: p */
        void mo10842p(int i, Object obj);
    }

    public C2309n1(AbstractC2310a abstractC2310a, AbstractC2311b abstractC2311b, AbstractC2539y1 abstractC2539y1, int i, AbstractC2452h abstractC2452h, Looper looper) {
        this.f9793b = abstractC2310a;
        this.f9792a = abstractC2311b;
        this.f9795d = abstractC2539y1;
        this.f9798g = looper;
        this.f9794c = abstractC2452h;
        this.f9799h = i;
    }

    /* renamed from: a */
    public synchronized boolean m18159a(long j) {
        boolean z;
        C2445f.m17559f(this.f9802k);
        C2445f.m17559f(this.f9798g.getThread() != Thread.currentThread());
        long mo17509c = this.f9794c.mo17509c() + j;
        while (true) {
            z = this.f9804m;
            if (z || j <= 0) {
                break;
            }
            wait(j);
            j = mo17509c - this.f9794c.mo17509c();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
        return this.f9803l;
    }

    /* renamed from: b */
    public boolean m18158b() {
        return this.f9801j;
    }

    /* renamed from: c */
    public Looper m18157c() {
        return this.f9798g;
    }

    /* renamed from: d */
    public Object m18156d() {
        return this.f9797f;
    }

    /* renamed from: e */
    public long m18155e() {
        return this.f9800i;
    }

    /* renamed from: f */
    public AbstractC2311b m18154f() {
        return this.f9792a;
    }

    /* renamed from: g */
    public AbstractC2539y1 m18153g() {
        return this.f9795d;
    }

    /* renamed from: h */
    public int m18152h() {
        return this.f9796e;
    }

    /* renamed from: i */
    public int m18151i() {
        return this.f9799h;
    }

    /* renamed from: j */
    public synchronized boolean m18150j() {
        return this.f9805n;
    }

    /* renamed from: k */
    public synchronized void m18149k(boolean z) {
        this.f9803l = z | this.f9803l;
        this.f9804m = true;
        notifyAll();
    }

    /* renamed from: l */
    public C2309n1 m18148l() {
        C2445f.m17559f(!this.f9802k);
        if (this.f9800i == -9223372036854775807L) {
            C2445f.m17564a(this.f9801j);
        }
        this.f9802k = true;
        this.f9793b.mo17128b(this);
        return this;
    }

    /* renamed from: m */
    public C2309n1 m18147m(Object obj) {
        C2445f.m17559f(!this.f9802k);
        this.f9797f = obj;
        return this;
    }

    /* renamed from: n */
    public C2309n1 m18146n(int i) {
        C2445f.m17559f(!this.f9802k);
        this.f9796e = i;
        return this;
    }
}
