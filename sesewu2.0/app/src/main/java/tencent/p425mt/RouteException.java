package tencent.p425mt;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import tencent.p363kt.C3002e;

/* renamed from: tencent.mt.i */
/* loaded from: classes.dex */
public final class RouteException extends RuntimeException {
    private IOException firstException;
    private IOException lastException;

    public RouteException(IOException iOException) {
        super(iOException);
        this.firstException = iOException;
        this.lastException = iOException;
    }

    /* renamed from: a */
    public void m6954a(IOException iOException) {
        IOException iOException2 = this.firstException;
        Method method = C3002e.f12984j;
        if (method != null) {
            try {
                method.invoke(iOException2, iOException);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        this.lastException = iOException;
    }

    /* renamed from: b */
    public IOException m6953b() {
        return this.firstException;
    }

    /* renamed from: c */
    public IOException m6952c() {
        return this.lastException;
    }
}
