package p446h.p447i0.p450e;

import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.i0.e.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7362a {

    /* renamed from: a */
    private C7365d f29649a;

    /* renamed from: b */
    private long f29650b;

    /* renamed from: c */
    private final String f29651c;

    /* renamed from: d */
    private final boolean f29652d;

    public AbstractC7362a(String str, boolean z) {
        C7261l.m1863e(str, "name");
        this.f29651c = str;
        this.f29652d = z;
        this.f29650b = -1L;
    }

    public /* synthetic */ AbstractC7362a(String str, boolean z, int i, C7256g c7256g) {
        this(str, (i & 2) != 0 ? true : z);
    }

    /* renamed from: a */
    public final boolean m1410a() {
        return this.f29652d;
    }

    /* renamed from: b */
    public final String m1409b() {
        return this.f29651c;
    }

    /* renamed from: c */
    public final long m1408c() {
        return this.f29650b;
    }

    /* renamed from: d */
    public final C7365d m1407d() {
        return this.f29649a;
    }

    /* renamed from: e */
    public final void m1406e(C7365d c7365d) {
        C7261l.m1863e(c7365d, "queue");
        C7365d c7365d2 = this.f29649a;
        if (c7365d2 == c7365d) {
            return;
        }
        if (!(c7365d2 == null)) {
            throw new IllegalStateException("task is in multiple queues".toString());
        }
        this.f29649a = c7365d;
    }

    /* renamed from: f */
    public abstract long mo1081f();

    /* renamed from: g */
    public final void m1405g(long j) {
        this.f29650b = j;
    }

    public String toString() {
        return this.f29651c;
    }
}
