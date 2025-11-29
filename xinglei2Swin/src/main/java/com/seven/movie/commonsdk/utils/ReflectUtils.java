package com.seven.movie.commonsdk.utils;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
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

public final class ReflectUtils {
    private final Object object;
    private final Class<?> type;

    private static class NULL {
        private NULL() {
        }
    }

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

    private java.lang.reflect.Field getAccessibleField(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.seven.movie.commonsdk.utils.ReflectUtils.getAccessibleField(java.lang.String):java.lang.reflect.Field
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r3.type();
        r1 = r0.getField(r4);
        r1 = r3.accessible(r1);
        r1 = (java.lang.reflect.Field) r1;
        return r1;
    L_0x000f:
        r1 = move-exception;
        r2 = r0.getDeclaredField(r4);
        r2 = r3.accessible(r2);
        r2 = (java.lang.reflect.Field) r2;
        return r2;
        r0 = r0.getSuperclass();
        if (r0 == 0) goto L_0x0023;
        goto L_0x0010;
        r4 = new com.seven.movie.commonsdk.utils.ReflectUtils$ReflectException;
        r4.<init>(r1);
        goto L_0x002a;
        throw r4;
        goto L_0x0029;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonsdk.utils.ReflectUtils.getAccessibleField(java.lang.String):java.lang.reflect.Field");
    }

    private ReflectUtils(Class<?> cls) {
        this(cls, cls);
    }

    private ReflectUtils(Class<?> cls, Object obj) {
        this.type = cls;
        this.object = obj;
    }

    public static ReflectUtils reflect(String str) throws ReflectException {
        return reflect(forName(str));
    }

    public static ReflectUtils reflect(String str, ClassLoader classLoader) throws ReflectException {
        return reflect(forName(str, classLoader));
    }

    public static ReflectUtils reflect(Class<?> cls) throws ReflectException {
        return new ReflectUtils(cls);
    }

    public static ReflectUtils reflect(Object obj) throws ReflectException {
        return new ReflectUtils(obj == null ? Object.class : obj.getClass(), obj);
    }

