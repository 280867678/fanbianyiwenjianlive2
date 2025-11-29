package org.eclipse.jetty.util;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class IntrospectionUtil {
    public static boolean isJavaBeanCompliantSetter(Method method) {
        if (method != null && method.getReturnType() == Void.TYPE && method.getName().startsWith("set") && method.getParameterTypes().length == 1) {
            return true;
        }
        return false;
    }

    public static Method findMethod(Class<?> cls, String str, Class<?>[] clsArr, boolean z, boolean z2) throws NoSuchMethodException {
        if (cls == null) {
            throw new NoSuchMethodException("No class");
        } else if (str == null || str.trim().equals("")) {
            throw new NoSuchMethodException("No method name");
        } else {
            Method[] declaredMethods = cls.getDeclaredMethods();
            Method method = null;
            for (int i = 0; i < declaredMethods.length && method == null; i++) {
                if (declaredMethods[i].getName().equals(str)) {
                    if (checkParams(declaredMethods[i].getParameterTypes(), clsArr == null ? new Class[0] : clsArr, z2)) {
                        method = declaredMethods[i];
                    }
                }
            }
            if (method != null) {
                return method;
            }
            if (z) {
                return findInheritedMethod(cls.getPackage(), cls.getSuperclass(), str, clsArr, z2);
            }
            z = new StringBuilder();
            z.append("No such method ");
            z.append(str);
            z.append(" on class ");
            z.append(cls.getName());
            throw new NoSuchMethodException(z.toString());
        }
    }

    public static java.lang.reflect.Field findField(java.lang.Class<?> r2, java.lang.String r3, java.lang.Class<?> r4, boolean r5, boolean r6) throws java.lang.NoSuchFieldException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r2 == 0) goto L_0x006f;
    L_0x0002:
        if (r3 == 0) goto L_0x0067;
    L_0x0004:
        r0 = r2.getDeclaredField(r3);	 Catch:{ NoSuchFieldException -> 0x005a }
        if (r6 == 0) goto L_0x0015;	 Catch:{ NoSuchFieldException -> 0x005a }
    L_0x000a:
        r1 = r0.getType();	 Catch:{ NoSuchFieldException -> 0x005a }
        r1 = r1.equals(r4);	 Catch:{ NoSuchFieldException -> 0x005a }
        if (r1 == 0) goto L_0x0020;	 Catch:{ NoSuchFieldException -> 0x005a }
    L_0x0014:
        return r0;	 Catch:{ NoSuchFieldException -> 0x005a }
    L_0x0015:
        r1 = r0.getType();	 Catch:{ NoSuchFieldException -> 0x005a }
        r1 = r1.isAssignableFrom(r4);	 Catch:{ NoSuchFieldException -> 0x005a }
        if (r1 == 0) goto L_0x0020;	 Catch:{ NoSuchFieldException -> 0x005a }
    L_0x001f:
        return r0;	 Catch:{ NoSuchFieldException -> 0x005a }
    L_0x0020:
        if (r5 == 0) goto L_0x002f;	 Catch:{ NoSuchFieldException -> 0x005a }
    L_0x0022:
        r5 = r2.getPackage();	 Catch:{ NoSuchFieldException -> 0x005a }
        r0 = r2.getSuperclass();	 Catch:{ NoSuchFieldException -> 0x005a }
        r2 = findInheritedField(r5, r0, r3, r4, r6);	 Catch:{ NoSuchFieldException -> 0x005a }
        return r2;	 Catch:{ NoSuchFieldException -> 0x005a }
    L_0x002f:
        r5 = new java.lang.NoSuchFieldException;	 Catch:{ NoSuchFieldException -> 0x005a }
        r0 = new java.lang.StringBuilder;	 Catch:{ NoSuchFieldException -> 0x005a }
        r0.<init>();	 Catch:{ NoSuchFieldException -> 0x005a }
        r1 = "No field with name ";	 Catch:{ NoSuchFieldException -> 0x005a }
        r0.append(r1);	 Catch:{ NoSuchFieldException -> 0x005a }
        r0.append(r3);	 Catch:{ NoSuchFieldException -> 0x005a }
        r1 = " in class ";	 Catch:{ NoSuchFieldException -> 0x005a }
        r0.append(r1);	 Catch:{ NoSuchFieldException -> 0x005a }
        r1 = r2.getName();	 Catch:{ NoSuchFieldException -> 0x005a }
        r0.append(r1);	 Catch:{ NoSuchFieldException -> 0x005a }
        r1 = " of type ";	 Catch:{ NoSuchFieldException -> 0x005a }
        r0.append(r1);	 Catch:{ NoSuchFieldException -> 0x005a }
        r0.append(r4);	 Catch:{ NoSuchFieldException -> 0x005a }
        r0 = r0.toString();	 Catch:{ NoSuchFieldException -> 0x005a }
        r5.<init>(r0);	 Catch:{ NoSuchFieldException -> 0x005a }
        throw r5;	 Catch:{ NoSuchFieldException -> 0x005a }
    L_0x005a:
        r5 = r2.getPackage();
        r2 = r2.getSuperclass();
        r2 = findInheritedField(r5, r2, r3, r4, r6);
        return r2;
    L_0x0067:
        r2 = new java.lang.NoSuchFieldException;
        r3 = "No field name";
        r2.<init>(r3);
        throw r2;
    L_0x006f:
        r2 = new java.lang.NoSuchFieldException;
        r3 = "No class";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.IntrospectionUtil.findField(java.lang.Class, java.lang.String, java.lang.Class, boolean, boolean):java.lang.reflect.Field");
    }

    public static boolean isInheritable(Package packageR, Member member) {
        if (packageR == null || member == null) {
            return false;
        }
        int modifiers = member.getModifiers();
        if (Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers)) {
            return true;
        }
        if (Modifier.isPrivate(modifiers) || packageR.equals(member.getDeclaringClass().getPackage()) == null) {
            return false;
        }
        return true;
    }

    public static boolean checkParams(Class<?>[] clsArr, Class<?>[] clsArr2, boolean z) {
        boolean z2 = true;
        if (clsArr == null) {
            if (clsArr2 != null) {
                z2 = false;
            }
            return z2;
        } else if (clsArr2 == null || clsArr.length != clsArr2.length) {
            return false;
        } else {
            if (clsArr.length == 0) {
                return true;
            }
            if (z) {
                z = false;
                while (z < clsArr.length && clsArr[z].equals(clsArr2[z])) {
                    z++;
                }
            } else {
                z = false;
                while (z < clsArr.length && clsArr[z].isAssignableFrom(clsArr2[z])) {
                    z++;
                }
            }
            return z == clsArr.length;
        }
    }

    public static boolean isSameSignature(Method method, Method method2) {
        if (method == null || method2 == null) {
            return false;
        }
        List asList = Arrays.asList(method.getParameterTypes());
        Collection asList2 = Arrays.asList(method2.getParameterTypes());
        if (method.getName().equals(method2.getName()) == null || asList.containsAll(asList2) == null) {
            return false;
        }
        return true;
    }

    public static boolean isTypeCompatible(Class<?> cls, Class<?> cls2, boolean z) {
        boolean z2 = false;
        if (cls == null) {
            if (cls2 == null) {
                z2 = true;
            }
            return z2;
        } else if (cls2 == null) {
            return false;
        } else {
            if (z) {
                return cls.equals(cls2);
            }
            return cls.isAssignableFrom(cls2);
        }
    }

    public static boolean containsSameMethodSignature(Method method, Class<?> cls, boolean z) {
        int i = 0;
        if (z && !cls.getPackage().equals(method.getDeclaringClass().getPackage())) {
            return false;
        }
        cls = cls.getDeclaredMethods();
        z = false;
        while (i < cls.length && !z) {
            if (isSameSignature(method, cls[i])) {
                z = true;
            }
            i++;
        }
        return z;
    }

    public static boolean containsSameFieldName(Field field, Class<?> cls, boolean z) {
        int i = 0;
        if (z && !cls.getPackage().equals(field.getDeclaringClass().getPackage())) {
            return false;
        }
        cls = cls.getDeclaredFields();
        z = false;
        while (i < cls.length && !z) {
            if (cls[i].getName().equals(field.getName())) {
                z = true;
            }
            i++;
        }
        return z;
    }

    protected static Method findInheritedMethod(Package packageR, Class<?> cls, String str, Class<?>[] clsArr, boolean z) throws NoSuchMethodException {
        if (cls == null) {
            throw new NoSuchMethodException("No class");
        } else if (str != null) {
            Method method = null;
            Method[] declaredMethods = cls.getDeclaredMethods();
            int i = 0;
            while (i < declaredMethods.length && method == null) {
                if (declaredMethods[i].getName().equals(str) && isInheritable(packageR, declaredMethods[i]) && checkParams(declaredMethods[i].getParameterTypes(), clsArr, z)) {
                    method = declaredMethods[i];
                }
                i++;
            }
            if (method != null) {
                return method;
            }
            return findInheritedMethod(cls.getPackage(), cls.getSuperclass(), str, clsArr, z);
        } else {
            throw new NoSuchMethodException("No method name");
        }
    }

    protected static java.lang.reflect.Field findInheritedField(java.lang.Package r1, java.lang.Class<?> r2, java.lang.String r3, java.lang.Class<?> r4, boolean r5) throws java.lang.NoSuchFieldException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r2 == 0) goto L_0x003b;
    L_0x0002:
        if (r3 == 0) goto L_0x0033;
    L_0x0004:
        r0 = r2.getDeclaredField(r3);	 Catch:{ NoSuchFieldException -> 0x0026 }
        r1 = isInheritable(r1, r0);	 Catch:{ NoSuchFieldException -> 0x0026 }
        if (r1 == 0) goto L_0x0019;	 Catch:{ NoSuchFieldException -> 0x0026 }
    L_0x000e:
        r1 = r0.getType();	 Catch:{ NoSuchFieldException -> 0x0026 }
        r1 = isTypeCompatible(r4, r1, r5);	 Catch:{ NoSuchFieldException -> 0x0026 }
        if (r1 == 0) goto L_0x0019;	 Catch:{ NoSuchFieldException -> 0x0026 }
    L_0x0018:
        return r0;	 Catch:{ NoSuchFieldException -> 0x0026 }
    L_0x0019:
        r1 = r2.getPackage();	 Catch:{ NoSuchFieldException -> 0x0026 }
        r0 = r2.getSuperclass();	 Catch:{ NoSuchFieldException -> 0x0026 }
        r1 = findInheritedField(r1, r0, r3, r4, r5);	 Catch:{ NoSuchFieldException -> 0x0026 }
        return r1;
    L_0x0026:
        r1 = r2.getPackage();
        r2 = r2.getSuperclass();
        r1 = findInheritedField(r1, r2, r3, r4, r5);
        return r1;
    L_0x0033:
        r1 = new java.lang.NoSuchFieldException;
        r2 = "No field name";
        r1.<init>(r2);
        throw r1;
    L_0x003b:
        r1 = new java.lang.NoSuchFieldException;
        r2 = "No class";
        r1.<init>(r2);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.IntrospectionUtil.findInheritedField(java.lang.Package, java.lang.Class, java.lang.String, java.lang.Class, boolean):java.lang.reflect.Field");
    }
}
