package p446h;

import java.util.concurrent.TimeUnit;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.p450e.C7366e;
import p446h.p447i0.p451f.C7386h;

/* renamed from: h.k */
/* loaded from: classes2.dex */
public final class C7523k {

    /* renamed from: a */
    private final C7386h f30117a;

    public C7523k() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7523k(int i, long j, TimeUnit timeUnit) {
        this(new C7386h(C7366e.f29662a, i, j, timeUnit));
        C7261l.m1863e(timeUnit, "timeUnit");
    }

    public C7523k(C7386h c7386h) {
        C7261l.m1863e(c7386h, "delegate");
        this.f30117a = c7386h;
    }

    /* renamed from: a */
    public final C7386h m863a() {
        return this.f30117a;
    }
}
