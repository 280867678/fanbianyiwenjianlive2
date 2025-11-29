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

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f3505a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3506b;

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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Comparator<Constructor<?>> {
        a() {
        }

        /* renamed from: a */
        public int compare(Constructor<?> constructor, Constructor<?> constructor2) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Class<?>[] parameterTypes2 = constructor2.getParameterTypes();
            int length = parameterTypes.length;
            for (int i = 0; i < length; i++) {
                if (!parameterTypes[i].equals(parameterTypes2[i])) {
                    return ReflectUtils.this.c(parameterTypes[i]).isAssignableFrom(ReflectUtils.this.c(parameterTypes2[i])) ? 1 : -1;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Comparator<Method> {
        b() {
        }

        /* renamed from: a */
        public int compare(Method method, Method method2) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Class<?>[] parameterTypes2 = method2.getParameterTypes();
            int length = parameterTypes.length;
            for (int i = 0; i < length; i++) {
                if (!parameterTypes[i].equals(parameterTypes2[i])) {
                    return ReflectUtils.this.c(parameterTypes[i]).isAssignableFrom(ReflectUtils.this.c(parameterTypes2[i])) ? 1 : -1;
                }
            }
            return 0;
        }
    }

    /* loaded from: classes.dex */
    class c implements InvocationHandler {
        final /* synthetic */ boolean o0;

        c(boolean z) {
            this.o0 = z;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            try {
                return ReflectUtils.a(ReflectUtils.this.f3506b).a(name, objArr).a();
            } catch (ReflectException e) {
                if (this.o0) {
                    Map map = (Map) ReflectUtils.this.f3506b;
                    int length = objArr == null ? 0 : objArr.length;
                    if (length == 0 && name.startsWith("get")) {
                        return map.get(ReflectUtils.g(name.substring(3)));
                    }
                    if (length == 0 && name.startsWith("is")) {
                        return map.get(ReflectUtils.g(name.substring(2)));
                    }
                    if (length == 1 && name.startsWith("set")) {
                        map.put(ReflectUtils.g(name.substring(3)), objArr[0]);
                        return null;
                    }
                }
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {
        private d() {
        }
    }

    private ReflectUtils(Class<?> cls) {
        this(cls, cls);
    }

    public static ReflectUtils b(String str, ClassLoader classLoader) throws ReflectException {
        return b(a(str, classLoader));
    }

    private static Class<?> d(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    private Field e(String str) {
        Class<?> c2 = c();
        try {
            return (Field) a((ReflectUtils) c2.getField(str));
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) a((ReflectUtils) c2.getDeclaredField(str));
                } catch (NoSuchFieldException unused) {
                    c2 = c2.getSuperclass();
                    if (c2 != null) {
                        throw new ReflectException(e);
                    }
                }
            } while (c2 != null);
            throw new ReflectException(e);
        }
    }

    private Field f(String str) throws IllegalAccessException {
        Field e = e(str);
        if ((e.getModifiers() & 16) == 16) {
            try {
                Field declaredField = Field.class.getDeclaredField("modifiers");
                declaredField.setAccessible(true);
                declaredField.setInt(e, e.getModifiers() & (-17));
            } catch (NoSuchFieldException unused) {
                e.setAccessible(true);
            }
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(String str) {
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            return str.toLowerCase();
        }
        return str.substring(0, 1).toLowerCase() + str.substring(1);
    }

    public static ReflectUtils h(String str) throws ReflectException {
        return b(d(str));
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectUtils) && this.f3506b.equals(((ReflectUtils) obj).a());
    }

    public int hashCode() {
        return this.f3506b.hashCode();
    }

    public String toString() {
        return this.f3506b.toString();
    }

    private ReflectUtils(Class<?> cls, Object obj) {
        this.f3505a = cls;
        this.f3506b = obj;
    }

    public static ReflectUtils b(Class<?> cls) throws ReflectException {
        return new ReflectUtils(cls);
    }

    private Class<?> c() {
        return this.f3505a;
    }

    public static ReflectUtils a(Object obj) throws ReflectException {
        return new ReflectUtils(obj == null ? Object.class : obj.getClass(), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Class<?> c(Class<?> cls) {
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

    public ReflectUtils b() {
        return a(new Object[0]);
    }

    private static Class<?> a(String str, ClassLoader classLoader) {
        try {
            return Class.forName(str, true, classLoader);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    private Class<?>[] b(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? d.class : obj.getClass();
        }
        return clsArr;
    }

    public ReflectUtils a(Object... objArr) {
        Constructor<?>[] declaredConstructors;
        Class<?>[] b2 = b(objArr);
        try {
            return a(c().getDeclaredConstructor(b2), objArr);
        } catch (NoSuchMethodException e) {
            ArrayList arrayList = new ArrayList();
            for (Constructor<?> constructor : c().getDeclaredConstructors()) {
                if (a(constructor.getParameterTypes(), b2)) {
                    arrayList.add(constructor);
                }
            }
            if (!arrayList.isEmpty()) {
                a((List<Constructor<?>>) arrayList);
                return a(arrayList.get(0), objArr);
            }
            throw new ReflectException(e);
        }
    }

    private Object b(Object obj) {
        return obj instanceof ReflectUtils ? ((ReflectUtils) obj).a() : obj;
    }

    public ReflectUtils b(String str) throws ReflectException {
        return a(str, new Object[0]);
    }

    private Method b(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Method[] methods;
        Method[] declaredMethods;
        Class<?> c2 = c();
        ArrayList arrayList = new ArrayList();
        for (Method method : c2.getMethods()) {
            if (a(method, str, clsArr)) {
                arrayList.add(method);
            }
        }
        if (!arrayList.isEmpty()) {
            b((List<Method>) arrayList);
            return arrayList.get(0);
        }
        do {
            for (Method method2 : c2.getDeclaredMethods()) {
                if (a(method2, str, clsArr)) {
                    arrayList.add(method2);
                }
            }
            if (!arrayList.isEmpty()) {
                b((List<Method>) arrayList);
                return arrayList.get(0);
            }
            c2 = c2.getSuperclass();
        } while (c2 != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + c() + ".");
    }

    private void a(List<Constructor<?>> list) {
        Collections.sort(list, new a());
    }

    private ReflectUtils a(Constructor<?> constructor, Object... objArr) {
        try {
            return new ReflectUtils(constructor.getDeclaringClass(), ((Constructor) a((ReflectUtils) constructor)).newInstance(objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public ReflectUtils a(String str) {
        try {
            Field f = f(str);
            return new ReflectUtils(f.getType(), f.get(this.f3506b));
        } catch (IllegalAccessException e) {
            throw new ReflectException(e);
        }
    }

    public ReflectUtils a(String str, Object obj) {
        try {
            f(str).set(this.f3506b, b(obj));
            return this;
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    private void b(List<Method> list) {
        Collections.sort(list, new b());
    }

    public ReflectUtils a(String str, Object... objArr) throws ReflectException {
        Class<?>[] b2 = b(objArr);
        try {
            try {
                return a(a(str, b2), this.f3506b, objArr);
            } catch (NoSuchMethodException e) {
                throw new ReflectException(e);
            }
        } catch (NoSuchMethodException unused) {
            return a(b(str, b2), this.f3506b, objArr);
        }
    }

    private ReflectUtils a(Method method, Object obj, Object... objArr) {
        try {
            a((ReflectUtils) method);
            if (method.getReturnType() != Void.TYPE) {
                return a(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return a(obj);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    private Method a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> c2 = c();
        try {
            return c2.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return c2.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    c2 = c2.getSuperclass();
                    if (c2 == null) {
                        throw new NoSuchMethodException();
                    }
                }
            } while (c2 == null);
            throw new NoSuchMethodException();
        }
    }

    private boolean a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && a(method.getParameterTypes(), clsArr);
    }

    private boolean a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (!(clsArr2[i] == d.class || c(clsArr[i]).isAssignableFrom(c(clsArr2[i])))) {
                return false;
            }
        }
        return true;
    }

    private <T extends AccessibleObject> T a(T t) {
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

    public <P> P a(Class<P> cls) {
        return (P) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new c(this.f3506b instanceof Map));
    }

    public <T> T a() {
        return (T) this.f3506b;
    }
}