    public static Class<?> forName(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable e) {
            throw new ReflectException(e);
        }
    }

    public static Class<?> forName(String str, ClassLoader classLoader) {
        try {
            return Class.forName(str, true, classLoader);
        } catch (Throwable e) {
            throw new ReflectException(e);
        }
    }

    public ReflectUtils newInstance() {
        return newInstance(new Object[0]);
    }

    public ReflectUtils newInstance(Object... objArr) {
        Class[] argsType = getArgsType(objArr);
        try {
            objArr = newInstance(type().getDeclaredConstructor(argsType), objArr);
            return objArr;
        } catch (Throwable e) {
            List arrayList = new ArrayList();
            for (Constructor constructor : type().getDeclaredConstructors()) {
                if (match(constructor.getParameterTypes(), argsType)) {
                    arrayList.add(constructor);
                }
            }
            if (arrayList.isEmpty()) {
                throw new ReflectException(e);
            }
            sortConstructors(arrayList);
            return newInstance((Constructor) arrayList.get(0), objArr);
        }
    }

    private Class<?>[] getArgsType(Object... objArr) {
        int i = 0;
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        while (i < objArr.length) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? NULL.class : obj.getClass();
            i++;
        }
        return clsArr;
    }

    private void sortConstructors(List<Constructor<?>> list) {
        Collections.sort(list, new Comparator<Constructor<?>>() {
            public int compare(Constructor<?> constructor, Constructor<?> constructor2) {
                constructor = constructor.getParameterTypes();
                constructor2 = constructor2.getParameterTypes();
                int length = constructor.length;
                int i = 0;
                while (i < length) {
                    if (!constructor[i].equals(constructor2[i])) {
                        return ReflectUtils.this.wrapper(constructor[i]).isAssignableFrom(ReflectUtils.this.wrapper(constructor2[i])) != null ? 1 : -1;
                    } else {
                        i++;
                    }
                }
                return 0;
            }
        });
    }

    private ReflectUtils newInstance(Constructor<?> constructor, Object... objArr) {
        try {
            return new ReflectUtils(constructor.getDeclaringClass(), ((Constructor) accessible(constructor)).newInstance(objArr));
        } catch (Throwable e) {
            throw new ReflectException(e);
        }
    }

    public ReflectUtils field(String str) {
        try {
            str = getField(str);
            return new ReflectUtils(str.getType(), str.get(this.object));
        } catch (Throwable e) {
            throw new ReflectException(e);
        }
    }

    public ReflectUtils field(String str, Object obj) {
        try {
            getField(str).set(this.object, unwrap(obj));
            return this;
        } catch (Throwable e) {
            throw new ReflectException(e);
        }
    }

    private java.lang.reflect.Field getField(java.lang.String r3) throws java.lang.IllegalAccessException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r3 = r2.getAccessibleField(r3);
        r0 = r3.getModifiers();
        r1 = 16;
        r0 = r0 & r1;
        if (r0 != r1) goto L_0x0022;
    L_0x000d:
        r0 = java.lang.reflect.Field.class;	 Catch:{ NoSuchFieldException -> 0x0022 }
        r1 = "modifiers";	 Catch:{ NoSuchFieldException -> 0x0022 }
        r0 = r0.getDeclaredField(r1);	 Catch:{ NoSuchFieldException -> 0x0022 }
        r1 = 1;	 Catch:{ NoSuchFieldException -> 0x0022 }
        r0.setAccessible(r1);	 Catch:{ NoSuchFieldException -> 0x0022 }
        r1 = r3.getModifiers();	 Catch:{ NoSuchFieldException -> 0x0022 }
        r1 = r1 & -17;	 Catch:{ NoSuchFieldException -> 0x0022 }
        r0.setInt(r3, r1);	 Catch:{ NoSuchFieldException -> 0x0022 }
    L_0x0022:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonsdk.utils.ReflectUtils.getField(java.lang.String):java.lang.reflect.Field");
    }

    private Object unwrap(Object obj) {
        return obj instanceof ReflectUtils ? ((ReflectUtils) obj).get() : obj;
    }

    public ReflectUtils method(String str) throws ReflectException {
        return method(str, new Object[0]);
    }

    public com.seven.movie.commonsdk.utils.ReflectUtils method(java.lang.String r4, java.lang.Object... r5) throws com.seven.movie.commonsdk.utils.ReflectUtils.ReflectException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.getArgsType(r5);
        r1 = r3.exactMethod(r4, r0);	 Catch:{ NoSuchMethodException -> 0x000f }
        r2 = r3.object;	 Catch:{ NoSuchMethodException -> 0x000f }
        r4 = r3.method(r1, r2, r5);	 Catch:{ NoSuchMethodException -> 0x000f }
        return r4;
    L_0x000f:
        r4 = r3.similarMethod(r4, r0);	 Catch:{ NoSuchMethodException -> 0x001a }
        r0 = r3.object;	 Catch:{ NoSuchMethodException -> 0x001a }
        r4 = r3.method(r4, r0, r5);	 Catch:{ NoSuchMethodException -> 0x001a }
        return r4;
    L_0x001a:
        r4 = move-exception;
        r5 = new com.seven.movie.commonsdk.utils.ReflectUtils$ReflectException;
        r5.<init>(r4);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonsdk.utils.ReflectUtils.method(java.lang.String, java.lang.Object[]):com.seven.movie.commonsdk.utils.ReflectUtils");
    }

    private ReflectUtils method(Method method, Object obj, Object... objArr) {
        try {
            accessible(method);
            if (method.getReturnType() != Void.TYPE) {
                return reflect(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return reflect(obj);
        } catch (Throwable e) {
            throw new ReflectException(e);
        }
    }

    private java.lang.reflect.Method exactMethod(java.lang.String r2, java.lang.Class<?>[] r3) throws java.lang.NoSuchMethodException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.type();
        r2 = r0.getMethod(r2, r3);	 Catch:{ NoSuchMethodException -> 0x0009 }
        return r2;
    L_0x0009:
        r2 = r0.getDeclaredMethod(r2, r3);	 Catch:{ NoSuchMethodException -> 0x000e }
        return r2;
    L_0x000e:
        r0 = r0.getSuperclass();
        if (r0 == 0) goto L_0x0015;
    L_0x0014:
        goto L_0x0009;
    L_0x0015:
        r2 = new java.lang.NoSuchMethodException;
        r2.<init>();
        goto L_0x001c;
    L_0x001b:
        throw r2;
    L_0x001c:
        goto L_0x001b;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonsdk.utils.ReflectUtils.exactMethod(java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }

    private Method similarMethod(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class type = type();
        List arrayList = new ArrayList();
        for (Method method : type.getMethods()) {
            if (isSimilarSignature(method, str, clsArr)) {
                arrayList.add(method);
            }
        }
        if (arrayList.isEmpty()) {
            while (true) {
                for (Method method2 : type.getDeclaredMethods()) {
                    if (isSimilarSignature(method2, str, clsArr)) {
                        arrayList.add(method2);
                    }
                }
                if (arrayList.isEmpty()) {
                    type = type.getSuperclass();
                    if (type == null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("No similar method ");
                        stringBuilder.append(str);
                        stringBuilder.append(" with params ");
                        stringBuilder.append(Arrays.toString(clsArr));
                        stringBuilder.append(" could be found on type ");
                        stringBuilder.append(type());
                        stringBuilder.append(".");
                        throw new NoSuchMethodException(stringBuilder.toString());
                    }
                } else {
                    sortMethods(arrayList);
                    return (Method) arrayList.get(0);
                }
            }
        }
        sortMethods(arrayList);
        return (Method) arrayList.get(0);
    }

    private void sortMethods(List<Method> list) {
        Collections.sort(list, new Comparator<Method>() {
            public int compare(Method method, Method method2) {
                method = method.getParameterTypes();
                method2 = method2.getParameterTypes();
                int length = method.length;
                int i = 0;
                while (i < length) {
                    if (!method[i].equals(method2[i])) {
                        return ReflectUtils.this.wrapper(method[i]).isAssignableFrom(ReflectUtils.this.wrapper(method2[i])) != null ? 1 : -1;
                    } else {
                        i++;
                    }
                }
                return 0;
            }
        });
    }

    private boolean isSimilarSignature(Method method, String str, Class<?>[] clsArr) {
        return (method.getName().equals(str) == null || match(method.getParameterTypes(), clsArr) == null) ? null : true;
    }

    private boolean match(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (clsArr2[i] != NULL.class) {
                if (!wrapper(clsArr[i]).isAssignableFrom(wrapper(clsArr2[i]))) {
                    return false;
                }
            }
        }
        return 1;
    }

    private <T extends AccessibleObject> T accessible(T t) {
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

    public <P> P proxy(Class<P> cls) {
        final boolean z = this.object instanceof Map;
        InvocationHandler anonymousClass3 = new InvocationHandler() {
            public Object invoke(Object obj, Method method, Object[] objArr) {
                obj = method.getName();
                try {
                    obj = ReflectUtils.reflect(ReflectUtils.this.object).method(obj, objArr).get();
                    return obj;
                } catch (Method method2) {
                    if (z) {
                        int i;
                        Map map = (Map) ReflectUtils.this.object;
                        if (objArr == null) {
                            i = 0;
                        } else {
                            i = objArr.length;
                        }
                        if (i == 0 && obj.startsWith("get")) {
                            return map.get(ReflectUtils.property(obj.substring(3)));
                        }
                        if (i == 0 && obj.startsWith("is")) {
                            return map.get(ReflectUtils.property(obj.substring(2)));
                        }
                        if (i == 1 && obj.startsWith("set")) {
                            map.put(ReflectUtils.property(obj.substring(3)), objArr[0]);
                            return null;
                        }
                    }
                    throw method2;
                }
            }
        };
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, anonymousClass3);
    }

    private static String property(String str) {
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            return str.toLowerCase();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str.substring(0, 1).toLowerCase());
        stringBuilder.append(str.substring(1));
        return stringBuilder.toString();
    }

    private Class<?> type() {
        return this.type;
    }

    private Class<?> wrapper(Class<?> cls) {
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
                cls = Void.class;
            }
        }
        return cls;
    }

    public <T> T get() {
        return this.object;
    }

    public int hashCode() {
        return this.object.hashCode();
    }

    public boolean equals(Object obj) {
        return (!(obj instanceof ReflectUtils) || this.object.equals(((ReflectUtils) obj).get()) == null) ? null : true;
    }

    public String toString() {
        return this.object.toString();
    }
}
