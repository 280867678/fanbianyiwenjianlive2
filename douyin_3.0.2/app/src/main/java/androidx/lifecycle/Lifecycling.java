package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.lifecycle.n */
/* loaded from: classes.dex */
public class Lifecycling {

    /* renamed from: a */
    private static final int f5543a = 1;

    /* renamed from: b */
    private static final int f5544b = 2;

    /* renamed from: c */
    private static Map<Class, Integer> f5545c = new HashMap();

    /* renamed from: d */
    private static Map<Class, List<Constructor<? extends GeneratedAdapter>>> f5546d = new HashMap();

    @NonNull
    @Deprecated
    /* renamed from: a */
    static GenericLifecycleObserver m33456a(Object obj) {
        final LifecycleEventObserver b = m33452b(obj);
        return new GenericLifecycleObserver() { // from class: androidx.lifecycle.Lifecycling$1
            @Override // androidx.lifecycle.LifecycleEventObserver
            /* renamed from: a */
            public void mo31869a(@NonNull LifecycleOwner kVar, @NonNull Lifecycle.Event event) {
                LifecycleEventObserver.this.mo31869a(kVar, event);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: b */
    public static LifecycleEventObserver m33452b(Object obj) {
        boolean z = obj instanceof LifecycleEventObserver;
        boolean z2 = obj instanceof FullLifecycleObserver;
        if (z && z2) {
            return new FullLifecycleObserverAdapter((FullLifecycleObserver) obj, (LifecycleEventObserver) obj);
        }
        if (z2) {
            return new FullLifecycleObserverAdapter((FullLifecycleObserver) obj, null);
        }
        if (z) {
            return (LifecycleEventObserver) obj;
        }
        Class<?> cls = obj.getClass();
        if (m33453b(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends GeneratedAdapter>> list = f5546d.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(m33454a(list.get(0), obj));
        }
        GeneratedAdapter[] fVarArr = new GeneratedAdapter[list.size()];
        for (int i = 0; i < list.size(); i++) {
            fVarArr[i] = m33454a(list.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(fVarArr);
    }

    /* renamed from: a */
    private static GeneratedAdapter m33454a(Constructor<? extends GeneratedAdapter> constructor, Object obj) {
        try {
            return (GeneratedAdapter) constructor.newInstance(obj);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Nullable
    /* renamed from: a */
    private static Constructor<? extends GeneratedAdapter> m33457a(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String a = m33455a(canonicalName);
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
    private static int m33453b(Class<?> cls) {
        Integer num = f5545c.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int c = m33451c(cls);
        f5545c.put(cls, Integer.valueOf(c));
        return c;
    }

    /* renamed from: c */
    private static int m33451c(Class<?> cls) {
        Class<?>[] interfaces;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends GeneratedAdapter> a = m33457a(cls);
        if (a != null) {
            f5546d.put(cls, Collections.singletonList(a));
            return 2;
        } else if (ClassesInfoCache.f5518a.m33494a(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (m33450d(superclass)) {
                if (m33453b((Class<?>) superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f5546d.get(superclass));
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (m33450d(cls2)) {
                    if (m33453b(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f5546d.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f5546d.put(cls, arrayList);
            return 2;
        }
    }

    /* renamed from: d */
    private static boolean m33450d(Class<?> cls) {
        return cls != null && LifecycleObserver.class.isAssignableFrom(cls);
    }

    /* renamed from: a */
    public static String m33455a(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }

    private Lifecycling() {
    }
}
