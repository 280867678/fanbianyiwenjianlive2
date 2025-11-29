package com;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ۢۖۢۖۖۖۖۖۢۢۢۢۢۢۢۢۖۢۖۖۢۢۖۢۢۢۢۖۖۢ */
/* renamed from: com.jM */
/* loaded from: classes6.dex */
public class C7720jM<T> {

    /* renamed from: a */
    public final Class<?> f25666a;

    /* renamed from: b */
    public final String f25667b;

    /* renamed from: c */
    public final Class[] f25668c;

    public C7720jM(Class<?> cls, String str, Class... clsArr) {
        this.f25666a = cls;
        this.f25667b = str;
        this.f25668c = clsArr;
    }

    /* renamed from: a */
    public Object m44012a(T t, Object... objArr) {
        Method a = m44013a(t.getClass());
        if (a != null) {
            try {
                return a.invoke(t, objArr);
            } catch (IllegalAccessException e) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + a);
                assertionError.initCause(e);
                throw assertionError;
            }
        } else {
            StringBuilder a2 = C7565hQ.m44562a("Method ");
            a2.append(this.f25667b);
            a2.append(" not supported for object ");
            a2.append(t);
            throw new AssertionError(a2.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0011, code lost:
        if ((r4.getModifiers() & 1) == 0) goto L9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.reflect.Method m44013a(java.lang.Class<?> r4) {
        /*
            r3 = this;
            java.lang.String r0 = r3.f25667b
            r1 = 0
            if (r0 == 0) goto L26
            java.lang.Class[] r2 = r3.f25668c
            java.lang.reflect.Method r4 = r4.getMethod(r0, r2)     // Catch: java.lang.NoSuchMethodException -> L13
            int r0 = r4.getModifiers()     // Catch: java.lang.NoSuchMethodException -> L14
            r0 = r0 & 1
            if (r0 != 0) goto L14
        L13:
            r4 = r1
        L14:
            if (r4 == 0) goto L25
            java.lang.Class<?> r0 = r3.f25666a
            if (r0 == 0) goto L25
            java.lang.Class r2 = r4.getReturnType()
            boolean r0 = r0.isAssignableFrom(r2)
            if (r0 != 0) goto L25
            goto L26
        L25:
            r1 = r4
        L26:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C7720jM.m44013a(java.lang.Class):java.lang.reflect.Method");
    }

    /* renamed from: b */
    public Object m44011b(T t, Object... objArr) {
        try {
            Method a = m44013a(t.getClass());
            if (a != null) {
                try {
                } catch (IllegalAccessException unused) {
                    return null;
                }
            }
            return a.invoke(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* renamed from: c */
    public Object m44010c(T t, Object... objArr) {
        try {
            return m44012a(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }
}
