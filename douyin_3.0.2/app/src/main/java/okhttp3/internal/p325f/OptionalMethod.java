package okhttp3.internal.p325f;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: okhttp3.internal.f.e */
/* loaded from: classes2.dex */
class OptionalMethod<T> {

    /* renamed from: a */
    private final Class<?> f33394a;

    /* renamed from: b */
    private final String f33395b;

    /* renamed from: c */
    private final Class[] f33396c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OptionalMethod(Class<?> cls, String str, Class... clsArr) {
        this.f33394a = cls;
        this.f33395b = str;
        this.f33396c = clsArr;
    }

    /* renamed from: a */
    public boolean m1468a(T t) {
        return m1470a(t.getClass()) != null;
    }

    /* renamed from: a */
    public Object m1467a(T t, Object... objArr) throws InvocationTargetException {
        Method a = m1470a(t.getClass());
        if (a == null) {
            return null;
        }
        try {
            return a.invoke(t, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public Object m1466b(T t, Object... objArr) {
        try {
            return m1467a(t, objArr);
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
    public Object m1465c(T t, Object... objArr) throws InvocationTargetException {
        Method a = m1470a(t.getClass());
        if (a != null) {
            try {
                return a.invoke(t, objArr);
            } catch (IllegalAccessException e) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + a);
                assertionError.initCause(e);
                throw assertionError;
            }
        } else {
            throw new AssertionError("Method " + this.f33395b + " not supported for object " + t);
        }
    }

    /* renamed from: d */
    public Object m1464d(T t, Object... objArr) {
        try {
            return m1465c(t, objArr);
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

    /* renamed from: a */
    private Method m1470a(Class<?> cls) {
        Class<?> cls2;
        String str = this.f33395b;
        if (str == null) {
            return null;
        }
        Method a = m1469a(cls, str, this.f33396c);
        if (a == null || (cls2 = this.f33394a) == null || cls2.isAssignableFrom(a.getReturnType())) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    private static Method m1469a(Class<?> cls, String str, Class[] clsArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
                return method;
            } catch (NoSuchMethodException unused) {
                return method;
            }
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }
}
