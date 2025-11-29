package com.blankj.utilcode.util;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ReflectUtils {

    /* renamed from: a */
    private final Class<?> f12410a;

    /* renamed from: b */
    private final Object f12411b;

    private ReflectUtils(Class<?> cls) {
        this(cls, cls);
    }

    private ReflectUtils(Class<?> cls, Object obj) {
        this.f12410a = cls;
        this.f12411b = obj;
    }

    /* renamed from: a */
    public static ReflectUtils m31233a(String str) throws ReflectException {
        return m31235a(m31209e(str));
    }

    /* renamed from: a */
    public static ReflectUtils m31232a(String str, ClassLoader classLoader) throws ReflectException {
        return m31235a(m31217b(str, classLoader));
    }

    /* renamed from: a */
    public static ReflectUtils m31235a(Class<?> cls) throws ReflectException {
        return new ReflectUtils(cls);
    }

    /* renamed from: a */
    public static ReflectUtils m31234a(Object obj) throws ReflectException {
        return new ReflectUtils(obj == null ? Object.class : obj.getClass(), obj);
    }

    /* renamed from: e */
    private static Class<?> m31209e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    private static Class<?> m31217b(String str, ClassLoader classLoader) {
        try {
            return Class.forName(str, true, classLoader);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: a */
    public ReflectUtils m31238a() {
        return m31222a(new Object[0]);
    }

    /* renamed from: a */
    public ReflectUtils m31222a(Object... objArr) {
        Constructor<?>[] declaredConstructors;
        Class<?>[] b = m31214b(objArr);
        try {
            return m31227a(m31213c().getDeclaredConstructor(b), objArr);
        } catch (NoSuchMethodException e) {
            ArrayList arrayList = new ArrayList();
            for (Constructor<?> constructor : m31213c().getDeclaredConstructors()) {
                if (m31223a(constructor.getParameterTypes(), b)) {
                    arrayList.add(constructor);
                }
            }
            if (!arrayList.isEmpty()) {
                m31224a((List<Constructor<?>>) arrayList);
                return m31227a(arrayList.get(0), objArr);
            }
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    private Class<?>[] m31214b(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? C1895a.class : obj.getClass();
        }
        return clsArr;
    }

    /* renamed from: a */
    private void m31224a(List<Constructor<?>> list) {
        Collections.sort(list, new Comparator<Constructor<?>>() { // from class: com.blankj.utilcode.util.ReflectUtils.1
            /* renamed from: a */
            public int compare(Constructor<?> constructor, Constructor<?> constructor2) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                Class<?>[] parameterTypes2 = constructor2.getParameterTypes();
                int length = parameterTypes.length;
                for (int i = 0; i < length; i++) {
                    if (!parameterTypes[i].equals(parameterTypes2[i])) {
                        return ReflectUtils.this.m31212c(parameterTypes[i]).isAssignableFrom(ReflectUtils.this.m31212c(parameterTypes2[i])) ? 1 : -1;
                    }
                }
                return 0;
            }
        });
    }

    /* renamed from: a */
    private ReflectUtils m31227a(Constructor<?> constructor, Object... objArr) {
        try {
            return new ReflectUtils(constructor.getDeclaringClass(), ((Constructor) m31228a((ReflectUtils) constructor)).newInstance(objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    public ReflectUtils m31218b(String str) {
        try {
            Field f = m31208f(str);
            return new ReflectUtils(f.getType(), f.get(this.f12411b));
        } catch (IllegalAccessException e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: a */
    public ReflectUtils m31231a(String str, Object obj) {
        try {
            m31208f(str).set(this.f12411b, m31219b(obj));
            return this;
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: f */
    private Field m31208f(String str) throws IllegalAccessException {
        Field g = m31207g(str);
        if ((g.getModifiers() & 16) == 16) {
            try {
                Field declaredField = Field.class.getDeclaredField("modifiers");
                declaredField.setAccessible(true);
                declaredField.setInt(g, g.getModifiers() & (-17));
            } catch (NoSuchFieldException unused) {
                g.setAccessible(true);
            }
        }
        return g;
    }

    /* renamed from: g */
    private Field m31207g(String str) {
        Class<?> c = m31213c();
        try {
            return (Field) m31228a((ReflectUtils) c.getField(str));
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) m31228a((ReflectUtils) c.getDeclaredField(str));
                } catch (NoSuchFieldException unused) {
                    c = c.getSuperclass();
                    if (c != null) {
                        throw new ReflectException(e);
                    }
                }
            } while (c != null);
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    private Object m31219b(Object obj) {
        return obj instanceof ReflectUtils ? ((ReflectUtils) obj).m31221b() : obj;
    }

    /* renamed from: c */
    public ReflectUtils m31211c(String str) throws ReflectException {
        return m31229a(str, new Object[0]);
    }

    /* renamed from: a */
    public ReflectUtils m31229a(String str, Object... objArr) throws ReflectException {
        Class<?>[] b = m31214b(objArr);
        try {
            try {
                return m31226a(m31230a(str, b), this.f12411b, objArr);
            } catch (NoSuchMethodException e) {
                throw new ReflectException(e);
            }
        } catch (NoSuchMethodException unused) {
            return m31226a(m31216b(str, b), this.f12411b, objArr);
        }
    }

    /* renamed from: a */
    private ReflectUtils m31226a(Method method, Object obj, Object... objArr) {
        try {
            m31228a((ReflectUtils) method);
            if (method.getReturnType() != Void.TYPE) {
                return m31234a(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return m31234a(obj);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: a */
    private Method m31230a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> c = m31213c();
        try {
            return c.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return c.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    c = c.getSuperclass();
                    if (c == null) {
                        throw new NoSuchMethodException();
                    }
                }
            } while (c == null);
            throw new NoSuchMethodException();
        }
    }

    /* renamed from: b */
    private Method m31216b(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Method[] methods;
        Method[] declaredMethods;
        Class<?> c = m31213c();
        ArrayList arrayList = new ArrayList();
        for (Method method : c.getMethods()) {
            if (m31225a(method, str, clsArr)) {
                arrayList.add(method);
            }
        }
        if (!arrayList.isEmpty()) {
            m31215b((List<Method>) arrayList);
            return arrayList.get(0);
        }
        do {
            for (Method method2 : c.getDeclaredMethods()) {
                if (m31225a(method2, str, clsArr)) {
                    arrayList.add(method2);
                }
            }
            if (!arrayList.isEmpty()) {
                m31215b((List<Method>) arrayList);
                return arrayList.get(0);
            }
            c = c.getSuperclass();
        } while (c != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + m31213c() + ".");
    }

    /* renamed from: b */
    private void m31215b(List<Method> list) {
        Collections.sort(list, new Comparator<Method>() { // from class: com.blankj.utilcode.util.ReflectUtils.2
            /* renamed from: a */
            public int compare(Method method, Method method2) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] parameterTypes2 = method2.getParameterTypes();
                int length = parameterTypes.length;
                for (int i = 0; i < length; i++) {
                    if (!parameterTypes[i].equals(parameterTypes2[i])) {
                        return ReflectUtils.this.m31212c(parameterTypes[i]).isAssignableFrom(ReflectUtils.this.m31212c(parameterTypes2[i])) ? 1 : -1;
                    }
                }
                return 0;
            }
        });
    }

    /* renamed from: a */
    private boolean m31225a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && m31223a(method.getParameterTypes(), clsArr);
    }

    /* renamed from: a */
    private boolean m31223a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (!(clsArr2[i] == C1895a.class || m31212c(clsArr[i]).isAssignableFrom(m31212c(clsArr2[i])))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private <T extends AccessibleObject> T m31228a(T t) {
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

    /* renamed from: b */
    public <P> P m31220b(Class<P> cls) {
        final boolean z = this.f12411b instanceof Map;
        return (P) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.blankj.utilcode.util.ReflectUtils.3
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                String name = method.getName();
                try {
                    return ReflectUtils.m31234a(ReflectUtils.this.f12411b).m31229a(name, objArr).m31221b();
                } catch (ReflectException e) {
                    if (z) {
                        Map map = (Map) ReflectUtils.this.f12411b;
                        int length = objArr == null ? 0 : objArr.length;
                        if (length == 0 && name.startsWith("get")) {
                            return map.get(ReflectUtils.m31206h(name.substring(3)));
                        }
                        if (length == 0 && name.startsWith("is")) {
                            return map.get(ReflectUtils.m31206h(name.substring(2)));
                        }
                        if (length == 1 && name.startsWith("set")) {
                            map.put(ReflectUtils.m31206h(name.substring(3)), objArr[0]);
                            return null;
                        }
                    }
                    throw e;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static String m31206h(String str) {
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            return str.toLowerCase();
        }
        return str.substring(0, 1).toLowerCase() + str.substring(1);
    }

    /* renamed from: c */
    private Class<?> m31213c() {
        return this.f12410a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public Class<?> m31212c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        if (cls.isPrimitive()) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            if (Short.TYPE == cls) {
                return Short.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Void.TYPE == cls) {
                return Void.class;
            }
        }
        return cls;
    }

    /* renamed from: b */
    public <T> T m31221b() {
        return (T) this.f12411b;
    }

    public int hashCode() {
        return this.f12411b.hashCode();
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectUtils) && this.f12411b.equals(((ReflectUtils) obj).m31221b());
    }

    public String toString() {
        return this.f12411b.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.ReflectUtils$a */
    /* loaded from: classes.dex */
    public static class C1895a {
        private C1895a() {
        }
    }

    /* loaded from: classes.dex */
    public static class ReflectException extends RuntimeException {
        private static final long serialVersionUID = 858774075258496016L;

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
}
