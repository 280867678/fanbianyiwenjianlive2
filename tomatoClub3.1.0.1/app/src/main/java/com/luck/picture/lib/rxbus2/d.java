package com.luck.picture.lib.rxbus2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: SubscriberMethod.java */
/* loaded from: classes.dex */
public class d {
    public Method a;
    public ThreadMode b;
    public Class<?> c;
    public Object d;
    public int e;

    public d(Object obj, Method method, Class<?> cls, int i, ThreadMode threadMode) {
        this.a = method;
        this.b = threadMode;
        this.c = cls;
        this.d = obj;
        this.e = i;
    }

    public void a(Object obj) {
        try {
            Class<?>[] parameterTypes = this.a.getParameterTypes();
            if (parameterTypes != null && parameterTypes.length == 1) {
                this.a.invoke(this.d, obj);
            } else if (parameterTypes == null || parameterTypes.length == 0) {
                this.a.invoke(this.d, new Object[0]);
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }
}
