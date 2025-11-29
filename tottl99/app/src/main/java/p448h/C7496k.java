package p448h;

import java.util.concurrent.TimeUnit;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.p452e.C7339e;
import p448h.p449i0.p453f.C7359h;

/* renamed from: h.k */
/* loaded from: classes2.dex */
public final class C7496k {

    /* renamed from: a */
    private final C7359h f27268a;

    public C7496k() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7496k(int i, long j, TimeUnit timeUnit) {
        this(new C7359h(C7339e.f26813a, i, j, timeUnit));
        C7234l.m30617e(timeUnit, "timeUnit");
    }

    public C7496k(C7359h c7359h) {
        C7234l.m30617e(c7359h, "delegate");
        this.f27268a = c7359h;
    }

    /* renamed from: a */
    public final C7359h mo25803a() {
        return this.f27268a;
    }
}
