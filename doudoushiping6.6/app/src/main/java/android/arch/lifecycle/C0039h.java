package android.arch.lifecycle;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.arch.lifecycle.h */
/* loaded from: classes3.dex */
public class C0039h {

    /* renamed from: a */
    private static final int f90a = 1;

    /* renamed from: b */
    private static final int f91b = 2;

    /* renamed from: c */
    private static Map<Class, Integer> f92c = new HashMap();

    /* renamed from: d */
    private static Map<Class, List<Constructor<? extends AbstractC0032c>>> f93d = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    /* renamed from: a */
    public static GenericLifecycleObserver m72507a(Object obj) {
        if (obj instanceof FullLifecycleObserver) {
            return new FullLifecycleObserverAdapter((FullLifecycleObserver) obj);
        }
        if (obj instanceof GenericLifecycleObserver) {
            return (GenericLifecycleObserver) obj;
        }
        Class<?> cls = obj.getClass();
        if (m72504b(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends AbstractC0032c>> list = f93d.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(m72505a(list.get(0), obj));
        }
        AbstractC0032c[] cVarArr = new AbstractC0032c[list.size()];
        for (int i = 0; i < list.size(); i++) {
            cVarArr[i] = m72505a(list.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(cVarArr);
    }

    /* renamed from: a */
    private static AbstractC0032c m72505a(Constructor<? extends AbstractC0032c> constructor, Object obj) {
        try {
            return constructor.newInstance(obj);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @AbstractC0209ag
    /* renamed from: a */
    private static Constructor<? extends AbstractC0032c> m72508a(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String a = m72506a(canonicalName);
            if (!name.isEmpty()) {
                a = name + "." + a;
            }
            Constructor declaredConstructor = Class.forName(a).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    private static int m72504b(Class<?> cls) {
        if (f92c.containsKey(cls)) {
            return f92c.get(cls).intValue();
        }
        int c = m72503c(cls);
        f92c.put(cls, Integer.valueOf(c));
        return c;
    }

    /* renamed from: c */
    private static int m72503c(Class<?> cls) {
        Class<?>[] interfaces;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends AbstractC0032c> a = m72508a(cls);
        if (a != null) {
            f93d.put(cls, Collections.singletonList(a));
            return 2;
        } else if (C0022a.f59a.m72544a(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (m72502d(superclass)) {
                if (m72504b(superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f93d.get(superclass));
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (m72502d(cls2)) {
                    if (m72504b(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f93d.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f93d.put(cls, arrayList);
            return 2;
        }
    }

    /* renamed from: d */
    private static boolean m72502d(Class<?> cls) {
        return cls != null && AbstractC0033d.class.isAssignableFrom(cls);
    }

    /* renamed from: a */
    public static String m72506a(String str) {
        return str.replace(".", AbstractC17582d.f55805a) + "_LifecycleAdapter";
    }
}
