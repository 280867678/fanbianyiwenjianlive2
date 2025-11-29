package p446h.p447i0.p451f;

import java.io.IOException;
import p421f.C7088b;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.i0.f.j */
/* loaded from: classes2.dex */
public final class C7390j extends RuntimeException {

    /* renamed from: a */
    private IOException f29760a;

    /* renamed from: b */
    private final IOException f29761b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7390j(IOException iOException) {
        super(iOException);
        C7261l.m1863e(iOException, "firstConnectException");
        this.f29761b = iOException;
        this.f29760a = iOException;
    }

    /* renamed from: a */
    public final void m1263a(IOException iOException) {
        C7261l.m1863e(iOException, "e");
        C7088b.m2224a(this.f29761b, iOException);
        this.f29760a = iOException;
    }

    /* renamed from: b */
    public final IOException m1262b() {
        return this.f29761b;
    }

    /* renamed from: c */
    public final IOException m1261c() {
        return this.f29760a;
    }
}
