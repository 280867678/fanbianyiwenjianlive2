package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.p485s.AbstractC8185a;
import org.greenrobot.eventbus.p485s.AbstractC8186b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.p */
/* loaded from: classes2.dex */
public class C8181p {

    /* renamed from: a */
    private static final Map<Class<?>, List<C8180o>> f31694a = new ConcurrentHashMap();

    /* renamed from: b */
    private static final C8182a[] f31695b = new C8182a[4];

    /* renamed from: c */
    private List<AbstractC8186b> f31696c;

    /* renamed from: d */
    private final boolean f31697d;

    /* renamed from: e */
    private final boolean f31698e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.greenrobot.eventbus.p$a */
    /* loaded from: classes2.dex */
    public static class C8182a {

        /* renamed from: a */
        final List<C8180o> f31699a = new ArrayList();

        /* renamed from: b */
        final Map<Class, Object> f31700b = new HashMap();

        /* renamed from: c */
        final Map<String, Class> f31701c = new HashMap();

        /* renamed from: d */
        final StringBuilder f31702d = new StringBuilder(128);

        /* renamed from: e */
        Class<?> f31703e;

        /* renamed from: f */
        Class<?> f31704f;

        /* renamed from: g */
        boolean f31705g;

        /* renamed from: h */
        AbstractC8185a f31706h;

        C8182a() {
        }

        /* renamed from: b */
        private boolean m137b(Method method, Class<?> cls) {
            this.f31702d.setLength(0);
            this.f31702d.append(method.getName());
            StringBuilder sb = this.f31702d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f31702d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f31701c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f31701c.put(sb2, put);
            return false;
        }

        /* renamed from: a */
        boolean m138a(Method method, Class<?> cls) {
            Object put = this.f31700b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (!m137b((Method) put, cls)) {
                    throw new IllegalStateException();
                }
                this.f31700b.put(cls, this);
            }
            return m137b(method, cls);
        }

        /* renamed from: c */
        void m136c(Class<?> cls) {
            this.f31704f = cls;
            this.f31703e = cls;
            this.f31705g = false;
            this.f31706h = null;
        }

        /* renamed from: d */
        void m135d() {
            if (!this.f31705g) {
                Class<? super Object> superclass = this.f31704f.getSuperclass();
                this.f31704f = superclass;
                String name = superclass.getName();
                if (!name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("android.") && !name.startsWith("androidx.")) {
                    return;
                }
            }
            this.f31704f = null;
        }

        /* renamed from: e */
        void m134e() {
            this.f31699a.clear();
            this.f31700b.clear();
            this.f31701c.clear();
            this.f31702d.setLength(0);
            this.f31703e = null;
            this.f31704f = null;
            this.f31705g = false;
            this.f31706h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8181p(List<AbstractC8186b> list, boolean z, boolean z2) {
        this.f31696c = list;
        this.f31697d = z;
        this.f31698e = z2;
    }

    /* renamed from: b */
    private List<C8180o> m144b(Class<?> cls) {
        C8180o[] m129a;
        C8182a m139g = m139g();
        m139g.m136c(cls);
        while (m139g.f31704f != null) {
            AbstractC8185a m140f = m140f(m139g);
            m139g.f31706h = m140f;
            if (m140f != null) {
                for (C8180o c8180o : m140f.m129a()) {
                    if (m139g.m138a(c8180o.f31688a, c8180o.f31690c)) {
                        m139g.f31699a.add(c8180o);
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
    private List<C8180o> m143c(Class<?> cls) {
        C8182a m139g = m139g();
        m139g.m136c(cls);
        while (m139g.f31704f != null) {
            m142d(m139g);
            m139g.m135d();
        }
        return m141e(m139g);
    }

    /* renamed from: d */
    private void m142d(C8182a c8182a) {
        StringBuilder sb;
        String str;
        Method[] methods;
        try {
            try {
                methods = c8182a.f31704f.getDeclaredMethods();
            } catch (LinkageError e) {
                String str2 = "Could not inspect methods of " + c8182a.f31704f.getName();
                if (this.f31698e) {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please consider using EventBus annotation processor to avoid reflection.";
                } else {
                    sb = new StringBuilder();
                    sb.append(str2);
                    str = ". Please make this class visible to EventBus annotation processor to avoid reflection.";
                }
                sb.append(str);
                throw new C8167e(sb.toString(), e);
            }
        } catch (Throwable unused) {
            methods = c8182a.f31704f.getMethods();
            c8182a.f31705g = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    AbstractC8178m abstractC8178m = (AbstractC8178m) method.getAnnotation(AbstractC8178m.class);
                    if (abstractC8178m != null) {
                        Class<?> cls = parameterTypes[0];
                        if (c8182a.m138a(method, cls)) {
                            c8182a.f31699a.add(new C8180o(method, cls, abstractC8178m.threadMode(), abstractC8178m.priority(), abstractC8178m.sticky()));
                        }
                    }
                } else if (this.f31697d && method.isAnnotationPresent(AbstractC8178m.class)) {
                    throw new C8167e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f31697d && method.isAnnotationPresent(AbstractC8178m.class)) {
                throw new C8167e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    /* renamed from: e */
    private List<C8180o> m141e(C8182a c8182a) {
        ArrayList arrayList = new ArrayList(c8182a.f31699a);
        c8182a.m134e();
        synchronized (f31695b) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                C8182a[] c8182aArr = f31695b;
                if (c8182aArr[i] == null) {
                    c8182aArr[i] = c8182a;
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    private AbstractC8185a m140f(C8182a c8182a) {
        AbstractC8185a abstractC8185a = c8182a.f31706h;
        if (abstractC8185a != null && abstractC8185a.m128b() != null) {
            AbstractC8185a m128b = c8182a.f31706h.m128b();
            if (c8182a.f31704f == m128b.m127c()) {
                return m128b;
            }
        }
        List<AbstractC8186b> list = this.f31696c;
        if (list != null) {
            for (AbstractC8186b abstractC8186b : list) {
                AbstractC8185a m126a = abstractC8186b.m126a(c8182a.f31704f);
                if (m126a != null) {
                    return m126a;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: g */
    private C8182a m139g() {
        synchronized (f31695b) {
            for (int i = 0; i < 4; i++) {
                C8182a[] c8182aArr = f31695b;
                C8182a c8182a = c8182aArr[i];
                if (c8182a != null) {
                    c8182aArr[i] = null;
                    return c8182a;
                }
            }
            return new C8182a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<C8180o> m145a(Class<?> cls) {
        Map<Class<?>, List<C8180o>> map = f31694a;
        List<C8180o> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<C8180o> m143c = this.f31698e ? m143c(cls) : m144b(cls);
        if (!m143c.isEmpty()) {
            map.put(cls, m143c);
            return m143c;
        }
        throw new C8167e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
