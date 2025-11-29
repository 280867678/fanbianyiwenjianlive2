package org.xml.sax.helpers;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
class NewInstance {
    NewInstance() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object newInstance(ClassLoader classLoader, String str) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        Class<?> cls;
        if (classLoader == null) {
            cls = Class.forName(str);
        } else {
            cls = classLoader.loadClass(str);
        }
        return cls.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ClassLoader getClassLoader() {
        try {
            try {
                return (ClassLoader) Thread.class.getMethod("getContextClassLoader", null).invoke(Thread.currentThread(), null);
            } catch (IllegalAccessException e) {
                throw new UnknownError(e.getMessage());
            } catch (InvocationTargetException e2) {
                throw new UnknownError(e2.getMessage());
            }
        } catch (NoSuchMethodException unused) {
            return NewInstance.class.getClassLoader();
        }
    }
}
