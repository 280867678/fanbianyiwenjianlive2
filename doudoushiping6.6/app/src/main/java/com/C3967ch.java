package com;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ۖۖۖۖۢۖۢۖۖۢۢۢۢۢۢۖۖۢۢۢۖۢۢۢۢۖۢۖۢۢ */
/* renamed from: com.ch */
/* loaded from: classes6.dex */
public final class C3967ch extends RuntimeException {

    /* renamed from: a */
    public static final Method f11651a;
    public IOException lastException;

    static {
        Method method;
        try {
            method = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            method = null;
        }
        f11651a = method;
    }

    public C3967ch(IOException iOException) {
        super(iOException);
        this.lastException = iOException;
    }

    public void addConnectException(IOException iOException) {
        IOException iOException2 = this.lastException;
        Method method = f11651a;
        if (method != null) {
            try {
                method.invoke(iOException, iOException2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        this.lastException = iOException;
    }

    public IOException getLastConnectException() {
        return this.lastException;
    }
}
