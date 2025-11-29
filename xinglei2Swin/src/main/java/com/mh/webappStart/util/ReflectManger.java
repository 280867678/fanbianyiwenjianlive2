package com.mh.webappStart.util;

import java.lang.reflect.InvocationTargetException;

public class ReflectManger {
    public static Object invokeMethod(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        cls = cls.getDeclaredMethod(str, clsArr);
        cls.setAccessible(true);
        return cls.invoke(obj, objArr);
    }
}
