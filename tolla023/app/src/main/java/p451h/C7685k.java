package p451h;

import java.util.concurrent.TimeUnit;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.p455e.C7713e;
import p451h.p452k0.p456f.C7734h;

/* renamed from: h.k */
/* loaded from: classes2.dex */
public final class C7685k {

    /* renamed from: a */
    private final C7734h f30312a;

    public C7685k() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7685k(int i, long j, TimeUnit timeUnit) {
        this(new C7734h(C7713e.f30422a, i, j, timeUnit));
        C7603l.m1980e(timeUnit, "timeUnit");
    }

    public C7685k(C7734h c7734h) {
        C7603l.m1980e(c7734h, "delegate");
        this.f30312a = c7734h;
    }

    /* renamed from: a */
    public final C7734h m1647a() {
        return this.f30312a;
    }
}
