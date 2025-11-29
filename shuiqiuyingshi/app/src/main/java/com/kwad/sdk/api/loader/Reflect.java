package com.kwad.sdk.api.loader;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes6.dex */
public final class Reflect {

    /* renamed from: a  reason: collision with root package name */
    final Object f3050a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f3051b;

    /* loaded from: classes6.dex */
    public static class ReflectException extends RuntimeException {
        private static final long serialVersionUID = -6213149635297151442L;

        public ReflectException() {
        }

        public ReflectException(String str) {
            super(str);
        }

        public ReflectException(String str, Throwable th) {
            super(str, th);
        }

        public ReflectException(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final Method f3052a;

        /* renamed from: b  reason: collision with root package name */
        private static final Method f3053b;
        private static final Method c;
        private static final Method d;
        private static final Method e;
        private static final Method f;
        private static final Method g;
        private static final Method h;
        private static final Method i;
        private static final Method j;
        private static final Method k;
        private static final Method l;
        private static final Method m;
        private static final Method n;

        static {
            try {
                f3052a = Class.class.getDeclaredMethod("forName", String.class);
                f3053b = Class.class.getDeclaredMethod("forName", String.class, Boolean.TYPE, ClassLoader.class);
                c = Class.class.getDeclaredMethod("getDeclaredField", String.class);
                d = Class.class.getDeclaredMethod("getDeclaredFields", new Class[0]);
                e = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                f = Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]);
                g = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
                h = Class.class.getDeclaredMethod("getDeclaredConstructors", new Class[0]);
                i = Class.class.getDeclaredMethod("getField", String.class);
                j = Class.class.getDeclaredMethod("getFields", new Class[0]);
                k = Class.class.getDeclaredMethod("getMethod", String.class, Class[].class);
                l = Class.class.getDeclaredMethod("getMethods", new Class[0]);
                m = Class.class.getDeclaredMethod("getConstructor", Class[].class);
                n = Class.class.getDeclaredMethod("getConstructors", new Class[0]);
            } catch (NoSuchMethodException e2) {
                throw new ReflectException(e2);
            }
        }

        static Class a(String str) {
            try {
                return (Class) f3052a.invoke(null, str);
            } catch (Exception e2) {
                ClassNotFoundException classNotFoundException = new ClassNotFoundException();
                classNotFoundException.initCause(e2);
                throw classNotFoundException;
            }
        }

        static Constructor a(Class cls, Class<?>... clsArr) {
            try {
                return (Constructor) g.invoke(cls, clsArr);
            } catch (Exception e2) {
                NoSuchMethodException noSuchMethodException = new NoSuchMethodException();
                noSuchMethodException.initCause(e2);
                throw noSuchMethodException;
            }
        }

        static Field a(Class cls, String str) {
            try {
                return (Field) c.invoke(cls, str);
            } catch (Exception e2) {
                NoSuchFieldException noSuchFieldException = new NoSuchFieldException();
                noSuchFieldException.initCause(e2);
                throw noSuchFieldException;
            }
        }

        static Method a(Class cls, String str, Class<?>... clsArr) {
            try {
                return (Method) e.invoke(cls, str, clsArr);
            } catch (Exception e2) {
                NoSuchMethodException noSuchMethodException = new NoSuchMethodException();
                noSuchMethodException.initCause(e2);
                throw noSuchMethodException;
            }
        }

        static Method[] a(Class cls) {
            try {
                return (Method[]) f.invoke(cls, new Object[0]);
            } catch (Exception e2) {
                throw new ReflectException(e2);
            }
        }

        static Field b(Class cls, String str) {
            try {
                return (Field) i.invoke(cls, str);
            } catch (Exception e2) {
                NoSuchFieldException noSuchFieldException = new NoSuchFieldException();
                noSuchFieldException.initCause(e2);
                throw noSuchFieldException;
            }
        }

        static Method b(Class cls, String str, Class<?>... clsArr) {
            try {
                return (Method) k.invoke(cls, str, clsArr);
            } catch (Exception e2) {
                NoSuchMethodException noSuchMethodException = new NoSuchMethodException();
                noSuchMethodException.initCause(e2);
                throw noSuchMethodException;
            }
        }

        static Method[] b(Class cls) {
            try {
                return (Method[]) l.invoke(cls, new Object[0]);
            } catch (Exception e2) {
                throw new ReflectException(e2);
            }
        }

