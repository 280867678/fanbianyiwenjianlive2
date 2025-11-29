package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.p476s.AbstractC7809a;
import org.greenrobot.eventbus.p476s.AbstractC7810b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.p */
/* loaded from: classes2.dex */
public class C7805p {

    /* renamed from: a */
    private static final Map<Class<?>, List<C7804o>> f30796a = new ConcurrentHashMap();

    /* renamed from: b */
    private static final C7806a[] f30797b = new C7806a[4];

    /* renamed from: c */
    private List<AbstractC7810b> f30798c;

    /* renamed from: d */
    private final boolean f30799d;

    /* renamed from: e */
    private final boolean f30800e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.p$a */
    /* loaded from: classes2.dex */
    public static class C7806a {

        /* renamed from: a */
        final List<C7804o> f30801a = new ArrayList();

        /* renamed from: b */
        final Map<Class, Object> f30802b = new HashMap();

        /* renamed from: c */
        final Map<String, Class> f30803c = new HashMap();

        /* renamed from: d */
        final StringBuilder f30804d = new StringBuilder(128);

        /* renamed from: e */
        Class<?> f30805e;

        /* renamed from: f */
        Class<?> f30806f;

        /* renamed from: g */
        boolean f30807g;

        /* renamed from: h */
        AbstractC7809a f30808h;

        C7806a() {
        }

        /* renamed from: b */
        private boolean m137b(Method method, Class<?> cls) {
            this.f30804d.setLength(0);
            this.f30804d.append(method.getName());
            StringBuilder sb = this.f30804d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f30804d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f30803c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f30803c.put(sb2, put);
            return false;
        }

        /* renamed from: a */
        boolean m138a(Method method, Class<?> cls) {
            Object put = this.f30802b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (!m137b((Method) put, cls)) {
                    throw new IllegalStateException();
                }
                this.f30802b.put(cls, this);
            }
            return m137b(method, cls);
        }

        /* renamed from: c */
        void m136c(Class<?> cls) {
            this.f30806f = cls;
            this.f30805e = cls;
            this.f30807g = false;
            this.f30808h = null;
        }

        /* renamed from: d */
        void m135d() {
            if (!this.f30807g) {
                Class<? super Object> superclass = this.f30806f.getSuperclass();
                this.f30806f = superclass;
                String name = superclass.getName();
                if (!name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("android.") && !name.startsWith("androidx.")) {
                    return;
                }
            }
            this.f30806f = null;
        }

        /* renamed from: e */
        void m134e() {
            this.f30801a.clear();
            this.f30802b.clear();
            this.f30803c.clear();
            this.f30804d.setLength(0);
            this.f30805e = null;
            this.f30806f = null;
            this.f30807g = false;
            this.f30808h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7805p(List<AbstractC7810b> list, boolean z, boolean z2) {
        this.f30798c = list;
        this.f30799d = z;
        this.f30800e = z2;
    }

    /* renamed from: b */
    private List<C7804o> m144b(Class<?> cls) {
        C7804o[] m129a;
        C7806a m139g = m139g();
        m139g.m136c(cls);
        while (m139g.f30806f != null) {
            AbstractC7809a m140f = m140f(m139g);
            m139g.f30808h = m140f;
            if (m140f != null) {
                for (C7804o c7804o : m140f.m129a()) {
                    if (m139g.m138a(c7804o.f30790a, c7804o.f30792c)) {
                        m139g.f30801a.add(c7804o);
                    }
                }
            } else {
                m142d(m139g);
            }
            m139g.m135d();
        }
        return m141e(m139g);
    }

    /* renamed from: c */
    private List<C7804o> m143c(Class<?> cls) {
        C7806a m139g = m139g();
        m139g.m136c(cls);
        while (m139g.f30806f != null) {
            m142d(m139g);
            m139g.m135d();
        }
        return m141e(m139g);
    }

    /* renamed from: d */
    private void m142d(C7806a c7806a) {
        StringBuilder sb;
        String str;
        Method[] methods;
        try {
            try {
                methods = c7806a.f30806f.getDeclaredMethods();
            } catch (LinkageError e) {
                String str2 = "Could not inspect methods of " + c7806a.f30806f.getName();
                if (this.f30800e) {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please consider using EventBus annotation processor to avoid reflection.";
                } else {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please make this class visible to EventBus annotation processor to avoid reflection.";
                }
                sb.append(str);
                throw new C7791e(sb.toString(), e);
            }
        } catch (Throwable unused) {
            methods = c7806a.f30806f.getMethods();
            c7806a.f30807g = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    AbstractC7802m abstractC7802m = (AbstractC7802m) method.getAnnotation(AbstractC7802m.class);
                    if (abstractC7802m != null) {
                        Class<?> cls = parameterTypes[0];
                        if (c7806a.m138a(method, cls)) {
                            c7806a.f30801a.add(new C7804o(method, cls, abstractC7802m.threadMode(), abstractC7802m.priority(), abstractC7802m.sticky()));
                        }
                    }
                } else if (this.f30799d && method.isAnnotationPresent(AbstractC7802m.class)) {
                    throw new C7791e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f30799d && method.isAnnotationPresent(AbstractC7802m.class)) {
                throw new C7791e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    /* renamed from: e */
    private List<C7804o> m141e(C7806a c7806a) {
        ArrayList arrayList = new ArrayList(c7806a.f30801a);
        c7806a.m134e();
        synchronized (f30797b) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                C7806a[] c7806aArr = f30797b;
                if (c7806aArr[i] == null) {
                    c7806aArr[i] = c7806a;
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    private AbstractC7809a m140f(C7806a c7806a) {
        AbstractC7809a abstractC7809a = c7806a.f30808h;
        if (abstractC7809a != null && abstractC7809a.m128b() != null) {
            AbstractC7809a m128b = c7806a.f30808h.m128b();
            if (c7806a.f30806f == m128b.m127c()) {
                return m128b;
            }
        }
        List<AbstractC7810b> list = this.f30798c;
        if (list != null) {
            for (AbstractC7810b abstractC7810b : list) {
                AbstractC7809a m126a = abstractC7810b.m126a(c7806a.f30806f);
                if (m126a != null) {
                    return m126a;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: g */
    private C7806a m139g() {
        synchronized (f30797b) {
            for (int i = 0; i < 4; i++) {
                C7806a[] c7806aArr = f30797b;
                C7806a c7806a = c7806aArr[i];
                if (c7806a != null) {
                    c7806aArr[i] = null;
                    return c7806a;
                }
            }
            return new C7806a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<C7804o> m145a(Class<?> cls) {
        Map<Class<?>, List<C7804o>> map = f30796a;
        List<C7804o> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<C7804o> m143c = this.f30800e ? m143c(cls) : m144b(cls);
        if (!m143c.isEmpty()) {
            map.put(cls, m143c);
            return m143c;
        }
        throw new C7791e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
