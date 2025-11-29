package com.blankj.utilcode.util;

import com.umeng.commonsdk.proguard.C16041ao;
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

/* loaded from: classes2.dex */
public final class ReflectUtils {

    /* renamed from: a */
    private final Class<?> f10698a;

    /* renamed from: b */
    private final Object f10699b;

    private ReflectUtils(Class<?> cls) {
        this(cls, cls);
    }

    private ReflectUtils(Class<?> cls, Object obj) {
        this.f10698a = cls;
        this.f10699b = obj;
    }

    /* renamed from: a */
    public static ReflectUtils m59958a(String str) throws ReflectException {
        return m59960a(m59934e(str));
    }

    /* renamed from: a */
    public static ReflectUtils m59957a(String str, ClassLoader classLoader) throws ReflectException {
        return m59960a(m59942b(str, classLoader));
    }

    /* renamed from: a */
    public static ReflectUtils m59960a(Class<?> cls) throws ReflectException {
        return new ReflectUtils(cls);
    }

    /* renamed from: a */
    public static ReflectUtils m59959a(Object obj) throws ReflectException {
        return new ReflectUtils(obj == null ? Object.class : obj.getClass(), obj);
    }

    /* renamed from: e */
    private static Class<?> m59934e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    private static Class<?> m59942b(String str, ClassLoader classLoader) {
        try {
            return Class.forName(str, true, classLoader);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: a */
    public ReflectUtils m59963a() {
        return m59947a(new Object[0]);
    }

    /* renamed from: a */
    public ReflectUtils m59947a(Object... objArr) {
        Constructor<?>[] declaredConstructors;
        Class<?>[] b = m59939b(objArr);
        try {
            return m59952a(m59938c().getDeclaredConstructor(b), objArr);
        } catch (NoSuchMethodException e) {
            ArrayList arrayList = new ArrayList();
            for (Constructor<?> constructor : m59938c().getDeclaredConstructors()) {
                if (m59948a(constructor.getParameterTypes(), b)) {
                    arrayList.add(constructor);
                }
            }
            if (!arrayList.isEmpty()) {
                m59949a((List<Constructor<?>>) arrayList);
                return m59952a(arrayList.get(0), objArr);
            }
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    private Class<?>[] m59939b(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? C3576a.class : obj.getClass();
        }
        return clsArr;
    }

    /* renamed from: a */
    private void m59949a(List<Constructor<?>> list) {
        Collections.sort(list, new Comparator<Constructor<?>>() { // from class: com.blankj.utilcode.util.ReflectUtils.1
            /* renamed from: a */
            public int compare(Constructor<?> constructor, Constructor<?> constructor2) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                Class<?>[] parameterTypes2 = constructor2.getParameterTypes();
                int length = parameterTypes.length;
                for (int i = 0; i < length; i++) {
                    if (!parameterTypes[i].equals(parameterTypes2[i])) {
                        return ReflectUtils.this.m59937c(parameterTypes[i]).isAssignableFrom(ReflectUtils.this.m59937c(parameterTypes2[i])) ? 1 : -1;
                    }
                }
                return 0;
            }
        });
    }

    /* renamed from: a */
    private ReflectUtils m59952a(Constructor<?> constructor, Object... objArr) {
        try {
            return new ReflectUtils(constructor.getDeclaringClass(), ((Constructor) m59953a((ReflectUtils) constructor)).newInstance(objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: b */
    public ReflectUtils m59943b(String str) {
        try {
            Field f = m59933f(str);
            return new ReflectUtils(f.getType(), f.get(this.f10699b));
        } catch (IllegalAccessException e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: a */
    public ReflectUtils m59956a(String str, Object obj) {
        try {
            m59933f(str).set(this.f10699b, m59944b(obj));
            return this;
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: f */
    private Field m59933f(String str) throws IllegalAccessException {
        Field g = m59932g(str);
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
    private Field m59932g(String str) {
        Class<?> c = m59938c();
        try {
            return (Field) m59953a((ReflectUtils) c.getField(str));
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) m59953a((ReflectUtils) c.getDeclaredField(str));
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
    private Object m59944b(Object obj) {
        return obj instanceof ReflectUtils ? ((ReflectUtils) obj).m59946b() : obj;
    }

    /* renamed from: c */
    public ReflectUtils m59936c(String str) throws ReflectException {
        return m59954a(str, new Object[0]);
    }

    /* renamed from: a */
    public ReflectUtils m59954a(String str, Object... objArr) throws ReflectException {
        Class<?>[] b = m59939b(objArr);
        try {
            try {
                return m59951a(m59955a(str, b), this.f10699b, objArr);
            } catch (NoSuchMethodException e) {
                throw new ReflectException(e);
            }
        } catch (NoSuchMethodException unused) {
            return m59951a(m59941b(str, b), this.f10699b, objArr);
        }
    }

    /* renamed from: a */
    private ReflectUtils m59951a(Method method, Object obj, Object... objArr) {
        try {
            m59953a((ReflectUtils) method);
            if (method.getReturnType() != Void.TYPE) {
                return m59959a(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return m59959a(obj);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* renamed from: a */
    private Method m59955a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> c = m59938c();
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
    private Method m59941b(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Method[] methods;
        Method[] declaredMethods;
        Class<?> c = m59938c();
        ArrayList arrayList = new ArrayList();
        for (Method method : c.getMethods()) {
            if (m59950a(method, str, clsArr)) {
                arrayList.add(method);
            }
        }
        if (!arrayList.isEmpty()) {
            m59940b((List<Method>) arrayList);
            return arrayList.get(0);
        }
        do {
            for (Method method2 : c.getDeclaredMethods()) {
                if (m59950a(method2, str, clsArr)) {
                    arrayList.add(method2);
                }
            }
            if (!arrayList.isEmpty()) {
                m59940b((List<Method>) arrayList);
                return arrayList.get(0);
            }
            c = c.getSuperclass();
        } while (c != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + m59938c() + ".");
    }

    /* renamed from: b */
    private void m59940b(List<Method> list) {
        Collections.sort(list, new Comparator<Method>() { // from class: com.blankj.utilcode.util.ReflectUtils.2
            /* renamed from: a */
            public int compare(Method method, Method method2) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] parameterTypes2 = method2.getParameterTypes();
                int length = parameterTypes.length;
                for (int i = 0; i < length; i++) {
                    if (!parameterTypes[i].equals(parameterTypes2[i])) {
                        return ReflectUtils.this.m59937c(parameterTypes[i]).isAssignableFrom(ReflectUtils.this.m59937c(parameterTypes2[i])) ? 1 : -1;
                    }
                }
                return 0;
            }
        });
    }

    /* renamed from: a */
    private boolean m59950a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && m59948a(method.getParameterTypes(), clsArr);
    }

    /* renamed from: a */
    private boolean m59948a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (!(clsArr2[i] == C3576a.class || m59937c(clsArr[i]).isAssignableFrom(m59937c(clsArr2[i])))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private <T extends AccessibleObject> T m59953a(T t) {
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
    public <P> P m59945b(Class<P> cls) {
        final boolean z = this.f10699b instanceof Map;
        return (P) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.blankj.utilcode.util.ReflectUtils.3
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                String name = method.getName();
                try {
                    return ReflectUtils.m59959a(ReflectUtils.this.f10699b).m59954a(name, objArr).m59946b();
                } catch (ReflectException e) {
                    if (z) {
                        Map map = (Map) ReflectUtils.this.f10699b;
                        int length = objArr == null ? 0 : objArr.length;
                        if (length == 0 && name.startsWith("get")) {
                            return map.get(ReflectUtils.m59931h(name.substring(3)));
                        }
                        if (length == 0 && name.startsWith(C16041ao.f49850ac)) {
                            return map.get(ReflectUtils.m59931h(name.substring(2)));
                        }
                        if (length == 1 && name.startsWith("set")) {
                            map.put(ReflectUtils.m59931h(name.substring(3)), objArr[0]);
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
    public static String m59931h(String str) {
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
    private Class<?> m59938c() {
        return this.f10698a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public Class<?> m59937c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        if (!cls.isPrimitive()) {
            return cls;
        }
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
        return Void.TYPE == cls ? Void.class : cls;
    }

    /* renamed from: b */
    public <T> T m59946b() {
        return (T) this.f10699b;
    }

    public int hashCode() {
        return this.f10699b.hashCode();
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectUtils) && this.f10699b.equals(((ReflectUtils) obj).m59946b());
    }

    public String toString() {
        return this.f10699b.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.ReflectUtils$a */
    /* loaded from: classes2.dex */
    public static class C3576a {
        private C3576a() {
        }
    }

    /* loaded from: classes2.dex */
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
