package okhttp3.internal.p532g;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: okhttp3.internal.g.e */
/* loaded from: classes3.dex */
class C20074e<T> {

    /* renamed from: a */
    private final Class<?> f61861a;

    /* renamed from: b */
    private final String f61862b;

    /* renamed from: c */
    private final Class[] f61863c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20074e(Class<?> cls, String str, Class... clsArr) {
        this.f61861a = cls;
        this.f61862b = str;
        this.f61863c = clsArr;
    }

    /* renamed from: a */
    public boolean m8156a(T t) {
        return m8158a(t.getClass()) != null;
    }

    /* renamed from: a */
    public Object m8155a(T t, Object... objArr) throws InvocationTargetException {
        Method a = m8158a(t.getClass());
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
    public Object m8154b(T t, Object... objArr) {
        try {
            return m8155a(t, objArr);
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
    public Object m8153c(T t, Object... objArr) throws InvocationTargetException {
        Method a = m8158a(t.getClass());
        if (a != null) {
            try {
                return a.invoke(t, objArr);
            } catch (IllegalAccessException e) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + a);
                assertionError.initCause(e);
                throw assertionError;
            }
        } else {
            throw new AssertionError("Method " + this.f61862b + " not supported for object " + t);
        }
    }

    /* renamed from: d */
    public Object m8152d(T t, Object... objArr) {
        try {
            return m8153c(t, objArr);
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
    private Method m8158a(Class<?> cls) {
        Class<?> cls2;
        String str = this.f61862b;
        if (str == null) {
            return null;
        }
        Method a = m8157a(cls, str, this.f61863c);
        if (a == null || (cls2 = this.f61861a) == null || cls2.isAssignableFrom(a.getReturnType())) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    private static Method m8157a(Class<?> cls, String str, Class[] clsArr) {
        Method method;
        try {
            method = cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
        }
        try {
            if ((method.getModifiers() & 1) != 0) {
                return method;
            }
            return null;
        } catch (NoSuchMethodException unused2) {
            return method;
        }
    }
}
