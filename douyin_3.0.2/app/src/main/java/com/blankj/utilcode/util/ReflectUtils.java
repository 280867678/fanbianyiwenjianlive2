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
    private final Class<?> f10832a;

    /* renamed from: b */
    private final Object f10833b;

    private ReflectUtils(Class<?> cls) {
        this(cls, cls);
    }

    private ReflectUtils(Class<?> cls, Object obj) {
        this.f10832a = cls;
        this.f10833b = obj;
    }

    /* renamed from: a */
    public static ReflectUtils m27527a(String str) throws ReflectException {
        return m27529a(m27503e(str));
    }

    /* renamed from: a */
    public static ReflectUtils m27526a(String str, ClassLoader classLoader) throws ReflectException {
        return m27529a(m27511b(str, classLoader));
    }

    /* renamed from: a */
    public static ReflectUtils m27529a(Class<?> cls) throws ReflectException {
        return new ReflectUtils(cls);
    }

    /* renamed from: a */
    public static ReflectUtils m27528a(Object obj) throws ReflectException {
        return new ReflectUtils(obj == null ? Object.class : obj.getClass(), obj);
    }

    /* renamed from: e */
    private static Class<?> m27503e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    private static Class<?> m27511b(String str, ClassLoader classLoader) {
        try {
            return Class.forName(str, true, classLoader);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: a */
    public ReflectUtils m27532a() {
        return m27516a(new Object[0]);
    }

    /* renamed from: a */
    public ReflectUtils m27516a(Object... objArr) {
        Constructor<?>[] declaredConstructors;
        Class<?>[] b = m27508b(objArr);
        try {
            return m27521a(m27507c().getDeclaredConstructor(b), objArr);
        } catch (NoSuchMethodException e) {
            ArrayList arrayList = new ArrayList();
            for (Constructor<?> constructor : m27507c().getDeclaredConstructors()) {
                if (m27517a(constructor.getParameterTypes(), b)) {
                    arrayList.add(constructor);
                }
            }
            if (!arrayList.isEmpty()) {
                m27518a((List<Constructor<?>>) arrayList);
                return m27521a(arrayList.get(0), objArr);
            }
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    private Class<?>[] m27508b(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? C1664a.class : obj.getClass();
        }
        return clsArr;
    }

    /* renamed from: a */
    private void m27518a(List<Constructor<?>> list) {
        Collections.sort(list, new Comparator<Constructor<?>>() { // from class: com.blankj.utilcode.util.ReflectUtils.1
            /* renamed from: a */
            public int compare(Constructor<?> constructor, Constructor<?> constructor2) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                Class<?>[] parameterTypes2 = constructor2.getParameterTypes();
                int length = parameterTypes.length;
                for (int i = 0; i < length; i++) {
                    if (!parameterTypes[i].equals(parameterTypes2[i])) {
                        return ReflectUtils.this.m27506c(parameterTypes[i]).isAssignableFrom(ReflectUtils.this.m27506c(parameterTypes2[i])) ? 1 : -1;
                    }
                }
                return 0;
            }
        });
    }

    /* renamed from: a */
    private ReflectUtils m27521a(Constructor<?> constructor, Object... objArr) {
        try {
            return new ReflectUtils(constructor.getDeclaringClass(), ((Constructor) m27522a((ReflectUtils) constructor)).newInstance(objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    public ReflectUtils m27512b(String str) {
        try {
            Field f = m27502f(str);
            return new ReflectUtils(f.getType(), f.get(this.f10833b));
        } catch (IllegalAccessException e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: a */
    public ReflectUtils m27525a(String str, Object obj) {
        try {
            m27502f(str).set(this.f10833b, m27513b(obj));
            return this;
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: f */
    private Field m27502f(String str) throws IllegalAccessException {
        Field g = m27501g(str);
        if ((g.getModifiers() & 16) == 16) {
            try {
                Field declaredField = Field.class.getDeclaredField("modifiers");
                declaredField.setAccessible(true);
                declaredField.setInt(g, g.getModifiers() & (-17));
            } catch (NoSuchFieldException unused) {
            }
        }
        return g;
    }

    /* renamed from: g */
    private Field m27501g(String str) {
        Class<?> c = m27507c();
        try {
            return (Field) m27522a((ReflectUtils) c.getField(str));
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) m27522a((ReflectUtils) c.getDeclaredField(str));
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
    private Object m27513b(Object obj) {
        return obj instanceof ReflectUtils ? ((ReflectUtils) obj).m27515b() : obj;
    }

    /* renamed from: c */
    public ReflectUtils m27505c(String str) throws ReflectException {
        return m27523a(str, new Object[0]);
    }

    /* renamed from: a */
    public ReflectUtils m27523a(String str, Object... objArr) throws ReflectException {
        Class<?>[] b = m27508b(objArr);
        try {
            try {
                return m27520a(m27524a(str, b), this.f10833b, objArr);
            } catch (NoSuchMethodException e) {
                throw new ReflectException(e);
            }
        } catch (NoSuchMethodException unused) {
            return m27520a(m27510b(str, b), this.f10833b, objArr);
        }
    }

    /* renamed from: a */
    private ReflectUtils m27520a(Method method, Object obj, Object... objArr) {
        try {
            m27522a((ReflectUtils) method);
            if (method.getReturnType() != Void.TYPE) {
                return m27528a(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return m27528a(obj);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: a */
    private Method m27524a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> c = m27507c();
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
    private Method m27510b(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Method[] methods;
        Method[] declaredMethods;
        Class<?> c = m27507c();
        ArrayList arrayList = new ArrayList();
        for (Method method : c.getMethods()) {
            if (m27519a(method, str, clsArr)) {
                arrayList.add(method);
            }
        }
        if (!arrayList.isEmpty()) {
            m27509b((List<Method>) arrayList);
            return arrayList.get(0);
        }
        do {
            for (Method method2 : c.getDeclaredMethods()) {
                if (m27519a(method2, str, clsArr)) {
                    arrayList.add(method2);
                }
            }
            if (!arrayList.isEmpty()) {
                m27509b((List<Method>) arrayList);
                return arrayList.get(0);
            }
            c = c.getSuperclass();
        } while (c != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + m27507c() + ".");
    }

    /* renamed from: b */
    private void m27509b(List<Method> list) {
        Collections.sort(list, new Comparator<Method>() { // from class: com.blankj.utilcode.util.ReflectUtils.2
            /* renamed from: a */
            public int compare(Method method, Method method2) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] parameterTypes2 = method2.getParameterTypes();
                int length = parameterTypes.length;
                for (int i = 0; i < length; i++) {
                    if (!parameterTypes[i].equals(parameterTypes2[i])) {
                        return ReflectUtils.this.m27506c(parameterTypes[i]).isAssignableFrom(ReflectUtils.this.m27506c(parameterTypes2[i])) ? 1 : -1;
                    }
                }
                return 0;
            }
        });
    }

    /* renamed from: a */
    private boolean m27519a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && m27517a(method.getParameterTypes(), clsArr);
    }

    /* renamed from: a */
    private boolean m27517a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (!(clsArr2[i] == C1664a.class || m27506c(clsArr[i]).isAssignableFrom(m27506c(clsArr2[i])))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private <T extends AccessibleObject> T m27522a(T t) {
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
    public <P> P m27514b(Class<P> cls) {
        final boolean z = this.f10833b instanceof Map;
        return (P) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.blankj.utilcode.util.ReflectUtils.3
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                String name = method.getName();
                try {
                    return ReflectUtils.m27528a(ReflectUtils.this.f10833b).m27523a(name, objArr).m27515b();
                } catch (ReflectException e) {
                    if (z) {
                        Map map = (Map) ReflectUtils.this.f10833b;
                        int length = objArr == null ? 0 : objArr.length;
                        if (length == 0 && name.startsWith("get")) {
                            return map.get(ReflectUtils.m27500h(name.substring(3)));
                        }
                        if (length == 0 && name.startsWith("is")) {
                            return map.get(ReflectUtils.m27500h(name.substring(2)));
                        }
                        if (length == 1 && name.startsWith("set")) {
                            map.put(ReflectUtils.m27500h(name.substring(3)), objArr[0]);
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
    public static String m27500h(String str) {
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
    private Class<?> m27507c() {
        return this.f10832a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public Class<?> m27506c(Class<?> cls) {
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
    public <T> T m27515b() {
        return (T) this.f10833b;
    }

    public int hashCode() {
        return this.f10833b.hashCode();
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectUtils) && this.f10833b.equals(((ReflectUtils) obj).m27515b());
    }

    public String toString() {
        return this.f10833b.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.ReflectUtils$a */
    /* loaded from: classes.dex */
    public static class C1664a {
        private C1664a() {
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
