package p451h.p452k0.p456f;

import java.io.IOException;
import p426f.C7430b;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.k0.f.j */
/* loaded from: classes2.dex */
public final class C7738j extends RuntimeException {

    /* renamed from: a */
    private IOException f30523a;

    /* renamed from: b */
    private final IOException f30524b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7738j(IOException iOException) {
        super(iOException);
        C7603l.m1980e(iOException, "firstConnectException");
        this.f30524b = iOException;
        this.f30523a = iOException;
    }

    /* renamed from: a */
    public final void m1362a(IOException iOException) {
        C7603l.m1980e(iOException, "e");
        C7430b.m2353a(this.f30524b, iOException);
        this.f30523a = iOException;
    }

    /* renamed from: b */
    public final IOException m1361b() {
        return this.f30524b;
    }

    /* renamed from: c */
    public final IOException m1360c() {
        return this.f30523a;
    }
}
