package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.internal.Util;

/* loaded from: classes3.dex */
public final class RouteException extends RuntimeException {

    /* renamed from: a */
    public IOException f41832a;

    /* renamed from: b */
    public IOException f41833b;

    public RouteException(IOException iOException) {
        super(iOException);
        this.f41832a = iOException;
        this.f41833b = iOException;
    }

    /* renamed from: a */
    public void m2917a(IOException iOException) {
        Util.m3059a(this.f41832a, iOException);
        this.f41833b = iOException;
    }

    /* renamed from: b */
    public IOException m2916b() {
        return this.f41832a;
    }

    /* renamed from: c */
    public IOException m2915c() {
        return this.f41833b;
    }
}
