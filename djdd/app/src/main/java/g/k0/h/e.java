package g.k0.h;

import g.k0.c;
import java.io.IOException;

/* compiled from: RouteException.java */
/* loaded from: classes.dex */
public final class e extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private IOException f11982a;

    /* renamed from: b  reason: collision with root package name */
    private IOException f11983b;

    public e(IOException iOException) {
        super(iOException);
        this.f11982a = iOException;
        this.f11983b = iOException;
    }

    public IOException a() {
        return this.f11982a;
    }

    public IOException b() {
        return this.f11983b;
    }

    public void a(IOException iOException) {
        c.a((Throwable) this.f11982a, (Throwable) iOException);
        this.f11983b = iOException;
    }
}
