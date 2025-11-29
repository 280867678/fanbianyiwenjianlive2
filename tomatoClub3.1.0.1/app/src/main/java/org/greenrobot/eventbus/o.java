package org.greenrobot.eventbus;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SubscriberMethodFinder.java */
/* loaded from: classes2.dex */
public class o {
    private static final Map<Class<?>, List<n>> d = new ConcurrentHashMap();
    private static final a[] e = new a[4];
    private List<qw> a;
    private final boolean b;
    private final boolean c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(List<qw> list, boolean z, boolean z2) {
        this.a = list;
        this.b = z;
        this.c = z2;
    }

    private List<n> b(Class<?> cls) {
        n[] a2;
        a a3 = a();
        a3.a(cls);
        while (a3.e != null) {
            a3.g = c(a3);
            pw pwVar = a3.g;
            if (pwVar != null) {
                for (n nVar : pwVar.a()) {
                    if (a3.a(nVar.a, nVar.c)) {
                        a3.a.add(nVar);
                    }
                }
            } else {
                a(a3);
            }
            a3.a();
        }
        return b(a3);
    }

    private pw c(a aVar) {
        pw pwVar = aVar.g;
        if (!(pwVar == null || pwVar.b() == null)) {
            pw b = aVar.g.b();
            if (aVar.e == b.c()) {
                return b;
            }
        }
        List<qw> list = this.a;
        if (list == null) {
            return null;
        }
        for (qw qwVar : list) {
            pw a2 = qwVar.a(aVar.e);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<n> a(Class<?> cls) {
        List<n> list;
        List<n> list2 = d.get(cls);
        if (list2 != null) {
            return list2;
        }
        if (this.c) {
            list = c(cls);
        } else {
            list = b(cls);
        }
        if (!list.isEmpty()) {
            d.put(cls, list);
            return list;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SubscriberMethodFinder.java */
    /* loaded from: classes2.dex */
    public static class a {
        final List<n> a = new ArrayList();
        final Map<Class, Object> b = new HashMap();
        final Map<String, Class> c = new HashMap();
        final StringBuilder d = new StringBuilder(128);
        Class<?> e;
        boolean f;
        pw g;

        a() {
        }

        void a(Class<?> cls) {
            this.e = cls;
            this.f = false;
            this.g = null;
        }

        void b() {
            this.a.clear();
            this.b.clear();
            this.c.clear();
            this.d.setLength(0);
            this.e = null;
            this.f = false;
            this.g = null;
        }

        boolean a(Method method, Class<?> cls) {
            Object put = this.b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (b((Method) put, cls)) {
                    this.b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return b(method, cls);
        }

        private boolean b(Method method, Class<?> cls) {
            this.d.setLength(0);
            this.d.append(method.getName());
            StringBuilder sb = this.d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.c.put(sb2, put);
            return false;
        }

        void a() {
            if (this.f) {
                this.e = null;
                return;
            }
            this.e = this.e.getSuperclass();
            String name = this.e.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.")) {
                this.e = null;
            }
        }
    }

    private List<n> c(Class<?> cls) {
        a a2 = a();
        a2.a(cls);
        while (a2.e != null) {
            a(a2);
            a2.a();
        }
        return b(a2);
    }

    private a a() {
        synchronized (e) {
            for (int i = 0; i < 4; i++) {
                a aVar = e[i];
                if (aVar != null) {
                    e[i] = null;
                    return aVar;
                }
            }
            return new a();
        }
    }

    private List<n> b(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.a);
        aVar.b();
        synchronized (e) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                } else if (e[i] == null) {
                    e[i] = aVar;
                    break;
                } else {
                    i++;
                }
            }
        }
        return arrayList;
    }

    private void a(a aVar) {
        Method[] methodArr;
        try {
            methodArr = aVar.e.getDeclaredMethods();
        } catch (Throwable unused) {
            methodArr = aVar.e.getMethods();
            aVar.f = true;
        }
        for (Method method : methodArr) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    l lVar = (l) method.getAnnotation(l.class);
                    if (lVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.a(method, cls)) {
                            aVar.a.add(new n(method, cls, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                        }
                    }
                } else if (this.b && method.isAnnotationPresent(l.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + InstructionFileId.DOT + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.b && method.isAnnotationPresent(l.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + InstructionFileId.DOT + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }
}
