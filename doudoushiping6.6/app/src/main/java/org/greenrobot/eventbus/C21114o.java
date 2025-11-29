package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.C19749ac;
import org.greenrobot.eventbus.p581a.AbstractC21090c;
import org.greenrobot.eventbus.p581a.AbstractC21091d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.o */
/* loaded from: classes3.dex */
public class C21114o {

    /* renamed from: a */
    private static final int f65555a = 64;

    /* renamed from: b */
    private static final int f65556b = 4096;

    /* renamed from: c */
    private static final int f65557c = 5192;

    /* renamed from: h */
    private static final int f65559h = 4;

    /* renamed from: e */
    private List<AbstractC21091d> f65561e;

    /* renamed from: f */
    private final boolean f65562f;

    /* renamed from: g */
    private final boolean f65563g;

    /* renamed from: d */
    private static final Map<Class<?>, List<C21113n>> f65558d = new ConcurrentHashMap();

    /* renamed from: i */
    private static final C21115a[] f65560i = new C21115a[4];

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21114o(List<AbstractC21091d> list, boolean z, boolean z2) {
        this.f65561e = list;
        this.f65562f = z;
        this.f65563g = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<C21113n> m2843a(Class<?> cls) {
        List<C21113n> list;
        List<C21113n> list2 = f65558d.get(cls);
        if (list2 != null) {
            return list2;
        }
        if (this.f65563g) {
            list = m2838c(cls);
        } else {
            list = m2840b(cls);
        }
        if (!list.isEmpty()) {
            f65558d.put(cls, list);
            return list;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    /* renamed from: b */
    private List<C21113n> m2840b(Class<?> cls) {
        C21113n[] d;
        C21115a b = m2841b();
        b.m2835a(cls);
        while (b.f65569f != null) {
            b.f65571h = m2839b(b);
            if (b.f65571h != null) {
                for (C21113n nVar : b.f65571h.mo2909d()) {
                    if (b.m2834a(nVar.f65549a, nVar.f65551c)) {
                        b.f65564a.add(nVar);
                    }
                }
            } else {
                m2837c(b);
            }
            b.m2833b();
        }
        return m2842a(b);
    }

    /* renamed from: a */
    private List<C21113n> m2842a(C21115a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f65564a);
        aVar.m2836a();
        synchronized (f65560i) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                } else if (f65560i[i] == null) {
                    f65560i[i] = aVar;
                    break;
                } else {
                    i++;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private C21115a m2841b() {
        synchronized (f65560i) {
            for (int i = 0; i < 4; i++) {
                C21115a aVar = f65560i[i];
                if (aVar != null) {
                    f65560i[i] = null;
                    return aVar;
                }
            }
            return new C21115a();
        }
    }

    /* renamed from: b */
    private AbstractC21090c m2839b(C21115a aVar) {
        if (!(aVar.f65571h == null || aVar.f65571h.mo2911b() == null)) {
            AbstractC21090c b = aVar.f65571h.mo2911b();
            if (aVar.f65569f == b.mo2912a()) {
                return b;
            }
        }
        List<AbstractC21091d> list = this.f65561e;
        if (list == null) {
            return null;
        }
        for (AbstractC21091d dVar : list) {
            AbstractC21090c a = dVar.m2908a(aVar.f65569f);
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: c */
    private List<C21113n> m2838c(Class<?> cls) {
        C21115a b = m2841b();
        b.m2835a(cls);
        while (b.f65569f != null) {
            m2837c(b);
            b.m2833b();
        }
        return m2842a(b);
    }

    /* renamed from: c */
    private void m2837c(C21115a aVar) {
        Method[] methodArr;
        try {
            methodArr = aVar.f65569f.getDeclaredMethods();
        } catch (Throwable unused) {
            methodArr = aVar.f65569f.getMethods();
            aVar.f65570g = true;
        }
        for (Method method : methodArr) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & f65557c) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    AbstractC21111l lVar = (AbstractC21111l) method.getAnnotation(AbstractC21111l.class);
                    if (lVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.m2834a(method, cls)) {
                            aVar.f65564a.add(new C21113n(method, cls, lVar.m2848a(), lVar.m2846c(), lVar.m2847b()));
                        }
                    }
                } else if (this.f65562f && method.isAnnotationPresent(AbstractC21111l.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f65562f && method.isAnnotationPresent(AbstractC21111l.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2844a() {
        f65558d.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.o$a */
    /* loaded from: classes3.dex */
    public static class C21115a {

        /* renamed from: a */
        final List<C21113n> f65564a = new ArrayList();

        /* renamed from: b */
        final Map<Class, Object> f65565b = new HashMap();

        /* renamed from: c */
        final Map<String, Class> f65566c = new HashMap();

        /* renamed from: d */
        final StringBuilder f65567d = new StringBuilder(128);

        /* renamed from: e */
        Class<?> f65568e;

        /* renamed from: f */
        Class<?> f65569f;

        /* renamed from: g */
        boolean f65570g;

        /* renamed from: h */
        AbstractC21090c f65571h;

        C21115a() {
        }

        /* renamed from: a */
        void m2835a(Class<?> cls) {
            this.f65569f = cls;
            this.f65568e = cls;
            this.f65570g = false;
            this.f65571h = null;
        }

        /* renamed from: a */
        void m2836a() {
            this.f65564a.clear();
            this.f65565b.clear();
            this.f65566c.clear();
            this.f65567d.setLength(0);
            this.f65568e = null;
            this.f65569f = null;
            this.f65570g = false;
            this.f65571h = null;
        }

        /* renamed from: a */
        boolean m2834a(Method method, Class<?> cls) {
            Object put = this.f65565b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (m2832b((Method) put, cls)) {
                    this.f65565b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return m2832b(method, cls);
        }

        /* renamed from: b */
        private boolean m2832b(Method method, Class<?> cls) {
            this.f65567d.setLength(0);
            this.f65567d.append(method.getName());
            StringBuilder sb = this.f65567d;
            sb.append(C19749ac.f60355e);
            sb.append(cls.getName());
            String sb2 = this.f65567d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f65566c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f65566c.put(sb2, put);
            return false;
        }

        /* renamed from: b */
        void m2833b() {
            if (this.f65570g) {
                this.f65569f = null;
                return;
            }
            this.f65569f = this.f65569f.getSuperclass();
            String name = this.f65569f.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.")) {
                this.f65569f = null;
            }
        }
    }
}
