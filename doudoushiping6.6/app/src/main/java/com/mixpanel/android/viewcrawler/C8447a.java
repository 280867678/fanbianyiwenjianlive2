package com.mixpanel.android.viewcrawler;

import android.view.View;
import com.mixpanel.android.util.C8435f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.mixpanel.android.viewcrawler.a */
/* loaded from: classes3.dex */
class C8447a {

    /* renamed from: f */
    private static final String f27275f = "MixpanelABTest.Caller";

    /* renamed from: a */
    private final String f27276a;

    /* renamed from: b */
    private final Object[] f27277b;

    /* renamed from: c */
    private final Class<?> f27278c;

    /* renamed from: d */
    private final Class<?> f27279d;

    /* renamed from: e */
    private final Method f27280e;

    public C8447a(Class<?> cls, String str, Object[] objArr, Class<?> cls2) throws NoSuchMethodException {
        this.f27276a = str;
        this.f27277b = objArr;
        this.f27278c = cls2;
        this.f27280e = m42351b(cls);
        Method method = this.f27280e;
        if (method != null) {
            this.f27279d = method.getDeclaringClass();
            return;
        }
        throw new NoSuchMethodException("Method " + cls.getName() + "." + this.f27276a + " doesn't exit");
    }

    public String toString() {
        return "[Caller " + this.f27276a + "(" + this.f27277b + ")]";
    }

    /* renamed from: a */
    public Object[] m42356a() {
        return this.f27277b;
    }

    /* renamed from: a */
    public Object m42355a(View view) {
        return m42354a(view, this.f27277b);
    }

    /* renamed from: a */
    public Object m42354a(View view, Object[] objArr) {
        if (!this.f27279d.isAssignableFrom(view.getClass())) {
            return null;
        }
        try {
            return this.f27280e.invoke(view, objArr);
        } catch (IllegalAccessException e) {
            C8435f.m42384e(f27275f, "Method " + this.f27280e.getName() + " appears not to be public", e);
            return null;
        } catch (IllegalArgumentException e2) {
            C8435f.m42384e(f27275f, "Method " + this.f27280e.getName() + " called with arguments of the wrong type", e2);
            return null;
        } catch (InvocationTargetException e3) {
            C8435f.m42384e(f27275f, "Method " + this.f27280e.getName() + " threw an exception", e3);
            return null;
        }
    }

    /* renamed from: a */
    public boolean m42352a(Object[] objArr) {
        Class<?>[] parameterTypes = this.f27280e.getParameterTypes();
        if (objArr.length != parameterTypes.length) {
            return false;
        }
        for (int i = 0; i < objArr.length; i++) {
            Class<?> a = m42353a(parameterTypes[i]);
            if (objArr[i] == null) {
                if (a == Byte.TYPE || a == Short.TYPE || a == Integer.TYPE || a == Long.TYPE || a == Float.TYPE || a == Double.TYPE || a == Boolean.TYPE || a == Character.TYPE) {
                    return false;
                }
            } else if (!a.isAssignableFrom(m42353a(objArr[i].getClass()))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static Class<?> m42353a(Class<?> cls) {
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        return cls == Character.class ? Character.TYPE : cls;
    }

    /* renamed from: b */
    private Method m42351b(Class<?> cls) {
        Method[] methods;
        Class[] clsArr = new Class[this.f27277b.length];
        int i = 0;
        while (true) {
            Object[] objArr = this.f27277b;
            if (i >= objArr.length) {
                break;
            }
            clsArr[i] = objArr[i].getClass();
            i++;
        }
        for (Method method : cls.getMethods()) {
            String name = method.getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (name.equals(this.f27276a) && parameterTypes.length == this.f27277b.length && m42353a(this.f27278c).isAssignableFrom(m42353a(method.getReturnType()))) {
                boolean z = true;
                for (int i2 = 0; i2 < parameterTypes.length && z; i2++) {
                    z = m42353a(parameterTypes[i2]).isAssignableFrom(m42353a(clsArr[i2]));
                }
                if (z) {
                    return method;
                }
            }
        }
        return null;
    }
}
