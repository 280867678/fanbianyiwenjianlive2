package org.seamless.util;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16041ao;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: org.seamless.util.h */
/* loaded from: classes.dex */
public class C21489h {
    /* renamed from: a */
    public static Object m1250a(Method method, Object obj, Object... objArr) throws Exception {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalArgumentException e) {
            String str = "Could not invoke method by reflection: " + m1251a(method);
            if (objArr != null && objArr.length > 0) {
                str = str + " with parameters: (" + m1255a(", ", objArr) + ')';
            }
            throw new IllegalArgumentException(str + " on: " + obj.getClass().getName(), e);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof Exception) {
                throw ((Exception) e2.getCause());
            }
            throw e2;
        }
    }

    /* renamed from: a */
    public static Object m1253a(Field field, Object obj) throws Exception {
        boolean isAccessible = field.isAccessible();
        try {
            try {
                field.setAccessible(true);
                return field.get(obj);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Could not get field value by reflection: " + m1251a(field) + " on: " + obj.getClass().getName(), e);
            }
        } finally {
            field.setAccessible(isAccessible);
        }
    }

    /* renamed from: a */
    public static Method m1258a(Class cls, String str) {
        for (Class cls2 = cls; cls2 != null && cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            try {
                return cls2.getDeclaredMethod(str, new Class[0]);
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new IllegalArgumentException("No such method: " + cls.getName() + '.' + str);
    }

    /* renamed from: a */
    public static void m1252a(Field field, Object obj, Object obj2) throws Exception {
        String str;
        boolean isAccessible = field.isAccessible();
        try {
            try {
                field.setAccessible(true);
                field.set(obj, obj2);
            } catch (IllegalArgumentException e) {
                String str2 = "Could not set field value by reflection: " + m1251a(field) + " on: " + field.getDeclaringClass().getName();
                if (obj2 == null) {
                    str = str2 + " with null value";
                } else {
                    str = str2 + " with value: " + obj2.getClass();
                }
                throw new IllegalArgumentException(str, e);
            }
        } finally {
            field.setAccessible(isAccessible);
        }
    }

    /* renamed from: a */
    public static String m1257a(String str) {
        if (str.startsWith("get")) {
            return m1234e(str.substring(3));
        }
        if (str.startsWith(C16041ao.f49850ac)) {
            return m1234e(str.substring(2));
        }
        if (str.startsWith("set")) {
            return m1234e(str.substring(3));
        }
        return null;
    }

    /* renamed from: b */
    public static Method m1247b(Class cls, String str) {
        Method[] declaredMethods;
        while (cls != null && cls != Object.class) {
            for (Method method : cls.getDeclaredMethods()) {
                String name = method.getName();
                if (method.getParameterTypes().length == 0) {
                    if (name.startsWith("get")) {
                        if (m1234e(name.substring(3)).equals(str)) {
                            return method;
                        }
                    } else if (name.startsWith(C16041ao.f49850ac) && m1234e(name.substring(2)).equals(str)) {
                        return method;
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    /* renamed from: a */
    public static List<Method> m1259a(Class cls, Class cls2) {
        Method[] declaredMethods;
        ArrayList arrayList = new ArrayList();
        while (cls != null && cls != Object.class) {
            for (Method method : cls.getDeclaredMethods()) {
                if (method.isAnnotationPresent(cls2)) {
                    arrayList.add(method);
                }
            }
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    /* renamed from: c */
    public static Field m1240c(Class cls, String str) {
        while (cls != null && cls != Object.class) {
            try {
                return cls.getDeclaredField(str);
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static List<Field> m1248b(Class cls, Class cls2) {
        Field[] declaredFields;
        ArrayList arrayList = new ArrayList();
        while (cls != null && cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                if (field.isAnnotationPresent(cls2)) {
                    arrayList.add(field);
                }
            }
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static <T> List<Class<?>> m1241c(Class<T> cls, Class<? extends T> cls2) {
        int i;
        Type[] typeArr;
        HashMap hashMap = new HashMap();
        while (true) {
            i = 0;
            if (m1249a(cls2).equals(cls)) {
                break;
            } else if (cls2 instanceof Class) {
                cls2 = ((Class) cls2).getGenericSuperclass();
            } else {
                ParameterizedType parameterizedType = cls2;
                Class cls3 = (Class) parameterizedType.getRawType();
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                TypeVariable<Class<T>>[] typeParameters = cls3.getTypeParameters();
                while (i < actualTypeArguments.length) {
                    hashMap.put(typeParameters[i], actualTypeArguments[i]);
                    i++;
                }
                if (!cls3.equals(cls)) {
                    cls2 = cls3.getGenericSuperclass();
                }
            }
        }
        if (cls2 instanceof Class) {
            typeArr = ((Class) cls2).getTypeParameters();
        } else {
            typeArr = ((ParameterizedType) cls2).getActualTypeArguments();
        }
        ArrayList arrayList = new ArrayList();
        int length = typeArr.length;
        while (i < length) {
            Type type = typeArr[i];
            while (hashMap.containsKey(type)) {
                type = (Type) hashMap.get(type);
            }
            arrayList.add(m1249a(type));
            i++;
        }
        return arrayList;
    }

    /* renamed from: a */
    public static Class<?> m1249a(Type type) {
        Class<?> a;
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return m1249a(((ParameterizedType) type).getRawType());
        }
        if (!(type instanceof GenericArrayType) || (a = m1249a(((GenericArrayType) type).getGenericComponentType())) == null) {
            return null;
        }
        return Array.newInstance(a, 0).getClass();
    }

    /* renamed from: b */
    public static Object m1245b(Field field, Object obj) {
        boolean isAccessible = field.isAccessible();
        try {
            try {
                field.setAccessible(true);
                return m1253a(field, obj);
            } catch (Exception e) {
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                throw new IllegalArgumentException("exception setting: " + field.getName(), e);
            }
        } finally {
            field.setAccessible(isAccessible);
        }
    }

    /* renamed from: b */
    public static void m1244b(Field field, Object obj, Object obj2) {
        boolean isAccessible = field.isAccessible();
        try {
            try {
                field.setAccessible(true);
                m1252a(field, obj, obj2);
            } catch (Exception e) {
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                throw new IllegalArgumentException("exception setting: " + field.getName(), e);
            }
        } finally {
            field.setAccessible(isAccessible);
        }
    }

    /* renamed from: b */
    public static Object m1243b(Method method, Object obj, Object... objArr) {
        try {
            return m1250a(method, obj, objArr);
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            throw new RuntimeException("exception invoking: " + method.getName(), e);
        }
    }

    /* renamed from: a */
    public static String m1251a(Member member) {
        return m1236d(member.getDeclaringClass().getName()) + '.' + member.getName();
    }

    /* renamed from: b */
    public static Class m1246b(String str) throws ClassNotFoundException {
        try {
            return Thread.currentThread().getContextClassLoader().loadClass(str);
        } catch (Exception unused) {
            return Class.forName(str);
        }
    }

    /* renamed from: c */
    public static boolean m1239c(String str) {
        try {
            m1246b(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static Class m1242b(Type type) {
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length != 0) {
                Type type2 = actualTypeArguments.length == 1 ? actualTypeArguments[0] : actualTypeArguments[1];
                if (type2 instanceof ParameterizedType) {
                    type2 = ((ParameterizedType) type2).getRawType();
                }
                if (type2 instanceof Class) {
                    return (Class) type2;
                }
                throw new IllegalArgumentException("type argument not a class");
            }
            throw new IllegalArgumentException("no type arguments for collection type");
        }
        throw new IllegalArgumentException("collection type not parameterized");
    }

    /* renamed from: c */
    public static Class m1238c(Type type) {
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length != 0) {
                Type type2 = actualTypeArguments[0];
                if (type2 instanceof Class) {
                    return (Class) type2;
                }
                throw new IllegalArgumentException("type argument not a class");
            }
            throw new IllegalArgumentException("no type arguments for collection type");
        }
        throw new IllegalArgumentException("collection type not parameterized");
    }

    /* renamed from: d */
    public static Method m1237d(Class cls, String str) {
        Method[] methods;
        for (Method method : cls.getMethods()) {
            String name = method.getName();
            if (name.startsWith("set") && method.getParameterTypes().length == 1 && m1234e(name.substring(3)).equals(str)) {
                return method;
            }
        }
        throw new IllegalArgumentException("no such setter method: " + cls.getName() + '.' + str);
    }

    /* renamed from: a */
    public static Method m1254a(Annotation annotation, String str) {
        try {
            return annotation.annotationType().getMethod(str, new Class[0]);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static boolean m1235e(Class cls, String str) {
        if (str != null) {
            while (cls != Object.class) {
                if (m1233f(cls, str)) {
                    return true;
                }
                cls = cls.getSuperclass();
            }
            return false;
        }
        throw new IllegalArgumentException("name cannot be null");
    }

    /* renamed from: f */
    private static boolean m1233f(Class cls, String str) {
        if (str.equals(cls.getName())) {
            return true;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        boolean z = false;
        for (int i = 0; i < interfaces.length && !z; i++) {
            z = m1233f(interfaces[i], str);
        }
        return z;
    }

    /* renamed from: a */
    public static String m1255a(String str, Object... objArr) {
        if (objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(str);
            if (obj == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(obj.getClass().getName());
            }
        }
        return sb.substring(str.length());
    }

    /* renamed from: d */
    public static String m1236d(String str) {
        return m1256a(str, '.');
    }

    /* renamed from: a */
    public static String m1256a(String str, char c) {
        return str.substring(str.lastIndexOf(c) + 1, str.length());
    }

    /* renamed from: e */
    public static String m1234e(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0 || (str.length() > 1 && Character.isUpperCase(str.charAt(1)))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }
}
