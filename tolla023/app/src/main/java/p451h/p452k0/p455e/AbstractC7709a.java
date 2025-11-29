package p451h.p452k0.p455e;

import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.k0.e.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7709a {

    /* renamed from: a */
    private C7712d f30409a;

    /* renamed from: b */
    private long f30410b;

    /* renamed from: c */
    private final String f30411c;

    /* renamed from: d */
    private final boolean f30412d;

    public AbstractC7709a(String str, boolean z) {
        C7603l.m1980e(str, "name");
        this.f30411c = str;
        this.f30412d = z;
        this.f30410b = -1L;
    }

    public /* synthetic */ AbstractC7709a(String str, boolean z, int i, C7598g c7598g) {
        this(str, (i & 2) != 0 ? true : z);
    }

    /* renamed from: a */
    public final boolean m1512a() {
        return this.f30412d;
    }

    /* renamed from: b */
    public final String m1511b() {
        return this.f30411c;
    }

    /* renamed from: c */
    public final long m1510c() {
        return this.f30410b;
    }

    /* renamed from: d */
    public final C7712d m1509d() {
        return this.f30409a;
    }

    /* renamed from: e */
    public final void m1508e(C7712d c7712d) {
        C7603l.m1980e(c7712d, "queue");
        C7712d c7712d2 = this.f30409a;
        if (c7712d2 == c7712d) {
            return;
        }
        if (!(c7712d2 == null)) {
            throw new IllegalStateException("task is in multiple queues".toString());
        }
        this.f30409a = c7712d;
    }

    /* renamed from: f */
    public abstract long mo932f();

    /* renamed from: g */
    public final void m1507g(long j) {
        this.f30410b = j;
    }

    public String toString() {
        return this.f30411c;
    }
}
