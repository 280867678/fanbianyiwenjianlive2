package p054c.p055a.p057b;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: c.a.b.e */
/* loaded from: classes.dex */
public final class RouteException extends RuntimeException {

    /* renamed from: a */
    private static final Method f4493a;

    /* renamed from: b */
    private IOException f4494b;

    static {
        Method method;
        try {
            method = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            method = null;
        }
        f4493a = method;
    }

    public RouteException(IOException iOException) {
        super(iOException);
        this.f4494b = iOException;
    }

    /* renamed from: a */
    public IOException m21514a() {
        return this.f4494b;
    }

    /* renamed from: a */
    public void m21513a(IOException iOException) {
        m21512a(iOException, this.f4494b);
        this.f4494b = iOException;
    }

    /* renamed from: a */
    private void m21512a(IOException iOException, IOException iOException2) {
        Method method = f4493a;
        if (method != null) {
            try {
                method.invoke(iOException, iOException2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }
}
