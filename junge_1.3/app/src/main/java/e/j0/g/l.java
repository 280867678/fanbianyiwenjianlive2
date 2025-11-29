package e.j0.g;

import d.j.b.d;
import java.io.IOException;

/* loaded from: classes.dex */
public final class l extends RuntimeException {

    /* renamed from: b  reason: collision with root package name */
    public IOException f3124b;

    /* renamed from: c  reason: collision with root package name */
    public final IOException f3125c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(IOException iOException) {
        super(iOException);
        d.d(iOException, "firstConnectException");
        this.f3125c = iOException;
        this.f3124b = iOException;
    }
}