        static Constructor[] c(Class cls) {
            try {
                return (Constructor[]) h.invoke(cls, new Object[0]);
            } catch (Exception e2) {
                throw new ReflectException(e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b {
        private b() {
        }
    }

    private Reflect(Class<?> cls) {
        this(cls, cls);
    }

    private Reflect(Class<?> cls, Object obj) {
        this.f3051b = cls;
        this.f3050a = obj;
    }

    public static Reflect a(Class<?> cls) {
        return new Reflect(cls);
    }

    private static Reflect a(Class<?> cls, Object obj) {
        return new Reflect(cls, obj);
    }

    public static Reflect a(Object obj) {
        return new Reflect(obj == null ? Object.class : obj.getClass(), obj);
    }

    private static Reflect a(Constructor<?> constructor, Object... objArr) {
        try {
            return a(constructor.getDeclaringClass(), ((Constructor) a(constructor)).newInstance(objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    private static Reflect a(Method method, Object obj, Object... objArr) {
        try {
            a(method);
            if (method.getReturnType() != Void.TYPE) {
                return a(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return a(obj);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    private static <T extends AccessibleObject> T a(T t) {
        if (t == null) {
            return null;
        }
        if (t instanceof Member) {
            Member member = (Member) t;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return t;
            }
        }
        if (!t.isAccessible()) {
            t.setAccessible(true);
        }
        return t;
    }

    private Method a(String str, Class<?>[] clsArr) {
        Class<?> cls = this.f3051b;
        try {
            return a.b(cls, str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return a.a(cls, str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    cls = cls.getSuperclass();
                    if (cls != null) {
                        throw new NoSuchMethodException();
                    }
                }
            } while (cls != null);
            throw new NoSuchMethodException();
        }
    }

    private static boolean a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && a(method.getParameterTypes(), clsArr);
    }

    private static boolean a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length == clsArr2.length) {
            for (int i = 0; i < clsArr2.length; i++) {
                if (clsArr2[i] != b.class && !b(clsArr[i]).isAssignableFrom(b(clsArr2[i]))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private static Class<?> b(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return cls.isPrimitive() ? Boolean.TYPE == cls ? Boolean.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : Byte.TYPE == cls ? Byte.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Character.TYPE == cls ? Character.class : Void.TYPE == cls ? Void.class : cls : cls;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Class<?> c(String str) {
        try {
            return a.a(str);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    private Reflect d(String str) {
        try {
            Field e = e(str);
            return a(e.getType(), e.get(this.f3050a));
        } catch (Exception e2) {
            throw new ReflectException(e2);
        }
    }

    private Field e(String str) {
        Class<?> cls = this.f3051b;
        try {
            return (Field) a(a.b(cls, str));
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) a(a.a(cls, str));
                } catch (NoSuchFieldException unused) {
                    cls = cls.getSuperclass();
                    if (cls != null) {
                        throw new ReflectException(e);
                    }
                }
            } while (cls != null);
            throw new ReflectException(e);
        }
    }

    public final Reflect a(String str, Object obj) {
        try {
            Field e = e(str);
            if ((e.getModifiers() & 16) == 16) {
                try {
                    Field a2 = a.a(Field.class, "modifiers");
                    a2.setAccessible(true);
                    a2.setInt(e, e.getModifiers() & (-17));
                } catch (NoSuchFieldException unused) {
                }
            }
            Object obj2 = this.f3050a;
            if (obj instanceof Reflect) {
                obj = ((Reflect) obj).f3050a;
            }
            e.set(obj2, obj);
            return this;
        } catch (Exception e2) {
            throw new ReflectException(e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
        r1 = com.kwad.sdk.api.loader.Reflect.a.a(r0);
        r2 = r1.length;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0028, code lost:
        if (r4 >= r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
        r5 = r1[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
        if (a(r5, r8, r9) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
        r0 = r0.getSuperclass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
        throw new java.lang.NoSuchMethodException("No similar method " + r8 + " with params " + java.util.Arrays.toString(r9) + " could be found on type " + r7.f3051b + com.alibaba.android.arouter.utils.Consts.DOT);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Reflect a(String str, Class<?>[] clsArr, Object... objArr) {
        Method method;
        try {
            try {
                return a(a(str, clsArr), this.f3050a, objArr);
            } catch (NoSuchMethodException unused) {
                Class<?> cls = this.f3051b;
                Method[] b2 = a.b(cls);
                int length = b2.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        method = b2[i];
                        if (a(method, str, clsArr)) {
                            break;
                        }
                        i++;
                    }
                }
                return a(method, this.f3050a, objArr);
            }
        } catch (NoSuchMethodException e) {
            throw new ReflectException(e);
        }
    }

    public final Reflect a(Class<?>[] clsArr, Object... objArr) {
        Constructor[] c;
        try {
            return a(a.a(this.f3051b, clsArr), objArr);
        } catch (NoSuchMethodException e) {
            for (Constructor constructor : a.c(this.f3051b)) {
                if (a(constructor.getParameterTypes(), clsArr)) {
                    return a(constructor, objArr);
                }
            }
            throw new ReflectException(e);
        }
    }

    public final <T> T a(String str) {
        return (T) d(str).f3050a;
    }

    public final Reflect b(String str) {
        return a(str, new Class[0], new Object[0]);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Reflect) {
            return this.f3050a.equals(((Reflect) obj).f3050a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3050a.hashCode();
    }

    public final String toString() {
        return String.valueOf(this.f3050a);
    }
}
