package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractList;

/* loaded from: classes.dex */
public final class Throwables {
    @GwtIncompatible

    /* renamed from: a */
    public static final Object f24539a = m18942e();
    @GwtIncompatible

    /* renamed from: b */
    public static final Method f24540b;
    @GwtIncompatible

    /* renamed from: c */
    public static final Method f24541c;

    /* renamed from: com.google.common.base.Throwables$1 */
    /* loaded from: classes.dex */
    public final class C34871 extends AbstractList<StackTraceElement> {

        /* renamed from: a */
        public final /* synthetic */ Throwable f24542a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return ((Integer) Throwables.m18947b(Throwables.f24541c, Throwables.f24539a, this.f24542a)).intValue();
        }

        @Override // java.util.AbstractList, java.util.List
        public StackTraceElement get(int i) {
            return (StackTraceElement) Throwables.m18947b(Throwables.f24540b, Throwables.f24539a, this.f24542a, Integer.valueOf(i));
        }
    }

    static {
        Method method = null;
        f24540b = f24539a == null ? null : m18943d();
        if (f24539a != null) {
            method = m18941f();
        }
        f24541c = method;
    }

    @GwtIncompatible
    /* renamed from: d */
    public static Method m18943d() {
        return m18954a("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    @GwtIncompatible
    /* renamed from: e */
    public static Object m18942e() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", new Class[0]).invoke(null, new Object[0]);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    @GwtIncompatible
    /* renamed from: f */
    public static Method m18941f() {
        try {
            Method a = m18954a("getStackTraceDepth", Throwable.class);
            if (a == null) {
                return null;
            }
            a.invoke(m18942e(), new Throwable());
            return a;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    @GwtIncompatible
    @Deprecated
    /* renamed from: b */
    public static void m18949b(Throwable th) {
        if (th != null) {
            m18945c(th);
        }
    }

    @GwtIncompatible
    /* renamed from: c */
    public static <X extends Throwable> void m18944c(Throwable th, Class<X> cls) throws Throwable {
        Preconditions.m19035a(th);
        if (cls.isInstance(th)) {
            throw cls.cast(th);
        }
    }

    @GwtIncompatible
    @Deprecated
    /* renamed from: a */
    public static <X extends Throwable> void m18952a(Throwable th, Class<X> cls) throws Throwable {
        if (th != null) {
            m18944c(th, cls);
        }
    }

    @GwtIncompatible
    /* renamed from: b */
    public static <X extends Throwable> void m18948b(Throwable th, Class<X> cls) throws Throwable {
        m18952a(th, cls);
        m18949b(th);
    }

    @GwtIncompatible
    @Deprecated
    /* renamed from: a */
    public static RuntimeException m18953a(Throwable th) {
        m18945c(th);
        throw new RuntimeException(th);
    }

    @GwtIncompatible
    /* renamed from: b */
    public static Object m18947b(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            m18953a(e2.getCause());
            throw null;
        }
    }

    /* renamed from: c */
    public static void m18945c(Throwable th) {
        Preconditions.m19035a(th);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        } else if (th instanceof Error) {
            throw ((Error) th);
        }
    }

    @GwtIncompatible
    /* renamed from: a */
    public static Method m18954a(String str, Class<?>... clsArr) throws ThreadDeath {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }
}
