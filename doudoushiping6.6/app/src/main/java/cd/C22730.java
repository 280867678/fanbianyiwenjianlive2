package cd;

import android.arch.lifecycle.CompositeGeneratedAdaptersObserver;
import android.arch.lifecycle.FullLifecycleObserver;
import android.arch.lifecycle.FullLifecycleObserverAdapter;
import android.arch.lifecycle.GenericLifecycleObserver;
import android.arch.lifecycle.ReflectiveGenericLifecycleObserver;
import android.arch.lifecycle.SingleGeneratedAdapterObserver;
import android.support.annotation.RestrictTo;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22730 {

    /* renamed from: ̗̖̙̖  reason: not valid java name and contains not printable characters */
    private static final int f68819 = 1;

    /* renamed from: ̗̙̗̗  reason: not valid java name and contains not printable characters */
    private static final int f68821 = 2;

    /* renamed from: ̗̖̗̙  reason: not valid java name and contains not printable characters */
    private static Map<Class, Integer> f68818 = new HashMap();

    /* renamed from: ̗̙̗̖  reason: not valid java name and contains not printable characters */
    private static Map<Class, List<Constructor<? extends AbstractC23046>>> f68820 = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC22905
    /* renamed from: ̗̙ */
    public static GenericLifecycleObserver m69142(Object obj) {
        if (obj instanceof FullLifecycleObserver) {
            return new FullLifecycleObserverAdapter((FullLifecycleObserver) obj);
        }
        if (obj instanceof GenericLifecycleObserver) {
            return (GenericLifecycleObserver) obj;
        }
        Class<?> cls = obj.getClass();
        if (m69144(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends AbstractC23046>> list = f68820.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(m69145(list.get(0), obj));
        }
        AbstractC23046[] r1 = new AbstractC23046[list.size()];
        for (int i = 0; i < list.size(); i++) {
            r1[i] = m69145(list.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(r1);
    }

    /* renamed from: ̗ */
    private static AbstractC23046 m69145(Constructor<? extends AbstractC23046> constructor, Object obj) {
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

    @AbstractC22926
    /* renamed from: ̗̗ */
    private static Constructor<? extends AbstractC23046> m69143(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String str = m69146(canonicalName);
            if (!name.isEmpty()) {
                str = name + CryptoBox.decrypt("F7130B6AA3F10F6D") + str;
            }
            Constructor declaredConstructor = Class.forName(str).getDeclaredConstructor(cls);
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

    /* renamed from: ̗̖ */
    private static int m69144(Class<?> cls) {
        if (f68818.containsKey(cls)) {
            return f68818.get(cls).intValue();
        }
        int i = m69140(cls);
        f68818.put(cls, Integer.valueOf(i));
        return i;
    }

    /* renamed from: ̙̙ */
    private static int m69140(Class<?> cls) {
        Class<?>[] interfaces;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends AbstractC23046> constructor = m69143(cls);
        if (constructor != null) {
            f68820.put(cls, Collections.singletonList(constructor));
            return 2;
        } else if (C23044.f69763.m68667(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (m69141(superclass)) {
                if (m69144(superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f68820.get(superclass));
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (m69141(cls2)) {
                    if (m69144(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f68820.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f68820.put(cls, arrayList);
            return 2;
        }
    }

    /* renamed from: ̙̗ */
    private static boolean m69141(Class<?> cls) {
        return cls != null && AbstractC23051.class.isAssignableFrom(cls);
    }

    /* renamed from: ̗ */
    public static String m69146(String str) {
        return str.replace(CryptoBox.decrypt("F7130B6AA3F10F6D"), CryptoBox.decrypt("9D056A3684887286")) + CryptoBox.decrypt("706F6C04F292C6AECD8ED36849C5781D3E80D201BC7A3394");
    }
}
