package org.aspectj.lang;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Aspects14 {
    private static final String ASPECTOF = "aspectOf";
    private static final Class[] EMPTY_CLASS_ARRAY = new Class[0];
    private static final Object[] EMPTY_OBJECT_ARRAY = new Object[0];
    private static final String HASASPECT = "hasAspect";
    private static final Class[] PEROBJECT_CLASS_ARRAY;
    private static final Class[] PERTYPEWITHIN_CLASS_ARRAY;
    static /* synthetic */ Class class$java$lang$Class;
    static /* synthetic */ Class class$java$lang$Object;

    static {
        Class[] clsArr = new Class[1];
        Class cls = class$java$lang$Object;
        if (cls == null) {
            cls = class$("java.lang.Object");
            class$java$lang$Object = cls;
        }
        clsArr[0] = cls;
        PEROBJECT_CLASS_ARRAY = clsArr;
        Class[] clsArr2 = new Class[1];
        Class cls2 = class$java$lang$Class;
        if (cls2 == null) {
            cls2 = class$("java.lang.Class");
            class$java$lang$Class = cls2;
        }
        clsArr2[0] = cls2;
        PERTYPEWITHIN_CLASS_ARRAY = clsArr2;
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (String str2) {
            throw new NoClassDefFoundError(str2.getMessage());
        }
    }

    public static Object aspectOf(Class cls) throws NoAspectBoundException {
        try {
            cls = getSingletonOrThreadAspectOf(cls).invoke(null, EMPTY_OBJECT_ARRAY);
            return cls;
        } catch (Throwable e) {
            throw new NoAspectBoundException(cls.getName(), e);
        } catch (Throwable e2) {
            throw new NoAspectBoundException(cls.getName(), e2);
        }
    }

    public static Object aspectOf(Class cls, Object obj) throws NoAspectBoundException {
        try {
            cls = getPerObjectAspectOf(cls).invoke(null, new Object[]{obj});
            return cls;
        } catch (Object obj2) {
            throw new NoAspectBoundException(cls.getName(), obj2);
        } catch (Object obj22) {
            throw new NoAspectBoundException(cls.getName(), obj22);
        }
    }

    public static Object aspectOf(Class cls, Class cls2) throws NoAspectBoundException {
        try {
            cls = getPerTypeWithinAspectOf(cls).invoke(null, new Object[]{cls2});
            return cls;
        } catch (Class cls22) {
            throw new NoAspectBoundException(cls.getName(), cls22);
        } catch (Class cls222) {
            throw new NoAspectBoundException(cls.getName(), cls222);
        }
    }

    public static boolean hasAspect(java.lang.Class r2) throws org.aspectj.lang.NoAspectBoundException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = getSingletonOrThreadHasAspect(r2);	 Catch:{ Exception -> 0x0012 }
        r0 = 0;	 Catch:{ Exception -> 0x0012 }
        r1 = EMPTY_OBJECT_ARRAY;	 Catch:{ Exception -> 0x0012 }
        r2 = r2.invoke(r0, r1);	 Catch:{ Exception -> 0x0012 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ Exception -> 0x0012 }
        r2 = r2.booleanValue();	 Catch:{ Exception -> 0x0012 }
        return r2;
    L_0x0012:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.lang.Aspects14.hasAspect(java.lang.Class):boolean");
    }

    public static boolean hasAspect(java.lang.Class r3, java.lang.Object r4) throws org.aspectj.lang.NoAspectBoundException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r3 = getPerObjectHasAspect(r3);	 Catch:{ Exception -> 0x0016 }
        r1 = 0;	 Catch:{ Exception -> 0x0016 }
        r2 = 1;	 Catch:{ Exception -> 0x0016 }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x0016 }
        r2[r0] = r4;	 Catch:{ Exception -> 0x0016 }
        r3 = r3.invoke(r1, r2);	 Catch:{ Exception -> 0x0016 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ Exception -> 0x0016 }
        r3 = r3.booleanValue();	 Catch:{ Exception -> 0x0016 }
        return r3;
    L_0x0016:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.lang.Aspects14.hasAspect(java.lang.Class, java.lang.Object):boolean");
    }

    public static boolean hasAspect(java.lang.Class r3, java.lang.Class r4) throws org.aspectj.lang.NoAspectBoundException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r3 = getPerTypeWithinHasAspect(r3);	 Catch:{ Exception -> 0x0016 }
        r1 = 0;	 Catch:{ Exception -> 0x0016 }
        r2 = 1;	 Catch:{ Exception -> 0x0016 }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x0016 }
        r2[r0] = r4;	 Catch:{ Exception -> 0x0016 }
        r3 = r3.invoke(r1, r2);	 Catch:{ Exception -> 0x0016 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ Exception -> 0x0016 }
        r3 = r3.booleanValue();	 Catch:{ Exception -> 0x0016 }
        return r3;
    L_0x0016:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.lang.Aspects14.hasAspect(java.lang.Class, java.lang.Class):boolean");
    }

    private static Method getSingletonOrThreadAspectOf(Class cls) throws NoSuchMethodException {
        return checkAspectOf(cls.getDeclaredMethod(ASPECTOF, EMPTY_CLASS_ARRAY), cls);
    }

    private static Method getPerObjectAspectOf(Class cls) throws NoSuchMethodException {
        return checkAspectOf(cls.getDeclaredMethod(ASPECTOF, PEROBJECT_CLASS_ARRAY), cls);
    }

    private static Method getPerTypeWithinAspectOf(Class cls) throws NoSuchMethodException {
        return checkAspectOf(cls.getDeclaredMethod(ASPECTOF, PERTYPEWITHIN_CLASS_ARRAY), cls);
    }

    private static Method checkAspectOf(Method method, Class cls) throws NoSuchMethodException {
        method.setAccessible(true);
        if (method.isAccessible() && Modifier.isPublic(method.getModifiers()) && Modifier.isStatic(method.getModifiers())) {
            return method;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cls.getName());
        stringBuffer.append(".aspectOf(..) is not accessible public static");
        throw new NoSuchMethodException(stringBuffer.toString());
    }

    private static Method getSingletonOrThreadHasAspect(Class cls) throws NoSuchMethodException {
        return checkHasAspect(cls.getDeclaredMethod(HASASPECT, EMPTY_CLASS_ARRAY), cls);
    }

    private static Method getPerObjectHasAspect(Class cls) throws NoSuchMethodException {
        return checkHasAspect(cls.getDeclaredMethod(HASASPECT, PEROBJECT_CLASS_ARRAY), cls);
    }

    private static Method getPerTypeWithinHasAspect(Class cls) throws NoSuchMethodException {
        return checkHasAspect(cls.getDeclaredMethod(HASASPECT, PERTYPEWITHIN_CLASS_ARRAY), cls);
    }

    private static Method checkHasAspect(Method method, Class cls) throws NoSuchMethodException {
        method.setAccessible(true);
        if (method.isAccessible() && Modifier.isPublic(method.getModifiers()) && Modifier.isStatic(method.getModifiers())) {
            return method;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cls.getName());
        stringBuffer.append(".hasAspect(..) is not accessible public static");
        throw new NoSuchMethodException(stringBuffer.toString());
    }
}
