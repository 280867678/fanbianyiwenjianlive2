package p054c.p055a.p062g;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: c.a.g.d */
/* loaded from: classes.dex */
class OptionalMethod<T> {

    /* renamed from: a */
    private final Class<?> f4780a;

    /* renamed from: b */
    private final String f4781b;

    /* renamed from: c */
    private final Class[] f4782c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OptionalMethod(Class<?> cls, String str, Class... clsArr) {
        this.f4780a = cls;
        this.f4781b = str;
        this.f4782c = clsArr;
    }

    /* renamed from: a */
    public boolean m21239a(T t) {
        return m21241a(t.getClass()) != null;
    }

    /* renamed from: a */
    public Object m21238a(T t, Object... objArr) throws InvocationTargetException {
        Method a = m21241a(t.getClass());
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
    public Object m21237b(T t, Object... objArr) {
        try {
            return m21238a(t, objArr);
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
    public Object m21236c(T t, Object... objArr) throws InvocationTargetException {
        Method a = m21241a(t.getClass());
        if (a != null) {
            try {
                return a.invoke(t, objArr);
            } catch (IllegalAccessException e) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + a);
                assertionError.initCause(e);
                throw assertionError;
            }
        } else {
            throw new AssertionError("Method " + this.f4781b + " not supported for object " + t);
        }
    }

    /* renamed from: d */
    public Object m21235d(T t, Object... objArr) {
        try {
            return m21236c(t, objArr);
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
    private Method m21241a(Class<?> cls) {
        Class<?> cls2;
        String str = this.f4781b;
        if (str == null) {
            return null;
        }
        Method a = m21240a(cls, str, this.f4782c);
        if (a == null || (cls2 = this.f4780a) == null || cls2.isAssignableFrom(a.getReturnType())) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    private static Method m21240a(Class<?> cls, String str, Class[] clsArr) {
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
